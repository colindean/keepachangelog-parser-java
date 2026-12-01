.PHONY: all install-system-deps prepare-output ruby rust python python-venv python-keepachangelog python-parse-changelog node go java dotnet

BUNDLE_PATH ?= $(HOME)/.cache/bundler/gems
BUNDLE_CACHE_PATH ?= $(HOME)/.cache/bundler/cache
PYTHON_VENV ?= $(HOME)/.cache/python/venv
CHANGELOG_FILE ?= $(CURDIR)/CHANGELOG.md
OUTPUT_DIR ?= $(CURDIR)/output

all: ruby rust python node go java dotnet

install-system-deps:
	xargs -r -a apt.txt sudo apt install -y
	sudo snap install --classic dotnet

prepare-output:
	mkdir -p "$(abspath $(OUTPUT_DIR))"

ruby: prepare-output
	cd ruby && export BUNDLE_PATH="$(BUNDLE_PATH)" BUNDLE_CACHE_PATH="$(BUNDLE_CACHE_PATH)" && bundle install && sh run.sh "$(abspath $(CHANGELOG_FILE))" > "$(abspath $(OUTPUT_DIR))/ruby_keepachangelog.json"

rust: prepare-output
	cd rust && cargo fetch && cargo run --quiet -- "$(abspath $(CHANGELOG_FILE))" > "$(abspath $(OUTPUT_DIR))/rust_philiprehberger-changelog.json"

python: python-keepachangelog python-parse-changelog

python-venv:
	python3 -m venv "$(PYTHON_VENV)"

python-keepachangelog: prepare-output python-venv
	cd python/keepachangelog && . "$(PYTHON_VENV)/bin/activate" && python -m pip install -r requirements.txt && python main.py "$(abspath $(CHANGELOG_FILE))" > "$(abspath $(OUTPUT_DIR))/python_keepachangelog.json"

python-parse-changelog: prepare-output python-venv
	cd python/parse-changelog && . "$(PYTHON_VENV)/bin/activate" && python -m pip install -r requirements.txt && sh run.sh "$(abspath $(CHANGELOG_FILE))" > "$(abspath $(OUTPUT_DIR))/python_parse-changelog.json"

node: prepare-output
	cd node && npm install && node index.js "$(abspath $(CHANGELOG_FILE))" > "$(abspath $(OUTPUT_DIR))/node_osteele-changelog-parser.json"

go: prepare-output
	cd go && go mod tidy && go run . "$(abspath $(CHANGELOG_FILE))" > "$(abspath $(OUTPUT_DIR))/go_changelog.json"

java: prepare-output
	cd java && ../../gradlew -q run --args='"$(abspath $(CHANGELOG_FILE))"' > "$(abspath $(OUTPUT_DIR))/java_changelog-parser.json"

dotnet: prepare-output
	cd dotnet && dotnet restore && dotnet build --no-restore && dotnet run --no-build --no-restore -- "$(abspath $(CHANGELOG_FILE))" > "$(abspath $(OUTPUT_DIR))/dotnet_keepachangelog-io.json"
