.class public Lantlr/collections/impl/IndexedVector;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected elements:Lantlr/collections/impl/Vector;

.field protected index:Ljava/util/Hashtable;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lantlr/collections/impl/Vector;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Lantlr/collections/impl/Vector;-><init>(I)V

    iput-object v0, p0, Lantlr/collections/impl/IndexedVector;->elements:Lantlr/collections/impl/Vector;

    .line 3
    new-instance v0, Ljava/util/Hashtable;

    invoke-direct {v0, v1}, Ljava/util/Hashtable;-><init>(I)V

    iput-object v0, p0, Lantlr/collections/impl/IndexedVector;->index:Ljava/util/Hashtable;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance v0, Lantlr/collections/impl/Vector;

    invoke-direct {v0, p1}, Lantlr/collections/impl/Vector;-><init>(I)V

    iput-object v0, p0, Lantlr/collections/impl/IndexedVector;->elements:Lantlr/collections/impl/Vector;

    .line 6
    new-instance v0, Ljava/util/Hashtable;

    invoke-direct {v0, p1}, Ljava/util/Hashtable;-><init>(I)V

    iput-object v0, p0, Lantlr/collections/impl/IndexedVector;->index:Ljava/util/Hashtable;

    return-void
.end method


# virtual methods
.method public declared-synchronized appendElement(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lantlr/collections/impl/IndexedVector;->elements:Lantlr/collections/impl/Vector;

    .line 3
    .line 4
    invoke-virtual {v0, p2}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lantlr/collections/impl/IndexedVector;->index:Ljava/util/Hashtable;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    monitor-exit p0

    .line 16
    throw p1
.end method

.method public elementAt(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/IndexedVector;->elements:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public elements()Ljava/util/Enumeration;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/IndexedVector;->elements:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getElement(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/IndexedVector;->index:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public declared-synchronized removeElement(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lantlr/collections/impl/IndexedVector;->index:Ljava/util/Hashtable;

    .line 3
    .line 4
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return v1

    .line 13
    :cond_0
    :try_start_1
    iget-object v2, p0, Lantlr/collections/impl/IndexedVector;->index:Ljava/util/Hashtable;

    .line 14
    .line 15
    invoke-virtual {v2, p1}, Ljava/util/Hashtable;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lantlr/collections/impl/IndexedVector;->elements:Lantlr/collections/impl/Vector;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Lantlr/collections/impl/Vector;->removeElement(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return v1

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    monitor-exit p0

    .line 27
    throw p1
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/IndexedVector;->elements:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
