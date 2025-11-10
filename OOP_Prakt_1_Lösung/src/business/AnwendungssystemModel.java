package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class AnwendungssystemModel {
	
	// speichert temporaer ein Objekt vom Typ Getraenk
    private Getraenk getraenk;
   
    public void nehmeGetraenkAuf(Getraenk getraenk) throws Exception{ 
    	this.getraenk = getraenk;
    }
    public void leseAusDatei(String typ) throws Exception {
        if ("csv".equals(typ)) {
            try (BufferedReader ein =
                     new BufferedReader(new FileReader("GetraenkeAusgabe.csv"))) {

                String line = ein.readLine();
                if (line == null) {
                    throw new Exception("Die CSV-Datei ist leer.");
                }

                String[] zeile = line.split(";");
                if (zeile.length < 5) {
                    throw new Exception("Zu wenige Spalten in der Zeile: " + line);
                }

                this.getraenk = new Getraenk(
                    zeile[0],
                    Float.parseFloat(zeile[1]),
                    Float.parseFloat(zeile[2]),
                    zeile[3],
                    zeile[4].split("_")   // passt jetzt zum Schreiben
                );
            }
        }
    }

       
    public void leseAusDatei_alt(String typ) throws Exception {
    	if ("csv".equals(typ)){
      		BufferedReader ein = new BufferedReader(new FileReader("GetraenkeAusgabe.csv"));
      		String[] zeile = ein.readLine().split(";");
      		this.getraenk = new Getraenk(zeile[0], 
      			Float.parseFloat(zeile[1]), 
      			Float.parseFloat(zeile[2]), 
      			zeile[3], 
      			zeile[4].split("_"));
      			ein.close();
    	}   
	}public void schreibeGetraenkeInCsvDatei() throws Exception {
	    try (BufferedWriter aus =
	             new BufferedWriter(new FileWriter("GetraenkeAusgabe.csv", true))) {
	        aus.write(this.getraenk.gibGetraenkZurueck(';'));
	        aus.newLine();
	    }
	}

		
	public void schreibeGetraenkeInCsvDatei_alt() throws Exception{
		BufferedWriter aus 
			= new BufferedWriter(new FileWriter("GetraenkeAusgabe.csv", true));
		aus.write(this.getraenk.gibGetraenkZurueck(';'));
		aus.close();
	}	    

	public Getraenk getGetraenk() {
		return getraenk;
	}

	public void setGetraenk(Getraenk getraenk) {
		this.getraenk = getraenk;
	}     
}
