.class public Lcom/hierynomus/smbj/share/SMB2Writer;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final logger:Lorg/slf4j/Logger;


# instance fields
.field private entryName:Ljava/lang/String;

.field private fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

.field private share:Lcom/hierynomus/smbj/share/Share;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/hierynomus/smbj/share/SMB2Writer;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hierynomus/smbj/share/SMB2Writer;->logger:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/hierynomus/smbj/share/Share;Lcom/hierynomus/mssmb2/SMB2FileId;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/hierynomus/smbj/share/SMB2Writer;->share:Lcom/hierynomus/smbj/share/Share;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/hierynomus/smbj/share/SMB2Writer;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/hierynomus/smbj/share/SMB2Writer;->entryName:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getOutputStream(Lcom/hierynomus/smbj/ProgressListener;J)Ljava/io/OutputStream;
    .locals 7

    .line 1
    new-instance v6, Lcom/hierynomus/smbj/share/FileOutputStream;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/hierynomus/smbj/share/SMB2Writer;->share:Lcom/hierynomus/smbj/share/Share;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/hierynomus/smbj/share/Share;->getWriteBufferSize()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    move-object v0, v6

    .line 10
    move-object v1, p0

    .line 11
    move-wide v3, p2

    .line 12
    move-object v5, p1

    .line 13
    invoke-direct/range {v0 .. v5}, Lcom/hierynomus/smbj/share/FileOutputStream;-><init>(Lcom/hierynomus/smbj/share/SMB2Writer;IJLcom/hierynomus/smbj/ProgressListener;)V

    .line 14
    .line 15
    .line 16
    return-object v6
.end method

.method public write(Lcom/hierynomus/smbj/io/ByteChunkProvider;)I
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/hierynomus/smbj/share/SMB2Writer;->write(Lcom/hierynomus/smbj/io/ByteChunkProvider;Lcom/hierynomus/smbj/ProgressListener;)I

    move-result p1

    return p1
.end method

.method public write(Lcom/hierynomus/smbj/io/ByteChunkProvider;Lcom/hierynomus/smbj/ProgressListener;)I
    .locals 6

    const/4 v0, 0x0

    .line 4
    :cond_0
    :goto_0
    invoke-virtual {p1}, Lcom/hierynomus/smbj/io/ByteChunkProvider;->isAvailable()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 5
    sget-object v1, Lcom/hierynomus/smbj/share/SMB2Writer;->logger:Lorg/slf4j/Logger;

    iget-object v2, p0, Lcom/hierynomus/smbj/share/SMB2Writer;->entryName:Ljava/lang/String;

    invoke-virtual {p1}, Lcom/hierynomus/smbj/io/ByteChunkProvider;->getOffset()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    const-string v4, "Writing to {} from offset {}"

    invoke-interface {v1, v4, v2, v3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    iget-object v1, p0, Lcom/hierynomus/smbj/share/SMB2Writer;->share:Lcom/hierynomus/smbj/share/Share;

    iget-object v2, p0, Lcom/hierynomus/smbj/share/SMB2Writer;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    invoke-virtual {v1, v2, p1}, Lcom/hierynomus/smbj/share/Share;->write(Lcom/hierynomus/mssmb2/SMB2FileId;Lcom/hierynomus/smbj/io/ByteChunkProvider;)Lcom/hierynomus/mssmb2/messages/SMB2WriteResponse;

    move-result-object v1

    int-to-long v2, v0

    .line 7
    invoke-virtual {v1}, Lcom/hierynomus/mssmb2/messages/SMB2WriteResponse;->getBytesWritten()J

    move-result-wide v4

    add-long/2addr v2, v4

    long-to-int v0, v2

    if-eqz p2, :cond_0

    .line 8
    invoke-virtual {v1}, Lcom/hierynomus/mssmb2/messages/SMB2WriteResponse;->getBytesWritten()J

    move-result-wide v1

    invoke-virtual {p1}, Lcom/hierynomus/smbj/io/ByteChunkProvider;->getOffset()J

    move-result-wide v3

    invoke-interface {p2, v1, v2, v3, v4}, Lcom/hierynomus/smbj/ProgressListener;->onProgressChanged(JJ)V

    goto :goto_0

    :cond_1
    return v0
.end method

.method public write([BJ)I
    .locals 6

    .line 1
    array-length v5, p1

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    invoke-virtual/range {v0 .. v5}, Lcom/hierynomus/smbj/share/SMB2Writer;->write([BJII)I

    move-result p1

    return p1
.end method

.method public write([BJII)I
    .locals 7

    .line 2
    new-instance v6, Lcom/hierynomus/smbj/io/ArrayByteChunkProvider;

    move-object v0, v6

    move-object v1, p1

    move v2, p4

    move v3, p5

    move-wide v4, p2

    invoke-direct/range {v0 .. v5}, Lcom/hierynomus/smbj/io/ArrayByteChunkProvider;-><init>([BIIJ)V

    const/4 p1, 0x0

    invoke-virtual {p0, v6, p1}, Lcom/hierynomus/smbj/share/SMB2Writer;->write(Lcom/hierynomus/smbj/io/ByteChunkProvider;Lcom/hierynomus/smbj/ProgressListener;)I

    move-result p1

    return p1
.end method
