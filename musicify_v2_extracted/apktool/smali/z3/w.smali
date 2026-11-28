.class public final Lz3/w;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz3/w$d;,
        Lz3/w$g;,
        Lz3/w$f;,
        Lz3/w$h;,
        Lz3/w$b;,
        Lz3/w$c;,
        Lz3/w$i;,
        Lz3/w$j;,
        Lz3/w$a;,
        Lz3/w$e;
    }
.end annotation


# static fields
.field public static final g:Lz3/w;

.field public static final h:Ljava/lang/String;

.field public static final i:Ljava/lang/String;

.field public static final j:Ljava/lang/String;

.field public static final k:Ljava/lang/String;

.field public static final l:Ljava/lang/String;

.field public static final m:Ljava/lang/String;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lz3/w$g;

.field public final c:Lz3/w$f;

.field public final d:Lz3/y;

.field public final e:Lz3/w$d;

.field public final f:Lz3/w$h;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Lz3/w$c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lz3/w$c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LUf/m0;->g:LUf/m0;

    .line 7
    .line 8
    sget-object v1, LUf/E;->b:LUf/E$b;

    .line 9
    .line 10
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 11
    .line 12
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 13
    .line 14
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 15
    .line 16
    new-instance v1, Lz3/w$f$a;

    .line 17
    .line 18
    invoke-direct {v1}, Lz3/w$f$a;-><init>()V

    .line 19
    .line 20
    .line 21
    sget-object v8, Lz3/w$h;->d:Lz3/w$h;

    .line 22
    .line 23
    const/4 v9, 0x1

    .line 24
    new-instance v2, Lz3/w;

    .line 25
    .line 26
    new-instance v4, Lz3/w$d;

    .line 27
    .line 28
    invoke-direct {v4, v0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 29
    .line 30
    .line 31
    new-instance v6, Lz3/w$f;

    .line 32
    .line 33
    invoke-direct {v6, v1}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 34
    .line 35
    .line 36
    sget-object v7, Lz3/y;->L:Lz3/y;

    .line 37
    .line 38
    const-string v3, ""

    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    invoke-direct/range {v2 .. v8}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 42
    .line 43
    .line 44
    sput-object v2, Lz3/w;->g:Lz3/w;

    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    const/16 v1, 0x24

    .line 48
    .line 49
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Lz3/w;->h:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {v9, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Lz3/w;->i:Ljava/lang/String;

    .line 60
    .line 61
    const/4 v0, 0x2

    .line 62
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    sput-object v0, Lz3/w;->j:Ljava/lang/String;

    .line 67
    .line 68
    const/4 v0, 0x3

    .line 69
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sput-object v0, Lz3/w;->k:Ljava/lang/String;

    .line 74
    .line 75
    const/4 v0, 0x4

    .line 76
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    sput-object v0, Lz3/w;->l:Ljava/lang/String;

    .line 81
    .line 82
    const/4 v0, 0x5

    .line 83
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sput-object v0, Lz3/w;->m:Ljava/lang/String;

    .line 88
    .line 89
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz3/w;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p3, p0, Lz3/w;->b:Lz3/w$g;

    .line 7
    .line 8
    iput-object p4, p0, Lz3/w;->c:Lz3/w$f;

    .line 9
    .line 10
    iput-object p5, p0, Lz3/w;->d:Lz3/y;

    .line 11
    .line 12
    iput-object p2, p0, Lz3/w;->e:Lz3/w$d;

    .line 13
    .line 14
    iput-object p6, p0, Lz3/w;->f:Lz3/w$h;

    .line 15
    .line 16
    return-void
.end method

.method public static b(ILandroid/os/Bundle;)Lz3/w;
    .locals 27

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    sget-object v2, Lz3/w;->h:Ljava/lang/String;

    .line 4
    .line 5
    const-string v3, ""

    .line 6
    .line 7
    invoke-virtual {v0, v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v5

    .line 11
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    sget-object v2, Lz3/w;->i:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    sget-object v2, Lz3/w$f;->f:Lz3/w$f;

    .line 23
    .line 24
    :goto_0
    move-object v8, v2

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    invoke-static {v2}, Lz3/w$f;->b(Landroid/os/Bundle;)Lz3/w$f;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    goto :goto_0

    .line 31
    :goto_1
    sget-object v2, Lz3/w;->j:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    sget-object v2, Lz3/y;->L:Lz3/y;

    .line 40
    .line 41
    :goto_2
    move-object v9, v2

    .line 42
    goto :goto_3

    .line 43
    :cond_1
    move/from16 v3, p0

    .line 44
    .line 45
    invoke-static {v3, v2}, Lz3/y;->b(ILandroid/os/Bundle;)Lz3/y;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    goto :goto_2

    .line 50
    :goto_3
    sget-object v2, Lz3/w;->k:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    const/4 v3, 0x0

    .line 57
    if-nez v2, :cond_2

    .line 58
    .line 59
    sget-object v2, Lz3/w$d;->r:Lz3/w$d;

    .line 60
    .line 61
    :goto_4
    move-object v6, v2

    .line 62
    goto/16 :goto_b

    .line 63
    .line 64
    :cond_2
    new-instance v4, Lz3/w$c$a;

    .line 65
    .line 66
    invoke-direct {v4}, Lz3/w$c$a;-><init>()V

    .line 67
    .line 68
    .line 69
    sget-object v6, Lz3/w$c;->i:Lz3/w$c;

    .line 70
    .line 71
    iget-wide v10, v6, Lz3/w$c;->a:J

    .line 72
    .line 73
    sget-object v7, Lz3/w$c;->j:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {v2, v7, v10, v11}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 76
    .line 77
    .line 78
    move-result-wide v10

    .line 79
    invoke-static {v10, v11}, LC3/d0;->N(J)J

    .line 80
    .line 81
    .line 82
    move-result-wide v10

    .line 83
    const-wide/16 v12, 0x0

    .line 84
    .line 85
    cmp-long v7, v10, v12

    .line 86
    .line 87
    if-ltz v7, :cond_3

    .line 88
    .line 89
    const/4 v7, 0x1

    .line 90
    goto :goto_5

    .line 91
    :cond_3
    move v7, v3

    .line 92
    :goto_5
    invoke-static {v7}, LF3/m;->n(Z)V

    .line 93
    .line 94
    .line 95
    iput-wide v10, v4, Lz3/w$c$a;->a:J

    .line 96
    .line 97
    sget-object v7, Lz3/w$c;->k:Ljava/lang/String;

    .line 98
    .line 99
    iget-wide v10, v6, Lz3/w$c;->c:J

    .line 100
    .line 101
    invoke-virtual {v2, v7, v10, v11}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 102
    .line 103
    .line 104
    move-result-wide v10

    .line 105
    invoke-static {v10, v11}, LC3/d0;->N(J)J

    .line 106
    .line 107
    .line 108
    move-result-wide v10

    .line 109
    const-wide/high16 v14, -0x8000000000000000L

    .line 110
    .line 111
    cmp-long v7, v10, v14

    .line 112
    .line 113
    if-eqz v7, :cond_5

    .line 114
    .line 115
    cmp-long v7, v10, v12

    .line 116
    .line 117
    if-ltz v7, :cond_4

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_4
    move v7, v3

    .line 121
    goto :goto_7

    .line 122
    :cond_5
    :goto_6
    const/4 v7, 0x1

    .line 123
    :goto_7
    invoke-static {v7}, LF3/m;->n(Z)V

    .line 124
    .line 125
    .line 126
    iput-wide v10, v4, Lz3/w$c$a;->b:J

    .line 127
    .line 128
    sget-object v7, Lz3/w$c;->l:Ljava/lang/String;

    .line 129
    .line 130
    iget-boolean v10, v6, Lz3/w$c;->e:Z

    .line 131
    .line 132
    invoke-virtual {v2, v7, v10}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 133
    .line 134
    .line 135
    move-result v7

    .line 136
    iput-boolean v7, v4, Lz3/w$c$a;->c:Z

    .line 137
    .line 138
    sget-object v7, Lz3/w$c;->m:Ljava/lang/String;

    .line 139
    .line 140
    iget-boolean v10, v6, Lz3/w$c;->f:Z

    .line 141
    .line 142
    invoke-virtual {v2, v7, v10}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 143
    .line 144
    .line 145
    move-result v7

    .line 146
    iput-boolean v7, v4, Lz3/w$c$a;->d:Z

    .line 147
    .line 148
    sget-object v7, Lz3/w$c;->n:Ljava/lang/String;

    .line 149
    .line 150
    iget-boolean v10, v6, Lz3/w$c;->g:Z

    .line 151
    .line 152
    invoke-virtual {v2, v7, v10}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 153
    .line 154
    .line 155
    move-result v7

    .line 156
    iput-boolean v7, v4, Lz3/w$c$a;->e:Z

    .line 157
    .line 158
    sget-object v7, Lz3/w$c;->q:Ljava/lang/String;

    .line 159
    .line 160
    iget-boolean v10, v6, Lz3/w$c;->h:Z

    .line 161
    .line 162
    invoke-virtual {v2, v7, v10}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 163
    .line 164
    .line 165
    move-result v7

    .line 166
    iput-boolean v7, v4, Lz3/w$c$a;->f:Z

    .line 167
    .line 168
    sget-object v7, Lz3/w$c;->o:Ljava/lang/String;

    .line 169
    .line 170
    iget-wide v10, v6, Lz3/w$c;->b:J

    .line 171
    .line 172
    move-wide/from16 v16, v12

    .line 173
    .line 174
    invoke-virtual {v2, v7, v10, v11}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 175
    .line 176
    .line 177
    move-result-wide v12

    .line 178
    cmp-long v7, v12, v10

    .line 179
    .line 180
    if-eqz v7, :cond_7

    .line 181
    .line 182
    cmp-long v7, v12, v16

    .line 183
    .line 184
    if-ltz v7, :cond_6

    .line 185
    .line 186
    const/4 v7, 0x1

    .line 187
    goto :goto_8

    .line 188
    :cond_6
    move v7, v3

    .line 189
    :goto_8
    invoke-static {v7}, LF3/m;->n(Z)V

    .line 190
    .line 191
    .line 192
    iput-wide v12, v4, Lz3/w$c$a;->a:J

    .line 193
    .line 194
    :cond_7
    sget-object v7, Lz3/w$c;->p:Ljava/lang/String;

    .line 195
    .line 196
    iget-wide v10, v6, Lz3/w$c;->d:J

    .line 197
    .line 198
    invoke-virtual {v2, v7, v10, v11}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 199
    .line 200
    .line 201
    move-result-wide v6

    .line 202
    cmp-long v2, v6, v10

    .line 203
    .line 204
    if-eqz v2, :cond_a

    .line 205
    .line 206
    cmp-long v2, v6, v14

    .line 207
    .line 208
    if-eqz v2, :cond_9

    .line 209
    .line 210
    cmp-long v2, v6, v16

    .line 211
    .line 212
    if-ltz v2, :cond_8

    .line 213
    .line 214
    goto :goto_9

    .line 215
    :cond_8
    move v2, v3

    .line 216
    goto :goto_a

    .line 217
    :cond_9
    :goto_9
    const/4 v2, 0x1

    .line 218
    :goto_a
    invoke-static {v2}, LF3/m;->n(Z)V

    .line 219
    .line 220
    .line 221
    iput-wide v6, v4, Lz3/w$c$a;->b:J

    .line 222
    .line 223
    :cond_a
    new-instance v2, Lz3/w$d;

    .line 224
    .line 225
    invoke-direct {v2, v4}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 226
    .line 227
    .line 228
    goto/16 :goto_4

    .line 229
    .line 230
    :goto_b
    sget-object v2, Lz3/w;->l:Ljava/lang/String;

    .line 231
    .line 232
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    if-nez v2, :cond_b

    .line 237
    .line 238
    sget-object v2, Lz3/w$h;->d:Lz3/w$h;

    .line 239
    .line 240
    :goto_c
    move-object v10, v2

    .line 241
    goto :goto_d

    .line 242
    :cond_b
    new-instance v4, Lz3/w$h$a;

    .line 243
    .line 244
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 245
    .line 246
    .line 247
    sget-object v7, Lz3/w$h;->e:Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {v2, v7}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 250
    .line 251
    .line 252
    move-result-object v7

    .line 253
    check-cast v7, Landroid/net/Uri;

    .line 254
    .line 255
    iput-object v7, v4, Lz3/w$h$a;->a:Landroid/net/Uri;

    .line 256
    .line 257
    sget-object v7, Lz3/w$h;->f:Ljava/lang/String;

    .line 258
    .line 259
    invoke-virtual {v2, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v7

    .line 263
    iput-object v7, v4, Lz3/w$h$a;->b:Ljava/lang/String;

    .line 264
    .line 265
    sget-object v7, Lz3/w$h;->g:Ljava/lang/String;

    .line 266
    .line 267
    invoke-virtual {v2, v7}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    invoke-static {v2}, LC3/d0;->n(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 272
    .line 273
    .line 274
    move-result-object v2

    .line 275
    iput-object v2, v4, Lz3/w$h$a;->c:Landroid/os/Bundle;

    .line 276
    .line 277
    new-instance v2, Lz3/w$h;

    .line 278
    .line 279
    invoke-direct {v2, v4}, Lz3/w$h;-><init>(Lz3/w$h$a;)V

    .line 280
    .line 281
    .line 282
    goto :goto_c

    .line 283
    :goto_d
    sget-object v2, Lz3/w;->m:Ljava/lang/String;

    .line 284
    .line 285
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    if-nez v0, :cond_c

    .line 290
    .line 291
    const/4 v7, 0x0

    .line 292
    goto/16 :goto_1a

    .line 293
    .line 294
    :cond_c
    sget-object v4, Lz3/w$g;->k:Ljava/lang/String;

    .line 295
    .line 296
    invoke-virtual {v0, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 297
    .line 298
    .line 299
    move-result-object v4

    .line 300
    if-nez v4, :cond_d

    .line 301
    .line 302
    const/16 v16, 0x1

    .line 303
    .line 304
    const/16 v20, 0x0

    .line 305
    .line 306
    goto/16 :goto_13

    .line 307
    .line 308
    :cond_d
    sget-object v7, Lz3/w$e;->i:Ljava/lang/String;

    .line 309
    .line 310
    invoke-virtual {v4, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v7

    .line 314
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 315
    .line 316
    .line 317
    invoke-static {v7}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 318
    .line 319
    .line 320
    move-result-object v7

    .line 321
    sget-object v11, Lz3/w$e;->j:Ljava/lang/String;

    .line 322
    .line 323
    invoke-virtual {v4, v11}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 324
    .line 325
    .line 326
    move-result-object v11

    .line 327
    check-cast v11, Landroid/net/Uri;

    .line 328
    .line 329
    sget-object v12, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 330
    .line 331
    sget-object v13, Lz3/w$e;->k:Ljava/lang/String;

    .line 332
    .line 333
    invoke-virtual {v4, v13}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 334
    .line 335
    .line 336
    move-result-object v13

    .line 337
    if-eqz v13, :cond_e

    .line 338
    .line 339
    goto :goto_e

    .line 340
    :cond_e
    move-object v13, v12

    .line 341
    :goto_e
    if-ne v13, v12, :cond_f

    .line 342
    .line 343
    sget-object v12, LUf/m0;->g:LUf/m0;

    .line 344
    .line 345
    const/16 v16, 0x1

    .line 346
    .line 347
    goto :goto_11

    .line 348
    :cond_f
    new-instance v14, Ljava/util/HashMap;

    .line 349
    .line 350
    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    .line 351
    .line 352
    .line 353
    if-ne v13, v12, :cond_11

    .line 354
    .line 355
    :cond_10
    const/16 v16, 0x1

    .line 356
    .line 357
    goto :goto_10

    .line 358
    :cond_11
    invoke-virtual {v13}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 359
    .line 360
    .line 361
    move-result-object v12

    .line 362
    invoke-interface {v12}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 363
    .line 364
    .line 365
    move-result-object v12

    .line 366
    :cond_12
    :goto_f
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 367
    .line 368
    .line 369
    move-result v15

    .line 370
    if-eqz v15, :cond_10

    .line 371
    .line 372
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v15

    .line 376
    check-cast v15, Ljava/lang/String;

    .line 377
    .line 378
    const/16 v16, 0x1

    .line 379
    .line 380
    invoke-virtual {v13, v15}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v1

    .line 384
    if-eqz v1, :cond_12

    .line 385
    .line 386
    invoke-virtual {v14, v15, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    goto :goto_f

    .line 390
    :goto_10
    invoke-static {v14}, LUf/G;->b(Ljava/util/Map;)LUf/G;

    .line 391
    .line 392
    .line 393
    move-result-object v12

    .line 394
    :goto_11
    sget-object v1, Lz3/w$e;->l:Ljava/lang/String;

    .line 395
    .line 396
    invoke-virtual {v4, v1, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 397
    .line 398
    .line 399
    move-result v1

    .line 400
    sget-object v13, Lz3/w$e;->m:Ljava/lang/String;

    .line 401
    .line 402
    invoke-virtual {v4, v13, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 403
    .line 404
    .line 405
    move-result v13

    .line 406
    sget-object v14, Lz3/w$e;->n:Ljava/lang/String;

    .line 407
    .line 408
    invoke-virtual {v4, v14, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 409
    .line 410
    .line 411
    move-result v14

    .line 412
    new-instance v15, Ljava/util/ArrayList;

    .line 413
    .line 414
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 415
    .line 416
    .line 417
    sget-object v2, Lz3/w$e;->o:Ljava/lang/String;

    .line 418
    .line 419
    invoke-virtual {v4, v2}, Landroid/os/Bundle;->getIntegerArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 420
    .line 421
    .line 422
    move-result-object v2

    .line 423
    if-eqz v2, :cond_13

    .line 424
    .line 425
    move-object v15, v2

    .line 426
    :cond_13
    invoke-static {v15}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 427
    .line 428
    .line 429
    move-result-object v2

    .line 430
    sget-object v15, Lz3/w$e;->p:Ljava/lang/String;

    .line 431
    .line 432
    invoke-virtual {v4, v15}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 433
    .line 434
    .line 435
    move-result-object v4

    .line 436
    new-instance v15, Lz3/w$e$a;

    .line 437
    .line 438
    invoke-direct {v15, v7}, Lz3/w$e$a;-><init>(Ljava/util/UUID;)V

    .line 439
    .line 440
    .line 441
    iput-object v11, v15, Lz3/w$e$a;->b:Landroid/net/Uri;

    .line 442
    .line 443
    invoke-static {v12}, LUf/G;->b(Ljava/util/Map;)LUf/G;

    .line 444
    .line 445
    .line 446
    move-result-object v7

    .line 447
    iput-object v7, v15, Lz3/w$e$a;->c:LUf/G;

    .line 448
    .line 449
    iput-boolean v1, v15, Lz3/w$e$a;->d:Z

    .line 450
    .line 451
    iput-boolean v14, v15, Lz3/w$e$a;->f:Z

    .line 452
    .line 453
    iput-boolean v13, v15, Lz3/w$e$a;->e:Z

    .line 454
    .line 455
    invoke-static {v2}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 456
    .line 457
    .line 458
    move-result-object v1

    .line 459
    iput-object v1, v15, Lz3/w$e$a;->g:LUf/E;

    .line 460
    .line 461
    if-eqz v4, :cond_14

    .line 462
    .line 463
    array-length v1, v4

    .line 464
    invoke-static {v4, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 465
    .line 466
    .line 467
    move-result-object v1

    .line 468
    goto :goto_12

    .line 469
    :cond_14
    const/4 v1, 0x0

    .line 470
    :goto_12
    iput-object v1, v15, Lz3/w$e$a;->h:[B

    .line 471
    .line 472
    new-instance v1, Lz3/w$e;

    .line 473
    .line 474
    invoke-direct {v1, v15}, Lz3/w$e;-><init>(Lz3/w$e$a;)V

    .line 475
    .line 476
    .line 477
    move-object/from16 v20, v1

    .line 478
    .line 479
    :goto_13
    sget-object v1, Lz3/w$g;->l:Ljava/lang/String;

    .line 480
    .line 481
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 482
    .line 483
    .line 484
    move-result-object v1

    .line 485
    if-nez v1, :cond_15

    .line 486
    .line 487
    const/16 v21, 0x0

    .line 488
    .line 489
    goto :goto_14

    .line 490
    :cond_15
    sget-object v2, Lz3/w$a;->c:Ljava/lang/String;

    .line 491
    .line 492
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 493
    .line 494
    .line 495
    move-result-object v2

    .line 496
    check-cast v2, Landroid/net/Uri;

    .line 497
    .line 498
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 499
    .line 500
    .line 501
    sget-object v4, Lz3/w$a;->d:Ljava/lang/String;

    .line 502
    .line 503
    invoke-virtual {v1, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 504
    .line 505
    .line 506
    move-result-object v1

    .line 507
    new-instance v4, Lz3/w$a$a;

    .line 508
    .line 509
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 510
    .line 511
    .line 512
    iput-object v2, v4, Lz3/w$a$a;->a:Landroid/net/Uri;

    .line 513
    .line 514
    iput-object v1, v4, Lz3/w$a$a;->b:Ljava/lang/String;

    .line 515
    .line 516
    new-instance v2, Lz3/w$a;

    .line 517
    .line 518
    invoke-direct {v2, v4}, Lz3/w$a;-><init>(Lz3/w$a$a;)V

    .line 519
    .line 520
    .line 521
    move-object/from16 v21, v2

    .line 522
    .line 523
    :goto_14
    sget-object v1, Lz3/w$g;->m:Ljava/lang/String;

    .line 524
    .line 525
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 526
    .line 527
    .line 528
    move-result-object v1

    .line 529
    if-nez v1, :cond_16

    .line 530
    .line 531
    sget-object v1, LUf/E;->b:LUf/E$b;

    .line 532
    .line 533
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 534
    .line 535
    :goto_15
    move-object/from16 v22, v1

    .line 536
    .line 537
    goto :goto_17

    .line 538
    :cond_16
    sget-object v2, LUf/E;->b:LUf/E$b;

    .line 539
    .line 540
    new-instance v2, LUf/E$a;

    .line 541
    .line 542
    invoke-direct {v2}, LUf/E$a;-><init>()V

    .line 543
    .line 544
    .line 545
    move v4, v3

    .line 546
    :goto_16
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 547
    .line 548
    .line 549
    move-result v7

    .line 550
    if-ge v4, v7, :cond_17

    .line 551
    .line 552
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 553
    .line 554
    .line 555
    move-result-object v7

    .line 556
    check-cast v7, Landroid/os/Bundle;

    .line 557
    .line 558
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 559
    .line 560
    .line 561
    new-instance v11, Lz3/I;

    .line 562
    .line 563
    sget-object v12, Lz3/I;->d:Ljava/lang/String;

    .line 564
    .line 565
    invoke-virtual {v7, v12, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 566
    .line 567
    .line 568
    move-result v12

    .line 569
    sget-object v13, Lz3/I;->e:Ljava/lang/String;

    .line 570
    .line 571
    invoke-virtual {v7, v13, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 572
    .line 573
    .line 574
    move-result v13

    .line 575
    sget-object v14, Lz3/I;->f:Ljava/lang/String;

    .line 576
    .line 577
    invoke-virtual {v7, v14, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 578
    .line 579
    .line 580
    move-result v7

    .line 581
    invoke-direct {v11, v12, v13, v7}, Lz3/I;-><init>(III)V

    .line 582
    .line 583
    .line 584
    invoke-virtual {v2, v11}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 585
    .line 586
    .line 587
    add-int/lit8 v4, v4, 0x1

    .line 588
    .line 589
    goto :goto_16

    .line 590
    :cond_17
    invoke-virtual {v2}, LUf/E$a;->g()LUf/l0;

    .line 591
    .line 592
    .line 593
    move-result-object v1

    .line 594
    goto :goto_15

    .line 595
    :goto_17
    sget-object v1, Lz3/w$g;->o:Ljava/lang/String;

    .line 596
    .line 597
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 598
    .line 599
    .line 600
    move-result-object v1

    .line 601
    if-nez v1, :cond_18

    .line 602
    .line 603
    sget-object v1, LUf/E;->b:LUf/E$b;

    .line 604
    .line 605
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 606
    .line 607
    :goto_18
    move-object/from16 v24, v1

    .line 608
    .line 609
    goto :goto_19

    .line 610
    :cond_18
    new-instance v2, LA/e;

    .line 611
    .line 612
    const/16 v3, 0x9

    .line 613
    .line 614
    invoke-direct {v2, v3}, LA/e;-><init>(I)V

    .line 615
    .line 616
    .line 617
    invoke-static {v2, v1}, LC3/h;->a(LTf/e;Ljava/util/List;)LUf/l0;

    .line 618
    .line 619
    .line 620
    move-result-object v1

    .line 621
    goto :goto_18

    .line 622
    :goto_19
    sget-object v1, Lz3/w$g;->p:Ljava/lang/String;

    .line 623
    .line 624
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 630
    .line 631
    .line 632
    move-result-wide v25

    .line 633
    new-instance v17, Lz3/w$g;

    .line 634
    .line 635
    sget-object v1, Lz3/w$g;->i:Ljava/lang/String;

    .line 636
    .line 637
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 638
    .line 639
    .line 640
    move-result-object v1

    .line 641
    move-object/from16 v18, v1

    .line 642
    .line 643
    check-cast v18, Landroid/net/Uri;

    .line 644
    .line 645
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 646
    .line 647
    .line 648
    sget-object v1, Lz3/w$g;->j:Ljava/lang/String;

    .line 649
    .line 650
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 651
    .line 652
    .line 653
    move-result-object v19

    .line 654
    sget-object v1, Lz3/w$g;->n:Ljava/lang/String;

    .line 655
    .line 656
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 657
    .line 658
    .line 659
    move-result-object v23

    .line 660
    invoke-direct/range {v17 .. v26}, Lz3/w$g;-><init>(Landroid/net/Uri;Ljava/lang/String;Lz3/w$e;Lz3/w$a;Ljava/util/List;Ljava/lang/String;LUf/E;J)V

    .line 661
    .line 662
    .line 663
    move-object/from16 v7, v17

    .line 664
    .line 665
    :goto_1a
    new-instance v4, Lz3/w;

    .line 666
    .line 667
    invoke-direct/range {v4 .. v10}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 668
    .line 669
    .line 670
    return-object v4
.end method

.method public static c(Ljava/lang/String;)Lz3/w;
    .locals 20

    .line 1
    new-instance v0, Lz3/w$c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lz3/w$c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lz3/w$e$a;

    .line 7
    .line 8
    invoke-direct {v1}, Lz3/w$e$a;-><init>()V

    .line 9
    .line 10
    .line 11
    sget-object v7, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 12
    .line 13
    sget-object v9, LUf/l0;->e:LUf/l0;

    .line 14
    .line 15
    new-instance v12, Lz3/w$f$a;

    .line 16
    .line 17
    invoke-direct {v12}, Lz3/w$f$a;-><init>()V

    .line 18
    .line 19
    .line 20
    sget-object v19, Lz3/w$h;->d:Lz3/w$h;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    move-object v3, v2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-static/range {p0 .. p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    :goto_0
    iget-object v4, v1, Lz3/w$e$a;->b:Landroid/net/Uri;

    .line 32
    .line 33
    if-eqz v4, :cond_2

    .line 34
    .line 35
    iget-object v4, v1, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 36
    .line 37
    if-eqz v4, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v4, 0x0

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    :goto_1
    const/4 v4, 0x1

    .line 43
    :goto_2
    invoke-static {v4}, LF3/m;->y(Z)V

    .line 44
    .line 45
    .line 46
    move-object v4, v2

    .line 47
    if-eqz v3, :cond_4

    .line 48
    .line 49
    new-instance v2, Lz3/w$g;

    .line 50
    .line 51
    iget-object v5, v1, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 52
    .line 53
    if-eqz v5, :cond_3

    .line 54
    .line 55
    new-instance v4, Lz3/w$e;

    .line 56
    .line 57
    invoke-direct {v4, v1}, Lz3/w$e;-><init>(Lz3/w$e$a;)V

    .line 58
    .line 59
    .line 60
    :cond_3
    move-object v5, v4

    .line 61
    const/4 v8, 0x0

    .line 62
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    const/4 v4, 0x0

    .line 68
    const/4 v6, 0x0

    .line 69
    invoke-direct/range {v2 .. v11}, Lz3/w$g;-><init>(Landroid/net/Uri;Ljava/lang/String;Lz3/w$e;Lz3/w$a;Ljava/util/List;Ljava/lang/String;LUf/E;J)V

    .line 70
    .line 71
    .line 72
    move-object/from16 v16, v2

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    move-object/from16 v16, v4

    .line 76
    .line 77
    :goto_3
    new-instance v13, Lz3/w;

    .line 78
    .line 79
    new-instance v15, Lz3/w$d;

    .line 80
    .line 81
    invoke-direct {v15, v0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 82
    .line 83
    .line 84
    new-instance v0, Lz3/w$f;

    .line 85
    .line 86
    invoke-direct {v0, v12}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 87
    .line 88
    .line 89
    sget-object v18, Lz3/y;->L:Lz3/y;

    .line 90
    .line 91
    const-string v14, ""

    .line 92
    .line 93
    move-object/from16 v17, v0

    .line 94
    .line 95
    invoke-direct/range {v13 .. v19}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 96
    .line 97
    .line 98
    return-object v13
.end method


# virtual methods
.method public final a()Lz3/w$b;
    .locals 5

    .line 1
    new-instance v0, Lz3/w$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lz3/w$c$a;

    .line 7
    .line 8
    invoke-direct {v1}, Lz3/w$c$a;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v1, v0, Lz3/w$b;->d:Lz3/w$c$a;

    .line 12
    .line 13
    new-instance v1, Lz3/w$e$a;

    .line 14
    .line 15
    invoke-direct {v1}, Lz3/w$e$a;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, Lz3/w$b;->e:Lz3/w$e$a;

    .line 19
    .line 20
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 21
    .line 22
    iput-object v1, v0, Lz3/w$b;->f:Ljava/util/List;

    .line 23
    .line 24
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 25
    .line 26
    iput-object v1, v0, Lz3/w$b;->h:LUf/E;

    .line 27
    .line 28
    new-instance v1, Lz3/w$f$a;

    .line 29
    .line 30
    invoke-direct {v1}, Lz3/w$f$a;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v1, v0, Lz3/w$b;->l:Lz3/w$f$a;

    .line 34
    .line 35
    sget-object v1, Lz3/w$h;->d:Lz3/w$h;

    .line 36
    .line 37
    iput-object v1, v0, Lz3/w$b;->m:Lz3/w$h;

    .line 38
    .line 39
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    iput-wide v1, v0, Lz3/w$b;->j:J

    .line 45
    .line 46
    new-instance v1, Lz3/w$c$a;

    .line 47
    .line 48
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 49
    .line 50
    .line 51
    iget-object v2, p0, Lz3/w;->e:Lz3/w$d;

    .line 52
    .line 53
    iget-wide v3, v2, Lz3/w$c;->b:J

    .line 54
    .line 55
    iput-wide v3, v1, Lz3/w$c$a;->a:J

    .line 56
    .line 57
    iget-wide v3, v2, Lz3/w$c;->d:J

    .line 58
    .line 59
    iput-wide v3, v1, Lz3/w$c$a;->b:J

    .line 60
    .line 61
    iget-boolean v3, v2, Lz3/w$c;->e:Z

    .line 62
    .line 63
    iput-boolean v3, v1, Lz3/w$c$a;->c:Z

    .line 64
    .line 65
    iget-boolean v3, v2, Lz3/w$c;->f:Z

    .line 66
    .line 67
    iput-boolean v3, v1, Lz3/w$c$a;->d:Z

    .line 68
    .line 69
    iget-boolean v3, v2, Lz3/w$c;->g:Z

    .line 70
    .line 71
    iput-boolean v3, v1, Lz3/w$c$a;->e:Z

    .line 72
    .line 73
    iget-boolean v2, v2, Lz3/w$c;->h:Z

    .line 74
    .line 75
    iput-boolean v2, v1, Lz3/w$c$a;->f:Z

    .line 76
    .line 77
    iput-object v1, v0, Lz3/w$b;->d:Lz3/w$c$a;

    .line 78
    .line 79
    iget-object v1, p0, Lz3/w;->a:Ljava/lang/String;

    .line 80
    .line 81
    iput-object v1, v0, Lz3/w$b;->a:Ljava/lang/String;

    .line 82
    .line 83
    iget-object v1, p0, Lz3/w;->d:Lz3/y;

    .line 84
    .line 85
    iput-object v1, v0, Lz3/w$b;->k:Lz3/y;

    .line 86
    .line 87
    iget-object v1, p0, Lz3/w;->c:Lz3/w$f;

    .line 88
    .line 89
    invoke-virtual {v1}, Lz3/w$f;->a()Lz3/w$f$a;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    iput-object v1, v0, Lz3/w$b;->l:Lz3/w$f$a;

    .line 94
    .line 95
    iget-object v1, p0, Lz3/w;->f:Lz3/w$h;

    .line 96
    .line 97
    iput-object v1, v0, Lz3/w$b;->m:Lz3/w$h;

    .line 98
    .line 99
    iget-object p0, p0, Lz3/w;->b:Lz3/w$g;

    .line 100
    .line 101
    if-eqz p0, :cond_1

    .line 102
    .line 103
    iget-object v1, p0, Lz3/w$g;->f:Ljava/lang/String;

    .line 104
    .line 105
    iput-object v1, v0, Lz3/w$b;->g:Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, p0, Lz3/w$g;->b:Ljava/lang/String;

    .line 108
    .line 109
    iput-object v1, v0, Lz3/w$b;->c:Ljava/lang/String;

    .line 110
    .line 111
    iget-object v1, p0, Lz3/w$g;->a:Landroid/net/Uri;

    .line 112
    .line 113
    iput-object v1, v0, Lz3/w$b;->b:Landroid/net/Uri;

    .line 114
    .line 115
    iget-object v1, p0, Lz3/w$g;->e:Ljava/util/List;

    .line 116
    .line 117
    iput-object v1, v0, Lz3/w$b;->f:Ljava/util/List;

    .line 118
    .line 119
    iget-object v1, p0, Lz3/w$g;->g:LUf/E;

    .line 120
    .line 121
    iput-object v1, v0, Lz3/w$b;->h:LUf/E;

    .line 122
    .line 123
    iget-object v1, p0, Lz3/w$g;->c:Lz3/w$e;

    .line 124
    .line 125
    if-eqz v1, :cond_0

    .line 126
    .line 127
    invoke-virtual {v1}, Lz3/w$e;->a()Lz3/w$e$a;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    goto :goto_0

    .line 132
    :cond_0
    new-instance v1, Lz3/w$e$a;

    .line 133
    .line 134
    invoke-direct {v1}, Lz3/w$e$a;-><init>()V

    .line 135
    .line 136
    .line 137
    :goto_0
    iput-object v1, v0, Lz3/w$b;->e:Lz3/w$e$a;

    .line 138
    .line 139
    iget-object v1, p0, Lz3/w$g;->d:Lz3/w$a;

    .line 140
    .line 141
    iput-object v1, v0, Lz3/w$b;->i:Lz3/w$a;

    .line 142
    .line 143
    iget-wide v1, p0, Lz3/w$g;->h:J

    .line 144
    .line 145
    iput-wide v1, v0, Lz3/w$b;->j:J

    .line 146
    .line 147
    :cond_1
    return-object v0
.end method

.method public final d(IZ)Landroid/os/Bundle;
    .locals 7

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lz3/w;->a:Ljava/lang/String;

    .line 7
    .line 8
    const-string v2, ""

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    sget-object v2, Lz3/w;->h:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    sget-object v1, Lz3/w$f;->f:Lz3/w$f;

    .line 22
    .line 23
    iget-object v2, p0, Lz3/w;->c:Lz3/w$f;

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Lz3/w$f;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {v2}, Lz3/w$f;->c()Landroid/os/Bundle;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sget-object v2, Lz3/w;->i:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    sget-object v1, Lz3/y;->L:Lz3/y;

    .line 41
    .line 42
    iget-object v2, p0, Lz3/w;->d:Lz3/y;

    .line 43
    .line 44
    invoke-virtual {v2, v1}, Lz3/y;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_2

    .line 49
    .line 50
    invoke-virtual {v2, p1}, Lz3/y;->c(I)Landroid/os/Bundle;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    sget-object v1, Lz3/w;->j:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    sget-object p1, Lz3/w$c;->i:Lz3/w$c;

    .line 60
    .line 61
    iget-object v1, p0, Lz3/w;->e:Lz3/w$d;

    .line 62
    .line 63
    invoke-virtual {v1, p1}, Lz3/w$c;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-nez v2, :cond_b

    .line 68
    .line 69
    new-instance v2, Landroid/os/Bundle;

    .line 70
    .line 71
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 72
    .line 73
    .line 74
    iget-wide v3, p1, Lz3/w$c;->a:J

    .line 75
    .line 76
    iget-wide v5, v1, Lz3/w$c;->a:J

    .line 77
    .line 78
    cmp-long v3, v5, v3

    .line 79
    .line 80
    if-eqz v3, :cond_3

    .line 81
    .line 82
    sget-object v3, Lz3/w$c;->j:Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {v2, v3, v5, v6}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 85
    .line 86
    .line 87
    :cond_3
    iget-wide v3, p1, Lz3/w$c;->c:J

    .line 88
    .line 89
    iget-wide v5, v1, Lz3/w$c;->c:J

    .line 90
    .line 91
    cmp-long v3, v5, v3

    .line 92
    .line 93
    if-eqz v3, :cond_4

    .line 94
    .line 95
    sget-object v3, Lz3/w$c;->k:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {v2, v3, v5, v6}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 98
    .line 99
    .line 100
    :cond_4
    iget-wide v3, p1, Lz3/w$c;->b:J

    .line 101
    .line 102
    iget-wide v5, v1, Lz3/w$c;->b:J

    .line 103
    .line 104
    cmp-long v3, v5, v3

    .line 105
    .line 106
    if-eqz v3, :cond_5

    .line 107
    .line 108
    sget-object v3, Lz3/w$c;->o:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v2, v3, v5, v6}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 111
    .line 112
    .line 113
    :cond_5
    iget-wide v3, p1, Lz3/w$c;->d:J

    .line 114
    .line 115
    iget-wide v5, v1, Lz3/w$c;->d:J

    .line 116
    .line 117
    cmp-long v3, v5, v3

    .line 118
    .line 119
    if-eqz v3, :cond_6

    .line 120
    .line 121
    sget-object v3, Lz3/w$c;->p:Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {v2, v3, v5, v6}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 124
    .line 125
    .line 126
    :cond_6
    iget-boolean v3, p1, Lz3/w$c;->e:Z

    .line 127
    .line 128
    iget-boolean v4, v1, Lz3/w$c;->e:Z

    .line 129
    .line 130
    if-eq v4, v3, :cond_7

    .line 131
    .line 132
    sget-object v3, Lz3/w$c;->l:Ljava/lang/String;

    .line 133
    .line 134
    invoke-virtual {v2, v3, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 135
    .line 136
    .line 137
    :cond_7
    iget-boolean v3, p1, Lz3/w$c;->f:Z

    .line 138
    .line 139
    iget-boolean v4, v1, Lz3/w$c;->f:Z

    .line 140
    .line 141
    if-eq v4, v3, :cond_8

    .line 142
    .line 143
    sget-object v3, Lz3/w$c;->m:Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {v2, v3, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 146
    .line 147
    .line 148
    :cond_8
    iget-boolean v3, p1, Lz3/w$c;->g:Z

    .line 149
    .line 150
    iget-boolean v4, v1, Lz3/w$c;->g:Z

    .line 151
    .line 152
    if-eq v4, v3, :cond_9

    .line 153
    .line 154
    sget-object v3, Lz3/w$c;->n:Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {v2, v3, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 157
    .line 158
    .line 159
    :cond_9
    iget-boolean p1, p1, Lz3/w$c;->h:Z

    .line 160
    .line 161
    iget-boolean v1, v1, Lz3/w$c;->h:Z

    .line 162
    .line 163
    if-eq v1, p1, :cond_a

    .line 164
    .line 165
    sget-object p1, Lz3/w$c;->q:Ljava/lang/String;

    .line 166
    .line 167
    invoke-virtual {v2, p1, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 168
    .line 169
    .line 170
    :cond_a
    sget-object p1, Lz3/w;->k:Ljava/lang/String;

    .line 171
    .line 172
    invoke-virtual {v0, p1, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 173
    .line 174
    .line 175
    :cond_b
    sget-object p1, Lz3/w$h;->d:Lz3/w$h;

    .line 176
    .line 177
    iget-object v1, p0, Lz3/w;->f:Lz3/w$h;

    .line 178
    .line 179
    invoke-virtual {v1, p1}, Lz3/w$h;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result p1

    .line 183
    if-nez p1, :cond_f

    .line 184
    .line 185
    new-instance p1, Landroid/os/Bundle;

    .line 186
    .line 187
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 188
    .line 189
    .line 190
    iget-object v2, v1, Lz3/w$h;->a:Landroid/net/Uri;

    .line 191
    .line 192
    if-eqz v2, :cond_c

    .line 193
    .line 194
    sget-object v3, Lz3/w$h;->e:Ljava/lang/String;

    .line 195
    .line 196
    invoke-virtual {p1, v3, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 197
    .line 198
    .line 199
    :cond_c
    iget-object v2, v1, Lz3/w$h;->b:Ljava/lang/String;

    .line 200
    .line 201
    if-eqz v2, :cond_d

    .line 202
    .line 203
    sget-object v3, Lz3/w$h;->f:Ljava/lang/String;

    .line 204
    .line 205
    invoke-virtual {p1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    :cond_d
    iget-object v1, v1, Lz3/w$h;->c:Landroid/os/Bundle;

    .line 209
    .line 210
    if-eqz v1, :cond_e

    .line 211
    .line 212
    sget-object v2, Lz3/w$h;->g:Ljava/lang/String;

    .line 213
    .line 214
    invoke-virtual {p1, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 215
    .line 216
    .line 217
    :cond_e
    sget-object v1, Lz3/w;->l:Ljava/lang/String;

    .line 218
    .line 219
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 220
    .line 221
    .line 222
    :cond_f
    if-eqz p2, :cond_18

    .line 223
    .line 224
    iget-object p0, p0, Lz3/w;->b:Lz3/w$g;

    .line 225
    .line 226
    if-eqz p0, :cond_18

    .line 227
    .line 228
    new-instance p1, Landroid/os/Bundle;

    .line 229
    .line 230
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 231
    .line 232
    .line 233
    sget-object p2, Lz3/w$g;->i:Ljava/lang/String;

    .line 234
    .line 235
    iget-object v1, p0, Lz3/w$g;->a:Landroid/net/Uri;

    .line 236
    .line 237
    invoke-virtual {p1, p2, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 238
    .line 239
    .line 240
    iget-object p2, p0, Lz3/w$g;->b:Ljava/lang/String;

    .line 241
    .line 242
    if-eqz p2, :cond_10

    .line 243
    .line 244
    sget-object v1, Lz3/w$g;->j:Ljava/lang/String;

    .line 245
    .line 246
    invoke-virtual {p1, v1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    :cond_10
    iget-object p2, p0, Lz3/w$g;->c:Lz3/w$e;

    .line 250
    .line 251
    if-eqz p2, :cond_11

    .line 252
    .line 253
    invoke-virtual {p2}, Lz3/w$e;->b()Landroid/os/Bundle;

    .line 254
    .line 255
    .line 256
    move-result-object p2

    .line 257
    sget-object v1, Lz3/w$g;->k:Ljava/lang/String;

    .line 258
    .line 259
    invoke-virtual {p1, v1, p2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 260
    .line 261
    .line 262
    :cond_11
    iget-object p2, p0, Lz3/w$g;->d:Lz3/w$a;

    .line 263
    .line 264
    if-eqz p2, :cond_13

    .line 265
    .line 266
    new-instance v1, Landroid/os/Bundle;

    .line 267
    .line 268
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 269
    .line 270
    .line 271
    sget-object v2, Lz3/w$a;->c:Ljava/lang/String;

    .line 272
    .line 273
    iget-object v3, p2, Lz3/w$a;->a:Landroid/net/Uri;

    .line 274
    .line 275
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 276
    .line 277
    .line 278
    iget-object p2, p2, Lz3/w$a;->b:Ljava/lang/String;

    .line 279
    .line 280
    if-eqz p2, :cond_12

    .line 281
    .line 282
    sget-object v2, Lz3/w$a;->d:Ljava/lang/String;

    .line 283
    .line 284
    invoke-virtual {v1, v2, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    :cond_12
    sget-object p2, Lz3/w$g;->l:Ljava/lang/String;

    .line 288
    .line 289
    invoke-virtual {p1, p2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 290
    .line 291
    .line 292
    :cond_13
    iget-object p2, p0, Lz3/w$g;->e:Ljava/util/List;

    .line 293
    .line 294
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 295
    .line 296
    .line 297
    move-result v1

    .line 298
    if-nez v1, :cond_14

    .line 299
    .line 300
    new-instance v1, LA/b;

    .line 301
    .line 302
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 303
    .line 304
    .line 305
    invoke-static {p2, v1}, LC3/h;->b(Ljava/util/Collection;LTf/e;)Ljava/util/ArrayList;

    .line 306
    .line 307
    .line 308
    move-result-object p2

    .line 309
    sget-object v1, Lz3/w$g;->m:Ljava/lang/String;

    .line 310
    .line 311
    invoke-virtual {p1, v1, p2}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 312
    .line 313
    .line 314
    :cond_14
    iget-object p2, p0, Lz3/w$g;->f:Ljava/lang/String;

    .line 315
    .line 316
    if-eqz p2, :cond_15

    .line 317
    .line 318
    sget-object v1, Lz3/w$g;->n:Ljava/lang/String;

    .line 319
    .line 320
    invoke-virtual {p1, v1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    :cond_15
    iget-object p2, p0, Lz3/w$g;->g:LUf/E;

    .line 324
    .line 325
    invoke-virtual {p2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 326
    .line 327
    .line 328
    move-result v1

    .line 329
    if-nez v1, :cond_16

    .line 330
    .line 331
    new-instance v1, LA/c;

    .line 332
    .line 333
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 334
    .line 335
    .line 336
    invoke-static {p2, v1}, LC3/h;->b(Ljava/util/Collection;LTf/e;)Ljava/util/ArrayList;

    .line 337
    .line 338
    .line 339
    move-result-object p2

    .line 340
    sget-object v1, Lz3/w$g;->o:Ljava/lang/String;

    .line 341
    .line 342
    invoke-virtual {p1, v1, p2}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 343
    .line 344
    .line 345
    :cond_16
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    iget-wide v3, p0, Lz3/w$g;->h:J

    .line 351
    .line 352
    cmp-long p0, v3, v1

    .line 353
    .line 354
    if-eqz p0, :cond_17

    .line 355
    .line 356
    sget-object p0, Lz3/w$g;->p:Ljava/lang/String;

    .line 357
    .line 358
    invoke-virtual {p1, p0, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 359
    .line 360
    .line 361
    :cond_17
    sget-object p0, Lz3/w;->m:Ljava/lang/String;

    .line 362
    .line 363
    invoke-virtual {v0, p0, p1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 364
    .line 365
    .line 366
    :cond_18
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, Lz3/w;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_1
    check-cast p1, Lz3/w;

    .line 10
    .line 11
    iget-object v0, p1, Lz3/w;->a:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v1, p0, Lz3/w;->a:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-object v0, p0, Lz3/w;->e:Lz3/w$d;

    .line 22
    .line 23
    iget-object v1, p1, Lz3/w;->e:Lz3/w$d;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lz3/w$c;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget-object v0, p0, Lz3/w;->b:Lz3/w$g;

    .line 32
    .line 33
    iget-object v1, p1, Lz3/w;->b:Lz3/w$g;

    .line 34
    .line 35
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    iget-object v0, p0, Lz3/w;->c:Lz3/w$f;

    .line 42
    .line 43
    iget-object v1, p1, Lz3/w;->c:Lz3/w$f;

    .line 44
    .line 45
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    iget-object v0, p0, Lz3/w;->d:Lz3/y;

    .line 52
    .line 53
    iget-object v1, p1, Lz3/w;->d:Lz3/y;

    .line 54
    .line 55
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    iget-object p0, p0, Lz3/w;->f:Lz3/w$h;

    .line 62
    .line 63
    iget-object p1, p1, Lz3/w;->f:Lz3/w$h;

    .line 64
    .line 65
    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-eqz p0, :cond_2

    .line 70
    .line 71
    :goto_0
    const/4 p0, 0x1

    .line 72
    return p0

    .line 73
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 74
    return p0
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lz3/w;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lz3/w;->b:Lz3/w$g;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1}, Lz3/w$g;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    add-int/2addr v0, v1

    .line 20
    mul-int/lit8 v0, v0, 0x1f

    .line 21
    .line 22
    iget-object v1, p0, Lz3/w;->c:Lz3/w$f;

    .line 23
    .line 24
    invoke-virtual {v1}, Lz3/w$f;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    add-int/2addr v1, v0

    .line 29
    mul-int/lit8 v1, v1, 0x1f

    .line 30
    .line 31
    iget-object v0, p0, Lz3/w;->e:Lz3/w$d;

    .line 32
    .line 33
    invoke-virtual {v0}, Lz3/w$c;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    add-int/2addr v0, v1

    .line 38
    mul-int/lit8 v0, v0, 0x1f

    .line 39
    .line 40
    iget-object v1, p0, Lz3/w;->d:Lz3/y;

    .line 41
    .line 42
    invoke-virtual {v1}, Lz3/y;->hashCode()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    add-int/2addr v1, v0

    .line 47
    mul-int/lit8 v1, v1, 0x1f

    .line 48
    .line 49
    iget-object p0, p0, Lz3/w;->f:Lz3/w$h;

    .line 50
    .line 51
    invoke-virtual {p0}, Lz3/w$h;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    add-int/2addr p0, v1

    .line 56
    return p0
.end method
