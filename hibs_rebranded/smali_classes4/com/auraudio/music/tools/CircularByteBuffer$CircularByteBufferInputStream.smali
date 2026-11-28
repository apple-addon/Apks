.class public Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;
.super Ljava/io/InputStream;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/CircularByteBuffer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "CircularByteBufferInputStream"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/CircularByteBuffer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/CircularByteBuffer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public available()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 5
    .line 6
    iget-boolean v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->inputStreamClosed:Z

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    invoke-static {v1}, Lcom/auraudio/music/tools/CircularByteBuffer;->access$000(Lcom/auraudio/music/tools/CircularByteBuffer;)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    monitor-exit v0

    .line 15
    return v1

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
    const-string v2, "InputStream has been closed, it is not ready."

    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v1

    .line 26
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    throw v1
.end method

.method public close()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    iput-boolean v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->inputStreamClosed:Z

    .line 8
    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v1

    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    throw v1
.end method

.method public mark(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 5
    .line 6
    iget-object v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    .line 7
    .line 8
    array-length v2, v2

    .line 9
    add-int/lit8 v2, v2, -0x1

    .line 10
    .line 11
    if-le v2, p1, :cond_0

    .line 12
    .line 13
    iput p1, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->markSize:I

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 16
    .line 17
    iget v1, p1, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 18
    .line 19
    iput v1, p1, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    monitor-exit v0

    .line 25
    return-void

    .line 26
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    throw p1
.end method

.method public markSupported()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public read()I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-boolean v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->inputStreamClosed:Z

    if-nez v2, :cond_3

    .line 3
    invoke-static {v1}, Lcom/auraudio/music/tools/CircularByteBuffer;->access$000(Lcom/auraudio/music/tools/CircularByteBuffer;)I

    move-result v1

    if-lez v1, :cond_1

    .line 4
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-object v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    iget v1, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    aget-byte v1, v2, v1

    and-int/lit16 v1, v1, 0xff

    .line 5
    iget-object v2, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget v3, v2, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    add-int/lit8 v3, v3, 0x1

    iput v3, v2, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 6
    iget-object v2, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget v2, v2, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    iget-object v3, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-object v4, v3, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    array-length v4, v4

    if-ne v2, v4, :cond_0

    const/4 v2, 0x0

    .line 7
    iput v2, v3, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    goto :goto_1

    :catchall_0
    move-exception v1

    goto :goto_2

    .line 8
    :cond_0
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    invoke-static {v2}, Lcom/auraudio/music/tools/CircularByteBuffer;->access$100(Lcom/auraudio/music/tools/CircularByteBuffer;)V

    .line 9
    monitor-exit v0

    return v1

    .line 10
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-boolean v1, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->outputStreamClosed:Z

    if-eqz v1, :cond_2

    .line 11
    monitor-exit v0

    const/4 v0, -0x1

    return v0

    .line 12
    :cond_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-wide/16 v0, 0x64

    .line 13
    :try_start_1
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    .line 14
    :catch_0
    new-instance v0, Ljava/io/IOException;

    const-string v1, "Blocking read operation interrupted."

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 15
    :cond_3
    :try_start_2
    new-instance v1, Ljava/io/IOException;

    const-string v2, "InputStream has been closed; cannot read from a closed InputStream."

    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 16
    :goto_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v1
.end method

.method public read([B)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 17
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->read([BII)I

    move-result p1

    return p1
.end method

.method public read([BII)I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 18
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-boolean v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->inputStreamClosed:Z

    if-nez v2, :cond_4

    .line 20
    invoke-static {v1}, Lcom/auraudio/music/tools/CircularByteBuffer;->access$000(Lcom/auraudio/music/tools/CircularByteBuffer;)I

    move-result v1

    if-lez v1, :cond_2

    .line 21
    invoke-static {p3, v1}, Ljava/lang/Math;->min(II)I

    move-result p3

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-object v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    array-length v2, v2

    iget v1, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    sub-int/2addr v2, v1

    invoke-static {p3, v2}, Ljava/lang/Math;->min(II)I

    move-result v1

    sub-int v2, p3, v1

    .line 23
    iget-object v3, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-object v4, v3, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    iget v3, v3, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    invoke-static {v4, v3, p1, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    const/4 v3, 0x0

    if-lez v2, :cond_0

    .line 24
    iget-object v4, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-object v4, v4, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    add-int/2addr p2, v1

    invoke-static {v4, v3, p1, p2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 25
    iget-object p1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iput v2, p1, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    .line 26
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget p2, p1, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    add-int/2addr p2, p3

    iput p2, p1, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 27
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget p1, p1, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    iget-object p2, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-object v1, p2, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    array-length v1, v1

    if-ne p1, v1, :cond_1

    .line 28
    iput v3, p2, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 29
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    invoke-static {p1}, Lcom/auraudio/music/tools/CircularByteBuffer;->access$100(Lcom/auraudio/music/tools/CircularByteBuffer;)V

    .line 30
    monitor-exit v0

    return p3

    .line 31
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    iget-boolean v1, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->outputStreamClosed:Z

    if-eqz v1, :cond_3

    .line 32
    monitor-exit v0

    const/4 p1, -0x1

    return p1

    .line 33
    :cond_3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-wide/16 v0, 0x64

    .line 34
    :try_start_1
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    .line 35
    :catch_0
    new-instance p1, Ljava/io/IOException;

    const-string p2, "Blocking read operation interrupted."

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 36
    :cond_4
    :try_start_2
    new-instance p1, Ljava/io/IOException;

    const-string p2, "InputStream has been closed; cannot read from a closed InputStream."

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 37
    :goto_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public reset()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 5
    .line 6
    iget-boolean v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->inputStreamClosed:Z

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    iget v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 11
    .line 12
    iput v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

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
    const-string v2, "InputStream has been closed; cannot reset a closed InputStream."

    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v1

    .line 26
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    throw v1
.end method

.method public skip(J)J
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 5
    .line 6
    iget-boolean v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->inputStreamClosed:Z

    .line 7
    .line 8
    if-nez v2, :cond_4

    .line 9
    .line 10
    invoke-static {v1}, Lcom/auraudio/music/tools/CircularByteBuffer;->access$000(Lcom/auraudio/music/tools/CircularByteBuffer;)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-lez v1, :cond_2

    .line 15
    .line 16
    long-to-int p2, p1

    .line 17
    invoke-static {p2, v1}, Ljava/lang/Math;->min(II)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget-object p2, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 22
    .line 23
    iget-object v1, p2, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    .line 24
    .line 25
    array-length v1, v1

    .line 26
    iget p2, p2, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 27
    .line 28
    sub-int/2addr v1, p2

    .line 29
    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    sub-int p2, p1, p2

    .line 34
    .line 35
    if-lez p2, :cond_0

    .line 36
    .line 37
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 38
    .line 39
    iput p2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    goto :goto_2

    .line 44
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 45
    .line 46
    iget v1, p2, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 47
    .line 48
    add-int/2addr v1, p1

    .line 49
    iput v1, p2, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 50
    .line 51
    :goto_1
    iget-object p2, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 52
    .line 53
    iget p2, p2, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 54
    .line 55
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 56
    .line 57
    iget-object v2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    .line 58
    .line 59
    array-length v2, v2

    .line 60
    if-ne p2, v2, :cond_1

    .line 61
    .line 62
    const/4 p2, 0x0

    .line 63
    iput p2, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 64
    .line 65
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 66
    .line 67
    invoke-static {p2}, Lcom/auraudio/music/tools/CircularByteBuffer;->access$100(Lcom/auraudio/music/tools/CircularByteBuffer;)V

    .line 68
    .line 69
    .line 70
    int-to-long p1, p1

    .line 71
    monitor-exit v0

    .line 72
    return-wide p1

    .line 73
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;->this$0:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 74
    .line 75
    iget-boolean v1, v1, Lcom/auraudio/music/tools/CircularByteBuffer;->outputStreamClosed:Z

    .line 76
    .line 77
    if-eqz v1, :cond_3

    .line 78
    .line 79
    monitor-exit v0

    .line 80
    const-wide/16 p1, 0x0

    .line 81
    .line 82
    return-wide p1

    .line 83
    :cond_3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    const-wide/16 v0, 0x64

    .line 85
    .line 86
    :try_start_1
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :catch_0
    new-instance p1, Ljava/io/IOException;

    .line 91
    .line 92
    const-string p2, "Blocking read operation interrupted."

    .line 93
    .line 94
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw p1

    .line 98
    :cond_4
    :try_start_2
    new-instance p1, Ljava/io/IOException;

    .line 99
    .line 100
    const-string p2, "InputStream has been closed; cannot skip bytes on a closed InputStream."

    .line 101
    .line 102
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw p1

    .line 106
    :goto_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 107
    throw p1
.end method
