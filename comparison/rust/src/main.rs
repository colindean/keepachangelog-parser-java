use philiprehberger_changelog::Changelog;
use serde_json::json;
use std::fs;

fn main() {
    let input_path = std::env::args()
        .nth(1)
        .expect("usage: changelog-comparison <changelog-file>");
    let markdown = fs::read_to_string(input_path).expect("read changelog file");
    let changelog = Changelog::parse(&markdown).expect("parse CHANGELOG.md");
    let output = json!({
        "title": changelog.title,
        "description": changelog.description,
        "versions": changelog.versions.iter().map(|version| json!({
            "name": version.name,
            "date": version.date,
            "entries": version.entries.iter().map(|entry| json!({
                "category": entry.category.to_string(),
                "description": entry.description,
            })).collect::<Vec<_>>(),
        })).collect::<Vec<_>>(),
    });

    println!("{output}");
}
