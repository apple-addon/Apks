.class public LGb/j;
.super LGb/f;
.source "SourceFile"


# instance fields
.field public W:LGb/g;

.field public X:I

.field public Y:[B

.field public Z:[B

.field public a0:[LGb/g;


# direct methods
.method public constructor <init>(Ldb/i;LGb/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LGb/f;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LGb/j;->W:LGb/g;

    .line 5
    .line 6
    new-instance p2, LGb/b;

    .line 7
    .line 8
    invoke-direct {p2, p1}, LGb/b;-><init>(Ldb/i;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, LGb/f;->r:LGb/b;

    .line 12
    .line 13
    const/4 p1, 0x6

    .line 14
    new-array p1, p1, [B

    .line 15
    .line 16
    iput-object p1, p0, LGb/j;->Y:[B

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public a([BI)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LGb/f;->h([BI)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public g([BI)I
    .locals 6

    .line 1
    aget-byte v0, p1, p2

    .line 2
    .line 3
    and-int/lit16 v1, v0, 0xff

    .line 4
    .line 5
    mul-int/lit8 v1, v1, 0x12

    .line 6
    .line 7
    iget v2, p0, LGb/f;->x:I

    .line 8
    .line 9
    sub-int/2addr v2, v1

    .line 10
    add-int/lit8 v2, v2, -0x1

    .line 11
    .line 12
    add-int/lit8 v3, p2, 0x1

    .line 13
    .line 14
    and-int/lit16 v0, v0, 0xff

    .line 15
    .line 16
    iput v0, p0, LGb/j;->X:I

    .line 17
    .line 18
    add-int/2addr v1, v3

    .line 19
    iget-object v0, p0, LGb/j;->Y:[B

    .line 20
    .line 21
    const/4 v4, 0x6

    .line 22
    const/4 v5, 0x0

    .line 23
    invoke-static {p1, v1, v0, v5, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1, v3}, LGb/j;->r([BI)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    add-int/2addr v3, v0

    .line 31
    new-array v0, v2, [B

    .line 32
    .line 33
    iput-object v0, p0, LGb/j;->Z:[B

    .line 34
    .line 35
    invoke-static {p1, v3, v0, v5, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 36
    .line 37
    .line 38
    add-int/2addr v3, v2

    .line 39
    sub-int/2addr v3, p2

    .line 40
    return v3
.end method

.method public j([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public o([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final r([BI)I
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, LGb/j;->X:I

    .line 6
    .line 7
    new-array v2, v2, [LGb/g;

    .line 8
    .line 9
    iput-object v2, v0, LGb/j;->a0:[LGb/g;

    .line 10
    .line 11
    iget-object v2, v0, LGb/j;->W:LGb/g;

    .line 12
    .line 13
    iget-object v2, v2, LGb/g;->a:LGb/b;

    .line 14
    .line 15
    iget-object v2, v2, LGb/b;->b:Ljava/lang/String;

    .line 16
    .line 17
    move/from16 v5, p2

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    :goto_0
    iget v7, v0, LGb/j;->X:I

    .line 22
    .line 23
    if-ge v4, v7, :cond_9

    .line 24
    .line 25
    add-int/lit8 v7, v5, 0xe

    .line 26
    .line 27
    :goto_1
    aget-byte v8, v1, v7

    .line 28
    .line 29
    const/16 v9, 0x20

    .line 30
    .line 31
    if-ne v8, v9, :cond_0

    .line 32
    .line 33
    add-int/lit8 v7, v7, -0x1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    sub-int/2addr v7, v5

    .line 37
    const/4 v8, 0x1

    .line 38
    add-int/2addr v7, v8

    .line 39
    iget-object v9, v0, LGb/f;->z:Ldb/i;

    .line 40
    .line 41
    invoke-static {v1, v5, v7, v9}, LNb/f;->c([BIILdb/i;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    add-int/lit8 v9, v5, 0xf

    .line 46
    .line 47
    aget-byte v9, v1, v9

    .line 48
    .line 49
    and-int/lit16 v9, v9, 0xff

    .line 50
    .line 51
    add-int/lit8 v10, v5, 0x10

    .line 52
    .line 53
    aget-byte v10, v1, v10

    .line 54
    .line 55
    and-int/lit16 v11, v10, 0x80

    .line 56
    .line 57
    const/16 v12, 0x80

    .line 58
    .line 59
    if-ne v11, v12, :cond_1

    .line 60
    .line 61
    const/4 v11, 0x1

    .line 62
    goto :goto_2

    .line 63
    :cond_1
    const/4 v11, 0x0

    .line 64
    :goto_2
    and-int/lit8 v12, v10, 0x60

    .line 65
    .line 66
    shr-int/lit8 v12, v12, 0x5

    .line 67
    .line 68
    and-int/lit8 v13, v10, 0x10

    .line 69
    .line 70
    const/16 v14, 0x10

    .line 71
    .line 72
    if-ne v13, v14, :cond_2

    .line 73
    .line 74
    const/4 v15, 0x1

    .line 75
    goto :goto_3

    .line 76
    :cond_2
    const/4 v15, 0x0

    .line 77
    :goto_3
    and-int/lit8 v13, v10, 0x8

    .line 78
    .line 79
    const/16 v14, 0x8

    .line 80
    .line 81
    if-ne v13, v14, :cond_3

    .line 82
    .line 83
    const/4 v14, 0x1

    .line 84
    goto :goto_4

    .line 85
    :cond_3
    const/4 v14, 0x0

    .line 86
    :goto_4
    and-int/lit8 v13, v10, 0x4

    .line 87
    .line 88
    const/4 v3, 0x4

    .line 89
    if-ne v13, v3, :cond_4

    .line 90
    .line 91
    const/4 v3, 0x1

    .line 92
    goto :goto_5

    .line 93
    :cond_4
    const/4 v3, 0x0

    .line 94
    :goto_5
    and-int/lit8 v10, v10, 0x2

    .line 95
    .line 96
    const/4 v13, 0x2

    .line 97
    if-ne v10, v13, :cond_5

    .line 98
    .line 99
    const/4 v10, 0x1

    .line 100
    goto :goto_6

    .line 101
    :cond_5
    const/4 v10, 0x0

    .line 102
    :goto_6
    if-nez v6, :cond_8

    .line 103
    .line 104
    iget-object v13, v0, LGb/j;->W:LGb/g;

    .line 105
    .line 106
    iget-object v13, v13, LGb/g;->a:LGb/b;

    .line 107
    .line 108
    iget v8, v13, LGb/b;->c:I

    .line 109
    .line 110
    if-ne v8, v9, :cond_8

    .line 111
    .line 112
    invoke-virtual {v13}, LGb/b;->a()Z

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    if-nez v8, :cond_6

    .line 117
    .line 118
    iget-object v8, v0, LGb/j;->W:LGb/g;

    .line 119
    .line 120
    iget-object v8, v8, LGb/g;->a:LGb/b;

    .line 121
    .line 122
    iget-object v8, v8, LGb/b;->a:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v8

    .line 128
    if-eqz v8, :cond_8

    .line 129
    .line 130
    :cond_6
    iget-object v6, v0, LGb/j;->W:LGb/g;

    .line 131
    .line 132
    iget-object v6, v6, LGb/g;->a:LGb/b;

    .line 133
    .line 134
    invoke-virtual {v6}, LGb/b;->a()Z

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    if-eqz v6, :cond_7

    .line 139
    .line 140
    iget-object v6, v0, LGb/j;->W:LGb/g;

    .line 141
    .line 142
    new-instance v8, LGb/b;

    .line 143
    .line 144
    iget-object v13, v0, LGb/f;->z:Ldb/i;

    .line 145
    .line 146
    invoke-direct {v8, v13, v7, v9, v2}, LGb/b;-><init>(Ldb/i;Ljava/lang/String;ILjava/lang/String;)V

    .line 147
    .line 148
    .line 149
    iput-object v8, v6, LGb/g;->a:LGb/b;

    .line 150
    .line 151
    :cond_7
    iget-object v6, v0, LGb/j;->W:LGb/g;

    .line 152
    .line 153
    iput-boolean v11, v6, LGb/g;->d:Z

    .line 154
    .line 155
    iput v12, v6, LGb/g;->c:I

    .line 156
    .line 157
    iput-boolean v15, v6, LGb/g;->e:Z

    .line 158
    .line 159
    iput-boolean v14, v6, LGb/g;->f:Z

    .line 160
    .line 161
    iput-boolean v3, v6, LGb/g;->g:Z

    .line 162
    .line 163
    iput-boolean v10, v6, LGb/g;->h:Z

    .line 164
    .line 165
    iget-object v3, v0, LGb/j;->Y:[B

    .line 166
    .line 167
    iput-object v3, v6, LGb/g;->j:[B

    .line 168
    .line 169
    const/4 v3, 0x1

    .line 170
    iput-boolean v3, v6, LGb/g;->i:Z

    .line 171
    .line 172
    iget-object v7, v0, LGb/j;->a0:[LGb/g;

    .line 173
    .line 174
    aput-object v6, v7, v4

    .line 175
    .line 176
    const/4 v6, 0x1

    .line 177
    goto :goto_7

    .line 178
    :cond_8
    iget-object v8, v0, LGb/j;->a0:[LGb/g;

    .line 179
    .line 180
    new-instance v23, LGb/g;

    .line 181
    .line 182
    new-instance v13, LGb/b;

    .line 183
    .line 184
    iget-object v1, v0, LGb/f;->z:Ldb/i;

    .line 185
    .line 186
    invoke-direct {v13, v1, v7, v9, v2}, LGb/b;-><init>(Ldb/i;Ljava/lang/String;ILjava/lang/String;)V

    .line 187
    .line 188
    .line 189
    iget-object v1, v0, LGb/j;->W:LGb/g;

    .line 190
    .line 191
    iget v1, v1, LGb/g;->b:I

    .line 192
    .line 193
    iget-object v7, v0, LGb/j;->Y:[B

    .line 194
    .line 195
    move-object v9, v13

    .line 196
    move-object/from16 v13, v23

    .line 197
    .line 198
    move/from16 v19, v14

    .line 199
    .line 200
    move-object v14, v9

    .line 201
    move v9, v15

    .line 202
    move v15, v1

    .line 203
    move/from16 v16, v11

    .line 204
    .line 205
    move/from16 v17, v12

    .line 206
    .line 207
    move/from16 v18, v9

    .line 208
    .line 209
    move/from16 v20, v3

    .line 210
    .line 211
    move/from16 v21, v10

    .line 212
    .line 213
    move-object/from16 v22, v7

    .line 214
    .line 215
    invoke-direct/range {v13 .. v22}, LGb/g;-><init>(LGb/b;IZIZZZZ[B)V

    .line 216
    .line 217
    .line 218
    aput-object v23, v8, v4

    .line 219
    .line 220
    :goto_7
    add-int/lit8 v5, v5, 0x12

    .line 221
    .line 222
    add-int/lit8 v4, v4, 0x1

    .line 223
    .line 224
    move-object/from16 v1, p1

    .line 225
    .line 226
    goto/16 :goto_0

    .line 227
    .line 228
    :cond_9
    sub-int v5, v5, p2

    .line 229
    .line 230
    return v5
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "NodeStatusResponse["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, LGb/f;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, "]"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method
