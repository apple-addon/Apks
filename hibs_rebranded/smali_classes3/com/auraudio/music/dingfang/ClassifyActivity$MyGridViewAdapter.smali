.class Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/ClassifyActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyGridViewAdapter"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter$ViewHolder;
    }
.end annotation


# instance fields
.field private mCurrentPlayPosition:I

.field private mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

.field final synthetic this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/ClassifyActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    iput p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->mCurrentPlayPosition:I

    .line 8
    .line 9
    return-void
.end method

.method private initOnlineCurrentPlayViewIv(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v2, :cond_3

    .line 28
    .line 29
    invoke-virtual {v2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    if-eqz p3, :cond_3

    .line 34
    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-eqz p2, :cond_3

    .line 42
    .line 43
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_2

    .line 48
    .line 49
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 53
    .line 54
    :goto_0
    iget-object p3, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 55
    .line 56
    const/4 v0, 0x1

    .line 57
    invoke-static {p3, p1, p2, v0}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;Z)V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    .line 62
    .line 63
    .line 64
    :goto_1
    return-void
.end method


# virtual methods
.method public addPlayStateListener()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/ui/fragment/R1;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, v1, p0, v2}, Lcom/auraudio/music/ui/fragment/R1;-><init>(Landroid/content/Context;Landroid/widget/BaseAdapter;Lcom/auraudio/music/ui/fragment/R1$c;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v0, v0, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v0, v0, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    return v0

    .line 33
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 34
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 4
    .line 5
    invoke-virtual {p2}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const p3, 0x7f0d0117

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance p3, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter$ViewHolder;

    .line 22
    .line 23
    invoke-direct {p3, p0}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter$ViewHolder;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;)V

    .line 24
    .line 25
    .line 26
    const v0, 0x7f0a0017

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/ImageView;

    .line 34
    .line 35
    iput-object v0, p3, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter$ViewHolder;->a_img:Landroid/widget/ImageView;

    .line 36
    .line 37
    const v0, 0x7f0a0016

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/TextView;

    .line 45
    .line 46
    iput-object v0, p3, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter$ViewHolder;->a_count:Landroid/widget/TextView;

    .line 47
    .line 48
    const v0, 0x7f0a0019

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroid/widget/TextView;

    .line 56
    .line 57
    iput-object v0, p3, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter$ViewHolder;->a_name:Landroid/widget/TextView;

    .line 58
    .line 59
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    check-cast p3, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter$ViewHolder;

    .line 68
    .line 69
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 70
    .line 71
    invoke-static {v0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    iget-object v1, v1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 76
    .line 77
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    check-cast v1, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;

    .line 82
    .line 83
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;->getSmallimg()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    iget-object v2, p3, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter$ViewHolder;->a_img:Landroid/widget/ImageView;

    .line 88
    .line 89
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$1600(Lcom/auraudio/music/dingfang/ClassifyActivity;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 93
    .line 94
    invoke-static {v0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    iget-object v0, v0, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 99
    .line 100
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;

    .line 105
    .line 106
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;->getName()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 111
    .line 112
    invoke-static {v1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    iget-object v1, v1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 117
    .line 118
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;

    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;->getArtist()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    iget-object v1, p3, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter$ViewHolder;->a_name:Landroid/widget/TextView;

    .line 129
    .line 130
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 131
    .line 132
    .line 133
    iget-object v1, p3, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter$ViewHolder;->a_name:Landroid/widget/TextView;

    .line 134
    .line 135
    invoke-direct {p0, v1, v0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->initOnlineCurrentPlayViewIv(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    iget-object p1, p3, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter$ViewHolder;->a_count:Landroid/widget/TextView;

    .line 139
    .line 140
    const/16 p3, 0x8

    .line 141
    .line 142
    invoke-virtual {p1, p3}, Landroid/view/View;->setVisibility(I)V

    .line 143
    .line 144
    .line 145
    return-object p2
.end method

.method public removePlayStateListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment/R1;->e()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public setCurrentPlayPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;->mCurrentPlayPosition:I

    .line 2
    .line 3
    return-void
.end method
