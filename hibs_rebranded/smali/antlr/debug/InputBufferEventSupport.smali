.class public Lantlr/debug/InputBufferEventSupport;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field protected static final CONSUME:I = 0x0

.field protected static final LA:I = 0x1

.field protected static final MARK:I = 0x2

.field protected static final REWIND:I = 0x3


# instance fields
.field private inputBufferEvent:Lantlr/debug/InputBufferEvent;

.field private inputBufferListeners:Ljava/util/Vector;

.field private source:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lantlr/debug/InputBufferEvent;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Lantlr/debug/InputBufferEvent;-><init>(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferEvent:Lantlr/debug/InputBufferEvent;

    .line 10
    .line 11
    iput-object p1, p0, Lantlr/debug/InputBufferEventSupport;->source:Ljava/lang/Object;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public addInputBufferListener(Lantlr/debug/InputBufferListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferListeners:Ljava/util/Vector;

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
    iput-object v0, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferListeners:Ljava/util/Vector;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferListeners:Ljava/util/Vector;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public fireConsume(C)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferEvent:Lantlr/debug/InputBufferEvent;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1, p1, v1}, Lantlr/debug/InputBufferEvent;->setValues(ICI)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferListeners:Ljava/util/Vector;

    .line 8
    .line 9
    invoke-virtual {p0, v1, p1}, Lantlr/debug/InputBufferEventSupport;->fireEvents(ILjava/util/Vector;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public fireEvent(ILantlr/debug/ListenerBase;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_2

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p1, v0, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    check-cast p2, Lantlr/debug/InputBufferListener;

    .line 13
    .line 14
    iget-object p1, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferEvent:Lantlr/debug/InputBufferEvent;

    .line 15
    .line 16
    invoke-interface {p2, p1}, Lantlr/debug/InputBufferListener;->inputBufferRewind(Lantlr/debug/InputBufferEvent;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    new-instance v0, Ljava/lang/StringBuffer;

    .line 23
    .line 24
    const-string v1, "bad type "

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 30
    .line 31
    .line 32
    const-string p1, " for fireEvent()"

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p2

    .line 45
    :cond_1
    check-cast p2, Lantlr/debug/InputBufferListener;

    .line 46
    .line 47
    iget-object p1, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferEvent:Lantlr/debug/InputBufferEvent;

    .line 48
    .line 49
    invoke-interface {p2, p1}, Lantlr/debug/InputBufferListener;->inputBufferMark(Lantlr/debug/InputBufferEvent;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    check-cast p2, Lantlr/debug/InputBufferListener;

    .line 54
    .line 55
    iget-object p1, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferEvent:Lantlr/debug/InputBufferEvent;

    .line 56
    .line 57
    invoke-interface {p2, p1}, Lantlr/debug/InputBufferListener;->inputBufferLA(Lantlr/debug/InputBufferEvent;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    check-cast p2, Lantlr/debug/InputBufferListener;

    .line 62
    .line 63
    iget-object p1, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferEvent:Lantlr/debug/InputBufferEvent;

    .line 64
    .line 65
    invoke-interface {p2, p1}, Lantlr/debug/InputBufferListener;->inputBufferConsume(Lantlr/debug/InputBufferEvent;)V

    .line 66
    .line 67
    .line 68
    :goto_0
    return-void
.end method

.method public fireEvents(ILjava/util/Vector;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    :try_start_0
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    goto :goto_2

    .line 8
    :cond_0
    invoke-virtual {p2}, Ljava/util/Vector;->clone()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    check-cast p2, Ljava/util/Vector;

    .line 13
    .line 14
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    if-eqz p2, :cond_2

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    :goto_0
    invoke-virtual {p2}, Ljava/util/Vector;->size()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-lt v0, v1, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    invoke-virtual {p2, v0}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lantlr/debug/ListenerBase;

    .line 30
    .line 31
    invoke-virtual {p0, p1, v1}, Lantlr/debug/InputBufferEventSupport;->fireEvent(ILantlr/debug/ListenerBase;)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v0, v0, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    :goto_1
    return-void

    .line 38
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    throw p1
.end method

.method public fireLA(CI)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferEvent:Lantlr/debug/InputBufferEvent;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1, p1, p2}, Lantlr/debug/InputBufferEvent;->setValues(ICI)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferListeners:Ljava/util/Vector;

    .line 8
    .line 9
    invoke-virtual {p0, v1, p1}, Lantlr/debug/InputBufferEventSupport;->fireEvents(ILjava/util/Vector;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public fireMark(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferEvent:Lantlr/debug/InputBufferEvent;

    .line 2
    .line 3
    const/16 v1, 0x20

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-virtual {v0, v2, v1, p1}, Lantlr/debug/InputBufferEvent;->setValues(ICI)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferListeners:Ljava/util/Vector;

    .line 10
    .line 11
    invoke-virtual {p0, v2, p1}, Lantlr/debug/InputBufferEventSupport;->fireEvents(ILjava/util/Vector;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public fireRewind(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferEvent:Lantlr/debug/InputBufferEvent;

    .line 2
    .line 3
    const/16 v1, 0x20

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    invoke-virtual {v0, v2, v1, p1}, Lantlr/debug/InputBufferEvent;->setValues(ICI)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferListeners:Ljava/util/Vector;

    .line 10
    .line 11
    invoke-virtual {p0, v2, p1}, Lantlr/debug/InputBufferEventSupport;->fireEvents(ILjava/util/Vector;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public getInputBufferListeners()Ljava/util/Vector;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferListeners:Ljava/util/Vector;

    .line 2
    .line 3
    return-object v0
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
    iget-object v0, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferListeners:Ljava/util/Vector;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lantlr/debug/InputBufferEventSupport;->refresh(Ljava/util/Vector;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeInputBufferListener(Lantlr/debug/InputBufferListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/InputBufferEventSupport;->inputBufferListeners:Ljava/util/Vector;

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
    return-void
.end method
