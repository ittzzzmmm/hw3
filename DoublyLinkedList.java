public class DoublyLinkedList {
    Node head;
    Node tail;
    String listName;
    
    public DoublyLinkedList(String name){
        //START FIX HERE
        this.listName=name; // assign name to listName of the function that's been constructed from this constructor function
        //END FIX HERE
    }
    
    public void popTail() {               // this function will remove the last element  of list
        //START FIX HERE
        if (isEmpty()) {                    // if list is empty, print "ERROR"
            System.out.println("ERROR");
        }
        else {
            if(tail.previous==null){head=null;tail=null;return;}    //if there is only one element in list -> set head and tail to null -> return
            else{                           // if there are more than one element , the second last element will be the last element
                tail.previous.next=null;    // set the next pointer of the second last to null , tail point to the second last -> the second last become the last one
                tail=tail.previous;     
            }
        }
        //END FIX HERE
    }
    
    public void popHead(){                      // this function will remove the first element  of list
        //START FIX HERE
        if (isEmpty()){                         //if list is empty, print "ERROR"
            System.out.println("ERROR");
        }
        else {                                  //if there is only one element in list -> set head and tail to null -> return
            if(head.next==null){head=null;tail=null;return;} // if there are more than one element, the second element will be the first element
            else{                           
                head.next.previous=null;            //set the previous pointer of the second element to null -> point tail to the second element ->  the second become the first one
                head=head.next; 
            }
        }
        //END FIX HERE
    }
    
    public Node getHead(){                          //this function will return the first element 
        //START FIX HERE
        if (isEmpty()) {                            //if list is empty -> print "ERROR"
            System.out.println("ERROR");
            return new Node("Empty List!");     // return blank node named "Empty List!"
        }
        else {                                      // if list contain elements -> return head
            return head;
        }
        //END FIX HERE
    }
    
    public Node getTail(){                               //this function will return the first element
        //START FIX HERE
        if (isEmpty()) {
            System.out.println("ERROR");               //if list is empty -> print "ERROR"
            return new Node("Empty List!");         // return blank node named "Empty List!"
        }
        else {                                          //if list contain elements -> return tail
            return tail;
        }
        //END FIX HERE
    }
    
    public void pushHead(Node node){        //this function will insert an element as the first element of list
        //START FIX HERE
        if (isEmpty()) {                    // if list is empty, that element will be the only one element(also be the first and last element)
            head=node; tail=node;           //point head and tail to node
        }
        else {                                  //if it's not empty, put node in the first element 
            head.previous=node;             //the first element's previous point to node
            node.next=head;                 //node next point to first element
            head=node;                      //head point to that node. Now, node input is the first element
        }
        //END FIX HERE
    }
    
    public void pushTail(Node node) {       //this function will insert an element as the last element of list
        //START FIX HERE
        if (isEmpty()) {                    // if list is empty, that element will be the only one element(also be the first and last element)
            head=node;tail=node;
        }
        else {                              //if it's not empty, put node in the last element
            tail.next=node;                 //last element point to node input
            node.previous=tail;             //previos of node point to last element
            tail=node;                      //last element is now node
        }
        //END FIX HERE
    }

    public Node findNode(int id){       //this function will return element with the specific ID we want.
        //START FIX HERE
        if (isEmpty()) {                //if list is empty, return blank node named "Empty List!"
            return new Node("Empty List!");
        }
        else {
            Node current=head;                      // create boolean flag and set it's value as false
            boolean flag=false;                     //the condition of the loop is current pointer must not point to null
            while(current!=null){                   //if the ID of current element is exactly match with the input ID, we will set the flag as true and break this loop
                if(current.heroId==id){
                    flag=true;
                    break;
                }
                current=current.next;               //if the ID of current element isn't match with the input ID, the next element will be the current element for the next loop
            }
            if(flag){ return current;}              // if flag is true,return current element. Otherwise, return blank node named "Hero Not Found"
            return new Node("Hero Not Found!");
        }
        //END FIX HERE
    }
    
    public Node eraseNode(int id){                      // this function will erase element with th especific ID we want 
        //START FIX HERE
        if (isEmpty()) {                                //if list is empty, print "ERROR" and return blank node named "Empty List"
            System.out.println("ERROR");
            return new Node("Empty List!");
        }else if(head.heroId==id){                      //if the first element's ID is exactly match with input ID, 
            Node temp = head;                           // create temp to store the element we are going to remove 
            if(head.next!=null){                        //if list has more than one element
                head.next.previous=null;                //point previous of the next element to  null
                head=head.next;                         //point head to next element
            }else{                                      //if there is only one element in list            
                head=head.next;                         //head and tail will point to null 
                tail=tail.next;
            }                                           
            return temp;
        }else {  
            Node current = head;                        //create current pointer and point to the first element
            while(current.next!=null){                  // the loop's condition is current element must not point to null
                if(current.next.heroId==id){            //if the next element's ID is exactly match the input ID, create temp to store element that we are going to remove
                    Node temp = current.next;           // create temp to store the element we are going to remove     
                    if(current.next.next!=null){        //if they are not the last 2 elements,
                        current.next.next.previous=current;     //point previous of next of next element to current
                        current.next=current.next.next;         //next of current point to next of the next element
                    }else{                              //if they are last 2 element
                        tail=current;                   //point tail to current
                        current.next=null;              //then, point next of current to null
                    }                                         
                    return temp;
                }
                current=current.next;                   //if ID does not match, point current to the next one, it would be current in the next loop
            }
            }
            return new Node("Hero Not Found!");    //if there is no the match ID, return blank element named "Hero Not Found"
        }
        
        //END FIX HERE
    
    public void addNodeAfter(Node node1, Node node2){
        //START FIX HERE
        Node current=head;                              //create current and point to the first element
        while(current.heroId!=node1.heroId){            //loop's condition is current element's ID is not match node1's ID
            current=current.next;                       //point current to the next element
        }                                               //if ID is match ,
        current.next.previous=node2;                    //point previous of next element(from current) to node2 
        node2.next=current.next;                        //point node2 to the next element (from current)
        current.next=node2;                             //point current to node2
        node2.previous=current;                         //point previous of node2 to current 
        return;
        //END FIX HERE
    }
    
    public void addNodeBefore(Node node1, Node node2){
        //START FIX HERE
        Node current=head;                              //create current and point to the first element
        while(current.heroId!=node1.heroId){            //loop's condition is current element's ID is not match node1's ID
            current=current.next;                       //point current to the next element
        }                                               //if ID is match ,
        current.previous.next=node2;                    //point next of the previous element(from current) to node2\
        node2.previous=current.previous;                //point previous of node2 to prevoius element
        current.previous=node2;                         //point previous element to node2
        node2.next=current;                             //point next of node2 to current

        //END FIX HERE
    }
    
    public boolean isEmpty(){       //this function check if the list is empty or not
        //START FIX HERE
        return head==null;          // if head==null return 1 if not return 0 
        //END FIX HERE
    }

    public void merge(DoublyLinkedList list){           //merge two list together
        //START FIX HERE
        if (list.isEmpty()) return;                 // if list input is empty, do nothing 
        tail.next=list.head;                        //first, we connect tail of the first list to head of the second list
        list.head.previous=tail;                    //then, we point previous of the first element from second list to tail of the first list
        tail=list.tail;                             //then, update tail

        //END FIX HERE
    }
    
    public void printStructure(){
        //START FIX HERE
        Node nodeIndex = this.head;
        System.out.print(listName + ": head <-> ");
        while (nodeIndex != null) { 
            System.out.print("{" + nodeIndex.heroId + "} <-> ");
            nodeIndex = nodeIndex.next;
        }
        System.out.println("tail");
        //END FIX HERE
    }
    
    // This may be useful for you for implementing printStructure()
    public void printStructureTailward(){ 
        Node current = tail;
        System.out.print(listName + ": tail <-> ");
        while(current != null){
            System.out.print("{" + current.heroId + "} <-> ");
            current = current.previous;
        }
        System.out.println("head");
    }
    
    public Node getHighestPowerHero(){
        //START FIX HERE
        if (isEmpty()) {                                   // if list is empty , return blank node named "Empty List!"
            return new Node("Empty List!");
        }
        else {
            if(head.next==null)return head;                 //if there is only one element, return that element
            Node current=head;                              //create current and maxPower point to first element
            Node maxPower=head;
            while(current.next!=null){                      //condition is next element is not null
                current=current.next;                       //if yes,current point to next element 
                if(current.power>=maxPower.power)maxPower=current;      //if power of current element is greater or equal to power of maxPower, maxPower will point to current
            }
            return maxPower;
        }
        //END FIX HERE
    }
}
