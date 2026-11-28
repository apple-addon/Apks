.class public abstract LX1/e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX1/e$b;,
        LX1/e$a;
    }
.end annotation


# instance fields
.field public a:LX1/e$a;

.field public b:Ljava/lang/String;

.field public c:I

.field public d:Ljava/lang/String;

.field public e:I

.field public f:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LX1/e$b;",
            ">;"
        }
    .end annotation
.end field


# virtual methods
.method public final a(F)F
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-object v0, v0, LX1/e;->a:LX1/e$a;

    .line 6
    .line 7
    iget-object v2, v0, LX1/e$a;->g:LX1/b;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    const/4 v4, 0x2

    .line 11
    const/4 v5, 0x0

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    float-to-double v6, v1

    .line 15
    iget-object v8, v0, LX1/e$a;->h:[D

    .line 16
    .line 17
    invoke-virtual {v2, v6, v7, v8}, LX1/b;->c(D[D)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v2, v0, LX1/e$a;->h:[D

    .line 22
    .line 23
    iget-object v6, v0, LX1/e$a;->e:[F

    .line 24
    .line 25
    aget v6, v6, v5

    .line 26
    .line 27
    float-to-double v6, v6

    .line 28
    aput-wide v6, v2, v5

    .line 29
    .line 30
    iget-object v6, v0, LX1/e$a;->f:[F

    .line 31
    .line 32
    aget v6, v6, v5

    .line 33
    .line 34
    float-to-double v6, v6

    .line 35
    aput-wide v6, v2, v3

    .line 36
    .line 37
    iget-object v6, v0, LX1/e$a;->b:[F

    .line 38
    .line 39
    aget v6, v6, v5

    .line 40
    .line 41
    float-to-double v6, v6

    .line 42
    aput-wide v6, v2, v4

    .line 43
    .line 44
    :goto_0
    iget-object v2, v0, LX1/e$a;->h:[D

    .line 45
    .line 46
    aget-wide v5, v2, v5

    .line 47
    .line 48
    aget-wide v7, v2, v3

    .line 49
    .line 50
    float-to-double v1, v1

    .line 51
    iget-object v9, v0, LX1/e$a;->a:LX1/h;

    .line 52
    .line 53
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    const-wide/16 v10, 0x0

    .line 57
    .line 58
    cmpg-double v12, v1, v10

    .line 59
    .line 60
    const-wide/high16 v15, 0x3ff0000000000000L    # 1.0

    .line 61
    .line 62
    if-gtz v12, :cond_1

    .line 63
    .line 64
    move/from16 p0, v4

    .line 65
    .line 66
    move-wide/from16 v17, v5

    .line 67
    .line 68
    :goto_1
    const-wide/high16 v21, 0x4000000000000000L    # 2.0

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_1
    cmpl-double v10, v1, v15

    .line 72
    .line 73
    if-ltz v10, :cond_2

    .line 74
    .line 75
    move/from16 p0, v4

    .line 76
    .line 77
    move-wide/from16 v17, v5

    .line 78
    .line 79
    move-wide v10, v15

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    iget-object v10, v9, LX1/h;->b:[D

    .line 82
    .line 83
    invoke-static {v10, v1, v2}, Ljava/util/Arrays;->binarySearch([DD)I

    .line 84
    .line 85
    .line 86
    move-result v10

    .line 87
    if-gez v10, :cond_3

    .line 88
    .line 89
    neg-int v10, v10

    .line 90
    sub-int/2addr v10, v3

    .line 91
    :cond_3
    iget-object v3, v9, LX1/h;->a:[F

    .line 92
    .line 93
    aget v11, v3, v10

    .line 94
    .line 95
    add-int/lit8 v12, v10, -0x1

    .line 96
    .line 97
    aget v3, v3, v12

    .line 98
    .line 99
    sub-float/2addr v11, v3

    .line 100
    move/from16 p0, v4

    .line 101
    .line 102
    move-wide/from16 v17, v5

    .line 103
    .line 104
    float-to-double v4, v11

    .line 105
    iget-object v6, v9, LX1/h;->b:[D

    .line 106
    .line 107
    aget-wide v10, v6, v10

    .line 108
    .line 109
    aget-wide v19, v6, v12

    .line 110
    .line 111
    sub-double v10, v10, v19

    .line 112
    .line 113
    div-double/2addr v4, v10

    .line 114
    iget-object v6, v9, LX1/h;->c:[D

    .line 115
    .line 116
    aget-wide v10, v6, v12

    .line 117
    .line 118
    const-wide/high16 v21, 0x4000000000000000L    # 2.0

    .line 119
    .line 120
    float-to-double v13, v3

    .line 121
    mul-double v23, v4, v19

    .line 122
    .line 123
    sub-double v13, v13, v23

    .line 124
    .line 125
    sub-double v23, v1, v19

    .line 126
    .line 127
    mul-double v23, v23, v13

    .line 128
    .line 129
    add-double v23, v23, v10

    .line 130
    .line 131
    mul-double/2addr v1, v1

    .line 132
    mul-double v19, v19, v19

    .line 133
    .line 134
    sub-double v1, v1, v19

    .line 135
    .line 136
    mul-double/2addr v1, v4

    .line 137
    div-double v1, v1, v21

    .line 138
    .line 139
    add-double v10, v1, v23

    .line 140
    .line 141
    :goto_2
    add-double/2addr v10, v7

    .line 142
    iget v1, v9, LX1/h;->e:I

    .line 143
    .line 144
    const-wide v2, 0x401921fb54442d18L    # 6.283185307179586

    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    const-wide/high16 v4, 0x4010000000000000L    # 4.0

    .line 150
    .line 151
    packed-switch v1, :pswitch_data_0

    .line 152
    .line 153
    .line 154
    mul-double/2addr v2, v10

    .line 155
    invoke-static {v2, v3}, Ljava/lang/Math;->sin(D)D

    .line 156
    .line 157
    .line 158
    move-result-wide v1

    .line 159
    goto :goto_4

    .line 160
    :pswitch_0
    iget-object v1, v9, LX1/h;->d:LX1/g;

    .line 161
    .line 162
    rem-double/2addr v10, v15

    .line 163
    invoke-virtual {v1, v10, v11}, LX1/g;->b(D)D

    .line 164
    .line 165
    .line 166
    move-result-wide v1

    .line 167
    goto :goto_4

    .line 168
    :pswitch_1
    mul-double/2addr v10, v4

    .line 169
    rem-double/2addr v10, v4

    .line 170
    sub-double v10, v10, v21

    .line 171
    .line 172
    invoke-static {v10, v11}, Ljava/lang/Math;->abs(D)D

    .line 173
    .line 174
    .line 175
    move-result-wide v1

    .line 176
    sub-double v1, v15, v1

    .line 177
    .line 178
    mul-double/2addr v1, v1

    .line 179
    :goto_3
    sub-double v1, v15, v1

    .line 180
    .line 181
    goto :goto_4

    .line 182
    :pswitch_2
    add-double/2addr v7, v10

    .line 183
    mul-double/2addr v7, v2

    .line 184
    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    .line 185
    .line 186
    .line 187
    move-result-wide v1

    .line 188
    goto :goto_4

    .line 189
    :pswitch_3
    mul-double v10, v10, v21

    .line 190
    .line 191
    add-double/2addr v10, v15

    .line 192
    rem-double v10, v10, v21

    .line 193
    .line 194
    sub-double v1, v15, v10

    .line 195
    .line 196
    goto :goto_4

    .line 197
    :pswitch_4
    mul-double v10, v10, v21

    .line 198
    .line 199
    add-double/2addr v10, v15

    .line 200
    rem-double v10, v10, v21

    .line 201
    .line 202
    sub-double v1, v10, v15

    .line 203
    .line 204
    goto :goto_4

    .line 205
    :pswitch_5
    mul-double/2addr v10, v4

    .line 206
    add-double/2addr v10, v15

    .line 207
    rem-double/2addr v10, v4

    .line 208
    sub-double v10, v10, v21

    .line 209
    .line 210
    invoke-static {v10, v11}, Ljava/lang/Math;->abs(D)D

    .line 211
    .line 212
    .line 213
    move-result-wide v1

    .line 214
    goto :goto_3

    .line 215
    :pswitch_6
    const-wide/high16 v1, 0x3fe0000000000000L    # 0.5

    .line 216
    .line 217
    rem-double/2addr v10, v15

    .line 218
    sub-double/2addr v1, v10

    .line 219
    invoke-static {v1, v2}, Ljava/lang/Math;->signum(D)D

    .line 220
    .line 221
    .line 222
    move-result-wide v1

    .line 223
    :goto_4
    iget-object v0, v0, LX1/e$a;->h:[D

    .line 224
    .line 225
    aget-wide v3, v0, p0

    .line 226
    .line 227
    mul-double/2addr v1, v3

    .line 228
    add-double v1, v1, v17

    .line 229
    .line 230
    double-to-float v0, v1

    .line 231
    return v0

    .line 232
    nop

    .line 233
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public b(Landroidx/constraintlayout/widget/a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final c()V
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LX1/e;->f:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v3, LX1/d;

    .line 13
    .line 14
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-static {v1, v3}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 18
    .line 19
    .line 20
    new-array v3, v2, [D

    .line 21
    .line 22
    const/4 v4, 0x2

    .line 23
    new-array v5, v4, [I

    .line 24
    .line 25
    const/4 v6, 0x1

    .line 26
    const/4 v7, 0x3

    .line 27
    aput v7, v5, v6

    .line 28
    .line 29
    const/4 v8, 0x0

    .line 30
    aput v2, v5, v8

    .line 31
    .line 32
    sget-object v9, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 33
    .line 34
    invoke-static {v9, v5}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    check-cast v5, [[D

    .line 39
    .line 40
    new-instance v10, LX1/e$a;

    .line 41
    .line 42
    iget v11, v0, LX1/e;->c:I

    .line 43
    .line 44
    iget-object v12, v0, LX1/e;->d:Ljava/lang/String;

    .line 45
    .line 46
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    new-instance v13, LX1/h;

    .line 50
    .line 51
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 52
    .line 53
    .line 54
    new-array v14, v8, [F

    .line 55
    .line 56
    iput-object v14, v13, LX1/h;->a:[F

    .line 57
    .line 58
    new-array v14, v8, [D

    .line 59
    .line 60
    iput-object v14, v13, LX1/h;->b:[D

    .line 61
    .line 62
    iput-object v13, v10, LX1/e$a;->a:LX1/h;

    .line 63
    .line 64
    iput v11, v13, LX1/h;->e:I

    .line 65
    .line 66
    if-eqz v12, :cond_4

    .line 67
    .line 68
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 69
    .line 70
    .line 71
    move-result v11

    .line 72
    div-int/2addr v11, v4

    .line 73
    new-array v11, v11, [D

    .line 74
    .line 75
    move/from16 v16, v7

    .line 76
    .line 77
    const/16 v7, 0x28

    .line 78
    .line 79
    invoke-virtual {v12, v7}, Ljava/lang/String;->indexOf(I)I

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    add-int/2addr v7, v6

    .line 84
    move/from16 v17, v8

    .line 85
    .line 86
    const/16 v8, 0x2c

    .line 87
    .line 88
    invoke-virtual {v12, v8, v7}, Ljava/lang/String;->indexOf(II)I

    .line 89
    .line 90
    .line 91
    move-result v18

    .line 92
    move/from16 v19, v18

    .line 93
    .line 94
    move/from16 v18, v6

    .line 95
    .line 96
    move/from16 v6, v19

    .line 97
    .line 98
    move/from16 v19, v17

    .line 99
    .line 100
    const-wide/high16 v20, 0x3ff0000000000000L    # 1.0

    .line 101
    .line 102
    :goto_0
    const/4 v14, -0x1

    .line 103
    if-eq v6, v14, :cond_1

    .line 104
    .line 105
    invoke-virtual {v12, v7, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    invoke-virtual {v7}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    add-int/lit8 v14, v19, 0x1

    .line 114
    .line 115
    invoke-static {v7}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 116
    .line 117
    .line 118
    move-result-wide v22

    .line 119
    aput-wide v22, v11, v19

    .line 120
    .line 121
    add-int/lit8 v7, v6, 0x1

    .line 122
    .line 123
    invoke-virtual {v12, v8, v7}, Ljava/lang/String;->indexOf(II)I

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    move/from16 v19, v14

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_1
    const/16 v6, 0x29

    .line 131
    .line 132
    invoke-virtual {v12, v6, v7}, Ljava/lang/String;->indexOf(II)I

    .line 133
    .line 134
    .line 135
    move-result v6

    .line 136
    invoke-virtual {v12, v7, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    add-int/lit8 v7, v19, 0x1

    .line 145
    .line 146
    invoke-static {v6}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 147
    .line 148
    .line 149
    move-result-wide v14

    .line 150
    aput-wide v14, v11, v19

    .line 151
    .line 152
    invoke-static {v11, v7}, Ljava/util/Arrays;->copyOf([DI)[D

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    array-length v7, v6

    .line 157
    mul-int/lit8 v7, v7, 0x3

    .line 158
    .line 159
    sub-int/2addr v7, v4

    .line 160
    array-length v8, v6

    .line 161
    add-int/lit8 v8, v8, -0x1

    .line 162
    .line 163
    int-to-double v11, v8

    .line 164
    div-double v14, v20, v11

    .line 165
    .line 166
    new-array v11, v4, [I

    .line 167
    .line 168
    aput v18, v11, v18

    .line 169
    .line 170
    aput v7, v11, v17

    .line 171
    .line 172
    invoke-static {v9, v11}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v11

    .line 176
    check-cast v11, [[D

    .line 177
    .line 178
    new-array v7, v7, [D

    .line 179
    .line 180
    move/from16 v19, v4

    .line 181
    .line 182
    move/from16 v12, v17

    .line 183
    .line 184
    :goto_1
    array-length v4, v6

    .line 185
    if-ge v12, v4, :cond_3

    .line 186
    .line 187
    aget-wide v22, v6, v12

    .line 188
    .line 189
    add-int v4, v12, v8

    .line 190
    .line 191
    aget-object v24, v11, v4

    .line 192
    .line 193
    aput-wide v22, v24, v17

    .line 194
    .line 195
    move-wide/from16 v24, v14

    .line 196
    .line 197
    int-to-double v14, v12

    .line 198
    mul-double v14, v14, v24

    .line 199
    .line 200
    aput-wide v14, v7, v4

    .line 201
    .line 202
    if-lez v12, :cond_2

    .line 203
    .line 204
    mul-int/lit8 v4, v8, 0x2

    .line 205
    .line 206
    add-int/2addr v4, v12

    .line 207
    aget-object v26, v11, v4

    .line 208
    .line 209
    add-double v27, v22, v20

    .line 210
    .line 211
    aput-wide v27, v26, v17

    .line 212
    .line 213
    add-double v26, v14, v20

    .line 214
    .line 215
    aput-wide v26, v7, v4

    .line 216
    .line 217
    add-int/lit8 v4, v12, -0x1

    .line 218
    .line 219
    aget-object v26, v11, v4

    .line 220
    .line 221
    sub-double v22, v22, v20

    .line 222
    .line 223
    sub-double v22, v22, v24

    .line 224
    .line 225
    aput-wide v22, v26, v17

    .line 226
    .line 227
    const-wide/high16 v22, -0x4010000000000000L    # -1.0

    .line 228
    .line 229
    add-double v14, v14, v22

    .line 230
    .line 231
    sub-double v14, v14, v24

    .line 232
    .line 233
    aput-wide v14, v7, v4

    .line 234
    .line 235
    :cond_2
    add-int/lit8 v12, v12, 0x1

    .line 236
    .line 237
    move-wide/from16 v14, v24

    .line 238
    .line 239
    goto :goto_1

    .line 240
    :cond_3
    new-instance v4, LX1/g;

    .line 241
    .line 242
    invoke-direct {v4, v7, v11}, LX1/g;-><init>([D[[D)V

    .line 243
    .line 244
    .line 245
    iput-object v4, v13, LX1/h;->d:LX1/g;

    .line 246
    .line 247
    goto :goto_2

    .line 248
    :cond_4
    move/from16 v19, v4

    .line 249
    .line 250
    move/from16 v18, v6

    .line 251
    .line 252
    move/from16 v16, v7

    .line 253
    .line 254
    move/from16 v17, v8

    .line 255
    .line 256
    const-wide/high16 v20, 0x3ff0000000000000L    # 1.0

    .line 257
    .line 258
    :goto_2
    new-array v4, v2, [F

    .line 259
    .line 260
    iput-object v4, v10, LX1/e$a;->b:[F

    .line 261
    .line 262
    new-array v4, v2, [D

    .line 263
    .line 264
    iput-object v4, v10, LX1/e$a;->c:[D

    .line 265
    .line 266
    new-array v4, v2, [F

    .line 267
    .line 268
    iput-object v4, v10, LX1/e$a;->d:[F

    .line 269
    .line 270
    new-array v4, v2, [F

    .line 271
    .line 272
    iput-object v4, v10, LX1/e$a;->e:[F

    .line 273
    .line 274
    new-array v4, v2, [F

    .line 275
    .line 276
    iput-object v4, v10, LX1/e$a;->f:[F

    .line 277
    .line 278
    new-array v2, v2, [F

    .line 279
    .line 280
    iput-object v10, v0, LX1/e;->a:LX1/e$a;

    .line 281
    .line 282
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    move/from16 v2, v17

    .line 287
    .line 288
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 289
    .line 290
    .line 291
    move-result v4

    .line 292
    if-eqz v4, :cond_5

    .line 293
    .line 294
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v4

    .line 298
    check-cast v4, LX1/e$b;

    .line 299
    .line 300
    iget v6, v4, LX1/e$b;->d:F

    .line 301
    .line 302
    float-to-double v7, v6

    .line 303
    const-wide v10, 0x3f847ae147ae147bL    # 0.01

    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    mul-double/2addr v7, v10

    .line 309
    aput-wide v7, v3, v2

    .line 310
    .line 311
    aget-object v7, v5, v2

    .line 312
    .line 313
    iget v8, v4, LX1/e$b;->b:F

    .line 314
    .line 315
    float-to-double v10, v8

    .line 316
    aput-wide v10, v7, v17

    .line 317
    .line 318
    iget v10, v4, LX1/e$b;->c:F

    .line 319
    .line 320
    float-to-double v11, v10

    .line 321
    aput-wide v11, v7, v18

    .line 322
    .line 323
    iget v11, v4, LX1/e$b;->e:F

    .line 324
    .line 325
    float-to-double v12, v11

    .line 326
    aput-wide v12, v7, v19

    .line 327
    .line 328
    iget-object v7, v0, LX1/e;->a:LX1/e$a;

    .line 329
    .line 330
    iget v4, v4, LX1/e$b;->a:I

    .line 331
    .line 332
    int-to-double v12, v4

    .line 333
    const-wide/high16 v14, 0x4059000000000000L    # 100.0

    .line 334
    .line 335
    div-double/2addr v12, v14

    .line 336
    iget-object v4, v7, LX1/e$a;->c:[D

    .line 337
    .line 338
    aput-wide v12, v4, v2

    .line 339
    .line 340
    iget-object v4, v7, LX1/e$a;->d:[F

    .line 341
    .line 342
    aput v6, v4, v2

    .line 343
    .line 344
    iget-object v4, v7, LX1/e$a;->e:[F

    .line 345
    .line 346
    aput v10, v4, v2

    .line 347
    .line 348
    iget-object v4, v7, LX1/e$a;->f:[F

    .line 349
    .line 350
    aput v11, v4, v2

    .line 351
    .line 352
    iget-object v4, v7, LX1/e$a;->b:[F

    .line 353
    .line 354
    aput v8, v4, v2

    .line 355
    .line 356
    add-int/lit8 v2, v2, 0x1

    .line 357
    .line 358
    goto :goto_3

    .line 359
    :cond_5
    iget-object v0, v0, LX1/e;->a:LX1/e$a;

    .line 360
    .line 361
    iget-object v1, v0, LX1/e$a;->c:[D

    .line 362
    .line 363
    array-length v2, v1

    .line 364
    move/from16 v4, v19

    .line 365
    .line 366
    new-array v6, v4, [I

    .line 367
    .line 368
    aput v16, v6, v18

    .line 369
    .line 370
    aput v2, v6, v17

    .line 371
    .line 372
    invoke-static {v9, v6}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    check-cast v2, [[D

    .line 377
    .line 378
    iget-object v6, v0, LX1/e$a;->b:[F

    .line 379
    .line 380
    array-length v7, v6

    .line 381
    add-int/2addr v7, v4

    .line 382
    new-array v7, v7, [D

    .line 383
    .line 384
    iput-object v7, v0, LX1/e$a;->h:[D

    .line 385
    .line 386
    array-length v7, v6

    .line 387
    add-int/2addr v7, v4

    .line 388
    new-array v4, v7, [D

    .line 389
    .line 390
    aget-wide v7, v1, v17

    .line 391
    .line 392
    const-wide/16 v9, 0x0

    .line 393
    .line 394
    cmpl-double v4, v7, v9

    .line 395
    .line 396
    iget-object v7, v0, LX1/e$a;->d:[F

    .line 397
    .line 398
    iget-object v8, v0, LX1/e$a;->a:LX1/h;

    .line 399
    .line 400
    if-lez v4, :cond_6

    .line 401
    .line 402
    aget v4, v7, v17

    .line 403
    .line 404
    invoke-virtual {v8, v9, v10, v4}, LX1/h;->a(DF)V

    .line 405
    .line 406
    .line 407
    :cond_6
    array-length v4, v1

    .line 408
    add-int/lit8 v4, v4, -0x1

    .line 409
    .line 410
    aget-wide v11, v1, v4

    .line 411
    .line 412
    cmpg-double v11, v11, v20

    .line 413
    .line 414
    if-gez v11, :cond_7

    .line 415
    .line 416
    aget v4, v7, v4

    .line 417
    .line 418
    move-wide/from16 v11, v20

    .line 419
    .line 420
    invoke-virtual {v8, v11, v12, v4}, LX1/h;->a(DF)V

    .line 421
    .line 422
    .line 423
    :cond_7
    move/from16 v4, v17

    .line 424
    .line 425
    :goto_4
    array-length v11, v2

    .line 426
    if-ge v4, v11, :cond_8

    .line 427
    .line 428
    aget-object v11, v2, v4

    .line 429
    .line 430
    iget-object v12, v0, LX1/e$a;->e:[F

    .line 431
    .line 432
    aget v12, v12, v4

    .line 433
    .line 434
    float-to-double v12, v12

    .line 435
    aput-wide v12, v11, v17

    .line 436
    .line 437
    iget-object v12, v0, LX1/e$a;->f:[F

    .line 438
    .line 439
    aget v12, v12, v4

    .line 440
    .line 441
    float-to-double v12, v12

    .line 442
    aput-wide v12, v11, v18

    .line 443
    .line 444
    aget v12, v6, v4

    .line 445
    .line 446
    float-to-double v12, v12

    .line 447
    const/16 v19, 0x2

    .line 448
    .line 449
    aput-wide v12, v11, v19

    .line 450
    .line 451
    aget-wide v11, v1, v4

    .line 452
    .line 453
    aget v13, v7, v4

    .line 454
    .line 455
    invoke-virtual {v8, v11, v12, v13}, LX1/h;->a(DF)V

    .line 456
    .line 457
    .line 458
    add-int/lit8 v4, v4, 0x1

    .line 459
    .line 460
    goto :goto_4

    .line 461
    :cond_8
    move-wide v6, v9

    .line 462
    move/from16 v4, v17

    .line 463
    .line 464
    :goto_5
    iget-object v11, v8, LX1/h;->a:[F

    .line 465
    .line 466
    array-length v12, v11

    .line 467
    if-ge v4, v12, :cond_9

    .line 468
    .line 469
    aget v11, v11, v4

    .line 470
    .line 471
    float-to-double v11, v11

    .line 472
    add-double/2addr v6, v11

    .line 473
    add-int/lit8 v4, v4, 0x1

    .line 474
    .line 475
    goto :goto_5

    .line 476
    :cond_9
    move-wide v11, v9

    .line 477
    move/from16 v4, v18

    .line 478
    .line 479
    :goto_6
    iget-object v13, v8, LX1/h;->a:[F

    .line 480
    .line 481
    array-length v14, v13

    .line 482
    const/high16 v15, 0x40000000    # 2.0f

    .line 483
    .line 484
    if-ge v4, v14, :cond_a

    .line 485
    .line 486
    add-int/lit8 v14, v4, -0x1

    .line 487
    .line 488
    aget v16, v13, v14

    .line 489
    .line 490
    aget v13, v13, v4

    .line 491
    .line 492
    add-float v16, v16, v13

    .line 493
    .line 494
    div-float v13, v16, v15

    .line 495
    .line 496
    iget-object v15, v8, LX1/h;->b:[D

    .line 497
    .line 498
    aget-wide v19, v15, v4

    .line 499
    .line 500
    aget-wide v14, v15, v14

    .line 501
    .line 502
    sub-double v19, v19, v14

    .line 503
    .line 504
    float-to-double v13, v13

    .line 505
    mul-double v19, v19, v13

    .line 506
    .line 507
    add-double v11, v19, v11

    .line 508
    .line 509
    add-int/lit8 v4, v4, 0x1

    .line 510
    .line 511
    goto :goto_6

    .line 512
    :cond_a
    move/from16 v4, v17

    .line 513
    .line 514
    :goto_7
    iget-object v13, v8, LX1/h;->a:[F

    .line 515
    .line 516
    array-length v14, v13

    .line 517
    if-ge v4, v14, :cond_b

    .line 518
    .line 519
    aget v14, v13, v4

    .line 520
    .line 521
    move-wide/from16 v19, v9

    .line 522
    .line 523
    div-double v9, v6, v11

    .line 524
    .line 525
    double-to-float v9, v9

    .line 526
    mul-float/2addr v14, v9

    .line 527
    aput v14, v13, v4

    .line 528
    .line 529
    add-int/lit8 v4, v4, 0x1

    .line 530
    .line 531
    move-wide/from16 v9, v19

    .line 532
    .line 533
    goto :goto_7

    .line 534
    :cond_b
    move-wide/from16 v19, v9

    .line 535
    .line 536
    iget-object v4, v8, LX1/h;->c:[D

    .line 537
    .line 538
    aput-wide v19, v4, v17

    .line 539
    .line 540
    move/from16 v4, v18

    .line 541
    .line 542
    :goto_8
    iget-object v6, v8, LX1/h;->a:[F

    .line 543
    .line 544
    array-length v7, v6

    .line 545
    if-ge v4, v7, :cond_c

    .line 546
    .line 547
    add-int/lit8 v7, v4, -0x1

    .line 548
    .line 549
    aget v9, v6, v7

    .line 550
    .line 551
    aget v6, v6, v4

    .line 552
    .line 553
    add-float/2addr v9, v6

    .line 554
    div-float/2addr v9, v15

    .line 555
    iget-object v6, v8, LX1/h;->b:[D

    .line 556
    .line 557
    aget-wide v10, v6, v4

    .line 558
    .line 559
    aget-wide v12, v6, v7

    .line 560
    .line 561
    sub-double/2addr v10, v12

    .line 562
    iget-object v6, v8, LX1/h;->c:[D

    .line 563
    .line 564
    aget-wide v12, v6, v7

    .line 565
    .line 566
    move-object v14, v6

    .line 567
    float-to-double v6, v9

    .line 568
    mul-double/2addr v10, v6

    .line 569
    add-double/2addr v10, v12

    .line 570
    aput-wide v10, v14, v4

    .line 571
    .line 572
    add-int/lit8 v4, v4, 0x1

    .line 573
    .line 574
    goto :goto_8

    .line 575
    :cond_c
    array-length v4, v1

    .line 576
    move/from16 v6, v18

    .line 577
    .line 578
    if-le v4, v6, :cond_d

    .line 579
    .line 580
    move/from16 v4, v17

    .line 581
    .line 582
    invoke-static {v4, v1, v2}, LX1/b;->a(I[D[[D)LX1/b;

    .line 583
    .line 584
    .line 585
    move-result-object v1

    .line 586
    iput-object v1, v0, LX1/e$a;->g:LX1/b;

    .line 587
    .line 588
    goto :goto_9

    .line 589
    :cond_d
    move/from16 v4, v17

    .line 590
    .line 591
    const/4 v1, 0x0

    .line 592
    iput-object v1, v0, LX1/e$a;->g:LX1/b;

    .line 593
    .line 594
    :goto_9
    invoke-static {v4, v3, v5}, LX1/b;->a(I[D[[D)LX1/b;

    .line 595
    .line 596
    .line 597
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, LX1/e;->b:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/text/DecimalFormat;

    .line 4
    .line 5
    const-string v2, "##.##"

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, LX1/e;->f:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, LX1/e$b;

    .line 27
    .line 28
    const-string v3, "["

    .line 29
    .line 30
    invoke-static {v0, v3}, LA/e;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget v3, v2, LX1/e$b;->a:I

    .line 35
    .line 36
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v3, " , "

    .line 40
    .line 41
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    iget v2, v2, LX1/e$b;->b:F

    .line 45
    .line 46
    float-to-double v2, v2

    .line 47
    invoke-virtual {v1, v2, v3}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v2, "] "

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    return-object v0
.end method
