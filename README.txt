Run from the ClubMS folder:
  javac -d out src/Main.java src/enums/*.java src/model/*.java src/storage/*.java src/ui/*.java
  java -cp out Main
src/enums   : enum files
src/model   : entity classes and Date
src/storage : object serialization code
src/ui      : GUI forms
data        : .dat files (contain one sample record each)
