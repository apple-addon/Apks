.class public abstract Lcom/maxmpz/audioplayer/common/BaseActivity;
.super Lcom/maxmpz/widget/app/BasePowerWidgetActivity;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# static fields
.field public static final a:Lׅ/bx;

.field public static final b:Lׅ/bx;


# instance fields
.field public C:Lcom/maxmpz/widget/StateBus;

.field public O:I

.field public c:Z

.field public o:Lcom/maxmpz/widget/StateBus;

.field public О:I

.field public final С:Landroid/os/Handler;

.field public о:Lcom/maxmpz/widget/MsgBus;

.field public с:Z


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lׅ/bx;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x4

    .line 5
    const-class v3, Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, v3}, Lׅ/bx;-><init>(ZILjava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/maxmpz/audioplayer/common/BaseActivity;->a:Lׅ/bx;

    .line 11
    .line 12
    new-instance v0, Lׅ/bx;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2, v3}, Lׅ/bx;-><init>(ZILjava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/maxmpz/audioplayer/common/BaseActivity;->b:Lׅ/bx;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->о:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->o:Lcom/maxmpz/widget/StateBus;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->C:Lcom/maxmpz/widget/StateBus;

    .line 13
    .line 14
    new-instance v0, Landroid/os/Handler;

    .line 15
    .line 16
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 24
    .line 25
    return-void
.end method

.method public static X(Landroid/content/Context;Lׅ/h31;)V
    .locals 14

    .line 1
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    const v2, 0x7f0d015b

    .line 6
    .line 7
    .line 8
    const-string v3, "BaseActivity"

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance p1, Ljava/lang/Exception;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/lang/Exception;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v0, "FAIL !act"

    .line 18
    .line 19
    invoke-static {v3, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 20
    .line 21
    .line 22
    invoke-static {p0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v9, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    const v6, 0x7f0d03e6

    .line 30
    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    iget-boolean v0, p1, Lׅ/h31;->y:Z

    .line 38
    .line 39
    iget-object v4, p1, Lׅ/h31;->x:Landroid/net/Uri;

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    const/16 v0, 0x4e22

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/16 v0, 0x4e23

    .line 47
    .line 48
    :goto_0
    iget-object v5, p1, Lׅ/h31;->А:Ljava/lang/String;

    .line 49
    .line 50
    const/4 v6, 0x0

    .line 51
    :try_start_0
    iget-boolean p1, p1, Lׅ/h31;->В:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    const-string v7, "android.provider.extra.INITIAL_URI"

    .line 54
    .line 55
    const/16 v8, 0x1a

    .line 56
    .line 57
    if-nez p1, :cond_d

    .line 58
    .line 59
    :try_start_1
    sget-boolean p1, Lׅ/p31;->О:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    .line 61
    const-string v9, "storage"

    .line 62
    .line 63
    if-eqz p1, :cond_2

    .line 64
    .line 65
    :try_start_2
    invoke-static {v5}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_2

    .line 70
    .line 71
    invoke-virtual {v1, v9}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    check-cast p0, Landroid/os/storage/StorageManager;

    .line 76
    .line 77
    invoke-virtual {p0}, Landroid/os/storage/StorageManager;->getPrimaryStorageVolume()Landroid/os/storage/StorageVolume;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-virtual {p0}, Landroid/os/storage/StorageVolume;->createOpenDocumentTreeIntent()Landroid/content/Intent;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-virtual {v1, p0, v0}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :catchall_0
    move-exception v0

    .line 90
    move-object p0, v0

    .line 91
    goto/16 :goto_4

    .line 92
    .line 93
    :cond_2
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 94
    .line 95
    const/16 v10, 0x18

    .line 96
    .line 97
    if-lt p1, v10, :cond_d

    .line 98
    .line 99
    invoke-static {v5}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_d

    .line 104
    .line 105
    invoke-virtual {v1, v9}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    check-cast p1, Landroid/os/storage/StorageManager;

    .line 110
    .line 111
    invoke-static {v5}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 112
    .line 113
    .line 114
    move-result v9

    .line 115
    const/4 v10, 0x0

    .line 116
    if-eqz v9, :cond_5

    .line 117
    .line 118
    invoke-static {v5}, Lׅ/vp0;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v9

    .line 122
    invoke-virtual {p1}, Landroid/os/storage/StorageManager;->getStorageVolumes()Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object v11

    .line 126
    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 127
    .line 128
    .line 129
    move-result-object v11

    .line 130
    :cond_3
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 131
    .line 132
    .line 133
    move-result v12

    .line 134
    if-eqz v12, :cond_4

    .line 135
    .line 136
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v12

    .line 140
    invoke-static {v12}, Lׅ/jc;->x(Ljava/lang/Object;)Landroid/os/storage/StorageVolume;

    .line 141
    .line 142
    .line 143
    move-result-object v12

    .line 144
    invoke-virtual {v12}, Landroid/os/storage/StorageVolume;->getUuid()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v13

    .line 148
    invoke-virtual {v9, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v13

    .line 152
    if-nez v13, :cond_6

    .line 153
    .line 154
    invoke-virtual {v12}, Landroid/os/storage/StorageVolume;->isPrimary()Z

    .line 155
    .line 156
    .line 157
    move-result v13

    .line 158
    if-eqz v13, :cond_3

    .line 159
    .line 160
    const-string v13, "primary"

    .line 161
    .line 162
    invoke-virtual {v13, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v13

    .line 166
    if-eqz v13, :cond_3

    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_4
    move-object v12, v10

    .line 170
    goto :goto_1

    .line 171
    :cond_5
    new-instance v9, Ljava/io/File;

    .line 172
    .line 173
    invoke-direct {v9, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p1, v9}, Landroid/os/storage/StorageManager;->getStorageVolume(Ljava/io/File;)Landroid/os/storage/StorageVolume;

    .line 177
    .line 178
    .line 179
    move-result-object v12

    .line 180
    :cond_6
    :goto_1
    if-nez v12, :cond_7

    .line 181
    .line 182
    new-instance v9, Ljava/lang/StringBuilder;

    .line 183
    .line 184
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 185
    .line 186
    .line 187
    const-string v11, "FAIL using primary path="

    .line 188
    .line 189
    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v9

    .line 199
    invoke-static {v1, v9, v6}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 200
    .line 201
    .line 202
    move-result-object v9

    .line 203
    invoke-virtual {v9}, Landroid/widget/Toast;->show()V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1}, Landroid/os/storage/StorageManager;->getPrimaryStorageVolume()Landroid/os/storage/StorageVolume;

    .line 207
    .line 208
    .line 209
    move-result-object v12

    .line 210
    :cond_7
    if-eqz v12, :cond_c

    .line 211
    .line 212
    sget-boolean p1, Lׅ/p31;->О:Z

    .line 213
    .line 214
    if-eqz p1, :cond_8

    .line 215
    .line 216
    invoke-virtual {v12}, Landroid/os/storage/StorageVolume;->createOpenDocumentTreeIntent()Landroid/content/Intent;

    .line 217
    .line 218
    .line 219
    move-result-object v10

    .line 220
    goto :goto_2

    .line 221
    :cond_8
    invoke-static {p0}, Lׅ/jp;->y(Landroid/content/Context;)Z

    .line 222
    .line 223
    .line 224
    move-result p0

    .line 225
    if-eqz p0, :cond_9

    .line 226
    .line 227
    goto :goto_2

    .line 228
    :cond_9
    invoke-virtual {v12, v10}, Landroid/os/storage/StorageVolume;->createAccessIntent(Ljava/lang/String;)Landroid/content/Intent;

    .line 229
    .line 230
    .line 231
    move-result-object v10

    .line 232
    :goto_2
    if-eqz v10, :cond_b

    .line 233
    .line 234
    if-eqz v4, :cond_a

    .line 235
    .line 236
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 237
    .line 238
    if-lt p0, v8, :cond_a

    .line 239
    .line 240
    invoke-virtual {v10, v7, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 241
    .line 242
    .line 243
    :cond_a
    invoke-virtual {v1, v10, v0}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 244
    .line 245
    .line 246
    return-void

    .line 247
    :cond_b
    new-instance p0, Ljava/lang/StringBuilder;

    .line 248
    .line 249
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 250
    .line 251
    .line 252
    const-string p1, "openAndroidPermissionDialog FAILED access intent for path="

    .line 253
    .line 254
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    const-string p1, " volume="

    .line 261
    .line 262
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {p0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object p0

    .line 272
    invoke-static {v3, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 273
    .line 274
    .line 275
    goto :goto_3

    .line 276
    :cond_c
    new-instance p0, Ljava/lang/StringBuilder;

    .line 277
    .line 278
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 279
    .line 280
    .line 281
    const-string p1, "FAIL !volume path="

    .line 282
    .line 283
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object p0

    .line 293
    invoke-static {v1, p0, v6}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 294
    .line 295
    .line 296
    move-result-object p0

    .line 297
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 298
    .line 299
    .line 300
    :cond_d
    :goto_3
    new-instance p0, Landroid/content/Intent;

    .line 301
    .line 302
    const-string p1, "android.intent.action.OPEN_DOCUMENT_TREE"

    .line 303
    .line 304
    invoke-direct {p0, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    const-string p1, "android.content.extra.SHOW_ADVANCED"

    .line 308
    .line 309
    const/4 v5, 0x1

    .line 310
    invoke-virtual {p0, p1, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 311
    .line 312
    .line 313
    if-eqz v4, :cond_e

    .line 314
    .line 315
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 316
    .line 317
    if-lt p1, v8, :cond_e

    .line 318
    .line 319
    invoke-virtual {p0, v7, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 320
    .line 321
    .line 322
    :cond_e
    invoke-virtual {v1, p0, v0}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 323
    .line 324
    .line 325
    return-void

    .line 326
    :goto_4
    const-string p1, ""

    .line 327
    .line 328
    invoke-static {v3, p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 329
    .line 330
    .line 331
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object p0

    .line 335
    invoke-static {v1, p0, v6}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 336
    .line 337
    .line 338
    move-result-object p0

    .line 339
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 340
    .line 341
    .line 342
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    const/4 v7, 0x0

    .line 347
    const/4 v8, 0x0

    .line 348
    const/4 v4, 0x0

    .line 349
    const v5, 0x7f0d03e6

    .line 350
    .line 351
    .line 352
    const/4 v6, 0x0

    .line 353
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    return-void
.end method

.method public static askForWriteAccess(Landroid/app/Activity;Lׅ/h31;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p1, Lׅ/h31;->A:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p1, Lׅ/h31;->х:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_9

    .line 20
    .line 21
    :cond_0
    iget-boolean v3, p1, Lׅ/h31;->B:Z

    .line 22
    .line 23
    if-eqz v3, :cond_9

    .line 24
    .line 25
    const v3, 0x7f01011a

    .line 26
    .line 27
    .line 28
    invoke-static {p0, v3}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    new-instance v4, Landroid/text/SpannableStringBuilder;

    .line 33
    .line 34
    invoke-direct {v4}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-nez v5, :cond_1

    .line 42
    .line 43
    invoke-static {p0, v3}, Lcom/maxmpz/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-static {v4, v1, v3}, Lcom/maxmpz/utils/AUtils;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-object v1, p1, Lׅ/h31;->А:Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    const-string v3, "\n\n"

    .line 57
    .line 58
    if-nez v1, :cond_4

    .line 59
    .line 60
    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-lez v1, :cond_2

    .line 65
    .line 66
    invoke-virtual {v4, v3}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 67
    .line 68
    .line 69
    :cond_2
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 70
    .line 71
    const/16 v5, 0x18

    .line 72
    .line 73
    if-lt v1, v5, :cond_3

    .line 74
    .line 75
    const v1, 0x7f080281

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_3
    const v1, 0x7f080280

    .line 80
    .line 81
    .line 82
    :goto_0
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v4, v1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 87
    .line 88
    .line 89
    :cond_4
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-nez v1, :cond_6

    .line 94
    .line 95
    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-lez v1, :cond_5

    .line 100
    .line 101
    invoke-virtual {v4, v3}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 102
    .line 103
    .line 104
    :cond_5
    invoke-virtual {v4, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 105
    .line 106
    .line 107
    :cond_6
    iget-object v1, p1, Lׅ/h31;->Х:Ljava/lang/String;

    .line 108
    .line 109
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    const v3, 0x7f0802c5

    .line 114
    .line 115
    .line 116
    if-eqz v2, :cond_7

    .line 117
    .line 118
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    :cond_7
    iget-object v2, p1, Lׅ/h31;->X:Ljava/lang/String;

    .line 123
    .line 124
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 125
    .line 126
    .line 127
    move-result v5

    .line 128
    if-eqz v5, :cond_8

    .line 129
    .line 130
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    :cond_8
    new-instance v3, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 135
    .line 136
    check-cast p0, Lׅ/m81;

    .line 137
    .line 138
    invoke-direct {v3, p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v3, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-virtual {p0, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    const/4 v1, 0x1

    .line 150
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPreferVerticalButtons(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    new-instance v1, Lׅ/z2;

    .line 155
    .line 156
    const/4 v3, 0x2

    .line 157
    invoke-direct {v1, v0, v3, p1}, Lׅ/z2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p0, v2, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 165
    .line 166
    .line 167
    return-void

    .line 168
    :cond_9
    invoke-static {v0, p1}, Lcom/maxmpz/audioplayer/common/BaseActivity;->X(Landroid/content/Context;Lׅ/h31;)V

    .line 169
    .line 170
    .line 171
    return-void
.end method

.method public static askToCreateFile(Landroid/app/Activity;Lׅ/kp;)V
    .locals 6
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lׅ/kp;->В:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    .line 10
    .line 11
    const-string v1, "android.intent.action.CREATE_DOCUMENT"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "android.intent.category.OPENABLE"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    iget-object v1, p1, Lׅ/kp;->B:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    const-string v1, "android.intent.extra.TITLE"

    .line 27
    .line 28
    iget-object p1, p1, Lׅ/kp;->В:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    const/16 p1, 0x4e2a

    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    move-object p1, v0

    .line 41
    const-string v0, "BaseActivity"

    .line 42
    .line 43
    const-string v1, ""

    .line 44
    .line 45
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    const/4 v0, 0x0

    .line 53
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 58
    .line 59
    .line 60
    :cond_0
    const p1, 0x7f0d015b

    .line 61
    .line 62
    .line 63
    invoke-static {p0, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->fileDialogResTag(Landroid/app/Activity;)I

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    const/4 v4, 0x0

    .line 72
    const/4 v5, 0x0

    .line 73
    const/4 v1, 0x0

    .line 74
    const v2, 0x7f0d03e8

    .line 75
    .line 76
    .line 77
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public static askToOpenFile(Landroid/app/Activity;Lׅ/dz0;)Z
    .locals 7
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .line 1
    const-string v1, ""

    .line 2
    .line 3
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    .line 4
    .line 5
    const-string v2, "android.intent.action.OPEN_DOCUMENT"

    .line 6
    .line 7
    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "android.intent.category.OPENABLE"

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    iget-object p1, p1, Lׅ/dz0;->В:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    const-string p1, "android.intent.extra.TITLE"

    .line 21
    .line 22
    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 23
    .line 24
    .line 25
    const/16 p1, 0x4e2b

    .line 26
    .line 27
    invoke-virtual {p0, v0, p1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    move-object p1, v0

    .line 34
    const-string v0, "BaseActivity"

    .line 35
    .line 36
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 49
    .line 50
    .line 51
    const p1, 0x7f0d015b

    .line 52
    .line 53
    .line 54
    invoke-static {p0, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->fileDialogResTag(Landroid/app/Activity;)I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    const/4 v5, 0x0

    .line 63
    const/4 v6, 0x0

    .line 64
    const/4 v2, 0x0

    .line 65
    const v3, 0x7f0d03ea

    .line 66
    .line 67
    .line 68
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    return v0
.end method

.method public static closeActivities(Z)V
    .locals 5

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    sget-object v0, Lcom/maxmpz/audioplayer/common/BaseActivity;->b:Lׅ/bx;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Lcom/maxmpz/audioplayer/common/BaseActivity;->a:Lׅ/bx;

    .line 7
    .line 8
    :goto_0
    monitor-enter v0

    .line 9
    :try_start_0
    iget v1, v0, Lׅ/bx;->A:I

    .line 10
    .line 11
    add-int/lit8 v1, v1, -0x1

    .line 12
    .line 13
    :goto_1
    if-ltz v1, :cond_3

    .line 14
    .line 15
    iget-object v2, v0, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v2, [Ljava/lang/ref/WeakReference;

    .line 18
    .line 19
    aget-object v2, v2, v1

    .line 20
    .line 21
    if-eqz v2, :cond_2

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Landroid/app/Activity;

    .line 28
    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-nez v3, :cond_2

    .line 36
    .line 37
    if-nez p0, :cond_1

    .line 38
    .line 39
    instance-of v3, v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    if-nez v3, :cond_2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :catchall_0
    move-exception p0

    .line 45
    goto :goto_4

    .line 46
    :cond_1
    :goto_2
    :try_start_1
    invoke-virtual {v2}, Landroid/app/Activity;->finish()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 47
    .line 48
    .line 49
    goto :goto_3

    .line 50
    :catchall_1
    move-exception v2

    .line 51
    :try_start_2
    const-string v3, "BaseActivity"

    .line 52
    .line 53
    const-string v4, ""

    .line 54
    .line 55
    invoke-static {v3, v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 56
    .line 57
    .line 58
    :cond_2
    :goto_3
    add-int/lit8 v1, v1, -0x1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    monitor-exit v0

    .line 62
    return-void

    .line 63
    :goto_4
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 64
    throw p0
.end method

.method public static fileDialogResTag(Landroid/app/Activity;)I
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public static getLastStartedActivity()Landroid/app/Activity;
    .locals 4

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/common/BaseActivity;->b:Lׅ/bx;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, v0, Lׅ/bx;->A:I

    .line 5
    .line 6
    add-int/lit8 v1, v1, -0x1

    .line 7
    .line 8
    :goto_0
    if-ltz v1, :cond_1

    .line 9
    .line 10
    iget-object v2, v0, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v2, [Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    aget-object v2, v2, v1

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Landroid/app/Activity;

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    monitor-exit v0

    .line 33
    return-object v2

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-virtual {v0, v1}, Lׅ/bx;->х(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    add-int/lit8 v1, v1, -0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    monitor-exit v0

    .line 43
    const/4 v0, 0x0

    .line 44
    return-object v0

    .line 45
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw v1
.end method

.method public static getLastStartedNonTempActivity()Landroid/app/Activity;
    .locals 4

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/common/BaseActivity;->a:Lׅ/bx;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, v0, Lׅ/bx;->A:I

    .line 5
    .line 6
    add-int/lit8 v1, v1, -0x1

    .line 7
    .line 8
    :goto_0
    if-ltz v1, :cond_1

    .line 9
    .line 10
    iget-object v2, v0, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v2, [Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    aget-object v2, v2, v1

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Landroid/app/Activity;

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {v2}, Landroid/app/Activity;->isDestroyed()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-nez v3, :cond_0

    .line 37
    .line 38
    monitor-exit v0

    .line 39
    return-object v2

    .line 40
    :catchall_0
    move-exception v1

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    invoke-virtual {v0, v1}, Lׅ/bx;->х(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    add-int/lit8 v1, v1, -0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    monitor-exit v0

    .line 49
    const/4 v0, 0x0

    .line 50
    return-object v0

    .line 51
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    throw v1
.end method

.method public static getLastStartedNonTempOrTempActivity()Landroid/app/Activity;
    .locals 1

    .line 1
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedActivity()Landroid/app/Activity;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public static handleOnActivityResultForPermission(Landroid/app/Activity;IILandroid/content/Intent;Z)V
    .locals 16

    move-object/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v2, p3

    const/4 v3, -0x1

    const/16 v4, 0x4e2b

    const/16 v5, 0x4e2a

    const/16 v6, 0x4e23

    const/16 v7, 0x4e22

    const v8, 0x7f0d015b

    move/from16 v9, p2

    if-ne v9, v3, :cond_7

    const/4 v3, 0x0

    if-eq v1, v7, :cond_0

    if-ne v1, v6, :cond_1

    :cond_0
    move-object v9, v0

    move-object v4, v3

    goto :goto_1

    :cond_1
    if-ne v1, v5, :cond_3

    .line 2
    invoke-static {v0, v8}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    move-result-object v9

    .line 3
    invoke-static {v0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->fileDialogResTag(Landroid/app/Activity;)I

    move-result v12

    if-eqz v2, :cond_2

    .line 4
    invoke-virtual {v2}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v3

    :cond_2
    move-object v14, v3

    const/4 v10, 0x0

    const v11, 0x7f0d03e8

    const/4 v13, 0x0

    .line 5
    invoke-interface/range {v9 .. v14}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    return-void

    :cond_3
    if-ne v1, v4, :cond_a

    move-object v9, v0

    .line 6
    invoke-static {v9, v8}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    move-result-object v0

    move-object v4, v3

    .line 7
    invoke-static {v9}, Lcom/maxmpz/audioplayer/common/BaseActivity;->fileDialogResTag(Landroid/app/Activity;)I

    move-result v3

    if-eqz v2, :cond_4

    .line 8
    invoke-virtual {v2}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v1

    move-object v5, v1

    goto :goto_0

    :cond_4
    move-object v5, v4

    :goto_0
    const/4 v1, 0x0

    const v2, 0x7f0d03ea

    const/4 v4, 0x0

    .line 9
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    return-void

    .line 10
    :goto_1
    :try_start_0
    invoke-virtual {v2}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v15

    if-ne v1, v7, :cond_5

    .line 11
    invoke-virtual {v9}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    invoke-virtual {v2}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v1

    const/4 v3, 0x3

    invoke-virtual {v0, v1, v3}, Landroid/content/ContentResolver;->takePersistableUriPermission(Landroid/net/Uri;I)V

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_3

    .line 12
    :cond_5
    :goto_2
    sget v0, Lׅ/fk1;->Х:I

    add-int/lit8 v0, v0, 0x1

    sput v0, Lׅ/fk1;->Х:I

    .line 13
    invoke-static {v9, v8}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    move-result-object v10

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v11, 0x0

    const v12, 0x7f0d0043

    invoke-interface/range {v10 .. v15}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    if-nez p4, :cond_a

    .line 14
    instance-of v0, v9, Lcom/maxmpz/audioplayer/common/BaseActivity;

    const/16 v1, 0x7d0

    const v3, 0x7f080034

    if-eqz v0, :cond_6

    .line 15
    invoke-virtual {v9, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x0

    .line 16
    invoke-static {v9, v3, v0, v4, v1}, Lׅ/iz1;->A(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;I)V

    return-void

    .line 17
    :cond_6
    invoke-static {v9, v3, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    .line 18
    :goto_3
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "data="

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "BaseActivity"

    invoke-static {v2, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void

    :cond_7
    move-object v9, v0

    if-eq v1, v7, :cond_a

    if-ne v1, v6, :cond_8

    goto :goto_4

    :cond_8
    if-ne v1, v5, :cond_9

    .line 19
    invoke-static {v9, v8}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    move-result-object v3

    .line 20
    invoke-static {v9}, Lcom/maxmpz/audioplayer/common/BaseActivity;->fileDialogResTag(Landroid/app/Activity;)I

    move-result v6

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v4, 0x0

    const v5, 0x7f0d03e8

    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    return-void

    :cond_9
    if-ne v1, v4, :cond_a

    .line 21
    invoke-static {v9, v8}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    move-result-object v0

    .line 22
    invoke-static {v9}, Lcom/maxmpz/audioplayer/common/BaseActivity;->fileDialogResTag(Landroid/app/Activity;)I

    move-result v12

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v10, 0x0

    const v11, 0x7f0d03ea

    move-object v9, v0

    invoke-interface/range {v9 .. v14}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    :cond_a
    :goto_4
    return-void
.end method

.method public static hasStartedNonTempActivity(Ljava/lang/Class;)Z
    .locals 5

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/common/BaseActivity;->a:Lׅ/bx;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, v0, Lׅ/bx;->A:I

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    sub-int/2addr v1, v2

    .line 8
    :goto_0
    if-ltz v1, :cond_2

    .line 9
    .line 10
    iget-object v3, v0, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v3, [Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    aget-object v3, v3, v1

    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Landroid/app/Activity;

    .line 23
    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    invoke-virtual {v3}, Landroid/app/Activity;->isFinishing()Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-nez v4, :cond_0

    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {p0, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    monitor-exit v0

    .line 43
    return v2

    .line 44
    :catchall_0
    move-exception p0

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    invoke-virtual {v0, v1}, Lׅ/bx;->х(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    :cond_1
    add-int/lit8 v1, v1, -0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    monitor-exit v0

    .line 53
    const/4 p0, 0x0

    .line 54
    return p0

    .line 55
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    throw p0
.end method

.method public static registerLastStartedActivity(Landroid/app/Activity;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/common/BaseActivity;->b:Lׅ/bx;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {v0, p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->Х(Lׅ/bx;Landroid/app/Activity;)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    monitor-exit v0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw p0
.end method

.method public static registerLastStartedNonTempActivity(Landroid/app/Activity;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/common/BaseActivity;->a:Lׅ/bx;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {v0, p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->Х(Lׅ/bx;Landroid/app/Activity;)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    monitor-exit v0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw p0
.end method

.method public static setMediaControllerAsNeeded(Landroid/app/Activity;Lcom/maxmpz/widget/StateBus;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getMediaController()Landroid/media/session/MediaController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0d0315

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v1}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lׅ/qs0;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/qs0;->В:Lׅ/ls0;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p1, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p1, Lׅ/ul0;

    .line 24
    .line 25
    iget-object p1, p1, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, Landroid/support/v4/media/session/B;

    .line 28
    .line 29
    iget-object p1, p1, Landroid/support/v4/media/session/B;->В:Landroid/media/session/MediaController;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object p1, v1

    .line 33
    :goto_0
    if-eq v0, p1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setMediaController(Landroid/media/session/MediaController;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    if-eqz p1, :cond_2

    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    invoke-virtual {p0, v1}, Landroid/app/Activity;->setMediaController(Landroid/media/session/MediaController;)V

    .line 42
    .line 43
    .line 44
    const/4 p1, 0x3

    .line 45
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setVolumeControlStream(I)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public static Х(Lׅ/bx;Landroid/app/Activity;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/bx;->A:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    :goto_0
    if-ltz v0, :cond_3

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, [Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    aget-object v1, v1, v0

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroid/app/Activity;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    if-eq v1, p1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    :cond_0
    invoke-virtual {p0, v0}, Lׅ/bx;->х(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {p0, v0}, Lׅ/bx;->х(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    :cond_2
    :goto_1
    add-int/lit8 v0, v0, -0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_3
    return-void
.end method


# virtual methods
.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    :try_start_0
    invoke-super {p0, p1}, Landroid/app/Activity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return p1

    .line 6
    :catch_0
    move-exception p1

    .line 7
    goto :goto_0

    .line 8
    :catch_1
    move-exception p1

    .line 9
    goto :goto_0

    .line 10
    :catch_2
    move-exception p1

    .line 11
    :goto_0
    const-string v0, "BaseActivity"

    .line 12
    .line 13
    const-string v1, ""

    .line 14
    .line 15
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method public getGuiHandler()Landroid/os/Handler;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 2
    .line 3
    return-object v0
.end method

.method public handleOnActivityResultForPermission(IILandroid/content/Intent;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/common/BaseActivity;->handleOnActivityResultForPermission(Landroid/app/Activity;IILandroid/content/Intent;Z)V

    return-void
.end method

.method public ignoreNextActivityResultForPermission(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->O:I

    .line 2
    .line 3
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget v1, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->O:I

    .line 5
    .line 6
    if-eq v1, p1, :cond_0

    .line 7
    .line 8
    invoke-static {p0, p1, p2, p3, v0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->handleOnActivityResultForPermission(Landroid/app/Activity;IILandroid/content/Intent;Z)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iput v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->O:I

    .line 13
    .line 14
    :goto_0
    invoke-super {p0, p1, p2, p3}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->c:Z

    .line 3
    .line 4
    invoke-super {p0}, Landroid/app/Activity;->onAttachedToWindow()V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0d015d

    .line 8
    .line 9
    .line 10
    invoke-static {p0, v0}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iput-object v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->C:Lcom/maxmpz/widget/StateBus;

    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onBackPressed()V
    .locals 3

    .line 1
    :try_start_0
    invoke-super {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onBackPressed()V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    move-exception v0

    .line 6
    const-string v1, "BaseActivity"

    .line 7
    .line 8
    const-string v2, ""

    .line 9
    .line 10
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d008e

    .line 2
    .line 3
    .line 4
    if-eq p2, p1, :cond_2

    .line 5
    .line 6
    const p1, 0x7f0d0090

    .line 7
    .line 8
    .line 9
    if-eq p2, p1, :cond_2

    .line 10
    .line 11
    const p1, 0x7f0d0092

    .line 12
    .line 13
    .line 14
    if-ne p2, p1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const p1, 0x7f0d0091

    .line 18
    .line 19
    .line 20
    if-ne p2, p1, :cond_1

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setMediaController(Landroid/media/session/MediaController;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void

    .line 27
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->o:Lcom/maxmpz/widget/StateBus;

    .line 28
    .line 29
    invoke-static {p0, p1}, Lcom/maxmpz/audioplayer/common/BaseActivity;->setMediaControllerAsNeeded(Landroid/app/Activity;Lcom/maxmpz/widget/StateBus;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->x()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->recreate()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0d0033

    .line 6
    .line 7
    .line 8
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->o:Lcom/maxmpz/widget/StateBus;

    .line 13
    .line 14
    invoke-interface {v1}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->о:Lcom/maxmpz/widget/MsgBus;

    .line 19
    .line 20
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lׅ/sv1;

    .line 28
    .line 29
    iget v0, v0, Lׅ/sv1;->x:I

    .line 30
    .line 31
    iput v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->О:I

    .line 32
    .line 33
    sget-object v0, Lׅ/q20;->О:Lׅ/mt1;

    .line 34
    .line 35
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->A:Lׅ/l2;

    .line 41
    .line 42
    iget v2, v0, Lׅ/l2;->A:I

    .line 43
    .line 44
    add-int/2addr v2, v1

    .line 45
    iput v2, v0, Lׅ/l2;->A:I

    .line 46
    .line 47
    if-ne v2, v1, :cond_0

    .line 48
    .line 49
    iget-object v0, v0, Lׅ/l2;->В:Landroid/app/Activity;

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const/16 v2, 0x80

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Landroid/view/Window;->addFlags(I)V

    .line 58
    .line 59
    .line 60
    :cond_0
    sget-object v0, Lׅ/q20;->p:Lׅ/mt1;

    .line 61
    .line 62
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 63
    .line 64
    if-eqz v0, :cond_1

    .line 65
    .line 66
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const/16 v2, 0x400

    .line 71
    .line 72
    invoke-virtual {v0, v2}, Landroid/view/Window;->addFlags(I)V

    .line 73
    .line 74
    .line 75
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 76
    .line 77
    const/16 v2, 0x1c

    .line 78
    .line 79
    if-lt v0, v2, :cond_2

    .line 80
    .line 81
    const/16 v2, 0x23

    .line 82
    .line 83
    if-ge v0, v2, :cond_2

    .line 84
    .line 85
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {v0, v1}, Lׅ/l;->A(Landroid/view/WindowManager$LayoutParams;I)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 98
    .line 99
    const/16 v1, 0x1e

    .line 100
    .line 101
    if-lt v0, v1, :cond_2

    .line 102
    .line 103
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    const/4 v1, 0x3

    .line 112
    invoke-static {v0, v1}, Lׅ/l;->A(Landroid/view/WindowManager$LayoutParams;I)V

    .line 113
    .line 114
    .line 115
    :cond_2
    :goto_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 116
    .line 117
    const/16 v1, 0x1d

    .line 118
    .line 119
    if-lt v0, v1, :cond_3

    .line 120
    .line 121
    sget-object v0, Lׅ/q20;->o0:Lׅ/mt1;

    .line 122
    .line 123
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 124
    .line 125
    if-eqz v0, :cond_3

    .line 126
    .line 127
    invoke-static {p0}, Lׅ/i2;->r(Landroid/app/Activity;)V

    .line 128
    .line 129
    .line 130
    :cond_3
    invoke-super {p0, p1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onCreate(Landroid/os/Bundle;)V

    .line 131
    .line 132
    .line 133
    return-void
.end method

.method public onDestroy()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setMediaController(Landroid/media/session/MediaController;)V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->о:Lcom/maxmpz/widget/MsgBus;

    .line 6
    .line 7
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    .line 10
    invoke-super {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onDestroy()V

    .line 11
    .line 12
    .line 13
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    .line 15
    const/16 v1, 0x19

    .line 16
    .line 17
    if-gt v0, v1, :cond_0

    .line 18
    .line 19
    new-instance v0, Lׅ/kc;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-direct {v0, p0, v1}, Lׅ/kc;-><init>(Lcom/maxmpz/audioplayer/common/BaseActivity;I)V

    .line 23
    .line 24
    .line 25
    const-wide/16 v1, 0x20

    .line 26
    .line 27
    iget-object v3, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 28
    .line 29
    invoke-virtual {v3, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->c:Z

    .line 3
    .line 4
    invoke-super {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onDetachedFromWindow()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 9

    .line 1
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x54

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    const p1, 0x7f0d015d

    .line 11
    .line 12
    .line 13
    invoke-static {p0, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v8, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    const v5, 0x7f0d004f

    .line 21
    .line 22
    .line 23
    const/4 v6, 0x0

    .line 24
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return v2

    .line 28
    :cond_0
    const/16 v0, 0x18

    .line 29
    .line 30
    if-eq p1, v0, :cond_1

    .line 31
    .line 32
    const/16 v0, 0x19

    .line 33
    .line 34
    if-ne p1, v0, :cond_2

    .line 35
    .line 36
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->C:Lcom/maxmpz/widget/StateBus;

    .line 37
    .line 38
    invoke-static {p0, p1, p2, v0}, Lׅ/lz1;->A(Landroid/app/Activity;ILandroid/view/KeyEvent;Lcom/maxmpz/widget/StateBus;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    return v2

    .line 45
    :cond_2
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    return p1
.end method

.method public onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    const/16 v0, 0x18

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x19

    .line 6
    .line 7
    if-ne p1, v0, :cond_1

    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->C:Lcom/maxmpz/widget/StateBus;

    .line 10
    .line 11
    invoke-static {p0, p1, p2, v0}, Lׅ/lz1;->A(Landroid/app/Activity;ILandroid/view/KeyEvent;Lcom/maxmpz/widget/StateBus;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_1
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onKeyUp(ILandroid/view/KeyEvent;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1
.end method

.method public onResume()V
    .locals 4

    .line 1
    :try_start_0
    invoke-super {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onResume()V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    goto :goto_1

    .line 5
    :catch_0
    move-exception v0

    .line 6
    const-string v1, "BaseActivity"

    .line 7
    .line 8
    const-string v2, ""

    .line 9
    .line 10
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 11
    .line 12
    .line 13
    :try_start_1
    const-class v0, Landroid/app/Activity;

    .line 14
    .line 15
    const-string v3, "mCalled"

    .line 16
    .line 17
    invoke-virtual {v0, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v3, 0x1

    .line 22
    invoke-virtual {v0, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 23
    .line 24
    .line 25
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-virtual {v0, p0, v3}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/NoSuchFieldException; {:try_start_1 .. :try_end_1} :catch_1

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :catch_1
    move-exception v0

    .line 32
    goto :goto_0

    .line 33
    :catch_2
    move-exception v0

    .line 34
    goto :goto_0

    .line 35
    :catch_3
    move-exception v0

    .line 36
    :goto_0
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 37
    .line 38
    .line 39
    :goto_1
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->x()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    new-instance v0, Lׅ/kc;

    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    invoke-direct {v0, p0, v1}, Lׅ/kc;-><init>(Lcom/maxmpz/audioplayer/common/BaseActivity;I)V

    .line 55
    .line 56
    .line 57
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 58
    .line 59
    const/16 v2, 0x22

    .line 60
    .line 61
    if-ne v1, v2, :cond_0

    .line 62
    .line 63
    sget-boolean v1, Lׅ/p31;->В:Z

    .line 64
    .line 65
    if-eqz v1, :cond_1

    .line 66
    .line 67
    const-wide/16 v1, 0x1f4

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_0
    sget-boolean v1, Lׅ/p31;->В:Z

    .line 71
    .line 72
    :cond_1
    const-wide/16 v1, 0x0

    .line 73
    .line 74
    :goto_2
    iget-object v3, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 75
    .line 76
    invoke-virtual {v3, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 77
    .line 78
    .line 79
    :cond_2
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->registerLastStartedActivity(Landroid/app/Activity;)V

    .line 5
    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->с:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->registerLastStartedNonTempActivity(Landroid/app/Activity;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->o:Lcom/maxmpz/widget/StateBus;

    .line 15
    .line 16
    invoke-static {p0, v0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->setMediaControllerAsNeeded(Landroid/app/Activity;Lcom/maxmpz/widget/StateBus;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onStop()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setMediaController(Landroid/media/session/MediaController;)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onStop()V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lׅ/q20;->O:Lׅ/mt1;

    .line 9
    .line 10
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->x:Lׅ/v02;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    move-object v1, v0

    .line 19
    check-cast v1, Lׅ/sv1;

    .line 20
    .line 21
    iget-object v0, v1, Lׅ/sv1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v2, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->С:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_1

    .line 32
    .line 33
    new-instance v2, Ljava/io/File;

    .line 34
    .line 35
    iget-object v3, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->С:Ljava/lang/String;

    .line 36
    .line 37
    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_0

    .line 45
    .line 46
    invoke-virtual {v2}, Ljava/io/File;->lastModified()J

    .line 47
    .line 48
    .line 49
    move-result-wide v2

    .line 50
    iget-wide v4, v1, Lׅ/sv1;->B:J

    .line 51
    .line 52
    cmp-long v6, v2, v4

    .line 53
    .line 54
    if-eqz v6, :cond_1

    .line 55
    .line 56
    :cond_0
    const-string v2, "SkinnableThemeManager"

    .line 57
    .line 58
    const-string v3, "Reloading skin"

    .line 59
    .line 60
    invoke-static {v2, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    iget-object v2, v1, Lׅ/v02;->В:Lcom/maxmpz/audioplayer/Application;

    .line 64
    .line 65
    const v3, 0x7f0d015d

    .line 66
    .line 67
    .line 68
    invoke-static {v2, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const/4 v5, 0x0

    .line 73
    const/4 v6, 0x0

    .line 74
    const v3, 0x7f0d0059

    .line 75
    .line 76
    .line 77
    const/4 v4, 0x0

    .line 78
    move-object v9, v2

    .line 79
    move-object v2, v1

    .line 80
    move-object v1, v9

    .line 81
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    move-object v1, v2

    .line 85
    iget-object v2, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 86
    .line 87
    iget v3, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 88
    .line 89
    iget-object v4, v1, Lׅ/sv1;->у:Ljava/lang/String;

    .line 90
    .line 91
    const/4 v7, 0x0

    .line 92
    const/4 v8, 0x1

    .line 93
    const/4 v5, 0x1

    .line 94
    const/4 v6, 0x0

    .line 95
    invoke-virtual/range {v1 .. v8}, Lׅ/sv1;->H(Ljava/lang/String;ILjava/lang/String;ZZZZ)V

    .line 96
    .line 97
    .line 98
    :cond_1
    return-void
.end method

.method public onTrimMemory(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onTrimMemory(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public recreate()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->recreate()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setAsLastStartedNonTempActivity()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->с:Z

    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->Р:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->registerLastStartedNonTempActivity(Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public setContentView(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->х(I)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setOrientationFromPrefs()V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SourceLockedOrientationActivity"
        }
    .end annotation

    .line 1
    sget-object v0, Lׅ/q20;->р:Lׅ/pt1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x2

    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    const/4 v1, 0x1

    .line 17
    if-ne v0, v1, :cond_2

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 20
    .line 21
    .line 22
    :cond_2
    :goto_0
    return-void
.end method

.method public startActivity(Landroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-static {p0, p1}, Lcom/maxmpz/widget/app/В;->А(Lcom/maxmpz/widget/app/BasePowerWidgetActivity;Landroid/content/Intent;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/maxmpz/widget/app/В;->A(Landroid/app/Activity;Landroid/content/Intent;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-super {p0, p1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->startActivity(Landroid/content/Intent;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final x()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->x:Lׅ/v02;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget v1, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->О:I

    .line 6
    .line 7
    check-cast v0, Lׅ/sv1;

    .line 8
    .line 9
    iget v2, v0, Lׅ/sv1;->x:I

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->р:Landroid/content/res/Resources;

    .line 14
    .line 15
    iget-object v0, v0, Lׅ/sv1;->А:Landroid/content/res/Resources;

    .line 16
    .line 17
    if-eq v1, v0, :cond_2

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->A:Lׅ/l2;

    .line 20
    .line 21
    iget v1, v0, Lׅ/l2;->B:I

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    if-lt v1, v2, :cond_1

    .line 25
    .line 26
    iput v2, v0, Lׅ/l2;->B:I

    .line 27
    .line 28
    invoke-virtual {v0}, Lׅ/l2;->А()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return v2

    .line 32
    :cond_2
    const/4 v0, 0x0

    .line 33
    return v0
.end method
