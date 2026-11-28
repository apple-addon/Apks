.class public Lantlr/debug/ParseTreeDebugParser;
.super Lantlr/LLkParser;
.source "SourceFile"


# instance fields
.field protected currentParseTreeRoot:Ljava/util/Stack;

.field protected mostRecentParseTreeRoot:Lantlr/ParseTreeRule;

.field protected numberOfDerivationSteps:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lantlr/LLkParser;-><init>(I)V

    .line 2
    new-instance p1, Ljava/util/Stack;

    invoke-direct {p1}, Ljava/util/Stack;-><init>()V

    iput-object p1, p0, Lantlr/debug/ParseTreeDebugParser;->currentParseTreeRoot:Ljava/util/Stack;

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lantlr/debug/ParseTreeDebugParser;->mostRecentParseTreeRoot:Lantlr/ParseTreeRule;

    const/4 p1, 0x1

    .line 4
    iput p1, p0, Lantlr/debug/ParseTreeDebugParser;->numberOfDerivationSteps:I

    return-void
.end method

.method public constructor <init>(Lantlr/ParserSharedInputState;I)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2}, Lantlr/LLkParser;-><init>(Lantlr/ParserSharedInputState;I)V

    .line 6
    new-instance p1, Ljava/util/Stack;

    invoke-direct {p1}, Ljava/util/Stack;-><init>()V

    iput-object p1, p0, Lantlr/debug/ParseTreeDebugParser;->currentParseTreeRoot:Ljava/util/Stack;

    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Lantlr/debug/ParseTreeDebugParser;->mostRecentParseTreeRoot:Lantlr/ParseTreeRule;

    const/4 p1, 0x1

    .line 8
    iput p1, p0, Lantlr/debug/ParseTreeDebugParser;->numberOfDerivationSteps:I

    return-void
.end method

.method public constructor <init>(Lantlr/TokenBuffer;I)V
    .locals 0

    .line 9
    invoke-direct {p0, p1, p2}, Lantlr/LLkParser;-><init>(Lantlr/TokenBuffer;I)V

    .line 10
    new-instance p1, Ljava/util/Stack;

    invoke-direct {p1}, Ljava/util/Stack;-><init>()V

    iput-object p1, p0, Lantlr/debug/ParseTreeDebugParser;->currentParseTreeRoot:Ljava/util/Stack;

    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, Lantlr/debug/ParseTreeDebugParser;->mostRecentParseTreeRoot:Lantlr/ParseTreeRule;

    const/4 p1, 0x1

    .line 12
    iput p1, p0, Lantlr/debug/ParseTreeDebugParser;->numberOfDerivationSteps:I

    return-void
.end method

.method public constructor <init>(Lantlr/TokenStream;I)V
    .locals 0

    .line 13
    invoke-direct {p0, p1, p2}, Lantlr/LLkParser;-><init>(Lantlr/TokenStream;I)V

    .line 14
    new-instance p1, Ljava/util/Stack;

    invoke-direct {p1}, Ljava/util/Stack;-><init>()V

    iput-object p1, p0, Lantlr/debug/ParseTreeDebugParser;->currentParseTreeRoot:Ljava/util/Stack;

    const/4 p1, 0x0

    .line 15
    iput-object p1, p0, Lantlr/debug/ParseTreeDebugParser;->mostRecentParseTreeRoot:Lantlr/ParseTreeRule;

    const/4 p1, 0x1

    .line 16
    iput p1, p0, Lantlr/debug/ParseTreeDebugParser;->numberOfDerivationSteps:I

    return-void
.end method


# virtual methods
.method public addCurrentTokenToParseTree()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 2
    .line 3
    iget v0, v0, Lantlr/ParserSharedInputState;->guessing:I

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lantlr/debug/ParseTreeDebugParser;->currentParseTreeRoot:Ljava/util/Stack;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/Stack;->peek()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lantlr/ParseTreeRule;

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LA(I)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-ne v2, v1, :cond_1

    .line 22
    .line 23
    new-instance v1, Lantlr/ParseTreeToken;

    .line 24
    .line 25
    new-instance v2, Lantlr/CommonToken;

    .line 26
    .line 27
    const-string v3, "EOF"

    .line 28
    .line 29
    invoke-direct {v2, v3}, Lantlr/CommonToken;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-direct {v1, v2}, Lantlr/ParseTreeToken;-><init>(Lantlr/Token;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    new-instance v2, Lantlr/ParseTreeToken;

    .line 37
    .line 38
    invoke-virtual {p0, v1}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-direct {v2, v1}, Lantlr/ParseTreeToken;-><init>(Lantlr/Token;)V

    .line 43
    .line 44
    .line 45
    move-object v1, v2

    .line 46
    :goto_0
    invoke-virtual {v0, v1}, Lantlr/BaseAST;->addChild(Lantlr/collections/AST;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public getNumberOfDerivationSteps()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/debug/ParseTreeDebugParser;->numberOfDerivationSteps:I

    .line 2
    .line 3
    return v0
.end method

.method public getParseTree()Lantlr/ParseTree;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParseTreeDebugParser;->mostRecentParseTreeRoot:Lantlr/ParseTreeRule;

    .line 2
    .line 3
    return-object v0
.end method

.method public match(I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedTokenException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lantlr/debug/ParseTreeDebugParser;->addCurrentTokenToParseTree()V

    .line 2
    invoke-super {p0, p1}, Lantlr/Parser;->match(I)V

    return-void
.end method

.method public match(Lantlr/collections/impl/BitSet;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedTokenException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 3
    invoke-virtual {p0}, Lantlr/debug/ParseTreeDebugParser;->addCurrentTokenToParseTree()V

    .line 4
    invoke-super {p0, p1}, Lantlr/Parser;->match(Lantlr/collections/impl/BitSet;)V

    return-void
.end method

.method public matchNot(I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedTokenException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lantlr/debug/ParseTreeDebugParser;->addCurrentTokenToParseTree()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Lantlr/Parser;->matchNot(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public traceIn(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 2
    .line 3
    iget v0, v0, Lantlr/ParserSharedInputState;->guessing:I

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Lantlr/ParseTreeRule;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lantlr/ParseTreeRule;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lantlr/debug/ParseTreeDebugParser;->currentParseTreeRoot:Ljava/util/Stack;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-lez p1, :cond_1

    .line 20
    .line 21
    iget-object p1, p0, Lantlr/debug/ParseTreeDebugParser;->currentParseTreeRoot:Ljava/util/Stack;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/util/Stack;->peek()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lantlr/ParseTreeRule;

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Lantlr/BaseAST;->addChild(Lantlr/collections/AST;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object p1, p0, Lantlr/debug/ParseTreeDebugParser;->currentParseTreeRoot:Ljava/util/Stack;

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    iget p1, p0, Lantlr/debug/ParseTreeDebugParser;->numberOfDerivationSteps:I

    .line 38
    .line 39
    add-int/lit8 p1, p1, 0x1

    .line 40
    .line 41
    iput p1, p0, Lantlr/debug/ParseTreeDebugParser;->numberOfDerivationSteps:I

    .line 42
    .line 43
    return-void
.end method

.method public traceOut(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 2
    .line 3
    iget p1, p1, Lantlr/ParserSharedInputState;->guessing:I

    .line 4
    .line 5
    if-lez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p1, p0, Lantlr/debug/ParseTreeDebugParser;->currentParseTreeRoot:Ljava/util/Stack;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lantlr/ParseTreeRule;

    .line 15
    .line 16
    iput-object p1, p0, Lantlr/debug/ParseTreeDebugParser;->mostRecentParseTreeRoot:Lantlr/ParseTreeRule;

    .line 17
    .line 18
    return-void
.end method
