.class public Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$VipChangeListener;,
        Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;,
        Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$MenuComparator;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "HiFiMusicHomePage"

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

.field private homepage_content:Landroid/widget/LinearLayout;

.field private indexInfo:Lcom/auraudio/music/online/df/IndexInfo;

.field private isNetIsActive:Z

.field private mBeautyPagerAdapter:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;

.field private mScrollView:Landroidx/core/widget/NestedScrollView;

.field private mView:Landroid/view/View;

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

.field private onine_homepage_mBar:Landroid/widget/ProgressBar;

.field private online_homepage_details_tv:Landroid/widget/TextView;

.field private online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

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

.field private user_icon:Landroid/widget/ImageView;

.field private user_login_btn:Landroid/widget/TextView;

.field private user_name:Landroid/widget/TextView;

.field private user_vip_info:Landroid/widget/TextView;

.field private viewPager:Lcom/auraudio/music/dingfang/MultiCardViewPager;

.field private vipChangeListener:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$VipChangeListener;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    sput-boolean v0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->isActivated:Z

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
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->dimEnabled:Z

    .line 6
    .line 7
    const/high16 v0, 0x40800000    # 4.0f

    .line 8
    .line 9
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->dimRatio:F

    .line 10
    .line 11
    const v0, 0x3f266666    # 0.65f

    .line 12
    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->pageWidthFactor:F

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->menuList:Ljava/util/List;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->isNetIsActive:Z

    .line 21
    .line 22
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->user_icon:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->onine_homepage_mBar:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->pasreIndexNetData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->menuList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->mBeautyPagerAdapter:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/widget/LinearLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->homepage_content:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Lcom/auraudio/music/online/df/IndexInfo$Menu;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->updateIndexListView(Lcom/auraudio/music/online/df/IndexInfo$Menu;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->updateVipInfo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1600(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Lcom/auraudio/music/dingfang/MultiCardViewPager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->viewPager:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1700(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->pageGoToBackgroundOffsetThreshold:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1800(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->frontPageLeftOffset:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1900(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->frontBackScaleDelta:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/widget/RelativeLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2000(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Landroid/view/View;F)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->setScale(Landroid/view/View;F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2100(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Landroid/view/View;F)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->setDim(Landroid/view/View;F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2200(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2300(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->openOnlineAlbumInfoActivity(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2400(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$VipChangeListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->vipChangeListener:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$VipChangeListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2500(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->pageWidthFactor:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$2600(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->updateIntroAndDot()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2700(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2800(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Ljava/lang/String;Ljava/lang/String;Landroid/widget/TextView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->getNetData(Ljava/lang/String;Ljava/lang/String;Landroid/widget/TextView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/widget/RelativeLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->monitorNets()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Lcom/auraudio/music/online/df/AlbumInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->albumInfo:Lcom/auraudio/music/online/df/AlbumInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$602(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Lcom/auraudio/music/online/df/AlbumInfo;)Lcom/auraudio/music/online/df/AlbumInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->albumInfo:Lcom/auraudio/music/online/df/AlbumInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$700()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->isNetIsActive:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Lcom/auraudio/music/online/df/IndexInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->indexInfo:Lcom/auraudio/music/online/df/IndexInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$902(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Lcom/auraudio/music/online/df/IndexInfo;)Lcom/auraudio/music/online/df/IndexInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->indexInfo:Lcom/auraudio/music/online/df/IndexInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method private checkActivityView()V
    .locals 3

    .line 1
    sget-boolean v0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->isActivated:Z

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->indexInfo:Lcom/auraudio/music/online/df/IndexInfo;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, v0, v0, v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->getNetData(Ljava/lang/String;Ljava/lang/String;Landroid/widget/TextView;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->mScrollView:Landroidx/core/widget/NestedScrollView;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepager_viewpager_rl:Landroid/widget/RelativeLayout;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 27
    .line 28
    const/16 v2, 0x8

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->homepage_content:Landroid/widget/LinearLayout;

    .line 43
    .line 44
    if-eqz v0, :cond_5

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_4
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->isHasActivity()V

    .line 51
    .line 52
    .line 53
    :cond_5
    :goto_0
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
    new-instance v2, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;

    .line 20
    .line 21
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V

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
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->getIndexNetData()V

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
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->getaAlbumNetData(Ljava/lang/String;Landroid/widget/TextView;)V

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
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$4;

    .line 28
    .line 29
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$4;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Landroid/widget/TextView;)V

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

.method private initListeren()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_refresh_tv:Landroid/widget/TextView;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$2;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$2;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_netrefresh_tv:Landroid/widget/TextView;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$3;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$3;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V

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
    const v0, 0x7f0a0738

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/core/widget/NestedScrollView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->mScrollView:Landroidx/core/widget/NestedScrollView;

    .line 11
    .line 12
    const v0, 0x7f0a03b9

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/LinearLayout;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->homepage_content:Landroid/widget/LinearLayout;

    .line 22
    .line 23
    const v0, 0x7f0a062b

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/LinearLayout;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepager_viewpager_dot_ll:Landroid/widget/LinearLayout;

    .line 33
    .line 34
    const v0, 0x7f0a062c

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepager_viewpager_rl:Landroid/widget/RelativeLayout;

    .line 44
    .line 45
    const v1, 0x7f13010a

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    const v0, 0x7f0a077e

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 63
    .line 64
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_search:Landroid/widget/RelativeLayout;

    .line 65
    .line 66
    const v0, 0x7f0a05bb

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 74
    .line 75
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->collection_btn:Landroid/widget/RelativeLayout;

    .line 76
    .line 77
    const v0, 0x7f0a05bc

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 85
    .line 86
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->playlist_btn:Landroid/widget/RelativeLayout;

    .line 87
    .line 88
    const v0, 0x7f0a0604

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 96
    .line 97
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

    .line 98
    .line 99
    const v0, 0x7f0a0624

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 109
    .line 110
    const v0, 0x7f0a0627

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Landroid/widget/TextView;

    .line 118
    .line 119
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_refresh_tv:Landroid/widget/TextView;

    .line 120
    .line 121
    const v0, 0x7f0a05ed

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Landroid/widget/ProgressBar;

    .line 129
    .line 130
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->onine_homepage_mBar:Landroid/widget/ProgressBar;

    .line 131
    .line 132
    const v0, 0x7f0a0625

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    check-cast v0, Landroid/widget/TextView;

    .line 140
    .line 141
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_netfail_tv:Landroid/widget/TextView;

    .line 142
    .line 143
    const v0, 0x7f0a0601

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_details_tv:Landroid/widget/TextView;

    .line 153
    .line 154
    const v0, 0x7f0a0626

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_netrefresh_tv:Landroid/widget/TextView;

    .line 164
    .line 165
    const v0, 0x7f0a0628

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 173
    .line 174
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_rl:Landroid/widget/RelativeLayout;

    .line 175
    .line 176
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->onine_homepage_mBar:Landroid/widget/ProgressBar;

    .line 181
    .line 182
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 183
    .line 184
    .line 185
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_netrefresh_tv:Landroid/widget/TextView;

    .line 190
    .line 191
    const/4 v2, 0x1

    .line 192
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 193
    .line 194
    .line 195
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->onine_homepage_mBar:Landroid/widget/ProgressBar;

    .line 196
    .line 197
    const/4 v1, 0x0

    .line 198
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 199
    .line 200
    .line 201
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepager_viewpager_rl:Landroid/widget/RelativeLayout;

    .line 202
    .line 203
    const/16 v1, 0x8

    .line 204
    .line 205
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 206
    .line 207
    .line 208
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->collection_btn:Landroid/widget/RelativeLayout;

    .line 209
    .line 210
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 211
    .line 212
    .line 213
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->playlist_btn:Landroid/widget/RelativeLayout;

    .line 214
    .line 215
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 216
    .line 217
    .line 218
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->initViewPagerDots()V

    .line 219
    .line 220
    .line 221
    const v0, 0x7f0a09b5

    .line 222
    .line 223
    .line 224
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    check-cast v0, Landroid/widget/TextView;

    .line 229
    .line 230
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->user_name:Landroid/widget/TextView;

    .line 231
    .line 232
    const v0, 0x7f0a03b2

    .line 233
    .line 234
    .line 235
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    check-cast v0, Landroid/widget/TextView;

    .line 240
    .line 241
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->user_login_btn:Landroid/widget/TextView;

    .line 242
    .line 243
    const v0, 0x7f0a03b3

    .line 244
    .line 245
    .line 246
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    check-cast v0, Landroid/widget/TextView;

    .line 251
    .line 252
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->user_vip_info:Landroid/widget/TextView;

    .line 253
    .line 254
    const v0, 0x7f0a09b2

    .line 255
    .line 256
    .line 257
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    check-cast v0, Landroid/widget/ImageView;

    .line 262
    .line 263
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->user_icon:Landroid/widget/ImageView;

    .line 264
    .line 265
    const v0, 0x7f0a03b0

    .line 266
    .line 267
    .line 268
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$6;

    .line 273
    .line 274
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$6;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 278
    .line 279
    .line 280
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_search:Landroid/widget/RelativeLayout;

    .line 281
    .line 282
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$7;

    .line 283
    .line 284
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$7;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 288
    .line 289
    .line 290
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->vipChangeListener:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$VipChangeListener;

    .line 291
    .line 292
    if-nez p1, :cond_0

    .line 293
    .line 294
    new-instance p1, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$VipChangeListener;

    .line 295
    .line 296
    invoke-direct {p1, p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$VipChangeListener;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V

    .line 297
    .line 298
    .line 299
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->vipChangeListener:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$VipChangeListener;

    .line 300
    .line 301
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 302
    .line 303
    .line 304
    move-result-object p1

    .line 305
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->vipChangeListener:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$VipChangeListener;

    .line 306
    .line 307
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->addSonyVipListener(Lcom/auraudio/music/smartplayer/user/UserManager$UpdateVipRefreshListener;)V

    .line 308
    .line 309
    .line 310
    return-void
.end method

.method private initViewPager()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->pageWidthFactor:F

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
    iput v2, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->frontPageLeftOffset:F

    .line 13
    .line 14
    sub-float/2addr v1, v2

    .line 15
    iput v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->pageGoToBackgroundOffsetThreshold:F

    .line 16
    .line 17
    const v0, 0x3e4ccccc    # 0.19999999f

    .line 18
    .line 19
    .line 20
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->frontBackScaleDelta:F

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->mView:Landroid/view/View;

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->viewPager:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 34
    .line 35
    const/16 v1, 0x14

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->setOffscreenPageLimit(I)V

    .line 38
    .line 39
    .line 40
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;

    .line 41
    .line 42
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->mBeautyPagerAdapter:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;

    .line 46
    .line 47
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->viewPager:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 48
    .line 49
    invoke-virtual {v1, v0}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->setAdapter(Lg1/a;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->viewPager:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 53
    .line 54
    const/16 v1, 0x15e

    .line 55
    .line 56
    const/4 v2, 0x1

    .line 57
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->setCurrentItem(IZ)V

    .line 58
    .line 59
    .line 60
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_0

    .line 65
    .line 66
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->viewPager:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 67
    .line 68
    const/16 v1, 0x8

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 71
    .line 72
    .line 73
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->viewPager:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 74
    .line 75
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;

    .line 76
    .line 77
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->addOnPageChangeListener(Lcom/auraudio/music/dingfang/MultiCardViewPager$OnPageChangeListener;)V

    .line 81
    .line 82
    .line 83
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
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepager_viewpager_dot_ll:Landroid/widget/LinearLayout;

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
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->getHiByLinkButtonState(Landroid/content/Context;)Z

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
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->noNetWorkView()V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_2
    const/4 v0, 0x1

    .line 54
    sput-boolean v0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->isActivated:Z

    .line 55
    .line 56
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->checkActivityView()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_3
    :goto_0
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->noNetWorkView()V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_netfail_tv:Landroid/widget/TextView;

    .line 64
    .line 65
    if-eqz v0, :cond_4

    .line 66
    .line 67
    const v1, 0x7f13030e

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 71
    .line 72
    .line 73
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepager_viewpager_rl:Landroid/widget/RelativeLayout;

    .line 74
    .line 75
    if-eqz v0, :cond_5

    .line 76
    .line 77
    const/16 v1, 0x8

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 80
    .line 81
    .line 82
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 83
    .line 84
    if-eqz v0, :cond_6

    .line 85
    .line 86
    const/4 v1, 0x0

    .line 87
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 88
    .line 89
    .line 90
    :cond_6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_details_tv:Landroid/widget/TextView;

    .line 91
    .line 92
    const/4 v1, 0x4

    .line 93
    if-eqz v0, :cond_7

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_netrefresh_tv:Landroid/widget/TextView;

    .line 99
    .line 100
    if-eqz v0, :cond_8

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 103
    .line 104
    .line 105
    :cond_8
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
    iput-boolean v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->isNetIsActive:Z

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->getTypeName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->checkActivityView()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->noNetWorkView()V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_netfail_tv:Landroid/widget/TextView;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_details_tv:Landroid/widget/TextView;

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
    const/16 v2, 0x8

    .line 20
    .line 21
    const/4 v3, 0x0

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
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->isNetIsActive:Z

    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->mView:Landroid/view/View;

    .line 44
    .line 45
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 46
    .line 47
    .line 48
    sget-boolean v0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->isActivated:Z

    .line 49
    .line 50
    if-nez v0, :cond_1

    .line 51
    .line 52
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->isHasActivity()V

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
    iput-boolean v3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->isNetIsActive:Z

    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 69
    .line 70
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->onine_homepage_mBar:Landroid/widget/ProgressBar;

    .line 74
    .line 75
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->mView:Landroid/view/View;

    .line 79
    .line 80
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    :cond_1
    :goto_0
    return-void
.end method

.method private noNetWorkView()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->isNetIsActive:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->mScrollView:Landroidx/core/widget/NestedScrollView;

    .line 5
    .line 6
    const/16 v2, 0x8

    .line 7
    .line 8
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->onine_homepage_mBar:Landroid/widget/ProgressBar;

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
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string p1, ""

    .line 19
    .line 20
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string p2, "contentid"

    .line 28
    .line 29
    invoke-virtual {v0, p2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method private pasreIndexNetData()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->indexInfo:Lcom/auraudio/music/online/df/IndexInfo;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->indexInfo:Lcom/auraudio/music/online/df/IndexInfo;

    .line 89
    .line 90
    invoke-virtual {v0}, Lcom/auraudio/music/online/df/IndexInfo;->menus()Ljava/util/Set;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->menuSet:Ljava/util/Set;

    .line 95
    .line 96
    new-instance v0, Ljava/util/ArrayList;

    .line 97
    .line 98
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->menuSet:Ljava/util/Set;

    .line 99
    .line 100
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 101
    .line 102
    .line 103
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->menuList:Ljava/util/List;

    .line 104
    .line 105
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$MenuComparator;

    .line 106
    .line 107
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$MenuComparator;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V

    .line 108
    .line 109
    .line 110
    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 111
    .line 112
    .line 113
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
    iget-boolean v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->dimEnabled:Z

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
    iget p2, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->dimRatio:F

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

.method private updateIndexListView(Lcom/auraudio/music/online/df/IndexInfo$Menu;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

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
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const v1, 0x7f0d02da

    .line 17
    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const v1, 0x7f0a091c

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Landroid/widget/TextView;

    .line 32
    .line 33
    const v2, 0x7f0a0185

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Landroid/widget/LinearLayout;

    .line 41
    .line 42
    new-instance v3, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$9;

    .line 43
    .line 44
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$9;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Lcom/auraudio/music/online/df/IndexInfo$Menu;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->menuname()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 55
    .line 56
    .line 57
    const v1, 0x7f0a0083

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 65
    .line 66
    if-eqz v1, :cond_1

    .line 67
    .line 68
    new-instance v2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 69
    .line 70
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-direct {v2, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 75
    .line 76
    .line 77
    const/4 v3, 0x0

    .line 78
    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->setOrientation(I)V

    .line 79
    .line 80
    .line 81
    new-instance v3, Lcom/auraudio/music/dingfang/adapter/IndexListAdapter;

    .line 82
    .line 83
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-direct {v3, v4}, Lcom/auraudio/music/dingfang/adapter/IndexListAdapter;-><init>(Landroid/content/Context;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, v3}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->sliderContent()Ljava/util/Set;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {v3, p1}, Lcom/auraudio/music/dingfang/adapter/IndexListAdapter;->setDatas(Ljava/util/Set;)V

    .line 101
    .line 102
    .line 103
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->homepage_content:Landroid/widget/LinearLayout;

    .line 104
    .line 105
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 106
    .line 107
    .line 108
    return-void
.end method

.method private updateIntroAndDot()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->viewPager:Lcom/auraudio/music/dingfang/MultiCardViewPager;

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
    iget-object v3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepager_viewpager_dot_ll:Landroid/widget/LinearLayout;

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
    iget-object v3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepager_viewpager_dot_ll:Landroid/widget/LinearLayout;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->user_icon:Landroid/widget/ImageView;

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
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$1;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V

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
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->getHibyUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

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
    iget-object v4, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->user_name:Landroid/widget/TextView;

    .line 49
    .line 50
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    iget-object v3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->user_login_btn:Landroid/widget/TextView;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->user_vip_info:Landroid/widget/TextView;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->user_vip_info:Landroid/widget/TextView;

    .line 73
    .line 74
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 75
    .line 76
    .line 77
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->user_vip_info:Landroid/widget/TextView;

    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    :goto_1
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->updateUserCover(Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method


# virtual methods
.method public lazyFetchData()V
    .locals 0

    .line 1
    invoke-super {p0}, LM6/y;->lazyFetchData()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->monitorNets()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->isHasActivity()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepager_viewpager_rl:Landroid/widget/RelativeLayout;

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 36
    .line 37
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

    .line 41
    .line 42
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    const/4 v0, 0x1

    .line 46
    goto :goto_1

    .line 47
    :catch_0
    move-exception p1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

    .line 50
    .line 51
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_netfail_rl:Landroid/widget/RelativeLayout;

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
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
    const p3, 0x7f0d0190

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
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->mView:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->initView(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->initViewPager()V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->initListeren()V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->registerEventBus()V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->mView:Landroid/view/View;

    .line 24
    .line 25
    return-object p1
.end method

.method public onDestroyView()V
    .locals 0

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->unregisterEventBus()V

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
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->isHasActivity()V

    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/UserLoginEvent;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->isHasActivity()V

    .line 2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/UserLoginEvent;->isLogin()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->updataView()V

    :cond_0
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->isHasActivity()V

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
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->updateVipInfo()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lf/O;
        .end annotation
    .end param

    return-void
.end method

.method public updataView()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->monitorNets()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->online_homepage_loadfail_rl:Landroid/widget/RelativeLayout;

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
