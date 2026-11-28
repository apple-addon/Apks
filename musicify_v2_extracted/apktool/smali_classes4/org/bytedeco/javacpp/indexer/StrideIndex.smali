.class public Lorg/bytedeco/javacpp/indexer/StrideIndex;
.super Lorg/bytedeco/javacpp/indexer/Index;
.source "MusicApp"


# instance fields
.field protected final strides:[J


# direct methods
.method public varargs constructor <init>([J)V
    .locals 1

    .line 1
    invoke-static {p1}, Lorg/bytedeco/javacpp/indexer/StrideIndex;->defaultStrides([J)[J

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lorg/bytedeco/javacpp/indexer/StrideIndex;-><init>([J[J)V

    return-void
.end method

.method public constructor <init>([J[J)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/indexer/Index;-><init>([J)V

    .line 3
    iput-object p2, p0, Lorg/bytedeco/javacpp/indexer/StrideIndex;->strides:[J

    return-void
.end method

.method public static varargs defaultStrides([J)[J
    .locals 7

    .line 1
    array-length v0, p0

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    array-length v1, p0

    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 6
    .line 7
    const-wide/16 v2, 0x1

    .line 8
    .line 9
    aput-wide v2, v0, v1

    .line 10
    .line 11
    array-length v1, p0

    .line 12
    add-int/lit8 v1, v1, -0x2

    .line 13
    .line 14
    :goto_0
    if-ltz v1, :cond_0

    .line 15
    .line 16
    add-int/lit8 v2, v1, 0x1

    .line 17
    .line 18
    aget-wide v3, v0, v2

    .line 19
    .line 20
    aget-wide v5, p0, v2

    .line 21
    .line 22
    mul-long/2addr v3, v5

    .line 23
    aput-wide v3, v0, v1

    .line 24
    .line 25
    add-int/lit8 v1, v1, -0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-object v0
.end method


# virtual methods
.method public index(J)J
    .locals 2

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/StrideIndex;->strides:[J

    const/4 v0, 0x0

    aget-wide v0, p0, v0

    mul-long/2addr p1, v0

    return-wide p1
.end method

.method public index(JJ)J
    .locals 2

    .line 2
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/StrideIndex;->strides:[J

    const/4 v0, 0x0

    aget-wide v0, p0, v0

    mul-long/2addr p1, v0

    const/4 v0, 0x1

    aget-wide v0, p0, v0

    mul-long/2addr p3, v0

    add-long/2addr p3, p1

    return-wide p3
.end method

.method public index(JJJ)J
    .locals 2

    .line 3
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/StrideIndex;->strides:[J

    const/4 v0, 0x0

    aget-wide v0, p0, v0

    mul-long/2addr p1, v0

    const/4 v0, 0x1

    aget-wide v0, p0, v0

    mul-long/2addr p3, v0

    add-long/2addr p3, p1

    const/4 p1, 0x2

    aget-wide p0, p0, p1

    mul-long/2addr p5, p0

    add-long/2addr p5, p3

    return-wide p5
.end method

.method public varargs index([J)J
    .locals 8

    const-wide/16 v0, 0x0

    const/4 v2, 0x0

    .line 4
    :goto_0
    array-length v3, p1

    if-ge v2, v3, :cond_0

    iget-object v3, p0, Lorg/bytedeco/javacpp/indexer/StrideIndex;->strides:[J

    array-length v4, v3

    if-ge v2, v4, :cond_0

    .line 5
    aget-wide v4, p1, v2

    aget-wide v6, v3, v2

    mul-long/2addr v4, v6

    add-long/2addr v0, v4

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-wide v0
.end method

.method public strides()[J
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/StrideIndex;->strides:[J

    .line 2
    .line 3
    return-object p0
.end method
