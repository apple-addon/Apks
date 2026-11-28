.class Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyListViewAdapter"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;
    }
.end annotation


# instance fields
.field public mCurrentPlayPosition:I

.field public mLoadPlayPosition:I

.field private mPlayAudioInfoId:J

.field private mTrackList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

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
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mTrackList:Ljava/util/List;

    .line 12
    .line 13
    const/4 p1, -0x1

    .line 14
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mCurrentPlayPosition:I

    .line 15
    .line 16
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mLoadPlayPosition:I

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->setData(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private setData(Ljava/util/List;)V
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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mTrackList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mTrackList:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mTrackList:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mTrackList:Ljava/util/List;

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
    .locals 9

    .line 1
    const/4 p3, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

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
    const v0, 0x7f0d029b

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;-><init>(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;)V

    .line 24
    .line 25
    .line 26
    const v1, 0x7f0a04b4

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Landroid/widget/ImageView;

    .line 34
    .line 35
    iput-object v1, v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;->singerclassify_title_iv:Landroid/widget/ImageView;

    .line 36
    .line 37
    const v1, 0x7f0a04b5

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
    iput-object v1, v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 47
    .line 48
    const v1, 0x7f0a04b7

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
    iput-object v1, v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;->singerclassify_title_tv:Landroid/widget/TextView;

    .line 58
    .line 59
    const v1, 0x7f0a04b9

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
    iput-object v1, v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;->singerclassify_mmq_iv:Landroid/widget/ImageView;

    .line 69
    .line 70
    const v1, 0x7f0a06cc

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Landroid/widget/ImageView;

    .line 78
    .line 79
    iput-object v1, v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;->singerclassify_context_tip:Landroid/widget/ImageView;

    .line 80
    .line 81
    invoke-virtual {p2, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;

    .line 90
    .line 91
    :goto_0
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 92
    .line 93
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mTrackList:Ljava/util/List;

    .line 94
    .line 95
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Lorg/json/JSONObject;

    .line 100
    .line 101
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 102
    .line 103
    .line 104
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

    .line 105
    .line 106
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->albumImage:Ljava/lang/String;

    .line 107
    .line 108
    iget-object v4, v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;->singerclassify_title_iv:Landroid/widget/ImageView;

    .line 109
    .line 110
    invoke-static {v2, v3, v4}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->access$1200(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 111
    .line 112
    .line 113
    iget-object v2, v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 114
    .line 115
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->name:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 118
    .line 119
    .line 120
    iget-object v2, v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;->singerclassify_title_tv:Landroid/widget/TextView;

    .line 121
    .line 122
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->artistname:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 125
    .line 126
    .line 127
    iget-object v2, v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;->singerclassify_context_tip:Landroid/widget/ImageView;

    .line 128
    .line 129
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    invoke-virtual {v2, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    iget-object v2, v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;->singerclassify_context_tip:Landroid/widget/ImageView;

    .line 137
    .line 138
    invoke-virtual {v2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 139
    .line 140
    .line 141
    iget-object v2, v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;->singerclassify_mmq_iv:Landroid/widget/ImageView;

    .line 142
    .line 143
    const/16 v3, 0x8

    .line 144
    .line 145
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 146
    .line 147
    .line 148
    iget v2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mLoadPlayPosition:I

    .line 149
    .line 150
    if-ne v2, p1, :cond_1

    .line 151
    .line 152
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

    .line 153
    .line 154
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    iget-object v3, v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 159
    .line 160
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 161
    .line 162
    .line 163
    :cond_1
    iget v2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mCurrentPlayPosition:I

    .line 164
    .line 165
    const-wide/16 v3, -0x1

    .line 166
    .line 167
    if-eq v2, p1, :cond_2

    .line 168
    .line 169
    iget-wide v5, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mPlayAudioInfoId:J

    .line 170
    .line 171
    cmp-long v2, v5, v3

    .line 172
    .line 173
    if-eqz v2, :cond_3

    .line 174
    .line 175
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 176
    .line 177
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 178
    .line 179
    .line 180
    move-result-wide v7

    .line 181
    cmp-long v2, v5, v7

    .line 182
    .line 183
    if-nez v2, :cond_3

    .line 184
    .line 185
    :cond_2
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mCurrentPlayPosition:I

    .line 186
    .line 187
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

    .line 188
    .line 189
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    iget-object v5, v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 194
    .line 195
    invoke-static {v2, v5}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 196
    .line 197
    .line 198
    :cond_3
    iget v2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mCurrentPlayPosition:I

    .line 199
    .line 200
    if-ne v2, p1, :cond_4

    .line 201
    .line 202
    iget-wide v5, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mPlayAudioInfoId:J

    .line 203
    .line 204
    cmp-long p1, v5, v3

    .line 205
    .line 206
    if-eqz p1, :cond_4

    .line 207
    .line 208
    iget-object p1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 209
    .line 210
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 211
    .line 212
    .line 213
    move-result-wide v1

    .line 214
    cmp-long p1, v5, v1

    .line 215
    .line 216
    if-eqz p1, :cond_5

    .line 217
    .line 218
    :cond_4
    iget-object p1, v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 219
    .line 220
    invoke-virtual {p1, p3, p3, p3, p3}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 221
    .line 222
    .line 223
    :cond_5
    return-object p2
.end method

.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mTrackList:Ljava/util/List;

    .line 18
    .line 19
    const-string v2, "MyFav"

    .line 20
    .line 21
    const/4 v3, 0x5

    .line 22
    invoke-static {v0, v3, v1, p1, v2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->showOptionMenuForCustomTrackList(Landroid/content/Context;ILjava/util/List;ILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public setCurrentPlayPosition(I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->updateCurrentAudio()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mCurrentPlayPosition:I

    .line 5
    .line 6
    return-void
.end method

.method public setLoadPlayPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mLoadPlayPosition:I

    .line 2
    .line 3
    return-void
.end method

.method public updateCurrentAudio()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 14
    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->access$1100()Lorg/apache/log4j/Logger;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v1, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    const-wide/16 v0, -0x1

    .line 34
    .line 35
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mPlayAudioInfoId:J

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    :goto_0
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Ljava/lang/Long;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mPlayAudioInfoId:J

    .line 51
    .line 52
    :goto_1
    return-void
.end method
