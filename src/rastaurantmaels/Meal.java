
package rastaurantmaels;

public class Meal {
    
 private int code;
 private int count;
 private float price;
 private String name;
 public Meal(int code,int count,float price,String name){
     this.code=code;
     this.count=count;
     this.price=price;
     this.name=name;
 }
 public void setcode(int code){
     this.code=code;
 }
 public void setcount(int count){
     this.count=count;
 }
 public void setprice(float price){
  this.price=price;
 }
 public void setname(String name){
    this.name=name;
 }
 public int getcode(){
  return this.code;   
 }
 public int getcount(){
  return this.count;   
 }
 public float getprice(){
     return this.price;
 }
 public String getname (){
  return this.name;
 }
}
