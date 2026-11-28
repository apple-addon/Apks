.class public final Lcom/apple/android/music/player2/c0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:F

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lz0/s0;

.field public final synthetic f:Lz0/t0;

.field public final synthetic g:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "LO1/f;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;Ljava/lang/String;FLz0/t0;Lz0/s0;Lz0/t0;Lz0/D1;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/c0;->a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player2/c0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/player2/c0;->c:F

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player2/c0;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/player2/c0;->e:Lz0/s0;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/player2/c0;->f:Lz0/t0;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/player2/c0;->g:Lz0/D1;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/player2/c0;->h:Lz0/t0;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v11, p1

    .line 4
    .line 5
    check-cast v11, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v11}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v11}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_4

    .line 31
    .line 32
    :cond_1
    :goto_0
    iget-object v4, v0, Lcom/apple/android/music/player2/c0;->a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 33
    .line 34
    invoke-virtual {v4}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getDisableScrubbing()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    const/4 v10, 0x1

    .line 39
    xor-int/2addr v1, v10

    .line 40
    invoke-virtual {v4}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getTotalDurationMillis()J

    .line 41
    .line 42
    .line 43
    move-result-wide v5

    .line 44
    const-wide/16 v7, 0x1

    .line 45
    .line 46
    cmp-long v3, v5, v7

    .line 47
    .line 48
    if-gez v3, :cond_2

    .line 49
    .line 50
    move-wide v5, v7

    .line 51
    :cond_2
    iget-object v7, v0, Lcom/apple/android/music/player2/c0;->d:Lz0/t0;

    .line 52
    .line 53
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Ljava/lang/Boolean;

    .line 58
    .line 59
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    iget-object v12, v0, Lcom/apple/android/music/player2/c0;->e:Lz0/s0;

    .line 64
    .line 65
    if-eqz v3, :cond_3

    .line 66
    .line 67
    invoke-interface {v12}, Lz0/s0;->m()J

    .line 68
    .line 69
    .line 70
    move-result-wide v8

    .line 71
    goto :goto_1

    .line 72
    :cond_3
    invoke-virtual {v4}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getDisableScrubbing()Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_4

    .line 77
    .line 78
    invoke-virtual {v4}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getTotalDurationMillis()J

    .line 79
    .line 80
    .line 81
    move-result-wide v8

    .line 82
    goto :goto_1

    .line 83
    :cond_4
    iget-object v3, v0, Lcom/apple/android/music/player2/c0;->f:Lz0/t0;

    .line 84
    .line 85
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    check-cast v3, Ljava/lang/Number;

    .line 90
    .line 91
    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    .line 92
    .line 93
    .line 94
    move-result-wide v8

    .line 95
    :goto_1
    long-to-float v3, v8

    .line 96
    long-to-float v8, v5

    .line 97
    div-float v13, v3, v8

    .line 98
    .line 99
    new-instance v14, Lui/a;

    .line 100
    .line 101
    const/4 v3, 0x0

    .line 102
    const/high16 v8, 0x3f800000    # 1.0f

    .line 103
    .line 104
    invoke-direct {v14, v3, v8}, Lui/a;-><init>(FF)V

    .line 105
    .line 106
    .line 107
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 108
    .line 109
    iget-object v8, v0, Lcom/apple/android/music/player2/c0;->b:Ljava/lang/String;

    .line 110
    .line 111
    invoke-static {v3, v8}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 112
    .line 113
    .line 114
    move-result-object v15

    .line 115
    sget v3, Ly0/M;->l:F

    .line 116
    .line 117
    int-to-float v2, v2

    .line 118
    div-float/2addr v3, v2

    .line 119
    iget v8, v0, Lcom/apple/android/music/player2/c0;->c:F

    .line 120
    .line 121
    sub-float/2addr v8, v3

    .line 122
    iget-object v3, v0, Lcom/apple/android/music/player2/c0;->g:Lz0/D1;

    .line 123
    .line 124
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v9

    .line 128
    check-cast v9, LO1/f;

    .line 129
    .line 130
    iget v9, v9, LO1/f;->a:F

    .line 131
    .line 132
    div-float/2addr v9, v2

    .line 133
    add-float v16, v9, v8

    .line 134
    .line 135
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v9

    .line 139
    check-cast v9, LO1/f;

    .line 140
    .line 141
    iget v9, v9, LO1/f;->a:F

    .line 142
    .line 143
    div-float/2addr v9, v2

    .line 144
    add-float v18, v9, v8

    .line 145
    .line 146
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    check-cast v8, LO1/f;

    .line 151
    .line 152
    iget v8, v8, LO1/f;->a:F

    .line 153
    .line 154
    sget v9, Lcom/apple/android/music/player2/K;->b:F

    .line 155
    .line 156
    sub-float/2addr v8, v9

    .line 157
    div-float v19, v8, v2

    .line 158
    .line 159
    const/16 v17, 0x0

    .line 160
    .line 161
    const/16 v20, 0x2

    .line 162
    .line 163
    invoke-static/range {v15 .. v20}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    const v8, -0x5236b6b9

    .line 168
    .line 169
    .line 170
    invoke-interface {v11, v8}, Lz0/n;->P(I)V

    .line 171
    .line 172
    .line 173
    invoke-interface {v11, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v8

    .line 177
    invoke-interface {v11, v5, v6}, Lz0/n;->f(J)Z

    .line 178
    .line 179
    .line 180
    move-result v9

    .line 181
    or-int/2addr v8, v9

    .line 182
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 187
    .line 188
    if-nez v8, :cond_5

    .line 189
    .line 190
    if-ne v9, v15, :cond_6

    .line 191
    .line 192
    :cond_5
    move-object v8, v3

    .line 193
    goto :goto_2

    .line 194
    :cond_6
    move-object v0, v3

    .line 195
    goto :goto_3

    .line 196
    :goto_2
    new-instance v3, Lcom/apple/android/music/player2/Z;

    .line 197
    .line 198
    move-object v9, v8

    .line 199
    iget-object v8, v0, Lcom/apple/android/music/player2/c0;->h:Lz0/t0;

    .line 200
    .line 201
    iget-object v0, v0, Lcom/apple/android/music/player2/c0;->e:Lz0/s0;

    .line 202
    .line 203
    move-object/from16 v21, v9

    .line 204
    .line 205
    move-object v9, v0

    .line 206
    move-object/from16 v0, v21

    .line 207
    .line 208
    invoke-direct/range {v3 .. v9}, Lcom/apple/android/music/player2/Z;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;JLz0/t0;Lz0/t0;Lz0/s0;)V

    .line 209
    .line 210
    .line 211
    invoke-interface {v11, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    move-object v9, v3

    .line 215
    :goto_3
    check-cast v9, Loi/l;

    .line 216
    .line 217
    invoke-interface {v11}, Lz0/n;->J()V

    .line 218
    .line 219
    .line 220
    const v3, -0x52363096

    .line 221
    .line 222
    .line 223
    invoke-interface {v11, v3}, Lz0/n;->P(I)V

    .line 224
    .line 225
    .line 226
    invoke-interface {v11, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v3

    .line 230
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    if-nez v3, :cond_7

    .line 235
    .line 236
    if-ne v5, v15, :cond_8

    .line 237
    .line 238
    :cond_7
    new-instance v5, Lcom/apple/android/music/player2/a0;

    .line 239
    .line 240
    invoke-direct {v5, v4, v12, v7}, Lcom/apple/android/music/player2/a0;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;Lz0/s0;Lz0/t0;)V

    .line 241
    .line 242
    .line 243
    invoke-interface {v11, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    :cond_8
    move-object v4, v5

    .line 247
    check-cast v4, Loi/a;

    .line 248
    .line 249
    invoke-interface {v11}, Lz0/n;->J()V

    .line 250
    .line 251
    .line 252
    sget-object v8, Lcom/apple/android/music/player2/b;->a:LH0/h;

    .line 253
    .line 254
    new-instance v3, Lcom/apple/android/music/player2/b0;

    .line 255
    .line 256
    invoke-direct {v3, v1, v0}, Lcom/apple/android/music/player2/b0;-><init>(ZLz0/D1;)V

    .line 257
    .line 258
    .line 259
    const v0, -0x3041c316

    .line 260
    .line 261
    .line 262
    invoke-static {v0, v10, v3, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    move v3, v13

    .line 267
    const/4 v13, 0x0

    .line 268
    move-object v10, v14

    .line 269
    const/16 v14, 0xe0

    .line 270
    .line 271
    const/4 v5, 0x0

    .line 272
    const/4 v6, 0x0

    .line 273
    const/4 v7, 0x0

    .line 274
    const/high16 v12, 0x36000000

    .line 275
    .line 276
    move-object/from16 v21, v9

    .line 277
    .line 278
    move-object v9, v0

    .line 279
    move v0, v3

    .line 280
    move v3, v1

    .line 281
    move-object/from16 v1, v21

    .line 282
    .line 283
    invoke-static/range {v0 .. v14}, Lw0/D4;->a(FLoi/l;LO0/i;ZLoi/a;Lw0/r4;LQ/k;ILH0/h;LH0/h;Lui/b;Lz0/n;III)V

    .line 284
    .line 285
    .line 286
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 287
    .line 288
    return-object v0
.end method
