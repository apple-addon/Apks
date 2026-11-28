.class public Lcom/auraudio/music/tools/CircularByteBuffer;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;,
        Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;
    }
.end annotation


# static fields
.field private static final DEFAULT_SIZE:I = 0x400

.field public static final INFINITE_SIZE:I = -0x1


# instance fields
.field protected blockingWrite:Z

.field protected buffer:[B

.field protected in:Ljava/io/InputStream;

.field protected volatile infinite:Z

.field protected inputStreamClosed:Z

.field protected volatile markPosition:I

.field protected volatile markSize:I

.field protected out:Ljava/io/OutputStream;

.field protected outputStreamClosed:Z

.field protected volatile readPosition:I

.field protected volatile writePosition:I


# direct methods
.method public constructor <init>()V
    .locals 2

    const/16 v0, 0x400

    const/4 v1, 0x1

    .line 1
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/tools/CircularByteBuffer;-><init>(IZ)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/tools/CircularByteBuffer;-><init>(IZ)V

    return-void
.end method

.method public constructor <init>(IZ)V
    .locals 3

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 6
    iput v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    .line 7
    iput v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 8
    iput v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markSize:I

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->infinite:Z

    const/4 v1, 0x1

    .line 10
    iput-boolean v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->blockingWrite:Z

    .line 11
    new-instance v2, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;

    invoke-direct {v2, p0}, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferInputStream;-><init>(Lcom/auraudio/music/tools/CircularByteBuffer;)V

    iput-object v2, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->in:Ljava/io/InputStream;

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->inputStreamClosed:Z

    .line 13
    new-instance v2, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;

    invoke-direct {v2, p0}, Lcom/auraudio/music/tools/CircularByteBuffer$CircularByteBufferOutputStream;-><init>(Lcom/auraudio/music/tools/CircularByteBuffer;)V

    iput-object v2, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->out:Ljava/io/OutputStream;

    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->outputStreamClosed:Z

    const/4 v2, -0x1

    if-ne p1, v2, :cond_0

    const/16 p1, 0x400

    .line 15
    new-array p1, p1, [B

    iput-object p1, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    .line 16
    iput-boolean v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->infinite:Z

    goto :goto_0

    .line 17
    :cond_0
    new-array p1, p1, [B

    iput-object p1, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    .line 18
    iput-boolean v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->infinite:Z

    .line 19
    :goto_0
    iput-boolean p2, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->blockingWrite:Z

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 1

    const/16 v0, 0x400

    .line 3
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/tools/CircularByteBuffer;-><init>(IZ)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/CircularByteBuffer;)I
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/CircularByteBuffer;->available()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/tools/CircularByteBuffer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/CircularByteBuffer;->ensureMark()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/tools/CircularByteBuffer;)I
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/CircularByteBuffer;->spaceLeft()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/tools/CircularByteBuffer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/CircularByteBuffer;->resize()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private available()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    .line 4
    .line 5
    if-gt v0, v1, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    .line 8
    .line 9
    iget v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 10
    .line 11
    :goto_0
    sub-int/2addr v0, v1

    .line 12
    return v0

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    .line 14
    .line 15
    array-length v0, v0

    .line 16
    iget v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 17
    .line 18
    iget v2, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    .line 19
    .line 20
    sub-int/2addr v1, v2

    .line 21
    goto :goto_0
.end method

.method private ensureMark()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/CircularByteBuffer;->marked()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markSize:I

    .line 6
    .line 7
    if-le v0, v1, :cond_0

    .line 8
    .line 9
    iget v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markSize:I

    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method private marked()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 4
    .line 5
    if-gt v0, v1, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 8
    .line 9
    iget v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 10
    .line 11
    :goto_0
    sub-int/2addr v0, v1

    .line 12
    return v0

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    .line 14
    .line 15
    array-length v0, v0

    .line 16
    iget v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 17
    .line 18
    iget v2, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 19
    .line 20
    sub-int/2addr v1, v2

    .line 21
    goto :goto_0
.end method

.method private resize()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    mul-int/lit8 v0, v0, 0x2

    .line 5
    .line 6
    new-array v0, v0, [B

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/tools/CircularByteBuffer;->marked()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/tools/CircularByteBuffer;->available()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    iget v3, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 17
    .line 18
    iget v4, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    .line 19
    .line 20
    const/4 v5, 0x0

    .line 21
    if-gt v3, v4, :cond_0

    .line 22
    .line 23
    iget v3, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    .line 24
    .line 25
    iget v4, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 26
    .line 27
    sub-int/2addr v3, v4

    .line 28
    iget-object v4, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    .line 29
    .line 30
    iget v6, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 31
    .line 32
    invoke-static {v4, v6, v0, v5, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object v3, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    .line 37
    .line 38
    array-length v3, v3

    .line 39
    iget v4, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 40
    .line 41
    sub-int/2addr v3, v4

    .line 42
    iget-object v4, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    .line 43
    .line 44
    iget v6, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 45
    .line 46
    invoke-static {v4, v6, v0, v5, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 47
    .line 48
    .line 49
    iget v4, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    .line 50
    .line 51
    iget-object v6, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    .line 52
    .line 53
    invoke-static {v6, v5, v0, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 54
    .line 55
    .line 56
    :goto_0
    iput-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    .line 57
    .line 58
    iput v5, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 59
    .line 60
    iput v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 61
    .line 62
    add-int/2addr v1, v2

    .line 63
    iput v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    .line 64
    .line 65
    return-void
.end method

.method private spaceLeft()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 8
    .line 9
    iget v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    .line 10
    .line 11
    sub-int/2addr v0, v1

    .line 12
    add-int/lit8 v0, v0, -0x1

    .line 13
    .line 14
    return v0

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    .line 16
    .line 17
    array-length v0, v0

    .line 18
    add-int/lit8 v0, v0, -0x1

    .line 19
    .line 20
    iget v1, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    .line 21
    .line 22
    iget v2, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 23
    .line 24
    sub-int/2addr v1, v2

    .line 25
    sub-int/2addr v0, v1

    .line 26
    return v0
.end method


# virtual methods
.method public clear()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->readPosition:I

    .line 4
    .line 5
    iput v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->writePosition:I

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->markPosition:I

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->outputStreamClosed:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->inputStreamClosed:Z

    .line 12
    .line 13
    monitor-exit p0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw v0
.end method

.method public getAvailable()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lcom/auraudio/music/tools/CircularByteBuffer;->available()I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    monitor-exit p0

    .line 7
    return v0

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw v0
.end method

.method public getInputStream()Ljava/io/InputStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->in:Ljava/io/InputStream;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOutputStream()Ljava/io/OutputStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->out:Ljava/io/OutputStream;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSize()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/tools/CircularByteBuffer;->buffer:[B

    .line 3
    .line 4
    array-length v0, v0

    .line 5
    monitor-exit p0

    .line 6
    return v0

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    throw v0
.end method

.method public getSpaceLeft()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lcom/auraudio/music/tools/CircularByteBuffer;->spaceLeft()I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    monitor-exit p0

    .line 7
    return v0

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw v0
.end method
