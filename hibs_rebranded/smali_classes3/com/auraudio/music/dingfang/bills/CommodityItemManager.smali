.class public Lcom/auraudio/music/dingfang/bills/CommodityItemManager;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final DINGFING:Ljava/lang/String; = "a2b3c4d5e6f7g8"

.field public static final SONY_WID:Ljava/lang/String; = "a3b4c5d6e7f8g9"

.field private static final TAG:Ljava/lang/String; = "CommodityItemManager"


# instance fields
.field private final ALBUM:I

.field private final HIBY:Ljava/lang/String;

.field private final MQA:I

.field private final OTHER:I

.field private final SONG:I

.field private final VIP:I

.field private currentType:I

.field private currentView:Landroid/view/View;

.field private mBillCommodityInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;)V
    .locals 16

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
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v3, "a1b2c3d4e5f6g7"

    .line 11
    .line 12
    iput-object v3, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->HIBY:Ljava/lang/String;

    .line 13
    .line 14
    const/4 v4, 0x1

    .line 15
    iput v4, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->SONG:I

    .line 16
    .line 17
    const/4 v5, 0x2

    .line 18
    iput v5, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->ALBUM:I

    .line 19
    .line 20
    const/4 v6, 0x3

    .line 21
    iput v6, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->VIP:I

    .line 22
    .line 23
    const/4 v7, 0x4

    .line 24
    iput v7, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->MQA:I

    .line 25
    .line 26
    const/4 v7, 0x5

    .line 27
    iput v7, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->OTHER:I

    .line 28
    .line 29
    iput-object v2, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->mBillCommodityInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;

    .line 30
    .line 31
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getWid()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v8

    .line 35
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const-string v8, "\uffe5"

    .line 40
    .line 41
    const/4 v9, 0x0

    .line 42
    const v10, 0x7f0a0496

    .line 43
    .line 44
    .line 45
    const v11, 0x7f0a06af

    .line 46
    .line 47
    .line 48
    const v12, 0x7f0a05bd

    .line 49
    .line 50
    .line 51
    const v13, 0x7f0a0990

    .line 52
    .line 53
    .line 54
    const/4 v14, 0x0

    .line 55
    const v15, 0x7f0d011b

    .line 56
    .line 57
    .line 58
    if-eqz v3, :cond_1

    .line 59
    .line 60
    iput v6, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentType:I

    .line 61
    .line 62
    invoke-static {v1, v15, v14}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    iput-object v1, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentView:Landroid/view/View;

    .line 67
    .line 68
    invoke-virtual {v1, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    check-cast v1, Landroid/widget/TextView;

    .line 73
    .line 74
    iget-object v3, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentView:Landroid/view/View;

    .line 75
    .line 76
    invoke-virtual {v3, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    check-cast v3, Landroid/widget/TextView;

    .line 81
    .line 82
    iget-object v4, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentView:Landroid/view/View;

    .line 83
    .line 84
    invoke-virtual {v4, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    check-cast v4, Landroid/widget/TextView;

    .line 89
    .line 90
    iget-object v5, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentView:Landroid/view/View;

    .line 91
    .line 92
    invoke-virtual {v5, v10}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    invoke-virtual {v5, v9}, Landroid/view/View;->setVisibility(I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getType()I

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    if-ne v5, v6, :cond_0

    .line 104
    .line 105
    const-string v5, "\u6d77\u8d1d\u97f3\u4e50"

    .line 106
    .line 107
    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_0
    const-string v5, "HiFi\u97f3\u4e50"

    .line 112
    .line 113
    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 114
    .line 115
    .line 116
    :goto_0
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getName()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 121
    .line 122
    .line 123
    new-instance v1, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getMoney()D

    .line 132
    .line 133
    .line 134
    move-result-wide v2

    .line 135
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 143
    .line 144
    .line 145
    goto/16 :goto_1

    .line 146
    .line 147
    :cond_1
    const-string v3, "a2b3c4d5e6f7g8"

    .line 148
    .line 149
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getWid()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v9

    .line 153
    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v3

    .line 157
    if-eqz v3, :cond_4

    .line 158
    .line 159
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getType()I

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    if-eq v3, v4, :cond_3

    .line 164
    .line 165
    if-eq v3, v5, :cond_2

    .line 166
    .line 167
    iput v7, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentType:I

    .line 168
    .line 169
    goto/16 :goto_1

    .line 170
    .line 171
    :cond_2
    iput v5, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentType:I

    .line 172
    .line 173
    new-instance v3, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 174
    .line 175
    invoke-direct {v3, v1, v2}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v3}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->getView()Landroid/view/View;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    iput-object v1, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentView:Landroid/view/View;

    .line 183
    .line 184
    goto/16 :goto_1

    .line 185
    .line 186
    :cond_3
    iput v4, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentType:I

    .line 187
    .line 188
    new-instance v3, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 189
    .line 190
    invoke-direct {v3, v1, v2}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v3}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->getView()Landroid/view/View;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    iput-object v1, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentView:Landroid/view/View;

    .line 198
    .line 199
    goto/16 :goto_1

    .line 200
    .line 201
    :cond_4
    const-string v3, "a3b4c5d6e7f8g9"

    .line 202
    .line 203
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getWid()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v3

    .line 211
    if-eqz v3, :cond_8

    .line 212
    .line 213
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getType()I

    .line 214
    .line 215
    .line 216
    move-result v3

    .line 217
    if-eq v3, v4, :cond_7

    .line 218
    .line 219
    if-eq v3, v5, :cond_6

    .line 220
    .line 221
    if-eq v3, v6, :cond_5

    .line 222
    .line 223
    iput v7, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentType:I

    .line 224
    .line 225
    goto :goto_1

    .line 226
    :cond_5
    iput v4, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentType:I

    .line 227
    .line 228
    new-instance v3, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 229
    .line 230
    invoke-direct {v3, v1, v2}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v3}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->getView()Landroid/view/View;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    iput-object v1, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentView:Landroid/view/View;

    .line 238
    .line 239
    goto :goto_1

    .line 240
    :cond_6
    iput v5, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentType:I

    .line 241
    .line 242
    new-instance v3, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 243
    .line 244
    invoke-direct {v3, v1, v2}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v3}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->getView()Landroid/view/View;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    iput-object v1, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentView:Landroid/view/View;

    .line 252
    .line 253
    goto :goto_1

    .line 254
    :cond_7
    iput v6, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentType:I

    .line 255
    .line 256
    invoke-static {v1, v15, v14}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    iput-object v1, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentView:Landroid/view/View;

    .line 261
    .line 262
    invoke-virtual {v1, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    check-cast v1, Landroid/widget/TextView;

    .line 267
    .line 268
    iget-object v3, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentView:Landroid/view/View;

    .line 269
    .line 270
    invoke-virtual {v3, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 271
    .line 272
    .line 273
    move-result-object v3

    .line 274
    check-cast v3, Landroid/widget/TextView;

    .line 275
    .line 276
    iget-object v4, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentView:Landroid/view/View;

    .line 277
    .line 278
    invoke-virtual {v4, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 279
    .line 280
    .line 281
    move-result-object v4

    .line 282
    check-cast v4, Landroid/widget/TextView;

    .line 283
    .line 284
    iget-object v5, v0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentView:Landroid/view/View;

    .line 285
    .line 286
    invoke-virtual {v5, v10}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    const/4 v6, 0x0

    .line 291
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 292
    .line 293
    .line 294
    const-string v5, "\u7d22\u5c3c\u7cbe\u9009"

    .line 295
    .line 296
    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getName()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 304
    .line 305
    .line 306
    new-instance v1, Ljava/lang/StringBuilder;

    .line 307
    .line 308
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    .line 313
    .line 314
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->getMoney()D

    .line 315
    .line 316
    .line 317
    move-result-wide v2

    .line 318
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v1

    .line 325
    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 326
    .line 327
    .line 328
    :cond_8
    :goto_1
    return-void
.end method


# virtual methods
.method public getView()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/CommodityItemManager;->currentView:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method
