.class public Lantlr/collections/impl/LList;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lantlr/collections/List;
.implements Lantlr/collections/Stack;


# instance fields
.field protected head:Lantlr/collections/impl/LLCell;

.field protected length:I

.field protected tail:Lantlr/collections/impl/LLCell;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lantlr/collections/impl/LList;->head:Lantlr/collections/impl/LLCell;

    .line 6
    .line 7
    iput-object v0, p0, Lantlr/collections/impl/LList;->tail:Lantlr/collections/impl/LLCell;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lantlr/collections/impl/LList;->length:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public add(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lantlr/collections/impl/LList;->append(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public append(Ljava/lang/Object;)V
    .locals 3

    .line 1
    new-instance v0, Lantlr/collections/impl/LLCell;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lantlr/collections/impl/LLCell;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget p1, p0, Lantlr/collections/impl/LList;->length:I

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    iput-object v0, p0, Lantlr/collections/impl/LList;->tail:Lantlr/collections/impl/LLCell;

    .line 12
    .line 13
    iput-object v0, p0, Lantlr/collections/impl/LList;->head:Lantlr/collections/impl/LLCell;

    .line 14
    .line 15
    iput v1, p0, Lantlr/collections/impl/LList;->length:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v2, p0, Lantlr/collections/impl/LList;->tail:Lantlr/collections/impl/LLCell;

    .line 19
    .line 20
    iput-object v0, v2, Lantlr/collections/impl/LLCell;->next:Lantlr/collections/impl/LLCell;

    .line 21
    .line 22
    iput-object v0, p0, Lantlr/collections/impl/LList;->tail:Lantlr/collections/impl/LLCell;

    .line 23
    .line 24
    add-int/2addr p1, v1

    .line 25
    iput p1, p0, Lantlr/collections/impl/LList;->length:I

    .line 26
    .line 27
    :goto_0
    return-void
.end method

.method public deleteHead()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/NoSuchElementException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/LList;->head:Lantlr/collections/impl/LLCell;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, v0, Lantlr/collections/impl/LLCell;->data:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v0, v0, Lantlr/collections/impl/LLCell;->next:Lantlr/collections/impl/LLCell;

    .line 8
    .line 9
    iput-object v0, p0, Lantlr/collections/impl/LList;->head:Lantlr/collections/impl/LLCell;

    .line 10
    .line 11
    iget v0, p0, Lantlr/collections/impl/LList;->length:I

    .line 12
    .line 13
    add-int/lit8 v0, v0, -0x1

    .line 14
    .line 15
    iput v0, p0, Lantlr/collections/impl/LList;->length:I

    .line 16
    .line 17
    return-object v1

    .line 18
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 21
    .line 22
    .line 23
    throw v0
.end method

.method public elementAt(I)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/NoSuchElementException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/LList;->head:Lantlr/collections/impl/LLCell;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    if-eqz v0, :cond_1

    .line 5
    .line 6
    if-ne p1, v1, :cond_0

    .line 7
    .line 8
    iget-object p1, v0, Lantlr/collections/impl/LLCell;->data:Ljava/lang/Object;

    .line 9
    .line 10
    return-object p1

    .line 11
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 12
    .line 13
    iget-object v0, v0, Lantlr/collections/impl/LLCell;->next:Lantlr/collections/impl/LLCell;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    new-instance p1, Ljava/util/NoSuchElementException;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/util/NoSuchElementException;-><init>()V

    .line 19
    .line 20
    .line 21
    throw p1
.end method

.method public elements()Ljava/util/Enumeration;
    .locals 1

    .line 1
    new-instance v0, Lantlr/collections/impl/LLEnumeration;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lantlr/collections/impl/LLEnumeration;-><init>(Lantlr/collections/impl/LList;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public height()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/collections/impl/LList;->length:I

    .line 2
    .line 3
    return v0
.end method

.method public includes(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/LList;->head:Lantlr/collections/impl/LLCell;

    .line 2
    .line 3
    :goto_0
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    iget-object v1, v0, Lantlr/collections/impl/LLCell;->data:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_1
    iget-object v0, v0, Lantlr/collections/impl/LLCell;->next:Lantlr/collections/impl/LLCell;

    .line 18
    .line 19
    goto :goto_0
.end method

.method public insertHead(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/LList;->head:Lantlr/collections/impl/LLCell;

    .line 2
    .line 3
    new-instance v1, Lantlr/collections/impl/LLCell;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lantlr/collections/impl/LLCell;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iput-object v1, p0, Lantlr/collections/impl/LList;->head:Lantlr/collections/impl/LLCell;

    .line 9
    .line 10
    iput-object v0, v1, Lantlr/collections/impl/LLCell;->next:Lantlr/collections/impl/LLCell;

    .line 11
    .line 12
    iget p1, p0, Lantlr/collections/impl/LList;->length:I

    .line 13
    .line 14
    add-int/lit8 p1, p1, 0x1

    .line 15
    .line 16
    iput p1, p0, Lantlr/collections/impl/LList;->length:I

    .line 17
    .line 18
    iget-object p1, p0, Lantlr/collections/impl/LList;->tail:Lantlr/collections/impl/LLCell;

    .line 19
    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    iput-object v1, p0, Lantlr/collections/impl/LList;->tail:Lantlr/collections/impl/LLCell;

    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public length()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/collections/impl/LList;->length:I

    .line 2
    .line 3
    return v0
.end method

.method public pop()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/NoSuchElementException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lantlr/collections/impl/LList;->deleteHead()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public push(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lantlr/collections/impl/LList;->insertHead(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public top()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/NoSuchElementException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/LList;->head:Lantlr/collections/impl/LLCell;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lantlr/collections/impl/LLCell;->data:Ljava/lang/Object;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 11
    .line 12
    .line 13
    throw v0
.end method
