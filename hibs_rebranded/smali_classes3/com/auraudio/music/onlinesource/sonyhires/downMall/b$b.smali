.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;
.super Lcom/auraudio/music/tools/OnMultiClickListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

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
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a04b0

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-ne v0, v1, :cond_5

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;->c(Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Landroid/widget/CheckBox;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

    .line 37
    .line 38
    invoke-static {v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;->d(Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;)Ljava/util/Map;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-interface {v3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Ljava/lang/Boolean;

    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_2

    .line 53
    .line 54
    :goto_0
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

    .line 55
    .line 56
    invoke-static {v4}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;->e(Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-ge v2, v4, :cond_3

    .line 65
    .line 66
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

    .line 67
    .line 68
    invoke-static {v4}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;->e(Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;)Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    check-cast v4, Ljava/lang/Integer;

    .line 77
    .line 78
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    if-ne v1, v4, :cond_1

    .line 83
    .line 84
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

    .line 85
    .line 86
    invoke-static {v4}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;->e(Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;)Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-interface {v4, v2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_2
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

    .line 97
    .line 98
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;->e(Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;)Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-interface {v2, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-nez v2, :cond_3

    .line 107
    .line 108
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

    .line 109
    .line 110
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;->e(Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;)Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    :cond_3
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

    .line 118
    .line 119
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;->d(Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;)Ljava/util/Map;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    xor-int/lit8 v4, v3, 0x1

    .line 124
    .line 125
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-interface {v2, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    xor-int/lit8 v0, v3, 0x1

    .line 133
    .line 134
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 135
    .line 136
    .line 137
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

    .line 138
    .line 139
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;->f(Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;)Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 148
    .line 149
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->isPurchasable()Z

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    if-nez p1, :cond_4

    .line 154
    .line 155
    return-void

    .line 156
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

    .line 157
    .line 158
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;->g(Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$c;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

    .line 163
    .line 164
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;->e(Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;)Ljava/util/List;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-interface {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$c;->a(Ljava/util/List;)V

    .line 169
    .line 170
    .line 171
    goto/16 :goto_1

    .line 172
    .line 173
    :cond_5
    const v1, 0x7f0a06cc

    .line 174
    .line 175
    .line 176
    if-ne v0, v1, :cond_7

    .line 177
    .line 178
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    check-cast p1, Landroid/widget/LinearLayout;

    .line 183
    .line 184
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    const/16 v1, 0x8

    .line 189
    .line 190
    if-ne v0, v1, :cond_6

    .line 191
    .line 192
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 193
    .line 194
    .line 195
    goto/16 :goto_1

    .line 196
    .line 197
    :cond_6
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 198
    .line 199
    .line 200
    goto/16 :goto_1

    .line 201
    .line 202
    :cond_7
    const v1, 0x7f0a00c7

    .line 203
    .line 204
    .line 205
    if-ne v0, v1, :cond_9

    .line 206
    .line 207
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    check-cast v0, Ljava/lang/Integer;

    .line 212
    .line 213
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    const v1, 0x7f0a00bd

    .line 218
    .line 219
    .line 220
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    check-cast p1, Landroid/widget/TextView;

    .line 225
    .line 226
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    const-string v2, "\u8bd5\u542c"

    .line 231
    .line 232
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    const-string v3, "\u505c\u6b62"

    .line 237
    .line 238
    if-eqz v1, :cond_8

    .line 239
    .line 240
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

    .line 241
    .line 242
    iput v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;->c:I

    .line 243
    .line 244
    invoke-virtual {p1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 245
    .line 246
    .line 247
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

    .line 248
    .line 249
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;->f(Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;)Ljava/util/List;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 258
    .line 259
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

    .line 260
    .line 261
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;->h(Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)V

    .line 262
    .line 263
    .line 264
    goto :goto_1

    .line 265
    :cond_8
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v1

    .line 273
    if-eqz v1, :cond_9

    .line 274
    .line 275
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

    .line 276
    .line 277
    const/4 v3, -0x1

    .line 278
    iput v3, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;->c:I

    .line 279
    .line 280
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 281
    .line 282
    .line 283
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;

    .line 284
    .line 285
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;->f(Lcom/auraudio/music/onlinesource/sonyhires/downMall/b;)Ljava/util/List;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 294
    .line 295
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 300
    .line 301
    .line 302
    move-result v0

    .line 303
    if-eqz v0, :cond_9

    .line 304
    .line 305
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getName()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object p1

    .line 321
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result p1

    .line 325
    if-eqz p1, :cond_9

    .line 326
    .line 327
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 328
    .line 329
    .line 330
    move-result-object p1

    .line 331
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->stop()V

    .line 332
    .line 333
    .line 334
    :cond_9
    :goto_1
    return-void
.end method
