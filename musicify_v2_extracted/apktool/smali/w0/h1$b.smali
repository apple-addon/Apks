.class public final Lw0/h1$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw0/h1;->d(LU/L;Ljava/lang/Long;Ljava/lang/Long;Loi/p;Loi/l;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Ljava/lang/Long;

.field public final synthetic b:Ljava/lang/Long;

.field public final synthetic c:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:LU/L;

.field public final synthetic e:Lui/f;

.field public final synthetic f:Lx0/M;

.field public final synthetic g:Lx0/P;

.field public final synthetic h:Lw0/H0;

.field public final synthetic j:Lw0/F0;

.field public final synthetic k:Lx0/L;

.field public final synthetic l:Lw0/Z3;


# direct methods
.method public constructor <init>(Ljava/lang/Long;Ljava/lang/Long;Loi/p;LU/L;Lui/f;Lx0/M;Lx0/P;Lw0/H0;Lw0/F0;Lx0/L;Lw0/Z3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "Loi/p<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;",
            "LU/L;",
            "Lui/f;",
            "Lx0/M;",
            "Lx0/P;",
            "Lw0/H0;",
            "Lw0/F0;",
            "Lx0/L;",
            "Lw0/Z3;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/h1$b;->a:Ljava/lang/Long;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/h1$b;->b:Ljava/lang/Long;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/h1$b;->c:Loi/p;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/h1$b;->d:LU/L;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/h1$b;->e:Lui/f;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/h1$b;->f:Lx0/M;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/h1$b;->g:Lx0/P;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/h1$b;->h:Lw0/H0;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/h1$b;->j:Lw0/F0;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/h1$b;->k:Lx0/L;

    .line 23
    .line 24
    iput-object p11, p0, Lw0/h1$b;->l:Lw0/Z3;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    move-object/from16 v11, p1

    .line 5
    .line 6
    check-cast v11, Lz0/n;

    .line 7
    .line 8
    move-object/from16 v2, p2

    .line 9
    .line 10
    check-cast v2, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    and-int/lit8 v3, v2, 0x3

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x2

    .line 20
    const/4 v6, 0x1

    .line 21
    if-eq v3, v5, :cond_0

    .line 22
    .line 23
    move v3, v6

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v3, v4

    .line 26
    :goto_0
    and-int/2addr v2, v6

    .line 27
    invoke-interface {v11, v2, v3}, Lz0/n;->s(IZ)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_7

    .line 32
    .line 33
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    sget-object v2, Lz0/V;->a:Lz0/S;

    .line 42
    .line 43
    invoke-interface {v11}, Lz0/n;->p()Lei/e;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    new-instance v5, Lz0/e1;

    .line 48
    .line 49
    invoke-direct {v5, v2}, Lz0/e1;-><init>(Lei/e;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v11, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    move-object v2, v5

    .line 56
    :cond_1
    check-cast v2, LNj/G;

    .line 57
    .line 58
    const v5, 0x7f140689

    .line 59
    .line 60
    .line 61
    invoke-static {v11, v5}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    const v6, 0x7f140688

    .line 66
    .line 67
    .line 68
    invoke-static {v11, v6}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    iget-object v7, v0, Lw0/h1$b;->a:Ljava/lang/Long;

    .line 73
    .line 74
    invoke-interface {v11, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    iget-object v9, v0, Lw0/h1$b;->b:Ljava/lang/Long;

    .line 79
    .line 80
    invoke-interface {v11, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v10

    .line 84
    or-int/2addr v8, v10

    .line 85
    iget-object v10, v0, Lw0/h1$b;->c:Loi/p;

    .line 86
    .line 87
    invoke-interface {v11, v10}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v12

    .line 91
    or-int/2addr v8, v12

    .line 92
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v12

    .line 96
    if-nez v8, :cond_2

    .line 97
    .line 98
    if-ne v12, v3, :cond_3

    .line 99
    .line 100
    :cond_2
    new-instance v12, Lw0/j1;

    .line 101
    .line 102
    invoke-direct {v12, v7, v9, v10}, Lw0/j1;-><init>(Ljava/lang/Long;Ljava/lang/Long;Loi/p;)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v11, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_3
    check-cast v12, Loi/l;

    .line 109
    .line 110
    new-instance v8, LCk/z0;

    .line 111
    .line 112
    iget-object v10, v0, Lw0/h1$b;->d:LU/L;

    .line 113
    .line 114
    const/4 v13, 0x5

    .line 115
    invoke-direct {v8, v10, v13, v2}, LCk/z0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    new-instance v13, Lcom/apple/android/music/profiles/E;

    .line 119
    .line 120
    invoke-direct {v13, v10, v1, v2}, Lcom/apple/android/music/profiles/E;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    new-instance v1, Lw1/g;

    .line 124
    .line 125
    invoke-direct {v1, v5, v8}, Lw1/g;-><init>(Ljava/lang/String;Loi/a;)V

    .line 126
    .line 127
    .line 128
    new-instance v2, Lw1/g;

    .line 129
    .line 130
    invoke-direct {v2, v6, v13}, Lw1/g;-><init>(Ljava/lang/String;Loi/a;)V

    .line 131
    .line 132
    .line 133
    filled-new-array {v1, v2}, [Lw1/g;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 142
    .line 143
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    if-ne v5, v3, :cond_4

    .line 148
    .line 149
    new-instance v5, LSa/E;

    .line 150
    .line 151
    const/4 v6, 0x7

    .line 152
    invoke-direct {v5, v6}, LSa/E;-><init>(I)V

    .line 153
    .line 154
    .line 155
    invoke-interface {v11, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    :cond_4
    check-cast v5, Loi/l;

    .line 159
    .line 160
    invoke-static {v2, v4, v5}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    iget-object v4, v0, Lw0/h1$b;->e:Lui/f;

    .line 165
    .line 166
    invoke-interface {v11, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    iget-object v5, v0, Lw0/h1$b;->f:Lx0/M;

    .line 171
    .line 172
    invoke-interface {v11, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v5

    .line 176
    or-int/2addr v4, v5

    .line 177
    iget-object v5, v0, Lw0/h1$b;->g:Lx0/P;

    .line 178
    .line 179
    invoke-interface {v11, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    or-int/2addr v4, v5

    .line 184
    iget-object v5, v0, Lw0/h1$b;->h:Lw0/H0;

    .line 185
    .line 186
    invoke-interface {v11, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v5

    .line 190
    or-int/2addr v4, v5

    .line 191
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v5

    .line 195
    or-int/2addr v4, v5

    .line 196
    iget-object v5, v0, Lw0/h1$b;->j:Lw0/F0;

    .line 197
    .line 198
    invoke-interface {v11, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v6

    .line 202
    or-int/2addr v4, v6

    .line 203
    invoke-interface {v11, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v6

    .line 207
    or-int/2addr v4, v6

    .line 208
    invoke-interface {v11, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v6

    .line 212
    or-int/2addr v4, v6

    .line 213
    invoke-interface {v11, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v6

    .line 217
    or-int/2addr v4, v6

    .line 218
    iget-object v6, v0, Lw0/h1$b;->k:Lx0/L;

    .line 219
    .line 220
    invoke-interface {v11, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v6

    .line 224
    or-int/2addr v4, v6

    .line 225
    iget-object v6, v0, Lw0/h1$b;->l:Lw0/Z3;

    .line 226
    .line 227
    invoke-interface {v11, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v6

    .line 231
    or-int/2addr v4, v6

    .line 232
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v6

    .line 236
    if-nez v4, :cond_5

    .line 237
    .line 238
    if-ne v6, v3, :cond_6

    .line 239
    .line 240
    :cond_5
    new-instance v13, Lw0/k1;

    .line 241
    .line 242
    iget-object v3, v0, Lw0/h1$b;->k:Lx0/L;

    .line 243
    .line 244
    iget-object v4, v0, Lw0/h1$b;->h:Lw0/H0;

    .line 245
    .line 246
    iget-object v14, v0, Lw0/h1$b;->e:Lui/f;

    .line 247
    .line 248
    iget-object v15, v0, Lw0/h1$b;->f:Lx0/M;

    .line 249
    .line 250
    iget-object v6, v0, Lw0/h1$b;->g:Lx0/P;

    .line 251
    .line 252
    iget-object v7, v0, Lw0/h1$b;->a:Ljava/lang/Long;

    .line 253
    .line 254
    iget-object v8, v0, Lw0/h1$b;->b:Ljava/lang/Long;

    .line 255
    .line 256
    iget-object v9, v0, Lw0/h1$b;->l:Lw0/Z3;

    .line 257
    .line 258
    move-object/from16 v24, v1

    .line 259
    .line 260
    move-object/from16 v20, v3

    .line 261
    .line 262
    move-object/from16 v21, v4

    .line 263
    .line 264
    move-object/from16 v23, v5

    .line 265
    .line 266
    move-object/from16 v16, v6

    .line 267
    .line 268
    move-object/from16 v17, v7

    .line 269
    .line 270
    move-object/from16 v18, v8

    .line 271
    .line 272
    move-object/from16 v22, v9

    .line 273
    .line 274
    move-object/from16 v19, v12

    .line 275
    .line 276
    invoke-direct/range {v13 .. v24}, Lw0/k1;-><init>(Lui/f;Lx0/M;Lx0/P;Ljava/lang/Long;Ljava/lang/Long;Loi/l;Lx0/L;Lw0/H0;Lw0/Z3;Lw0/F0;Ljava/util/List;)V

    .line 277
    .line 278
    .line 279
    invoke-interface {v11, v13}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    move-object v6, v13

    .line 283
    :cond_6
    move-object v10, v6

    .line 284
    check-cast v10, Loi/l;

    .line 285
    .line 286
    const/4 v12, 0x0

    .line 287
    const/16 v13, 0x1fc

    .line 288
    .line 289
    iget-object v3, v0, Lw0/h1$b;->d:LU/L;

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
    const/4 v8, 0x0

    .line 296
    const/4 v9, 0x0

    .line 297
    invoke-static/range {v2 .. v13}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 298
    .line 299
    .line 300
    goto :goto_1

    .line 301
    :cond_7
    invoke-interface {v11}, Lz0/n;->I()V

    .line 302
    .line 303
    .line 304
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 305
    .line 306
    return-object v0
.end method
