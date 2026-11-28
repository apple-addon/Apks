.class public Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;
.super Lorg/bytedeco/javacpp/indexer/BooleanIndexer;
.source "MusicApp"


# static fields
.field protected static final RAW:Lorg/bytedeco/javacpp/indexer/Raw;


# instance fields
.field final base:J

.field protected pointer:Lorg/bytedeco/javacpp/BooleanPointer;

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
    sput-object v0, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/BooleanPointer;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->limit()J

    move-result-wide v0

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->position()J

    move-result-wide v2

    sub-long/2addr v0, v2

    invoke-static {v0, v1}, Lorg/bytedeco/javacpp/indexer/Index;->create(J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;-><init>(Lorg/bytedeco/javacpp/BooleanPointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/BooleanPointer;Lorg/bytedeco/javacpp/indexer/Index;)V
    .locals 4

    .line 4
    invoke-direct {p0, p2}, Lorg/bytedeco/javacpp/indexer/BooleanIndexer;-><init>(Lorg/bytedeco/javacpp/indexer/Index;)V

    .line 5
    iput-object p1, p0, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->pointer:Lorg/bytedeco/javacpp/BooleanPointer;

    .line 6
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->address()J

    move-result-wide v0

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->position()J

    move-result-wide v2

    add-long/2addr v2, v0

    iput-wide v2, p0, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->base:J

    .line 7
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->limit()J

    move-result-wide v0

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->position()J

    move-result-wide p1

    sub-long/2addr v0, p1

    iput-wide v0, p0, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->size:J

    return-void
.end method

.method public varargs constructor <init>(Lorg/bytedeco/javacpp/BooleanPointer;[J)V
    .locals 1

    .line 2
    invoke-static {p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->strides([J)[J

    move-result-object v0

    invoke-direct {p0, p1, p2, v0}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;-><init>(Lorg/bytedeco/javacpp/BooleanPointer;[J[J)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/BooleanPointer;[J[J)V
    .locals 0

    .line 3
    invoke-static {p2, p3}, Lorg/bytedeco/javacpp/indexer/Index;->create([J[J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;-><init>(Lorg/bytedeco/javacpp/BooleanPointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method


# virtual methods
.method public get(JJ[ZII)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;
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

    invoke-virtual {p0, v2, v3}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->getRaw(J)Z

    move-result v2

    aput-boolean v2, p5, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get(J[ZII)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;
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

    invoke-virtual {p0, v2, v3}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->getRaw(J)Z

    move-result v2

    aput-boolean v2, p3, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get([J[ZII)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;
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

    invoke-virtual {p0, v2, v3}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->getRaw(J)Z

    move-result v2

    aput-boolean v2, p2, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get(J)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->getRaw(J)Z

    move-result p0

    return p0
.end method

.method public get(JJ)Z
    .locals 0

    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->getRaw(J)Z

    move-result p0

    return p0
.end method

.method public get(JJJ)Z
    .locals 0

    .line 5
    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->getRaw(J)Z

    move-result p0

    return p0
.end method

.method public varargs get([J)Z
    .locals 2

    .line 6
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->getRaw(J)Z

    move-result p0

    return p0
.end method

.method public getRaw(J)Z
    .locals 5

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->size:J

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
    invoke-virtual {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Raw;->getBoolean(J)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public pointer()Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->pointer:Lorg/bytedeco/javacpp/BooleanPointer;

    .line 2
    .line 3
    return-object p0
.end method

.method public put(JJJZ)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;
    .locals 0

    .line 5
    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2, p7}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->putRaw(JZ)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;

    return-object p0
.end method

.method public put(JJZ)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;
    .locals 0

    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2, p5}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->putRaw(JZ)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;

    return-object p0
.end method

.method public put(JJ[ZII)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;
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

    aget-boolean v3, p5, v3

    invoke-virtual {p0, v1, v2, v3}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->putRaw(JZ)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put(JZ)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->putRaw(JZ)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;

    move-result-object p0

    return-object p0
.end method

.method public put(J[ZII)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;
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

    aget-boolean v3, p3, v3

    invoke-virtual {p0, v1, v2, v3}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->putRaw(JZ)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put([JZ)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;
    .locals 2

    .line 6
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1, p2}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->putRaw(JZ)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;

    return-object p0
.end method

.method public put([J[ZII)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;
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

    aget-boolean v3, p2, v3

    invoke-virtual {p0, v1, v2, v3}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->putRaw(JZ)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public putRaw(JZ)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;
    .locals 5

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->base:J

    .line 4
    .line 5
    iget-wide v3, p0, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->size:J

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
    invoke-virtual {v0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/Raw;->putBoolean(JZ)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;

    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->pointer:Lorg/bytedeco/javacpp/BooleanPointer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;-><init>(Lorg/bytedeco/javacpp/BooleanPointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public bridge synthetic reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/BooleanIndexer;

    move-result-object p0

    return-object p0
.end method

.method public release()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lorg/bytedeco/javacpp/indexer/BooleanRawIndexer;->pointer:Lorg/bytedeco/javacpp/BooleanPointer;

    .line 3
    .line 4
    return-void
.end method
