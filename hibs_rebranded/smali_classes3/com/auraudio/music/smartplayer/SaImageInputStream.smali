.class public Lcom/auraudio/music/smartplayer/SaImageInputStream;
.super Ljava/io/InputStream;
.source "SourceFile"


# static fields
.field public static final SEEK_CUR:I = 0x1

.field public static final SEEK_END:I = 0x2

.field public static final SEEK_SET:I = 0x0

.field public static final TAG:Ljava/lang/String; = "SaImageInputStream"


# instance fields
.field artworkData:Lcom/hiby/music/sdk/MediaArtworkData;

.field public bio:J

.field error:I

.field length:J


# direct methods
.method public constructor <init>(Ljava/io/File;Lcom/hiby/music/sdk/MediaArtworkData;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;
        }
    .end annotation

    .line 11
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->error:I

    .line 13
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->artworkData:Lcom/hiby/music/sdk/MediaArtworkData;

    .line 14
    iget v0, p2, Lcom/hiby/music/sdk/MediaArtworkData;->size:I

    int-to-long v0, v0

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->length:J

    .line 15
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    iget-wide v0, p2, Lcom/hiby/music/sdk/MediaArtworkData;->offset:J

    long-to-int p1, v0

    int-to-long v4, p1

    iget p1, p2, Lcom/hiby/music/sdk/MediaArtworkData;->size:I

    int-to-long v6, p1

    iget p1, p2, Lcom/hiby/music/sdk/MediaArtworkData;->container:I

    int-to-long v8, p1

    iget p1, p2, Lcom/hiby/music/sdk/MediaArtworkData;->parser:I

    int-to-long v10, p1

    const-string v2, "file"

    invoke-static/range {v2 .. v11}, Lcom/hiby/music/sdk/util/SaImageParser;->OnImageInit(Ljava/lang/String;Ljava/lang/String;JJJJ)J

    move-result-wide p1

    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->bio:J

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/hiby/music/sdk/MediaArtworkData;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->error:I

    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->artworkData:Lcom/hiby/music/sdk/MediaArtworkData;

    .line 4
    iget v0, p2, Lcom/hiby/music/sdk/MediaArtworkData;->size:I

    int-to-long v0, v0

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->length:J

    .line 5
    const-string v0, "[common]http"

    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x8

    .line 6
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    const-string v0, "http"

    :goto_0
    move-object v2, p1

    move-object v1, v0

    goto :goto_1

    .line 7
    :cond_0
    const-string v0, "[common]smb"

    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 8
    const-string v0, "common"

    goto :goto_0

    .line 9
    :cond_1
    const-string v0, "file"

    goto :goto_0

    .line 10
    :goto_1
    iget-wide v3, p2, Lcom/hiby/music/sdk/MediaArtworkData;->offset:J

    long-to-int p1, v3

    int-to-long v3, p1

    iget p1, p2, Lcom/hiby/music/sdk/MediaArtworkData;->size:I

    int-to-long v5, p1

    iget p1, p2, Lcom/hiby/music/sdk/MediaArtworkData;->container:I

    int-to-long v7, p1

    iget p1, p2, Lcom/hiby/music/sdk/MediaArtworkData;->parser:I

    int-to-long v9, p1

    invoke-static/range {v1 .. v10}, Lcom/hiby/music/sdk/util/SaImageParser;->OnImageInit(Ljava/lang/String;Ljava/lang/String;JJJJ)J

    move-result-wide p1

    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->bio:J

    return-void
.end method


# virtual methods
.method public available()I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->bio:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/util/SaImageParser;->OnImageGetSize(J)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    long-to-int v1, v0

    .line 14
    return v1

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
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
    const/4 v0, 0x2

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->error:I

    .line 3
    .line 4
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->bio:J

    .line 5
    .line 6
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/util/SaImageParser;->OnImageDone(J)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public mark(I)V
    .locals 0

    return-void
.end method

.method public markSupported()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public read()I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    new-array v1, v0, [B

    .line 2
    iget-wide v2, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->bio:J

    invoke-static {v2, v3, v1, v0}, Lcom/hiby/music/sdk/util/SaImageParser;->OnImageRead(J[BI)I

    const/4 v0, 0x0

    .line 3
    aget-byte v0, v1, v0

    return v0
.end method

.method public read([B)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->bio:J

    invoke-static {v0, v1}, Lcom/hiby/music/sdk/util/SaImageParser;->OnImageGetSize(J)J

    move-result-wide v2

    long-to-int v3, v2

    invoke-static {v0, v1, p1, v3}, Lcom/hiby/music/sdk/util/SaImageParser;->OnImageRead(J[BI)I

    move-result p1

    return p1
.end method

.method public read([BII)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    const-string v0, "read(byte[] buffer, int byteOffset, int byteCount)"

    const-string v1, "SaImageInputStream"

    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "buffer : "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    array-length v2, p1

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "byteOffset : "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", byteCount : "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "offset : "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {v1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    iget-wide v2, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->bio:J

    invoke-static {v2, v3, p1, p3}, Lcom/hiby/music/sdk/util/SaImageParser;->OnImageRead(J[BI)I

    move-result p1

    .line 8
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "result : "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {v1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    return p1
.end method

.method public declared-synchronized reset()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->bio:J

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {v0, v1, v2, v2}, Lcom/hiby/music/sdk/util/SaImageParser;->OnImageSeek(JII)J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0

    .line 12
    throw v0
.end method

.method public skip(J)J
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->bio:J

    .line 2
    .line 3
    const/4 v2, 0x1

    .line 4
    long-to-int p2, p1

    .line 5
    invoke-static {v0, v1, v2, p2}, Lcom/hiby/music/sdk/util/SaImageParser;->OnImageSeek(JII)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    return-wide p1
.end method

.method public skipToValidData()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    int-to-long v1, v0

    .line 3
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->artworkData:Lcom/hiby/music/sdk/MediaArtworkData;

    .line 4
    .line 5
    iget-wide v3, v3, Lcom/hiby/music/sdk/MediaArtworkData;->offset:J

    .line 6
    .line 7
    cmp-long v5, v1, v3

    .line 8
    .line 9
    if-eqz v5, :cond_0

    .line 10
    .line 11
    sub-long/2addr v3, v1

    .line 12
    :try_start_0
    invoke-virtual {p0, v3, v4}, Lcom/auraudio/music/smartplayer/SaImageInputStream;->skip(J)J

    .line 13
    .line 14
    .line 15
    move-result-wide v3
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    add-long/2addr v1, v3

    .line 17
    long-to-int v0, v1

    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception v1

    .line 20
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    iput v1, p0, Lcom/auraudio/music/smartplayer/SaImageInputStream;->error:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method
