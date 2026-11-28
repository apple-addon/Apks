.class public final LZ2/l;
.super Lj3/j;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ2/l$a;,
        LZ2/l$b;,
        LZ2/l$c;,
        LZ2/l$d;
    }
.end annotation


# instance fields
.field public final e:LZ2/f0;

.field public final f:LZ2/i;

.field public final g:Lk3/a;

.field public final h:LZ2/k1;

.field public final i:Z

.field public final j:Lz0/C0;

.field public final k:Lz0/C0;

.field public l:Ljava/lang/Object;

.field public final m:LNj/t0;

.field public final n:LQj/y0;


# direct methods
.method public constructor <init>(LZ2/f0;LZ2/i;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    sget-object v0, Lk3/f;->a:Lk3/f;

    .line 2
    .line 3
    invoke-virtual {p1}, LZ2/f0;->c()LZ2/k1;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget v2, p2, LZ2/i;->a:I

    .line 8
    .line 9
    invoke-static {v2}, LZ2/u;->a(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-direct {p0, v2}, Lj3/j;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, LZ2/l;->e:LZ2/f0;

    .line 17
    .line 18
    iput-object p2, p0, LZ2/l;->f:LZ2/i;

    .line 19
    .line 20
    iput-object v0, p0, LZ2/l;->g:Lk3/a;

    .line 21
    .line 22
    iput-object v1, p0, LZ2/l;->h:LZ2/k1;

    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    iput-boolean p1, p0, LZ2/l;->i:Z

    .line 26
    .line 27
    const/high16 p1, -0x80000000

    .line 28
    .line 29
    iget p2, p2, LZ2/i;->a:I

    .line 30
    .line 31
    if-gt p1, p2, :cond_1

    .line 32
    .line 33
    const/4 p1, -0x1

    .line 34
    if-lt p2, p1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    const-string p1, "If the AppWidgetSession is not created for a bound widget, you must provide a lambda action receiver"

    .line 40
    .line 41
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0

    .line 45
    :cond_1
    :goto_0
    sget-object p1, Lz0/v0;->a:Lz0/v0;

    .line 46
    .line 47
    new-instance p2, Lz0/C0;

    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    invoke-direct {p2, v0, p1}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 51
    .line 52
    .line 53
    iput-object p2, p0, LZ2/l;->j:Lz0/C0;

    .line 54
    .line 55
    new-instance p2, Lz0/C0;

    .line 56
    .line 57
    invoke-direct {p2, p3, p1}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 58
    .line 59
    .line 60
    iput-object p2, p0, LZ2/l;->k:Lz0/C0;

    .line 61
    .line 62
    sget-object p1, Lbi/y;->a:Lbi/y;

    .line 63
    .line 64
    iput-object p1, p0, LZ2/l;->l:Ljava/lang/Object;

    .line 65
    .line 66
    invoke-static {}, LNj/u0;->c()LNj/t0;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p1, p0, LZ2/l;->m:LNj/t0;

    .line 71
    .line 72
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iput-object p1, p0, LZ2/l;->n:LQj/y0;

    .line 77
    .line 78
    return-void
.end method

.method public static j(LZ2/l;Landroid/content/Context;LX2/p;Lgi/c;)Ljava/lang/Object;
    .locals 20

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
    move-object/from16 v3, p3

    .line 8
    .line 9
    const-string v4, "No app widget info for "

    .line 10
    .line 11
    instance-of v5, v3, LZ2/m;

    .line 12
    .line 13
    if-eqz v5, :cond_0

    .line 14
    .line 15
    move-object v5, v3

    .line 16
    check-cast v5, LZ2/m;

    .line 17
    .line 18
    iget v6, v5, LZ2/m;->f:I

    .line 19
    .line 20
    const/high16 v7, -0x80000000

    .line 21
    .line 22
    and-int v8, v6, v7

    .line 23
    .line 24
    if-eqz v8, :cond_0

    .line 25
    .line 26
    sub-int/2addr v6, v7

    .line 27
    iput v6, v5, LZ2/m;->f:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance v5, LZ2/m;

    .line 31
    .line 32
    invoke-direct {v5, v0, v3}, LZ2/m;-><init>(LZ2/l;Lgi/c;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget-object v3, v5, LZ2/m;->d:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v7, v5, LZ2/m;->f:I

    .line 40
    .line 41
    const/4 v8, 0x5

    .line 42
    const/4 v9, 0x4

    .line 43
    const/4 v10, 0x3

    .line 44
    const/4 v11, 0x1

    .line 45
    const/4 v12, 0x2

    .line 46
    if-eqz v7, :cond_4

    .line 47
    .line 48
    if-eq v7, v11, :cond_3

    .line 49
    .line 50
    if-eq v7, v12, :cond_2

    .line 51
    .line 52
    if-eq v7, v10, :cond_2

    .line 53
    .line 54
    if-eq v7, v9, :cond_2

    .line 55
    .line 56
    if-eq v7, v8, :cond_1

    .line 57
    .line 58
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_1
    iget-object v0, v5, LZ2/m;->a:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Ljava/lang/Throwable;

    .line 69
    .line 70
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto/16 :goto_7

    .line 74
    .line 75
    :cond_2
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    goto/16 :goto_5

    .line 79
    .line 80
    :cond_3
    iget-object v0, v5, LZ2/m;->c:LX2/p;

    .line 81
    .line 82
    iget-object v1, v5, LZ2/m;->b:Landroid/content/Context;

    .line 83
    .line 84
    iget-object v2, v5, LZ2/m;->a:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v2, LZ2/l;

    .line 87
    .line 88
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :goto_1
    move-object v13, v1

    .line 92
    goto :goto_2

    .line 93
    :cond_4
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    invoke-static {v2}, LZ2/w0;->b(LX2/k;)Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    if-eqz v3, :cond_5

    .line 101
    .line 102
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 103
    .line 104
    return-object v0

    .line 105
    :cond_5
    const-string v3, "null cannot be cast to non-null type androidx.glance.appwidget.RemoteViewsRoot"

    .line 106
    .line 107
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    move-object v3, v2

    .line 111
    check-cast v3, LZ2/a1;

    .line 112
    .line 113
    sget-object v3, LZ2/z0;->g:LZ2/z0$a;

    .line 114
    .line 115
    iget-object v7, v0, LZ2/l;->f:LZ2/i;

    .line 116
    .line 117
    iget v7, v7, LZ2/i;->a:I

    .line 118
    .line 119
    iput-object v0, v5, LZ2/m;->a:Ljava/lang/Object;

    .line 120
    .line 121
    iput-object v1, v5, LZ2/m;->b:Landroid/content/Context;

    .line 122
    .line 123
    iput-object v2, v5, LZ2/m;->c:LX2/p;

    .line 124
    .line 125
    iput v11, v5, LZ2/m;->f:I

    .line 126
    .line 127
    invoke-virtual {v3, v1, v7, v5}, LZ2/z0$a;->a(Landroid/content/Context;ILgi/c;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    if-ne v3, v6, :cond_6

    .line 132
    .line 133
    goto/16 :goto_9

    .line 134
    .line 135
    :cond_6
    move-object v13, v2

    .line 136
    move-object v2, v0

    .line 137
    move-object v0, v13

    .line 138
    goto :goto_1

    .line 139
    :goto_2
    check-cast v3, LZ2/z0;

    .line 140
    .line 141
    const-string v1, "appwidget"

    .line 142
    .line 143
    invoke-virtual {v13, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    const-string v7, "null cannot be cast to non-null type android.appwidget.AppWidgetManager"

    .line 148
    .line 149
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    check-cast v1, Landroid/appwidget/AppWidgetManager;

    .line 153
    .line 154
    :try_start_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 155
    .line 156
    .line 157
    iget-object v11, v2, LZ2/l;->f:LZ2/i;

    .line 158
    .line 159
    :try_start_1
    iget v14, v11, LZ2/i;->a:I

    .line 160
    .line 161
    invoke-virtual {v1, v14}, Landroid/appwidget/AppWidgetManager;->getAppWidgetInfo(I)Landroid/appwidget/AppWidgetProviderInfo;

    .line 162
    .line 163
    .line 164
    move-result-object v14

    .line 165
    if-eqz v14, :cond_9

    .line 166
    .line 167
    iget-object v4, v14, Landroid/appwidget/AppWidgetProviderInfo;->provider:Landroid/content/ComponentName;

    .line 168
    .line 169
    move-object v14, v0

    .line 170
    check-cast v14, LZ2/a1;

    .line 171
    .line 172
    invoke-static {v14}, LZ2/M0;->c(LZ2/a1;)V

    .line 173
    .line 174
    .line 175
    invoke-static {v0}, LZ2/M0;->f(LX2/p;)Ljava/util/LinkedHashMap;

    .line 176
    .line 177
    .line 178
    move-result-object v14

    .line 179
    iput-object v14, v2, LZ2/l;->l:Ljava/lang/Object;

    .line 180
    .line 181
    iget v14, v11, LZ2/i;->a:I

    .line 182
    .line 183
    move-object v15, v0

    .line 184
    check-cast v15, LZ2/a1;

    .line 185
    .line 186
    invoke-virtual {v3, v0}, LZ2/z0;->a(LX2/k;)I

    .line 187
    .line 188
    .line 189
    move-result v17

    .line 190
    iget-object v0, v2, LZ2/l;->e:LZ2/f0;

    .line 191
    .line 192
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    new-instance v0, LZ2/t0;

    .line 196
    .line 197
    new-instance v10, Landroid/content/ComponentName;

    .line 198
    .line 199
    const-class v8, Landroidx/glance/appwidget/action/ActionTrampolineActivity;

    .line 200
    .line 201
    invoke-direct {v10, v13, v8}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 202
    .line 203
    .line 204
    new-instance v8, Landroid/content/ComponentName;

    .line 205
    .line 206
    const-class v9, Landroidx/glance/appwidget/action/InvisibleActionTrampolineActivity;

    .line 207
    .line 208
    invoke-direct {v8, v13, v9}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 209
    .line 210
    .line 211
    new-instance v9, Landroid/content/ComponentName;

    .line 212
    .line 213
    const-class v12, Landroidx/glance/appwidget/action/ActionCallbackBroadcastReceiver;

    .line 214
    .line 215
    invoke-direct {v9, v13, v12}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 216
    .line 217
    .line 218
    new-instance v12, Landroid/content/ComponentName;

    .line 219
    .line 220
    const-class v7, Landroidx/glance/appwidget/GlanceRemoteViewsService;

    .line 221
    .line 222
    invoke-direct {v12, v13, v7}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 223
    .line 224
    .line 225
    invoke-direct {v0, v10, v8, v9, v12}, LZ2/t0;-><init>(Landroid/content/ComponentName;Landroid/content/ComponentName;Landroid/content/ComponentName;Landroid/content/ComponentName;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 226
    .line 227
    .line 228
    move-object/from16 v19, v0

    .line 229
    .line 230
    move-object/from16 v16, v3

    .line 231
    .line 232
    move-object/from16 v18, v4

    .line 233
    .line 234
    :try_start_2
    invoke-static/range {v13 .. v19}, LZ2/d1;->f(Landroid/content/Context;ILZ2/a1;LZ2/z0;ILandroid/content/ComponentName;LZ2/t0;)Landroid/widget/RemoteViews;

    .line 235
    .line 236
    .line 237
    move-result-object v0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 238
    move-object/from16 v3, v16

    .line 239
    .line 240
    :try_start_3
    iget-boolean v4, v2, LZ2/l;->i:Z

    .line 241
    .line 242
    if-eqz v4, :cond_7

    .line 243
    .line 244
    iget v4, v11, LZ2/i;->a:I

    .line 245
    .line 246
    invoke-virtual {v1, v4, v0}, Landroid/appwidget/AppWidgetManager;->updateAppWidget(ILandroid/widget/RemoteViews;)V

    .line 247
    .line 248
    .line 249
    goto :goto_4

    .line 250
    :catchall_0
    move-exception v0

    .line 251
    goto :goto_6

    .line 252
    :catch_0
    :goto_3
    const/4 v1, 0x0

    .line 253
    goto/16 :goto_8

    .line 254
    .line 255
    :cond_7
    :goto_4
    iget-object v1, v2, LZ2/l;->n:LQj/y0;

    .line 256
    .line 257
    invoke-virtual {v1, v0}, LQj/y0;->setValue(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 258
    .line 259
    .line 260
    const/4 v1, 0x0

    .line 261
    iput-object v1, v5, LZ2/m;->a:Ljava/lang/Object;

    .line 262
    .line 263
    iput-object v1, v5, LZ2/m;->b:Landroid/content/Context;

    .line 264
    .line 265
    iput-object v1, v5, LZ2/m;->c:LX2/p;

    .line 266
    .line 267
    const/4 v0, 0x2

    .line 268
    iput v0, v5, LZ2/m;->f:I

    .line 269
    .line 270
    invoke-virtual {v3, v5}, LZ2/z0;->b(LZ2/m;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    if-ne v0, v6, :cond_8

    .line 275
    .line 276
    goto :goto_9

    .line 277
    :cond_8
    :goto_5
    invoke-static {}, LZ2/n1;->a()V

    .line 278
    .line 279
    .line 280
    goto :goto_a

    .line 281
    :catchall_1
    move-exception v0

    .line 282
    move-object/from16 v3, v16

    .line 283
    .line 284
    goto :goto_6

    .line 285
    :catch_1
    move-object/from16 v3, v16

    .line 286
    .line 287
    goto :goto_3

    .line 288
    :cond_9
    :try_start_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 289
    .line 290
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    iget v1, v11, LZ2/i;->a:I

    .line 294
    .line 295
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 296
    .line 297
    .line 298
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 303
    .line 304
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    throw v1
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 312
    :goto_6
    :try_start_5
    iget-boolean v1, v2, LZ2/l;->i:Z

    .line 313
    .line 314
    if-eqz v1, :cond_a

    .line 315
    .line 316
    iget-object v1, v2, LZ2/l;->f:LZ2/i;

    .line 317
    .line 318
    iget v4, v1, LZ2/i;->a:I

    .line 319
    .line 320
    iget-object v2, v2, LZ2/l;->e:LZ2/f0;

    .line 321
    .line 322
    invoke-virtual {v2, v13, v1, v4, v0}, LZ2/f0;->d(Landroid/content/Context;LX2/r;ILjava/lang/Throwable;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 323
    .line 324
    .line 325
    const/4 v1, 0x0

    .line 326
    iput-object v1, v5, LZ2/m;->a:Ljava/lang/Object;

    .line 327
    .line 328
    iput-object v1, v5, LZ2/m;->b:Landroid/content/Context;

    .line 329
    .line 330
    iput-object v1, v5, LZ2/m;->c:LX2/p;

    .line 331
    .line 332
    const/4 v1, 0x4

    .line 333
    iput v1, v5, LZ2/m;->f:I

    .line 334
    .line 335
    invoke-virtual {v3, v5}, LZ2/z0;->b(LZ2/m;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    if-ne v0, v6, :cond_8

    .line 340
    .line 341
    goto :goto_9

    .line 342
    :cond_a
    :try_start_6
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 343
    :catchall_2
    move-exception v0

    .line 344
    iput-object v0, v5, LZ2/m;->a:Ljava/lang/Object;

    .line 345
    .line 346
    const/4 v1, 0x0

    .line 347
    iput-object v1, v5, LZ2/m;->b:Landroid/content/Context;

    .line 348
    .line 349
    iput-object v1, v5, LZ2/m;->c:LX2/p;

    .line 350
    .line 351
    const/4 v1, 0x5

    .line 352
    iput v1, v5, LZ2/m;->f:I

    .line 353
    .line 354
    invoke-virtual {v3, v5}, LZ2/z0;->b(LZ2/m;)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    if-ne v1, v6, :cond_b

    .line 359
    .line 360
    goto :goto_9

    .line 361
    :cond_b
    :goto_7
    invoke-static {}, LZ2/n1;->a()V

    .line 362
    .line 363
    .line 364
    throw v0

    .line 365
    :goto_8
    iput-object v1, v5, LZ2/m;->a:Ljava/lang/Object;

    .line 366
    .line 367
    iput-object v1, v5, LZ2/m;->b:Landroid/content/Context;

    .line 368
    .line 369
    iput-object v1, v5, LZ2/m;->c:LX2/p;

    .line 370
    .line 371
    const/4 v0, 0x3

    .line 372
    iput v0, v5, LZ2/m;->f:I

    .line 373
    .line 374
    invoke-virtual {v3, v5}, LZ2/z0;->b(LZ2/m;)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    if-ne v0, v6, :cond_8

    .line 379
    .line 380
    :goto_9
    return-object v6

    .line 381
    :goto_a
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 382
    .line 383
    return-object v0
.end method

.method public static k(LZ2/l;Landroid/content/Context;Ljava/lang/Object;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p3, LZ2/n;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LZ2/n;

    .line 7
    .line 8
    iget v1, v0, LZ2/n;->d:I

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
    iput v1, v0, LZ2/n;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LZ2/n;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LZ2/n;-><init>(LZ2/l;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LZ2/n;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LZ2/n;->d:I

    .line 30
    .line 31
    const-string v3, "Cannot create a mutable snapshot of an read-only snapshot"

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    const/4 v5, 0x0

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v4, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, LZ2/n;->a:LZ2/l;

    .line 40
    .line 41
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    instance-of p3, p2, LZ2/l$c;

    .line 57
    .line 58
    if-eqz p3, :cond_7

    .line 59
    .line 60
    iget-object p2, p0, LZ2/l;->e:LZ2/f0;

    .line 61
    .line 62
    iget-object p2, p2, LZ2/f0;->b:Lk3/h;

    .line 63
    .line 64
    if-eqz p2, :cond_3

    .line 65
    .line 66
    iput-object p0, v0, LZ2/n;->a:LZ2/l;

    .line 67
    .line 68
    iput v4, v0, LZ2/n;->d:I

    .line 69
    .line 70
    iget-object p3, p0, LZ2/l;->g:Lk3/a;

    .line 71
    .line 72
    iget-object v2, p0, Lj3/j;->a:Ljava/lang/String;

    .line 73
    .line 74
    invoke-interface {p3, p1, p2, v2, v0}, Lk3/a;->a(Landroid/content/Context;Lk3/g;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p3

    .line 78
    if-ne p3, v1, :cond_4

    .line 79
    .line 80
    return-object v1

    .line 81
    :cond_3
    move-object p3, v5

    .line 82
    :cond_4
    :goto_1
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    instance-of p2, p1, LM0/b;

    .line 87
    .line 88
    if-eqz p2, :cond_5

    .line 89
    .line 90
    check-cast p1, LM0/b;

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_5
    move-object p1, v5

    .line 94
    :goto_2
    if-eqz p1, :cond_6

    .line 95
    .line 96
    invoke-virtual {p1, v5, v5}, LM0/b;->C(Loi/l;Loi/l;)LM0/b;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    if-eqz p1, :cond_6

    .line 101
    .line 102
    :try_start_0
    invoke-virtual {p1}, LM0/g;->j()LM0/g;

    .line 103
    .line 104
    .line 105
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    :try_start_1
    iget-object p0, p0, LZ2/l;->j:Lz0/C0;

    .line 107
    .line 108
    invoke-virtual {p0, p3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 112
    .line 113
    :try_start_2
    invoke-static {p2}, LM0/g;->q(LM0/g;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1}, LM0/b;->w()LM0/i;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-virtual {p0}, LM0/i;->a()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1}, LM0/b;->c()V

    .line 124
    .line 125
    .line 126
    goto/16 :goto_a

    .line 127
    .line 128
    :catchall_0
    move-exception p0

    .line 129
    goto :goto_3

    .line 130
    :catchall_1
    move-exception p0

    .line 131
    :try_start_3
    invoke-static {p2}, LM0/g;->q(LM0/g;)V

    .line 132
    .line 133
    .line 134
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 135
    :goto_3
    invoke-virtual {p1}, LM0/b;->c()V

    .line 136
    .line 137
    .line 138
    throw p0

    .line 139
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 140
    .line 141
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    throw p0

    .line 145
    :cond_7
    instance-of p1, p2, LZ2/l$b;

    .line 146
    .line 147
    if-eqz p1, :cond_a

    .line 148
    .line 149
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    instance-of p3, p1, LM0/b;

    .line 154
    .line 155
    if-eqz p3, :cond_8

    .line 156
    .line 157
    check-cast p1, LM0/b;

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_8
    move-object p1, v5

    .line 161
    :goto_4
    if-eqz p1, :cond_9

    .line 162
    .line 163
    invoke-virtual {p1, v5, v5}, LM0/b;->C(Loi/l;Loi/l;)LM0/b;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    if-eqz p1, :cond_9

    .line 168
    .line 169
    :try_start_4
    invoke-virtual {p1}, LM0/g;->j()LM0/g;

    .line 170
    .line 171
    .line 172
    move-result-object p3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 173
    :try_start_5
    check-cast p2, LZ2/l$b;

    .line 174
    .line 175
    iget-object p2, p2, LZ2/l$b;->a:Landroid/os/Bundle;

    .line 176
    .line 177
    iget-object p0, p0, LZ2/l;->k:Lz0/C0;

    .line 178
    .line 179
    invoke-virtual {p0, p2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 183
    .line 184
    :try_start_6
    invoke-static {p3}, LM0/g;->q(LM0/g;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p1}, LM0/b;->w()LM0/i;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    invoke-virtual {p0}, LM0/i;->a()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 192
    .line 193
    .line 194
    invoke-virtual {p1}, LM0/b;->c()V

    .line 195
    .line 196
    .line 197
    goto/16 :goto_a

    .line 198
    .line 199
    :catchall_2
    move-exception p0

    .line 200
    goto :goto_5

    .line 201
    :catchall_3
    move-exception p0

    .line 202
    :try_start_7
    invoke-static {p3}, LM0/g;->q(LM0/g;)V

    .line 203
    .line 204
    .line 205
    throw p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 206
    :goto_5
    invoke-virtual {p1}, LM0/b;->c()V

    .line 207
    .line 208
    .line 209
    throw p0

    .line 210
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 211
    .line 212
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw p0

    .line 216
    :cond_a
    instance-of p1, p2, LZ2/l$a;

    .line 217
    .line 218
    if-eqz p1, :cond_f

    .line 219
    .line 220
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    instance-of p3, p1, LM0/b;

    .line 225
    .line 226
    if-eqz p3, :cond_b

    .line 227
    .line 228
    check-cast p1, LM0/b;

    .line 229
    .line 230
    goto :goto_6

    .line 231
    :cond_b
    move-object p1, v5

    .line 232
    :goto_6
    if-eqz p1, :cond_e

    .line 233
    .line 234
    invoke-virtual {p1, v5, v5}, LM0/b;->C(Loi/l;Loi/l;)LM0/b;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    if-eqz p1, :cond_e

    .line 239
    .line 240
    :try_start_8
    invoke-virtual {p1}, LM0/g;->j()LM0/g;

    .line 241
    .line 242
    .line 243
    move-result-object p3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 244
    :try_start_9
    iget-object v0, p0, LZ2/l;->l:Ljava/lang/Object;

    .line 245
    .line 246
    move-object v1, p2

    .line 247
    check-cast v1, LZ2/l$a;

    .line 248
    .line 249
    iget-object v1, v1, LZ2/l$a;->a:Ljava/lang/String;

    .line 250
    .line 251
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    check-cast v0, Ljava/util/List;

    .line 256
    .line 257
    if-eqz v0, :cond_d

    .line 258
    .line 259
    check-cast v0, Ljava/lang/Iterable;

    .line 260
    .line 261
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 266
    .line 267
    .line 268
    move-result v1

    .line 269
    if-eqz v1, :cond_c

    .line 270
    .line 271
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    check-cast v1, LY2/e;

    .line 276
    .line 277
    iget-object v1, v1, LY2/e;->b:Loi/a;

    .line 278
    .line 279
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    goto :goto_7

    .line 283
    :catchall_4
    move-exception p0

    .line 284
    goto :goto_8

    .line 285
    :cond_c
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 286
    .line 287
    :cond_d
    :try_start_a
    invoke-static {p3}, LM0/g;->q(LM0/g;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {p1}, LM0/b;->w()LM0/i;

    .line 291
    .line 292
    .line 293
    move-result-object p3

    .line 294
    invoke-virtual {p3}, LM0/i;->a()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 295
    .line 296
    .line 297
    invoke-virtual {p1}, LM0/b;->c()V

    .line 298
    .line 299
    .line 300
    if-nez v5, :cond_10

    .line 301
    .line 302
    new-instance p1, Ljava/lang/StringBuilder;

    .line 303
    .line 304
    const-string p3, "Triggering Action("

    .line 305
    .line 306
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    check-cast p2, LZ2/l$a;

    .line 310
    .line 311
    iget-object p2, p2, LZ2/l$a;->a:Ljava/lang/String;

    .line 312
    .line 313
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    const-string p2, ") for session("

    .line 317
    .line 318
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    iget-object p0, p0, Lj3/j;->a:Ljava/lang/String;

    .line 322
    .line 323
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    const-string p0, ") failed"

    .line 327
    .line 328
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object p0

    .line 335
    const-string p1, "AppWidgetSession"

    .line 336
    .line 337
    invoke-static {p1, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 338
    .line 339
    .line 340
    move-result p0

    .line 341
    invoke-static {p0}, LNj/K;->c(I)V

    .line 342
    .line 343
    .line 344
    goto :goto_a

    .line 345
    :catchall_5
    move-exception p0

    .line 346
    goto :goto_9

    .line 347
    :goto_8
    :try_start_b
    invoke-static {p3}, LM0/g;->q(LM0/g;)V

    .line 348
    .line 349
    .line 350
    throw p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 351
    :goto_9
    invoke-virtual {p1}, LM0/b;->c()V

    .line 352
    .line 353
    .line 354
    throw p0

    .line 355
    :cond_e
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 356
    .line 357
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    throw p0

    .line 361
    :cond_f
    instance-of p0, p2, LZ2/l$d;

    .line 362
    .line 363
    if-eqz p0, :cond_11

    .line 364
    .line 365
    check-cast p2, LZ2/l$d;

    .line 366
    .line 367
    iget-object p0, p2, LZ2/l$d;->a:LNj/t0;

    .line 368
    .line 369
    invoke-virtual {p0}, LNj/x0;->isActive()Z

    .line 370
    .line 371
    .line 372
    move-result p1

    .line 373
    if-eqz p1, :cond_10

    .line 374
    .line 375
    invoke-virtual {p0}, LNj/t0;->z0()Z

    .line 376
    .line 377
    .line 378
    :cond_10
    :goto_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 379
    .line 380
    return-object p0

    .line 381
    :cond_11
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 382
    .line 383
    new-instance p1, Ljava/lang/StringBuilder;

    .line 384
    .line 385
    const-string p3, "Sent unrecognized event type "

    .line 386
    .line 387
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 391
    .line 392
    .line 393
    move-result-object p2

    .line 394
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    const-string p2, " to AppWidgetSession"

    .line 398
    .line 399
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object p1

    .line 406
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    throw p0
.end method

.method public static l(LZ2/l;Ljava/util/ArrayList;Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p2, LZ2/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LZ2/p;

    .line 7
    .line 8
    iget v1, v0, LZ2/p;->h:I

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
    iput v1, v0, LZ2/p;->h:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LZ2/p;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LZ2/p;-><init>(LZ2/l;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LZ2/p;->f:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LZ2/p;->h:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget p0, v0, LZ2/p;->e:I

    .line 37
    .line 38
    iget p1, v0, LZ2/p;->d:I

    .line 39
    .line 40
    iget-object v2, v0, LZ2/p;->c:Ljava/util/List;

    .line 41
    .line 42
    check-cast v2, Ljava/util/List;

    .line 43
    .line 44
    iget-object v4, v0, LZ2/p;->b:LZ2/l;

    .line 45
    .line 46
    iget-object v5, v0, LZ2/p;->a:LZ2/l;

    .line 47
    .line 48
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    goto/16 :goto_5

    .line 52
    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    new-instance p2, Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    :cond_3
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    if-eqz v4, :cond_4

    .line 78
    .line 79
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    instance-of v5, v4, LZ2/l$a;

    .line 84
    .line 85
    if-eqz v5, :cond_3

    .line 86
    .line 87
    invoke-virtual {p2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    new-instance v2, Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    :cond_5
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    if-eqz v4, :cond_6

    .line 105
    .line 106
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    instance-of v5, v4, LZ2/l$b;

    .line 111
    .line 112
    if-eqz v5, :cond_5

    .line 113
    .line 114
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_6
    invoke-static {v2}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, LZ2/l$b;

    .line 123
    .line 124
    if-eqz p1, :cond_7

    .line 125
    .line 126
    iget-object p1, p1, LZ2/l$b;->a:Landroid/os/Bundle;

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_7
    const/4 p1, 0x0

    .line 130
    :goto_3
    new-instance v2, LZ2/l;

    .line 131
    .line 132
    iget-object v4, p0, LZ2/l;->e:LZ2/f0;

    .line 133
    .line 134
    iget-object p0, p0, LZ2/l;->f:LZ2/i;

    .line 135
    .line 136
    invoke-direct {v2, v4, p0, p1}, LZ2/l;-><init>(LZ2/f0;LZ2/i;Landroid/os/Bundle;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 140
    .line 141
    .line 142
    move-result p0

    .line 143
    const/4 p1, 0x0

    .line 144
    move-object v4, v2

    .line 145
    move-object v5, v4

    .line 146
    move-object v2, p2

    .line 147
    :goto_4
    if-ge p1, p0, :cond_9

    .line 148
    .line 149
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    check-cast p2, LZ2/l$a;

    .line 154
    .line 155
    iput-object v5, v0, LZ2/p;->a:LZ2/l;

    .line 156
    .line 157
    iput-object v4, v0, LZ2/p;->b:LZ2/l;

    .line 158
    .line 159
    move-object v6, v2

    .line 160
    check-cast v6, Ljava/util/List;

    .line 161
    .line 162
    iput-object v6, v0, LZ2/p;->c:Ljava/util/List;

    .line 163
    .line 164
    iput p1, v0, LZ2/p;->d:I

    .line 165
    .line 166
    iput p0, v0, LZ2/p;->e:I

    .line 167
    .line 168
    iput v3, v0, LZ2/p;->h:I

    .line 169
    .line 170
    invoke-virtual {v4, p2, v0}, Lj3/j;->i(Ljava/lang/Object;Lgi/c;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object p2

    .line 174
    if-ne p2, v1, :cond_8

    .line 175
    .line 176
    return-object v1

    .line 177
    :cond_8
    :goto_5
    add-int/2addr p1, v3

    .line 178
    goto :goto_4

    .line 179
    :cond_9
    return-object v5
.end method


# virtual methods
.method public final a()LZ2/a1;
    .locals 1

    .line 1
    new-instance p0, LZ2/a1;

    .line 2
    .line 3
    const/16 v0, 0x32

    .line 4
    .line 5
    invoke-direct {p0, v0}, LZ2/a1;-><init>(I)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object p0, p0, LZ2/l;->m:LNj/t0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final c(Landroid/content/Context;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 2

    .line 1
    iget-boolean v0, p0, LZ2/l;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LZ2/l;->f:LZ2/i;

    .line 6
    .line 7
    iget v1, v0, LZ2/i;->a:I

    .line 8
    .line 9
    iget-object p0, p0, LZ2/l;->e:LZ2/f0;

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0, v1, p2}, LZ2/f0;->d(Landroid/content/Context;LX2/r;ILjava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    throw p2
.end method

.method public final d(Landroid/content/Context;LX2/p;Lj3/x$a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LZ2/l;->j(LZ2/l;Landroid/content/Context;LX2/p;Lgi/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final e(Landroid/content/Context;Ljava/lang/Object;Lj3/i;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LZ2/l;->k(LZ2/l;Landroid/content/Context;Ljava/lang/Object;Lgi/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final f(Landroid/content/Context;)LH0/h;
    .locals 2

    .line 1
    new-instance v0, LZ2/j;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1, p0}, LZ2/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    new-instance p0, LH0/h;

    .line 8
    .line 9
    const p1, -0x26c6865e

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {p0, p1, v0, v1}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public final h(Ljava/util/ArrayList;Lj3/o;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LZ2/l;->l(LZ2/l;Ljava/util/ArrayList;Lgi/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final m(Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p1, LZ2/q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LZ2/q;

    .line 7
    .line 8
    iget v1, v0, LZ2/q;->d:I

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
    iput v1, v0, LZ2/q;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LZ2/q;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LZ2/q;-><init>(LZ2/l;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LZ2/q;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LZ2/q;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LZ2/q;->a:LZ2/l$d;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance p1, LZ2/l$d;

    .line 54
    .line 55
    iget-object v2, p0, LZ2/l;->m:LNj/t0;

    .line 56
    .line 57
    new-instance v4, LNj/t0;

    .line 58
    .line 59
    invoke-direct {v4, v2}, LNj/t0;-><init>(LNj/r0;)V

    .line 60
    .line 61
    .line 62
    invoke-direct {p1, v4}, LZ2/l$d;-><init>(LNj/t0;)V

    .line 63
    .line 64
    .line 65
    iput-object p1, v0, LZ2/q;->a:LZ2/l$d;

    .line 66
    .line 67
    iput v3, v0, LZ2/q;->d:I

    .line 68
    .line 69
    invoke-virtual {p0, p1, v0}, Lj3/j;->i(Ljava/lang/Object;Lgi/c;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    if-ne p0, v1, :cond_3

    .line 74
    .line 75
    return-object v1

    .line 76
    :cond_3
    move-object p0, p1

    .line 77
    :goto_1
    iget-object p0, p0, LZ2/l$d;->a:LNj/t0;

    .line 78
    .line 79
    return-object p0
.end method
