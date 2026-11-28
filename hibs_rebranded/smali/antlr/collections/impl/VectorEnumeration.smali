.class Lantlr/collections/impl/VectorEnumeration;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Enumeration;


# instance fields
.field i:I

.field vector:Lantlr/collections/impl/Vector;


# direct methods
.method public constructor <init>(Lantlr/collections/impl/Vector;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lantlr/collections/impl/VectorEnumeration;->vector:Lantlr/collections/impl/Vector;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput p1, p0, Lantlr/collections/impl/VectorEnumeration;->i:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public hasMoreElements()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/VectorEnumeration;->vector:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lantlr/collections/impl/VectorEnumeration;->i:I

    .line 5
    .line 6
    iget-object v2, p0, Lantlr/collections/impl/VectorEnumeration;->vector:Lantlr/collections/impl/Vector;

    .line 7
    .line 8
    iget v2, v2, Lantlr/collections/impl/Vector;->lastElement:I

    .line 9
    .line 10
    if-gt v1, v2, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    monitor-exit v0

    .line 16
    return v1

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw v1
.end method

.method public nextElement()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/VectorEnumeration;->vector:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lantlr/collections/impl/VectorEnumeration;->i:I

    .line 5
    .line 6
    iget-object v2, p0, Lantlr/collections/impl/VectorEnumeration;->vector:Lantlr/collections/impl/Vector;

    .line 7
    .line 8
    iget v3, v2, Lantlr/collections/impl/Vector;->lastElement:I

    .line 9
    .line 10
    if-gt v1, v3, :cond_0

    .line 11
    .line 12
    iget-object v2, v2, Lantlr/collections/impl/Vector;->data:[Ljava/lang/Object;

    .line 13
    .line 14
    add-int/lit8 v3, v1, 0x1

    .line 15
    .line 16
    iput v3, p0, Lantlr/collections/impl/VectorEnumeration;->i:I

    .line 17
    .line 18
    aget-object v1, v2, v1

    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-object v1

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v1, Ljava/util/NoSuchElementException;

    .line 25
    .line 26
    const-string v2, "VectorEnumerator"

    .line 27
    .line 28
    invoke-direct {v1, v2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw v1

    .line 32
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    throw v1
.end method
