.class public Lcom/hiby/music/smartlink/tools/RingBuffer;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private in:I

.field private mBuffer:[B

.field protected mLocked:Ljava/lang/Object;

.field private mSize:I

.field private out:I


# direct methods
.method public constructor <init>()V
    .locals 1

    const/high16 v0, 0x20000

    .line 1
    invoke-direct {p0, v0}, Lcom/hiby/music/smartlink/tools/RingBuffer;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->mLocked:Ljava/lang/Object;

    .line 4
    new-array v0, p1, [B

    iput-object v0, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->mBuffer:[B

    .line 5
    iput p1, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->mSize:I

    const/4 p1, 0x0

    .line 6
    iput p1, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->in:I

    .line 7
    iput p1, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->out:I

    return-void
.end method

.method private min(II)I
    .locals 0

    if-ge p1, p2, :cond_0

    goto :goto_0

    :cond_0
    move p1, p2

    :goto_0
    return p1
.end method


# virtual methods
.method public Length()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->mLocked:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->in:I

    .line 5
    .line 6
    iget v2, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->out:I

    .line 7
    .line 8
    sub-int/2addr v1, v2

    .line 9
    monitor-exit v0

    .line 10
    return v1

    .line 11
    :catchall_0
    move-exception v1

    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    throw v1
.end method

.method public read([BI)I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->mLocked:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->in:I

    .line 5
    .line 6
    iget v2, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->out:I

    .line 7
    .line 8
    sub-int/2addr v1, v2

    .line 9
    invoke-direct {p0, p2, v1}, Lcom/hiby/music/smartlink/tools/RingBuffer;->min(II)I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    iget v1, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->mSize:I

    .line 14
    .line 15
    iget v2, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->out:I

    .line 16
    .line 17
    add-int/lit8 v3, v1, -0x1

    .line 18
    .line 19
    and-int/2addr v2, v3

    .line 20
    sub-int/2addr v1, v2

    .line 21
    invoke-direct {p0, p2, v1}, Lcom/hiby/music/smartlink/tools/RingBuffer;->min(II)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    iget-object v2, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->mBuffer:[B

    .line 26
    .line 27
    iget v3, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->out:I

    .line 28
    .line 29
    iget v4, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->mSize:I

    .line 30
    .line 31
    add-int/lit8 v4, v4, -0x1

    .line 32
    .line 33
    and-int/2addr v3, v4

    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-static {v2, v3, p1, v4, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 36
    .line 37
    .line 38
    if-ge v1, p2, :cond_0

    .line 39
    .line 40
    iget-object v2, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->mBuffer:[B

    .line 41
    .line 42
    sub-int v3, p2, v1

    .line 43
    .line 44
    invoke-static {v2, v4, p1, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    :goto_0
    iget p1, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->out:I

    .line 51
    .line 52
    add-int/2addr p1, p2

    .line 53
    iput p1, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->out:I

    .line 54
    .line 55
    iget v1, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->in:I

    .line 56
    .line 57
    if-ne v1, p1, :cond_1

    .line 58
    .line 59
    iput v4, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->out:I

    .line 60
    .line 61
    iput v4, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->in:I

    .line 62
    .line 63
    :cond_1
    monitor-exit v0

    .line 64
    return p2

    .line 65
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    throw p1
.end method

.method public write([BI)I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->mLocked:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->mSize:I

    .line 5
    .line 6
    iget v2, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->in:I

    .line 7
    .line 8
    sub-int/2addr v1, v2

    .line 9
    iget v2, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->out:I

    .line 10
    .line 11
    add-int/2addr v1, v2

    .line 12
    invoke-direct {p0, p2, v1}, Lcom/hiby/music/smartlink/tools/RingBuffer;->min(II)I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    iget v1, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->mSize:I

    .line 17
    .line 18
    iget v2, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->in:I

    .line 19
    .line 20
    add-int/lit8 v3, v1, -0x1

    .line 21
    .line 22
    and-int/2addr v2, v3

    .line 23
    sub-int/2addr v1, v2

    .line 24
    invoke-direct {p0, p2, v1}, Lcom/hiby/music/smartlink/tools/RingBuffer;->min(II)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iget-object v2, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->mBuffer:[B

    .line 29
    .line 30
    iget v3, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->in:I

    .line 31
    .line 32
    iget v4, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->mSize:I

    .line 33
    .line 34
    add-int/lit8 v4, v4, -0x1

    .line 35
    .line 36
    and-int/2addr v3, v4

    .line 37
    const/4 v4, 0x0

    .line 38
    invoke-static {p1, v4, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 39
    .line 40
    .line 41
    if-ge v1, p2, :cond_0

    .line 42
    .line 43
    iget-object v2, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->mBuffer:[B

    .line 44
    .line 45
    sub-int v3, p2, v1

    .line 46
    .line 47
    invoke-static {p1, v1, v2, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    :goto_0
    iget p1, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->in:I

    .line 54
    .line 55
    add-int/2addr p1, p2

    .line 56
    iput p1, p0, Lcom/hiby/music/smartlink/tools/RingBuffer;->in:I

    .line 57
    .line 58
    monitor-exit v0

    .line 59
    return p2

    .line 60
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    throw p1
.end method
