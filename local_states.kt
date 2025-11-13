/** Derived State Of **/

val lazyListState = rememberLazyListState()  // lets take this as common dynamic value for every changes

/** LaunchEffect **/
val isScrolledPastFirstItem = remember { mutableStateOf(false) }

LaunchedEffect(lazyListState.firstItemVisibleIndex){
  val new_index = lazyListState.firstItemVisibleIndex > 0
  if(isScrolledPastFirstItem != new_index) isScrolledPastFirstItem = new_index
}

/** Working **/

/** list has index of total 3 
 *  so on each time the index changes from 0 to 6
 *  at index = 0 it is false
 *  at index = 1 it is true, this triggers recomposition
 *  at index = 2 it is true, this re triggers recomposition
 *  at index = 3 it is true, this re triggers recomposition
 * **/

 // So recomposition is happening everytime even after the state is true at index = 1
 // to prevent that recomposition
 
/** derivedStateOf **/

val scroll = remember {
  derivedStateOf(
    lazyListState.firstItemVisibleIndex > 0
  )
}

/**
 *  this recalculates everytime like mutableStateOf
 *  but here the catch
 *  at index = 0, it is false and check the prev state as default and current is false, so recomposition happen
 *  ar index = 1, it is true and check "prev state value is false" but "now it is true" then recomposition happens
 *  at index = 2, it is true and check the prev state value is true and current also true so no changes happend in state so no recomposition
 *
 * **/
