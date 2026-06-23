# Task 2 Analysis

## 1. Exact cause

ConcurrentModificationException occurs when a collection is modified structurally while it is being iterated.

## 2. Most likely code pattern

for(Transaction tx : transactions){
    if(condition){
        transactions.remove(tx);
    }
}

## 3. Minimal safe fix

Iterator<Transaction> itr = transactions.iterator();

while(itr.hasNext()){
    Transaction tx = itr.next();

    if(condition){
        itr.remove();
    }
}