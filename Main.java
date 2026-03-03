class main {
    
    public static void main(String[] args){
     String[] oopsBannerLines = {
            String.join("", "  *** ", "    *** ", "   ****** ", "  ***** "),
            String.join("", "**   ** ", "**   ** "," **  ** ", " ** "),
            String.join("", "**   **", " **   **", "  **  ** ", "** "),
            String.join("", "**   **", " **   **", "  **  ** ", "** "),
            String.join("", "**   **", " **   **", "  ****** ", "  *** "),
            String.join("", "**   **", " **   **", "  ** ", "         ** "),
            String.join("", "**   **", " **   **", "  ** ", "         ** "),
            String.join("", "**   ** ", "**   ** "," ** ", "         ** "),
            String.join("", "  *** ", "    *** ",  "   ** ", "     ***** ")
        };

        // 4: Enhanced For Loop
        for (String line : oopsBannerLines) {
            System.out.println(line);
        }
    }
}
      

    

