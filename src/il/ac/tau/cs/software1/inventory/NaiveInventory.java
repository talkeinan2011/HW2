package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] items; //an array of Collectibles (it may be larger than the number of items actually stored)
	private int stored; // an int that counts how many items are actually stored

	public NaiveInventory() {
		this.items = new Collectible[INITIAL_CAPACITY];
		this.stored = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if(this.stored == this.items.length) {
			Collectible[] newItems = new Collectible[this.items.length*2];
			for(int i = 0; i < this.stored; i++) {
				newItems[i] = this.items[i];
			}
			newItems[this.stored] = collectible;
			this.items = newItems;
		} 
		else {
			this.items[this.stored] = collectible;
		}
		this.stored++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.0f;
		for(int i = 0; i < this.stored; i++) {
			totalWeight += this.items[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return this.stored;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return this.items;
	}
}
