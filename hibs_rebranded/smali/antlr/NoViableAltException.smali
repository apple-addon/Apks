.class public Lantlr/NoViableAltException;
.super Lantlr/RecognitionException;
.source "SourceFile"


# instance fields
.field public node:Lantlr/collections/AST;

.field public token:Lantlr/Token;


# direct methods
.method public constructor <init>(Lantlr/Token;Ljava/lang/String;)V
    .locals 3

    .line 3
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    move-result v0

    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    move-result v1

    const-string v2, "NoViableAlt"

    invoke-direct {p0, v2, p2, v0, v1}, Lantlr/RecognitionException;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    .line 4
    iput-object p1, p0, Lantlr/NoViableAltException;->token:Lantlr/Token;

    return-void
.end method

.method public constructor <init>(Lantlr/collections/AST;)V
    .locals 4

    .line 1
    invoke-interface {p1}, Lantlr/collections/AST;->getLine()I

    move-result v0

    invoke-interface {p1}, Lantlr/collections/AST;->getColumn()I

    move-result v1

    const-string v2, "NoViableAlt"

    const-string v3, "<AST>"

    invoke-direct {p0, v2, v3, v0, v1}, Lantlr/RecognitionException;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    .line 2
    iput-object p1, p0, Lantlr/NoViableAltException;->node:Lantlr/collections/AST;

    return-void
.end method


# virtual methods
.method public getMessage()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/NoViableAltException;->token:Lantlr/Token;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuffer;

    .line 6
    .line 7
    const-string v1, "unexpected token: "

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lantlr/NoViableAltException;->token:Lantlr/Token;

    .line 13
    .line 14
    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0

    .line 26
    :cond_0
    iget-object v0, p0, Lantlr/NoViableAltException;->node:Lantlr/collections/AST;

    .line 27
    .line 28
    sget-object v1, Lantlr/TreeParser;->ASTNULL:Lantlr/ASTNULLType;

    .line 29
    .line 30
    if-ne v0, v1, :cond_1

    .line 31
    .line 32
    const-string v0, "unexpected end of subtree"

    .line 33
    .line 34
    return-object v0

    .line 35
    :cond_1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 36
    .line 37
    const-string v1, "unexpected AST node: "

    .line 38
    .line 39
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lantlr/NoViableAltException;->node:Lantlr/collections/AST;

    .line 43
    .line 44
    invoke-interface {v1}, Lantlr/collections/AST;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0
.end method
