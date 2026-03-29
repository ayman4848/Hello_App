class main{
    public static void main(String[] args){
        if(args.length == 0){
            System.out.println("Hello, world");
        }
        else{
            String name = String.join(", ", args);
            System.out.println("Hello," +name);
        }
        
    }
}