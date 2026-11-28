.class public final Lcom/apple/android/music/library3/v0$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/v0;->g(Lcom/apple/android/music/library3/H;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library3/H;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library3/H;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/v0$c;->a:Lcom/apple/android/music/library3/H;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, LU/d;

    .line 4
    .line 5
    move-object/from16 v11, p2

    .line 6
    .line 7
    check-cast v11, Lz0/n;

    .line 8
    .line 9
    move-object/from16 v1, p3

    .line 10
    .line 11
    check-cast v1, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const-string v2, "$this$item"

    .line 18
    .line 19
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    and-int/lit8 v0, v1, 0x11

    .line 23
    .line 24
    const/16 v1, 0x10

    .line 25
    .line 26
    if-ne v0, v1, :cond_1

    .line 27
    .line 28
    invoke-interface {v11}, Lz0/n;->j()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-interface {v11}, Lz0/n;->I()V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_2

    .line 39
    .line 40
    :cond_1
    :goto_0
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 41
    .line 42
    const v1, 0x7f0700e8

    .line 43
    .line 44
    .line 45
    invoke-static {v11, v1}, LE1/M;->f(Lz0/n;I)F

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-static {v0, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {v1, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 54
    .line 55
    .line 56
    const/high16 v1, 0x3f800000    # 1.0f

    .line 57
    .line 58
    invoke-static {v0, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    const/4 v3, 0x3

    .line 63
    const/4 v4, 0x0

    .line 64
    invoke-static {v2, v4, v3}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    const v3, 0x7f0700e6

    .line 69
    .line 70
    .line 71
    invoke-static {v11, v3}, LE1/M;->f(Lz0/n;I)F

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    const/4 v5, 0x2

    .line 76
    const/4 v6, 0x0

    .line 77
    invoke-static {v2, v3, v6, v5}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    sget-object v3, LS/e;->a:LS/e$k;

    .line 82
    .line 83
    sget-object v5, LO0/c$a;->j:LO0/e$b;

    .line 84
    .line 85
    const/4 v6, 0x0

    .line 86
    invoke-static {v3, v5, v11, v6}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-interface {v11}, Lz0/n;->m()J

    .line 91
    .line 92
    .line 93
    move-result-wide v5

    .line 94
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    invoke-interface {v11}, Lz0/n;->q()Lz0/J0;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    invoke-static {v2, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 107
    .line 108
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 112
    .line 113
    invoke-interface {v11}, Lz0/n;->k()Lz0/c;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    if-eqz v8, :cond_5

    .line 118
    .line 119
    invoke-interface {v11}, Lz0/n;->G()V

    .line 120
    .line 121
    .line 122
    invoke-interface {v11}, Lz0/n;->g()Z

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    if-eqz v4, :cond_2

    .line 127
    .line 128
    invoke-interface {v11, v7}, Lz0/n;->H(Loi/a;)V

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_2
    invoke-interface {v11}, Lz0/n;->r()V

    .line 133
    .line 134
    .line 135
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 136
    .line 137
    invoke-static {v3, v4, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 138
    .line 139
    .line 140
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 141
    .line 142
    invoke-static {v6, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 143
    .line 144
    .line 145
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 150
    .line 151
    invoke-static {v11, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 152
    .line 153
    .line 154
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 155
    .line 156
    invoke-static {v11, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 157
    .line 158
    .line 159
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 160
    .line 161
    invoke-static {v2, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 162
    .line 163
    .line 164
    const v2, -0x35b78cce    # -3284172.5f

    .line 165
    .line 166
    .line 167
    invoke-interface {v11, v2}, Lz0/n;->P(I)V

    .line 168
    .line 169
    .line 170
    move-object/from16 v2, p0

    .line 171
    .line 172
    iget-object v2, v2, Lcom/apple/android/music/library3/v0$c;->a:Lcom/apple/android/music/library3/H;

    .line 173
    .line 174
    invoke-interface {v11, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    if-nez v3, :cond_3

    .line 183
    .line 184
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 185
    .line 186
    if-ne v4, v3, :cond_4

    .line 187
    .line 188
    :cond_3
    new-instance v4, LF7/j;

    .line 189
    .line 190
    const/4 v3, 0x5

    .line 191
    invoke-direct {v4, v2, v3}, LF7/j;-><init>(Ljava/lang/Object;I)V

    .line 192
    .line 193
    .line 194
    invoke-interface {v11, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    :cond_4
    check-cast v4, Loi/a;

    .line 198
    .line 199
    invoke-interface {v11}, Lz0/n;->J()V

    .line 200
    .line 201
    .line 202
    const v3, 0x7f070082

    .line 203
    .line 204
    .line 205
    invoke-static {v11, v3}, LE1/M;->f(Lz0/n;I)F

    .line 206
    .line 207
    .line 208
    move-result v3

    .line 209
    invoke-static {v0, v3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-static {v0, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    const v1, 0x7f0700d4

    .line 218
    .line 219
    .line 220
    invoke-static {v11, v1}, LE1/M;->f(Lz0/n;I)F

    .line 221
    .line 222
    .line 223
    move-result v1

    .line 224
    invoke-static {v1}, La0/h;->a(F)La0/g;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    const v3, 0x7f060081

    .line 229
    .line 230
    .line 231
    invoke-static {v11, v3}, Lu1/a;->a(Lz0/n;I)J

    .line 232
    .line 233
    .line 234
    move-result-wide v13

    .line 235
    const v5, 0x7f060452

    .line 236
    .line 237
    .line 238
    invoke-static {v11, v5}, Lu1/a;->a(Lz0/n;I)J

    .line 239
    .line 240
    .line 241
    move-result-wide v15

    .line 242
    invoke-static {v11, v3}, Lu1/a;->a(Lz0/n;I)J

    .line 243
    .line 244
    .line 245
    move-result-wide v19

    .line 246
    invoke-static {v11, v5}, Lu1/a;->a(Lz0/n;I)J

    .line 247
    .line 248
    .line 249
    move-result-wide v17

    .line 250
    new-instance v12, Lw0/B;

    .line 251
    .line 252
    invoke-direct/range {v12 .. v20}, Lw0/B;-><init>(JJJJ)V

    .line 253
    .line 254
    .line 255
    new-instance v3, Lcom/apple/android/music/library3/w0;

    .line 256
    .line 257
    invoke-direct {v3, v2}, Lcom/apple/android/music/library3/w0;-><init>(Lcom/apple/android/music/library3/H;)V

    .line 258
    .line 259
    .line 260
    const v2, -0x548cc224

    .line 261
    .line 262
    .line 263
    const/4 v5, 0x1

    .line 264
    invoke-static {v2, v5, v3, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 265
    .line 266
    .line 267
    move-result-object v10

    .line 268
    move-object v5, v12

    .line 269
    const/high16 v12, 0x30000000

    .line 270
    .line 271
    const/16 v13, 0x1e4

    .line 272
    .line 273
    const/4 v3, 0x0

    .line 274
    const/4 v6, 0x0

    .line 275
    const/4 v7, 0x0

    .line 276
    const/4 v8, 0x0

    .line 277
    const/4 v9, 0x0

    .line 278
    move-object v2, v4

    .line 279
    move-object v4, v1

    .line 280
    move-object v1, v2

    .line 281
    move-object v2, v0

    .line 282
    invoke-static/range {v1 .. v13}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 283
    .line 284
    .line 285
    invoke-interface {v11}, Lz0/n;->u()V

    .line 286
    .line 287
    .line 288
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 289
    .line 290
    return-object v0

    .line 291
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 292
    .line 293
    .line 294
    throw v4
.end method
