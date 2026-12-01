using System.Text.Json;
using System.Text.Json.Serialization;
using KeepAChangelog.IO;

if (args.Length != 1)
{
    throw new ArgumentException("Usage: Comparison <changelog-file>");
}

var changelog = Changelog.FromFile(args[0]);
var options = new JsonSerializerOptions { IncludeFields = true };
options.Converters.Add(new JsonStringEnumConverter());

Console.WriteLine(JsonSerializer.Serialize(changelog, options));
