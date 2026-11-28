.class Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyListViewAdapter"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;
    }
.end annotation


# instance fields
.field public mCurrentPlayPosition:I

.field public mLoadPlayPosition:I

.field private mPlayCustomAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

.field private mTrackList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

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
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->mTrackList:Ljava/util/List;

    .line 12
    .line 13
    const/4 p1, -0x1

    .line 14
    iput p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->mCurrentPlayPosition:I

    .line 15
    .line 16
    iput p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->mLoadPlayPosition:I

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->setData(Ljava/util/List;)V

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
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->mTrackList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->mTrackList:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->updatePlayAudioInfo()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method private updatePlayAudioInfo()V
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
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->mPlayCustomAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    if-nez v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->mPlayCustomAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 22
    .line 23
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->mTrackList:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->mTrackList:Ljava/util/List;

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
    .locals 5

    .line 1
    const/4 p3, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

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
    const v0, 0x7f0d028f

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;-><init>(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;)V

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
    iput-object v1, v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;->singerclassify_title_iv:Landroid/widget/ImageView;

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
    iput-object v1, v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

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
    iput-object v1, v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;->singerclassify_title_tv:Landroid/widget/TextView;

    .line 58
    .line 59
    const v1, 0x7f0a06cc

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
    iput-object v1, v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;->singerclassify_arrow:Landroid/widget/ImageView;

    .line 69
    .line 70
    const v1, 0x7f0a01fb

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Landroid/widget/LinearLayout;

    .line 78
    .line 79
    iput-object v1, v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;->container_songformat:Landroid/widget/LinearLayout;

    .line 80
    .line 81
    iget-object v1, v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;->singerclassify_arrow:Landroid/widget/ImageView;

    .line 82
    .line 83
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;

    .line 95
    .line 96
    :goto_0
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 97
    .line 98
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->mTrackList:Ljava/util/List;

    .line 99
    .line 100
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    check-cast v2, Lorg/json/JSONObject;

    .line 105
    .line 106
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 107
    .line 108
    .line 109
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 110
    .line 111
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->albumImage:Ljava/lang/String;

    .line 112
    .line 113
    iget-object v4, v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;->singerclassify_title_iv:Landroid/widget/ImageView;

    .line 114
    .line 115
    invoke-static {v2, v3, v4}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$1000(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 116
    .line 117
    .line 118
    iget-object v2, v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;->singerclassify_arrow:Landroid/widget/ImageView;

    .line 119
    .line 120
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    invoke-virtual {v2, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    iget-object v2, v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 128
    .line 129
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->name:Ljava/lang/String;

    .line 130
    .line 131
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 132
    .line 133
    .line 134
    iget-object v2, v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;->singerclassify_title_tv:Landroid/widget/TextView;

    .line 135
    .line 136
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->artistname:Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 139
    .line 140
    .line 141
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->mPlayCustomAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 142
    .line 143
    if-eqz v2, :cond_1

    .line 144
    .line 145
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 146
    .line 147
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 148
    .line 149
    invoke-virtual {v2, v3}, Ljava/lang/Long;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    if-nez v2, :cond_2

    .line 154
    .line 155
    :cond_1
    iget-object v2, v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 156
    .line 157
    invoke-virtual {v2, p3, p3, p3, p3}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 158
    .line 159
    .line 160
    :cond_2
    iget p3, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->mLoadPlayPosition:I

    .line 161
    .line 162
    if-ne p3, p1, :cond_3

    .line 163
    .line 164
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 165
    .line 166
    iget-object p3, v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 167
    .line 168
    invoke-static {p1, p3}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 169
    .line 170
    .line 171
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->mPlayCustomAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 172
    .line 173
    if-eqz p1, :cond_4

    .line 174
    .line 175
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 176
    .line 177
    iget-object p3, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 178
    .line 179
    invoke-virtual {p1, p3}, Ljava/lang/Long;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result p1

    .line 183
    if-eqz p1, :cond_4

    .line 184
    .line 185
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 186
    .line 187
    iget-object p3, v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 188
    .line 189
    invoke-static {p1, p3}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 190
    .line 191
    .line 192
    :cond_4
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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$600(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 18
    .line 19
    invoke-static {v2}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$1100(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const/4 v3, 0x4

    .line 24
    invoke-static {v0, v3, v1, p1, v2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->showOptionMenuForCustomTrackList(Landroid/content/Context;ILjava/util/List;ILjava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public setCurrentPlayPosition(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->updatePlayAudioInfo()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->mCurrentPlayPosition:I

    .line 5
    .line 6
    return-void
.end method

.method public setLoadPlayPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->mLoadPlayPosition:I

    .line 2
    .line 3
    return-void
.end method
