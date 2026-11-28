.class final Lantlr/collections/impl/LLEnumeration;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Enumeration;


# instance fields
.field cursor:Lantlr/collections/impl/LLCell;

.field list:Lantlr/collections/impl/LList;


# direct methods
.method public constructor <init>(Lantlr/collections/impl/LList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lantlr/collections/impl/LLEnumeration;->list:Lantlr/collections/impl/LList;

    .line 5
    .line 6
    iget-object p1, p1, Lantlr/collections/impl/LList;->head:Lantlr/collections/impl/LLCell;

    .line 7
    .line 8
    iput-object p1, p0, Lantlr/collections/impl/LLEnumeration;->cursor:Lantlr/collections/impl/LLCell;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public hasMoreElements()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/LLEnumeration;->cursor:Lantlr/collections/impl/LLCell;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public nextElement()Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lantlr/collections/impl/LLEnumeration;->hasMoreElements()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/collections/impl/LLEnumeration;->cursor:Lantlr/collections/impl/LLCell;

    .line 8
    .line 9
    iget-object v1, v0, Lantlr/collections/impl/LLCell;->next:Lantlr/collections/impl/LLCell;

    .line 10
    .line 11
    iput-object v1, p0, Lantlr/collections/impl/LLEnumeration;->cursor:Lantlr/collections/impl/LLCell;

    .line 12
    .line 13
    iget-object v0, v0, Lantlr/collections/impl/LLCell;->data:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 19
    .line 20
    .line 21
    throw v0
.end method
