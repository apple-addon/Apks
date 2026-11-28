.class public Lantlr/TreeParser;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static ASTNULL:Lantlr/ASTNULLType;


# instance fields
.field protected _retTree:Lantlr/collections/AST;

.field protected astFactory:Lantlr/ASTFactory;

.field protected inputState:Lantlr/TreeParserSharedInputState;

.field protected returnAST:Lantlr/collections/AST;

.field protected tokenNames:[Ljava/lang/String;

.field protected traceDepth:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lantlr/ASTNULLType;

    .line 2
    .line 3
    invoke-direct {v0}, Lantlr/ASTNULLType;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lantlr/TreeParser;->ASTNULL:Lantlr/ASTNULLType;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lantlr/ASTFactory;

    .line 5
    .line 6
    invoke-direct {v0}, Lantlr/ASTFactory;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lantlr/TreeParser;->astFactory:Lantlr/ASTFactory;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lantlr/TreeParser;->traceDepth:I

    .line 13
    .line 14
    new-instance v0, Lantlr/TreeParserSharedInputState;

    .line 15
    .line 16
    invoke-direct {v0}, Lantlr/TreeParserSharedInputState;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lantlr/TreeParser;->inputState:Lantlr/TreeParserSharedInputState;

    .line 20
    .line 21
    return-void
.end method

.method public static panic()V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "TreeWalker: panic"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, ""

    .line 9
    .line 10
    invoke-static {v0}, Lantlr/Utils;->error(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public getAST()Lantlr/collections/AST;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TreeParser;->returnAST:Lantlr/collections/AST;

    .line 2
    .line 3
    return-object v0
.end method

.method public getASTFactory()Lantlr/ASTFactory;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TreeParser;->astFactory:Lantlr/ASTFactory;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTokenName(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TreeParser;->tokenNames:[Ljava/lang/String;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    return-object p1
.end method

.method public getTokenNames()[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TreeParser;->tokenNames:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public match(Lantlr/collections/AST;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedTokenException;
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 1
    sget-object v0, Lantlr/TreeParser;->ASTNULL:Lantlr/ASTNULLType;

    if-eq p1, v0, :cond_0

    invoke-interface {p1}, Lantlr/collections/AST;->getType()I

    move-result v0

    if-ne v0, p2, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, Lantlr/MismatchedTokenException;

    invoke-virtual {p0}, Lantlr/TreeParser;->getTokenNames()[Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, p1, p2, v2}, Lantlr/MismatchedTokenException;-><init>([Ljava/lang/String;Lantlr/collections/AST;IZ)V

    throw v0
.end method

.method public match(Lantlr/collections/AST;Lantlr/collections/impl/BitSet;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedTokenException;
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 3
    sget-object v0, Lantlr/TreeParser;->ASTNULL:Lantlr/ASTNULLType;

    if-eq p1, v0, :cond_0

    invoke-interface {p1}, Lantlr/collections/AST;->getType()I

    move-result v0

    invoke-virtual {p2, v0}, Lantlr/collections/impl/BitSet;->member(I)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 4
    :cond_0
    new-instance v0, Lantlr/MismatchedTokenException;

    invoke-virtual {p0}, Lantlr/TreeParser;->getTokenNames()[Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, p1, p2, v2}, Lantlr/MismatchedTokenException;-><init>([Ljava/lang/String;Lantlr/collections/AST;Lantlr/collections/impl/BitSet;Z)V

    throw v0
.end method

.method public matchNot(Lantlr/collections/AST;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedTokenException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget-object v0, Lantlr/TreeParser;->ASTNULL:Lantlr/ASTNULLType;

    .line 4
    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, Lantlr/collections/AST;->getType()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eq v0, p2, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, Lantlr/MismatchedTokenException;

    .line 15
    .line 16
    invoke-virtual {p0}, Lantlr/TreeParser;->getTokenNames()[Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-direct {v0, v1, p1, p2, v2}, Lantlr/MismatchedTokenException;-><init>([Ljava/lang/String;Lantlr/collections/AST;IZ)V

    .line 22
    .line 23
    .line 24
    throw v0
.end method

.method public reportError(Lantlr/RecognitionException;)V
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    invoke-virtual {p1}, Lantlr/RecognitionException;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    return-void
.end method

.method public reportError(Ljava/lang/String;)V
    .locals 3

    .line 2
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "error: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    return-void
.end method

.method public reportWarning(Ljava/lang/String;)V
    .locals 3

    .line 1
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuffer;

    .line 4
    .line 5
    const-string v2, "warning: "

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public setASTFactory(Lantlr/ASTFactory;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/TreeParser;->astFactory:Lantlr/ASTFactory;

    .line 2
    .line 3
    return-void
.end method

.method public setASTNodeClass(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TreeParser;->astFactory:Lantlr/ASTFactory;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/ASTFactory;->setASTNodeType(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setASTNodeType(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lantlr/TreeParser;->setASTNodeClass(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public traceIn(Ljava/lang/String;Lantlr/collections/AST;)V
    .locals 3

    .line 1
    iget v0, p0, Lantlr/TreeParser;->traceDepth:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lantlr/TreeParser;->traceDepth:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lantlr/TreeParser;->traceIndent()V

    .line 8
    .line 9
    .line 10
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuffer;

    .line 13
    .line 14
    const-string v2, "> "

    .line 15
    .line 16
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 20
    .line 21
    .line 22
    const-string p1, "("

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 25
    .line 26
    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    invoke-interface {p2}, Lantlr/collections/AST;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const-string p1, "null"

    .line 35
    .line 36
    :goto_0
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 37
    .line 38
    .line 39
    const-string p1, ")"

    .line 40
    .line 41
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lantlr/TreeParser;->inputState:Lantlr/TreeParserSharedInputState;

    .line 45
    .line 46
    iget p1, p1, Lantlr/TreeParserSharedInputState;->guessing:I

    .line 47
    .line 48
    if-lez p1, :cond_1

    .line 49
    .line 50
    const-string p1, " [guessing]"

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const-string p1, ""

    .line 54
    .line 55
    :goto_1
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public traceIndent()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, Lantlr/TreeParser;->traceDepth:I

    .line 3
    .line 4
    if-lt v0, v1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 8
    .line 9
    const-string v2, " "

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    add-int/lit8 v0, v0, 0x1

    .line 15
    .line 16
    goto :goto_0
.end method

.method public traceOut(Ljava/lang/String;Lantlr/collections/AST;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lantlr/TreeParser;->traceIndent()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuffer;

    .line 7
    .line 8
    const-string v2, "< "

    .line 9
    .line 10
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 14
    .line 15
    .line 16
    const-string p1, "("

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    invoke-interface {p2}, Lantlr/collections/AST;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const-string p1, "null"

    .line 29
    .line 30
    :goto_0
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 31
    .line 32
    .line 33
    const-string p1, ")"

    .line 34
    .line 35
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lantlr/TreeParser;->inputState:Lantlr/TreeParserSharedInputState;

    .line 39
    .line 40
    iget p1, p1, Lantlr/TreeParserSharedInputState;->guessing:I

    .line 41
    .line 42
    if-lez p1, :cond_1

    .line 43
    .line 44
    const-string p1, " [guessing]"

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const-string p1, ""

    .line 48
    .line 49
    :goto_1
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget p1, p0, Lantlr/TreeParser;->traceDepth:I

    .line 60
    .line 61
    add-int/lit8 p1, p1, -0x1

    .line 62
    .line 63
    iput p1, p0, Lantlr/TreeParser;->traceDepth:I

    .line 64
    .line 65
    return-void
.end method
