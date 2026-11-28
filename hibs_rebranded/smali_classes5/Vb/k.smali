.class public LVb/k;
.super LVb/f;
.source "SourceFile"


# instance fields
.field public V:LVb/g;

.field public W:I

.field public X:[B

.field public Y:[B

.field public Z:[LVb/g;


# direct methods
.method public constructor <init>(LVb/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LVb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVb/k;->V:LVb/g;

    .line 5
    .line 6
    new-instance p1, LVb/b;

    .line 7
    .line 8
    invoke-direct {p1}, LVb/b;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LVb/f;->r:LVb/b;

    .line 12
    .line 13
    const/4 p1, 0x6

    .line 14
    new-array p1, p1, [B

    .line 15
    .line 16
    iput-object p1, p0, LVb/k;->X:[B

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public a([BI)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LVb/f;->h([BI)I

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
    iget v2, p0, LVb/f;->x:I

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
    iput v0, p0, LVb/k;->W:I

    .line 17
    .line 18
    add-int/2addr v1, v3

    .line 19
    iget-object v0, p0, LVb/k;->X:[B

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
    invoke-virtual {p0, p1, v3}, LVb/k;->r([BI)I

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
    iput-object v0, p0, LVb/k;->Y:[B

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
    iget v2, v0, LVb/k;->W:I

    .line 6
    .line 7
    new-array v2, v2, [LVb/g;

    .line 8
    .line 9
    iput-object v2, v0, LVb/k;->Z:[LVb/g;

    .line 10
    .line 11
    iget-object v2, v0, LVb/k;->V:LVb/g;

    .line 12
    .line 13
    iget-object v2, v2, LVb/g;->a:LVb/b;

    .line 14
    .line 15
    iget-object v2, v2, LVb/b;->b:Ljava/lang/String;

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
    :try_start_0
    iget v7, v0, LVb/k;->W:I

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
    new-instance v8, Ljava/lang/String;

    .line 37
    .line 38
    sub-int/2addr v7, v5

    .line 39
    const/4 v9, 0x1

    .line 40
    add-int/2addr v7, v9

    .line 41
    sget-object v10, LVb/b;->h:Ljava/lang/String;

    .line 42
    .line 43
    invoke-direct {v8, v1, v5, v7, v10}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V

    .line 44
    .line 45
    .line 46
    add-int/lit8 v7, v5, 0xf

    .line 47
    .line 48
    aget-byte v7, v1, v7

    .line 49
    .line 50
    and-int/lit16 v7, v7, 0xff

    .line 51
    .line 52
    add-int/lit8 v10, v5, 0x10

    .line 53
    .line 54
    aget-byte v10, v1, v10

    .line 55
    .line 56
    and-int/lit16 v11, v10, 0x80

    .line 57
    .line 58
    const/16 v12, 0x80

    .line 59
    .line 60
    if-ne v11, v12, :cond_1

    .line 61
    .line 62
    const/4 v11, 0x1

    .line 63
    goto :goto_2

    .line 64
    :cond_1
    const/4 v11, 0x0

    .line 65
    :goto_2
    and-int/lit8 v12, v10, 0x60

    .line 66
    .line 67
    shr-int/lit8 v12, v12, 0x5

    .line 68
    .line 69
    and-int/lit8 v13, v10, 0x10

    .line 70
    .line 71
    const/16 v14, 0x10

    .line 72
    .line 73
    if-ne v13, v14, :cond_2

    .line 74
    .line 75
    const/4 v15, 0x1

    .line 76
    goto :goto_3

    .line 77
    :cond_2
    const/4 v15, 0x0

    .line 78
    :goto_3
    and-int/lit8 v13, v10, 0x8

    .line 79
    .line 80
    const/16 v14, 0x8

    .line 81
    .line 82
    if-ne v13, v14, :cond_3

    .line 83
    .line 84
    const/4 v14, 0x1

    .line 85
    goto :goto_4

    .line 86
    :cond_3
    const/4 v14, 0x0

    .line 87
    :goto_4
    and-int/lit8 v13, v10, 0x4

    .line 88
    .line 89
    const/4 v3, 0x4

    .line 90
    if-ne v13, v3, :cond_4

    .line 91
    .line 92
    const/4 v3, 0x1

    .line 93
    goto :goto_5

    .line 94
    :cond_4
    const/4 v3, 0x0

    .line 95
    :goto_5
    and-int/lit8 v10, v10, 0x2

    .line 96
    .line 97
    const/4 v13, 0x2

    .line 98
    if-ne v10, v13, :cond_5

    .line 99
    .line 100
    const/4 v10, 0x1

    .line 101
    goto :goto_6

    .line 102
    :cond_5
    const/4 v10, 0x0

    .line 103
    :goto_6
    if-nez v6, :cond_8

    .line 104
    .line 105
    iget-object v13, v0, LVb/k;->V:LVb/g;

    .line 106
    .line 107
    iget-object v13, v13, LVb/g;->a:LVb/b;

    .line 108
    .line 109
    iget v9, v13, LVb/b;->c:I

    .line 110
    .line 111
    if-ne v9, v7, :cond_8

    .line 112
    .line 113
    sget-object v9, LVb/g;->A:LVb/b;

    .line 114
    .line 115
    if-eq v13, v9, :cond_6

    .line 116
    .line 117
    iget-object v13, v13, LVb/b;->a:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v13, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v13

    .line 123
    if-eqz v13, :cond_8

    .line 124
    .line 125
    :cond_6
    iget-object v6, v0, LVb/k;->V:LVb/g;

    .line 126
    .line 127
    iget-object v13, v6, LVb/g;->a:LVb/b;

    .line 128
    .line 129
    if-ne v13, v9, :cond_7

    .line 130
    .line 131
    new-instance v9, LVb/b;

    .line 132
    .line 133
    invoke-direct {v9, v8, v7, v2}, LVb/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 134
    .line 135
    .line 136
    iput-object v9, v6, LVb/g;->a:LVb/b;

    .line 137
    .line 138
    :cond_7
    iget-object v6, v0, LVb/k;->V:LVb/g;

    .line 139
    .line 140
    iput-boolean v11, v6, LVb/g;->d:Z

    .line 141
    .line 142
    iput v12, v6, LVb/g;->c:I

    .line 143
    .line 144
    iput-boolean v15, v6, LVb/g;->e:Z

    .line 145
    .line 146
    iput-boolean v14, v6, LVb/g;->f:Z

    .line 147
    .line 148
    iput-boolean v3, v6, LVb/g;->g:Z

    .line 149
    .line 150
    iput-boolean v10, v6, LVb/g;->h:Z

    .line 151
    .line 152
    iget-object v3, v0, LVb/k;->X:[B

    .line 153
    .line 154
    iput-object v3, v6, LVb/g;->j:[B

    .line 155
    .line 156
    const/4 v3, 0x1

    .line 157
    iput-boolean v3, v6, LVb/g;->i:Z

    .line 158
    .line 159
    iget-object v7, v0, LVb/k;->Z:[LVb/g;

    .line 160
    .line 161
    aput-object v6, v7, v4

    .line 162
    .line 163
    const/4 v6, 0x1

    .line 164
    goto :goto_7

    .line 165
    :cond_8
    iget-object v9, v0, LVb/k;->Z:[LVb/g;

    .line 166
    .line 167
    new-instance v23, LVb/g;

    .line 168
    .line 169
    new-instance v13, LVb/b;

    .line 170
    .line 171
    invoke-direct {v13, v8, v7, v2}, LVb/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 172
    .line 173
    .line 174
    iget-object v7, v0, LVb/k;->V:LVb/g;

    .line 175
    .line 176
    iget v7, v7, LVb/g;->b:I

    .line 177
    .line 178
    iget-object v8, v0, LVb/k;->X:[B

    .line 179
    .line 180
    move-object/from16 v16, v13

    .line 181
    .line 182
    move-object/from16 v13, v23

    .line 183
    .line 184
    move/from16 v19, v14

    .line 185
    .line 186
    move-object/from16 v14, v16

    .line 187
    .line 188
    move/from16 v18, v15

    .line 189
    .line 190
    move v15, v7

    .line 191
    move/from16 v16, v11

    .line 192
    .line 193
    move/from16 v17, v12

    .line 194
    .line 195
    move/from16 v20, v3

    .line 196
    .line 197
    move/from16 v21, v10

    .line 198
    .line 199
    move-object/from16 v22, v8

    .line 200
    .line 201
    invoke-direct/range {v13 .. v22}, LVb/g;-><init>(LVb/b;IZIZZZZ[B)V

    .line 202
    .line 203
    .line 204
    aput-object v23, v9, v4
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 205
    .line 206
    :goto_7
    add-int/lit8 v5, v5, 0x12

    .line 207
    .line 208
    add-int/lit8 v4, v4, 0x1

    .line 209
    .line 210
    goto/16 :goto_0

    .line 211
    .line 212
    :catch_0
    :cond_9
    sub-int v5, v5, p2

    .line 213
    .line 214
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
    invoke-super {p0}, LVb/f;->toString()Ljava/lang/String;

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
