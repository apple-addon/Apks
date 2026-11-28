.class public Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;,
        Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$OnOptionClickListener;,
        Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$OnItemClickListener;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;",
        "Landroid/view/View$OnClickListener;"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "onBindViewHolder"


# instance fields
.field private beanList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation
.end field

.field private mContext:Landroid/content/Context;

.field public mCurrentPlayPosition:I

.field public mLoadPlayPosition:I

.field private mOnOptionClickListener:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$OnOptionClickListener;

.field private mPlayAudioInfoId:J

.field private mType:Ljava/lang/String;

.field private onItemClickListener:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$OnItemClickListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->beanList:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mCurrentPlayPosition:I

    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mLoadPlayPosition:I

    .line 15
    .line 16
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mContext:Landroid/content/Context;

    .line 17
    .line 18
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mType:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->beanList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 8
    .param p2    # I
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "RecyclerView"
            }
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->optionImageView:Landroid/widget/ImageView;

    .line 4
    .line 5
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mType:Ljava/lang/String;

    .line 13
    .line 14
    const-string v1, "TRACKS"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_6

    .line 21
    .line 22
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->beanList:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Lorg/json/JSONObject;

    .line 31
    .line 32
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->secondaryText:Landroid/widget/TextView;

    .line 36
    .line 37
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->artistname:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->primaryText:Landroid/widget/TextView;

    .line 43
    .line 44
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->name:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    iget v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mLoadPlayPosition:I

    .line 50
    .line 51
    if-ne v1, p2, :cond_0

    .line 52
    .line 53
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mContext:Landroid/content/Context;

    .line 54
    .line 55
    iget-object v2, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->primaryText:Landroid/widget/TextView;

    .line 56
    .line 57
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 58
    .line 59
    .line 60
    :cond_0
    iget-wide v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mPlayAudioInfoId:J

    .line 61
    .line 62
    const-wide/16 v3, -0x1

    .line 63
    .line 64
    cmp-long v5, v1, v3

    .line 65
    .line 66
    if-eqz v5, :cond_1

    .line 67
    .line 68
    iget-wide v5, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->contentid:J

    .line 69
    .line 70
    cmp-long v7, v5, v1

    .line 71
    .line 72
    if-nez v7, :cond_1

    .line 73
    .line 74
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mContext:Landroid/content/Context;

    .line 75
    .line 76
    iget-object v2, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->primaryText:Landroid/widget/TextView;

    .line 77
    .line 78
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 79
    .line 80
    .line 81
    iput p2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mCurrentPlayPosition:I

    .line 82
    .line 83
    iget v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mLoadPlayPosition:I

    .line 84
    .line 85
    if-ne v1, p2, :cond_1

    .line 86
    .line 87
    const/4 v1, -0x1

    .line 88
    iput v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mLoadPlayPosition:I

    .line 89
    .line 90
    :cond_1
    iget v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mCurrentPlayPosition:I

    .line 91
    .line 92
    if-eq v1, p2, :cond_2

    .line 93
    .line 94
    iget v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mLoadPlayPosition:I

    .line 95
    .line 96
    if-ne v1, p2, :cond_4

    .line 97
    .line 98
    :cond_2
    iget-wide v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mPlayAudioInfoId:J

    .line 99
    .line 100
    cmp-long v5, v1, v3

    .line 101
    .line 102
    if-eqz v5, :cond_3

    .line 103
    .line 104
    iget-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->contentid:J

    .line 105
    .line 106
    cmp-long v5, v3, v1

    .line 107
    .line 108
    if-eqz v5, :cond_5

    .line 109
    .line 110
    :cond_3
    iget v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mLoadPlayPosition:I

    .line 111
    .line 112
    if-eq v1, p2, :cond_5

    .line 113
    .line 114
    :cond_4
    iget-object v1, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->primaryText:Landroid/widget/TextView;

    .line 115
    .line 116
    const/4 v2, 0x0

    .line 117
    invoke-virtual {v1, v2, v2, v2, v2}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 118
    .line 119
    .line 120
    :cond_5
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->albumimg:Ljava/lang/String;

    .line 121
    .line 122
    iget-object v1, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->optionImageView:Landroid/widget/ImageView;

    .line 123
    .line 124
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 125
    .line 126
    .line 127
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mContext:Landroid/content/Context;

    .line 128
    .line 129
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    if-eqz v1, :cond_9

    .line 134
    .line 135
    iget-object v1, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->optionImageView:Landroid/widget/ImageView;

    .line 136
    .line 137
    const/4 v2, 0x1

    .line 138
    invoke-virtual {v1, v2}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 139
    .line 140
    .line 141
    goto/16 :goto_0

    .line 142
    .line 143
    :cond_6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mType:Ljava/lang/String;

    .line 144
    .line 145
    const-string v1, "ALBUMS"

    .line 146
    .line 147
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    const/4 v1, 0x2

    .line 152
    const v2, 0x7f080429

    .line 153
    .line 154
    .line 155
    if-eqz v0, :cond_7

    .line 156
    .line 157
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->beanList:Ljava/util/List;

    .line 158
    .line 159
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    check-cast v0, Lorg/json/JSONObject;

    .line 164
    .line 165
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->createForSearchAlbum(Lorg/json/JSONObject;)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    iget-object v3, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->secondaryText:Landroid/widget/TextView;

    .line 170
    .line 171
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 174
    .line 175
    .line 176
    iget-object v3, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->primaryText:Landroid/widget/TextView;

    .line 177
    .line 178
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 179
    .line 180
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 181
    .line 182
    .line 183
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    iget-object v4, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->optionImageView:Landroid/widget/ImageView;

    .line 188
    .line 189
    invoke-virtual {v3, v4, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 190
    .line 191
    .line 192
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 193
    .line 194
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mContext:Landroid/content/Context;

    .line 195
    .line 196
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    if-eqz v2, :cond_9

    .line 201
    .line 202
    iget-object v2, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->optionImageView:Landroid/widget/ImageView;

    .line 203
    .line 204
    invoke-virtual {v2, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 205
    .line 206
    .line 207
    goto :goto_0

    .line 208
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mType:Ljava/lang/String;

    .line 209
    .line 210
    const-string v3, "ARTISTS"

    .line 211
    .line 212
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    if-eqz v0, :cond_8

    .line 217
    .line 218
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->beanList:Ljava/util/List;

    .line 219
    .line 220
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    check-cast v0, Lorg/json/JSONObject;

    .line 225
    .line 226
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->createForSearchArtist(Lorg/json/JSONObject;)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    iget-object v3, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->secondaryText:Landroid/widget/TextView;

    .line 231
    .line 232
    const/16 v4, 0x8

    .line 233
    .line 234
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 235
    .line 236
    .line 237
    iget-object v3, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->primaryText:Landroid/widget/TextView;

    .line 238
    .line 239
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 240
    .line 241
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 242
    .line 243
    .line 244
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 245
    .line 246
    .line 247
    move-result-object v3

    .line 248
    iget-object v4, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->optionImageView:Landroid/widget/ImageView;

    .line 249
    .line 250
    invoke-virtual {v3, v4, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 251
    .line 252
    .line 253
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 254
    .line 255
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mContext:Landroid/content/Context;

    .line 256
    .line 257
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 258
    .line 259
    .line 260
    move-result v2

    .line 261
    if-eqz v2, :cond_9

    .line 262
    .line 263
    iget-object v2, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->optionImageView:Landroid/widget/ImageView;

    .line 264
    .line 265
    invoke-virtual {v2, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 266
    .line 267
    .line 268
    goto :goto_0

    .line 269
    :cond_8
    const-string v0, ""

    .line 270
    .line 271
    :cond_9
    :goto_0
    iget-object v1, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->containerView:Landroid/widget/RelativeLayout;

    .line 272
    .line 273
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 274
    .line 275
    .line 276
    move-result-object p2

    .line 277
    invoke-virtual {v1, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mContext:Landroid/content/Context;

    .line 281
    .line 282
    invoke-static {p2}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 283
    .line 284
    .line 285
    move-result-object p2

    .line 286
    invoke-virtual {p2, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 287
    .line 288
    .line 289
    move-result-object p2

    .line 290
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    const v1, 0x7f080492

    .line 295
    .line 296
    .line 297
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    invoke-virtual {p2, v0}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 302
    .line 303
    .line 304
    move-result-object p2

    .line 305
    sget-object v0, LO2/c;->c:LO2/c;

    .line 306
    .line 307
    invoke-virtual {p2, v0}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 308
    .line 309
    .line 310
    move-result-object p2

    .line 311
    iget-object p1, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->coverView:Landroid/widget/ImageView;

    .line 312
    .line 313
    invoke-virtual {p2, p1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 314
    .line 315
    .line 316
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const v1, 0x7f0a005d

    .line 16
    .line 17
    .line 18
    if-eq p1, v1, :cond_1

    .line 19
    .line 20
    const v1, 0x7f0a06cc

    .line 21
    .line 22
    .line 23
    if-eq p1, v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mOnOptionClickListener:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$OnOptionClickListener;

    .line 27
    .line 28
    if-eqz p1, :cond_2

    .line 29
    .line 30
    invoke-interface {p1, v0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$OnOptionClickListener;->onOptionClick(I)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->onItemClickListener:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$OnItemClickListener;

    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    invoke-interface {p1, v0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$OnItemClickListener;->OnItemClick(I)V

    .line 39
    .line 40
    .line 41
    :cond_2
    :goto_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const p2, 0x7f0d02d7

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const p2, 0x7f0a005d

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 23
    .line 24
    .line 25
    new-instance p2, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;

    .line 26
    .line 27
    invoke-direct {p2, p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;-><init>(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    return-object p2
.end method

.method public setCurrentPlayPosition(I)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mCurrentPlayPosition:I

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const-wide/16 v0, -0x1

    .line 25
    .line 26
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mPlayAudioInfoId:J

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    :goto_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Ljava/lang/Long;

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mPlayAudioInfoId:J

    .line 42
    .line 43
    :goto_1
    return-void
.end method

.method public setData(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->beanList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->beanList:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setLoadPlayPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mLoadPlayPosition:I

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemClickListener(Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$OnItemClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->onItemClickListener:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$OnItemClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnOptionClickListener(Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$OnOptionClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mOnOptionClickListener:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$OnOptionClickListener;

    .line 2
    .line 3
    return-void
.end method
