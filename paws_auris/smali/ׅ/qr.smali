.class public final Lׅ/qr;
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
    sput v0, Lׅ/qr;->В:I

    .line 8
    .line 9
    return-void
.end method

.method public static X(Lׅ/pr;Lׅ/v81;)V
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
    invoke-virtual {v1, v2}, Lׅ/pw0;->В(B)V

    .line 8
    .line 9
    .line 10
    const/16 v3, 0x61

    .line 11
    .line 12
    invoke-virtual {v1, v3}, Lׅ/pw0;->В(B)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v2}, Lׅ/pw0;->В(B)V

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v1, v2}, Lׅ/pw0;->В(B)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Lׅ/pr;->К()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    iget-object v4, v0, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 27
    .line 28
    array-length v5, v4

    .line 29
    const/16 v6, 0xfff

    .line 30
    .line 31
    const/4 v7, 0x0

    .line 32
    invoke-static {v5, v7, v6}, Lcom/auris/utils/Utils;->у(III)I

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
    invoke-virtual {v1, v6}, Lׅ/pw0;->A(I)V

    .line 46
    .line 47
    .line 48
    iget v0, v0, Lׅ/pr;->х:F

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
    invoke-virtual {v1, v0}, Lׅ/pw0;->A(I)V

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
    iget-boolean v8, v6, Lcom/auris/dsp/data/Band;->х:Z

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
    iget-boolean v9, v6, Lcom/auris/dsp/data/Band;->A:Z

    .line 75
    .line 76
    invoke-virtual {v6}, Lcom/auris/dsp/data/Band;->В()I

    .line 77
    .line 78
    .line 79
    move-result v10

    .line 80
    invoke-virtual {v6}, Lcom/auris/dsp/data/Band;->A()I

    .line 81
    .line 82
    .line 83
    move-result v11

    .line 84
    iget v12, v6, Lcom/auris/dsp/data/Band;->X:F

    .line 85
    .line 86
    const/high16 v13, 0x41700000    # 15.0f

    .line 87
    .line 88
    mul-float v12, v12, v13

    .line 89
    .line 90
    invoke-virtual {v6}, Lcom/auris/dsp/data/Band;->B()I

    .line 91
    .line 92
    .line 93
    move-result v13

    .line 94
    invoke-virtual {v6}, Lcom/auris/dsp/data/Band;->А()F

    .line 95
    .line 96
    .line 97
    move-result v14

    .line 98
    iget v15, v6, Lcom/auris/dsp/data/Band;->у:I

    .line 99
    .line 100
    iget-boolean v6, v6, Lcom/auris/dsp/data/Band;->К:Z

    .line 101
    .line 102
    sget v16, Lׅ/qr;->В:I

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
    invoke-virtual {v1, v2}, Lׅ/pw0;->A(I)V

    .line 131
    .line 132
    .line 133
    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    invoke-virtual {v1, v2}, Lׅ/pw0;->A(I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1, v13}, Lׅ/pw0;->A(I)V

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
    invoke-virtual {v1, v2}, Lׅ/pw0;->A(I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1, v15}, Lׅ/pw0;->A(I)V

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
.method public final A(Lׅ/v81;IIZ)[Lcom/auris/dsp/data/Band;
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
    new-instance v9, Lcom/auris/dsp/data/Band;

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
    invoke-direct/range {v9 .. v15}, Lcom/auris/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1, v4, v9}, Lׅ/qr;->А(Lׅ/v81;ILcom/auris/dsp/data/Band;)I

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
    new-instance v15, Lcom/auris/dsp/data/Band;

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
    invoke-direct/range {v15 .. v21}, Lcom/auris/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1, v4, v15}, Lׅ/qr;->А(Lׅ/v81;ILcom/auris/dsp/data/Band;)I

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
    new-array v1, v5, [Lcom/auris/dsp/data/Band;

    .line 88
    .line 89
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    check-cast v1, [Lcom/auris/dsp/data/Band;

    .line 94
    .line 95
    return-object v1
.end method

.method public final B(Lׅ/v81;)Z
    .locals 5

    .line 1
    iget v0, p1, Lׅ/pw0;->B:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x0

    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, Lׅ/pw0;->В:[B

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

.method public final А(Lׅ/v81;ILcom/auris/dsp/data/Band;)I
    .locals 9

    .line 1
    add-int/lit8 v0, p2, 0x4

    .line 2
    .line 3
    add-int/lit8 v1, p2, 0x8

    .line 4
    .line 5
    add-int/lit8 v2, p2, 0xc

    .line 6
    .line 7
    iget v3, p1, Lׅ/pw0;->B:I

    .line 8
    .line 9
    if-le v2, v3, :cond_0

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_0
    invoke-virtual {p1, p2}, Lׅ/pw0;->Х(I)I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    and-int/lit16 v4, v3, 0x2000

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x1

    .line 20
    if-eqz v4, :cond_1

    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v4, 0x0

    .line 25
    :goto_0
    and-int/lit16 v7, v3, 0x1000

    .line 26
    .line 27
    if-eqz v7, :cond_2

    .line 28
    .line 29
    const/4 v7, 0x1

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    const/4 v7, 0x0

    .line 32
    :goto_1
    iget-boolean v8, p3, Lcom/auris/dsp/data/Band;->A:Z

    .line 33
    .line 34
    if-eq v7, v8, :cond_3

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_3
    if-eqz v7, :cond_4

    .line 38
    .line 39
    iget-boolean v7, p3, Lcom/auris/dsp/data/Band;->х:Z

    .line 40
    .line 41
    if-eq v4, v7, :cond_4

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_4
    and-int/lit16 v7, v3, 0xff

    .line 45
    .line 46
    invoke-virtual {p3, v7}, Lcom/auris/dsp/data/Band;->Р(I)Z

    .line 47
    .line 48
    .line 49
    and-int/lit16 v7, v3, 0xf00

    .line 50
    .line 51
    sget v8, Lׅ/qr;->В:I

    .line 52
    .line 53
    shr-int/2addr v7, v8

    .line 54
    invoke-virtual {p3, v7}, Lcom/auris/dsp/data/Band;->х(I)Z

    .line 55
    .line 56
    .line 57
    and-int/lit16 v3, v3, 0x4000

    .line 58
    .line 59
    if-eqz v3, :cond_5

    .line 60
    .line 61
    const/4 v5, 0x1

    .line 62
    :cond_5
    invoke-virtual {p3, v5}, Lcom/auris/dsp/data/Band;->К(Z)Z

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v0}, Lׅ/pw0;->Х(I)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    invoke-virtual {p3, v0}, Lcom/auris/dsp/data/Band;->y(F)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v1}, Lׅ/pw0;->Х(I)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    invoke-virtual {p3, v0}, Lcom/auris/dsp/data/Band;->x(I)Z

    .line 81
    .line 82
    .line 83
    if-eqz v4, :cond_8

    .line 84
    .line 85
    add-int/lit8 v0, p2, 0x10

    .line 86
    .line 87
    add-int/lit8 p2, p2, 0x14

    .line 88
    .line 89
    iget v1, p1, Lׅ/pw0;->B:I

    .line 90
    .line 91
    if-le p2, v1, :cond_6

    .line 92
    .line 93
    :goto_2
    const/4 p1, -0x1

    .line 94
    return p1

    .line 95
    :cond_6
    invoke-virtual {p1, v2}, Lׅ/pw0;->Х(I)I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    invoke-virtual {p3, v1}, Lcom/auris/dsp/data/Band;->Н(F)Z

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v0}, Lׅ/pw0;->Х(I)I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    iget v0, p3, Lcom/auris/dsp/data/Band;->у:I

    .line 111
    .line 112
    if-eq v0, p1, :cond_7

    .line 113
    .line 114
    iput p1, p3, Lcom/auris/dsp/data/Band;->у:I

    .line 115
    .line 116
    :cond_7
    return p2

    .line 117
    :cond_8
    return v2
.end method

.method public final В(Lׅ/v81;)I
    .locals 2

    .line 1
    iget v0, p1, Lׅ/pw0;->B:I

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
    invoke-virtual {p1, v0}, Lׅ/pw0;->Х(I)I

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

.method public final Х(Lׅ/pr;)Lׅ/v81;
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Lׅ/v81;

    .line 2
    .line 3
    const/16 v1, 0x400

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/pw0;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0}, Lׅ/qr;->X(Lׅ/pr;Lׅ/v81;)V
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

.method public final х(Lׅ/v81;)Lׅ/pr;
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lׅ/qr;->B(Lׅ/v81;)Z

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
    invoke-virtual {p0, p1}, Lׅ/qr;->В(Lׅ/v81;)I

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
    invoke-virtual {p0, p1, v3, v0, v1}, Lׅ/qr;->A(Lׅ/v81;IIZ)[Lcom/auris/dsp/data/Band;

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
    invoke-static {v2, v0}, Lׅ/lc0;->y(Z[Lcom/auris/dsp/data/Band;)Lׅ/pr;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget v1, p1, Lׅ/pw0;->B:I

    .line 36
    .line 37
    const/16 v2, 0x8

    .line 38
    .line 39
    if-lt v1, v2, :cond_3

    .line 40
    .line 41
    invoke-virtual {p1, v2}, Lׅ/pw0;->Х(I)I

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
    invoke-virtual {v0, p1}, Lׅ/pr;->H(F)V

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
