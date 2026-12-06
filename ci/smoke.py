import pathlib
import subprocess
import time

with open("smoke.log", "w") as log:
    proc = subprocess.Popen(["bash", "run.sh", "nogui"], stdin=subprocess.PIPE, stdout=log, stderr=subprocess.STDOUT, text=True)
    try:
        deadline = time.monotonic() + 420
        while time.monotonic() < deadline:
            output = pathlib.Path("smoke.log").read_text(errors="replace")
            if proc.poll() is not None:
                raise RuntimeError(f"Server exited before readiness: {proc.returncode}")
            if 'Done (' in output and 'For help, type "help"' in output:
                proc.stdin.write("stop\n")
                proc.stdin.flush()
                if proc.wait(timeout=90) != 0:
                    raise RuntimeError("Server shutdown failed")
                break
            time.sleep(2)
        else:
            raise RuntimeError("Server startup timed out")
    finally:
        if proc.poll() is None:
            proc.terminate()
            try:
                proc.wait(timeout=15)
            except subprocess.TimeoutExpired:
                proc.kill()
                proc.wait()
        print(pathlib.Path("smoke.log").read_text(errors="replace")[-20000:])
