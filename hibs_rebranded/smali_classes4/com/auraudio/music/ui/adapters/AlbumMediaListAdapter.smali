.class public Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;
.super Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/widget/SectionIndexer;
.implements Lcom/auraudio/music/tools/LimitListViewLoadImageTool$AbsListViewLimitLoaderImageListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "AlbumMediaListAdapter"


# instance fields
.field private CACHESIZEMAX:I

.field private defBitmap:Landroid/graphics/Bitmap;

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

.field private mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mOpenItemModelCache:Z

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

.field private options:LS7/c;

.field private para:Landroid/view/ViewGroup$LayoutParams;

.field private requestBuilder:LI2/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI2/f<",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            ">;"
        }
    .end annotation
.end field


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
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->isDriveMode:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-boolean v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mIsScroll:Z

    .line 9
    .line 10
    new-instance v1, Ljava/util/LinkedList;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    .line 16
    .line 17
    new-instance v1, Ljava/util/LinkedList;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mViList:Ljava/util/LinkedList;

    .line 23
    .line 24
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mIsLoadImage:Z

    .line 25
    .line 26
    const/4 v1, -0x1

    .line 27
    iput v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mClickPosition:I

    .line 28
    .line 29
    iput v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mLastPosition:I

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->defBitmap:Landroid/graphics/Bitmap;

    .line 33
    .line 34
    new-instance v1, Ljava/util/HashMap;

    .line 35
    .line 36
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 40
    .line 41
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mOpenItemModelCache:Z

    .line 42
    .line 43
    const/16 v0, 0xc8

    .line 44
    .line 45
    iput v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->CACHESIZEMAX:I

    .line 46
    .line 47
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->mGridView:Landroid/widget/GridView;

    .line 48
    .line 49
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 50
    .line 51
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 56
    .line 57
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->initImageloader()V

    .line 58
    .line 59
    .line 60
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->clearView()V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->loadImagViewResources(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->setDefaultImage(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_3

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->para:Landroid/view/ViewGroup$LayoutParams;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mParams_Container_SongName:Landroid/view/ViewGroup$LayoutParams;

    .line 31
    .line 32
    iget-boolean p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->isDriveMode:Z

    .line 33
    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    const/4 p2, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 p2, 0x3

    .line 39
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    const/16 p2, 0x8

    .line 46
    .line 47
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->para:Landroid/view/ViewGroup$LayoutParams;

    .line 48
    .line 49
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 50
    .line 51
    const/high16 v3, 0x41c00000    # 24.0f

    .line 52
    .line 53
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    sub-int/2addr v0, v2

    .line 58
    div-int/2addr v0, p2

    .line 59
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 60
    .line 61
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->para:Landroid/view/ViewGroup$LayoutParams;

    .line 62
    .line 63
    iget v0, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 64
    .line 65
    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 66
    .line 67
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mParams_Container_SongName:Landroid/view/ViewGroup$LayoutParams;

    .line 68
    .line 69
    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 70
    .line 71
    invoke-virtual {p1, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    return-void

    .line 75
    :cond_4
    :goto_1
    new-instance p1, Ljava/lang/Exception;

    .line 76
    .line 77
    const-string p2, "containerView==null || coverImageView==null"

    .line 78
    .line 79
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 83
    .line 84
    .line 85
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

.method private checkIsAllMusicIsMmq(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;)V
    .locals 6

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->mGridview_item_mmqshow:Landroid/widget/ImageView;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->getMmqShowLoadAt()J

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    const-wide/16 v3, 0x0

    .line 16
    .line 17
    cmp-long v5, v1, v3

    .line 18
    .line 19
    if-lez v5, :cond_2

    .line 20
    .line 21
    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->mGridview_item_mmqshow:Landroid/widget/ImageView;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->isMmqShow()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    :cond_1
    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-nez v1, :cond_3

    .line 39
    .line 40
    iget-object p1, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->mGridview_item_mmqshow:Landroid/widget/ImageView;

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_3
    new-instance v0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$1;

    .line 47
    .line 48
    invoke-direct {v0, p0, v1, p2, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$1;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method private clearView()V
    .locals 2

    .line 1
    const-class v0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/LinkedList;->clear()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mViList:Ljava/util/LinkedList;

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

.method private getImageWidth()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget v1, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 24
    .line 25
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    return v0
.end method

.method private getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMap_ItemModel:Ljava/util/Map;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMap_ItemModel:Ljava/util/Map;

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
    goto :goto_0

    .line 26
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 29
    .line 30
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 35
    .line 36
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 37
    .line 38
    .line 39
    iget-boolean v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mOpenItemModelCache:Z

    .line 40
    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 44
    .line 45
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    iget v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->CACHESIZEMAX:I

    .line 50
    .line 51
    if-le v1, v2, :cond_1

    .line 52
    .line 53
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 54
    .line 55
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 56
    .line 57
    .line 58
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 59
    .line 60
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    :cond_2
    move-object p1, v0

    .line 68
    :goto_0
    return-object p1
.end method

.method private initAlbumCover(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-string v0, "audio-meta-file://"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->options:LS7/c;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2, v1}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const p1, 0x7f08048f

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void
.end method

.method private initCurrentPlayItem(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    new-instance v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$3;

    .line 36
    .line 37
    invoke-direct {v2, p0, p2, v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$3;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Lja/B;->map(Lra/o;)Lja/B;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p2, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    new-instance v0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$2;

    .line 53
    .line 54
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$2;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;Landroid/widget/TextView;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, v0}, Lja/B;->subscribe(Lja/I;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    return-void
.end method

.method private initImageloader()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->intGlide()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private intGlide()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getImageWidth(Landroid/content/Context;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-class v2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 14
    .line 15
    invoke-virtual {v1, v2}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, LI2/f;->e0()LI2/f;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    sget-object v2, LO2/c;->f:LO2/c;

    .line 24
    .line 25
    invoke-virtual {v1, v2}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    div-int/lit8 v0, v0, 0x3

    .line 30
    .line 31
    invoke-virtual {v1, v0, v0}, LI2/f;->w0(II)LI2/f;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->requestBuilder:LI2/f;

    .line 36
    .line 37
    return-void
.end method

.method private loadCover(ILcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/RelativeLayout;)V
    .locals 2

    .line 1
    if-eqz p4, :cond_7

    .line 2
    .line 3
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_7

    .line 10
    .line 11
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 12
    .line 13
    const-string v0, "audio-meta-file://"

    .line 14
    .line 15
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    goto/16 :goto_3

    .line 22
    .line 23
    :cond_0
    :try_start_0
    new-instance p2, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 24
    .line 25
    invoke-direct {p2}, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p4}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p2, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->name:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {}, La5/b;->c()La5/b;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0, p2}, La5/b;->f(Lcom/auraudio/music/database/entity/local/AlbumConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 39
    .line 40
    .line 41
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    const-string v0, ""

    .line 43
    .line 44
    if-eqz p2, :cond_1

    .line 45
    .line 46
    :try_start_1
    iget-object p2, p2, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception p2

    .line 50
    goto :goto_2

    .line 51
    :cond_1
    move-object p2, v0

    .line 52
    :goto_0
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_3

    .line 57
    .line 58
    invoke-virtual {p4}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->getAlbum()Lcom/auraudio/music/smartplayer/meta/Album;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    if-eqz p2, :cond_2

    .line 63
    .line 64
    invoke-virtual {p4}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->getAlbum()Lcom/auraudio/music/smartplayer/meta/Album;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/meta/Album;->coverAudioPath:Ljava/lang/String;

    .line 69
    .line 70
    :cond_2
    move-object p2, v0

    .line 71
    :cond_3
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v0, p2}, LH5/e;->f(Ljava/lang/String;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    if-eqz p2, :cond_6

    .line 80
    .line 81
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-nez v0, :cond_6

    .line 90
    .line 91
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const-string v1, "http://"

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-nez v0, :cond_5

    .line 102
    .line 103
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    const-string v1, "https://"

    .line 108
    .line 109
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-eqz v0, :cond_4

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_4
    return-void

    .line 117
    :cond_5
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 118
    .line 119
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    invoke-virtual {v0, p2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    const v1, 0x7f08048f

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {p2, v0}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    sget-object v0, LO2/c;->c:LO2/c;

    .line 147
    .line 148
    invoke-virtual {p2, v0}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 149
    .line 150
    .line 151
    move-result-object p2

    .line 152
    invoke-virtual {p2, p3}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 153
    .line 154
    .line 155
    return-void

    .line 156
    :goto_2
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 157
    .line 158
    .line 159
    :cond_6
    invoke-virtual {p4}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    invoke-static {p2}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {p2, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 172
    .line 173
    .line 174
    move-result-object p2

    .line 175
    new-instance v0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$6;

    .line 176
    .line 177
    invoke-direct {v0, p0, p4}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$6;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p2, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 181
    .line 182
    .line 183
    move-result-object p2

    .line 184
    new-instance v0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$5;

    .line 185
    .line 186
    invoke-direct {v0, p0, p4}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$5;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p2, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 190
    .line 191
    .line 192
    move-result-object p2

    .line 193
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 194
    .line 195
    .line 196
    move-result-object p4

    .line 197
    invoke-virtual {p2, p4}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 198
    .line 199
    .line 200
    move-result-object p2

    .line 201
    new-instance p4, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$4;

    .line 202
    .line 203
    invoke-direct {p4, p0, p3, p5, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$4;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;I)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p2, p4}, Lja/B;->subscribe(Lja/I;)V

    .line 207
    .line 208
    .line 209
    goto :goto_4

    .line 210
    :cond_7
    :goto_3
    invoke-direct {p0, p3, p5}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->setDefaultImage(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 211
    .line 212
    .line 213
    :goto_4
    return-void
.end method

.method private loadImagViewResources(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result p4

    .line 5
    const/16 v0, 0x64

    .line 6
    .line 7
    if-le p4, v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 10
    .line 11
    .line 12
    move-result p4

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 15
    .line 16
    invoke-static {p4}, Lcom/auraudio/music/tools/Util;->getImageWidth(Landroid/content/Context;)I

    .line 17
    .line 18
    .line 19
    move-result p4

    .line 20
    div-int/lit8 p4, p4, 0x3

    .line 21
    .line 22
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->requestBuilder:LI2/f;

    .line 23
    .line 24
    new-instance v1, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$8;

    .line 25
    .line 26
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$8;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, LI2/f;->u0(Lh3/f;)LI2/f;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const v1, 0x7f08048f

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {p2, v0}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    sget-object v0, LO2/c;->f:LO2/c;

    .line 49
    .line 50
    invoke-virtual {p2, v0}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-virtual {p2, p4, p4}, LI2/f;->w0(II)LI2/f;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {p2, p3}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    new-instance p3, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$7;

    .line 63
    .line 64
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 65
    .line 66
    invoke-direct {p3, p0, p4}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$7;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;Landroid/content/Context;)V

    .line 67
    .line 68
    .line 69
    const/4 p4, 0x1

    .line 70
    new-array p4, p4, [LX2/e;

    .line 71
    .line 72
    const/4 v0, 0x0

    .line 73
    aput-object p3, p4, v0

    .line 74
    .line 75
    invoke-virtual {p2, p4}, LI2/f;->J0([LX2/e;)LI2/f;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p2, p1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method private notifyUpdateItemCover(ILandroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 6

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    move-object v4, v0

    .line 12
    check-cast v4, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 13
    .line 14
    move-object v0, p0

    .line 15
    move v1, p1

    .line 16
    move-object v3, p2

    .line 17
    move-object v5, p3

    .line 18
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->loadCover(ILcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/RelativeLayout;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private setDefaultImage(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->defBitmap:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const v1, 0x7f08048f

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->defBitmap:Landroid/graphics/Bitmap;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->defBitmap:Landroid/graphics/Bitmap;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    const/high16 v2, 0x40800000    # 4.0f

    .line 25
    .line 26
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/Util;->dip2px(Landroid/content/Context;F)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v2, 0x3

    .line 31
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/BItmapRoundUtils;->roundBitMap(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkEnableSetAlbumTitleBackgroungThemeColor()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->defBitmap:Landroid/graphics/Bitmap;

    .line 45
    .line 46
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ThemeColorProducteFactory;->setTheThemeColor(Landroid/graphics/Bitmap;Landroid/widget/RelativeLayout;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->defBitmap:Landroid/graphics/Bitmap;

    .line 51
    .line 52
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    return-void
.end method


# virtual methods
.method public addClickPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mClickPosition:I

    .line 2
    .line 3
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const-string p1, "Unknown"

    .line 25
    .line 26
    :goto_0
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getPositionForSection(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    invoke-static {}, Lcom/auraudio/music/ui/fragment/L0;->getSections()[Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 11

    .line 1
    const/4 p2, 0x0

    .line 2
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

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
    if-nez p3, :cond_c

    .line 19
    .line 20
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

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
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    .line 31
    .line 32
    invoke-virtual {v2, p2}, Ljava/util/LinkedList;->remove(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mViList:Ljava/util/LinkedList;

    .line 36
    .line 37
    invoke-virtual {v2, p2}, Ljava/util/LinkedList;->remove(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    :cond_0
    new-instance v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;

    .line 41
    .line 42
    invoke-direct {v2}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;-><init>()V

    .line 43
    .line 44
    .line 45
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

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
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mInflater:Landroid/view/LayoutInflater;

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
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mInflater:Landroid/view/LayoutInflater;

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
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->l1:Landroid/widget/RelativeLayout;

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
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->picImageView:Landroid/widget/ImageView;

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
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->curplayItem:Landroid/widget/ImageView;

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
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->checkbox:Landroid/widget/CheckBox;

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
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->nameTextView:Landroid/widget/TextView;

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
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->countTextView:Landroid/widget/TextView;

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
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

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
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->mGridview_item_mmqshow:Landroid/widget/ImageView;

    .line 160
    .line 161
    const v4, 0x7f0a08d6

    .line 162
    .line 163
    .line 164
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    check-cast v4, Landroid/widget/TextView;

    .line 169
    .line 170
    iput-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->tvCount:Landroid/widget/TextView;

    .line 171
    .line 172
    iget-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->l1:Landroid/widget/RelativeLayout;

    .line 173
    .line 174
    iget-object v5, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->picImageView:Landroid/widget/ImageView;

    .line 175
    .line 176
    invoke-direct {p0, v4, v5}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V

    .line 177
    .line 178
    .line 179
    iget-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->curplayItem:Landroid/widget/ImageView;

    .line 180
    .line 181
    if-eqz v4, :cond_2

    .line 182
    .line 183
    invoke-static {v4}, Lcom/auraudio/music/tools/AnimationTool;->setViewGone(Landroid/view/View;)V

    .line 184
    .line 185
    .line 186
    :cond_2
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 187
    .line 188
    invoke-static {v4}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 189
    .line 190
    .line 191
    move-result v4

    .line 192
    if-nez v4, :cond_3

    .line 193
    .line 194
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->para:Landroid/view/ViewGroup$LayoutParams;

    .line 195
    .line 196
    if-eqz v4, :cond_3

    .line 197
    .line 198
    iget-object v5, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->picImageView:Landroid/widget/ImageView;

    .line 199
    .line 200
    if-eqz v5, :cond_3

    .line 201
    .line 202
    invoke-virtual {v5, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 203
    .line 204
    .line 205
    :cond_3
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 206
    .line 207
    invoke-virtual {v4, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    move-object v9, v4

    .line 212
    check-cast v9, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 213
    .line 214
    if-nez v9, :cond_4

    .line 215
    .line 216
    new-instance p2, Ljava/lang/Exception;

    .line 217
    .line 218
    new-instance p3, Ljava/lang/StringBuilder;

    .line 219
    .line 220
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 221
    .line 222
    .line 223
    const-string v0, "albumInfo is null position:"

    .line 224
    .line 225
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 239
    .line 240
    .line 241
    return-object v3

    .line 242
    :cond_4
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 243
    .line 244
    .line 245
    move-result-object v7

    .line 246
    iget-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->nameTextView:Landroid/widget/TextView;

    .line 247
    .line 248
    if-eqz v4, :cond_5

    .line 249
    .line 250
    iget-object v5, v7, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 251
    .line 252
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 253
    .line 254
    .line 255
    :cond_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 260
    .line 261
    .line 262
    move-result v4

    .line 263
    if-eqz v4, :cond_6

    .line 264
    .line 265
    iget-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->countTextView:Landroid/widget/TextView;

    .line 266
    .line 267
    if-eqz v4, :cond_8

    .line 268
    .line 269
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    .line 270
    .line 271
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 272
    .line 273
    .line 274
    move-result-object v5

    .line 275
    invoke-virtual {v9}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioCount()I

    .line 276
    .line 277
    .line 278
    move-result v6

    .line 279
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 280
    .line 281
    .line 282
    move-result-object v6

    .line 283
    const/4 v8, 0x1

    .line 284
    new-array v8, v8, [Ljava/lang/Object;

    .line 285
    .line 286
    aput-object v6, v8, p2

    .line 287
    .line 288
    const v6, 0x7f1306e6

    .line 289
    .line 290
    .line 291
    invoke-virtual {v5, v6, v8}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v5

    .line 295
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 296
    .line 297
    .line 298
    goto :goto_1

    .line 299
    :cond_6
    iget-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->countTextView:Landroid/widget/TextView;

    .line 300
    .line 301
    if-eqz v4, :cond_7

    .line 302
    .line 303
    iget-object v5, v7, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 304
    .line 305
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 306
    .line 307
    .line 308
    :cond_7
    invoke-direct {p0, v9, v2}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->checkIsAllMusicIsMmq(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;)V

    .line 309
    .line 310
    .line 311
    :cond_8
    :goto_1
    iget-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->tvCount:Landroid/widget/TextView;

    .line 312
    .line 313
    if-eqz v4, :cond_9

    .line 314
    .line 315
    new-instance v5, Ljava/lang/StringBuilder;

    .line 316
    .line 317
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v9}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioCount()I

    .line 321
    .line 322
    .line 323
    move-result v6

    .line 324
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    const-string v6, ""

    .line 328
    .line 329
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v5

    .line 336
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 337
    .line 338
    .line 339
    iget-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->tvCount:Landroid/widget/TextView;

    .line 340
    .line 341
    invoke-virtual {v4, p2}, Landroid/view/View;->setVisibility(I)V

    .line 342
    .line 343
    .line 344
    :cond_9
    iget-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

    .line 345
    .line 346
    if-eqz v4, :cond_a

    .line 347
    .line 348
    invoke-static {p2, p2, p2, p2}, Landroid/graphics/Color;->argb(IIII)I

    .line 349
    .line 350
    .line 351
    move-result p2

    .line 352
    invoke-virtual {v4, p2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 353
    .line 354
    .line 355
    :cond_a
    iget-boolean p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mIsScroll:Z

    .line 356
    .line 357
    if-eqz p2, :cond_b

    .line 358
    .line 359
    iget-object p2, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->picImageView:Landroid/widget/ImageView;

    .line 360
    .line 361
    iget-object v4, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

    .line 362
    .line 363
    invoke-direct {p0, p2, v4}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->setDefaultImage(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 364
    .line 365
    .line 366
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 367
    .line 368
    invoke-virtual {v3, v1, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 369
    .line 370
    .line 371
    goto :goto_2

    .line 372
    :cond_b
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 373
    .line 374
    invoke-virtual {v3, v1, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 375
    .line 376
    .line 377
    iget-object v8, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->picImageView:Landroid/widget/ImageView;

    .line 378
    .line 379
    iget-object v10, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

    .line 380
    .line 381
    move-object v5, p0

    .line 382
    move v6, p1

    .line 383
    invoke-direct/range {v5 .. v10}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->loadCover(ILcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/RelativeLayout;)V

    .line 384
    .line 385
    .line 386
    :goto_2
    invoke-virtual {v3, v0, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    .line 390
    .line 391
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    invoke-virtual {p2, v0}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mViList:Ljava/util/LinkedList;

    .line 399
    .line 400
    invoke-virtual {p2, v3}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    goto :goto_3

    .line 404
    :cond_c
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mViList:Ljava/util/LinkedList;

    .line 405
    .line 406
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    .line 407
    .line 408
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 409
    .line 410
    .line 411
    move-result-object v3

    .line 412
    invoke-virtual {v2, v3}, Ljava/util/LinkedList;->indexOf(Ljava/lang/Object;)I

    .line 413
    .line 414
    .line 415
    move-result v2

    .line 416
    invoke-virtual {p2, v2}, Ljava/util/LinkedList;->get(I)Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object p2

    .line 420
    move-object v3, p2

    .line 421
    check-cast v3, Landroid/view/View;

    .line 422
    .line 423
    invoke-virtual {v3, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object p2

    .line 427
    move-object v2, p2

    .line 428
    check-cast v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;

    .line 429
    .line 430
    :goto_3
    invoke-virtual {v3, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object p2

    .line 434
    check-cast p2, Ljava/lang/Boolean;

    .line 435
    .line 436
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 437
    .line 438
    .line 439
    move-result p2

    .line 440
    if-nez p2, :cond_d

    .line 441
    .line 442
    iget-boolean p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mIsScroll:Z

    .line 443
    .line 444
    if-nez p2, :cond_d

    .line 445
    .line 446
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 447
    .line 448
    invoke-virtual {v3, v1, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 449
    .line 450
    .line 451
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 452
    .line 453
    .line 454
    move-result-object v6

    .line 455
    iget-object v7, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->picImageView:Landroid/widget/ImageView;

    .line 456
    .line 457
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 458
    .line 459
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 460
    .line 461
    .line 462
    move-result-object p2

    .line 463
    move-object v8, p2

    .line 464
    check-cast v8, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 465
    .line 466
    iget-object v9, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

    .line 467
    .line 468
    move-object v4, p0

    .line 469
    move v5, p1

    .line 470
    invoke-direct/range {v4 .. v9}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->loadCover(ILcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/RelativeLayout;)V

    .line 471
    .line 472
    .line 473
    :cond_d
    iget p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mLastPosition:I

    .line 474
    .line 475
    if-ne p2, p1, :cond_e

    .line 476
    .line 477
    if-nez p3, :cond_f

    .line 478
    .line 479
    :cond_e
    iput p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mLastPosition:I

    .line 480
    .line 481
    iget-object p2, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->checkbox:Landroid/widget/CheckBox;

    .line 482
    .line 483
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->changeCheckboxStateWhenSelectMode(ILandroid/widget/CheckBox;)V

    .line 484
    .line 485
    .line 486
    iget-object p2, v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter$ViewHolder;->nameTextView:Landroid/widget/TextView;

    .line 487
    .line 488
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 489
    .line 490
    invoke-virtual {p3, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 491
    .line 492
    .line 493
    move-result-object p1

    .line 494
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 495
    .line 496
    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->initCurrentPlayItem(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 497
    .line 498
    .line 499
    :cond_f
    return-object v3
.end method

.method public getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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

    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mContext:Landroid/content/Context;

    const/4 v3, 0x0

    .line 11
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->isDriveMode:Z

    return-void
.end method

.method public notifyDataSetChanged(Z)V
    .locals 2

    if-eqz p1, :cond_0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->clearView()V

    goto :goto_0

    .line 2
    :cond_0
    iget p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mClickPosition:I

    const/4 v0, -0x1

    if-eq p1, v0, :cond_2

    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/util/LinkedList;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    iget v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mClickPosition:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/util/LinkedList;->indexOf(Ljava/lang/Object;)I

    move-result p1

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    invoke-virtual {v1, p1}, Ljava/util/LinkedList;->remove(I)Ljava/lang/Object;

    .line 6
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mViList:Ljava/util/LinkedList;

    invoke-virtual {v1, p1}, Ljava/util/LinkedList;->remove(I)Ljava/lang/Object;

    .line 7
    :cond_1
    iput v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mClickPosition:I

    .line 8
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->notifyDataSetChanged()V

    return-void
.end method

.method public pauseRequests()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mIsLoadImage:Z

    .line 3
    .line 4
    return-void
.end method

.method public resumeRequests()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mIsLoadImage:Z

    .line 3
    .line 4
    return-void
.end method

.method public setData(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->notifyDataSetChanged(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setmIsScroll(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->mIsScroll:Z

    .line 2
    .line 3
    return-void
.end method

.method public updataOncetime()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->notifyDataSetChanged()V

    .line 2
    .line 3
    .line 4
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
    invoke-direct {p0, p1, v0, p2}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->notifyUpdateItemCover(ILandroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
