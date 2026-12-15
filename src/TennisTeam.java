public class TennisTeam {
   //instance variables
   private String name;
   private String type;
   private int experience;
   private int position;
   private double height;
   private boolean win;
   private Ballard Ballard;
   
   //constructor
   public TennisTeam() {
      name = "Rafa";
      type = "Exhibition";
      experience = 0;
      position = 22;
      height = 5.6;
      win = false;
   }

   
   public TennisTeam(String name, String type, int experience, int position, double height, boolean win, Ballard Ballard) {
      this.name = name;
      this.type = type;
      this.experience = experience;
      this.position = position;
      this.height = height;
      this.win = win;
      this.Ballard = Ballard;
   }


   public TennisTeam(String name, int experience, double height, boolean win, Ballard Ballard) {
      this.name = "Joel";
      this.experience = 22;
      this.height = 5.9;
      this.win = false;
      this.Ballard = Ballard;
   }
   
   //methods
   public static void Winner() {
      //Player will win their game
      
   }
   
   public static void Fault() {
      //Player will lose their game
   }
   
   public static void newSeason() {
      //Player will gain experience
   }
   
   public static void move(String newTeam) {
      //Player will update team to newTeam
   }
   
   public static int practice() {
      //position will increase by 1
      return 0;
   }


}