.class public Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$GetA_P;,
        Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$ShowContextMenu;,
        Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$Response;,
        Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$ExeTask;
    }
.end annotation


# static fields
.field private static final TYPE_ITEM:I = 0x1

.field private static final TYPE_TITLE:I


# instance fields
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

.field private mListView:Lcom/auraudio/music/dingfang/ListViewForScrollview;

.field public mLoadPlayPosition:I

.field private productId:J


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/dingfang/ListViewForScrollview;)V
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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->list_musics:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mCurrentPlayPosition:I

    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mLoadPlayPosition:I

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->isreferChace:Z

    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->canPayAlbum:Z

    .line 20
    .line 21
    const-wide/16 v0, 0x0

    .line 22
    .line 23
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->album_price:D

    .line 24
    .line 25
    const-wide/16 v0, 0x0

    .line 26
    .line 27
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->productId:J

    .line 28
    .line 29
    iput-object p1, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 30
    .line 31
    iput-object p2, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mListView:Lcom/auraudio/music/dingfang/ListViewForScrollview;

    .line 32
    .line 33
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;)Lorg/json/JSONObject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mAlbumJsonObject:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->list_musics:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->list_musics:Ljava/util/List;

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
    .locals 9

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const p3, 0x7f0d0188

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
    iget-object p3, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mListView:Lcom/auraudio/music/dingfang/ListViewForScrollview;

    .line 18
    .line 19
    iget-boolean p3, p3, Lcom/auraudio/music/dingfang/ListViewForScrollview;->isOnMeasure:Z

    .line 20
    .line 21
    if-nez p3, :cond_8

    .line 22
    .line 23
    const p3, 0x7f0a07dd

    .line 24
    .line 25
    .line 26
    invoke-static {p2, p3}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    check-cast p3, Landroid/widget/ImageView;

    .line 31
    .line 32
    const v0, 0x7f0a06cc

    .line 33
    .line 34
    .line 35
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroid/widget/ImageView;

    .line 40
    .line 41
    new-instance v1, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$GetA_P;

    .line 42
    .line 43
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$GetA_P;-><init>(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    const v1, 0x7f0a04b5

    .line 50
    .line 51
    .line 52
    invoke-static {p2, v1}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Landroid/widget/TextView;

    .line 57
    .line 58
    const v2, 0x7f0a04b7

    .line 59
    .line 60
    .line 61
    invoke-static {p2, v2}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    check-cast v2, Landroid/widget/TextView;

    .line 66
    .line 67
    iget v3, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mLoadPlayPosition:I

    .line 68
    .line 69
    if-ne v3, p1, :cond_1

    .line 70
    .line 71
    iget-object v3, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 72
    .line 73
    invoke-static {v3, v1}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    iget v3, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mCurrentPlayPosition:I

    .line 77
    .line 78
    if-ne v3, p1, :cond_2

    .line 79
    .line 80
    iget-object v3, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 81
    .line 82
    invoke-static {v3, v1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 83
    .line 84
    .line 85
    :cond_2
    iget-object v3, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->list_musics:Ljava/util/List;

    .line 86
    .line 87
    invoke-interface {v3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    check-cast v3, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;

    .line 92
    .line 93
    invoke-virtual {v3}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->name()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    invoke-virtual {v3}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->artist()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    sget-object v6, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 102
    .line 103
    new-instance v7, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string v8, "  --  "

    .line 112
    .line 113
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string v8, "      "

    .line 120
    .line 121
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {v6, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    new-instance p1, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$ShowContextMenu;

    .line 135
    .line 136
    invoke-direct {p1, p0}, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$ShowContextMenu;-><init>(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 140
    .line 141
    .line 142
    const/4 p1, 0x0

    .line 143
    const/16 v0, 0x10

    .line 144
    .line 145
    :try_start_0
    invoke-virtual {v3}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->audioFileList()Lorg/json/JSONArray;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    if-eqz v3, :cond_5

    .line 150
    .line 151
    const/4 v6, 0x0

    .line 152
    :goto_0
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 153
    .line 154
    .line 155
    move-result v7

    .line 156
    if-ge v6, v7, :cond_4

    .line 157
    .line 158
    invoke-virtual {v3, v6}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 159
    .line 160
    .line 161
    move-result-object v7

    .line 162
    const-string v8, "bitDepth"

    .line 163
    .line 164
    invoke-virtual {v7, v8}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 165
    .line 166
    .line 167
    move-result v7
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 168
    if-le v7, v0, :cond_3

    .line 169
    .line 170
    move v0, v7

    .line 171
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 172
    .line 173
    goto :goto_0

    .line 174
    :catch_0
    move-exception v3

    .line 175
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 176
    .line 177
    .line 178
    :cond_4
    const/16 v3, 0x18

    .line 179
    .line 180
    if-ne v0, v3, :cond_5

    .line 181
    .line 182
    const v0, 0x7f0801b6

    .line 183
    .line 184
    .line 185
    invoke-virtual {p3, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p3, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 189
    .line 190
    .line 191
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    const v3, 0x7f0603d8

    .line 196
    .line 197
    .line 198
    invoke-virtual {v0, p3, v3}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 199
    .line 200
    .line 201
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-virtual {v0, p3, p1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 206
    .line 207
    .line 208
    goto :goto_1

    .line 209
    :cond_5
    const/16 p1, 0x8

    .line 210
    .line 211
    invoke-virtual {p3, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 212
    .line 213
    .line 214
    :goto_1
    const p1, 0x7f130737

    .line 215
    .line 216
    .line 217
    if-nez v4, :cond_6

    .line 218
    .line 219
    iget-object p3, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 220
    .line 221
    invoke-virtual {p3, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    :cond_6
    if-nez v5, :cond_7

    .line 226
    .line 227
    iget-object p3, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 228
    .line 229
    invoke-virtual {p3, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v5

    .line 233
    :cond_7
    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 237
    .line 238
    .line 239
    :cond_8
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
    iput p1, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mCurrentPlayPosition:I

    .line 2
    .line 3
    return-void
.end method

.method public setData(Ljava/util/Set;ZDJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;",
            ">;ZDJ)V"
        }
    .end annotation

    .line 1
    iput-boolean p2, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->canPayAlbum:Z

    .line 2
    .line 3
    iput-wide p3, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->album_price:D

    .line 4
    .line 5
    iput-wide p5, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->productId:J

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->list_musics:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {p2}, Ljava/util/List;->clear()V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_1

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;

    .line 30
    .line 31
    iget-object p3, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->list_musics:Ljava/util/List;

    .line 32
    .line 33
    invoke-interface {p3, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    return-void
.end method

.method public setLoadPlayPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mLoadPlayPosition:I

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mContext:Landroid/content/Context;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mContext:Landroid/content/Context;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    invoke-direct {v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->mContext:Landroid/content/Context;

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
    new-instance v1, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$1;

    .line 70
    .line 71
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$1;-><init>(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;LP6/A;)V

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
    new-instance v1, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$2;

    .line 80
    .line 81
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$2;-><init>(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;LP6/A;)V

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
