.class public final Lׅ/jx0;
.super Lׅ/gx0;
.source "_"


# static fields
.field public static final z:Z


# instance fields
.field public j:Landroid/app/PendingIntent;

.field public k:Landroid/app/PendingIntent;

.field public l:Landroid/app/Notification$MediaStyle;

.field public m:Landroid/graphics/drawable/Icon;

.field public n:Landroid/graphics/Bitmap;

.field public q:Landroid/graphics/Bitmap;

.field public r:Z

.field public s:Lׅ/ix0;

.field public t:Landroid/app/Notification$Action;

.field public u:Landroid/app/Notification$Action;

.field public v:Landroid/app/Notification$Action;

.field public w:Landroid/app/Notification$Action;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-gt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    sput-boolean v0, Lׅ/jx0;->z:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final H(Lׅ/m22;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final K(Lׅ/m22;ZZ)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lׅ/jx0;->s:Lׅ/ix0;

    .line 3
    .line 4
    iput-object v0, p0, Lׅ/jx0;->t:Landroid/app/Notification$Action;

    .line 5
    .line 6
    iput-object v0, p0, Lׅ/jx0;->v:Landroid/app/Notification$Action;

    .line 7
    .line 8
    iput-object v0, p0, Lׅ/jx0;->u:Landroid/app/Notification$Action;

    .line 9
    .line 10
    iput-object v0, p0, Lׅ/jx0;->w:Landroid/app/Notification$Action;

    .line 11
    .line 12
    iput-object v0, p0, Lׅ/jx0;->k:Landroid/app/PendingIntent;

    .line 13
    .line 14
    iput-object v0, p0, Lׅ/gx0;->c:Landroid/app/Notification;

    .line 15
    .line 16
    invoke-super {p0, p1, p2, p3}, Lׅ/gx0;->K(Lׅ/m22;ZZ)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final O()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lׅ/gx0;->C:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iget-wide v2, p0, Lׅ/gx0;->С:J

    .line 11
    .line 12
    sub-long/2addr v0, v2

    .line 13
    const-wide/16 v2, 0x64

    .line 14
    .line 15
    cmp-long v4, v0, v2

    .line 16
    .line 17
    if-gtz v4, :cond_1

    .line 18
    .line 19
    :goto_0
    return-void

    .line 20
    :cond_1
    invoke-virtual {p0}, Lׅ/gx0;->у()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final o(Lׅ/m22;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final x()Landroid/app/Notification;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/jx0;->s:Lׅ/ix0;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final К(Lׅ/m22;ZZ)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Lׅ/jx0;->s:Lׅ/ix0;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const v5, 0x7f020165

    .line 11
    .line 12
    .line 13
    iget-object v6, v0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 14
    .line 15
    const/16 v7, 0x1f

    .line 16
    .line 17
    const/4 v9, 0x0

    .line 18
    const/16 v10, 0x18

    .line 19
    .line 20
    const/4 v11, 0x1

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    sget-boolean v3, Lׅ/p31;->А:Z

    .line 24
    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    sget-boolean v3, Lׅ/p31;->Х:Z

    .line 28
    .line 29
    if-nez v3, :cond_0

    .line 30
    .line 31
    sget-boolean v3, Lׅ/p31;->x:Z

    .line 32
    .line 33
    if-nez v3, :cond_0

    .line 34
    .line 35
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 36
    .line 37
    if-ge v3, v10, :cond_6

    .line 38
    .line 39
    :cond_0
    iput-object v4, v0, Lׅ/jx0;->s:Lׅ/ix0;

    .line 40
    .line 41
    iput-object v4, v0, Lׅ/jx0;->t:Landroid/app/Notification$Action;

    .line 42
    .line 43
    iput-object v4, v0, Lׅ/jx0;->v:Landroid/app/Notification$Action;

    .line 44
    .line 45
    iput-object v4, v0, Lׅ/jx0;->u:Landroid/app/Notification$Action;

    .line 46
    .line 47
    iput-object v4, v0, Lׅ/jx0;->w:Landroid/app/Notification$Action;

    .line 48
    .line 49
    iput-object v4, v0, Lׅ/jx0;->k:Landroid/app/PendingIntent;

    .line 50
    .line 51
    iput-object v4, v0, Lׅ/gx0;->c:Landroid/app/Notification;

    .line 52
    .line 53
    sget-object v3, Lׅ/p20;->d1:Lׅ/mt1;

    .line 54
    .line 55
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 56
    .line 57
    const/high16 v12, 0x8000000

    .line 58
    .line 59
    const/high16 v13, 0x24000000

    .line 60
    .line 61
    const-class v14, Lcom/maxmpz/audioplayer/MainActivity;

    .line 62
    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    iget-object v3, v6, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 66
    .line 67
    new-instance v15, Landroid/content/Intent;

    .line 68
    .line 69
    iget-object v8, v6, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 70
    .line 71
    invoke-direct {v15, v8, v14}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v15, v13}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    const-string v13, "com.maxmpz.audioplayer.ACTION_SHOW_CURRENT"

    .line 79
    .line 80
    invoke-virtual {v8, v13}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 85
    .line 86
    if-lt v13, v7, :cond_1

    .line 87
    .line 88
    const/high16 v13, 0x2000000

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    const/4 v13, 0x0

    .line 92
    :goto_0
    or-int/2addr v12, v13

    .line 93
    invoke-static {}, Lׅ/h0;->A()Landroid/os/Bundle;

    .line 94
    .line 95
    .line 96
    move-result-object v13

    .line 97
    invoke-static {v3, v9, v8, v12, v13}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    iput-object v3, v0, Lׅ/jx0;->k:Landroid/app/PendingIntent;

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_2
    iget-object v3, v6, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 105
    .line 106
    new-instance v8, Landroid/content/Intent;

    .line 107
    .line 108
    iget-object v15, v6, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 109
    .line 110
    invoke-direct {v8, v15, v14}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v8, v13}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    const-string v13, "com.maxmpz.audioplayer.ACTION_OPEN_MAIN"

    .line 118
    .line 119
    invoke-virtual {v8, v13}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 124
    .line 125
    if-lt v13, v7, :cond_3

    .line 126
    .line 127
    const/high16 v13, 0x2000000

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_3
    const/4 v13, 0x0

    .line 131
    :goto_1
    or-int/2addr v12, v13

    .line 132
    invoke-static {}, Lׅ/h0;->A()Landroid/os/Bundle;

    .line 133
    .line 134
    .line 135
    move-result-object v13

    .line 136
    invoke-static {v3, v9, v8, v12, v13}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    iput-object v3, v0, Lׅ/jx0;->k:Landroid/app/PendingIntent;

    .line 141
    .line 142
    :goto_2
    iput v9, v0, Lׅ/gx0;->y:I

    .line 143
    .line 144
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 145
    .line 146
    const/16 v8, 0x1a

    .line 147
    .line 148
    if-lt v3, v8, :cond_4

    .line 149
    .line 150
    new-instance v12, Lׅ/ix0;

    .line 151
    .line 152
    iget-object v13, v6, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 153
    .line 154
    const-string v14, "main-1"

    .line 155
    .line 156
    invoke-direct {v12, v13, v14}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_4
    new-instance v12, Lׅ/ix0;

    .line 161
    .line 162
    iget-object v13, v6, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 163
    .line 164
    invoke-direct {v12, v13}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;)V

    .line 165
    .line 166
    .line 167
    :goto_3
    iput-object v12, v0, Lׅ/jx0;->s:Lׅ/ix0;

    .line 168
    .line 169
    new-instance v13, Landroid/app/Notification$MediaStyle;

    .line 170
    .line 171
    invoke-direct {v13}, Landroid/app/Notification$MediaStyle;-><init>()V

    .line 172
    .line 173
    .line 174
    iput-object v13, v0, Lׅ/jx0;->l:Landroid/app/Notification$MediaStyle;

    .line 175
    .line 176
    invoke-virtual {v12, v11}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    .line 177
    .line 178
    .line 179
    move-result-object v13

    .line 180
    invoke-virtual {v13, v9}, Landroid/app/Notification$Builder;->setShowWhen(Z)Landroid/app/Notification$Builder;

    .line 181
    .line 182
    .line 183
    move-result-object v13

    .line 184
    invoke-virtual {v13, v11}, Landroid/app/Notification$Builder;->setLocalOnly(Z)Landroid/app/Notification$Builder;

    .line 185
    .line 186
    .line 187
    move-result-object v13

    .line 188
    const-string v14, "transport"

    .line 189
    .line 190
    invoke-virtual {v13, v14}, Landroid/app/Notification$Builder;->setCategory(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 191
    .line 192
    .line 193
    move-result-object v13

    .line 194
    invoke-virtual {v13, v11}, Landroid/app/Notification$Builder;->setVisibility(I)Landroid/app/Notification$Builder;

    .line 195
    .line 196
    .line 197
    move-result-object v13

    .line 198
    sget-object v14, Lׅ/p20;->f1:Lׅ/pt1;

    .line 199
    .line 200
    iget v14, v14, Lׅ/zf0;->А:I

    .line 201
    .line 202
    invoke-virtual {v13, v14}, Landroid/app/Notification$Builder;->setPriority(I)Landroid/app/Notification$Builder;

    .line 203
    .line 204
    .line 205
    move-result-object v13

    .line 206
    iget-object v14, v0, Lׅ/jx0;->k:Landroid/app/PendingIntent;

    .line 207
    .line 208
    invoke-virtual {v13, v14}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 209
    .line 210
    .line 211
    move-result-object v13

    .line 212
    iget-object v14, v0, Lׅ/jx0;->l:Landroid/app/Notification$MediaStyle;

    .line 213
    .line 214
    invoke-virtual {v13, v14}, Landroid/app/Notification$Builder;->setStyle(Landroid/app/Notification$Style;)Landroid/app/Notification$Builder;

    .line 215
    .line 216
    .line 217
    if-lt v3, v8, :cond_5

    .line 218
    .line 219
    invoke-virtual {v12, v9}, Landroid/app/Notification$Builder;->setBadgeIconType(I)Landroid/app/Notification$Builder;

    .line 220
    .line 221
    .line 222
    :cond_5
    invoke-virtual {v12, v5}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    .line 223
    .line 224
    .line 225
    const/16 v13, 0x17

    .line 226
    .line 227
    if-le v3, v13, :cond_6

    .line 228
    .line 229
    if-gt v10, v3, :cond_6

    .line 230
    .line 231
    if-ge v3, v8, :cond_6

    .line 232
    .line 233
    const/high16 v3, -0x1000000

    .line 234
    .line 235
    invoke-virtual {v12, v3}, Landroid/app/Notification$Builder;->setColor(I)Landroid/app/Notification$Builder;

    .line 236
    .line 237
    .line 238
    :cond_6
    iget-object v3, v0, Lׅ/jx0;->s:Lׅ/ix0;

    .line 239
    .line 240
    if-nez v3, :cond_7

    .line 241
    .line 242
    goto :goto_5

    .line 243
    :cond_7
    sget-object v8, Lׅ/a20;->a:Lׅ/mt1;

    .line 244
    .line 245
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 246
    .line 247
    iget-object v12, v0, Lׅ/gx0;->d:Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {v1, v12, v8}, Lׅ/m22;->К(Ljava/lang/String;Z)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v8

    .line 253
    sget-object v12, Lׅ/a20;->о:Lׅ/mt1;

    .line 254
    .line 255
    iget-boolean v12, v12, Lׅ/hh;->А:Z

    .line 256
    .line 257
    iget-object v13, v0, Lׅ/gx0;->a:Ljava/lang/String;

    .line 258
    .line 259
    invoke-virtual {v1, v13, v12}, Lׅ/m22;->у(Ljava/lang/String;Z)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v12

    .line 263
    iget-object v13, v0, Lׅ/gx0;->b:Ljava/lang/String;

    .line 264
    .line 265
    invoke-virtual {v1, v13, v9}, Lׅ/m22;->y(Ljava/lang/String;Z)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v13

    .line 269
    iget-object v14, v0, Lׅ/gx0;->H:Ljava/lang/StringBuilder;

    .line 270
    .line 271
    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    iget-wide v4, v1, Lׅ/m22;->Х:J

    .line 278
    .line 279
    const-wide/16 v16, 0x3e8

    .line 280
    .line 281
    cmp-long v18, v4, v16

    .line 282
    .line 283
    if-nez v18, :cond_8

    .line 284
    .line 285
    sget-object v4, Lׅ/a20;->b:Lׅ/mt1;

    .line 286
    .line 287
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 288
    .line 289
    if-nez v4, :cond_9

    .line 290
    .line 291
    :cond_8
    const-string v4, " - "

    .line 292
    .line 293
    invoke-virtual {v14, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    :cond_9
    iget v4, v1, Lׅ/m22;->y:I

    .line 300
    .line 301
    iget v5, v1, Lׅ/m22;->x:I

    .line 302
    .line 303
    if-ltz v4, :cond_a

    .line 304
    .line 305
    if-lez v5, :cond_a

    .line 306
    .line 307
    add-int/2addr v4, v11

    .line 308
    new-instance v13, Ljava/lang/StringBuilder;

    .line 309
    .line 310
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    const-string v4, "/"

    .line 317
    .line 318
    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v4

    .line 328
    goto :goto_4

    .line 329
    :cond_a
    const/4 v4, 0x0

    .line 330
    :goto_4
    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 331
    .line 332
    .line 333
    invoke-virtual {v3, v14}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setSubText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 337
    .line 338
    .line 339
    :goto_5
    iget-object v3, v0, Lׅ/jx0;->s:Lׅ/ix0;

    .line 340
    .line 341
    if-nez v3, :cond_b

    .line 342
    .line 343
    goto/16 :goto_15

    .line 344
    .line 345
    :cond_b
    iget-object v4, v6, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 346
    .line 347
    iget-object v5, v6, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 348
    .line 349
    invoke-static {v4}, Lׅ/s21;->b(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 350
    .line 351
    .line 352
    move-result-object v4

    .line 353
    iget-object v8, v0, Lׅ/jx0;->u:Landroid/app/Notification$Action;

    .line 354
    .line 355
    const-string v13, "NotificationHelperViaBuilder"

    .line 356
    .line 357
    const-string v14, "src"

    .line 358
    .line 359
    const-string v12, "fromNotification"

    .line 360
    .line 361
    const-string v15, "cmd"

    .line 362
    .line 363
    const-string v10, "com.maxmpz.audioplayer.API_COMMAND"

    .line 364
    .line 365
    if-nez v8, :cond_d

    .line 366
    .line 367
    new-instance v8, Landroid/content/Intent;

    .line 368
    .line 369
    invoke-direct {v8, v10}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    const/4 v9, 0x5

    .line 373
    invoke-virtual {v8, v15, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 374
    .line 375
    .line 376
    move-result-object v8

    .line 377
    invoke-virtual {v8, v4}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 378
    .line 379
    .line 380
    move-result-object v8

    .line 381
    const-string v9, "application/x.command+previous"

    .line 382
    .line 383
    invoke-virtual {v8, v9}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 384
    .line 385
    .line 386
    move-result-object v8

    .line 387
    invoke-virtual {v8, v12, v11}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 388
    .line 389
    .line 390
    move-result-object v8

    .line 391
    invoke-virtual {v8, v14, v13}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 392
    .line 393
    .line 394
    move-result-object v8

    .line 395
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 396
    .line 397
    if-lt v9, v7, :cond_c

    .line 398
    .line 399
    const/high16 v9, 0x2000000

    .line 400
    .line 401
    :goto_6
    const/4 v7, 0x0

    .line 402
    goto :goto_7

    .line 403
    :cond_c
    const/4 v9, 0x0

    .line 404
    goto :goto_6

    .line 405
    :goto_7
    invoke-static {v5, v7, v8, v9}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 406
    .line 407
    .line 408
    move-result-object v8

    .line 409
    new-instance v7, Landroid/app/Notification$Action$Builder;

    .line 410
    .line 411
    const v9, 0x7f08084e

    .line 412
    .line 413
    .line 414
    iget-object v11, v6, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 415
    .line 416
    invoke-virtual {v11, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v9

    .line 420
    const v11, 0x7f020653

    .line 421
    .line 422
    .line 423
    invoke-direct {v7, v11, v9, v8}, Landroid/app/Notification$Action$Builder;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v7}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    .line 427
    .line 428
    .line 429
    move-result-object v7

    .line 430
    iput-object v7, v0, Lׅ/jx0;->u:Landroid/app/Notification$Action;

    .line 431
    .line 432
    invoke-virtual {v3, v7}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 433
    .line 434
    .line 435
    :cond_d
    iget-object v7, v0, Lׅ/jx0;->j:Landroid/app/PendingIntent;

    .line 436
    .line 437
    if-nez v7, :cond_f

    .line 438
    .line 439
    new-instance v7, Landroid/content/Intent;

    .line 440
    .line 441
    invoke-direct {v7, v10}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 442
    .line 443
    .line 444
    const/4 v8, 0x1

    .line 445
    invoke-virtual {v7, v15, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 446
    .line 447
    .line 448
    move-result-object v7

    .line 449
    const-string v9, "keepService"

    .line 450
    .line 451
    invoke-virtual {v7, v9, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 452
    .line 453
    .line 454
    move-result-object v7

    .line 455
    invoke-virtual {v7, v4}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 456
    .line 457
    .line 458
    move-result-object v7

    .line 459
    const-string v9, "application/x.command+toggle_play_pause"

    .line 460
    .line 461
    invoke-virtual {v7, v9}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 462
    .line 463
    .line 464
    move-result-object v7

    .line 465
    invoke-virtual {v7, v12, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 466
    .line 467
    .line 468
    move-result-object v7

    .line 469
    invoke-virtual {v7, v14, v13}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 470
    .line 471
    .line 472
    move-result-object v7

    .line 473
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 474
    .line 475
    const/16 v9, 0x1f

    .line 476
    .line 477
    if-lt v8, v9, :cond_e

    .line 478
    .line 479
    const/high16 v8, 0x2000000

    .line 480
    .line 481
    :goto_8
    const/4 v9, 0x0

    .line 482
    goto :goto_9

    .line 483
    :cond_e
    const/4 v8, 0x0

    .line 484
    goto :goto_8

    .line 485
    :goto_9
    invoke-static {v5, v9, v7, v8}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 486
    .line 487
    .line 488
    move-result-object v7

    .line 489
    iput-object v7, v0, Lׅ/jx0;->j:Landroid/app/PendingIntent;

    .line 490
    .line 491
    :cond_f
    iget-object v7, v0, Lׅ/jx0;->t:Landroid/app/Notification$Action;

    .line 492
    .line 493
    if-eqz v7, :cond_10

    .line 494
    .line 495
    iget-boolean v7, v0, Lׅ/jx0;->r:Z

    .line 496
    .line 497
    if-eq v7, v2, :cond_16

    .line 498
    .line 499
    :cond_10
    iput-boolean v2, v0, Lׅ/jx0;->r:Z

    .line 500
    .line 501
    sget-boolean v7, Lׅ/jx0;->z:Z

    .line 502
    .line 503
    if-nez v7, :cond_11

    .line 504
    .line 505
    const v7, 0x7f020533

    .line 506
    .line 507
    .line 508
    goto :goto_a

    .line 509
    :cond_11
    if-eqz v2, :cond_12

    .line 510
    .line 511
    const v7, 0x7f020166

    .line 512
    .line 513
    .line 514
    goto :goto_a

    .line 515
    :cond_12
    const v7, 0x7f020165

    .line 516
    .line 517
    .line 518
    :goto_a
    invoke-virtual {v3, v7}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    .line 519
    .line 520
    .line 521
    iget-object v7, v0, Lׅ/jx0;->t:Landroid/app/Notification$Action;

    .line 522
    .line 523
    if-eqz v7, :cond_13

    .line 524
    .line 525
    const/4 v7, 0x1

    .line 526
    goto :goto_b

    .line 527
    :cond_13
    const/4 v7, 0x0

    .line 528
    :goto_b
    new-instance v8, Landroid/app/Notification$Action$Builder;

    .line 529
    .line 530
    if-eqz v2, :cond_14

    .line 531
    .line 532
    const v9, 0x7f020652

    .line 533
    .line 534
    .line 535
    goto :goto_c

    .line 536
    :cond_14
    const v9, 0x7f020651

    .line 537
    .line 538
    .line 539
    :goto_c
    if-eqz v2, :cond_15

    .line 540
    .line 541
    const v11, 0x7f08050d

    .line 542
    .line 543
    .line 544
    iget-object v2, v6, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 545
    .line 546
    invoke-virtual {v2, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 547
    .line 548
    .line 549
    move-result-object v2

    .line 550
    goto :goto_d

    .line 551
    :cond_15
    const v2, 0x7f0804e9

    .line 552
    .line 553
    .line 554
    iget-object v11, v6, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 555
    .line 556
    invoke-virtual {v11, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object v2

    .line 560
    :goto_d
    iget-object v11, v0, Lׅ/jx0;->j:Landroid/app/PendingIntent;

    .line 561
    .line 562
    invoke-direct {v8, v9, v2, v11}, Landroid/app/Notification$Action$Builder;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 563
    .line 564
    .line 565
    invoke-virtual {v8}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    .line 566
    .line 567
    .line 568
    move-result-object v2

    .line 569
    iput-object v2, v0, Lׅ/jx0;->t:Landroid/app/Notification$Action;

    .line 570
    .line 571
    if-nez v7, :cond_17

    .line 572
    .line 573
    invoke-virtual {v3, v2}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 574
    .line 575
    .line 576
    :cond_16
    const/4 v7, 0x0

    .line 577
    goto :goto_e

    .line 578
    :cond_17
    const/4 v7, 0x1

    .line 579
    :goto_e
    iget-object v2, v0, Lׅ/jx0;->v:Landroid/app/Notification$Action;

    .line 580
    .line 581
    const/4 v8, 0x4

    .line 582
    if-nez v2, :cond_19

    .line 583
    .line 584
    new-instance v2, Landroid/content/Intent;

    .line 585
    .line 586
    invoke-direct {v2, v10}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 587
    .line 588
    .line 589
    invoke-virtual {v2, v15, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 590
    .line 591
    .line 592
    move-result-object v2

    .line 593
    invoke-virtual {v2, v4}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 594
    .line 595
    .line 596
    move-result-object v2

    .line 597
    const-string v4, "application/x.command+next"

    .line 598
    .line 599
    invoke-virtual {v2, v4}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 600
    .line 601
    .line 602
    move-result-object v2

    .line 603
    const/4 v4, 0x1

    .line 604
    invoke-virtual {v2, v12, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 605
    .line 606
    .line 607
    move-result-object v2

    .line 608
    invoke-virtual {v2, v14, v13}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 609
    .line 610
    .line 611
    move-result-object v2

    .line 612
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 613
    .line 614
    const/16 v9, 0x1f

    .line 615
    .line 616
    if-lt v4, v9, :cond_18

    .line 617
    .line 618
    const/high16 v4, 0x2000000

    .line 619
    .line 620
    :goto_f
    const/4 v9, 0x0

    .line 621
    goto :goto_10

    .line 622
    :cond_18
    const/4 v4, 0x0

    .line 623
    goto :goto_f

    .line 624
    :goto_10
    invoke-static {v5, v9, v2, v4}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 625
    .line 626
    .line 627
    move-result-object v2

    .line 628
    new-instance v4, Landroid/app/Notification$Action$Builder;

    .line 629
    .line 630
    const v9, 0x7f080474

    .line 631
    .line 632
    .line 633
    iget-object v11, v6, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 634
    .line 635
    invoke-virtual {v11, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 636
    .line 637
    .line 638
    move-result-object v9

    .line 639
    const v11, 0x7f020650

    .line 640
    .line 641
    .line 642
    invoke-direct {v4, v11, v9, v2}, Landroid/app/Notification$Action$Builder;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 643
    .line 644
    .line 645
    invoke-virtual {v4}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    .line 646
    .line 647
    .line 648
    move-result-object v2

    .line 649
    iput-object v2, v0, Lׅ/jx0;->v:Landroid/app/Notification$Action;

    .line 650
    .line 651
    invoke-virtual {v3, v2}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 652
    .line 653
    .line 654
    :cond_19
    iget-object v2, v0, Lׅ/jx0;->w:Landroid/app/Notification$Action;

    .line 655
    .line 656
    const/4 v4, 0x3

    .line 657
    const/4 v9, 0x2

    .line 658
    if-nez v2, :cond_1c

    .line 659
    .line 660
    new-instance v2, Landroid/content/Intent;

    .line 661
    .line 662
    invoke-direct {v2, v10}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 663
    .line 664
    .line 665
    const/16 v10, 0x64

    .line 666
    .line 667
    invoke-virtual {v2, v15, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 668
    .line 669
    .line 670
    move-result-object v2

    .line 671
    iget-object v10, v6, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 672
    .line 673
    invoke-static {v10}, Lׅ/s21;->b(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 674
    .line 675
    .line 676
    move-result-object v10

    .line 677
    invoke-virtual {v2, v10}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 678
    .line 679
    .line 680
    move-result-object v2

    .line 681
    const-string v10, "application/x.command+stop"

    .line 682
    .line 683
    invoke-virtual {v2, v10}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 684
    .line 685
    .line 686
    move-result-object v2

    .line 687
    const/4 v10, 0x1

    .line 688
    invoke-virtual {v2, v12, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 689
    .line 690
    .line 691
    move-result-object v2

    .line 692
    invoke-virtual {v2, v14, v13}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 693
    .line 694
    .line 695
    move-result-object v2

    .line 696
    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 697
    .line 698
    const/16 v11, 0x1f

    .line 699
    .line 700
    if-lt v10, v11, :cond_1a

    .line 701
    .line 702
    const/high16 v10, 0x2000000

    .line 703
    .line 704
    :goto_11
    const/4 v11, 0x0

    .line 705
    goto :goto_12

    .line 706
    :cond_1a
    const/4 v10, 0x0

    .line 707
    goto :goto_11

    .line 708
    :goto_12
    invoke-static {v5, v11, v2, v10}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 709
    .line 710
    .line 711
    move-result-object v2

    .line 712
    new-instance v5, Landroid/app/Notification$Action$Builder;

    .line 713
    .line 714
    const v10, 0x7f080205

    .line 715
    .line 716
    .line 717
    iget-object v6, v6, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 718
    .line 719
    invoke-virtual {v6, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v6

    .line 723
    const v10, 0x7f02064f

    .line 724
    .line 725
    .line 726
    invoke-direct {v5, v10, v6, v2}, Landroid/app/Notification$Action$Builder;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 727
    .line 728
    .line 729
    invoke-virtual {v5}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    .line 730
    .line 731
    .line 732
    move-result-object v2

    .line 733
    iput-object v2, v0, Lׅ/jx0;->w:Landroid/app/Notification$Action;

    .line 734
    .line 735
    invoke-virtual {v3, v2}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 736
    .line 737
    .line 738
    iget-object v2, v0, Lׅ/jx0;->l:Landroid/app/Notification$MediaStyle;

    .line 739
    .line 740
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 741
    .line 742
    .line 743
    sget-object v5, Lׅ/p20;->h1:Lׅ/mt1;

    .line 744
    .line 745
    iget-boolean v5, v5, Lׅ/hh;->А:Z

    .line 746
    .line 747
    if-eqz v5, :cond_1b

    .line 748
    .line 749
    const/4 v10, 0x1

    .line 750
    const/4 v11, 0x0

    .line 751
    filled-new-array {v11, v10, v9}, [I

    .line 752
    .line 753
    .line 754
    move-result-object v5

    .line 755
    invoke-virtual {v2, v5}, Landroid/app/Notification$MediaStyle;->setShowActionsInCompactView([I)Landroid/app/Notification$MediaStyle;

    .line 756
    .line 757
    .line 758
    goto :goto_13

    .line 759
    :cond_1b
    const/4 v10, 0x1

    .line 760
    const/4 v11, 0x0

    .line 761
    filled-new-array {v10, v9, v4}, [I

    .line 762
    .line 763
    .line 764
    move-result-object v5

    .line 765
    invoke-virtual {v2, v5}, Landroid/app/Notification$MediaStyle;->setShowActionsInCompactView([I)Landroid/app/Notification$MediaStyle;

    .line 766
    .line 767
    .line 768
    goto :goto_13

    .line 769
    :cond_1c
    const/4 v10, 0x1

    .line 770
    const/4 v11, 0x0

    .line 771
    :goto_13
    if-eqz p2, :cond_1d

    .line 772
    .line 773
    invoke-virtual {v0}, Lׅ/gx0;->y()Landroid/app/PendingIntent;

    .line 774
    .line 775
    .line 776
    move-result-object v2

    .line 777
    invoke-virtual {v3, v2}, Landroid/app/Notification$Builder;->setDeleteIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 778
    .line 779
    .line 780
    invoke-virtual {v3, v11}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    .line 781
    .line 782
    .line 783
    goto :goto_14

    .line 784
    :cond_1d
    const/4 v12, 0x0

    .line 785
    invoke-virtual {v3, v12}, Landroid/app/Notification$Builder;->setDeleteIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 786
    .line 787
    .line 788
    invoke-virtual {v3, v10}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    .line 789
    .line 790
    .line 791
    :goto_14
    if-eqz v7, :cond_1f

    .line 792
    .line 793
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 794
    .line 795
    const/16 v5, 0x18

    .line 796
    .line 797
    if-lt v2, v5, :cond_1e

    .line 798
    .line 799
    iget-object v2, v0, Lׅ/jx0;->u:Landroid/app/Notification$Action;

    .line 800
    .line 801
    iget-object v5, v0, Lׅ/jx0;->t:Landroid/app/Notification$Action;

    .line 802
    .line 803
    iget-object v6, v0, Lׅ/jx0;->v:Landroid/app/Notification$Action;

    .line 804
    .line 805
    iget-object v7, v0, Lׅ/jx0;->w:Landroid/app/Notification$Action;

    .line 806
    .line 807
    new-array v8, v8, [Landroid/app/Notification$Action;

    .line 808
    .line 809
    const/16 v19, 0x0

    .line 810
    .line 811
    aput-object v2, v8, v19

    .line 812
    .line 813
    aput-object v5, v8, v10

    .line 814
    .line 815
    aput-object v6, v8, v9

    .line 816
    .line 817
    aput-object v7, v8, v4

    .line 818
    .line 819
    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setActions([Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 820
    .line 821
    .line 822
    goto :goto_15

    .line 823
    :cond_1e
    iget-object v2, v0, Lׅ/jx0;->u:Landroid/app/Notification$Action;

    .line 824
    .line 825
    invoke-virtual {v3, v2}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 826
    .line 827
    .line 828
    iget-object v2, v0, Lׅ/jx0;->t:Landroid/app/Notification$Action;

    .line 829
    .line 830
    invoke-virtual {v3, v2}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 831
    .line 832
    .line 833
    iget-object v2, v0, Lׅ/jx0;->v:Landroid/app/Notification$Action;

    .line 834
    .line 835
    invoke-virtual {v3, v2}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 836
    .line 837
    .line 838
    iget-object v2, v0, Lׅ/jx0;->w:Landroid/app/Notification$Action;

    .line 839
    .line 840
    invoke-virtual {v3, v2}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 841
    .line 842
    .line 843
    :cond_1f
    :goto_15
    if-nez p3, :cond_20

    .line 844
    .line 845
    const/4 v10, 0x1

    .line 846
    invoke-virtual {v0, v1, v10}, Lׅ/gx0;->Н(Lׅ/m22;Z)V

    .line 847
    .line 848
    .line 849
    :cond_20
    return-void
.end method

.method public final С()Landroid/graphics/Bitmap;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/jx0;->n:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    :try_start_0
    iget-object v1, p0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    .line 15
    const/16 v3, 0x1e

    .line 16
    .line 17
    if-lt v2, v3, :cond_0

    .line 18
    .line 19
    sget-boolean v3, Lׅ/p31;->В:Z

    .line 20
    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    const v2, 0x7f020395

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/16 v3, 0x21

    .line 28
    .line 29
    if-lt v2, v3, :cond_1

    .line 30
    .line 31
    const v2, 0x7f02031d

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const v2, 0x7f0200e2

    .line 36
    .line 37
    .line 38
    :goto_0
    invoke-static {v1, v2}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v1}, Lׅ/wg;->А(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lׅ/jx0;->n:Landroid/graphics/Bitmap;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :catchall_0
    move-exception v1

    .line 50
    const-string v2, "NotificationHelperViaBuilder"

    .line 51
    .line 52
    const-string v3, ""

    .line 53
    .line 54
    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 55
    .line 56
    .line 57
    :cond_2
    :goto_1
    if-nez v0, :cond_3

    .line 58
    .line 59
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 60
    .line 61
    const/4 v1, 0x1

    .line 62
    invoke-static {v1, v1, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iput-object v0, p0, Lׅ/jx0;->n:Landroid/graphics/Bitmap;

    .line 67
    .line 68
    :cond_3
    return-object v0
.end method

.method public final о(Lׅ/ah;Z)V
    .locals 12

    .line 1
    invoke-virtual {p1}, Lׅ/ah;->Х()Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lׅ/ah;->A()Landroid/graphics/Bitmap;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p1, v0

    .line 14
    :goto_0
    iget-object p2, p0, Lׅ/jx0;->s:Lׅ/ix0;

    .line 15
    .line 16
    if-nez p2, :cond_1

    .line 17
    .line 18
    goto/16 :goto_a

    .line 19
    .line 20
    :cond_1
    const/16 v1, 0x1a

    .line 21
    .line 22
    const-string v2, "NotificationHelperViaBuilder"

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    const-string v4, ""

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    if-nez p1, :cond_b

    .line 29
    .line 30
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 31
    .line 32
    const/16 v6, 0x17

    .line 33
    .line 34
    if-lt p1, v6, :cond_a

    .line 35
    .line 36
    sget-boolean v6, Lׅ/p31;->А:Z

    .line 37
    .line 38
    if-eqz v6, :cond_5

    .line 39
    .line 40
    if-lt p1, v1, :cond_5

    .line 41
    .line 42
    iget-object p1, p0, Lׅ/jx0;->q:Landroid/graphics/Bitmap;

    .line 43
    .line 44
    if-nez p1, :cond_4

    .line 45
    .line 46
    invoke-virtual {p0}, Lׅ/jx0;->С()Landroid/graphics/Bitmap;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    :try_start_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-le v6, v3, :cond_2

    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    invoke-static {v3, v6}, Ljava/lang/Math;->max(II)I

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    invoke-static {v3, v7}, Ljava/lang/Math;->max(II)I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    sget-object v7, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 73
    .line 74
    invoke-static {v6, v3, v7}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    new-instance v6, Landroid/graphics/Canvas;

    .line 79
    .line 80
    invoke-direct {v6, v3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 81
    .line 82
    .line 83
    const/4 v7, -0x1

    .line 84
    invoke-virtual {v6, v7}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 85
    .line 86
    .line 87
    new-instance v7, Landroid/graphics/Matrix;

    .line 88
    .line 89
    invoke-direct {v7}, Landroid/graphics/Matrix;-><init>()V

    .line 90
    .line 91
    .line 92
    new-instance v8, Landroid/graphics/Paint;

    .line 93
    .line 94
    invoke-direct {v8}, Landroid/graphics/Paint;-><init>()V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v6, p1, v7, v8}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v6, v0}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3, v5}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 104
    .line 105
    .line 106
    invoke-static {v3}, Lׅ/wg;->А(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 107
    .line 108
    .line 109
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 110
    goto :goto_1

    .line 111
    :catchall_0
    move-exception v0

    .line 112
    invoke-static {v2, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 113
    .line 114
    .line 115
    :cond_2
    :goto_1
    if-nez p1, :cond_3

    .line 116
    .line 117
    invoke-virtual {p0}, Lׅ/jx0;->С()Landroid/graphics/Bitmap;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    :cond_3
    iput-object p1, p0, Lׅ/jx0;->q:Landroid/graphics/Bitmap;

    .line 122
    .line 123
    :cond_4
    invoke-virtual {p2, p1}, Landroid/app/Notification$Builder;->setLargeIcon(Landroid/graphics/Bitmap;)Landroid/app/Notification$Builder;

    .line 124
    .line 125
    .line 126
    sget-object p1, Lׅ/p20;->g1:Lׅ/mt1;

    .line 127
    .line 128
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 129
    .line 130
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 131
    .line 132
    if-lt v0, v1, :cond_16

    .line 133
    .line 134
    invoke-static {p2, p1}, Lׅ/qf0;->Р(Landroid/app/Notification$Builder;Z)V

    .line 135
    .line 136
    .line 137
    goto/16 :goto_a

    .line 138
    .line 139
    :cond_5
    iget-object v0, p0, Lׅ/jx0;->m:Landroid/graphics/drawable/Icon;

    .line 140
    .line 141
    if-nez v0, :cond_9

    .line 142
    .line 143
    const/16 v0, 0x21

    .line 144
    .line 145
    if-lt p1, v0, :cond_6

    .line 146
    .line 147
    invoke-virtual {p0}, Lׅ/jx0;->С()Landroid/graphics/Bitmap;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-static {v0}, Landroid/graphics/drawable/Icon;->createWithBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/drawable/Icon;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    iput-object v0, p0, Lׅ/jx0;->m:Landroid/graphics/drawable/Icon;

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_6
    iget-object v2, p0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 159
    .line 160
    iget-object v2, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 161
    .line 162
    const/16 v3, 0x1e

    .line 163
    .line 164
    if-lt p1, v3, :cond_7

    .line 165
    .line 166
    sget-boolean v3, Lׅ/p31;->В:Z

    .line 167
    .line 168
    if-eqz v3, :cond_7

    .line 169
    .line 170
    const v0, 0x7f020395

    .line 171
    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_7
    if-lt p1, v0, :cond_8

    .line 175
    .line 176
    const v0, 0x7f02031d

    .line 177
    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_8
    const v0, 0x7f0200e2

    .line 181
    .line 182
    .line 183
    :goto_2
    invoke-static {v2, v0}, Landroid/graphics/drawable/Icon;->createWithResource(Landroid/content/Context;I)Landroid/graphics/drawable/Icon;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    iput-object v0, p0, Lׅ/jx0;->m:Landroid/graphics/drawable/Icon;

    .line 188
    .line 189
    :cond_9
    :goto_3
    invoke-virtual {p2, v0}, Landroid/app/Notification$Builder;->setLargeIcon(Landroid/graphics/drawable/Icon;)Landroid/app/Notification$Builder;

    .line 190
    .line 191
    .line 192
    if-lt p1, v1, :cond_16

    .line 193
    .line 194
    invoke-static {p2, v5}, Lׅ/qf0;->Р(Landroid/app/Notification$Builder;Z)V

    .line 195
    .line 196
    .line 197
    return-void

    .line 198
    :cond_a
    invoke-virtual {p0}, Lׅ/jx0;->С()Landroid/graphics/Bitmap;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    invoke-virtual {p2, p1}, Landroid/app/Notification$Builder;->setLargeIcon(Landroid/graphics/Bitmap;)Landroid/app/Notification$Builder;

    .line 203
    .line 204
    .line 205
    return-void

    .line 206
    :cond_b
    :try_start_1
    iget v6, p0, Lׅ/gx0;->x:I

    .line 207
    .line 208
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 209
    .line 210
    .line 211
    move-result v7

    .line 212
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 213
    .line 214
    .line 215
    move-result v8
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 216
    const/16 v9, 0x10

    .line 217
    .line 218
    if-lt v7, v9, :cond_c

    .line 219
    .line 220
    if-lt v8, v9, :cond_c

    .line 221
    .line 222
    const/4 v5, 0x1

    .line 223
    :cond_c
    if-eqz v5, :cond_d

    .line 224
    .line 225
    if-le v7, v6, :cond_e

    .line 226
    .line 227
    if-gt v8, v6, :cond_d

    .line 228
    .line 229
    goto :goto_4

    .line 230
    :cond_d
    if-eqz v5, :cond_f

    .line 231
    .line 232
    :cond_e
    :goto_4
    move-object v0, p1

    .line 233
    goto :goto_8

    .line 234
    :cond_f
    if-nez v5, :cond_11

    .line 235
    .line 236
    :cond_10
    :goto_5
    const/16 v5, 0x10

    .line 237
    .line 238
    const/16 v6, 0x10

    .line 239
    .line 240
    goto :goto_7

    .line 241
    :cond_11
    int-to-float v5, v7

    .line 242
    int-to-float v10, v8

    .line 243
    div-float/2addr v5, v10

    .line 244
    const/high16 v10, 0x3f000000    # 0.5f

    .line 245
    .line 246
    if-lt v7, v8, :cond_12

    .line 247
    .line 248
    int-to-float v7, v6

    .line 249
    div-float/2addr v7, v5

    .line 250
    add-float/2addr v7, v10

    .line 251
    float-to-int v5, v7

    .line 252
    goto :goto_6

    .line 253
    :cond_12
    int-to-float v7, v6

    .line 254
    mul-float v7, v7, v5

    .line 255
    .line 256
    add-float/2addr v7, v10

    .line 257
    float-to-int v5, v7

    .line 258
    move v11, v6

    .line 259
    move v6, v5

    .line 260
    move v5, v11

    .line 261
    :goto_6
    if-lt v6, v9, :cond_10

    .line 262
    .line 263
    if-ge v5, v9, :cond_13

    .line 264
    .line 265
    goto :goto_5

    .line 266
    :cond_13
    :goto_7
    if-lez v6, :cond_14

    .line 267
    .line 268
    if-lez v5, :cond_14

    .line 269
    .line 270
    :try_start_2
    invoke-static {p1, v6, v5, v3}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 271
    .line 272
    .line 273
    move-result-object p1

    .line 274
    if-eqz p1, :cond_e

    .line 275
    .line 276
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 277
    .line 278
    .line 279
    move-result v3

    .line 280
    if-lt v3, v9, :cond_14

    .line 281
    .line 282
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 283
    .line 284
    .line 285
    move-result v3
    :try_end_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 286
    if-ge v3, v9, :cond_e

    .line 287
    .line 288
    goto :goto_8

    .line 289
    :catch_0
    move-exception p1

    .line 290
    :try_start_3
    const-string v3, "NotificationHelperBase"

    .line 291
    .line 292
    invoke-static {v3, v4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 293
    .line 294
    .line 295
    :cond_14
    :goto_8
    sget-object p1, Lׅ/p20;->g1:Lׅ/mt1;

    .line 296
    .line 297
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 298
    .line 299
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 300
    .line 301
    if-lt v3, v1, :cond_15

    .line 302
    .line 303
    invoke-static {p2, p1}, Lׅ/qf0;->Р(Landroid/app/Notification$Builder;Z)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 304
    .line 305
    .line 306
    goto :goto_9

    .line 307
    :catch_1
    move-exception p1

    .line 308
    invoke-static {v2, v4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 309
    .line 310
    .line 311
    :cond_15
    :goto_9
    invoke-virtual {p2, v0}, Landroid/app/Notification$Builder;->setLargeIcon(Landroid/graphics/Bitmap;)Landroid/app/Notification$Builder;

    .line 312
    .line 313
    .line 314
    :cond_16
    :goto_a
    return-void
.end method

.method public final р(Z)V
    .locals 0

    .line 1
    return-void
.end method
