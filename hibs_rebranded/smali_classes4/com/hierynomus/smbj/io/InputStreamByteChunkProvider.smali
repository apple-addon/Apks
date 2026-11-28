.class public Lcom/hierynomus/smbj/io/InputStreamByteChunkProvider;
.super Lcom/hierynomus/smbj/io/ByteChunkProvider;
.source "SourceFile"


# instance fields
.field private is:Ljava/io/BufferedInputStream;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/hierynomus/smbj/io/ByteChunkProvider;-><init>()V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Ljava/io/BufferedInputStream;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p1, Ljava/io/BufferedInputStream;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/hierynomus/smbj/io/InputStreamByteChunkProvider;->is:Ljava/io/BufferedInputStream;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v0, Ljava/io/BufferedInputStream;

    .line 14
    .line 15
    invoke-direct {v0, p1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/hierynomus/smbj/io/InputStreamByteChunkProvider;->is:Ljava/io/BufferedInputStream;

    .line 19
    .line 20
    :goto_0
    return-void
.end method


# virtual methods
.method public bytesLeft()I
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hierynomus/smbj/io/InputStreamByteChunkProvider;->is:Ljava/io/BufferedInputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/BufferedInputStream;->available()I

    .line 6
    .line 7
    .line 8
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return v0

    .line 10
    :catch_0
    move-exception v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, -0x1

    .line 13
    return v0

    .line 14
    :goto_0
    new-instance v1, Lcom/hierynomus/smbj/common/SMBRuntimeException;

    .line 15
    .line 16
    invoke-direct {v1, v0}, Lcom/hierynomus/smbj/common/SMBRuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    throw v1
.end method

.method public close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/io/InputStreamByteChunkProvider;->is:Ljava/io/BufferedInputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    invoke-virtual {v0}, Ljava/io/BufferedInputStream;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lcom/hierynomus/smbj/io/InputStreamByteChunkProvider;->is:Ljava/io/BufferedInputStream;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    iput-object v1, p0, Lcom/hierynomus/smbj/io/InputStreamByteChunkProvider;->is:Ljava/io/BufferedInputStream;

    .line 14
    .line 15
    throw v0

    .line 16
    :cond_0
    :goto_0
    return-void
.end method

.method public getChunk([B)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/io/InputStreamByteChunkProvider;->is:Ljava/io/BufferedInputStream;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    const/high16 v2, 0x10000

    .line 9
    .line 10
    if-ge v0, v2, :cond_1

    .line 11
    .line 12
    iget-object v3, p0, Lcom/hierynomus/smbj/io/InputStreamByteChunkProvider;->is:Ljava/io/BufferedInputStream;

    .line 13
    .line 14
    sub-int/2addr v2, v0

    .line 15
    invoke-virtual {v3, p1, v0, v2}, Ljava/io/BufferedInputStream;->read([BII)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eq v2, v1, :cond_1

    .line 20
    .line 21
    add-int/2addr v0, v2

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return v0
.end method

.method public isAvailable()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/hierynomus/smbj/io/InputStreamByteChunkProvider;->bytesLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method
