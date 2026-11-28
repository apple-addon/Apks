.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;
.super Lcom/auraudio/music/tools/OnMultiClickListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "f"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/tools/OnMultiClickListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onMultiClick(Landroid/view/View;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 16
    .line 17
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->c(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;

    .line 26
    .line 27
    const v3, 0x7f0a04b0

    .line 28
    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    const-string v5, "not_download"

    .line 32
    .line 33
    if-ne v0, v3, :cond_5

    .line 34
    .line 35
    if-eqz v2, :cond_4

    .line 36
    .line 37
    invoke-virtual {v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->d()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_0

    .line 46
    .line 47
    goto/16 :goto_1

    .line 48
    .line 49
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 50
    .line 51
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->d(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/Map;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Ljava/lang/Boolean;

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_2

    .line 66
    .line 67
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 68
    .line 69
    invoke-static {v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->e(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-ge v4, v3, :cond_3

    .line 78
    .line 79
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 80
    .line 81
    invoke-static {v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->e(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    check-cast v3, Ljava/lang/Integer;

    .line 90
    .line 91
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-ne v1, v3, :cond_1

    .line 96
    .line 97
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 98
    .line 99
    invoke-static {v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->e(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-interface {v3, v4}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 110
    .line 111
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->e(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/List;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-interface {v1, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-nez v1, :cond_3

    .line 120
    .line 121
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 122
    .line 123
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->e(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 131
    .line 132
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->d(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/Map;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    xor-int/lit8 v3, v0, 0x1

    .line 137
    .line 138
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    invoke-interface {v1, p1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->a(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->d:Landroid/widget/CheckBox;

    .line 150
    .line 151
    xor-int/lit8 v0, v0, 0x1

    .line 152
    .line 153
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 154
    .line 155
    .line 156
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 157
    .line 158
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->m(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$g;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    if-eqz p1, :cond_b

    .line 163
    .line 164
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 165
    .line 166
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->m(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$g;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 171
    .line 172
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->e(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/List;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-interface {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$g;->a(Ljava/util/List;)V

    .line 177
    .line 178
    .line 179
    goto/16 :goto_3

    .line 180
    .line 181
    :cond_4
    :goto_1
    return-void

    .line 182
    :cond_5
    const p1, 0x7f0a06cc

    .line 183
    .line 184
    .line 185
    if-ne v0, p1, :cond_b

    .line 186
    .line 187
    invoke-virtual {v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->d()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 192
    .line 193
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->f(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/List;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 202
    .line 203
    invoke-virtual {v5, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v3

    .line 207
    if-eqz v3, :cond_7

    .line 208
    .line 209
    new-instance p1, Ljava/util/ArrayList;

    .line 210
    .line 211
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 212
    .line 213
    .line 214
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    new-instance v3, Ljava/io/File;

    .line 218
    .line 219
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 220
    .line 221
    invoke-static {v4}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->o(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/app/Activity;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    invoke-static {v4}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->getDownloadPath(Landroid/content/Context;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    invoke-direct {v3, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 233
    .line 234
    .line 235
    move-result v3

    .line 236
    if-nez v3, :cond_6

    .line 237
    .line 238
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 239
    .line 240
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->o(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/app/Activity;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 245
    .line 246
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->o(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/app/Activity;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    const v1, 0x7f130224

    .line 251
    .line 252
    .line 253
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    return-void

    .line 261
    :cond_6
    new-instance v3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f$a;

    .line 262
    .line 263
    invoke-direct {v3, p0, v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;ILcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;)V

    .line 264
    .line 265
    .line 266
    invoke-static {p1, v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->i(Ljava/util/List;Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$h;)V

    .line 267
    .line 268
    .line 269
    goto :goto_3

    .line 270
    :cond_7
    const-string v0, "wait_download"

    .line 271
    .line 272
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    const/4 v3, 0x0

    .line 277
    if-eqz v0, :cond_9

    .line 278
    .line 279
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    sget-object v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->WAITING:Ljava/lang/String;

    .line 284
    .line 285
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getDownloadingTask(Ljava/lang/String;)Ljava/util/List;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    :goto_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    if-ge v4, v0, :cond_b

    .line 294
    .line 295
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 300
    .line 301
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->getSonyAudioInfoBean()Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 302
    .line 303
    .line 304
    move-result-object v6

    .line 305
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v6

    .line 309
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 310
    .line 311
    invoke-static {v7}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->f(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/List;

    .line 312
    .line 313
    .line 314
    move-result-object v7

    .line 315
    invoke-interface {v7, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v7

    .line 319
    check-cast v7, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 320
    .line 321
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v7

    .line 325
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v6

    .line 329
    if-eqz v6, :cond_8

    .line 330
    .line 331
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->setDownloadListener(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;)V

    .line 332
    .line 333
    .line 334
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    invoke-virtual {v0, v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->removeWaitTask(I)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v2, v5}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->j(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v2, v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->h(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)V

    .line 345
    .line 346
    .line 347
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 348
    .line 349
    invoke-static {v0, v5, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->n(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;Ljava/lang/String;I)V

    .line 350
    .line 351
    .line 352
    :cond_8
    add-int/lit8 v4, v4, 0x1

    .line 353
    .line 354
    goto :goto_2

    .line 355
    :cond_9
    const-string v0, "downloading"

    .line 356
    .line 357
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result p1

    .line 361
    if-eqz p1, :cond_b

    .line 362
    .line 363
    invoke-virtual {v2, v5}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->j(Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->b()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 367
    .line 368
    .line 369
    move-result-object p1

    .line 370
    if-eqz p1, :cond_a

    .line 371
    .line 372
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->cancelDownload()V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v2, v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->h(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)V

    .line 376
    .line 377
    .line 378
    :cond_a
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 379
    .line 380
    invoke-static {p1, v5, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->n(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;Ljava/lang/String;I)V

    .line 381
    .line 382
    .line 383
    :cond_b
    :goto_3
    return-void
.end method
