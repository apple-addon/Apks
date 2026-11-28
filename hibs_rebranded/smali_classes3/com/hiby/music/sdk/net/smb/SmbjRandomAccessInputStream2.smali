.class public Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;
.super Ljava/io/InputStream;
.source "SourceFile"


# instance fields
.field private fileLength:J

.field private mIn:Lcom/hierynomus/smbj/share/File;

.field private mPosition:J

.field private markPos:J


# direct methods
.method public constructor <init>(JLcom/hierynomus/smbj/share/File;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->mPosition:J

    .line 7
    .line 8
    iput-object p3, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->mIn:Lcom/hierynomus/smbj/share/File;

    .line 9
    .line 10
    iput-wide p1, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->fileLength:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public available()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->fileLength:J

    .line 2
    .line 3
    long-to-int v1, v0

    .line 4
    return v1
.end method

.method public close()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    return-void
.end method

.method public close2()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->mPosition:J

    .line 4
    .line 5
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->mIn:Lcom/hierynomus/smbj/share/File;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/hierynomus/smbj/share/DiskEntry;->close()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getFilePointer()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->mPosition:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public length()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->fileLength:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public mark(I)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->mPosition:J

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->markPos:J

    .line 4
    .line 5
    return-void
.end method

.method public markSupported()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public read()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 3
    new-array v1, v0, [B

    const/4 v2, 0x0

    .line 4
    invoke-virtual {p0, v1, v2, v0}, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->read([BII)I

    move-result v0

    return v0
.end method

.method public read([B)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 5
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->read([BII)I

    move-result p1

    return p1
.end method

.method public read([BII)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->mIn:Lcom/hierynomus/smbj/share/File;

    iget-wide v2, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->mPosition:J

    move-object v1, p1

    move v4, p2

    move v5, p3

    invoke-virtual/range {v0 .. v5}, Lcom/hierynomus/smbj/share/File;->read([BJII)I

    move-result p1

    const/4 p2, -0x1

    if-eq p1, p2, :cond_0

    .line 2
    iget-wide p2, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->mPosition:J

    int-to-long v0, p1

    add-long/2addr p2, v0

    iput-wide p2, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->mPosition:J

    :cond_0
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
    iget-wide v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->markPos:J

    .line 3
    .line 4
    iput-wide v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->mPosition:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    monitor-exit p0

    .line 10
    throw v0
.end method

.method public seek(J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->mPosition:J

    .line 2
    .line 3
    return-void
.end method

.method public skip(J)J
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->mPosition:J

    .line 2
    .line 3
    return-wide p1
.end method
