# Die OpenVario-Firmware aktualisieren

Diese Anleitung beschreibt, wie ein neues Firmware-Image (das aus diesem
Repository gebaute SD-Karten-Image) auf ein OpenVario kommt und welcher
der vier Wege für das eigene Gerät passt. Sie gehört zum Image selbst und
liegt neben den Rezepten, damit sie sich mit ihnen ändert; die
Release-Seiten verweisen hierher.

Die Kurzfassung: Ein OpenVario mit Firmware 3.24 oder neuer, die
OpenSoar 7.44.24 oder neuer mitbringt, und Internetverbindung
aktualisiert sich aus OpenSoar heraus mit wenigen Berührungen, behält
alle Daten und braucht weder PC noch USB-Stick. Alles Weitere in diesem
Dokument ist für Geräte, die noch nicht so weit sind.

## Was ein Firmware-Image ist und was ein Upgrade behält

Die SD-Karte eines OpenVario hat drei Partitionen. Partition 1 enthält
Bootloader und Kernel, Partition 2 das Linux-System mit XCSoar und
OpenSoar, und Partition 3, die Datenpartition, alles, was man selbst
erzeugt oder einstellt: Flugdateien, Karten, Profile, Wegpunkte, die
Datenordner von OpenSoar und XCSoar, heruntergeladene Firmware-Images und
den gesicherten Systemzustand. Ein Firmware-Image
(`OV-<Version>-CB2-<Display>.img.gz`) enthält nur die Partitionen 1
und 2. Ein Upgrade schreibt diese beiden und lässt Partition 3
unangetastet, die Daten bleiben also erhalten. Die Systemeinstellungen,
die auf Partition 1 und 2 liegen, werden vor dem Schreiben gesichert und
danach zurückgespielt: Display-Ausrichtung und -Helligkeit, das Programm,
das nach dem Start läuft (OpenSoar oder XCSoar), SSH an oder aus, die
WLAN-Konfiguration, die Touchscreen-Kalibrierung sowie die Konfiguration
von sensord und variod.

Firmware aus der Zeit vor der Datenpartition (OpenVario-Images von 2019
und früher wie 17119 oder 20xxx sowie Images aus dem Upstream-Repository
Openvario/meta-openvario) hält ihre Daten auf Partition 2. Bei einem
solchen Gerät legt das erste Upgrade auf diese Firmware die
Datenpartition an und verschiebt die Daten dorthin, siehe Weg 2.

## Welches Image das richtige ist

Das Image muss zum Display des OpenVario passen. Der Image-Name trägt
den Display-Typ; derselbe Name steht in OpenSoar unter Konfiguration >
System > OpenVario im Feld „Firmware“ und im Shell-Menü unter
„System info“.

| Display                 | Namensteil | Alter Maschinenname     |
|-------------------------|------------|-------------------------|
| 7" CH070                | CH70       | openvario-7-CH070       |
| 7" PQ070                | PQ70       | openvario-7-PQ070       |
| 5,7" LVDS               | CH57       | openvario-57-lvds       |
| 4,3" RGB                | AM43       | openvario-43-rgb        |
| 7" CH070, DS2-Platine   | CH70s      | openvario-7-CH070-DS2   |
| 7" AM070, DS2-Platine   | AM70s      | openvario-7-AM070-DS2   |
| 5,7" LVDS, DS2-Platine  | CH57s      | openvario-57-lvds-DS2   |
| HDMI                    | HDMI       | -                       |

„DS2“ ist die Adapterplatine von Daniel Smolka. Ein Upgrade auf das Image
eines anderen Display-Typs ist möglich, wird aber nicht unterstützt;
Touch-Kalibrierung und Display-Einstellungen sind danach neu zu machen.

## Weg 4: Update aus OpenSoar heraus über das Internet

Das ist ab jetzt der normale Weg. Voraussetzung sind Firmware 3.24 oder
neuer, die OpenSoar 7.44.24 oder neuer mitbringt, und eine
Netzverbindung: WLAN zu einem Hotspot (das Handy reicht) oder ein
Ethernet-Kabel. Der Download hat etwa 70 MB.

1. In OpenSoar die Konfiguration öffnen (Konfiguration > System >
   OpenVario). Das Feld „Firmware“ zeigt das Image, das auf dem Gerät
   läuft. Darauf tippen.
2. Der Dialog „Firmware aktualisieren“ listet die Images, die schon auf
   dem Gerät und auf einem eingesteckten USB-Stick liegen. Auf
   „Download“ tippen.
3. Die nächste Liste zeigt die im OpenSoar-Repository verfügbaren
   Images. Angezeigt werden nur die für das eigene Display; „Alle
   anzeigen“ listet auch die anderen. Gewünschte Version wählen und
   „Download“ tippen.
4. Ist der Download fertig, fragt OpenSoar in einem Fenster „Firmware
   aktualisieren“: „Firmware aktualisieren auf <Image>?“. Mit „OK“
   beginnt das Upgrade sofort. „Abbrechen“ führt zurück zur Liste der
   Images auf dem Gerät; dort steht das geladene Image und lässt sich
   später mit „Auswählen“ starten.
5. OpenSoar beendet sich, das Upgrade-Skript übernimmt den Bildschirm.
   Es sichert die Systemeinstellungen, schreibt Partition 1 und 2,
   spielt die Einstellungen zurück und startet neu. Die Abfragen laufen
   über Timer von selbst durch, das Gerät kann also allein gelassen
   werden. Nach dem Neustart läuft OpenSoar mit der neuen Firmware, mit
   allen Daten und Einstellungen.

Heruntergeladene Images bleiben in `data/download` auf der
Datenpartition und können aus derselben Liste gelöscht werden
(„Löschen“), wenn sie nicht mehr gebraucht werden. Welches Repository
das Gerät liest, steht in den Einstellungen der OpenSoar-Dateiverwaltung;
Images und Repository-Datei werden mit jedem Release veröffentlicht.

## Weg 3: Update aus OpenSoar heraus, Image vom USB-Stick

Für Firmware ab etwa 3.2.20 (Ende 2023) mit OpenSoar 7.43 oder neuer,
ohne Netzverbindung.

1. Das Image für das eigene Display (`OV-<Version>-CB2-<Display>.img.gz`)
   am PC von der Release-Seite laden.
2. Auf einen USB-Stick in den Ordner `openvario/images/` kopieren. Der
   Stick darf andere Dateien enthalten, er muss nicht leer sein.
3. Stick ins OpenVario stecken, direkt und nicht über einen Hub, und
   ohne zweiten Stick.
4. In OpenSoar Konfiguration > System > OpenVario öffnen (bei 7.43:
   Konfiguration > OpenVario > System) und „Firmware aktualisieren“
   antippen (ab 7.44 das Feld „Firmware“).
5. Das Image vom Stick auswählen und bestätigen. Der Rest läuft wie bei
   Weg 4.

Statt auf den Stick kann das Image auch nach `data/images` auf der
Datenpartition gelegt werden, zum Beispiel per SFTP vom PC; der Dialog
listet auch diesen Ordner.

## Weg 2: Update aus der Shell mit vorbereitetem USB-Stick

Für Geräte, die das Obige nicht können: Firmware älter als 3.2.20,
Firmware aus dem Upstream-Repository, Geräte, die XCSoar statt OpenSoar
starten, oder ein Gerät, dessen OpenSoar nicht mehr startet. Dieser Weg
funktioniert auch auf jeder neueren Firmware und ist damit der
Rückfallweg, wenn etwas anderes scheitert.

1. Das Upgrade-Paket für das eigene Display,
   `Upgrade-OV-<Display>-v<Version>.zip`, von der Release-Seite laden.
2. In das Wurzelverzeichnis eines USB-Sticks entpacken. Der Stick enthält
   dann `fw-upgrade.sh` und einen Ordner `openvario` mit
   `update-system-config.sh`, `images/<Image>.img.gz` und
   `images/<Display>/` mit den Recovery-Dateien. Andere Dateien auf dem
   Stick stören nicht.
3. Stick ins OpenVario stecken (direkt, kein Hub, kein zweiter Stick).
4. In die Linux-Shell: im OpenVario-Menü „Exit to shell“ wählen oder
   per SSH anmelden, falls aktiviert. Bei sehr alter Firmware muss der
   Stick eventuell erst von Hand eingehängt werden:
   `mount /dev/sda1 /usb`.
5. Das Upgrade-Skript vom Stick starten:

       sudo /usb/usbstick/fw-upgrade.sh

   (bei alter Firmware, die den Stick unter `/usb` einhängt, lautet der
   Pfad `/usb/fw-upgrade.sh`; auf Firmware, die als root läuft, ist
   `sudo` unnötig und schadet nicht).
6. Image auswählen und das Skript laufen lassen. Es sichert die
   Einstellungen, die es findet, schreibt die Firmware, legt die
   Datenpartition an, falls die Karte noch keine hat, und verschiebt
   die Datenordner von XCSoar und OpenSoar dorthin, spielt die
   Einstellungen zurück und startet neu. Die Timer durchlaufen lassen.

Auf Firmware, die bereits eine Datenpartition hat, behält dieser Weg die
Daten genau wie Weg 3 und 4. Auf Firmware ohne Datenpartition hat das
Verschieben in allen getesteten Fällen funktioniert, aber das Gerät ist
vor dem Lauf in unbekanntem Zustand; wer auf seine Daten angewiesen ist,
kopiert den Datenordner vorher auf den PC. Die alten Firmware-Namen
(17119, 20xxx) und die alten Maschinennamen in der Tabelle oben
bezeichnen dieselbe Hardware; passen muss der Image-Name.

## Weg 1: eine neue SD-Karte schreiben

Das ursprüngliche Verfahren, weiterhin nötig für ein neues Gerät, eine
neue SD-Karte oder eine Karte mit defekten Partitionen. Es beschreibt die
ganze Karte und behält nichts, bei einem Gerät in Benutzung müssen die
Daten also vorher gesichert werden.

1. Falls das Gerät Daten enthält: den Datenordner von XCSoar oder
   OpenSoar und alles sonst Gewünschte auf einen PC sichern, per SFTP
   oder per Kopie auf einen USB-Stick aus dem Shell-Menü.
2. Das Image für das eigene Display (`OV-<Version>-CB2-<Display>.img.gz`)
   von der Release-Seite laden.
3. Mit einem Image-Schreiber wie balenaEtcher oder Raspberry Pi Imager
   auf die SD-Karte schreiben (beide nehmen die `.img.gz` direkt) oder
   unter Linux mit
   `zcat OV-....img.gz | sudo dd of=/dev/sdX bs=4M status=progress`,
   wobei `/dev/sdX` die Karte ist, nicht eine ihrer Partitionen.
4. Karte ins OpenVario stecken und starten. Beim ersten Start wird die
   Datenpartition in Kartengröße angelegt; das dauert einen Moment.
5. Die gesicherten Daten in den Datenordner zurückkopieren, dann
   Display-Ausrichtung und -Helligkeit, Startprogramm und
   Touch-Kalibrierung unter Konfiguration > System > OpenVario prüfen.

Eine zweite Karte für das neue Image, die alte bleibt wie sie ist, macht
den Rückweg einfach.

## Wenn etwas schiefgeht

Das Upgrade schreibt nur Partition 1 und 2, die Datenpartition ist bei
den Wegen 2 bis 4 nicht gefährdet. Startet das Gerät nach einem Upgrade
nicht, bringt Weg 2 vom USB-Stick mit einem bekannt guten Image es
zurück; ist die Karte selbst beschädigt, Weg 1. Das Upgrade-Skript
protokolliert nach `start-debug-1.log` im Home-Verzeichnis; das ist das
Erste, was man sich ansieht, wenn man um Hilfe bittet.

Ein Gerät ohne Datenpartition, das über Weg 2 aktualisiert wurde und
danach einen leeren Datenordner zeigt, hat die alten Daten noch im alten
Partition-2-Abbild auf Stick oder PC; das Verschieben löscht nichts.

Geplant: Ein Gerät, das über Weg 4 aktualisiert, bekommt beim Start ein
neueres Image angeboten, sobald eines im Repository liegt.
