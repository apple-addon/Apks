.class public Lcom/auraudio/music/dingfang/DingFanHomePageFragment;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/DingFanHomePageFragment$VipChangeListener;,
        Lcom/auraudio/music/dingfang/DingFanHomePageFragment$BeautyPagerAdapter;,
        Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MenuComparator;,
        Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;,
        Lcom/auraudio/music/dingfang/DingFanHomePageFragment$sliderComparator;,
        Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;
    }
.end annotation


# static fields
.field private static final backgroundPageScale:F = 0.8f

.field private static isActivated:Z

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private albumInfo:Lcom/auraudio/music/online/df/AlbumInfo;

.field private collection_btn:Landroid/widget/RelativeLayout;

.field private dimEnabled:Z

.field private dimRatio:F

.field private frontBackScaleDelta:F

.field private frontPageLeftOffset:F

.field private headerView:Landroid/view/View;

.field private indexInfo:Lcom/auraudio/music/online/df/IndexInfo;

.field private isNetIsActive:Z

.field private mBeautyPagerAdapter:Lcom/auraudio/music/dingfang/DingFanHomePageFragment$BeautyPagerAdapter;

.field private mView:Landroid/view/View;

.field private menuAlbumInfo:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/auraudio/music/online/df/AlbumInfo;",
            ">;"
        }
    .end annotation
.end field

.field private menuList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/IndexInfo$Menu;",
            ">;"
        }
    .end annotation
.end field

.field private menuSet:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/auraudio/music/online/df/IndexInfo$Menu;",
            ">;"
        }
    .end annotation
.end field

.field private myListViewAdapter:Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;

.field private onine_homepage_mBar:Landroid/widget/ProgressBar;

.field private online_homepage_details_tv:Landroid/widget/TextView;

.field private online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

.field private online_homepage_lv:Landroid/widget/ListView;

.field private online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

.field private online_homepage_netfail_tv:Landroid/widget/TextView;

.field private online_homepage_netrefresh_tv:Landroid/widget/TextView;

.field private online_homepage_refresh_tv:Landroid/widget/TextView;

.field private online_homepage_rl:Landroid/widget/RelativeLayout;

.field private online_homepager_viewpager_dot_ll:Landroid/widget/LinearLayout;

.field private online_homepager_viewpager_rl:Landroid/widget/RelativeLayout;

.field private online_search:Landroid/widget/RelativeLayout;

.field private pageGoToBackgroundOffsetThreshold:F

.field private pageWidthFactor:F

.field private playlistInfo:Lcom/auraudio/music/online/df/PlaylistInfo;

.field private playlist_btn:Landroid/widget/RelativeLayout;

.field private sliderContentLists:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/IndexInfo$SliderContent;",
            ">;>;"
        }
    .end annotation
.end field

.field private user_icon:Landroid/widget/ImageView;

.field private user_login_btn:Landroid/widget/TextView;

.field private user_name:Landroid/widget/TextView;

.field private user_vip_info:Landroid/widget/TextView;

.field private viewPager:Lcom/auraudio/music/dingfang/MultiCardViewPager;

.field private vipChangeListener:Lcom/auraudio/music/dingfang/DingFanHomePageFragment$VipChangeListener;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    sput-boolean v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->isActivated:Z

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->dimEnabled:Z

    .line 6
    .line 7
    const/high16 v0, 0x40800000    # 4.0f

    .line 8
    .line 9
    iput v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->dimRatio:F

    .line 10
    .line 11
    const v0, 0x3f266666    # 0.65f

    .line 12
    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->pageWidthFactor:F

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->menuList:Ljava/util/List;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->sliderContentLists:Ljava/util/List;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->isNetIsActive:Z

    .line 23
    .line 24
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->user_icon:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->onine_homepage_mBar:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/widget/ListView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_lv:Landroid/widget/ListView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Lcom/auraudio/music/online/df/IndexInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->indexInfo:Lcom/auraudio/music/online/df/IndexInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1102(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;Lcom/auraudio/music/online/df/IndexInfo;)Lcom/auraudio/music/online/df/IndexInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->indexInfo:Lcom/auraudio/music/online/df/IndexInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->pasreIndexNetData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->menuList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Lcom/auraudio/music/dingfang/DingFanHomePageFragment$BeautyPagerAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->mBeautyPagerAdapter:Lcom/auraudio/music/dingfang/DingFanHomePageFragment$BeautyPagerAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/widget/RelativeLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepager_viewpager_rl:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1600(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->updateVipInfo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1700(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Lcom/auraudio/music/dingfang/MultiCardViewPager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->viewPager:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1800(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->pageGoToBackgroundOffsetThreshold:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1900(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->frontPageLeftOffset:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/widget/RelativeLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2000(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->frontBackScaleDelta:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$2100(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;Landroid/view/View;F)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->setScale(Landroid/view/View;F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2200(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;Landroid/view/View;F)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->setDim(Landroid/view/View;F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2300(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2400(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->openOnlineAlbumInfoActivity(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2500(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Lcom/auraudio/music/dingfang/DingFanHomePageFragment$VipChangeListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->vipChangeListener:Lcom/auraudio/music/dingfang/DingFanHomePageFragment$VipChangeListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2600(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->pageWidthFactor:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$2700(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->updateIntroAndDot()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2800(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2900(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;Ljava/lang/String;Ljava/lang/String;Landroid/widget/TextView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->getNetData(Ljava/lang/String;Ljava/lang/String;Landroid/widget/TextView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$3000(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->openOnlinePlaylistInfoActivity(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$3100(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$3200(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/widget/RelativeLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->monitorNets()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Lcom/auraudio/music/online/df/AlbumInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->albumInfo:Lcom/auraudio/music/online/df/AlbumInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$602(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;Lcom/auraudio/music/online/df/AlbumInfo;)Lcom/auraudio/music/online/df/AlbumInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->albumInfo:Lcom/auraudio/music/online/df/AlbumInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$700(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Lcom/auraudio/music/online/df/PlaylistInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->playlistInfo:Lcom/auraudio/music/online/df/PlaylistInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$702(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;Lcom/auraudio/music/online/df/PlaylistInfo;)Lcom/auraudio/music/online/df/PlaylistInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->playlistInfo:Lcom/auraudio/music/online/df/PlaylistInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$800()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->isNetIsActive:Z

    .line 2
    .line 3
    return p0
.end method

.method private checkActivityView()V
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->isActivated:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->indexInfo:Lcom/auraudio/music/online/df/IndexInfo;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, v0, v0, v0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->getNetData(Ljava/lang/String;Ljava/lang/String;Landroid/widget/TextView;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_lv:Landroid/widget/ListView;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepager_viewpager_rl:Landroid/widget/RelativeLayout;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 25
    .line 26
    const/16 v1, 0x8

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->isHasActivity()V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void
.end method

.method private static downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object v0, LO2/c;->c:LO2/c;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const v0, 0x7f08048f

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0}, LI2/f;->x0(I)LI2/f;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0, v0}, LI2/f;->p0(I)LI2/f;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p0, p1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public static getHiByLinkButtonState(Landroid/content/Context;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "HIBYLINK_OPEN_STATE"

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {v1, v2, p0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const-string v4, "HL_SERVER_START"

    .line 21
    .line 22
    invoke-virtual {v2, v4, p0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-nez v1, :cond_2

    .line 27
    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    :cond_2
    :goto_0
    return v0
.end method

.method private getHibyUser()Lcom/auraudio/music/smartplayer/user/HibyUser;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method private getIndexNetData()V
    .locals 4

    .line 1
    const-string v0, "hiby://hibymusic/content"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "www.dfim.com"

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    new-instance v2, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;

    .line 20
    .line 21
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V

    .line 22
    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-interface {v1, v0, v3, v3, v2}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method private getNetData(Ljava/lang/String;Ljava/lang/String;Landroid/widget/TextView;)V
    .locals 1

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->getIndexNetData()V

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const-string v0, "album"

    .line 8
    .line 9
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->getaAlbumNetData(Ljava/lang/String;Landroid/widget/TextView;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const-string p1, "musiclist"

    .line 20
    .line 21
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    const-string p1, "track"

    .line 29
    .line 30
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_3

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_3
    const-string p1, "goods"

    .line 38
    .line 39
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_4

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_4
    const-string p1, "url"

    .line 47
    .line 48
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_5

    .line 53
    .line 54
    const-string p1, "video"

    .line 55
    .line 56
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_5

    .line 61
    .line 62
    const-string p1, "activity"

    .line 63
    .line 64
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    :cond_5
    :goto_0
    return-void
.end method

.method private getaAlbumNetData(Ljava/lang/String;Landroid/widget/TextView;)V
    .locals 4

    .line 1
    const-string v0, "hiby://hibymusic/content/album"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "www.dfim.com"

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    invoke-static {v0, v2, v3}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$5;

    .line 28
    .line 29
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$5;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;Landroid/widget/TextView;)V

    .line 30
    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    invoke-interface {v1, p1, p2, p2, v0}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method private getaMusicListNetData(Ljava/lang/String;Landroid/widget/TextView;)V
    .locals 4

    .line 1
    const-string v0, "hiby://hibymusic/content/playlist"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "www.dfim.com"

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    invoke-static {v0, v2, v3}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$6;

    .line 28
    .line 29
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$6;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;Landroid/widget/TextView;)V

    .line 30
    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    invoke-interface {v1, p1, p2, p2, v0}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method private initAdapter()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->menuList:Ljava/util/List;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->sliderContentLists:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {v0, p0, v1, v2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;Ljava/util/List;Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_lv:Landroid/widget/ListView;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private initListeren()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_refresh_tv:Landroid/widget/TextView;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$3;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$3;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_netrefresh_tv:Landroid/widget/TextView;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$4;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$4;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private initView(Landroid/view/View;)V
    .locals 3

    .line 1
    const v0, 0x7f0a0606

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ListView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_lv:Landroid/widget/ListView;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 13
    .line 14
    const v1, 0x7f0d011a

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->headerView:Landroid/view/View;

    .line 23
    .line 24
    const v1, 0x7f13010a

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->headerView:Landroid/view/View;

    .line 35
    .line 36
    const v1, 0x7f0a062b

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Landroid/widget/LinearLayout;

    .line 44
    .line 45
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepager_viewpager_dot_ll:Landroid/widget/LinearLayout;

    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->headerView:Landroid/view/View;

    .line 48
    .line 49
    const v1, 0x7f0a062c

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 57
    .line 58
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepager_viewpager_rl:Landroid/widget/RelativeLayout;

    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->headerView:Landroid/view/View;

    .line 61
    .line 62
    const v1, 0x7f0a077e

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 70
    .line 71
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_search:Landroid/widget/RelativeLayout;

    .line 72
    .line 73
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->headerView:Landroid/view/View;

    .line 74
    .line 75
    const v1, 0x7f0a05bb

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 83
    .line 84
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->collection_btn:Landroid/widget/RelativeLayout;

    .line 85
    .line 86
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->headerView:Landroid/view/View;

    .line 87
    .line 88
    const v1, 0x7f0a05bc

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 96
    .line 97
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->playlist_btn:Landroid/widget/RelativeLayout;

    .line 98
    .line 99
    const v0, 0x7f0a0604

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 107
    .line 108
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

    .line 109
    .line 110
    const v0, 0x7f0a0624

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 118
    .line 119
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 120
    .line 121
    const v0, 0x7f0a0627

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Landroid/widget/TextView;

    .line 129
    .line 130
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_refresh_tv:Landroid/widget/TextView;

    .line 131
    .line 132
    const v0, 0x7f0a05ed

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    check-cast v0, Landroid/widget/ProgressBar;

    .line 140
    .line 141
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->onine_homepage_mBar:Landroid/widget/ProgressBar;

    .line 142
    .line 143
    const v0, 0x7f0a0625

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    check-cast v0, Landroid/widget/TextView;

    .line 151
    .line 152
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_netfail_tv:Landroid/widget/TextView;

    .line 153
    .line 154
    const v0, 0x7f0a0601

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    check-cast v0, Landroid/widget/TextView;

    .line 162
    .line 163
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_details_tv:Landroid/widget/TextView;

    .line 164
    .line 165
    const v0, 0x7f0a0626

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    check-cast v0, Landroid/widget/TextView;

    .line 173
    .line 174
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_netrefresh_tv:Landroid/widget/TextView;

    .line 175
    .line 176
    const v0, 0x7f0a0628

    .line 177
    .line 178
    .line 179
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 184
    .line 185
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_rl:Landroid/widget/RelativeLayout;

    .line 186
    .line 187
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->onine_homepage_mBar:Landroid/widget/ProgressBar;

    .line 192
    .line 193
    invoke-virtual {p1, v0}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 194
    .line 195
    .line 196
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_netrefresh_tv:Landroid/widget/TextView;

    .line 201
    .line 202
    const/4 v1, 0x1

    .line 203
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 204
    .line 205
    .line 206
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->onine_homepage_mBar:Landroid/widget/ProgressBar;

    .line 207
    .line 208
    const/4 v0, 0x0

    .line 209
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 210
    .line 211
    .line 212
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepager_viewpager_rl:Landroid/widget/RelativeLayout;

    .line 213
    .line 214
    const/16 v0, 0x8

    .line 215
    .line 216
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 217
    .line 218
    .line 219
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->collection_btn:Landroid/widget/RelativeLayout;

    .line 220
    .line 221
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 222
    .line 223
    .line 224
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->playlist_btn:Landroid/widget/RelativeLayout;

    .line 225
    .line 226
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 227
    .line 228
    .line 229
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->initViewPagerDots()V

    .line 230
    .line 231
    .line 232
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->headerView:Landroid/view/View;

    .line 233
    .line 234
    const v0, 0x7f0a09b5

    .line 235
    .line 236
    .line 237
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    check-cast p1, Landroid/widget/TextView;

    .line 242
    .line 243
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->user_name:Landroid/widget/TextView;

    .line 244
    .line 245
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->headerView:Landroid/view/View;

    .line 246
    .line 247
    const v0, 0x7f0a03b2

    .line 248
    .line 249
    .line 250
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    check-cast p1, Landroid/widget/TextView;

    .line 255
    .line 256
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->user_login_btn:Landroid/widget/TextView;

    .line 257
    .line 258
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->headerView:Landroid/view/View;

    .line 259
    .line 260
    const v0, 0x7f0a03b3

    .line 261
    .line 262
    .line 263
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    check-cast p1, Landroid/widget/TextView;

    .line 268
    .line 269
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->user_vip_info:Landroid/widget/TextView;

    .line 270
    .line 271
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->headerView:Landroid/view/View;

    .line 272
    .line 273
    const v0, 0x7f0a09b2

    .line 274
    .line 275
    .line 276
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    check-cast p1, Landroid/widget/ImageView;

    .line 281
    .line 282
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->user_icon:Landroid/widget/ImageView;

    .line 283
    .line 284
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->headerView:Landroid/view/View;

    .line 285
    .line 286
    new-instance v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$8;

    .line 287
    .line 288
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$8;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 292
    .line 293
    .line 294
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_search:Landroid/widget/RelativeLayout;

    .line 295
    .line 296
    new-instance v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$9;

    .line 297
    .line 298
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$9;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 302
    .line 303
    .line 304
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->vipChangeListener:Lcom/auraudio/music/dingfang/DingFanHomePageFragment$VipChangeListener;

    .line 305
    .line 306
    if-nez p1, :cond_0

    .line 307
    .line 308
    new-instance p1, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$VipChangeListener;

    .line 309
    .line 310
    invoke-direct {p1, p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$VipChangeListener;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V

    .line 311
    .line 312
    .line 313
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->vipChangeListener:Lcom/auraudio/music/dingfang/DingFanHomePageFragment$VipChangeListener;

    .line 314
    .line 315
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 316
    .line 317
    .line 318
    move-result-object p1

    .line 319
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->vipChangeListener:Lcom/auraudio/music/dingfang/DingFanHomePageFragment$VipChangeListener;

    .line 320
    .line 321
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->addSonyVipListener(Lcom/auraudio/music/smartplayer/user/UserManager$UpdateVipRefreshListener;)V

    .line 322
    .line 323
    .line 324
    return-void
.end method

.method private initViewPager()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->pageWidthFactor:F

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    sub-float v2, v1, v0

    .line 6
    .line 7
    const/high16 v3, 0x3f000000    # 0.5f

    .line 8
    .line 9
    mul-float v2, v2, v3

    .line 10
    .line 11
    div-float/2addr v2, v0

    .line 12
    iput v2, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->frontPageLeftOffset:F

    .line 13
    .line 14
    sub-float/2addr v1, v2

    .line 15
    iput v1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->pageGoToBackgroundOffsetThreshold:F

    .line 16
    .line 17
    const v0, 0x3e4ccccc    # 0.19999999f

    .line 18
    .line 19
    .line 20
    iput v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->frontBackScaleDelta:F

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->headerView:Landroid/view/View;

    .line 23
    .line 24
    const v1, 0x7f0a013d

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->viewPager:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 34
    .line 35
    const/16 v1, 0x14

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->setOffscreenPageLimit(I)V

    .line 38
    .line 39
    .line 40
    new-instance v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$BeautyPagerAdapter;

    .line 41
    .line 42
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$BeautyPagerAdapter;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->mBeautyPagerAdapter:Lcom/auraudio/music/dingfang/DingFanHomePageFragment$BeautyPagerAdapter;

    .line 46
    .line 47
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->viewPager:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 48
    .line 49
    invoke-virtual {v1, v0}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->setAdapter(Lg1/a;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->viewPager:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 53
    .line 54
    const/16 v1, 0x21c

    .line 55
    .line 56
    const/4 v2, 0x1

    .line 57
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->setCurrentItem(IZ)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->viewPager:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 61
    .line 62
    new-instance v1, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$10;

    .line 63
    .line 64
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$10;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->addOnPageChangeListener(Lcom/auraudio/music/dingfang/MultiCardViewPager$OnPageChangeListener;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method private initViewPagerDots()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    const/4 v1, 0x3

    .line 3
    if-ge v0, v1, :cond_1

    .line 4
    .line 5
    new-instance v1, Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v1, v2}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    .line 15
    .line 16
    const/16 v3, 0xa

    .line 17
    .line 18
    invoke-direct {v2, v3, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 19
    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v3, 0x6

    .line 24
    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 25
    .line 26
    :cond_0
    invoke-virtual {v1, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 27
    .line 28
    .line 29
    const v2, 0x7f0801a3

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepager_viewpager_dot_ll:Landroid/widget/LinearLayout;

    .line 36
    .line 37
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 38
    .line 39
    .line 40
    add-int/lit8 v0, v0, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    return-void
.end method

.method private isHasActivity()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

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
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_3

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->getHiByLinkButtonState(Landroid/content/Context;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->noNetWorkView()V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_2
    const/4 v0, 0x1

    .line 54
    sput-boolean v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->isActivated:Z

    .line 55
    .line 56
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->checkActivityView()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_3
    :goto_0
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->noNetWorkView()V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_netfail_tv:Landroid/widget/TextView;

    .line 64
    .line 65
    const v1, 0x7f13030e

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_lv:Landroid/widget/ListView;

    .line 72
    .line 73
    const/16 v1, 0x8

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepager_viewpager_rl:Landroid/widget/RelativeLayout;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_details_tv:Landroid/widget/TextView;

    .line 90
    .line 91
    const/4 v1, 0x4

    .line 92
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_netrefresh_tv:Landroid/widget/TextView;

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method private monitorNet()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "connectivity"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isAvailable()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    iput-boolean v1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->isNetIsActive:Z

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->getTypeName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->checkActivityView()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->noNetWorkView()V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_netfail_tv:Landroid/widget/TextView;

    .line 39
    .line 40
    const v1, 0x7f130452

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_details_tv:Landroid/widget/TextView;

    .line 47
    .line 48
    const v1, 0x7f130453

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 52
    .line 53
    .line 54
    :goto_0
    return-void
.end method

.method private monitorNets()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "connectivity"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "TAG"

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    const/16 v3, 0x8

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isAvailable()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    const-string v0, "HomepagemonitorNets1"

    .line 31
    .line 32
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->isNetIsActive:Z

    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 39
    .line 40
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->mView:Landroid/view/View;

    .line 44
    .line 45
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 46
    .line 47
    .line 48
    sget-boolean v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->isActivated:Z

    .line 49
    .line 50
    if-nez v0, :cond_1

    .line 51
    .line 52
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->isHasActivity()V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const-string v0, "HomepagemonitorNets2"

    .line 57
    .line 58
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    iput-boolean v2, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->isNetIsActive:Z

    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_lv:Landroid/widget/ListView;

    .line 64
    .line 65
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

    .line 69
    .line 70
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 74
    .line 75
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->onine_homepage_mBar:Landroid/widget/ProgressBar;

    .line 79
    .line 80
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->mView:Landroid/view/View;

    .line 84
    .line 85
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 86
    .line 87
    .line 88
    :cond_1
    :goto_0
    return-void
.end method

.method private noNetWorkView()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->isNetIsActive:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_lv:Landroid/widget/ListView;

    .line 5
    .line 6
    const/16 v2, 0x8

    .line 7
    .line 8
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->onine_homepage_mBar:Landroid/widget/ProgressBar;

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private openOnlineAlbumInfoActivity(J)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->getHiByLinkButtonState(Landroid/content/Context;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 35
    .line 36
    const-class v2, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 37
    .line 38
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 39
    .line 40
    .line 41
    new-instance v1, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string p1, ""

    .line 50
    .line 51
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const-string p2, "contentid"

    .line 59
    .line 60
    invoke-virtual {v0, p2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const p2, 0x7f130309

    .line 72
    .line 73
    .line 74
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method private openOnlinePlaylistInfoActivity(J)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->getHiByLinkButtonState(Landroid/content/Context;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 35
    .line 36
    const-class v2, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;

    .line 37
    .line 38
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 39
    .line 40
    .line 41
    new-instance v1, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string p1, ""

    .line 50
    .line 51
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const-string p2, "contentid"

    .line 59
    .line 60
    invoke-virtual {v0, p2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const p2, 0x7f130309

    .line 72
    .line 73
    .line 74
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method private pasreIndexNetData()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->indexInfo:Lcom/auraudio/music/online/df/IndexInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/online/df/IndexInfo;->menus()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_4

    .line 14
    .line 15
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_4

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/auraudio/music/online/df/IndexInfo$Menu;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->menuname()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    const-string v3, "\u6dd8\u4e00\u6dd8"

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    invoke-virtual {v1}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->menuname()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const-string v3, "5.1\u73af\u7ed5\u58f0"

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-nez v2, :cond_3

    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->menuname()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    const-string v3, "\u97f3\u4e50\u5546\u57ce"

    .line 56
    .line 57
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    invoke-virtual {v1}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->sliderContent()Ljava/util/Set;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    if-eqz v2, :cond_2

    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->sliderContent()Ljava/util/Set;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_0

    .line 79
    .line 80
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->indexInfo:Lcom/auraudio/music/online/df/IndexInfo;

    .line 89
    .line 90
    invoke-virtual {v0}, Lcom/auraudio/music/online/df/IndexInfo;->menus()Ljava/util/Set;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->menuSet:Ljava/util/Set;

    .line 95
    .line 96
    new-instance v0, Ljava/util/ArrayList;

    .line 97
    .line 98
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->menuSet:Ljava/util/Set;

    .line 99
    .line 100
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 101
    .line 102
    .line 103
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->menuList:Ljava/util/List;

    .line 104
    .line 105
    new-instance v1, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MenuComparator;

    .line 106
    .line 107
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MenuComparator;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V

    .line 108
    .line 109
    .line 110
    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;

    .line 114
    .line 115
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 116
    .line 117
    .line 118
    :cond_5
    return-void
.end method

.method private registerEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private setDim(Landroid/view/View;F)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->dimEnabled:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v0, p1, Lcom/auraudio/music/dingfang/CardView;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p1, Lcom/auraudio/music/dingfang/CardView;

    .line 10
    .line 11
    const/high16 v0, 0x3f800000    # 1.0f

    .line 12
    .line 13
    sub-float/2addr v0, p2

    .line 14
    iget p2, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->dimRatio:F

    .line 15
    .line 16
    mul-float v0, v0, p2

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/auraudio/music/dingfang/CardView;->setDim(F)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method private setScale(Landroid/view/View;F)V
    .locals 1

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->setScaleX(F)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Landroid/view/View;->setScaleY(F)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private unregisterEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private updateIntroAndDot()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->viewPager:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->getCurrentItem()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    rem-int/lit8 v0, v0, 0x3

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepager_viewpager_dot_ll:Landroid/widget/LinearLayout;

    .line 12
    .line 13
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-ge v2, v3, :cond_1

    .line 18
    .line 19
    iget-object v3, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepager_viewpager_dot_ll:Landroid/widget/LinearLayout;

    .line 20
    .line 21
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    if-ne v2, v0, :cond_0

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const/4 v4, 0x0

    .line 30
    :goto_1
    invoke-virtual {v3, v4}, Landroid/view/View;->setEnabled(Z)V

    .line 31
    .line 32
    .line 33
    add-int/lit8 v2, v2, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-void
.end method

.method private updateUserCover(Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->user_icon:Landroid/widget/ImageView;

    .line 4
    .line 5
    const v0, 0x7f080304

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$2;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$2;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->userCover(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method private updateVipInfo()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->getHibyUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "\u767b\u5f55"

    .line 6
    .line 7
    const-string v2, ""

    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->name()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getHifiVipData()Lcom/auraudio/music/online/df/HiFiVipData;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    if-nez v4, :cond_0

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-virtual {v0, v4}, Lcom/auraudio/music/smartplayer/user/HibyUser;->updateHifiVipData(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getHifiVipData()Lcom/auraudio/music/online/df/HiFiVipData;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Lcom/auraudio/music/online/df/HiFiVipData;->getEndDate()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    const-string v1, "\u5f00\u901a\u4f1a\u5458"

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const-string v1, "VIP"

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const-string v3, "\u672a\u767b\u5f55"

    .line 47
    .line 48
    :goto_0
    iget-object v4, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->user_name:Landroid/widget/TextView;

    .line 49
    .line 50
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    iget-object v3, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->user_login_btn:Landroid/widget/TextView;

    .line 54
    .line 55
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_3

    .line 63
    .line 64
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->user_vip_info:Landroid/widget/TextView;

    .line 65
    .line 66
    const/16 v2, 0x8

    .line 67
    .line 68
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->user_vip_info:Landroid/widget/TextView;

    .line 73
    .line 74
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 75
    .line 76
    .line 77
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->user_vip_info:Landroid/widget/TextView;

    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    :goto_1
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->updateUserCover(Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method


# virtual methods
.method public networkStatusOK(Landroid/content/Context;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "connectivity"

    .line 3
    .line 4
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/net/ConnectivityManager;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/net/NetworkInfo;->isAvailable()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/16 v2, 0x8

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_lv:Landroid/widget/ListView;

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepager_viewpager_rl:Landroid/widget/RelativeLayout;

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 41
    .line 42
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

    .line 46
    .line 47
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 48
    .line 49
    .line 50
    const/4 v0, 0x1

    .line 51
    goto :goto_1

    .line 52
    :catch_0
    move-exception p1

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_lv:Landroid/widget/ListView;

    .line 55
    .line 56
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

    .line 60
    .line 61
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 65
    .line 66
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    :goto_1
    return v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    packed-switch p1, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :pswitch_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->isLogin()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    new-instance p1, Landroid/content/Intent;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-class v1, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 27
    .line 28
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/tools/SettingItemTool;->goToLogin(Landroid/app/Activity;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :pswitch_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->isLogin()Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_1

    .line 56
    .line 57
    new-instance p1, Landroid/content/Intent;

    .line 58
    .line 59
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const-class v1, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;

    .line 64
    .line 65
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/tools/SettingItemTool;->goToLogin(Landroid/app/Activity;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    :goto_0
    return-void

    .line 84
    nop

    .line 85
    :pswitch_data_0
    .packed-switch 0x7f0a05bb
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const p3, 0x7f0d0118

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->mView:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->initView(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->initViewPager()V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->headerView:Landroid/view/View;

    .line 18
    .line 19
    new-instance p2, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$1;

    .line 20
    .line 21
    invoke-direct {p2, p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$1;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/view/View;->setAccessibilityDelegate(Landroid/view/View$AccessibilityDelegate;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_lv:Landroid/widget/ListView;

    .line 28
    .line 29
    iget-object p2, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->headerView:Landroid/view/View;

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Landroid/widget/ListView;->addHeaderView(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->initAdapter()V

    .line 35
    .line 36
    .line 37
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->initListeren()V

    .line 38
    .line 39
    .line 40
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->monitorNets()V

    .line 41
    .line 42
    .line 43
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->registerEventBus()V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->mView:Landroid/view/View;

    .line 47
    .line 48
    return-object p1
.end method

.method public onDestroyView()V
    .locals 0

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->unregisterEventBus()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 1

    .line 4
    iget p1, p1, LH4/D;->b:I

    const/4 v0, -0x1

    if-eq p1, v0, :cond_0

    const/16 v0, 0x16

    if-eq p1, v0, :cond_0

    return-void

    .line 5
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->isHasActivity()V

    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/UserLoginEvent;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->isHasActivity()V

    .line 2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/UserLoginEvent;->isLogin()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->updataView()V

    :cond_0
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->isHasActivity()V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->updateVipInfo()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public updataView()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->monitorNets()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

    .line 5
    .line 6
    const/16 v1, 0x8

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
