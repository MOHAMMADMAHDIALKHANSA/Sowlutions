public class NameConvertor {
    public String toCamelCase(String str) {
        //make sure all letters are lower case to format them correctly
        str=str.toLowerCase();
        //splitting on _ or space
        String[] arr = str.split("[_ ]");
        StringBuilder sb = new StringBuilder();
        String finalStr="";
        //concatenating the string in the needed format with skipping the capitalization
        // of the first word and capitalizing the second and so on
        for (int i=0; i<arr.length;i++) {
            if(i%2!=0) {
                finalStr = finalStr + arr[i].substring(0, 1).toUpperCase() + arr[i].substring(1);
                ;
            }
            else{
                finalStr = arr[i];
            }
        }
        return finalStr;
    }
    public String toPascalCase(String str) {
        str=str.toLowerCase();
        String[] arr = str.split("[_ ]");
        String finalStr="";
        //concatenating the string in the needed format with capitalizing the first letter in every word
        for (String s : arr) {
            finalStr= finalStr+s.substring(0, 1).toUpperCase() + s.substring(1);;
        }
        return finalStr;
    }
    public String toKebabCase(String str) {
        str=str.toLowerCase();
        String[] arr = str.split("[_ ]");
        StringBuilder sb = new StringBuilder();
        for (String s : arr) {
            sb.append(s);
            if(!s.equals(arr[arr.length-1])) {
                sb.append("-");
            }
        }
        return sb.toString();
    }
    public String toSnakeCase(String str) {
        str=str.toLowerCase();
        String[] arr = str.split("[_ ]");

        StringBuilder sb = new StringBuilder();
        for (String s : arr) {
            sb.append(s);
            if(!s.equals(arr[arr.length-1])) {
                sb.append("_");
            }
        }
        return sb.toString();
    }
    public void  main(String[] args) {
        NameConvertor convertor = new NameConvertor();
        System.out.print("Camel Case:      ");
        System.out.println(convertor.toCamelCase("hello_word"));
        System.out.print("Pascal Case:     ");
        System.out.println(convertor.toPascalCase("hello_word"));
        System.out.print("Kebab Case:    ");
        System.out.println(convertor.toKebabCase("hello word"));
        System.out.print("Snake Case:    ");
        System.out.println(convertor.toSnakeCase("hello word"));
    }
}
