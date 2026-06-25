#!/usr/bin/env python3
"""Local FTPS upload server for the Android laboratory project."""
from pathlib import Path

from pyftpdlib.authorizers import DummyAuthorizer
from pyftpdlib.handlers import TLS_FTPHandler
from pyftpdlib.servers import FTPServer

ROOT = Path(__file__).resolve().parent / "uploads"
CERT = Path(__file__).resolve().parent / "cert.pem"
ROOT.mkdir(exist_ok=True)

def main() -> None:
    authorizer = DummyAuthorizer()
    authorizer.add_user("collector", "collector", str(ROOT), perm="elradfmwMT")
    handler = TLS_FTPHandler
    handler.certfile = str(CERT)
    handler.authorizer = authorizer
    handler.tls_control_required = True
    handler.tls_data_required = True
    server = FTPServer(("0.0.0.0", 2121), handler)
    print("FTPS server listening on 0.0.0.0:2121; uploads:", ROOT)
    server.serve_forever()

if __name__ == "__main__":
    main()
