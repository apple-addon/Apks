.class public Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;
.super Lorg/bytedeco/javacpp/indexer/CharIndexer;
.source "MusicApp"


# instance fields
.field protected array:[C


# direct methods
.method public constructor <init>([C)V
    .locals 2

    .line 1
    array-length v0, p1

    int-to-long v0, v0

    invoke-static {v0, v1}, Lorg/bytedeco/javacpp/indexer/Index;->create(J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;-><init>([CLorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method

.method public constructor <init>([CLorg/bytedeco/javacpp/indexer/Index;)V
    .locals 0

    .line 4
    invoke-direct {p0, p2}, Lorg/bytedeco/javacpp/indexer/CharIndexer;-><init>(Lorg/bytedeco/javacpp/indexer/Index;)V

    .line 5
    iput-object p1, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    return-void
.end method

.method public varargs constructor <init>([C[J)V
    .locals 0

    .line 2
    invoke-static {p2}, Lorg/bytedeco/javacpp/indexer/Index;->create([J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;-><init>([CLorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method

.method public constructor <init>([C[J[J)V
    .locals 0

    .line 3
    invoke-static {p2, p3}, Lorg/bytedeco/javacpp/indexer/Index;->create([J[J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;-><init>([CLorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic array()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array()[C

    move-result-object p0

    return-object p0
.end method

.method public array()[C
    .locals 0

    .line 2
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    return-object p0
.end method

.method public get(J)C
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide p0

    long-to-int p0, p0

    aget-char p0, v0, p0

    return p0
.end method

.method public get(JJ)C
    .locals 1

    .line 3
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide p0

    long-to-int p0, p0

    aget-char p0, v0, p0

    return p0
.end method

.method public get(JJJ)C
    .locals 1

    .line 5
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJJ)J

    move-result-wide p0

    long-to-int p0, p0

    aget-char p0, v0, p0

    return p0
.end method

.method public varargs get([J)C
    .locals 1

    .line 6
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide p0

    long-to-int p0, p0

    aget-char p0, v0, p0

    return p0
.end method

.method public get(JJ[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p7, :cond_0

    add-int v1, p6, v0

    .line 4
    iget-object v2, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide v3

    long-to-int v3, v3

    add-int/2addr v3, v0

    aget-char v2, v2, v3

    aput-char v2, p5, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get(J[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p5, :cond_0

    add-int v1, p4, v0

    .line 2
    iget-object v2, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide v3

    long-to-int v3, v3

    add-int/2addr v3, v0

    aget-char v2, v2, v3

    aput-char v2, p3, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get([J[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p4, :cond_0

    add-int v1, p3, v0

    .line 7
    iget-object v2, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v3

    long-to-int v3, v3

    add-int/2addr v3, v0

    aget-char v2, v2, v3

    aput-char v2, p2, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put(JC)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide p1

    long-to-int p1, p1

    aput-char p3, v0, p1

    return-object p0
.end method

.method public put(JJC)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 1

    .line 3
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide p1

    long-to-int p1, p1

    aput-char p5, v0, p1

    return-object p0
.end method

.method public put(JJJC)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 1

    .line 5
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJJ)J

    move-result-wide p1

    long-to-int p1, p1

    aput-char p7, v0, p1

    return-object p0
.end method

.method public put(JJ[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 4

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p7, :cond_0

    .line 4
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide v2

    long-to-int v2, v2

    add-int/2addr v2, v0

    add-int v3, p6, v0

    aget-char v3, p5, v3

    aput-char v3, v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put(J[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 4

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p5, :cond_0

    .line 2
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide v2

    long-to-int v2, v2

    add-int/2addr v2, v0

    add-int v3, p4, v0

    aget-char v3, p3, v3

    aput-char v3, v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put([JC)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 3

    .line 6
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v1

    long-to-int p1, v1

    aput-char p2, v0, p1

    return-object p0
.end method

.method public put([J[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 4

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p4, :cond_0

    .line 7
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v2

    long-to-int v2, v2

    add-int/2addr v2, v0

    add-int v3, p3, v0

    aget-char v3, p2, v3

    aput-char v3, v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public bridge synthetic putDouble([JD)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/CharIndexer;->putDouble([JD)Lorg/bytedeco/javacpp/indexer/CharIndexer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;

    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;-><init>([CLorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public bridge synthetic reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/CharIndexer;

    move-result-object p0

    return-object p0
.end method

.method public release()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    .line 3
    .line 4
    return-void
.end method
