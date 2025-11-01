This code is just a demo of something I read about and found to be vaguely interesting - minmax

Used in Chess

You decide how far down you are willing to expand a game tree

Then you perform a static evaluation at the leaf nodes. Think of this as a 'score' of those boards.
Lets assume its something simple, like total points of white pieces left on board - total points of black pieces left on board

Then, you will work from the bottom up

E.x.

         -7   
   -7           -10
(-5, -7)    (-10, 3)

So once you expand the bottom row with static evaluations

Then if its white to play at the top, the second layer will be black to play

Black will always make a move to make the lowest possible score (because this is most favorable) so they will pick -7
assuming to play the move corresponding to left of root to begin and they will move to get -10 if you play the move corresponding
to right of root to begin. Given you know if you play left of root move your differential is only -7, you would take that option.

Thats the intuition.