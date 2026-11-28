.class public Lth/b;
.super LEe/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEe/f;"
    }
.end annotation


# virtual methods
.method public final c(Ljava/lang/String;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lth/f;
        }
    .end annotation

    .line 1
    const-string v0, "String argument cannot be null"

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-static {v1, v0}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/String;->toCharArray()[C

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object/from16 v1, p0

    .line 13
    .line 14
    iget-object v1, v1, LEe/f;->a:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Lth/a;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    array-length v3, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v3, v2

    .line 27
    :goto_0
    if-nez v3, :cond_1

    .line 28
    .line 29
    new-array v0, v2, [B

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_1
    add-int/lit8 v4, v3, -0x1

    .line 33
    .line 34
    move v5, v2

    .line 35
    :goto_1
    iget-object v6, v1, Lth/a;->c:[I

    .line 36
    .line 37
    if-ge v5, v4, :cond_2

    .line 38
    .line 39
    aget-char v7, v0, v5

    .line 40
    .line 41
    aget v7, v6, v7

    .line 42
    .line 43
    if-gez v7, :cond_2

    .line 44
    .line 45
    add-int/lit8 v5, v5, 0x1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    :goto_2
    if-lez v4, :cond_3

    .line 49
    .line 50
    aget-char v7, v0, v4

    .line 51
    .line 52
    aget v7, v6, v7

    .line 53
    .line 54
    if-gez v7, :cond_3

    .line 55
    .line 56
    add-int/lit8 v4, v4, -0x1

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_3
    aget-char v6, v0, v4

    .line 60
    .line 61
    const/4 v7, 0x1

    .line 62
    const/16 v8, 0x3d

    .line 63
    .line 64
    if-ne v6, v8, :cond_5

    .line 65
    .line 66
    add-int/lit8 v6, v4, -0x1

    .line 67
    .line 68
    aget-char v6, v0, v6

    .line 69
    .line 70
    if-ne v6, v8, :cond_4

    .line 71
    .line 72
    const/4 v6, 0x2

    .line 73
    goto :goto_3

    .line 74
    :cond_4
    move v6, v7

    .line 75
    goto :goto_3

    .line 76
    :cond_5
    move v6, v2

    .line 77
    :goto_3
    sub-int v8, v4, v5

    .line 78
    .line 79
    add-int/2addr v8, v7

    .line 80
    const/16 v9, 0x4c

    .line 81
    .line 82
    if-le v3, v9, :cond_7

    .line 83
    .line 84
    aget-char v3, v0, v9

    .line 85
    .line 86
    const/16 v9, 0xd

    .line 87
    .line 88
    if-ne v3, v9, :cond_6

    .line 89
    .line 90
    div-int/lit8 v3, v8, 0x4e

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_6
    move v3, v2

    .line 94
    :goto_4
    shl-int/2addr v3, v7

    .line 95
    goto :goto_5

    .line 96
    :cond_7
    move v3, v2

    .line 97
    :goto_5
    sub-int/2addr v8, v3

    .line 98
    mul-int/lit8 v8, v8, 0x6

    .line 99
    .line 100
    shr-int/lit8 v8, v8, 0x3

    .line 101
    .line 102
    sub-int/2addr v8, v6

    .line 103
    new-array v9, v8, [B

    .line 104
    .line 105
    div-int/lit8 v10, v8, 0x3

    .line 106
    .line 107
    mul-int/lit8 v10, v10, 0x3

    .line 108
    .line 109
    move v11, v2

    .line 110
    move v12, v11

    .line 111
    :goto_6
    if-ge v11, v10, :cond_9

    .line 112
    .line 113
    add-int/lit8 v13, v5, 0x1

    .line 114
    .line 115
    aget-char v14, v0, v5

    .line 116
    .line 117
    invoke-virtual {v1, v14}, Lth/a;->a(C)I

    .line 118
    .line 119
    .line 120
    move-result v14

    .line 121
    shl-int/lit8 v14, v14, 0x12

    .line 122
    .line 123
    add-int/lit8 v15, v5, 0x2

    .line 124
    .line 125
    aget-char v13, v0, v13

    .line 126
    .line 127
    invoke-virtual {v1, v13}, Lth/a;->a(C)I

    .line 128
    .line 129
    .line 130
    move-result v13

    .line 131
    shl-int/lit8 v13, v13, 0xc

    .line 132
    .line 133
    or-int/2addr v13, v14

    .line 134
    add-int/lit8 v14, v5, 0x3

    .line 135
    .line 136
    aget-char v15, v0, v15

    .line 137
    .line 138
    invoke-virtual {v1, v15}, Lth/a;->a(C)I

    .line 139
    .line 140
    .line 141
    move-result v15

    .line 142
    shl-int/lit8 v15, v15, 0x6

    .line 143
    .line 144
    or-int/2addr v13, v15

    .line 145
    add-int/lit8 v15, v5, 0x4

    .line 146
    .line 147
    aget-char v14, v0, v14

    .line 148
    .line 149
    invoke-virtual {v1, v14}, Lth/a;->a(C)I

    .line 150
    .line 151
    .line 152
    move-result v14

    .line 153
    or-int/2addr v13, v14

    .line 154
    add-int/lit8 v14, v11, 0x1

    .line 155
    .line 156
    shr-int/lit8 v2, v13, 0x10

    .line 157
    .line 158
    int-to-byte v2, v2

    .line 159
    aput-byte v2, v9, v11

    .line 160
    .line 161
    add-int/lit8 v2, v11, 0x2

    .line 162
    .line 163
    move/from16 p1, v7

    .line 164
    .line 165
    shr-int/lit8 v7, v13, 0x8

    .line 166
    .line 167
    int-to-byte v7, v7

    .line 168
    aput-byte v7, v9, v14

    .line 169
    .line 170
    add-int/lit8 v11, v11, 0x3

    .line 171
    .line 172
    int-to-byte v7, v13

    .line 173
    aput-byte v7, v9, v2

    .line 174
    .line 175
    if-lez v3, :cond_8

    .line 176
    .line 177
    add-int/lit8 v12, v12, 0x1

    .line 178
    .line 179
    const/16 v2, 0x13

    .line 180
    .line 181
    if-ne v12, v2, :cond_8

    .line 182
    .line 183
    add-int/lit8 v5, v5, 0x6

    .line 184
    .line 185
    const/4 v12, 0x0

    .line 186
    goto :goto_7

    .line 187
    :cond_8
    move v5, v15

    .line 188
    :goto_7
    move/from16 v7, p1

    .line 189
    .line 190
    const/4 v2, 0x0

    .line 191
    goto :goto_6

    .line 192
    :cond_9
    move/from16 p1, v7

    .line 193
    .line 194
    if-ge v11, v8, :cond_b

    .line 195
    .line 196
    const/4 v2, 0x0

    .line 197
    const/4 v3, 0x0

    .line 198
    :goto_8
    sub-int v7, v4, v6

    .line 199
    .line 200
    if-gt v5, v7, :cond_a

    .line 201
    .line 202
    add-int/lit8 v7, v5, 0x1

    .line 203
    .line 204
    aget-char v5, v0, v5

    .line 205
    .line 206
    invoke-virtual {v1, v5}, Lth/a;->a(C)I

    .line 207
    .line 208
    .line 209
    move-result v5

    .line 210
    mul-int/lit8 v10, v3, 0x6

    .line 211
    .line 212
    rsub-int/lit8 v10, v10, 0x12

    .line 213
    .line 214
    shl-int/2addr v5, v10

    .line 215
    or-int/2addr v2, v5

    .line 216
    add-int/lit8 v3, v3, 0x1

    .line 217
    .line 218
    move v5, v7

    .line 219
    goto :goto_8

    .line 220
    :cond_a
    const/16 v0, 0x10

    .line 221
    .line 222
    :goto_9
    if-ge v11, v8, :cond_b

    .line 223
    .line 224
    add-int/lit8 v1, v11, 0x1

    .line 225
    .line 226
    shr-int v3, v2, v0

    .line 227
    .line 228
    int-to-byte v3, v3

    .line 229
    aput-byte v3, v9, v11

    .line 230
    .line 231
    add-int/lit8 v0, v0, -0x8

    .line 232
    .line 233
    move v11, v1

    .line 234
    goto :goto_9

    .line 235
    :cond_b
    return-object v9
.end method
