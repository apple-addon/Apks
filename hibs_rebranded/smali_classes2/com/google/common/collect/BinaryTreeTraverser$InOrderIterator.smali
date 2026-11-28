.class final Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;
.super Lcom/google/common/collect/AbstractIterator;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/collect/BinaryTreeTraverser;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "InOrderIterator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/common/collect/AbstractIterator<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final hasExpandedLeft:Ljava/util/BitSet;

.field private final stack:Ljava/util/Deque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Deque<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/google/common/collect/BinaryTreeTraverser;


# direct methods
.method public constructor <init>(Lcom/google/common/collect/BinaryTreeTraverser;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;->this$0:Lcom/google/common/collect/BinaryTreeTraverser;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/common/collect/AbstractIterator;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayDeque;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;->stack:Ljava/util/Deque;

    .line 12
    .line 13
    new-instance v0, Ljava/util/BitSet;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/BitSet;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;->hasExpandedLeft:Ljava/util/BitSet;

    .line 19
    .line 20
    invoke-interface {p1, p2}, Ljava/util/Deque;->addLast(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public computeNext()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    :goto_0
    iget-object v0, p0, Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;->stack:Ljava/util/Deque;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;->stack:Ljava/util/Deque;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/Deque;->getLast()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;->hasExpandedLeft:Ljava/util/BitSet;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;->stack:Ljava/util/Deque;

    .line 18
    .line 19
    invoke-interface {v2}, Ljava/util/Deque;->size()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    add-int/lit8 v2, v2, -0x1

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/util/BitSet;->get(I)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    iget-object v1, p0, Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;->stack:Ljava/util/Deque;

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Deque;->removeLast()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;->hasExpandedLeft:Ljava/util/BitSet;

    .line 37
    .line 38
    iget-object v2, p0, Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;->stack:Ljava/util/Deque;

    .line 39
    .line 40
    invoke-interface {v2}, Ljava/util/Deque;->size()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-virtual {v1, v2}, Ljava/util/BitSet;->clear(I)V

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;->stack:Ljava/util/Deque;

    .line 48
    .line 49
    iget-object v2, p0, Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;->this$0:Lcom/google/common/collect/BinaryTreeTraverser;

    .line 50
    .line 51
    invoke-virtual {v2, v0}, Lcom/google/common/collect/BinaryTreeTraverser;->rightChild(Ljava/lang/Object;)Lcom/google/common/base/Optional;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-static {v1, v2}, Lcom/google/common/collect/BinaryTreeTraverser;->access$000(Ljava/util/Deque;Lcom/google/common/base/Optional;)V

    .line 56
    .line 57
    .line 58
    return-object v0

    .line 59
    :cond_0
    iget-object v1, p0, Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;->hasExpandedLeft:Ljava/util/BitSet;

    .line 60
    .line 61
    iget-object v2, p0, Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;->stack:Ljava/util/Deque;

    .line 62
    .line 63
    invoke-interface {v2}, Ljava/util/Deque;->size()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    add-int/lit8 v2, v2, -0x1

    .line 68
    .line 69
    invoke-virtual {v1, v2}, Ljava/util/BitSet;->set(I)V

    .line 70
    .line 71
    .line 72
    iget-object v1, p0, Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;->stack:Ljava/util/Deque;

    .line 73
    .line 74
    iget-object v2, p0, Lcom/google/common/collect/BinaryTreeTraverser$InOrderIterator;->this$0:Lcom/google/common/collect/BinaryTreeTraverser;

    .line 75
    .line 76
    invoke-virtual {v2, v0}, Lcom/google/common/collect/BinaryTreeTraverser;->leftChild(Ljava/lang/Object;)Lcom/google/common/base/Optional;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-static {v1, v0}, Lcom/google/common/collect/BinaryTreeTraverser;->access$000(Ljava/util/Deque;Lcom/google/common/base/Optional;)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    invoke-virtual {p0}, Lcom/google/common/collect/AbstractIterator;->endOfData()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    return-object v0
.end method
