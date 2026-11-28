.class public Lcom/auraudio/music/ui/fragment/Q0$j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/Q0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "j"
.end annotation


# instance fields
.field public a:J

.field public b:Ljava/lang/String;

.field public final synthetic c:Lcom/auraudio/music/ui/fragment/Q0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/Q0;JLjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-wide p2, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->a:J

    .line 7
    .line 8
    iput-object p4, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->b:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    iget-wide v2, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->a:J

    .line 4
    .line 5
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V

    .line 6
    .line 7
    .line 8
    new-instance v2, Ljava/net/URL;

    .line 9
    .line 10
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->b:Ljava/lang/String;

    .line 11
    .line 12
    invoke-direct {v2, v3}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 20
    .line 21
    new-instance v4, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v5, "*****link url===="

    .line 27
    .line 28
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v5, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->b:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const/16 v3, 0x7d0

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2, v3}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 49
    .line 50
    .line 51
    new-instance v3, Ljava/io/BufferedReader;

    .line 52
    .line 53
    new-instance v4, Ljava/io/InputStreamReader;

    .line 54
    .line 55
    invoke-virtual {v2}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-direct {v4, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 60
    .line 61
    .line 62
    invoke-direct {v3, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    const-string v2, ""

    .line 66
    .line 67
    move-object v4, v2

    .line 68
    :goto_0
    :try_start_1
    invoke-virtual {v3}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    if-eqz v5, :cond_0

    .line 73
    .line 74
    new-instance v6, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    goto :goto_0

    .line 90
    :cond_0
    const-string v3, "DSP Info"

    .line 91
    .line 92
    invoke-static {v3, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    if-nez v2, :cond_6

    .line 100
    .line 101
    new-instance v2, Lcom/google/gson/Gson;

    .line 102
    .line 103
    invoke-direct {v2}, Lcom/google/gson/Gson;-><init>()V

    .line 104
    .line 105
    .line 106
    new-instance v3, Lcom/auraudio/music/ui/fragment/Q0$j$a;

    .line 107
    .line 108
    invoke-direct {v3, p0}, Lcom/auraudio/music/ui/fragment/Q0$j$a;-><init>(Lcom/auraudio/music/ui/fragment/Q0$j;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-virtual {v2, v4, v3}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    check-cast v2, Lcom/auraudio/music/tools/DspPluginInfo;

    .line 120
    .line 121
    const-string v3, "1"

    .line 122
    .line 123
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginInfo;->getResult()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    if-eqz v3, :cond_5

    .line 132
    .line 133
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginInfo;->getData()Ljava/util/List;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    if-nez v3, :cond_1

    .line 142
    .line 143
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 144
    .line 145
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/Q0;->H1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/os/Handler;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    new-instance v3, Lcom/auraudio/music/ui/fragment/Q0$k;

    .line 150
    .line 151
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 152
    .line 153
    const/4 v5, 0x2

    .line 154
    invoke-direct {v3, v4, v5, v1}, Lcom/auraudio/music/ui/fragment/Q0$k;-><init>(Lcom/auraudio/music/ui/fragment/Q0;ILjava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 158
    .line 159
    .line 160
    goto/16 :goto_2

    .line 161
    .line 162
    :cond_1
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 163
    .line 164
    invoke-static {v3, v2}, Lcom/auraudio/music/ui/fragment/Q0;->E1(Lcom/auraudio/music/ui/fragment/Q0;Ljava/util/List;)Ljava/util/List;

    .line 165
    .line 166
    .line 167
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->b:Ljava/lang/String;

    .line 168
    .line 169
    const-string v4, "findPluginList_v3.0"

    .line 170
    .line 171
    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 172
    .line 173
    .line 174
    move-result v3

    .line 175
    if-eqz v3, :cond_3

    .line 176
    .line 177
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    iget-object v3, v3, Lcom/hiby/music/sdk/util/DspUtil;->showNameList:Ljava/util/List;

    .line 182
    .line 183
    invoke-interface {v3}, Ljava/util/List;->clear()V

    .line 184
    .line 185
    .line 186
    const/4 v3, 0x0

    .line 187
    :goto_1
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 188
    .line 189
    .line 190
    move-result v4

    .line 191
    if-ge v3, v4, :cond_4

    .line 192
    .line 193
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 194
    .line 195
    invoke-static {v4}, Lcom/auraudio/music/ui/fragment/Q0;->C1(Lcom/auraudio/music/ui/fragment/Q0;)Ljava/util/List;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    if-eqz v4, :cond_2

    .line 200
    .line 201
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 202
    .line 203
    invoke-static {v4}, Lcom/auraudio/music/ui/fragment/Q0;->C1(Lcom/auraudio/music/ui/fragment/Q0;)Ljava/util/List;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 208
    .line 209
    .line 210
    move-result v4

    .line 211
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 212
    .line 213
    .line 214
    move-result v5

    .line 215
    if-ne v4, v5, :cond_2

    .line 216
    .line 217
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 218
    .line 219
    invoke-static {v4}, Lcom/auraudio/music/ui/fragment/Q0;->C1(Lcom/auraudio/music/ui/fragment/Q0;)Ljava/util/List;

    .line 220
    .line 221
    .line 222
    move-result-object v4

    .line 223
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    check-cast v4, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 228
    .line 229
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v5

    .line 233
    check-cast v5, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 234
    .line 235
    invoke-virtual {v5}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getDescribes()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    invoke-virtual {v4, v5}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setDescribes(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 243
    .line 244
    .line 245
    move-result-object v4

    .line 246
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v5

    .line 250
    check-cast v5, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 251
    .line 252
    invoke-virtual {v5}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v5

    .line 256
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v6

    .line 260
    check-cast v6, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 261
    .line 262
    invoke-virtual {v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getDescribes()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v6

    .line 266
    iget-object v7, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 267
    .line 268
    invoke-static {v7}, Lcom/auraudio/music/ui/fragment/Q0;->B1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/content/Context;

    .line 269
    .line 270
    .line 271
    move-result-object v7

    .line 272
    invoke-virtual {v4, v5, v6, v7}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 273
    .line 274
    .line 275
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 276
    .line 277
    .line 278
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v4

    .line 282
    check-cast v4, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 283
    .line 284
    invoke-virtual {v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v4

    .line 288
    invoke-static {v4}, Lcom/hiby/music/sdk/util/DspUtil;->addShowNameList(Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    :cond_2
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 292
    .line 293
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v5

    .line 297
    check-cast v5, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 298
    .line 299
    invoke-virtual {v5}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v6

    .line 307
    check-cast v6, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 308
    .line 309
    invoke-virtual {v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v6

    .line 313
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v7

    .line 317
    check-cast v7, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 318
    .line 319
    invoke-virtual {v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getDescribes()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v7

    .line 323
    invoke-virtual {v4, v5, v6, v7}, Lcom/auraudio/music/ui/fragment/Q0;->T1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    add-int/lit8 v3, v3, 0x1

    .line 327
    .line 328
    goto/16 :goto_1

    .line 329
    .line 330
    :cond_3
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 331
    .line 332
    invoke-static {v3, v2}, Lcom/auraudio/music/ui/fragment/Q0;->E1(Lcom/auraudio/music/ui/fragment/Q0;Ljava/util/List;)Ljava/util/List;

    .line 333
    .line 334
    .line 335
    :cond_4
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 336
    .line 337
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/Q0;->H1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/os/Handler;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    new-instance v3, Lcom/auraudio/music/ui/fragment/Q0$k;

    .line 342
    .line 343
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 344
    .line 345
    const/4 v5, 0x3

    .line 346
    invoke-direct {v3, v4, v5, v1}, Lcom/auraudio/music/ui/fragment/Q0$k;-><init>(Lcom/auraudio/music/ui/fragment/Q0;ILjava/lang/String;)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 350
    .line 351
    .line 352
    goto :goto_2

    .line 353
    :cond_5
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 354
    .line 355
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/Q0;->H1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/os/Handler;

    .line 356
    .line 357
    .line 358
    move-result-object v2

    .line 359
    new-instance v3, Lcom/auraudio/music/ui/fragment/Q0$k;

    .line 360
    .line 361
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 362
    .line 363
    invoke-direct {v3, v4, v0, v1}, Lcom/auraudio/music/ui/fragment/Q0$k;-><init>(Lcom/auraudio/music/ui/fragment/Q0;ILjava/lang/String;)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_1
    .catch Ljava/net/MalformedURLException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    .line 367
    .line 368
    .line 369
    goto :goto_2

    .line 370
    :catch_0
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 371
    .line 372
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/Q0;->H1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/os/Handler;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    new-instance v3, Lcom/auraudio/music/ui/fragment/Q0$k;

    .line 377
    .line 378
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 379
    .line 380
    invoke-direct {v3, v4, v0, v1}, Lcom/auraudio/music/ui/fragment/Q0$k;-><init>(Lcom/auraudio/music/ui/fragment/Q0;ILjava/lang/String;)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 384
    .line 385
    .line 386
    goto :goto_2

    .line 387
    :catch_1
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 388
    .line 389
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/Q0;->H1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/os/Handler;

    .line 390
    .line 391
    .line 392
    move-result-object v2

    .line 393
    new-instance v3, Lcom/auraudio/music/ui/fragment/Q0$k;

    .line 394
    .line 395
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 396
    .line 397
    invoke-direct {v3, v4, v0, v1}, Lcom/auraudio/music/ui/fragment/Q0$k;-><init>(Lcom/auraudio/music/ui/fragment/Q0;ILjava/lang/String;)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 401
    .line 402
    .line 403
    goto :goto_2

    .line 404
    :catch_2
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 405
    .line 406
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/Q0;->H1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/os/Handler;

    .line 407
    .line 408
    .line 409
    move-result-object v2

    .line 410
    new-instance v3, Lcom/auraudio/music/ui/fragment/Q0$k;

    .line 411
    .line 412
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/Q0$j;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 413
    .line 414
    invoke-direct {v3, v4, v0, v1}, Lcom/auraudio/music/ui/fragment/Q0$k;-><init>(Lcom/auraudio/music/ui/fragment/Q0;ILjava/lang/String;)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 418
    .line 419
    .line 420
    :cond_6
    :goto_2
    return-void
.end method
