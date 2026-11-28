.class public Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter$GetA_P;,
        Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter$ShowContextMenu;,
        Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter$Response;,
        Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter$ExeTask;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "OnlinePlaylistInfoAdapt"

.field private static final TYPE_ITEM:I = 0x1

.field private static final TYPE_TITLE:I


# instance fields
.field private albumAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

.field private album_price:D

.field private canPayAlbum:Z

.field private isreferChace:Z

.field private list_musics:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;",
            ">;"
        }
    .end annotation
.end field

.field private mAlbumJsonObject:Lorg/json/JSONObject;

.field private mContext:Landroid/content/Context;

.field public mCurrentPlayPosition:I

.field public mLoadPlayPosition:I

.field private productId:J


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->list_musics:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mCurrentPlayPosition:I

    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mLoadPlayPosition:I

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->isreferChace:Z

    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->canPayAlbum:Z

    .line 20
    .line 21
    const-wide/16 v0, 0x0

    .line 22
    .line 23
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->album_price:D

    .line 24
    .line 25
    const-wide/16 v0, 0x0

    .line 26
    .line 27
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->productId:J

    .line 28
    .line 29
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 30
    .line 31
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->list_musics:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->list_musics:Ljava/util/List;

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

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->list_musics:Ljava/util/List;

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

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 10

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const p3, 0x7f0d0192

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    :cond_0
    const p3, 0x7f0a07dd

    .line 18
    .line 19
    .line 20
    invoke-static {p2, p3}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    check-cast p3, Landroid/widget/ImageView;

    .line 25
    .line 26
    const v0, 0x7f0a04b4

    .line 27
    .line 28
    .line 29
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/ImageView;

    .line 34
    .line 35
    const v1, 0x7f0a06cc

    .line 36
    .line 37
    .line 38
    invoke-static {p2, v1}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroid/widget/ImageView;

    .line 43
    .line 44
    new-instance v2, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter$GetA_P;

    .line 45
    .line 46
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter$GetA_P;-><init>(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    const v2, 0x7f0a04b5

    .line 53
    .line 54
    .line 55
    invoke-static {p2, v2}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Landroid/widget/TextView;

    .line 60
    .line 61
    const v3, 0x7f0a04b7

    .line 62
    .line 63
    .line 64
    invoke-static {p2, v3}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    check-cast v3, Landroid/widget/TextView;

    .line 69
    .line 70
    iget-object v4, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->list_musics:Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {v4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    check-cast v4, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;

    .line 77
    .line 78
    iget v5, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mLoadPlayPosition:I

    .line 79
    .line 80
    if-ne v5, p1, :cond_1

    .line 81
    .line 82
    iget-object v5, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 83
    .line 84
    invoke-static {v5, v2}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 85
    .line 86
    .line 87
    :cond_1
    iget-object v5, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->albumAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 88
    .line 89
    if-eqz v5, :cond_2

    .line 90
    .line 91
    iget-wide v5, v5, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->id:J

    .line 92
    .line 93
    invoke-virtual {v4}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->id()J

    .line 94
    .line 95
    .line 96
    move-result-wide v7

    .line 97
    cmp-long v9, v5, v7

    .line 98
    .line 99
    if-nez v9, :cond_2

    .line 100
    .line 101
    iget-object v5, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 102
    .line 103
    invoke-static {v5, v2}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 104
    .line 105
    .line 106
    :cond_2
    iget-object v5, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->albumAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 107
    .line 108
    if-eqz v5, :cond_3

    .line 109
    .line 110
    iget-wide v5, v5, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->id:J

    .line 111
    .line 112
    invoke-virtual {v4}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->id()J

    .line 113
    .line 114
    .line 115
    move-result-wide v7

    .line 116
    cmp-long v9, v5, v7

    .line 117
    .line 118
    if-eqz v9, :cond_4

    .line 119
    .line 120
    :cond_3
    invoke-static {v2}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    .line 121
    .line 122
    .line 123
    :cond_4
    invoke-virtual {v4}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->name()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    invoke-virtual {v4}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->artist()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    sget-object v7, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 132
    .line 133
    new-instance v8, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const-string v9, "  --  "

    .line 142
    .line 143
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v9, "      "

    .line 150
    .line 151
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v8, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {v7, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    new-instance p1, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter$ShowContextMenu;

    .line 165
    .line 166
    invoke-direct {p1, p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter$ShowContextMenu;-><init>(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v1, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 170
    .line 171
    .line 172
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 173
    .line 174
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-virtual {v4}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->albumimg()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-virtual {p1, v1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    sget-object v1, LO2/c;->f:LO2/c;

    .line 187
    .line 188
    invoke-virtual {p1, v1}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-virtual {p1, v0}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 193
    .line 194
    .line 195
    const/4 p1, 0x0

    .line 196
    const/16 v0, 0x10

    .line 197
    .line 198
    :try_start_0
    invoke-virtual {v4}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->audioFileList()Lorg/json/JSONArray;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    if-eqz v1, :cond_7

    .line 203
    .line 204
    const/4 v4, 0x0

    .line 205
    :goto_0
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 206
    .line 207
    .line 208
    move-result v7

    .line 209
    if-ge v4, v7, :cond_6

    .line 210
    .line 211
    invoke-virtual {v1, v4}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 212
    .line 213
    .line 214
    move-result-object v7

    .line 215
    const-string v8, "bitDepth"

    .line 216
    .line 217
    invoke-virtual {v7, v8}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 218
    .line 219
    .line 220
    move-result v7
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 221
    if-le v7, v0, :cond_5

    .line 222
    .line 223
    move v0, v7

    .line 224
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 225
    .line 226
    goto :goto_0

    .line 227
    :catch_0
    move-exception v1

    .line 228
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 229
    .line 230
    .line 231
    :cond_6
    const/16 v1, 0x18

    .line 232
    .line 233
    if-ne v0, v1, :cond_7

    .line 234
    .line 235
    const v0, 0x7f0801b6

    .line 236
    .line 237
    .line 238
    invoke-virtual {p3, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {p3, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 242
    .line 243
    .line 244
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    const v1, 0x7f0603d8

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0, p3, v1}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 252
    .line 253
    .line 254
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    invoke-virtual {v0, p3, p1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 259
    .line 260
    .line 261
    goto :goto_1

    .line 262
    :cond_7
    const/16 p1, 0x8

    .line 263
    .line 264
    invoke-virtual {p3, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 265
    .line 266
    .line 267
    :goto_1
    const p1, 0x7f130737

    .line 268
    .line 269
    .line 270
    if-nez v5, :cond_8

    .line 271
    .line 272
    iget-object p3, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 273
    .line 274
    invoke-virtual {p3, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v5

    .line 278
    :cond_8
    if-nez v6, :cond_9

    .line 279
    .line 280
    iget-object p3, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 281
    .line 282
    invoke-virtual {p3, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v6

    .line 286
    :cond_9
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v3, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 290
    .line 291
    .line 292
    return-object p2
.end method

.method public getViewTypeCount()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public setCurrentPlayPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mCurrentPlayPosition:I

    .line 2
    .line 3
    return-void
.end method

.method public setData(Ljava/util/List;ZDJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;",
            ">;ZDJ)V"
        }
    .end annotation

    .line 1
    iput-boolean p2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->canPayAlbum:Z

    .line 2
    .line 3
    iput-wide p3, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->album_price:D

    .line 4
    .line 5
    iput-wide p5, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->productId:J

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->list_musics:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {p2}, Ljava/util/List;->clear()V

    .line 13
    .line 14
    .line 15
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->list_musics:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {p2, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public setLoadPlayPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mLoadPlayPosition:I

    .line 2
    .line 3
    return-void
.end method

.method public showPaySongDialog(I)V
    .locals 4

    .line 1
    new-instance p1, LP6/A;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    const v1, 0x7f140154

    .line 6
    .line 7
    .line 8
    invoke-direct {p1, v0, v1}, LP6/A;-><init>(Landroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    const v2, 0x7f1304d3

    .line 20
    .line 21
    .line 22
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Landroid/widget/TextView;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    invoke-direct {v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 37
    .line 38
    const v2, 0x7f1306e2

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 49
    .line 50
    const/4 v2, -0x2

    .line 51
    invoke-direct {v1, v2, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 52
    .line 53
    .line 54
    const/16 v2, 0x14

    .line 55
    .line 56
    const/16 v3, 0x1e

    .line 57
    .line 58
    invoke-virtual {v1, v2, v3, v2, v3}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v0}, LP6/A;->p(Landroid/view/View;)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 68
    .line 69
    new-instance v1, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter$1;

    .line 70
    .line 71
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter$1;-><init>(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;LP6/A;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 78
    .line 79
    new-instance v1, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter$2;

    .line 80
    .line 81
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter$2;-><init>(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;LP6/A;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, LP6/A;->show()V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public updateCurPlayAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->albumAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 2
    .line 3
    return-void
.end method
