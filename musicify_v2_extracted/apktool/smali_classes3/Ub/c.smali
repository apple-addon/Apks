.class public final synthetic LUb/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:LI/c;

.field public final synthetic c:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(ZLI/c;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LUb/c;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, LUb/c;->b:LI/c;

    .line 7
    .line 8
    iput-object p3, p0, LUb/c;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS0/f;

    .line 6
    .line 7
    const-string v2, "$this$drawWithCache"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, LV0/A;->a()[F

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const/4 v3, 0x0

    .line 17
    const/high16 v4, 0x3f800000    # 1.0f

    .line 18
    .line 19
    aput v4, v2, v3

    .line 20
    .line 21
    const/4 v5, 0x1

    .line 22
    const/4 v6, 0x0

    .line 23
    aput v6, v2, v5

    .line 24
    .line 25
    const/4 v5, 0x2

    .line 26
    aput v6, v2, v5

    .line 27
    .line 28
    const/4 v5, 0x3

    .line 29
    aput v6, v2, v5

    .line 30
    .line 31
    const/4 v5, 0x4

    .line 32
    aput v6, v2, v5

    .line 33
    .line 34
    const/4 v5, 0x5

    .line 35
    aput v6, v2, v5

    .line 36
    .line 37
    const/4 v5, 0x6

    .line 38
    aput v4, v2, v5

    .line 39
    .line 40
    const/4 v7, 0x7

    .line 41
    aput v6, v2, v7

    .line 42
    .line 43
    const/16 v7, 0x8

    .line 44
    .line 45
    aput v6, v2, v7

    .line 46
    .line 47
    const/16 v7, 0x9

    .line 48
    .line 49
    aput v6, v2, v7

    .line 50
    .line 51
    const/16 v7, 0xa

    .line 52
    .line 53
    aput v6, v2, v7

    .line 54
    .line 55
    const/16 v7, 0xb

    .line 56
    .line 57
    aput v6, v2, v7

    .line 58
    .line 59
    const/16 v7, 0xc

    .line 60
    .line 61
    aput v4, v2, v7

    .line 62
    .line 63
    const/16 v8, 0xd

    .line 64
    .line 65
    aput v6, v2, v8

    .line 66
    .line 67
    const/16 v8, 0xe

    .line 68
    .line 69
    aput v6, v2, v8

    .line 70
    .line 71
    const/16 v8, 0xf

    .line 72
    .line 73
    aput v6, v2, v8

    .line 74
    .line 75
    const/16 v8, 0x10

    .line 76
    .line 77
    aput v6, v2, v8

    .line 78
    .line 79
    const/16 v8, 0x11

    .line 80
    .line 81
    aput v6, v2, v8

    .line 82
    .line 83
    const/16 v8, 0x12

    .line 84
    .line 85
    aput v4, v2, v8

    .line 86
    .line 87
    const/16 v9, 0x13

    .line 88
    .line 89
    aput v6, v2, v9

    .line 90
    .line 91
    const v9, 0x3f19999a    # 0.6f

    .line 92
    .line 93
    .line 94
    aput v9, v2, v3

    .line 95
    .line 96
    aput v9, v2, v5

    .line 97
    .line 98
    aput v9, v2, v7

    .line 99
    .line 100
    aput v4, v2, v8

    .line 101
    .line 102
    new-instance v3, LV0/B;

    .line 103
    .line 104
    invoke-direct {v3, v2}, LV0/B;-><init>([F)V

    .line 105
    .line 106
    .line 107
    invoke-static {}, LV0/j;->a()LV0/i;

    .line 108
    .line 109
    .line 110
    move-result-object v15

    .line 111
    invoke-virtual {v15, v3}, LV0/i;->l(LV0/z;)V

    .line 112
    .line 113
    .line 114
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    sget-wide v3, LV0/y;->h:J

    .line 119
    .line 120
    new-instance v5, LV0/y;

    .line 121
    .line 122
    invoke-direct {v5, v3, v4}, LV0/y;-><init>(J)V

    .line 123
    .line 124
    .line 125
    new-instance v7, Lkotlin/Pair;

    .line 126
    .line 127
    invoke-direct {v7, v2, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    const v2, 0x3dcac084    # 0.09900001f

    .line 131
    .line 132
    .line 133
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    sget-wide v10, LV0/y;->e:J

    .line 138
    .line 139
    invoke-static {v10, v11, v9}, LV0/y;->b(JF)J

    .line 140
    .line 141
    .line 142
    move-result-wide v12

    .line 143
    new-instance v5, LV0/y;

    .line 144
    .line 145
    invoke-direct {v5, v12, v13}, LV0/y;-><init>(J)V

    .line 146
    .line 147
    .line 148
    new-instance v8, Lkotlin/Pair;

    .line 149
    .line 150
    invoke-direct {v8, v2, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    const v2, 0x3e28f5c3    # 0.165f

    .line 154
    .line 155
    .line 156
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    new-instance v5, LV0/y;

    .line 161
    .line 162
    invoke-direct {v5, v10, v11}, LV0/y;-><init>(J)V

    .line 163
    .line 164
    .line 165
    new-instance v12, Lkotlin/Pair;

    .line 166
    .line 167
    invoke-direct {v12, v2, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    const v2, 0x3e6c8b44    # 0.231f

    .line 171
    .line 172
    .line 173
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-static {v10, v11, v9}, LV0/y;->b(JF)J

    .line 178
    .line 179
    .line 180
    move-result-wide v9

    .line 181
    new-instance v5, LV0/y;

    .line 182
    .line 183
    invoke-direct {v5, v9, v10}, LV0/y;-><init>(J)V

    .line 184
    .line 185
    .line 186
    new-instance v9, Lkotlin/Pair;

    .line 187
    .line 188
    invoke-direct {v9, v2, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    const v2, 0x3ea8f5c3    # 0.33f

    .line 192
    .line 193
    .line 194
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    new-instance v10, LV0/y;

    .line 199
    .line 200
    invoke-direct {v10, v3, v4}, LV0/y;-><init>(J)V

    .line 201
    .line 202
    .line 203
    new-instance v3, Lkotlin/Pair;

    .line 204
    .line 205
    invoke-direct {v3, v5, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    filled-new-array {v7, v8, v12, v9, v3}, [Lkotlin/Pair;

    .line 209
    .line 210
    .line 211
    move-result-object v16

    .line 212
    const-wide/16 v17, 0x0

    .line 213
    .line 214
    const-wide/16 v19, 0x0

    .line 215
    .line 216
    const/16 v21, 0xe

    .line 217
    .line 218
    invoke-static/range {v16 .. v21}, LV0/v$a;->d([Lkotlin/Pair;JJI)LV0/S;

    .line 219
    .line 220
    .line 221
    move-result-object v17

    .line 222
    iget-object v3, v1, LS0/f;->a:LS0/b;

    .line 223
    .line 224
    invoke-interface {v3}, LS0/b;->c()J

    .line 225
    .line 226
    .line 227
    move-result-wide v3

    .line 228
    const/16 v5, 0x20

    .line 229
    .line 230
    shr-long/2addr v3, v5

    .line 231
    long-to-int v3, v3

    .line 232
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 233
    .line 234
    .line 235
    move-result v3

    .line 236
    mul-float v12, v3, v2

    .line 237
    .line 238
    iget-object v2, v1, LS0/f;->a:LS0/b;

    .line 239
    .line 240
    invoke-interface {v2}, LS0/b;->c()J

    .line 241
    .line 242
    .line 243
    move-result-wide v2

    .line 244
    shr-long/2addr v2, v5

    .line 245
    long-to-int v2, v2

    .line 246
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 247
    .line 248
    .line 249
    move-result v2

    .line 250
    sub-float v14, v2, v6

    .line 251
    .line 252
    new-instance v10, LUb/f;

    .line 253
    .line 254
    iget-object v13, v0, LUb/c;->b:LI/c;

    .line 255
    .line 256
    iget-object v2, v0, LUb/c;->c:Lz0/t0;

    .line 257
    .line 258
    iget-boolean v11, v0, LUb/c;->a:Z

    .line 259
    .line 260
    move-object/from16 v16, v2

    .line 261
    .line 262
    invoke-direct/range {v10 .. v17}, LUb/f;-><init>(ZFLI/c;FLV0/i;Lz0/t0;LV0/S;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v1, v10}, LS0/f;->d(Loi/l;)Llh/f;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    return-object v0
.end method
