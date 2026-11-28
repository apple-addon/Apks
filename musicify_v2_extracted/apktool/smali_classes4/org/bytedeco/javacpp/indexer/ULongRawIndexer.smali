.class public Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;
.super Lorg/bytedeco/javacpp/indexer/ULongIndexer;
.source "MusicApp"


# static fields
.field protected static final RAW:Lorg/bytedeco/javacpp/indexer/Raw;


# instance fields
.field final base:J

.field protected pointer:Lorg/bytedeco/javacpp/LongPointer;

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
    sput-object v0, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/LongPointer;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->limit()J

    move-result-wide v0

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->position()J

    move-result-wide v2

    sub-long/2addr v0, v2

    invoke-static {v0, v1}, Lorg/bytedeco/javacpp/indexer/Index;->create(J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;-><init>(Lorg/bytedeco/javacpp/LongPointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/LongPointer;Lorg/bytedeco/javacpp/indexer/Index;)V
    .locals 6

    .line 4
    invoke-direct {p0, p2}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;-><init>(Lorg/bytedeco/javacpp/indexer/Index;)V

    .line 5
    iput-object p1, p0, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->pointer:Lorg/bytedeco/javacpp/LongPointer;

    .line 6
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->address()J

    move-result-wide v0

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->position()J

    move-result-wide v2

    const-wide/16 v4, 0x8

    mul-long/2addr v2, v4

    add-long/2addr v2, v0

    iput-wide v2, p0, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->base:J

    .line 7
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->limit()J

    move-result-wide v0

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->position()J

    move-result-wide p1

    sub-long/2addr v0, p1

    iput-wide v0, p0, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->size:J

    return-void
.end method

.method public varargs constructor <init>(Lorg/bytedeco/javacpp/LongPointer;[J)V
    .locals 0

    .line 2
    invoke-static {p2}, Lorg/bytedeco/javacpp/indexer/Index;->create([J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;-><init>(Lorg/bytedeco/javacpp/LongPointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/LongPointer;[J[J)V
    .locals 0

    .line 3
    invoke-static {p2, p3}, Lorg/bytedeco/javacpp/indexer/Index;->create([J[J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;-><init>(Lorg/bytedeco/javacpp/LongPointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method


# virtual methods
.method public get(J)Ljava/math/BigInteger;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->getRaw(J)Ljava/math/BigInteger;

    move-result-object p0

    return-object p0
.end method

.method public get(JJ)Ljava/math/BigInteger;
    .locals 0

    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->getRaw(J)Ljava/math/BigInteger;

    move-result-object p0

    return-object p0
.end method

.method public get(JJJ)Ljava/math/BigInteger;
    .locals 0

    .line 5
    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->getRaw(J)Ljava/math/BigInteger;

    move-result-object p0

    return-object p0
.end method

.method public varargs get([J)Ljava/math/BigInteger;
    .locals 2

    .line 6
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->getRaw(J)Ljava/math/BigInteger;

    move-result-object p0

    return-object p0
.end method

.method public get(JJ[Ljava/math/BigInteger;II)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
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

    invoke-virtual {p0, v2, v3}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->getRaw(J)Ljava/math/BigInteger;

    move-result-object v2

    aput-object v2, p5, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get(J[Ljava/math/BigInteger;II)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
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

    invoke-virtual {p0, v2, v3}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->getRaw(J)Ljava/math/BigInteger;

    move-result-object v2

    aput-object v2, p3, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get([J[Ljava/math/BigInteger;II)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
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

    invoke-virtual {p0, v2, v3}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->getRaw(J)Ljava/math/BigInteger;

    move-result-object v2

    aput-object v2, p2, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public getRaw(J)Ljava/math/BigInteger;
    .locals 9

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v7, p0, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->size:J

    .line 6
    .line 7
    const-wide/16 v5, 0x8

    .line 8
    .line 9
    move-wide v1, p1

    .line 10
    invoke-static/range {v1 .. v8}, LJ3/G;->a(JJJJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    invoke-virtual {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Raw;->getLong(J)J

    .line 15
    .line 16
    .line 17
    move-result-wide p0

    .line 18
    invoke-static {p0, p1}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->toBigInteger(J)Ljava/math/BigInteger;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public pointer()Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->pointer:Lorg/bytedeco/javacpp/LongPointer;

    .line 2
    .line 3
    return-object p0
.end method

.method public put(JJJLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 0

    .line 5
    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2, p7}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->putRaw(JLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;

    return-object p0
.end method

.method public put(JJLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 0

    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2, p5}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->putRaw(JLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;

    return-object p0
.end method

.method public put(JJ[Ljava/math/BigInteger;II)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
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

    aget-object v3, p5, v3

    invoke-virtual {p0, v1, v2, v3}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->putRaw(JLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put(JLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->putRaw(JLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;

    move-result-object p0

    return-object p0
.end method

.method public put(J[Ljava/math/BigInteger;II)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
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

    aget-object v3, p3, v3

    invoke-virtual {p0, v1, v2, v3}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->putRaw(JLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put([JLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 2

    .line 6
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1, p2}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->putRaw(JLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;

    return-object p0
.end method

.method public put([J[Ljava/math/BigInteger;II)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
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

    aget-object v3, p2, v3

    invoke-virtual {p0, v1, v2, v3}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->putRaw(JLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public putRaw(JLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 9

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v7, p0, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->size:J

    .line 6
    .line 7
    const-wide/16 v5, 0x8

    .line 8
    .line 9
    move-wide v1, p1

    .line 10
    invoke-static/range {v1 .. v8}, LJ3/G;->a(JJJJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    invoke-static {p3}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->fromBigInteger(Ljava/math/BigInteger;)J

    .line 15
    .line 16
    .line 17
    move-result-wide v1

    .line 18
    invoke-virtual {v0, p1, p2, v1, v2}, Lorg/bytedeco/javacpp/indexer/Raw;->putLong(JJ)V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public bridge synthetic reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;

    move-result-object p0

    return-object p0
.end method

.method public reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;

    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->pointer:Lorg/bytedeco/javacpp/LongPointer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;-><init>(Lorg/bytedeco/javacpp/LongPointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public release()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lorg/bytedeco/javacpp/indexer/ULongRawIndexer;->pointer:Lorg/bytedeco/javacpp/LongPointer;

    .line 3
    .line 4
    return-void
.end method
