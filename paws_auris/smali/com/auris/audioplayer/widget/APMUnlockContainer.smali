.class public final Lcom/auris/audioplayer/widget/APMUnlockContainer;
.super Lcom/auris/widget/base/FastLayout;
.source "_"

# interfaces
.implements Lׅ/gm;
.implements Lcom/auris/widget/MsgBusSubscriber;


# static fields
.field public static final synthetic F:I


# instance fields
.field public D:Lcom/auris/widget/MsgBus;

.field public E:Lcom/auris/widget/base/DialogBehavior;

.field public final t:Ljava/util/regex/Matcher;

.field public final u:Ljava/util/regex/Matcher;

.field public v:Lcom/auris/widget/base/EditText;

.field public w:Lcom/auris/widget/base/EditText;

.field public z:Lcom/auris/widget/MsgBus;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auris/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const-string p1, "^[^@]+@[^@]+?\\.[^@]{2,}?$"

    .line 5
    .line 6
    const/4 p2, 0x0

    .line 7
    invoke-static {p1, p2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, ""

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->t:Ljava/util/regex/Matcher;

    .line 18
    .line 19
    const-string p1, "^\\s*(\\d{5,8})(?:-\\d+-\\w+)?\\s*$"

    .line 20
    .line 21
    invoke-static {p1, p2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->u:Ljava/util/regex/Matcher;

    .line 30
    .line 31
    sget-object p1, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 32
    .line 33
    iput-object p1, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->z:Lcom/auris/widget/MsgBus;

    .line 34
    .line 35
    iput-object p1, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->D:Lcom/auris/widget/MsgBus;

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final I0(Landroid/view/View;)I
    .locals 10

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0d043f

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-ne p1, v0, :cond_1

    .line 10
    .line 11
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    const/16 v0, 0x17

    .line 14
    .line 15
    if-lt p1, v0, :cond_0

    .line 16
    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v8, 0x0

    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    invoke-static/range {v2 .. v8}, Landroid/accounts/AccountManager;->newChooseAccountIntent(Landroid/accounts/Account;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v8, 0x0

    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x1

    .line 35
    const/4 v6, 0x0

    .line 36
    const/4 v7, 0x0

    .line 37
    invoke-static/range {v2 .. v9}, Landroid/accounts/AccountManager;->newChooseAccountIntent(Landroid/accounts/Account;Ljava/util/ArrayList;[Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-class v2, Landroid/app/Activity;

    .line 46
    .line 47
    invoke-static {v0, v2}, Lcom/auris/utils/AUtils;->P(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Landroid/app/Activity;

    .line 52
    .line 53
    if-eqz v0, :cond_14

    .line 54
    .line 55
    invoke-virtual {v0, p1, v1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 56
    .line 57
    .line 58
    goto/16 :goto_12

    .line 59
    .line 60
    :cond_1
    const v0, 0x7f0d0234

    .line 61
    .line 62
    .line 63
    if-ne p1, v0, :cond_13

    .line 64
    .line 65
    iget-object p1, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->v:Lcom/auris/widget/base/EditText;

    .line 66
    .line 67
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iget-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->t:Ljava/util/regex/Matcher;

    .line 75
    .line 76
    invoke-virtual {v0, p1}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->matches()Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    const/4 v2, 0x1

    .line 85
    const/4 v3, 0x0

    .line 86
    const v0, 0x7f020163

    .line 87
    .line 88
    .line 89
    if-nez p1, :cond_2

    .line 90
    .line 91
    const p1, 0x7f0d0239

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    check-cast p1, Landroid/widget/ImageView;

    .line 99
    .line 100
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 104
    .line 105
    .line 106
    const/4 p1, 0x0

    .line 107
    goto :goto_1

    .line 108
    :cond_2
    const/4 p1, 0x1

    .line 109
    :goto_1
    iget-object v4, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->w:Lcom/auris/widget/base/EditText;

    .line 110
    .line 111
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v4}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    invoke-virtual {p0, v4}, Lcom/auris/audioplayer/widget/APMUnlockContainer;->t1(Ljava/lang/CharSequence;)I

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    const/16 v5, 0x270f

    .line 123
    .line 124
    if-le v4, v5, :cond_3

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_3
    const p1, 0x7f0d023a

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    check-cast p1, Landroid/widget/ImageView;

    .line 135
    .line 136
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 140
    .line 141
    .line 142
    const/4 p1, 0x0

    .line 143
    :goto_2
    if-eqz p1, :cond_14

    .line 144
    .line 145
    iget-object p1, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->v:Lcom/auris/widget/base/EditText;

    .line 146
    .line 147
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    iget-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->w:Lcom/auris/widget/base/EditText;

    .line 159
    .line 160
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 172
    .line 173
    .line 174
    move-result v4

    .line 175
    sub-int/2addr v4, v2

    .line 176
    const/4 v5, 0x0

    .line 177
    const/4 v6, 0x0

    .line 178
    :goto_3
    const/16 v7, 0x20

    .line 179
    .line 180
    if-gt v5, v4, :cond_9

    .line 181
    .line 182
    if-nez v6, :cond_4

    .line 183
    .line 184
    move v8, v5

    .line 185
    goto :goto_4

    .line 186
    :cond_4
    move v8, v4

    .line 187
    :goto_4
    invoke-virtual {p1, v8}, Ljava/lang/String;->charAt(I)C

    .line 188
    .line 189
    .line 190
    move-result v8

    .line 191
    invoke-static {v8, v7}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 192
    .line 193
    .line 194
    move-result v8

    .line 195
    if-gtz v8, :cond_5

    .line 196
    .line 197
    const/4 v8, 0x1

    .line 198
    goto :goto_5

    .line 199
    :cond_5
    const/4 v8, 0x0

    .line 200
    :goto_5
    if-nez v6, :cond_7

    .line 201
    .line 202
    if-nez v8, :cond_6

    .line 203
    .line 204
    const/4 v6, 0x1

    .line 205
    goto :goto_3

    .line 206
    :cond_6
    add-int/lit8 v5, v5, 0x1

    .line 207
    .line 208
    goto :goto_3

    .line 209
    :cond_7
    if-nez v8, :cond_8

    .line 210
    .line 211
    goto :goto_6

    .line 212
    :cond_8
    add-int/lit8 v4, v4, -0x1

    .line 213
    .line 214
    goto :goto_3

    .line 215
    :cond_9
    :goto_6
    add-int/2addr v4, v2

    .line 216
    invoke-virtual {p1, v5, v4}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 225
    .line 226
    invoke-virtual {p1, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object p1

    .line 230
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 231
    .line 232
    .line 233
    move-result v4

    .line 234
    sub-int/2addr v4, v2

    .line 235
    const/4 v5, 0x0

    .line 236
    const/4 v6, 0x0

    .line 237
    :goto_7
    if-gt v5, v4, :cond_f

    .line 238
    .line 239
    if-nez v6, :cond_a

    .line 240
    .line 241
    move v8, v5

    .line 242
    goto :goto_8

    .line 243
    :cond_a
    move v8, v4

    .line 244
    :goto_8
    invoke-virtual {v0, v8}, Ljava/lang/String;->charAt(I)C

    .line 245
    .line 246
    .line 247
    move-result v8

    .line 248
    invoke-static {v8, v7}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 249
    .line 250
    .line 251
    move-result v8

    .line 252
    if-gtz v8, :cond_b

    .line 253
    .line 254
    const/4 v8, 0x1

    .line 255
    goto :goto_9

    .line 256
    :cond_b
    const/4 v8, 0x0

    .line 257
    :goto_9
    if-nez v6, :cond_d

    .line 258
    .line 259
    if-nez v8, :cond_c

    .line 260
    .line 261
    const/4 v6, 0x1

    .line 262
    goto :goto_7

    .line 263
    :cond_c
    add-int/lit8 v5, v5, 0x1

    .line 264
    .line 265
    goto :goto_7

    .line 266
    :cond_d
    if-nez v8, :cond_e

    .line 267
    .line 268
    goto :goto_a

    .line 269
    :cond_e
    add-int/lit8 v4, v4, -0x1

    .line 270
    .line 271
    goto :goto_7

    .line 272
    :cond_f
    :goto_a
    add-int/2addr v4, v2

    .line 273
    invoke-virtual {v0, v5, v4}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    sget-object v4, Lׅ/aj0;->o:Lׅ/hh;

    .line 282
    .line 283
    invoke-virtual {v4, v3}, Lׅ/ih;->у(Z)V

    .line 284
    .line 285
    .line 286
    sget-object v4, Lׅ/aj0;->О:Lׅ/ey1;

    .line 287
    .line 288
    invoke-virtual {v4, p1}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    sget-object v4, Lׅ/aj0;->K:Lׅ/aj0;

    .line 292
    .line 293
    invoke-virtual {v4, v3}, Lׅ/y40;->С(Z)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/widget/APMUnlockContainer;->t1(Ljava/lang/CharSequence;)I

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    :try_start_0
    const-class v4, Lcom/auris/audioplayer/Sync;

    .line 305
    .line 306
    monitor-enter v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 307
    :try_start_1
    const-string v5, "aRe"

    .line 308
    .line 309
    invoke-static {v5}, Lcom/auris/audioplayer/Sync;->B(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 310
    .line 311
    .line 312
    :try_start_2
    invoke-static {p1, v0, v2}, Lcom/auris/audioplayer/Sync;->native_release(Ljava/lang/Object;Ljava/lang/Object;I)I

    .line 313
    .line 314
    .line 315
    move-result p1

    .line 316
    if-eqz p1, :cond_10

    .line 317
    .line 318
    invoke-static {v2}, Lcom/auris/audioplayer/Sync;->native_close(I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 319
    .line 320
    .line 321
    goto :goto_b

    .line 322
    :catchall_0
    move-exception v0

    .line 323
    move-object p1, v0

    .line 324
    goto :goto_e

    .line 325
    :cond_10
    :goto_b
    if-nez p1, :cond_11

    .line 326
    .line 327
    const/4 p1, -0x1

    .line 328
    :try_start_3
    invoke-static {p1}, Lcom/auris/audioplayer/Sync;->native_unlock(I)I

    .line 329
    .line 330
    .line 331
    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 332
    :try_start_4
    invoke-static {v2}, Lcom/auris/audioplayer/Sync;->native_close(I)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 333
    .line 334
    .line 335
    goto :goto_d

    .line 336
    :catchall_1
    move-exception v0

    .line 337
    goto :goto_f

    .line 338
    :catchall_2
    move-exception v0

    .line 339
    :goto_c
    const/4 p1, 0x0

    .line 340
    goto :goto_f

    .line 341
    :cond_11
    const/4 p1, 0x0

    .line 342
    :goto_d
    :try_start_5
    monitor-exit v4

    .line 343
    goto :goto_11

    .line 344
    :catch_0
    move-exception v0

    .line 345
    goto :goto_10

    .line 346
    :goto_e
    move-object v0, p1

    .line 347
    goto :goto_c

    .line 348
    :goto_f
    monitor-exit v4

    .line 349
    throw v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 350
    :catch_1
    move-exception v0

    .line 351
    const/4 p1, 0x0

    .line 352
    :goto_10
    const-string v4, "APMUnlockContainer"

    .line 353
    .line 354
    const-string v5, ""

    .line 355
    .line 356
    invoke-static {v4, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 357
    .line 358
    .line 359
    :goto_11
    if-eq p1, v2, :cond_12

    .line 360
    .line 361
    iget-object p1, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->E:Lcom/auris/widget/base/DialogBehavior;

    .line 362
    .line 363
    if-eqz p1, :cond_14

    .line 364
    .line 365
    invoke-virtual {p1, v3, v2}, Lcom/auris/widget/base/DialogBehavior;->d(ZZ)V

    .line 366
    .line 367
    .line 368
    goto :goto_12

    .line 369
    :cond_12
    sput-boolean v2, Lׅ/vs;->о:Z

    .line 370
    .line 371
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 372
    .line 373
    .line 374
    move-result-object p1

    .line 375
    const v0, 0x7f0d04a6

    .line 376
    .line 377
    .line 378
    invoke-static {p1, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 379
    .line 380
    .line 381
    move-result-object p1

    .line 382
    const v0, 0x7f0d0669

    .line 383
    .line 384
    .line 385
    const/4 v2, 0x0

    .line 386
    invoke-interface {p1, v0, v3, v3, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    iget-object p1, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->E:Lcom/auris/widget/base/DialogBehavior;

    .line 390
    .line 391
    if-eqz p1, :cond_14

    .line 392
    .line 393
    const v0, 0x7f0802da

    .line 394
    .line 395
    .line 396
    invoke-virtual {p1, v0}, Lcom/auris/widget/base/DialogBehavior;->o(I)V

    .line 397
    .line 398
    .line 399
    goto :goto_12

    .line 400
    :cond_13
    const v0, 0x7f0d0233

    .line 401
    .line 402
    .line 403
    if-ne p1, v0, :cond_14

    .line 404
    .line 405
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 406
    .line 407
    .line 408
    move-result-object p1

    .line 409
    new-instance v0, Ljava/lang/StringBuilder;

    .line 410
    .line 411
    const-string v2, "https://forum.aurisapp.com/kb/"

    .line 412
    .line 413
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    invoke-static {p1}, Lׅ/qq0;->h(Landroid/content/Context;)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v2

    .line 420
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 421
    .line 422
    .line 423
    const-string v2, "/purchase/restore_purchase"

    .line 424
    .line 425
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 426
    .line 427
    .line 428
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    invoke-static {p1, v0}, Lcom/auris/utils/AUtils;->q(Landroid/content/Context;Ljava/lang/String;)V

    .line 433
    .line 434
    .line 435
    :cond_14
    :goto_12
    return v1
.end method

.method public final synthetic l(Landroid/view/View;)I
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final onAttachedToWindow()V
    .locals 5

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->D:Lcom/auris/widget/MsgBus;

    .line 9
    .line 10
    const v2, 0x7f0d015d

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1, v2, p0}, Lcom/auris/widget/MsgBusHelper;->В(Landroid/content/Context;Lcom/auris/widget/MsgBus;ILcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->D:Lcom/auris/widget/MsgBus;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->z:Lcom/auris/widget/MsgBus;

    .line 24
    .line 25
    const v2, 0x7f0d015b

    .line 26
    .line 27
    .line 28
    invoke-static {v0, v1, v2, p0}, Lcom/auris/widget/MsgBusHelper;->В(Landroid/content/Context;Lcom/auris/widget/MsgBus;ILcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->z:Lcom/auris/widget/MsgBus;

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, Lcom/auris/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iput-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->E:Lcom/auris/widget/base/DialogBehavior;

    .line 43
    .line 44
    iget-object v1, v0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 45
    .line 46
    const v2, 0x7f08033d

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    iput-object v3, v0, Lcom/auris/widget/base/DialogBehavior;->i:Ljava/lang/CharSequence;

    .line 54
    .line 55
    iget v0, v0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 56
    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    const/4 v4, 0x1

    .line 60
    if-eq v0, v4, :cond_0

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-virtual {v1, v3}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 64
    .line 65
    .line 66
    :goto_0
    const v0, 0x7f0d0238

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Lcom/auris/widget/base/EditText;

    .line 74
    .line 75
    iput-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->v:Lcom/auris/widget/base/EditText;

    .line 76
    .line 77
    const v0, 0x7f0d001e

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Lcom/auris/widget/base/EditText;

    .line 85
    .line 86
    iput-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->w:Lcom/auris/widget/base/EditText;

    .line 87
    .line 88
    iget-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->v:Lcom/auris/widget/base/EditText;

    .line 89
    .line 90
    if-eqz v0, :cond_2

    .line 91
    .line 92
    sget-object v1, Lׅ/aj0;->О:Lׅ/ey1;

    .line 93
    .line 94
    iget-object v1, v1, Lׅ/fy1;->А:Ljava/lang/String;

    .line 95
    .line 96
    if-nez v1, :cond_1

    .line 97
    .line 98
    const-string v1, ""

    .line 99
    .line 100
    :cond_1
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    iget-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->v:Lcom/auris/widget/base/EditText;

    .line 104
    .line 105
    if-eqz v0, :cond_3

    .line 106
    .line 107
    new-instance v1, Lׅ/c0;

    .line 108
    .line 109
    const/4 v3, 0x0

    .line 110
    invoke-direct {v1, p0, v3}, Lׅ/c0;-><init>(Lcom/auris/audioplayer/widget/APMUnlockContainer;I)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 114
    .line 115
    .line 116
    :cond_3
    iget-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->w:Lcom/auris/widget/base/EditText;

    .line 117
    .line 118
    if-eqz v0, :cond_4

    .line 119
    .line 120
    new-instance v1, Lׅ/c0;

    .line 121
    .line 122
    const/4 v3, 0x1

    .line 123
    invoke-direct {v1, p0, v3}, Lׅ/c0;-><init>(Lcom/auris/audioplayer/widget/APMUnlockContainer;I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 127
    .line 128
    .line 129
    :cond_4
    iget-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->E:Lcom/auris/widget/base/DialogBehavior;

    .line 130
    .line 131
    const/4 v1, 0x0

    .line 132
    if-eqz v0, :cond_5

    .line 133
    .line 134
    const v3, 0x7f0d0234

    .line 135
    .line 136
    .line 137
    iget-object v0, v0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 138
    .line 139
    invoke-virtual {v0, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    check-cast v0, Lcom/auris/widget/base/FastButton;

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_5
    move-object v0, v1

    .line 147
    :goto_1
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    const/4 v3, 0x0

    .line 151
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0, v2}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 155
    .line 156
    .line 157
    new-instance v2, Lׅ/b0;

    .line 158
    .line 159
    const/4 v4, 0x0

    .line 160
    invoke-direct {v2, p0, v4}, Lׅ/b0;-><init>(Lcom/auris/audioplayer/widget/APMUnlockContainer;I)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 164
    .line 165
    .line 166
    iget-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->E:Lcom/auris/widget/base/DialogBehavior;

    .line 167
    .line 168
    if-eqz v0, :cond_6

    .line 169
    .line 170
    const v2, 0x7f0d0233

    .line 171
    .line 172
    .line 173
    iget-object v0, v0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 174
    .line 175
    invoke-virtual {v0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    check-cast v0, Lcom/auris/widget/base/FastButton;

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_6
    move-object v0, v1

    .line 183
    :goto_2
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 187
    .line 188
    .line 189
    const v2, 0x7f080252

    .line 190
    .line 191
    .line 192
    invoke-virtual {v0, v2}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 193
    .line 194
    .line 195
    new-instance v2, Lׅ/b0;

    .line 196
    .line 197
    const/4 v3, 0x1

    .line 198
    invoke-direct {v2, p0, v3}, Lׅ/b0;-><init>(Lcom/auris/audioplayer/widget/APMUnlockContainer;I)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 202
    .line 203
    .line 204
    iget-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->E:Lcom/auris/widget/base/DialogBehavior;

    .line 205
    .line 206
    if-eqz v0, :cond_7

    .line 207
    .line 208
    const v1, 0x7f0d0232

    .line 209
    .line 210
    .line 211
    iget-object v0, v0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 212
    .line 213
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    move-object v1, v0

    .line 218
    check-cast v1, Lcom/auris/widget/base/FastButton;

    .line 219
    .line 220
    :cond_7
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    const/16 v0, 0x8

    .line 224
    .line 225
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 226
    .line 227
    .line 228
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 6

    .line 1
    const p1, 0x7f0d04bc

    .line 2
    .line 3
    .line 4
    const/4 p3, 0x0

    .line 5
    const/4 p4, 0x2

    .line 6
    if-ne p2, p1, :cond_2

    .line 7
    .line 8
    instance-of p1, p5, Lcom/auris/widget/app/ActivityResult;

    .line 9
    .line 10
    if-eqz p1, :cond_6

    .line 11
    .line 12
    move-object p1, p5

    .line 13
    check-cast p1, Lcom/auris/widget/app/ActivityResult;

    .line 14
    .line 15
    iget p2, p1, Lcom/auris/widget/app/ActivityResult;->request:I

    .line 16
    .line 17
    if-ne p2, p4, :cond_6

    .line 18
    .line 19
    iget-object p2, p1, Lcom/auris/widget/app/ActivityResult;->activity:Landroid/app/Activity;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p4

    .line 25
    const-class v0, Landroid/app/Activity;

    .line 26
    .line 27
    invoke-static {p4, v0}, Lcom/auris/utils/AUtils;->P(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object p4

    .line 31
    invoke-static {p2, p4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_6

    .line 36
    .line 37
    iget p2, p1, Lcom/auris/widget/app/ActivityResult;->result:I

    .line 38
    .line 39
    const/4 p4, -0x1

    .line 40
    const-string v1, ""

    .line 41
    .line 42
    if-ne p2, p4, :cond_1

    .line 43
    .line 44
    iget-object p1, p1, Lcom/auris/widget/app/ActivityResult;->data:Landroid/content/Intent;

    .line 45
    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    :try_start_0
    iget-object p1, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->v:Lcom/auris/widget/base/EditText;

    .line 49
    .line 50
    if-eqz p1, :cond_6

    .line 51
    .line 52
    check-cast p5, Lcom/auris/widget/app/ActivityResult;

    .line 53
    .line 54
    iget-object p2, p5, Lcom/auris/widget/app/ActivityResult;->data:Landroid/content/Intent;

    .line 55
    .line 56
    if-eqz p2, :cond_0

    .line 57
    .line 58
    const-string p3, "authAccount"

    .line 59
    .line 60
    invoke-virtual {p2, p3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    goto :goto_0

    .line 65
    :catchall_0
    move-exception v0

    .line 66
    move-object p1, v0

    .line 67
    goto :goto_1

    .line 68
    :cond_0
    :goto_0
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :goto_1
    const-string p2, "APMUnlockContainer"

    .line 73
    .line 74
    invoke-static {p2, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 75
    .line 76
    .line 77
    :cond_1
    iget-object p1, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->v:Lcom/auris/widget/base/EditText;

    .line 78
    .line 79
    if-eqz p1, :cond_6

    .line 80
    .line 81
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
    goto/16 :goto_3

    .line 85
    .line 86
    :cond_2
    const p1, 0xf0d0154

    .line 87
    .line 88
    .line 89
    if-ne p2, p1, :cond_6

    .line 90
    .line 91
    instance-of p1, p5, Landroid/os/Bundle;

    .line 92
    .line 93
    if-eqz p1, :cond_6

    .line 94
    .line 95
    check-cast p5, Landroid/os/Bundle;

    .line 96
    .line 97
    const-string p1, "store"

    .line 98
    .line 99
    invoke-virtual {p5, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-ne p1, p4, :cond_6

    .line 104
    .line 105
    sget-object p1, Lׅ/aj0;->H:Lׅ/pg0;

    .line 106
    .line 107
    iget p1, p1, Lׅ/qg0;->А:I

    .line 108
    .line 109
    const/16 p2, 0xe5

    .line 110
    .line 111
    const/4 p4, 0x0

    .line 112
    if-lt p1, p2, :cond_3

    .line 113
    .line 114
    iget-object p1, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->E:Lcom/auris/widget/base/DialogBehavior;

    .line 115
    .line 116
    if-eqz p1, :cond_6

    .line 117
    .line 118
    const/4 p2, 0x1

    .line 119
    invoke-virtual {p1, p4, p2}, Lcom/auris/widget/base/DialogBehavior;->d(ZZ)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_3
    const-string p1, "error"

    .line 124
    .line 125
    invoke-virtual {p5, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    if-eqz p1, :cond_6

    .line 130
    .line 131
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    if-nez p2, :cond_4

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_4
    new-instance v3, Lׅ/lw1;

    .line 139
    .line 140
    invoke-direct {v3}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v3, p1}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 144
    .line 145
    .line 146
    const-string p2, "\n"

    .line 147
    .line 148
    invoke-virtual {v3, p2}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 149
    .line 150
    .line 151
    const-string p2, "NO_MORE_ACTIVATIONS_LEFT"

    .line 152
    .line 153
    invoke-static {p2, p1}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 154
    .line 155
    .line 156
    move-result p1

    .line 157
    const-string p2, "</a>"

    .line 158
    .line 159
    if-eqz p1, :cond_5

    .line 160
    .line 161
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    const p5, 0x7f080177

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1, p5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    const-string p5, "<a href=\'msg/bus_app_cmd/cmd_contact_us\'>"

    .line 173
    .line 174
    invoke-static {p5, p1, p2}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    goto :goto_2

    .line 179
    :cond_5
    const p1, 0x7f080252

    .line 180
    .line 181
    .line 182
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 183
    .line 184
    .line 185
    move-result-object p5

    .line 186
    invoke-virtual {p5, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    const-string p5, "<a href=\'msg/bus_app_cmd/cmd_license_error_search\'>"

    .line 191
    .line 192
    invoke-static {p5, p1, p2}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    :goto_2
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    invoke-static {p2, p1, p4, p3, p3}, Lׅ/lp1;->H(Landroid/content/Context;Ljava/lang/String;ILׅ/oo0;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    new-instance p2, Landroid/text/style/RelativeSizeSpan;

    .line 205
    .line 206
    const p3, 0x3f99999a    # 1.2f

    .line 207
    .line 208
    .line 209
    invoke-direct {p2, p3}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v3, p1, p2}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    iget-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->E:Lcom/auris/widget/base/DialogBehavior;

    .line 216
    .line 217
    if-eqz v0, :cond_6

    .line 218
    .line 219
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    const p2, 0x7f08032e

    .line 224
    .line 225
    .line 226
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    const/4 v4, 0x0

    .line 231
    const/4 v5, 0x0

    .line 232
    const v1, 0x7f020300

    .line 233
    .line 234
    .line 235
    invoke-virtual/range {v0 .. v5}, Lcom/auris/widget/base/DialogBehavior;->c(ILjava/lang/CharSequence;Ljava/lang/CharSequence;ZI)V

    .line 236
    .line 237
    .line 238
    :cond_6
    :goto_3
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->D:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/auris/widget/MsgBusHelper;->А(Lcom/auris/widget/MsgBus;Lcom/auris/widget/MsgBusSubscriber;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->D:Lcom/auris/widget/MsgBus;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->z:Lcom/auris/widget/MsgBus;

    .line 11
    .line 12
    invoke-static {v1, p0}, Lcom/auris/widget/MsgBusHelper;->А(Lcom/auris/widget/MsgBus;Lcom/auris/widget/MsgBusSubscriber;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->z:Lcom/auris/widget/MsgBus;

    .line 16
    .line 17
    invoke-super {p0}, Lcom/auris/widget/base/FastLayout;->onDetachedFromWindow()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final t1(Ljava/lang/CharSequence;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/APMUnlockContainer;->u:Ljava/util/regex/Matcher;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->matches()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_2

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->groupCount()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-lez p1, :cond_2

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    :try_start_0
    invoke-virtual {v0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string v0, "0"

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    :cond_0
    move-object p1, v0

    .line 35
    :cond_1
    const/16 v0, 0xa

    .line 36
    .line 37
    invoke-static {v0}, Lkotlin/text/CharsKt;->В(I)V

    .line 38
    .line 39
    .line 40
    invoke-static {p1, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 41
    .line 42
    .line 43
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    return p1

    .line 45
    :catch_0
    :cond_2
    const/4 p1, -0x1

    .line 46
    return p1
.end method
