.class public Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnLongClickListener;
.implements Landroid/widget/SectionIndexer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnRecyclerItemClickListener;,
        Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnRecyclerViewItemLongClickListener;,
        Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$GridViewHolder;,
        Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnClickOptionListener;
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

.field private final ITEM_COUNT_LOCAL_START_VALUE:I

.field private final ITEM_COUNT_LOCAL_START_VALUE_ONLY_LOCAL:I

.field private artistDbName:Ljava/lang/String;

.field isDriveMode:Z

.field private mContext:Landroid/content/Context;

.field mCurrentShowState:I

.field private mDisplayImageOptions:LS7/c;

.field private mIsLoadOnlineContent:Z

.field private mItemCountLocal:I

.field private mListener:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnRecyclerItemClickListener;

.field private mLongClickListener:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnRecyclerViewItemLongClickListener;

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

.field private mMediaListOnline:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field private mOnCLickOptionListener:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnClickOptionListener;

.field private mOnlineResultTotalCount:I

.field private mOpenItemModelCache:Z

.field public mOptionListener:Landroid/view/View$OnClickListener;

.field private mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

.field private mSections:Ljava/lang/String;

.field private requestBuilder:LI2/f;

.field private unknowName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;LS7/c;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mOpenItemModelCache:Z

    .line 6
    .line 7
    new-instance v1, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 13
    .line 14
    new-instance v1, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

    .line 20
    .line 21
    iput v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mCurrentShowState:I

    .line 22
    .line 23
    const/4 v0, 0x3

    .line 24
    iput v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->ITEM_COUNT_LOCAL_START_VALUE:I

    .line 25
    .line 26
    const/16 v1, 0x1e

    .line 27
    .line 28
    iput v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->ITEM_COUNT_LOCAL_START_VALUE_ONLY_LOCAL:I

    .line 29
    .line 30
    iput v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->ITEM_COUNT_LOCAL_ADDED_VALUE:I

    .line 31
    .line 32
    iput v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mItemCountLocal:I

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    iput v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mOnlineResultTotalCount:I

    .line 36
    .line 37
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->isDriveMode:Z

    .line 38
    .line 39
    const-string v1, "ABCDEFGHIJKLMNOPQRSTUVWXYZ#"

    .line 40
    .line 41
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSections:Ljava/lang/String;

    .line 42
    .line 43
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mIsLoadOnlineContent:Z

    .line 44
    .line 45
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 46
    .line 47
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 48
    .line 49
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mDisplayImageOptions:LS7/c;

    .line 50
    .line 51
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 52
    .line 53
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->artistDbName:Ljava/lang/String;

    .line 58
    .line 59
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 60
    .line 61
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    const p3, 0x7f130737

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 73
    .line 74
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    const-class p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 79
    .line 80
    invoke-virtual {p1, p2}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    sget-object p2, LO2/c;->e:LO2/c;

    .line 85
    .line 86
    invoke-virtual {p1, p2}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    const p2, 0x7f080492

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, p2}, LI2/f;->x0(I)LI2/f;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    new-instance p2, LI5/a;

    .line 98
    .line 99
    invoke-direct {p2}, LI5/a;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1, p2}, LI2/f;->u0(Lh3/f;)LI2/f;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->requestBuilder:LI2/f;

    .line 107
    .line 108
    new-instance p1, Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 109
    .line 110
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 111
    .line 112
    invoke-interface {p2}, Ljava/util/Map;->size()I

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

    .line 117
    .line 118
    invoke-interface {p3}, Ljava/util/Map;->size()I

    .line 119
    .line 120
    .line 121
    move-result p3

    .line 122
    invoke-direct {p1, p2, p3}, Lcom/auraudio/music/helpers/SearchAdapterHelper;-><init>(II)V

    .line 123
    .line 124
    .line 125
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 126
    .line 127
    return-void
.end method

.method private adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-boolean v2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->isDriveMode:Z

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    const/4 v2, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v2, 0x3

    .line 22
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    const/high16 v4, 0x42280000    # 42.0f

    .line 25
    .line 26
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    sub-int/2addr v0, v3

    .line 31
    div-int/2addr v0, v2

    .line 32
    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 33
    .line 34
    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 35
    .line 36
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 37
    .line 38
    invoke-virtual {p1, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;LH4/u;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->lambda$onBindViewHolder$0(LH4/u;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private changeCheckboxStateWhenSelectMode(ILandroid/widget/CheckBox;Landroid/widget/ImageView;)V
    .locals 2

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p3, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mOptionListener:Landroid/view/View$OnClickListener;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    if-eqz p3, :cond_1

    .line 15
    .line 16
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x0

    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    if-eqz p3, :cond_2

    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    invoke-virtual {p3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    :cond_2
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    if-eqz p3, :cond_4

    .line 41
    .line 42
    invoke-virtual {p3, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    :cond_4
    const/16 p3, 0x8

    .line 46
    .line 47
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 48
    .line 49
    .line 50
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    invoke-virtual {p3, p1}, Lcom/auraudio/music/tools/BatchModeTool;->checkIsSelected(I)Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_5

    .line 59
    .line 60
    const/4 p1, 0x1

    .line 61
    invoke-virtual {p2, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_5
    invoke-virtual {p2, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 66
    .line 67
    .line 68
    :goto_1
    return-void
.end method

.method private initCurrentPlayViewIv(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V
    .locals 2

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
    if-eqz v1, :cond_4

    .line 17
    .line 18
    if-nez p2, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-virtual {p2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->contains(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-eqz p2, :cond_3

    .line 26
    .line 27
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_2

    .line 32
    .line 33
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 37
    .line 38
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    invoke-static {v0, p1, p2, v1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;Z)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    .line 46
    .line 47
    .line 48
    :cond_4
    :goto_1
    return-void
.end method

.method private synthetic lambda$onBindViewHolder$0(LH4/u;ILandroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p1, LH4/u;->g:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->onCLickOption(Landroid/view/View;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private mediaListToItemModel()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    iget v2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mItemCountLocal:I

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-ge v2, v0, :cond_0

    .line 23
    .line 24
    iget v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mItemCountLocal:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    :goto_0
    const/4 v2, 0x0

    .line 34
    :goto_1
    if-ge v2, v0, :cond_2

    .line 35
    .line 36
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 37
    .line 38
    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    instance-of v3, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 43
    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    new-instance v3, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 47
    .line 48
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 49
    .line 50
    invoke-virtual {v4, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 55
    .line 56
    invoke-direct {v3, v4}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 57
    .line 58
    .line 59
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 60
    .line 61
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    invoke-interface {v4, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListOnline:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 72
    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    :goto_2
    if-ge v1, v0, :cond_4

    .line 80
    .line 81
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListOnline:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 82
    .line 83
    invoke-virtual {v2, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    instance-of v2, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 88
    .line 89
    if-eqz v2, :cond_3

    .line 90
    .line 91
    new-instance v2, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 92
    .line 93
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListOnline:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 94
    .line 95
    invoke-virtual {v3, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 100
    .line 101
    invoke-direct {v2, v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 102
    .line 103
    .line 104
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

    .line 105
    .line 106
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_4
    return-void
.end method

.method private onCLickOption(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mOnCLickOptionListener:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnClickOptionListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnClickOptionListener;->onClick(Landroid/view/View;I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private updateLoadMoreText(Landroid/widget/TextView;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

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
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {p2}, Ljava/util/Map;->size()I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

    .line 27
    .line 28
    invoke-interface {p2}, Ljava/util/Map;->size()I

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    iget v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mOnlineResultTotalCount:I

    .line 33
    .line 34
    :goto_0
    if-lt p2, v0, :cond_2

    .line 35
    .line 36
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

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
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 27
    .line 28
    invoke-static {p2, p1, v1, v2, v0}, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;->updateSearchText(Landroid/content/Context;Landroid/widget/TextView;III)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListOnline:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 33
    .line 34
    const/4 v0, 0x3

    .line 35
    if-eqz p2, :cond_2

    .line 36
    .line 37
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 38
    .line 39
    iget v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mOnlineResultTotalCount:I

    .line 40
    .line 41
    invoke-static {p2, p1, v2, v1, v0}, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;->updateSearchText(Landroid/content/Context;Landroid/widget/TextView;III)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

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
    iget-boolean v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mIsLoadOnlineContent:Z

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSections:Ljava/lang/String;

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
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSections:Ljava/lang/String;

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
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSections:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object v0
.end method

.method public loadMoreLocal()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mItemCountLocal:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1e

    .line 4
    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mItemCountLocal:I

    .line 6
    .line 7
    return-void
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 8

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->getItemViewType(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x5

    .line 7
    const/4 v3, 0x4

    .line 8
    if-eq v0, v3, :cond_2

    .line 9
    .line 10
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->getItemViewType(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-ne v0, v2, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->getItemViewType(I)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v4, 0x6

    .line 22
    if-ne v0, v4, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    .line 25
    .line 26
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 27
    .line 28
    invoke-virtual {v4, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToLocalItemPosition(I)I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

    .line 44
    .line 45
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 46
    .line 47
    invoke-virtual {v4, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToOnlineItemPosition(I)I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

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
    move-object v0, v1

    .line 63
    :goto_1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->getItemViewType(I)I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-ne v3, v4, :cond_3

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
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->updateTitleText(Landroid/widget/TextView;I)V

    .line 81
    .line 82
    .line 83
    goto/16 :goto_5

    .line 84
    .line 85
    :cond_3
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->getItemViewType(I)I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-ne v2, v3, :cond_4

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
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->updateLoadMoreText(Landroid/widget/TextView;I)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_5

    .line 108
    .line 109
    :cond_4
    iget v2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mCurrentShowState:I

    .line 110
    .line 111
    const/4 v3, 0x1

    .line 112
    if-ne v2, v3, :cond_9

    .line 113
    .line 114
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 115
    .line 116
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 117
    .line 118
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->isMmqMusic()Z

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->artistDbName:Ljava/lang/String;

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
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->unknowName:Ljava/lang/String;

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
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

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
    long-to-int v7, v6

    .line 168
    invoke-static {v1, v2, v5, v7, v4}, LH4/u;->k(Landroid/widget/ImageView;IIIZ)V

    .line 169
    .line 170
    .line 171
    iget-object v1, p1, LH4/u;->h:Landroid/widget/CheckBox;

    .line 172
    .line 173
    iget-object v2, p1, LH4/u;->g:Landroid/widget/ImageView;

    .line 174
    .line 175
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mOptionListener:Landroid/view/View$OnClickListener;

    .line 176
    .line 177
    invoke-static {p2, v1, v2, v5}, LH4/u;->b(ILandroid/widget/CheckBox;Landroid/widget/ImageView;Landroid/view/View$OnClickListener;)V

    .line 178
    .line 179
    .line 180
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 181
    .line 182
    invoke-virtual {v1, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->checkItemPositionIsLocal(I)Z

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    if-eqz v1, :cond_6

    .line 187
    .line 188
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 189
    .line 190
    iget-object v2, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 191
    .line 192
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 193
    .line 194
    iget-object v6, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 195
    .line 196
    invoke-virtual {v6, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToItemPosition(I)I

    .line 197
    .line 198
    .line 199
    move-result v6

    .line 200
    invoke-virtual {v5, v6}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 201
    .line 202
    .line 203
    move-result-object v5

    .line 204
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 205
    .line 206
    invoke-static {v1, v2, v5}, LH4/u;->g(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 207
    .line 208
    .line 209
    goto :goto_2

    .line 210
    :cond_6
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 211
    .line 212
    iget-object v2, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 213
    .line 214
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListOnline:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 215
    .line 216
    iget-object v6, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 217
    .line 218
    invoke-virtual {v6, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToItemPosition(I)I

    .line 219
    .line 220
    .line 221
    move-result v6

    .line 222
    invoke-virtual {v5, v6}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 227
    .line 228
    invoke-static {v1, v2, v5}, LH4/u;->g(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 229
    .line 230
    .line 231
    :goto_2
    iget-object v1, p1, LH4/u;->l:Landroid/widget/ImageView;

    .line 232
    .line 233
    invoke-static {v4, v1}, LH4/u;->initMmqShow(ZLandroid/widget/ImageView;)V

    .line 234
    .line 235
    .line 236
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 237
    .line 238
    invoke-virtual {v1, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->checkItemPositionIsLocal(I)Z

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    if-eqz v1, :cond_7

    .line 243
    .line 244
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 245
    .line 246
    if-eqz v0, :cond_8

    .line 247
    .line 248
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 249
    .line 250
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    if-nez v0, :cond_8

    .line 255
    .line 256
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->requestBuilder:LI2/f;

    .line 257
    .line 258
    invoke-virtual {v0, v3}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    iget-object v1, p1, LH4/u;->j:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 263
    .line 264
    invoke-virtual {v0, v1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 265
    .line 266
    .line 267
    goto :goto_3

    .line 268
    :cond_7
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 269
    .line 270
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 275
    .line 276
    invoke-virtual {v1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    const v1, 0x7f080492

    .line 281
    .line 282
    .line 283
    invoke-virtual {v0, v1}, LI2/f;->x0(I)LI2/f;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    iget-object v1, p1, LH4/u;->j:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 288
    .line 289
    invoke-virtual {v0, v1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 290
    .line 291
    .line 292
    :cond_8
    :goto_3
    iget-object v0, p1, LH4/u;->g:Landroid/widget/ImageView;

    .line 293
    .line 294
    new-instance v1, Lcom/auraudio/music/ui/adapters/r;

    .line 295
    .line 296
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/ui/adapters/r;-><init>(Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;LH4/u;I)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 300
    .line 301
    .line 302
    goto/16 :goto_5

    .line 303
    .line 304
    :cond_9
    const/4 v3, 0x2

    .line 305
    if-ne v2, v3, :cond_d

    .line 306
    .line 307
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 308
    .line 309
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 310
    .line 311
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 312
    .line 313
    .line 314
    move-result-object v4

    .line 315
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->artistDbName:Ljava/lang/String;

    .line 316
    .line 317
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v5

    .line 321
    if-eqz v5, :cond_a

    .line 322
    .line 323
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 324
    .line 325
    :cond_a
    check-cast p1, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$GridViewHolder;

    .line 326
    .line 327
    iget-object v5, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 328
    .line 329
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 330
    .line 331
    .line 332
    move-result-object v6

    .line 333
    invoke-virtual {v5, v6}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 334
    .line 335
    .line 336
    iget-object v5, p1, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$GridViewHolder;->songName:Landroid/widget/TextView;

    .line 337
    .line 338
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 339
    .line 340
    .line 341
    iget-object v2, p1, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$GridViewHolder;->artrsitView:Landroid/widget/TextView;

    .line 342
    .line 343
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 344
    .line 345
    .line 346
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 347
    .line 348
    invoke-virtual {v2, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->checkItemPositionIsLocal(I)Z

    .line 349
    .line 350
    .line 351
    move-result v2

    .line 352
    const v3, 0x7f08048f

    .line 353
    .line 354
    .line 355
    if-eqz v2, :cond_c

    .line 356
    .line 357
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 358
    .line 359
    const-string v2, "audio-meta-file://"

    .line 360
    .line 361
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 362
    .line 363
    .line 364
    move-result v0

    .line 365
    if-eqz v0, :cond_b

    .line 366
    .line 367
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->requestBuilder:LI2/f;

    .line 368
    .line 369
    invoke-virtual {v0, v4}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    iget-object v2, p1, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 374
    .line 375
    invoke-virtual {v0, v2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 376
    .line 377
    .line 378
    goto :goto_4

    .line 379
    :cond_b
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 380
    .line 381
    invoke-virtual {v0, v3}, Lcom/auraudio/music/ui/widgets/BlockingImageView;->setImageResource(I)V

    .line 382
    .line 383
    .line 384
    goto :goto_4

    .line 385
    :cond_c
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 386
    .line 387
    invoke-static {v2}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 388
    .line 389
    .line 390
    move-result-object v2

    .line 391
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 392
    .line 393
    invoke-virtual {v2, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    invoke-virtual {v0, v3}, LI2/f;->x0(I)LI2/f;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    iget-object v2, p1, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 402
    .line 403
    invoke-virtual {v0, v2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 404
    .line 405
    .line 406
    :goto_4
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$GridViewHolder;->checkbox:Landroid/widget/CheckBox;

    .line 407
    .line 408
    invoke-direct {p0, p2, v0, v1}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->changeCheckboxStateWhenSelectMode(ILandroid/widget/CheckBox;Landroid/widget/ImageView;)V

    .line 409
    .line 410
    .line 411
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$GridViewHolder;->containerView:Landroid/widget/RelativeLayout;

    .line 412
    .line 413
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 414
    .line 415
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V

    .line 416
    .line 417
    .line 418
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$GridViewHolder;->songName:Landroid/widget/TextView;

    .line 419
    .line 420
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 421
    .line 422
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 423
    .line 424
    invoke-virtual {v1, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToItemPosition(I)I

    .line 425
    .line 426
    .line 427
    move-result p2

    .line 428
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 429
    .line 430
    .line 431
    move-result-object p2

    .line 432
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 433
    .line 434
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->initCurrentPlayViewIv(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 435
    .line 436
    .line 437
    :cond_d
    :goto_5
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
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->getItemViewType(I)I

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
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mListener:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnRecyclerItemClickListener;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-interface {v1, p1, v0}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnRecyclerItemClickListener;->onItemClick(Landroid/view/View;I)V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 2

    .line 1
    const/4 p1, 0x4

    .line 2
    const/4 v0, 0x0

    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    if-eqz p2, :cond_1

    .line 46
    .line 47
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 54
    .line 55
    .line 56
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
    iget p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mCurrentShowState:I

    .line 63
    .line 64
    if-ne p1, v1, :cond_4

    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 67
    .line 68
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const p2, 0x7f0d010e

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 83
    .line 84
    .line 85
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    if-eqz p2, :cond_3

    .line 90
    .line 91
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 95
    .line 96
    .line 97
    :cond_3
    new-instance p2, LH4/u;

    .line 98
    .line 99
    invoke-direct {p2, p1}, LH4/u;-><init>(Landroid/view/View;)V

    .line 100
    .line 101
    .line 102
    return-object p2

    .line 103
    :cond_4
    const/4 p2, 0x2

    .line 104
    if-ne p1, p2, :cond_6

    .line 105
    .line 106
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mContext:Landroid/content/Context;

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
    new-instance p2, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$GridViewHolder;

    .line 138
    .line 139
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$GridViewHolder;-><init>(Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;Landroid/view/View;)V

    .line 140
    .line 141
    .line 142
    return-object p2

    .line 143
    :cond_6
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
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->getItemViewType(I)I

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
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->getItemViewType(I)I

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mLongClickListener:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnRecyclerViewItemLongClickListener;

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
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnRecyclerViewItemLongClickListener;->onItemLongClick(Landroid/view/View;I)V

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
    iget-boolean v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mIsLoadOnlineContent:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x3

    .line 6
    iput v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mItemCountLocal:I

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 v0, 0x1e

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mItemCountLocal:I

    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mCurrentShowState:I

    .line 2
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListLocal:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 3
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMediaListOnline:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mediaListToItemModel()V

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelLocal:Ljava/util/Map;

    invoke-interface {p2}, Ljava/util/Map;->size()I

    move-result p2

    invoke-virtual {p1, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->setLocalResultItemCount(I)V

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mSearchAdapterHelper:Lcom/auraudio/music/helpers/SearchAdapterHelper;

    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mMap_ItemModelOnline:Ljava/util/Map;

    invoke-interface {p2}, Ljava/util/Map;->size()I

    move-result p2

    invoke-virtual {p1, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->setOnlineResultItemCount(I)V

    .line 7
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    return-void
.end method

.method public setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/medialist/MediaList;LS7/c;)V
    .locals 0

    .line 8
    iput-object p4, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mDisplayImageOptions:LS7/c;

    .line 9
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    return-void
.end method

.method public setLoadOnlineContent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mIsLoadOnlineContent:Z

    .line 2
    .line 3
    return-void
.end method

.method public setOnCLickOptionListener(Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnClickOptionListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mOnCLickOptionListener:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnClickOptionListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemClickListener(Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnRecyclerItemClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mListener:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnRecyclerItemClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnRecyclerViewItemLongClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mLongClickListener:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnRecyclerViewItemLongClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnOptionClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mOptionListener:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnlineResultTotalCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->mOnlineResultTotalCount:I

    .line 2
    .line 3
    return-void
.end method
