.class public Lׅ/iq;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:F

.field public B:I

.field public X:[Lcom/maxmpz/dsp/data/Band;

.field public final x:Lcom/maxmpz/dsp/data/Band;

.field public final y:Lcom/maxmpz/dsp/data/Band;

.field public А:I

.field public В:I

.field public Х:Ljava/lang/String;

.field public х:F


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(III)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x20

    .line 5
    .line 6
    const/4 v1, 0x5

    .line 7
    invoke-static {p1, v1, v0}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iput p1, p0, Lׅ/iq;->В:I

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    if-lez p2, :cond_0

    .line 15
    .line 16
    const/16 v0, 0x190

    .line 17
    .line 18
    invoke-static {p2, v1, v0}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p2, 0x0

    .line 24
    :goto_0
    iput p2, p0, Lׅ/iq;->B:I

    .line 25
    .line 26
    if-lez p3, :cond_1

    .line 27
    .line 28
    const/16 p2, 0x2710

    .line 29
    .line 30
    const/16 v0, 0x5dc0

    .line 31
    .line 32
    invoke-static {p3, p2, v0}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 p2, 0x0

    .line 38
    :goto_1
    iput p2, p0, Lׅ/iq;->А:I

    .line 39
    .line 40
    const/high16 p2, 0x3f800000    # 1.0f

    .line 41
    .line 42
    iput p2, p0, Lׅ/iq;->A:F

    .line 43
    .line 44
    new-array p1, p1, [Lcom/maxmpz/dsp/data/Band;

    .line 45
    .line 46
    iput-object p1, p0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 47
    .line 48
    new-instance v0, Lcom/maxmpz/dsp/data/Band;

    .line 49
    .line 50
    invoke-virtual {p0}, Lׅ/iq;->Х()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    invoke-virtual {p0}, Lׅ/iq;->X()F

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    const/4 v5, 0x0

    .line 59
    const/4 v6, 0x0

    .line 60
    const/4 v1, 0x0

    .line 61
    const-string v4, "bass"

    .line 62
    .line 63
    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, Lׅ/iq;->x:Lcom/maxmpz/dsp/data/Band;

    .line 67
    .line 68
    new-instance v1, Lcom/maxmpz/dsp/data/Band;

    .line 69
    .line 70
    invoke-virtual {p0}, Lׅ/iq;->x()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    invoke-virtual {p0}, Lׅ/iq;->y()F

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    const/4 v7, 0x0

    .line 79
    const/4 v2, 0x1

    .line 80
    const-string v5, "treble"

    .line 81
    .line 82
    invoke-direct/range {v1 .. v7}, Lcom/maxmpz/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 83
    .line 84
    .line 85
    iput-object v1, p0, Lׅ/iq;->y:Lcom/maxmpz/dsp/data/Band;

    .line 86
    .line 87
    return-void
.end method


# virtual methods
.method public final A(I)[Lcom/maxmpz/dsp/data/Band;
    .locals 12

    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    new-array v0, p1, [Lcom/maxmpz/dsp/data/Band;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, p1, :cond_2

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-eq v1, v2, :cond_0

    .line 12
    .line 13
    new-instance v3, Lcom/maxmpz/dsp/data/Band;

    .line 14
    .line 15
    const/4 v10, 0x0

    .line 16
    const/4 v11, 0x0

    .line 17
    const/4 v4, 0x2

    .line 18
    const/16 v5, 0x3e8

    .line 19
    .line 20
    const/high16 v6, 0x3fc00000    # 1.5f

    .line 21
    .line 22
    const-string v7, ""

    .line 23
    .line 24
    const/4 v8, 0x1

    .line 25
    const/4 v9, 0x1

    .line 26
    invoke-direct/range {v3 .. v11}, Lcom/maxmpz/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZII)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    iget-object v3, p0, Lׅ/iq;->y:Lcom/maxmpz/dsp/data/Band;

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    iget-object v3, p0, Lׅ/iq;->x:Lcom/maxmpz/dsp/data/Band;

    .line 34
    .line 35
    :goto_1
    aput-object v3, v0, v1

    .line 36
    .line 37
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    return-object v0
.end method

.method public final B()I
    .locals 5

    .line 1
    sget-object v0, Lcom/maxmpz/dsp/data/Band;->Н:Lׅ/sq;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 4
    .line 5
    array-length v1, v0

    .line 6
    const/high16 v2, -0x80000000

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    :goto_0
    if-ge v3, v1, :cond_0

    .line 10
    .line 11
    aget-object v4, v0, v3

    .line 12
    .line 13
    iget v4, v4, Lcom/maxmpz/dsp/data/Band;->K:I

    .line 14
    .line 15
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    add-int/lit8 v3, v3, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return v2
.end method

.method public final H(F)V
    .locals 4

    .line 1
    const/high16 v0, -0x3e400000    # -24.0f

    .line 2
    .line 3
    const/high16 v1, 0x41c00000    # 24.0f

    .line 4
    .line 5
    invoke-static {p1, v0, v1}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/high16 v0, 0x42c80000    # 100.0f

    .line 10
    .line 11
    mul-float p1, p1, v0

    .line 12
    .line 13
    iget v0, p0, Lׅ/iq;->х:F

    .line 14
    .line 15
    cmpg-float v0, p1, v0

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const/high16 v0, 0x45160000    # 2400.0f

    .line 21
    .line 22
    const/high16 v1, 0x3f000000    # 0.5f

    .line 23
    .line 24
    const/high16 v2, -0x3aea0000    # -2400.0f

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-static {p1, v2, v0, v3, v1}, Lcom/maxmpz/utils/Utils;->Р(FFFFF)F

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    const/high16 v0, 0x40000000    # 2.0f

    .line 32
    .line 33
    mul-float p1, p1, v0

    .line 34
    .line 35
    invoke-static {p1, v3, v0}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iput p1, p0, Lׅ/iq;->A:F

    .line 40
    .line 41
    invoke-static {p1}, Lׅ/za0;->A(F)F

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    iput p1, p0, Lׅ/iq;->х:F

    .line 46
    .line 47
    return-void
.end method

.method public final K()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    invoke-virtual {v3}, Lcom/maxmpz/dsp/data/Band;->Х()V

    .line 10
    .line 11
    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void
.end method

.method public X()F
    .locals 1

    .line 1
    const v0, 0x3f4ccccd    # 0.8f

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 7

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lׅ/iq;->A:F

    .line 6
    .line 7
    iget v2, p0, Lׅ/iq;->х:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/iq;->К()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    iget-object v4, p0, Lׅ/iq;->Х:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v5, p0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 16
    .line 17
    invoke-static {v5}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    new-instance v6, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v0, " [mPreamp="

    .line 30
    .line 31
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v0, ", mPreampMb="

    .line 38
    .line 39
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v0, ", mIsParametric="

    .line 46
    .line 47
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v0, ", mName="

    .line 54
    .line 55
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string v0, ", mBands="

    .line 62
    .line 63
    const-string v1, "]"

    .line 64
    .line 65
    invoke-static {v6, v0, v5, v1}, Lׅ/hw1;->О(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    return-object v0
.end method

.method public x()I
    .locals 1

    .line 1
    const/16 v0, 0x2710

    .line 2
    .line 3
    return v0
.end method

.method public y()F
    .locals 1

    .line 1
    const v0, 0x3f19999a    # 0.6f

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final А(IIIZ)[Lcom/maxmpz/dsp/data/Band;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const/16 v3, 0x20

    .line 8
    .line 9
    const/4 v4, 0x5

    .line 10
    move/from16 v5, p1

    .line 11
    .line 12
    invoke-static {v5, v4, v3}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const/4 v5, 0x0

    .line 17
    if-lez v1, :cond_0

    .line 18
    .line 19
    if-lez v2, :cond_0

    .line 20
    .line 21
    const/16 v6, 0x190

    .line 22
    .line 23
    invoke-static {v1, v4, v6}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/16 v4, 0x2710

    .line 28
    .line 29
    const/16 v6, 0x5dc0

    .line 30
    .line 31
    invoke-static {v2, v4, v6}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v1, 0x0

    .line 37
    const/4 v4, 0x0

    .line 38
    :goto_0
    add-int/lit8 v6, v3, 0x2

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    int-to-float v1, v1

    .line 45
    int-to-float v2, v4

    .line 46
    goto :goto_2

    .line 47
    :cond_1
    const/16 v1, 0xa

    .line 48
    .line 49
    if-ge v3, v1, :cond_2

    .line 50
    .line 51
    const/high16 v1, 0x42700000    # 60.0f

    .line 52
    .line 53
    const v2, 0x465ac000    # 14000.0f

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    const/16 v1, 0xc

    .line 58
    .line 59
    const/high16 v2, 0x467a0000    # 16000.0f

    .line 60
    .line 61
    if-ge v3, v1, :cond_3

    .line 62
    .line 63
    const/high16 v1, 0x41f80000    # 31.0f

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    const/16 v1, 0xf

    .line 67
    .line 68
    if-ge v3, v1, :cond_4

    .line 69
    .line 70
    const/high16 v1, 0x41ec0000    # 29.5f

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    const/16 v1, 0x18

    .line 74
    .line 75
    const/high16 v4, 0x41c80000    # 25.0f

    .line 76
    .line 77
    if-ge v3, v1, :cond_5

    .line 78
    .line 79
    :goto_1
    const/high16 v1, 0x41c80000    # 25.0f

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_5
    const/16 v1, 0x1f

    .line 83
    .line 84
    const v2, 0x469c4000    # 20000.0f

    .line 85
    .line 86
    .line 87
    if-ge v3, v1, :cond_6

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_6
    const/16 v1, 0x40

    .line 91
    .line 92
    if-ge v3, v1, :cond_7

    .line 93
    .line 94
    const v1, 0x417dfbf2

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_7
    const/high16 v1, 0x41a00000    # 20.0f

    .line 99
    .line 100
    :goto_2
    float-to-double v7, v1

    .line 101
    invoke-static {v7, v8}, Ljava/lang/Math;->log10(D)D

    .line 102
    .line 103
    .line 104
    move-result-wide v7

    .line 105
    double-to-float v1, v7

    .line 106
    float-to-double v7, v2

    .line 107
    invoke-static {v7, v8}, Ljava/lang/Math;->log10(D)D

    .line 108
    .line 109
    .line 110
    move-result-wide v7

    .line 111
    double-to-float v2, v7

    .line 112
    if-eqz p4, :cond_8

    .line 113
    .line 114
    const/4 v4, 0x0

    .line 115
    goto :goto_3

    .line 116
    :cond_8
    new-instance v4, Ljava/util/Formatter;

    .line 117
    .line 118
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    invoke-direct {v4, v7}, Ljava/util/Formatter;-><init>(Ljava/util/Locale;)V

    .line 123
    .line 124
    .line 125
    :goto_3
    int-to-float v7, v3

    .line 126
    const/high16 v8, 0x40a00000    # 5.0f

    .line 127
    .line 128
    const/high16 v9, 0x42000000    # 32.0f

    .line 129
    .line 130
    invoke-static {v7, v8, v9}, Lcom/maxmpz/utils/Utils;->H(FFF)F

    .line 131
    .line 132
    .line 133
    move-result v7

    .line 134
    const v8, 0x3f8ac3a0

    .line 135
    .line 136
    .line 137
    const v9, 0x40551eb8    # 3.33f

    .line 138
    .line 139
    .line 140
    invoke-static {v7, v8, v9}, Lcom/maxmpz/utils/Utils;->p(FFF)F

    .line 141
    .line 142
    .line 143
    move-result v13

    .line 144
    new-array v7, v6, [Lcom/maxmpz/dsp/data/Band;

    .line 145
    .line 146
    :goto_4
    if-ge v5, v6, :cond_c

    .line 147
    .line 148
    if-eqz v5, :cond_b

    .line 149
    .line 150
    const/4 v8, 0x1

    .line 151
    if-eq v5, v8, :cond_a

    .line 152
    .line 153
    add-int/lit8 v9, v5, -0x2

    .line 154
    .line 155
    int-to-float v9, v9

    .line 156
    sub-float v10, v2, v1

    .line 157
    .line 158
    mul-float v10, v10, v9

    .line 159
    .line 160
    add-int/lit8 v8, v3, -0x1

    .line 161
    .line 162
    int-to-float v8, v8

    .line 163
    div-float/2addr v10, v8

    .line 164
    add-float/2addr v10, v1

    .line 165
    float-to-double v8, v10

    .line 166
    const-wide/high16 v10, 0x4024000000000000L    # 10.0

    .line 167
    .line 168
    invoke-static {v10, v11, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 169
    .line 170
    .line 171
    move-result-wide v8

    .line 172
    double-to-float v8, v8

    .line 173
    invoke-static {v8}, Lkotlin/math/MathKt;->А(F)I

    .line 174
    .line 175
    .line 176
    move-result v12

    .line 177
    if-eqz v4, :cond_9

    .line 178
    .line 179
    invoke-static {v12, v4}, Lׅ/za0;->А(ILjava/util/Formatter;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    :goto_5
    move-object v14, v8

    .line 184
    goto :goto_6

    .line 185
    :cond_9
    const-string v8, ""

    .line 186
    .line 187
    goto :goto_5

    .line 188
    :goto_6
    new-instance v10, Lcom/maxmpz/dsp/data/Band;

    .line 189
    .line 190
    const/4 v15, 0x1

    .line 191
    const/16 v16, 0x0

    .line 192
    .line 193
    const/4 v11, 0x2

    .line 194
    invoke-direct/range {v10 .. v16}, Lcom/maxmpz/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 195
    .line 196
    .line 197
    goto :goto_7

    .line 198
    :cond_a
    iget-object v10, v0, Lׅ/iq;->y:Lcom/maxmpz/dsp/data/Band;

    .line 199
    .line 200
    goto :goto_7

    .line 201
    :cond_b
    iget-object v10, v0, Lׅ/iq;->x:Lcom/maxmpz/dsp/data/Band;

    .line 202
    .line 203
    :goto_7
    aput-object v10, v7, v5

    .line 204
    .line 205
    add-int/lit8 v5, v5, 0x1

    .line 206
    .line 207
    goto :goto_4

    .line 208
    :cond_c
    return-object v7
.end method

.method public final В(FF[I[FIZ)Z
    .locals 6

    .line 1
    invoke-virtual {p0}, Lׅ/iq;->К()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget v0, p0, Lׅ/iq;->В:I

    .line 9
    .line 10
    iget v2, p0, Lׅ/iq;->B:I

    .line 11
    .line 12
    iget v3, p0, Lׅ/iq;->А:I

    .line 13
    .line 14
    invoke-virtual {p0, v0, v2, v3, v1}, Lׅ/iq;->А(IIIZ)[Lcom/maxmpz/dsp/data/Band;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    array-length v2, v0

    .line 19
    const/4 v3, 0x0

    .line 20
    :goto_0
    if-ge v3, v2, :cond_2

    .line 21
    .line 22
    aget-object v4, v0, v3

    .line 23
    .line 24
    iget-boolean v5, v4, Lcom/maxmpz/dsp/data/Band;->A:Z

    .line 25
    .line 26
    if-eqz v5, :cond_0

    .line 27
    .line 28
    iget-boolean v5, v4, Lcom/maxmpz/dsp/data/Band;->y:Z

    .line 29
    .line 30
    if-eq v5, p6, :cond_0

    .line 31
    .line 32
    iput-boolean p6, v4, Lcom/maxmpz/dsp/data/Band;->y:Z

    .line 33
    .line 34
    invoke-virtual {v4}, Lcom/maxmpz/dsp/data/Band;->Х()V

    .line 35
    .line 36
    .line 37
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object v0, p0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 41
    .line 42
    :cond_2
    array-length p6, p4

    .line 43
    if-lez p6, :cond_3

    .line 44
    .line 45
    array-length p6, v0

    .line 46
    const/4 v2, 0x2

    .line 47
    if-le p6, v2, :cond_3

    .line 48
    .line 49
    invoke-static {p3, p4, p5, v0}, Lׅ/vp0;->v([I[FI[Lcom/maxmpz/dsp/data/Band;)Z

    .line 50
    .line 51
    .line 52
    :cond_3
    iget-object p3, p0, Lׅ/iq;->x:Lcom/maxmpz/dsp/data/Band;

    .line 53
    .line 54
    invoke-virtual {p3, p1}, Lcom/maxmpz/dsp/data/Band;->у(F)Z

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lׅ/iq;->y:Lcom/maxmpz/dsp/data/Band;

    .line 58
    .line 59
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->у(F)Z

    .line 60
    .line 61
    .line 62
    const/4 p1, 0x1

    .line 63
    invoke-virtual {p0, p1, v0}, Lׅ/iq;->Н(Z[Lcom/maxmpz/dsp/data/Band;)Z

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-nez p2, :cond_4

    .line 68
    .line 69
    return v1

    .line 70
    :cond_4
    return p1
.end method

.method public final К()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    array-length v1, v0

    .line 8
    const/4 v2, 0x2

    .line 9
    if-le v1, v2, :cond_2

    .line 10
    .line 11
    aget-object v0, v0, v2

    .line 12
    .line 13
    iget-boolean v0, v0, Lcom/maxmpz/dsp/data/Band;->х:Z

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 v0, 0x0

    .line 19
    return v0

    .line 20
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 21
    return v0
.end method

.method public final Н(Z[Lcom/maxmpz/dsp/data/Band;)Z
    .locals 8

    .line 1
    const/4 v0, 0x2

    .line 2
    array-length v1, p2

    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    add-int/2addr v1, v0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    :goto_0
    new-array v0, v1, [Lcom/maxmpz/dsp/data/Band;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    :goto_1
    const/4 v6, 0x1

    .line 18
    if-ge v3, v1, :cond_6

    .line 19
    .line 20
    if-eqz v3, :cond_4

    .line 21
    .line 22
    if-eq v3, v6, :cond_3

    .line 23
    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    add-int/lit8 v6, v3, -0x2

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_1
    move v6, v3

    .line 30
    :goto_2
    aget-object v6, p2, v6

    .line 31
    .line 32
    iget-boolean v7, v6, Lcom/maxmpz/dsp/data/Band;->х:Z

    .line 33
    .line 34
    if-eqz v7, :cond_2

    .line 35
    .line 36
    add-int/lit8 v4, v4, 0x1

    .line 37
    .line 38
    goto :goto_3

    .line 39
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 40
    .line 41
    goto :goto_3

    .line 42
    :cond_3
    iget-object v6, p0, Lׅ/iq;->y:Lcom/maxmpz/dsp/data/Band;

    .line 43
    .line 44
    if-eqz p1, :cond_5

    .line 45
    .line 46
    array-length v7, p2

    .line 47
    if-ge v3, v7, :cond_5

    .line 48
    .line 49
    aget-object v7, p2, v3

    .line 50
    .line 51
    iget v7, v7, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 52
    .line 53
    invoke-virtual {v6, v7}, Lcom/maxmpz/dsp/data/Band;->у(F)Z

    .line 54
    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_4
    iget-object v6, p0, Lׅ/iq;->x:Lcom/maxmpz/dsp/data/Band;

    .line 58
    .line 59
    if-eqz p1, :cond_5

    .line 60
    .line 61
    array-length v7, p2

    .line 62
    if-ge v3, v7, :cond_5

    .line 63
    .line 64
    aget-object v7, p2, v3

    .line 65
    .line 66
    iget v7, v7, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 67
    .line 68
    invoke-virtual {v6, v7}, Lcom/maxmpz/dsp/data/Band;->у(F)Z

    .line 69
    .line 70
    .line 71
    :cond_5
    :goto_3
    aput-object v6, v0, v3

    .line 72
    .line 73
    add-int/lit8 v3, v3, 0x1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_6
    if-eqz v4, :cond_8

    .line 77
    .line 78
    if-nez v5, :cond_7

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_7
    return v2

    .line 82
    :cond_8
    :goto_4
    iput-object v0, p0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 83
    .line 84
    return v6
.end method

.method public final Р(F)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/high16 v1, 0x40000000    # 2.0f

    .line 3
    .line 4
    invoke-static {p1, v0, v1}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iget v0, p0, Lׅ/iq;->A:F

    .line 9
    .line 10
    cmpg-float v0, p1, v0

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    iput p1, p0, Lׅ/iq;->A:F

    .line 17
    .line 18
    invoke-static {p1}, Lׅ/za0;->A(F)F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iput p1, p0, Lׅ/iq;->х:F

    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    return p1
.end method

.method public Х()I
    .locals 1

    .line 1
    const/16 v0, 0x5a

    .line 2
    .line 3
    return v0
.end method

.method public final у()Z
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x0

    .line 6
    if-le v1, v2, :cond_3

    .line 7
    .line 8
    array-length v1, v0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_2

    .line 11
    .line 12
    aget-object v4, v0, v2

    .line 13
    .line 14
    iget-boolean v5, v4, Lcom/maxmpz/dsp/data/Band;->A:Z

    .line 15
    .line 16
    if-eqz v5, :cond_1

    .line 17
    .line 18
    iget-boolean v5, v4, Lcom/maxmpz/dsp/data/Band;->х:Z

    .line 19
    .line 20
    if-eqz v5, :cond_0

    .line 21
    .line 22
    iget-boolean v4, v4, Lcom/maxmpz/dsp/data/Band;->К:Z

    .line 23
    .line 24
    if-nez v4, :cond_1

    .line 25
    .line 26
    return v3

    .line 27
    :cond_0
    iget-boolean v0, v4, Lcom/maxmpz/dsp/data/Band;->К:Z

    .line 28
    .line 29
    return v0

    .line 30
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const/4 v0, 0x1

    .line 34
    return v0

    .line 35
    :cond_3
    return v3
.end method

.method public final х(I)Lcom/maxmpz/dsp/data/Band;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/collections/ArraysKt;->р(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/maxmpz/dsp/data/Band;

    .line 8
    .line 9
    return-object p1
.end method
