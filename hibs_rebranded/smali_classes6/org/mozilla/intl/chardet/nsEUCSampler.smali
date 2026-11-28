.class public Lorg/mozilla/intl/chardet/nsEUCSampler;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public mFirstByteCnt:[I

.field public mFirstByteFreq:[F

.field public mSecondByteCnt:[I

.field public mSecondByteFreq:[F

.field mState:I

.field mThreshold:I

.field mTotal:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mTotal:I

    .line 6
    .line 7
    const/16 v1, 0xc8

    .line 8
    .line 9
    iput v1, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mThreshold:I

    .line 10
    .line 11
    iput v0, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mState:I

    .line 12
    .line 13
    const/16 v0, 0x5e

    .line 14
    .line 15
    new-array v1, v0, [I

    .line 16
    .line 17
    iput-object v1, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mFirstByteCnt:[I

    .line 18
    .line 19
    new-array v1, v0, [I

    .line 20
    .line 21
    iput-object v1, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mSecondByteCnt:[I

    .line 22
    .line 23
    new-array v1, v0, [F

    .line 24
    .line 25
    iput-object v1, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mFirstByteFreq:[F

    .line 26
    .line 27
    new-array v0, v0, [F

    .line 28
    .line 29
    iput-object v0, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mSecondByteFreq:[F

    .line 30
    .line 31
    invoke-virtual {p0}, Lorg/mozilla/intl/chardet/nsEUCSampler;->Reset()V

    .line 32
    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public CalFreq()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    const/16 v1, 0x5e

    .line 3
    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v1, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mFirstByteFreq:[F

    .line 7
    .line 8
    iget-object v2, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mFirstByteCnt:[I

    .line 9
    .line 10
    aget v2, v2, v0

    .line 11
    .line 12
    int-to-float v2, v2

    .line 13
    iget v3, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mTotal:I

    .line 14
    .line 15
    int-to-float v4, v3

    .line 16
    div-float/2addr v2, v4

    .line 17
    aput v2, v1, v0

    .line 18
    .line 19
    iget-object v1, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mSecondByteFreq:[F

    .line 20
    .line 21
    iget-object v2, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mSecondByteCnt:[I

    .line 22
    .line 23
    aget v2, v2, v0

    .line 24
    .line 25
    int-to-float v2, v2

    .line 26
    int-to-float v3, v3

    .line 27
    div-float/2addr v2, v3

    .line 28
    aput v2, v1, v0

    .line 29
    .line 30
    add-int/lit8 v0, v0, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public EnoughData()Z
    .locals 2

    .line 1
    iget v0, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mTotal:I

    .line 2
    .line 3
    iget v1, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mThreshold:I

    .line 4
    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public GetScore([FF[FF)F
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mFirstByteFreq:[F

    invoke-virtual {p0, p1, v0}, Lorg/mozilla/intl/chardet/nsEUCSampler;->GetScore([F[F)F

    move-result p1

    mul-float p2, p2, p1

    iget-object p1, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mSecondByteFreq:[F

    .line 2
    invoke-virtual {p0, p3, p1}, Lorg/mozilla/intl/chardet/nsEUCSampler;->GetScore([F[F)F

    move-result p1

    mul-float p4, p4, p1

    add-float/2addr p2, p4

    return p2
.end method

.method public GetScore([F[F)F
    .locals 4

    const/4 v0, 0x0

    const/4 v1, 0x0

    :goto_0
    const/16 v2, 0x5e

    if-ge v1, v2, :cond_0

    .line 3
    aget v2, p1, v1

    aget v3, p2, v1

    sub-float/2addr v2, v3

    mul-float v2, v2, v2

    add-float/2addr v0, v2

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    float-to-double p1, v0

    .line 4
    invoke-static {p1, p2}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide p1

    double-to-float p1, p1

    const/high16 p2, 0x42bc0000    # 94.0f

    div-float/2addr p1, p2

    return p1
.end method

.method public GetSomeData()Z
    .locals 2

    .line 1
    iget v0, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mTotal:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-le v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    return v1
.end method

.method public Reset()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mTotal:I

    .line 3
    .line 4
    iput v0, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mState:I

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    const/16 v2, 0x5e

    .line 8
    .line 9
    if-ge v1, v2, :cond_0

    .line 10
    .line 11
    iget-object v2, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mFirstByteCnt:[I

    .line 12
    .line 13
    iget-object v3, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mSecondByteCnt:[I

    .line 14
    .line 15
    aput v0, v3, v1

    .line 16
    .line 17
    aput v0, v2, v1

    .line 18
    .line 19
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method

.method public Sample([BI)Z
    .locals 9

    .line 1
    iget v0, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mState:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne v0, v2, :cond_0

    .line 6
    .line 7
    return v1

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v0, p2, :cond_9

    .line 11
    .line 12
    iget v4, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mState:I

    .line 13
    .line 14
    if-eq v2, v4, :cond_9

    .line 15
    .line 16
    const/4 v5, 0x2

    .line 17
    const/16 v6, 0xa1

    .line 18
    .line 19
    const/16 v7, 0xff

    .line 20
    .line 21
    if-eqz v4, :cond_5

    .line 22
    .line 23
    if-eq v4, v2, :cond_8

    .line 24
    .line 25
    if-eq v4, v5, :cond_1

    .line 26
    .line 27
    iput v2, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mState:I

    .line 28
    .line 29
    goto :goto_3

    .line 30
    :cond_1
    aget-byte v4, p1, v3

    .line 31
    .line 32
    and-int/lit16 v5, v4, 0x80

    .line 33
    .line 34
    if-eqz v5, :cond_4

    .line 35
    .line 36
    and-int/lit16 v5, v4, 0xff

    .line 37
    .line 38
    if-eq v7, v5, :cond_3

    .line 39
    .line 40
    and-int/lit16 v5, v4, 0xff

    .line 41
    .line 42
    if-le v6, v5, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    iget v5, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mTotal:I

    .line 46
    .line 47
    add-int/2addr v5, v2

    .line 48
    iput v5, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mTotal:I

    .line 49
    .line 50
    iget-object v5, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mSecondByteCnt:[I

    .line 51
    .line 52
    and-int/lit16 v4, v4, 0xff

    .line 53
    .line 54
    sub-int/2addr v4, v6

    .line 55
    aget v6, v5, v4

    .line 56
    .line 57
    add-int/2addr v6, v2

    .line 58
    aput v6, v5, v4

    .line 59
    .line 60
    iput v1, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mState:I

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    :goto_1
    iput v2, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mState:I

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_4
    iput v2, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mState:I

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_5
    aget-byte v4, p1, v3

    .line 70
    .line 71
    and-int/lit16 v8, v4, 0x80

    .line 72
    .line 73
    if-eqz v8, :cond_8

    .line 74
    .line 75
    and-int/lit16 v8, v4, 0xff

    .line 76
    .line 77
    if-eq v7, v8, :cond_7

    .line 78
    .line 79
    and-int/lit16 v7, v4, 0xff

    .line 80
    .line 81
    if-le v6, v7, :cond_6

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_6
    iget v7, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mTotal:I

    .line 85
    .line 86
    add-int/2addr v7, v2

    .line 87
    iput v7, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mTotal:I

    .line 88
    .line 89
    iget-object v7, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mFirstByteCnt:[I

    .line 90
    .line 91
    and-int/lit16 v4, v4, 0xff

    .line 92
    .line 93
    sub-int/2addr v4, v6

    .line 94
    aget v6, v7, v4

    .line 95
    .line 96
    add-int/2addr v6, v2

    .line 97
    aput v6, v7, v4

    .line 98
    .line 99
    iput v5, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mState:I

    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_7
    :goto_2
    iput v2, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mState:I

    .line 103
    .line 104
    :cond_8
    :goto_3
    add-int/lit8 v0, v0, 0x1

    .line 105
    .line 106
    add-int/lit8 v3, v3, 0x1

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_9
    iget p1, p0, Lorg/mozilla/intl/chardet/nsEUCSampler;->mState:I

    .line 110
    .line 111
    if-eq v2, p1, :cond_a

    .line 112
    .line 113
    const/4 v1, 0x1

    .line 114
    :cond_a
    return v1
.end method
