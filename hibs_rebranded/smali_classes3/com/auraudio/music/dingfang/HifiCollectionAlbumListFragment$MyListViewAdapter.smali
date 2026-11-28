.class Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyListViewAdapter"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter$ViewHolder;
    }
.end annotation


# instance fields
.field private albumlist:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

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
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;->albumlist:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;->setData(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private setData(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;->albumlist:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;->albumlist:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isDingFanAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 26
    .line 27
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ALBUMID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Ljava/lang/Long;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 36
    .line 37
    .line 38
    move-result-wide v1

    .line 39
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$1102(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;J)J

    .line 40
    .line 41
    .line 42
    :cond_0
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 43
    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;->albumlist:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;->albumlist:Ljava/util/List;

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
    .locals 6

    .line 1
    const/4 p3, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 5
    .line 6
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const v0, 0x7f0d0294

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance v0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter$ViewHolder;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter$ViewHolder;-><init>(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;)V

    .line 24
    .line 25
    .line 26
    const v1, 0x7f0a04b5

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Landroid/widget/TextView;

    .line 34
    .line 35
    iput-object v1, v0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 36
    .line 37
    const v1, 0x7f0a04b7

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Landroid/widget/TextView;

    .line 45
    .line 46
    iput-object v1, v0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter$ViewHolder;->singerclassify_title_tv:Landroid/widget/TextView;

    .line 47
    .line 48
    const v1, 0x7f0a026e

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Landroid/widget/TextView;

    .line 56
    .line 57
    iput-object v1, v0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter$ViewHolder;->singerclassify_count:Landroid/widget/TextView;

    .line 58
    .line 59
    const v1, 0x7f0a04b4

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Landroid/widget/ImageView;

    .line 67
    .line 68
    iput-object v1, v0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter$ViewHolder;->singerclassify_image:Landroid/widget/ImageView;

    .line 69
    .line 70
    invoke-virtual {p2, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter$ViewHolder;

    .line 79
    .line 80
    :goto_0
    new-instance v1, Lcom/auraudio/music/dingfang/CollectionAlbumInfo;

    .line 81
    .line 82
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;->albumlist:Ljava/util/List;

    .line 83
    .line 84
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    check-cast p1, Lorg/json/JSONObject;

    .line 89
    .line 90
    invoke-direct {v1, p1}, Lcom/auraudio/music/dingfang/CollectionAlbumInfo;-><init>(Lorg/json/JSONObject;)V

    .line 91
    .line 92
    .line 93
    iget-object p1, v0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 94
    .line 95
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/CollectionAlbumInfo;->name()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 100
    .line 101
    .line 102
    iget-object p1, v0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter$ViewHolder;->singerclassify_title_tv:Landroid/widget/TextView;

    .line 103
    .line 104
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/CollectionAlbumInfo;->artistname()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 109
    .line 110
    .line 111
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 112
    .line 113
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$1100(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)J

    .line 114
    .line 115
    .line 116
    move-result-wide v2

    .line 117
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/CollectionAlbumInfo;->albumId()J

    .line 118
    .line 119
    .line 120
    move-result-wide v4

    .line 121
    cmp-long p1, v2, v4

    .line 122
    .line 123
    if-nez p1, :cond_1

    .line 124
    .line 125
    const/4 p1, 0x1

    .line 126
    goto :goto_1

    .line 127
    :cond_1
    const/4 p1, 0x0

    .line 128
    :goto_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 131
    .line 132
    .line 133
    const-string v3, "getView: "

    .line 134
    .line 135
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    iget-object v3, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 139
    .line 140
    invoke-static {v3}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$1100(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)J

    .line 141
    .line 142
    .line 143
    move-result-wide v3

    .line 144
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string v3, "--"

    .line 148
    .line 149
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/CollectionAlbumInfo;->albumId()J

    .line 153
    .line 154
    .line 155
    move-result-wide v4

    .line 156
    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    const-string v3, "updateData"

    .line 170
    .line 171
    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 172
    .line 173
    .line 174
    if-eqz p1, :cond_2

    .line 175
    .line 176
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 177
    .line 178
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$1200(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Landroid/content/Context;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    iget-object p3, v0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 183
    .line 184
    invoke-static {p1, p3}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 185
    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_2
    iget-object p1, v0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 189
    .line 190
    invoke-virtual {p1, p3, p3, p3, p3}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 191
    .line 192
    .line 193
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 194
    .line 195
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/CollectionAlbumInfo;->imgurl()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p3

    .line 199
    iget-object v0, v0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter$ViewHolder;->singerclassify_image:Landroid/widget/ImageView;

    .line 200
    .line 201
    invoke-static {p1, p3, v0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$1300(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 202
    .line 203
    .line 204
    return-object p2
.end method
