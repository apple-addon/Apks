.class public Lantlr/collections/impl/ASTEnumerator;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lantlr/collections/ASTEnumeration;


# instance fields
.field i:I

.field nodes:Lantlr/collections/impl/VectorEnumerator;


# direct methods
.method public constructor <init>(Lantlr/collections/impl/Vector;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lantlr/collections/impl/ASTEnumerator;->i:I

    .line 6
    .line 7
    new-instance v0, Lantlr/collections/impl/VectorEnumerator;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Lantlr/collections/impl/VectorEnumerator;-><init>(Lantlr/collections/impl/Vector;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lantlr/collections/impl/ASTEnumerator;->nodes:Lantlr/collections/impl/VectorEnumerator;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public hasMoreNodes()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/ASTEnumerator;->nodes:Lantlr/collections/impl/VectorEnumerator;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lantlr/collections/impl/ASTEnumerator;->i:I

    .line 5
    .line 6
    iget-object v2, p0, Lantlr/collections/impl/ASTEnumerator;->nodes:Lantlr/collections/impl/VectorEnumerator;

    .line 7
    .line 8
    iget-object v2, v2, Lantlr/collections/impl/VectorEnumerator;->vector:Lantlr/collections/impl/Vector;

    .line 9
    .line 10
    iget v2, v2, Lantlr/collections/impl/Vector;->lastElement:I

    .line 11
    .line 12
    if-gt v1, v2, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    :goto_0
    monitor-exit v0

    .line 18
    return v1

    .line 19
    :catchall_0
    move-exception v1

    .line 20
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw v1
.end method

.method public nextNode()Lantlr/collections/AST;
    .locals 4

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/ASTEnumerator;->nodes:Lantlr/collections/impl/VectorEnumerator;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lantlr/collections/impl/ASTEnumerator;->i:I

    .line 5
    .line 6
    iget-object v2, p0, Lantlr/collections/impl/ASTEnumerator;->nodes:Lantlr/collections/impl/VectorEnumerator;

    .line 7
    .line 8
    iget-object v2, v2, Lantlr/collections/impl/VectorEnumerator;->vector:Lantlr/collections/impl/Vector;

    .line 9
    .line 10
    iget v3, v2, Lantlr/collections/impl/Vector;->lastElement:I

    .line 11
    .line 12
    if-gt v1, v3, :cond_0

    .line 13
    .line 14
    iget-object v2, v2, Lantlr/collections/impl/Vector;->data:[Ljava/lang/Object;

    .line 15
    .line 16
    add-int/lit8 v3, v1, 0x1

    .line 17
    .line 18
    iput v3, p0, Lantlr/collections/impl/ASTEnumerator;->i:I

    .line 19
    .line 20
    aget-object v1, v2, v1

    .line 21
    .line 22
    check-cast v1, Lantlr/collections/AST;

    .line 23
    .line 24
    monitor-exit v0

    .line 25
    return-object v1

    .line 26
    :catchall_0
    move-exception v1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v1, Ljava/util/NoSuchElementException;

    .line 29
    .line 30
    const-string v2, "ASTEnumerator"

    .line 31
    .line 32
    invoke-direct {v1, v2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw v1

    .line 36
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    throw v1
.end method
