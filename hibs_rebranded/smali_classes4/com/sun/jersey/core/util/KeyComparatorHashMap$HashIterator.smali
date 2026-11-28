.class abstract Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/util/KeyComparatorHashMap;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "HashIterator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "TE;>;"
    }
.end annotation


# instance fields
.field current:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field expectedModCount:I

.field index:I

.field next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/util/KeyComparatorHashMap;)V
    .locals 3

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v0, p1, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 7
    .line 8
    iput v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->expectedModCount:I

    .line 9
    .line 10
    iget-object v0, p1, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 11
    .line 12
    array-length v1, v0

    .line 13
    iget p1, p1, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    :goto_0
    if-lez v1, :cond_0

    .line 19
    .line 20
    add-int/lit8 v1, v1, -0x1

    .line 21
    .line 22
    aget-object v2, v0, v1

    .line 23
    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iput-object v2, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 28
    .line 29
    iput v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->index:I

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public hasNext()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public nextEntry()Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    .line 2
    .line 3
    iget v0, v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 4
    .line 5
    iget v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->expectedModCount:I

    .line 6
    .line 7
    if-ne v0, v1, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v1, v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    .line 16
    .line 17
    iget-object v2, v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 18
    .line 19
    iget v3, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->index:I

    .line 20
    .line 21
    :goto_0
    if-nez v1, :cond_0

    .line 22
    .line 23
    if-lez v3, :cond_0

    .line 24
    .line 25
    add-int/lit8 v3, v3, -0x1

    .line 26
    .line 27
    aget-object v1, v2, v3

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iput v3, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->index:I

    .line 31
    .line 32
    iput-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 33
    .line 34
    iput-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->current:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 40
    .line 41
    .line 42
    throw v0

    .line 43
    :cond_2
    new-instance v0, Ljava/util/ConcurrentModificationException;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 46
    .line 47
    .line 48
    throw v0
.end method

.method public remove()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->current:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    .line 6
    .line 7
    iget v0, v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 8
    .line 9
    iget v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->expectedModCount:I

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->current:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 14
    .line 15
    iget-object v0, v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->key:Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    iput-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->current:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->removeEntryForKey(Ljava/lang/Object;)Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    .line 26
    .line 27
    iget v0, v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 28
    .line 29
    iput v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->expectedModCount:I

    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    new-instance v0, Ljava/util/ConcurrentModificationException;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 35
    .line 36
    .line 37
    throw v0

    .line 38
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 41
    .line 42
    .line 43
    throw v0
.end method
