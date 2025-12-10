public void PrimeNumlist()
{ boolean prime=true;
    System.out.println("Enter the value of N:");
    N=sc.nextInt();
    for(int i=2; i<N; i++)
    {
        prime=(N%i!=0);
        System.out.print("Prime numbers: "+prime);
        break;

    }

    System.out.println();
}
public static void main(String[] args) {
    PrimeNumber pn = new PrimeNumber();
    pn.primNum();
    pn.primeNumlist();

}
