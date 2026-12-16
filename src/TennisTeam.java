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
   public static void getName() {
      //Player will win their game
      
   }
   
   public static void setName() {
      //Player will lose their game
   }
   
   public static void setType() {
      //Player will gain experience
   }
   
   public static void getType() {
      //Player will update team to newTeam
   }
   
   public static int setExperience() {
      //position will increase by 1
      return 0;
   }
   
   public static void getExperience() {
      //Player will update team to newTeam
   }
   
   public static int setPosition() {
      //position will increase by 1
      return 0;
   }

   public static void getPosition() {
      //Player will update team to newTeam
   }
   
   public static int setHeight() {
      //position will increase by 1
      return 0;
   }
   
   public static void getHeight() {
      //Player will update team to newTeam
   }
   
   public static int setWin() {
      //position will increase by 1
      return 0;
   }

   public static void isWin() {
      //Player will update team to newTeam
   }
   
   public static int setBallard() {
      //position will increase by 1
      return 0;
   }

   public static void getBallard() {
      //Player will update team to newTeam
   }

}