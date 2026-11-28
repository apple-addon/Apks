.class public abstract Lantlr/debug/DebuggingCharScanner;
.super Lantlr/CharScanner;
.source "SourceFile"

# interfaces
.implements Lantlr/debug/DebuggingParser;


# instance fields
.field private _notDebugMode:Z

.field private parserEventSupport:Lantlr/debug/ParserEventSupport;

.field protected ruleNames:[Ljava/lang/String;

.field protected semPredNames:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Lantlr/InputBuffer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lantlr/CharScanner;-><init>(Lantlr/InputBuffer;)V

    .line 2
    new-instance p1, Lantlr/debug/ParserEventSupport;

    invoke-direct {p1, p0}, Lantlr/debug/ParserEventSupport;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    const/4 p1, 0x0

    .line 3
    iput-boolean p1, p0, Lantlr/debug/DebuggingCharScanner;->_notDebugMode:Z

    return-void
.end method

.method public constructor <init>(Lantlr/LexerSharedInputState;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1}, Lantlr/CharScanner;-><init>(Lantlr/LexerSharedInputState;)V

    .line 5
    new-instance p1, Lantlr/debug/ParserEventSupport;

    invoke-direct {p1, p0}, Lantlr/debug/ParserEventSupport;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Lantlr/debug/DebuggingCharScanner;->_notDebugMode:Z

    return-void
.end method


# virtual methods
.method public LA(I)C
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/CharStreamException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lantlr/CharScanner;->LA(I)C

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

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
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->addMessageListener(Lantlr/debug/MessageListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addNewLineListener(Lantlr/debug/NewLineListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->addNewLineListener(Lantlr/debug/NewLineListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addParserListener(Lantlr/debug/ParserListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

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
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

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
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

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
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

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
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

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
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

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
            Lantlr/CharStreamException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-virtual {p0, v0}, Lantlr/debug/DebuggingCharScanner;->LA(I)C

    .line 3
    .line 4
    .line 5
    move-result v0
    :try_end_0
    .catch Lantlr/CharStreamException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    goto :goto_0

    .line 7
    :catch_0
    const/16 v0, -0x63

    .line 8
    .line 9
    :goto_0
    invoke-super {p0}, Lantlr/CharScanner;->consume()V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Lantlr/debug/ParserEventSupport;->fireConsume(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public fireEnterRule(II)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lantlr/debug/DebuggingCharScanner;->isDebugMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 8
    .line 9
    iget-object v1, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 10
    .line 11
    iget v1, v1, Lantlr/LexerSharedInputState;->guessing:I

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
    invoke-virtual {p0}, Lantlr/debug/DebuggingCharScanner;->isDebugMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 8
    .line 9
    iget-object v1, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 10
    .line 11
    iget v1, v1, Lantlr/LexerSharedInputState;->guessing:I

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
    invoke-virtual {p0}, Lantlr/debug/DebuggingCharScanner;->isDebugMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 8
    .line 9
    iget-object v1, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 10
    .line 11
    iget v1, v1, Lantlr/LexerSharedInputState;->guessing:I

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
    invoke-virtual {p0}, Lantlr/debug/DebuggingCharScanner;->isDebugMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 8
    .line 9
    iget-object v1, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 10
    .line 11
    iget v1, v1, Lantlr/LexerSharedInputState;->guessing:I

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
    invoke-virtual {p0}, Lantlr/debug/DebuggingCharScanner;->isDebugMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 8
    .line 9
    iget-object v1, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 10
    .line 11
    iget v1, v1, Lantlr/LexerSharedInputState;->guessing:I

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
    invoke-virtual {p0}, Lantlr/debug/DebuggingCharScanner;->isDebugMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 8
    .line 9
    iget-object v1, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 10
    .line 11
    iget v1, v1, Lantlr/LexerSharedInputState;->guessing:I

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
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->ruleNames:[Ljava/lang/String;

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
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->semPredNames:[Ljava/lang/String;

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
    iget-boolean v0, p0, Lantlr/debug/DebuggingCharScanner;->_notDebugMode:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    return v0
.end method

.method public makeToken(I)Lantlr/Token;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lantlr/CharScanner;->makeToken(I)Lantlr/Token;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public match(C)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedCharException;,
            Lantlr/CharStreamException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lantlr/debug/DebuggingCharScanner;->LA(I)C

    move-result v0

    .line 2
    :try_start_0
    invoke-super {p0, p1}, Lantlr/CharScanner;->match(C)V

    .line 3
    iget-object v1, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    iget-object v2, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    iget v2, v2, Lantlr/LexerSharedInputState;->guessing:I

    invoke-virtual {v1, p1, v2}, Lantlr/debug/ParserEventSupport;->fireMatch(CI)V
    :try_end_0
    .catch Lantlr/MismatchedCharException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v1

    .line 4
    iget-object v2, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    iget v2, v2, Lantlr/LexerSharedInputState;->guessing:I

    if-nez v2, :cond_0

    .line 5
    iget-object v3, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    invoke-virtual {v3, v0, p1, v2}, Lantlr/debug/ParserEventSupport;->fireMismatch(CCI)V

    .line 6
    :cond_0
    throw v1
.end method

.method public match(Lantlr/collections/impl/BitSet;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedCharException;,
            Lantlr/CharStreamException;
        }
    .end annotation

    .line 7
    iget-object v0, p0, Lantlr/CharScanner;->text:Lantlr/ANTLRStringBuffer;

    invoke-virtual {v0}, Lantlr/ANTLRStringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v1}, Lantlr/debug/DebuggingCharScanner;->LA(I)C

    move-result v1

    .line 9
    :try_start_0
    invoke-super {p0, p1}, Lantlr/CharScanner;->match(Lantlr/collections/impl/BitSet;)V

    .line 10
    iget-object v2, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    iget-object v3, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    iget v3, v3, Lantlr/LexerSharedInputState;->guessing:I

    invoke-virtual {v2, v1, p1, v0, v3}, Lantlr/debug/ParserEventSupport;->fireMatch(ILantlr/collections/impl/BitSet;Ljava/lang/String;I)V
    :try_end_0
    .catch Lantlr/MismatchedCharException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v2

    .line 11
    iget-object v3, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    iget v3, v3, Lantlr/LexerSharedInputState;->guessing:I

    if-nez v3, :cond_0

    .line 12
    iget-object v4, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    invoke-virtual {v4, v1, p1, v0, v3}, Lantlr/debug/ParserEventSupport;->fireMismatch(ILantlr/collections/impl/BitSet;Ljava/lang/String;I)V

    .line 13
    :cond_0
    throw v2
.end method

.method public match(Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedCharException;,
            Lantlr/CharStreamException;
        }
    .end annotation

    .line 14
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, ""

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 15
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x1

    :goto_0
    if-le v2, v1, :cond_0

    goto :goto_1

    .line 16
    :cond_0
    :try_start_0
    invoke-super {p0, v2}, Lantlr/CharScanner;->LA(I)C

    move-result v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 17
    :catch_0
    :goto_1
    :try_start_1
    invoke-super {p0, p1}, Lantlr/CharScanner;->match(Ljava/lang/String;)V

    .line 18
    iget-object v1, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    iget-object v2, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    iget v2, v2, Lantlr/LexerSharedInputState;->guessing:I

    invoke-virtual {v1, p1, v2}, Lantlr/debug/ParserEventSupport;->fireMatch(Ljava/lang/String;I)V
    :try_end_1
    .catch Lantlr/MismatchedCharException; {:try_start_1 .. :try_end_1} :catch_1

    return-void

    :catch_1
    move-exception v1

    .line 19
    iget-object v2, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    iget v2, v2, Lantlr/LexerSharedInputState;->guessing:I

    if-nez v2, :cond_1

    .line 20
    iget-object v2, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v3, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    iget v3, v3, Lantlr/LexerSharedInputState;->guessing:I

    invoke-virtual {v2, v0, p1, v3}, Lantlr/debug/ParserEventSupport;->fireMismatch(Ljava/lang/String;Ljava/lang/String;I)V

    .line 21
    :cond_1
    throw v1
.end method

.method public matchNot(C)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedCharException;,
            Lantlr/CharStreamException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lantlr/debug/DebuggingCharScanner;->LA(I)C

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    :try_start_0
    invoke-super {p0, p1}, Lantlr/CharScanner;->matchNot(C)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 10
    .line 11
    iget-object v2, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 12
    .line 13
    iget v2, v2, Lantlr/LexerSharedInputState;->guessing:I

    .line 14
    .line 15
    invoke-virtual {v1, v0, p1, v2}, Lantlr/debug/ParserEventSupport;->fireMatchNot(CCI)V
    :try_end_0
    .catch Lantlr/MismatchedCharException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catch_0
    move-exception v1

    .line 20
    iget-object v2, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 21
    .line 22
    iget v2, v2, Lantlr/LexerSharedInputState;->guessing:I

    .line 23
    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    iget-object v3, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 27
    .line 28
    invoke-virtual {v3, v0, p1, v2}, Lantlr/debug/ParserEventSupport;->fireMismatchNot(CCI)V

    .line 29
    .line 30
    .line 31
    :cond_0
    throw v1
.end method

.method public matchRange(CC)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/MismatchedCharException;,
            Lantlr/CharStreamException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lantlr/debug/DebuggingCharScanner;->LA(I)C

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    :try_start_0
    invoke-super {p0, p1, p2}, Lantlr/CharScanner;->matchRange(CC)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 10
    .line 11
    new-instance v2, Ljava/lang/StringBuffer;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/lang/StringBuffer;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, p2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    iget-object v3, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 27
    .line 28
    iget v3, v3, Lantlr/LexerSharedInputState;->guessing:I

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2, v3}, Lantlr/debug/ParserEventSupport;->fireMatch(CLjava/lang/String;I)V
    :try_end_0
    .catch Lantlr/MismatchedCharException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :catch_0
    move-exception v1

    .line 35
    iget-object v2, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 36
    .line 37
    iget v2, v2, Lantlr/LexerSharedInputState;->guessing:I

    .line 38
    .line 39
    if-nez v2, :cond_0

    .line 40
    .line 41
    iget-object v2, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 42
    .line 43
    new-instance v3, Ljava/lang/StringBuffer;

    .line 44
    .line 45
    invoke-direct {v3}, Ljava/lang/StringBuffer;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3, p1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3, p2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iget-object p2, p0, Lantlr/CharScanner;->inputState:Lantlr/LexerSharedInputState;

    .line 59
    .line 60
    iget p2, p2, Lantlr/LexerSharedInputState;->guessing:I

    .line 61
    .line 62
    invoke-virtual {v2, v0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireMismatch(CLjava/lang/String;I)V

    .line 63
    .line 64
    .line 65
    :cond_0
    throw v1
.end method

.method public newline()V
    .locals 2

    .line 1
    invoke-super {p0}, Lantlr/CharScanner;->newline()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 5
    .line 6
    invoke-virtual {p0}, Lantlr/CharScanner;->getLine()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {v0, v1}, Lantlr/debug/ParserEventSupport;->fireNewLine(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public removeMessageListener(Lantlr/debug/MessageListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->removeMessageListener(Lantlr/debug/MessageListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeNewLineListener(Lantlr/debug/NewLineListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->removeNewLineListener(Lantlr/debug/NewLineListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeParserListener(Lantlr/debug/ParserListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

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
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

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
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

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
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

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
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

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
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->removeTraceListener(Lantlr/debug/TraceListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public reportError(Lantlr/MismatchedCharException;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->fireReportError(Ljava/lang/Exception;)V

    .line 2
    invoke-super {p0, p1}, Lantlr/CharScanner;->reportError(Lantlr/RecognitionException;)V

    return-void
.end method

.method public reportError(Ljava/lang/String;)V
    .locals 1

    .line 3
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->fireReportError(Ljava/lang/String;)V

    .line 4
    invoke-super {p0, p1}, Lantlr/CharScanner;->reportError(Ljava/lang/String;)V

    return-void
.end method

.method public reportWarning(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/DebuggingCharScanner;->parserEventSupport:Lantlr/debug/ParserEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/ParserEventSupport;->fireReportWarning(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lantlr/CharScanner;->reportWarning(Ljava/lang/String;)V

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
    iput-boolean p1, p0, Lantlr/debug/DebuggingCharScanner;->_notDebugMode:Z

    .line 4
    .line 5
    return-void
.end method

.method public setupDebugging()V
    .locals 0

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
