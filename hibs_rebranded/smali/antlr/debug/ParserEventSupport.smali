.class public Lantlr/debug/ParserEventSupport;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field protected static final CONSUME:I = 0x0

.field protected static final DONE_PARSING:I = 0xf

.field protected static final ENTER_RULE:I = 0x1

.field protected static final EXIT_RULE:I = 0x2

.field protected static final LA:I = 0x3

.field protected static final MATCH:I = 0x4

.field protected static final MATCH_NOT:I = 0x5

.field protected static final MISMATCH:I = 0x6

.field protected static final MISMATCH_NOT:I = 0x7

.field protected static final NEW_LINE:I = 0xe

.field protected static final REPORT_ERROR:I = 0x8

.field protected static final REPORT_WARNING:I = 0x9

.field protected static final SEMPRED:I = 0xa

.field protected static final SYNPRED_FAILED:I = 0xb

.field protected static final SYNPRED_STARTED:I = 0xc

.field protected static final SYNPRED_SUCCEEDED:I = 0xd


# instance fields
.field private controller:Lantlr/debug/ParserController;

.field private doneListeners:Ljava/util/Hashtable;

.field private matchEvent:Lantlr/debug/ParserMatchEvent;

.field private matchListeners:Ljava/util/Vector;

.field private messageEvent:Lantlr/debug/MessageEvent;

.field private messageListeners:Ljava/util/Vector;

.field private newLineEvent:Lantlr/debug/NewLineEvent;

.field private newLineListeners:Ljava/util/Vector;

.field private ruleDepth:I

.field private semPredEvent:Lantlr/debug/SemanticPredicateEvent;

.field private semPredListeners:Ljava/util/Vector;

.field private source:Ljava/lang/Object;

.field private synPredEvent:Lantlr/debug/SyntacticPredicateEvent;

.field private synPredListeners:Ljava/util/Vector;

.field private tokenEvent:Lantlr/debug/ParserTokenEvent;

.field private tokenListeners:Ljava/util/Vector;

.field private traceEvent:Lantlr/debug/TraceEvent;

.field private traceListeners:Ljava/util/Vector;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lantlr/debug/ParserEventSupport;->ruleDepth:I

    .line 6
    .line 7
    new-instance v0, Lantlr/debug/ParserMatchEvent;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Lantlr/debug/ParserMatchEvent;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    .line 13
    .line 14
    new-instance v0, Lantlr/debug/MessageEvent;

    .line 15
    .line 16
    invoke-direct {v0, p1}, Lantlr/debug/MessageEvent;-><init>(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lantlr/debug/ParserEventSupport;->messageEvent:Lantlr/debug/MessageEvent;

    .line 20
    .line 21
    new-instance v0, Lantlr/debug/ParserTokenEvent;

    .line 22
    .line 23
    invoke-direct {v0, p1}, Lantlr/debug/ParserTokenEvent;-><init>(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lantlr/debug/ParserEventSupport;->tokenEvent:Lantlr/debug/ParserTokenEvent;

    .line 27
    .line 28
    new-instance v0, Lantlr/debug/TraceEvent;

    .line 29
    .line 30
    invoke-direct {v0, p1}, Lantlr/debug/TraceEvent;-><init>(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lantlr/debug/ParserEventSupport;->traceEvent:Lantlr/debug/TraceEvent;

    .line 34
    .line 35
    new-instance v0, Lantlr/debug/SemanticPredicateEvent;

    .line 36
    .line 37
    invoke-direct {v0, p1}, Lantlr/debug/SemanticPredicateEvent;-><init>(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lantlr/debug/ParserEventSupport;->semPredEvent:Lantlr/debug/SemanticPredicateEvent;

    .line 41
    .line 42
    new-instance v0, Lantlr/debug/SyntacticPredicateEvent;

    .line 43
    .line 44
    invoke-direct {v0, p1}, Lantlr/debug/SyntacticPredicateEvent;-><init>(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iput-object v0, p0, Lantlr/debug/ParserEventSupport;->synPredEvent:Lantlr/debug/SyntacticPredicateEvent;

    .line 48
    .line 49
    new-instance v0, Lantlr/debug/NewLineEvent;

    .line 50
    .line 51
    invoke-direct {v0, p1}, Lantlr/debug/NewLineEvent;-><init>(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lantlr/debug/ParserEventSupport;->newLineEvent:Lantlr/debug/NewLineEvent;

    .line 55
    .line 56
    iput-object p1, p0, Lantlr/debug/ParserEventSupport;->source:Ljava/lang/Object;

    .line 57
    .line 58
    return-void
.end method


# virtual methods
.method public addDoneListener(Lantlr/debug/ListenerBase;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->doneListeners:Ljava/util/Hashtable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/Hashtable;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lantlr/debug/ParserEventSupport;->doneListeners:Ljava/util/Hashtable;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->doneListeners:Ljava/util/Hashtable;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Integer;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    add-int/2addr v1, v0

    .line 28
    :cond_1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->doneListeners:Ljava/util/Hashtable;

    .line 29
    .line 30
    new-instance v2, Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-direct {v2, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public addMessageListener(Lantlr/debug/MessageListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->messageListeners:Ljava/util/Vector;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/Vector;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lantlr/debug/ParserEventSupport;->messageListeners:Ljava/util/Vector;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->messageListeners:Ljava/util/Vector;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->addDoneListener(Lantlr/debug/ListenerBase;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public addNewLineListener(Lantlr/debug/NewLineListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->newLineListeners:Ljava/util/Vector;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/Vector;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lantlr/debug/ParserEventSupport;->newLineListeners:Ljava/util/Vector;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->newLineListeners:Ljava/util/Vector;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->addDoneListener(Lantlr/debug/ListenerBase;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public addParserListener(Lantlr/debug/ParserListener;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lantlr/debug/ParserController;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lantlr/debug/ParserController;

    .line 7
    .line 8
    invoke-interface {v0, p0}, Lantlr/debug/ParserController;->setParserEventSupport(Lantlr/debug/ParserEventSupport;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lantlr/debug/ParserEventSupport;->controller:Lantlr/debug/ParserController;

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->addParserMatchListener(Lantlr/debug/ParserMatchListener;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->addParserTokenListener(Lantlr/debug/ParserTokenListener;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->addMessageListener(Lantlr/debug/MessageListener;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->addTraceListener(Lantlr/debug/TraceListener;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->addSemanticPredicateListener(Lantlr/debug/SemanticPredicateListener;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->addSyntacticPredicateListener(Lantlr/debug/SyntacticPredicateListener;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public addParserMatchListener(Lantlr/debug/ParserMatchListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/Vector;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->addDoneListener(Lantlr/debug/ListenerBase;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public addParserTokenListener(Lantlr/debug/ParserTokenListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->tokenListeners:Ljava/util/Vector;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/Vector;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lantlr/debug/ParserEventSupport;->tokenListeners:Ljava/util/Vector;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->tokenListeners:Ljava/util/Vector;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->addDoneListener(Lantlr/debug/ListenerBase;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public addSemanticPredicateListener(Lantlr/debug/SemanticPredicateListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->semPredListeners:Ljava/util/Vector;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/Vector;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lantlr/debug/ParserEventSupport;->semPredListeners:Ljava/util/Vector;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->semPredListeners:Ljava/util/Vector;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->addDoneListener(Lantlr/debug/ListenerBase;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public addSyntacticPredicateListener(Lantlr/debug/SyntacticPredicateListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->synPredListeners:Ljava/util/Vector;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/Vector;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lantlr/debug/ParserEventSupport;->synPredListeners:Ljava/util/Vector;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->synPredListeners:Ljava/util/Vector;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->addDoneListener(Lantlr/debug/ListenerBase;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public addTraceListener(Lantlr/debug/TraceListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->traceListeners:Ljava/util/Vector;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/Vector;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lantlr/debug/ParserEventSupport;->traceListeners:Ljava/util/Vector;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->traceListeners:Ljava/util/Vector;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->addDoneListener(Lantlr/debug/ListenerBase;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public fireConsume(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->tokenEvent:Lantlr/debug/ParserTokenEvent;

    .line 2
    .line 3
    sget v1, Lantlr/debug/ParserTokenEvent;->CONSUME:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-virtual {v0, v1, v2, p1}, Lantlr/debug/ParserTokenEvent;->setValues(III)V

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->tokenListeners:Ljava/util/Vector;

    .line 11
    .line 12
    invoke-virtual {p0, p1, v0}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public fireDoneParsing()V
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->traceEvent:Lantlr/debug/TraceEvent;

    .line 2
    .line 3
    sget v1, Lantlr/debug/TraceEvent;->DONE_PARSING:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2, v2, v2}, Lantlr/debug/TraceEvent;->setValues(IIII)V

    .line 7
    .line 8
    .line 9
    monitor-enter p0

    .line 10
    :try_start_0
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->doneListeners:Ljava/util/Hashtable;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    invoke-virtual {v0}, Ljava/util/Hashtable;->clone()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/util/Hashtable;

    .line 23
    .line 24
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/util/Hashtable;->keys()Ljava/util/Enumeration;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :goto_0
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lantlr/debug/ListenerBase;

    .line 43
    .line 44
    const/16 v2, 0xf

    .line 45
    .line 46
    invoke-virtual {p0, v2, v1}, Lantlr/debug/ParserEventSupport;->fireEvent(ILantlr/debug/ListenerBase;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    :goto_1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->controller:Lantlr/debug/ParserController;

    .line 51
    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    invoke-interface {v0}, Lantlr/debug/ParserController;->checkBreak()V

    .line 55
    .line 56
    .line 57
    :cond_3
    return-void

    .line 58
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 59
    throw v0
.end method

.method public fireEnterRule(III)V
    .locals 3

    .line 1
    iget v0, p0, Lantlr/debug/ParserEventSupport;->ruleDepth:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Lantlr/debug/ParserEventSupport;->ruleDepth:I

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->traceEvent:Lantlr/debug/TraceEvent;

    .line 8
    .line 9
    sget v2, Lantlr/debug/TraceEvent;->ENTER:I

    .line 10
    .line 11
    invoke-virtual {v0, v2, p1, p2, p3}, Lantlr/debug/TraceEvent;->setValues(IIII)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->traceListeners:Ljava/util/Vector;

    .line 15
    .line 16
    invoke-virtual {p0, v1, p1}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public fireEvent(ILantlr/debug/ListenerBase;)V
    .locals 2

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuffer;

    .line 7
    .line 8
    const-string v1, "bad type "

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 14
    .line 15
    .line 16
    const-string p1, " for fireEvent()"

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p2

    .line 29
    :pswitch_0
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->traceEvent:Lantlr/debug/TraceEvent;

    .line 30
    .line 31
    invoke-interface {p2, p1}, Lantlr/debug/ListenerBase;->doneParsing(Lantlr/debug/TraceEvent;)V

    .line 32
    .line 33
    .line 34
    goto/16 :goto_0

    .line 35
    .line 36
    :pswitch_1
    check-cast p2, Lantlr/debug/NewLineListener;

    .line 37
    .line 38
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->newLineEvent:Lantlr/debug/NewLineEvent;

    .line 39
    .line 40
    invoke-interface {p2, p1}, Lantlr/debug/NewLineListener;->hitNewLine(Lantlr/debug/NewLineEvent;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_0

    .line 44
    .line 45
    :pswitch_2
    check-cast p2, Lantlr/debug/SyntacticPredicateListener;

    .line 46
    .line 47
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->synPredEvent:Lantlr/debug/SyntacticPredicateEvent;

    .line 48
    .line 49
    invoke-interface {p2, p1}, Lantlr/debug/SyntacticPredicateListener;->syntacticPredicateSucceeded(Lantlr/debug/SyntacticPredicateEvent;)V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_0

    .line 53
    .line 54
    :pswitch_3
    check-cast p2, Lantlr/debug/SyntacticPredicateListener;

    .line 55
    .line 56
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->synPredEvent:Lantlr/debug/SyntacticPredicateEvent;

    .line 57
    .line 58
    invoke-interface {p2, p1}, Lantlr/debug/SyntacticPredicateListener;->syntacticPredicateStarted(Lantlr/debug/SyntacticPredicateEvent;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :pswitch_4
    check-cast p2, Lantlr/debug/SyntacticPredicateListener;

    .line 63
    .line 64
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->synPredEvent:Lantlr/debug/SyntacticPredicateEvent;

    .line 65
    .line 66
    invoke-interface {p2, p1}, Lantlr/debug/SyntacticPredicateListener;->syntacticPredicateFailed(Lantlr/debug/SyntacticPredicateEvent;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :pswitch_5
    check-cast p2, Lantlr/debug/SemanticPredicateListener;

    .line 71
    .line 72
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->semPredEvent:Lantlr/debug/SemanticPredicateEvent;

    .line 73
    .line 74
    invoke-interface {p2, p1}, Lantlr/debug/SemanticPredicateListener;->semanticPredicateEvaluated(Lantlr/debug/SemanticPredicateEvent;)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :pswitch_6
    check-cast p2, Lantlr/debug/MessageListener;

    .line 79
    .line 80
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->messageEvent:Lantlr/debug/MessageEvent;

    .line 81
    .line 82
    invoke-interface {p2, p1}, Lantlr/debug/MessageListener;->reportWarning(Lantlr/debug/MessageEvent;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :pswitch_7
    check-cast p2, Lantlr/debug/MessageListener;

    .line 87
    .line 88
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->messageEvent:Lantlr/debug/MessageEvent;

    .line 89
    .line 90
    invoke-interface {p2, p1}, Lantlr/debug/MessageListener;->reportError(Lantlr/debug/MessageEvent;)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :pswitch_8
    check-cast p2, Lantlr/debug/ParserMatchListener;

    .line 95
    .line 96
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    .line 97
    .line 98
    invoke-interface {p2, p1}, Lantlr/debug/ParserMatchListener;->parserMismatchNot(Lantlr/debug/ParserMatchEvent;)V

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :pswitch_9
    check-cast p2, Lantlr/debug/ParserMatchListener;

    .line 103
    .line 104
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    .line 105
    .line 106
    invoke-interface {p2, p1}, Lantlr/debug/ParserMatchListener;->parserMismatch(Lantlr/debug/ParserMatchEvent;)V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :pswitch_a
    check-cast p2, Lantlr/debug/ParserMatchListener;

    .line 111
    .line 112
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    .line 113
    .line 114
    invoke-interface {p2, p1}, Lantlr/debug/ParserMatchListener;->parserMatchNot(Lantlr/debug/ParserMatchEvent;)V

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :pswitch_b
    check-cast p2, Lantlr/debug/ParserMatchListener;

    .line 119
    .line 120
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    .line 121
    .line 122
    invoke-interface {p2, p1}, Lantlr/debug/ParserMatchListener;->parserMatch(Lantlr/debug/ParserMatchEvent;)V

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :pswitch_c
    check-cast p2, Lantlr/debug/ParserTokenListener;

    .line 127
    .line 128
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->tokenEvent:Lantlr/debug/ParserTokenEvent;

    .line 129
    .line 130
    invoke-interface {p2, p1}, Lantlr/debug/ParserTokenListener;->parserLA(Lantlr/debug/ParserTokenEvent;)V

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :pswitch_d
    check-cast p2, Lantlr/debug/TraceListener;

    .line 135
    .line 136
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->traceEvent:Lantlr/debug/TraceEvent;

    .line 137
    .line 138
    invoke-interface {p2, p1}, Lantlr/debug/TraceListener;->exitRule(Lantlr/debug/TraceEvent;)V

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :pswitch_e
    check-cast p2, Lantlr/debug/TraceListener;

    .line 143
    .line 144
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->traceEvent:Lantlr/debug/TraceEvent;

    .line 145
    .line 146
    invoke-interface {p2, p1}, Lantlr/debug/TraceListener;->enterRule(Lantlr/debug/TraceEvent;)V

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :pswitch_f
    check-cast p2, Lantlr/debug/ParserTokenListener;

    .line 151
    .line 152
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->tokenEvent:Lantlr/debug/ParserTokenEvent;

    .line 153
    .line 154
    invoke-interface {p2, p1}, Lantlr/debug/ParserTokenListener;->parserConsume(Lantlr/debug/ParserTokenEvent;)V

    .line 155
    .line 156
    .line 157
    :goto_0
    return-void

    .line 158
    nop

    .line 159
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public fireEvents(ILjava/util/Vector;)V
    .locals 2

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    :goto_0
    invoke-virtual {p2}, Ljava/util/Vector;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    invoke-virtual {p2, v0}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lantlr/debug/ListenerBase;

    .line 16
    .line 17
    invoke-virtual {p0, p1, v1}, Lantlr/debug/ParserEventSupport;->fireEvent(ILantlr/debug/ListenerBase;)V

    .line 18
    .line 19
    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    :goto_1
    iget-object p1, p0, Lantlr/debug/ParserEventSupport;->controller:Lantlr/debug/ParserController;

    .line 24
    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    invoke-interface {p1}, Lantlr/debug/ParserController;->checkBreak()V

    .line 28
    .line 29
    .line 30
    :cond_2
    return-void
.end method

.method public fireExitRule(III)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->traceEvent:Lantlr/debug/TraceEvent;

    .line 2
    .line 3
    sget v1, Lantlr/debug/TraceEvent;->EXIT:I

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1, p2, p3}, Lantlr/debug/TraceEvent;->setValues(IIII)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x2

    .line 9
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->traceListeners:Ljava/util/Vector;

    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    .line 12
    .line 13
    .line 14
    iget p1, p0, Lantlr/debug/ParserEventSupport;->ruleDepth:I

    .line 15
    .line 16
    add-int/lit8 p1, p1, -0x1

    .line 17
    .line 18
    iput p1, p0, Lantlr/debug/ParserEventSupport;->ruleDepth:I

    .line 19
    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lantlr/debug/ParserEventSupport;->fireDoneParsing()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public fireLA(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->tokenEvent:Lantlr/debug/ParserTokenEvent;

    .line 2
    .line 3
    sget v1, Lantlr/debug/ParserTokenEvent;->LA:I

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1, p2}, Lantlr/debug/ParserTokenEvent;->setValues(III)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x3

    .line 9
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->tokenListeners:Ljava/util/Vector;

    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public fireMatch(CI)V
    .locals 8

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    sget v1, Lantlr/debug/ParserMatchEvent;->CHAR:I

    new-instance v3, Ljava/lang/Character;

    invoke-direct {v3, p1}, Ljava/lang/Character;-><init>(C)V

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v4, 0x0

    move v2, p1

    move v5, p2

    invoke-virtual/range {v0 .. v7}, Lantlr/debug/ParserMatchEvent;->setValues(IILjava/lang/Object;Ljava/lang/String;IZZ)V

    const/4 p1, 0x4

    .line 2
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireMatch(CLantlr/collections/impl/BitSet;I)V
    .locals 8

    .line 3
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    sget v1, Lantlr/debug/ParserMatchEvent;->CHAR_BITSET:I

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v4, 0x0

    move v2, p1

    move-object v3, p2

    move v5, p3

    invoke-virtual/range {v0 .. v7}, Lantlr/debug/ParserMatchEvent;->setValues(IILjava/lang/Object;Ljava/lang/String;IZZ)V

    const/4 p1, 0x4

    .line 4
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireMatch(CLjava/lang/String;I)V
    .locals 8

    .line 5
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    sget v1, Lantlr/debug/ParserMatchEvent;->CHAR_RANGE:I

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v4, 0x0

    move v2, p1

    move-object v3, p2

    move v5, p3

    invoke-virtual/range {v0 .. v7}, Lantlr/debug/ParserMatchEvent;->setValues(IILjava/lang/Object;Ljava/lang/String;IZZ)V

    const/4 p1, 0x4

    .line 6
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireMatch(ILantlr/collections/impl/BitSet;Ljava/lang/String;I)V
    .locals 8

    .line 7
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    sget v1, Lantlr/debug/ParserMatchEvent;->BITSET:I

    const/4 v6, 0x0

    const/4 v7, 0x1

    move v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-virtual/range {v0 .. v7}, Lantlr/debug/ParserMatchEvent;->setValues(IILjava/lang/Object;Ljava/lang/String;IZZ)V

    const/4 p1, 0x4

    .line 8
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireMatch(ILjava/lang/String;I)V
    .locals 8

    .line 9
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    sget v1, Lantlr/debug/ParserMatchEvent;->TOKEN:I

    new-instance v3, Ljava/lang/Integer;

    invoke-direct {v3, p1}, Ljava/lang/Integer;-><init>(I)V

    const/4 v6, 0x0

    const/4 v7, 0x1

    move v2, p1

    move-object v4, p2

    move v5, p3

    invoke-virtual/range {v0 .. v7}, Lantlr/debug/ParserMatchEvent;->setValues(IILjava/lang/Object;Ljava/lang/String;IZZ)V

    const/4 p1, 0x4

    .line 10
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireMatch(Ljava/lang/String;I)V
    .locals 8

    .line 11
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    sget v1, Lantlr/debug/ParserMatchEvent;->STRING:I

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v2, 0x0

    const/4 v4, 0x0

    move-object v3, p1

    move v5, p2

    invoke-virtual/range {v0 .. v7}, Lantlr/debug/ParserMatchEvent;->setValues(IILjava/lang/Object;Ljava/lang/String;IZZ)V

    const/4 p1, 0x4

    .line 12
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireMatchNot(CCI)V
    .locals 8

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    sget v1, Lantlr/debug/ParserMatchEvent;->CHAR:I

    new-instance v3, Ljava/lang/Character;

    invoke-direct {v3, p2}, Ljava/lang/Character;-><init>(C)V

    const/4 v6, 0x1

    const/4 v7, 0x1

    const/4 v4, 0x0

    move v2, p1

    move v5, p3

    invoke-virtual/range {v0 .. v7}, Lantlr/debug/ParserMatchEvent;->setValues(IILjava/lang/Object;Ljava/lang/String;IZZ)V

    const/4 p1, 0x5

    .line 2
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireMatchNot(IILjava/lang/String;I)V
    .locals 8

    .line 3
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    sget v1, Lantlr/debug/ParserMatchEvent;->TOKEN:I

    new-instance v3, Ljava/lang/Integer;

    invoke-direct {v3, p2}, Ljava/lang/Integer;-><init>(I)V

    const/4 v6, 0x1

    const/4 v7, 0x1

    move v2, p1

    move-object v4, p3

    move v5, p4

    invoke-virtual/range {v0 .. v7}, Lantlr/debug/ParserMatchEvent;->setValues(IILjava/lang/Object;Ljava/lang/String;IZZ)V

    const/4 p1, 0x5

    .line 4
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireMismatch(CCI)V
    .locals 8

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    sget v1, Lantlr/debug/ParserMatchEvent;->CHAR:I

    new-instance v3, Ljava/lang/Character;

    invoke-direct {v3, p2}, Ljava/lang/Character;-><init>(C)V

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v4, 0x0

    move v2, p1

    move v5, p3

    invoke-virtual/range {v0 .. v7}, Lantlr/debug/ParserMatchEvent;->setValues(IILjava/lang/Object;Ljava/lang/String;IZZ)V

    const/4 p1, 0x6

    .line 2
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireMismatch(CLantlr/collections/impl/BitSet;I)V
    .locals 8

    .line 3
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    sget v1, Lantlr/debug/ParserMatchEvent;->CHAR_BITSET:I

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v4, 0x0

    move v2, p1

    move-object v3, p2

    move v5, p3

    invoke-virtual/range {v0 .. v7}, Lantlr/debug/ParserMatchEvent;->setValues(IILjava/lang/Object;Ljava/lang/String;IZZ)V

    const/4 p1, 0x6

    .line 4
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireMismatch(CLjava/lang/String;I)V
    .locals 8

    .line 5
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    sget v1, Lantlr/debug/ParserMatchEvent;->CHAR_RANGE:I

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v4, 0x0

    move v2, p1

    move-object v3, p2

    move v5, p3

    invoke-virtual/range {v0 .. v7}, Lantlr/debug/ParserMatchEvent;->setValues(IILjava/lang/Object;Ljava/lang/String;IZZ)V

    const/4 p1, 0x6

    .line 6
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireMismatch(IILjava/lang/String;I)V
    .locals 8

    .line 7
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    sget v1, Lantlr/debug/ParserMatchEvent;->TOKEN:I

    new-instance v3, Ljava/lang/Integer;

    invoke-direct {v3, p2}, Ljava/lang/Integer;-><init>(I)V

    const/4 v6, 0x0

    const/4 v7, 0x0

    move v2, p1

    move-object v4, p3

    move v5, p4

    invoke-virtual/range {v0 .. v7}, Lantlr/debug/ParserMatchEvent;->setValues(IILjava/lang/Object;Ljava/lang/String;IZZ)V

    const/4 p1, 0x6

    .line 8
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireMismatch(ILantlr/collections/impl/BitSet;Ljava/lang/String;I)V
    .locals 8

    .line 9
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    sget v1, Lantlr/debug/ParserMatchEvent;->BITSET:I

    const/4 v6, 0x0

    const/4 v7, 0x1

    move v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-virtual/range {v0 .. v7}, Lantlr/debug/ParserMatchEvent;->setValues(IILjava/lang/Object;Ljava/lang/String;IZZ)V

    const/4 p1, 0x6

    .line 10
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireMismatch(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 8

    .line 11
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    sget v1, Lantlr/debug/ParserMatchEvent;->STRING:I

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v2, 0x0

    move-object v3, p2

    move-object v4, p1

    move v5, p3

    invoke-virtual/range {v0 .. v7}, Lantlr/debug/ParserMatchEvent;->setValues(IILjava/lang/Object;Ljava/lang/String;IZZ)V

    const/4 p1, 0x6

    .line 12
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireMismatchNot(CCI)V
    .locals 8

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    sget v1, Lantlr/debug/ParserMatchEvent;->CHAR:I

    new-instance v3, Ljava/lang/Character;

    invoke-direct {v3, p2}, Ljava/lang/Character;-><init>(C)V

    const/4 v6, 0x1

    const/4 v7, 0x1

    const/4 v4, 0x0

    move v2, p1

    move v5, p3

    invoke-virtual/range {v0 .. v7}, Lantlr/debug/ParserMatchEvent;->setValues(IILjava/lang/Object;Ljava/lang/String;IZZ)V

    const/4 p1, 0x7

    .line 2
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireMismatchNot(IILjava/lang/String;I)V
    .locals 8

    .line 3
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchEvent:Lantlr/debug/ParserMatchEvent;

    sget v1, Lantlr/debug/ParserMatchEvent;->TOKEN:I

    new-instance v3, Ljava/lang/Integer;

    invoke-direct {v3, p2}, Ljava/lang/Integer;-><init>(I)V

    const/4 v6, 0x1

    const/4 v7, 0x1

    move v2, p1

    move-object v4, p3

    move v5, p4

    invoke-virtual/range {v0 .. v7}, Lantlr/debug/ParserMatchEvent;->setValues(IILjava/lang/Object;Ljava/lang/String;IZZ)V

    const/4 p1, 0x7

    .line 4
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireNewLine(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->newLineEvent:Lantlr/debug/NewLineEvent;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/NewLineEvent;->setValues(I)V

    .line 4
    .line 5
    .line 6
    const/16 p1, 0xe

    .line 7
    .line 8
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->newLineListeners:Ljava/util/Vector;

    .line 9
    .line 10
    invoke-virtual {p0, p1, v0}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public fireReportError(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->messageEvent:Lantlr/debug/MessageEvent;

    sget v1, Lantlr/debug/MessageEvent;->ERROR:I

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Lantlr/debug/MessageEvent;->setValues(ILjava/lang/String;)V

    const/16 p1, 0x8

    .line 2
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->messageListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, v0}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireReportError(Ljava/lang/String;)V
    .locals 2

    .line 3
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->messageEvent:Lantlr/debug/MessageEvent;

    sget v1, Lantlr/debug/MessageEvent;->ERROR:I

    invoke-virtual {v0, v1, p1}, Lantlr/debug/MessageEvent;->setValues(ILjava/lang/String;)V

    const/16 p1, 0x8

    .line 4
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->messageListeners:Ljava/util/Vector;

    invoke-virtual {p0, p1, v0}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    return-void
.end method

.method public fireReportWarning(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->messageEvent:Lantlr/debug/MessageEvent;

    .line 2
    .line 3
    sget v1, Lantlr/debug/MessageEvent;->WARNING:I

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Lantlr/debug/MessageEvent;->setValues(ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/16 p1, 0x9

    .line 9
    .line 10
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->messageListeners:Ljava/util/Vector;

    .line 11
    .line 12
    invoke-virtual {p0, p1, v0}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public fireSemanticPredicateEvaluated(IIZI)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->semPredEvent:Lantlr/debug/SemanticPredicateEvent;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lantlr/debug/SemanticPredicateEvent;->setValues(IIZI)V

    .line 4
    .line 5
    .line 6
    const/16 p1, 0xa

    .line 7
    .line 8
    iget-object p2, p0, Lantlr/debug/ParserEventSupport;->semPredListeners:Ljava/util/Vector;

    .line 9
    .line 10
    invoke-virtual {p0, p1, p2}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    .line 11
    .line 12
    .line 13
    return p3
.end method

.method public fireSyntacticPredicateFailed(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->synPredEvent:Lantlr/debug/SyntacticPredicateEvent;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1, p1}, Lantlr/debug/SyntacticPredicateEvent;->setValues(II)V

    .line 5
    .line 6
    .line 7
    const/16 p1, 0xb

    .line 8
    .line 9
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->synPredListeners:Ljava/util/Vector;

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public fireSyntacticPredicateStarted(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->synPredEvent:Lantlr/debug/SyntacticPredicateEvent;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1, p1}, Lantlr/debug/SyntacticPredicateEvent;->setValues(II)V

    .line 5
    .line 6
    .line 7
    const/16 p1, 0xc

    .line 8
    .line 9
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->synPredListeners:Ljava/util/Vector;

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public fireSyntacticPredicateSucceeded(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->synPredEvent:Lantlr/debug/SyntacticPredicateEvent;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1, p1}, Lantlr/debug/SyntacticPredicateEvent;->setValues(II)V

    .line 5
    .line 6
    .line 7
    const/16 p1, 0xd

    .line 8
    .line 9
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->synPredListeners:Ljava/util/Vector;

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, Lantlr/debug/ParserEventSupport;->fireEvents(ILjava/util/Vector;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public refresh(Ljava/util/Vector;)V
    .locals 2

    .line 1
    monitor-enter p1

    .line 2
    :try_start_0
    invoke-virtual {p1}, Ljava/util/Vector;->clone()Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    check-cast v0, Ljava/util/Vector;

    .line 7
    .line 8
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    :goto_0
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-lt p1, v1, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-virtual {v0, p1}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lantlr/debug/ListenerBase;

    .line 24
    .line 25
    invoke-interface {v1}, Lantlr/debug/ListenerBase;->refresh()V

    .line 26
    .line 27
    .line 28
    add-int/lit8 p1, p1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    :goto_1
    return-void

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    throw v0
.end method

.method public refreshListeners()V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lantlr/debug/ParserEventSupport;->refresh(Ljava/util/Vector;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->messageListeners:Ljava/util/Vector;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lantlr/debug/ParserEventSupport;->refresh(Ljava/util/Vector;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->tokenListeners:Ljava/util/Vector;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lantlr/debug/ParserEventSupport;->refresh(Ljava/util/Vector;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->traceListeners:Ljava/util/Vector;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lantlr/debug/ParserEventSupport;->refresh(Ljava/util/Vector;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->semPredListeners:Ljava/util/Vector;

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lantlr/debug/ParserEventSupport;->refresh(Ljava/util/Vector;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->synPredListeners:Ljava/util/Vector;

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lantlr/debug/ParserEventSupport;->refresh(Ljava/util/Vector;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public removeDoneListener(Lantlr/debug/ListenerBase;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->doneListeners:Ljava/util/Hashtable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/lang/Integer;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    add-int/lit8 v0, v0, -0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    :goto_0
    if-nez v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->doneListeners:Ljava/util/Hashtable;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    iget-object v1, p0, Lantlr/debug/ParserEventSupport;->doneListeners:Ljava/util/Hashtable;

    .line 31
    .line 32
    new-instance v2, Ljava/lang/Integer;

    .line 33
    .line 34
    invoke-direct {v2, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, p1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    :goto_1
    return-void
.end method

.method public removeMessageListener(Lantlr/debug/MessageListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->messageListeners:Ljava/util/Vector;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/Vector;->removeElement(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->removeDoneListener(Lantlr/debug/ListenerBase;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public removeNewLineListener(Lantlr/debug/NewLineListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->newLineListeners:Ljava/util/Vector;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/Vector;->removeElement(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->removeDoneListener(Lantlr/debug/ListenerBase;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public removeParserListener(Lantlr/debug/ParserListener;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->removeParserMatchListener(Lantlr/debug/ParserMatchListener;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->removeMessageListener(Lantlr/debug/MessageListener;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->removeParserTokenListener(Lantlr/debug/ParserTokenListener;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->removeTraceListener(Lantlr/debug/TraceListener;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->removeSemanticPredicateListener(Lantlr/debug/SemanticPredicateListener;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->removeSyntacticPredicateListener(Lantlr/debug/SyntacticPredicateListener;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public removeParserMatchListener(Lantlr/debug/ParserMatchListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->matchListeners:Ljava/util/Vector;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/Vector;->removeElement(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->removeDoneListener(Lantlr/debug/ListenerBase;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public removeParserTokenListener(Lantlr/debug/ParserTokenListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->tokenListeners:Ljava/util/Vector;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/Vector;->removeElement(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->removeDoneListener(Lantlr/debug/ListenerBase;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public removeSemanticPredicateListener(Lantlr/debug/SemanticPredicateListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->semPredListeners:Ljava/util/Vector;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/Vector;->removeElement(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->removeDoneListener(Lantlr/debug/ListenerBase;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public removeSyntacticPredicateListener(Lantlr/debug/SyntacticPredicateListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->synPredListeners:Ljava/util/Vector;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/Vector;->removeElement(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->removeDoneListener(Lantlr/debug/ListenerBase;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public removeTraceListener(Lantlr/debug/TraceListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/ParserEventSupport;->traceListeners:Ljava/util/Vector;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/Vector;->removeElement(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/debug/ParserEventSupport;->removeDoneListener(Lantlr/debug/ListenerBase;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
