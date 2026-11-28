.class public final Lth/c;
.super LEe/f;
.source "MusicApp"

# interfaces
.implements Lth/g;


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lth/i;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, [B

    .line 4
    .line 5
    const-string v1, "byte array argument cannot be null"

    .line 6
    .line 7
    invoke-static {v0, v1}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p0

    .line 11
    .line 12
    iget-object v1, v1, LEe/f;->a:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Lth/a;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    new-instance v2, Ljava/lang/String;

    .line 20
    .line 21
    array-length v3, v0

    .line 22
    const/4 v4, 0x0

    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    new-array v0, v4, [C

    .line 26
    .line 27
    goto/16 :goto_5

    .line 28
    .line 29
    :cond_0
    div-int/lit8 v5, v3, 0x3

    .line 30
    .line 31
    mul-int/lit8 v5, v5, 0x3

    .line 32
    .line 33
    sub-int v6, v3, v5

    .line 34
    .line 35
    const/4 v7, 0x1

    .line 36
    sub-int/2addr v3, v7

    .line 37
    div-int/lit8 v8, v3, 0x3

    .line 38
    .line 39
    add-int/2addr v8, v7

    .line 40
    const/4 v9, 0x2

    .line 41
    shl-int/2addr v8, v9

    .line 42
    if-ne v6, v9, :cond_1

    .line 43
    .line 44
    move v10, v7

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    if-ne v6, v7, :cond_2

    .line 47
    .line 48
    move v10, v9

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    move v10, v4

    .line 51
    :goto_0
    iget-boolean v11, v1, Lth/a;->a:Z

    .line 52
    .line 53
    if-eqz v11, :cond_3

    .line 54
    .line 55
    sub-int v10, v8, v10

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    move v10, v8

    .line 59
    :goto_1
    new-array v10, v10, [C

    .line 60
    .line 61
    move v12, v4

    .line 62
    move v13, v12

    .line 63
    :goto_2
    iget-object v14, v1, Lth/a;->b:[C

    .line 64
    .line 65
    if-ge v12, v5, :cond_4

    .line 66
    .line 67
    add-int/lit8 v15, v12, 0x1

    .line 68
    .line 69
    aget-byte v4, v0, v12

    .line 70
    .line 71
    and-int/lit16 v4, v4, 0xff

    .line 72
    .line 73
    shl-int/lit8 v4, v4, 0x10

    .line 74
    .line 75
    add-int/lit8 v16, v12, 0x2

    .line 76
    .line 77
    aget-byte v15, v0, v15

    .line 78
    .line 79
    and-int/lit16 v15, v15, 0xff

    .line 80
    .line 81
    shl-int/lit8 v15, v15, 0x8

    .line 82
    .line 83
    or-int/2addr v4, v15

    .line 84
    add-int/lit8 v12, v12, 0x3

    .line 85
    .line 86
    aget-byte v15, v0, v16

    .line 87
    .line 88
    and-int/lit16 v15, v15, 0xff

    .line 89
    .line 90
    or-int/2addr v4, v15

    .line 91
    add-int/lit8 v15, v13, 0x1

    .line 92
    .line 93
    ushr-int/lit8 v16, v4, 0x12

    .line 94
    .line 95
    and-int/lit8 v16, v16, 0x3f

    .line 96
    .line 97
    aget-char v16, v14, v16

    .line 98
    .line 99
    aput-char v16, v10, v13

    .line 100
    .line 101
    add-int/lit8 v16, v13, 0x2

    .line 102
    .line 103
    ushr-int/lit8 v17, v4, 0xc

    .line 104
    .line 105
    and-int/lit8 v17, v17, 0x3f

    .line 106
    .line 107
    aget-char v17, v14, v17

    .line 108
    .line 109
    aput-char v17, v10, v15

    .line 110
    .line 111
    add-int/lit8 v15, v13, 0x3

    .line 112
    .line 113
    ushr-int/lit8 v17, v4, 0x6

    .line 114
    .line 115
    and-int/lit8 v17, v17, 0x3f

    .line 116
    .line 117
    aget-char v17, v14, v17

    .line 118
    .line 119
    aput-char v17, v10, v16

    .line 120
    .line 121
    add-int/lit8 v13, v13, 0x4

    .line 122
    .line 123
    and-int/lit8 v4, v4, 0x3f

    .line 124
    .line 125
    aget-char v4, v14, v4

    .line 126
    .line 127
    aput-char v4, v10, v15

    .line 128
    .line 129
    const/4 v4, 0x0

    .line 130
    goto :goto_2

    .line 131
    :cond_4
    if-lez v6, :cond_8

    .line 132
    .line 133
    aget-byte v1, v0, v5

    .line 134
    .line 135
    and-int/lit16 v1, v1, 0xff

    .line 136
    .line 137
    shl-int/lit8 v1, v1, 0xa

    .line 138
    .line 139
    if-ne v6, v9, :cond_5

    .line 140
    .line 141
    aget-byte v0, v0, v3

    .line 142
    .line 143
    and-int/lit16 v0, v0, 0xff

    .line 144
    .line 145
    shl-int/lit8 v4, v0, 0x2

    .line 146
    .line 147
    goto :goto_3

    .line 148
    :cond_5
    const/4 v4, 0x0

    .line 149
    :goto_3
    or-int v0, v1, v4

    .line 150
    .line 151
    add-int/lit8 v1, v8, -0x4

    .line 152
    .line 153
    shr-int/lit8 v3, v0, 0xc

    .line 154
    .line 155
    aget-char v3, v14, v3

    .line 156
    .line 157
    aput-char v3, v10, v1

    .line 158
    .line 159
    add-int/lit8 v1, v8, -0x3

    .line 160
    .line 161
    ushr-int/lit8 v3, v0, 0x6

    .line 162
    .line 163
    and-int/lit8 v3, v3, 0x3f

    .line 164
    .line 165
    aget-char v3, v14, v3

    .line 166
    .line 167
    aput-char v3, v10, v1

    .line 168
    .line 169
    const/16 v1, 0x3d

    .line 170
    .line 171
    if-ne v6, v9, :cond_6

    .line 172
    .line 173
    add-int/lit8 v3, v8, -0x2

    .line 174
    .line 175
    and-int/lit8 v0, v0, 0x3f

    .line 176
    .line 177
    aget-char v0, v14, v0

    .line 178
    .line 179
    aput-char v0, v10, v3

    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_6
    if-nez v11, :cond_7

    .line 183
    .line 184
    add-int/lit8 v0, v8, -0x2

    .line 185
    .line 186
    aput-char v1, v10, v0

    .line 187
    .line 188
    :cond_7
    :goto_4
    if-nez v11, :cond_8

    .line 189
    .line 190
    sub-int/2addr v8, v7

    .line 191
    aput-char v1, v10, v8

    .line 192
    .line 193
    :cond_8
    move-object v0, v10

    .line 194
    :goto_5
    invoke-direct {v2, v0}, Ljava/lang/String;-><init>([C)V

    .line 195
    .line 196
    .line 197
    return-object v2
.end method
