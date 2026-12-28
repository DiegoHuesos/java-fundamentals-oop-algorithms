# Conecta4

A two-player Java Swing game played on a six-row, seven-column board. Enter both player names under **Registrar**, click **Jugar**, and take turns selecting a numbered column. Connect four marks in a row to win. Click **Reiniciar** to start again.

## Run locally

Open the project in Eclipse and run `MainConecta4`, or use PowerShell from this folder with a JDK installed.

```powershell
New-Item -ItemType Directory -Force build | Out-Null
$sources = Get-ChildItem -LiteralPath src -Filter '*.java' -File | Where-Object { -not $_.Name.StartsWith('.') }
javac -encoding UTF-8 -d build $sources.FullName
java -cp build MainConecta4
```

## Screenshots

### Before the first move

![Empty board with seven column buttons and two player registration fields](screenshots/empty-board.png)

### A horizontal win

Player two connects four X marks along the bottom row, from column 2 through column 5.

![Four X marks across the bottom row with the message “Ganaste la partida: j2”](screenshots/player-two-wins.png)
