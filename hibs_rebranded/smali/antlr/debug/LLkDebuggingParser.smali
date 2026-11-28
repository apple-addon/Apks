.class public Lantlr/debug/LLkDebuggingParser;
.super Lantlr/LLkParser;
.source "SourceFile"

# interfaces
.implements Lantlr/debug/DebuggingParser;


# static fields
.field static synthetic class$0:Ljava/lang/Class;

.field static synthetic class$1:Ljava/lang/Class;

.field static synthetic class$2:Ljava/lang/Class;


# instance fields
.field private _notDebugMode:Z

.field protected parserEventSupport:Lantlr/debug/ParserEventSupport;

.field protected ruleNames:[Ljava/lang/String;

.field protected semPredNames:[Ljava/lang/String;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lantlr/LLkParser;-><init>(I)V

    .line 2
    new-instance p1, Lantlr/debug/ParserEventSupport;

    invoke-direct {p1, p0}, Lantlr/debug/ParserEventSupport;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    const/4 p1, 0x0

    .line 3
    iput-boolean p1, p0, Lantlr/debug/LLkDebuggingParser;->_notDebugMode:Z

    return-void
.end method

.method public constructor <init>(Lantlr/ParserSharedInputState;I)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2}, Lantlr/LLkParser;-><init>(Lantlr/ParserSharedInputState;I)V

    .line 5
    new-instance p1, Lantlr/debug/ParserEventSupport;

    invoke-direct {p1, p0}, Lantlr/debug/ParserEventSupport;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Lantlr/debug/LLkDebuggingParser;->_notDebugMode:Z

    return-void
.end method

.method public constructor <init>(Lantlr/TokenBuffer;I)V
    .locals 0

    .line 7
    invoke-direct {p0, p1, p2}, Lantlr/LLkParser;-><init>(Lantlr/TokenBuffer;I)V

    .line 8
    new-instance p1, Lantlr/debug/ParserEventSupport;

    invoke-direct {p1, p0}, Lantlr/debug/ParserEventSupport;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, Lantlr/debug/LLkDebuggingParser;->_notDebugMode:Z

    return-void
.end method

.method public constructor <init>(Lantlr/TokenStream;I)V
    .locals 0

    .line 10
    invoke-direct {p0, p1, p2}, Lantlr/LLkParser;-><init>(Lantlr/TokenStream;I)V

    .line 11
    new-instance p1, Lantlr/debug/ParserEventSupport;

    invoke-direct {p1, p0}, Lantlr/debug/ParserEventSupport;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Lantlr/debug/LLkDebuggingParser;->_notDebugMode:Z

    return-void
.end method


# virtual methods
.method public LA(I)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lantlr/LLkParser;->LA(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 6
    .line 7
    invoke-virtual {v1, p1, v0}, Lantlr/debug/ParserEventSupport;->fireLA(II)V

    .line 8
    .line 9
    .line 10
    return v0
.end method

.method public addMessageListener(Lantlr/debug/MessageListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->addMessageListener(Lantlr/debug/MessageListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addParserListener(Lantlr/debug/ParserListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->addParserListener(Lantlr/debug/ParserListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addParserMatchListener(Lantlr/debug/ParserMatchListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->addParserMatchListener(Lantlr/debug/ParserMatchListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addParserTokenListener(Lantlr/debug/ParserTokenListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->addParserTokenListener(Lantlr/debug/ParserTokenListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addSemanticPredicateListener(Lantlr/debug/SemanticPredicateListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->addSemanticPredicateListener(Lantlr/debug/SemanticPredicateListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addSyntacticPredicateListener(Lantlr/debug/SyntacticPredicateListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->addSyntacticPredicateListener(Lantlr/debug/SyntacticPredicateListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addTraceListener(Lantlr/debug/TraceListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->addTraceListener(Lantlr/debug/TraceListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public consume()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lantlr/debug/LLkDebuggingParser;->LA(I)I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    invoke-super {p0}, Lantlr/LLkParser;->consume()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lantlr/debug/ParserEventSupport;->fireConsume(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public fireEnterRule(II)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lantlr/debug/LLkDebuggingParser;->isDebugMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 8
    .line 9
    iget-object v1, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 10
    .line 11
    iget v1, v1, Lantlr/ParserSharedInputState;->guessing:I

    .line 12
    .line 13
    invoke-virtual {v0, p1, v1, p2}, Lantlr/debug/ParserEventSupport;->fireEnterRule(III)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public fireExitRule(II)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lantlr/debug/LLkDebuggingParser;->isDebugMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 8
    .line 9
    iget-object v1, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 10
    .line 11
    iget v1, v1, Lantlr/ParserSharedInputState;->guessing:I

    .line 12
    .line 13
    invoke-virtual {v0, p1, v1, p2}, Lantlr/debug/ParserEventSupport;->fireExitRule(III)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public fireSemanticPredicateEvaluated(IIZ)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lantlr/debug/LLkDebuggingParser;->isDebugMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 8
    .line 9
    iget-object v1, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 10
    .line 11
    iget v1, v1, Lantlr/ParserSharedInputState;->guessing:I

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2, p3, v1}, Lantlr/debug/ParserEventSupport;->fireSemanticPredicateEvaluated(IIZI)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    return p3
.end method

.method public fireSyntacticPredicateFailed()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lantlr/debug/LLkDebuggingParser;->isDebugMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 8
    .line 9
    iget-object v1, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 10
    .line 11
    iget v1, v1, Lantlr/ParserSharedInputState;->guessing:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lantlr/debug/ParserEventSupport;->fireSyntacticPredicateFailed(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public fireSyntacticPredicateStarted()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lantlr/debug/LLkDebuggingParser;->isDebugMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 8
    .line 9
    iget-object v1, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 10
    .line 11
    iget v1, v1, Lantlr/ParserSharedInputState;->guessing:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lantlr/debug/ParserEventSupport;->fireSyntacticPredicateStarted(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public fireSyntacticPredicateSucceeded()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lantlr/debug/LLkDebuggingParser;->isDebugMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 8
    .line 9
    iget-object v1, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 10
    .line 11
    iget v1, v1, Lantlr/ParserSharedInputState;->guessing:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lantlr/debug/ParserEventSupport;->fireSyntacticPredicateSucceeded(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public getRuleName(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->ruleNames:[Ljava/lang/String;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    return-object p1
.end method

.method public getSemPredName(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->semPredNames:[Ljava/lang/String;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    return-object p1
.end method

.method public declared-synchronized goToSleep()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->wait()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    .line 5
    goto :goto_0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0

    .line 8
    throw v0

    .line 9
    :catch_0
    :goto_0
    monitor-exit p0

    .line 10
    return-void
.end method

.method public isDebugMode()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/debug/LLkDebuggingParser;->_notDebugMode:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    return v0
.end method

.method public isGuessing()Z
    .locals 1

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
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public match(I)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedTokenException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    move-result-object v1

    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v1

    .line 2
    invoke-virtual {p0, v0}, Lantlr/debug/LLkDebuggingParser;->LA(I)I

    move-result v0

    .line 3
    :try_start_0
    invoke-super {p0, p1}, Lantlr/Parser;->match(I)V

    .line 4
    iget-object v2, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    iget-object v3, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    iget v3, v3, Lantlr/ParserSharedInputState;->guessing:I

    invoke-virtual {v2, p1, v1, v3}, Lantlr/debug/ParserEventSupport;->fireMatch(ILjava/lang/String;I)V
    :try_end_0
    .catch Lantlr/MismatchedTokenException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v2

    .line 5
    iget-object v3, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    iget v3, v3, Lantlr/ParserSharedInputState;->guessing:I

    if-nez v3, :cond_0

    .line 6
    iget-object v4, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    invoke-virtual {v4, v0, p1, v1, v3}, Lantlr/debug/ParserEventSupport;->fireMismatch(IILjava/lang/String;I)V

    .line 7
    :cond_0
    throw v2
.end method

.method public match(Lantlr/collections/impl/BitSet;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedTokenException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 8
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    move-result-object v1

    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v1

    .line 9
    invoke-virtual {p0, v0}, Lantlr/debug/LLkDebuggingParser;->LA(I)I

    move-result v0

    .line 10
    :try_start_0
    invoke-super {p0, p1}, Lantlr/Parser;->match(Lantlr/collections/impl/BitSet;)V

    .line 11
    iget-object v2, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    iget-object v3, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    iget v3, v3, Lantlr/ParserSharedInputState;->guessing:I

    invoke-virtual {v2, v0, p1, v1, v3}, Lantlr/debug/ParserEventSupport;->fireMatch(ILantlr/collections/impl/BitSet;Ljava/lang/String;I)V
    :try_end_0
    .catch Lantlr/MismatchedTokenException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v2

    .line 12
    iget-object v3, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    iget v3, v3, Lantlr/ParserSharedInputState;->guessing:I

    if-nez v3, :cond_0

    .line 13
    iget-object v4, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    invoke-virtual {v4, v0, p1, v1, v3}, Lantlr/debug/ParserEventSupport;->fireMismatch(ILantlr/collections/impl/BitSet;Ljava/lang/String;I)V

    .line 14
    :cond_0
    throw v2
.end method

.method public matchNot(I)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedTokenException;,
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {p0, v0}, Lantlr/debug/LLkDebuggingParser;->LA(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    :try_start_0
    invoke-super {p0, p1}, Lantlr/Parser;->matchNot(I)V

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 18
    .line 19
    iget-object v3, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 20
    .line 21
    iget v3, v3, Lantlr/ParserSharedInputState;->guessing:I

    .line 22
    .line 23
    invoke-virtual {v2, v0, p1, v1, v3}, Lantlr/debug/ParserEventSupport;->fireMatchNot(IILjava/lang/String;I)V
    :try_end_0
    .catch Lantlr/MismatchedTokenException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catch_0
    move-exception v2

    .line 28
    iget-object v3, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 29
    .line 30
    iget v3, v3, Lantlr/ParserSharedInputState;->guessing:I

    .line 31
    .line 32
    if-nez v3, :cond_0

    .line 33
    .line 34
    iget-object v4, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 35
    .line 36
    invoke-virtual {v4, v0, p1, v1, v3}, Lantlr/debug/ParserEventSupport;->fireMismatchNot(IILjava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    :cond_0
    throw v2
.end method

.method public removeMessageListener(Lantlr/debug/MessageListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->removeMessageListener(Lantlr/debug/MessageListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeParserListener(Lantlr/debug/ParserListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->removeParserListener(Lantlr/debug/ParserListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeParserMatchListener(Lantlr/debug/ParserMatchListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->removeParserMatchListener(Lantlr/debug/ParserMatchListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeParserTokenListener(Lantlr/debug/ParserTokenListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->removeParserTokenListener(Lantlr/debug/ParserTokenListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeSemanticPredicateListener(Lantlr/debug/SemanticPredicateListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->removeSemanticPredicateListener(Lantlr/debug/SemanticPredicateListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeSyntacticPredicateListener(Lantlr/debug/SyntacticPredicateListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->removeSyntacticPredicateListener(Lantlr/debug/SyntacticPredicateListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeTraceListener(Lantlr/debug/TraceListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->removeTraceListener(Lantlr/debug/TraceListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public reportError(Lantlr/RecognitionException;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->fireReportError(Ljava/lang/Exception;)V

    .line 2
    invoke-super {p0, p1}, Lantlr/Parser;->reportError(Lantlr/RecognitionException;)V

    return-void
.end method

.method public reportError(Ljava/lang/String;)V
    .locals 1

    .line 3
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->fireReportError(Ljava/lang/String;)V

    .line 4
    invoke-super {p0, p1}, Lantlr/Parser;->reportError(Ljava/lang/String;)V

    return-void
.end method

.method public reportWarning(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/LLkDebuggingParser;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->fireReportWarning(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lantlr/Parser;->reportWarning(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setDebugMode(Z)V
    .locals 0

    .line 1
    xor-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    iput-boolean p1, p0, Lantlr/debug/LLkDebuggingParser;->_notDebugMode:Z

    .line 4
    .line 5
    return-void
.end method

.method public setupDebugging(Lantlr/TokenBuffer;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, p1}, Lantlr/debug/LLkDebuggingParser;->setupDebugging(Lantlr/TokenStream;Lantlr/TokenBuffer;)V

    return-void
.end method

.method public setupDebugging(Lantlr/TokenStream;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lantlr/debug/LLkDebuggingParser;->setupDebugging(Lantlr/TokenStream;Lantlr/TokenBuffer;)V

    return-void
.end method

.method public setupDebugging(Lantlr/TokenStream;Lantlr/TokenBuffer;)V
    .locals 7

    const/4 v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x3

    const/4 v3, 0x1

    .line 3
    invoke-virtual {p0, v3}, Lantlr/debug/LLkDebuggingParser;->setDebugMode(Z)V

    .line 4
    :try_start_0
    const-string v4, "javax.swing.JButton"

    invoke-static {v4}, Lantlr/Utils;->loadClass(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_4

    .line 5
    :catch_1
    :try_start_1
    sget-object v4, Ljava/lang/System;->err:Ljava/io/PrintStream;

    const-string v5, "Swing is required to use ParseView, but is not present in your CLASSPATH"

    invoke-virtual {v4, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    invoke-static {v3}, Ljava/lang/System;->exit(I)V

    .line 7
    :goto_0
    const-string v4, "antlr.parseview.ParseView"

    invoke-static {v4}, Lantlr/Utils;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    .line 8
    new-array v5, v2, [Ljava/lang/Class;

    sget-object v6, Lantlr/debug/LLkDebuggingParser;->class$0:Ljava/lang/Class;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-nez v6, :cond_0

    :try_start_2
    const-class v6, Lantlr/debug/LLkDebuggingParser;
    :try_end_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :try_start_3
    sput-object v6, Lantlr/debug/LLkDebuggingParser;->class$0:Ljava/lang/Class;

    goto :goto_1

    :catch_2
    move-exception p1

    new-instance p2, Ljava/lang/NoClassDefFoundError;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/NoClassDefFoundError;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_0
    :goto_1
    aput-object v6, v5, v1

    sget-object v6, Lantlr/debug/LLkDebuggingParser;->class$1:Ljava/lang/Class;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    if-nez v6, :cond_1

    :try_start_4
    const-class v6, Lantlr/TokenStream;
    :try_end_4
    .catch Ljava/lang/ClassNotFoundException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    :try_start_5
    sput-object v6, Lantlr/debug/LLkDebuggingParser;->class$1:Ljava/lang/Class;

    goto :goto_2

    :catch_3
    move-exception p1

    new-instance p2, Ljava/lang/NoClassDefFoundError;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/NoClassDefFoundError;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_1
    :goto_2
    aput-object v6, v5, v3

    sget-object v6, Lantlr/debug/LLkDebuggingParser;->class$2:Ljava/lang/Class;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    if-nez v6, :cond_2

    :try_start_6
    const-class v6, Lantlr/TokenBuffer;
    :try_end_6
    .catch Ljava/lang/ClassNotFoundException; {:try_start_6 .. :try_end_6} :catch_4
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    :try_start_7
    sput-object v6, Lantlr/debug/LLkDebuggingParser;->class$2:Ljava/lang/Class;

    goto :goto_3

    :catch_4
    move-exception p1

    new-instance p2, Ljava/lang/NoClassDefFoundError;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/NoClassDefFoundError;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_2
    :goto_3
    aput-object v6, v5, v0

    invoke-virtual {v4, v5}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v4

    .line 9
    new-array v2, v2, [Ljava/lang/Object;

    aput-object p0, v2, v1

    aput-object p1, v2, v3

    aput-object p2, v2, v0

    invoke-virtual {v4, v2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    goto :goto_5

    .line 10
    :goto_4
    sget-object p2, Ljava/lang/System;->err:Ljava/io/PrintStream;

    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "Error initializing ParseView: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 11
    const-string p1, "Please report this to Scott Stanchfield, thetick@magelang.com"

    invoke-virtual {p2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 12
    invoke-static {v3}, Ljava/lang/System;->exit(I)V

    :goto_5
    return-void
.end method

.method public declared-synchronized wakeUp()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    .line 5
    monitor-exit p0

    .line 6
    return-void

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    monitor-exit p0

    .line 9
    throw v0
.end method
