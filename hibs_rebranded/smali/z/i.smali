.class public abstract Lz/i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz/i$d;,
        Lz/i$g;,
        Lz/i$f;,
        Lz/i$i;,
        Lz/i$c;,
        Lz/i$q;,
        Lz/i$p;,
        Lz/i$o;,
        Lz/i$n;,
        Lz/i$m;,
        Lz/i$h;,
        Lz/i$l;,
        Lz/i$k;,
        Lz/i$j;,
        Lz/i$b;,
        Lz/i$e;,
        Lz/i$r;
    }
.end annotation


# static fields
.field public static final h:Ljava/lang/String; = "KeyCycleOscillator"


# instance fields
.field public a:Ly/b;

.field public b:Lz/i$d;

.field public c:Landroidx/constraintlayout/widget/a;

.field public d:Ljava/lang/String;

.field public e:I

.field public f:I

.field public g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lz/i$r;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lz/i;->e:I

    .line 6
    .line 7
    iput v0, p0, Lz/i;->f:I

    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lz/i;->g:Ljava/util/ArrayList;

    .line 15
    .line 16
    return-void
.end method

.method public static d(Ljava/lang/String;)Lz/i;
    .locals 2

    .line 1
    const-string v0, "CUSTOM"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance p0, Lz/i$c;

    .line 10
    .line 11
    invoke-direct {p0}, Lz/i$c;-><init>()V

    .line 12
    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, -0x1

    .line 20
    sparse-switch v0, :sswitch_data_0

    .line 21
    .line 22
    .line 23
    goto/16 :goto_0

    .line 24
    .line 25
    :sswitch_0
    const-string v0, "waveOffset"

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-nez p0, :cond_1

    .line 32
    .line 33
    goto/16 :goto_0

    .line 34
    .line 35
    :cond_1
    const/16 v1, 0xd

    .line 36
    .line 37
    goto/16 :goto_0

    .line 38
    .line 39
    :sswitch_1
    const-string v0, "alpha"

    .line 40
    .line 41
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-nez p0, :cond_2

    .line 46
    .line 47
    goto/16 :goto_0

    .line 48
    .line 49
    :cond_2
    const/16 v1, 0xc

    .line 50
    .line 51
    goto/16 :goto_0

    .line 52
    .line 53
    :sswitch_2
    const-string v0, "transitionPathRotate"

    .line 54
    .line 55
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-nez p0, :cond_3

    .line 60
    .line 61
    goto/16 :goto_0

    .line 62
    .line 63
    :cond_3
    const/16 v1, 0xb

    .line 64
    .line 65
    goto/16 :goto_0

    .line 66
    .line 67
    :sswitch_3
    const-string v0, "elevation"

    .line 68
    .line 69
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-nez p0, :cond_4

    .line 74
    .line 75
    goto/16 :goto_0

    .line 76
    .line 77
    :cond_4
    const/16 v1, 0xa

    .line 78
    .line 79
    goto/16 :goto_0

    .line 80
    .line 81
    :sswitch_4
    const-string v0, "rotation"

    .line 82
    .line 83
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    if-nez p0, :cond_5

    .line 88
    .line 89
    goto/16 :goto_0

    .line 90
    .line 91
    :cond_5
    const/16 v1, 0x9

    .line 92
    .line 93
    goto/16 :goto_0

    .line 94
    .line 95
    :sswitch_5
    const-string v0, "waveVariesBy"

    .line 96
    .line 97
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result p0

    .line 101
    if-nez p0, :cond_6

    .line 102
    .line 103
    goto/16 :goto_0

    .line 104
    .line 105
    :cond_6
    const/16 v1, 0x8

    .line 106
    .line 107
    goto/16 :goto_0

    .line 108
    .line 109
    :sswitch_6
    const-string v0, "scaleY"

    .line 110
    .line 111
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result p0

    .line 115
    if-nez p0, :cond_7

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_7
    const/4 v1, 0x7

    .line 119
    goto :goto_0

    .line 120
    :sswitch_7
    const-string v0, "scaleX"

    .line 121
    .line 122
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result p0

    .line 126
    if-nez p0, :cond_8

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_8
    const/4 v1, 0x6

    .line 130
    goto :goto_0

    .line 131
    :sswitch_8
    const-string v0, "progress"

    .line 132
    .line 133
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result p0

    .line 137
    if-nez p0, :cond_9

    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_9
    const/4 v1, 0x5

    .line 141
    goto :goto_0

    .line 142
    :sswitch_9
    const-string v0, "translationZ"

    .line 143
    .line 144
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result p0

    .line 148
    if-nez p0, :cond_a

    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_a
    const/4 v1, 0x4

    .line 152
    goto :goto_0

    .line 153
    :sswitch_a
    const-string v0, "translationY"

    .line 154
    .line 155
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result p0

    .line 159
    if-nez p0, :cond_b

    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_b
    const/4 v1, 0x3

    .line 163
    goto :goto_0

    .line 164
    :sswitch_b
    const-string v0, "translationX"

    .line 165
    .line 166
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result p0

    .line 170
    if-nez p0, :cond_c

    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_c
    const/4 v1, 0x2

    .line 174
    goto :goto_0

    .line 175
    :sswitch_c
    const-string v0, "rotationY"

    .line 176
    .line 177
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result p0

    .line 181
    if-nez p0, :cond_d

    .line 182
    .line 183
    goto :goto_0

    .line 184
    :cond_d
    const/4 v1, 0x1

    .line 185
    goto :goto_0

    .line 186
    :sswitch_d
    const-string v0, "rotationX"

    .line 187
    .line 188
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result p0

    .line 192
    if-nez p0, :cond_e

    .line 193
    .line 194
    goto :goto_0

    .line 195
    :cond_e
    const/4 v1, 0x0

    .line 196
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 197
    .line 198
    .line 199
    const/4 p0, 0x0

    .line 200
    return-object p0

    .line 201
    :pswitch_0
    new-instance p0, Lz/i$b;

    .line 202
    .line 203
    invoke-direct {p0}, Lz/i$b;-><init>()V

    .line 204
    .line 205
    .line 206
    return-object p0

    .line 207
    :pswitch_1
    new-instance p0, Lz/i$b;

    .line 208
    .line 209
    invoke-direct {p0}, Lz/i$b;-><init>()V

    .line 210
    .line 211
    .line 212
    return-object p0

    .line 213
    :pswitch_2
    new-instance p0, Lz/i$h;

    .line 214
    .line 215
    invoke-direct {p0}, Lz/i$h;-><init>()V

    .line 216
    .line 217
    .line 218
    return-object p0

    .line 219
    :pswitch_3
    new-instance p0, Lz/i$e;

    .line 220
    .line 221
    invoke-direct {p0}, Lz/i$e;-><init>()V

    .line 222
    .line 223
    .line 224
    return-object p0

    .line 225
    :pswitch_4
    new-instance p0, Lz/i$j;

    .line 226
    .line 227
    invoke-direct {p0}, Lz/i$j;-><init>()V

    .line 228
    .line 229
    .line 230
    return-object p0

    .line 231
    :pswitch_5
    new-instance p0, Lz/i$b;

    .line 232
    .line 233
    invoke-direct {p0}, Lz/i$b;-><init>()V

    .line 234
    .line 235
    .line 236
    return-object p0

    .line 237
    :pswitch_6
    new-instance p0, Lz/i$n;

    .line 238
    .line 239
    invoke-direct {p0}, Lz/i$n;-><init>()V

    .line 240
    .line 241
    .line 242
    return-object p0

    .line 243
    :pswitch_7
    new-instance p0, Lz/i$m;

    .line 244
    .line 245
    invoke-direct {p0}, Lz/i$m;-><init>()V

    .line 246
    .line 247
    .line 248
    return-object p0

    .line 249
    :pswitch_8
    new-instance p0, Lz/i$i;

    .line 250
    .line 251
    invoke-direct {p0}, Lz/i$i;-><init>()V

    .line 252
    .line 253
    .line 254
    return-object p0

    .line 255
    :pswitch_9
    new-instance p0, Lz/i$q;

    .line 256
    .line 257
    invoke-direct {p0}, Lz/i$q;-><init>()V

    .line 258
    .line 259
    .line 260
    return-object p0

    .line 261
    :pswitch_a
    new-instance p0, Lz/i$p;

    .line 262
    .line 263
    invoke-direct {p0}, Lz/i$p;-><init>()V

    .line 264
    .line 265
    .line 266
    return-object p0

    .line 267
    :pswitch_b
    new-instance p0, Lz/i$o;

    .line 268
    .line 269
    invoke-direct {p0}, Lz/i$o;-><init>()V

    .line 270
    .line 271
    .line 272
    return-object p0

    .line 273
    :pswitch_c
    new-instance p0, Lz/i$l;

    .line 274
    .line 275
    invoke-direct {p0}, Lz/i$l;-><init>()V

    .line 276
    .line 277
    .line 278
    return-object p0

    .line 279
    :pswitch_d
    new-instance p0, Lz/i$k;

    .line 280
    .line 281
    invoke-direct {p0}, Lz/i$k;-><init>()V

    .line 282
    .line 283
    .line 284
    return-object p0

    .line 285
    :sswitch_data_0
    .sparse-switch
        -0x4a771f66 -> :sswitch_d
        -0x4a771f65 -> :sswitch_c
        -0x490b9c39 -> :sswitch_b
        -0x490b9c38 -> :sswitch_a
        -0x490b9c37 -> :sswitch_9
        -0x3bab3dd3 -> :sswitch_8
        -0x3621dfb2 -> :sswitch_7
        -0x3621dfb1 -> :sswitch_6
        -0x2f893320 -> :sswitch_5
        -0x266f082 -> :sswitch_4
        -0x42d1a3 -> :sswitch_3
        0x2382115 -> :sswitch_2
        0x589b15e -> :sswitch_1
        0x94e04ec -> :sswitch_0
    .end sparse-switch

    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public a(F)F
    .locals 2

    .line 1
    iget-object v0, p0, Lz/i;->b:Lz/i$d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lz/i$d;->c(F)D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    double-to-float p1, v0

    .line 8
    return p1
.end method

.method public b()Ly/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lz/i;->a:Ly/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public c(F)F
    .locals 2

    .line 1
    iget-object v0, p0, Lz/i;->b:Lz/i$d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lz/i$d;->b(F)D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    double-to-float p1, v0

    .line 8
    return p1
.end method

.method public e(IIIFFF)V
    .locals 2

    .line 1
    iget-object v0, p0, Lz/i;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lz/i$r;

    .line 4
    .line 5
    invoke-direct {v1, p1, p4, p5, p6}, Lz/i$r;-><init>(IFFF)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    const/4 p1, -0x1

    .line 12
    if-eq p3, p1, :cond_0

    .line 13
    .line 14
    iput p3, p0, Lz/i;->f:I

    .line 15
    .line 16
    :cond_0
    iput p2, p0, Lz/i;->e:I

    .line 17
    .line 18
    return-void
.end method

.method public f(IIIFFFLandroidx/constraintlayout/widget/a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lz/i;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lz/i$r;

    .line 4
    .line 5
    invoke-direct {v1, p1, p4, p5, p6}, Lz/i$r;-><init>(IFFF)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    const/4 p1, -0x1

    .line 12
    if-eq p3, p1, :cond_0

    .line 13
    .line 14
    iput p3, p0, Lz/i;->f:I

    .line 15
    .line 16
    :cond_0
    iput p2, p0, Lz/i;->e:I

    .line 17
    .line 18
    iput-object p7, p0, Lz/i;->c:Landroidx/constraintlayout/widget/a;

    .line 19
    .line 20
    return-void
.end method

.method public abstract g(Landroid/view/View;F)V
.end method

.method public h(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz/i;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public i(F)V
    .locals 14
    .annotation build Landroid/annotation/TargetApi;
        value = 0x13
    .end annotation

    .line 1
    iget-object v0, p0, Lz/i;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v1, p0, Lz/i;->g:Ljava/util/ArrayList;

    .line 11
    .line 12
    new-instance v2, Lz/i$a;

    .line 13
    .line 14
    invoke-direct {v2, p0}, Lz/i$a;-><init>(Lz/i;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v1, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 18
    .line 19
    .line 20
    new-array v1, v0, [D

    .line 21
    .line 22
    const/4 v2, 0x2

    .line 23
    filled-new-array {v0, v2}, [I

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    sget-object v3, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 28
    .line 29
    invoke-static {v3, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, [[D

    .line 34
    .line 35
    new-instance v3, Lz/i$d;

    .line 36
    .line 37
    iget v4, p0, Lz/i;->e:I

    .line 38
    .line 39
    iget v5, p0, Lz/i;->f:I

    .line 40
    .line 41
    invoke-direct {v3, v4, v5, v0}, Lz/i$d;-><init>(III)V

    .line 42
    .line 43
    .line 44
    iput-object v3, p0, Lz/i;->b:Lz/i$d;

    .line 45
    .line 46
    iget-object v0, p0, Lz/i;->g:Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const/4 v3, 0x0

    .line 53
    const/4 v10, 0x0

    .line 54
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_1

    .line 59
    .line 60
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    check-cast v4, Lz/i$r;

    .line 65
    .line 66
    iget v7, v4, Lz/i$r;->d:F

    .line 67
    .line 68
    float-to-double v5, v7

    .line 69
    const-wide v8, 0x3f847ae147ae147bL    # 0.01

    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    mul-double v5, v5, v8

    .line 75
    .line 76
    aput-wide v5, v1, v10

    .line 77
    .line 78
    aget-object v5, v2, v10

    .line 79
    .line 80
    iget v9, v4, Lz/i$r;->b:F

    .line 81
    .line 82
    float-to-double v11, v9

    .line 83
    aput-wide v11, v5, v3

    .line 84
    .line 85
    iget v8, v4, Lz/i$r;->c:F

    .line 86
    .line 87
    float-to-double v11, v8

    .line 88
    const/4 v13, 0x1

    .line 89
    aput-wide v11, v5, v13

    .line 90
    .line 91
    iget-object v5, p0, Lz/i;->b:Lz/i$d;

    .line 92
    .line 93
    iget v6, v4, Lz/i$r;->a:I

    .line 94
    .line 95
    move-object v4, v5

    .line 96
    move v5, v10

    .line 97
    invoke-virtual/range {v4 .. v9}, Lz/i$d;->d(IIFFF)V

    .line 98
    .line 99
    .line 100
    add-int/2addr v10, v13

    .line 101
    goto :goto_0

    .line 102
    :cond_1
    iget-object v0, p0, Lz/i;->b:Lz/i$d;

    .line 103
    .line 104
    invoke-virtual {v0, p1}, Lz/i$d;->e(F)V

    .line 105
    .line 106
    .line 107
    invoke-static {v3, v1, v2}, Ly/b;->a(I[D[[D)Ly/b;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    iput-object p1, p0, Lz/i;->a:Ly/b;

    .line 112
    .line 113
    return-void
.end method

.method public j()Z
    .locals 2

    .line 1
    iget v0, p0, Lz/i;->f:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, Lz/i;->d:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/text/DecimalFormat;

    .line 4
    .line 5
    const-string v2, "##.##"

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Lz/i;->g:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lz/i$r;

    .line 27
    .line 28
    new-instance v4, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v0, "["

    .line 37
    .line 38
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget v0, v3, Lz/i$r;->a:I

    .line 42
    .line 43
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v0, " , "

    .line 47
    .line 48
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget v0, v3, Lz/i$r;->b:F

    .line 52
    .line 53
    float-to-double v5, v0

    .line 54
    invoke-virtual {v1, v5, v6}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string v0, "] "

    .line 62
    .line 63
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    goto :goto_0

    .line 71
    :cond_0
    return-object v0
.end method
