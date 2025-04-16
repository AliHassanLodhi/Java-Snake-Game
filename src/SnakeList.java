
    class node{
        Position value;
        node next;
        node prev;
        node (Position pos){
            value = pos;
            next = null;
            prev = null;
        }
    }

    class Position{
        int x;
        int y;
        Position(int x, int y){
            this.x = x;
            this.y = y;
        }
    }

    public class SnakeList {
        node head;
        node tail;
        public void AddBeginning(Position pos){
            node newNode = new node(pos);
            if (head == null){
                head = newNode;
                tail = newNode;
                return;
            }
            newNode.next = head;
            head.prev = newNode;
            head = newNode;

        }

        public void RemoveEnd(){
            if(tail == null){
                return;
            } else if ( head == tail){
                head = null;
                tail = null;
            } else {
                tail = tail.prev;
                tail.next = null;

            }
        }

    }
