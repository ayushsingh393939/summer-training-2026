class MyThreaddd extends MyThreadd{
    public void run()
    {
        System.out.println("Thread is running");
    }
    public static void main(String[] args)
    {
      MyThreaddd mt = new MyThreaddd();
      mt.start();
      mt.start(); //this will not work here as thread run only once  
    }
}