# Java 25 DSA Learning Repo

Minimal Java 25 + Maven + JUnit 5 repository for learning Data Structures & Algorithms together.

**Collaborators**
- Gitau — [@devkamande](https://github.com/devkamande) → `src/main/java/com/dsa/impl/gitau/`
- Wendie — [@Darlene-13](https://github.com/Darlene-13) → `src/main/java/com/dsa/impl/wendie/`

---

## 1. DSA Roadmap

### Data Structures
- [ ] Dynamic Array (`MyList`)
- [ ] Singly & Doubly Linked List (`MyList`)
- [ ] Stack & Queue
- [ ] Hash Table (Map & Set)
- [ ] Binary Search Tree (BST)
- [ ] Heap / Priority Queue
- [ ] Trie
- [ ] Graph (Adjacency List)

### Algorithms
- [ ] Two Pointers & Sliding Window
- [ ] Binary Search
- [ ] Sorting (Merge Sort, Quick Sort)
- [ ] Recursion & Backtracking
- [ ] Tree Traversals (DFS, BFS)
- [ ] Graph Traversals & Shortest Paths (BFS, DFS, Dijkstra)
- [ ] Greedy Algorithms
- [ ] Dynamic Programming
- [ ] Maybe  some djikstras and more complex stuf hahhaha :)

---

## 2. Git Branch & PR Workflow

1. Sync your local `main`:
   ```bash
   git checkout main
   git pull origin main
   ```
2. Create a branch for your implementation (`<name>/<topic>`):
   ```bash
   git checkout -b gitau/dynamic-array
   # or: git checkout -b wendie/dynamic-array
   ```
3. Implement your data structure in `src/main/java/com/dsa/impl/<yourname>/` and add a test subclass in `src/test/java/com/dsa/impl/<yourname>/` extending the shared contract test:
   ```java
   package com.dsa.impl.gitau;

   import com.dsa.contracts.MyList;
   import com.dsa.contracts.MyListContractTest;

   class ArrayListTest extends MyListContractTest {
       @Override
       protected MyList<String> createList() {
           return new MyArrayList<>();
       }
   }
   ```
4. Run the tests locally:
   ```bash
   mvn test
   ```
5. Commit and push your branch:
   ```bash
   git add .
   git commit -m "Implement Dynamic Array (gitau)"
   git push -u origin gitau/dynamic-array
   ```
6. Open a Pull Request into `main` on GitHub. Wait for the CI workflow (`mvn test` on Java 25) to pass and request a review from your collaborator before merging.

---

## 3. Running Tests

Requires **JDK 25** and **Maven**:

```bash
mvn test
```

> If `mvn -version` points to an older JDK on your machine, run with `JAVA_HOME` set to JDK 25:
> ```bash
> JAVA_HOME=/usr/lib/jvm/java-25-openjdk-amd64 mvn test
> ```
