.class public Lorg/bytedeco/javacpp/indexer/HyperslabIndex;
.super Lorg/bytedeco/javacpp/indexer/StrideIndex;
.source "MusicApp"


# instance fields
.field protected selectionBlocks:[J

.field protected selectionCounts:[J

.field protected selectionOffsets:[J

.field protected selectionStrides:[J


# direct methods
.method public constructor <init>([J[J[J[J[J)V
    .locals 7

    .line 1
    invoke-static {p1}, Lorg/bytedeco/javacpp/indexer/StrideIndex;->defaultStrides([J)[J

    move-result-object v2

    move-object v0, p0

    move-object v1, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v0 .. v6}, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;-><init>([J[J[J[J[J[J)V

    return-void
.end method

.method public constructor <init>([J[J[J[J[J[J)V
    .locals 2

    .line 2
    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/StrideIndex;-><init>([J[J)V

    .line 3
    iput-object p3, p0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;->selectionOffsets:[J

    .line 4
    iput-object p4, p0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;->selectionStrides:[J

    .line 5
    iput-object p5, p0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;->selectionCounts:[J

    .line 6
    iput-object p6, p0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;->selectionBlocks:[J

    const/4 p1, 0x0

    .line 7
    :goto_0
    array-length p2, p5

    if-ge p1, p2, :cond_0

    .line 8
    iget-object p2, p0, Lorg/bytedeco/javacpp/indexer/Index;->sizes:[J

    aget-wide p3, p5, p1

    aget-wide v0, p6, p1

    mul-long/2addr p3, v0

    aput-wide p3, p2, p1

    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method


# virtual methods
.method public index(J)J
    .locals 10

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;->selectionOffsets:[J

    const/4 v1, 0x0

    aget-wide v2, v0, v1

    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;->selectionStrides:[J

    aget-wide v4, v0, v1

    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;->selectionBlocks:[J

    aget-wide v6, v0, v1

    div-long v8, p1, v6

    mul-long/2addr v8, v4

    add-long/2addr v8, v2

    rem-long/2addr p1, v6

    add-long/2addr p1, v8

    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/StrideIndex;->strides:[J

    aget-wide v0, p0, v1

    mul-long/2addr p1, v0

    return-wide p1
.end method

.method public index(JJ)J
    .locals 14

    .line 2
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;->selectionOffsets:[J

    const/4 v1, 0x0

    aget-wide v2, v0, v1

    iget-object v4, p0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;->selectionStrides:[J

    aget-wide v5, v4, v1

    iget-object v7, p0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;->selectionBlocks:[J

    aget-wide v8, v7, v1

    div-long v10, p1, v8

    mul-long/2addr v10, v5

    add-long/2addr v10, v2

    rem-long v2, p1, v8

    add-long/2addr v2, v10

    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/StrideIndex;->strides:[J

    aget-wide v5, p0, v1

    mul-long/2addr v2, v5

    const/4 v1, 0x1

    aget-wide v5, v0, v1

    aget-wide v8, v4, v1

    aget-wide v10, v7, v1

    div-long v12, p3, v10

    mul-long/2addr v12, v8

    add-long/2addr v12, v5

    rem-long v4, p3, v10

    add-long/2addr v4, v12

    aget-wide v0, p0, v1

    mul-long/2addr v4, v0

    add-long/2addr v4, v2

    return-wide v4
.end method

.method public index(JJJ)J
    .locals 14

    .line 3
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;->selectionOffsets:[J

    const/4 v1, 0x0

    aget-wide v2, v0, v1

    iget-object v4, p0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;->selectionStrides:[J

    aget-wide v5, v4, v1

    iget-object v7, p0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;->selectionBlocks:[J

    aget-wide v8, v7, v1

    div-long v10, p1, v8

    mul-long/2addr v10, v5

    add-long/2addr v10, v2

    rem-long v2, p1, v8

    add-long/2addr v2, v10

    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/StrideIndex;->strides:[J

    aget-wide v5, p0, v1

    mul-long/2addr v2, v5

    const/4 v1, 0x1

    aget-wide v5, v0, v1

    aget-wide v8, v4, v1

    aget-wide v10, v7, v1

    div-long v12, p3, v10

    mul-long/2addr v12, v8

    add-long/2addr v12, v5

    rem-long v5, p3, v10

    add-long/2addr v5, v12

    aget-wide v8, p0, v1

    mul-long/2addr v5, v8

    add-long/2addr v5, v2

    const/4 v1, 0x2

    aget-wide v2, v0, v1

    aget-wide v8, v4, v1

    aget-wide v10, v7, v1

    div-long v12, p5, v10

    mul-long/2addr v12, v8

    add-long/2addr v12, v2

    rem-long v2, p5, v10

    add-long/2addr v2, v12

    aget-wide v0, p0, v1

    mul-long/2addr v2, v0

    add-long/2addr v2, v5

    return-wide v2
.end method

.method public varargs index([J)J
    .locals 13

    const-wide/16 v0, 0x0

    const/4 v2, 0x0

    .line 4
    :goto_0
    array-length v3, p1

    if-ge v2, v3, :cond_0

    .line 5
    aget-wide v3, p1, v2

    .line 6
    iget-object v5, p0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;->selectionOffsets:[J

    aget-wide v5, v5, v2

    iget-object v7, p0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;->selectionStrides:[J

    aget-wide v7, v7, v2

    iget-object v9, p0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;->selectionBlocks:[J

    aget-wide v9, v9, v2

    div-long v11, v3, v9

    mul-long/2addr v11, v7

    add-long/2addr v11, v5

    rem-long/2addr v3, v9

    add-long/2addr v3, v11

    .line 7
    iget-object v5, p0, Lorg/bytedeco/javacpp/indexer/StrideIndex;->strides:[J

    aget-wide v5, v5, v2

    mul-long/2addr v3, v5

    add-long/2addr v0, v3

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-wide v0
.end method
