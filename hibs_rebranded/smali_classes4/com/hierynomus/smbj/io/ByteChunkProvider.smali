.class public abstract Lcom/hierynomus/smbj/io/ByteChunkProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# static fields
.field protected static final CHUNK_SIZE:I = 0x10000


# instance fields
.field protected chunkSize:I

.field protected offset:J


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x10000

    .line 5
    .line 6
    iput v0, p0, Lcom/hierynomus/smbj/io/ByteChunkProvider;->chunkSize:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public abstract bytesLeft()I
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

.method public abstract getChunk([B)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public getOffset()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/smbj/io/ByteChunkProvider;->offset:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public abstract isAvailable()Z
.end method

.method public writeChunk(Lcom/hierynomus/protocol/commons/buffer/Buffer;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hierynomus/protocol/commons/buffer/Buffer<",
            "*>;)V"
        }
    .end annotation

    .line 6
    iget v0, p0, Lcom/hierynomus/smbj/io/ByteChunkProvider;->chunkSize:I

    new-array v0, v0, [B

    .line 7
    :try_start_0
    invoke-virtual {p0, v0}, Lcom/hierynomus/smbj/io/ByteChunkProvider;->getChunk([B)I

    move-result v1

    const/4 v2, 0x0

    .line 8
    invoke-virtual {p1, v0, v2, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([BII)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 9
    iget-wide v2, p0, Lcom/hierynomus/smbj/io/ByteChunkProvider;->offset:J

    int-to-long v0, v1

    add-long/2addr v2, v0

    iput-wide v2, p0, Lcom/hierynomus/smbj/io/ByteChunkProvider;->offset:J
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 10
    new-instance v0, Lcom/hierynomus/smbj/common/SMBRuntimeException;

    invoke-direct {v0, p1}, Lcom/hierynomus/smbj/common/SMBRuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public writeChunk(Ljava/io/OutputStream;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/hierynomus/smbj/io/ByteChunkProvider;->chunkSize:I

    new-array v0, v0, [B

    .line 2
    :try_start_0
    invoke-virtual {p0, v0}, Lcom/hierynomus/smbj/io/ByteChunkProvider;->getChunk([B)I

    move-result v1

    const/4 v2, 0x0

    .line 3
    invoke-virtual {p1, v0, v2, v1}, Ljava/io/OutputStream;->write([BII)V

    .line 4
    iget-wide v2, p0, Lcom/hierynomus/smbj/io/ByteChunkProvider;->offset:J

    int-to-long v0, v1

    add-long/2addr v2, v0

    iput-wide v2, p0, Lcom/hierynomus/smbj/io/ByteChunkProvider;->offset:J
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 5
    new-instance v0, Lcom/hierynomus/smbj/common/SMBRuntimeException;

    invoke-direct {v0, p1}, Lcom/hierynomus/smbj/common/SMBRuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public writeChunks(Lcom/hierynomus/protocol/commons/buffer/Buffer;I)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hierynomus/protocol/commons/buffer/Buffer<",
            "*>;I)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/hierynomus/smbj/io/ByteChunkProvider;->chunkSize:I

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, p2, :cond_0

    .line 8
    .line 9
    :try_start_0
    invoke-virtual {p0, v0}, Lcom/hierynomus/smbj/io/ByteChunkProvider;->getChunk([B)I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    invoke-virtual {p1, v0, v1, v3}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([BII)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 14
    .line 15
    .line 16
    iget-wide v4, p0, Lcom/hierynomus/smbj/io/ByteChunkProvider;->offset:J

    .line 17
    .line 18
    int-to-long v6, v3

    .line 19
    add-long/2addr v4, v6

    .line 20
    iput-wide v4, p0, Lcom/hierynomus/smbj/io/ByteChunkProvider;->offset:J
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catch_0
    move-exception p1

    .line 26
    new-instance p2, Lcom/hierynomus/smbj/common/SMBRuntimeException;

    .line 27
    .line 28
    invoke-direct {p2, p1}, Lcom/hierynomus/smbj/common/SMBRuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    throw p2

    .line 32
    :cond_0
    return-void
.end method
