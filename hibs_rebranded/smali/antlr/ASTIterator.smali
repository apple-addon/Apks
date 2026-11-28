.class public Lantlr/ASTIterator;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected cursor:Lantlr/collections/AST;

.field protected original:Lantlr/collections/AST;


# direct methods
.method public constructor <init>(Lantlr/collections/AST;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lantlr/ASTIterator;->cursor:Lantlr/collections/AST;

    .line 5
    .line 6
    iput-object p1, p0, Lantlr/ASTIterator;->original:Lantlr/collections/AST;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public isSubtree(Lantlr/collections/AST;Lantlr/collections/AST;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    :goto_0
    if-eqz p1, :cond_5

    .line 10
    .line 11
    if-nez p2, :cond_2

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_2
    invoke-interface {p1}, Lantlr/collections/AST;->getType()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    invoke-interface {p2}, Lantlr/collections/AST;->getType()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eq v2, v3, :cond_3

    .line 23
    .line 24
    return v1

    .line 25
    :cond_3
    invoke-interface {p1}, Lantlr/collections/AST;->getFirstChild()Lantlr/collections/AST;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_4

    .line 30
    .line 31
    invoke-interface {p1}, Lantlr/collections/AST;->getFirstChild()Lantlr/collections/AST;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-interface {p2}, Lantlr/collections/AST;->getFirstChild()Lantlr/collections/AST;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {p0, v2, v3}, Lantlr/ASTIterator;->isSubtree(Lantlr/collections/AST;Lantlr/collections/AST;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_4

    .line 44
    .line 45
    return v1

    .line 46
    :cond_4
    invoke-interface {p1}, Lantlr/collections/AST;->getNextSibling()Lantlr/collections/AST;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-interface {p2}, Lantlr/collections/AST;->getNextSibling()Lantlr/collections/AST;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    goto :goto_0

    .line 55
    :cond_5
    :goto_1
    return v0
.end method

.method public next(Lantlr/collections/AST;)Lantlr/collections/AST;
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/ASTIterator;->cursor:Lantlr/collections/AST;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    :goto_0
    iget-object v0, p0, Lantlr/ASTIterator;->cursor:Lantlr/collections/AST;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    return-object v1

    .line 12
    :cond_1
    invoke-interface {v0}, Lantlr/collections/AST;->getType()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-interface {p1}, Lantlr/collections/AST;->getType()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-ne v0, v2, :cond_2

    .line 21
    .line 22
    iget-object v0, p0, Lantlr/ASTIterator;->cursor:Lantlr/collections/AST;

    .line 23
    .line 24
    invoke-interface {v0}, Lantlr/collections/AST;->getFirstChild()Lantlr/collections/AST;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    iget-object v0, p0, Lantlr/ASTIterator;->cursor:Lantlr/collections/AST;

    .line 31
    .line 32
    invoke-interface {v0}, Lantlr/collections/AST;->getFirstChild()Lantlr/collections/AST;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-interface {p1}, Lantlr/collections/AST;->getFirstChild()Lantlr/collections/AST;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {p0, v0, v2}, Lantlr/ASTIterator;->isSubtree(Lantlr/collections/AST;Lantlr/collections/AST;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    iget-object p1, p0, Lantlr/ASTIterator;->cursor:Lantlr/collections/AST;

    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_2
    iget-object v0, p0, Lantlr/ASTIterator;->cursor:Lantlr/collections/AST;

    .line 50
    .line 51
    invoke-interface {v0}, Lantlr/collections/AST;->getNextSibling()Lantlr/collections/AST;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lantlr/ASTIterator;->cursor:Lantlr/collections/AST;

    .line 56
    .line 57
    goto :goto_0
.end method
