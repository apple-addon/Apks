.class public Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnLongClickListener;
.implements Landroid/widget/SectionIndexer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$OnItemClickListener;,
        Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$OnItemLongClickListener;,
        Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;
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
.field private artistDbName:Ljava/lang/String;

.field isDriveMode:Z

.field private mContext:Landroid/content/Context;

.field mCurrentShowState:I

.field private mDisplayImageOptions:LS7/c;

.field private mListener:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$OnItemClickListener;

.field private mLongClickListener:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$OnItemLongClickListener;

.field private mMap_ItemModel:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;"
        }
    .end annotation
.end field

.field private mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field private mOpenItemModelCache:Z

.field private mOptionListener:Landroid/view/View$OnClickListener;

.field private mSections:Ljava/lang/String;

.field private mStyleName:Ljava/lang/String;

.field private requestBuilder:LI2/f;

.field private styleDbName:Ljava/lang/String;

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
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mOpenItemModelCache:Z

    .line 6
    .line 7
    new-instance v1, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mCurrentShowState:I

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->isDriveMode:Z

    .line 18
    .line 19
    const-string v0, "ABCDEFGHIJKLMNOPQRSTUVWXYZ#"

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mSections:Ljava/lang/String;

    .line 22
    .line 23
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 24
    .line 25
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 26
    .line 27
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mDisplayImageOptions:LS7/c;

    .line 28
    .line 29
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 30
    .line 31
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->artistDbName:Ljava/lang/String;

    .line 36
    .line 37
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 38
    .line 39
    sget-object p3, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->StyleDBNAME:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 40
    .line 41
    invoke-static {p2, p3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->styleDbName:Ljava/lang/String;

    .line 46
    .line 47
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 48
    .line 49
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    const p3, 0x7f130737

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    const-class p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 67
    .line 68
    invoke-virtual {p1, p2}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    sget-object p2, LO2/c;->e:LO2/c;

    .line 73
    .line 74
    invoke-virtual {p1, p2}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    const p2, 0x7f08048f

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, p2}, LI2/f;->x0(I)LI2/f;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    new-instance p2, LI5/a;

    .line 86
    .line 87
    invoke-direct {p2}, LI5/a;-><init>()V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, p2}, LI2/f;->u0(Lh3/f;)LI2/f;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->requestBuilder:LI2/f;

    .line 95
    .line 96
    return-void
.end method

.method private adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 16
    .line 17
    invoke-static {v2}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x5

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-boolean v2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->isDriveMode:Z

    .line 26
    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    const/4 v2, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v2, 0x3

    .line 32
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 33
    .line 34
    const/high16 v4, 0x42280000    # 42.0f

    .line 35
    .line 36
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    sub-int/2addr v0, v3

    .line 41
    div-int/2addr v0, v2

    .line 42
    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 43
    .line 44
    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 45
    .line 46
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 47
    .line 48
    invoke-virtual {p1, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method private getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    iget v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mCurrentShowState:I

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    if-ne v0, v1, :cond_1

    .line 30
    .line 31
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 40
    .line 41
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/4 v1, 0x2

    .line 46
    if-ne v0, v1, :cond_2

    .line 47
    .line 48
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 49
    .line 50
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 51
    .line 52
    invoke-virtual {v2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 57
    .line 58
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mStyleName:Ljava/lang/String;

    .line 59
    .line 60
    invoke-direct {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;ILjava/lang/String;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    const/4 v1, 0x3

    .line 65
    if-ne v0, v1, :cond_3

    .line 66
    .line 67
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 68
    .line 69
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 70
    .line 71
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 76
    .line 77
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    const/4 v0, 0x0

    .line 82
    :goto_0
    iget-boolean v1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mOpenItemModelCache:Z

    .line 83
    .line 84
    if-eqz v1, :cond_4

    .line 85
    .line 86
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 87
    .line 88
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    :cond_4
    move-object p1, v0

    .line 96
    :goto_1
    return-object p1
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

    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mStyleName:Ljava/lang/String;

    .line 4
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p2

    if-nez p2, :cond_3

    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mStyleName:Ljava/lang/String;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->style()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    move-result p2

    if-eqz p2, :cond_2

    .line 6
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    goto :goto_0

    .line 7
    :cond_2
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 8
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    const/4 v1, 0x1

    invoke-static {v0, p1, p2, v1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;Z)V

    goto :goto_1

    .line 9
    :cond_3
    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    :cond_4
    :goto_1
    return-void
.end method

.method private initCurrentPlayViewIv(Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V
    .locals 2

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 11
    :cond_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v1

    if-eqz v1, :cond_4

    if-nez p2, :cond_1

    goto :goto_1

    .line 12
    :cond_1
    invoke-virtual {p2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->contains(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    move-result p2

    if-eqz p2, :cond_3

    .line 13
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    move-result p2

    if-eqz p2, :cond_2

    .line 14
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    goto :goto_0

    .line 15
    :cond_2
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 16
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    const/4 v1, 0x1

    invoke-static {v0, p1, p2, v1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;Z)V

    goto :goto_1

    .line 17
    :cond_3
    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    :cond_4
    :goto_1
    return-void
.end method

.method private initStyleCover(Landroid/widget/ImageView;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->unknowName:Ljava/lang/String;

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
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 200
    .line 201
    .line 202
    move-result-object p2

    .line 203
    const v0, 0x7f08031b

    .line 204
    .line 205
    .line 206
    invoke-virtual {p2, p1, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 207
    .line 208
    .line 209
    goto :goto_7

    .line 210
    :cond_7
    :goto_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 211
    .line 212
    .line 213
    move-result-object p2

    .line 214
    const v0, 0x7f08031e

    .line 215
    .line 216
    .line 217
    invoke-virtual {p2, p1, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 218
    .line 219
    .line 220
    goto :goto_7

    .line 221
    :cond_8
    :goto_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    const v0, 0x7f08031a

    .line 226
    .line 227
    .line 228
    invoke-virtual {p2, p1, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 229
    .line 230
    .line 231
    goto :goto_7

    .line 232
    :cond_9
    :goto_2
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 233
    .line 234
    .line 235
    move-result-object p2

    .line 236
    const v0, 0x7f080319

    .line 237
    .line 238
    .line 239
    invoke-virtual {p2, p1, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 240
    .line 241
    .line 242
    goto :goto_7

    .line 243
    :cond_a
    :goto_3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 244
    .line 245
    .line 246
    move-result-object p2

    .line 247
    const v0, 0x7f080318

    .line 248
    .line 249
    .line 250
    invoke-virtual {p2, p1, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 251
    .line 252
    .line 253
    goto :goto_7

    .line 254
    :cond_b
    :goto_4
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 255
    .line 256
    .line 257
    move-result-object p2

    .line 258
    const v0, 0x7f080317

    .line 259
    .line 260
    .line 261
    invoke-virtual {p2, p1, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 262
    .line 263
    .line 264
    goto :goto_7

    .line 265
    :cond_c
    :goto_5
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 266
    .line 267
    .line 268
    move-result-object p2

    .line 269
    const v0, 0x7f08031c

    .line 270
    .line 271
    .line 272
    invoke-virtual {p2, p1, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 273
    .line 274
    .line 275
    goto :goto_7

    .line 276
    :cond_d
    :goto_6
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 277
    .line 278
    .line 279
    move-result-object p2

    .line 280
    const v0, 0x7f08031d

    .line 281
    .line 282
    .line 283
    invoke-virtual {p2, p1, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 284
    .line 285
    .line 286
    :goto_7
    return-void
.end method


# virtual methods
.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public getItemViewType(I)I
    .locals 0

    .line 1
    iget p1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mCurrentShowState:I

    .line 2
    .line 3
    return p1
.end method

.method public getPositionForSection(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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

.method public getSectionForPosition(I)I
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public getSections()[Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getInstance()Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSectionsInSpecialSort()[Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object v0
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 8

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->isMmqMusic()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    iget v5, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mCurrentShowState:I

    .line 21
    .line 22
    const/4 v6, 0x1

    .line 23
    if-ne v5, v6, :cond_2

    .line 24
    .line 25
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->artistDbName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-eqz v5, :cond_1

    .line 32
    .line 33
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 34
    .line 35
    :cond_1
    check-cast p1, LH4/u;

    .line 36
    .line 37
    iget-object v5, p1, LH4/u;->a:Landroid/view/View;

    .line 38
    .line 39
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    invoke-virtual {v5, v6}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object v5, p1, LH4/u;->c:Landroid/widget/TextView;

    .line 47
    .line 48
    invoke-virtual {v5, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 52
    .line 53
    iget-object v5, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 54
    .line 55
    invoke-static {v3, v5, v2}, LH4/u;->j(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v2, p1, LH4/u;->f:Landroid/widget/ImageView;

    .line 59
    .line 60
    iget v3, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 61
    .line 62
    iget v5, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    .line 63
    .line 64
    iget-wide v6, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    .line 65
    .line 66
    long-to-int v0, v6

    .line 67
    invoke-static {v2, v3, v5, v0, v1}, LH4/u;->k(Landroid/widget/ImageView;IIIZ)V

    .line 68
    .line 69
    .line 70
    iget-object v0, p1, LH4/u;->h:Landroid/widget/CheckBox;

    .line 71
    .line 72
    iget-object v2, p1, LH4/u;->g:Landroid/widget/ImageView;

    .line 73
    .line 74
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mOptionListener:Landroid/view/View$OnClickListener;

    .line 75
    .line 76
    invoke-static {p2, v0, v2, v3}, LH4/u;->b(ILandroid/widget/CheckBox;Landroid/widget/ImageView;Landroid/view/View$OnClickListener;)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 80
    .line 81
    iget-object v2, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 82
    .line 83
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 84
    .line 85
    invoke-virtual {v3, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 90
    .line 91
    invoke-static {v0, v2, p2}, LH4/u;->g(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 92
    .line 93
    .line 94
    iget-object p2, p1, LH4/u;->l:Landroid/widget/ImageView;

    .line 95
    .line 96
    invoke-static {v1, p2}, LH4/u;->initMmqShow(ZLandroid/widget/ImageView;)V

    .line 97
    .line 98
    .line 99
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->requestBuilder:LI2/f;

    .line 100
    .line 101
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    const v1, 0x7f080492

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {p2, v0}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-virtual {p2, v4}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    iget-object p1, p1, LH4/u;->j:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 121
    .line 122
    invoke-virtual {p2, p1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 123
    .line 124
    .line 125
    goto/16 :goto_3

    .line 126
    .line 127
    :cond_2
    const/4 v1, 0x2

    .line 128
    if-ne v5, v1, :cond_9

    .line 129
    .line 130
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->artistDbName:Ljava/lang/String;

    .line 131
    .line 132
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-eqz v1, :cond_3

    .line 137
    .line 138
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 139
    .line 140
    :cond_3
    check-cast p1, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;

    .line 141
    .line 142
    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 143
    .line 144
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    invoke-virtual {v1, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;->songName:Landroid/widget/TextView;

    .line 152
    .line 153
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;->artrsitView:Landroid/widget/TextView;

    .line 157
    .line 158
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 159
    .line 160
    .line 161
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 162
    .line 163
    const v2, 0x7f08048f

    .line 164
    .line 165
    .line 166
    if-eqz v1, :cond_8

    .line 167
    .line 168
    const-string v3, "audio-meta-file://"

    .line 169
    .line 170
    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-eqz v1, :cond_8

    .line 175
    .line 176
    :try_start_0
    new-instance v1, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 177
    .line 178
    invoke-direct {v1}, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;-><init>()V

    .line 179
    .line 180
    .line 181
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAliaName:Ljava/lang/String;

    .line 182
    .line 183
    iput-object v0, v1, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->name:Ljava/lang/String;

    .line 184
    .line 185
    invoke-static {}, La5/b;->c()La5/b;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-virtual {v0, v1}, La5/b;->f(Lcom/auraudio/music/database/entity/local/AlbumConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    if-eqz v0, :cond_4

    .line 194
    .line 195
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 196
    .line 197
    invoke-direct {v1}, Lcom/activeandroid/query/Select;-><init>()V

    .line 198
    .line 199
    .line 200
    const-class v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 201
    .line 202
    invoke-virtual {v1, v3}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    const-string v3, "Path=?"

    .line 207
    .line 208
    new-array v5, v6, [Ljava/lang/Object;

    .line 209
    .line 210
    iget-object v0, v0, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 211
    .line 212
    const/4 v6, 0x0

    .line 213
    aput-object v0, v5, v6

    .line 214
    .line 215
    invoke-virtual {v1, v3, v5}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    if-eqz v0, :cond_4

    .line 224
    .line 225
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 226
    .line 227
    .line 228
    move-result v1

    .line 229
    if-nez v1, :cond_4

    .line 230
    .line 231
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 232
    .line 233
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 238
    .line 239
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 240
    .line 241
    .line 242
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 243
    .line 244
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 245
    .line 246
    .line 247
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 248
    .line 249
    .line 250
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 251
    goto :goto_0

    .line 252
    :catchall_0
    move-exception v0

    .line 253
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 254
    .line 255
    .line 256
    :cond_4
    :goto_0
    if-eqz v4, :cond_7

    .line 257
    .line 258
    invoke-virtual {v4}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 263
    .line 264
    .line 265
    move-result v0

    .line 266
    if-nez v0, :cond_7

    .line 267
    .line 268
    invoke-virtual {v4}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    const-string v1, "http://"

    .line 273
    .line 274
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    if-nez v0, :cond_6

    .line 279
    .line 280
    invoke-virtual {v4}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    const-string v1, "https://"

    .line 285
    .line 286
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 287
    .line 288
    .line 289
    move-result v0

    .line 290
    if-eqz v0, :cond_5

    .line 291
    .line 292
    goto :goto_1

    .line 293
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->requestBuilder:LI2/f;

    .line 294
    .line 295
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    invoke-virtual {v1, v2}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    invoke-virtual {v0, v1}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    invoke-virtual {v0, v4}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 312
    .line 313
    invoke-virtual {v0, v1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 314
    .line 315
    .line 316
    goto :goto_2

    .line 317
    :cond_6
    :goto_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-virtual {v4}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    invoke-virtual {v0, v1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    sget-object v1, LO2/c;->e:LO2/c;

    .line 338
    .line 339
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    const/16 v1, 0xc8

    .line 344
    .line 345
    invoke-virtual {v0, v1, v1}, LI2/b;->x0(II)LI2/b;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    new-instance v1, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$1;

    .line 350
    .line 351
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$1;-><init>(Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v0, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 355
    .line 356
    .line 357
    goto :goto_2

    .line 358
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->requestBuilder:LI2/f;

    .line 359
    .line 360
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 361
    .line 362
    .line 363
    move-result-object v1

    .line 364
    invoke-virtual {v1, v2}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    invoke-virtual {v0, v1}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    invoke-virtual {v0, v4}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 377
    .line 378
    invoke-virtual {v0, v1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 379
    .line 380
    .line 381
    goto :goto_2

    .line 382
    :cond_8
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 387
    .line 388
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 389
    .line 390
    .line 391
    :goto_2
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;->checkbox:Landroid/widget/CheckBox;

    .line 392
    .line 393
    const/4 v1, 0x0

    .line 394
    invoke-static {p2, v0, v1, v1}, LH4/u;->b(ILandroid/widget/CheckBox;Landroid/widget/ImageView;Landroid/view/View$OnClickListener;)V

    .line 395
    .line 396
    .line 397
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;->containerView:Landroid/widget/RelativeLayout;

    .line 398
    .line 399
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 400
    .line 401
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V

    .line 402
    .line 403
    .line 404
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;->songName:Landroid/widget/TextView;

    .line 405
    .line 406
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 407
    .line 408
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 409
    .line 410
    .line 411
    move-result-object p2

    .line 412
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 413
    .line 414
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->initCurrentPlayViewIv(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 415
    .line 416
    .line 417
    goto :goto_3

    .line 418
    :cond_9
    const/4 v1, 0x3

    .line 419
    if-ne v5, v1, :cond_b

    .line 420
    .line 421
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->styleDbName:Ljava/lang/String;

    .line 422
    .line 423
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 424
    .line 425
    .line 426
    move-result v1

    .line 427
    if-eqz v1, :cond_a

    .line 428
    .line 429
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 430
    .line 431
    :cond_a
    check-cast p1, LH4/u;

    .line 432
    .line 433
    iget-object v1, p1, LH4/u;->a:Landroid/view/View;

    .line 434
    .line 435
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 436
    .line 437
    .line 438
    move-result-object v3

    .line 439
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 440
    .line 441
    .line 442
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 443
    .line 444
    iget-object v3, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 445
    .line 446
    invoke-static {v1, v3, v2}, LH4/u;->j(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    new-instance v1, Ljava/lang/StringBuilder;

    .line 450
    .line 451
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 452
    .line 453
    .line 454
    iget v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSongCount:I

    .line 455
    .line 456
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 457
    .line 458
    .line 459
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 460
    .line 461
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    const v3, 0x7f130094

    .line 466
    .line 467
    .line 468
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v0

    .line 472
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 473
    .line 474
    .line 475
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    iget-object v1, p1, LH4/u;->c:Landroid/widget/TextView;

    .line 480
    .line 481
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 482
    .line 483
    .line 484
    iget-object v0, p1, LH4/u;->j:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 485
    .line 486
    invoke-direct {p0, v0, v2}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->initStyleCover(Landroid/widget/ImageView;Ljava/lang/String;)V

    .line 487
    .line 488
    .line 489
    iget-object v0, p1, LH4/u;->h:Landroid/widget/CheckBox;

    .line 490
    .line 491
    iget-object v1, p1, LH4/u;->g:Landroid/widget/ImageView;

    .line 492
    .line 493
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mOptionListener:Landroid/view/View$OnClickListener;

    .line 494
    .line 495
    invoke-static {p2, v0, v1, v2}, LH4/u;->b(ILandroid/widget/CheckBox;Landroid/widget/ImageView;Landroid/view/View$OnClickListener;)V

    .line 496
    .line 497
    .line 498
    iget-object p1, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 499
    .line 500
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 501
    .line 502
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 503
    .line 504
    .line 505
    move-result-object p2

    .line 506
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 507
    .line 508
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->initCurrentPlayViewIv(Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V

    .line 509
    .line 510
    .line 511
    :cond_b
    :goto_3
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mListener:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$OnItemClickListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$OnItemClickListener;->onItemClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 4

    .line 1
    const p1, 0x7f0d01a2

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d01b6

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    if-ne p2, v2, :cond_2

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1, v2}, Landroid/view/View;->setFocusable(Z)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p2, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    :goto_0
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-eqz p2, :cond_1

    .line 52
    .line 53
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    new-instance p2, LH4/u;

    .line 57
    .line 58
    invoke-direct {p2, p1}, LH4/u;-><init>(Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    return-object p2

    .line 62
    :cond_2
    const/4 v3, 0x2

    .line 63
    if-ne p2, v3, :cond_4

    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 66
    .line 67
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const p2, 0x7f0d0199

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 82
    .line 83
    .line 84
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    if-eqz p2, :cond_3

    .line 89
    .line 90
    invoke-virtual {p1, v2}, Landroid/view/View;->setFocusable(Z)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 94
    .line 95
    .line 96
    :cond_3
    new-instance p2, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;

    .line 97
    .line 98
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$GridViewHolder;-><init>(Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;Landroid/view/View;)V

    .line 99
    .line 100
    .line 101
    return-object p2

    .line 102
    :cond_4
    const/4 v3, 0x3

    .line 103
    if-ne p2, v3, :cond_7

    .line 104
    .line 105
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    if-eqz p2, :cond_5

    .line 110
    .line 111
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 112
    .line 113
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p1, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    goto :goto_1

    .line 122
    :cond_5
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 123
    .line 124
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    invoke-virtual {p2, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    :goto_1
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 136
    .line 137
    .line 138
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 139
    .line 140
    .line 141
    move-result p2

    .line 142
    if-eqz p2, :cond_6

    .line 143
    .line 144
    invoke-virtual {p1, v2}, Landroid/view/View;->setFocusable(Z)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 148
    .line 149
    .line 150
    :cond_6
    new-instance p2, LH4/u;

    .line 151
    .line 152
    invoke-direct {p2, p1}, LH4/u;-><init>(Landroid/view/View;)V

    .line 153
    .line 154
    .line 155
    return-object p2

    .line 156
    :cond_7
    return-object v1
.end method

.method public onLongClick(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mLongClickListener:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$OnItemLongClickListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$OnItemLongClickListener;->onItemLongClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 p1, 0x1

    .line 19
    return p1
.end method

.method public setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;LS7/c;Ljava/lang/String;)V
    .locals 0

    .line 6
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mDisplayImageOptions:LS7/c;

    .line 7
    invoke-virtual {p0, p1, p2, p4}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V

    return-void
.end method

.method public setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mCurrentShowState:I

    .line 2
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 3
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mStyleName:Ljava/lang/String;

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 5
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    return-void
.end method

.method public setOnItemClickListener(Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$OnItemClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mListener:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$OnItemClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$OnItemLongClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mLongClickListener:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$OnItemLongClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnOptionClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mOptionListener:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public updataStyleName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->mStyleName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
