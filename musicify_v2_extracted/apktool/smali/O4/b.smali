.class public LO4/b;
.super LO4/S;
.source "MusicApp"


# annotations
.annotation runtime LO4/S$b;
    value = "activity"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO4/b$a;,
        LO4/b$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LO4/S<",
        "LO4/b$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0017\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "LO4/b;",
        "LO4/S;",
        "LO4/b$a;",
        "a",
        "b",
        "navigation-runtime_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final c:Landroid/content/Context;

.field public final d:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, LO4/S;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO4/b;->c:Landroid/content/Context;

    .line 5
    .line 6
    new-instance v0, LO4/a;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, LO4/a;-><init>(I)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, p1}, LFj/p;->x(Loi/l;Ljava/lang/Object;)LFj/i;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p1}, LFj/i;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    move-object v1, v0

    .line 31
    check-cast v1, Landroid/content/Context;

    .line 32
    .line 33
    instance-of v1, v1, Landroid/app/Activity;

    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v0, 0x0

    .line 39
    :goto_0
    check-cast v0, Landroid/app/Activity;

    .line 40
    .line 41
    iput-object v0, p0, LO4/b;->d:Landroid/app/Activity;

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final a()LO4/G;
    .locals 1

    .line 1
    new-instance v0, LO4/b$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO4/G;-><init>(LO4/S;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final c(LO4/G;Landroid/os/Bundle;LO4/L;LO4/S$a;)LO4/G;
    .locals 9

    .line 1
    check-cast p1, LO4/b$a;

    .line 2
    .line 3
    iget-object v0, p1, LO4/b$a;->g:Landroid/content/Intent;

    .line 4
    .line 5
    iget-object v1, p1, LO4/G;->b:LR4/o;

    .line 6
    .line 7
    if-eqz v0, :cond_16

    .line 8
    .line 9
    new-instance v0, Landroid/content/Intent;

    .line 10
    .line 11
    iget-object v2, p1, LO4/b$a;->g:Landroid/content/Intent;

    .line 12
    .line 13
    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz p2, :cond_5

    .line 18
    .line 19
    invoke-virtual {v0, p2}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    iget-object v3, p1, LO4/b$a;->h:Ljava/lang/String;

    .line 23
    .line 24
    if-eqz v3, :cond_5

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-nez v4, :cond_0

    .line 31
    .line 32
    goto/16 :goto_3

    .line 33
    .line 34
    :cond_0
    new-instance v4, Ljava/lang/StringBuffer;

    .line 35
    .line 36
    invoke-direct {v4}, Ljava/lang/StringBuffer;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v5, "\\{(.+?)\\}"

    .line 40
    .line 41
    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-virtual {v5, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    :goto_0
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->find()Z

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    if-eqz v6, :cond_4

    .line 54
    .line 55
    const/4 v6, 0x1

    .line 56
    invoke-virtual {v5, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, v6}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    if-eqz v7, :cond_3

    .line 68
    .line 69
    const-string v7, ""

    .line 70
    .line 71
    invoke-virtual {v5, v4, v7}, Ljava/util/regex/Matcher;->appendReplacement(Ljava/lang/StringBuffer;Ljava/lang/String;)Ljava/util/regex/Matcher;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, LO4/G;->g()Ljava/util/Map;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    invoke-interface {v7, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    check-cast v7, LO4/r;

    .line 83
    .line 84
    if-eqz v7, :cond_1

    .line 85
    .line 86
    iget-object v7, v7, LO4/r;->a:LO4/N;

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_1
    move-object v7, v2

    .line 90
    :goto_1
    if-eqz v7, :cond_2

    .line 91
    .line 92
    invoke-virtual {v7, v6, p2}, LO4/N;->a(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    invoke-virtual {v7, v6}, LO4/N;->f(Ljava/lang/Object;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    goto :goto_2

    .line 101
    :cond_2
    invoke-virtual {p2, v6}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    invoke-static {v6}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    :goto_2
    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    const-string p1, "Could not find "

    .line 120
    .line 121
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const-string p1, " in "

    .line 128
    .line 129
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    const-string p1, " to fill data pattern "

    .line 136
    .line 137
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 148
    .line 149
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    throw p1

    .line 157
    :cond_4
    invoke-virtual {v5, v4}, Ljava/util/regex/Matcher;->appendTail(Ljava/lang/StringBuffer;)Ljava/lang/StringBuffer;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    invoke-virtual {v0, p2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 169
    .line 170
    .line 171
    :cond_5
    :goto_3
    instance-of p2, p4, LO4/b$b;

    .line 172
    .line 173
    if-eqz p2, :cond_6

    .line 174
    .line 175
    move-object v3, p4

    .line 176
    check-cast v3, LO4/b$b;

    .line 177
    .line 178
    iget v3, v3, LO4/b$b;->a:I

    .line 179
    .line 180
    invoke-virtual {v0, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 181
    .line 182
    .line 183
    :cond_6
    iget-object v3, p0, LO4/b;->d:Landroid/app/Activity;

    .line 184
    .line 185
    if-nez v3, :cond_7

    .line 186
    .line 187
    const/high16 v4, 0x10000000

    .line 188
    .line 189
    invoke-virtual {v0, v4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 190
    .line 191
    .line 192
    :cond_7
    if-eqz p3, :cond_8

    .line 193
    .line 194
    iget-boolean v4, p3, LO4/L;->a:Z

    .line 195
    .line 196
    if-eqz v4, :cond_8

    .line 197
    .line 198
    const/high16 v4, 0x20000000

    .line 199
    .line 200
    invoke-virtual {v0, v4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 201
    .line 202
    .line 203
    :cond_8
    const-string v4, "android-support-navigation:ActivityNavigator:current"

    .line 204
    .line 205
    const/4 v5, 0x0

    .line 206
    if-eqz v3, :cond_9

    .line 207
    .line 208
    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    if-eqz v6, :cond_9

    .line 213
    .line 214
    invoke-virtual {v6, v4, v5}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 215
    .line 216
    .line 217
    move-result v6

    .line 218
    if-eqz v6, :cond_9

    .line 219
    .line 220
    const-string v7, "android-support-navigation:ActivityNavigator:source"

    .line 221
    .line 222
    invoke-virtual {v0, v7, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 223
    .line 224
    .line 225
    :cond_9
    iget v1, v1, LR4/o;->e:I

    .line 226
    .line 227
    invoke-virtual {v0, v4, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 228
    .line 229
    .line 230
    iget-object p0, p0, LO4/b;->c:Landroid/content/Context;

    .line 231
    .line 232
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    const-string v4, "animator"

    .line 237
    .line 238
    if-eqz p3, :cond_d

    .line 239
    .line 240
    iget v6, p3, LO4/L;->h:I

    .line 241
    .line 242
    iget v7, p3, LO4/L;->i:I

    .line 243
    .line 244
    if-lez v6, :cond_a

    .line 245
    .line 246
    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v8

    .line 250
    invoke-static {v8, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v8

    .line 254
    if-nez v8, :cond_b

    .line 255
    .line 256
    :cond_a
    if-lez v7, :cond_c

    .line 257
    .line 258
    invoke-virtual {v1, v7}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v8

    .line 262
    invoke-static {v8, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v8

    .line 266
    if-eqz v8, :cond_c

    .line 267
    .line 268
    :cond_b
    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v1, v7}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    invoke-virtual {p1}, LO4/b$a;->toString()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    goto :goto_4

    .line 278
    :cond_c
    const-string v8, "android-support-navigation:ActivityNavigator:popEnterAnim"

    .line 279
    .line 280
    invoke-virtual {v0, v8, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 281
    .line 282
    .line 283
    const-string v6, "android-support-navigation:ActivityNavigator:popExitAnim"

    .line 284
    .line 285
    invoke-virtual {v0, v6, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 286
    .line 287
    .line 288
    move-result-object v6

    .line 289
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    :cond_d
    :goto_4
    if-eqz p2, :cond_e

    .line 293
    .line 294
    check-cast p4, LO4/b$b;

    .line 295
    .line 296
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 297
    .line 298
    .line 299
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 300
    .line 301
    .line 302
    goto :goto_5

    .line 303
    :cond_e
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 304
    .line 305
    .line 306
    :goto_5
    if-eqz p3, :cond_15

    .line 307
    .line 308
    if-eqz v3, :cond_15

    .line 309
    .line 310
    iget p0, p3, LO4/L;->f:I

    .line 311
    .line 312
    iget p2, p3, LO4/L;->g:I

    .line 313
    .line 314
    if-lez p0, :cond_f

    .line 315
    .line 316
    invoke-virtual {v1, p0}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object p3

    .line 320
    invoke-static {p3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    move-result p3

    .line 324
    if-nez p3, :cond_10

    .line 325
    .line 326
    :cond_f
    if-lez p2, :cond_11

    .line 327
    .line 328
    invoke-virtual {v1, p2}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object p3

    .line 332
    invoke-static {p3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result p3

    .line 336
    if-eqz p3, :cond_11

    .line 337
    .line 338
    :cond_10
    invoke-virtual {v1, p0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    invoke-virtual {v1, p2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    invoke-virtual {p1}, LO4/b$a;->toString()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    return-object v2

    .line 348
    :cond_11
    if-gez p0, :cond_12

    .line 349
    .line 350
    if-ltz p2, :cond_15

    .line 351
    .line 352
    :cond_12
    if-gez p0, :cond_13

    .line 353
    .line 354
    move p0, v5

    .line 355
    :cond_13
    if-gez p2, :cond_14

    .line 356
    .line 357
    goto :goto_6

    .line 358
    :cond_14
    move v5, p2

    .line 359
    :goto_6
    invoke-virtual {v3, p0, v5}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 360
    .line 361
    .line 362
    :cond_15
    return-object v2

    .line 363
    :cond_16
    new-instance p0, Ljava/lang/StringBuilder;

    .line 364
    .line 365
    const-string p1, "Destination "

    .line 366
    .line 367
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    iget p1, v1, LR4/o;->e:I

    .line 371
    .line 372
    const-string p2, " does not have an Intent set."

    .line 373
    .line 374
    invoke-static {p1, p2, p0}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object p0

    .line 378
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 379
    .line 380
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object p0

    .line 384
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    throw p1
.end method

.method public final j()Z
    .locals 0

    .line 1
    iget-object p0, p0, LO4/b;->d:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method
