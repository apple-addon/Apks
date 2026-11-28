.class public Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;
.super Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
.source "MusicApp"


# static fields
.field protected static final RAW:Lorg/bytedeco/javacpp/indexer/Raw;


# instance fields
.field final base:J

.field protected pointer:Lorg/bytedeco/javacpp/DoublePointer;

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
    sput-object v0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/DoublePointer;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->limit()J

    move-result-wide v0

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->position()J

    move-result-wide v2

    sub-long/2addr v0, v2

    invoke-static {v0, v1}, Lorg/bytedeco/javacpp/indexer/Index;->create(J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;-><init>(Lorg/bytedeco/javacpp/DoublePointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/DoublePointer;Lorg/bytedeco/javacpp/indexer/Index;)V
    .locals 6

    .line 4
    invoke-direct {p0, p2}, Lorg/bytedeco/javacpp/indexer/DoubleIndexer;-><init>(Lorg/bytedeco/javacpp/indexer/Index;)V

    .line 5
    iput-object p1, p0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->pointer:Lorg/bytedeco/javacpp/DoublePointer;

    .line 6
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->address()J

    move-result-wide v0

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->position()J

    move-result-wide v2

    const-wide/16 v4, 0x8

    mul-long/2addr v2, v4

    add-long/2addr v2, v0

    iput-wide v2, p0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->base:J

    .line 7
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->limit()J

    move-result-wide v0

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->position()J

    move-result-wide p1

    sub-long/2addr v0, p1

    iput-wide v0, p0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->size:J

    return-void
.end method

.method public varargs constructor <init>(Lorg/bytedeco/javacpp/DoublePointer;[J)V
    .locals 0

    .line 2
    invoke-static {p2}, Lorg/bytedeco/javacpp/indexer/Index;->create([J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;-><init>(Lorg/bytedeco/javacpp/DoublePointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/DoublePointer;[J[J)V
    .locals 0

    .line 3
    invoke-static {p2, p3}, Lorg/bytedeco/javacpp/indexer/Index;->create([J[J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;-><init>(Lorg/bytedeco/javacpp/DoublePointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method


# virtual methods
.method public get(J)D
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->getRaw(J)D

    move-result-wide p0

    return-wide p0
.end method

.method public get(JJ)D
    .locals 0

    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->getRaw(J)D

    move-result-wide p0

    return-wide p0
.end method

.method public get(JJJ)D
    .locals 0

    .line 5
    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->getRaw(J)D

    move-result-wide p0

    return-wide p0
.end method

.method public varargs get([J)D
    .locals 2

    .line 6
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->getRaw(J)D

    move-result-wide p0

    return-wide p0
.end method

.method public get(JJ[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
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

    invoke-virtual {p0, v2, v3}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->getRaw(J)D

    move-result-wide v2

    aput-wide v2, p5, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get(J[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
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

    invoke-virtual {p0, v2, v3}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->getRaw(J)D

    move-result-wide v2

    aput-wide v2, p3, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get([J[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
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

    invoke-virtual {p0, v2, v3}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->getRaw(J)D

    move-result-wide v2

    aput-wide v2, p2, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public getRaw(J)D
    .locals 9

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v7, p0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->size:J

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
    invoke-virtual {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Raw;->getDouble(J)D

    .line 15
    .line 16
    .line 17
    move-result-wide p0

    .line 18
    return-wide p0
.end method

.method public pointer()Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->pointer:Lorg/bytedeco/javacpp/DoublePointer;

    .line 2
    .line 3
    return-object p0
.end method

.method public put(JD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->putRaw(JD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    move-result-object p0

    return-object p0
.end method

.method public put(JJD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 0

    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2, p5, p6}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->putRaw(JD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    return-object p0
.end method

.method public put(JJJD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 0

    .line 5
    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2, p7, p8}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->putRaw(JD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    return-object p0
.end method

.method public put(JJ[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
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

    aget-wide v3, p5, v3

    invoke-virtual {p0, v1, v2, v3, v4}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->putRaw(JD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put(J[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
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

    aget-wide v3, p3, v3

    invoke-virtual {p0, v1, v2, v3, v4}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->putRaw(JD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put([JD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 2

    .line 6
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1, p2, p3}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->putRaw(JD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    return-object p0
.end method

.method public put([J[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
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

    aget-wide v3, p2, v3

    invoke-virtual {p0, v1, v2, v3, v4}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->putRaw(JD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public putRaw(JD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 9

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v7, p0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->size:J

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
    invoke-virtual {v0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Raw;->putDouble(JD)V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;

    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->pointer:Lorg/bytedeco/javacpp/DoublePointer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;-><init>(Lorg/bytedeco/javacpp/DoublePointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public bridge synthetic reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    move-result-object p0

    return-object p0
.end method

.method public release()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;->pointer:Lorg/bytedeco/javacpp/DoublePointer;

    .line 3
    .line 4
    return-void
.end method
