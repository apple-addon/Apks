.class public final Lcom/apple/android/music/ui/modal/z0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/z0;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/z0;->b:Loi/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/A;

    .line 6
    .line 7
    move-object/from16 v9, p2

    .line 8
    .line 9
    check-cast v9, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "$this$Card"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v2, 0x11

    .line 25
    .line 26
    const/16 v2, 0x10

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    invoke-interface {v9}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v9}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_3

    .line 41
    .line 42
    :cond_1
    :goto_0
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 43
    .line 44
    sget v2, Lcom/apple/android/music/ui/modal/c1;->b:F

    .line 45
    .line 46
    invoke-static {v1, v2}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const/high16 v3, 0x3f800000    # 1.0f

    .line 51
    .line 52
    invoke-static {v2, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    sget-object v4, LS/e;->c:LS/e$l;

    .line 57
    .line 58
    sget-object v5, LO0/c$a;->m:LO0/e$a;

    .line 59
    .line 60
    const/4 v6, 0x0

    .line 61
    invoke-static {v4, v5, v9, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-interface {v9}, Lz0/n;->m()J

    .line 66
    .line 67
    .line 68
    move-result-wide v7

    .line 69
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    invoke-interface {v9}, Lz0/n;->q()Lz0/J0;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    invoke-static {v2, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 82
    .line 83
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 87
    .line 88
    invoke-interface {v9}, Lz0/n;->k()Lz0/c;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    if-eqz v10, :cond_4

    .line 93
    .line 94
    invoke-interface {v9}, Lz0/n;->G()V

    .line 95
    .line 96
    .line 97
    invoke-interface {v9}, Lz0/n;->g()Z

    .line 98
    .line 99
    .line 100
    move-result v10

    .line 101
    if-eqz v10, :cond_2

    .line 102
    .line 103
    invoke-interface {v9, v8}, Lz0/n;->H(Loi/a;)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_2
    invoke-interface {v9}, Lz0/n;->r()V

    .line 108
    .line 109
    .line 110
    :goto_1
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 111
    .line 112
    invoke-static {v4, v8, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 113
    .line 114
    .line 115
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 116
    .line 117
    invoke-static {v7, v4, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 118
    .line 119
    .line 120
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 125
    .line 126
    invoke-static {v9, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 127
    .line 128
    .line 129
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 130
    .line 131
    invoke-static {v9, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 132
    .line 133
    .line 134
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 135
    .line 136
    invoke-static {v2, v4, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 137
    .line 138
    .line 139
    const v2, 0x535e0e17

    .line 140
    .line 141
    .line 142
    invoke-interface {v9, v2}, Lz0/n;->P(I)V

    .line 143
    .line 144
    .line 145
    iget-object v2, v0, Lcom/apple/android/music/ui/modal/z0;->a:Ljava/lang/String;

    .line 146
    .line 147
    if-eqz v2, :cond_3

    .line 148
    .line 149
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 150
    .line 151
    invoke-interface {v9, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    check-cast v4, Lbc/g;

    .line 156
    .line 157
    iget-object v4, v4, Lbc/g;->l:Lg8/a;

    .line 158
    .line 159
    invoke-virtual {v4, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 160
    .line 161
    .line 162
    move-result-object v22

    .line 163
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 164
    .line 165
    invoke-interface {v9, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    check-cast v4, Lbc/a;

    .line 170
    .line 171
    iget-wide v4, v4, Lbc/a;->z:J

    .line 172
    .line 173
    new-instance v14, LK1/h;

    .line 174
    .line 175
    const/4 v7, 0x5

    .line 176
    invoke-direct {v14, v7}, LK1/h;-><init>(I)V

    .line 177
    .line 178
    .line 179
    const/16 v25, 0x0

    .line 180
    .line 181
    const v26, 0x1fbfa

    .line 182
    .line 183
    .line 184
    move v7, v3

    .line 185
    const/4 v3, 0x0

    .line 186
    move v10, v6

    .line 187
    move v8, v7

    .line 188
    const-wide/16 v6, 0x0

    .line 189
    .line 190
    move v11, v8

    .line 191
    const/4 v8, 0x0

    .line 192
    move-object/from16 v23, v9

    .line 193
    .line 194
    const/4 v9, 0x0

    .line 195
    move v12, v10

    .line 196
    const/4 v10, 0x0

    .line 197
    move v13, v11

    .line 198
    move v15, v12

    .line 199
    const-wide/16 v11, 0x0

    .line 200
    .line 201
    move/from16 v16, v13

    .line 202
    .line 203
    const/4 v13, 0x0

    .line 204
    move/from16 v18, v15

    .line 205
    .line 206
    move/from16 v17, v16

    .line 207
    .line 208
    const-wide/16 v15, 0x0

    .line 209
    .line 210
    move/from16 v19, v17

    .line 211
    .line 212
    const/16 v17, 0x0

    .line 213
    .line 214
    move/from16 v20, v18

    .line 215
    .line 216
    const/16 v18, 0x0

    .line 217
    .line 218
    move/from16 v21, v19

    .line 219
    .line 220
    const/16 v19, 0x0

    .line 221
    .line 222
    move/from16 v24, v20

    .line 223
    .line 224
    const/16 v20, 0x0

    .line 225
    .line 226
    move/from16 v27, v21

    .line 227
    .line 228
    const/16 v21, 0x0

    .line 229
    .line 230
    move/from16 v28, v24

    .line 231
    .line 232
    const/16 v24, 0x0

    .line 233
    .line 234
    move/from16 v0, v27

    .line 235
    .line 236
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 237
    .line 238
    .line 239
    goto :goto_2

    .line 240
    :cond_3
    move v0, v3

    .line 241
    move-object/from16 v23, v9

    .line 242
    .line 243
    :goto_2
    invoke-interface/range {v23 .. v23}, Lz0/n;->J()V

    .line 244
    .line 245
    .line 246
    sget v2, Lcom/apple/android/music/ui/modal/c1;->a:F

    .line 247
    .line 248
    const/4 v3, 0x0

    .line 249
    const/4 v4, 0x1

    .line 250
    invoke-static {v1, v3, v2, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-static {v1, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    const/4 v12, 0x0

    .line 259
    int-to-float v8, v12

    .line 260
    const/16 v10, 0x6006

    .line 261
    .line 262
    const/16 v11, 0xe

    .line 263
    .line 264
    const-wide/16 v3, 0x0

    .line 265
    .line 266
    const-wide/16 v5, 0x0

    .line 267
    .line 268
    const/4 v7, 0x0

    .line 269
    move-object/from16 v9, v23

    .line 270
    .line 271
    invoke-static/range {v2 .. v11}, Lw0/w3;->d(LO0/i;JJIFLz0/n;II)V

    .line 272
    .line 273
    .line 274
    sget-object v0, LO0/c$a;->o:LO0/e$a;

    .line 275
    .line 276
    new-instance v3, LS/e0;

    .line 277
    .line 278
    invoke-direct {v3, v0}, LS/e0;-><init>(LO0/e$a;)V

    .line 279
    .line 280
    .line 281
    sget-object v8, Lcom/apple/android/music/ui/modal/S;->a:LH0/h;

    .line 282
    .line 283
    const/high16 v10, 0x30000000

    .line 284
    .line 285
    const/16 v11, 0x1fc

    .line 286
    .line 287
    move-object/from16 v0, p0

    .line 288
    .line 289
    iget-object v2, v0, Lcom/apple/android/music/ui/modal/z0;->b:Loi/a;

    .line 290
    .line 291
    const/4 v4, 0x0

    .line 292
    const/4 v5, 0x0

    .line 293
    const/4 v6, 0x0

    .line 294
    const/4 v7, 0x0

    .line 295
    move-object/from16 v9, v23

    .line 296
    .line 297
    invoke-static/range {v2 .. v11}, Lw0/L;->c(Loi/a;LO0/i;ZLV0/f0;Lw0/B;LS/T0;Loi/q;Lz0/n;II)V

    .line 298
    .line 299
    .line 300
    invoke-interface/range {v23 .. v23}, Lz0/n;->u()V

    .line 301
    .line 302
    .line 303
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 304
    .line 305
    return-object v0

    .line 306
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 307
    .line 308
    .line 309
    const/4 v0, 0x0

    .line 310
    throw v0
.end method
