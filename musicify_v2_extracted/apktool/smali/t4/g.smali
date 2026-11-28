.class public final Lt4/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt4/g$b;,
        Lt4/g$a;
    }
.end annotation


# instance fields
.field public A:J

.field public B:LZ3/p;

.field public C:[Lt4/g$b;

.field public D:[[J

.field public E:I

.field public F:Li4/b;

.field public final a:Lw4/n$a;

.field public final b:I

.field public final c:Z

.field public final d:LC3/K;

.field public final e:LC3/K;

.field public final f:LC3/K;

.field public final g:LC3/K;

.field public final h:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "LD3/d$a;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Lt4/j;

.field public final j:Ljava/util/ArrayList;

.field public k:LUf/l0;

.field public l:I

.field public m:I

.field public n:J

.field public o:I

.field public p:LC3/K;

.field public q:I

.field public r:I

.field public s:I

.field public t:I

.field public u:Z

.field public v:Z

.field public w:Z

.field public x:J

.field public y:Z

.field public z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lw4/n$a;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt4/g;->a:Lw4/n$a;

    .line 5
    .line 6
    iput p2, p0, Lt4/g;->b:I

    .line 7
    .line 8
    and-int/lit16 p1, p2, 0x100

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move p1, v0

    .line 16
    :goto_0
    iput-boolean p1, p0, Lt4/g;->c:Z

    .line 17
    .line 18
    sget-object p1, LUf/E;->b:LUf/E$b;

    .line 19
    .line 20
    sget-object p1, LUf/l0;->e:LUf/l0;

    .line 21
    .line 22
    iput-object p1, p0, Lt4/g;->k:LUf/l0;

    .line 23
    .line 24
    and-int/lit8 p1, p2, 0x4

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    const/4 p1, 0x3

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move p1, v0

    .line 31
    :goto_1
    iput p1, p0, Lt4/g;->l:I

    .line 32
    .line 33
    new-instance p1, Lt4/j;

    .line 34
    .line 35
    invoke-direct {p1}, Lt4/j;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lt4/g;->i:Lt4/j;

    .line 39
    .line 40
    new-instance p1, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Lt4/g;->j:Ljava/util/ArrayList;

    .line 46
    .line 47
    new-instance p1, LC3/K;

    .line 48
    .line 49
    const/16 p2, 0x10

    .line 50
    .line 51
    invoke-direct {p1, p2}, LC3/K;-><init>(I)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lt4/g;->g:LC3/K;

    .line 55
    .line 56
    new-instance p1, Ljava/util/ArrayDeque;

    .line 57
    .line 58
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object p1, p0, Lt4/g;->h:Ljava/util/ArrayDeque;

    .line 62
    .line 63
    new-instance p1, LC3/K;

    .line 64
    .line 65
    sget-object p2, LD3/g;->a:[B

    .line 66
    .line 67
    invoke-direct {p1, p2}, LC3/K;-><init>([B)V

    .line 68
    .line 69
    .line 70
    iput-object p1, p0, Lt4/g;->d:LC3/K;

    .line 71
    .line 72
    new-instance p1, LC3/K;

    .line 73
    .line 74
    const/4 p2, 0x6

    .line 75
    invoke-direct {p1, p2}, LC3/K;-><init>(I)V

    .line 76
    .line 77
    .line 78
    iput-object p1, p0, Lt4/g;->e:LC3/K;

    .line 79
    .line 80
    new-instance p1, LC3/K;

    .line 81
    .line 82
    invoke-direct {p1}, LC3/K;-><init>()V

    .line 83
    .line 84
    .line 85
    iput-object p1, p0, Lt4/g;->f:LC3/K;

    .line 86
    .line 87
    const/4 p1, -0x1

    .line 88
    iput p1, p0, Lt4/g;->q:I

    .line 89
    .line 90
    sget-object p1, LZ3/p;->q:LZ3/p$a;

    .line 91
    .line 92
    iput-object p1, p0, Lt4/g;->B:LZ3/p;

    .line 93
    .line 94
    new-array p1, v0, [Lt4/g$b;

    .line 95
    .line 96
    iput-object p1, p0, Lt4/g;->C:[Lt4/g$b;

    .line 97
    .line 98
    return-void
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 2

    .line 1
    iget v0, p0, Lt4/g;->b:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x10

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lw4/o;

    .line 8
    .line 9
    iget-object v1, p0, Lt4/g;->a:Lw4/n$a;

    .line 10
    .line 11
    invoke-direct {v0, p1, v1}, Lw4/o;-><init>(LZ3/p;Lw4/n$a;)V

    .line 12
    .line 13
    .line 14
    move-object p1, v0

    .line 15
    :cond_0
    iput-object p1, p0, Lt4/g;->B:LZ3/p;

    .line 16
    .line 17
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lt4/g;->b:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    move v0, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v2

    .line 12
    :goto_0
    invoke-static {p1, v2, v0}, Lt4/k;->b(LZ3/o;ZZ)LZ3/J;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-static {p1}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 24
    .line 25
    sget-object v0, LUf/l0;->e:LUf/l0;

    .line 26
    .line 27
    :goto_1
    iput-object v0, p0, Lt4/g;->k:LUf/l0;

    .line 28
    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    return v2
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 47
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v7, 0x2

    .line 10
    const/4 v8, 0x4

    .line 11
    const/4 v9, 0x1

    .line 12
    iget-boolean v10, v0, Lt4/g;->c:Z

    .line 13
    .line 14
    if-eqz v10, :cond_0

    .line 15
    .line 16
    iget-boolean v10, v0, Lt4/g;->z:Z

    .line 17
    .line 18
    if-eqz v10, :cond_0

    .line 19
    .line 20
    :goto_0
    const/16 v19, -0x1

    .line 21
    .line 22
    goto/16 :goto_36

    .line 23
    .line 24
    :cond_0
    :goto_1
    iget v10, v0, Lt4/g;->l:I

    .line 25
    .line 26
    iget-object v12, v0, Lt4/g;->h:Ljava/util/ArrayDeque;

    .line 27
    .line 28
    iget-object v14, v0, Lt4/g;->f:LC3/K;

    .line 29
    .line 30
    iget v15, v0, Lt4/g;->b:I

    .line 31
    .line 32
    const-wide/16 v16, -0x1

    .line 33
    .line 34
    const/4 v13, 0x0

    .line 35
    move-object/from16 v20, v12

    .line 36
    .line 37
    if-eqz v10, :cond_49

    .line 38
    .line 39
    const-wide/32 v21, 0x40000

    .line 40
    .line 41
    .line 42
    if-eq v10, v9, :cond_39

    .line 43
    .line 44
    const-wide/16 v23, 0x8

    .line 45
    .line 46
    if-eq v10, v7, :cond_19

    .line 47
    .line 48
    if-ne v10, v4, :cond_18

    .line 49
    .line 50
    iget-object v3, v0, Lt4/g;->j:Ljava/util/ArrayList;

    .line 51
    .line 52
    iget-object v10, v0, Lt4/g;->i:Lt4/j;

    .line 53
    .line 54
    iget v14, v10, Lt4/j;->b:I

    .line 55
    .line 56
    if-eqz v14, :cond_14

    .line 57
    .line 58
    if-eq v14, v9, :cond_12

    .line 59
    .line 60
    iget-object v15, v10, Lt4/j;->a:Ljava/util/ArrayList;

    .line 61
    .line 62
    const/16 v25, 0x8

    .line 63
    .line 64
    const/16 v5, 0xb01

    .line 65
    .line 66
    const/16 v12, 0xb00

    .line 67
    .line 68
    const/16 v11, 0x890

    .line 69
    .line 70
    if-eq v14, v7, :cond_d

    .line 71
    .line 72
    if-ne v14, v4, :cond_c

    .line 73
    .line 74
    invoke-interface {v1}, LZ3/o;->getPosition()J

    .line 75
    .line 76
    .line 77
    move-result-wide v17

    .line 78
    invoke-interface {v1}, LZ3/o;->getLength()J

    .line 79
    .line 80
    .line 81
    move-result-wide v20

    .line 82
    invoke-interface {v1}, LZ3/o;->getPosition()J

    .line 83
    .line 84
    .line 85
    move-result-wide v22

    .line 86
    sub-long v20, v20, v22

    .line 87
    .line 88
    iget v10, v10, Lt4/j;->c:I

    .line 89
    .line 90
    int-to-long v9, v10

    .line 91
    sub-long v9, v20, v9

    .line 92
    .line 93
    long-to-int v9, v9

    .line 94
    new-instance v10, LC3/K;

    .line 95
    .line 96
    invoke-direct {v10, v9}, LC3/K;-><init>(I)V

    .line 97
    .line 98
    .line 99
    iget-object v14, v10, LC3/K;->a:[B

    .line 100
    .line 101
    invoke-interface {v1, v14, v6, v9}, LZ3/o;->readFully([BII)V

    .line 102
    .line 103
    .line 104
    move v1, v6

    .line 105
    :goto_2
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 106
    .line 107
    .line 108
    move-result v9

    .line 109
    if-ge v1, v9, :cond_b

    .line 110
    .line 111
    invoke-virtual {v15, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v9

    .line 115
    check-cast v9, Lt4/j$a;

    .line 116
    .line 117
    iget-wide v6, v9, Lt4/j$a;->a:J

    .line 118
    .line 119
    sub-long v6, v6, v17

    .line 120
    .line 121
    long-to-int v6, v6

    .line 122
    invoke-virtual {v10, v6}, LC3/K;->N(I)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v10, v8}, LC3/K;->O(I)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v10}, LC3/K;->o()I

    .line 129
    .line 130
    .line 131
    move-result v6

    .line 132
    sget-object v7, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 133
    .line 134
    invoke-virtual {v10, v6, v7}, LC3/K;->y(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v14

    .line 138
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 139
    .line 140
    .line 141
    move-result v21

    .line 142
    move/from16 v31, v8

    .line 143
    .line 144
    sparse-switch v21, :sswitch_data_0

    .line 145
    .line 146
    .line 147
    :goto_3
    const/4 v8, -0x1

    .line 148
    goto :goto_5

    .line 149
    :sswitch_0
    const-string v8, "Super_SlowMotion_BGM"

    .line 150
    .line 151
    invoke-virtual {v14, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v8

    .line 155
    if-nez v8, :cond_1

    .line 156
    .line 157
    goto :goto_4

    .line 158
    :cond_1
    move/from16 v8, v31

    .line 159
    .line 160
    goto :goto_5

    .line 161
    :sswitch_1
    const-string v8, "Super_SlowMotion_Deflickering_On"

    .line 162
    .line 163
    invoke-virtual {v14, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v8

    .line 167
    if-nez v8, :cond_2

    .line 168
    .line 169
    goto :goto_4

    .line 170
    :cond_2
    move v8, v4

    .line 171
    goto :goto_5

    .line 172
    :sswitch_2
    const-string v8, "Super_SlowMotion_Data"

    .line 173
    .line 174
    invoke-virtual {v14, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v8

    .line 178
    if-nez v8, :cond_3

    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_3
    const/4 v8, 0x2

    .line 182
    goto :goto_5

    .line 183
    :sswitch_3
    const-string v8, "Super_SlowMotion_Edit_Data"

    .line 184
    .line 185
    invoke-virtual {v14, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v8

    .line 189
    if-nez v8, :cond_4

    .line 190
    .line 191
    goto :goto_4

    .line 192
    :cond_4
    const/4 v8, 0x1

    .line 193
    goto :goto_5

    .line 194
    :sswitch_4
    const-string v8, "SlowMotion_Data"

    .line 195
    .line 196
    invoke-virtual {v14, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v8

    .line 200
    if-nez v8, :cond_5

    .line 201
    .line 202
    :goto_4
    goto :goto_3

    .line 203
    :cond_5
    const/4 v8, 0x0

    .line 204
    :goto_5
    packed-switch v8, :pswitch_data_0

    .line 205
    .line 206
    .line 207
    const-string v0, "Invalid SEF name"

    .line 208
    .line 209
    invoke-static {v13, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    throw v0

    .line 214
    :pswitch_0
    move v8, v5

    .line 215
    goto :goto_6

    .line 216
    :pswitch_1
    const/16 v8, 0xb04

    .line 217
    .line 218
    goto :goto_6

    .line 219
    :pswitch_2
    move v8, v12

    .line 220
    goto :goto_6

    .line 221
    :pswitch_3
    const/16 v8, 0xb03

    .line 222
    .line 223
    goto :goto_6

    .line 224
    :pswitch_4
    move v8, v11

    .line 225
    :goto_6
    add-int/lit8 v6, v6, 0x8

    .line 226
    .line 227
    iget v9, v9, Lt4/j$a;->b:I

    .line 228
    .line 229
    sub-int/2addr v9, v6

    .line 230
    if-eq v8, v11, :cond_8

    .line 231
    .line 232
    if-eq v8, v12, :cond_7

    .line 233
    .line 234
    if-eq v8, v5, :cond_7

    .line 235
    .line 236
    const/16 v14, 0xb03

    .line 237
    .line 238
    if-eq v8, v14, :cond_7

    .line 239
    .line 240
    const/16 v6, 0xb04

    .line 241
    .line 242
    if-ne v8, v6, :cond_6

    .line 243
    .line 244
    goto :goto_7

    .line 245
    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 246
    .line 247
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 248
    .line 249
    .line 250
    throw v0

    .line 251
    :cond_7
    :goto_7
    const/16 v28, 0x1

    .line 252
    .line 253
    goto :goto_9

    .line 254
    :cond_8
    new-instance v6, Ljava/util/ArrayList;

    .line 255
    .line 256
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v10, v9, v7}, LC3/K;->y(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v7

    .line 263
    sget-object v8, Lt4/j;->e:LTf/q;

    .line 264
    .line 265
    invoke-virtual {v8, v7}, LTf/q;->b(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 266
    .line 267
    .line 268
    move-result-object v7

    .line 269
    const/4 v8, 0x0

    .line 270
    :goto_8
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 271
    .line 272
    .line 273
    move-result v9

    .line 274
    if-ge v8, v9, :cond_a

    .line 275
    .line 276
    invoke-interface {v7, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v9

    .line 280
    check-cast v9, Ljava/lang/CharSequence;

    .line 281
    .line 282
    sget-object v14, Lt4/j;->d:LTf/q;

    .line 283
    .line 284
    invoke-virtual {v14, v9}, LTf/q;->b(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 285
    .line 286
    .line 287
    move-result-object v9

    .line 288
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 289
    .line 290
    .line 291
    move-result v14

    .line 292
    if-ne v14, v4, :cond_9

    .line 293
    .line 294
    const/4 v14, 0x0

    .line 295
    :try_start_0
    invoke-interface {v9, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v21

    .line 299
    check-cast v21, Ljava/lang/String;

    .line 300
    .line 301
    invoke-static/range {v21 .. v21}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 302
    .line 303
    .line 304
    move-result-wide v34

    .line 305
    const/4 v14, 0x1

    .line 306
    invoke-interface {v9, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v21

    .line 310
    check-cast v21, Ljava/lang/String;

    .line 311
    .line 312
    invoke-static/range {v21 .. v21}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 313
    .line 314
    .line 315
    move-result-wide v36

    .line 316
    const/4 v14, 0x2

    .line 317
    invoke-interface {v9, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v9

    .line 321
    check-cast v9, Ljava/lang/String;

    .line 322
    .line 323
    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 324
    .line 325
    .line 326
    move-result v9

    .line 327
    const/16 v28, 0x1

    .line 328
    .line 329
    add-int/lit8 v9, v9, -0x1

    .line 330
    .line 331
    shl-int v33, v28, v9

    .line 332
    .line 333
    new-instance v32, Lo4/b$a;

    .line 334
    .line 335
    invoke-direct/range {v32 .. v37}, Lo4/b$a;-><init>(IJJ)V

    .line 336
    .line 337
    .line 338
    move-object/from16 v9, v32

    .line 339
    .line 340
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 341
    .line 342
    .line 343
    add-int/lit8 v8, v8, 0x1

    .line 344
    .line 345
    goto :goto_8

    .line 346
    :catch_0
    move-exception v0

    .line 347
    invoke-static {v0, v13}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    throw v0

    .line 352
    :cond_9
    invoke-static {v13, v13}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    throw v0

    .line 357
    :cond_a
    new-instance v7, Lo4/b;

    .line 358
    .line 359
    invoke-direct {v7, v6}, Lo4/b;-><init>(Ljava/util/ArrayList;)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    goto :goto_7

    .line 366
    :goto_9
    add-int/lit8 v1, v1, 0x1

    .line 367
    .line 368
    move/from16 v8, v31

    .line 369
    .line 370
    const/4 v6, 0x0

    .line 371
    const/4 v7, 0x2

    .line 372
    goto/16 :goto_2

    .line 373
    .line 374
    :cond_b
    const-wide/16 v6, 0x0

    .line 375
    .line 376
    iput-wide v6, v2, LZ3/E;->a:J

    .line 377
    .line 378
    :goto_a
    const/4 v14, 0x1

    .line 379
    goto/16 :goto_10

    .line 380
    .line 381
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 382
    .line 383
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 384
    .line 385
    .line 386
    throw v0

    .line 387
    :cond_d
    invoke-interface {v1}, LZ3/o;->getLength()J

    .line 388
    .line 389
    .line 390
    move-result-wide v6

    .line 391
    iget v3, v10, Lt4/j;->c:I

    .line 392
    .line 393
    add-int/lit8 v3, v3, -0x14

    .line 394
    .line 395
    new-instance v8, LC3/K;

    .line 396
    .line 397
    invoke-direct {v8, v3}, LC3/K;-><init>(I)V

    .line 398
    .line 399
    .line 400
    iget-object v9, v8, LC3/K;->a:[B

    .line 401
    .line 402
    const/4 v14, 0x0

    .line 403
    invoke-interface {v1, v9, v14, v3}, LZ3/o;->readFully([BII)V

    .line 404
    .line 405
    .line 406
    const/4 v1, 0x0

    .line 407
    :goto_b
    div-int/lit8 v9, v3, 0xc

    .line 408
    .line 409
    if-ge v1, v9, :cond_10

    .line 410
    .line 411
    const/4 v14, 0x2

    .line 412
    invoke-virtual {v8, v14}, LC3/K;->O(I)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v8}, LC3/K;->q()S

    .line 416
    .line 417
    .line 418
    move-result v9

    .line 419
    if-eq v9, v11, :cond_e

    .line 420
    .line 421
    if-eq v9, v12, :cond_e

    .line 422
    .line 423
    if-eq v9, v5, :cond_e

    .line 424
    .line 425
    const/16 v14, 0xb03

    .line 426
    .line 427
    const/16 v13, 0xb04

    .line 428
    .line 429
    if-eq v9, v14, :cond_f

    .line 430
    .line 431
    if-eq v9, v13, :cond_f

    .line 432
    .line 433
    move/from16 v9, v25

    .line 434
    .line 435
    invoke-virtual {v8, v9}, LC3/K;->O(I)V

    .line 436
    .line 437
    .line 438
    move-wide/from16 v17, v6

    .line 439
    .line 440
    :goto_c
    const/16 v28, 0x1

    .line 441
    .line 442
    goto :goto_d

    .line 443
    :cond_e
    const/16 v13, 0xb04

    .line 444
    .line 445
    const/16 v14, 0xb03

    .line 446
    .line 447
    :cond_f
    iget v9, v10, Lt4/j;->c:I

    .line 448
    .line 449
    move-wide/from16 v17, v6

    .line 450
    .line 451
    int-to-long v5, v9

    .line 452
    sub-long v6, v17, v5

    .line 453
    .line 454
    invoke-virtual {v8}, LC3/K;->o()I

    .line 455
    .line 456
    .line 457
    move-result v5

    .line 458
    int-to-long v11, v5

    .line 459
    sub-long/2addr v6, v11

    .line 460
    invoke-virtual {v8}, LC3/K;->o()I

    .line 461
    .line 462
    .line 463
    move-result v5

    .line 464
    new-instance v11, Lt4/j$a;

    .line 465
    .line 466
    invoke-direct {v11, v6, v7, v5}, Lt4/j$a;-><init>(JI)V

    .line 467
    .line 468
    .line 469
    invoke-virtual {v15, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 470
    .line 471
    .line 472
    goto :goto_c

    .line 473
    :goto_d
    add-int/lit8 v1, v1, 0x1

    .line 474
    .line 475
    move-wide/from16 v6, v17

    .line 476
    .line 477
    const/16 v5, 0xb01

    .line 478
    .line 479
    const/16 v11, 0x890

    .line 480
    .line 481
    const/16 v12, 0xb00

    .line 482
    .line 483
    const/16 v25, 0x8

    .line 484
    .line 485
    goto :goto_b

    .line 486
    :cond_10
    invoke-virtual {v15}, Ljava/util/ArrayList;->isEmpty()Z

    .line 487
    .line 488
    .line 489
    move-result v1

    .line 490
    if-eqz v1, :cond_11

    .line 491
    .line 492
    const-wide/16 v6, 0x0

    .line 493
    .line 494
    iput-wide v6, v2, LZ3/E;->a:J

    .line 495
    .line 496
    const/4 v14, 0x0

    .line 497
    goto :goto_a

    .line 498
    :cond_11
    iput v4, v10, Lt4/j;->b:I

    .line 499
    .line 500
    const/4 v14, 0x0

    .line 501
    invoke-virtual {v15, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object v1

    .line 505
    check-cast v1, Lt4/j$a;

    .line 506
    .line 507
    iget-wide v3, v1, Lt4/j$a;->a:J

    .line 508
    .line 509
    iput-wide v3, v2, LZ3/E;->a:J

    .line 510
    .line 511
    goto/16 :goto_a

    .line 512
    .line 513
    :cond_12
    move v14, v6

    .line 514
    new-instance v3, LC3/K;

    .line 515
    .line 516
    const/16 v9, 0x8

    .line 517
    .line 518
    invoke-direct {v3, v9}, LC3/K;-><init>(I)V

    .line 519
    .line 520
    .line 521
    iget-object v4, v3, LC3/K;->a:[B

    .line 522
    .line 523
    invoke-interface {v1, v4, v14, v9}, LZ3/o;->readFully([BII)V

    .line 524
    .line 525
    .line 526
    invoke-virtual {v3}, LC3/K;->o()I

    .line 527
    .line 528
    .line 529
    move-result v4

    .line 530
    add-int/2addr v4, v9

    .line 531
    iput v4, v10, Lt4/j;->c:I

    .line 532
    .line 533
    invoke-virtual {v3}, LC3/K;->m()I

    .line 534
    .line 535
    .line 536
    move-result v3

    .line 537
    const v4, 0x53454654

    .line 538
    .line 539
    .line 540
    if-eq v3, v4, :cond_13

    .line 541
    .line 542
    const-wide/16 v6, 0x0

    .line 543
    .line 544
    iput-wide v6, v2, LZ3/E;->a:J

    .line 545
    .line 546
    goto/16 :goto_a

    .line 547
    .line 548
    :cond_13
    invoke-interface {v1}, LZ3/o;->getPosition()J

    .line 549
    .line 550
    .line 551
    move-result-wide v3

    .line 552
    iget v1, v10, Lt4/j;->c:I

    .line 553
    .line 554
    add-int/lit8 v1, v1, -0xc

    .line 555
    .line 556
    int-to-long v5, v1

    .line 557
    sub-long/2addr v3, v5

    .line 558
    iput-wide v3, v2, LZ3/E;->a:J

    .line 559
    .line 560
    const/4 v14, 0x2

    .line 561
    iput v14, v10, Lt4/j;->b:I

    .line 562
    .line 563
    goto/16 :goto_a

    .line 564
    .line 565
    :cond_14
    invoke-interface {v1}, LZ3/o;->getLength()J

    .line 566
    .line 567
    .line 568
    move-result-wide v3

    .line 569
    cmp-long v1, v3, v16

    .line 570
    .line 571
    if-eqz v1, :cond_16

    .line 572
    .line 573
    cmp-long v1, v3, v23

    .line 574
    .line 575
    if-gez v1, :cond_15

    .line 576
    .line 577
    goto :goto_e

    .line 578
    :cond_15
    sub-long v3, v3, v23

    .line 579
    .line 580
    goto :goto_f

    .line 581
    :cond_16
    :goto_e
    const-wide/16 v3, 0x0

    .line 582
    .line 583
    :goto_f
    iput-wide v3, v2, LZ3/E;->a:J

    .line 584
    .line 585
    const/4 v14, 0x1

    .line 586
    iput v14, v10, Lt4/j;->b:I

    .line 587
    .line 588
    :goto_10
    iget-wide v1, v2, LZ3/E;->a:J

    .line 589
    .line 590
    const-wide/16 v26, 0x0

    .line 591
    .line 592
    cmp-long v1, v1, v26

    .line 593
    .line 594
    if-nez v1, :cond_17

    .line 595
    .line 596
    const/4 v1, 0x0

    .line 597
    iput v1, v0, Lt4/g;->l:I

    .line 598
    .line 599
    iput v1, v0, Lt4/g;->o:I

    .line 600
    .line 601
    return v14

    .line 602
    :cond_17
    move v10, v14

    .line 603
    goto/16 :goto_27

    .line 604
    .line 605
    :cond_18
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 606
    .line 607
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 608
    .line 609
    .line 610
    throw v0

    .line 611
    :cond_19
    move/from16 v31, v8

    .line 612
    .line 613
    invoke-interface {v1}, LZ3/o;->getPosition()J

    .line 614
    .line 615
    .line 616
    move-result-wide v4

    .line 617
    iget v6, v0, Lt4/g;->q:I

    .line 618
    .line 619
    const/4 v7, -0x1

    .line 620
    if-ne v6, v7, :cond_24

    .line 621
    .line 622
    const/4 v8, -0x1

    .line 623
    const/4 v9, -0x1

    .line 624
    const/4 v10, 0x1

    .line 625
    const/4 v11, 0x1

    .line 626
    const/4 v12, 0x0

    .line 627
    const-wide v16, 0x7fffffffffffffffL

    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    const-wide v32, 0x7fffffffffffffffL

    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    const-wide v34, 0x7fffffffffffffffL

    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    const-wide v36, 0x7fffffffffffffffL

    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    :goto_11
    iget-object v6, v0, Lt4/g;->C:[Lt4/g$b;

    .line 648
    .line 649
    array-length v7, v6

    .line 650
    if-ge v12, v7, :cond_21

    .line 651
    .line 652
    aget-object v6, v6, v12

    .line 653
    .line 654
    iget v7, v6, Lt4/g$b;->e:I

    .line 655
    .line 656
    iget-object v6, v6, Lt4/g$b;->b:Lt4/o;

    .line 657
    .line 658
    iget v3, v6, Lt4/o;->b:I

    .line 659
    .line 660
    if-ne v7, v3, :cond_1b

    .line 661
    .line 662
    :cond_1a
    :goto_12
    const/16 v28, 0x1

    .line 663
    .line 664
    goto :goto_15

    .line 665
    :cond_1b
    iget-object v3, v6, Lt4/o;->c:[J

    .line 666
    .line 667
    aget-wide v39, v3, v7

    .line 668
    .line 669
    iget-object v3, v0, Lt4/g;->D:[[J

    .line 670
    .line 671
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 672
    .line 673
    .line 674
    aget-object v3, v3, v12

    .line 675
    .line 676
    aget-wide v6, v3, v7

    .line 677
    .line 678
    sub-long v39, v39, v4

    .line 679
    .line 680
    const-wide/16 v26, 0x0

    .line 681
    .line 682
    cmp-long v3, v39, v26

    .line 683
    .line 684
    if-ltz v3, :cond_1d

    .line 685
    .line 686
    cmp-long v3, v39, v21

    .line 687
    .line 688
    if-ltz v3, :cond_1c

    .line 689
    .line 690
    goto :goto_13

    .line 691
    :cond_1c
    const/4 v3, 0x0

    .line 692
    goto :goto_14

    .line 693
    :cond_1d
    :goto_13
    const/4 v3, 0x1

    .line 694
    :goto_14
    if-nez v3, :cond_1e

    .line 695
    .line 696
    if-nez v11, :cond_1f

    .line 697
    .line 698
    :cond_1e
    if-ne v3, v11, :cond_20

    .line 699
    .line 700
    cmp-long v18, v39, v34

    .line 701
    .line 702
    if-gez v18, :cond_20

    .line 703
    .line 704
    :cond_1f
    move v11, v3

    .line 705
    move-wide/from16 v32, v6

    .line 706
    .line 707
    move v9, v12

    .line 708
    move-wide/from16 v34, v39

    .line 709
    .line 710
    :cond_20
    cmp-long v18, v6, v16

    .line 711
    .line 712
    if-gez v18, :cond_1a

    .line 713
    .line 714
    move v10, v3

    .line 715
    move-wide/from16 v16, v6

    .line 716
    .line 717
    move v8, v12

    .line 718
    goto :goto_12

    .line 719
    :goto_15
    add-int/lit8 v12, v12, 0x1

    .line 720
    .line 721
    goto :goto_11

    .line 722
    :cond_21
    cmp-long v3, v16, v36

    .line 723
    .line 724
    if-eqz v3, :cond_22

    .line 725
    .line 726
    if-eqz v10, :cond_22

    .line 727
    .line 728
    const-wide/32 v6, 0xa00000

    .line 729
    .line 730
    .line 731
    add-long v16, v16, v6

    .line 732
    .line 733
    cmp-long v3, v32, v16

    .line 734
    .line 735
    if-gez v3, :cond_23

    .line 736
    .line 737
    :cond_22
    move v8, v9

    .line 738
    :cond_23
    iput v8, v0, Lt4/g;->q:I

    .line 739
    .line 740
    const/4 v7, -0x1

    .line 741
    if-ne v8, v7, :cond_24

    .line 742
    .line 743
    move/from16 v19, v7

    .line 744
    .line 745
    goto/16 :goto_36

    .line 746
    .line 747
    :cond_24
    iget-object v3, v0, Lt4/g;->C:[Lt4/g$b;

    .line 748
    .line 749
    iget v6, v0, Lt4/g;->q:I

    .line 750
    .line 751
    aget-object v3, v3, v6

    .line 752
    .line 753
    iget-object v6, v3, Lt4/g$b;->c:LZ3/M;

    .line 754
    .line 755
    iget v7, v3, Lt4/g$b;->e:I

    .line 756
    .line 757
    iget-object v8, v3, Lt4/g$b;->b:Lt4/o;

    .line 758
    .line 759
    iget-object v9, v8, Lt4/o;->c:[J

    .line 760
    .line 761
    aget-wide v9, v9, v7

    .line 762
    .line 763
    iget-wide v11, v0, Lt4/g;->A:J

    .line 764
    .line 765
    add-long/2addr v9, v11

    .line 766
    iget-object v11, v8, Lt4/o;->d:[I

    .line 767
    .line 768
    aget v12, v11, v7

    .line 769
    .line 770
    sub-long v4, v9, v4

    .line 771
    .line 772
    iget v13, v0, Lt4/g;->r:I

    .line 773
    .line 774
    move-wide/from16 v16, v4

    .line 775
    .line 776
    int-to-long v4, v13

    .line 777
    add-long v4, v16, v4

    .line 778
    .line 779
    const-wide/16 v26, 0x0

    .line 780
    .line 781
    cmp-long v13, v4, v26

    .line 782
    .line 783
    if-ltz v13, :cond_25

    .line 784
    .line 785
    cmp-long v13, v4, v21

    .line 786
    .line 787
    if-ltz v13, :cond_26

    .line 788
    .line 789
    :cond_25
    const/16 v28, 0x1

    .line 790
    .line 791
    goto/16 :goto_20

    .line 792
    .line 793
    :cond_26
    iget-object v2, v3, Lt4/g$b;->a:Lt4/l;

    .line 794
    .line 795
    iget v9, v2, Lt4/l;->h:I

    .line 796
    .line 797
    const/4 v10, 0x1

    .line 798
    if-ne v9, v10, :cond_27

    .line 799
    .line 800
    add-long v4, v4, v23

    .line 801
    .line 802
    add-int/lit8 v12, v12, -0x8

    .line 803
    .line 804
    :cond_27
    long-to-int v4, v4

    .line 805
    invoke-interface {v1, v4}, LZ3/o;->skipFully(I)V

    .line 806
    .line 807
    .line 808
    iget-object v4, v2, Lt4/l;->g:Lz3/r;

    .line 809
    .line 810
    iget-object v5, v4, Lz3/r;->o:Ljava/lang/String;

    .line 811
    .line 812
    const-string v9, "video/avc"

    .line 813
    .line 814
    invoke-static {v5, v9}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 815
    .line 816
    .line 817
    move-result v5

    .line 818
    iget-object v9, v4, Lz3/r;->o:Ljava/lang/String;

    .line 819
    .line 820
    if-eqz v5, :cond_29

    .line 821
    .line 822
    and-int/lit8 v5, v15, 0x20

    .line 823
    .line 824
    if-eqz v5, :cond_28

    .line 825
    .line 826
    goto :goto_16

    .line 827
    :cond_28
    const/4 v10, 0x1

    .line 828
    goto :goto_17

    .line 829
    :cond_29
    const-string v5, "video/hevc"

    .line 830
    .line 831
    invoke-static {v9, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 832
    .line 833
    .line 834
    move-result v5

    .line 835
    if-eqz v5, :cond_28

    .line 836
    .line 837
    and-int/lit16 v5, v15, 0x80

    .line 838
    .line 839
    if-eqz v5, :cond_28

    .line 840
    .line 841
    :goto_16
    const/4 v10, 0x1

    .line 842
    goto :goto_18

    .line 843
    :goto_17
    iput-boolean v10, v0, Lt4/g;->u:Z

    .line 844
    .line 845
    :goto_18
    iget v2, v2, Lt4/l;->k:I

    .line 846
    .line 847
    iget-object v5, v3, Lt4/g$b;->d:LZ3/N;

    .line 848
    .line 849
    if-eqz v2, :cond_30

    .line 850
    .line 851
    iget-object v9, v0, Lt4/g;->e:LC3/K;

    .line 852
    .line 853
    iget-object v13, v9, LC3/K;->a:[B

    .line 854
    .line 855
    const/16 v29, 0x0

    .line 856
    .line 857
    aput-byte v29, v13, v29

    .line 858
    .line 859
    aput-byte v29, v13, v10

    .line 860
    .line 861
    const/16 v30, 0x2

    .line 862
    .line 863
    aput-byte v29, v13, v30

    .line 864
    .line 865
    rsub-int/lit8 v10, v2, 0x4

    .line 866
    .line 867
    add-int/2addr v12, v10

    .line 868
    :goto_19
    iget v14, v0, Lt4/g;->s:I

    .line 869
    .line 870
    if-ge v14, v12, :cond_2f

    .line 871
    .line 872
    iget v14, v0, Lt4/g;->t:I

    .line 873
    .line 874
    if-nez v14, :cond_2e

    .line 875
    .line 876
    iget-boolean v14, v0, Lt4/g;->u:Z

    .line 877
    .line 878
    if-nez v14, :cond_2a

    .line 879
    .line 880
    invoke-static {v4}, LD3/g;->e(Lz3/r;)I

    .line 881
    .line 882
    .line 883
    move-result v14

    .line 884
    add-int/2addr v14, v2

    .line 885
    aget v15, v11, v7

    .line 886
    .line 887
    move/from16 v16, v2

    .line 888
    .line 889
    iget v2, v0, Lt4/g;->r:I

    .line 890
    .line 891
    sub-int/2addr v15, v2

    .line 892
    if-gt v14, v15, :cond_2b

    .line 893
    .line 894
    invoke-static {v4}, LD3/g;->e(Lz3/r;)I

    .line 895
    .line 896
    .line 897
    move-result v2

    .line 898
    add-int v14, v16, v2

    .line 899
    .line 900
    goto :goto_1a

    .line 901
    :cond_2a
    move/from16 v16, v2

    .line 902
    .line 903
    :cond_2b
    move/from16 v14, v16

    .line 904
    .line 905
    const/4 v2, 0x0

    .line 906
    :goto_1a
    invoke-interface {v1, v13, v10, v14}, LZ3/o;->readFully([BII)V

    .line 907
    .line 908
    .line 909
    iget v15, v0, Lt4/g;->r:I

    .line 910
    .line 911
    add-int/2addr v15, v14

    .line 912
    iput v15, v0, Lt4/g;->r:I

    .line 913
    .line 914
    const/4 v14, 0x0

    .line 915
    invoke-virtual {v9, v14}, LC3/K;->N(I)V

    .line 916
    .line 917
    .line 918
    invoke-virtual {v9}, LC3/K;->m()I

    .line 919
    .line 920
    .line 921
    move-result v15

    .line 922
    if-ltz v15, :cond_2d

    .line 923
    .line 924
    sub-int/2addr v15, v2

    .line 925
    iput v15, v0, Lt4/g;->t:I

    .line 926
    .line 927
    iget-object v15, v0, Lt4/g;->d:LC3/K;

    .line 928
    .line 929
    invoke-virtual {v15, v14}, LC3/K;->N(I)V

    .line 930
    .line 931
    .line 932
    move/from16 v14, v31

    .line 933
    .line 934
    invoke-interface {v6, v14, v15}, LZ3/M;->b(ILC3/K;)V

    .line 935
    .line 936
    .line 937
    iget v15, v0, Lt4/g;->s:I

    .line 938
    .line 939
    add-int/2addr v15, v14

    .line 940
    iput v15, v0, Lt4/g;->s:I

    .line 941
    .line 942
    if-lez v2, :cond_2c

    .line 943
    .line 944
    invoke-interface {v6, v2, v9}, LZ3/M;->b(ILC3/K;)V

    .line 945
    .line 946
    .line 947
    iget v14, v0, Lt4/g;->s:I

    .line 948
    .line 949
    add-int/2addr v14, v2

    .line 950
    iput v14, v0, Lt4/g;->s:I

    .line 951
    .line 952
    invoke-static {v13, v2, v4}, LD3/g;->d([BILz3/r;)Z

    .line 953
    .line 954
    .line 955
    move-result v2

    .line 956
    if-eqz v2, :cond_2c

    .line 957
    .line 958
    const/4 v14, 0x1

    .line 959
    iput-boolean v14, v0, Lt4/g;->u:Z

    .line 960
    .line 961
    :cond_2c
    :goto_1b
    move/from16 v2, v16

    .line 962
    .line 963
    const/16 v31, 0x4

    .line 964
    .line 965
    goto :goto_19

    .line 966
    :cond_2d
    const-string v0, "Invalid NAL length"

    .line 967
    .line 968
    const/4 v1, 0x0

    .line 969
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 970
    .line 971
    .line 972
    move-result-object v0

    .line 973
    throw v0

    .line 974
    :cond_2e
    move/from16 v16, v2

    .line 975
    .line 976
    const/4 v2, 0x0

    .line 977
    invoke-interface {v6, v1, v14, v2}, LZ3/M;->a(Lz3/m;IZ)I

    .line 978
    .line 979
    .line 980
    move-result v14

    .line 981
    iget v2, v0, Lt4/g;->r:I

    .line 982
    .line 983
    add-int/2addr v2, v14

    .line 984
    iput v2, v0, Lt4/g;->r:I

    .line 985
    .line 986
    iget v2, v0, Lt4/g;->s:I

    .line 987
    .line 988
    add-int/2addr v2, v14

    .line 989
    iput v2, v0, Lt4/g;->s:I

    .line 990
    .line 991
    iget v2, v0, Lt4/g;->t:I

    .line 992
    .line 993
    sub-int/2addr v2, v14

    .line 994
    iput v2, v0, Lt4/g;->t:I

    .line 995
    .line 996
    goto :goto_1b

    .line 997
    :cond_2f
    move v10, v12

    .line 998
    goto/16 :goto_1e

    .line 999
    .line 1000
    :cond_30
    const-string v2, "audio/ac4"

    .line 1001
    .line 1002
    invoke-virtual {v2, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1003
    .line 1004
    .line 1005
    move-result v2

    .line 1006
    if-eqz v2, :cond_32

    .line 1007
    .line 1008
    iget v2, v0, Lt4/g;->s:I

    .line 1009
    .line 1010
    if-nez v2, :cond_31

    .line 1011
    .line 1012
    invoke-static {v12, v14}, LZ3/c;->a(ILC3/K;)V

    .line 1013
    .line 1014
    .line 1015
    const/4 v9, 0x7

    .line 1016
    invoke-interface {v6, v9, v14}, LZ3/M;->b(ILC3/K;)V

    .line 1017
    .line 1018
    .line 1019
    iget v2, v0, Lt4/g;->s:I

    .line 1020
    .line 1021
    add-int/2addr v2, v9

    .line 1022
    iput v2, v0, Lt4/g;->s:I

    .line 1023
    .line 1024
    goto :goto_1c

    .line 1025
    :cond_31
    const/4 v9, 0x7

    .line 1026
    :goto_1c
    add-int/2addr v12, v9

    .line 1027
    goto :goto_1d

    .line 1028
    :cond_32
    iget-object v2, v3, Lt4/g$b;->f:Lz3/r;

    .line 1029
    .line 1030
    if-eqz v2, :cond_34

    .line 1031
    .line 1032
    const-string v2, "audio/mpeg"

    .line 1033
    .line 1034
    invoke-static {v9, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1035
    .line 1036
    .line 1037
    move-result v2

    .line 1038
    if-eqz v2, :cond_34

    .line 1039
    .line 1040
    iget-object v2, v3, Lt4/g$b;->f:Lz3/r;

    .line 1041
    .line 1042
    const/4 v4, 0x4

    .line 1043
    invoke-virtual {v14, v4}, LC3/K;->K(I)V

    .line 1044
    .line 1045
    .line 1046
    iget-object v9, v14, LC3/K;->a:[B

    .line 1047
    .line 1048
    const/4 v10, 0x0

    .line 1049
    invoke-interface {v1, v9, v10, v4}, LZ3/o;->peekFully([BII)V

    .line 1050
    .line 1051
    .line 1052
    invoke-interface {v1}, LZ3/o;->resetPeekPosition()V

    .line 1053
    .line 1054
    .line 1055
    new-instance v4, LZ3/D$a;

    .line 1056
    .line 1057
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 1058
    .line 1059
    .line 1060
    invoke-virtual {v14}, LC3/K;->m()I

    .line 1061
    .line 1062
    .line 1063
    move-result v9

    .line 1064
    invoke-virtual {v4, v9}, LZ3/D$a;->a(I)Z

    .line 1065
    .line 1066
    .line 1067
    move-result v9

    .line 1068
    if-eqz v9, :cond_33

    .line 1069
    .line 1070
    iget-object v9, v2, Lz3/r;->o:Ljava/lang/String;

    .line 1071
    .line 1072
    iget-object v10, v4, LZ3/D$a;->b:Ljava/lang/String;

    .line 1073
    .line 1074
    invoke-static {v9, v10}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1075
    .line 1076
    .line 1077
    move-result v9

    .line 1078
    if-nez v9, :cond_33

    .line 1079
    .line 1080
    invoke-virtual {v2}, Lz3/r;->a()Lz3/r$a;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v2

    .line 1084
    iget-object v4, v4, LZ3/D$a;->b:Ljava/lang/String;

    .line 1085
    .line 1086
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1087
    .line 1088
    .line 1089
    invoke-static {v4}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1090
    .line 1091
    .line 1092
    move-result-object v4

    .line 1093
    iput-object v4, v2, Lz3/r$a;->n:Ljava/lang/String;

    .line 1094
    .line 1095
    new-instance v4, Lz3/r;

    .line 1096
    .line 1097
    invoke-direct {v4, v2}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 1098
    .line 1099
    .line 1100
    move-object v2, v4

    .line 1101
    :cond_33
    iget-object v4, v3, Lt4/g$b;->c:LZ3/M;

    .line 1102
    .line 1103
    invoke-interface {v4, v2}, LZ3/M;->f(Lz3/r;)V

    .line 1104
    .line 1105
    .line 1106
    const/4 v2, 0x0

    .line 1107
    iput-object v2, v3, Lt4/g$b;->f:Lz3/r;

    .line 1108
    .line 1109
    goto :goto_1d

    .line 1110
    :cond_34
    if-eqz v5, :cond_35

    .line 1111
    .line 1112
    invoke-virtual {v5, v1}, LZ3/N;->c(LZ3/o;)V

    .line 1113
    .line 1114
    .line 1115
    :cond_35
    :goto_1d
    iget v2, v0, Lt4/g;->s:I

    .line 1116
    .line 1117
    if-ge v2, v12, :cond_2f

    .line 1118
    .line 1119
    sub-int v2, v12, v2

    .line 1120
    .line 1121
    const/4 v14, 0x0

    .line 1122
    invoke-interface {v6, v1, v2, v14}, LZ3/M;->a(Lz3/m;IZ)I

    .line 1123
    .line 1124
    .line 1125
    move-result v2

    .line 1126
    iget v4, v0, Lt4/g;->r:I

    .line 1127
    .line 1128
    add-int/2addr v4, v2

    .line 1129
    iput v4, v0, Lt4/g;->r:I

    .line 1130
    .line 1131
    iget v4, v0, Lt4/g;->s:I

    .line 1132
    .line 1133
    add-int/2addr v4, v2

    .line 1134
    iput v4, v0, Lt4/g;->s:I

    .line 1135
    .line 1136
    iget v4, v0, Lt4/g;->t:I

    .line 1137
    .line 1138
    sub-int/2addr v4, v2

    .line 1139
    iput v4, v0, Lt4/g;->t:I

    .line 1140
    .line 1141
    goto :goto_1d

    .line 1142
    :goto_1e
    iget-object v1, v8, Lt4/o;->f:[J

    .line 1143
    .line 1144
    aget-wide v41, v1, v7

    .line 1145
    .line 1146
    iget-object v1, v8, Lt4/o;->g:[I

    .line 1147
    .line 1148
    aget v1, v1, v7

    .line 1149
    .line 1150
    iget-boolean v2, v0, Lt4/g;->u:Z

    .line 1151
    .line 1152
    if-nez v2, :cond_36

    .line 1153
    .line 1154
    const/high16 v2, 0x4000000

    .line 1155
    .line 1156
    or-int/2addr v1, v2

    .line 1157
    :cond_36
    move v9, v1

    .line 1158
    if-eqz v5, :cond_37

    .line 1159
    .line 1160
    const/16 v45, 0x0

    .line 1161
    .line 1162
    const/16 v46, 0x0

    .line 1163
    .line 1164
    move-object/from16 v39, v5

    .line 1165
    .line 1166
    move-object/from16 v40, v6

    .line 1167
    .line 1168
    move/from16 v43, v9

    .line 1169
    .line 1170
    move/from16 v44, v10

    .line 1171
    .line 1172
    invoke-virtual/range {v39 .. v46}, LZ3/N;->b(LZ3/M;JIIILZ3/M$a;)V

    .line 1173
    .line 1174
    .line 1175
    move-object/from16 v1, v39

    .line 1176
    .line 1177
    const/16 v28, 0x1

    .line 1178
    .line 1179
    add-int/lit8 v7, v7, 0x1

    .line 1180
    .line 1181
    iget v2, v8, Lt4/o;->b:I

    .line 1182
    .line 1183
    if-ne v7, v2, :cond_38

    .line 1184
    .line 1185
    const/4 v2, 0x0

    .line 1186
    invoke-virtual {v1, v6, v2}, LZ3/N;->a(LZ3/M;LZ3/M$a;)V

    .line 1187
    .line 1188
    .line 1189
    goto :goto_1f

    .line 1190
    :cond_37
    move-wide/from16 v7, v41

    .line 1191
    .line 1192
    const/16 v28, 0x1

    .line 1193
    .line 1194
    const/4 v11, 0x0

    .line 1195
    const/4 v12, 0x0

    .line 1196
    invoke-interface/range {v6 .. v12}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 1197
    .line 1198
    .line 1199
    :cond_38
    :goto_1f
    iget v1, v3, Lt4/g$b;->e:I

    .line 1200
    .line 1201
    add-int/lit8 v1, v1, 0x1

    .line 1202
    .line 1203
    iput v1, v3, Lt4/g$b;->e:I

    .line 1204
    .line 1205
    const/4 v7, -0x1

    .line 1206
    iput v7, v0, Lt4/g;->q:I

    .line 1207
    .line 1208
    const/4 v14, 0x0

    .line 1209
    iput v14, v0, Lt4/g;->r:I

    .line 1210
    .line 1211
    iput v14, v0, Lt4/g;->s:I

    .line 1212
    .line 1213
    iput v14, v0, Lt4/g;->t:I

    .line 1214
    .line 1215
    iput-boolean v14, v0, Lt4/g;->u:Z

    .line 1216
    .line 1217
    return v14

    .line 1218
    :goto_20
    iput-wide v9, v2, LZ3/E;->a:J

    .line 1219
    .line 1220
    return v28

    .line 1221
    :cond_39
    const/4 v9, 0x7

    .line 1222
    iget-wide v5, v0, Lt4/g;->n:J

    .line 1223
    .line 1224
    iget v3, v0, Lt4/g;->o:I

    .line 1225
    .line 1226
    int-to-long v7, v3

    .line 1227
    sub-long/2addr v5, v7

    .line 1228
    invoke-interface {v1}, LZ3/o;->getPosition()J

    .line 1229
    .line 1230
    .line 1231
    move-result-wide v7

    .line 1232
    add-long/2addr v7, v5

    .line 1233
    iget-object v3, v0, Lt4/g;->p:LC3/K;

    .line 1234
    .line 1235
    if-eqz v3, :cond_42

    .line 1236
    .line 1237
    iget-object v10, v3, LC3/K;->a:[B

    .line 1238
    .line 1239
    iget v11, v0, Lt4/g;->o:I

    .line 1240
    .line 1241
    long-to-int v5, v5

    .line 1242
    invoke-interface {v1, v10, v11, v5}, LZ3/o;->readFully([BII)V

    .line 1243
    .line 1244
    .line 1245
    iget v5, v0, Lt4/g;->m:I

    .line 1246
    .line 1247
    const v6, 0x66747970

    .line 1248
    .line 1249
    .line 1250
    if-ne v5, v6, :cond_41

    .line 1251
    .line 1252
    const/4 v14, 0x1

    .line 1253
    iput-boolean v14, v0, Lt4/g;->v:Z

    .line 1254
    .line 1255
    const/16 v5, 0x8

    .line 1256
    .line 1257
    invoke-virtual {v3, v5}, LC3/K;->N(I)V

    .line 1258
    .line 1259
    .line 1260
    invoke-virtual {v3}, LC3/K;->m()I

    .line 1261
    .line 1262
    .line 1263
    move-result v5

    .line 1264
    const v6, 0x71742020

    .line 1265
    .line 1266
    .line 1267
    const v10, 0x68656963

    .line 1268
    .line 1269
    .line 1270
    if-eq v5, v10, :cond_3b

    .line 1271
    .line 1272
    if-eq v5, v6, :cond_3a

    .line 1273
    .line 1274
    const/4 v5, 0x0

    .line 1275
    goto :goto_21

    .line 1276
    :cond_3a
    const/4 v5, 0x1

    .line 1277
    goto :goto_21

    .line 1278
    :cond_3b
    const/4 v5, 0x2

    .line 1279
    :goto_21
    if-eqz v5, :cond_3c

    .line 1280
    .line 1281
    goto :goto_23

    .line 1282
    :cond_3c
    const/4 v14, 0x4

    .line 1283
    invoke-virtual {v3, v14}, LC3/K;->O(I)V

    .line 1284
    .line 1285
    .line 1286
    :cond_3d
    invoke-virtual {v3}, LC3/K;->a()I

    .line 1287
    .line 1288
    .line 1289
    move-result v5

    .line 1290
    if-lez v5, :cond_40

    .line 1291
    .line 1292
    invoke-virtual {v3}, LC3/K;->m()I

    .line 1293
    .line 1294
    .line 1295
    move-result v5

    .line 1296
    if-eq v5, v10, :cond_3f

    .line 1297
    .line 1298
    if-eq v5, v6, :cond_3e

    .line 1299
    .line 1300
    const/4 v5, 0x0

    .line 1301
    goto :goto_22

    .line 1302
    :cond_3e
    const/4 v5, 0x1

    .line 1303
    goto :goto_22

    .line 1304
    :cond_3f
    const/4 v5, 0x2

    .line 1305
    :goto_22
    if-eqz v5, :cond_3d

    .line 1306
    .line 1307
    goto :goto_23

    .line 1308
    :cond_40
    const/4 v5, 0x0

    .line 1309
    :goto_23
    iput v5, v0, Lt4/g;->E:I

    .line 1310
    .line 1311
    goto :goto_24

    .line 1312
    :cond_41
    invoke-virtual/range {v20 .. v20}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 1313
    .line 1314
    .line 1315
    move-result v5

    .line 1316
    if-nez v5, :cond_44

    .line 1317
    .line 1318
    invoke-virtual/range {v20 .. v20}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 1319
    .line 1320
    .line 1321
    move-result-object v5

    .line 1322
    check-cast v5, LD3/d$a;

    .line 1323
    .line 1324
    new-instance v6, LD3/d$b;

    .line 1325
    .line 1326
    iget v10, v0, Lt4/g;->m:I

    .line 1327
    .line 1328
    invoke-direct {v6, v10, v3}, LD3/d$b;-><init>(ILC3/K;)V

    .line 1329
    .line 1330
    .line 1331
    iget-object v3, v5, LD3/d$a;->c:Ljava/util/ArrayList;

    .line 1332
    .line 1333
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1334
    .line 1335
    .line 1336
    goto :goto_24

    .line 1337
    :cond_42
    iget-boolean v3, v0, Lt4/g;->v:Z

    .line 1338
    .line 1339
    if-nez v3, :cond_43

    .line 1340
    .line 1341
    iget v3, v0, Lt4/g;->m:I

    .line 1342
    .line 1343
    const v10, 0x6d646174

    .line 1344
    .line 1345
    .line 1346
    if-ne v3, v10, :cond_43

    .line 1347
    .line 1348
    const/4 v14, 0x1

    .line 1349
    iput v14, v0, Lt4/g;->E:I

    .line 1350
    .line 1351
    :cond_43
    cmp-long v3, v5, v21

    .line 1352
    .line 1353
    if-gez v3, :cond_45

    .line 1354
    .line 1355
    long-to-int v3, v5

    .line 1356
    invoke-interface {v1, v3}, LZ3/o;->skipFully(I)V

    .line 1357
    .line 1358
    .line 1359
    :cond_44
    :goto_24
    const/4 v3, 0x0

    .line 1360
    goto :goto_25

    .line 1361
    :cond_45
    invoke-interface {v1}, LZ3/o;->getPosition()J

    .line 1362
    .line 1363
    .line 1364
    move-result-wide v10

    .line 1365
    add-long/2addr v10, v5

    .line 1366
    iput-wide v10, v2, LZ3/E;->a:J

    .line 1367
    .line 1368
    const/4 v3, 0x1

    .line 1369
    :goto_25
    invoke-virtual {v0, v7, v8}, Lt4/g;->f(J)V

    .line 1370
    .line 1371
    .line 1372
    iget-boolean v5, v0, Lt4/g;->w:Z

    .line 1373
    .line 1374
    if-eqz v5, :cond_46

    .line 1375
    .line 1376
    const/4 v14, 0x1

    .line 1377
    iput-boolean v14, v0, Lt4/g;->y:Z

    .line 1378
    .line 1379
    iget-wide v5, v0, Lt4/g;->x:J

    .line 1380
    .line 1381
    iput-wide v5, v2, LZ3/E;->a:J

    .line 1382
    .line 1383
    const/4 v14, 0x0

    .line 1384
    iput-boolean v14, v0, Lt4/g;->w:Z

    .line 1385
    .line 1386
    const/4 v3, 0x1

    .line 1387
    :cond_46
    if-eqz v3, :cond_47

    .line 1388
    .line 1389
    iget v3, v0, Lt4/g;->l:I

    .line 1390
    .line 1391
    const/4 v14, 0x2

    .line 1392
    if-eq v3, v14, :cond_47

    .line 1393
    .line 1394
    const/4 v3, 0x1

    .line 1395
    goto :goto_26

    .line 1396
    :cond_47
    const/4 v3, 0x0

    .line 1397
    :goto_26
    if-eqz v3, :cond_48

    .line 1398
    .line 1399
    const/4 v10, 0x1

    .line 1400
    :goto_27
    return v10

    .line 1401
    :cond_48
    const/4 v6, 0x0

    .line 1402
    const/4 v7, 0x2

    .line 1403
    const/4 v8, 0x4

    .line 1404
    const/4 v9, 0x1

    .line 1405
    goto/16 :goto_1

    .line 1406
    .line 1407
    :cond_49
    move v10, v9

    .line 1408
    const/4 v9, 0x7

    .line 1409
    iget v3, v0, Lt4/g;->o:I

    .line 1410
    .line 1411
    iget-object v5, v0, Lt4/g;->g:LC3/K;

    .line 1412
    .line 1413
    if-nez v3, :cond_4d

    .line 1414
    .line 1415
    iget-object v3, v5, LC3/K;->a:[B

    .line 1416
    .line 1417
    const/4 v6, 0x0

    .line 1418
    const/16 v7, 0x8

    .line 1419
    .line 1420
    invoke-interface {v1, v3, v6, v7, v10}, LZ3/o;->readFully([BIIZ)Z

    .line 1421
    .line 1422
    .line 1423
    move-result v3

    .line 1424
    if-nez v3, :cond_4c

    .line 1425
    .line 1426
    iget v3, v0, Lt4/g;->E:I

    .line 1427
    .line 1428
    const/4 v7, 0x2

    .line 1429
    if-ne v3, v7, :cond_4b

    .line 1430
    .line 1431
    and-int/lit8 v3, v15, 0x2

    .line 1432
    .line 1433
    if-eqz v3, :cond_4b

    .line 1434
    .line 1435
    iget-object v3, v0, Lt4/g;->B:LZ3/p;

    .line 1436
    .line 1437
    const/4 v8, 0x4

    .line 1438
    invoke-interface {v3, v6, v8}, LZ3/p;->track(II)LZ3/M;

    .line 1439
    .line 1440
    .line 1441
    move-result-object v3

    .line 1442
    iget-object v5, v0, Lt4/g;->F:Li4/b;

    .line 1443
    .line 1444
    if-nez v5, :cond_4a

    .line 1445
    .line 1446
    const/4 v13, 0x0

    .line 1447
    goto :goto_28

    .line 1448
    :cond_4a
    new-instance v13, Lz3/z;

    .line 1449
    .line 1450
    const/4 v14, 0x1

    .line 1451
    new-array v10, v14, [Lz3/z$a;

    .line 1452
    .line 1453
    aput-object v5, v10, v6

    .line 1454
    .line 1455
    invoke-direct {v13, v10}, Lz3/z;-><init>([Lz3/z$a;)V

    .line 1456
    .line 1457
    .line 1458
    :goto_28
    new-instance v5, Lz3/r$a;

    .line 1459
    .line 1460
    invoke-direct {v5}, Lz3/r$a;-><init>()V

    .line 1461
    .line 1462
    .line 1463
    iput-object v13, v5, Lz3/r$a;->k:Lz3/z;

    .line 1464
    .line 1465
    invoke-static {v5, v3}, LJ3/w;->a(Lz3/r$a;LZ3/M;)V

    .line 1466
    .line 1467
    .line 1468
    iget-object v3, v0, Lt4/g;->B:LZ3/p;

    .line 1469
    .line 1470
    invoke-interface {v3}, LZ3/p;->endTracks()V

    .line 1471
    .line 1472
    .line 1473
    iget-object v3, v0, Lt4/g;->B:LZ3/p;

    .line 1474
    .line 1475
    new-instance v5, LZ3/F$b;

    .line 1476
    .line 1477
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    invoke-direct {v5, v10, v11}, LZ3/F$b;-><init>(J)V

    .line 1483
    .line 1484
    .line 1485
    invoke-interface {v3, v5}, LZ3/p;->b(LZ3/F;)V

    .line 1486
    .line 1487
    .line 1488
    goto :goto_29

    .line 1489
    :cond_4b
    const/4 v8, 0x4

    .line 1490
    :goto_29
    const/16 v6, 0x8

    .line 1491
    .line 1492
    const/4 v10, 0x1

    .line 1493
    const/4 v14, 0x0

    .line 1494
    const/16 v29, 0x0

    .line 1495
    .line 1496
    goto/16 :goto_35

    .line 1497
    .line 1498
    :cond_4c
    const/16 v3, 0x8

    .line 1499
    .line 1500
    const/4 v7, 0x2

    .line 1501
    const/4 v8, 0x4

    .line 1502
    iput v3, v0, Lt4/g;->o:I

    .line 1503
    .line 1504
    const/4 v6, 0x0

    .line 1505
    invoke-virtual {v5, v6}, LC3/K;->N(I)V

    .line 1506
    .line 1507
    .line 1508
    invoke-virtual {v5}, LC3/K;->C()J

    .line 1509
    .line 1510
    .line 1511
    move-result-wide v10

    .line 1512
    iput-wide v10, v0, Lt4/g;->n:J

    .line 1513
    .line 1514
    invoke-virtual {v5}, LC3/K;->m()I

    .line 1515
    .line 1516
    .line 1517
    move-result v3

    .line 1518
    iput v3, v0, Lt4/g;->m:I

    .line 1519
    .line 1520
    goto :goto_2a

    .line 1521
    :cond_4d
    const/4 v7, 0x2

    .line 1522
    const/4 v8, 0x4

    .line 1523
    :goto_2a
    iget-wide v10, v0, Lt4/g;->n:J

    .line 1524
    .line 1525
    const-wide/16 v12, 0x1

    .line 1526
    .line 1527
    cmp-long v3, v10, v12

    .line 1528
    .line 1529
    if-nez v3, :cond_4e

    .line 1530
    .line 1531
    iget-object v3, v5, LC3/K;->a:[B

    .line 1532
    .line 1533
    const/16 v6, 0x8

    .line 1534
    .line 1535
    invoke-interface {v1, v3, v6, v6}, LZ3/o;->readFully([BII)V

    .line 1536
    .line 1537
    .line 1538
    iget v3, v0, Lt4/g;->o:I

    .line 1539
    .line 1540
    add-int/2addr v3, v6

    .line 1541
    iput v3, v0, Lt4/g;->o:I

    .line 1542
    .line 1543
    invoke-virtual {v5}, LC3/K;->G()J

    .line 1544
    .line 1545
    .line 1546
    move-result-wide v10

    .line 1547
    iput-wide v10, v0, Lt4/g;->n:J

    .line 1548
    .line 1549
    goto :goto_2b

    .line 1550
    :cond_4e
    const-wide/16 v26, 0x0

    .line 1551
    .line 1552
    cmp-long v3, v10, v26

    .line 1553
    .line 1554
    if-nez v3, :cond_50

    .line 1555
    .line 1556
    invoke-interface {v1}, LZ3/o;->getLength()J

    .line 1557
    .line 1558
    .line 1559
    move-result-wide v10

    .line 1560
    cmp-long v3, v10, v16

    .line 1561
    .line 1562
    if-nez v3, :cond_4f

    .line 1563
    .line 1564
    invoke-virtual/range {v20 .. v20}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 1565
    .line 1566
    .line 1567
    move-result-object v3

    .line 1568
    check-cast v3, LD3/d$a;

    .line 1569
    .line 1570
    if-eqz v3, :cond_4f

    .line 1571
    .line 1572
    iget-wide v10, v3, LD3/d$a;->b:J

    .line 1573
    .line 1574
    :cond_4f
    cmp-long v3, v10, v16

    .line 1575
    .line 1576
    if-eqz v3, :cond_50

    .line 1577
    .line 1578
    invoke-interface {v1}, LZ3/o;->getPosition()J

    .line 1579
    .line 1580
    .line 1581
    move-result-wide v12

    .line 1582
    sub-long/2addr v10, v12

    .line 1583
    iget v3, v0, Lt4/g;->o:I

    .line 1584
    .line 1585
    int-to-long v12, v3

    .line 1586
    add-long/2addr v10, v12

    .line 1587
    iput-wide v10, v0, Lt4/g;->n:J

    .line 1588
    .line 1589
    :cond_50
    :goto_2b
    iget-wide v10, v0, Lt4/g;->n:J

    .line 1590
    .line 1591
    iget v3, v0, Lt4/g;->o:I

    .line 1592
    .line 1593
    int-to-long v12, v3

    .line 1594
    cmp-long v6, v10, v12

    .line 1595
    .line 1596
    if-gez v6, :cond_52

    .line 1597
    .line 1598
    iget v6, v0, Lt4/g;->m:I

    .line 1599
    .line 1600
    const v10, 0x66726565

    .line 1601
    .line 1602
    .line 1603
    if-ne v6, v10, :cond_51

    .line 1604
    .line 1605
    const/16 v6, 0x8

    .line 1606
    .line 1607
    if-ne v3, v6, :cond_51

    .line 1608
    .line 1609
    iput-wide v12, v0, Lt4/g;->n:J

    .line 1610
    .line 1611
    goto :goto_2c

    .line 1612
    :cond_51
    const-string v0, "Atom size less than header length (unsupported)."

    .line 1613
    .line 1614
    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    .line 1615
    .line 1616
    .line 1617
    move-result-object v0

    .line 1618
    throw v0

    .line 1619
    :cond_52
    :goto_2c
    iget v6, v0, Lt4/g;->m:I

    .line 1620
    .line 1621
    const v10, 0x6d6f6f76

    .line 1622
    .line 1623
    .line 1624
    const v11, 0x6d657461

    .line 1625
    .line 1626
    .line 1627
    if-eq v6, v10, :cond_53

    .line 1628
    .line 1629
    const v10, 0x7472616b

    .line 1630
    .line 1631
    .line 1632
    if-eq v6, v10, :cond_53

    .line 1633
    .line 1634
    const v10, 0x6d646961

    .line 1635
    .line 1636
    .line 1637
    if-eq v6, v10, :cond_53

    .line 1638
    .line 1639
    const v10, 0x6d696e66

    .line 1640
    .line 1641
    .line 1642
    if-eq v6, v10, :cond_53

    .line 1643
    .line 1644
    const v10, 0x7374626c

    .line 1645
    .line 1646
    .line 1647
    if-eq v6, v10, :cond_53

    .line 1648
    .line 1649
    const v10, 0x65647473

    .line 1650
    .line 1651
    .line 1652
    if-eq v6, v10, :cond_53

    .line 1653
    .line 1654
    if-eq v6, v11, :cond_53

    .line 1655
    .line 1656
    const v10, 0x61787465

    .line 1657
    .line 1658
    .line 1659
    if-ne v6, v10, :cond_54

    .line 1660
    .line 1661
    :cond_53
    const/4 v10, 0x1

    .line 1662
    goto/16 :goto_32

    .line 1663
    .line 1664
    :cond_54
    const v10, 0x6d646864

    .line 1665
    .line 1666
    .line 1667
    if-eq v6, v10, :cond_55

    .line 1668
    .line 1669
    const v10, 0x6d766864

    .line 1670
    .line 1671
    .line 1672
    if-eq v6, v10, :cond_55

    .line 1673
    .line 1674
    const v10, 0x68646c72    # 4.3148E24f

    .line 1675
    .line 1676
    .line 1677
    if-eq v6, v10, :cond_55

    .line 1678
    .line 1679
    const v10, 0x73747364

    .line 1680
    .line 1681
    .line 1682
    if-eq v6, v10, :cond_55

    .line 1683
    .line 1684
    const v10, 0x73747473

    .line 1685
    .line 1686
    .line 1687
    if-eq v6, v10, :cond_55

    .line 1688
    .line 1689
    const v10, 0x73747373

    .line 1690
    .line 1691
    .line 1692
    if-eq v6, v10, :cond_55

    .line 1693
    .line 1694
    const v10, 0x63747473

    .line 1695
    .line 1696
    .line 1697
    if-eq v6, v10, :cond_55

    .line 1698
    .line 1699
    const v10, 0x656c7374

    .line 1700
    .line 1701
    .line 1702
    if-eq v6, v10, :cond_55

    .line 1703
    .line 1704
    const v10, 0x73747363

    .line 1705
    .line 1706
    .line 1707
    if-eq v6, v10, :cond_55

    .line 1708
    .line 1709
    const v10, 0x7374737a

    .line 1710
    .line 1711
    .line 1712
    if-eq v6, v10, :cond_55

    .line 1713
    .line 1714
    const v10, 0x73747a32

    .line 1715
    .line 1716
    .line 1717
    if-eq v6, v10, :cond_55

    .line 1718
    .line 1719
    const v10, 0x7374636f

    .line 1720
    .line 1721
    .line 1722
    if-eq v6, v10, :cond_55

    .line 1723
    .line 1724
    const v10, 0x636f3634

    .line 1725
    .line 1726
    .line 1727
    if-eq v6, v10, :cond_55

    .line 1728
    .line 1729
    const v10, 0x746b6864

    .line 1730
    .line 1731
    .line 1732
    if-eq v6, v10, :cond_55

    .line 1733
    .line 1734
    const v10, 0x66747970

    .line 1735
    .line 1736
    .line 1737
    if-eq v6, v10, :cond_55

    .line 1738
    .line 1739
    const v10, 0x75647461

    .line 1740
    .line 1741
    .line 1742
    if-eq v6, v10, :cond_55

    .line 1743
    .line 1744
    const v10, 0x6b657973

    .line 1745
    .line 1746
    .line 1747
    if-eq v6, v10, :cond_55

    .line 1748
    .line 1749
    const v10, 0x696c7374

    .line 1750
    .line 1751
    .line 1752
    if-ne v6, v10, :cond_56

    .line 1753
    .line 1754
    :cond_55
    const/16 v6, 0x8

    .line 1755
    .line 1756
    goto :goto_2f

    .line 1757
    :cond_56
    invoke-interface {v1}, LZ3/o;->getPosition()J

    .line 1758
    .line 1759
    .line 1760
    move-result-wide v5

    .line 1761
    iget v3, v0, Lt4/g;->o:I

    .line 1762
    .line 1763
    int-to-long v10, v3

    .line 1764
    sub-long v36, v5, v10

    .line 1765
    .line 1766
    iget v3, v0, Lt4/g;->m:I

    .line 1767
    .line 1768
    const v5, 0x6d707664

    .line 1769
    .line 1770
    .line 1771
    if-ne v3, v5, :cond_57

    .line 1772
    .line 1773
    new-instance v33, Li4/b;

    .line 1774
    .line 1775
    add-long v40, v36, v10

    .line 1776
    .line 1777
    iget-wide v5, v0, Lt4/g;->n:J

    .line 1778
    .line 1779
    sub-long v42, v5, v10

    .line 1780
    .line 1781
    const-wide/16 v34, 0x0

    .line 1782
    .line 1783
    const-wide v38, -0x7fffffffffffffffL    # -4.9E-324

    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    invoke-direct/range {v33 .. v43}, Lo4/a;-><init>(JJJJJ)V

    .line 1789
    .line 1790
    .line 1791
    move-object/from16 v3, v33

    .line 1792
    .line 1793
    iput-object v3, v0, Lt4/g;->F:Li4/b;

    .line 1794
    .line 1795
    :cond_57
    const/4 v3, 0x0

    .line 1796
    iput-object v3, v0, Lt4/g;->p:LC3/K;

    .line 1797
    .line 1798
    const/4 v14, 0x1

    .line 1799
    iput v14, v0, Lt4/g;->l:I

    .line 1800
    .line 1801
    move v10, v14

    .line 1802
    :goto_2d
    const/16 v6, 0x8

    .line 1803
    .line 1804
    :goto_2e
    const/4 v14, 0x0

    .line 1805
    goto/16 :goto_34

    .line 1806
    .line 1807
    :goto_2f
    if-ne v3, v6, :cond_58

    .line 1808
    .line 1809
    const/4 v3, 0x1

    .line 1810
    goto :goto_30

    .line 1811
    :cond_58
    const/4 v3, 0x0

    .line 1812
    :goto_30
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 1813
    .line 1814
    .line 1815
    iget-wide v10, v0, Lt4/g;->n:J

    .line 1816
    .line 1817
    const-wide/32 v12, 0x7fffffff

    .line 1818
    .line 1819
    .line 1820
    cmp-long v3, v10, v12

    .line 1821
    .line 1822
    if-gtz v3, :cond_59

    .line 1823
    .line 1824
    const/4 v3, 0x1

    .line 1825
    goto :goto_31

    .line 1826
    :cond_59
    const/4 v3, 0x0

    .line 1827
    :goto_31
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 1828
    .line 1829
    .line 1830
    new-instance v3, LC3/K;

    .line 1831
    .line 1832
    iget-wide v10, v0, Lt4/g;->n:J

    .line 1833
    .line 1834
    long-to-int v6, v10

    .line 1835
    invoke-direct {v3, v6}, LC3/K;-><init>(I)V

    .line 1836
    .line 1837
    .line 1838
    iget-object v5, v5, LC3/K;->a:[B

    .line 1839
    .line 1840
    iget-object v6, v3, LC3/K;->a:[B

    .line 1841
    .line 1842
    const/16 v10, 0x8

    .line 1843
    .line 1844
    const/4 v14, 0x0

    .line 1845
    invoke-static {v5, v14, v6, v14, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 1846
    .line 1847
    .line 1848
    iput-object v3, v0, Lt4/g;->p:LC3/K;

    .line 1849
    .line 1850
    const/4 v10, 0x1

    .line 1851
    iput v10, v0, Lt4/g;->l:I

    .line 1852
    .line 1853
    goto :goto_2d

    .line 1854
    :goto_32
    invoke-interface {v1}, LZ3/o;->getPosition()J

    .line 1855
    .line 1856
    .line 1857
    move-result-wide v5

    .line 1858
    iget-wide v12, v0, Lt4/g;->n:J

    .line 1859
    .line 1860
    add-long/2addr v5, v12

    .line 1861
    iget v3, v0, Lt4/g;->o:I

    .line 1862
    .line 1863
    move-wide/from16 v16, v5

    .line 1864
    .line 1865
    int-to-long v4, v3

    .line 1866
    sub-long v7, v16, v4

    .line 1867
    .line 1868
    cmp-long v3, v12, v4

    .line 1869
    .line 1870
    if-eqz v3, :cond_5a

    .line 1871
    .line 1872
    iget v3, v0, Lt4/g;->m:I

    .line 1873
    .line 1874
    if-ne v3, v11, :cond_5a

    .line 1875
    .line 1876
    const/16 v6, 0x8

    .line 1877
    .line 1878
    invoke-virtual {v14, v6}, LC3/K;->K(I)V

    .line 1879
    .line 1880
    .line 1881
    iget-object v3, v14, LC3/K;->a:[B

    .line 1882
    .line 1883
    const/4 v4, 0x0

    .line 1884
    invoke-interface {v1, v3, v4, v6}, LZ3/o;->peekFully([BII)V

    .line 1885
    .line 1886
    .line 1887
    invoke-static {v14}, Lt4/b;->a(LC3/K;)V

    .line 1888
    .line 1889
    .line 1890
    iget v3, v14, LC3/K;->b:I

    .line 1891
    .line 1892
    invoke-interface {v1, v3}, LZ3/o;->skipFully(I)V

    .line 1893
    .line 1894
    .line 1895
    invoke-interface {v1}, LZ3/o;->resetPeekPosition()V

    .line 1896
    .line 1897
    .line 1898
    goto :goto_33

    .line 1899
    :cond_5a
    const/16 v6, 0x8

    .line 1900
    .line 1901
    :goto_33
    new-instance v3, LD3/d$a;

    .line 1902
    .line 1903
    iget v4, v0, Lt4/g;->m:I

    .line 1904
    .line 1905
    invoke-direct {v3, v4, v7, v8}, LD3/d$a;-><init>(IJ)V

    .line 1906
    .line 1907
    .line 1908
    move-object/from16 v4, v20

    .line 1909
    .line 1910
    invoke-virtual {v4, v3}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 1911
    .line 1912
    .line 1913
    iget-wide v3, v0, Lt4/g;->n:J

    .line 1914
    .line 1915
    iget v5, v0, Lt4/g;->o:I

    .line 1916
    .line 1917
    int-to-long v11, v5

    .line 1918
    cmp-long v3, v3, v11

    .line 1919
    .line 1920
    if-nez v3, :cond_5b

    .line 1921
    .line 1922
    invoke-virtual {v0, v7, v8}, Lt4/g;->f(J)V

    .line 1923
    .line 1924
    .line 1925
    goto :goto_2e

    .line 1926
    :cond_5b
    const/4 v14, 0x0

    .line 1927
    iput v14, v0, Lt4/g;->l:I

    .line 1928
    .line 1929
    iput v14, v0, Lt4/g;->o:I

    .line 1930
    .line 1931
    :goto_34
    move/from16 v29, v10

    .line 1932
    .line 1933
    :goto_35
    if-nez v29, :cond_5c

    .line 1934
    .line 1935
    goto/16 :goto_0

    .line 1936
    .line 1937
    :goto_36
    return v19

    .line 1938
    :cond_5c
    const/16 v19, -0x1

    .line 1939
    .line 1940
    move v9, v10

    .line 1941
    move v6, v14

    .line 1942
    const/4 v4, 0x3

    .line 1943
    const/4 v7, 0x2

    .line 1944
    const/4 v8, 0x4

    .line 1945
    goto/16 :goto_1

    .line 1946
    .line 1947
    :sswitch_data_0
    .sparse-switch
        -0x6604662e -> :sswitch_4
        -0x4f6659e5 -> :sswitch_3
        -0x4a96a712 -> :sswitch_2
        -0x3182f331 -> :sswitch_1
        0x68f2d704 -> :sswitch_0
    .end sparse-switch

    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final e()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lt4/g;->k:LUf/l0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f(J)V
    .locals 43
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    :goto_0
    iget-object v3, v0, Lt4/g;->h:Ljava/util/ArrayDeque;

    .line 6
    .line 7
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v4

    .line 11
    const/4 v5, 0x2

    .line 12
    if-nez v4, :cond_3a

    .line 13
    .line 14
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    check-cast v4, LD3/d$a;

    .line 19
    .line 20
    iget-wide v6, v4, LD3/d$a;->b:J

    .line 21
    .line 22
    cmp-long v4, v6, p1

    .line 23
    .line 24
    if-nez v4, :cond_3a

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    move-object v6, v4

    .line 31
    check-cast v6, LD3/d$a;

    .line 32
    .line 33
    iget v4, v6, LD3/d;->a:I

    .line 34
    .line 35
    const v7, 0x6d6f6f76

    .line 36
    .line 37
    .line 38
    if-ne v4, v7, :cond_38

    .line 39
    .line 40
    const v4, 0x6d657461

    .line 41
    .line 42
    .line 43
    invoke-virtual {v6, v4}, LD3/d$a;->b(I)LD3/d$a;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    new-instance v7, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 50
    .line 51
    .line 52
    iget-boolean v8, v0, Lt4/g;->c:Z

    .line 53
    .line 54
    const-wide/16 v16, 0x0

    .line 55
    .line 56
    iget v9, v0, Lt4/g;->b:I

    .line 57
    .line 58
    if-eqz v4, :cond_15

    .line 59
    .line 60
    invoke-static {v4}, Lt4/b;->f(LD3/d$a;)Lz3/z;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    iget-boolean v10, v0, Lt4/g;->y:Z

    .line 65
    .line 66
    const-class v11, LD3/b;

    .line 67
    .line 68
    if-eqz v10, :cond_c

    .line 69
    .line 70
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    iget-object v7, v4, Lz3/z;->a:[Lz3/z$a;

    .line 74
    .line 75
    array-length v10, v7

    .line 76
    move v12, v1

    .line 77
    :goto_1
    if-ge v12, v10, :cond_2

    .line 78
    .line 79
    aget-object v13, v7, v12

    .line 80
    .line 81
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    move-result-object v14

    .line 85
    invoke-virtual {v11, v14}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 86
    .line 87
    .line 88
    move-result v14

    .line 89
    if-eqz v14, :cond_0

    .line 90
    .line 91
    invoke-virtual {v11, v13}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v13

    .line 95
    check-cast v13, Lz3/z$a;

    .line 96
    .line 97
    move-object v14, v13

    .line 98
    check-cast v14, LD3/b;

    .line 99
    .line 100
    iget-object v14, v14, LD3/b;->a:Ljava/lang/String;

    .line 101
    .line 102
    const-string v15, "auxiliary.tracks.interleaved"

    .line 103
    .line 104
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v14

    .line 108
    if-eqz v14, :cond_0

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_0
    const/4 v13, 0x0

    .line 112
    :goto_2
    if-eqz v13, :cond_1

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_1
    add-int/2addr v12, v2

    .line 116
    goto :goto_1

    .line 117
    :cond_2
    const/4 v13, 0x0

    .line 118
    :goto_3
    check-cast v13, LD3/b;

    .line 119
    .line 120
    if-eqz v13, :cond_3

    .line 121
    .line 122
    iget-object v10, v13, LD3/b;->b:[B

    .line 123
    .line 124
    aget-byte v10, v10, v1

    .line 125
    .line 126
    if-nez v10, :cond_3

    .line 127
    .line 128
    iget-wide v12, v0, Lt4/g;->x:J

    .line 129
    .line 130
    const-wide/16 v14, 0x10

    .line 131
    .line 132
    add-long/2addr v12, v14

    .line 133
    iput-wide v12, v0, Lt4/g;->A:J

    .line 134
    .line 135
    :cond_3
    array-length v10, v7

    .line 136
    move v12, v1

    .line 137
    :goto_4
    if-ge v12, v10, :cond_6

    .line 138
    .line 139
    aget-object v13, v7, v12

    .line 140
    .line 141
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    move-result-object v14

    .line 145
    invoke-virtual {v11, v14}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 146
    .line 147
    .line 148
    move-result v14

    .line 149
    if-eqz v14, :cond_4

    .line 150
    .line 151
    invoke-virtual {v11, v13}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v13

    .line 155
    check-cast v13, Lz3/z$a;

    .line 156
    .line 157
    move-object v14, v13

    .line 158
    check-cast v14, LD3/b;

    .line 159
    .line 160
    iget-object v14, v14, LD3/b;->a:Ljava/lang/String;

    .line 161
    .line 162
    const-string v15, "auxiliary.tracks.map"

    .line 163
    .line 164
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v14

    .line 168
    if-eqz v14, :cond_4

    .line 169
    .line 170
    goto :goto_5

    .line 171
    :cond_4
    const/4 v13, 0x0

    .line 172
    :goto_5
    if-eqz v13, :cond_5

    .line 173
    .line 174
    goto :goto_6

    .line 175
    :cond_5
    add-int/2addr v12, v2

    .line 176
    goto :goto_4

    .line 177
    :cond_6
    const/4 v13, 0x0

    .line 178
    :goto_6
    check-cast v13, LD3/b;

    .line 179
    .line 180
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v13}, LD3/b;->b()Ljava/util/ArrayList;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    new-instance v10, Ljava/util/ArrayList;

    .line 188
    .line 189
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 190
    .line 191
    .line 192
    move-result v11

    .line 193
    invoke-direct {v10, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 194
    .line 195
    .line 196
    move v11, v1

    .line 197
    :goto_7
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 198
    .line 199
    .line 200
    move-result v12

    .line 201
    if-ge v11, v12, :cond_b

    .line 202
    .line 203
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v12

    .line 207
    check-cast v12, Ljava/lang/Integer;

    .line 208
    .line 209
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 210
    .line 211
    .line 212
    move-result v12

    .line 213
    if-eqz v12, :cond_9

    .line 214
    .line 215
    if-eq v12, v2, :cond_8

    .line 216
    .line 217
    const/4 v13, 0x3

    .line 218
    if-eq v12, v5, :cond_a

    .line 219
    .line 220
    if-eq v12, v13, :cond_7

    .line 221
    .line 222
    move v13, v1

    .line 223
    goto :goto_8

    .line 224
    :cond_7
    const/4 v13, 0x4

    .line 225
    goto :goto_8

    .line 226
    :cond_8
    move v13, v5

    .line 227
    goto :goto_8

    .line 228
    :cond_9
    move v13, v2

    .line 229
    :cond_a
    :goto_8
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 230
    .line 231
    .line 232
    move-result-object v12

    .line 233
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    add-int/2addr v11, v2

    .line 237
    goto :goto_7

    .line 238
    :cond_b
    move/from16 v18, v1

    .line 239
    .line 240
    move-object v1, v10

    .line 241
    goto/16 :goto_d

    .line 242
    .line 243
    :cond_c
    if-eqz v4, :cond_d

    .line 244
    .line 245
    and-int/lit8 v10, v9, 0x40

    .line 246
    .line 247
    if-nez v10, :cond_e

    .line 248
    .line 249
    :cond_d
    move/from16 v18, v1

    .line 250
    .line 251
    goto :goto_c

    .line 252
    :cond_e
    iget-object v10, v4, Lz3/z;->a:[Lz3/z$a;

    .line 253
    .line 254
    array-length v12, v10

    .line 255
    move v13, v1

    .line 256
    :goto_9
    if-ge v13, v12, :cond_12

    .line 257
    .line 258
    aget-object v14, v10, v13

    .line 259
    .line 260
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 261
    .line 262
    .line 263
    move-result-object v15

    .line 264
    invoke-virtual {v11, v15}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 265
    .line 266
    .line 267
    move-result v15

    .line 268
    if-eqz v15, :cond_f

    .line 269
    .line 270
    invoke-virtual {v11, v14}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v14

    .line 274
    check-cast v14, Lz3/z$a;

    .line 275
    .line 276
    move-object v15, v14

    .line 277
    check-cast v15, LD3/b;

    .line 278
    .line 279
    iget-object v15, v15, LD3/b;->a:Ljava/lang/String;

    .line 280
    .line 281
    move/from16 v18, v1

    .line 282
    .line 283
    const-string v1, "auxiliary.tracks.offset"

    .line 284
    .line 285
    invoke-virtual {v15, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    move-result v1

    .line 289
    if-eqz v1, :cond_10

    .line 290
    .line 291
    goto :goto_a

    .line 292
    :cond_f
    move/from16 v18, v1

    .line 293
    .line 294
    :cond_10
    const/4 v14, 0x0

    .line 295
    :goto_a
    if-eqz v14, :cond_11

    .line 296
    .line 297
    goto :goto_b

    .line 298
    :cond_11
    add-int/2addr v13, v2

    .line 299
    move/from16 v1, v18

    .line 300
    .line 301
    goto :goto_9

    .line 302
    :cond_12
    move/from16 v18, v1

    .line 303
    .line 304
    const/4 v14, 0x0

    .line 305
    :goto_b
    check-cast v14, LD3/b;

    .line 306
    .line 307
    if-nez v14, :cond_13

    .line 308
    .line 309
    goto :goto_c

    .line 310
    :cond_13
    new-instance v1, LC3/K;

    .line 311
    .line 312
    iget-object v10, v14, LD3/b;->b:[B

    .line 313
    .line 314
    invoke-direct {v1, v10}, LC3/K;-><init>([B)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v1}, LC3/K;->G()J

    .line 318
    .line 319
    .line 320
    move-result-wide v10

    .line 321
    cmp-long v1, v10, v16

    .line 322
    .line 323
    if-gtz v1, :cond_14

    .line 324
    .line 325
    goto :goto_c

    .line 326
    :cond_14
    iput-wide v10, v0, Lt4/g;->x:J

    .line 327
    .line 328
    iput-boolean v2, v0, Lt4/g;->w:Z

    .line 329
    .line 330
    move-object/from16 v26, v3

    .line 331
    .line 332
    move/from16 v21, v8

    .line 333
    .line 334
    goto/16 :goto_2a

    .line 335
    .line 336
    :goto_c
    move-object v1, v7

    .line 337
    goto :goto_d

    .line 338
    :cond_15
    move/from16 v18, v1

    .line 339
    .line 340
    move-object v1, v7

    .line 341
    const/4 v4, 0x0

    .line 342
    :goto_d
    new-instance v15, Ljava/util/ArrayList;

    .line 343
    .line 344
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 345
    .line 346
    .line 347
    iget v7, v0, Lt4/g;->E:I

    .line 348
    .line 349
    if-ne v7, v2, :cond_16

    .line 350
    .line 351
    move v12, v2

    .line 352
    goto :goto_e

    .line 353
    :cond_16
    move/from16 v12, v18

    .line 354
    .line 355
    :goto_e
    new-instance v7, LZ3/z;

    .line 356
    .line 357
    invoke-direct {v7}, LZ3/z;-><init>()V

    .line 358
    .line 359
    .line 360
    const v10, 0x75647461

    .line 361
    .line 362
    .line 363
    invoke-virtual {v6, v10}, LD3/d$a;->c(I)LD3/d$b;

    .line 364
    .line 365
    .line 366
    move-result-object v10

    .line 367
    if-eqz v10, :cond_17

    .line 368
    .line 369
    invoke-static {v10}, Lt4/b;->j(LD3/d$b;)Lz3/z;

    .line 370
    .line 371
    .line 372
    move-result-object v10

    .line 373
    invoke-virtual {v7, v10}, LZ3/z;->b(Lz3/z;)V

    .line 374
    .line 375
    .line 376
    goto :goto_f

    .line 377
    :cond_17
    const/4 v10, 0x0

    .line 378
    :goto_f
    new-instance v11, Lz3/z;

    .line 379
    .line 380
    const v13, 0x6d766864

    .line 381
    .line 382
    .line 383
    invoke-virtual {v6, v13}, LD3/d$a;->c(I)LD3/d$b;

    .line 384
    .line 385
    .line 386
    move-result-object v13

    .line 387
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 388
    .line 389
    .line 390
    iget-object v13, v13, LD3/d$b;->b:LC3/K;

    .line 391
    .line 392
    invoke-static {v13}, Lt4/b;->g(LC3/K;)LD3/f;

    .line 393
    .line 394
    .line 395
    move-result-object v13

    .line 396
    new-array v14, v2, [Lz3/z$a;

    .line 397
    .line 398
    aput-object v13, v14, v18

    .line 399
    .line 400
    invoke-direct {v11, v14}, Lz3/z;-><init>([Lz3/z$a;)V

    .line 401
    .line 402
    .line 403
    and-int/lit8 v13, v9, 0x1

    .line 404
    .line 405
    if-eqz v13, :cond_18

    .line 406
    .line 407
    move-object v13, v11

    .line 408
    move v11, v2

    .line 409
    goto :goto_10

    .line 410
    :cond_18
    move-object v13, v11

    .line 411
    move/from16 v11, v18

    .line 412
    .line 413
    :goto_10
    new-instance v14, LF9/d;

    .line 414
    .line 415
    move/from16 v19, v2

    .line 416
    .line 417
    const/4 v2, 0x7

    .line 418
    invoke-direct {v14, v2}, LF9/d;-><init>(I)V

    .line 419
    .line 420
    .line 421
    move-object v2, v10

    .line 422
    const/4 v10, 0x0

    .line 423
    move-object/from16 v20, v13

    .line 424
    .line 425
    move-object v13, v14

    .line 426
    iget-boolean v14, v0, Lt4/g;->c:Z

    .line 427
    .line 428
    move/from16 v21, v8

    .line 429
    .line 430
    move/from16 v22, v9

    .line 431
    .line 432
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    move-object/from16 v23, v20

    .line 438
    .line 439
    invoke-static/range {v6 .. v14}, Lt4/b;->i(LD3/d$a;LZ3/z;JLz3/p;ZZLTf/e;Z)Ljava/util/ArrayList;

    .line 440
    .line 441
    .line 442
    move-result-object v6

    .line 443
    iget-boolean v8, v0, Lt4/g;->y:Z

    .line 444
    .line 445
    if-eqz v8, :cond_1a

    .line 446
    .line 447
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 448
    .line 449
    .line 450
    move-result v8

    .line 451
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 452
    .line 453
    .line 454
    move-result v9

    .line 455
    if-ne v8, v9, :cond_19

    .line 456
    .line 457
    move/from16 v8, v19

    .line 458
    .line 459
    goto :goto_11

    .line 460
    :cond_19
    move/from16 v8, v18

    .line 461
    .line 462
    :goto_11
    sget-object v9, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 463
    .line 464
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 465
    .line 466
    .line 467
    move-result v9

    .line 468
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 469
    .line 470
    .line 471
    move-result v10

    .line 472
    const-string v11, "The number of auxiliary track types from metadata ("

    .line 473
    .line 474
    const-string v12, ") is not same as the number of auxiliary tracks ("

    .line 475
    .line 476
    const-string v13, ")"

    .line 477
    .line 478
    invoke-static {v11, v9, v12, v10, v13}, LB3/b;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v9

    .line 482
    invoke-static {v9, v8}, LF3/m;->x(Ljava/lang/String;Z)V

    .line 483
    .line 484
    .line 485
    :cond_1a
    invoke-static {v6}, LNj/u0;->j(Ljava/util/ArrayList;)Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v8

    .line 489
    move/from16 v12, v18

    .line 490
    .line 491
    move v13, v12

    .line 492
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    const/4 v14, -0x1

    .line 498
    const-wide v24, -0x7fffffffffffffffL    # -4.9E-324

    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    :goto_12
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 504
    .line 505
    .line 506
    move-result v9

    .line 507
    if-ge v12, v9, :cond_31

    .line 508
    .line 509
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 510
    .line 511
    .line 512
    move-result-object v9

    .line 513
    check-cast v9, Lt4/o;

    .line 514
    .line 515
    iget v5, v9, Lt4/o;->b:I

    .line 516
    .line 517
    if-nez v5, :cond_1b

    .line 518
    .line 519
    move-object/from16 v33, v1

    .line 520
    .line 521
    move-object/from16 v26, v3

    .line 522
    .line 523
    move-object v5, v4

    .line 524
    move-object/from16 v28, v6

    .line 525
    .line 526
    move-object/from16 v29, v8

    .line 527
    .line 528
    move/from16 v37, v12

    .line 529
    .line 530
    move-object/from16 v4, v23

    .line 531
    .line 532
    const/4 v1, -0x1

    .line 533
    goto/16 :goto_25

    .line 534
    .line 535
    :cond_1b
    new-instance v5, Lt4/g$b;

    .line 536
    .line 537
    move-object/from16 v26, v3

    .line 538
    .line 539
    iget-object v3, v0, Lt4/g;->B:LZ3/p;

    .line 540
    .line 541
    add-int/lit8 v27, v13, 0x1

    .line 542
    .line 543
    move-object/from16 v28, v6

    .line 544
    .line 545
    iget-object v6, v9, Lt4/o;->a:Lt4/l;

    .line 546
    .line 547
    move-object/from16 v29, v8

    .line 548
    .line 549
    iget v8, v6, Lt4/l;->b:I

    .line 550
    .line 551
    invoke-interface {v3, v13, v8}, LZ3/p;->track(II)LZ3/M;

    .line 552
    .line 553
    .line 554
    move-result-object v3

    .line 555
    invoke-direct {v5, v6, v9, v3}, Lt4/g$b;-><init>(Lt4/l;Lt4/o;LZ3/M;)V

    .line 556
    .line 557
    .line 558
    move-object v8, v4

    .line 559
    move-object v13, v5

    .line 560
    iget-wide v4, v6, Lt4/l;->e:J

    .line 561
    .line 562
    cmp-long v30, v4, v24

    .line 563
    .line 564
    if-eqz v30, :cond_1c

    .line 565
    .line 566
    goto :goto_13

    .line 567
    :cond_1c
    iget-wide v4, v9, Lt4/o;->i:J

    .line 568
    .line 569
    :goto_13
    invoke-interface {v3, v4, v5}, LZ3/M;->g(J)V

    .line 570
    .line 571
    .line 572
    invoke-static {v10, v11, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 573
    .line 574
    .line 575
    move-result-wide v10

    .line 576
    iget-object v3, v6, Lt4/l;->g:Lz3/r;

    .line 577
    .line 578
    move-object/from16 v30, v8

    .line 579
    .line 580
    iget-object v8, v3, Lz3/r;->o:Ljava/lang/String;

    .line 581
    .line 582
    move-wide/from16 v31, v10

    .line 583
    .line 584
    const-string v10, "audio/true-hd"

    .line 585
    .line 586
    invoke-virtual {v10, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 587
    .line 588
    .line 589
    move-result v8

    .line 590
    iget v10, v9, Lt4/o;->e:I

    .line 591
    .line 592
    if-eqz v8, :cond_1d

    .line 593
    .line 594
    mul-int/lit8 v10, v10, 0x10

    .line 595
    .line 596
    goto :goto_14

    .line 597
    :cond_1d
    add-int/lit8 v10, v10, 0x1e

    .line 598
    .line 599
    :goto_14
    invoke-virtual {v3}, Lz3/r;->a()Lz3/r$a;

    .line 600
    .line 601
    .line 602
    move-result-object v8

    .line 603
    iput v10, v8, Lz3/r$a;->o:I

    .line 604
    .line 605
    iget v6, v6, Lt4/l;->b:I

    .line 606
    .line 607
    const/4 v10, 0x2

    .line 608
    if-ne v6, v10, :cond_21

    .line 609
    .line 610
    and-int/lit8 v10, v22, 0x8

    .line 611
    .line 612
    iget v11, v3, Lz3/r;->f:I

    .line 613
    .line 614
    if-eqz v10, :cond_1f

    .line 615
    .line 616
    const/4 v10, -0x1

    .line 617
    if-ne v14, v10, :cond_1e

    .line 618
    .line 619
    move/from16 v10, v19

    .line 620
    .line 621
    goto :goto_15

    .line 622
    :cond_1e
    const/4 v10, 0x2

    .line 623
    :goto_15
    or-int/2addr v11, v10

    .line 624
    :cond_1f
    iget-boolean v10, v0, Lt4/g;->y:Z

    .line 625
    .line 626
    if-eqz v10, :cond_20

    .line 627
    .line 628
    const v10, 0x8000

    .line 629
    .line 630
    .line 631
    or-int/2addr v11, v10

    .line 632
    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 633
    .line 634
    .line 635
    move-result-object v10

    .line 636
    check-cast v10, Ljava/lang/Integer;

    .line 637
    .line 638
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 639
    .line 640
    .line 641
    move-result v10

    .line 642
    iput v10, v8, Lz3/r$a;->g:I

    .line 643
    .line 644
    :cond_20
    iput v11, v8, Lz3/r$a;->f:I

    .line 645
    .line 646
    :cond_21
    iget-object v10, v3, Lz3/r;->o:Ljava/lang/String;

    .line 647
    .line 648
    invoke-static {v10}, Lz3/A;->m(Ljava/lang/String;)Z

    .line 649
    .line 650
    .line 651
    move-result v11

    .line 652
    if-eqz v11, :cond_2b

    .line 653
    .line 654
    iget-object v11, v9, Lt4/o;->f:[J

    .line 655
    .line 656
    move-object/from16 v33, v1

    .line 657
    .line 658
    array-length v1, v11

    .line 659
    if-lez v1, :cond_2a

    .line 660
    .line 661
    iget-object v1, v9, Lt4/o;->h:[I

    .line 662
    .line 663
    move-object/from16 v34, v11

    .line 664
    .line 665
    iget-boolean v11, v9, Lt4/o;->j:Z

    .line 666
    .line 667
    if-eqz v11, :cond_22

    .line 668
    .line 669
    move/from16 v35, v11

    .line 670
    .line 671
    iget v11, v9, Lt4/o;->b:I

    .line 672
    .line 673
    :goto_16
    move-object/from16 v36, v1

    .line 674
    .line 675
    goto :goto_17

    .line 676
    :cond_22
    move/from16 v35, v11

    .line 677
    .line 678
    array-length v11, v1

    .line 679
    goto :goto_16

    .line 680
    :goto_17
    const/16 v1, 0x14

    .line 681
    .line 682
    invoke-static {v11, v1}, Ljava/lang/Math;->min(II)I

    .line 683
    .line 684
    .line 685
    move-result v1

    .line 686
    cmp-long v11, v4, v24

    .line 687
    .line 688
    if-eqz v11, :cond_23

    .line 689
    .line 690
    move/from16 v11, v19

    .line 691
    .line 692
    goto :goto_18

    .line 693
    :cond_23
    move/from16 v11, v18

    .line 694
    .line 695
    :goto_18
    invoke-static {v11}, LF3/m;->y(Z)V

    .line 696
    .line 697
    .line 698
    move/from16 v37, v12

    .line 699
    .line 700
    const-wide/32 v11, 0x989680

    .line 701
    .line 702
    .line 703
    invoke-static {v4, v5, v11, v12}, Ljava/lang/Math;->min(JJ)J

    .line 704
    .line 705
    .line 706
    move-result-wide v4

    .line 707
    move-wide/from16 v38, v4

    .line 708
    .line 709
    move/from16 v11, v18

    .line 710
    .line 711
    move v12, v11

    .line 712
    const/4 v4, -0x1

    .line 713
    :goto_19
    if-ge v11, v1, :cond_25

    .line 714
    .line 715
    if-eqz v35, :cond_24

    .line 716
    .line 717
    move v5, v11

    .line 718
    goto :goto_1a

    .line 719
    :cond_24
    aget v5, v36, v11

    .line 720
    .line 721
    :goto_1a
    aget-wide v40, v34, v5

    .line 722
    .line 723
    cmp-long v42, v40, v38

    .line 724
    .line 725
    if-lez v42, :cond_26

    .line 726
    .line 727
    :cond_25
    const/4 v1, -0x1

    .line 728
    goto :goto_1c

    .line 729
    :cond_26
    cmp-long v40, v40, v16

    .line 730
    .line 731
    if-ltz v40, :cond_27

    .line 732
    .line 733
    move/from16 v40, v1

    .line 734
    .line 735
    iget-object v1, v9, Lt4/o;->d:[I

    .line 736
    .line 737
    aget v1, v1, v5

    .line 738
    .line 739
    if-le v1, v12, :cond_28

    .line 740
    .line 741
    move v12, v1

    .line 742
    move v4, v5

    .line 743
    goto :goto_1b

    .line 744
    :cond_27
    move/from16 v40, v1

    .line 745
    .line 746
    :cond_28
    :goto_1b
    add-int/lit8 v11, v11, 0x1

    .line 747
    .line 748
    move/from16 v1, v40

    .line 749
    .line 750
    goto :goto_19

    .line 751
    :goto_1c
    if-ne v4, v1, :cond_29

    .line 752
    .line 753
    :goto_1d
    move-wide/from16 v4, v24

    .line 754
    .line 755
    goto :goto_1f

    .line 756
    :cond_29
    aget-wide v4, v34, v4

    .line 757
    .line 758
    goto :goto_1f

    .line 759
    :cond_2a
    :goto_1e
    move/from16 v37, v12

    .line 760
    .line 761
    goto :goto_1d

    .line 762
    :cond_2b
    move-object/from16 v33, v1

    .line 763
    .line 764
    goto :goto_1e

    .line 765
    :goto_1f
    cmp-long v1, v4, v24

    .line 766
    .line 767
    if-eqz v1, :cond_2c

    .line 768
    .line 769
    new-instance v1, Lz3/z;

    .line 770
    .line 771
    new-instance v9, Li4/c;

    .line 772
    .line 773
    invoke-direct {v9, v4, v5}, Li4/c;-><init>(J)V

    .line 774
    .line 775
    .line 776
    move/from16 v4, v19

    .line 777
    .line 778
    new-array v5, v4, [Lz3/z$a;

    .line 779
    .line 780
    aput-object v9, v5, v18

    .line 781
    .line 782
    invoke-direct {v1, v5}, Lz3/z;-><init>([Lz3/z$a;)V

    .line 783
    .line 784
    .line 785
    goto :goto_20

    .line 786
    :cond_2c
    move/from16 v4, v19

    .line 787
    .line 788
    const/4 v1, 0x0

    .line 789
    :goto_20
    if-ne v6, v4, :cond_2d

    .line 790
    .line 791
    iget v4, v7, LZ3/z;->a:I

    .line 792
    .line 793
    const/4 v5, -0x1

    .line 794
    if-eq v4, v5, :cond_2d

    .line 795
    .line 796
    iget v9, v7, LZ3/z;->b:I

    .line 797
    .line 798
    if-eq v9, v5, :cond_2d

    .line 799
    .line 800
    iput v4, v8, Lz3/r$a;->I:I

    .line 801
    .line 802
    iput v9, v8, Lz3/r$a;->J:I

    .line 803
    .line 804
    :cond_2d
    iget-object v4, v0, Lt4/g;->j:Ljava/util/ArrayList;

    .line 805
    .line 806
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 807
    .line 808
    .line 809
    move-result v5

    .line 810
    if-eqz v5, :cond_2e

    .line 811
    .line 812
    const/4 v5, 0x0

    .line 813
    :goto_21
    move-object/from16 v4, v23

    .line 814
    .line 815
    goto :goto_22

    .line 816
    :cond_2e
    new-instance v5, Lz3/z;

    .line 817
    .line 818
    invoke-direct {v5, v4}, Lz3/z;-><init>(Ljava/util/List;)V

    .line 819
    .line 820
    .line 821
    goto :goto_21

    .line 822
    :goto_22
    filled-new-array {v5, v2, v4, v1}, [Lz3/z;

    .line 823
    .line 824
    .line 825
    move-result-object v1

    .line 826
    iget-object v3, v3, Lz3/r;->l:Lz3/z;

    .line 827
    .line 828
    move-object/from16 v5, v30

    .line 829
    .line 830
    invoke-static {v6, v5, v8, v3, v1}, Lt4/f;->f(ILz3/z;Lz3/r$a;Lz3/z;[Lz3/z;)V

    .line 831
    .line 832
    .line 833
    invoke-static/range {v29 .. v29}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 834
    .line 835
    .line 836
    move-result-object v1

    .line 837
    iput-object v1, v8, Lz3/r$a;->m:Ljava/lang/String;

    .line 838
    .line 839
    const-string v1, "audio/mpeg"

    .line 840
    .line 841
    invoke-static {v10, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 842
    .line 843
    .line 844
    move-result v1

    .line 845
    if-eqz v1, :cond_2f

    .line 846
    .line 847
    new-instance v1, Lz3/r;

    .line 848
    .line 849
    invoke-direct {v1, v8}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 850
    .line 851
    .line 852
    iput-object v1, v13, Lt4/g$b;->f:Lz3/r;

    .line 853
    .line 854
    :goto_23
    const/4 v10, 0x2

    .line 855
    goto :goto_24

    .line 856
    :cond_2f
    new-instance v1, Lz3/r;

    .line 857
    .line 858
    invoke-direct {v1, v8}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 859
    .line 860
    .line 861
    iget-object v3, v13, Lt4/g$b;->c:LZ3/M;

    .line 862
    .line 863
    invoke-interface {v3, v1}, LZ3/M;->f(Lz3/r;)V

    .line 864
    .line 865
    .line 866
    goto :goto_23

    .line 867
    :goto_24
    const/4 v1, -0x1

    .line 868
    if-ne v6, v10, :cond_30

    .line 869
    .line 870
    if-ne v14, v1, :cond_30

    .line 871
    .line 872
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 873
    .line 874
    .line 875
    move-result v14

    .line 876
    :cond_30
    invoke-virtual {v15, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 877
    .line 878
    .line 879
    move/from16 v13, v27

    .line 880
    .line 881
    move-wide/from16 v10, v31

    .line 882
    .line 883
    const/16 v19, 0x1

    .line 884
    .line 885
    :goto_25
    add-int/lit8 v12, v37, 0x1

    .line 886
    .line 887
    move-object/from16 v23, v4

    .line 888
    .line 889
    move-object v4, v5

    .line 890
    move-object/from16 v3, v26

    .line 891
    .line 892
    move-object/from16 v6, v28

    .line 893
    .line 894
    move-object/from16 v8, v29

    .line 895
    .line 896
    move-object/from16 v1, v33

    .line 897
    .line 898
    const/4 v5, 0x2

    .line 899
    const/16 v19, 0x1

    .line 900
    .line 901
    goto/16 :goto_12

    .line 902
    .line 903
    :cond_31
    move-object/from16 v26, v3

    .line 904
    .line 905
    move/from16 v3, v18

    .line 906
    .line 907
    const/4 v1, -0x1

    .line 908
    new-array v2, v3, [Lt4/g$b;

    .line 909
    .line 910
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 911
    .line 912
    .line 913
    move-result-object v2

    .line 914
    check-cast v2, [Lt4/g$b;

    .line 915
    .line 916
    iput-object v2, v0, Lt4/g;->C:[Lt4/g$b;

    .line 917
    .line 918
    if-nez v21, :cond_36

    .line 919
    .line 920
    array-length v3, v2

    .line 921
    new-array v15, v3, [[J

    .line 922
    .line 923
    array-length v3, v2

    .line 924
    new-array v3, v3, [I

    .line 925
    .line 926
    array-length v4, v2

    .line 927
    new-array v4, v4, [J

    .line 928
    .line 929
    array-length v5, v2

    .line 930
    new-array v5, v5, [Z

    .line 931
    .line 932
    const/4 v6, 0x0

    .line 933
    :goto_26
    array-length v7, v2

    .line 934
    if-ge v6, v7, :cond_32

    .line 935
    .line 936
    aget-object v7, v2, v6

    .line 937
    .line 938
    iget-object v7, v7, Lt4/g$b;->b:Lt4/o;

    .line 939
    .line 940
    iget v7, v7, Lt4/o;->b:I

    .line 941
    .line 942
    new-array v7, v7, [J

    .line 943
    .line 944
    aput-object v7, v15, v6

    .line 945
    .line 946
    aget-object v7, v2, v6

    .line 947
    .line 948
    iget-object v7, v7, Lt4/g$b;->b:Lt4/o;

    .line 949
    .line 950
    iget-object v7, v7, Lt4/o;->f:[J

    .line 951
    .line 952
    const/16 v18, 0x0

    .line 953
    .line 954
    aget-wide v7, v7, v18

    .line 955
    .line 956
    aput-wide v7, v4, v6

    .line 957
    .line 958
    const/16 v19, 0x1

    .line 959
    .line 960
    add-int/lit8 v6, v6, 0x1

    .line 961
    .line 962
    goto :goto_26

    .line 963
    :cond_32
    const/4 v6, 0x0

    .line 964
    :goto_27
    array-length v7, v2

    .line 965
    if-ge v6, v7, :cond_37

    .line 966
    .line 967
    const-wide v7, 0x7fffffffffffffffL

    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    move v12, v1

    .line 973
    move-wide v8, v7

    .line 974
    const/4 v7, 0x0

    .line 975
    :goto_28
    array-length v13, v2

    .line 976
    if-ge v7, v13, :cond_34

    .line 977
    .line 978
    aget-boolean v13, v5, v7

    .line 979
    .line 980
    if-nez v13, :cond_33

    .line 981
    .line 982
    aget-wide v22, v4, v7

    .line 983
    .line 984
    cmp-long v13, v22, v8

    .line 985
    .line 986
    if-gtz v13, :cond_33

    .line 987
    .line 988
    move v12, v7

    .line 989
    move-wide/from16 v8, v22

    .line 990
    .line 991
    :cond_33
    const/16 v19, 0x1

    .line 992
    .line 993
    add-int/lit8 v7, v7, 0x1

    .line 994
    .line 995
    goto :goto_28

    .line 996
    :cond_34
    const/16 v19, 0x1

    .line 997
    .line 998
    aget v7, v3, v12

    .line 999
    .line 1000
    aget-object v8, v15, v12

    .line 1001
    .line 1002
    aput-wide v16, v8, v7

    .line 1003
    .line 1004
    aget-object v9, v2, v12

    .line 1005
    .line 1006
    iget-object v9, v9, Lt4/g$b;->b:Lt4/o;

    .line 1007
    .line 1008
    iget-object v13, v9, Lt4/o;->d:[I

    .line 1009
    .line 1010
    aget v13, v13, v7

    .line 1011
    .line 1012
    move-object/from16 v22, v2

    .line 1013
    .line 1014
    int-to-long v1, v13

    .line 1015
    add-long v16, v16, v1

    .line 1016
    .line 1017
    add-int/lit8 v7, v7, 0x1

    .line 1018
    .line 1019
    aput v7, v3, v12

    .line 1020
    .line 1021
    array-length v1, v8

    .line 1022
    if-ge v7, v1, :cond_35

    .line 1023
    .line 1024
    iget-object v1, v9, Lt4/o;->f:[J

    .line 1025
    .line 1026
    aget-wide v1, v1, v7

    .line 1027
    .line 1028
    aput-wide v1, v4, v12

    .line 1029
    .line 1030
    goto :goto_29

    .line 1031
    :cond_35
    aput-boolean v19, v5, v12

    .line 1032
    .line 1033
    add-int/lit8 v6, v6, 0x1

    .line 1034
    .line 1035
    :goto_29
    move-object/from16 v2, v22

    .line 1036
    .line 1037
    const/4 v1, -0x1

    .line 1038
    goto :goto_27

    .line 1039
    :cond_36
    const/4 v15, 0x0

    .line 1040
    :cond_37
    iput-object v15, v0, Lt4/g;->D:[[J

    .line 1041
    .line 1042
    iget-object v1, v0, Lt4/g;->B:LZ3/p;

    .line 1043
    .line 1044
    invoke-interface {v1}, LZ3/p;->endTracks()V

    .line 1045
    .line 1046
    .line 1047
    iget-object v1, v0, Lt4/g;->B:LZ3/p;

    .line 1048
    .line 1049
    new-instance v2, Lt4/g$a;

    .line 1050
    .line 1051
    iget-object v3, v0, Lt4/g;->C:[Lt4/g$b;

    .line 1052
    .line 1053
    invoke-direct {v2, v10, v11, v3, v14}, Lt4/g$a;-><init>(J[Lt4/g$b;I)V

    .line 1054
    .line 1055
    .line 1056
    invoke-interface {v1, v2}, LZ3/p;->b(LZ3/F;)V

    .line 1057
    .line 1058
    .line 1059
    :goto_2a
    invoke-virtual/range {v26 .. v26}, Ljava/util/ArrayDeque;->clear()V

    .line 1060
    .line 1061
    .line 1062
    const/4 v4, 0x1

    .line 1063
    iput-boolean v4, v0, Lt4/g;->z:Z

    .line 1064
    .line 1065
    iget-boolean v1, v0, Lt4/g;->w:Z

    .line 1066
    .line 1067
    if-nez v1, :cond_39

    .line 1068
    .line 1069
    if-nez v21, :cond_39

    .line 1070
    .line 1071
    const/4 v10, 0x2

    .line 1072
    iput v10, v0, Lt4/g;->l:I

    .line 1073
    .line 1074
    goto :goto_2b

    .line 1075
    :cond_38
    move v4, v2

    .line 1076
    move-object/from16 v26, v3

    .line 1077
    .line 1078
    invoke-virtual/range {v26 .. v26}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 1079
    .line 1080
    .line 1081
    move-result v1

    .line 1082
    if-nez v1, :cond_39

    .line 1083
    .line 1084
    invoke-virtual/range {v26 .. v26}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 1085
    .line 1086
    .line 1087
    move-result-object v1

    .line 1088
    check-cast v1, LD3/d$a;

    .line 1089
    .line 1090
    iget-object v1, v1, LD3/d$a;->d:Ljava/util/ArrayList;

    .line 1091
    .line 1092
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1093
    .line 1094
    .line 1095
    :cond_39
    :goto_2b
    move v2, v4

    .line 1096
    const/4 v1, 0x0

    .line 1097
    goto/16 :goto_0

    .line 1098
    .line 1099
    :cond_3a
    iget v1, v0, Lt4/g;->l:I

    .line 1100
    .line 1101
    const/4 v10, 0x2

    .line 1102
    if-eq v1, v10, :cond_3b

    .line 1103
    .line 1104
    const/4 v3, 0x0

    .line 1105
    iput v3, v0, Lt4/g;->l:I

    .line 1106
    .line 1107
    iput v3, v0, Lt4/g;->o:I

    .line 1108
    .line 1109
    :cond_3b
    return-void
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method

.method public final seek(JJ)V
    .locals 5

    .line 1
    iget-object v0, p0, Lt4/g;->h:Ljava/util/ArrayDeque;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lt4/g;->o:I

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    iput v1, p0, Lt4/g;->q:I

    .line 11
    .line 12
    iput v0, p0, Lt4/g;->r:I

    .line 13
    .line 14
    iput v0, p0, Lt4/g;->s:I

    .line 15
    .line 16
    iput v0, p0, Lt4/g;->t:I

    .line 17
    .line 18
    iput-boolean v0, p0, Lt4/g;->u:Z

    .line 19
    .line 20
    iput-boolean v0, p0, Lt4/g;->z:Z

    .line 21
    .line 22
    const-wide/16 v2, 0x0

    .line 23
    .line 24
    cmp-long p1, p1, v2

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    iget p1, p0, Lt4/g;->l:I

    .line 29
    .line 30
    const/4 p2, 0x3

    .line 31
    if-eq p1, p2, :cond_0

    .line 32
    .line 33
    iput v0, p0, Lt4/g;->l:I

    .line 34
    .line 35
    iput v0, p0, Lt4/g;->o:I

    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    iget-object p1, p0, Lt4/g;->i:Lt4/j;

    .line 39
    .line 40
    iget-object p2, p1, Lt4/j;->a:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/util/ArrayList;->clear()V

    .line 43
    .line 44
    .line 45
    iput v0, p1, Lt4/j;->b:I

    .line 46
    .line 47
    iget-object p0, p0, Lt4/g;->j:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    iget-object p0, p0, Lt4/g;->C:[Lt4/g$b;

    .line 54
    .line 55
    array-length p1, p0

    .line 56
    move p2, v0

    .line 57
    :goto_0
    if-ge p2, p1, :cond_4

    .line 58
    .line 59
    aget-object v2, p0, p2

    .line 60
    .line 61
    iget-object v3, v2, Lt4/g$b;->b:Lt4/o;

    .line 62
    .line 63
    invoke-virtual {v3, p3, p4}, Lt4/o;->a(J)I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-ne v4, v1, :cond_2

    .line 68
    .line 69
    invoke-virtual {v3, p3, p4}, Lt4/o;->b(J)I

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    :cond_2
    iput v4, v2, Lt4/g$b;->e:I

    .line 74
    .line 75
    iget-object v2, v2, Lt4/g$b;->d:LZ3/N;

    .line 76
    .line 77
    if-eqz v2, :cond_3

    .line 78
    .line 79
    iput-boolean v0, v2, LZ3/N;->b:Z

    .line 80
    .line 81
    iput v0, v2, LZ3/N;->c:I

    .line 82
    .line 83
    :cond_3
    add-int/lit8 p2, p2, 0x1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_4
    return-void
.end method
