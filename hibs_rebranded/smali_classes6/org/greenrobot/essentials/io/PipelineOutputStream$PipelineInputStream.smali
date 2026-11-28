.class public Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;
.super Ljava/io/InputStream;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/greenrobot/essentials/io/PipelineOutputStream;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PipelineInputStream"
.end annotation


# instance fields
.field final synthetic this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;


# direct methods
.method public constructor <init>(Lorg/greenrobot/essentials/io/PipelineOutputStream;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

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
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

    .line 2
    .line 3
    iget-object v0, v0, Lorg/greenrobot/essentials/io/PipelineOutputStream;->buffer:Lorg/greenrobot/essentials/io/CircularByteBuffer;

    .line 4
    .line 5
    invoke-virtual {v0}, Lorg/greenrobot/essentials/io/CircularByteBuffer;->available()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lorg/greenrobot/essentials/io/PipelineOutputStream;->closedIn:Z

    .line 5
    .line 6
    return-void
.end method

.method public read()I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    iget-object v0, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

    monitor-enter v0

    .line 10
    :try_start_0
    iget-object v1, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

    iget-object v1, v1, Lorg/greenrobot/essentials/io/PipelineOutputStream;->buffer:Lorg/greenrobot/essentials/io/CircularByteBuffer;

    invoke-virtual {v1}, Lorg/greenrobot/essentials/io/CircularByteBuffer;->get()I

    move-result v1

    :goto_0
    const/4 v2, -0x1

    if-ne v1, v2, :cond_1

    .line 11
    iget-object v1, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

    iget-boolean v3, v1, Lorg/greenrobot/essentials/io/PipelineOutputStream;->closedOut:Z

    if-eqz v3, :cond_0

    .line 12
    monitor-exit v0

    return v2

    :catchall_0
    move-exception v1

    goto :goto_1

    .line 13
    :cond_0
    invoke-virtual {v1}, Lorg/greenrobot/essentials/io/PipelineOutputStream;->waitForBuffer()V

    .line 14
    iget-object v1, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

    iget-object v1, v1, Lorg/greenrobot/essentials/io/PipelineOutputStream;->buffer:Lorg/greenrobot/essentials/io/CircularByteBuffer;

    invoke-virtual {v1}, Lorg/greenrobot/essentials/io/CircularByteBuffer;->get()I

    move-result v1

    goto :goto_0

    .line 15
    :cond_1
    iget-object v2, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

    invoke-virtual {v2}, Lorg/greenrobot/essentials/io/PipelineOutputStream;->notifyBuffer()V

    .line 16
    monitor-exit v0

    return v1

    .line 17
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public read([BII)I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, -0x1

    if-nez p3, :cond_1

    .line 1
    iget-object p1, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

    iget-boolean p1, p1, Lorg/greenrobot/essentials/io/PipelineOutputStream;->closedOut:Z

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0

    .line 2
    :cond_1
    iget-object v1, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

    monitor-enter v1

    .line 3
    :cond_2
    :try_start_0
    iget-object v2, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

    iget-object v2, v2, Lorg/greenrobot/essentials/io/PipelineOutputStream;->buffer:Lorg/greenrobot/essentials/io/CircularByteBuffer;

    invoke-virtual {v2, p1, p2, p3}, Lorg/greenrobot/essentials/io/CircularByteBuffer;->get([BII)I

    move-result v2

    if-nez v2, :cond_4

    .line 4
    iget-object v3, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

    iget-boolean v4, v3, Lorg/greenrobot/essentials/io/PipelineOutputStream;->closedOut:Z

    if-eqz v4, :cond_3

    .line 5
    monitor-exit v1

    return v0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 6
    :cond_3
    invoke-virtual {v3}, Lorg/greenrobot/essentials/io/PipelineOutputStream;->waitForBuffer()V

    :cond_4
    if-eqz v2, :cond_2

    .line 7
    iget-object p1, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

    invoke-virtual {p1}, Lorg/greenrobot/essentials/io/PipelineOutputStream;->notifyBuffer()V

    .line 8
    monitor-exit v1

    return v2

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public skip(J)J
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/32 v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 5
    .line 6
    .line 7
    move-result-wide p1

    .line 8
    long-to-int p2, p1

    .line 9
    iget-object p1, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

    .line 10
    .line 11
    monitor-enter p1

    .line 12
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-ge v0, p2, :cond_2

    .line 14
    .line 15
    :try_start_0
    iget-object v1, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

    .line 16
    .line 17
    iget-object v1, v1, Lorg/greenrobot/essentials/io/PipelineOutputStream;->buffer:Lorg/greenrobot/essentials/io/CircularByteBuffer;

    .line 18
    .line 19
    sub-int v2, p2, v0

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Lorg/greenrobot/essentials/io/CircularByteBuffer;->skip(I)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    iget-object v1, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

    .line 28
    .line 29
    iget-boolean v2, v1, Lorg/greenrobot/essentials/io/PipelineOutputStream;->closedOut:Z

    .line 30
    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    int-to-long v0, v0

    .line 34
    monitor-exit p1

    .line 35
    return-wide v0

    .line 36
    :catchall_0
    move-exception p2

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    invoke-virtual {v1}, Lorg/greenrobot/essentials/io/PipelineOutputStream;->waitForBuffer()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    add-int/2addr v0, v1

    .line 43
    iget-object v1, p0, Lorg/greenrobot/essentials/io/PipelineOutputStream$PipelineInputStream;->this$0:Lorg/greenrobot/essentials/io/PipelineOutputStream;

    .line 44
    .line 45
    invoke-virtual {v1}, Lorg/greenrobot/essentials/io/PipelineOutputStream;->notifyBuffer()V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    int-to-long v0, v0

    .line 50
    monitor-exit p1

    .line 51
    return-wide v0

    .line 52
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    throw p2
.end method
