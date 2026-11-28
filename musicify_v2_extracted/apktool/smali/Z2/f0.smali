.class public abstract LZ2/f0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:I

.field public final b:Lk3/h;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d029e

    .line 5
    .line 6
    .line 7
    iput p1, p0, LZ2/f0;->a:I

    .line 8
    .line 9
    sget-object p1, Lk3/h;->a:Lk3/h;

    .line 10
    .line 11
    iput-object p1, p0, LZ2/f0;->b:Lk3/h;

    .line 12
    .line 13
    return-void
.end method

.method public static g(LZ2/f0;Landroid/content/Context;ILgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, LZ2/n1;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const-string v0, "GlanceAppWidget::update"

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {v0, v1}, Landroid/os/Trace;->beginAsyncSection(Ljava/lang/String;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    new-instance v4, LZ2/i;

    .line 19
    .line 20
    invoke-direct {v4, p2}, LZ2/i;-><init>(I)V

    .line 21
    .line 22
    .line 23
    new-instance v6, LZ2/e0;

    .line 24
    .line 25
    const/4 p2, 0x4

    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-direct {v6, p2, v0}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    move-object v2, p0

    .line 32
    move-object v3, p1

    .line 33
    move-object v7, p3

    .line 34
    invoke-virtual/range {v2 .. v7}, LZ2/f0;->b(Landroid/content/Context;LZ2/i;Landroid/os/Bundle;Loi/r;Lgi/c;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 39
    .line 40
    if-ne p0, p1, :cond_1

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0
.end method


# virtual methods
.method public final a(Landroid/content/Context;ILgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p3, LZ2/Z;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LZ2/Z;

    .line 7
    .line 8
    iget v1, v0, LZ2/Z;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LZ2/Z;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LZ2/Z;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LZ2/Z;-><init>(LZ2/f0;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LZ2/Z;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LZ2/Z;->f:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    iget-object p0, p0, LZ2/f0;->b:Lk3/h;

    .line 33
    .line 34
    packed-switch v2, :pswitch_data_0

    .line 35
    .line 36
    .line 37
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 40
    .line 41
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0

    .line 45
    :pswitch_0
    iget-object p0, v0, LZ2/Z;->b:LZ2/i;

    .line 46
    .line 47
    iget-object p1, v0, LZ2/Z;->a:Landroid/content/Context;

    .line 48
    .line 49
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    if-eqz p0, :cond_1

    .line 53
    .line 54
    invoke-static {p0}, LZ2/u;->b(LZ2/i;)Z

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    if-eqz p2, :cond_1

    .line 59
    .line 60
    iget p2, p0, LZ2/i;->a:I

    .line 61
    .line 62
    invoke-static {p2}, LZ2/q1;->b(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-static {p1, p2}, LJ2/a;->d(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    :try_start_0
    invoke-virtual {p1}, Ljava/io/File;->delete()Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :catch_0
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    :cond_1
    :goto_1
    throw v3

    .line 78
    :pswitch_1
    iget-object p0, v0, LZ2/Z;->b:LZ2/i;

    .line 79
    .line 80
    iget-object p1, v0, LZ2/Z;->a:Landroid/content/Context;

    .line 81
    .line 82
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    goto/16 :goto_6

    .line 86
    .line 87
    :pswitch_2
    iget-object p0, v0, LZ2/Z;->b:LZ2/i;

    .line 88
    .line 89
    iget-object p1, v0, LZ2/Z;->a:Landroid/content/Context;

    .line 90
    .line 91
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    goto/16 :goto_a

    .line 95
    .line 96
    :pswitch_3
    iget-object p0, v0, LZ2/Z;->b:LZ2/i;

    .line 97
    .line 98
    iget-object p1, v0, LZ2/Z;->a:Landroid/content/Context;

    .line 99
    .line 100
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    goto/16 :goto_4

    .line 104
    .line 105
    :pswitch_4
    iget p1, v0, LZ2/Z;->c:I

    .line 106
    .line 107
    iget-object p2, v0, LZ2/Z;->b:LZ2/i;

    .line 108
    .line 109
    iget-object v2, v0, LZ2/Z;->a:Landroid/content/Context;

    .line 110
    .line 111
    :try_start_1
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    .line 113
    .line 114
    move p3, p1

    .line 115
    move-object p1, v2

    .line 116
    goto :goto_3

    .line 117
    :catchall_0
    move-object p3, p2

    .line 118
    move p2, p1

    .line 119
    move-object p1, v2

    .line 120
    goto/16 :goto_5

    .line 121
    .line 122
    :catch_1
    move-object p3, p2

    .line 123
    move p2, p1

    .line 124
    move-object p1, v2

    .line 125
    goto/16 :goto_8

    .line 126
    .line 127
    :pswitch_5
    iget p2, v0, LZ2/Z;->c:I

    .line 128
    .line 129
    iget-object p1, v0, LZ2/Z;->b:LZ2/i;

    .line 130
    .line 131
    iget-object v2, v0, LZ2/Z;->a:Landroid/content/Context;

    .line 132
    .line 133
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    move-object p3, p1

    .line 137
    move-object p1, v2

    .line 138
    goto :goto_2

    .line 139
    :pswitch_6
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    new-instance p3, LZ2/i;

    .line 143
    .line 144
    invoke-direct {p3, p2}, LZ2/i;-><init>(I)V

    .line 145
    .line 146
    .line 147
    sget-object v2, Lj3/s;->a:Lj3/r;

    .line 148
    .line 149
    new-instance v4, LZ2/a0;

    .line 150
    .line 151
    invoke-direct {v4, p3, v3}, LZ2/a0;-><init>(LZ2/i;Lkotlin/coroutines/Continuation;)V

    .line 152
    .line 153
    .line 154
    iput-object p1, v0, LZ2/Z;->a:Landroid/content/Context;

    .line 155
    .line 156
    iput-object p3, v0, LZ2/Z;->b:LZ2/i;

    .line 157
    .line 158
    iput p2, v0, LZ2/Z;->c:I

    .line 159
    .line 160
    const/4 v3, 0x1

    .line 161
    iput v3, v0, LZ2/Z;->f:I

    .line 162
    .line 163
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    invoke-static {v2, v4, v0}, Lj3/r;->b(Lj3/r;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    if-ne v2, v1, :cond_2

    .line 171
    .line 172
    goto/16 :goto_9

    .line 173
    .line 174
    :cond_2
    :goto_2
    :try_start_2
    iput-object p1, v0, LZ2/Z;->a:Landroid/content/Context;

    .line 175
    .line 176
    iput-object p3, v0, LZ2/Z;->b:LZ2/i;

    .line 177
    .line 178
    iput p2, v0, LZ2/Z;->c:I

    .line 179
    .line 180
    const/4 v2, 0x2

    .line 181
    iput v2, v0, LZ2/Z;->f:I

    .line 182
    .line 183
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_4
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 184
    .line 185
    if-ne v2, v1, :cond_3

    .line 186
    .line 187
    goto/16 :goto_9

    .line 188
    .line 189
    :cond_3
    move-object v5, p3

    .line 190
    move p3, p2

    .line 191
    move-object p2, v5

    .line 192
    :goto_3
    if-eqz p0, :cond_5

    .line 193
    .line 194
    sget-object v2, Lk3/f;->a:Lk3/f;

    .line 195
    .line 196
    invoke-static {p3}, LZ2/u;->a(I)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p3

    .line 200
    iput-object p1, v0, LZ2/Z;->a:Landroid/content/Context;

    .line 201
    .line 202
    iput-object p2, v0, LZ2/Z;->b:LZ2/i;

    .line 203
    .line 204
    const/4 v3, 0x3

    .line 205
    iput v3, v0, LZ2/Z;->f:I

    .line 206
    .line 207
    invoke-virtual {v2, p1, p0, p3, v0}, Lk3/f;->b(Landroid/content/Context;Lk3/h;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    if-ne p0, v1, :cond_4

    .line 212
    .line 213
    goto/16 :goto_9

    .line 214
    .line 215
    :cond_4
    move-object p0, p2

    .line 216
    :goto_4
    move-object p2, p0

    .line 217
    :cond_5
    if-eqz p2, :cond_a

    .line 218
    .line 219
    invoke-static {p2}, LZ2/u;->b(LZ2/i;)Z

    .line 220
    .line 221
    .line 222
    move-result p0

    .line 223
    if-eqz p0, :cond_a

    .line 224
    .line 225
    iget p0, p2, LZ2/i;->a:I

    .line 226
    .line 227
    invoke-static {p0}, LZ2/q1;->b(I)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    invoke-static {p1, p0}, LJ2/a;->d(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    :try_start_3
    invoke-virtual {p0}, Ljava/io/File;->delete()Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 236
    .line 237
    .line 238
    goto :goto_b

    .line 239
    :catch_2
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    goto :goto_b

    .line 243
    :catchall_1
    :goto_5
    if-eqz p0, :cond_7

    .line 244
    .line 245
    sget-object v2, Lk3/f;->a:Lk3/f;

    .line 246
    .line 247
    invoke-static {p2}, LZ2/u;->a(I)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object p2

    .line 251
    iput-object p1, v0, LZ2/Z;->a:Landroid/content/Context;

    .line 252
    .line 253
    iput-object p3, v0, LZ2/Z;->b:LZ2/i;

    .line 254
    .line 255
    const/4 v3, 0x5

    .line 256
    iput v3, v0, LZ2/Z;->f:I

    .line 257
    .line 258
    invoke-virtual {v2, p1, p0, p2, v0}, Lk3/f;->b(Landroid/content/Context;Lk3/h;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    if-ne p0, v1, :cond_6

    .line 263
    .line 264
    goto :goto_9

    .line 265
    :cond_6
    move-object p0, p3

    .line 266
    :goto_6
    move-object p3, p0

    .line 267
    :cond_7
    if-eqz p3, :cond_a

    .line 268
    .line 269
    invoke-static {p3}, LZ2/u;->b(LZ2/i;)Z

    .line 270
    .line 271
    .line 272
    move-result p0

    .line 273
    if-eqz p0, :cond_a

    .line 274
    .line 275
    iget p0, p3, LZ2/i;->a:I

    .line 276
    .line 277
    invoke-static {p0}, LZ2/q1;->b(I)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    invoke-static {p1, p0}, LJ2/a;->d(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    .line 282
    .line 283
    .line 284
    move-result-object p0

    .line 285
    :goto_7
    :try_start_4
    invoke-virtual {p0}, Ljava/io/File;->delete()Z
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    .line 286
    .line 287
    .line 288
    goto :goto_b

    .line 289
    :catch_3
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    goto :goto_b

    .line 293
    :catch_4
    :goto_8
    if-eqz p0, :cond_9

    .line 294
    .line 295
    sget-object v2, Lk3/f;->a:Lk3/f;

    .line 296
    .line 297
    invoke-static {p2}, LZ2/u;->a(I)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object p2

    .line 301
    iput-object p1, v0, LZ2/Z;->a:Landroid/content/Context;

    .line 302
    .line 303
    iput-object p3, v0, LZ2/Z;->b:LZ2/i;

    .line 304
    .line 305
    const/4 v3, 0x4

    .line 306
    iput v3, v0, LZ2/Z;->f:I

    .line 307
    .line 308
    invoke-virtual {v2, p1, p0, p2, v0}, Lk3/f;->b(Landroid/content/Context;Lk3/h;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object p0

    .line 312
    if-ne p0, v1, :cond_8

    .line 313
    .line 314
    :goto_9
    return-object v1

    .line 315
    :cond_8
    move-object p0, p3

    .line 316
    :goto_a
    move-object p3, p0

    .line 317
    :cond_9
    if-eqz p3, :cond_a

    .line 318
    .line 319
    invoke-static {p3}, LZ2/u;->b(LZ2/i;)Z

    .line 320
    .line 321
    .line 322
    move-result p0

    .line 323
    if-eqz p0, :cond_a

    .line 324
    .line 325
    iget p0, p3, LZ2/i;->a:I

    .line 326
    .line 327
    invoke-static {p0}, LZ2/q1;->b(I)Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object p0

    .line 331
    invoke-static {p1, p0}, LJ2/a;->d(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    .line 332
    .line 333
    .line 334
    move-result-object p0

    .line 335
    goto :goto_7

    .line 336
    :cond_a
    :goto_b
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 337
    .line 338
    return-object p0

    .line 339
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Landroid/content/Context;LZ2/i;Landroid/os/Bundle;Loi/r;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lj3/s;->a:Lj3/r;

    .line 2
    .line 3
    new-instance v1, LZ2/b0;

    .line 4
    .line 5
    const/4 v7, 0x0

    .line 6
    move-object v4, p0

    .line 7
    move-object v2, p1

    .line 8
    move-object v3, p2

    .line 9
    move-object v5, p3

    .line 10
    move-object v6, p4

    .line 11
    invoke-direct/range {v1 .. v7}, LZ2/b0;-><init>(Landroid/content/Context;LZ2/i;LZ2/f0;Landroid/os/Bundle;Loi/r;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1, p5}, Lj3/r;->b(Lj3/r;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public abstract c()LZ2/k1;
.end method

.method public d(Landroid/content/Context;LX2/r;ILjava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    iget p0, p0, LZ2/f0;->a:I

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    new-instance p2, Landroid/widget/RemoteViews;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    invoke-direct {p2, p4, p0}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0, p3, p2}, Landroid/appwidget/AppWidgetManager;->updateAppWidget(ILandroid/widget/RemoteViews;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    throw p4
.end method

.method public abstract e(Landroid/content/Context;LX2/r;Lgi/c;)Lfi/a;
.end method

.method public final f(Landroid/content/Context;LX2/r;Lgi/c;)Ljava/lang/Object;
    .locals 1

    .line 1
    instance-of v0, p2, LZ2/i;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p2, LZ2/i;

    .line 6
    .line 7
    invoke-static {p2}, LZ2/u;->b(LZ2/i;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget p2, p2, LZ2/i;->a:I

    .line 14
    .line 15
    invoke-static {p0, p1, p2, p3}, LZ2/f0;->g(LZ2/f0;Landroid/content/Context;ILgi/c;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 20
    .line 21
    if-ne p0, p1, :cond_0

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    const-string p1, "Invalid Glance ID"

    .line 30
    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0
.end method
