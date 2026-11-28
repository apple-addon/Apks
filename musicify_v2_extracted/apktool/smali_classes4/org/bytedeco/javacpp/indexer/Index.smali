.class public abstract Lorg/bytedeco/javacpp/indexer/Index;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field protected final sizes:[J


# direct methods
.method public varargs constructor <init>([J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lorg/bytedeco/javacpp/indexer/Index;->sizes:[J

    .line 5
    .line 6
    return-void
.end method

.method public static create(J)Lorg/bytedeco/javacpp/indexer/Index;
    .locals 1

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/indexer/OneIndex;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/OneIndex;-><init>(J)V

    return-object v0
.end method

.method public static varargs create([J)Lorg/bytedeco/javacpp/indexer/Index;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/indexer/StrideIndex;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/StrideIndex;-><init>([J)V

    return-object v0
.end method

.method public static create([J[J)Lorg/bytedeco/javacpp/indexer/Index;
    .locals 1

    .line 3
    new-instance v0, Lorg/bytedeco/javacpp/indexer/StrideIndex;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/StrideIndex;-><init>([J[J)V

    return-object v0
.end method

.method public static create([J[J[J[J[J)Lorg/bytedeco/javacpp/indexer/Index;
    .locals 6

    .line 4
    new-instance v0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;-><init>([J[J[J[J[J)V

    return-object v0
.end method

.method public static create([J[J[J[J[J[J)Lorg/bytedeco/javacpp/indexer/Index;
    .locals 7

    .line 5
    new-instance v0, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v0 .. v6}, Lorg/bytedeco/javacpp/indexer/HyperslabIndex;-><init>([J[J[J[J[J[J)V

    return-object v0
.end method


# virtual methods
.method public index(J)J
    .locals 2

    const/4 v0, 0x1

    .line 1
    new-array v0, v0, [J

    const/4 v1, 0x0

    aput-wide p1, v0, v1

    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/indexer/Index;->index([J)J

    move-result-wide p0

    return-wide p0
.end method

.method public index(JJ)J
    .locals 2

    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [J

    const/4 v1, 0x0

    aput-wide p1, v0, v1

    const/4 p1, 0x1

    aput-wide p3, v0, p1

    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/indexer/Index;->index([J)J

    move-result-wide p0

    return-wide p0
.end method

.method public index(JJJ)J
    .locals 2

    const/4 v0, 0x3

    .line 3
    new-array v0, v0, [J

    const/4 v1, 0x0

    aput-wide p1, v0, v1

    const/4 p1, 0x1

    aput-wide p3, v0, p1

    const/4 p1, 0x2

    aput-wide p5, v0, p1

    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/indexer/Index;->index([J)J

    move-result-wide p0

    return-wide p0
.end method

.method public varargs abstract index([J)J
.end method

.method public rank()I
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Index;->sizes:[J

    .line 2
    .line 3
    array-length p0, p0

    .line 4
    return p0
.end method

.method public size(I)J
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Index;->sizes:[J

    .line 2
    .line 3
    aget-wide p0, p0, p1

    .line 4
    .line 5
    return-wide p0
.end method

.method public sizes()[J
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Index;->sizes:[J

    .line 2
    .line 3
    return-object p0
.end method
