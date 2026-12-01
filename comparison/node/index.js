import parseChangeLog from "@osteele/changelog-parser";

const filePath = process.argv[2];
if (!filePath) {
  throw new Error("Usage: node index.js <changelog-file>");
}

console.log(JSON.stringify(parseChangeLog({ filePath })));
