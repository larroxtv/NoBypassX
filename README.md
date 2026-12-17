# NoBypassX

An anti-swear plugin for Spigot and Paper. You decide which words are blocked, and what happens when a player uses one.

It checks chat messages and commands for any word on your list. On a match it can send the player a message, run a command (for example `warn`), or both.

NoBypassX is a fork and continuation of [NoBypass](https://github.com/Infinity470/NoBypass), which was archived by its author.

## Install

1. Put the `.jar` in your server's `plugins` folder.
2. Restart the server. A `config.yml` is generated.
3. Add your words to the `words` list and run `/nobypass` to reload.

## Commands

| Command | Description | Permission |
|:--------|:------------|:----------:|
| `/nobypass`, `/nobypassx` | Reload the config | `nobypass.reload` |

## Configuration

```yaml
# Reply to the player
messageEnable: false
message: "Please don't use inappropriate word"
command-message: "Please don't use inappropriate word in commands"

# Run a command on the server
commandEnable: false
command: "warn %player% inappropriate word"

# Blocked words
words:
  - word
  - word
```

Placeholders for `message` and `command-message`:

| Placeholder | Value |
|:------------|:------|
| `%player%` | Name of the player |
| `%adress%` | Address of the player (the spelling is the plugin's own) |
| `%displayname%` | Display name, as set by EssentialsX or a nickname plugin |
| `%level%` | Level of the player |
| `%ping%` | Ping of the player |

`command` only supports `%player%`.

## Issues

Problems or questions: [open an issue](https://github.com/larroxtv/NoBypassX/issues).
