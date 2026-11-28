.class public Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;
.super Ljava/io/OutputStream;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/CircularByteBuffer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "CircularByteBufferOutputStream"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/CircularByteBuffer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/CircularByteBuffer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public close()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 5
    .line 6
    iget-boolean v1, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->outputStreamClosed:Z

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->flush()V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    iput-boolean v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->outputStreamClosed:Z

    .line 20
    .line 21
    monitor-exit v0

    .line 22
    return-void

    .line 23
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    throw v1
.end method

.method public flush()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 5
    .line 6
    iget-boolean v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->outputStreamClosed:Z

    .line 7
    .line 8
    if-nez v2, :cond_1

    .line 9
    .line 10
    iget-boolean v1, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->inputStreamClosed:Z

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v1, Ljava/io/IOException;

    .line 19
    .line 20
    const-string v2, "Buffer closed by inputStream; cannot flush."

    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v1

    .line 26
    :cond_1
    new-instance v1, Ljava/io/IOException;

    .line 27
    .line 28
    const-string v2, "OutputStream has been closed; cannot flush a closed OutputStream."

    .line 29
    .line 30
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw v1

    .line 34
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw v1
.end method

.method public write(I)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x0

    :cond_0
    :goto_0
    if-nez v1, :cond_8

    .line 25
    iget-object v2, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    monitor-enter v2

    .line 26
    :try_start_0
    iget-object v3, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-boolean v4, v3, Lcom/auraudio/music/tools/CircularByteBuffer;->outputStreamClosed:Z

    if-nez v4, :cond_7

    .line 27
    iget-boolean v4, v3, Lcom/auraudio/music/tools/CircularByteBuffer;->inputStreamClosed:Z

    if-nez v4, :cond_6

    .line 28
    invoke-static {v3}, Lcom/auraudio/music/tools/CircularByteBuffer;->access$200(Lcom/auraudio/music/tools/CircularByteBuffer;)I

    move-result v3

    .line 29
    :goto_1
    iget-object v4, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-boolean v4, v4, Lcom/auraudio/music/tools/CircularByteBuffer;->infinite:Z

    const/4 v5, 0x1

    if-eqz v4, :cond_1

    if-ge v3, v5, :cond_1

    .line 30
    iget-object v3, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    invoke-static {v3}, Lcom/auraudio/music/tools/CircularByteBuffer;->access$300(Lcom/auraudio/music/tools/CircularByteBuffer;)V

    .line 31
    iget-object v3, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    invoke-static {v3}, Lcom/auraudio/music/tools/CircularByteBuffer;->access$200(Lcom/auraudio/music/tools/CircularByteBuffer;)I

    move-result v3

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    .line 32
    :cond_1
    iget-object v4, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-boolean v6, v4, Lcom/auraudio/music/tools/CircularByteBuffer;->blockingWrite:Z

    if-nez v6, :cond_3

    if-lt v3, v5, :cond_2

    goto :goto_2

    :cond_2
    new-instance p1, Lcom/auraudio/music/tools/BufferOverflowException;

    const-string v0, "CircularByteBuffer is full; cannot write 1 byte"

    invoke-direct {p1, v0}, Lcom/auraudio/music/tools/BufferOverflowException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    :goto_2
    if-lez v3, :cond_5

    .line 33
    iget-object v1, v4, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    iget v3, v4, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    and-int/lit16 v4, p1, 0xff

    int-to-byte v4, v4

    aput-byte v4, v1, v3

    .line 34
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget v3, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    add-int/2addr v3, v5

    iput v3, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    .line 35
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget v1, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    iget-object v3, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-object v4, v3, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    array-length v4, v4

    if-ne v1, v4, :cond_4

    .line 36
    iput v0, v3, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    :cond_4
    const/4 v1, 0x1

    .line 37
    :cond_5
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v1, :cond_0

    const-wide/16 v2, 0x64

    .line 38
    :try_start_1
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    .line 39
    :catch_0
    new-instance p1, Ljava/io/IOException;

    const-string v0, "Waiting for available space in buffer interrupted."

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 40
    :cond_6
    :try_start_2
    new-instance p1, Ljava/io/IOException;

    const-string v0, "Buffer closed by InputStream; cannot write to a closed buffer."

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 41
    :cond_7
    new-instance p1, Ljava/io/IOException;

    const-string v0, "OutputStream has been closed; cannot write to a closed OutputStream."

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 42
    :goto_3
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    :cond_8
    return-void
.end method

.method public write([B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->write([BII)V

    return-void
.end method

.method public write([BII)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    :cond_0
    :goto_0
    if-lez p3, :cond_9

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    monitor-enter v0

    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-boolean v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->outputStreamClosed:Z

    if-nez v2, :cond_8

    .line 4
    iget-boolean v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->inputStreamClosed:Z

    if-nez v2, :cond_7

    .line 5
    invoke-static {v1}, Lcom/auraudio/music/tools/CircularByteBuffer;->access$200(Lcom/auraudio/music/tools/CircularByteBuffer;)I

    move-result v1

    .line 6
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-boolean v2, v2, Lcom/auraudio/music/tools/CircularByteBuffer;->infinite:Z

    if-eqz v2, :cond_1

    if-ge v1, p3, :cond_1

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    invoke-static {v1}, Lcom/auraudio/music/tools/CircularByteBuffer;->access$300(Lcom/auraudio/music/tools/CircularByteBuffer;)V

    .line 8
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    invoke-static {v1}, Lcom/auraudio/music/tools/CircularByteBuffer;->access$200(Lcom/auraudio/music/tools/CircularByteBuffer;)I

    move-result v1

    goto :goto_1

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    .line 9
    :cond_1
    iget-object v2, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-boolean v2, v2, Lcom/auraudio/music/tools/CircularByteBuffer;->blockingWrite:Z

    if-nez v2, :cond_3

    if-lt v1, p3, :cond_2

    goto :goto_2

    :cond_2
    new-instance p1, Lcom/auraudio/music/tools/BufferOverflowException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "CircularByteBuffer is full; cannot write "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, " bytes"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/auraudio/music/tools/BufferOverflowException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 10
    :cond_3
    :goto_2
    invoke-static {p3, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    .line 11
    iget-object v2, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-object v3, v2, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    array-length v3, v3

    iget v2, v2, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    sub-int/2addr v3, v2

    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    move-result v2

    sub-int/2addr v1, v2

    .line 12
    iget-object v3, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-object v4, v3, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    array-length v4, v4

    iget v3, v3, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    sub-int/2addr v4, v3

    add-int/lit8 v4, v4, -0x1

    invoke-static {v1, v4}, Ljava/lang/Math;->min(II)I

    move-result v1

    add-int v3, v2, v1

    if-lez v2, :cond_4

    .line 13
    iget-object v4, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-object v5, v4, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    iget v4, v4, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    invoke-static {p1, p2, v5, v4, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_4
    const/4 v4, 0x0

    if-lez v1, :cond_5

    add-int/2addr v2, p2

    .line 14
    iget-object v5, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-object v5, v5, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    invoke-static {p1, v2, v5, v4, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 15
    iget-object v2, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iput v1, v2, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    goto :goto_3

    .line 16
    :cond_5
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    add-int/2addr v2, v3

    iput v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    .line 17
    :goto_3
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget v1, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    iget-object v2, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-object v5, v2, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    array-length v5, v5

    if-ne v1, v5, :cond_6

    .line 18
    iput v4, v2, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    :cond_6
    add-int/2addr p2, v3

    sub-int/2addr p3, v3

    .line 19
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-lez p3, :cond_0

    const-wide/16 v0, 0x64

    .line 20
    :try_start_1
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto/16 :goto_0

    .line 21
    :catch_0
    new-instance p1, Ljava/io/IOException;

    const-string p2, "Waiting for available space in buffer interrupted."

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 22
    :cond_7
    :try_start_2
    new-instance p1, Ljava/io/IOException;

    const-string p2, "Buffer closed by InputStream; cannot write to a closed buffer."

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 23
    :cond_8
    new-instance p1, Ljava/io/IOException;

    const-string p2, "OutputStream has been closed; cannot write to a closed OutputStream."

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 24
    :goto_4
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    :cond_9
    return-void
.end method
