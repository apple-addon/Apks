.class public abstract Lorg/mozilla/intl/chardet/nsPSMDetector;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final ALL:I = 0x0

.field public static final CHINESE:I = 0x2

.field public static final JAPANESE:I = 0x1

.field public static final KOREAN:I = 0x5

.field public static final MAX_VERIFIERS:I = 0x10

.field public static final NO_OF_LANGUAGES:I = 0x6

.field public static final SIMPLIFIED_CHINESE:I = 0x3

.field public static final TRADITIONAL_CHINESE:I = 0x4


# instance fields
.field mClassItems:I

.field mClassRunSampler:Z

.field mDone:Z

.field mItemIdx:[I

.field mItems:I

.field mRunSampler:Z

.field mSampler:Lorg/mozilla/intl/chardet/nsEUCSampler;

.field mState:[B

.field mStatisticsData:[Lorg/mozilla/intl/chardet/nsEUCStatistics;

.field mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lorg/mozilla/intl/chardet/nsEUCSampler;

    invoke-direct {v0}, Lorg/mozilla/intl/chardet/nsEUCSampler;-><init>()V

    iput-object v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mSampler:Lorg/mozilla/intl/chardet/nsEUCSampler;

    const/16 v0, 0x10

    .line 3
    new-array v1, v0, [B

    iput-object v1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mState:[B

    .line 4
    new-array v0, v0, [I

    iput-object v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lorg/mozilla/intl/chardet/nsPSMDetector;->initVerifiers(I)V

    .line 6
    invoke-virtual {p0}, Lorg/mozilla/intl/chardet/nsPSMDetector;->Reset()V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance v0, Lorg/mozilla/intl/chardet/nsEUCSampler;

    invoke-direct {v0}, Lorg/mozilla/intl/chardet/nsEUCSampler;-><init>()V

    iput-object v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mSampler:Lorg/mozilla/intl/chardet/nsEUCSampler;

    const/16 v0, 0x10

    .line 9
    new-array v1, v0, [B

    iput-object v1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mState:[B

    .line 10
    new-array v0, v0, [I

    iput-object v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    .line 11
    invoke-virtual {p0, p1}, Lorg/mozilla/intl/chardet/nsPSMDetector;->initVerifiers(I)V

    .line 12
    invoke-virtual {p0}, Lorg/mozilla/intl/chardet/nsPSMDetector;->Reset()V

    return-void
.end method

.method public constructor <init>(I[Lorg/mozilla/intl/chardet/nsVerifier;[Lorg/mozilla/intl/chardet/nsEUCStatistics;)V
    .locals 2

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    new-instance v0, Lorg/mozilla/intl/chardet/nsEUCSampler;

    invoke-direct {v0}, Lorg/mozilla/intl/chardet/nsEUCSampler;-><init>()V

    iput-object v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mSampler:Lorg/mozilla/intl/chardet/nsEUCSampler;

    const/16 v0, 0x10

    .line 15
    new-array v1, v0, [B

    iput-object v1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mState:[B

    .line 16
    new-array v0, v0, [I

    iput-object v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    if-eqz p3, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    iput-boolean v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mClassRunSampler:Z

    .line 18
    iput-object p3, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mStatisticsData:[Lorg/mozilla/intl/chardet/nsEUCStatistics;

    .line 19
    iput-object p2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 20
    iput p1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mClassItems:I

    .line 21
    invoke-virtual {p0}, Lorg/mozilla/intl/chardet/nsPSMDetector;->Reset()V

    return-void
.end method


# virtual methods
.method public DataEnd()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mDone:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItems:I

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    const/4 v3, 0x0

    .line 11
    if-ne v0, v2, :cond_2

    .line 12
    .line 13
    iget-object v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 14
    .line 15
    iget-object v2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    .line 16
    .line 17
    aget v2, v2, v3

    .line 18
    .line 19
    aget-object v0, v0, v2

    .line 20
    .line 21
    invoke-virtual {v0}, Lorg/mozilla/intl/chardet/nsVerifier;->charset()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v2, "GB18030"

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 34
    .line 35
    iget-object v2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    .line 36
    .line 37
    aget v2, v2, v1

    .line 38
    .line 39
    aget-object v0, v0, v2

    .line 40
    .line 41
    invoke-virtual {v0}, Lorg/mozilla/intl/chardet/nsVerifier;->charset()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p0, v0}, Lorg/mozilla/intl/chardet/nsPSMDetector;->Report(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iput-boolean v1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mDone:Z

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    iget-object v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 52
    .line 53
    iget-object v4, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    .line 54
    .line 55
    aget v4, v4, v1

    .line 56
    .line 57
    aget-object v0, v0, v4

    .line 58
    .line 59
    invoke-virtual {v0}, Lorg/mozilla/intl/chardet/nsVerifier;->charset()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_2

    .line 68
    .line 69
    iget-object v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 70
    .line 71
    iget-object v2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    .line 72
    .line 73
    aget v2, v2, v3

    .line 74
    .line 75
    aget-object v0, v0, v2

    .line 76
    .line 77
    invoke-virtual {v0}, Lorg/mozilla/intl/chardet/nsVerifier;->charset()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {p0, v0}, Lorg/mozilla/intl/chardet/nsPSMDetector;->Report(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iput-boolean v1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mDone:Z

    .line 85
    .line 86
    :cond_2
    :goto_0
    iget-boolean v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mRunSampler:Z

    .line 87
    .line 88
    if-eqz v0, :cond_3

    .line 89
    .line 90
    const/4 v0, 0x0

    .line 91
    invoke-virtual {p0, v0, v3, v1}, Lorg/mozilla/intl/chardet/nsPSMDetector;->Sample([BIZ)V

    .line 92
    .line 93
    .line 94
    :cond_3
    return-void
.end method

.method public HandleData([BI)Z
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, p2, :cond_9

    .line 4
    .line 5
    aget-byte v2, p1, v1

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    :cond_0
    :goto_1
    iget v4, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItems:I

    .line 9
    .line 10
    const/4 v5, 0x1

    .line 11
    if-ge v3, v4, :cond_3

    .line 12
    .line 13
    iget-object v4, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 14
    .line 15
    iget-object v6, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    .line 16
    .line 17
    aget v6, v6, v3

    .line 18
    .line 19
    aget-object v4, v4, v6

    .line 20
    .line 21
    iget-object v6, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mState:[B

    .line 22
    .line 23
    aget-byte v6, v6, v3

    .line 24
    .line 25
    invoke-static {v4, v2, v6}, Lorg/mozilla/intl/chardet/nsVerifier;->getNextState(Lorg/mozilla/intl/chardet/nsVerifier;BB)B

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    const/4 v6, 0x2

    .line 30
    if-ne v4, v6, :cond_1

    .line 31
    .line 32
    iget-object p1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 33
    .line 34
    iget-object p2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    .line 35
    .line 36
    aget p2, p2, v3

    .line 37
    .line 38
    aget-object p1, p1, p2

    .line 39
    .line 40
    invoke-virtual {p1}, Lorg/mozilla/intl/chardet/nsVerifier;->charset()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p0, p1}, Lorg/mozilla/intl/chardet/nsPSMDetector;->Report(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iput-boolean v5, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mDone:Z

    .line 48
    .line 49
    return v5

    .line 50
    :cond_1
    if-ne v4, v5, :cond_2

    .line 51
    .line 52
    iget v4, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItems:I

    .line 53
    .line 54
    sub-int/2addr v4, v5

    .line 55
    iput v4, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItems:I

    .line 56
    .line 57
    if-ge v3, v4, :cond_0

    .line 58
    .line 59
    iget-object v5, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    .line 60
    .line 61
    aget v6, v5, v4

    .line 62
    .line 63
    aput v6, v5, v3

    .line 64
    .line 65
    iget-object v5, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mState:[B

    .line 66
    .line 67
    aget-byte v4, v5, v4

    .line 68
    .line 69
    aput-byte v4, v5, v3

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    iget-object v5, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mState:[B

    .line 73
    .line 74
    add-int/lit8 v6, v3, 0x1

    .line 75
    .line 76
    aput-byte v4, v5, v3

    .line 77
    .line 78
    move v3, v6

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    if-gt v4, v5, :cond_5

    .line 81
    .line 82
    if-ne v5, v4, :cond_4

    .line 83
    .line 84
    iget-object p1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 85
    .line 86
    iget-object p2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    .line 87
    .line 88
    aget p2, p2, v0

    .line 89
    .line 90
    aget-object p1, p1, p2

    .line 91
    .line 92
    invoke-virtual {p1}, Lorg/mozilla/intl/chardet/nsVerifier;->charset()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p0, p1}, Lorg/mozilla/intl/chardet/nsPSMDetector;->Report(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    :cond_4
    iput-boolean v5, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mDone:Z

    .line 100
    .line 101
    return v5

    .line 102
    :cond_5
    const/4 v2, 0x0

    .line 103
    const/4 v3, 0x0

    .line 104
    const/4 v4, 0x0

    .line 105
    :goto_2
    iget v6, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItems:I

    .line 106
    .line 107
    if-ge v2, v6, :cond_7

    .line 108
    .line 109
    iget-object v6, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 110
    .line 111
    iget-object v7, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    .line 112
    .line 113
    aget v7, v7, v2

    .line 114
    .line 115
    aget-object v6, v6, v7

    .line 116
    .line 117
    invoke-virtual {v6}, Lorg/mozilla/intl/chardet/nsVerifier;->isUCS2()Z

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    if-nez v6, :cond_6

    .line 122
    .line 123
    iget-object v6, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 124
    .line 125
    iget-object v7, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    .line 126
    .line 127
    aget v7, v7, v2

    .line 128
    .line 129
    aget-object v6, v6, v7

    .line 130
    .line 131
    invoke-virtual {v6}, Lorg/mozilla/intl/chardet/nsVerifier;->isUCS2()Z

    .line 132
    .line 133
    .line 134
    move-result v6

    .line 135
    if-nez v6, :cond_6

    .line 136
    .line 137
    add-int/lit8 v3, v3, 0x1

    .line 138
    .line 139
    move v4, v2

    .line 140
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_7
    if-ne v5, v3, :cond_8

    .line 144
    .line 145
    iget-object p1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 146
    .line 147
    iget-object p2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    .line 148
    .line 149
    aget p2, p2, v4

    .line 150
    .line 151
    aget-object p1, p1, p2

    .line 152
    .line 153
    invoke-virtual {p1}, Lorg/mozilla/intl/chardet/nsVerifier;->charset()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p0, p1}, Lorg/mozilla/intl/chardet/nsPSMDetector;->Report(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    iput-boolean v5, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mDone:Z

    .line 161
    .line 162
    return v5

    .line 163
    :cond_8
    add-int/lit8 v1, v1, 0x1

    .line 164
    .line 165
    goto/16 :goto_0

    .line 166
    .line 167
    :cond_9
    iget-boolean v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mRunSampler:Z

    .line 168
    .line 169
    if-eqz v0, :cond_a

    .line 170
    .line 171
    invoke-virtual {p0, p1, p2}, Lorg/mozilla/intl/chardet/nsPSMDetector;->Sample([BI)V

    .line 172
    .line 173
    .line 174
    :cond_a
    iget-boolean p1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mDone:Z

    .line 175
    .line 176
    return p1
.end method

.method public abstract Report(Ljava/lang/String;)V
.end method

.method public Reset()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mClassRunSampler:Z

    .line 2
    .line 3
    iput-boolean v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mRunSampler:Z

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mDone:Z

    .line 7
    .line 8
    iget v1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mClassItems:I

    .line 9
    .line 10
    iput v1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItems:I

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    iget v2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItems:I

    .line 14
    .line 15
    if-ge v1, v2, :cond_0

    .line 16
    .line 17
    iget-object v2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mState:[B

    .line 18
    .line 19
    aput-byte v0, v2, v1

    .line 20
    .line 21
    iget-object v2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    .line 22
    .line 23
    aput v1, v2, v1

    .line 24
    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mSampler:Lorg/mozilla/intl/chardet/nsEUCSampler;

    .line 29
    .line 30
    invoke-virtual {v0}, Lorg/mozilla/intl/chardet/nsEUCSampler;->Reset()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public Sample([BI)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lorg/mozilla/intl/chardet/nsPSMDetector;->Sample([BIZ)V

    return-void
.end method

.method public Sample([BIZ)V
    .locals 8

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    .line 2
    :goto_0
    iget v4, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItems:I

    if-ge v1, v4, :cond_2

    .line 3
    iget-object v4, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mStatisticsData:[Lorg/mozilla/intl/chardet/nsEUCStatistics;

    iget-object v5, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    aget v5, v5, v1

    aget-object v4, v4, v5

    if-eqz v4, :cond_0

    add-int/lit8 v2, v2, 0x1

    .line 4
    :cond_0
    iget-object v4, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    aget-object v4, v4, v5

    invoke-virtual {v4}, Lorg/mozilla/intl/chardet/nsVerifier;->isUCS2()Z

    move-result v4

    if-nez v4, :cond_1

    iget-object v4, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    iget-object v5, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    aget v5, v5, v1

    aget-object v4, v4, v5

    .line 5
    invoke-virtual {v4}, Lorg/mozilla/intl/chardet/nsVerifier;->charset()Ljava/lang/String;

    move-result-object v4

    const-string v5, "GB18030"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    add-int/lit8 v3, v3, 0x1

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    const/4 v1, 0x1

    if-le v2, v1, :cond_3

    const/4 v4, 0x1

    goto :goto_1

    :cond_3
    const/4 v4, 0x0

    .line 6
    :goto_1
    iput-boolean v4, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mRunSampler:Z

    if-eqz v4, :cond_a

    .line 7
    iget-object v4, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mSampler:Lorg/mozilla/intl/chardet/nsEUCSampler;

    invoke-virtual {v4, p1, p2}, Lorg/mozilla/intl/chardet/nsEUCSampler;->Sample([BI)Z

    move-result p1

    iput-boolean p1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mRunSampler:Z

    if-eqz p3, :cond_4

    .line 8
    iget-object p1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mSampler:Lorg/mozilla/intl/chardet/nsEUCSampler;

    invoke-virtual {p1}, Lorg/mozilla/intl/chardet/nsEUCSampler;->GetSomeData()Z

    move-result p1

    if-nez p1, :cond_5

    :cond_4
    iget-object p1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mSampler:Lorg/mozilla/intl/chardet/nsEUCSampler;

    .line 9
    invoke-virtual {p1}, Lorg/mozilla/intl/chardet/nsEUCSampler;->EnoughData()Z

    move-result p1

    if-eqz p1, :cond_a

    :cond_5
    if-ne v2, v3, :cond_a

    .line 10
    iget-object p1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mSampler:Lorg/mozilla/intl/chardet/nsEUCSampler;

    invoke-virtual {p1}, Lorg/mozilla/intl/chardet/nsEUCSampler;->CalFreq()V

    const/4 p1, -0x1

    const/4 p2, 0x0

    const/4 p3, 0x0

    .line 11
    :goto_2
    iget v2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItems:I

    if-ge v0, v2, :cond_9

    .line 12
    iget-object v2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mStatisticsData:[Lorg/mozilla/intl/chardet/nsEUCStatistics;

    iget-object v3, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    aget v3, v3, v0

    aget-object v2, v2, v3

    if-eqz v2, :cond_8

    iget-object v2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    aget-object v2, v2, v3

    .line 13
    invoke-virtual {v2}, Lorg/mozilla/intl/chardet/nsVerifier;->charset()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Big5"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8

    .line 14
    iget-object v2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mSampler:Lorg/mozilla/intl/chardet/nsEUCSampler;

    iget-object v3, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mStatisticsData:[Lorg/mozilla/intl/chardet/nsEUCStatistics;

    iget-object v4, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    aget v4, v4, v0

    aget-object v3, v3, v4

    .line 15
    invoke-virtual {v3}, Lorg/mozilla/intl/chardet/nsEUCStatistics;->mFirstByteFreq()[F

    move-result-object v3

    iget-object v4, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mStatisticsData:[Lorg/mozilla/intl/chardet/nsEUCStatistics;

    iget-object v5, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    aget v5, v5, v0

    aget-object v4, v4, v5

    .line 16
    invoke-virtual {v4}, Lorg/mozilla/intl/chardet/nsEUCStatistics;->mFirstByteWeight()F

    move-result v4

    iget-object v5, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mStatisticsData:[Lorg/mozilla/intl/chardet/nsEUCStatistics;

    iget-object v6, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    aget v6, v6, v0

    aget-object v5, v5, v6

    .line 17
    invoke-virtual {v5}, Lorg/mozilla/intl/chardet/nsEUCStatistics;->mSecondByteFreq()[F

    move-result-object v5

    iget-object v6, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mStatisticsData:[Lorg/mozilla/intl/chardet/nsEUCStatistics;

    iget-object v7, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    aget v7, v7, v0

    aget-object v6, v6, v7

    .line 18
    invoke-virtual {v6}, Lorg/mozilla/intl/chardet/nsEUCStatistics;->mSecondByteWeight()F

    move-result v6

    .line 19
    invoke-virtual {v2, v3, v4, v5, v6}, Lorg/mozilla/intl/chardet/nsEUCSampler;->GetScore([FF[FF)F

    move-result v2

    add-int/lit8 v3, p3, 0x1

    if-eqz p3, :cond_7

    cmpl-float p3, p2, v2

    if-lez p3, :cond_6

    goto :goto_4

    :cond_6
    :goto_3
    move p3, v3

    goto :goto_5

    :cond_7
    :goto_4
    move p1, v0

    move p2, v2

    goto :goto_3

    :cond_8
    :goto_5
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_9
    if-ltz p1, :cond_a

    .line 20
    iget-object p2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    iget-object p3, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    aget p1, p3, p1

    aget-object p1, p2, p1

    invoke-virtual {p1}, Lorg/mozilla/intl/chardet/nsVerifier;->charset()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lorg/mozilla/intl/chardet/nsPSMDetector;->Report(Ljava/lang/String;)V

    .line 21
    iput-boolean v1, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mDone:Z

    :cond_a
    return-void
.end method

.method public getProbableCharsets()[Ljava/lang/String;
    .locals 4

    .line 1
    iget v0, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItems:I

    .line 2
    .line 3
    if-gtz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "nomatch"

    .line 6
    .line 7
    filled-new-array {v0}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    new-array v0, v0, [Ljava/lang/String;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    :goto_0
    iget v2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItems:I

    .line 16
    .line 17
    if-ge v1, v2, :cond_1

    .line 18
    .line 19
    iget-object v2, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 20
    .line 21
    iget-object v3, p0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mItemIdx:[I

    .line 22
    .line 23
    aget v3, v3, v1

    .line 24
    .line 25
    aget-object v2, v2, v3

    .line 26
    .line 27
    invoke-virtual {v2}, Lorg/mozilla/intl/chardet/nsVerifier;->charset()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    aput-object v2, v0, v1

    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-object v0
.end method

.method public initVerifiers(I)V
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    const/16 v5, 0xb

    .line 6
    .line 7
    const/16 v6, 0xf

    .line 8
    .line 9
    const/16 v8, 0xa

    .line 10
    .line 11
    const/16 v9, 0x8

    .line 12
    .line 13
    const/4 v10, 0x7

    .line 14
    const/4 v11, 0x5

    .line 15
    const/4 v12, 0x3

    .line 16
    const/4 v13, 0x2

    .line 17
    const/4 v14, 0x1

    .line 18
    const/4 v15, 0x4

    .line 19
    const/4 v2, 0x6

    .line 20
    const/4 v3, 0x0

    .line 21
    const/16 v18, 0x0

    .line 22
    .line 23
    if-ltz v1, :cond_0

    .line 24
    .line 25
    if-ge v1, v2, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v1, 0x0

    .line 29
    :goto_0
    iput-object v3, v0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 30
    .line 31
    iput-object v3, v0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mStatisticsData:[Lorg/mozilla/intl/chardet/nsEUCStatistics;

    .line 32
    .line 33
    if-ne v1, v15, :cond_1

    .line 34
    .line 35
    new-instance v1, Lorg/mozilla/intl/chardet/nsUTF8Verifier;

    .line 36
    .line 37
    invoke-direct {v1}, Lorg/mozilla/intl/chardet/nsUTF8Verifier;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v4, Lorg/mozilla/intl/chardet/nsBIG5Verifier;

    .line 41
    .line 42
    invoke-direct {v4}, Lorg/mozilla/intl/chardet/nsBIG5Verifier;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v5, Lorg/mozilla/intl/chardet/nsISO2022CNVerifier;

    .line 46
    .line 47
    invoke-direct {v5}, Lorg/mozilla/intl/chardet/nsISO2022CNVerifier;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v6, Lorg/mozilla/intl/chardet/nsEUCTWVerifier;

    .line 51
    .line 52
    invoke-direct {v6}, Lorg/mozilla/intl/chardet/nsEUCTWVerifier;-><init>()V

    .line 53
    .line 54
    .line 55
    new-instance v7, Lorg/mozilla/intl/chardet/nsCP1252Verifier;

    .line 56
    .line 57
    invoke-direct {v7}, Lorg/mozilla/intl/chardet/nsCP1252Verifier;-><init>()V

    .line 58
    .line 59
    .line 60
    new-instance v8, Lorg/mozilla/intl/chardet/nsUCS2BEVerifier;

    .line 61
    .line 62
    invoke-direct {v8}, Lorg/mozilla/intl/chardet/nsUCS2BEVerifier;-><init>()V

    .line 63
    .line 64
    .line 65
    new-instance v9, Lorg/mozilla/intl/chardet/nsUCS2LEVerifier;

    .line 66
    .line 67
    invoke-direct {v9}, Lorg/mozilla/intl/chardet/nsUCS2LEVerifier;-><init>()V

    .line 68
    .line 69
    .line 70
    new-array v3, v10, [Lorg/mozilla/intl/chardet/nsVerifier;

    .line 71
    .line 72
    aput-object v1, v3, v18

    .line 73
    .line 74
    aput-object v4, v3, v14

    .line 75
    .line 76
    aput-object v5, v3, v13

    .line 77
    .line 78
    aput-object v6, v3, v12

    .line 79
    .line 80
    aput-object v7, v3, v15

    .line 81
    .line 82
    aput-object v8, v3, v11

    .line 83
    .line 84
    aput-object v9, v3, v2

    .line 85
    .line 86
    iput-object v3, v0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 87
    .line 88
    new-instance v1, Lorg/mozilla/intl/chardet/Big5Statistics;

    .line 89
    .line 90
    invoke-direct {v1}, Lorg/mozilla/intl/chardet/Big5Statistics;-><init>()V

    .line 91
    .line 92
    .line 93
    new-instance v3, Lorg/mozilla/intl/chardet/EUCTWStatistics;

    .line 94
    .line 95
    invoke-direct {v3}, Lorg/mozilla/intl/chardet/EUCTWStatistics;-><init>()V

    .line 96
    .line 97
    .line 98
    new-array v4, v10, [Lorg/mozilla/intl/chardet/nsEUCStatistics;

    .line 99
    .line 100
    const/4 v5, 0x0

    .line 101
    aput-object v5, v4, v18

    .line 102
    .line 103
    aput-object v1, v4, v14

    .line 104
    .line 105
    aput-object v5, v4, v13

    .line 106
    .line 107
    aput-object v3, v4, v12

    .line 108
    .line 109
    aput-object v5, v4, v15

    .line 110
    .line 111
    aput-object v5, v4, v11

    .line 112
    .line 113
    aput-object v5, v4, v2

    .line 114
    .line 115
    iput-object v4, v0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mStatisticsData:[Lorg/mozilla/intl/chardet/nsEUCStatistics;

    .line 116
    .line 117
    goto/16 :goto_1

    .line 118
    .line 119
    :cond_1
    if-ne v1, v11, :cond_2

    .line 120
    .line 121
    new-instance v1, Lorg/mozilla/intl/chardet/nsUTF8Verifier;

    .line 122
    .line 123
    invoke-direct {v1}, Lorg/mozilla/intl/chardet/nsUTF8Verifier;-><init>()V

    .line 124
    .line 125
    .line 126
    new-instance v3, Lorg/mozilla/intl/chardet/nsEUCKRVerifier;

    .line 127
    .line 128
    invoke-direct {v3}, Lorg/mozilla/intl/chardet/nsEUCKRVerifier;-><init>()V

    .line 129
    .line 130
    .line 131
    new-instance v4, Lorg/mozilla/intl/chardet/nsISO2022KRVerifier;

    .line 132
    .line 133
    invoke-direct {v4}, Lorg/mozilla/intl/chardet/nsISO2022KRVerifier;-><init>()V

    .line 134
    .line 135
    .line 136
    new-instance v5, Lorg/mozilla/intl/chardet/nsCP1252Verifier;

    .line 137
    .line 138
    invoke-direct {v5}, Lorg/mozilla/intl/chardet/nsCP1252Verifier;-><init>()V

    .line 139
    .line 140
    .line 141
    new-instance v6, Lorg/mozilla/intl/chardet/nsUCS2BEVerifier;

    .line 142
    .line 143
    invoke-direct {v6}, Lorg/mozilla/intl/chardet/nsUCS2BEVerifier;-><init>()V

    .line 144
    .line 145
    .line 146
    new-instance v7, Lorg/mozilla/intl/chardet/nsUCS2LEVerifier;

    .line 147
    .line 148
    invoke-direct {v7}, Lorg/mozilla/intl/chardet/nsUCS2LEVerifier;-><init>()V

    .line 149
    .line 150
    .line 151
    new-array v2, v2, [Lorg/mozilla/intl/chardet/nsVerifier;

    .line 152
    .line 153
    aput-object v1, v2, v18

    .line 154
    .line 155
    aput-object v3, v2, v14

    .line 156
    .line 157
    aput-object v4, v2, v13

    .line 158
    .line 159
    aput-object v5, v2, v12

    .line 160
    .line 161
    aput-object v6, v2, v15

    .line 162
    .line 163
    aput-object v7, v2, v11

    .line 164
    .line 165
    iput-object v2, v0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 166
    .line 167
    goto/16 :goto_1

    .line 168
    .line 169
    :cond_2
    if-ne v1, v12, :cond_3

    .line 170
    .line 171
    new-instance v1, Lorg/mozilla/intl/chardet/nsUTF8Verifier;

    .line 172
    .line 173
    invoke-direct {v1}, Lorg/mozilla/intl/chardet/nsUTF8Verifier;-><init>()V

    .line 174
    .line 175
    .line 176
    new-instance v3, Lorg/mozilla/intl/chardet/nsGB2312Verifier;

    .line 177
    .line 178
    invoke-direct {v3}, Lorg/mozilla/intl/chardet/nsGB2312Verifier;-><init>()V

    .line 179
    .line 180
    .line 181
    new-instance v4, Lorg/mozilla/intl/chardet/nsGB18030Verifier;

    .line 182
    .line 183
    invoke-direct {v4}, Lorg/mozilla/intl/chardet/nsGB18030Verifier;-><init>()V

    .line 184
    .line 185
    .line 186
    new-instance v5, Lorg/mozilla/intl/chardet/nsISO2022CNVerifier;

    .line 187
    .line 188
    invoke-direct {v5}, Lorg/mozilla/intl/chardet/nsISO2022CNVerifier;-><init>()V

    .line 189
    .line 190
    .line 191
    new-instance v6, Lorg/mozilla/intl/chardet/nsHZVerifier;

    .line 192
    .line 193
    invoke-direct {v6}, Lorg/mozilla/intl/chardet/nsHZVerifier;-><init>()V

    .line 194
    .line 195
    .line 196
    new-instance v7, Lorg/mozilla/intl/chardet/nsCP1252Verifier;

    .line 197
    .line 198
    invoke-direct {v7}, Lorg/mozilla/intl/chardet/nsCP1252Verifier;-><init>()V

    .line 199
    .line 200
    .line 201
    new-instance v8, Lorg/mozilla/intl/chardet/nsUCS2BEVerifier;

    .line 202
    .line 203
    invoke-direct {v8}, Lorg/mozilla/intl/chardet/nsUCS2BEVerifier;-><init>()V

    .line 204
    .line 205
    .line 206
    new-instance v16, Lorg/mozilla/intl/chardet/nsUCS2LEVerifier;

    .line 207
    .line 208
    invoke-direct/range {v16 .. v16}, Lorg/mozilla/intl/chardet/nsUCS2LEVerifier;-><init>()V

    .line 209
    .line 210
    .line 211
    new-array v9, v9, [Lorg/mozilla/intl/chardet/nsVerifier;

    .line 212
    .line 213
    aput-object v1, v9, v18

    .line 214
    .line 215
    aput-object v3, v9, v14

    .line 216
    .line 217
    aput-object v4, v9, v13

    .line 218
    .line 219
    aput-object v5, v9, v12

    .line 220
    .line 221
    aput-object v6, v9, v15

    .line 222
    .line 223
    aput-object v7, v9, v11

    .line 224
    .line 225
    aput-object v8, v9, v2

    .line 226
    .line 227
    aput-object v16, v9, v10

    .line 228
    .line 229
    iput-object v9, v0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 230
    .line 231
    goto/16 :goto_1

    .line 232
    .line 233
    :cond_3
    if-ne v1, v14, :cond_4

    .line 234
    .line 235
    new-instance v1, Lorg/mozilla/intl/chardet/nsUTF8Verifier;

    .line 236
    .line 237
    invoke-direct {v1}, Lorg/mozilla/intl/chardet/nsUTF8Verifier;-><init>()V

    .line 238
    .line 239
    .line 240
    new-instance v3, Lorg/mozilla/intl/chardet/nsSJISVerifier;

    .line 241
    .line 242
    invoke-direct {v3}, Lorg/mozilla/intl/chardet/nsSJISVerifier;-><init>()V

    .line 243
    .line 244
    .line 245
    new-instance v4, Lorg/mozilla/intl/chardet/nsEUCJPVerifier;

    .line 246
    .line 247
    invoke-direct {v4}, Lorg/mozilla/intl/chardet/nsEUCJPVerifier;-><init>()V

    .line 248
    .line 249
    .line 250
    new-instance v5, Lorg/mozilla/intl/chardet/nsISO2022JPVerifier;

    .line 251
    .line 252
    invoke-direct {v5}, Lorg/mozilla/intl/chardet/nsISO2022JPVerifier;-><init>()V

    .line 253
    .line 254
    .line 255
    new-instance v6, Lorg/mozilla/intl/chardet/nsCP1252Verifier;

    .line 256
    .line 257
    invoke-direct {v6}, Lorg/mozilla/intl/chardet/nsCP1252Verifier;-><init>()V

    .line 258
    .line 259
    .line 260
    new-instance v7, Lorg/mozilla/intl/chardet/nsUCS2BEVerifier;

    .line 261
    .line 262
    invoke-direct {v7}, Lorg/mozilla/intl/chardet/nsUCS2BEVerifier;-><init>()V

    .line 263
    .line 264
    .line 265
    new-instance v8, Lorg/mozilla/intl/chardet/nsUCS2LEVerifier;

    .line 266
    .line 267
    invoke-direct {v8}, Lorg/mozilla/intl/chardet/nsUCS2LEVerifier;-><init>()V

    .line 268
    .line 269
    .line 270
    new-array v9, v10, [Lorg/mozilla/intl/chardet/nsVerifier;

    .line 271
    .line 272
    aput-object v1, v9, v18

    .line 273
    .line 274
    aput-object v3, v9, v14

    .line 275
    .line 276
    aput-object v4, v9, v13

    .line 277
    .line 278
    aput-object v5, v9, v12

    .line 279
    .line 280
    aput-object v6, v9, v15

    .line 281
    .line 282
    aput-object v7, v9, v11

    .line 283
    .line 284
    aput-object v8, v9, v2

    .line 285
    .line 286
    iput-object v9, v0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 287
    .line 288
    goto/16 :goto_1

    .line 289
    .line 290
    :cond_4
    if-ne v1, v13, :cond_5

    .line 291
    .line 292
    new-instance v1, Lorg/mozilla/intl/chardet/nsUTF8Verifier;

    .line 293
    .line 294
    invoke-direct {v1}, Lorg/mozilla/intl/chardet/nsUTF8Verifier;-><init>()V

    .line 295
    .line 296
    .line 297
    new-instance v3, Lorg/mozilla/intl/chardet/nsGB2312Verifier;

    .line 298
    .line 299
    invoke-direct {v3}, Lorg/mozilla/intl/chardet/nsGB2312Verifier;-><init>()V

    .line 300
    .line 301
    .line 302
    new-instance v4, Lorg/mozilla/intl/chardet/nsGB18030Verifier;

    .line 303
    .line 304
    invoke-direct {v4}, Lorg/mozilla/intl/chardet/nsGB18030Verifier;-><init>()V

    .line 305
    .line 306
    .line 307
    new-instance v5, Lorg/mozilla/intl/chardet/nsBIG5Verifier;

    .line 308
    .line 309
    invoke-direct {v5}, Lorg/mozilla/intl/chardet/nsBIG5Verifier;-><init>()V

    .line 310
    .line 311
    .line 312
    new-instance v6, Lorg/mozilla/intl/chardet/nsISO2022CNVerifier;

    .line 313
    .line 314
    invoke-direct {v6}, Lorg/mozilla/intl/chardet/nsISO2022CNVerifier;-><init>()V

    .line 315
    .line 316
    .line 317
    new-instance v16, Lorg/mozilla/intl/chardet/nsHZVerifier;

    .line 318
    .line 319
    invoke-direct/range {v16 .. v16}, Lorg/mozilla/intl/chardet/nsHZVerifier;-><init>()V

    .line 320
    .line 321
    .line 322
    new-instance v17, Lorg/mozilla/intl/chardet/nsEUCTWVerifier;

    .line 323
    .line 324
    invoke-direct/range {v17 .. v17}, Lorg/mozilla/intl/chardet/nsEUCTWVerifier;-><init>()V

    .line 325
    .line 326
    .line 327
    new-instance v20, Lorg/mozilla/intl/chardet/nsCP1252Verifier;

    .line 328
    .line 329
    invoke-direct/range {v20 .. v20}, Lorg/mozilla/intl/chardet/nsCP1252Verifier;-><init>()V

    .line 330
    .line 331
    .line 332
    new-instance v21, Lorg/mozilla/intl/chardet/nsUCS2BEVerifier;

    .line 333
    .line 334
    invoke-direct/range {v21 .. v21}, Lorg/mozilla/intl/chardet/nsUCS2BEVerifier;-><init>()V

    .line 335
    .line 336
    .line 337
    new-instance v22, Lorg/mozilla/intl/chardet/nsUCS2LEVerifier;

    .line 338
    .line 339
    invoke-direct/range {v22 .. v22}, Lorg/mozilla/intl/chardet/nsUCS2LEVerifier;-><init>()V

    .line 340
    .line 341
    .line 342
    new-array v7, v8, [Lorg/mozilla/intl/chardet/nsVerifier;

    .line 343
    .line 344
    aput-object v1, v7, v18

    .line 345
    .line 346
    aput-object v3, v7, v14

    .line 347
    .line 348
    aput-object v4, v7, v13

    .line 349
    .line 350
    aput-object v5, v7, v12

    .line 351
    .line 352
    aput-object v6, v7, v15

    .line 353
    .line 354
    aput-object v16, v7, v11

    .line 355
    .line 356
    aput-object v17, v7, v2

    .line 357
    .line 358
    aput-object v20, v7, v10

    .line 359
    .line 360
    aput-object v21, v7, v9

    .line 361
    .line 362
    const/16 v1, 0x9

    .line 363
    .line 364
    aput-object v22, v7, v1

    .line 365
    .line 366
    iput-object v7, v0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 367
    .line 368
    new-instance v1, Lorg/mozilla/intl/chardet/GB2312Statistics;

    .line 369
    .line 370
    invoke-direct {v1}, Lorg/mozilla/intl/chardet/GB2312Statistics;-><init>()V

    .line 371
    .line 372
    .line 373
    new-instance v3, Lorg/mozilla/intl/chardet/Big5Statistics;

    .line 374
    .line 375
    invoke-direct {v3}, Lorg/mozilla/intl/chardet/Big5Statistics;-><init>()V

    .line 376
    .line 377
    .line 378
    new-instance v4, Lorg/mozilla/intl/chardet/EUCTWStatistics;

    .line 379
    .line 380
    invoke-direct {v4}, Lorg/mozilla/intl/chardet/EUCTWStatistics;-><init>()V

    .line 381
    .line 382
    .line 383
    new-array v5, v8, [Lorg/mozilla/intl/chardet/nsEUCStatistics;

    .line 384
    .line 385
    const/4 v6, 0x0

    .line 386
    aput-object v6, v5, v18

    .line 387
    .line 388
    aput-object v1, v5, v14

    .line 389
    .line 390
    aput-object v6, v5, v13

    .line 391
    .line 392
    aput-object v3, v5, v12

    .line 393
    .line 394
    aput-object v6, v5, v15

    .line 395
    .line 396
    aput-object v6, v5, v11

    .line 397
    .line 398
    aput-object v4, v5, v2

    .line 399
    .line 400
    aput-object v6, v5, v10

    .line 401
    .line 402
    aput-object v6, v5, v9

    .line 403
    .line 404
    const/16 v1, 0x9

    .line 405
    .line 406
    aput-object v6, v5, v1

    .line 407
    .line 408
    iput-object v5, v0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mStatisticsData:[Lorg/mozilla/intl/chardet/nsEUCStatistics;

    .line 409
    .line 410
    goto/16 :goto_1

    .line 411
    .line 412
    :cond_5
    if-nez v1, :cond_6

    .line 413
    .line 414
    new-instance v1, Lorg/mozilla/intl/chardet/nsUTF8Verifier;

    .line 415
    .line 416
    invoke-direct {v1}, Lorg/mozilla/intl/chardet/nsUTF8Verifier;-><init>()V

    .line 417
    .line 418
    .line 419
    new-instance v3, Lorg/mozilla/intl/chardet/nsSJISVerifier;

    .line 420
    .line 421
    invoke-direct {v3}, Lorg/mozilla/intl/chardet/nsSJISVerifier;-><init>()V

    .line 422
    .line 423
    .line 424
    new-instance v7, Lorg/mozilla/intl/chardet/nsEUCJPVerifier;

    .line 425
    .line 426
    invoke-direct {v7}, Lorg/mozilla/intl/chardet/nsEUCJPVerifier;-><init>()V

    .line 427
    .line 428
    .line 429
    new-instance v20, Lorg/mozilla/intl/chardet/nsISO2022JPVerifier;

    .line 430
    .line 431
    invoke-direct/range {v20 .. v20}, Lorg/mozilla/intl/chardet/nsISO2022JPVerifier;-><init>()V

    .line 432
    .line 433
    .line 434
    new-instance v21, Lorg/mozilla/intl/chardet/nsEUCKRVerifier;

    .line 435
    .line 436
    invoke-direct/range {v21 .. v21}, Lorg/mozilla/intl/chardet/nsEUCKRVerifier;-><init>()V

    .line 437
    .line 438
    .line 439
    new-instance v22, Lorg/mozilla/intl/chardet/nsISO2022KRVerifier;

    .line 440
    .line 441
    invoke-direct/range {v22 .. v22}, Lorg/mozilla/intl/chardet/nsISO2022KRVerifier;-><init>()V

    .line 442
    .line 443
    .line 444
    new-instance v23, Lorg/mozilla/intl/chardet/nsBIG5Verifier;

    .line 445
    .line 446
    invoke-direct/range {v23 .. v23}, Lorg/mozilla/intl/chardet/nsBIG5Verifier;-><init>()V

    .line 447
    .line 448
    .line 449
    new-instance v24, Lorg/mozilla/intl/chardet/nsEUCTWVerifier;

    .line 450
    .line 451
    invoke-direct/range {v24 .. v24}, Lorg/mozilla/intl/chardet/nsEUCTWVerifier;-><init>()V

    .line 452
    .line 453
    .line 454
    new-instance v25, Lorg/mozilla/intl/chardet/nsGB2312Verifier;

    .line 455
    .line 456
    invoke-direct/range {v25 .. v25}, Lorg/mozilla/intl/chardet/nsGB2312Verifier;-><init>()V

    .line 457
    .line 458
    .line 459
    new-instance v26, Lorg/mozilla/intl/chardet/nsGB18030Verifier;

    .line 460
    .line 461
    invoke-direct/range {v26 .. v26}, Lorg/mozilla/intl/chardet/nsGB18030Verifier;-><init>()V

    .line 462
    .line 463
    .line 464
    new-instance v27, Lorg/mozilla/intl/chardet/nsISO2022CNVerifier;

    .line 465
    .line 466
    invoke-direct/range {v27 .. v27}, Lorg/mozilla/intl/chardet/nsISO2022CNVerifier;-><init>()V

    .line 467
    .line 468
    .line 469
    new-instance v28, Lorg/mozilla/intl/chardet/nsHZVerifier;

    .line 470
    .line 471
    invoke-direct/range {v28 .. v28}, Lorg/mozilla/intl/chardet/nsHZVerifier;-><init>()V

    .line 472
    .line 473
    .line 474
    new-instance v29, Lorg/mozilla/intl/chardet/nsCP1252Verifier;

    .line 475
    .line 476
    invoke-direct/range {v29 .. v29}, Lorg/mozilla/intl/chardet/nsCP1252Verifier;-><init>()V

    .line 477
    .line 478
    .line 479
    new-instance v30, Lorg/mozilla/intl/chardet/nsUCS2BEVerifier;

    .line 480
    .line 481
    invoke-direct/range {v30 .. v30}, Lorg/mozilla/intl/chardet/nsUCS2BEVerifier;-><init>()V

    .line 482
    .line 483
    .line 484
    new-instance v31, Lorg/mozilla/intl/chardet/nsUCS2LEVerifier;

    .line 485
    .line 486
    invoke-direct/range {v31 .. v31}, Lorg/mozilla/intl/chardet/nsUCS2LEVerifier;-><init>()V

    .line 487
    .line 488
    .line 489
    new-array v4, v6, [Lorg/mozilla/intl/chardet/nsVerifier;

    .line 490
    .line 491
    aput-object v1, v4, v18

    .line 492
    .line 493
    aput-object v3, v4, v14

    .line 494
    .line 495
    aput-object v7, v4, v13

    .line 496
    .line 497
    aput-object v20, v4, v12

    .line 498
    .line 499
    aput-object v21, v4, v15

    .line 500
    .line 501
    aput-object v22, v4, v11

    .line 502
    .line 503
    aput-object v23, v4, v2

    .line 504
    .line 505
    aput-object v24, v4, v10

    .line 506
    .line 507
    aput-object v25, v4, v9

    .line 508
    .line 509
    const/16 v1, 0x9

    .line 510
    .line 511
    aput-object v26, v4, v1

    .line 512
    .line 513
    aput-object v27, v4, v8

    .line 514
    .line 515
    aput-object v28, v4, v5

    .line 516
    .line 517
    const/16 v1, 0xc

    .line 518
    .line 519
    aput-object v29, v4, v1

    .line 520
    .line 521
    const/16 v1, 0xd

    .line 522
    .line 523
    aput-object v30, v4, v1

    .line 524
    .line 525
    const/16 v1, 0xe

    .line 526
    .line 527
    aput-object v31, v4, v1

    .line 528
    .line 529
    iput-object v4, v0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 530
    .line 531
    new-instance v1, Lorg/mozilla/intl/chardet/EUCJPStatistics;

    .line 532
    .line 533
    invoke-direct {v1}, Lorg/mozilla/intl/chardet/EUCJPStatistics;-><init>()V

    .line 534
    .line 535
    .line 536
    new-instance v3, Lorg/mozilla/intl/chardet/EUCKRStatistics;

    .line 537
    .line 538
    invoke-direct {v3}, Lorg/mozilla/intl/chardet/EUCKRStatistics;-><init>()V

    .line 539
    .line 540
    .line 541
    new-instance v4, Lorg/mozilla/intl/chardet/Big5Statistics;

    .line 542
    .line 543
    invoke-direct {v4}, Lorg/mozilla/intl/chardet/Big5Statistics;-><init>()V

    .line 544
    .line 545
    .line 546
    new-instance v7, Lorg/mozilla/intl/chardet/EUCTWStatistics;

    .line 547
    .line 548
    invoke-direct {v7}, Lorg/mozilla/intl/chardet/EUCTWStatistics;-><init>()V

    .line 549
    .line 550
    .line 551
    new-instance v20, Lorg/mozilla/intl/chardet/GB2312Statistics;

    .line 552
    .line 553
    invoke-direct/range {v20 .. v20}, Lorg/mozilla/intl/chardet/GB2312Statistics;-><init>()V

    .line 554
    .line 555
    .line 556
    new-array v6, v6, [Lorg/mozilla/intl/chardet/nsEUCStatistics;

    .line 557
    .line 558
    const/16 v19, 0x0

    .line 559
    .line 560
    aput-object v19, v6, v18

    .line 561
    .line 562
    aput-object v19, v6, v14

    .line 563
    .line 564
    aput-object v1, v6, v13

    .line 565
    .line 566
    aput-object v19, v6, v12

    .line 567
    .line 568
    aput-object v3, v6, v15

    .line 569
    .line 570
    aput-object v19, v6, v11

    .line 571
    .line 572
    aput-object v4, v6, v2

    .line 573
    .line 574
    aput-object v7, v6, v10

    .line 575
    .line 576
    aput-object v20, v6, v9

    .line 577
    .line 578
    const/16 v1, 0x9

    .line 579
    .line 580
    aput-object v19, v6, v1

    .line 581
    .line 582
    aput-object v19, v6, v8

    .line 583
    .line 584
    aput-object v19, v6, v5

    .line 585
    .line 586
    const/16 v1, 0xc

    .line 587
    .line 588
    aput-object v19, v6, v1

    .line 589
    .line 590
    const/16 v1, 0xd

    .line 591
    .line 592
    aput-object v19, v6, v1

    .line 593
    .line 594
    const/16 v1, 0xe

    .line 595
    .line 596
    aput-object v19, v6, v1

    .line 597
    .line 598
    iput-object v6, v0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mStatisticsData:[Lorg/mozilla/intl/chardet/nsEUCStatistics;

    .line 599
    .line 600
    :cond_6
    :goto_1
    iget-object v1, v0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mStatisticsData:[Lorg/mozilla/intl/chardet/nsEUCStatistics;

    .line 601
    .line 602
    if-eqz v1, :cond_7

    .line 603
    .line 604
    goto :goto_2

    .line 605
    :cond_7
    const/4 v14, 0x0

    .line 606
    :goto_2
    iput-boolean v14, v0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mClassRunSampler:Z

    .line 607
    .line 608
    iget-object v1, v0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mVerifier:[Lorg/mozilla/intl/chardet/nsVerifier;

    .line 609
    .line 610
    array-length v1, v1

    .line 611
    iput v1, v0, Lorg/mozilla/intl/chardet/nsPSMDetector;->mClassItems:I

    .line 612
    .line 613
    return-void
.end method
