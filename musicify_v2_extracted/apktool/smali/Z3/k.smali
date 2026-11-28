.class public final LZ3/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ3/k$a;
    }
.end annotation


# static fields
.field public static final g:[I

.field public static final h:LZ3/k$a;

.field public static final j:LZ3/k$a;


# instance fields
.field public a:LUf/l0;

.field public b:Z

.field public c:Lw4/e;

.field public d:I

.field public e:I

.field public f:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x15

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, LZ3/k;->g:[I

    .line 9
    .line 10
    new-instance v0, LZ3/k$a;

    .line 11
    .line 12
    new-instance v1, LJ3/s;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-direct {v0, v1}, LZ3/k$a;-><init>(LZ3/k$a$a;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, LZ3/k;->h:LZ3/k$a;

    .line 21
    .line 22
    new-instance v0, LZ3/k$a;

    .line 23
    .line 24
    new-instance v1, LJ3/t;

    .line 25
    .line 26
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-direct {v0, v1}, LZ3/k$a;-><init>(LZ3/k$a$a;)V

    .line 30
    .line 31
    .line 32
    sput-object v0, LZ3/k;->j:LZ3/k$a;

    .line 33
    .line 34
    return-void

    .line 35
    :array_0
    .array-data 4
        0x5
        0x4
        0xc
        0x8
        0x3
        0xa
        0x9
        0xb
        0x6
        0x2
        0x0
        0x1
        0x7
        0x10
        0xf
        0xe
        0x11
        0x12
        0x13
        0x14
        0x15
    .end array-data
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lw4/e;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LZ3/k;->c:Lw4/e;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, LZ3/k;->b:Z

    .line 13
    .line 14
    const/4 v0, 0x3

    .line 15
    iput v0, p0, LZ3/k;->d:I

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Landroid/net/Uri;Ljava/util/Map;)[LZ3/n;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)[",
            "LZ3/n;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    .line 4
    sget-object v1, LZ3/k;->g:[I

    .line 5
    .line 6
    const/16 v2, 0x15

    .line 7
    .line 8
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 9
    .line 10
    .line 11
    const-string v3, "Content-Type"

    .line 12
    .line 13
    invoke-interface {p2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    check-cast p2, Ljava/util/List;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    const/4 p2, 0x0

    .line 37
    :goto_1
    invoke-static {p2}, LGj/a;->o(Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    const/4 v4, -0x1

    .line 42
    if-eq p2, v4, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0, p2, v0}, LZ3/k;->b(ILjava/util/ArrayList;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    invoke-static {p1}, LGj/a;->p(Landroid/net/Uri;)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eq p1, v4, :cond_3

    .line 52
    .line 53
    if-eq p1, p2, :cond_3

    .line 54
    .line 55
    invoke-virtual {p0, p1, v0}, LZ3/k;->b(ILjava/util/ArrayList;)V

    .line 56
    .line 57
    .line 58
    :cond_3
    move v4, v3

    .line 59
    :goto_2
    if-ge v4, v2, :cond_5

    .line 60
    .line 61
    aget v5, v1, v4

    .line 62
    .line 63
    if-eq v5, p2, :cond_4

    .line 64
    .line 65
    if-eq v5, p1, :cond_4

    .line 66
    .line 67
    invoke-virtual {p0, v5, v0}, LZ3/k;->b(ILjava/util/ArrayList;)V

    .line 68
    .line 69
    .line 70
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :catchall_0
    move-exception p1

    .line 74
    goto :goto_3

    .line 75
    :cond_5
    new-array p1, v3, [LZ3/n;

    .line 76
    .line 77
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, [LZ3/n;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    monitor-exit p0

    .line 84
    return-object p1

    .line 85
    :goto_3
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 86
    throw p1
.end method

.method public final b(ILjava/util/ArrayList;)V
    .locals 9

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    goto :goto_0

    .line 7
    :pswitch_1
    new-instance p0, Lc4/a;

    .line 8
    .line 9
    invoke-direct {p0}, Lc4/a;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_2
    new-instance p1, Lg4/b;

    .line 17
    .line 18
    iget p0, p0, LZ3/k;->f:I

    .line 19
    .line 20
    invoke-direct {p1, p0}, Lg4/b;-><init>(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_3
    new-instance p0, Ld4/a;

    .line 28
    .line 29
    invoke-direct {p0}, Ld4/a;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :pswitch_4
    new-instance p0, LI4/a;

    .line 37
    .line 38
    invoke-direct {p0}, LI4/a;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_5
    new-instance p0, Lv4/a;

    .line 46
    .line 47
    invoke-direct {p0}, Lv4/a;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :pswitch_6
    new-instance p1, Lb4/b;

    .line 55
    .line 56
    iget-boolean v0, p0, LZ3/k;->b:Z

    .line 57
    .line 58
    xor-int/lit8 v0, v0, 0x1

    .line 59
    .line 60
    iget-object p0, p0, LZ3/k;->c:Lw4/e;

    .line 61
    .line 62
    invoke-direct {p1, v0, p0}, Lb4/b;-><init>(ILw4/e;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_7
    sget-object p0, LZ3/k;->j:LZ3/k$a;

    .line 70
    .line 71
    new-array p1, v1, [Ljava/lang/Object;

    .line 72
    .line 73
    invoke-virtual {p0, p1}, LZ3/k$a;->a([Ljava/lang/Object;)LZ3/n;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    if-eqz p0, :cond_0

    .line 78
    .line 79
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    :cond_0
    :goto_0
    return-void

    .line 83
    :pswitch_8
    new-instance p1, Lh4/a;

    .line 84
    .line 85
    iget p0, p0, LZ3/k;->e:I

    .line 86
    .line 87
    invoke-direct {p1, p0}, Lh4/a;-><init>(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :pswitch_9
    new-instance p0, LH4/c;

    .line 95
    .line 96
    invoke-direct {p0}, LH4/c;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :pswitch_a
    iget-object p1, p0, LZ3/k;->a:LUf/l0;

    .line 104
    .line 105
    if-nez p1, :cond_1

    .line 106
    .line 107
    sget-object p1, LUf/E;->b:LUf/E$b;

    .line 108
    .line 109
    sget-object p1, LUf/l0;->e:LUf/l0;

    .line 110
    .line 111
    iput-object p1, p0, LZ3/k;->a:LUf/l0;

    .line 112
    .line 113
    :cond_1
    new-instance v2, LG4/J;

    .line 114
    .line 115
    iget-boolean p1, p0, LZ3/k;->b:Z

    .line 116
    .line 117
    xor-int/lit8 v4, p1, 0x1

    .line 118
    .line 119
    iget-object v5, p0, LZ3/k;->c:Lw4/e;

    .line 120
    .line 121
    new-instance v6, LC3/U;

    .line 122
    .line 123
    const-wide/16 v7, 0x0

    .line 124
    .line 125
    invoke-direct {v6, v7, v8}, LC3/U;-><init>(J)V

    .line 126
    .line 127
    .line 128
    new-instance v7, LG4/i;

    .line 129
    .line 130
    iget-object p0, p0, LZ3/k;->a:LUf/l0;

    .line 131
    .line 132
    invoke-direct {v7, v1, p0}, LG4/i;-><init>(ILjava/util/List;)V

    .line 133
    .line 134
    .line 135
    const/4 v3, 0x1

    .line 136
    invoke-direct/range {v2 .. v7}, LG4/J;-><init>(IILw4/n$a;LC3/U;LG4/i;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :pswitch_b
    new-instance p0, LG4/B;

    .line 144
    .line 145
    invoke-direct {p0}, LG4/B;-><init>()V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :pswitch_c
    new-instance p0, Lu4/c;

    .line 153
    .line 154
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :pswitch_d
    new-instance p1, Lt4/d;

    .line 162
    .line 163
    iget-object v2, p0, LZ3/k;->c:Lw4/e;

    .line 164
    .line 165
    iget v3, p0, LZ3/k;->d:I

    .line 166
    .line 167
    and-int/lit8 v4, v3, 0x1

    .line 168
    .line 169
    if-eqz v4, :cond_2

    .line 170
    .line 171
    const/16 v4, 0x40

    .line 172
    .line 173
    goto :goto_1

    .line 174
    :cond_2
    move v4, v1

    .line 175
    :goto_1
    and-int/2addr v3, v0

    .line 176
    if-eqz v3, :cond_3

    .line 177
    .line 178
    or-int/lit16 v4, v4, 0x80

    .line 179
    .line 180
    :cond_3
    iget-boolean v3, p0, LZ3/k;->b:Z

    .line 181
    .line 182
    const/16 v5, 0x20

    .line 183
    .line 184
    if-eqz v3, :cond_4

    .line 185
    .line 186
    move v3, v1

    .line 187
    goto :goto_2

    .line 188
    :cond_4
    move v3, v5

    .line 189
    :goto_2
    or-int/2addr v3, v4

    .line 190
    sget-object v4, LUf/E;->b:LUf/E$b;

    .line 191
    .line 192
    sget-object v4, LUf/l0;->e:LUf/l0;

    .line 193
    .line 194
    const/4 v6, 0x0

    .line 195
    invoke-direct {p1, v2, v3, v6, v4}, Lt4/d;-><init>(Lw4/n$a;ILC3/U;Ljava/util/List;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    new-instance p1, Lt4/g;

    .line 202
    .line 203
    iget-object v2, p0, LZ3/k;->c:Lw4/e;

    .line 204
    .line 205
    iget v3, p0, LZ3/k;->d:I

    .line 206
    .line 207
    and-int/lit8 v4, v3, 0x1

    .line 208
    .line 209
    if-eqz v4, :cond_5

    .line 210
    .line 211
    goto :goto_3

    .line 212
    :cond_5
    move v5, v1

    .line 213
    :goto_3
    and-int/2addr v0, v3

    .line 214
    if-eqz v0, :cond_6

    .line 215
    .line 216
    or-int/lit16 v5, v5, 0x80

    .line 217
    .line 218
    :cond_6
    iget-boolean p0, p0, LZ3/k;->b:Z

    .line 219
    .line 220
    if-eqz p0, :cond_7

    .line 221
    .line 222
    goto :goto_4

    .line 223
    :cond_7
    const/16 v1, 0x10

    .line 224
    .line 225
    :goto_4
    or-int p0, v5, v1

    .line 226
    .line 227
    invoke-direct {p1, v2, p0}, Lt4/g;-><init>(Lw4/n$a;I)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    return-void

    .line 234
    :pswitch_e
    new-instance p0, Ls4/d;

    .line 235
    .line 236
    invoke-direct {p0, v1}, Ls4/d;-><init>(I)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    return-void

    .line 243
    :pswitch_f
    new-instance p1, Lr4/b;

    .line 244
    .line 245
    iget-object v2, p0, LZ3/k;->c:Lw4/e;

    .line 246
    .line 247
    iget-boolean p0, p0, LZ3/k;->b:Z

    .line 248
    .line 249
    if-eqz p0, :cond_8

    .line 250
    .line 251
    move v0, v1

    .line 252
    :cond_8
    invoke-direct {p1, v2, v0}, Lr4/b;-><init>(Lw4/n$a;I)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    return-void

    .line 259
    :pswitch_10
    new-instance p0, Lf4/b;

    .line 260
    .line 261
    invoke-direct {p0}, Lf4/b;-><init>()V

    .line 262
    .line 263
    .line 264
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    return-void

    .line 268
    :pswitch_11
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 269
    .line 270
    .line 271
    move-result-object p0

    .line 272
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    sget-object p1, LZ3/k;->h:LZ3/k$a;

    .line 277
    .line 278
    invoke-virtual {p1, p0}, LZ3/k$a;->a([Ljava/lang/Object;)LZ3/n;

    .line 279
    .line 280
    .line 281
    move-result-object p0

    .line 282
    if-eqz p0, :cond_9

    .line 283
    .line 284
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    return-void

    .line 288
    :cond_9
    new-instance p0, Le4/b;

    .line 289
    .line 290
    invoke-direct {p0}, Le4/b;-><init>()V

    .line 291
    .line 292
    .line 293
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    return-void

    .line 297
    :pswitch_12
    new-instance p0, La4/a;

    .line 298
    .line 299
    invoke-direct {p0}, La4/a;-><init>()V

    .line 300
    .line 301
    .line 302
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    return-void

    .line 306
    :pswitch_13
    new-instance p0, LG4/g;

    .line 307
    .line 308
    invoke-direct {p0}, LG4/g;-><init>()V

    .line 309
    .line 310
    .line 311
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    return-void

    .line 315
    :pswitch_14
    new-instance p0, LG4/d;

    .line 316
    .line 317
    invoke-direct {p0}, LG4/d;-><init>()V

    .line 318
    .line 319
    .line 320
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    return-void

    .line 324
    :pswitch_15
    new-instance p0, LG4/a;

    .line 325
    .line 326
    invoke-direct {p0}, LG4/a;-><init>()V

    .line 327
    .line 328
    .line 329
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    return-void

    .line 333
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final declared-synchronized createExtractors()[LZ3/n;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 3
    .line 4
    new-instance v1, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, LZ3/k;->a(Landroid/net/Uri;Ljava/util/Map;)[LZ3/n;

    .line 10
    .line 11
    .line 12
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    monitor-exit p0

    .line 14
    return-object v0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    throw v0
.end method
