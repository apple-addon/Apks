.class public final Lׅ/jq;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final В:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0xf00

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->numberOfTrailingZeros(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sput v0, Lׅ/jq;->В:I

    .line 8
    .line 9
    return-void
.end method

.method public static X(Lׅ/iq;Lׅ/r71;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/16 v2, 0x50

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Lׅ/iv0;->В(B)V

    .line 8
    .line 9
    .line 10
    const/16 v3, 0x61

    .line 11
    .line 12
    invoke-virtual {v1, v3}, Lׅ/iv0;->В(B)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v2}, Lׅ/iv0;->В(B)V

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v1, v2}, Lׅ/iv0;->В(B)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Lׅ/iq;->К()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    iget-object v4, v0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 27
    .line 28
    array-length v5, v4

    .line 29
    const/16 v6, 0xfff

    .line 30
    .line 31
    const/4 v7, 0x0

    .line 32
    invoke-static {v5, v7, v6}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    const/high16 v6, 0x10000

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v6, 0x0

    .line 42
    :goto_0
    and-int/lit16 v8, v5, 0xfff

    .line 43
    .line 44
    or-int/2addr v6, v8

    .line 45
    invoke-virtual {v1, v6}, Lׅ/iv0;->A(I)V

    .line 46
    .line 47
    .line 48
    iget v0, v0, Lׅ/iq;->х:F

    .line 49
    .line 50
    const/high16 v6, 0x42c80000    # 100.0f

    .line 51
    .line 52
    div-float/2addr v0, v6

    .line 53
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    invoke-virtual {v1, v0}, Lׅ/iv0;->A(I)V

    .line 58
    .line 59
    .line 60
    const/4 v0, 0x0

    .line 61
    :goto_1
    if-ge v0, v5, :cond_6

    .line 62
    .line 63
    aget-object v6, v4, v0

    .line 64
    .line 65
    iget-boolean v8, v6, Lcom/maxmpz/dsp/data/Band;->х:Z

    .line 66
    .line 67
    if-eqz v8, :cond_1

    .line 68
    .line 69
    if-eqz v3, :cond_1

    .line 70
    .line 71
    const/4 v8, 0x1

    .line 72
    goto :goto_2

    .line 73
    :cond_1
    const/4 v8, 0x0

    .line 74
    :goto_2
    iget-boolean v9, v6, Lcom/maxmpz/dsp/data/Band;->A:Z

    .line 75
    .line 76
    invoke-virtual {v6}, Lcom/maxmpz/dsp/data/Band;->В()I

    .line 77
    .line 78
    .line 79
    move-result v10

    .line 80
    invoke-virtual {v6}, Lcom/maxmpz/dsp/data/Band;->A()I

    .line 81
    .line 82
    .line 83
    move-result v11

    .line 84
    iget v12, v6, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 85
    .line 86
    const/high16 v13, 0x41700000    # 15.0f

    .line 87
    .line 88
    mul-float v12, v12, v13

    .line 89
    .line 90
    invoke-virtual {v6}, Lcom/maxmpz/dsp/data/Band;->B()I

    .line 91
    .line 92
    .line 93
    move-result v13

    .line 94
    invoke-virtual {v6}, Lcom/maxmpz/dsp/data/Band;->А()F

    .line 95
    .line 96
    .line 97
    move-result v14

    .line 98
    iget v15, v6, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 99
    .line 100
    iget-boolean v6, v6, Lcom/maxmpz/dsp/data/Band;->К:Z

    .line 101
    .line 102
    sget v16, Lׅ/jq;->В:I

    .line 103
    .line 104
    shl-int v10, v10, v16

    .line 105
    .line 106
    and-int/lit16 v10, v10, 0xf00

    .line 107
    .line 108
    if-eqz v9, :cond_3

    .line 109
    .line 110
    or-int/lit16 v2, v10, 0x1000

    .line 111
    .line 112
    if-eqz v8, :cond_2

    .line 113
    .line 114
    or-int/lit16 v10, v10, 0x3000

    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_2
    move v10, v2

    .line 118
    :cond_3
    :goto_3
    if-eqz v6, :cond_4

    .line 119
    .line 120
    or-int/lit16 v10, v10, 0x4000

    .line 121
    .line 122
    :cond_4
    const/16 v2, 0xff

    .line 123
    .line 124
    invoke-static {v11, v2}, Ljava/lang/Math;->min(II)I

    .line 125
    .line 126
    .line 127
    move-result v6

    .line 128
    and-int/2addr v2, v6

    .line 129
    or-int/2addr v2, v10

    .line 130
    invoke-virtual {v1, v2}, Lׅ/iv0;->A(I)V

    .line 131
    .line 132
    .line 133
    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    invoke-virtual {v1, v2}, Lׅ/iv0;->A(I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1, v13}, Lׅ/iv0;->A(I)V

    .line 141
    .line 142
    .line 143
    if-eqz v9, :cond_5

    .line 144
    .line 145
    if-eqz v8, :cond_5

    .line 146
    .line 147
    invoke-static {v14}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    invoke-virtual {v1, v2}, Lׅ/iv0;->A(I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1, v15}, Lׅ/iv0;->A(I)V

    .line 155
    .line 156
    .line 157
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 158
    .line 159
    const/4 v2, 0x1

    .line 160
    goto :goto_1

    .line 161
    :cond_6
    return-void
.end method


# virtual methods
.method public final A(Lׅ/r71;IIZ)[Lcom/maxmpz/dsp/data/Band;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    and-int/lit16 v2, v2, 0xfff

    .line 8
    .line 9
    move/from16 v3, p2

    .line 10
    .line 11
    invoke-static {v3, v2}, Ljava/lang/Math;->min(II)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    new-instance v3, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    const/16 v4, 0xc

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    :goto_0
    const/4 v7, -0x1

    .line 25
    const/4 v8, 0x2

    .line 26
    if-ge v6, v8, :cond_1

    .line 27
    .line 28
    new-instance v9, Lcom/maxmpz/dsp/data/Band;

    .line 29
    .line 30
    const-string v13, ""

    .line 31
    .line 32
    const/4 v14, 0x0

    .line 33
    const/4 v10, 0x0

    .line 34
    const/4 v11, 0x0

    .line 35
    const/4 v12, 0x0

    .line 36
    move/from16 v15, p4

    .line 37
    .line 38
    invoke-direct/range {v9 .. v15}, Lcom/maxmpz/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1, v4, v9}, Lׅ/jq;->А(Lׅ/r71;ILcom/maxmpz/dsp/data/Band;)I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-ne v4, v7, :cond_0

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_0
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    add-int/lit8 v6, v6, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    :goto_1
    if-ge v8, v2, :cond_3

    .line 55
    .line 56
    new-instance v15, Lcom/maxmpz/dsp/data/Band;

    .line 57
    .line 58
    const-string v19, ""

    .line 59
    .line 60
    const/16 v20, 0x1

    .line 61
    .line 62
    const/16 v16, 0x0

    .line 63
    .line 64
    const/16 v17, 0x0

    .line 65
    .line 66
    const/16 v18, 0x0

    .line 67
    .line 68
    move/from16 v21, p4

    .line 69
    .line 70
    invoke-direct/range {v15 .. v21}, Lcom/maxmpz/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1, v4, v15}, Lׅ/jq;->А(Lׅ/r71;ILcom/maxmpz/dsp/data/Band;)I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    if-ne v4, v7, :cond_2

    .line 78
    .line 79
    :goto_2
    const/4 v1, 0x0

    .line 80
    return-object v1

    .line 81
    :cond_2
    invoke-virtual {v3, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    add-int/lit8 v8, v8, 0x1

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    new-array v1, v5, [Lcom/maxmpz/dsp/data/Band;

    .line 88
    .line 89
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    check-cast v1, [Lcom/maxmpz/dsp/data/Band;

    .line 94
    .line 95
    return-object v1
.end method

.method public final B(Lׅ/r71;)Z
    .locals 5

    .line 1
    iget v0, p1, Lׅ/iv0;->B:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x0

    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, Lׅ/iv0;->В:[B

    .line 8
    .line 9
    aget-byte v0, p1, v2

    .line 10
    .line 11
    const/16 v1, 0x50

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    aget-byte v3, p1, v0

    .line 17
    .line 18
    const/16 v4, 0x61

    .line 19
    .line 20
    if-ne v3, v4, :cond_0

    .line 21
    .line 22
    const/4 v3, 0x2

    .line 23
    aget-byte v3, p1, v3

    .line 24
    .line 25
    if-ne v3, v1, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x3

    .line 28
    aget-byte p1, p1, v1

    .line 29
    .line 30
    if-ne p1, v0, :cond_0

    .line 31
    .line 32
    return v0

    .line 33
    :cond_0
    return v2
.end method

.method public final А(Lׅ/r71;ILcom/maxmpz/dsp/data/Band;)I
    .locals 7

    .line 1
    add-int/lit8 v0, p2, 0xc

    .line 2
    .line 3
    iget v1, p1, Lׅ/iv0;->B:I

    .line 4
    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    invoke-virtual {p1, p2}, Lׅ/iv0;->Х(I)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    and-int/lit16 v2, v1, 0x2000

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x1

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v2, 0x0

    .line 21
    :goto_0
    and-int/lit16 v5, v1, 0x1000

    .line 22
    .line 23
    if-eqz v5, :cond_2

    .line 24
    .line 25
    const/4 v5, 0x1

    .line 26
    goto :goto_1

    .line 27
    :cond_2
    const/4 v5, 0x0

    .line 28
    :goto_1
    iget-boolean v6, p3, Lcom/maxmpz/dsp/data/Band;->A:Z

    .line 29
    .line 30
    if-eq v5, v6, :cond_3

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_3
    if-eqz v5, :cond_4

    .line 34
    .line 35
    iget-boolean v5, p3, Lcom/maxmpz/dsp/data/Band;->х:Z

    .line 36
    .line 37
    if-eq v2, v5, :cond_4

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_4
    and-int/lit16 v5, v1, 0xff

    .line 41
    .line 42
    invoke-virtual {p3, v5}, Lcom/maxmpz/dsp/data/Band;->Р(I)Z

    .line 43
    .line 44
    .line 45
    and-int/lit16 v5, v1, 0xf00

    .line 46
    .line 47
    sget v6, Lׅ/jq;->В:I

    .line 48
    .line 49
    shr-int/2addr v5, v6

    .line 50
    invoke-virtual {p3, v5}, Lcom/maxmpz/dsp/data/Band;->х(I)Z

    .line 51
    .line 52
    .line 53
    and-int/lit16 v1, v1, 0x4000

    .line 54
    .line 55
    if-eqz v1, :cond_5

    .line 56
    .line 57
    const/4 v3, 0x1

    .line 58
    :cond_5
    invoke-virtual {p3, v3}, Lcom/maxmpz/dsp/data/Band;->К(Z)Z

    .line 59
    .line 60
    .line 61
    add-int/lit8 v1, p2, 0x4

    .line 62
    .line 63
    invoke-virtual {p1, v1}, Lׅ/iv0;->Х(I)I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    invoke-virtual {p3, v1}, Lcom/maxmpz/dsp/data/Band;->y(F)V

    .line 72
    .line 73
    .line 74
    add-int/lit8 v1, p2, 0x8

    .line 75
    .line 76
    invoke-virtual {p1, v1}, Lׅ/iv0;->Х(I)I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    invoke-virtual {p3, v1}, Lcom/maxmpz/dsp/data/Band;->x(I)Z

    .line 81
    .line 82
    .line 83
    if-eqz v2, :cond_8

    .line 84
    .line 85
    add-int/lit8 v1, p2, 0x14

    .line 86
    .line 87
    iget v2, p1, Lׅ/iv0;->B:I

    .line 88
    .line 89
    if-le v1, v2, :cond_6

    .line 90
    .line 91
    :goto_2
    const/4 p1, -0x1

    .line 92
    return p1

    .line 93
    :cond_6
    invoke-virtual {p1, v0}, Lׅ/iv0;->Х(I)I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    invoke-virtual {p3, v0}, Lcom/maxmpz/dsp/data/Band;->Н(F)Z

    .line 102
    .line 103
    .line 104
    add-int/lit8 p2, p2, 0x10

    .line 105
    .line 106
    invoke-virtual {p1, p2}, Lׅ/iv0;->Х(I)I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    iget p2, p3, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 111
    .line 112
    if-eq p2, p1, :cond_7

    .line 113
    .line 114
    iput p1, p3, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 115
    .line 116
    :cond_7
    return v1

    .line 117
    :cond_8
    return v0
.end method

.method public final В(Lׅ/r71;)I
    .locals 2

    .line 1
    iget v0, p1, Lׅ/iv0;->B:I

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    invoke-virtual {p1, v0}, Lׅ/iv0;->Х(I)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    .line 15
    const-string v0, "Failed requirement."

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public final Х(Lׅ/iq;)Lׅ/r71;
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Lׅ/r71;

    .line 2
    .line 3
    const/16 v1, 0x400

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/iv0;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0}, Lׅ/jq;->X(Lׅ/iq;Lׅ/r71;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    return-object v0

    .line 12
    :catch_0
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method

.method public final х(Lׅ/r71;)Lׅ/iq;
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lׅ/jq;->B(Lׅ/r71;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lׅ/jq;->В(Lׅ/r71;)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/high16 v1, 0x10000

    .line 13
    .line 14
    and-int/2addr v1, v0

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v1, 0x0

    .line 21
    :goto_0
    const/16 v3, 0x42

    .line 22
    .line 23
    invoke-virtual {p0, p1, v3, v0, v1}, Lׅ/jq;->A(Lׅ/r71;IIZ)[Lcom/maxmpz/dsp/data/Band;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    :goto_1
    const/4 p1, 0x0

    .line 30
    return-object p1

    .line 31
    :cond_2
    invoke-static {v2, v0}, Lׅ/za0;->Х(Z[Lcom/maxmpz/dsp/data/Band;)Lׅ/iq;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget v1, p1, Lׅ/iv0;->B:I

    .line 36
    .line 37
    const/16 v2, 0x8

    .line 38
    .line 39
    if-lt v1, v2, :cond_3

    .line 40
    .line 41
    invoke-virtual {p1, v2}, Lׅ/iv0;->Х(I)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    invoke-virtual {v0, p1}, Lׅ/iq;->H(F)V

    .line 50
    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 54
    .line 55
    const-string v0, "Failed requirement."

    .line 56
    .line 57
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p1
.end method
