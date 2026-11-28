.class public Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;
.super Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/widget/SectionIndexer;
.implements Lcom/auraudio/music/tools/LimitListViewLoadImageTool$AbsListViewLimitLoaderImageListener;


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private final INSETION:I

.field private final REMOVE:I

.field private cuttry:I

.field private isCurrentStatistics:Z

.field private mContext:Landroid/content/Context;

.field private mIFragmentView:Lt5/o;

.field private mIsLoadImage:Z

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

.field private mOptionClickListener:Landroid/view/View$OnClickListener;

.field private mPoList:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field mUseSpecialSections:Z

.field private mViList:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field private positionForSection:I

.field private final requestBuilder:LI2/f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lt5/o;)V
    .locals 2

    .line 3
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mIsLoadImage:Z

    .line 5
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mMap_ItemModel:Ljava/util/Map;

    const/4 v1, 0x0

    .line 6
    iput-boolean v1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mOpenItemModelCache:Z

    .line 7
    iput v1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->REMOVE:I

    .line 8
    iput v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->INSETION:I

    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->cuttry:I

    .line 10
    iput-boolean v1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mUseSpecialSections:Z

    .line 11
    new-instance v0, Ljava/util/LinkedList;

    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    .line 12
    new-instance v0, Ljava/util/LinkedList;

    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mViList:Ljava/util/LinkedList;

    .line 13
    iput-boolean v1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->isCurrentStatistics:Z

    .line 14
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mContext:Landroid/content/Context;

    .line 15
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 16
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mIFragmentView:Lt5/o;

    .line 17
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mPoList:Ljava/util/LinkedList;

    invoke-virtual {p2}, Ljava/util/LinkedList;->clear()V

    .line 18
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mViList:Ljava/util/LinkedList;

    invoke-virtual {p2}, Ljava/util/LinkedList;->clear()V

    .line 19
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->getImageWidth(Landroid/content/Context;)I

    move-result p2

    .line 20
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    move-result-object p1

    const-class p3, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    invoke-virtual {p1, p3}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    move-result-object p1

    div-int/lit8 p2, p2, 0x4

    .line 21
    invoke-virtual {p1, p2, p2}, LI2/f;->w0(II)LI2/f;

    move-result-object p1

    sget-object p2, LO2/c;->c:LO2/c;

    .line 22
    invoke-virtual {p1, p2}, LI2/f;->l0(LO2/c;)LI2/f;

    move-result-object p1

    new-instance p2, LI5/a;

    invoke-direct {p2}, LI5/a;-><init>()V

    .line 23
    invoke-virtual {p1, p2}, LI2/f;->u0(Lh3/f;)LI2/f;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->requestBuilder:LI2/f;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lt5/o;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lt5/o;)V

    .line 2
    iput-boolean p4, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mUseSpecialSections:Z

    return-void
.end method

.method private getImageWidth()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mContext:Landroid/content/Context;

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
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mContext:Landroid/content/Context;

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

.method private isOnlineMmq(Lcom/auraudio/music/smartplayer/model/ItemModel;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const-string v2, "[tidal]"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget p1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 17
    .line 18
    const/4 v1, 0x3

    .line 19
    if-ne p1, v1, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    :cond_0
    return v0
.end method

.method private loadCover(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Landroid/widget/ImageView;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->requestBuilder:LI2/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->getDefaultCover()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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

.method public getDefaultCover()Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f080492

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public getIsLoadImage()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mIsLoadImage:Z

    .line 2
    .line 3
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->getAudioInfoInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    invoke-static {v1, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->getAudioInfoInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public getPositionForSection(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iput p1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->positionForSection:I

    .line 10
    .line 11
    :cond_0
    iget p1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->positionForSection:I

    .line 12
    .line 13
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
    iget-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mUseSpecialSections:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getInstance()Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSectionsInSpecialSort()[Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getInstance()Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSections()[Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_1

    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {p2}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const v1, 0x7f0d01a5

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, v1, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mContext:Landroid/content/Context;

    .line 27
    .line 28
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    const v1, 0x7f0d01a2

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, v1, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    :goto_0
    new-instance p3, Lcom/auraudio/music/tools/ViewHolderList;

    .line 40
    .line 41
    invoke-direct {p3, p2}, Lcom/auraudio/music/tools/ViewHolderList;-><init>(Landroid/view/View;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p3

    .line 52
    check-cast p3, Lcom/auraudio/music/tools/ViewHolderList;

    .line 53
    .line 54
    :goto_1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iget-object v2, p3, Lcom/auraudio/music/tools/ViewHolderList;->mQuality:Landroid/widget/ImageView;

    .line 59
    .line 60
    iget-object v3, p3, Lcom/auraudio/music/tools/ViewHolderList;->moption:Landroid/widget/ImageView;

    .line 61
    .line 62
    iget-boolean v4, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->isCurrentStatistics:Z

    .line 63
    .line 64
    if-eqz v4, :cond_2

    .line 65
    .line 66
    iget-object v4, p3, Lcom/auraudio/music/tools/ViewHolderList;->mPlayCountContainer:Landroid/widget/LinearLayout;

    .line 67
    .line 68
    invoke-virtual {v4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 69
    .line 70
    .line 71
    iget-object v4, p3, Lcom/auraudio/music/tools/ViewHolderList;->mTvPlayCount:Landroid/widget/TextView;

    .line 72
    .line 73
    iget v5, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPlayCount:I

    .line 74
    .line 75
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_2
    iget-object v4, p3, Lcom/auraudio/music/tools/ViewHolderList;->mPlayCountContainer:Landroid/widget/LinearLayout;

    .line 84
    .line 85
    const/16 v5, 0x8

    .line 86
    .line 87
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 88
    .line 89
    .line 90
    :goto_2
    iget-object v4, p3, Lcom/auraudio/music/tools/ViewHolderList;->mCheckBox:Landroid/widget/CheckBox;

    .line 91
    .line 92
    iget-object v5, p3, Lcom/auraudio/music/tools/ViewHolderList;->songName:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 93
    .line 94
    iget-object v6, p3, Lcom/auraudio/music/tools/ViewHolderList;->artrsitView:Landroid/widget/TextView;

    .line 95
    .line 96
    iget-object v7, p3, Lcom/auraudio/music/tools/ViewHolderList;->progressBar:Landroid/widget/ProgressBar;

    .line 97
    .line 98
    iget-boolean v8, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mIsMmq:Z

    .line 99
    .line 100
    if-nez v8, :cond_3

    .line 101
    .line 102
    invoke-direct {p0, v1}, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->isOnlineMmq(Lcom/auraudio/music/smartplayer/model/ItemModel;)Z

    .line 103
    .line 104
    .line 105
    move-result v8

    .line 106
    if-eqz v8, :cond_4

    .line 107
    .line 108
    :cond_3
    const/4 v0, 0x1

    .line 109
    :cond_4
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v8

    .line 113
    invoke-virtual {v3, v8}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    iget-object v8, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mOptionClickListener:Landroid/view/View$OnClickListener;

    .line 117
    .line 118
    if-eqz v8, :cond_5

    .line 119
    .line 120
    invoke-virtual {v3, v8}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 121
    .line 122
    .line 123
    :cond_5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 124
    .line 125
    .line 126
    move-result-object v8

    .line 127
    invoke-virtual {v4, v8}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    iget-object v8, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mOptionClickListener:Landroid/view/View$OnClickListener;

    .line 131
    .line 132
    invoke-static {p1, v4, v3, v8}, LH4/u;->b(ILandroid/widget/CheckBox;Landroid/widget/ImageView;Landroid/view/View$OnClickListener;)V

    .line 133
    .line 134
    .line 135
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mContext:Landroid/content/Context;

    .line 136
    .line 137
    iget-object v4, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 138
    .line 139
    invoke-static {v3, v5, v4}, LH4/u;->j(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mContext:Landroid/content/Context;

    .line 143
    .line 144
    iget-object v4, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 145
    .line 146
    invoke-static {v3, v6, v4}, LH4/u;->c(Landroid/content/Context;Landroid/widget/TextView;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    .line 150
    .line 151
    iget-object v4, p3, Lcom/auraudio/music/tools/ViewHolderList;->mSongSource:Landroid/widget/ImageView;

    .line 152
    .line 153
    invoke-static {v3, v4}, LH4/u;->l(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 154
    .line 155
    .line 156
    iget v3, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 157
    .line 158
    iget v4, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    .line 159
    .line 160
    iget-wide v8, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    .line 161
    .line 162
    long-to-int v6, v8

    .line 163
    invoke-static {v2, v3, v4, v6, v0}, LH4/u;->k(Landroid/widget/ImageView;IIIZ)V

    .line 164
    .line 165
    .line 166
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mContext:Landroid/content/Context;

    .line 167
    .line 168
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 169
    .line 170
    invoke-static {v3, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->getAudioInfoInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-static {v2, v5, p1}, LH4/u;->g(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    .line 179
    .line 180
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->mLoadingUuid:Ljava/lang/String;

    .line 181
    .line 182
    invoke-static {p1, v7, v2, v3}, LH4/u;->i(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    iget-object p1, p3, Lcom/auraudio/music/tools/ViewHolderList;->mMmqShow:Landroid/widget/ImageView;

    .line 186
    .line 187
    invoke-static {v0, p1}, LH4/u;->initMmqShow(ZLandroid/widget/ImageView;)V

    .line 188
    .line 189
    .line 190
    iget-object p1, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 191
    .line 192
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 193
    .line 194
    .line 195
    move-result p1

    .line 196
    if-nez p1, :cond_6

    .line 197
    .line 198
    iget-object p1, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 199
    .line 200
    const-string v0, "http"

    .line 201
    .line 202
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 203
    .line 204
    .line 205
    move-result p1

    .line 206
    if-nez p1, :cond_7

    .line 207
    .line 208
    :cond_6
    iget-object p1, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 209
    .line 210
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    if-nez p1, :cond_a

    .line 215
    .line 216
    iget-object p1, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 217
    .line 218
    const-string v0, "[common]"

    .line 219
    .line 220
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 221
    .line 222
    .line 223
    move-result p1

    .line 224
    if-nez p1, :cond_a

    .line 225
    .line 226
    iget-object p1, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 227
    .line 228
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mContext:Landroid/content/Context;

    .line 229
    .line 230
    const v2, 0x7f130737

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result p1

    .line 241
    if-eqz p1, :cond_7

    .line 242
    .line 243
    goto :goto_3

    .line 244
    :cond_7
    iget-boolean p1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mIsLoadImage:Z

    .line 245
    .line 246
    if-eqz p1, :cond_9

    .line 247
    .line 248
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->isLoadOnlineImage(Lcom/auraudio/music/smartplayer/model/ItemModel;)Z

    .line 249
    .line 250
    .line 251
    move-result p1

    .line 252
    if-eqz p1, :cond_8

    .line 253
    .line 254
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mContext:Landroid/content/Context;

    .line 259
    .line 260
    iget-object p3, p3, Lcom/auraudio/music/tools/ViewHolderList;->mViewHolderImage:Landroid/widget/ImageView;

    .line 261
    .line 262
    invoke-virtual {p1, v0, v1, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->loadOnlineImageCover(Landroid/content/Context;Lcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;)V

    .line 263
    .line 264
    .line 265
    goto :goto_4

    .line 266
    :cond_8
    invoke-static {v1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    iget-object p3, p3, Lcom/auraudio/music/tools/ViewHolderList;->mViewHolderImage:Landroid/widget/ImageView;

    .line 271
    .line 272
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->loadCover(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Landroid/widget/ImageView;)V

    .line 273
    .line 274
    .line 275
    goto :goto_4

    .line 276
    :cond_9
    iget-object p1, p3, Lcom/auraudio/music/tools/ViewHolderList;->mViewHolderImage:Landroid/widget/ImageView;

    .line 277
    .line 278
    const p3, 0x7f080492

    .line 279
    .line 280
    .line 281
    invoke-virtual {p1, p3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 282
    .line 283
    .line 284
    goto :goto_4

    .line 285
    :cond_a
    :goto_3
    iget-object p1, p3, Lcom/auraudio/music/tools/ViewHolderList;->mViewHolderImage:Landroid/widget/ImageView;

    .line 286
    .line 287
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->getDefaultCover()Landroid/graphics/drawable/Drawable;

    .line 288
    .line 289
    .line 290
    move-result-object p3

    .line 291
    invoke-virtual {p1, p3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 292
    .line 293
    .line 294
    :goto_4
    return-object p2
.end method

.method public getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object v0
.end method

.method public notifyDataSetChanged()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->setIsLoadImage(Z)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public pauseRequests()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mIsLoadImage:Z

    .line 3
    .line 4
    return-void
.end method

.method public pictureCalculating(Landroid/view/View;)I
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const v0, 0x7f080425

    .line 8
    .line 9
    .line 10
    invoke-static {p1, v0}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mContext:Landroid/content/Context;

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget v1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 32
    .line 33
    iget p1, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 34
    .line 35
    rem-int v1, p1, v0

    .line 36
    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    div-int/2addr p1, v0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    div-int/2addr p1, v0

    .line 42
    add-int/lit8 p1, p1, 0x1

    .line 43
    .line 44
    :goto_0
    return p1
.end method

.method public resumeRequests()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mIsLoadImage:Z

    .line 3
    .line 4
    return-void
.end method

.method public setExist(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->cuttry:I

    .line 2
    .line 3
    return-void
.end method

.method public setIsCurrentStatisticsFragment(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->isCurrentStatistics:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setIsLoadImage(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mIsLoadImage:Z

    .line 2
    .line 3
    return-void
.end method

.method public setMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mMap_ItemModel:Ljava/util/Map;

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->notifyDataSetChanged()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setOnOptionClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mOptionClickListener:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setUseSpecialSection(Z)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mUseSpecialSections:Z

    .line 3
    .line 4
    return-void
.end method

.method public setmMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-void
.end method

.method public updateItemCover(ILandroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->getItemModel(I)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const v0, 0x7f0a04b4

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 17
    .line 18
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/AudioListMediaListAdapter;->loadCover(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Landroid/widget/ImageView;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
