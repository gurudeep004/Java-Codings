package testpack;

public class finding_indexof_target_iftarget_absent_indexit_wouldbe {
		public static void main(String[] args) {
			int nums[]= {1,3,5,6};
			int target=2;
			int index=0;
			for(int i=0;i<nums.length;i++) {
				if(nums[i]>=target) {
					index=i;
					break;
				}
				index=i+1;
			}
			System.out.print(index);
		}
}
