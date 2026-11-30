# 237. Delete Node in a Linked List

**Difficulty:** Medium | **Topics:** Linked List | **Language:** Java

Given a node in a singly linked list, delete it without accessing the head of the list.

**Approach:** Copy the value of the next node into the given node, then update its `next` pointer to skip the next node. This effectively removes the given node from the list.

**Complexity:** O(1) Time | O(1) Space

**Solution:** [0237-delete-node-in-a-linked-list.java](0237-delete-node-in-a-linked-list.java)
