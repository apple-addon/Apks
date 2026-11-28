.class public Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnLongClickListener;
.implements Landroid/widget/SectionIndexer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$OnItemClickListener;,
        Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$OnItemLongClickListener;,
        Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$LoadMoreViewHolder;,
        Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "Landroid/view/View$OnLongClickListener;",
        "Landroid/widget/SectionIndexer;"
    }
.end annotation


# static fields
.field public static final STATE_ALBUMLIST:I = 0x2

.field public static final STATE_AUDIOLIST:I = 0x1

.field public static final STATE_STYLELIST:I = 0x3


# instance fields
.field private final ITEM_COUNT_LOCAL_ADDED_VALUE:I

.field private ITEM_COUNT_LOCAL_START_VALUE:I

.field private final ITEM_COUNT_LOCAL_START_VALUE_ONLY_LOCAL:I

.field private artistDbName:Ljava/lang/String;

.field isDriveMode:Z

.field private mContext:Landroid/content/Context;

.field mCurrentShowState:I

.field private mIsLoadOnlineContent:Z

.field private mItemCountLocal:I

.field private mListener:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$OnItemClickListener;

.field private mLongClickListener:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$OnItemLongClickListener;

.field private mMap_ItemModelLocal:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;"
        }
    .end annotation
.end field

.field private mMap_ItemModelOnline:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;"
        }
    .end annotation
.end field

.field private mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field private mOnlineResultTotalCount:I

.field private mOpenItemModelCache:Z

.field private mOptionListener:Landroid/view/View$OnClickListener;

.field private mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

.field private mSections:Ljava/lang/String;

.field private requestBuilder:LI2/b;

.field private styleDbName:Ljava/lang/String;

.field private unknowName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mOpenItemModelCache:Z

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mCurrentShowState:I

    .line 8
    .line 9
    new-instance v0, Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 15
    .line 16
    new-instance v0, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

    .line 22
    .line 23
    const/4 v0, 0x3

    .line 24
    iput v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->ITEM_COUNT_LOCAL_START_VALUE:I

    .line 25
    .line 26
    const/16 v1, 0x1e

    .line 27
    .line 28
    iput v1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->ITEM_COUNT_LOCAL_START_VALUE_ONLY_LOCAL:I

    .line 29
    .line 30
    iput v1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->ITEM_COUNT_LOCAL_ADDED_VALUE:I

    .line 31
    .line 32
    iput v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mItemCountLocal:I

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    iput v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mOnlineResultTotalCount:I

    .line 36
    .line 37
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->isDriveMode:Z

    .line 38
    .line 39
    const-string v1, "ABCDEFGHIJKLMNOPQRSTUVWXYZ#"

    .line 40
    .line 41
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mSections:Ljava/lang/String;

    .line 42
    .line 43
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mIsLoadOnlineContent:Z

    .line 44
    .line 45
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 46
    .line 47
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 48
    .line 49
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 50
    .line 51
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->artistDbName:Ljava/lang/String;

    .line 56
    .line 57
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 58
    .line 59
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->StyleDBNAME:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 60
    .line 61
    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->styleDbName:Ljava/lang/String;

    .line 66
    .line 67
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 68
    .line 69
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    const v0, 0x7f130737

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 81
    .line 82
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    if-eqz p2, :cond_0

    .line 87
    .line 88
    const/4 p2, 0x5

    .line 89
    iput p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->ITEM_COUNT_LOCAL_START_VALUE:I

    .line 90
    .line 91
    :cond_0
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    const-class p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 96
    .line 97
    invoke-virtual {p1, p2}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p1}, LI2/b;->g0()LI2/b;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    sget-object p2, LO2/c;->f:LO2/c;

    .line 110
    .line 111
    invoke-virtual {p1, p2}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    const p2, 0x7f08048f

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1, p2}, LI2/b;->y0(I)LI2/b;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p1}, LI2/b;->k0()LI2/b;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    const/16 p2, 0xc8

    .line 127
    .line 128
    invoke-virtual {p1, p2, p2}, LI2/b;->x0(II)LI2/b;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->requestBuilder:LI2/b;

    .line 133
    .line 134
    new-instance p1, Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 135
    .line 136
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 137
    .line 138
    invoke-interface {p2}, Ljava/util/Map;->size()I

    .line 139
    .line 140
    .line 141
    move-result p2

    .line 142
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

    .line 143
    .line 144
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    invoke-direct {p1, p2, v0}, Lcom/auraudio/music/helpers/SearchAdapterHelper;-><init>(II)V

    .line 149
    .line 150
    .line 151
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 152
    .line 153
    return-void
.end method

.method private adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 16
    .line 17
    invoke-static {v2}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    iget-boolean v2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->isDriveMode:Z

    .line 24
    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    const/4 v2, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v2, 0x3

    .line 30
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    const/16 v2, 0x8

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/4 v2, 0x5

    .line 40
    :cond_2
    :goto_1
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 41
    .line 42
    const/high16 v4, 0x41c00000    # 24.0f

    .line 43
    .line 44
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    sub-int/2addr v0, v3

    .line 49
    div-int/2addr v0, v2

    .line 50
    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 51
    .line 52
    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 53
    .line 54
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 55
    .line 56
    invoke-virtual {p1, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method private checkIsAllMusicIsMmq(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;)V
    .locals 2

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p2, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->mmqFlagShow:Landroid/widget/ImageView;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    new-instance v0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$2;

    .line 29
    .line 30
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$2;-><init>(Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_2
    :goto_0
    iget-object p1, p2, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->mmqFlagShow:Landroid/widget/ImageView;

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method private initCurrentPlayViewIv(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v1

    if-eqz v1, :cond_4

    if-nez p2, :cond_1

    goto :goto_1

    .line 3
    :cond_1
    invoke-virtual {p2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->contains(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    move-result p2

    if-eqz p2, :cond_3

    .line 4
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    move-result p2

    if-eqz p2, :cond_2

    .line 5
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    goto :goto_0

    .line 6
    :cond_2
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 7
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    const/4 v1, 0x1

    invoke-static {v0, p1, p2, v1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;Z)V

    goto :goto_1

    .line 8
    :cond_3
    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    :cond_4
    :goto_1
    return-void
.end method

.method private initCurrentPlayViewIv(Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V
    .locals 2

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 10
    :cond_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v1

    if-eqz v1, :cond_4

    if-nez p2, :cond_1

    goto :goto_1

    .line 11
    :cond_1
    invoke-virtual {p2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->contains(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    move-result p2

    if-eqz p2, :cond_3

    .line 12
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    move-result p2

    if-eqz p2, :cond_2

    .line 13
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    goto :goto_0

    .line 14
    :cond_2
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 15
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    const/4 v1, 0x1

    invoke-static {v0, p1, p2, v1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;Z)V

    goto :goto_1

    .line 16
    :cond_3
    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    :cond_4
    :goto_1
    return-void
.end method

.method private initOnlineCurrentPlayViewIv(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 4

    .line 1
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-eqz p2, :cond_3

    .line 42
    .line 43
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 55
    .line 56
    const/4 v1, 0x1

    .line 57
    invoke-static {v0, p1, p2, v1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;Z)V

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

.method private initStyleCover(Landroid/widget/ImageView;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f130279

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_d

    .line 19
    .line 20
    const-string v0, "rock"

    .line 21
    .line 22
    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    goto/16 :goto_6

    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const v1, 0x7f130277

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_c

    .line 48
    .line 49
    const-string v0, "pop"

    .line 50
    .line 51
    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    goto/16 :goto_5

    .line 58
    .line 59
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const v1, 0x7f130271

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_b

    .line 77
    .line 78
    const-string v0, "blues"

    .line 79
    .line 80
    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_2

    .line 85
    .line 86
    goto/16 :goto_4

    .line 87
    .line 88
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 89
    .line 90
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const v1, 0x7f130272

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_a

    .line 106
    .line 107
    const-string v0, "classical"

    .line 108
    .line 109
    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-eqz v0, :cond_3

    .line 114
    .line 115
    goto/16 :goto_3

    .line 116
    .line 117
    :cond_3
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    const-string v1, "hiphop"

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-nez v0, :cond_9

    .line 128
    .line 129
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    const-string v1, "hip-hop"

    .line 134
    .line 135
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_4

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_4
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 147
    .line 148
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    const v2, 0x7f130275

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-nez v0, :cond_8

    .line 164
    .line 165
    const-string v0, "jazz"

    .line 166
    .line 167
    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-eqz v0, :cond_5

    .line 172
    .line 173
    goto :goto_1

    .line 174
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 175
    .line 176
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-nez v0, :cond_7

    .line 181
    .line 182
    const-string v0, "unknow"

    .line 183
    .line 184
    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    if-nez v0, :cond_7

    .line 189
    .line 190
    const-string v0, "sDefaultsStylesName"

    .line 191
    .line 192
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result p2

    .line 196
    if-eqz p2, :cond_6

    .line 197
    .line 198
    goto :goto_0

    .line 199
    :cond_6
    const p2, 0x7f08031b

    .line 200
    .line 201
    .line 202
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 203
    .line 204
    .line 205
    goto :goto_7

    .line 206
    :cond_7
    :goto_0
    const p2, 0x7f08031e

    .line 207
    .line 208
    .line 209
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 210
    .line 211
    .line 212
    goto :goto_7

    .line 213
    :cond_8
    :goto_1
    const p2, 0x7f08031a

    .line 214
    .line 215
    .line 216
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 217
    .line 218
    .line 219
    goto :goto_7

    .line 220
    :cond_9
    :goto_2
    const p2, 0x7f080319

    .line 221
    .line 222
    .line 223
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 224
    .line 225
    .line 226
    goto :goto_7

    .line 227
    :cond_a
    :goto_3
    const p2, 0x7f080318

    .line 228
    .line 229
    .line 230
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 231
    .line 232
    .line 233
    goto :goto_7

    .line 234
    :cond_b
    :goto_4
    const p2, 0x7f080317

    .line 235
    .line 236
    .line 237
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 238
    .line 239
    .line 240
    goto :goto_7

    .line 241
    :cond_c
    :goto_5
    const p2, 0x7f08031c

    .line 242
    .line 243
    .line 244
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 245
    .line 246
    .line 247
    goto :goto_7

    .line 248
    :cond_d
    :goto_6
    const p2, 0x7f08031d

    .line 249
    .line 250
    .line 251
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 252
    .line 253
    .line 254
    :goto_7
    return-void
.end method

.method private loadImageResources(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->requestBuilder:LI2/b;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$1;

    .line 4
    .line 5
    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$1;-><init>(Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, LI2/b;->v0(Lh3/f;)LI2/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private mediaListToItemModel()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget v1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mItemCountLocal:I

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-ge v1, v0, :cond_0

    .line 17
    .line 18
    iget v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mItemCountLocal:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    :goto_0
    const/4 v1, 0x0

    .line 28
    :goto_1
    if-ge v1, v0, :cond_2

    .line 29
    .line 30
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 31
    .line 32
    invoke-virtual {v2, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    instance-of v2, v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 37
    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    new-instance v2, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 41
    .line 42
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 43
    .line 44
    invoke-virtual {v3, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 49
    .line 50
    invoke-direct {v2, v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 51
    .line 52
    .line 53
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 54
    .line 55
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    return-void
.end method

.method private updateLoadMoreText(Landroid/widget/TextView;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->getOnlineLoadMoreItemPosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eq v0, p2, :cond_1

    .line 8
    .line 9
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {p2}, Ljava/util/Map;->size()I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

    .line 27
    .line 28
    invoke-interface {p2}, Ljava/util/Map;->size()I

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    iget v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mOnlineResultTotalCount:I

    .line 33
    .line 34
    :goto_0
    if-lt p2, v0, :cond_2

    .line 35
    .line 36
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 37
    .line 38
    const v0, 0x7f130362

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 50
    .line 51
    const v0, 0x7f130361

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 59
    .line 60
    .line 61
    :goto_1
    return-void
.end method

.method private updateTitleText(Landroid/widget/TextView;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->getOnlineTitleItemPosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eq v0, p2, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->realSize()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    invoke-static {v1, p1, v2, p2, v0}, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;->updateSearchText(Landroid/content/Context;Landroid/widget/TextView;III)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 27
    .line 28
    invoke-static {p2, p1, v1, v2, v0}, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;->updateSearchText(Landroid/content/Context;Landroid/widget/TextView;III)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

    .line 33
    .line 34
    const/4 v0, 0x3

    .line 35
    if-eqz p2, :cond_2

    .line 36
    .line 37
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 38
    .line 39
    iget v1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mOnlineResultTotalCount:I

    .line 40
    .line 41
    invoke-static {p2, p1, v2, v1, v0}, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;->updateSearchText(Landroid/content/Context;Landroid/widget/TextView;III)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 46
    .line 47
    invoke-static {p2, p1, v1, v2, v0}, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;->updateSearchText(Landroid/content/Context;Landroid/widget/TextView;III)V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-void
.end method


# virtual methods
.method public getItemCount()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    iget-boolean v1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mIsLoadOnlineContent:Z

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

    .line 14
    .line 15
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    add-int/lit8 v1, v1, 0x2

    .line 20
    .line 21
    add-int/2addr v0, v1

    .line 22
    :cond_0
    return v0
.end method

.method public getItemViewType(I)I
    .locals 1

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    add-int/lit8 v0, v0, 0x2

    .line 10
    .line 11
    if-ne p1, v0, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    if-eq p1, v0, :cond_3

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->getOnlineLoadMoreItemPosition()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-ne p1, v0, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    add-int/lit8 v0, v0, 0x1

    .line 40
    .line 41
    if-ge p1, v0, :cond_2

    .line 42
    .line 43
    const/4 p1, 0x6

    .line 44
    return p1

    .line 45
    :cond_2
    const/4 p1, 0x7

    .line 46
    return p1

    .line 47
    :cond_3
    :goto_0
    const/4 p1, 0x5

    .line 48
    return p1

    .line 49
    :cond_4
    :goto_1
    const/4 p1, 0x4

    .line 50
    return p1
.end method

.method public getPositionForSection(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->getPositionForSection(ILcom/auraudio/music/smartplayer/medialist/MediaList;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return p1
.end method

.method public getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSectionForPosition(I)I
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public getSections()[Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mSections:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-array v0, v0, [Ljava/lang/String;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mSections:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-ge v1, v2, :cond_0

    .line 17
    .line 18
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mSections:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-static {v2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    aput-object v2, v0, v1

    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-object v0
.end method

.method public getmMediaListLocal()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object v0
.end method

.method public loadMoreLocal()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mItemCountLocal:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1e

    .line 4
    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mItemCountLocal:I

    .line 6
    .line 7
    return-void
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 8

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getItemViewType(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x6

    .line 6
    const/4 v2, 0x5

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x4

    .line 9
    if-eq v0, v4, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getItemViewType(I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-ne v0, v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getItemViewType(I)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-ne v0, v1, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 25
    .line 26
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 27
    .line 28
    invoke-virtual {v5, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToLocalItemPosition(I)I

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

    .line 44
    .line 45
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 46
    .line 47
    invoke-virtual {v5, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToOnlineItemPosition(I)I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    :goto_0
    move-object v0, v3

    .line 63
    :goto_1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getItemViewType(I)I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-ne v4, v5, :cond_3

    .line 68
    .line 69
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 70
    .line 71
    const v0, 0x7f0a0962

    .line 72
    .line 73
    .line 74
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/RecyclerCommonViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Landroid/widget/TextView;

    .line 79
    .line 80
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->updateTitleText(Landroid/widget/TextView;I)V

    .line 81
    .line 82
    .line 83
    goto/16 :goto_4

    .line 84
    .line 85
    :cond_3
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getItemViewType(I)I

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-ne v2, v4, :cond_4

    .line 90
    .line 91
    check-cast p1, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$LoadMoreViewHolder;

    .line 92
    .line 93
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 94
    .line 95
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$LoadMoreViewHolder;->tv_LoadMore:Landroid/widget/TextView;

    .line 103
    .line 104
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->updateLoadMoreText(Landroid/widget/TextView;I)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_4

    .line 108
    .line 109
    :cond_4
    iget v2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mCurrentShowState:I

    .line 110
    .line 111
    const/4 v4, 0x1

    .line 112
    if-ne v2, v4, :cond_6

    .line 113
    .line 114
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 115
    .line 116
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->isMmqMusic()Z

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->artistDbName:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    if-eqz v5, :cond_5

    .line 133
    .line 134
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 135
    .line 136
    :cond_5
    check-cast p1, LH4/u;

    .line 137
    .line 138
    iget-object v5, p1, LH4/u;->a:Landroid/view/View;

    .line 139
    .line 140
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    invoke-virtual {v5, v6}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    iget-object v5, p1, LH4/u;->c:Landroid/widget/TextView;

    .line 148
    .line 149
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 150
    .line 151
    .line 152
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 153
    .line 154
    iget-object v5, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 155
    .line 156
    invoke-static {v2, v5, v1}, LH4/u;->j(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    iget-object v1, p1, LH4/u;->f:Landroid/widget/ImageView;

    .line 160
    .line 161
    iget v2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 162
    .line 163
    iget v5, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    .line 164
    .line 165
    iget-wide v6, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    .line 166
    .line 167
    long-to-int v0, v6

    .line 168
    invoke-static {v1, v2, v5, v0, v3}, LH4/u;->k(Landroid/widget/ImageView;IIIZ)V

    .line 169
    .line 170
    .line 171
    iget-object v0, p1, LH4/u;->h:Landroid/widget/CheckBox;

    .line 172
    .line 173
    iget-object v1, p1, LH4/u;->g:Landroid/widget/ImageView;

    .line 174
    .line 175
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mOptionListener:Landroid/view/View$OnClickListener;

    .line 176
    .line 177
    invoke-static {p2, v0, v1, v2}, LH4/u;->b(ILandroid/widget/CheckBox;Landroid/widget/ImageView;Landroid/view/View$OnClickListener;)V

    .line 178
    .line 179
    .line 180
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 181
    .line 182
    iget-object v1, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 183
    .line 184
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 185
    .line 186
    invoke-virtual {v2, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 187
    .line 188
    .line 189
    move-result-object p2

    .line 190
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 191
    .line 192
    invoke-static {v0, v1, p2}, LH4/u;->g(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 193
    .line 194
    .line 195
    iget-object p2, p1, LH4/u;->l:Landroid/widget/ImageView;

    .line 196
    .line 197
    invoke-static {v3, p2}, LH4/u;->initMmqShow(ZLandroid/widget/ImageView;)V

    .line 198
    .line 199
    .line 200
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->requestBuilder:LI2/b;

    .line 201
    .line 202
    invoke-virtual {p2, v4}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    iget-object p1, p1, LH4/u;->j:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 207
    .line 208
    invoke-virtual {p2, p1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 209
    .line 210
    .line 211
    goto/16 :goto_4

    .line 212
    .line 213
    :cond_6
    const/4 v4, 0x2

    .line 214
    if-ne v2, v4, :cond_b

    .line 215
    .line 216
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 217
    .line 218
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 219
    .line 220
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    iget-object v6, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->artistDbName:Ljava/lang/String;

    .line 225
    .line 226
    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v6

    .line 230
    if-eqz v6, :cond_7

    .line 231
    .line 232
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 233
    .line 234
    :cond_7
    check-cast p1, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;

    .line 235
    .line 236
    iget-object v6, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 237
    .line 238
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    invoke-virtual {v6, v7}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    iget-object v6, p1, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->songName:Landroid/widget/TextView;

    .line 246
    .line 247
    invoke-virtual {v6, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 248
    .line 249
    .line 250
    iget-object v2, p1, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->artrsitView:Landroid/widget/TextView;

    .line 251
    .line 252
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getItemViewType(I)I

    .line 256
    .line 257
    .line 258
    move-result v2

    .line 259
    if-ne v2, v1, :cond_8

    .line 260
    .line 261
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 262
    .line 263
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    invoke-virtual {v2, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToItemPosition(I)I

    .line 268
    .line 269
    .line 270
    move-result v2

    .line 271
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 276
    .line 277
    invoke-direct {p0, v1, p1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->checkIsAllMusicIsMmq(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;)V

    .line 278
    .line 279
    .line 280
    goto :goto_2

    .line 281
    :cond_8
    move-object v1, v3

    .line 282
    :goto_2
    iget-object v2, p1, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->checkbox:Landroid/widget/CheckBox;

    .line 283
    .line 284
    invoke-static {p2, v2, v3, v3}, LH4/u;->b(ILandroid/widget/CheckBox;Landroid/widget/ImageView;Landroid/view/View$OnClickListener;)V

    .line 285
    .line 286
    .line 287
    iget-object v2, p1, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->containerView:Landroid/widget/RelativeLayout;

    .line 288
    .line 289
    iget-object v3, p1, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 290
    .line 291
    invoke-direct {p0, v2, v3}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V

    .line 292
    .line 293
    .line 294
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 295
    .line 296
    invoke-virtual {v2, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->checkItemPositionIsLocal(I)Z

    .line 297
    .line 298
    .line 299
    move-result p2

    .line 300
    const v2, 0x7f08048f

    .line 301
    .line 302
    .line 303
    if-eqz p2, :cond_a

    .line 304
    .line 305
    iget-object p2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 306
    .line 307
    if-eqz p2, :cond_9

    .line 308
    .line 309
    const-string v0, "audio-meta-file://"

    .line 310
    .line 311
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 312
    .line 313
    .line 314
    move-result p2

    .line 315
    if-eqz p2, :cond_9

    .line 316
    .line 317
    invoke-direct {p0, v5, p1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->loadImageResources(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;)V

    .line 318
    .line 319
    .line 320
    goto :goto_3

    .line 321
    :cond_9
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 322
    .line 323
    invoke-virtual {p2, v2}, Lcom/auraudio/music/ui/widgets/BlockingImageView;->setImageResource(I)V

    .line 324
    .line 325
    .line 326
    :goto_3
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->songName:Landroid/widget/TextView;

    .line 327
    .line 328
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->initCurrentPlayViewIv(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 329
    .line 330
    .line 331
    goto/16 :goto_4

    .line 332
    .line 333
    :cond_a
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 334
    .line 335
    invoke-static {p2}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 336
    .line 337
    .line 338
    move-result-object p2

    .line 339
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 340
    .line 341
    invoke-virtual {p2, v1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 342
    .line 343
    .line 344
    move-result-object p2

    .line 345
    invoke-virtual {p2, v2}, LI2/f;->x0(I)LI2/f;

    .line 346
    .line 347
    .line 348
    move-result-object p2

    .line 349
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 350
    .line 351
    invoke-virtual {p2, v1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 352
    .line 353
    .line 354
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->songName:Landroid/widget/TextView;

    .line 355
    .line 356
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->initOnlineCurrentPlayViewIv(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 357
    .line 358
    .line 359
    goto :goto_4

    .line 360
    :cond_b
    const/4 v1, 0x3

    .line 361
    if-ne v2, v1, :cond_d

    .line 362
    .line 363
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 364
    .line 365
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 366
    .line 367
    .line 368
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->styleDbName:Ljava/lang/String;

    .line 369
    .line 370
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v2

    .line 374
    if-eqz v2, :cond_c

    .line 375
    .line 376
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 377
    .line 378
    :cond_c
    check-cast p1, LH4/u;

    .line 379
    .line 380
    iget-object v2, p1, LH4/u;->a:Landroid/view/View;

    .line 381
    .line 382
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 383
    .line 384
    .line 385
    move-result-object v3

    .line 386
    invoke-virtual {v2, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 390
    .line 391
    iget-object v3, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 392
    .line 393
    invoke-static {v2, v3, v1}, LH4/u;->j(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    new-instance v2, Ljava/lang/StringBuilder;

    .line 397
    .line 398
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 399
    .line 400
    .line 401
    iget v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSongCount:I

    .line 402
    .line 403
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 404
    .line 405
    .line 406
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 407
    .line 408
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    const v3, 0x7f130094

    .line 413
    .line 414
    .line 415
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 420
    .line 421
    .line 422
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v0

    .line 426
    iget-object v2, p1, LH4/u;->c:Landroid/widget/TextView;

    .line 427
    .line 428
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 429
    .line 430
    .line 431
    iget-object v0, p1, LH4/u;->j:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 432
    .line 433
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->initStyleCover(Landroid/widget/ImageView;Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    iget-object v0, p1, LH4/u;->h:Landroid/widget/CheckBox;

    .line 437
    .line 438
    iget-object v1, p1, LH4/u;->g:Landroid/widget/ImageView;

    .line 439
    .line 440
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mOptionListener:Landroid/view/View$OnClickListener;

    .line 441
    .line 442
    invoke-static {p2, v0, v1, v2}, LH4/u;->b(ILandroid/widget/CheckBox;Landroid/widget/ImageView;Landroid/view/View$OnClickListener;)V

    .line 443
    .line 444
    .line 445
    iget-object p1, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 446
    .line 447
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 448
    .line 449
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 450
    .line 451
    .line 452
    move-result-object p2

    .line 453
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 454
    .line 455
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->initCurrentPlayViewIv(Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V

    .line 456
    .line 457
    .line 458
    :cond_d
    :goto_4
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 3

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
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getItemViewType(I)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x4

    .line 16
    if-ne v1, v2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mListener:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$OnItemClickListener;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-interface {v1, p1, v0}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$OnItemClickListener;->onItemClick(Landroid/view/View;I)V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 3

    .line 1
    const/4 p1, 0x4

    .line 2
    const/4 v0, 0x0

    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const p2, 0x7f0d0110

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    new-instance p2, Lcom/auraudio/music/tools/RecyclerCommonViewHolder;

    .line 19
    .line 20
    invoke-direct {p2, p1}, Lcom/auraudio/music/tools/RecyclerCommonViewHolder;-><init>(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    return-object p2

    .line 24
    :cond_0
    const/4 p1, 0x5

    .line 25
    const/4 v1, 0x1

    .line 26
    if-ne p2, p1, :cond_2

    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 29
    .line 30
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const p2, 0x7f0d010f

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    if-eqz p2, :cond_1

    .line 49
    .line 50
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    new-instance p2, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$LoadMoreViewHolder;

    .line 57
    .line 58
    invoke-direct {p2, p1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$LoadMoreViewHolder;-><init>(Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    return-object p2

    .line 62
    :cond_2
    const p1, 0x7f0d01a2

    .line 63
    .line 64
    .line 65
    if-ne p2, v1, :cond_4

    .line 66
    .line 67
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 68
    .line 69
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p2, p1, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    if-eqz p2, :cond_3

    .line 88
    .line 89
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 93
    .line 94
    .line 95
    :cond_3
    new-instance p2, LH4/u;

    .line 96
    .line 97
    invoke-direct {p2, p1}, LH4/u;-><init>(Landroid/view/View;)V

    .line 98
    .line 99
    .line 100
    return-object p2

    .line 101
    :cond_4
    iget p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mCurrentShowState:I

    .line 102
    .line 103
    const/4 v2, 0x2

    .line 104
    if-ne p2, v2, :cond_6

    .line 105
    .line 106
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 107
    .line 108
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    const p2, 0x7f0d0199

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 123
    .line 124
    .line 125
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 126
    .line 127
    .line 128
    move-result p2

    .line 129
    if-eqz p2, :cond_5

    .line 130
    .line 131
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 135
    .line 136
    .line 137
    :cond_5
    new-instance p2, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;

    .line 138
    .line 139
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;-><init>(Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;Landroid/view/View;)V

    .line 140
    .line 141
    .line 142
    return-object p2

    .line 143
    :cond_6
    const/4 v2, 0x3

    .line 144
    if-ne p2, v2, :cond_8

    .line 145
    .line 146
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 147
    .line 148
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 149
    .line 150
    .line 151
    move-result-object p2

    .line 152
    invoke-virtual {p2, p1, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 160
    .line 161
    .line 162
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 163
    .line 164
    .line 165
    move-result p2

    .line 166
    if-eqz p2, :cond_7

    .line 167
    .line 168
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 172
    .line 173
    .line 174
    :cond_7
    new-instance p2, LH4/u;

    .line 175
    .line 176
    invoke-direct {p2, p1}, LH4/u;-><init>(Landroid/view/View;)V

    .line 177
    .line 178
    .line 179
    return-object p2

    .line 180
    :cond_8
    return-object v0
.end method

.method public onLongClick(Landroid/view/View;)Z
    .locals 3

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
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getItemViewType(I)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x4

    .line 16
    if-ne v1, v2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getItemViewType(I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x5

    .line 24
    if-ne v0, v1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mLongClickListener:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$OnItemLongClickListener;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Ljava/lang/Integer;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$OnItemLongClickListener;->onItemLongClick(Landroid/view/View;I)V

    .line 42
    .line 43
    .line 44
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 45
    return p1
.end method

.method public resetLocalResultItemCount()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mIsLoadOnlineContent:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->ITEM_COUNT_LOCAL_START_VALUE:I

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mItemCountLocal:I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/16 v0, 0x1e

    .line 11
    .line 12
    iput v0, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mItemCountLocal:I

    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mCurrentShowState:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mediaListToItemModel()V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

    .line 14
    .line 15
    invoke-interface {p1, p3}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 19
    .line 20
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 21
    .line 22
    invoke-interface {p2}, Ljava/util/Map;->size()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    invoke-virtual {p1, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->setLocalResultItemCount(I)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 30
    .line 31
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

    .line 32
    .line 33
    invoke-interface {p2}, Ljava/util/Map;->size()I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    invoke-virtual {p1, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->setOnlineResultItemCount(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public setLoadOnlineContent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mIsLoadOnlineContent:Z

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemClickListener(Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$OnItemClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mListener:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$OnItemClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$OnItemLongClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mLongClickListener:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$OnItemLongClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnOptionClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mOptionListener:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnlineResultTotalCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->mOnlineResultTotalCount:I

    .line 2
    .line 3
    return-void
.end method
