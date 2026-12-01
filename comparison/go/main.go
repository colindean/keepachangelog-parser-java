package main

import (
	"encoding/json"
	"log"
	"os"
	"time"

	"github.com/git-pkgs/changelog"
)

type release struct {
	Version string     `json:"version"`
	Date    *time.Time `json:"date"`
	Content string     `json:"content"`
}

func main() {
	if len(os.Args) != 2 {
		log.Fatalf("usage: %s <changelog-file>", os.Args[0])
	}

	parser, err := changelog.ParseFile(os.Args[1])
	if err != nil {
		log.Fatal(err)
	}

	releases := make([]release, 0)
	for _, version := range parser.Versions() {
		entry, ok := parser.Entry(version)
		if !ok {
			log.Fatalf("missing parsed entry for version %q", version)
		}
		releases = append(releases, release{
			Version: version,
			Date:    entry.Date,
			Content: entry.Content,
		})
	}

	if err := json.NewEncoder(os.Stdout).Encode(releases); err != nil {
		log.Fatal(err)
	}
}
