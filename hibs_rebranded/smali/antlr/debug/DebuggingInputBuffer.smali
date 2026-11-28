.class public Lantlr/debug/DebuggingInputBuffer;
.super Lantlr/InputBuffer;
.source "SourceFile"


# instance fields
.field private buffer:Lantlr/InputBuffer;

.field private debugMode:Z

.field private inputBufferEventSupport:Lantlr/debug/InputBufferEventSupport;


# direct methods
.method public constructor <init>(Lantlr/InputBuffer;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lantlr/InputBuffer;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lantlr/debug/DebuggingInputBuffer;->debugMode:Z

    .line 6
    .line 7
    iput-object p1, p0, Lantlr/debug/DebuggingInputBuffer;->buffer:Lantlr/InputBuffer;

    .line 8
    .line 9
    new-instance p1, Lantlr/debug/InputBufferEventSupport;

    .line 10
    .line 11
    invoke-direct {p1, p0}, Lantlr/debug/InputBufferEventSupport;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lantlr/debug/DebuggingInputBuffer;->inputBufferEventSupport:Lantlr/debug/InputBufferEventSupport;

    .line 15
    .line 16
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
    iget-object v0, p0, Lantlr/debug/DebuggingInputBuffer;->buffer:Lantlr/InputBuffer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/InputBuffer;->LA(I)C

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-boolean v1, p0, Lantlr/debug/DebuggingInputBuffer;->debugMode:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lantlr/debug/DebuggingInputBuffer;->inputBufferEventSupport:Lantlr/debug/InputBufferEventSupport;

    .line 12
    .line 13
    invoke-virtual {v1, v0, p1}, Lantlr/debug/InputBufferEventSupport;->fireLA(CI)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return v0
.end method

.method public addInputBufferListener(Lantlr/debug/InputBufferListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/DebuggingInputBuffer;->inputBufferEventSupport:Lantlr/debug/InputBufferEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/debug/InputBufferEventSupport;->addInputBufferListener(Lantlr/debug/InputBufferListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public consume()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lantlr/debug/DebuggingInputBuffer;->buffer:Lantlr/InputBuffer;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lantlr/InputBuffer;->LA(I)C

    .line 5
    .line 6
    .line 7
    move-result v0
    :try_end_0
    .catch Lantlr/CharStreamException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    goto :goto_0

    .line 9
    :catch_0
    const/16 v0, 0x20

    .line 10
    .line 11
    :goto_0
    iget-object v1, p0, Lantlr/debug/DebuggingInputBuffer;->buffer:Lantlr/InputBuffer;

    .line 12
    .line 13
    invoke-virtual {v1}, Lantlr/InputBuffer;->consume()V

    .line 14
    .line 15
    .line 16
    iget-boolean v1, p0, Lantlr/debug/DebuggingInputBuffer;->debugMode:Z

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    iget-object v1, p0, Lantlr/debug/DebuggingInputBuffer;->inputBufferEventSupport:Lantlr/debug/InputBufferEventSupport;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Lantlr/debug/InputBufferEventSupport;->fireConsume(C)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public fill(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/CharStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/debug/DebuggingInputBuffer;->buffer:Lantlr/InputBuffer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/InputBuffer;->fill(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getInputBufferListeners()Ljava/util/Vector;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/DebuggingInputBuffer;->inputBufferEventSupport:Lantlr/debug/InputBufferEventSupport;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/debug/InputBufferEventSupport;->getInputBufferListeners()Ljava/util/Vector;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public isDebugMode()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/debug/DebuggingInputBuffer;->debugMode:Z

    .line 2
    .line 3
    return v0
.end method

.method public isMarked()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/DebuggingInputBuffer;->buffer:Lantlr/InputBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/InputBuffer;->isMarked()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public mark()I
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/debug/DebuggingInputBuffer;->buffer:Lantlr/InputBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/InputBuffer;->mark()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lantlr/debug/DebuggingInputBuffer;->inputBufferEventSupport:Lantlr/debug/InputBufferEventSupport;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Lantlr/debug/InputBufferEventSupport;->fireMark(I)V

    .line 10
    .line 11
    .line 12
    return v0
.end method

.method public removeInputBufferListener(Lantlr/debug/InputBufferListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/DebuggingInputBuffer;->inputBufferEventSupport:Lantlr/debug/InputBufferEventSupport;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lantlr/debug/InputBufferEventSupport;->removeInputBufferListener(Lantlr/debug/InputBufferListener;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public rewind(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/debug/DebuggingInputBuffer;->buffer:Lantlr/InputBuffer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/InputBuffer;->rewind(I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lantlr/debug/DebuggingInputBuffer;->inputBufferEventSupport:Lantlr/debug/InputBufferEventSupport;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lantlr/debug/InputBufferEventSupport;->fireRewind(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setDebugMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lantlr/debug/DebuggingInputBuffer;->debugMode:Z

    .line 2
    .line 3
    return-void
.end method
