.class public Lantlr/ASTPair;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public child:Lantlr/collections/AST;

.field public root:Lantlr/collections/AST;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final advanceChildToEnd()V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/ASTPair;->child:Lantlr/collections/AST;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    :goto_0
    iget-object v0, p0, Lantlr/ASTPair;->child:Lantlr/collections/AST;

    .line 6
    .line 7
    invoke-interface {v0}, Lantlr/collections/AST;->getNextSibling()Lantlr/collections/AST;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v0, p0, Lantlr/ASTPair;->child:Lantlr/collections/AST;

    .line 15
    .line 16
    invoke-interface {v0}, Lantlr/collections/AST;->getNextSibling()Lantlr/collections/AST;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lantlr/ASTPair;->child:Lantlr/collections/AST;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    :goto_1
    return-void
.end method

.method public copy()Lantlr/ASTPair;
    .locals 2

    .line 1
    new-instance v0, Lantlr/ASTPair;

    .line 2
    .line 3
    invoke-direct {v0}, Lantlr/ASTPair;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lantlr/ASTPair;->root:Lantlr/collections/AST;

    .line 7
    .line 8
    iput-object v1, v0, Lantlr/ASTPair;->root:Lantlr/collections/AST;

    .line 9
    .line 10
    iget-object v1, p0, Lantlr/ASTPair;->child:Lantlr/collections/AST;

    .line 11
    .line 12
    iput-object v1, v0, Lantlr/ASTPair;->child:Lantlr/collections/AST;

    .line 13
    .line 14
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lantlr/ASTPair;->root:Lantlr/collections/AST;

    .line 2
    .line 3
    const-string v1, "null"

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    move-object v0, v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-interface {v0}, Lantlr/collections/AST;->getText()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :goto_0
    iget-object v2, p0, Lantlr/ASTPair;->child:Lantlr/collections/AST;

    .line 14
    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    invoke-interface {v2}, Lantlr/collections/AST;->getText()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    :goto_1
    new-instance v2, Ljava/lang/StringBuffer;

    .line 23
    .line 24
    const-string v3, "["

    .line 25
    .line 26
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 30
    .line 31
    .line 32
    const-string v0, ","

    .line 33
    .line 34
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 38
    .line 39
    .line 40
    const-string v0, "]"

    .line 41
    .line 42
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0
.end method
