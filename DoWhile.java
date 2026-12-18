class DoWhile{
    public static void main(String[] args) {

        char ch = 'T';

        do {
            switch (ch) {
                case 'A':
                    System.out.println("Anniyan");
                    break;

                case 'B':
                    System.out.println("Baasha");
                    break;

                case 'C':
                    System.out.println("Chandramukhi");
                    break;

                case 'D':
                    System.out.println("Doctor");
                    break;

                case 'E':
                    System.out.println("Enthiran");
                    break;

                case 'F':
                    System.out.println("Friends");
                    break;

                case 'G':
                    System.out.println("Ghilli");
                    break;

                case 'H':
                    System.out.println("Hey Ram");
                    break;

                case 'I':
                    System.out.println("Indian");
                    break;

                case 'J':
                    System.out.println("Jailer");
                    break;

                case 'K':
                    System.out.println("Kaithi");
                    break;

                case 'L':
                    System.out.println("Leo");
                    break;

                case 'M':
                    System.out.println("Master");
                    break;

                case 'N':
                    System.out.println("Nayakan");
                    break;

                case 'O':
                    System.out.println("OK Kanmani");
                    break;

                case 'P':
                    System.out.println("Petta");
                    break;

                case 'Q':
                    System.out.println("Queen");
                    break;

                case 'R':
                    System.out.println("Ratsasan");
                    break;

                case 'S':
                    System.out.println("Sivaji");
                    break;

                case 'T':
                    System.out.println("Thuppakki");
                    break;

                case 'U':
                    System.out.println("Uthamaputhiran");
                    break;

                case 'V':
                    System.out.println("Vikram");
                    break;

                case 'W':
                    System.out.println("Winner");
                    break;

                case 'X':
                    System.out.println("No popular movie found");
                    break;

                case 'Y':
                    System.out.println("Yennai Arindhaal");
                    break;

                case 'Z':
                    System.out.println("Zero");
                    break;

                default:
                    System.out.println("Invalid Letter");
            }

            ch++;

        } while (ch <= 'U');
    }
}