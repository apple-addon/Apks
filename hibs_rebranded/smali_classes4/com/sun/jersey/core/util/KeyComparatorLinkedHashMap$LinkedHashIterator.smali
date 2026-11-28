.class abstract Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "LinkedHashIterator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "TT;>;"
    }
.end annotation


# instance fields
.field expectedModCount:I

.field lastReturned:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field nextEntry:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;


# direct methods
.method private constructor <init>(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->this$0:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {p1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->access$100(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;)Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    move-result-object v0

    iget-object v0, v0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->after:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    iput-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->nextEntry:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->lastReturned:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 4
    iget p1, p1, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    iput p1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->expectedModCount:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$1;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;-><init>(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;)V

    return-void
.end method


# virtual methods
.method public hasNext()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->nextEntry:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->this$0:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->access$100(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;)Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public nextEntry()Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->this$0:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;

    .line 2
    .line 3
    iget v0, v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 4
    .line 5
    iget v1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->expectedModCount:I

    .line 6
    .line 7
    if-ne v0, v1, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->nextEntry:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->this$0:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;

    .line 12
    .line 13
    invoke-static {v1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->access$100(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;)Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->nextEntry:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->lastReturned:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 22
    .line 23
    iget-object v1, v0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->after:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 24
    .line 25
    iput-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->nextEntry:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :cond_1
    new-instance v0, Ljava/util/ConcurrentModificationException;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 37
    .line 38
    .line 39
    throw v0
.end method

.method public remove()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->lastReturned:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->this$0:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;

    .line 6
    .line 7
    iget v0, v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 8
    .line 9
    iget v1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->expectedModCount:I

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->this$0:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->lastReturned:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 16
    .line 17
    iget-object v1, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->key:Ljava/lang/Object;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->lastReturned:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->this$0:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;

    .line 26
    .line 27
    iget v0, v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 28
    .line 29
    iput v0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->expectedModCount:I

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
