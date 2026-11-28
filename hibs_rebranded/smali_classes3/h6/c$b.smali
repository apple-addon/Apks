.class public Lh6/c$b;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh6/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh6/c$b$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumGroupInfoBean;",
            ">;"
        }
    .end annotation
.end field

.field public b:I

.field public c:Landroid/widget/LinearLayout$LayoutParams;

.field public final synthetic d:Lh6/c;


# direct methods
.method public constructor <init>(Lh6/c;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lh6/c$b;->d:Lh6/c;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lh6/c$b;->a:Ljava/util/List;

    .line 12
    .line 13
    const/4 p1, 0x3

    .line 14
    iput p1, p0, Lh6/c$b;->b:I

    .line 15
    .line 16
    new-instance p1, Landroid/widget/LinearLayout$LayoutParams;

    .line 17
    .line 18
    const/4 v0, -0x2

    .line 19
    const/high16 v1, 0x3f800000    # 1.0f

    .line 20
    .line 21
    invoke-direct {p1, v0, v0, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lh6/c$b;->c:Landroid/widget/LinearLayout$LayoutParams;

    .line 25
    .line 26
    return-void
.end method

.method public static synthetic a(Lh6/c$b;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lh6/c$b;->b(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final b(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumGroupInfoBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lh6/c$b;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lh6/c$b;->a:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lh6/c$b;->notifyDataSetChanged()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lh6/c$b;->a:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lh6/c$b;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    .line 1
    int-to-long v0, p1

    .line 2
    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    iget-object v2, v0, Lh6/c$b;->d:Lh6/c;

    .line 7
    .line 8
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const v3, 0x7f0d02a5

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, v3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    new-instance v3, Lh6/c$b$a;

    .line 24
    .line 25
    invoke-direct {v3, v0}, Lh6/c$b$a;-><init>(Lh6/c$b;)V

    .line 26
    .line 27
    .line 28
    const v4, 0x7f0a06dd

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Landroid/widget/TextView;

    .line 36
    .line 37
    iput-object v4, v3, Lh6/c$b$a;->a:Landroid/widget/TextView;

    .line 38
    .line 39
    const v4, 0x7f0a06df

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    check-cast v4, Landroid/widget/LinearLayout;

    .line 47
    .line 48
    iput-object v4, v3, Lh6/c$b$a;->b:Landroid/widget/LinearLayout;

    .line 49
    .line 50
    const v4, 0x7f0a0620

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    check-cast v4, Landroid/widget/RelativeLayout;

    .line 58
    .line 59
    iput-object v4, v3, Lh6/c$b$a;->c:Landroid/widget/RelativeLayout;

    .line 60
    .line 61
    invoke-virtual {v2, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    move-object v3, v2

    .line 70
    check-cast v3, Lh6/c$b$a;

    .line 71
    .line 72
    move-object/from16 v2, p2

    .line 73
    .line 74
    :goto_0
    new-instance v4, Lh6/c$c;

    .line 75
    .line 76
    iget-object v5, v0, Lh6/c$b;->d:Lh6/c;

    .line 77
    .line 78
    invoke-direct {v4, v5}, Lh6/c$c;-><init>(Lh6/c;)V

    .line 79
    .line 80
    .line 81
    iget-object v5, v0, Lh6/c$b;->d:Lh6/c;

    .line 82
    .line 83
    invoke-static {v5}, Lh6/c;->z1(Lh6/c;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    if-nez v5, :cond_1

    .line 88
    .line 89
    return-object v2

    .line 90
    :cond_1
    const v5, 0x7f0a0873

    .line 91
    .line 92
    .line 93
    const/4 v6, 0x4

    .line 94
    const v7, 0x7f0d02d4

    .line 95
    .line 96
    .line 97
    const/4 v8, 0x1

    .line 98
    const/4 v9, 0x0

    .line 99
    if-nez p1, :cond_2

    .line 100
    .line 101
    iget-object v10, v3, Lh6/c$b$a;->c:Landroid/widget/RelativeLayout;

    .line 102
    .line 103
    const/16 v11, 0x8

    .line 104
    .line 105
    invoke-virtual {v10, v11}, Landroid/view/View;->setVisibility(I)V

    .line 106
    .line 107
    .line 108
    new-instance v10, Landroid/widget/LinearLayout;

    .line 109
    .line 110
    iget-object v11, v0, Lh6/c$b;->d:Lh6/c;

    .line 111
    .line 112
    invoke-static {v11}, Lh6/c;->A1(Lh6/c;)Landroid/app/Activity;

    .line 113
    .line 114
    .line 115
    move-result-object v11

    .line 116
    invoke-direct {v10, v11}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v10, v9}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 120
    .line 121
    .line 122
    iget-object v11, v0, Lh6/c$b;->d:Lh6/c;

    .line 123
    .line 124
    invoke-virtual {v11}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 125
    .line 126
    .line 127
    move-result-object v11

    .line 128
    invoke-static {v11}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 129
    .line 130
    .line 131
    move-result-object v11

    .line 132
    invoke-virtual {v11, v7, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 133
    .line 134
    .line 135
    move-result-object v11

    .line 136
    iget-object v12, v0, Lh6/c$b;->c:Landroid/widget/LinearLayout$LayoutParams;

    .line 137
    .line 138
    invoke-virtual {v11, v12}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v11, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    check-cast v5, Landroid/widget/TextView;

    .line 146
    .line 147
    invoke-virtual {v10, v11, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 148
    .line 149
    .line 150
    iget-object v9, v0, Lh6/c$b;->d:Lh6/c;

    .line 151
    .line 152
    invoke-virtual {v9}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 153
    .line 154
    .line 155
    move-result-object v9

    .line 156
    invoke-static {v9}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 157
    .line 158
    .line 159
    move-result-object v9

    .line 160
    invoke-virtual {v9, v7, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 161
    .line 162
    .line 163
    move-result-object v9

    .line 164
    iget-object v11, v0, Lh6/c$b;->c:Landroid/widget/LinearLayout$LayoutParams;

    .line 165
    .line 166
    invoke-virtual {v9, v11}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v9, v6}, Landroid/view/View;->setVisibility(I)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v10, v9, v8}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 173
    .line 174
    .line 175
    iget-object v8, v0, Lh6/c$b;->d:Lh6/c;

    .line 176
    .line 177
    invoke-virtual {v8}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 178
    .line 179
    .line 180
    move-result-object v8

    .line 181
    invoke-static {v8}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    invoke-virtual {v8, v7, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    iget-object v7, v0, Lh6/c$b;->c:Landroid/widget/LinearLayout$LayoutParams;

    .line 190
    .line 191
    invoke-virtual {v1, v7}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 195
    .line 196
    .line 197
    const/4 v6, 0x2

    .line 198
    invoke-virtual {v10, v1, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 199
    .line 200
    .line 201
    new-instance v1, Lh6/c$a;

    .line 202
    .line 203
    iget-object v6, v0, Lh6/c$b;->d:Lh6/c;

    .line 204
    .line 205
    invoke-direct {v1, v6}, Lh6/c$a;-><init>(Lh6/c;)V

    .line 206
    .line 207
    .line 208
    new-instance v6, Ljava/lang/StringBuilder;

    .line 209
    .line 210
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 211
    .line 212
    .line 213
    const-string v7, "\u5168\u90e8"

    .line 214
    .line 215
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    iget-object v7, v0, Lh6/c$b;->d:Lh6/c;

    .line 219
    .line 220
    invoke-static {v7}, Lh6/c;->z1(Lh6/c;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;

    .line 221
    .line 222
    .line 223
    move-result-object v7

    .line 224
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;->getName()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v7

    .line 228
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v6

    .line 235
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v5, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v1, v6}, Lh6/c$a;->d(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    iget-object v4, v0, Lh6/c$b;->d:Lh6/c;

    .line 245
    .line 246
    invoke-static {v4}, Lh6/c;->z1(Lh6/c;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;

    .line 247
    .line 248
    .line 249
    move-result-object v4

    .line 250
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;->getId()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v4

    .line 254
    invoke-virtual {v1, v4}, Lh6/c$a;->e(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v5, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    iget-object v1, v3, Lh6/c$b$a;->b:Landroid/widget/LinearLayout;

    .line 261
    .line 262
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 263
    .line 264
    .line 265
    iget-object v1, v3, Lh6/c$b$a;->b:Landroid/widget/LinearLayout;

    .line 266
    .line 267
    invoke-virtual {v1, v10}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 268
    .line 269
    .line 270
    return-object v2

    .line 271
    :cond_2
    iget-object v10, v3, Lh6/c$b$a;->c:Landroid/widget/RelativeLayout;

    .line 272
    .line 273
    invoke-virtual {v10, v9}, Landroid/view/View;->setVisibility(I)V

    .line 274
    .line 275
    .line 276
    add-int/lit8 v10, p1, -0x1

    .line 277
    .line 278
    invoke-virtual {v0, v10}, Lh6/c$b;->getItem(I)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v10

    .line 282
    check-cast v10, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumGroupInfoBean;

    .line 283
    .line 284
    iget-object v11, v3, Lh6/c$b$a;->a:Landroid/widget/TextView;

    .line 285
    .line 286
    invoke-virtual {v10}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumGroupInfoBean;->getName()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v12

    .line 290
    invoke-virtual {v11, v12}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v10}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumGroupInfoBean;->getSubList()Ljava/util/List;

    .line 294
    .line 295
    .line 296
    move-result-object v10

    .line 297
    iget-object v11, v3, Lh6/c$b$a;->b:Landroid/widget/LinearLayout;

    .line 298
    .line 299
    invoke-virtual {v11}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 300
    .line 301
    .line 302
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 303
    .line 304
    .line 305
    move-result v11

    .line 306
    if-lez v11, :cond_7

    .line 307
    .line 308
    move-object v12, v1

    .line 309
    const/4 v11, 0x0

    .line 310
    :goto_1
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 311
    .line 312
    .line 313
    move-result v13

    .line 314
    if-ge v11, v13, :cond_7

    .line 315
    .line 316
    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v13

    .line 320
    check-cast v13, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumSubInfoBean;

    .line 321
    .line 322
    new-instance v14, Lh6/c$a;

    .line 323
    .line 324
    iget-object v15, v0, Lh6/c$b;->d:Lh6/c;

    .line 325
    .line 326
    invoke-direct {v14, v15}, Lh6/c$a;-><init>(Lh6/c;)V

    .line 327
    .line 328
    .line 329
    iget-object v15, v0, Lh6/c$b;->d:Lh6/c;

    .line 330
    .line 331
    invoke-virtual {v15}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 332
    .line 333
    .line 334
    move-result-object v15

    .line 335
    invoke-static {v15}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 336
    .line 337
    .line 338
    move-result-object v15

    .line 339
    invoke-virtual {v15, v7, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 340
    .line 341
    .line 342
    move-result-object v15

    .line 343
    invoke-virtual {v15, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 344
    .line 345
    .line 346
    move-result-object v16

    .line 347
    move-object/from16 v5, v16

    .line 348
    .line 349
    check-cast v5, Landroid/widget/TextView;

    .line 350
    .line 351
    invoke-virtual {v13}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumSubInfoBean;->getName()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v6

    .line 355
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 356
    .line 357
    .line 358
    const/16 v6, 0x11

    .line 359
    .line 360
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setGravity(I)V

    .line 361
    .line 362
    .line 363
    iget-object v6, v0, Lh6/c$b;->c:Landroid/widget/LinearLayout$LayoutParams;

    .line 364
    .line 365
    invoke-virtual {v15, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 366
    .line 367
    .line 368
    iget v6, v0, Lh6/c$b;->b:I

    .line 369
    .line 370
    rem-int v16, v11, v6

    .line 371
    .line 372
    if-nez v16, :cond_3

    .line 373
    .line 374
    new-instance v12, Landroid/widget/LinearLayout;

    .line 375
    .line 376
    iget-object v6, v0, Lh6/c$b;->d:Lh6/c;

    .line 377
    .line 378
    invoke-static {v6}, Lh6/c;->B1(Lh6/c;)Landroid/app/Activity;

    .line 379
    .line 380
    .line 381
    move-result-object v6

    .line 382
    invoke-direct {v12, v6}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v12, v9}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 386
    .line 387
    .line 388
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    .line 389
    .line 390
    const/4 v1, -0x1

    .line 391
    const/4 v7, -0x2

    .line 392
    invoke-direct {v6, v1, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v12, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v12, v15, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 399
    .line 400
    .line 401
    goto :goto_2

    .line 402
    :cond_3
    rem-int v1, v11, v6

    .line 403
    .line 404
    invoke-virtual {v12, v15, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 405
    .line 406
    .line 407
    :goto_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 408
    .line 409
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 410
    .line 411
    .line 412
    iget-object v6, v0, Lh6/c$b;->d:Lh6/c;

    .line 413
    .line 414
    invoke-static {v6}, Lh6/c;->z1(Lh6/c;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;

    .line 415
    .line 416
    .line 417
    move-result-object v6

    .line 418
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;->getName()Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v6

    .line 422
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 423
    .line 424
    .line 425
    const-string v6, "/"

    .line 426
    .line 427
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 428
    .line 429
    .line 430
    invoke-virtual {v13}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumSubInfoBean;->getName()Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v6

    .line 434
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 435
    .line 436
    .line 437
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v1

    .line 441
    invoke-virtual {v14, v1}, Lh6/c$a;->d(Ljava/lang/String;)V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v13}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumSubInfoBean;->getId()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    invoke-virtual {v14, v1}, Lh6/c$a;->f(Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v13}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumSubInfoBean;->getPid()Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object v1

    .line 455
    invoke-virtual {v14, v1}, Lh6/c$a;->e(Ljava/lang/String;)V

    .line 456
    .line 457
    .line 458
    invoke-virtual {v5, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 459
    .line 460
    .line 461
    invoke-virtual {v13}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumSubInfoBean;->getName()Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v1

    .line 465
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v5, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 469
    .line 470
    .line 471
    invoke-virtual {v5, v9}, Landroid/view/View;->setVisibility(I)V

    .line 472
    .line 473
    .line 474
    iget v1, v0, Lh6/c$b;->b:I

    .line 475
    .line 476
    rem-int v5, v11, v1

    .line 477
    .line 478
    sub-int/2addr v1, v8

    .line 479
    if-ne v5, v1, :cond_5

    .line 480
    .line 481
    iget-object v1, v3, Lh6/c$b$a;->b:Landroid/widget/LinearLayout;

    .line 482
    .line 483
    invoke-virtual {v1, v12}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 484
    .line 485
    .line 486
    :cond_4
    const/4 v7, 0x0

    .line 487
    const v13, 0x7f0d02d4

    .line 488
    .line 489
    .line 490
    const/4 v14, 0x4

    .line 491
    goto :goto_4

    .line 492
    :cond_5
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 493
    .line 494
    .line 495
    move-result v1

    .line 496
    sub-int/2addr v1, v8

    .line 497
    if-ne v11, v1, :cond_4

    .line 498
    .line 499
    iget v1, v0, Lh6/c$b;->b:I

    .line 500
    .line 501
    add-int/lit8 v5, v1, -0x1

    .line 502
    .line 503
    rem-int v1, v11, v1

    .line 504
    .line 505
    sub-int/2addr v5, v1

    .line 506
    const/4 v1, 0x0

    .line 507
    :goto_3
    if-ge v1, v5, :cond_6

    .line 508
    .line 509
    iget-object v6, v0, Lh6/c$b;->d:Lh6/c;

    .line 510
    .line 511
    invoke-virtual {v6}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 512
    .line 513
    .line 514
    move-result-object v6

    .line 515
    invoke-static {v6}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 516
    .line 517
    .line 518
    move-result-object v6

    .line 519
    const/4 v7, 0x0

    .line 520
    const v13, 0x7f0d02d4

    .line 521
    .line 522
    .line 523
    invoke-virtual {v6, v13, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 524
    .line 525
    .line 526
    move-result-object v6

    .line 527
    iget-object v14, v0, Lh6/c$b;->c:Landroid/widget/LinearLayout$LayoutParams;

    .line 528
    .line 529
    invoke-virtual {v6, v14}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 530
    .line 531
    .line 532
    const/4 v14, 0x4

    .line 533
    invoke-virtual {v6, v14}, Landroid/view/View;->setVisibility(I)V

    .line 534
    .line 535
    .line 536
    invoke-virtual {v12, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 537
    .line 538
    .line 539
    add-int/lit8 v1, v1, 0x1

    .line 540
    .line 541
    goto :goto_3

    .line 542
    :cond_6
    const/4 v7, 0x0

    .line 543
    const v13, 0x7f0d02d4

    .line 544
    .line 545
    .line 546
    const/4 v14, 0x4

    .line 547
    iget-object v1, v3, Lh6/c$b$a;->b:Landroid/widget/LinearLayout;

    .line 548
    .line 549
    invoke-virtual {v1, v12}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 550
    .line 551
    .line 552
    :goto_4
    add-int/lit8 v11, v11, 0x1

    .line 553
    .line 554
    move-object v1, v7

    .line 555
    const v5, 0x7f0a0873

    .line 556
    .line 557
    .line 558
    const/4 v6, 0x4

    .line 559
    const v7, 0x7f0d02d4

    .line 560
    .line 561
    .line 562
    goto/16 :goto_1

    .line 563
    .line 564
    :cond_7
    return-object v2
.end method

.method public notifyDataSetChanged()V
    .locals 1

    .line 1
    iget-object v0, p0, Lh6/c$b;->d:Lh6/c;

    .line 2
    .line 3
    invoke-static {v0}, Lh6/c;->C1(Lh6/c;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput v0, p0, Lh6/c$b;->b:I

    .line 8
    .line 9
    invoke-super {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 10
    .line 11
    .line 12
    return-void
.end method
