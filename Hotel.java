import java.util.Objects;
public class Hotel implements Comparable<Hotel> {
   private String name;
   private int starRating;
   private double pricePerNight;
   /**
    * Full constructor.
    *
    * @param name the hotel name (no numbers will be assumed)
    * @param starRating the star rating (e.g., 3, 4, 5)
    * @param pricePerNight the price per night
    */
   public Hotel(String name, int starRating, double pricePerNight) {
       this.name = name;
       this.starRating = starRating;
       this.pricePerNight = pricePerNight;
   }
   // ----- Getters -----
   public String getName() {
       return name;
   }
   public int getStarRating() {
       return starRating;
   }
   public double getPricePerNight() {
       return pricePerNight;
   }
   // ----- Setters  -----
   public void setName(String name) {
       this.name = name;
   }
   public void setStarRating(int starRating) {
       this.starRating = starRating;
   }
   public void setPricePerNight(double pricePerNight) {
       this.pricePerNight = pricePerNight;
   }
   @Override
   public int compareTo(Hotel other) {
       // Descend by star rating (5,4,3 ect)
       int starCompare = Integer.compare(other.starRating, this.starRating);
       if (starCompare != 0) {
           return starCompare;
       }
       // Ascend alphabetically by name
       return this.name.compareToIgnoreCase(other.name);
   }
   @Override
   public boolean equals(Object o) {
       if (this == o) {
           return true;
       }
       if (o == null || getClass() != o.getClass()) {
           return false;
       }
       Hotel hotel = (Hotel) o;
       return starRating == hotel.starRating
&& Double.compare(hotel.pricePerNight, pricePerNight) == 0
&& Objects.equals(name, hotel.name);
   }
   @Override
   public int hashCode() {
       return Objects.hash(name, starRating, pricePerNight);
   }
   @Override
   public String toString() {
       return String.format("%-25s | %d stars | $%.2f/night",
               name, starRating, pricePerNight);
   }
}