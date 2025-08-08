public class SinglyLinkedList {
    Node head;
    String listName;

    public SinglyLinkedList(String name){
        //START FIX HERE
        this.listName=name; // assign name to listName of the function that's been constructed from this constructor function
        //END FIX HERE
    }

    
    public void popTail() {                    // this function will remove the last element of the list.
        //START FIX HERE
        if (isEmpty()) {
            System.out.println("ERROR");    //if list is empty, print "ERROR"
        }
        else if(head.next==null){               //if there is only one element (head.next point to null), that e;ement will be removed and head point to null.
            head=null;
        }else{
            Node current=head;                  //if list contains more that one element, we create current pointer that point to the first element as same as head pointer.
            while(current.next.next!=null){     //we must checked that the next element is not pointing to null.
                current=current.next;           //if the condition is true, set the next element to be current element for the next loop
            }                                   // when while loop is done, our current pointer will point to the second last element.
            current.next=null;                  //then, instead of pointing the last element, we will change next pointer of current's element to point to null
        }                                       // the result is our second last element will trun into last element.
        return;
        //END FIX HERE
    }
    
    public void popHead(){                      //this function will remove the first element of the list.
        //START FIX HERE
        if (isEmpty()) {                        //if list is empty, print "ERROR"
            System.out.println("ERROR");
        }
        else {
            head=head.next;                     // if head point to the first element ,point head to the second element.
        }                                       // then, the second element will be the first element.
        return;
        //END FIX HERE
    }
    
    public Node getHead(){                          // this function  will return the first element of the list
        //START FIX HERE
        if (isEmpty()) {                            //if list is empty, print "ERROR" and return a blank node that named "Empty list"
            System.out.println("ERROR");
            return new Node("Empty List!");
        }
        else {
            return head;                            // return the first element
        }
        //END FIX HERE
    }
    
    public Node getTail(){                          //  this function will return the last element of the list
        //START FIX HERE
        if (isEmpty()) {                            // if list is empty, print "ERROR" and return a blank node that named "Empty list"
            System.out.println("ERROR");
            return new Node("Empty List!");
        }
        else {                                      // create current pointer that point to first element.
            Node current=head;                      // the condition of this loop is the current element must not point to null
            while(current.next!=null){
                current=current.next;               // if the condition is true, set the next element to be current element for the next loop
            }
            return current;                         //now we have the last element, return it!
        }
        //END FIX HERE
    }
    
    public void pushHead(Node node){                // this function will insert new element as the first element  
        //START FIX HERE
        if (isEmpty()) {                            // if list is empty, that element will be the only one element(also be the first and last element).    
            head=node;                              //head point to that element
        }
        else {
            node.next=head;                         //if list is not empty, point that new element to the first element , then point head to that new element
            head=node;                              // the new element is now the first element
        }
        return;
        //END FIX HERE
    }
    
    public void pushTail(Node node) {               //this function will insert new element as the last element
        //START FIX HERE
        if (isEmpty()) {                            // if list is empty, that element will be the only one element(also be the last and first element). 
            head=node;
        }
        else {
            Node current=head;                      // create current pointer that point to the first element
            while(current.next!=null){              // the condition of this loop is the current element must not point to null
                current=current.next;               // if the condition is true, set the next element to be current element for the next loop
            }                                       //when the loop is done, current element will be the last element of the list
            current.next=node;                      //point the current element to the new element.Now, the new element is the last element
        }
        return;
        //END FIX HERE
    }

    public Node findNode(int id){                   // this function will return element with the specific ID we want.
        //START FIX HERE
        if (isEmpty()) {                            // if list is empty ,  return blank node named "Empty list" 
            return new Node("Empty List!");
        }
        else {                                      // if it is non-empty list , create current pointer that point to the first element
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
            head=head.next;                             //point head to the second element. Now, the second element become the first element
            return temp;
        }else {  
            Node current = head;                        //create current pointer and point to the first element
            while(current.next!=null){                  // the loop's condition is current element must not point to null
                if(current.next.heroId==id){            //if the next element's ID is exactly match the input ID, create temp to store element that we are going to remove
                    Node temp = current.next;
                    current.next=current.next.next;     //point current to next of next element
                    return temp;
                }
                current=current.next;                   //if ID does not match, point current to the next one, it would be current in the next loop
            }
            }
            return new Node("Hero Not Found!");    //if there is no the match ID, return blank element named "Hero Not Found"
        }
        //END FIX HERE
    
    public void addNodeAfter(Node node1, Node node2){   // this function will insert node2 after node1
        //START FIX HERE
        Node current=head;                              //create current and point to the first element
        while(current.heroId!=node1.heroId){            //loop's condition is current element's ID is not match node1's ID
            current=current.next;                       //point current to the next element
        }
        node2.next=current.next;                        //if ID is match , point node2 to the next element from current
        current.next=node2;                             //point current to node2
        return;
        //END FIX HERE
    }
    
    public void addNodeBefore(Node node1, Node node2){ // this function will insert node2 before node1
        //START FIX HERE
        if(head.heroId==node1.heroId){                  //first, we check if the first element's ID match node1's ID, if yes,
           node2.next=head;                             // set node2 to be the first element
           head=node2;
           return;
        }else{                                          // create current pointer and point to the first element
            Node current = head;                        //loop's condition is next element's ID is not match node1's ID
            while(current.next.heroId!=node1.heroId){   // if the condition is true , point to the next element 
                current=current.next;
            }
            node2.next=current.next;                    //point node2 to the next element from current
            current.next=node2;                         //point current to node2
            return; 
        }
        //END FIX HERE
    }
    
    public boolean isEmpty(){       //check if the list is empty or not
        //START FIX HERE
        return head==null;          // if head==null return 1 if not return 0 
        //END FIX HERE
    }

    public void merge(SinglyLinkedList list){   //merge two list together
        //START FIX HERE
        if (list.isEmpty()) return;             // if list input is empty, do nothing 
        Node current=head;                      // if not, create current point to the first element 
        while(current.next!=null){              //condition is next element must not be null
            current=current.next;               //if condition is true, set next element to be current
        }                                       //when loop is done, current will be the last element
        current.next=list.head;                 //then, point current to the first element of input list
        return;
        //END FIX HERE
    }

    public void printStructure(){                                       // print elements in list 
        Node nodeIndex = this.head;
        System.out.print(listName + ": head -> ");

        while (nodeIndex != null) {
            System.out.print("{" + nodeIndex.heroId + "} -> ");
            nodeIndex = nodeIndex.next;
        }

        System.out.println("null");
    }

    public Node getHighestPowerHero(){                                  //this function will return the highest power hero. If more than 1 hero got the same power, return the furthest one from the first element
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
