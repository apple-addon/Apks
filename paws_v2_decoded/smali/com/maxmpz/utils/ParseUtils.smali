.class public abstract Lcom/maxmpz/utils/ParseUtils;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static A(Ljava/lang/String;IIII[I)I
    .locals 9

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto/16 :goto_4

    .line 4
    .line 5
    :cond_0
    const/4 v0, 0x2

    .line 6
    if-ge p3, v0, :cond_1

    .line 7
    .line 8
    goto/16 :goto_4

    .line 9
    .line 10
    :cond_1
    const/16 v0, 0x24

    .line 11
    .line 12
    if-le p3, v0, :cond_2

    .line 13
    .line 14
    goto/16 :goto_4

    .line 15
    .line 16
    :cond_2
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-ltz p1, :cond_10

    .line 21
    .line 22
    if-lt p1, v0, :cond_3

    .line 23
    .line 24
    goto/16 :goto_4

    .line 25
    .line 26
    :cond_3
    if-gez p2, :cond_4

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_4
    add-int v1, p1, p2

    .line 30
    .line 31
    if-le v1, v0, :cond_5

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_5
    move v0, v1

    .line 35
    :goto_0
    if-ge p1, v0, :cond_10

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/16 v2, 0x30

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    const v4, -0x7fffffff

    .line 45
    .line 46
    .line 47
    if-ge v1, v2, :cond_8

    .line 48
    .line 49
    const/16 v2, 0x2d

    .line 50
    .line 51
    if-ne v1, v2, :cond_6

    .line 52
    .line 53
    const/4 v1, 0x1

    .line 54
    const/high16 v4, -0x80000000

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_6
    const/16 v2, 0x2b

    .line 58
    .line 59
    if-eq v1, v2, :cond_7

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_7
    const/4 v1, 0x0

    .line 63
    :goto_1
    add-int/lit8 p1, p1, 0x1

    .line 64
    .line 65
    if-ne v0, p1, :cond_9

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_8
    const/4 v1, 0x0

    .line 69
    :cond_9
    div-int v2, v4, p3

    .line 70
    .line 71
    move v5, p1

    .line 72
    const/4 v6, 0x0

    .line 73
    :goto_2
    if-ge v5, v0, :cond_d

    .line 74
    .line 75
    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    invoke-static {v7, p3}, Ljava/lang/Character;->digit(CI)I

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    if-gez v7, :cond_a

    .line 84
    .line 85
    if-gez p2, :cond_10

    .line 86
    .line 87
    if-le v5, p1, :cond_10

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_a
    if-ge v6, v2, :cond_b

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_b
    mul-int v6, v6, p3

    .line 94
    .line 95
    add-int v8, v4, v7

    .line 96
    .line 97
    if-ge v6, v8, :cond_c

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_c
    sub-int/2addr v6, v7

    .line 101
    add-int/lit8 v5, v5, 0x1

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_d
    :goto_3
    if-eqz p5, :cond_e

    .line 105
    .line 106
    array-length p0, p5

    .line 107
    if-lez p0, :cond_e

    .line 108
    .line 109
    aput v5, p5, v3

    .line 110
    .line 111
    :cond_e
    if-eqz v1, :cond_f

    .line 112
    .line 113
    return v6

    .line 114
    :cond_f
    neg-int p0, v6

    .line 115
    return p0

    .line 116
    :cond_10
    :goto_4
    return p4
.end method

.method public static B(ILjava/lang/String;)I
    .locals 10

    .line 1
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_9

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-ge v0, v1, :cond_0

    .line 13
    .line 14
    goto/16 :goto_1

    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/16 v3, 0x23

    .line 22
    .line 23
    if-eq v2, v3, :cond_1

    .line 24
    .line 25
    goto/16 :goto_1

    .line 26
    .line 27
    :cond_1
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    const/16 v3, 0x2d

    .line 32
    .line 33
    if-eq v2, v3, :cond_9

    .line 34
    .line 35
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    const/16 v2, 0x2b

    .line 40
    .line 41
    if-ne v1, v2, :cond_2

    .line 42
    .line 43
    goto/16 :goto_1

    .line 44
    .line 45
    :cond_2
    const-wide v7, 0x7fffffffffffffffL

    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    const/4 v9, 0x0

    .line 51
    const/4 v4, 0x1

    .line 52
    const/4 v5, -0x1

    .line 53
    const/16 v6, 0x10

    .line 54
    .line 55
    move-object v3, p1

    .line 56
    invoke-static/range {v3 .. v9}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 57
    .line 58
    .line 59
    move-result-wide v1

    .line 60
    const-wide/16 v4, 0x0

    .line 61
    .line 62
    cmp-long p1, v1, v4

    .line 63
    .line 64
    if-nez p1, :cond_3

    .line 65
    .line 66
    return v0

    .line 67
    :cond_3
    const-wide v4, 0x7fffffffffffffffL

    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    cmp-long v0, v1, v4

    .line 73
    .line 74
    if-nez v0, :cond_4

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_4
    const-wide v4, 0xffffffffL

    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    cmp-long v0, v1, v4

    .line 83
    .line 84
    if-gtz v0, :cond_9

    .line 85
    .line 86
    if-gez p1, :cond_5

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_5
    long-to-int p1, v1

    .line 90
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    const/high16 v1, -0x1000000

    .line 95
    .line 96
    const/4 v2, 0x4

    .line 97
    if-ne v0, v2, :cond_6

    .line 98
    .line 99
    shr-int/lit8 p0, p1, 0x8

    .line 100
    .line 101
    and-int/lit8 p0, p0, 0xf

    .line 102
    .line 103
    shr-int/lit8 v0, p1, 0x4

    .line 104
    .line 105
    and-int/lit8 v0, v0, 0xf

    .line 106
    .line 107
    and-int/lit8 p1, p1, 0xf

    .line 108
    .line 109
    shl-int/lit8 v2, p0, 0x4

    .line 110
    .line 111
    or-int/2addr p0, v2

    .line 112
    shl-int/lit8 v2, v0, 0x4

    .line 113
    .line 114
    or-int/2addr v0, v2

    .line 115
    shl-int/lit8 v2, p1, 0x4

    .line 116
    .line 117
    or-int/2addr p1, v2

    .line 118
    shl-int/lit8 p0, p0, 0x10

    .line 119
    .line 120
    or-int/2addr p0, v1

    .line 121
    shl-int/lit8 v0, v0, 0x8

    .line 122
    .line 123
    :goto_0
    or-int/2addr p0, v0

    .line 124
    or-int/2addr p0, p1

    .line 125
    return p0

    .line 126
    :cond_6
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    const/4 v2, 0x5

    .line 131
    if-ne v0, v2, :cond_7

    .line 132
    .line 133
    shr-int/lit8 p0, p1, 0xc

    .line 134
    .line 135
    and-int/lit8 p0, p0, 0xf

    .line 136
    .line 137
    shr-int/lit8 v0, p1, 0x8

    .line 138
    .line 139
    and-int/lit8 v0, v0, 0xf

    .line 140
    .line 141
    shr-int/lit8 v1, p1, 0x4

    .line 142
    .line 143
    and-int/lit8 v1, v1, 0xf

    .line 144
    .line 145
    and-int/lit8 p1, p1, 0xf

    .line 146
    .line 147
    shl-int/lit8 v2, p0, 0x4

    .line 148
    .line 149
    or-int/2addr p0, v2

    .line 150
    shl-int/lit8 v2, v0, 0x4

    .line 151
    .line 152
    or-int/2addr v0, v2

    .line 153
    shl-int/lit8 v2, v1, 0x4

    .line 154
    .line 155
    or-int/2addr v1, v2

    .line 156
    shl-int/lit8 v2, p1, 0x4

    .line 157
    .line 158
    or-int/2addr p1, v2

    .line 159
    shl-int/lit8 p0, p0, 0x18

    .line 160
    .line 161
    shl-int/lit8 v0, v0, 0x10

    .line 162
    .line 163
    or-int/2addr p0, v0

    .line 164
    shl-int/lit8 v0, v1, 0x8

    .line 165
    .line 166
    goto :goto_0

    .line 167
    :cond_7
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    const/4 v2, 0x7

    .line 172
    if-ne v0, v2, :cond_8

    .line 173
    .line 174
    or-int p0, p1, v1

    .line 175
    .line 176
    return p0

    .line 177
    :cond_8
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    const/16 v1, 0x9

    .line 182
    .line 183
    if-ne v0, v1, :cond_9

    .line 184
    .line 185
    return p1

    .line 186
    :cond_9
    :goto_1
    return p0
.end method

.method public static X(ILjava/lang/String;)I
    .locals 2

    .line 1
    if-gez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    :goto_0
    if-ge p0, v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p1, p0}, Ljava/lang/String;->charAt(I)C

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-static {v1}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    add-int/lit8 p0, p0, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return p0
.end method

.method public static parseInt(Ljava/lang/String;IIII)I
    .locals 6

    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    invoke-static/range {v0 .. v5}, Lcom/maxmpz/utils/ParseUtils;->A(Ljava/lang/String;IIII[I)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static А(Ljava/lang/String;IID[I)D
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p5

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_c

    .line 8
    .line 9
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-gez p2, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    add-int v3, p1, p2

    .line 17
    .line 18
    if-le v3, v2, :cond_2

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_2
    move v2, v3

    .line 22
    :goto_0
    sub-int v2, v2, p1

    .line 23
    .line 24
    if-nez v2, :cond_3

    .line 25
    .line 26
    goto/16 :goto_c

    .line 27
    .line 28
    :cond_3
    invoke-virtual/range {p0 .. p1}, Ljava/lang/String;->charAt(I)C

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    const/16 v4, 0x2d

    .line 33
    .line 34
    const/16 v5, 0x2b

    .line 35
    .line 36
    if-ne v3, v5, :cond_4

    .line 37
    .line 38
    add-int/lit8 v3, p1, 0x1

    .line 39
    .line 40
    add-int/lit8 v2, v2, -0x1

    .line 41
    .line 42
    :goto_1
    const/4 v8, 0x1

    .line 43
    goto :goto_2

    .line 44
    :cond_4
    if-ne v3, v4, :cond_5

    .line 45
    .line 46
    add-int/lit8 v3, p1, 0x1

    .line 47
    .line 48
    add-int/lit8 v2, v2, -0x1

    .line 49
    .line 50
    const/4 v8, 0x0

    .line 51
    goto :goto_2

    .line 52
    :cond_5
    move/from16 v3, p1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :goto_2
    const/4 v9, 0x3

    .line 56
    const/16 v10, 0x4e

    .line 57
    .line 58
    const/16 v11, 0x6e

    .line 59
    .line 60
    if-lt v2, v9, :cond_9

    .line 61
    .line 62
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 63
    .line 64
    .line 65
    move-result v12

    .line 66
    if-eq v12, v11, :cond_6

    .line 67
    .line 68
    if-ne v12, v10, :cond_9

    .line 69
    .line 70
    :cond_6
    add-int/lit8 v12, v3, 0x1

    .line 71
    .line 72
    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    .line 73
    .line 74
    .line 75
    move-result v12

    .line 76
    const/16 v13, 0x61

    .line 77
    .line 78
    if-eq v12, v13, :cond_7

    .line 79
    .line 80
    const/16 v13, 0x41

    .line 81
    .line 82
    if-ne v12, v13, :cond_9

    .line 83
    .line 84
    :cond_7
    add-int/lit8 v12, v3, 0x2

    .line 85
    .line 86
    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    .line 87
    .line 88
    .line 89
    move-result v12

    .line 90
    if-eq v12, v11, :cond_8

    .line 91
    .line 92
    if-ne v12, v10, :cond_9

    .line 93
    .line 94
    :cond_8
    const-wide/high16 v4, 0x7ff8000000000000L    # Double.NaN

    .line 95
    .line 96
    const/16 v16, 0x0

    .line 97
    .line 98
    goto/16 :goto_d

    .line 99
    .line 100
    :cond_9
    const/16 v12, 0x8

    .line 101
    .line 102
    const/16 v15, 0x46

    .line 103
    .line 104
    const/16 v16, 0x0

    .line 105
    .line 106
    const/16 v6, 0x66

    .line 107
    .line 108
    const/16 v7, 0x49

    .line 109
    .line 110
    const/16 v13, 0x69

    .line 111
    .line 112
    if-lt v2, v12, :cond_12

    .line 113
    .line 114
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 115
    .line 116
    .line 117
    move-result v12

    .line 118
    if-eq v12, v13, :cond_a

    .line 119
    .line 120
    if-ne v12, v7, :cond_12

    .line 121
    .line 122
    :cond_a
    add-int/lit8 v12, v3, 0x1

    .line 123
    .line 124
    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    .line 125
    .line 126
    .line 127
    move-result v12

    .line 128
    if-eq v12, v11, :cond_b

    .line 129
    .line 130
    if-ne v12, v10, :cond_12

    .line 131
    .line 132
    :cond_b
    add-int/lit8 v12, v3, 0x2

    .line 133
    .line 134
    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    .line 135
    .line 136
    .line 137
    move-result v12

    .line 138
    if-eq v12, v6, :cond_c

    .line 139
    .line 140
    if-ne v12, v15, :cond_12

    .line 141
    .line 142
    :cond_c
    add-int/lit8 v12, v3, 0x3

    .line 143
    .line 144
    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    .line 145
    .line 146
    .line 147
    move-result v12

    .line 148
    if-eq v12, v13, :cond_d

    .line 149
    .line 150
    if-ne v12, v7, :cond_12

    .line 151
    .line 152
    :cond_d
    add-int/lit8 v12, v3, 0x4

    .line 153
    .line 154
    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    .line 155
    .line 156
    .line 157
    move-result v12

    .line 158
    if-eq v12, v11, :cond_e

    .line 159
    .line 160
    if-ne v12, v10, :cond_12

    .line 161
    .line 162
    :cond_e
    add-int/lit8 v12, v3, 0x5

    .line 163
    .line 164
    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    .line 165
    .line 166
    .line 167
    move-result v12

    .line 168
    if-eq v12, v13, :cond_f

    .line 169
    .line 170
    if-ne v12, v7, :cond_12

    .line 171
    .line 172
    :cond_f
    add-int/lit8 v12, v3, 0x6

    .line 173
    .line 174
    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    .line 175
    .line 176
    .line 177
    move-result v12

    .line 178
    const/16 v14, 0x74

    .line 179
    .line 180
    if-eq v12, v14, :cond_10

    .line 181
    .line 182
    const/16 v14, 0x54

    .line 183
    .line 184
    if-ne v12, v14, :cond_12

    .line 185
    .line 186
    :cond_10
    add-int/lit8 v12, v3, 0x7

    .line 187
    .line 188
    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    .line 189
    .line 190
    .line 191
    move-result v12

    .line 192
    const/16 v14, 0x79

    .line 193
    .line 194
    if-eq v12, v14, :cond_11

    .line 195
    .line 196
    const/16 v14, 0x59

    .line 197
    .line 198
    if-ne v12, v14, :cond_12

    .line 199
    .line 200
    :cond_11
    :goto_3
    const-wide/high16 v4, 0x7ff0000000000000L    # Double.POSITIVE_INFINITY

    .line 201
    .line 202
    goto/16 :goto_d

    .line 203
    .line 204
    :cond_12
    if-lt v2, v9, :cond_15

    .line 205
    .line 206
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 207
    .line 208
    .line 209
    move-result v9

    .line 210
    if-eq v9, v13, :cond_13

    .line 211
    .line 212
    if-ne v9, v7, :cond_15

    .line 213
    .line 214
    :cond_13
    add-int/lit8 v7, v3, 0x1

    .line 215
    .line 216
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    .line 217
    .line 218
    .line 219
    move-result v7

    .line 220
    if-eq v7, v11, :cond_14

    .line 221
    .line 222
    if-ne v7, v10, :cond_15

    .line 223
    .line 224
    :cond_14
    add-int/lit8 v7, v3, 0x2

    .line 225
    .line 226
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    .line 227
    .line 228
    .line 229
    move-result v7

    .line 230
    if-eq v7, v6, :cond_11

    .line 231
    .line 232
    if-ne v7, v15, :cond_15

    .line 233
    .line 234
    goto :goto_3

    .line 235
    :cond_15
    move v9, v3

    .line 236
    const-wide/16 v10, 0x0

    .line 237
    .line 238
    :goto_4
    const-wide/high16 v12, 0x4024000000000000L    # 10.0

    .line 239
    .line 240
    const/16 v14, 0x39

    .line 241
    .line 242
    const/16 v15, 0x30

    .line 243
    .line 244
    if-lez v2, :cond_16

    .line 245
    .line 246
    invoke-virtual {v0, v9}, Ljava/lang/String;->charAt(I)C

    .line 247
    .line 248
    .line 249
    move-result v6

    .line 250
    if-lt v6, v15, :cond_16

    .line 251
    .line 252
    if-gt v6, v14, :cond_16

    .line 253
    .line 254
    mul-double v10, v10, v12

    .line 255
    .line 256
    add-int/lit8 v6, v6, -0x30

    .line 257
    .line 258
    int-to-double v6, v6

    .line 259
    add-double/2addr v10, v6

    .line 260
    add-int/lit8 v9, v9, 0x1

    .line 261
    .line 262
    add-int/lit8 v2, v2, -0x1

    .line 263
    .line 264
    goto :goto_4

    .line 265
    :cond_16
    sub-int v3, v9, v3

    .line 266
    .line 267
    if-lez v3, :cond_17

    .line 268
    .line 269
    const/4 v3, 0x0

    .line 270
    goto :goto_5

    .line 271
    :cond_17
    const/4 v3, 0x1

    .line 272
    :goto_5
    if-lez v2, :cond_1a

    .line 273
    .line 274
    invoke-virtual {v0, v9}, Ljava/lang/String;->charAt(I)C

    .line 275
    .line 276
    .line 277
    move-result v6

    .line 278
    const/16 v7, 0x2e

    .line 279
    .line 280
    if-ne v6, v7, :cond_1a

    .line 281
    .line 282
    add-int/lit8 v9, v9, 0x1

    .line 283
    .line 284
    add-int/lit8 v2, v2, -0x1

    .line 285
    .line 286
    move v4, v9

    .line 287
    const-wide/16 v6, 0x0

    .line 288
    .line 289
    :goto_6
    if-lez v2, :cond_18

    .line 290
    .line 291
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 292
    .line 293
    .line 294
    move-result v5

    .line 295
    if-lt v5, v15, :cond_18

    .line 296
    .line 297
    if-gt v5, v14, :cond_18

    .line 298
    .line 299
    mul-double v6, v6, v12

    .line 300
    .line 301
    add-int/lit8 v5, v5, -0x30

    .line 302
    .line 303
    int-to-double v14, v5

    .line 304
    add-double/2addr v6, v14

    .line 305
    add-int/lit8 v4, v4, 0x1

    .line 306
    .line 307
    add-int/lit8 v2, v2, -0x1

    .line 308
    .line 309
    const/16 v5, 0x2b

    .line 310
    .line 311
    const/16 v14, 0x39

    .line 312
    .line 313
    const/16 v15, 0x30

    .line 314
    .line 315
    goto :goto_6

    .line 316
    :cond_18
    sub-int v5, v4, v9

    .line 317
    .line 318
    if-lez v5, :cond_19

    .line 319
    .line 320
    neg-int v3, v5

    .line 321
    int-to-double v14, v3

    .line 322
    invoke-static {v12, v13, v14, v15}, Ljava/lang/Math;->pow(DD)D

    .line 323
    .line 324
    .line 325
    move-result-wide v14

    .line 326
    mul-double v14, v14, v6

    .line 327
    .line 328
    add-double/2addr v10, v14

    .line 329
    move v9, v4

    .line 330
    const/4 v3, 0x0

    .line 331
    goto :goto_7

    .line 332
    :cond_19
    move v9, v4

    .line 333
    :cond_1a
    :goto_7
    if-eqz v3, :cond_1b

    .line 334
    .line 335
    goto/16 :goto_c

    .line 336
    .line 337
    :cond_1b
    if-lez v2, :cond_23

    .line 338
    .line 339
    invoke-virtual {v0, v9}, Ljava/lang/String;->charAt(I)C

    .line 340
    .line 341
    .line 342
    move-result v3

    .line 343
    const/16 v4, 0x65

    .line 344
    .line 345
    if-eq v3, v4, :cond_1c

    .line 346
    .line 347
    const/16 v4, 0x45

    .line 348
    .line 349
    if-ne v3, v4, :cond_23

    .line 350
    .line 351
    :cond_1c
    add-int/lit8 v3, v9, 0x1

    .line 352
    .line 353
    add-int/lit8 v4, v2, -0x1

    .line 354
    .line 355
    if-lez v4, :cond_22

    .line 356
    .line 357
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 358
    .line 359
    .line 360
    move-result v5

    .line 361
    const/16 v6, 0x2b

    .line 362
    .line 363
    if-ne v5, v6, :cond_1e

    .line 364
    .line 365
    add-int/lit8 v3, v9, 0x2

    .line 366
    .line 367
    add-int/lit8 v4, v2, -0x2

    .line 368
    .line 369
    :cond_1d
    const/4 v7, 0x1

    .line 370
    goto :goto_8

    .line 371
    :cond_1e
    const/16 v6, 0x2d

    .line 372
    .line 373
    if-ne v5, v6, :cond_1d

    .line 374
    .line 375
    add-int/lit8 v3, v9, 0x2

    .line 376
    .line 377
    add-int/lit8 v4, v2, -0x2

    .line 378
    .line 379
    const/4 v7, 0x0

    .line 380
    :goto_8
    move v2, v4

    .line 381
    const/4 v4, 0x0

    .line 382
    :goto_9
    if-lez v2, :cond_1f

    .line 383
    .line 384
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 385
    .line 386
    .line 387
    move-result v5

    .line 388
    const/16 v6, 0x30

    .line 389
    .line 390
    if-lt v5, v6, :cond_1f

    .line 391
    .line 392
    const/16 v9, 0x39

    .line 393
    .line 394
    if-gt v5, v9, :cond_1f

    .line 395
    .line 396
    mul-int/lit8 v4, v4, 0xa

    .line 397
    .line 398
    add-int/lit8 v5, v5, -0x30

    .line 399
    .line 400
    add-int/2addr v4, v5

    .line 401
    add-int/lit8 v3, v3, 0x1

    .line 402
    .line 403
    add-int/lit8 v2, v2, -0x1

    .line 404
    .line 405
    goto :goto_9

    .line 406
    :cond_1f
    if-nez v7, :cond_20

    .line 407
    .line 408
    neg-int v4, v4

    .line 409
    :cond_20
    const/16 v0, -0x12c

    .line 410
    .line 411
    if-le v4, v0, :cond_21

    .line 412
    .line 413
    int-to-double v4, v4

    .line 414
    invoke-static {v12, v13, v4, v5}, Ljava/lang/Math;->pow(DD)D

    .line 415
    .line 416
    .line 417
    move-result-wide v4

    .line 418
    mul-double v4, v4, v10

    .line 419
    .line 420
    goto :goto_b

    .line 421
    :cond_21
    add-int/lit16 v4, v4, 0x12c

    .line 422
    .line 423
    int-to-double v4, v4

    .line 424
    invoke-static {v12, v13, v4, v5}, Ljava/lang/Math;->pow(DD)D

    .line 425
    .line 426
    .line 427
    move-result-wide v4

    .line 428
    mul-double v4, v4, v10

    .line 429
    .line 430
    const-wide v6, 0x1a56e1fc2f8f359L    # 1.0E-300

    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    mul-double v4, v4, v6

    .line 436
    .line 437
    goto :goto_b

    .line 438
    :cond_22
    move v2, v4

    .line 439
    :goto_a
    move-wide v4, v10

    .line 440
    goto :goto_b

    .line 441
    :cond_23
    move v3, v9

    .line 442
    goto :goto_a

    .line 443
    :goto_b
    if-ltz p2, :cond_24

    .line 444
    .line 445
    if-lez v2, :cond_24

    .line 446
    .line 447
    :goto_c
    return-wide p3

    .line 448
    :cond_24
    :goto_d
    if-eqz v1, :cond_25

    .line 449
    .line 450
    array-length v0, v1

    .line 451
    if-lez v0, :cond_25

    .line 452
    .line 453
    aput v3, v1, v16

    .line 454
    .line 455
    :cond_25
    if-eqz v8, :cond_26

    .line 456
    .line 457
    return-wide v4

    .line 458
    :cond_26
    neg-double v0, v4

    .line 459
    return-wide v0
.end method

.method public static В(ILjava/lang/String;)I
    .locals 2

    .line 1
    if-gez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-lt p0, v0, :cond_1

    .line 9
    .line 10
    return v0

    .line 11
    :cond_1
    invoke-virtual {p1, p0}, Ljava/lang/String;->charAt(I)C

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {v1}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_2

    .line 20
    .line 21
    const/4 p0, -0x1

    .line 22
    return p0

    .line 23
    :cond_2
    :goto_0
    add-int/lit8 p0, p0, 0x1

    .line 24
    .line 25
    if-ge p0, v0, :cond_3

    .line 26
    .line 27
    invoke-virtual {p1, p0}, Ljava/lang/String;->charAt(I)C

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-static {v1}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    return p0
.end method

.method public static Х(Ljava/lang/String;IIIJ[I)J
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p6

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_4

    .line 12
    .line 13
    :cond_0
    const/4 v4, 0x2

    .line 14
    if-ge v2, v4, :cond_1

    .line 15
    .line 16
    goto/16 :goto_4

    .line 17
    .line 18
    :cond_1
    const/16 v4, 0x24

    .line 19
    .line 20
    if-le v2, v4, :cond_2

    .line 21
    .line 22
    goto/16 :goto_4

    .line 23
    .line 24
    :cond_2
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-ltz v1, :cond_10

    .line 29
    .line 30
    if-lt v1, v4, :cond_3

    .line 31
    .line 32
    goto/16 :goto_4

    .line 33
    .line 34
    :cond_3
    if-gez p2, :cond_4

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_4
    add-int v5, v1, p2

    .line 38
    .line 39
    if-le v5, v4, :cond_5

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_5
    move v4, v5

    .line 43
    :goto_0
    if-ge v1, v4, :cond_10

    .line 44
    .line 45
    invoke-virtual/range {p0 .. p1}, Ljava/lang/String;->charAt(I)C

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    const/16 v6, 0x30

    .line 50
    .line 51
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    if-ge v5, v6, :cond_8

    .line 57
    .line 58
    const/16 v6, 0x2d

    .line 59
    .line 60
    if-ne v5, v6, :cond_6

    .line 61
    .line 62
    const/4 v5, 0x1

    .line 63
    const-wide/high16 v8, -0x8000000000000000L

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_6
    const/16 v6, 0x2b

    .line 67
    .line 68
    if-eq v5, v6, :cond_7

    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_7
    const/4 v5, 0x0

    .line 72
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 73
    .line 74
    if-ne v4, v1, :cond_9

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_8
    const/4 v5, 0x0

    .line 78
    :cond_9
    int-to-long v10, v2

    .line 79
    div-long v12, v8, v10

    .line 80
    .line 81
    const-wide/16 v14, 0x0

    .line 82
    .line 83
    move v6, v1

    .line 84
    :goto_2
    const/16 v16, 0x0

    .line 85
    .line 86
    if-ge v6, v4, :cond_d

    .line 87
    .line 88
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    invoke-static {v7, v2}, Ljava/lang/Character;->digit(CI)I

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    if-gez v7, :cond_a

    .line 97
    .line 98
    if-gez p2, :cond_10

    .line 99
    .line 100
    if-le v6, v1, :cond_10

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_a
    cmp-long v17, v14, v12

    .line 104
    .line 105
    if-gez v17, :cond_b

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_b
    mul-long v14, v14, v10

    .line 109
    .line 110
    move/from16 v17, v1

    .line 111
    .line 112
    int-to-long v0, v7

    .line 113
    add-long v18, v8, v0

    .line 114
    .line 115
    cmp-long v7, v14, v18

    .line 116
    .line 117
    if-gez v7, :cond_c

    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_c
    sub-long/2addr v14, v0

    .line 121
    add-int/lit8 v6, v6, 0x1

    .line 122
    .line 123
    move-object/from16 v0, p0

    .line 124
    .line 125
    move/from16 v1, v17

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_d
    :goto_3
    if-eqz v3, :cond_e

    .line 129
    .line 130
    array-length v0, v3

    .line 131
    if-lez v0, :cond_e

    .line 132
    .line 133
    aput v6, v3, v16

    .line 134
    .line 135
    :cond_e
    if-eqz v5, :cond_f

    .line 136
    .line 137
    return-wide v14

    .line 138
    :cond_f
    neg-long v0, v14

    .line 139
    return-wide v0

    .line 140
    :cond_10
    :goto_4
    return-wide p4
.end method

.method public static х(Ljava/lang/String;)J
    .locals 8

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    move v3, v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, -0x1

    .line 10
    const/4 v3, -0x1

    .line 11
    :goto_0
    const/16 v4, 0xa

    .line 12
    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    const-wide/16 v5, 0x0

    .line 16
    .line 17
    move-object v1, p0

    .line 18
    invoke-static/range {v1 .. v7}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    return-wide v0
.end method
