import java.util.ArrayList;
import java.util.List;
public class FindSubListExceedingTargetAverage{
List<Float> findSubListExceedingTargetAverage(List<Float> values,Float targetAverage){
double sum=0.0;
List<Float> result=new ArrayList<>();
for(Float value:values){
result.add(value);
sum+=value;
Float average=(float)(sum/result.size());
if(average>targetAverage){
break;
}
}
return result;
}
}