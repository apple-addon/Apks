.class Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntrySet;
.super Ljava/util/AbstractSet;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/util/KeyComparatorHashMap;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "EntrySet"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;


# direct methods
.method private constructor <init>(Lcom/sun/jersey/core/util/KeyComparatorHashMap;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntrySet;->this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    invoke-direct {p0}, Ljava/util/AbstractSet;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/sun/jersey/core/util/KeyComparatorHashMap;Lcom/sun/jersey/core/util/KeyComparatorHashMap$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntrySet;-><init>(Lcom/sun/jersey/core/util/KeyComparatorHashMap;)V

    return-void
.end method


# virtual methods
.method public clear()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntrySet;->this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public contains(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    instance-of v0, p1, Ljava/util/Map$Entry;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Ljava/util/Map$Entry;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntrySet;->this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v0, v2}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->getEntry(Ljava/lang/Object;)Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    :cond_1
    return v1
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntrySet;->this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->newEntryIterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public remove(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntrySet;->this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->removeMapping(Ljava/lang/Object;)Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    return p1
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntrySet;->this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    .line 2
    .line 3
    iget v0, v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 4
    .line 5
    return v0
.end method
