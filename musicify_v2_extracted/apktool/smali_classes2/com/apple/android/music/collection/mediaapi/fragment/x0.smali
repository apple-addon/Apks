.class public final Lcom/apple/android/music/collection/mediaapi/fragment/x0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/R0;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

.field public final synthetic b:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;Lz0/t0;Lz0/t0;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x0;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x0;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x0;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x4

    .line 3
    move-object v2, p1

    .line 4
    check-cast v2, LS/R0;

    .line 5
    .line 6
    move-object/from16 v7, p2

    .line 7
    .line 8
    check-cast v7, Lz0/n;

    .line 9
    .line 10
    move-object/from16 v3, p3

    .line 11
    .line 12
    check-cast v3, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const-string v4, "values"

    .line 19
    .line 20
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    and-int/lit8 v4, v3, 0x6

    .line 24
    .line 25
    if-nez v4, :cond_1

    .line 26
    .line 27
    invoke-interface {v7, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_0

    .line 32
    .line 33
    move v4, v1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v4, 0x2

    .line 36
    :goto_0
    or-int/2addr v3, v4

    .line 37
    :cond_1
    and-int/lit8 v3, v3, 0x13

    .line 38
    .line 39
    const/16 v4, 0x12

    .line 40
    .line 41
    if-ne v3, v4, :cond_3

    .line 42
    .line 43
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    invoke-interface {v7}, Lz0/n;->I()V

    .line 51
    .line 52
    .line 53
    goto/16 :goto_3

    .line 54
    .line 55
    :cond_3
    :goto_1
    invoke-interface {v2}, LS/R0;->d()F

    .line 56
    .line 57
    .line 58
    move-result v10

    .line 59
    invoke-static {v7}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 64
    .line 65
    const/4 v9, 0x0

    .line 66
    const/16 v13, 0xd

    .line 67
    .line 68
    const/4 v11, 0x0

    .line 69
    const/4 v12, 0x0

    .line 70
    invoke-static/range {v8 .. v13}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-static {v4, v3, v0, v0}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 75
    .line 76
    .line 77
    move-result-object v9

    .line 78
    const/16 v3, 0x26

    .line 79
    .line 80
    int-to-float v4, v3

    .line 81
    const/4 v3, 0x0

    .line 82
    const/16 v8, 0xd

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    const/4 v6, 0x0

    .line 86
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/utils/ExtensionsKt;->e(LS/R0;FFFFLz0/n;I)LS/T0;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-static {v9, v2}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    sget-wide v3, LV0/y;->h:J

    .line 95
    .line 96
    sget-object v5, LV0/a0;->a:LV0/a0$a;

    .line 97
    .line 98
    invoke-static {v2, v3, v4, v5}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    sget-object v3, LS/e;->c:LS/e$l;

    .line 103
    .line 104
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 105
    .line 106
    const/4 v5, 0x0

    .line 107
    invoke-static {v3, v4, v7, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    invoke-interface {v7}, Lz0/n;->m()J

    .line 112
    .line 113
    .line 114
    move-result-wide v4

    .line 115
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    invoke-interface {v7}, Lz0/n;->q()Lz0/J0;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    invoke-static {v2, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 128
    .line 129
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 133
    .line 134
    invoke-interface {v7}, Lz0/n;->k()Lz0/c;

    .line 135
    .line 136
    .line 137
    move-result-object v8

    .line 138
    if-eqz v8, :cond_a

    .line 139
    .line 140
    invoke-interface {v7}, Lz0/n;->G()V

    .line 141
    .line 142
    .line 143
    invoke-interface {v7}, Lz0/n;->g()Z

    .line 144
    .line 145
    .line 146
    move-result v8

    .line 147
    if-eqz v8, :cond_4

    .line 148
    .line 149
    invoke-interface {v7, v6}, Lz0/n;->H(Loi/a;)V

    .line 150
    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_4
    invoke-interface {v7}, Lz0/n;->r()V

    .line 154
    .line 155
    .line 156
    :goto_2
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 157
    .line 158
    invoke-static {v3, v6, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 159
    .line 160
    .line 161
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 162
    .line 163
    invoke-static {v5, v3, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 164
    .line 165
    .line 166
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 171
    .line 172
    invoke-static {v7, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 173
    .line 174
    .line 175
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 176
    .line 177
    invoke-static {v7, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 178
    .line 179
    .line 180
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 181
    .line 182
    invoke-static {v2, v3, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 183
    .line 184
    .line 185
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 186
    .line 187
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x0;->b:Lz0/t0;

    .line 188
    .line 189
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    move-object v4, v3

    .line 194
    check-cast v4, Ljava/lang/String;

    .line 195
    .line 196
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x0;->c:Lz0/t0;

    .line 197
    .line 198
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    check-cast v3, Ljava/lang/Boolean;

    .line 203
    .line 204
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 205
    .line 206
    .line 207
    move-result v8

    .line 208
    const v3, -0x5bdf406e

    .line 209
    .line 210
    .line 211
    invoke-interface {v7, v3}, Lz0/n;->P(I)V

    .line 212
    .line 213
    .line 214
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 215
    .line 216
    invoke-interface {v7, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v5

    .line 220
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v6

    .line 224
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 225
    .line 226
    if-nez v5, :cond_5

    .line 227
    .line 228
    if-ne v6, v9, :cond_6

    .line 229
    .line 230
    :cond_5
    new-instance v6, LBa/a0;

    .line 231
    .line 232
    invoke-direct {v6, v3, v1}, LBa/a0;-><init>(Ljava/lang/Object;I)V

    .line 233
    .line 234
    .line 235
    invoke-interface {v7, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    :cond_6
    move-object v5, v6

    .line 239
    check-cast v5, Loi/l;

    .line 240
    .line 241
    invoke-interface {v7}, Lz0/n;->J()V

    .line 242
    .line 243
    .line 244
    const v6, -0x5bdf8073

    .line 245
    .line 246
    .line 247
    invoke-interface {v7, v6}, Lz0/n;->P(I)V

    .line 248
    .line 249
    .line 250
    invoke-interface {v7, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v6

    .line 254
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v10

    .line 258
    if-nez v6, :cond_7

    .line 259
    .line 260
    if-ne v10, v9, :cond_8

    .line 261
    .line 262
    :cond_7
    new-instance v10, La3/b;

    .line 263
    .line 264
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x0;->d:Lz0/t0;

    .line 265
    .line 266
    invoke-direct {v10, v3, p0, v2, v0}, La3/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 267
    .line 268
    .line 269
    invoke-interface {v7, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    :cond_8
    move-object v6, v10

    .line 273
    check-cast v6, Loi/l;

    .line 274
    .line 275
    const p0, -0x5bdf48f8

    .line 276
    .line 277
    .line 278
    invoke-static {v7, p0}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object p0

    .line 282
    if-ne p0, v9, :cond_9

    .line 283
    .line 284
    new-instance p0, LBa/c0;

    .line 285
    .line 286
    invoke-direct {p0, v2, v1}, LBa/c0;-><init>(Ljava/lang/Object;I)V

    .line 287
    .line 288
    .line 289
    invoke-interface {v7, p0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    :cond_9
    check-cast p0, Loi/l;

    .line 293
    .line 294
    invoke-interface {v7}, Lz0/n;->J()V

    .line 295
    .line 296
    .line 297
    const/16 v10, 0x6006

    .line 298
    .line 299
    move-object v9, v7

    .line 300
    move-object v7, p0

    .line 301
    invoke-virtual/range {v3 .. v10}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->t1(Ljava/lang/String;Loi/l;Loi/l;Loi/l;ZLz0/n;I)V

    .line 302
    .line 303
    .line 304
    move-object v7, v9

    .line 305
    invoke-interface {v7}, Lz0/n;->u()V

    .line 306
    .line 307
    .line 308
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 309
    .line 310
    return-object p0

    .line 311
    :cond_a
    invoke-static {}, LNj/K;->g()V

    .line 312
    .line 313
    .line 314
    const/4 p0, 0x0

    .line 315
    throw p0
.end method
