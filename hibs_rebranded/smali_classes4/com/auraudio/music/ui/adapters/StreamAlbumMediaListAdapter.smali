.class public Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;
.super Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/widget/SectionIndexer;
.implements Lcom/auraudio/music/tools/LimitListViewLoadImageTool$AbsListViewLimitLoaderImageListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;,
        Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ICoverFetch;
    }
.end annotation


# instance fields
.field private impl:Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ICoverFetch;

.field private isDriveMode:Z

.field private mClickPosition:I

.field private mContext:Landroid/content/Context;

.field private mInflater:Landroid/view/LayoutInflater;

.field private mIsLoadImage:Z

.field private mIsScroll:Z

.field private mLastPosition:I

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

.field private mMediaList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/Album;",
            ">;"
        }
    .end annotation
.end field

.field private mParams_Container_SongName:Landroid/view/ViewGroup$LayoutParams;

.field private mPoList:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private mViList:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field private para:Landroid/view/ViewGroup$LayoutParams;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/widget/GridView;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->isDriveMode:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-boolean v1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mIsScroll:Z

    .line 9
    .line 10
    new-instance v1, Ljava/util/LinkedList;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    .line 16
    .line 17
    new-instance v1, Ljava/util/LinkedList;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mViList:Ljava/util/LinkedList;

    .line 23
    .line 24
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mIsLoadImage:Z

    .line 25
    .line 26
    const/4 v0, -0x1

    .line 27
    iput v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mClickPosition:I

    .line 28
    .line 29
    iput v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mLastPosition:I

    .line 30
    .line 31
    new-instance v0, Ljava/util/HashMap;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 37
    .line 38
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->mGridView:Landroid/widget/GridView;

    .line 39
    .line 40
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 41
    .line 42
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 47
    .line 48
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->clearView()V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method private adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->para:Landroid/view/ViewGroup$LayoutParams;

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mParams_Container_SongName:Landroid/view/ViewGroup$LayoutParams;

    .line 26
    .line 27
    iget-boolean p2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->isDriveMode:Z

    .line 28
    .line 29
    if-eqz p2, :cond_0

    .line 30
    .line 31
    const/4 p2, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p2, 0x3

    .line 34
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    const/16 p2, 0x8

    .line 41
    .line 42
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->para:Landroid/view/ViewGroup$LayoutParams;

    .line 43
    .line 44
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 45
    .line 46
    const/high16 v3, 0x41c00000    # 24.0f

    .line 47
    .line 48
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    sub-int/2addr v0, v2

    .line 53
    div-int/2addr v0, p2

    .line 54
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 55
    .line 56
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->para:Landroid/view/ViewGroup$LayoutParams;

    .line 57
    .line 58
    iget v0, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 59
    .line 60
    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 61
    .line 62
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mParams_Container_SongName:Landroid/view/ViewGroup$LayoutParams;

    .line 63
    .line 64
    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 65
    .line 66
    invoke-virtual {p1, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    return-void
.end method

.method private changeCheckboxStateWhenSelectMode(ILandroid/widget/CheckBox;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const v2, 0x7f0804c4

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p2, v2}, Lcom/auraudio/music/skinloader/a;->Y(Landroid/view/View;I)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/16 v0, 0x8

    .line 27
    .line 28
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/BatchModeTool;->checkIsSelected(I)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    invoke-virtual {p2, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {p2, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 47
    .line 48
    .line 49
    :goto_1
    return-void
.end method

.method private checkIsAllMusicIsMmq(Lcom/auraudio/subsonicapi/entity/Album;Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->mGridview_item_mmqshow:Landroid/widget/ImageView;

    .line 4
    .line 5
    const/16 p2, 0x8

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private clearView()V
    .locals 2

    .line 1
    const-class v0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/LinkedList;->clear()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mViList:Ljava/util/LinkedList;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/LinkedList;->clear()V

    .line 12
    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    throw v1
.end method

.method private getAlbumCount(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)I
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioCount()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method private getCoverUrl(Lcom/auraudio/subsonicapi/entity/Album;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->impl:Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ICoverFetch;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ICoverFetch;->getCoverUrl(Lcom/auraudio/subsonicapi/entity/Album;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method private initCurrentPlayItem(Landroid/widget/TextView;Lcom/auraudio/subsonicapi/entity/Album;)V
    .locals 0

    return-void
.end method

.method private loadCover(ILandroid/widget/ImageView;Lcom/auraudio/subsonicapi/entity/Album;Landroid/widget/RelativeLayout;)V
    .locals 0

    .line 1
    if-eqz p3, :cond_1

    .line 2
    .line 3
    iget-object p1, p3, Lcom/auraudio/subsonicapi/entity/Album;->coverArt:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-direct {p0, p3}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->getCoverUrl(Lcom/auraudio/subsonicapi/entity/Album;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    invoke-virtual {p1, p3}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    const p4, 0x7f08048f

    .line 31
    .line 32
    .line 33
    invoke-virtual {p3, p4}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    invoke-virtual {p1, p3}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    :goto_0
    invoke-direct {p0, p2, p4}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->setDefaultImage(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 46
    .line 47
    .line 48
    :goto_1
    return-void
.end method

.method private loadImagViewResources(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V
    .locals 0

    return-void
.end method

.method private notifyUpdateItemCover(ILandroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/subsonicapi/entity/Album;

    .line 8
    .line 9
    invoke-direct {p0, p1, p2, v0, p3}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->loadCover(ILandroid/widget/ImageView;Lcom/auraudio/subsonicapi/entity/Album;Landroid/widget/RelativeLayout;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private setDefaultImage(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f08048f

    .line 8
    .line 9
    .line 10
    invoke-static {v0, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 15
    .line 16
    const/high16 v2, 0x40800000    # 4.0f

    .line 17
    .line 18
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/Util;->dip2px(Landroid/content/Context;F)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x3

    .line 23
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/BItmapRoundUtils;->roundBitMap(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkEnableSetAlbumTitleBackgroungThemeColor()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0, p2}, Lcom/auraudio/music/tools/ThemeColorProducteFactory;->setTheThemeColor(Landroid/graphics/Bitmap;Landroid/widget/RelativeLayout;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 41
    .line 42
    .line 43
    :goto_0
    return-void
.end method


# virtual methods
.method public addClickPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mClickPosition:I

    .line 2
    .line 3
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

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

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/subsonicapi/entity/Album;

    .line 18
    .line 19
    iget-object p1, p1, Lcom/auraudio/subsonicapi/entity/Album;->name:Ljava/lang/String;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const-string p1, "Unknown"

    .line 23
    .line 24
    :goto_0
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getPositionForSection(I)I
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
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
    invoke-static {}, Lcom/auraudio/music/ui/fragment/L0;->getSections()[Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 9

    .line 1
    const/4 p2, 0x0

    .line 2
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    .line 3
    .line 4
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p3, v0}, Ljava/util/LinkedList;->contains(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    const v0, 0x7f130065

    .line 13
    .line 14
    .line 15
    const v1, 0x7f130066

    .line 16
    .line 17
    .line 18
    if-nez p3, :cond_5

    .line 19
    .line 20
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/util/LinkedList;->size()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/16 v3, 0x50

    .line 27
    .line 28
    if-lt v2, v3, :cond_0

    .line 29
    .line 30
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    .line 31
    .line 32
    invoke-virtual {v2, p2}, Ljava/util/LinkedList;->remove(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mViList:Ljava/util/LinkedList;

    .line 36
    .line 37
    invoke-virtual {v2, p2}, Ljava/util/LinkedList;->remove(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    :cond_0
    new-instance v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;

    .line 41
    .line 42
    invoke-direct {v2}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;-><init>()V

    .line 43
    .line 44
    .line 45
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 46
    .line 47
    invoke-static {v3}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    const/4 v4, 0x0

    .line 52
    if-eqz v3, :cond_1

    .line 53
    .line 54
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 55
    .line 56
    const v5, 0x7f0d019e

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3, v5, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 65
    .line 66
    const v5, 0x7f0d0199

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, v5, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    :goto_0
    const v4, 0x7f0a0469

    .line 74
    .line 75
    .line 76
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    check-cast v4, Landroid/widget/RelativeLayout;

    .line 81
    .line 82
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->l1:Landroid/widget/RelativeLayout;

    .line 83
    .line 84
    const v4, 0x7f0a0017

    .line 85
    .line 86
    .line 87
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    check-cast v4, Landroid/widget/ImageView;

    .line 92
    .line 93
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->picImageView:Landroid/widget/ImageView;

    .line 94
    .line 95
    const v4, 0x7f0a0221

    .line 96
    .line 97
    .line 98
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    check-cast v4, Landroid/widget/ImageView;

    .line 103
    .line 104
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->curplayItem:Landroid/widget/ImageView;

    .line 105
    .line 106
    const v4, 0x7f0a016d

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    check-cast v4, Landroid/widget/CheckBox;

    .line 114
    .line 115
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->checkbox:Landroid/widget/CheckBox;

    .line 116
    .line 117
    const v4, 0x7f0a0019

    .line 118
    .line 119
    .line 120
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    check-cast v4, Landroid/widget/TextView;

    .line 125
    .line 126
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->nameTextView:Landroid/widget/TextView;

    .line 127
    .line 128
    const v4, 0x7f0a0016

    .line 129
    .line 130
    .line 131
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    check-cast v4, Landroid/widget/TextView;

    .line 136
    .line 137
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->countTextView:Landroid/widget/TextView;

    .line 138
    .line 139
    const v4, 0x7f0a00d1

    .line 140
    .line 141
    .line 142
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    check-cast v4, Landroid/widget/RelativeLayout;

    .line 147
    .line 148
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

    .line 149
    .line 150
    const v4, 0x7f0a0392

    .line 151
    .line 152
    .line 153
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    check-cast v4, Landroid/widget/ImageView;

    .line 158
    .line 159
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->mGridview_item_mmqshow:Landroid/widget/ImageView;

    .line 160
    .line 161
    iget-object v4, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->l1:Landroid/widget/RelativeLayout;

    .line 162
    .line 163
    iget-object v5, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->picImageView:Landroid/widget/ImageView;

    .line 164
    .line 165
    invoke-direct {p0, v4, v5}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V

    .line 166
    .line 167
    .line 168
    iget-object v4, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->curplayItem:Landroid/widget/ImageView;

    .line 169
    .line 170
    invoke-static {v4}, Lcom/auraudio/music/tools/AnimationTool;->setViewGone(Landroid/view/View;)V

    .line 171
    .line 172
    .line 173
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 174
    .line 175
    invoke-static {v4}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    if-nez v4, :cond_2

    .line 180
    .line 181
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->para:Landroid/view/ViewGroup$LayoutParams;

    .line 182
    .line 183
    if-eqz v4, :cond_2

    .line 184
    .line 185
    iget-object v5, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->picImageView:Landroid/widget/ImageView;

    .line 186
    .line 187
    invoke-virtual {v5, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 188
    .line 189
    .line 190
    :cond_2
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 191
    .line 192
    invoke-interface {v4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    check-cast v4, Lcom/auraudio/subsonicapi/entity/Album;

    .line 197
    .line 198
    iget-object v5, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->nameTextView:Landroid/widget/TextView;

    .line 199
    .line 200
    iget-object v6, v4, Lcom/auraudio/subsonicapi/entity/Album;->name:Ljava/lang/String;

    .line 201
    .line 202
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 203
    .line 204
    .line 205
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 210
    .line 211
    .line 212
    move-result v5

    .line 213
    if-eqz v5, :cond_3

    .line 214
    .line 215
    iget-object v5, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->countTextView:Landroid/widget/TextView;

    .line 216
    .line 217
    iget-object v6, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 218
    .line 219
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    iget v7, v4, Lcom/auraudio/subsonicapi/entity/Album;->songCount:I

    .line 224
    .line 225
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 226
    .line 227
    .line 228
    move-result-object v7

    .line 229
    const/4 v8, 0x1

    .line 230
    new-array v8, v8, [Ljava/lang/Object;

    .line 231
    .line 232
    aput-object v7, v8, p2

    .line 233
    .line 234
    const v7, 0x7f1306e6

    .line 235
    .line 236
    .line 237
    invoke-virtual {v6, v7, v8}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v6

    .line 241
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 242
    .line 243
    .line 244
    goto :goto_1

    .line 245
    :cond_3
    iget-object v5, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->countTextView:Landroid/widget/TextView;

    .line 246
    .line 247
    iget-object v6, v4, Lcom/auraudio/subsonicapi/entity/Album;->artist:Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 250
    .line 251
    .line 252
    invoke-direct {p0, v4, v2}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->checkIsAllMusicIsMmq(Lcom/auraudio/subsonicapi/entity/Album;Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;)V

    .line 253
    .line 254
    .line 255
    :goto_1
    iget-object v5, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

    .line 256
    .line 257
    invoke-static {p2, p2, p2, p2}, Landroid/graphics/Color;->argb(IIII)I

    .line 258
    .line 259
    .line 260
    move-result p2

    .line 261
    invoke-virtual {v5, p2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 262
    .line 263
    .line 264
    iget-boolean p2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mIsScroll:Z

    .line 265
    .line 266
    if-eqz p2, :cond_4

    .line 267
    .line 268
    iget-object p2, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->picImageView:Landroid/widget/ImageView;

    .line 269
    .line 270
    iget-object v4, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

    .line 271
    .line 272
    invoke-direct {p0, p2, v4}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->setDefaultImage(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 273
    .line 274
    .line 275
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 276
    .line 277
    invoke-virtual {v3, v1, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    goto :goto_2

    .line 281
    :cond_4
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 282
    .line 283
    invoke-virtual {v3, v1, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    iget-object p2, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->picImageView:Landroid/widget/ImageView;

    .line 287
    .line 288
    iget-object v5, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

    .line 289
    .line 290
    invoke-direct {p0, p1, p2, v4, v5}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->loadCover(ILandroid/widget/ImageView;Lcom/auraudio/subsonicapi/entity/Album;Landroid/widget/RelativeLayout;)V

    .line 291
    .line 292
    .line 293
    :goto_2
    invoke-virtual {v3, v0, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 294
    .line 295
    .line 296
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    .line 297
    .line 298
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-virtual {p2, v0}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mViList:Ljava/util/LinkedList;

    .line 306
    .line 307
    invoke-virtual {p2, v3}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    goto :goto_3

    .line 311
    :cond_5
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mViList:Ljava/util/LinkedList;

    .line 312
    .line 313
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    .line 314
    .line 315
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    invoke-virtual {v2, v3}, Ljava/util/LinkedList;->indexOf(Ljava/lang/Object;)I

    .line 320
    .line 321
    .line 322
    move-result v2

    .line 323
    invoke-virtual {p2, v2}, Ljava/util/LinkedList;->get(I)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object p2

    .line 327
    move-object v3, p2

    .line 328
    check-cast v3, Landroid/view/View;

    .line 329
    .line 330
    invoke-virtual {v3, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object p2

    .line 334
    move-object v2, p2

    .line 335
    check-cast v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;

    .line 336
    .line 337
    :goto_3
    invoke-virtual {v3, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object p2

    .line 341
    check-cast p2, Ljava/lang/Boolean;

    .line 342
    .line 343
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 344
    .line 345
    .line 346
    move-result p2

    .line 347
    if-nez p2, :cond_6

    .line 348
    .line 349
    iget-boolean p2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mIsScroll:Z

    .line 350
    .line 351
    if-nez p2, :cond_6

    .line 352
    .line 353
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 354
    .line 355
    invoke-virtual {v3, v1, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 356
    .line 357
    .line 358
    iget-object p2, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->picImageView:Landroid/widget/ImageView;

    .line 359
    .line 360
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 361
    .line 362
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    check-cast v0, Lcom/auraudio/subsonicapi/entity/Album;

    .line 367
    .line 368
    iget-object v1, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

    .line 369
    .line 370
    invoke-direct {p0, p1, p2, v0, v1}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->loadCover(ILandroid/widget/ImageView;Lcom/auraudio/subsonicapi/entity/Album;Landroid/widget/RelativeLayout;)V

    .line 371
    .line 372
    .line 373
    :cond_6
    iget p2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mLastPosition:I

    .line 374
    .line 375
    if-ne p2, p1, :cond_7

    .line 376
    .line 377
    if-nez p3, :cond_8

    .line 378
    .line 379
    :cond_7
    iput p1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mLastPosition:I

    .line 380
    .line 381
    iget-object p2, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->checkbox:Landroid/widget/CheckBox;

    .line 382
    .line 383
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->changeCheckboxStateWhenSelectMode(ILandroid/widget/CheckBox;)V

    .line 384
    .line 385
    .line 386
    iget-object p2, v2, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ViewHolder;->nameTextView:Landroid/widget/TextView;

    .line 387
    .line 388
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 389
    .line 390
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 391
    .line 392
    .line 393
    move-result-object p1

    .line 394
    check-cast p1, Lcom/auraudio/subsonicapi/entity/Album;

    .line 395
    .line 396
    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->initCurrentPlayItem(Landroid/widget/TextView;Lcom/auraudio/subsonicapi/entity/Album;)V

    .line 397
    .line 398
    .line 399
    :cond_8
    return-object v3
.end method

.method public getmMediaList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/Album;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public notifyDataSetChanged()V
    .locals 4

    .line 9
    invoke-super {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->drive_mode:Ljava/lang/String;

    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mContext:Landroid/content/Context;

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->isDriveMode:Z

    return-void
.end method

.method public notifyDataSetChanged(Z)V
    .locals 2

    if-eqz p1, :cond_0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->clearView()V

    goto :goto_0

    .line 2
    :cond_0
    iget p1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mClickPosition:I

    const/4 v0, -0x1

    if-eq p1, v0, :cond_2

    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/util/LinkedList;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    iget v1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mClickPosition:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/util/LinkedList;->indexOf(Ljava/lang/Object;)I

    move-result p1

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    invoke-virtual {v1, p1}, Ljava/util/LinkedList;->remove(I)Ljava/lang/Object;

    .line 6
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mViList:Ljava/util/LinkedList;

    invoke-virtual {v1, p1}, Ljava/util/LinkedList;->remove(I)Ljava/lang/Object;

    .line 7
    :cond_1
    iput v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mClickPosition:I

    .line 8
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->notifyDataSetChanged()V

    return-void
.end method

.method public pauseRequests()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mIsLoadImage:Z

    .line 3
    .line 4
    return-void
.end method

.method public resumeRequests()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mIsLoadImage:Z

    .line 3
    .line 4
    return-void
.end method

.method public setCoverUrlImpl(Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ICoverFetch;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->impl:Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter$ICoverFetch;

    .line 2
    .line 3
    return-void
.end method

.method public setData(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/Album;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mMediaList:Ljava/util/List;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->notifyDataSetChanged(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setmIsScroll(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->mIsScroll:Z

    .line 2
    .line 3
    return-void
.end method

.method public updateItemCover(ILandroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a0017

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 9
    .line 10
    const v1, 0x7f0a00d1

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    check-cast p2, Landroid/widget/RelativeLayout;

    .line 18
    .line 19
    invoke-direct {p0, p1, v0, p2}, Lcom/auraudio/music/ui/adapters/StreamAlbumMediaListAdapter;->notifyUpdateItemCover(ILandroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
