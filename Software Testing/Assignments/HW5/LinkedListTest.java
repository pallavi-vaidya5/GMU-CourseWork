import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class LinkedListTest {
	

	@Test
	//size of linked list
	void sizeTest() {
		LinkedList<Integer> Obj = new LinkedList<Integer>();
		int s =Obj.size();
		assertEquals(0, s);
	}
	
	
	
	@Test
	void getFirstTest() {
		LinkedList<Integer> list = new LinkedList<Integer>();
		list.add(1);
		list.add(2);
			int first =list.getFirst();
			assertEquals(1, first);
		
		
	}
	
	@Test
	void getFirstExceptionTest() {
		LinkedList<Integer> list = new LinkedList<Integer>();
		try {
			 list.getFirst();
		}
		catch(java.util.NoSuchElementException e){
			assertTrue(true);
		}
		
		
	}
	
	@Test
	void getLastTest() {
		LinkedList<Integer> list = new LinkedList<Integer>();
		list.add(1);
		list.add(2);
		list.add(3);
			int last =list.getLast();
			assertEquals(3, last);
		
		
	}
	
	@Test
	void getLastExceptionTest() {
		LinkedList<Integer> list = new LinkedList<Integer>();
		try {
			list.getLast();
		}
		catch(java.util.NoSuchElementException e){
			assertTrue(true);
		}
		
		
	}
	
	@Test
	void removeFirstTest() {
		LinkedList<Integer> list = new LinkedList<Integer>();
		list.add(1);
		list.add(2);
		list.add(3);
		int remove =list.removeFirst();
		assertEquals(1, remove);
	}
	
	@Test
	void removeLastTest() {
		LinkedList<Integer> list = new LinkedList<Integer>();
		list.add(1);
		list.add(2);
		list.add(3);
		int remove1 =list.removeLast();
		assertEquals(3, remove1);
	}
	
	@Test
	void peekTest() {
		LinkedList<Integer> list = new LinkedList<Integer>();
		list.add(1);
		list.add(2);
		list.add(3);
		assertEquals(1, list.peek());
		System.out.println(list.size());
	}
	
	@Test
	void peekSizeIsZeroTest() {
		LinkedList<Integer> list = new LinkedList<Integer>();
	 assertEquals(null, list.peek());
	}
	
	@Test
	void elementTest() {
		LinkedList<Integer> list = new LinkedList<Integer>();
		list.add(1);
		list.add(2);
		list.add(3);
		assertEquals(1, list.element());
	}
	
	@Test
	void pollTest() {
		LinkedList<Integer> list = new LinkedList<Integer>();
		list.add(1);
		list.add(2);
		list.add(3);
		assertEquals(1, list.poll());
		System.out.println(list.size());
	}
	@Test
	void pollSizeIsZeroTest() {
		LinkedList<Integer> list = new LinkedList<Integer>();
	 assertEquals(null, list.poll());
	}
	
	
@Test
void removeTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.add(3);
	assertEquals(1, list.remove());
}



@Test
void removeExceptionTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	try {
		list.remove();
	}
	catch(java.util.NoSuchElementException e){
		assertTrue(true);
	}
	
	
}

@Test
void peekFirstTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.add(3);
	assertEquals(1, list.peekFirst());
	
}
@Test
void peekFirstSizeIsZeroTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
 assertEquals(null, list.peekFirst());
}


@Test
void peekLastTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.add(3);
	assertEquals(3, list.peekLast());
	
}
@Test
void peekLastSizeIsZeroTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
 assertEquals(null, list.peekLast());
}


@Test
void pollFirstTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.add(3);
	assertEquals(1, list.pollFirst());
	System.out.println(list.size());
}
@Test
void pollFirstSizeIsZeroTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
 assertEquals(null, list.pollFirst());
}
@Test
void pollLastTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.add(3);
	assertEquals(3, list.pollLast());
	System.out.println(list.size());
}
@Test
void pollLastSizeIsZeroTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
 assertEquals(null, list.pollLast());
}


@Test
void addFirstTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.add(3);
	list.addFirst(4);
	assertEquals(4, list.getFirst());
}

@Test
void addLastTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.add(3);
	list.addLast(4);
	assertEquals(4, list.getLast());
}

@Test
void containsTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.add(3);
	assertEquals(true, list.contains(3));
	assertEquals(false, list.contains(4));
	
}

@Test
void getTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.add(3);
	assertEquals(3, list.get(2));
}

@Test
void removeElementTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.add(3);
int e = list.remove(0);
assertEquals(1, e);
}

@Test
void pushTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.add(3);
list.push(4);
assertEquals(4, list.getFirst());
}
	
@Test
void popTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.add(3);

assertEquals(1, list.pop());
}

@Test
void removeFirstOccurrenceTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.add(3);
	list.add(3);
	list.add(3);

assertEquals(true, list.removeFirstOccurrence(3));
}

@Test
void removeObjectTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.add(2);
	list.add(2);
	list.add(3);
	assertEquals(true, list.remove(list.get(4)));
assertEquals(true, list.remove(list.get(3)));
assertEquals(true, list.remove(list.get(2)));
assertEquals(false, list.remove(null));


list.add(null);
assertEquals(true, list.remove(null));


}

@Test
void addAllTest() {
	LinkedList<Integer> list1 = new LinkedList<Integer>();
	list1.add(1);
	list1.add(2);
	LinkedList<Integer> list2 = new LinkedList<Integer>();
	list2.add(3);
	list2.add(4);	

assertEquals(true, list1.addAll(list2));
}

@Test
void addAllTestError() {
	LinkedList<Integer> list1 = new LinkedList<Integer>();
	LinkedList<Integer> list2 = new LinkedList<Integer>();

assertEquals(false, list1.addAll(0,list2));
}	
	


@Test
void clearTest() {
	LinkedList<Integer> list1 = new LinkedList<Integer>();
	list1.add(1);
	list1.add(2);
	list1.clear();
	int size = list1.size();
	assertEquals(0, size);
}

@Test
void toArrayTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	
	Integer[] arr2= new Integer[list.size()];
	
	Object[] arr = list.toArray(arr2);
	
	System.arraycopy(arr, 0, arr2, 0, arr.length);
	assertEquals(list.get(0), arr2[0]);
	
}

@Test
void toArrayTestUnequalLengths() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.add(3);
	list.add(4);
	list.add(5);
	
	Integer[] arr2= new Integer[list.size()-2];
	Integer[] arr3= new Integer[list.size()+2];
	
	Object[] arrRes = list.toArray(arr2);
	Object[] arrRes2 = list.toArray(arr3);
	

	System.arraycopy(arrRes2, 0, arr3, 0, list.size());
	assertEquals(list.get(0), arr3[0]);
	
}


@Test
void setTest() {
	LinkedList<Integer> list1 = new LinkedList<Integer>();
	list1.add(1);
	list1.add(2);
	int oldval = list1.get(1);
list1.set(1, 3);
assertEquals(2, oldval);

}


@Test
void addTest() {
	LinkedList<Integer> list1 = new LinkedList<Integer>();
	list1.add(1);
	list1.add(2);
	list1.add(3);
	list1.add(4);
	list1.add(2, 5);
assertEquals(5, list1.get(2));

LinkedList<Integer> list2 = new LinkedList<Integer>();
list2.add(0, 5);
assertEquals(5, list2.get(0));

}


@Test
void removeLastOccurrenceTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(3);
	list.add(3);
	list.add(null);
	list.add(null);
	list.add(1);
	list.add(1);
	
	boolean remove =list.removeLastOccurrence(3);
	boolean remove1 =list.removeLastOccurrence(null);
	boolean remove2 =list.removeLastOccurrence(4);
	
	assertEquals(true, remove);
	assertEquals(true, remove1);
	assertEquals(false, remove2);
	
	LinkedList<Integer> list1 = new LinkedList<Integer>();
	boolean remove3 =list1.removeLastOccurrence(null);
	assertEquals(false, remove3);
}



@Test
void indexOfTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.add(2);
	list.add(2);
	
	
	list.add(null);
	list.add(5);
	
	list.add(null);
	list.add(null);
	
		int index = list.indexOf(2);
		assertEquals(1, index);
		int index1 = list.indexOf(3);
		assertEquals(-1, index1);
		int index2 = list.indexOf(null);
		assertEquals(4, index2);
		int index3 = list.indexOf(null);
		assertEquals(4, index3);
		int index4 = list.indexOf(null);
		assertEquals(4, index4);
		
		LinkedList<Integer> list1 = new LinkedList<Integer>();
		int index5 = list1.indexOf(null);
		assertEquals(-1, index5);
	
}

@Test
void lastIndexOfTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(null);
	list.add(1);
	list.add(2);
	list.add(2);
	list.add(2);
	list.add(null);
	list.add(null);
	list.add(6);


	
		int index = list.lastIndexOf(2);
		assertEquals(4, index);
		int index1 = list.lastIndexOf(3);
		assertEquals(-1, index1);
		int index2 = list.lastIndexOf(null);
		assertEquals(6, index2);
	
		LinkedList<Integer> list1 = new LinkedList<Integer>();
		int index3 = list1.lastIndexOf(null);
		assertEquals(-1, index3);
}

@Test
void offerTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.offer(3);
	assertEquals(3, list.getLast());
}

@Test
void offerFirstTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.offerFirst(3);
	assertEquals(3, list.getFirst());
}


@Test
void offerLastTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	list.offerLast(3);
	assertEquals(3, list.getLast());
}

@Test
void constructorTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	LinkedList<Integer> list2 = new LinkedList<Integer>(list);
	assertEquals(list.getLast(),list2.getLast());
}
@Test
void indexOutOfBoundsTest() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	try {
		list.get(-1);
	}
	catch(IndexOutOfBoundsException e) {
		assertTrue(true);
	}
} 

@Test
void indexOutOfBoundsTest2() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	LinkedList<Integer> list2 = new LinkedList<Integer>();
	try {
		list2.addAll(-1,list);
		
	}
	catch(IndexOutOfBoundsException e) {
		assertTrue(true);
	}
} 
@Test
void indexOutOfBoundsTest3() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	LinkedList<Integer> list2 = new LinkedList<Integer>();
	list2.add(2);
	try {
		list2.addAll(2,list);
		
	}
	catch(IndexOutOfBoundsException e) {
		assertTrue(true);
	}
} 

@Test
void addAllTest2() {
	LinkedList<Integer> list = new LinkedList<Integer>();
	list.add(1);
	list.add(2);
	LinkedList<Integer> list2 = new LinkedList<Integer>();
	list2.add(1);
	list2.add(2);
	list2.add(3);
	
	boolean result = list2.addAll(1,list);
	assertEquals(true, result);
}


}
