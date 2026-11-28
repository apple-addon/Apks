.class public Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;
.super Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.source "MusicApp"


# static fields
.field protected static final RAW:Lorg/bytedeco/javacpp/indexer/Raw;


# instance fields
.field final base:J

.field protected pointer:Lorg/bytedeco/javacpp/BytePointer;

.field final size:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/bytedeco/javacpp/indexer/Raw;->getInstance()Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/BytePointer;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->limit()J

    move-result-wide v0

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->position()J

    move-result-wide v2

    sub-long/2addr v0, v2

    invoke-static {v0, v1}, Lorg/bytedeco/javacpp/indexer/Index;->create(J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;-><init>(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/indexer/Index;)V
    .locals 4

    .line 4
    invoke-direct {p0, p2}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;-><init>(Lorg/bytedeco/javacpp/indexer/Index;)V

    .line 5
    iput-object p1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->pointer:Lorg/bytedeco/javacpp/BytePointer;

    .line 6
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->address()J

    move-result-wide v0

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->position()J

    move-result-wide v2

    add-long/2addr v2, v0

    iput-wide v2, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 7
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->limit()J

    move-result-wide v0

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->position()J

    move-result-wide p1

    sub-long/2addr v0, p1

    iput-wide v0, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    return-void
.end method

.method public varargs constructor <init>(Lorg/bytedeco/javacpp/BytePointer;[J)V
    .locals 1

    .line 2
    invoke-static {p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->strides([J)[J

    move-result-object v0

    invoke-direct {p0, p1, p2, v0}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;-><init>(Lorg/bytedeco/javacpp/BytePointer;[J[J)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/BytePointer;[J[J)V
    .locals 0

    .line 3
    invoke-static {p2, p3}, Lorg/bytedeco/javacpp/indexer/Index;->create([J[J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;-><init>(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method


# virtual methods
.method public get(J)B
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->getRaw(J)B

    move-result p0

    return p0
.end method

.method public get(JJ)B
    .locals 0

    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->getRaw(J)B

    move-result p0

    return p0
.end method

.method public get(JJJ)B
    .locals 0

    .line 5
    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->getRaw(J)B

    move-result p0

    return p0
.end method

.method public varargs get([J)B
    .locals 2

    .line 6
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->getRaw(J)B

    move-result p0

    return p0
.end method

.method public get(JJ[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 6

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p7, :cond_0

    add-int v1, p6, v0

    .line 4
    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide v2

    int-to-long v4, v0

    add-long/2addr v2, v4

    invoke-virtual {p0, v2, v3}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->getRaw(J)B

    move-result v2

    aput-byte v2, p5, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get(J[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 6

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p5, :cond_0

    add-int v1, p4, v0

    .line 2
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide v2

    int-to-long v4, v0

    add-long/2addr v2, v4

    invoke-virtual {p0, v2, v3}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->getRaw(J)B

    move-result v2

    aput-byte v2, p3, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get([J[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 6

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p4, :cond_0

    add-int v1, p3, v0

    .line 7
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v2

    int-to-long v4, v0

    add-long/2addr v2, v4

    invoke-virtual {p0, v2, v3}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->getRaw(J)B

    move-result v2

    aput-byte v2, p2, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public getByte(J)B
    .locals 7

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    .line 6
    .line 7
    const-wide/16 v5, 0x1

    .line 8
    .line 9
    sub-long/2addr v3, v5

    .line 10
    invoke-static {p1, p2, v3, v4}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    add-long/2addr p0, v1

    .line 15
    invoke-virtual {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Raw;->getByte(J)B

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public getChar(J)C
    .locals 7

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    .line 6
    .line 7
    const-wide/16 v5, 0x1

    .line 8
    .line 9
    sub-long/2addr v3, v5

    .line 10
    invoke-static {p1, p2, v3, v4}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    add-long/2addr p0, v1

    .line 15
    invoke-virtual {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Raw;->getChar(J)C

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public getDouble(J)D
    .locals 7

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    .line 6
    .line 7
    const-wide/16 v5, 0x7

    .line 8
    .line 9
    sub-long/2addr v3, v5

    .line 10
    invoke-static {p1, p2, v3, v4}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    add-long/2addr p0, v1

    .line 15
    invoke-virtual {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Raw;->getDouble(J)D

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    return-wide p0
.end method

.method public getFloat(J)F
    .locals 7

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    .line 6
    .line 7
    const-wide/16 v5, 0x3

    .line 8
    .line 9
    sub-long/2addr v3, v5

    .line 10
    invoke-static {p1, p2, v3, v4}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    add-long/2addr p0, v1

    .line 15
    invoke-virtual {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Raw;->getFloat(J)F

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public getInt(J)I
    .locals 7

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    .line 6
    .line 7
    const-wide/16 v5, 0x3

    .line 8
    .line 9
    sub-long/2addr v3, v5

    .line 10
    invoke-static {p1, p2, v3, v4}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    add-long/2addr p0, v1

    .line 15
    invoke-virtual {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Raw;->getInt(J)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public getLong(J)J
    .locals 7

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    .line 6
    .line 7
    const-wide/16 v5, 0x7

    .line 8
    .line 9
    sub-long/2addr v3, v5

    .line 10
    invoke-static {p1, p2, v3, v4}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    add-long/2addr p0, v1

    .line 15
    invoke-virtual {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Raw;->getLong(J)J

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    return-wide p0
.end method

.method public getRaw(J)B
    .locals 5

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    .line 6
    .line 7
    invoke-static {p1, p2, v3, v4}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    add-long/2addr p0, v1

    .line 12
    invoke-virtual {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Raw;->getByte(J)B

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public getShort(J)S
    .locals 7

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    .line 6
    .line 7
    const-wide/16 v5, 0x1

    .line 8
    .line 9
    sub-long/2addr v3, v5

    .line 10
    invoke-static {p1, p2, v3, v4}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    add-long/2addr p0, v1

    .line 15
    invoke-virtual {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Raw;->getShort(J)S

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public pointer()Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->pointer:Lorg/bytedeco/javacpp/BytePointer;

    .line 2
    .line 3
    return-object p0
.end method

.method public put(JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->putRaw(JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public put(JJB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 0

    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2, p5}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->putRaw(JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    return-object p0
.end method

.method public put(JJJB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 0

    .line 5
    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2, p7}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->putRaw(JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    return-object p0
.end method

.method public put(JJ[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p7, :cond_0

    .line 4
    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide v1

    int-to-long v3, v0

    add-long/2addr v1, v3

    add-int v3, p6, v0

    aget-byte v3, p5, v3

    invoke-virtual {p0, v1, v2, v3}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->putRaw(JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put(J[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p5, :cond_0

    .line 2
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide v1

    int-to-long v3, v0

    add-long/2addr v1, v3

    add-int v3, p4, v0

    aget-byte v3, p3, v3

    invoke-virtual {p0, v1, v2, v3}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->putRaw(JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put([JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 2

    .line 6
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1, p2}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->putRaw(JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    return-object p0
.end method

.method public put([J[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p4, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v1

    int-to-long v3, v0

    add-long/2addr v1, v3

    add-int v3, p3, v0

    aget-byte v3, p2, v3

    invoke-virtual {p0, v1, v2, v3}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->putRaw(JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public putByte(JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 7

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    .line 6
    .line 7
    const-wide/16 v5, 0x1

    .line 8
    .line 9
    sub-long/2addr v3, v5

    .line 10
    invoke-static {p1, p2, v3, v4}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    add-long/2addr p1, v1

    .line 15
    invoke-virtual {v0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/Raw;->putByte(JB)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public putChar(JC)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 7

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    .line 6
    .line 7
    const-wide/16 v5, 0x1

    .line 8
    .line 9
    sub-long/2addr v3, v5

    .line 10
    invoke-static {p1, p2, v3, v4}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    add-long/2addr p1, v1

    .line 15
    invoke-virtual {v0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/Raw;->putChar(JC)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public putDouble(JD)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 7

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    .line 6
    .line 7
    const-wide/16 v5, 0x7

    .line 8
    .line 9
    sub-long/2addr v3, v5

    .line 10
    invoke-static {p1, p2, v3, v4}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    add-long/2addr p1, v1

    .line 15
    invoke-virtual {v0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Raw;->putDouble(JD)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public putFloat(JF)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 7

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    .line 6
    .line 7
    const-wide/16 v5, 0x3

    .line 8
    .line 9
    sub-long/2addr v3, v5

    .line 10
    invoke-static {p1, p2, v3, v4}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    add-long/2addr p1, v1

    .line 15
    invoke-virtual {v0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/Raw;->putFloat(JF)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public putInt(JI)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 7

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    .line 6
    .line 7
    const-wide/16 v5, 0x3

    .line 8
    .line 9
    sub-long/2addr v3, v5

    .line 10
    invoke-static {p1, p2, v3, v4}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    add-long/2addr p1, v1

    .line 15
    invoke-virtual {v0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/Raw;->putInt(JI)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public putLong(JJ)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 7

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    .line 6
    .line 7
    const-wide/16 v5, 0x7

    .line 8
    .line 9
    sub-long/2addr v3, v5

    .line 10
    invoke-static {p1, p2, v3, v4}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    add-long/2addr p1, v1

    .line 15
    invoke-virtual {v0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Raw;->putLong(JJ)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public putRaw(JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 5

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    .line 6
    .line 7
    invoke-static {p1, p2, v3, v4}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    add-long/2addr p1, v1

    .line 12
    invoke-virtual {v0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/Raw;->putByte(JB)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public putShort(JS)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 7

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->size:J

    .line 6
    .line 7
    const-wide/16 v5, 0x1

    .line 8
    .line 9
    sub-long/2addr v3, v5

    .line 10
    invoke-static {p1, p2, v3, v4}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    add-long/2addr p1, v1

    .line 15
    invoke-virtual {v0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/Raw;->putShort(JS)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;

    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->pointer:Lorg/bytedeco/javacpp/BytePointer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;-><init>(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public bridge synthetic reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public release()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;->pointer:Lorg/bytedeco/javacpp/BytePointer;

    .line 3
    .line 4
    return-void
.end method
