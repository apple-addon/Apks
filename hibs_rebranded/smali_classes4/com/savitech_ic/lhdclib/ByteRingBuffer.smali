.class final Lcom/savitech_ic/lhdclib/ByteRingBuffer;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private rBuf:[B

.field private rBufPos:I

.field private rBufSize:I

.field private rBufUsed:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-lez p1, :cond_0

    .line 5
    .line 6
    iput p1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufSize:I

    .line 7
    .line 8
    new-array p1, p1, [B

    .line 9
    .line 10
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBuf:[B

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method private append([BII)V
    .locals 2

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    if-ltz p3, :cond_1

    .line 5
    .line 6
    iget v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufPos:I

    .line 7
    .line 8
    iget v1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufUsed:I

    .line 9
    .line 10
    add-int/2addr v0, v1

    .line 11
    invoke-direct {p0, v0}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->clip(I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBuf:[B

    .line 16
    .line 17
    invoke-static {p1, p2, v1, v0, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 18
    .line 19
    .line 20
    iget p1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufUsed:I

    .line 21
    .line 22
    add-int/2addr p1, p3

    .line 23
    iput p1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufUsed:I

    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 27
    .line 28
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 29
    .line 30
    .line 31
    throw p1
.end method

.method private clip(I)I
    .locals 1

    .line 1
    iget v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufSize:I

    .line 2
    .line 3
    if-ge p1, v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sub-int/2addr p1, v0

    .line 7
    :goto_0
    return p1
.end method

.method private remove([BII)V
    .locals 2

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    if-ltz p3, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBuf:[B

    .line 7
    .line 8
    iget v1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufPos:I

    .line 9
    .line 10
    invoke-static {v0, v1, p1, p2, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 11
    .line 12
    .line 13
    iget p1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufPos:I

    .line 14
    .line 15
    add-int/2addr p1, p3

    .line 16
    invoke-direct {p0, p1}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->clip(I)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iput p1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufPos:I

    .line 21
    .line 22
    iget p1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufUsed:I

    .line 23
    .line 24
    sub-int/2addr p1, p3

    .line 25
    iput p1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufUsed:I

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 29
    .line 30
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1
.end method


# virtual methods
.method public clear()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufPos:I

    .line 3
    .line 4
    iput v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufUsed:I

    .line 5
    .line 6
    return-void
.end method

.method public discard(I)V
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufUsed:I

    .line 4
    .line 5
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufPos:I

    .line 10
    .line 11
    add-int/2addr v0, p1

    .line 12
    invoke-direct {p0, v0}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->clip(I)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iput v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufPos:I

    .line 17
    .line 18
    iget v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufUsed:I

    .line 19
    .line 20
    sub-int/2addr v0, p1

    .line 21
    iput v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufUsed:I

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 25
    .line 26
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p1
.end method

.method public getFree()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufSize:I

    .line 2
    .line 3
    iget v1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufUsed:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public getSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufSize:I

    .line 2
    .line 3
    return v0
.end method

.method public getUsed()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufUsed:I

    .line 2
    .line 3
    return v0
.end method

.method public read([B)I
    .locals 2

    .line 6
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->read([BII)I

    move-result p1

    return p1
.end method

.method public read([BII)I
    .locals 3

    if-ltz p3, :cond_0

    .line 1
    iget v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufUsed:I

    iget v1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufSize:I

    iget v2, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufPos:I

    sub-int/2addr v1, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-static {p3, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->remove([BII)V

    sub-int/2addr p3, v0

    .line 3
    iget v1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufUsed:I

    invoke-static {p3, v1}, Ljava/lang/Math;->min(II)I

    move-result p3

    add-int/2addr p2, v0

    .line 4
    invoke-direct {p0, p1, p2, p3}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->remove([BII)V

    add-int/2addr v0, p3

    return v0

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method public resize(I)V
    .locals 3

    .line 1
    if-lez p1, :cond_1

    .line 2
    .line 3
    iget v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufUsed:I

    .line 4
    .line 5
    if-ge p1, v0, :cond_0

    .line 6
    .line 7
    sub-int/2addr v0, p1

    .line 8
    invoke-virtual {p0, v0}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->discard(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    new-array v0, p1, [B

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p0, v0, v1, p1}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->read([BII)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBuf:[B

    .line 19
    .line 20
    iput p1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufSize:I

    .line 21
    .line 22
    iput v1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufPos:I

    .line 23
    .line 24
    iput v2, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufUsed:I

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1
.end method

.method public write([B)I
    .locals 2

    .line 12
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->write([BII)I

    move-result p1

    return p1
.end method

.method public write([BII)I
    .locals 3

    if-ltz p3, :cond_2

    .line 1
    iget v0, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufUsed:I

    if-nez v0, :cond_0

    const/4 v1, 0x0

    .line 2
    iput v1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufPos:I

    .line 3
    :cond_0
    iget v1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufPos:I

    add-int/2addr v1, v0

    .line 4
    iget v2, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufSize:I

    if-ge v1, v2, :cond_1

    sub-int/2addr v2, v1

    .line 5
    invoke-static {p3, v2}, Ljava/lang/Math;->min(II)I

    move-result v0

    .line 6
    invoke-direct {p0, p1, p2, v0}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->append([BII)V

    sub-int/2addr p3, v0

    .line 7
    iget v1, p0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->rBufPos:I

    invoke-static {p3, v1}, Ljava/lang/Math;->min(II)I

    move-result p3

    add-int/2addr p2, v0

    .line 8
    invoke-direct {p0, p1, p2, p3}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->append([BII)V

    add-int/2addr v0, p3

    return v0

    :cond_1
    sub-int/2addr v2, v0

    .line 9
    invoke-static {p3, v2}, Ljava/lang/Math;->min(II)I

    move-result p3

    .line 10
    invoke-direct {p0, p1, p2, p3}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->append([BII)V

    return p3

    .line 11
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method
