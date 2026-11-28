.class public abstract Lantlr/Parser;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected astFactory:Lantlr/ASTFactory;

.field private ignoreInvalidDebugCalls:Z

.field protected inputState:Lantlr/ParserSharedInputState;

.field protected returnAST:Lantlr/collections/AST;

.field protected tokenNames:[Ljava/lang/String;

.field protected tokenTypeToASTClassMap:Ljava/util/Hashtable;

.field protected traceDepth:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    new-instance v0, Lantlr/ParserSharedInputState;

    invoke-direct {v0}, Lantlr/ParserSharedInputState;-><init>()V

    invoke-direct {p0, v0}, Lantlr/Parser;-><init>(Lantlr/ParserSharedInputState;)V

    return-void
.end method

.method public constructor <init>(Lantlr/ParserSharedInputState;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lantlr/Parser;->astFactory:Lantlr/ASTFactory;

    .line 4
    iput-object v0, p0, Lantlr/Parser;->tokenTypeToASTClassMap:Ljava/util/Hashtable;

    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 6
    iput v0, p0, Lantlr/Parser;->traceDepth:I

    .line 7
    iput-object p1, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    return-void
.end method

.method public static panic()V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "Parser: panic"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-static {v0}, Ljava/lang/System;->exit(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public abstract LA(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation
.end method

.method public abstract LT(I)Lantlr/Token;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation
.end method

.method public addMessageListener(Lantlr/debug/MessageListener;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "addMessageListener() is only valid if parser built for debugging"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public addParserListener(Lantlr/debug/ParserListener;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "addParserListener() is only valid if parser built for debugging"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public addParserMatchListener(Lantlr/debug/ParserMatchListener;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "addParserMatchListener() is only valid if parser built for debugging"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public addParserTokenListener(Lantlr/debug/ParserTokenListener;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "addParserTokenListener() is only valid if parser built for debugging"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public addSemanticPredicateListener(Lantlr/debug/SemanticPredicateListener;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "addSemanticPredicateListener() is only valid if parser built for debugging"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public addSyntacticPredicateListener(Lantlr/debug/SyntacticPredicateListener;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "addSyntacticPredicateListener() is only valid if parser built for debugging"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public addTraceListener(Lantlr/debug/TraceListener;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "addTraceListener() is only valid if parser built for debugging"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public abstract consume()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation
.end method

.method public consumeUntil(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    :goto_0
    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lantlr/Parser;->LA(I)I

    move-result v1

    if-eq v1, v0, :cond_1

    invoke-virtual {p0, v0}, Lantlr/Parser;->LA(I)I

    move-result v0

    if-ne v0, p1, :cond_0

    goto :goto_1

    .line 2
    :cond_0
    invoke-virtual {p0}, Lantlr/Parser;->consume()V

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method public consumeUntil(Lantlr/collections/impl/BitSet;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    :goto_0
    const/4 v0, 0x1

    .line 3
    invoke-virtual {p0, v0}, Lantlr/Parser;->LA(I)I

    move-result v1

    if-eq v1, v0, :cond_1

    invoke-virtual {p0, v0}, Lantlr/Parser;->LA(I)I

    move-result v0

    invoke-virtual {p1, v0}, Lantlr/collections/impl/BitSet;->member(I)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    .line 4
    :cond_0
    invoke-virtual {p0}, Lantlr/Parser;->consume()V

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method public defaultDebuggingSetup(Lantlr/TokenStream;Lantlr/TokenBuffer;)V
    .locals 0

    return-void
.end method

.method public getAST()Lantlr/collections/AST;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Parser;->returnAST:Lantlr/collections/AST;

    .line 2
    .line 3
    return-object v0
.end method

.method public getASTFactory()Lantlr/ASTFactory;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Parser;->astFactory:Lantlr/ASTFactory;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFilename()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/ParserSharedInputState;->filename:Ljava/lang/String;

    .line 4
    .line 5
    return-object v0
.end method

.method public getInputState()Lantlr/ParserSharedInputState;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTokenName(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Parser;->tokenNames:[Ljava/lang/String;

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
    iget-object v0, p0, Lantlr/Parser;->tokenNames:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTokenTypeToASTClassMap()Ljava/util/Hashtable;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Parser;->tokenTypeToASTClassMap:Ljava/util/Hashtable;

    .line 2
    .line 3
    return-object v0
.end method

.method public isDebugMode()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public mark()I
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/ParserSharedInputState;->input:Lantlr/TokenBuffer;

    .line 4
    .line 5
    invoke-virtual {v0}, Lantlr/TokenBuffer;->mark()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public match(I)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedTokenException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lantlr/Parser;->LA(I)I

    move-result v1

    if-ne v1, p1, :cond_0

    .line 2
    invoke-virtual {p0}, Lantlr/Parser;->consume()V

    return-void

    .line 3
    :cond_0
    new-instance v1, Lantlr/MismatchedTokenException;

    iget-object v3, p0, Lantlr/Parser;->tokenNames:[Ljava/lang/String;

    invoke-virtual {p0, v0}, Lantlr/Parser;->LT(I)Lantlr/Token;

    move-result-object v4

    const/4 v6, 0x0

    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    move-result-object v7

    move-object v2, v1

    move v5, p1

    invoke-direct/range {v2 .. v7}, Lantlr/MismatchedTokenException;-><init>([Ljava/lang/String;Lantlr/Token;IZLjava/lang/String;)V

    throw v1
.end method

.method public match(Lantlr/collections/impl/BitSet;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedTokenException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 4
    invoke-virtual {p0, v0}, Lantlr/Parser;->LA(I)I

    move-result v1

    invoke-virtual {p1, v1}, Lantlr/collections/impl/BitSet;->member(I)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 5
    invoke-virtual {p0}, Lantlr/Parser;->consume()V

    return-void

    .line 6
    :cond_0
    new-instance v1, Lantlr/MismatchedTokenException;

    iget-object v3, p0, Lantlr/Parser;->tokenNames:[Ljava/lang/String;

    invoke-virtual {p0, v0}, Lantlr/Parser;->LT(I)Lantlr/Token;

    move-result-object v4

    const/4 v6, 0x0

    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    move-result-object v7

    move-object v2, v1

    move-object v5, p1

    invoke-direct/range {v2 .. v7}, Lantlr/MismatchedTokenException;-><init>([Ljava/lang/String;Lantlr/Token;Lantlr/collections/impl/BitSet;ZLjava/lang/String;)V

    throw v1
.end method

.method public matchNot(I)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedTokenException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lantlr/Parser;->LA(I)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-eq v1, p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lantlr/Parser;->consume()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v1, Lantlr/MismatchedTokenException;

    .line 13
    .line 14
    iget-object v3, p0, Lantlr/Parser;->tokenNames:[Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lantlr/Parser;->LT(I)Lantlr/Token;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    const/4 v6, 0x1

    .line 21
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v7

    .line 25
    move-object v2, v1

    .line 26
    move v5, p1

    .line 27
    invoke-direct/range {v2 .. v7}, Lantlr/MismatchedTokenException;-><init>([Ljava/lang/String;Lantlr/Token;IZLjava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw v1
.end method

.method public recover(Lantlr/RecognitionException;Lantlr/collections/impl/BitSet;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lantlr/Parser;->consume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lantlr/Parser;->consumeUntil(Lantlr/collections/impl/BitSet;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public removeMessageListener(Lantlr/debug/MessageListener;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 7
    .line 8
    const-string v0, "removeMessageListener() is only valid if parser built for debugging"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public removeParserListener(Lantlr/debug/ParserListener;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 7
    .line 8
    const-string v0, "removeParserListener() is only valid if parser built for debugging"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public removeParserMatchListener(Lantlr/debug/ParserMatchListener;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 7
    .line 8
    const-string v0, "removeParserMatchListener() is only valid if parser built for debugging"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public removeParserTokenListener(Lantlr/debug/ParserTokenListener;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 7
    .line 8
    const-string v0, "removeParserTokenListener() is only valid if parser built for debugging"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public removeSemanticPredicateListener(Lantlr/debug/SemanticPredicateListener;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "removeSemanticPredicateListener() is only valid if parser built for debugging"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public removeSyntacticPredicateListener(Lantlr/debug/SyntacticPredicateListener;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "removeSyntacticPredicateListener() is only valid if parser built for debugging"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public removeTraceListener(Lantlr/debug/TraceListener;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 7
    .line 8
    const-string v0, "removeTraceListener() is only valid if parser built for debugging"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public reportError(Lantlr/RecognitionException;)V
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    return-void
.end method

.method public reportError(Ljava/lang/String;)V
    .locals 3

    .line 2
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    .line 3
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "error: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_0

    .line 4
    :cond_0
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v2, ": error: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public reportWarning(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuffer;

    .line 10
    .line 11
    const-string v2, "warning: "

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 28
    .line 29
    new-instance v1, Ljava/lang/StringBuffer;

    .line 30
    .line 31
    invoke-virtual {p0}, Lantlr/Parser;->getFilename()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string v2, ": warning: "

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void
.end method

.method public rewind(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/ParserSharedInputState;->input:Lantlr/TokenBuffer;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lantlr/TokenBuffer;->rewind(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setASTFactory(Lantlr/ASTFactory;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/Parser;->astFactory:Lantlr/ASTFactory;

    .line 2
    .line 3
    return-void
.end method

.method public setASTNodeClass(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Parser;->astFactory:Lantlr/ASTFactory;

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
    invoke-virtual {p0, p1}, Lantlr/Parser;->setASTNodeClass(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setDebugMode(Z)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 7
    .line 8
    const-string v0, "setDebugMode() only valid if parser built for debugging"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public setFilename(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 2
    .line 3
    iput-object p1, v0, Lantlr/ParserSharedInputState;->filename:Ljava/lang/String;

    .line 4
    .line 5
    return-void
.end method

.method public setIgnoreInvalidDebugCalls(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lantlr/Parser;->ignoreInvalidDebugCalls:Z

    .line 2
    .line 3
    return-void
.end method

.method public setInputState(Lantlr/ParserSharedInputState;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 2
    .line 3
    return-void
.end method

.method public setTokenBuffer(Lantlr/TokenBuffer;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 2
    .line 3
    iput-object p1, v0, Lantlr/ParserSharedInputState;->input:Lantlr/TokenBuffer;

    .line 4
    .line 5
    return-void
.end method

.method public traceIn(Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lantlr/Parser;->traceDepth:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Lantlr/Parser;->traceDepth:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lantlr/Parser;->traceIndent()V

    .line 8
    .line 9
    .line 10
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 11
    .line 12
    new-instance v2, Ljava/lang/StringBuffer;

    .line 13
    .line 14
    const-string v3, "> "

    .line 15
    .line 16
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 20
    .line 21
    .line 22
    const-string p1, "; LA(1)=="

    .line 23
    .line 24
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v1}, Lantlr/Parser;->LT(I)Lantlr/Token;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 39
    .line 40
    iget p1, p1, Lantlr/ParserSharedInputState;->guessing:I

    .line 41
    .line 42
    if-lez p1, :cond_0

    .line 43
    .line 44
    const-string p1, " [guessing]"

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const-string p1, ""

    .line 48
    .line 49
    :goto_0
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public traceIndent()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, Lantlr/Parser;->traceDepth:I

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

.method public traceOut(Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lantlr/Parser;->traceIndent()V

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
    const-string p1, "; LA(1)=="

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    invoke-virtual {p0, p1}, Lantlr/Parser;->LT(I)Lantlr/Token;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 31
    .line 32
    .line 33
    iget-object v2, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 34
    .line 35
    iget v2, v2, Lantlr/ParserSharedInputState;->guessing:I

    .line 36
    .line 37
    if-lez v2, :cond_0

    .line 38
    .line 39
    const-string v2, " [guessing]"

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const-string v2, ""

    .line 43
    .line 44
    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget v0, p0, Lantlr/Parser;->traceDepth:I

    .line 55
    .line 56
    sub-int/2addr v0, p1

    .line 57
    iput v0, p0, Lantlr/Parser;->traceDepth:I

    .line 58
    .line 59
    return-void
.end method
