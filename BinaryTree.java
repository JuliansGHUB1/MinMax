public class BinaryTree{

    public Node head = null;

    public static void main(String[] args){

        Node h = new Node(new Node(null, null), new Node(null, null));


        System.out.println(getScore(h, 1, 1));

        System.out.println("Printing tree");
        printTree(h);

        System.out.println("--------------------------------------");

         Node leftChild = new Node(new Node(null, null), new Node(null, null));

         Node rightChild = new Node(new Node(null, null), new Node(null, null));

         Node head = new Node(leftChild, rightChild);

         System.out.println(getScore(head, 1, 2));

         System.out.println("Printing tree");
         printTree(head);



    }

    public static Integer getScore(Node node, int turn, int height){
        if(height == 0 || (node.leftChild == null && node.rightChild == null)){
            // Here you would usually compute a static eval but...
            node.score = (int) ((Math.random() < 0.5 ? -1 : 1) * Math.random() * 10);
            System.out.println("Score is " + node.score);
            return node.score;
        }
        else if (turn == 1){
            if(node.leftChild == null){
                node.score = getScore(node.rightChild, 0, height - 1);
                return node.score;
            }
            else if(node.rightChild == null){
                node.score = getScore(node.leftChild, 0, height - 1);
                return node.score;
            }
            node.score = Math.max(getScore(node.leftChild, 0, height - 1), getScore(node.rightChild, 0, height - 1));
            return node.score;
        }
        else{ // Case where turn == 0
            if(node.leftChild == null){
                node.score = getScore(node.rightChild, 1, height - 1);
                return node.score;
            }
            else if(node.rightChild == null){
                node.score = getScore(node.leftChild, 1, height - 1);
                return node.score;

            }
            node.score = Math.min(getScore(node.leftChild, 1, height - 1), getScore(node.rightChild, 1, height - 1));
            return node.score;
        }
    }

    public static void printTree(Node n){
        if(n.leftChild != null){
            printTree(n.leftChild);
        }

        System.out.println(n.score);

        if(n.rightChild !=null){
            printTree(n.rightChild);
        }
    }

    

}