.class public Lorg/greenrobot/essentials/io/LimitedInputStream;
.super Ljava/io/InputStream;
.source "SourceFile"


# instance fields
.field private bytesLeft:I

.field private final in:Ljava/io/InputStream;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->in:Ljava/io/InputStream;

    .line 5
    .line 6
    iput p2, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->bytesLeft:I

    .line 7
    .line 8
    return-void
.end method

.method public static createGZIPInputStream(Ljava/io/InputStream;I)Ljava/util/zip/GZIPInputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/greenrobot/essentials/io/LimitedInputStream;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lorg/greenrobot/essentials/io/LimitedInputStream;-><init>(Ljava/io/InputStream;I)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/util/zip/GZIPInputStream;

    .line 7
    .line 8
    invoke-direct {p0, v0}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V

    .line 9
    .line 10
    .line 11
    return-object p0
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
    iget-object v0, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->in:Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/InputStream;->available()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->bytesLeft:I

    .line 8
    .line 9
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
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

.method public getBytesLeft()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->bytesLeft:I

    .line 2
    .line 3
    return v0
.end method

.method public read()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->bytesLeft:I

    const/4 v1, -0x1

    if-gtz v0, :cond_0

    return v1

    .line 2
    :cond_0
    iget-object v0, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->in:Ljava/io/InputStream;

    invoke-virtual {v0}, Ljava/io/InputStream;->read()I

    move-result v0

    if-eq v0, v1, :cond_1

    .line 3
    iget v1, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->bytesLeft:I

    add-int/lit8 v1, v1, -0x1

    iput v1, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->bytesLeft:I

    :cond_1
    return v0
.end method

.method public read([B)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 8
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lorg/greenrobot/essentials/io/LimitedInputStream;->read([BII)I

    move-result p1

    return p1
.end method

.method public read([BII)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    iget v0, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->bytesLeft:I

    if-gtz v0, :cond_0

    const/4 p1, -0x1

    return p1

    .line 5
    :cond_0
    invoke-static {v0, p3}, Ljava/lang/Math;->min(II)I

    move-result p3

    .line 6
    iget-object v0, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->in:Ljava/io/InputStream;

    invoke-virtual {v0, p1, p2, p3}, Ljava/io/InputStream;->read([BII)I

    move-result p1

    if-lez p1, :cond_1

    .line 7
    iget p2, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->bytesLeft:I

    sub-int/2addr p2, p1

    iput p2, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->bytesLeft:I

    :cond_1
    return p1
.end method

.method public skip(J)J
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-gtz v2, :cond_0

    .line 6
    .line 7
    return-wide v0

    .line 8
    :cond_0
    iget v2, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->bytesLeft:I

    .line 9
    .line 10
    int-to-long v2, v2

    .line 11
    invoke-static {v2, v3, p1, p2}, Ljava/lang/Math;->min(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    iget-object v2, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->in:Ljava/io/InputStream;

    .line 16
    .line 17
    invoke-virtual {v2, p1, p2}, Ljava/io/InputStream;->skip(J)J

    .line 18
    .line 19
    .line 20
    move-result-wide p1

    .line 21
    cmp-long v2, p1, v0

    .line 22
    .line 23
    if-lez v2, :cond_1

    .line 24
    .line 25
    iget v0, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->bytesLeft:I

    .line 26
    .line 27
    int-to-long v0, v0

    .line 28
    sub-long/2addr v0, p1

    .line 29
    long-to-int v1, v0

    .line 30
    iput v1, p0, Lorg/greenrobot/essentials/io/LimitedInputStream;->bytesLeft:I

    .line 31
    .line 32
    :cond_1
    return-wide p1
.end method
