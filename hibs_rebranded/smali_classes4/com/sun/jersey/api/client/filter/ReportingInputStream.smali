.class Lcom/sun/jersey/api/client/filter/ReportingInputStream;
.super Ljava/io/InputStream;
.source "SourceFile"


# instance fields
.field private finished:Z

.field private final inputStream:Ljava/io/InputStream;

.field private final listener:Lcom/sun/jersey/api/client/filter/ContainerListener;

.field private markPosition:I

.field private totalBytes:J


# direct methods
.method public constructor <init>(Ljava/io/InputStream;Lcom/sun/jersey/api/client/filter/ContainerListener;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->markPosition:I

    .line 6
    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    iput-wide v1, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->totalBytes:J

    .line 10
    .line 11
    iput-boolean v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->finished:Z

    .line 12
    .line 13
    iput-object p1, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->inputStream:Ljava/io/InputStream;

    .line 14
    .line 15
    iput-object p2, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->listener:Lcom/sun/jersey/api/client/filter/ContainerListener;

    .line 16
    .line 17
    return-void
.end method

.method private report(J)V
    .locals 3

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->finished:Z

    .line 9
    .line 10
    iget-object p1, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->listener:Lcom/sun/jersey/api/client/filter/ContainerListener;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/filter/ContainerListener;->onFinish()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-wide v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->totalBytes:J

    .line 17
    .line 18
    add-long/2addr v0, p1

    .line 19
    iput-wide v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->totalBytes:J

    .line 20
    .line 21
    iget-object v2, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->listener:Lcom/sun/jersey/api/client/filter/ContainerListener;

    .line 22
    .line 23
    invoke-virtual {v2, p1, p2, v0, v1}, Lcom/sun/jersey/api/client/filter/ContainerListener;->onReceived(JJ)V

    .line 24
    .line 25
    .line 26
    :goto_0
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->inputStream:Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/InputStream;->available()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->finished:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->listener:Lcom/sun/jersey/api/client/filter/ContainerListener;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/sun/jersey/api/client/filter/ContainerListener;->onFinish()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->inputStream:Ljava/io/InputStream;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public declared-synchronized mark(I)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->markPosition:I

    .line 3
    .line 4
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->inputStream:Ljava/io/InputStream;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/io/InputStream;->mark(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    monitor-exit p0

    .line 13
    throw p1
.end method

.method public markSupported()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->inputStream:Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/InputStream;->markSupported()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public read()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->inputStream:Ljava/io/InputStream;

    invoke-virtual {v0}, Ljava/io/InputStream;->read()I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    const-wide/16 v1, -0x1

    .line 2
    invoke-direct {p0, v1, v2}, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->report(J)V

    goto :goto_0

    :cond_0
    const-wide/16 v1, 0x1

    .line 3
    invoke-direct {p0, v1, v2}, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->report(J)V

    :goto_0
    return v0
.end method

.method public read([B)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->inputStream:Ljava/io/InputStream;

    invoke-virtual {v0, p1}, Ljava/io/InputStream;->read([B)I

    move-result p1

    int-to-long v0, p1

    .line 5
    invoke-direct {p0, v0, v1}, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->report(J)V

    return p1
.end method

.method public read([BII)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 6
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->inputStream:Ljava/io/InputStream;

    invoke-virtual {v0, p1, p2, p3}, Ljava/io/InputStream;->read([BII)I

    move-result p1

    int-to-long p2, p1

    .line 7
    invoke-direct {p0, p2, p3}, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->report(J)V

    return p1
.end method

.method public declared-synchronized reset()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->markPosition:I

    .line 3
    .line 4
    int-to-long v0, v0

    .line 5
    iput-wide v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->totalBytes:J

    .line 6
    .line 7
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->inputStream:Ljava/io/InputStream;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/io/InputStream;->reset()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    monitor-exit p0

    .line 16
    throw v0
.end method

.method public skip(J)J
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->report(J)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/ReportingInputStream;->inputStream:Ljava/io/InputStream;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, Ljava/io/InputStream;->skip(J)J

    .line 7
    .line 8
    .line 9
    move-result-wide p1

    .line 10
    return-wide p1
.end method
