.class Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/BatchModeTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "FootViewButtonListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/BatchModeTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/BatchModeTool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/String;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/tools/BatchModeTool;->access$000(Lcom/auraudio/music/tools/BatchModeTool;)Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_13

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    goto/16 :goto_2

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/auraudio/music/tools/BatchModeTool;->access$100(Lcom/auraudio/music/tools/BatchModeTool;)Landroid/app/Activity;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const v2, 0x7f1300ec

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_2

    .line 48
    .line 49
    :cond_1
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const v2, 0x7f130057

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 67
    .line 68
    iget-object v0, p1, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 69
    .line 70
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchSelected()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/tools/BatchModeTool;->addAudioItemListIntoPlaylist(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 75
    .line 76
    .line 77
    goto/16 :goto_2

    .line 78
    .line 79
    :cond_2
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    const v2, 0x7f1305ea

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    const/4 v2, 0x0

    .line 95
    if-eqz v1, :cond_7

    .line 96
    .line 97
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 98
    .line 99
    iget-object v0, p1, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 100
    .line 101
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/BatchModeTool;->resetBatchSelected(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 105
    .line 106
    iget-object v0, p1, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 107
    .line 108
    if-nez v0, :cond_3

    .line 109
    .line 110
    return-void

    .line 111
    :cond_3
    iget-object p1, p1, Lcom/auraudio/music/tools/BatchModeTool;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 112
    .line 113
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LatestAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 114
    .line 115
    if-ne p1, v1, :cond_4

    .line 116
    .line 117
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    const/16 v0, 0x64

    .line 122
    .line 123
    if-le p1, v0, :cond_4

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 127
    .line 128
    iget-object p1, p1, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 129
    .line 130
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    :goto_0
    new-instance p1, Ljava/util/ArrayList;

    .line 135
    .line 136
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 137
    .line 138
    .line 139
    const/4 v1, 0x0

    .line 140
    :goto_1
    if-ge v1, v0, :cond_5

    .line 141
    .line 142
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    add-int/lit8 v1, v1, 0x1

    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 153
    .line 154
    iget-object v0, v0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 155
    .line 156
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 157
    .line 158
    .line 159
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 160
    .line 161
    invoke-static {p1}, Lcom/auraudio/music/tools/BatchModeTool;->access$200(Lcom/auraudio/music/tools/BatchModeTool;)V

    .line 162
    .line 163
    .line 164
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 165
    .line 166
    iget-object p1, p1, Lcom/auraudio/music/tools/BatchModeTool;->mCallbackUpdateUI:Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;

    .line 167
    .line 168
    if-eqz p1, :cond_6

    .line 169
    .line 170
    invoke-interface {p1, v2}, Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;->callbackUpdateUI(I)V

    .line 171
    .line 172
    .line 173
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 174
    .line 175
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->showFootViewCancelSelectView()V

    .line 176
    .line 177
    .line 178
    goto/16 :goto_2

    .line 179
    .line 180
    :cond_7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    const v3, 0x7f1300ed

    .line 185
    .line 186
    .line 187
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    if-eqz v1, :cond_9

    .line 196
    .line 197
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 198
    .line 199
    iget-object v0, p1, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 200
    .line 201
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/BatchModeTool;->resetBatchSelected(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 202
    .line 203
    .line 204
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 205
    .line 206
    iget-object p1, p1, Lcom/auraudio/music/tools/BatchModeTool;->mCallbackUpdateUI:Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;

    .line 207
    .line 208
    if-eqz p1, :cond_8

    .line 209
    .line 210
    invoke-interface {p1, v2}, Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;->callbackUpdateUI(I)V

    .line 211
    .line 212
    .line 213
    :cond_8
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 214
    .line 215
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->showFootViewSelectAllView()V

    .line 216
    .line 217
    .line 218
    goto/16 :goto_2

    .line 219
    .line 220
    :cond_9
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    const v2, 0x7f130054

    .line 225
    .line 226
    .line 227
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v1

    .line 235
    if-eqz v1, :cond_a

    .line 236
    .line 237
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 238
    .line 239
    iget-object v1, p1, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 240
    .line 241
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchSelected()Ljava/util/List;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    invoke-static {p1, v0, v1, v2}, Lcom/auraudio/music/tools/BatchModeTool;->access$300(Lcom/auraudio/music/tools/BatchModeTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 246
    .line 247
    .line 248
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 249
    .line 250
    iget-object p1, p1, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 251
    .line 252
    if-eqz p1, :cond_13

    .line 253
    .line 254
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 255
    .line 256
    .line 257
    move-result p1

    .line 258
    if-eqz p1, :cond_13

    .line 259
    .line 260
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 261
    .line 262
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 263
    .line 264
    .line 265
    goto/16 :goto_2

    .line 266
    .line 267
    :cond_a
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    const v2, 0x7f1301de

    .line 272
    .line 273
    .line 274
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    if-eqz v1, :cond_b

    .line 283
    .line 284
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 285
    .line 286
    iget-object v1, p1, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 287
    .line 288
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchSelected()Ljava/util/List;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    invoke-static {p1, v0, v1, v2}, Lcom/auraudio/music/tools/BatchModeTool;->access$400(Lcom/auraudio/music/tools/BatchModeTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 293
    .line 294
    .line 295
    goto/16 :goto_2

    .line 296
    .line 297
    :cond_b
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    const v2, 0x7f130312

    .line 302
    .line 303
    .line 304
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v1

    .line 308
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    move-result v1

    .line 312
    if-eqz v1, :cond_c

    .line 313
    .line 314
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 315
    .line 316
    iget-object v1, p1, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 317
    .line 318
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchSelected()Ljava/util/List;

    .line 319
    .line 320
    .line 321
    move-result-object v2

    .line 322
    invoke-static {p1, v0, v1, v2}, Lcom/auraudio/music/tools/BatchModeTool;->access$500(Lcom/auraudio/music/tools/BatchModeTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 323
    .line 324
    .line 325
    goto/16 :goto_2

    .line 326
    .line 327
    :cond_c
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 328
    .line 329
    .line 330
    move-result-object v1

    .line 331
    const v2, 0x7f1305f3

    .line 332
    .line 333
    .line 334
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result v1

    .line 342
    if-eqz v1, :cond_d

    .line 343
    .line 344
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 345
    .line 346
    iget-object v1, p1, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 347
    .line 348
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchSelected()Ljava/util/List;

    .line 349
    .line 350
    .line 351
    move-result-object v2

    .line 352
    invoke-static {p1, v0, v1, v2}, Lcom/auraudio/music/tools/BatchModeTool;->access$600(Lcom/auraudio/music/tools/BatchModeTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 353
    .line 354
    .line 355
    goto/16 :goto_2

    .line 356
    .line 357
    :cond_d
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 358
    .line 359
    .line 360
    move-result-object v1

    .line 361
    const v2, 0x7f1301b1

    .line 362
    .line 363
    .line 364
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    move-result v1

    .line 372
    if-eqz v1, :cond_f

    .line 373
    .line 374
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 375
    .line 376
    invoke-static {p1}, Lcom/auraudio/music/tools/BatchModeTool;->access$700(Lcom/auraudio/music/tools/BatchModeTool;)Z

    .line 377
    .line 378
    .line 379
    move-result p1

    .line 380
    if-nez p1, :cond_e

    .line 381
    .line 382
    return-void

    .line 383
    :cond_e
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 384
    .line 385
    iget-object v0, p1, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 386
    .line 387
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchSelected()Ljava/util/List;

    .line 388
    .line 389
    .line 390
    move-result-object p1

    .line 391
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->copyFileList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 392
    .line 393
    .line 394
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 395
    .line 396
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 397
    .line 398
    .line 399
    goto :goto_2

    .line 400
    :cond_f
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    const v2, 0x7f1301cd

    .line 405
    .line 406
    .line 407
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v1

    .line 411
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 412
    .line 413
    .line 414
    move-result v1

    .line 415
    if-eqz v1, :cond_11

    .line 416
    .line 417
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 418
    .line 419
    invoke-static {p1}, Lcom/auraudio/music/tools/BatchModeTool;->access$700(Lcom/auraudio/music/tools/BatchModeTool;)Z

    .line 420
    .line 421
    .line 422
    move-result p1

    .line 423
    if-nez p1, :cond_10

    .line 424
    .line 425
    return-void

    .line 426
    :cond_10
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 427
    .line 428
    iget-object v0, p1, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 429
    .line 430
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchSelected()Ljava/util/List;

    .line 431
    .line 432
    .line 433
    move-result-object p1

    .line 434
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->cutFileList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 435
    .line 436
    .line 437
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 438
    .line 439
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 440
    .line 441
    .line 442
    goto :goto_2

    .line 443
    :cond_11
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 444
    .line 445
    .line 446
    move-result-object v1

    .line 447
    const v2, 0x7f1304c4

    .line 448
    .line 449
    .line 450
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v1

    .line 454
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 455
    .line 456
    .line 457
    move-result v1

    .line 458
    if-eqz v1, :cond_12

    .line 459
    .line 460
    invoke-static {v0}, Lcom/auraudio/music/tools/OptionMenuUtils;->paster(Landroid/content/Context;)V

    .line 461
    .line 462
    .line 463
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 464
    .line 465
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 466
    .line 467
    .line 468
    goto :goto_2

    .line 469
    :cond_12
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 470
    .line 471
    .line 472
    move-result-object v1

    .line 473
    const v2, 0x7f13020c

    .line 474
    .line 475
    .line 476
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v1

    .line 480
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 481
    .line 482
    .line 483
    move-result p1

    .line 484
    if-eqz p1, :cond_13

    .line 485
    .line 486
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;->this$0:Lcom/auraudio/music/tools/BatchModeTool;

    .line 487
    .line 488
    iget-object v1, p1, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 489
    .line 490
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchSelected()Ljava/util/List;

    .line 491
    .line 492
    .line 493
    move-result-object v2

    .line 494
    invoke-static {p1, v0, v1, v2}, Lcom/auraudio/music/tools/BatchModeTool;->access$800(Lcom/auraudio/music/tools/BatchModeTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 495
    .line 496
    .line 497
    :cond_13
    :goto_2
    return-void
.end method
