import json
import sys

import keepachangelog

if len(sys.argv) != 2:
    raise SystemExit("usage: python main.py <changelog-file>")

print(json.dumps(keepachangelog.to_dict(sys.argv[1])))
