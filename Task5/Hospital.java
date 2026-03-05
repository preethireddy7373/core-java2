class Hospital
{
	static String doctorNames[] ={"Preethi","Nayana","Pinku","Shriku"};
	public static void getDoctorNames()
	{   
	System.out.println("getDoctorName invoked : ");
	for(String doctorName : doctorNames){
		System.out.println(doctorName);
	}
	System.out.println("end of the getDoctorName");
}
}
