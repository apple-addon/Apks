.class public final Lcom/apple/android/music/library3/h1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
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
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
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


# direct methods
.method public constructor <init>(Lz0/t0;Loi/a;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/h1;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/h1;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/h1;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/d;

    .line 6
    .line 7
    move-object/from16 v12, p2

    .line 8
    .line 9
    check-cast v12, Lz0/n;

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
    const-string v3, "$this$item"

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
    invoke-interface {v12}, Lz0/n;->j()Z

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
    invoke-interface {v12}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_2

    .line 41
    .line 42
    :cond_1
    :goto_0
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 43
    .line 44
    const v2, 0x7f07013a

    .line 45
    .line 46
    .line 47
    invoke-static {v12, v2}, LE1/M;->f(Lz0/n;I)F

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    const/4 v3, 0x0

    .line 52
    const/4 v4, 0x2

    .line 53
    invoke-static {v1, v2, v3, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    sget-object v3, LS/e;->c:LS/e$l;

    .line 58
    .line 59
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 60
    .line 61
    const/4 v5, 0x0

    .line 62
    invoke-static {v3, v4, v12, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-interface {v12}, Lz0/n;->m()J

    .line 67
    .line 68
    .line 69
    move-result-wide v4

    .line 70
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    invoke-interface {v12}, Lz0/n;->q()Lz0/J0;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    invoke-static {v2, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 83
    .line 84
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 88
    .line 89
    invoke-interface {v12}, Lz0/n;->k()Lz0/c;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    if-eqz v7, :cond_5

    .line 94
    .line 95
    invoke-interface {v12}, Lz0/n;->G()V

    .line 96
    .line 97
    .line 98
    invoke-interface {v12}, Lz0/n;->g()Z

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    if-eqz v7, :cond_2

    .line 103
    .line 104
    invoke-interface {v12, v6}, Lz0/n;->H(Loi/a;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_2
    invoke-interface {v12}, Lz0/n;->r()V

    .line 109
    .line 110
    .line 111
    :goto_1
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 112
    .line 113
    invoke-static {v3, v6, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 114
    .line 115
    .line 116
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 117
    .line 118
    invoke-static {v5, v3, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 126
    .line 127
    invoke-static {v12, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 128
    .line 129
    .line 130
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 131
    .line 132
    invoke-static {v12, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 133
    .line 134
    .line 135
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 136
    .line 137
    invoke-static {v2, v3, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 138
    .line 139
    .line 140
    const v2, 0x7f0705ab

    .line 141
    .line 142
    .line 143
    invoke-static {v12, v2}, LE1/M;->f(Lz0/n;I)F

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    invoke-static {v1, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-static {v2, v12}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 152
    .line 153
    .line 154
    iget-object v2, v0, Lcom/apple/android/music/library3/h1;->c:Lz0/t0;

    .line 155
    .line 156
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    check-cast v2, Ljava/lang/Boolean;

    .line 161
    .line 162
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 163
    .line 164
    .line 165
    move-result v4

    .line 166
    const v2, 0x7f070082

    .line 167
    .line 168
    .line 169
    invoke-static {v12, v2}, LE1/M;->f(Lz0/n;I)F

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    invoke-static {v1, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    const/high16 v2, 0x3f800000    # 1.0f

    .line 178
    .line 179
    invoke-static {v1, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    sget-object v1, LRb/n;->f:Lz0/E1;

    .line 184
    .line 185
    invoke-interface {v12, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    check-cast v1, Lbc/f;

    .line 190
    .line 191
    iget-object v5, v1, Lbc/f;->h:La0/g;

    .line 192
    .line 193
    const v1, 0x7f060081

    .line 194
    .line 195
    .line 196
    invoke-static {v12, v1}, Lu1/a;->a(Lz0/n;I)J

    .line 197
    .line 198
    .line 199
    move-result-wide v14

    .line 200
    const v1, 0x7f060452

    .line 201
    .line 202
    .line 203
    invoke-static {v12, v1}, Lu1/a;->a(Lz0/n;I)J

    .line 204
    .line 205
    .line 206
    move-result-wide v16

    .line 207
    const v1, 0x7f0603f2

    .line 208
    .line 209
    .line 210
    invoke-static {v12, v1}, Lu1/a;->a(Lz0/n;I)J

    .line 211
    .line 212
    .line 213
    move-result-wide v20

    .line 214
    const v1, 0x7f0603e4

    .line 215
    .line 216
    .line 217
    invoke-static {v12, v1}, Lu1/a;->a(Lz0/n;I)J

    .line 218
    .line 219
    .line 220
    move-result-wide v18

    .line 221
    new-instance v13, Lw0/B;

    .line 222
    .line 223
    invoke-direct/range {v13 .. v21}, Lw0/B;-><init>(JJJJ)V

    .line 224
    .line 225
    .line 226
    const v1, 0x7a8e0d0a

    .line 227
    .line 228
    .line 229
    invoke-interface {v12, v1}, Lz0/n;->P(I)V

    .line 230
    .line 231
    .line 232
    iget-object v1, v0, Lcom/apple/android/music/library3/h1;->a:Lz0/t0;

    .line 233
    .line 234
    invoke-interface {v12, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v2

    .line 238
    iget-object v0, v0, Lcom/apple/android/music/library3/h1;->b:Loi/a;

    .line 239
    .line 240
    invoke-interface {v12, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v6

    .line 244
    or-int/2addr v2, v6

    .line 245
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v6

    .line 249
    if-nez v2, :cond_3

    .line 250
    .line 251
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 252
    .line 253
    if-ne v6, v2, :cond_4

    .line 254
    .line 255
    :cond_3
    new-instance v6, LG5/k;

    .line 256
    .line 257
    const/4 v2, 0x4

    .line 258
    invoke-direct {v6, v0, v2, v1}, LG5/k;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    invoke-interface {v12, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    :cond_4
    move-object v2, v6

    .line 265
    check-cast v2, Loi/a;

    .line 266
    .line 267
    invoke-interface {v12}, Lz0/n;->J()V

    .line 268
    .line 269
    .line 270
    sget-object v11, Lcom/apple/android/music/library3/c;->b:LH0/h;

    .line 271
    .line 272
    move-object v6, v13

    .line 273
    const/high16 v13, 0x30000000

    .line 274
    .line 275
    const/16 v14, 0x1e0

    .line 276
    .line 277
    const/4 v7, 0x0

    .line 278
    const/4 v8, 0x0

    .line 279
    const/4 v9, 0x0

    .line 280
    const/4 v10, 0x0

    .line 281
    invoke-static/range {v2 .. v14}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 282
    .line 283
    .line 284
    invoke-interface {v12}, Lz0/n;->u()V

    .line 285
    .line 286
    .line 287
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 288
    .line 289
    return-object v0

    .line 290
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 291
    .line 292
    .line 293
    const/4 v0, 0x0

    .line 294
    throw v0
.end method
