.class final Lcom/google/common/hash/BloomFilterStrategies$BitArray;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/hash/BloomFilterStrategies;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "BitArray"
.end annotation


# instance fields
.field bitCount:J

.field final data:[J


# direct methods
.method public constructor <init>(J)V
    .locals 3

    const-wide/16 v0, 0x40

    .line 1
    sget-object v2, Ljava/math/RoundingMode;->CEILING:Ljava/math/RoundingMode;

    invoke-static {p1, p2, v0, v1, v2}, Lcom/google/common/math/LongMath;->divide(JJLjava/math/RoundingMode;)J

    move-result-wide p1

    invoke-static {p1, p2}, Lcom/google/common/primitives/Ints;->checkedCast(J)I

    move-result p1

    new-array p1, p1, [J

    invoke-direct {p0, p1}, Lcom/google/common/hash/BloomFilterStrategies$BitArray;-><init>([J)V

    return-void
.end method

.method public constructor <init>([J)V
    .locals 6

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    array-length v0, p1

    const/4 v1, 0x0

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v2, "data length is zero!"

    invoke-static {v0, v2}, Lcom/google/common/base/Preconditions;->checkArgument(ZLjava/lang/Object;)V

    .line 4
    iput-object p1, p0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->data:[J

    .line 5
    array-length v0, p1

    const-wide/16 v2, 0x0

    :goto_1
    if-ge v1, v0, :cond_1

    aget-wide v4, p1, v1

    .line 6
    invoke-static {v4, v5}, Ljava/lang/Long;->bitCount(J)I

    move-result v4

    int-to-long v4, v4

    add-long/2addr v2, v4

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    .line 7
    :cond_1
    iput-wide v2, p0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->bitCount:J

    return-void
.end method


# virtual methods
.method public bitCount()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->bitCount:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public bitSize()J
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->data:[J

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    int-to-long v0, v0

    .line 5
    const-wide/16 v2, 0x40

    .line 6
    .line 7
    mul-long v0, v0, v2

    .line 8
    .line 9
    return-wide v0
.end method

.method public copy()Lcom/google/common/hash/BloomFilterStrategies$BitArray;
    .locals 2

    .line 1
    new-instance v0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->data:[J

    .line 4
    .line 5
    invoke-virtual {v1}, [J->clone()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, [J

    .line 10
    .line 11
    invoke-direct {v0, v1}, Lcom/google/common/hash/BloomFilterStrategies$BitArray;-><init>([J)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/google/common/hash/BloomFilterStrategies$BitArray;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/google/common/hash/BloomFilterStrategies$BitArray;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->data:[J

    .line 8
    .line 9
    iget-object p1, p1, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->data:[J

    .line 10
    .line 11
    invoke-static {v0, p1}, Ljava/util/Arrays;->equals([J[J)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public get(J)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->data:[J

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    ushr-long v1, p1, v1

    .line 5
    .line 6
    long-to-int v2, v1

    .line 7
    aget-wide v1, v0, v2

    .line 8
    .line 9
    const-wide/16 v3, 0x1

    .line 10
    .line 11
    long-to-int p2, p1

    .line 12
    shl-long p1, v3, p2

    .line 13
    .line 14
    and-long/2addr p1, v1

    .line 15
    const-wide/16 v0, 0x0

    .line 16
    .line 17
    cmp-long v2, p1, v0

    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    :goto_0
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->data:[J

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([J)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public putAll(Lcom/google/common/hash/BloomFilterStrategies$BitArray;)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->data:[J

    .line 3
    .line 4
    array-length v2, v1

    .line 5
    iget-object v3, p1, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->data:[J

    .line 6
    .line 7
    array-length v3, v3

    .line 8
    const/4 v4, 0x0

    .line 9
    if-ne v2, v3, :cond_0

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    :goto_0
    array-length v1, v1

    .line 15
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v3, p1, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->data:[J

    .line 20
    .line 21
    array-length v3, v3

    .line 22
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const/4 v5, 0x2

    .line 27
    new-array v5, v5, [Ljava/lang/Object;

    .line 28
    .line 29
    aput-object v1, v5, v4

    .line 30
    .line 31
    aput-object v3, v5, v0

    .line 32
    .line 33
    const-string v1, "BitArrays must be of equal length (%s != %s)"

    .line 34
    .line 35
    invoke-static {v2, v1, v5}, Lcom/google/common/base/Preconditions;->checkArgument(ZLjava/lang/String;[Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const-wide/16 v1, 0x0

    .line 39
    .line 40
    iput-wide v1, p0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->bitCount:J

    .line 41
    .line 42
    :goto_1
    iget-object v1, p0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->data:[J

    .line 43
    .line 44
    array-length v2, v1

    .line 45
    if-ge v4, v2, :cond_1

    .line 46
    .line 47
    aget-wide v2, v1, v4

    .line 48
    .line 49
    iget-object v5, p1, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->data:[J

    .line 50
    .line 51
    aget-wide v6, v5, v4

    .line 52
    .line 53
    or-long/2addr v2, v6

    .line 54
    aput-wide v2, v1, v4

    .line 55
    .line 56
    iget-wide v5, p0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->bitCount:J

    .line 57
    .line 58
    invoke-static {v2, v3}, Ljava/lang/Long;->bitCount(J)I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    int-to-long v1, v1

    .line 63
    add-long/2addr v5, v1

    .line 64
    iput-wide v5, p0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->bitCount:J

    .line 65
    .line 66
    add-int/2addr v4, v0

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    return-void
.end method

.method public set(J)Z
    .locals 7

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->get(J)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->data:[J

    .line 8
    .line 9
    const/4 v1, 0x6

    .line 10
    ushr-long v1, p1, v1

    .line 11
    .line 12
    long-to-int v2, v1

    .line 13
    aget-wide v3, v0, v2

    .line 14
    .line 15
    long-to-int p2, p1

    .line 16
    const-wide/16 v5, 0x1

    .line 17
    .line 18
    shl-long p1, v5, p2

    .line 19
    .line 20
    or-long/2addr p1, v3

    .line 21
    aput-wide p1, v0, v2

    .line 22
    .line 23
    iget-wide p1, p0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->bitCount:J

    .line 24
    .line 25
    add-long/2addr p1, v5

    .line 26
    iput-wide p1, p0, Lcom/google/common/hash/BloomFilterStrategies$BitArray;->bitCount:J

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    return p1
.end method
