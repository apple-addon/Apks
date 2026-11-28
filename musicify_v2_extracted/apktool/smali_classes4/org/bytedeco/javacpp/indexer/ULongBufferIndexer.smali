.class public Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;
.super Lorg/bytedeco/javacpp/indexer/ULongIndexer;
.source "MusicApp"


# instance fields
.field protected buffer:Ljava/nio/LongBuffer;


# direct methods
.method public constructor <init>(Ljava/nio/LongBuffer;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    move-result v0

    int-to-long v0, v0

    invoke-static {v0, v1}, Lorg/bytedeco/javacpp/indexer/Index;->create(J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;-><init>(Ljava/nio/LongBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method

.method public constructor <init>(Ljava/nio/LongBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V
    .locals 0

    .line 4
    invoke-direct {p0, p2}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;-><init>(Lorg/bytedeco/javacpp/indexer/Index;)V

    .line 5
    iput-object p1, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    return-void
.end method

.method public varargs constructor <init>(Ljava/nio/LongBuffer;[J)V
    .locals 0

    .line 2
    invoke-static {p2}, Lorg/bytedeco/javacpp/indexer/Index;->create([J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;-><init>(Ljava/nio/LongBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method

.method public constructor <init>(Ljava/nio/LongBuffer;[J[J)V
    .locals 0

    .line 3
    invoke-static {p2, p3}, Lorg/bytedeco/javacpp/indexer/Index;->create([J[J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;-><init>(Ljava/nio/LongBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method


# virtual methods
.method public buffer()Ljava/nio/Buffer;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    .line 2
    .line 3
    return-object p0
.end method

.method public get(J)Ljava/math/BigInteger;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide p0

    long-to-int p0, p0

    invoke-virtual {v0, p0}, Ljava/nio/LongBuffer;->get(I)J

    move-result-wide p0

    invoke-static {p0, p1}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->toBigInteger(J)Ljava/math/BigInteger;

    move-result-object p0

    return-object p0
.end method

.method public get(JJ)Ljava/math/BigInteger;
    .locals 1

    .line 3
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide p0

    long-to-int p0, p0

    invoke-virtual {v0, p0}, Ljava/nio/LongBuffer;->get(I)J

    move-result-wide p0

    invoke-static {p0, p1}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->toBigInteger(J)Ljava/math/BigInteger;

    move-result-object p0

    return-object p0
.end method

.method public get(JJJ)Ljava/math/BigInteger;
    .locals 1

    .line 5
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJJ)J

    move-result-wide p0

    long-to-int p0, p0

    invoke-virtual {v0, p0}, Ljava/nio/LongBuffer;->get(I)J

    move-result-wide p0

    invoke-static {p0, p1}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->toBigInteger(J)Ljava/math/BigInteger;

    move-result-object p0

    return-object p0
.end method

.method public varargs get([J)Ljava/math/BigInteger;
    .locals 1

    .line 6
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide p0

    long-to-int p0, p0

    invoke-virtual {v0, p0}, Ljava/nio/LongBuffer;->get(I)J

    move-result-wide p0

    invoke-static {p0, p1}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->toBigInteger(J)Ljava/math/BigInteger;

    move-result-object p0

    return-object p0
.end method

.method public get(JJ[Ljava/math/BigInteger;II)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p7, :cond_0

    add-int v1, p6, v0

    .line 4
    iget-object v2, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide v3

    long-to-int v3, v3

    add-int/2addr v3, v0

    invoke-virtual {v2, v3}, Ljava/nio/LongBuffer;->get(I)J

    move-result-wide v2

    invoke-static {v2, v3}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->toBigInteger(J)Ljava/math/BigInteger;

    move-result-object v2

    aput-object v2, p5, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get(J[Ljava/math/BigInteger;II)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p5, :cond_0

    add-int v1, p4, v0

    .line 2
    iget-object v2, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide v3

    long-to-int v3, v3

    add-int/2addr v3, v0

    invoke-virtual {v2, v3}, Ljava/nio/LongBuffer;->get(I)J

    move-result-wide v2

    invoke-static {v2, v3}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->toBigInteger(J)Ljava/math/BigInteger;

    move-result-object v2

    aput-object v2, p3, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get([J[Ljava/math/BigInteger;II)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p4, :cond_0

    add-int v1, p3, v0

    .line 7
    iget-object v2, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v3

    long-to-int v3, v3

    add-int/2addr v3, v0

    invoke-virtual {v2, v3}, Ljava/nio/LongBuffer;->get(I)J

    move-result-wide v2

    invoke-static {v2, v3}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->toBigInteger(J)Ljava/math/BigInteger;

    move-result-object v2

    aput-object v2, p2, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put(JJJLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 1

    .line 5
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJJ)J

    move-result-wide p1

    long-to-int p1, p1

    invoke-static {p7}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->fromBigInteger(Ljava/math/BigInteger;)J

    move-result-wide p2

    invoke-virtual {v0, p1, p2, p3}, Ljava/nio/LongBuffer;->put(IJ)Ljava/nio/LongBuffer;

    return-object p0
.end method

.method public put(JJLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 1

    .line 3
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide p1

    long-to-int p1, p1

    invoke-static {p5}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->fromBigInteger(Ljava/math/BigInteger;)J

    move-result-wide p2

    invoke-virtual {v0, p1, p2, p3}, Ljava/nio/LongBuffer;->put(IJ)Ljava/nio/LongBuffer;

    return-object p0
.end method

.method public put(JJ[Ljava/math/BigInteger;II)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p7, :cond_0

    .line 4
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide v2

    long-to-int v2, v2

    add-int/2addr v2, v0

    add-int v3, p6, v0

    aget-object v3, p5, v3

    invoke-static {v3}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->fromBigInteger(Ljava/math/BigInteger;)J

    move-result-wide v3

    invoke-virtual {v1, v2, v3, v4}, Ljava/nio/LongBuffer;->put(IJ)Ljava/nio/LongBuffer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put(JLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide p1

    long-to-int p1, p1

    invoke-static {p3}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->fromBigInteger(Ljava/math/BigInteger;)J

    move-result-wide p2

    invoke-virtual {v0, p1, p2, p3}, Ljava/nio/LongBuffer;->put(IJ)Ljava/nio/LongBuffer;

    return-object p0
.end method

.method public put(J[Ljava/math/BigInteger;II)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p5, :cond_0

    .line 2
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide v2

    long-to-int v2, v2

    add-int/2addr v2, v0

    add-int v3, p4, v0

    aget-object v3, p3, v3

    invoke-static {v3}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->fromBigInteger(Ljava/math/BigInteger;)J

    move-result-wide v3

    invoke-virtual {v1, v2, v3, v4}, Ljava/nio/LongBuffer;->put(IJ)Ljava/nio/LongBuffer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put([JLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 3

    .line 6
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v1

    long-to-int p1, v1

    invoke-static {p2}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->fromBigInteger(Ljava/math/BigInteger;)J

    move-result-wide v1

    invoke-virtual {v0, p1, v1, v2}, Ljava/nio/LongBuffer;->put(IJ)Ljava/nio/LongBuffer;

    return-object p0
.end method

.method public put([J[Ljava/math/BigInteger;II)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p4, :cond_0

    .line 7
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v2

    long-to-int v2, v2

    add-int/2addr v2, v0

    add-int v3, p3, v0

    aget-object v3, p2, v3

    invoke-static {v3}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->fromBigInteger(Ljava/math/BigInteger;)J

    move-result-wide v3

    invoke-virtual {v1, v2, v3, v4}, Ljava/nio/LongBuffer;->put(IJ)Ljava/nio/LongBuffer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public bridge synthetic reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;

    move-result-object p0

    return-object p0
.end method

.method public reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/ULongIndexer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;

    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;-><init>(Ljava/nio/LongBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public release()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lorg/bytedeco/javacpp/indexer/ULongBufferIndexer;->buffer:Ljava/nio/LongBuffer;

    .line 3
    .line 4
    return-void
.end method
