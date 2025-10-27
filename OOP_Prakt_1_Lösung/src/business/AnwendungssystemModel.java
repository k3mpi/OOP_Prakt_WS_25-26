package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class AnwendungssystemModel {
	
	// speichert temporaer ein Objekt vom Typ Getraenk
    private Getraenk getraenk;
    
    
   
    public void nehmeGetraenkAuf(String artikelnr, Float ekPreis, Float vkPreis, String mitAlk, String[] behaeltnisse) throws Exception{ 
    	this.getraenk = new Getraenk(artikelnr, ekPreis, vkPreis, mitAlk, behaeltnisse);
    }
  
       
    public void leseAusDatei(String typ) throws Exception {
    	if ("csv".equals(typ)){
      		BufferedReader ein = new BufferedReader(new FileReader("Getraenk.csv"));
      		String[] zeile = ein.readLine().split(";");
      		this.getraenk = new Getraenk(zeile[0], 
      			Float.parseFloat(zeile[1]), 
      			Float.parseFloat(zeile[2]), 
      			zeile[3], 
      			zeile[4].split("_"));
      			ein.close();
    	}   
	}

		
	public void schreibeBahnhoefeInCsvDatei() throws Exception{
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
