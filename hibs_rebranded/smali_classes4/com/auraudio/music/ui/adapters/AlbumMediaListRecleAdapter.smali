.class public Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnLongClickListener;
.implements Landroid/widget/SectionIndexer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$OnRecyclerItemClickListener;,
        Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$OnRecyclerViewItemLongClickListener;,
        Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;,
        Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;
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
.field private static final TAG:Ljava/lang/String; = "AlbumMediaListAdapter"


# instance fields
.field private CACHESIZEMAX:I

.field private adapterTaskItemManager:Lcom/auraudio/music/tools/AdapterTaskItemTool;

.field private defBitmap:Landroid/graphics/Bitmap;

.field private indexableRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field private isDriveMode:Z

.field private mClickPosition:I

.field private mContext:Landroid/content/Context;

.field private mInflater:Landroid/view/LayoutInflater;

.field private mIsLoadImage:Z

.field private mIsScroll:Z

.field private mLastPosition:I

.field private mListener:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$OnRecyclerItemClickListener;

.field private mLongClickListener:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$OnRecyclerViewItemLongClickListener;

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

.field private width:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->isDriveMode:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-boolean v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mIsScroll:Z

    .line 9
    .line 10
    new-instance v2, Ljava/util/LinkedList;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/util/LinkedList;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mPoList:Ljava/util/LinkedList;

    .line 16
    .line 17
    new-instance v2, Ljava/util/LinkedList;

    .line 18
    .line 19
    invoke-direct {v2}, Ljava/util/LinkedList;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mViList:Ljava/util/LinkedList;

    .line 23
    .line 24
    iput v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->width:I

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->adapterTaskItemManager:Lcom/auraudio/music/tools/AdapterTaskItemTool;

    .line 28
    .line 29
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mIsLoadImage:Z

    .line 30
    .line 31
    const/4 v2, -0x1

    .line 32
    iput v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mClickPosition:I

    .line 33
    .line 34
    iput v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mLastPosition:I

    .line 35
    .line 36
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->defBitmap:Landroid/graphics/Bitmap;

    .line 37
    .line 38
    new-instance v1, Ljava/util/HashMap;

    .line 39
    .line 40
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 44
    .line 45
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mOpenItemModelCache:Z

    .line 46
    .line 47
    const/16 v0, 0xc8

    .line 48
    .line 49
    iput v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->CACHESIZEMAX:I

    .line 50
    .line 51
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

    .line 52
    .line 53
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 58
    .line 59
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->indexableRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 60
    .line 61
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->initImageloader()V

    .line 62
    .line 63
    .line 64
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->clearView()V

    .line 65
    .line 66
    .line 67
    new-instance p1, Lcom/auraudio/music/tools/AdapterTaskItemTool;

    .line 68
    .line 69
    invoke-direct {p1}, Lcom/auraudio/music/tools/AdapterTaskItemTool;-><init>()V

    .line 70
    .line 71
    .line 72
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->adapterTaskItemManager:Lcom/auraudio/music/tools/AdapterTaskItemTool;

    .line 73
    .line 74
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->loadImagViewResources(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->setDefaultImage(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->width:I

    .line 7
    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

    .line 15
    .line 16
    const/16 v1, 0x14a

    .line 17
    .line 18
    const-string v2, "albumHeight"

    .line 19
    .line 20
    invoke-virtual {p1, v2, v0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iput p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->width:I

    .line 25
    .line 26
    :cond_1
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->width:I

    .line 31
    .line 32
    iput v0, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 33
    .line 34
    invoke-virtual {p2, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    :goto_0
    new-instance p1, Ljava/lang/Exception;

    .line 39
    .line 40
    const-string p2, "containerView==null || coverImageView==null"

    .line 41
    .line 42
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;ZI)Loa/c;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->lambda$onBindViewHolder$3(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;ZI)Loa/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method private checkIsAllMusicIsMmq(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;)V
    .locals 6

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->mGridview_item_mmqshow:Landroid/widget/ImageView;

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
    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->mGridview_item_mmqshow:Landroid/widget/ImageView;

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
    iget-object p1, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->mGridview_item_mmqshow:Landroid/widget/ImageView;

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_3
    new-instance v0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$2;

    .line 47
    .line 48
    invoke-direct {v0, p0, v1, p2, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$2;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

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
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mPoList:Ljava/util/LinkedList;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/LinkedList;->clear()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mViList:Ljava/util/LinkedList;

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

.method public static synthetic d(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;ILja/D;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->lambda$onBindViewHolder$0(ILja/D;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;ZLcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->lambda$onBindViewHolder$2(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;ZLcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;)V

    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->lambda$onBindViewHolder$1(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Z)V

    return-void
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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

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
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMap_ItemModel:Ljava/util/Map;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMap_ItemModel:Ljava/util/Map;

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
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-boolean v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mOpenItemModelCache:Z

    .line 40
    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 44
    .line 45
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    iget v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->CACHESIZEMAX:I

    .line 50
    .line 51
    if-le v1, v2, :cond_1

    .line 52
    .line 53
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 54
    .line 55
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 56
    .line 57
    .line 58
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMap_ItemModel:Ljava/util/Map;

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
    new-instance v2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$4;

    .line 36
    .line 37
    invoke-direct {v2, p0, p2, v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$4;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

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
    new-instance v0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$3;

    .line 53
    .line 54
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$3;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Landroid/widget/TextView;)V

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
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->intGlide()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private intGlide()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getImageWidth(Landroid/content/Context;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->requestBuilder:LI2/f;

    .line 36
    .line 37
    return-void
.end method

.method private synthetic lambda$onBindViewHolder$0(ILja/D;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;-><init>(Lcom/auraudio/music/smartplayer/model/ItemModel;I)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p2, v1}, Lja/k;->onNext(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p2}, Lja/k;->onComplete()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private synthetic lambda$onBindViewHolder$1(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Z)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v3, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;->itemModel:Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 3
    .line 4
    iget p1, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;->realPos:I

    .line 5
    .line 6
    iget-object v1, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->nameTextView:Landroid/widget/TextView;

    .line 7
    .line 8
    iget-object v2, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    iget-object v1, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->countTextView:Landroid/widget/TextView;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

    .line 26
    .line 27
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioCount()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    const/4 v5, 0x1

    .line 40
    new-array v5, v5, [Ljava/lang/Object;

    .line 41
    .line 42
    aput-object v4, v5, v0

    .line 43
    .line 44
    const v4, 0x7f1306e6

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v4, v5}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    iget-object v1, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->countTextView:Landroid/widget/TextView;

    .line 56
    .line 57
    iget-object v2, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 60
    .line 61
    .line 62
    invoke-direct {p0, p3, p2}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->checkIsAllMusicIsMmq(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;)V

    .line 63
    .line 64
    .line 65
    :goto_0
    iget-object v1, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->tvCount:Landroid/widget/TextView;

    .line 66
    .line 67
    new-instance v2, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioCount()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string v4, ""

    .line 80
    .line 81
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 89
    .line 90
    .line 91
    iget-object v1, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->tvCount:Landroid/widget/TextView;

    .line 92
    .line 93
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 94
    .line 95
    .line 96
    iget-object v1, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

    .line 97
    .line 98
    invoke-static {v0, v0, v0, v0}, Landroid/graphics/Color;->argb(IIII)I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    invoke-virtual {v1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p2, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 106
    .line 107
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    iget-object v0, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->l1:Landroid/widget/RelativeLayout;

    .line 115
    .line 116
    iget-object v1, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->picImageView:Landroid/widget/ImageView;

    .line 117
    .line 118
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V

    .line 119
    .line 120
    .line 121
    iget-object v0, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->curplayItem:Landroid/widget/ImageView;

    .line 122
    .line 123
    invoke-static {v0}, Lcom/auraudio/music/tools/AnimationTool;->setViewGone(Landroid/view/View;)V

    .line 124
    .line 125
    .line 126
    iget-object v4, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->picImageView:Landroid/widget/ImageView;

    .line 127
    .line 128
    iget-object v6, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

    .line 129
    .line 130
    move-object v1, p0

    .line 131
    move v2, p1

    .line 132
    move-object v5, p3

    .line 133
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->loadCover(ILcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/RelativeLayout;)V

    .line 134
    .line 135
    .line 136
    iget p3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mLastPosition:I

    .line 137
    .line 138
    if-ne p3, p1, :cond_1

    .line 139
    .line 140
    if-nez p4, :cond_2

    .line 141
    .line 142
    :cond_1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mLastPosition:I

    .line 143
    .line 144
    iget-object p3, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->checkbox:Landroid/widget/CheckBox;

    .line 145
    .line 146
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->changeCheckboxStateWhenSelectMode(ILandroid/widget/CheckBox;)V

    .line 147
    .line 148
    .line 149
    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->nameTextView:Landroid/widget/TextView;

    .line 150
    .line 151
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 152
    .line 153
    invoke-virtual {p3, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 158
    .line 159
    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->initCurrentPlayItem(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 160
    .line 161
    .line 162
    :cond_2
    return-void
.end method

.method private synthetic lambda$onBindViewHolder$2(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;ZLcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    instance-of v1, v0, Landroid/app/Activity;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Landroid/app/Activity;

    .line 8
    .line 9
    new-instance v7, Lcom/auraudio/music/ui/adapters/b;

    .line 10
    .line 11
    move-object v1, v7

    .line 12
    move-object v2, p0

    .line 13
    move-object v3, p4

    .line 14
    move-object v4, p1

    .line 15
    move-object v5, p2

    .line 16
    move v6, p3

    .line 17
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/ui/adapters/b;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v7}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method private synthetic lambda$onBindViewHolder$3(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;ZI)Loa/c;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/adapters/c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p4}, Lcom/auraudio/music/ui/adapters/c;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;I)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object p4

    .line 10
    invoke-static {}, LNa/b;->f()Lja/J;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p4, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 15
    .line 16
    .line 17
    move-result-object p4

    .line 18
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p4, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 23
    .line 24
    .line 25
    move-result-object p4

    .line 26
    new-instance v0, Lcom/auraudio/music/ui/adapters/d;

    .line 27
    .line 28
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters/d;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Z)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p4, v0}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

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
    new-instance v0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$7;

    .line 176
    .line 177
    invoke-direct {v0, p0, p4}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$7;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p2, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 181
    .line 182
    .line 183
    move-result-object p2

    .line 184
    new-instance v0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$6;

    .line 185
    .line 186
    invoke-direct {v0, p0, p4}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$6;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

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
    new-instance p4, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$5;

    .line 202
    .line 203
    invoke-direct {p4, p0, p3, p5, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$5;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;I)V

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
    invoke-direct {p0, p3, p5}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->setDefaultImage(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 211
    .line 212
    .line 213
    :goto_4
    return-void
.end method

.method private loadImagViewResources(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V
    .locals 1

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
    goto :goto_0

    .line 13
    :cond_0
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

    .line 14
    .line 15
    invoke-static {p4}, Lcom/auraudio/music/tools/Util;->getImageWidth(Landroid/content/Context;)I

    .line 16
    .line 17
    .line 18
    :goto_0
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->requestBuilder:LI2/f;

    .line 19
    .line 20
    new-instance v0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$9;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$9;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p4, v0}, LI2/f;->u0(Lh3/f;)LI2/f;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 30
    .line 31
    .line 32
    move-result-object p4

    .line 33
    const v0, 0x7f08048f

    .line 34
    .line 35
    .line 36
    invoke-virtual {p4, v0}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 37
    .line 38
    .line 39
    move-result-object p4

    .line 40
    invoke-virtual {p2, p4}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    sget-object p4, LO2/c;->c:LO2/c;

    .line 45
    .line 46
    invoke-virtual {p2, p4}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    const/16 p4, 0x12c

    .line 51
    .line 52
    invoke-virtual {p2, p4, p4}, LI2/f;->w0(II)LI2/f;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {p2, p3}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    new-instance p3, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$8;

    .line 61
    .line 62
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

    .line 63
    .line 64
    invoke-direct {p3, p0, p4}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$8;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Landroid/content/Context;)V

    .line 65
    .line 66
    .line 67
    const/4 p4, 0x1

    .line 68
    new-array p4, p4, [LX2/e;

    .line 69
    .line 70
    const/4 v0, 0x0

    .line 71
    aput-object p3, p4, v0

    .line 72
    .line 73
    invoke-virtual {p2, p4}, LI2/f;->J0([LX2/e;)LI2/f;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    invoke-virtual {p2, p1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method private notifyUpdateItemCover(ILandroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 6

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->loadCover(ILcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/RelativeLayout;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private setDefaultImage(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->defBitmap:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->defBitmap:Landroid/graphics/Bitmap;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->defBitmap:Landroid/graphics/Bitmap;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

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
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->defBitmap:Landroid/graphics/Bitmap;

    .line 45
    .line 46
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ThemeColorProducteFactory;->setTheThemeColor(Landroid/graphics/Bitmap;Landroid/widget/RelativeLayout;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->defBitmap:Landroid/graphics/Bitmap;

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
    iput p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mClickPosition:I

    .line 2
    .line 3
    return-void
.end method

.method public getAdapterTaskItemManager()Lcom/auraudio/music/tools/AdapterTaskItemTool;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->adapterTaskItemManager:Lcom/auraudio/music/tools/AdapterTaskItemTool;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getPositionForSection(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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

.method public getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object v0
.end method

.method public notifyDataSetChanged(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->clearView()V

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mClickPosition:I

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mPoList:Ljava/util/LinkedList;

    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {v1, p1}, Ljava/util/LinkedList;->contains(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mPoList:Ljava/util/LinkedList;

    .line 25
    .line 26
    iget v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mClickPosition:I

    .line 27
    .line 28
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p1, v1}, Ljava/util/LinkedList;->indexOf(Ljava/lang/Object;)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mPoList:Ljava/util/LinkedList;

    .line 37
    .line 38
    invoke-virtual {v1, p1}, Ljava/util/LinkedList;->remove(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mViList:Ljava/util/LinkedList;

    .line 42
    .line 43
    invoke-virtual {v1, p1}, Ljava/util/LinkedList;->remove(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    :cond_1
    iput v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mClickPosition:I

    .line 47
    .line 48
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->waitNotify()V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public notifyDataSetChanged2()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->notifyDataSetChanged2()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mClickPosition:I

    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mPoList:Ljava/util/LinkedList;

    .line 10
    .line 11
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v2, v0}, Ljava/util/LinkedList;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mPoList:Ljava/util/LinkedList;

    .line 22
    .line 23
    iget v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mClickPosition:I

    .line 24
    .line 25
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v0, v2}, Ljava/util/LinkedList;->indexOf(Ljava/lang/Object;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mPoList:Ljava/util/LinkedList;

    .line 34
    .line 35
    invoke-virtual {v2, v0}, Ljava/util/LinkedList;->remove(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mViList:Ljava/util/LinkedList;

    .line 39
    .line 40
    invoke-virtual {v2, v0}, Ljava/util/LinkedList;->remove(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    :cond_0
    iput v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mClickPosition:I

    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;ILjava/util/List;)V
    .locals 8
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$E;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$E;",
            "I",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/recyclerview/widget/RecyclerView$g;->onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;ILjava/util/List;)V

    .line 2
    .line 3
    .line 4
    check-cast p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;

    .line 5
    .line 6
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mPoList:Ljava/util/LinkedList;

    .line 7
    .line 8
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p3, v0}, Ljava/util/LinkedList;->contains(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    const/4 v0, 0x0

    .line 17
    if-nez p3, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mPoList:Ljava/util/LinkedList;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/16 v2, 0x50

    .line 26
    .line 27
    if-lt v1, v2, :cond_0

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mPoList:Ljava/util/LinkedList;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljava/util/LinkedList;->remove(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mViList:Ljava/util/LinkedList;

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Ljava/util/LinkedList;->remove(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    :cond_0
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->curplayItem:Landroid/widget/ImageView;

    .line 40
    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    invoke-static {v1}, Lcom/auraudio/music/tools/AnimationTool;->setViewGone(Landroid/view/View;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 47
    .line 48
    invoke-virtual {v1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    move-object v6, v1

    .line 53
    check-cast v6, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 54
    .line 55
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->adapterTaskItemManager:Lcom/auraudio/music/tools/AdapterTaskItemTool;

    .line 56
    .line 57
    if-eqz v1, :cond_4

    .line 58
    .line 59
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 60
    .line 61
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    invoke-virtual {v1, v2}, Lcom/auraudio/music/tools/AdapterTaskItemTool;->isNeedOpen(I)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-nez v1, :cond_4

    .line 70
    .line 71
    invoke-direct {p0, p2}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->nameTextView:Landroid/widget/TextView;

    .line 76
    .line 77
    iget-object v2, v4, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_2

    .line 91
    .line 92
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->countTextView:Landroid/widget/TextView;

    .line 93
    .line 94
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

    .line 95
    .line 96
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioCount()I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    const/4 v5, 0x1

    .line 109
    new-array v5, v5, [Ljava/lang/Object;

    .line 110
    .line 111
    aput-object v3, v5, v0

    .line 112
    .line 113
    const v3, 0x7f1306e6

    .line 114
    .line 115
    .line 116
    invoke-virtual {v2, v3, v5}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_2
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->countTextView:Landroid/widget/TextView;

    .line 125
    .line 126
    iget-object v2, v4, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 129
    .line 130
    .line 131
    invoke-direct {p0, v6, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->checkIsAllMusicIsMmq(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;)V

    .line 132
    .line 133
    .line 134
    :goto_0
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->tvCount:Landroid/widget/TextView;

    .line 135
    .line 136
    new-instance v2, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioCount()I

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    const-string v3, ""

    .line 149
    .line 150
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 158
    .line 159
    .line 160
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->tvCount:Landroid/widget/TextView;

    .line 161
    .line 162
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 163
    .line 164
    .line 165
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

    .line 166
    .line 167
    invoke-static {v0, v0, v0, v0}, Landroid/graphics/Color;->argb(IIII)I

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    invoke-virtual {v1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 172
    .line 173
    .line 174
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->l1:Landroid/widget/RelativeLayout;

    .line 175
    .line 176
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->picImageView:Landroid/widget/ImageView;

    .line 177
    .line 178
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V

    .line 179
    .line 180
    .line 181
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->curplayItem:Landroid/widget/ImageView;

    .line 182
    .line 183
    invoke-static {v0}, Lcom/auraudio/music/tools/AnimationTool;->setViewGone(Landroid/view/View;)V

    .line 184
    .line 185
    .line 186
    iget-object v5, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->picImageView:Landroid/widget/ImageView;

    .line 187
    .line 188
    iget-object v7, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

    .line 189
    .line 190
    move-object v2, p0

    .line 191
    move v3, p2

    .line 192
    invoke-direct/range {v2 .. v7}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->loadCover(ILcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/RelativeLayout;)V

    .line 193
    .line 194
    .line 195
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 196
    .line 197
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    iget v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mLastPosition:I

    .line 205
    .line 206
    if-ne v0, p2, :cond_3

    .line 207
    .line 208
    if-nez p3, :cond_5

    .line 209
    .line 210
    :cond_3
    iput p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mLastPosition:I

    .line 211
    .line 212
    iget-object p3, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->checkbox:Landroid/widget/CheckBox;

    .line 213
    .line 214
    invoke-direct {p0, p2, p3}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->changeCheckboxStateWhenSelectMode(ILandroid/widget/CheckBox;)V

    .line 215
    .line 216
    .line 217
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->nameTextView:Landroid/widget/TextView;

    .line 218
    .line 219
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 220
    .line 221
    invoke-virtual {p3, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 226
    .line 227
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->initCurrentPlayItem(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 228
    .line 229
    .line 230
    goto :goto_1

    .line 231
    :cond_4
    new-instance v0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;

    .line 232
    .line 233
    new-instance v1, Lcom/auraudio/music/ui/adapters/a;

    .line 234
    .line 235
    invoke-direct {v1, p0, p1, v6, p3}, Lcom/auraudio/music/ui/adapters/a;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Z)V

    .line 236
    .line 237
    .line 238
    invoke-direct {v0, v1, p2}, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;-><init>(Lcom/auraudio/music/tools/AdapterTaskItemTool$TargetObj;I)V

    .line 239
    .line 240
    .line 241
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->adapterTaskItemManager:Lcom/auraudio/music/tools/AdapterTaskItemTool;

    .line 242
    .line 243
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->indexableRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 244
    .line 245
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getScrollState()I

    .line 246
    .line 247
    .line 248
    move-result v1

    .line 249
    invoke-virtual {p3, p2, v0, v1}, Lcom/auraudio/music/tools/AdapterTaskItemTool;->addTask(ILcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;I)V

    .line 250
    .line 251
    .line 252
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 253
    .line 254
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 255
    .line 256
    .line 257
    move-result-object p2

    .line 258
    const p3, 0x7f0a06ed

    .line 259
    .line 260
    .line 261
    invoke-virtual {p1, p3, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    :cond_5
    :goto_1
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mListener:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$OnRecyclerItemClickListener;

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
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$OnRecyclerItemClickListener;->onItemClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 p2, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 11
    .line 12
    const v0, 0x7f0d019e

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0, p2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 21
    .line 22
    const v0, 0x7f0d0199

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0, p2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    :goto_0
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 33
    .line 34
    .line 35
    new-instance p2, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;

    .line 36
    .line 37
    invoke-direct {p2, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;-><init>(Landroid/view/View;)V

    .line 38
    .line 39
    .line 40
    return-object p2
.end method

.method public onLongClick(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mLongClickListener:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$OnRecyclerViewItemLongClickListener;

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
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$OnRecyclerViewItemLongClickListener;->onItemLongClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 p1, 0x1

    .line 19
    return p1
.end method

.method public onViewRecycled(Landroidx/recyclerview/widget/RecyclerView$E;)V
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$E;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->picImageView:Landroid/widget/ImageView;

    .line 9
    .line 10
    invoke-static {v0}, LI2/l;->j(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->adapterTaskItemManager:Lcom/auraudio/music/tools/AdapterTaskItemTool;

    .line 14
    .line 15
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 16
    .line 17
    const v1, 0x7f0a06ed

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/AdapterTaskItemTool;->removeTask(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public setData(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->notifyDataSetChanged(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setOnItemClickListener(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$OnRecyclerItemClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mListener:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$OnRecyclerItemClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$OnRecyclerViewItemLongClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mLongClickListener:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$OnRecyclerViewItemLongClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setmIsScroll(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mIsScroll:Z

    .line 2
    .line 3
    return-void
.end method

.method public udpateAlbumHeight()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const-string v3, "albumHeight"

    .line 9
    .line 10
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->width:I

    .line 17
    .line 18
    if-eq v1, v0, :cond_0

    .line 19
    .line 20
    iput v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->width:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public waitNotify()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->indexableRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->isComputingLayout()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->indexableRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$1;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$1;-><init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;)V

    .line 14
    .line 15
    .line 16
    const-wide/16 v2, 0x64

    .line 17
    .line 18
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->adapterTaskItemManager:Lcom/auraudio/music/tools/AdapterTaskItemTool;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/tools/AdapterTaskItemTool;->startAllTasks()V

    .line 30
    .line 31
    .line 32
    :cond_1
    :goto_0
    return-void
.end method
