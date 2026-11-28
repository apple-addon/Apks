.class public Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnLongClickListener;
.implements Landroid/widget/SectionIndexer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;,
        Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$OnRecyclerViewItemLongClickListener;,
        Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$GridViewHolder;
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

.field private mArtistName:Ljava/lang/String;

.field private mContext:Landroid/content/Context;

.field mCurrentShowState:I

.field private mDisplayImageOptions:LS7/c;

.field private mListener:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;

.field private mLongClickListener:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$OnRecyclerViewItemLongClickListener;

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

.field public mOptionListener:Landroid/view/View$OnClickListener;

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
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mOpenItemModelCache:Z

    .line 6
    .line 7
    new-instance v1, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mCurrentShowState:I

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->isDriveMode:Z

    .line 18
    .line 19
    const-string v0, "ABCDEFGHIJKLMNOPQRSTUVWXYZ#"

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mSections:Ljava/lang/String;

    .line 22
    .line 23
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 24
    .line 25
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 26
    .line 27
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mDisplayImageOptions:LS7/c;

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
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->artistDbName:Ljava/lang/String;

    .line 36
    .line 37
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 38
    .line 39
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    const p3, 0x7f130737

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    const-class p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 57
    .line 58
    invoke-virtual {p1, p2}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    sget-object p2, LO2/c;->e:LO2/c;

    .line 63
    .line 64
    invoke-virtual {p1, p2}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const p2, 0x7f08048f

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, p2}, LI2/f;->x0(I)LI2/f;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    new-instance p2, LI5/a;

    .line 76
    .line 77
    invoke-direct {p2}, LI5/a;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, p2}, LI2/f;->u0(Lh3/f;)LI2/f;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->requestBuilder:LI2/f;

    .line 85
    .line 86
    return-void
.end method

.method private adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-boolean v2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->isDriveMode:Z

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
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mOptionListener:Landroid/view/View$OnClickListener;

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
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    const v0, 0x7f0804c4

    .line 44
    .line 45
    .line 46
    invoke-virtual {p3, p2, v0}, Lcom/auraudio/music/skinloader/a;->Y(Landroid/view/View;I)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    if-eqz p3, :cond_4

    .line 51
    .line 52
    invoke-virtual {p3, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 53
    .line 54
    .line 55
    :cond_4
    const/16 p3, 0x8

    .line 56
    .line 57
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 58
    .line 59
    .line 60
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    invoke-virtual {p3, p1}, Lcom/auraudio/music/tools/BatchModeTool;->checkIsSelected(I)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_5

    .line 69
    .line 70
    const/4 p1, 0x1

    .line 71
    invoke-virtual {p2, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_5
    invoke-virtual {p2, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 76
    .line 77
    .line 78
    :goto_1
    return-void
.end method

.method private getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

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
    iget v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mCurrentShowState:I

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
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 51
    .line 52
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 57
    .line 58
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mArtistName:Ljava/lang/String;

    .line 59
    .line 60
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Ljava/lang/String;)V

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
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-boolean v1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mOpenItemModelCache:Z

    .line 83
    .line 84
    if-eqz v1, :cond_4

    .line 85
    .line 86
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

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
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mArtistName:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-nez p2, :cond_3

    .line 34
    .line 35
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mArtistName:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    if-eqz p2, :cond_3

    .line 46
    .line 47
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-eqz p2, :cond_2

    .line 52
    .line 53
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 57
    .line 58
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 59
    .line 60
    const/4 v1, 0x1

    .line 61
    invoke-static {v0, p1, p2, v1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;Z)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    .line 66
    .line 67
    .line 68
    :cond_4
    :goto_1
    return-void
.end method


# virtual methods
.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mCurrentShowState:I

    .line 2
    .line 3
    return p1
.end method

.method public getPositionForSection(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object v0
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 8

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;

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
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mArtistName:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    iget v5, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mCurrentShowState:I

    .line 25
    .line 26
    const/4 v6, 0x1

    .line 27
    if-ne v5, v6, :cond_2

    .line 28
    .line 29
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->artistDbName:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_1

    .line 36
    .line 37
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 38
    .line 39
    :cond_1
    check-cast p1, LH4/u;

    .line 40
    .line 41
    iget-object v5, p1, LH4/u;->a:Landroid/view/View;

    .line 42
    .line 43
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    invoke-virtual {v5, v6}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iget-object v5, p1, LH4/u;->c:Landroid/widget/TextView;

    .line 51
    .line 52
    invoke-virtual {v5, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 56
    .line 57
    iget-object v5, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 58
    .line 59
    invoke-static {v3, v5, v2}, LH4/u;->j(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iget-object v2, p1, LH4/u;->f:Landroid/widget/ImageView;

    .line 63
    .line 64
    iget v3, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 65
    .line 66
    iget v5, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    .line 67
    .line 68
    iget-wide v6, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    .line 69
    .line 70
    long-to-int v7, v6

    .line 71
    invoke-static {v2, v3, v5, v7, v1}, LH4/u;->k(Landroid/widget/ImageView;IIIZ)V

    .line 72
    .line 73
    .line 74
    iget-object v2, p1, LH4/u;->h:Landroid/widget/CheckBox;

    .line 75
    .line 76
    iget-object v3, p1, LH4/u;->g:Landroid/widget/ImageView;

    .line 77
    .line 78
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mOptionListener:Landroid/view/View$OnClickListener;

    .line 79
    .line 80
    invoke-static {p2, v2, v3, v5}, LH4/u;->b(ILandroid/widget/CheckBox;Landroid/widget/ImageView;Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 84
    .line 85
    iget-object v3, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 86
    .line 87
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 88
    .line 89
    invoke-virtual {v5, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 94
    .line 95
    invoke-static {v2, v3, p2}, LH4/u;->g(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 96
    .line 97
    .line 98
    iget-object p2, p1, LH4/u;->l:Landroid/widget/ImageView;

    .line 99
    .line 100
    invoke-static {v1, p2}, LH4/u;->initMmqShow(ZLandroid/widget/ImageView;)V

    .line 101
    .line 102
    .line 103
    iget-object p2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 104
    .line 105
    if-eqz p2, :cond_6

    .line 106
    .line 107
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 108
    .line 109
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result p2

    .line 113
    if-nez p2, :cond_6

    .line 114
    .line 115
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->requestBuilder:LI2/f;

    .line 116
    .line 117
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    const v1, 0x7f080492

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-virtual {p2, v0}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    invoke-virtual {p2, v4}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    iget-object p1, p1, LH4/u;->j:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 137
    .line 138
    invoke-virtual {p2, p1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 139
    .line 140
    .line 141
    goto/16 :goto_2

    .line 142
    .line 143
    :cond_2
    const/4 v1, 0x2

    .line 144
    if-ne v5, v1, :cond_6

    .line 145
    .line 146
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->artistDbName:Ljava/lang/String;

    .line 147
    .line 148
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-eqz v1, :cond_3

    .line 153
    .line 154
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->unknowName:Ljava/lang/String;

    .line 155
    .line 156
    :cond_3
    check-cast p1, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$GridViewHolder;

    .line 157
    .line 158
    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 159
    .line 160
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    invoke-virtual {v1, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$GridViewHolder;->songName:Landroid/widget/TextView;

    .line 168
    .line 169
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 170
    .line 171
    .line 172
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$GridViewHolder;->artrsitView:Landroid/widget/TextView;

    .line 173
    .line 174
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 175
    .line 176
    .line 177
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 178
    .line 179
    invoke-virtual {v1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 184
    .line 185
    iget-object v3, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$GridViewHolder;->tvCount:Landroid/widget/TextView;

    .line 186
    .line 187
    new-instance v5, Ljava/lang/StringBuilder;

    .line 188
    .line 189
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioCount()I

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    const-string v1, ""

    .line 200
    .line 201
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 209
    .line 210
    .line 211
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 212
    .line 213
    const-string v1, "audio-meta-file://"

    .line 214
    .line 215
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    const v1, 0x7f08048f

    .line 220
    .line 221
    .line 222
    if-eqz v0, :cond_5

    .line 223
    .line 224
    :try_start_0
    new-instance v0, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 225
    .line 226
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;-><init>()V

    .line 227
    .line 228
    .line 229
    iput-object v2, v0, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->name:Ljava/lang/String;

    .line 230
    .line 231
    invoke-static {}, La5/b;->c()La5/b;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    invoke-virtual {v2, v0}, La5/b;->f(Lcom/auraudio/music/database/entity/local/AlbumConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    if-eqz v0, :cond_4

    .line 240
    .line 241
    new-instance v2, Lcom/activeandroid/query/Select;

    .line 242
    .line 243
    invoke-direct {v2}, Lcom/activeandroid/query/Select;-><init>()V

    .line 244
    .line 245
    .line 246
    const-class v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 247
    .line 248
    invoke-virtual {v2, v3}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    const-string v3, "Path=?"

    .line 253
    .line 254
    new-array v5, v6, [Ljava/lang/Object;

    .line 255
    .line 256
    iget-object v0, v0, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 257
    .line 258
    const/4 v6, 0x0

    .line 259
    aput-object v0, v5, v6

    .line 260
    .line 261
    invoke-virtual {v2, v3, v5}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    if-eqz v0, :cond_4

    .line 270
    .line 271
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    if-nez v2, :cond_4

    .line 276
    .line 277
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 278
    .line 279
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 284
    .line 285
    invoke-direct {v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 286
    .line 287
    .line 288
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 289
    .line 290
    invoke-direct {v0, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 291
    .line 292
    .line 293
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 294
    .line 295
    .line 296
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 297
    goto :goto_0

    .line 298
    :catchall_0
    move-exception v0

    .line 299
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 300
    .line 301
    .line 302
    :cond_4
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->requestBuilder:LI2/f;

    .line 303
    .line 304
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    invoke-virtual {v2, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    invoke-virtual {v0, v1}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    invoke-virtual {v0, v4}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 321
    .line 322
    invoke-virtual {v0, v1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 323
    .line 324
    .line 325
    goto :goto_1

    .line 326
    :cond_5
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    iget-object v2, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 331
    .line 332
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 333
    .line 334
    .line 335
    :goto_1
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$GridViewHolder;->checkbox:Landroid/widget/CheckBox;

    .line 336
    .line 337
    const/4 v1, 0x0

    .line 338
    invoke-direct {p0, p2, v0, v1}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->changeCheckboxStateWhenSelectMode(ILandroid/widget/CheckBox;Landroid/widget/ImageView;)V

    .line 339
    .line 340
    .line 341
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$GridViewHolder;->containerView:Landroid/widget/RelativeLayout;

    .line 342
    .line 343
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 344
    .line 345
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V

    .line 346
    .line 347
    .line 348
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$GridViewHolder;->songName:Landroid/widget/TextView;

    .line 349
    .line 350
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 351
    .line 352
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 353
    .line 354
    .line 355
    move-result-object p2

    .line 356
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 357
    .line 358
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->initCurrentPlayViewIv(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 359
    .line 360
    .line 361
    :cond_6
    :goto_2
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mListener:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;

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
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;->onItemClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 2

    .line 1
    const/4 p1, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    if-ne p2, v0, :cond_2

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    const v1, 0x7f0d01b6

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, v1, p1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 26
    .line 27
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    const v1, 0x7f0d01a2

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2, v1, p1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    :goto_0
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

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
    invoke-virtual {p1, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 51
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
    const/4 v1, 0x2

    .line 63
    if-ne p2, v1, :cond_4

    .line 64
    .line 65
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 66
    .line 67
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    const v1, 0x7f0d0199

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, v1, p1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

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
    invoke-virtual {p1, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 94
    .line 95
    .line 96
    :cond_3
    new-instance p2, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$GridViewHolder;

    .line 97
    .line 98
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$GridViewHolder;-><init>(Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;Landroid/view/View;)V

    .line 99
    .line 100
    .line 101
    return-object p2

    .line 102
    :cond_4
    return-object p1
.end method

.method public onLongClick(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mLongClickListener:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$OnRecyclerViewItemLongClickListener;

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
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$OnRecyclerViewItemLongClickListener;->onItemLongClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 p1, 0x1

    .line 19
    return p1
.end method

.method public setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mCurrentShowState:I

    .line 2
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 3
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mArtistName:Ljava/lang/String;

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mMap_ItemModel:Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 5
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    return-void
.end method

.method public setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;LS7/c;)V
    .locals 0

    .line 6
    iput-object p4, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mDisplayImageOptions:LS7/c;

    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V

    return-void
.end method

.method public setOnItemClickListener(Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mListener:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$OnRecyclerViewItemLongClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mLongClickListener:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$OnRecyclerViewItemLongClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnOptionClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->mOptionListener:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method
