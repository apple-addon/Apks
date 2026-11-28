.class public Lorg/greenrobot/essentials/hash/Murmur3F;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lorg/greenrobot/essentials/hash/Checksum128;


# static fields
.field private static final C1:J = -0x783c846eeebdac2bL

.field private static final C2:J = 0x4cf5ad432745937fL

.field private static primitiveArrayUtils:Lorg/greenrobot/essentials/PrimitiveArrayUtils;


# instance fields
.field private finished:Z

.field private finishedH1:J

.field private finishedH2:J

.field private h1:J

.field private h2:J

.field private length:I

.field private partialK1:J

.field private partialK2:J

.field private partialPos:I

.field private final seed:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/essentials/PrimitiveArrayUtils;->getInstance()Lorg/greenrobot/essentials/PrimitiveArrayUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lorg/greenrobot/essentials/hash/Murmur3F;->primitiveArrayUtils:Lorg/greenrobot/essentials/PrimitiveArrayUtils;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    .line 2
    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->seed:J

    return-void
.end method

.method public constructor <init>(I)V
    .locals 4

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    int-to-long v0, p1

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    .line 4
    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->seed:J

    .line 5
    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->h2:J

    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->h1:J

    return-void
.end method

.method private applyKs(JJ)V
    .locals 9

    .line 1
    const-wide v0, -0x783c846eeebdac2bL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    mul-long p1, p1, v0

    .line 7
    .line 8
    const/16 v2, 0x1f

    .line 9
    .line 10
    invoke-static {p1, p2, v2}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    const-wide v3, 0x4cf5ad432745937fL    # 5.573325460219186E62

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    mul-long p1, p1, v3

    .line 20
    .line 21
    iget-wide v5, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->h1:J

    .line 22
    .line 23
    xor-long/2addr p1, v5

    .line 24
    iput-wide p1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->h1:J

    .line 25
    .line 26
    const/16 v5, 0x1b

    .line 27
    .line 28
    invoke-static {p1, p2, v5}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 29
    .line 30
    .line 31
    move-result-wide p1

    .line 32
    iget-wide v5, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->h2:J

    .line 33
    .line 34
    add-long/2addr p1, v5

    .line 35
    const-wide/16 v5, 0x5

    .line 36
    .line 37
    mul-long p1, p1, v5

    .line 38
    .line 39
    const-wide/32 v7, 0x52dce729

    .line 40
    .line 41
    .line 42
    add-long/2addr p1, v7

    .line 43
    iput-wide p1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->h1:J

    .line 44
    .line 45
    mul-long p3, p3, v3

    .line 46
    .line 47
    const/16 p1, 0x21

    .line 48
    .line 49
    invoke-static {p3, p4, p1}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 50
    .line 51
    .line 52
    move-result-wide p1

    .line 53
    mul-long p1, p1, v0

    .line 54
    .line 55
    iget-wide p3, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->h2:J

    .line 56
    .line 57
    xor-long/2addr p1, p3

    .line 58
    iput-wide p1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->h2:J

    .line 59
    .line 60
    invoke-static {p1, p2, v2}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 61
    .line 62
    .line 63
    move-result-wide p1

    .line 64
    iget-wide p3, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->h1:J

    .line 65
    .line 66
    add-long/2addr p1, p3

    .line 67
    mul-long p1, p1, v5

    .line 68
    .line 69
    const-wide/32 p3, 0x38495ab5

    .line 70
    .line 71
    .line 72
    add-long/2addr p1, p3

    .line 73
    iput-wide p1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->h2:J

    .line 74
    .line 75
    return-void
.end method

.method private checkFinished()V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finished:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finished:Z

    .line 7
    .line 8
    iget-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->h1:J

    .line 9
    .line 10
    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH1:J

    .line 11
    .line 12
    iget-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->h2:J

    .line 13
    .line 14
    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH2:J

    .line 15
    .line 16
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialPos:I

    .line 17
    .line 18
    if-lez v0, :cond_1

    .line 19
    .line 20
    const/16 v1, 0x8

    .line 21
    .line 22
    const-wide v2, -0x783c846eeebdac2bL

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    const-wide v4, 0x4cf5ad432745937fL    # 5.573325460219186E62

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    if-le v0, v1, :cond_0

    .line 33
    .line 34
    iget-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    .line 35
    .line 36
    mul-long v0, v0, v4

    .line 37
    .line 38
    const/16 v6, 0x21

    .line 39
    .line 40
    invoke-static {v0, v1, v6}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 41
    .line 42
    .line 43
    move-result-wide v0

    .line 44
    mul-long v0, v0, v2

    .line 45
    .line 46
    iget-wide v6, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH2:J

    .line 47
    .line 48
    xor-long/2addr v0, v6

    .line 49
    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH2:J

    .line 50
    .line 51
    :cond_0
    iget-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    .line 52
    .line 53
    mul-long v0, v0, v2

    .line 54
    .line 55
    const/16 v2, 0x1f

    .line 56
    .line 57
    invoke-static {v0, v1, v2}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    mul-long v0, v0, v4

    .line 62
    .line 63
    iget-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH1:J

    .line 64
    .line 65
    xor-long/2addr v0, v2

    .line 66
    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH1:J

    .line 67
    .line 68
    :cond_1
    iget-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH1:J

    .line 69
    .line 70
    iget v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->length:I

    .line 71
    .line 72
    int-to-long v3, v2

    .line 73
    xor-long/2addr v0, v3

    .line 74
    iget-wide v3, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH2:J

    .line 75
    .line 76
    int-to-long v5, v2

    .line 77
    xor-long v2, v3, v5

    .line 78
    .line 79
    add-long/2addr v0, v2

    .line 80
    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH1:J

    .line 81
    .line 82
    add-long/2addr v2, v0

    .line 83
    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH2:J

    .line 84
    .line 85
    invoke-direct {p0, v0, v1}, Lorg/greenrobot/essentials/hash/Murmur3F;->fmix64(J)J

    .line 86
    .line 87
    .line 88
    move-result-wide v0

    .line 89
    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH1:J

    .line 90
    .line 91
    iget-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH2:J

    .line 92
    .line 93
    invoke-direct {p0, v0, v1}, Lorg/greenrobot/essentials/hash/Murmur3F;->fmix64(J)J

    .line 94
    .line 95
    .line 96
    move-result-wide v0

    .line 97
    iget-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH1:J

    .line 98
    .line 99
    add-long/2addr v2, v0

    .line 100
    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH1:J

    .line 101
    .line 102
    add-long/2addr v0, v2

    .line 103
    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH2:J

    .line 104
    .line 105
    :cond_2
    return-void
.end method

.method private fmix64(J)J
    .locals 3

    const/16 v0, 0x21

    ushr-long v1, p1, v0

    xor-long/2addr p1, v1

    const-wide v1, -0xae502812aa7333L

    mul-long p1, p1, v1

    ushr-long v1, p1, v0

    xor-long/2addr p1, v1

    const-wide v1, -0x3b314601e57a13adL    # -2.902039044684214E23

    mul-long p1, p1, v1

    ushr-long v0, p1, v0

    xor-long/2addr p1, v0

    return-wide p1
.end method

.method private getPaddedHexString(J)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/16 v0, 0x10

    .line 10
    .line 11
    if-ge p2, v0, :cond_0

    .line 12
    .line 13
    new-instance p2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const/16 v0, 0x30

    .line 19
    .line 20
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-object p1
.end method


# virtual methods
.method public getValue()J
    .locals 2

    .line 1
    invoke-direct {p0}, Lorg/greenrobot/essentials/hash/Murmur3F;->checkFinished()V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH1:J

    .line 5
    .line 6
    return-wide v0
.end method

.method public getValueBigInteger()Ljava/math/BigInteger;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lorg/greenrobot/essentials/hash/Murmur3F;->getValueBytesBigEndian()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/math/BigInteger;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v1, v2, v0}, Ljava/math/BigInteger;-><init>(I[B)V

    .line 9
    .line 10
    .line 11
    return-object v1
.end method

.method public getValueBytesBigEndian()[B
    .locals 9

    .line 1
    invoke-direct {p0}, Lorg/greenrobot/essentials/hash/Murmur3F;->checkFinished()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x10

    .line 5
    .line 6
    new-array v0, v0, [B

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    const-wide/16 v3, 0xff

    .line 11
    .line 12
    const/16 v5, 0x8

    .line 13
    .line 14
    if-ge v2, v5, :cond_0

    .line 15
    .line 16
    iget-wide v5, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH2:J

    .line 17
    .line 18
    mul-int/lit8 v7, v2, 0x8

    .line 19
    .line 20
    rsub-int/lit8 v7, v7, 0x38

    .line 21
    .line 22
    ushr-long/2addr v5, v7

    .line 23
    and-long/2addr v3, v5

    .line 24
    long-to-int v4, v3

    .line 25
    int-to-byte v3, v4

    .line 26
    aput-byte v3, v0, v2

    .line 27
    .line 28
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    :goto_1
    if-ge v1, v5, :cond_1

    .line 32
    .line 33
    add-int/lit8 v2, v1, 0x8

    .line 34
    .line 35
    iget-wide v6, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH1:J

    .line 36
    .line 37
    mul-int/lit8 v8, v1, 0x8

    .line 38
    .line 39
    rsub-int/lit8 v8, v8, 0x38

    .line 40
    .line 41
    ushr-long/2addr v6, v8

    .line 42
    and-long/2addr v6, v3

    .line 43
    long-to-int v7, v6

    .line 44
    int-to-byte v6, v7

    .line 45
    aput-byte v6, v0, v2

    .line 46
    .line 47
    add-int/lit8 v1, v1, 0x1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    return-object v0
.end method

.method public getValueBytesLittleEndian()[B
    .locals 9

    .line 1
    invoke-direct {p0}, Lorg/greenrobot/essentials/hash/Murmur3F;->checkFinished()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x10

    .line 5
    .line 6
    new-array v0, v0, [B

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    const-wide/16 v3, 0xff

    .line 11
    .line 12
    const/16 v5, 0x8

    .line 13
    .line 14
    if-ge v2, v5, :cond_0

    .line 15
    .line 16
    iget-wide v5, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH1:J

    .line 17
    .line 18
    mul-int/lit8 v7, v2, 0x8

    .line 19
    .line 20
    ushr-long/2addr v5, v7

    .line 21
    and-long/2addr v3, v5

    .line 22
    long-to-int v4, v3

    .line 23
    int-to-byte v3, v4

    .line 24
    aput-byte v3, v0, v2

    .line 25
    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    :goto_1
    if-ge v1, v5, :cond_1

    .line 30
    .line 31
    add-int/lit8 v2, v1, 0x8

    .line 32
    .line 33
    iget-wide v6, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH2:J

    .line 34
    .line 35
    mul-int/lit8 v8, v1, 0x8

    .line 36
    .line 37
    ushr-long/2addr v6, v8

    .line 38
    and-long/2addr v6, v3

    .line 39
    long-to-int v7, v6

    .line 40
    int-to-byte v6, v7

    .line 41
    aput-byte v6, v0, v2

    .line 42
    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    return-object v0
.end method

.method public getValueHexString()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-direct {p0}, Lorg/greenrobot/essentials/hash/Murmur3F;->checkFinished()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    iget-wide v1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH2:J

    .line 10
    .line 11
    invoke-direct {p0, v1, v2}, Lorg/greenrobot/essentials/hash/Murmur3F;->getPaddedHexString(J)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-wide v1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH1:J

    .line 19
    .line 20
    invoke-direct {p0, v1, v2}, Lorg/greenrobot/essentials/hash/Murmur3F;->getPaddedHexString(J)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method

.method public getValueHigh()J
    .locals 2

    .line 1
    invoke-direct {p0}, Lorg/greenrobot/essentials/hash/Murmur3F;->checkFinished()V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH2:J

    .line 5
    .line 6
    return-wide v0
.end method

.method public reset()V
    .locals 2

    .line 1
    iget-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->seed:J

    .line 2
    .line 3
    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->h2:J

    .line 4
    .line 5
    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->h1:J

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->length:I

    .line 9
    .line 10
    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialPos:I

    .line 11
    .line 12
    iput-boolean v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finished:Z

    .line 13
    .line 14
    const-wide/16 v0, 0x0

    .line 15
    .line 16
    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    .line 17
    .line 18
    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    .line 19
    .line 20
    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH2:J

    .line 21
    .line 22
    iput-wide v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finishedH1:J

    .line 23
    .line 24
    return-void
.end method

.method public update(I)V
    .locals 12

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finished:Z

    .line 2
    iget v1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialPos:I

    const/16 v2, 0x18

    const/16 v3, 0x20

    const/16 v4, 0x28

    const/16 v5, 0x30

    const/16 v6, 0x38

    const/16 v7, 0x10

    const-wide/16 v8, 0xff

    packed-switch v1, :pswitch_data_0

    goto/16 :goto_0

    .line 3
    :pswitch_0
    iget-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    int-to-long v4, p1

    and-long/2addr v4, v8

    shl-long/2addr v4, v6

    or-long/2addr v2, v4

    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    goto/16 :goto_0

    .line 4
    :pswitch_1
    iget-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    int-to-long v10, p1

    and-long/2addr v8, v10

    shl-long v4, v8, v5

    or-long/2addr v2, v4

    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    goto/16 :goto_0

    .line 5
    :pswitch_2
    iget-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    int-to-long v5, p1

    and-long/2addr v5, v8

    shl-long v4, v5, v4

    or-long/2addr v2, v4

    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    goto/16 :goto_0

    .line 6
    :pswitch_3
    iget-wide v4, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    int-to-long v10, p1

    and-long/2addr v8, v10

    shl-long v2, v8, v3

    or-long/2addr v2, v4

    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    goto/16 :goto_0

    .line 7
    :pswitch_4
    iget-wide v3, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    int-to-long v5, p1

    and-long/2addr v5, v8

    shl-long/2addr v5, v2

    or-long v2, v3, v5

    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    goto :goto_0

    .line 8
    :pswitch_5
    iget-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    and-int/lit16 p1, p1, 0xff

    shl-int/2addr p1, v7

    int-to-long v4, p1

    or-long/2addr v2, v4

    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    goto :goto_0

    .line 9
    :pswitch_6
    iget-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    and-int/lit16 p1, p1, 0xff

    shl-int/lit8 p1, p1, 0x8

    int-to-long v4, p1

    or-long/2addr v2, v4

    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    goto :goto_0

    :pswitch_7
    and-int/lit16 p1, p1, 0xff

    int-to-long v2, p1

    .line 10
    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    goto :goto_0

    .line 11
    :pswitch_8
    iget-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    int-to-long v4, p1

    and-long/2addr v4, v8

    shl-long/2addr v4, v6

    or-long/2addr v2, v4

    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    goto :goto_0

    .line 12
    :pswitch_9
    iget-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    int-to-long v10, p1

    and-long/2addr v8, v10

    shl-long v4, v8, v5

    or-long/2addr v2, v4

    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    goto :goto_0

    .line 13
    :pswitch_a
    iget-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    int-to-long v5, p1

    and-long/2addr v5, v8

    shl-long v4, v5, v4

    or-long/2addr v2, v4

    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    goto :goto_0

    .line 14
    :pswitch_b
    iget-wide v4, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    int-to-long v10, p1

    and-long/2addr v8, v10

    shl-long v2, v8, v3

    or-long/2addr v2, v4

    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    goto :goto_0

    .line 15
    :pswitch_c
    iget-wide v3, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    int-to-long v5, p1

    and-long/2addr v5, v8

    shl-long/2addr v5, v2

    or-long v2, v3, v5

    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    goto :goto_0

    .line 16
    :pswitch_d
    iget-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    and-int/lit16 p1, p1, 0xff

    shl-int/2addr p1, v7

    int-to-long v4, p1

    or-long/2addr v2, v4

    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    goto :goto_0

    .line 17
    :pswitch_e
    iget-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    and-int/lit16 p1, p1, 0xff

    shl-int/lit8 p1, p1, 0x8

    int-to-long v4, p1

    or-long/2addr v2, v4

    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    goto :goto_0

    :pswitch_f
    and-int/lit16 p1, p1, 0xff

    int-to-long v2, p1

    .line 18
    iput-wide v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    :goto_0
    add-int/lit8 v1, v1, 0x1

    .line 19
    iput v1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialPos:I

    if-ne v1, v7, :cond_0

    .line 20
    iget-wide v1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    iget-wide v3, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    invoke-direct {p0, v1, v2, v3, v4}, Lorg/greenrobot/essentials/hash/Murmur3F;->applyKs(JJ)V

    .line 21
    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialPos:I

    .line 22
    :cond_0
    iget p1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->length:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->length:I

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public update([B)V
    .locals 2

    .line 23
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lorg/greenrobot/essentials/hash/Murmur3F;->update([BII)V

    return-void
.end method

.method public update([BII)V
    .locals 7

    const/4 v0, 0x0

    .line 24
    iput-boolean v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finished:Z

    .line 25
    :goto_0
    iget v1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialPos:I

    if-eqz v1, :cond_0

    if-lez p3, :cond_0

    .line 26
    aget-byte v1, p1, p2

    invoke-virtual {p0, v1}, Lorg/greenrobot/essentials/hash/Murmur3F;->update(I)V

    add-int/lit8 p2, p2, 0x1

    add-int/lit8 p3, p3, -0x1

    goto :goto_0

    :cond_0
    and-int/lit8 v1, p3, 0xf

    add-int/2addr p3, p2

    sub-int/2addr p3, v1

    move v2, p2

    :goto_1
    if-ge v2, p3, :cond_1

    .line 27
    sget-object v3, Lorg/greenrobot/essentials/hash/Murmur3F;->primitiveArrayUtils:Lorg/greenrobot/essentials/PrimitiveArrayUtils;

    invoke-virtual {v3, p1, v2}, Lorg/greenrobot/essentials/PrimitiveArrayUtils;->getLongLE([BI)J

    move-result-wide v3

    .line 28
    sget-object v5, Lorg/greenrobot/essentials/hash/Murmur3F;->primitiveArrayUtils:Lorg/greenrobot/essentials/PrimitiveArrayUtils;

    add-int/lit8 v6, v2, 0x8

    invoke-virtual {v5, p1, v6}, Lorg/greenrobot/essentials/PrimitiveArrayUtils;->getLongLE([BI)J

    move-result-wide v5

    .line 29
    invoke-direct {p0, v3, v4, v5, v6}, Lorg/greenrobot/essentials/hash/Murmur3F;->applyKs(JJ)V

    add-int/lit8 v2, v2, 0x10

    goto :goto_1

    .line 30
    :cond_1
    iget v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->length:I

    sub-int p2, p3, p2

    add-int/2addr v2, p2

    iput v2, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->length:I

    :goto_2
    if-ge v0, v1, :cond_2

    add-int p2, p3, v0

    .line 31
    aget-byte p2, p1, p2

    invoke-virtual {p0, p2}, Lorg/greenrobot/essentials/hash/Murmur3F;->update(I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_2
    return-void
.end method

.method public updateLongBE(J)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->reverseBytes(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lorg/greenrobot/essentials/hash/Murmur3F;->updateLongLE(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public updateLongLE(J)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->finished:Z

    .line 3
    .line 4
    iget v1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialPos:I

    .line 5
    .line 6
    const/16 v2, 0x8

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    iput-wide p1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    new-instance p2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v0, "Cannot mix long with other alignments than 8: "

    .line 23
    .line 24
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialPos:I

    .line 28
    .line 29
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p1

    .line 40
    :cond_1
    iput-wide p1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    .line 41
    .line 42
    :goto_0
    add-int/2addr v1, v2

    .line 43
    iput v1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialPos:I

    .line 44
    .line 45
    const/16 p1, 0x10

    .line 46
    .line 47
    if-ne v1, p1, :cond_2

    .line 48
    .line 49
    iget-wide p1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK1:J

    .line 50
    .line 51
    iget-wide v3, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialK2:J

    .line 52
    .line 53
    invoke-direct {p0, p1, p2, v3, v4}, Lorg/greenrobot/essentials/hash/Murmur3F;->applyKs(JJ)V

    .line 54
    .line 55
    .line 56
    iput v0, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->partialPos:I

    .line 57
    .line 58
    :cond_2
    iget p1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->length:I

    .line 59
    .line 60
    add-int/2addr p1, v2

    .line 61
    iput p1, p0, Lorg/greenrobot/essentials/hash/Murmur3F;->length:I

    .line 62
    .line 63
    return-void
.end method
