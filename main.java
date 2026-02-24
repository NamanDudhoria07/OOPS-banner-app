class main {
    
    public static void main(String[] args){
     String[] oopsBanner = {
            String.join(" ", "  *** ", "   *** ", " ****** ", " ***** "),
            String.join(" ", " ** **", " **  **", " **  **", "** "),
            String.join(" ", "**   **", "**   **", "**  **", "** "),
            String.join(" ", "**   **", "**   **", "**  **", "** "),
            String.join(" ", "**   **", "**   **", "****** ", "  *** "),
            String.join(" ", "**   **", "**   **", "** ", "        ** "),
            String.join(" ", "**   **", "**   **", "** ", "        ** "),
            String.join(" ", " ** ** ", " ** ** ", "** ", "        ** "),
            String.join(" ", "  *** ", "   *** ", "** ", "     ***** ")
        };

        // Loop through the array to print the banner
        for (String line : oopsBanner) {
            System.out.println(line);
        }
    }
}
