.class public Lcom/hierynomus/smbj/share/NamedPipe;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# static fields
.field private static final FSCTL_PIPE_PEEK:J = 0x11400cL

.field private static final FSCTL_PIPE_TRANSCEIVE:J = 0x11c017L


# instance fields
.field protected fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

.field protected final logger:Lorg/slf4j/Logger;

.field protected name:Lcom/hierynomus/smbj/common/SmbPath;

.field protected share:Lcom/hierynomus/smbj/share/PipeShare;


# direct methods
.method public constructor <init>(Lcom/hierynomus/mssmb2/SMB2FileId;Lcom/hierynomus/smbj/share/PipeShare;Lcom/hierynomus/smbj/common/SmbPath;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/hierynomus/smbj/share/NamedPipe;->logger:Lorg/slf4j/Logger;

    .line 13
    .line 14
    iput-object p2, p0, Lcom/hierynomus/smbj/share/NamedPipe;->share:Lcom/hierynomus/smbj/share/PipeShare;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/hierynomus/smbj/share/NamedPipe;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    .line 17
    .line 18
    iput-object p3, p0, Lcom/hierynomus/smbj/share/NamedPipe;->name:Lcom/hierynomus/smbj/common/SmbPath;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public close()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/NamedPipe;->share:Lcom/hierynomus/smbj/share/PipeShare;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/smbj/share/NamedPipe;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/share/PipeShare;->closeFileId(Lcom/hierynomus/mssmb2/SMB2FileId;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public closeSilently()V
    .locals 7

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/hierynomus/smbj/share/NamedPipe;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catch_0
    move-exception v0

    .line 6
    iget-object v1, p0, Lcom/hierynomus/smbj/share/NamedPipe;->logger:Lorg/slf4j/Logger;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/hierynomus/smbj/share/NamedPipe;->name:Lcom/hierynomus/smbj/common/SmbPath;

    .line 9
    .line 10
    iget-object v3, p0, Lcom/hierynomus/smbj/share/NamedPipe;->share:Lcom/hierynomus/smbj/share/PipeShare;

    .line 11
    .line 12
    iget-object v4, p0, Lcom/hierynomus/smbj/share/NamedPipe;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    .line 13
    .line 14
    const/4 v5, 0x4

    .line 15
    new-array v5, v5, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v6, 0x0

    .line 18
    aput-object v2, v5, v6

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    aput-object v3, v5, v2

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    aput-object v4, v5, v2

    .line 25
    .line 26
    const/4 v2, 0x3

    .line 27
    aput-object v0, v5, v2

    .line 28
    .line 29
    const-string v0, "Pipe close failed for {},{},{}"

    .line 30
    .line 31
    invoke-interface {v1, v0, v5}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    return-void
.end method

.method public getFileId()Lcom/hierynomus/mssmb2/SMB2FileId;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/NamedPipe;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/NamedPipe;->name:Lcom/hierynomus/smbj/common/SmbPath;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hierynomus/smbj/common/SmbPath;->getPath()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public ioctl(JZ[BII[BII)I
    .locals 12

    move-object v0, p0

    .line 2
    iget-object v1, v0, Lcom/hierynomus/smbj/share/NamedPipe;->share:Lcom/hierynomus/smbj/share/PipeShare;

    iget-object v2, v0, Lcom/hierynomus/smbj/share/NamedPipe;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    move-wide v3, p1

    move v5, p3

    move-object/from16 v6, p4

    move/from16 v7, p5

    move/from16 v8, p6

    move-object/from16 v9, p7

    move/from16 v10, p8

    move/from16 v11, p9

    invoke-virtual/range {v1 .. v11}, Lcom/hierynomus/smbj/share/Share;->ioctl(Lcom/hierynomus/mssmb2/SMB2FileId;JZ[BII[BII)I

    move-result v1

    return v1
.end method

.method public ioctl(JZ[BII)[B
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/NamedPipe;->share:Lcom/hierynomus/smbj/share/PipeShare;

    iget-object v1, p0, Lcom/hierynomus/smbj/share/NamedPipe;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    move-wide v2, p1

    move v4, p3

    move-object v5, p4

    move v6, p5

    move v7, p6

    invoke-virtual/range {v0 .. v7}, Lcom/hierynomus/smbj/share/Share;->ioctl(Lcom/hierynomus/mssmb2/SMB2FileId;JZ[BII)[B

    move-result-object p1

    return-object p1
.end method

.method public peek()Lcom/hierynomus/msfscc/fsctl/FsCtlPipePeekResponse;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lcom/hierynomus/smbj/share/NamedPipe;->peek(I)Lcom/hierynomus/msfscc/fsctl/FsCtlPipePeekResponse;

    move-result-object v0

    return-object v0
.end method

.method public peek(I)Lcom/hierynomus/msfscc/fsctl/FsCtlPipePeekResponse;
    .locals 9

    .line 2
    iget-object v0, p0, Lcom/hierynomus/smbj/share/NamedPipe;->share:Lcom/hierynomus/smbj/share/PipeShare;

    iget-object v1, p0, Lcom/hierynomus/smbj/share/NamedPipe;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    add-int/lit8 v8, p1, 0x18

    const-wide/32 v2, 0x11400c

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-virtual/range {v0 .. v8}, Lcom/hierynomus/smbj/share/Share;->ioctl(Lcom/hierynomus/mssmb2/SMB2FileId;JZ[BIII)[B

    move-result-object p1

    .line 3
    :try_start_0
    new-instance v0, Lcom/hierynomus/smb/SMBBuffer;

    invoke-direct {v0, p1}, Lcom/hierynomus/smb/SMBBuffer;-><init>([B)V

    .line 4
    new-instance p1, Lcom/hierynomus/msfscc/fsctl/FsCtlPipePeekResponse;

    invoke-direct {p1}, Lcom/hierynomus/msfscc/fsctl/FsCtlPipePeekResponse;-><init>()V

    .line 5
    invoke-virtual {p1, v0}, Lcom/hierynomus/msfscc/fsctl/FsCtlPipePeekResponse;->read(Lcom/hierynomus/protocol/commons/buffer/Buffer;)V
    :try_end_0
    .catch Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    .line 6
    new-instance v0, Lcom/hierynomus/smbj/common/SMBRuntimeException;

    invoke-direct {v0, p1}, Lcom/hierynomus/smbj/common/SMBRuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public read([B)I
    .locals 2

    .line 1
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lcom/hierynomus/smbj/share/NamedPipe;->read([BII)I

    move-result p1

    return p1
.end method

.method public read([BII)I
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/hierynomus/smbj/share/NamedPipe;->share:Lcom/hierynomus/smbj/share/PipeShare;

    iget-object v1, p0, Lcom/hierynomus/smbj/share/NamedPipe;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    const-wide/16 v2, 0x0

    invoke-virtual {v0, v1, v2, v3, p3}, Lcom/hierynomus/smbj/share/Share;->read(Lcom/hierynomus/mssmb2/SMB2FileId;JI)Lcom/hierynomus/mssmb2/messages/SMB2ReadResponse;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/messages/SMB2ReadResponse;->getData()[B

    move-result-object v0

    .line 4
    array-length v1, v0

    invoke-static {p3, v1}, Ljava/lang/Math;->min(II)I

    move-result p3

    const/4 v1, 0x0

    .line 5
    invoke-static {v0, v1, p1, p2, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return p3
.end method

.method public transact([BII[BII)I
    .locals 10

    const-wide/32 v1, 0x11c017

    const/4 v3, 0x1

    move-object v0, p0

    move-object v4, p1

    move v5, p2

    move v6, p3

    move-object v7, p4

    move v8, p5

    move/from16 v9, p6

    .line 3
    invoke-virtual/range {v0 .. v9}, Lcom/hierynomus/smbj/share/NamedPipe;->ioctl(JZ[BII[BII)I

    move-result v0

    return v0
.end method

.method public transact([B[B)I
    .locals 7

    .line 2
    array-length v3, p1

    array-length v6, p2

    const/4 v2, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    invoke-virtual/range {v0 .. v6}, Lcom/hierynomus/smbj/share/NamedPipe;->transact([BII[BII)I

    move-result p1

    return p1
.end method

.method public transact([B)[B
    .locals 7

    .line 1
    array-length v6, p1

    const-wide/32 v1, 0x11c017

    const/4 v3, 0x1

    const/4 v5, 0x0

    move-object v0, p0

    move-object v4, p1

    invoke-virtual/range {v0 .. v6}, Lcom/hierynomus/smbj/share/NamedPipe;->ioctl(JZ[BII)[B

    move-result-object p1

    return-object p1
.end method

.method public write([B)I
    .locals 2

    .line 1
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lcom/hierynomus/smbj/share/NamedPipe;->write([BII)I

    move-result p1

    return p1
.end method

.method public write([BII)I
    .locals 7

    .line 2
    new-instance v6, Lcom/hierynomus/smbj/io/ArrayByteChunkProvider;

    const-wide/16 v4, 0x0

    move-object v0, v6

    move-object v1, p1

    move v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v5}, Lcom/hierynomus/smbj/io/ArrayByteChunkProvider;-><init>([BIIJ)V

    .line 3
    iget-object p1, p0, Lcom/hierynomus/smbj/share/NamedPipe;->logger:Lorg/slf4j/Logger;

    iget-object p2, p0, Lcom/hierynomus/smbj/share/NamedPipe;->name:Lcom/hierynomus/smbj/common/SmbPath;

    invoke-virtual {v6}, Lcom/hierynomus/smbj/io/ByteChunkProvider;->getOffset()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p3

    const-string v0, "Writing to {} from offset {}"

    invoke-interface {p1, v0, p2, p3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Lcom/hierynomus/smbj/share/NamedPipe;->share:Lcom/hierynomus/smbj/share/PipeShare;

    iget-object p2, p0, Lcom/hierynomus/smbj/share/NamedPipe;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    invoke-virtual {p1, p2, v6}, Lcom/hierynomus/smbj/share/Share;->write(Lcom/hierynomus/mssmb2/SMB2FileId;Lcom/hierynomus/smbj/io/ByteChunkProvider;)Lcom/hierynomus/mssmb2/messages/SMB2WriteResponse;

    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/messages/SMB2WriteResponse;->getBytesWritten()J

    move-result-wide p1

    long-to-int p2, p1

    return p2
.end method
