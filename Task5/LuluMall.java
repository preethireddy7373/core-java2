class LuluMall{

static String shopNames[]={"H&M","Zudio","Manyavar"};

public static void getShopNames() {
System.out.println("getShopNames invoked");

for(String shopName: shopNames){
	System.out.println(shopName);
	}
	System.out.println("end of getShopNames");
}
}