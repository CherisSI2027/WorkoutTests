package edu.meredith.cs301.intro;

import java.lang.Comparable;

/**
 * A class to provide a static insertion sort method.
 */
public final class InsertionSort 
{

   /* Use a private constructor to disable instance creation in this class. */
   private InsertionSort() 
   { 
   }

   // DONE: write a JavaDoc comment for this method.
   /**
    * This method sorts an array in-place.
    * 
    * @param data<E> The array the method will sort.
   */
   public static <E extends Comparable<E>> void sort(E [] data) 
   {
      sort(data, data.length);
      return;
   }

   /**
    * sort beginning elements of an array in place (ascending order).
    * Use this method if the array is only partially filled.
    * The logic is based Goodrich DSAJ Code Fragment 3.2.2, but is changed to:
    * <ul>
    *   <li> Use a type parameter (generic) for the element type </li>
    *   <li> obtain the number of elements from a method parameter </li>
    * </ul>
    *
    * @param <E> array element type
    * @param data array of elements to be sorted
    * @param nElems number of elements to sort
    */
   public static <E extends Comparable<E>> void sort(E[] data, int nElems) 
   {
      int n = nElems;
      for (int k = 1; k < n; k++) 
      {                   
         E cur = data[k];                       
         int j = k; 
         while (j > 0 && data[j-1].compareTo(cur) > 0) 
         {        
           data[j] = data[j-1];                   
            j--;                                  
         }
         data[j] = cur;
      }                               
    
   }

}