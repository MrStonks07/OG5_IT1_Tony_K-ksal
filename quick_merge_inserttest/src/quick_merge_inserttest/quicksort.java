package quick_merge_inserttest;

public class quicksort {

	public static void main(String[] args) {
		long[] zahlen = { 5, 4, 2, 7, 8, 9, 3, 1 };

		System.out.println("Vorher:  " + java.util.Arrays.toString(zahlen));

		quicksort sorter = new quicksort();
		sorter.sortiere(zahlen);

		System.out.println("Nachher: " + java.util.Arrays.toString(zahlen));
	}
	
	public void sortiere(long[] zahlen) {
		quicksort(zahlen, 0, zahlen.length-1); // 5 zu 0 gemacht
	}

	private void quicksort(long[] zahlen, int links, int rechts) {
		if (links < rechts) { // von == zu =< gewechselt
			int pivot = partition(zahlen, links, rechts);
			quicksort(zahlen, links, pivot);
			quicksort(zahlen, pivot + 1, rechts);
		}
	}

	private int partition(long[] zahlen, int links, int rechts) {
		long pivot = zahlen[(links + rechts) / 2];
		int l = links - 1; // links – 1 zu links + 1 gemacht
		int r = rechts + 1;
		while (l < r) { // von l > r zu l < r umgeschriebe
			do{
				l++;	//l—- zu l++ geändert
			}while (zahlen[l] < pivot);
			do{
				r--;
			}while (zahlen[r] > pivot);
				
			if (l < r) {
				long tmp = zahlen[l];
				zahlen[l] = zahlen[r]; // r mit l gewechselt
				zahlen[r] = tmp;
			}
		}
		return r;
	}

}
