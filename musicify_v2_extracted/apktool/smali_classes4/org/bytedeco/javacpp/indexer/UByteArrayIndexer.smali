.class public Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;
.super Lorg/bytedeco/javacpp/indexer/UByteIndexer;
.source "MusicApp"


# instance fields
.field protected array:[B


# direct methods
.method public constructor <init>([B)V
    .locals 2

    .line 1
    array-length v0, p1

    int-to-long v0, v0

    invoke-static {v0, v1}, Lorg/bytedeco/javacpp/indexer/Index;->create(J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;-><init>([BLorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method

.method public constructor <init>([BLorg/bytedeco/javacpp/indexer/Index;)V
    .locals 0

    .line 4
    invoke-direct {p0, p2}, Lorg/bytedeco/javacpp/indexer/UByteIndexer;-><init>(Lorg/bytedeco/javacpp/indexer/Index;)V

    .line 5
    iput-object p1, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    return-void
.end method

.method public varargs constructor <init>([B[J)V
    .locals 0

    .line 2
    invoke-static {p2}, Lorg/bytedeco/javacpp/indexer/Index;->create([J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;-><init>([BLorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method

.method public constructor <init>([B[J[J)V
    .locals 0

    .line 3
    invoke-static {p2, p3}, Lorg/bytedeco/javacpp/indexer/Index;->create([J[J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;-><init>([BLorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic array()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array()[B

    move-result-object p0

    return-object p0
.end method

.method public array()[B
    .locals 0

    .line 2
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    return-object p0
.end method

.method public get(J)I
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide p0

    long-to-int p0, p0

    aget-byte p0, v0, p0

    and-int/lit16 p0, p0, 0xff

    return p0
.end method

.method public get(JJ)I
    .locals 1

    .line 3
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide p0

    long-to-int p0, p0

    aget-byte p0, v0, p0

    and-int/lit16 p0, p0, 0xff

    return p0
.end method

.method public get(JJJ)I
    .locals 1

    .line 5
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJJ)J

    move-result-wide p0

    long-to-int p0, p0

    aget-byte p0, v0, p0

    and-int/lit16 p0, p0, 0xff

    return p0
.end method

.method public varargs get([J)I
    .locals 1

    .line 6
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide p0

    long-to-int p0, p0

    aget-byte p0, v0, p0

    and-int/lit16 p0, p0, 0xff

    return p0
.end method

.method public get(JJ[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p7, :cond_0

    add-int v1, p6, v0

    .line 4
    iget-object v2, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide v3

    long-to-int v3, v3

    add-int/2addr v3, v0

    aget-byte v2, v2, v3

    and-int/lit16 v2, v2, 0xff

    aput v2, p5, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get(J[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p5, :cond_0

    add-int v1, p4, v0

    .line 2
    iget-object v2, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide v3

    long-to-int v3, v3

    add-int/2addr v3, v0

    aget-byte v2, v2, v3

    and-int/lit16 v2, v2, 0xff

    aput v2, p3, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get([J[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p4, :cond_0

    add-int v1, p3, v0

    .line 7
    iget-object v2, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v3

    long-to-int v3, v3

    add-int/2addr v3, v0

    aget-byte v2, v2, v3

    and-int/lit16 v2, v2, 0xff

    aput v2, p2, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put(JI)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide p1

    long-to-int p1, p1

    int-to-byte p2, p3

    aput-byte p2, v0, p1

    return-object p0
.end method

.method public put(JJI)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 1

    .line 3
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide p1

    long-to-int p1, p1

    int-to-byte p2, p5

    aput-byte p2, v0, p1

    return-object p0
.end method

.method public put(JJJI)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 1

    .line 5
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJJ)J

    move-result-wide p1

    long-to-int p1, p1

    int-to-byte p2, p7

    aput-byte p2, v0, p1

    return-object p0
.end method

.method public put(JJ[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 4

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p7, :cond_0

    .line 4
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide v2

    long-to-int v2, v2

    add-int/2addr v2, v0

    add-int v3, p6, v0

    aget v3, p5, v3

    int-to-byte v3, v3

    aput-byte v3, v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put(J[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 4

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p5, :cond_0

    .line 2
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide v2

    long-to-int v2, v2

    add-int/2addr v2, v0

    add-int v3, p4, v0

    aget v3, p3, v3

    int-to-byte v3, v3

    aput-byte v3, v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put([JI)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 3

    .line 6
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v1

    long-to-int p1, v1

    int-to-byte p2, p2

    aput-byte p2, v0, p1

    return-object p0
.end method

.method public put([J[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 4

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p4, :cond_0

    .line 7
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v2

    long-to-int v2, v2

    add-int/2addr v2, v0

    add-int v3, p3, v0

    aget v3, p2, v3

    int-to-byte v3, v3

    aput-byte v3, v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public bridge synthetic putDouble([JD)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/UByteIndexer;->putDouble([JD)Lorg/bytedeco/javacpp/indexer/UByteIndexer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/UByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;

    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;-><init>([BLorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public release()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;->array:[B

    .line 3
    .line 4
    return-void
.end method
