.class public Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;


# instance fields
.field private fd:Ljava/io/FileDescriptor;

.field private final out:Ljava/io/BufferedOutputStream;

.field private randomAccess:Ljava/io/RandomAccessFile;


# direct methods
.method private constructor <init>(Ljava/io/File;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/io/RandomAccessFile;

    const-string v1, "rw"

    invoke-direct {v0, p1, v1}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;->randomAccess:Ljava/io/RandomAccessFile;

    .line 3
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;->fd:Ljava/io/FileDescriptor;

    .line 4
    new-instance p1, Ljava/io/BufferedOutputStream;

    new-instance v0, Ljava/io/FileOutputStream;

    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;->randomAccess:Ljava/io/RandomAccessFile;

    invoke-virtual {v1}, Ljava/io/RandomAccessFile;->getFD()Ljava/io/FileDescriptor;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V

    invoke-direct {p1, v0}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V

    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;->out:Ljava/io/BufferedOutputStream;

    return-void
.end method

.method private constructor <init>(Ljava/io/FileDescriptor;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;->fd:Ljava/io/FileDescriptor;

    .line 7
    new-instance v0, Ljava/io/BufferedOutputStream;

    new-instance v1, Ljava/io/FileOutputStream;

    invoke-direct {v1, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V

    invoke-direct {v0, v1}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V

    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;->out:Ljava/io/BufferedOutputStream;

    return-void
.end method

.method private constructor <init>(Ljava/io/OutputStream;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    new-instance v0, Ljava/io/BufferedOutputStream;

    invoke-direct {v0, p1}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V

    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;->out:Ljava/io/BufferedOutputStream;

    return-void
.end method

.method public static create(Ljava/io/File;)Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;

    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;-><init>(Ljava/io/File;)V

    return-object v0
.end method

.method public static create(Ljava/io/FileDescriptor;)Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;

    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;-><init>(Ljava/io/FileDescriptor;)V

    return-object v0
.end method

.method public static create(Ljava/io/OutputStream;)Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;

    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;-><init>(Ljava/io/OutputStream;)V

    return-object v0
.end method


# virtual methods
.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;->out:Ljava/io/BufferedOutputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;->randomAccess:Ljava/io/RandomAccessFile;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->close()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public flushAndSync()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;->out:Ljava/io/BufferedOutputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/BufferedOutputStream;->flush()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;->fd:Ljava/io/FileDescriptor;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/io/FileDescriptor;->sync()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public seek(J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;->randomAccess:Ljava/io/RandomAccessFile;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setLength(J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;->randomAccess:Ljava/io/RandomAccessFile;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Ljava/io/RandomAccessFile;->setLength(J)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public write([BII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;->out:Ljava/io/BufferedOutputStream;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Ljava/io/BufferedOutputStream;->write([BII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
