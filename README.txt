A port of Notch's minicraft to the ancient Java 2 MicroEdition platform.

TODO:
game state saving/loading,
make the binary smaller,
make sure to free all resources at exit
time and test the game if its beatable already (it could be).

Demo screenshot: SCREENSHOT.PNG
(Nokia N86 with S60 running minicraft-j2me through J2ME)

Build instructions:
You have to install Sun's Java Wireless Toolkit for CLDC:
<https://www.oracle.com/java/technologies/sun-java-wireless-toolkit.html>
Open the project, hit Build and then use Project->Package->Create Package option to pack the output classes into a java archive that can be installed on your J2ME dumb phone.
---------
zielony12
