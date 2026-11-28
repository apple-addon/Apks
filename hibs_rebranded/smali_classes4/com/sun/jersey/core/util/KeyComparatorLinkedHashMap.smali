.class public Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;
.super Lcom/sun/jersey/core/util/KeyComparatorHashMap;
.source "SourceFile"

# interfaces
.implements Ljava/util/Map;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$EntryIterator;,
        Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$ValueIterator;,
        Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$KeyIterator;,
        Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;,
        Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/sun/jersey/core/util/KeyComparatorHashMap<",
        "TK;TV;>;",
        "Ljava/util/Map<",
        "TK;TV;>;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x34c04e5c106cc0fbL


# instance fields
.field private final accessOrder:Z

.field private transient header:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry<",
            "TK;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(IFLcom/sun/jersey/core/util/KeyComparator;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IF",
            "Lcom/sun/jersey/core/util/KeyComparator<",
            "TK;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;-><init>(IFLcom/sun/jersey/core/util/KeyComparator;)V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->accessOrder:Z

    return-void
.end method

.method public constructor <init>(IFZLcom/sun/jersey/core/util/KeyComparator;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IFZ",
            "Lcom/sun/jersey/core/util/KeyComparator<",
            "TK;>;)V"
        }
    .end annotation

    .line 9
    invoke-direct {p0, p1, p2, p4}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;-><init>(IFLcom/sun/jersey/core/util/KeyComparator;)V

    .line 10
    iput-boolean p3, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->accessOrder:Z

    return-void
.end method

.method public constructor <init>(ILcom/sun/jersey/core/util/KeyComparator;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/sun/jersey/core/util/KeyComparator<",
            "TK;>;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;-><init>(ILcom/sun/jersey/core/util/KeyComparator;)V

    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->accessOrder:Z

    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/core/util/KeyComparator;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/core/util/KeyComparator<",
            "TK;>;)V"
        }
    .end annotation

    .line 5
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;-><init>(Lcom/sun/jersey/core/util/KeyComparator;)V

    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->accessOrder:Z

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;Lcom/sun/jersey/core/util/KeyComparator;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "+TK;+TV;>;",
            "Lcom/sun/jersey/core/util/KeyComparator<",
            "TK;>;)V"
        }
    .end annotation

    .line 7
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;-><init>(Ljava/util/Map;Lcom/sun/jersey/core/util/KeyComparator;)V

    const/4 p1, 0x0

    .line 8
    iput-boolean p1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->accessOrder:Z

    return-void
.end method

.method public static synthetic access$000(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->accessOrder:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;)Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->header:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public addEntry(ILjava/lang/Object;Ljava/lang/Object;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITK;TV;I)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->createEntry(ILjava/lang/Object;Ljava/lang/Object;I)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->header:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 5
    .line 6
    iget-object p1, p1, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->after:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->removeEldestEntry(Ljava/util/Map$Entry;)Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    iget-object p1, p1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->key:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->removeEntryForKey(Ljava/lang/Object;)Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 21
    .line 22
    iget p2, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->threshold:I

    .line 23
    .line 24
    if-lt p1, p2, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 27
    .line 28
    array-length p1, p1

    .line 29
    mul-int/lit8 p1, p1, 0x2

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->resize(I)V

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_0
    return-void
.end method

.method public clear()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->clear()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->header:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 5
    .line 6
    iput-object v0, v0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->after:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 7
    .line 8
    iput-object v0, v0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->before:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 9
    .line 10
    return-void
.end method

.method public containsValue(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_1

    .line 3
    .line 4
    iget-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->header:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 5
    .line 6
    :cond_0
    iget-object p1, p1, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->after:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->header:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 9
    .line 10
    if-eq p1, v1, :cond_3

    .line 11
    .line 12
    iget-object v1, p1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->value:Ljava/lang/Object;

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    return v0

    .line 17
    :cond_1
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->header:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 18
    .line 19
    :cond_2
    iget-object v1, v1, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->after:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->header:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 22
    .line 23
    if-eq v1, v2, :cond_3

    .line 24
    .line 25
    iget-object v2, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->value:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    return v0

    .line 34
    :cond_3
    const/4 p1, 0x0

    .line 35
    return p1
.end method

.method public createEntry(ILjava/lang/Object;Ljava/lang/Object;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITK;TV;I)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 2
    .line 3
    aget-object v0, v0, p4

    .line 4
    .line 5
    new-instance v1, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 6
    .line 7
    invoke-direct {v1, p1, p2, p3, v0}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;-><init>(ILjava/lang/Object;Ljava/lang/Object;Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 11
    .line 12
    aput-object v1, p1, p4

    .line 13
    .line 14
    iget-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->header:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 15
    .line 16
    invoke-static {v1, p1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->access$600(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;)V

    .line 17
    .line 18
    .line 19
    iget p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 20
    .line 21
    add-int/lit8 p1, p1, 0x1

    .line 22
    .line 23
    iput p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 24
    .line 25
    return-void
.end method

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->getEntry(Ljava/lang/Object;)Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    invoke-virtual {p1, p0}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->recordAccess(Lcom/sun/jersey/core/util/KeyComparatorHashMap;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->value:Ljava/lang/Object;

    .line 15
    .line 16
    return-object p1
.end method

.method public init()V
    .locals 3

    .line 1
    new-instance v0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2, v2, v2}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;-><init>(ILjava/lang/Object;Ljava/lang/Object;Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->header:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 9
    .line 10
    iput-object v0, v0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->after:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 11
    .line 12
    iput-object v0, v0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->before:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 13
    .line 14
    return-void
.end method

.method public newEntryIterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$EntryIterator;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$EntryIterator;-><init>(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$1;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public newKeyIterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TK;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$KeyIterator;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$KeyIterator;-><init>(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$1;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public newValueIterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TV;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$ValueIterator;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$ValueIterator;-><init>(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$1;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public removeEldestEntry(Ljava/util/Map$Entry;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;)Z"
        }
    .end annotation

    const/4 p1, 0x0

    return p1
.end method

.method public transfer([Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;)V
    .locals 4

    .line 1
    array-length v0, p1

    .line 2
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->header:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 3
    .line 4
    :goto_0
    iget-object v1, v1, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->after:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 5
    .line 6
    iget-object v2, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->header:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 7
    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    iget v2, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->hash:I

    .line 11
    .line 12
    invoke-static {v2, v0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->indexFor(II)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    aget-object v3, p1, v2

    .line 17
    .line 18
    iput-object v3, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 19
    .line 20
    aput-object v1, p1, v2

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method
