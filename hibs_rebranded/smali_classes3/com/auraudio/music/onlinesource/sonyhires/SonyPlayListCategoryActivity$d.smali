.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistGroupInfoBean;",
            ">;"
        }
    .end annotation
.end field

.field public b:I

.field public c:Landroid/widget/LinearLayout$LayoutParams;

.field public final synthetic d:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->d:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;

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
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->a:Ljava/util/List;

    .line 12
    .line 13
    const/4 p1, 0x3

    .line 14
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->b:I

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
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->c:Landroid/widget/LinearLayout$LayoutParams;

    .line 25
    .line 26
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->b(Ljava/util/List;)V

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
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistGroupInfoBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->a:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->a:Ljava/util/List;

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
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->a:Ljava/util/List;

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

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->a:Ljava/util/List;

    .line 4
    .line 5
    move/from16 v2, p1

    .line 6
    .line 7
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistGroupInfoBean;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    if-nez p2, :cond_0

    .line 15
    .line 16
    iget-object v3, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->d:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;

    .line 17
    .line 18
    invoke-static {v3}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;)Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-static {v3}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const v4, 0x7f0d02b6

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3, v4, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    new-instance v4, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d$a;

    .line 34
    .line 35
    invoke-direct {v4, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;)V

    .line 36
    .line 37
    .line 38
    const v5, 0x7f0a06dd

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    check-cast v5, Landroid/widget/TextView;

    .line 46
    .line 47
    iput-object v5, v4, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d$a;->a:Landroid/widget/TextView;

    .line 48
    .line 49
    const v5, 0x7f0a06df

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    check-cast v5, Landroid/widget/LinearLayout;

    .line 57
    .line 58
    iput-object v5, v4, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d$a;->b:Landroid/widget/LinearLayout;

    .line 59
    .line 60
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    move-object v4, v3

    .line 69
    check-cast v4, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d$a;

    .line 70
    .line 71
    move-object/from16 v3, p2

    .line 72
    .line 73
    :goto_0
    iget-object v5, v4, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d$a;->a:Landroid/widget/TextView;

    .line 74
    .line 75
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistGroupInfoBean;->getName()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    iget-object v5, v4, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d$a;->b:Landroid/widget/LinearLayout;

    .line 83
    .line 84
    invoke-virtual {v5}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistGroupInfoBean;->getSubCategoryList()Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    if-lez v6, :cond_5

    .line 96
    .line 97
    new-instance v6, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$c;

    .line 98
    .line 99
    iget-object v7, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->d:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;

    .line 100
    .line 101
    invoke-direct {v6, v7}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;)V

    .line 102
    .line 103
    .line 104
    const/4 v7, 0x0

    .line 105
    move-object v9, v2

    .line 106
    const/4 v8, 0x0

    .line 107
    :goto_1
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistGroupInfoBean;->getSubCategoryList()Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object v10

    .line 111
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    if-ge v8, v10, :cond_5

    .line 116
    .line 117
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v10

    .line 121
    check-cast v10, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistSubInfoBean;

    .line 122
    .line 123
    new-instance v11, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$e;

    .line 124
    .line 125
    iget-object v12, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->d:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;

    .line 126
    .line 127
    invoke-direct {v11, v12}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$e;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;)V

    .line 128
    .line 129
    .line 130
    iget-object v12, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->d:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;

    .line 131
    .line 132
    invoke-static {v12}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 133
    .line 134
    .line 135
    move-result-object v12

    .line 136
    const v13, 0x7f0d02d4

    .line 137
    .line 138
    .line 139
    invoke-virtual {v12, v13, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object v12

    .line 143
    const v14, 0x7f0a0873

    .line 144
    .line 145
    .line 146
    invoke-virtual {v12, v14}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 147
    .line 148
    .line 149
    move-result-object v14

    .line 150
    check-cast v14, Landroid/widget/TextView;

    .line 151
    .line 152
    iget-object v15, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->c:Landroid/widget/LinearLayout$LayoutParams;

    .line 153
    .line 154
    invoke-virtual {v12, v15}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 155
    .line 156
    .line 157
    new-instance v15, Ljava/lang/StringBuilder;

    .line 158
    .line 159
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 160
    .line 161
    .line 162
    const-string v2, "\u6b4c\u5355/"

    .line 163
    .line 164
    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistGroupInfoBean;->getName()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    const-string v2, "/"

    .line 175
    .line 176
    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v10}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistSubInfoBean;->getName()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    invoke-virtual {v11, v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$e;->c(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v10}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistSubInfoBean;->getId()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    invoke-virtual {v11, v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$e;->d(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v14, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v10}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistSubInfoBean;->getName()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    invoke-virtual {v14, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v14, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 211
    .line 212
    .line 213
    iget v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->b:I

    .line 214
    .line 215
    rem-int v10, v8, v2

    .line 216
    .line 217
    if-nez v10, :cond_1

    .line 218
    .line 219
    new-instance v9, Landroid/widget/LinearLayout;

    .line 220
    .line 221
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->d:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;

    .line 222
    .line 223
    invoke-direct {v9, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v9, v7}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 227
    .line 228
    .line 229
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    .line 230
    .line 231
    const/4 v10, -0x1

    .line 232
    const/4 v11, -0x2

    .line 233
    invoke-direct {v2, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v9, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 237
    .line 238
    .line 239
    iget v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->b:I

    .line 240
    .line 241
    rem-int v2, v8, v2

    .line 242
    .line 243
    invoke-virtual {v9, v12, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 244
    .line 245
    .line 246
    goto :goto_2

    .line 247
    :cond_1
    rem-int v2, v8, v2

    .line 248
    .line 249
    invoke-virtual {v9, v12, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 250
    .line 251
    .line 252
    :goto_2
    iget v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->b:I

    .line 253
    .line 254
    rem-int v10, v8, v2

    .line 255
    .line 256
    add-int/lit8 v2, v2, -0x1

    .line 257
    .line 258
    if-ne v10, v2, :cond_3

    .line 259
    .line 260
    iget-object v2, v4, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d$a;->b:Landroid/widget/LinearLayout;

    .line 261
    .line 262
    invoke-virtual {v2, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 263
    .line 264
    .line 265
    :cond_2
    const/4 v12, 0x0

    .line 266
    goto :goto_4

    .line 267
    :cond_3
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 268
    .line 269
    .line 270
    move-result v2

    .line 271
    add-int/lit8 v2, v2, -0x1

    .line 272
    .line 273
    if-ne v8, v2, :cond_2

    .line 274
    .line 275
    iget v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->b:I

    .line 276
    .line 277
    add-int/lit8 v10, v2, -0x1

    .line 278
    .line 279
    rem-int v2, v8, v2

    .line 280
    .line 281
    sub-int/2addr v10, v2

    .line 282
    const/4 v2, 0x0

    .line 283
    :goto_3
    if-ge v2, v10, :cond_4

    .line 284
    .line 285
    iget-object v11, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->d:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;

    .line 286
    .line 287
    invoke-static {v11}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 288
    .line 289
    .line 290
    move-result-object v11

    .line 291
    const/4 v12, 0x0

    .line 292
    invoke-virtual {v11, v13, v12}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 293
    .line 294
    .line 295
    move-result-object v11

    .line 296
    iget-object v14, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->c:Landroid/widget/LinearLayout$LayoutParams;

    .line 297
    .line 298
    invoke-virtual {v11, v14}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 299
    .line 300
    .line 301
    const/4 v14, 0x4

    .line 302
    invoke-virtual {v11, v14}, Landroid/view/View;->setVisibility(I)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v9, v11}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 306
    .line 307
    .line 308
    add-int/lit8 v2, v2, 0x1

    .line 309
    .line 310
    goto :goto_3

    .line 311
    :cond_4
    const/4 v12, 0x0

    .line 312
    iget-object v2, v4, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d$a;->b:Landroid/widget/LinearLayout;

    .line 313
    .line 314
    invoke-virtual {v2, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 315
    .line 316
    .line 317
    :goto_4
    add-int/lit8 v8, v8, 0x1

    .line 318
    .line 319
    move-object v2, v12

    .line 320
    goto/16 :goto_1

    .line 321
    .line 322
    :cond_5
    return-object v3
.end method

.method public notifyDataSetChanged()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->d:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$d;->b:I

    .line 8
    .line 9
    invoke-super {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 10
    .line 11
    .line 12
    return-void
.end method
