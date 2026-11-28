.class public Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$HiFiVipInfoChangeListener;,
        Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$onBackClickListener;
    }
.end annotation


# static fields
.field public static final MEMBER_ITEMS:I = 0x4

.field public static final MODLE_SONG:I = 0x2

.field public static final MODLE_VIP:I = 0x1

.field public static final PAYMENT_ENDDATE:Ljava/lang/String; = "payment_enddate"

.field public static final PAYMENT_MODLE:Ljava/lang/String; = "payment_mode"

.field public static final PAYMENT_OBJ:Ljava/lang/String; = "payment_obj"

.field private static final TAG:Ljava/lang/String; = "HifiMemberShip"


# instance fields
.field private downloadTypeInfoFragment:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;

.field private download_info_content:Landroid/widget/LinearLayout;

.field private download_info_date:Landroid/widget/TextView;

.field private download_info_times:Landroid/widget/TextView;

.field private head_bg:Landroid/widget/ImageView;

.field private head_line:Landroid/view/View;

.field private hiFiDownloadData:Lcom/auraudio/music/online/df/HiFiDownloadData;

.field private hifiVipData:Lcom/auraudio/music/online/df/HiFiVipData;

.field private hifi_vip_content:Landroid/widget/LinearLayout;

.field private land_head_bg:Landroid/widget/ImageView;

.field private land_sel_bg:Landroid/widget/ImageView;

.field private leftCategoryFragment:Lcom/auraudio/music/dingfang/HiFiVipTypeInfoFragment;

.field private left_title:Landroid/widget/TextView;

.field private mHibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

.field private mJazzyViewPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

.field private mPagerAdapter:Lcom/auraudio/music/ui/adapters/PagerAdapter;

.field private membercenter_buttomplay_bar:Landroid/widget/RelativeLayout;

.field private membercenter_date:Landroid/widget/TextView;

.field private membercenter_info:Landroid/widget/TextView;

.field private membercenter_surplus:Landroid/widget/TextView;

.field private music_ic_bg:Landroid/widget/ImageView;

.field private post:I

.field private progressBar:Landroid/widget/ProgressBar;

.field private rightCategoryFragment:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;

.field private right_title:Landroid/widget/TextView;

.field private runnable:Ljava/lang/Runnable;

.field private textViews:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/widget/TextView;",
            ">;"
        }
    .end annotation
.end field

.field private three_title:Landroid/widget/TextView;

.field private tv_nav_title:Landroid/widget/TextView;

.field private user_icon:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->post:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->updateVipInfo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->user_icon:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->runnable:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->textViews:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->textViews:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->left_title:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->right_title:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->three_title:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->refreshVipInfo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Lcom/auraudio/music/online/df/HiFiVipData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->hifiVipData:Lcom/auraudio/music/online/df/HiFiVipData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$702(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;Lcom/auraudio/music/online/df/HiFiVipData;)Lcom/auraudio/music/online/df/HiFiVipData;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->hifiVipData:Lcom/auraudio/music/online/df/HiFiVipData;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$800(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Lcom/auraudio/music/online/df/HiFiDownloadData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->hiFiDownloadData:Lcom/auraudio/music/online/df/HiFiDownloadData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$802(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;Lcom/auraudio/music/online/df/HiFiDownloadData;)Lcom/auraudio/music/online/df/HiFiDownloadData;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->hiFiDownloadData:Lcom/auraudio/music/online/df/HiFiDownloadData;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$900(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->post:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$902(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->post:I

    .line 2
    .line 3
    return p1
.end method

.method private getMonth(Ljava/util/List;I)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/MonthlySet;",
            ">;I)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/MonthlySet;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_1

    .line 12
    .line 13
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lcom/auraudio/music/online/df/MonthlySet;

    .line 18
    .line 19
    invoke-virtual {v2}, Lcom/auraudio/music/online/df/MonthlySet;->getDownloadTimes()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-ne p2, v3, :cond_0

    .line 24
    .line 25
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return-object v0
.end method

.method private synthetic lambda$onCreate$0(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mJazzyViewPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private synthetic lambda$onCreate$1(Landroid/view/View;)V
    .locals 3

    .line 1
    sget-object p1, Lcom/auraudio/music/smartplayer/utils/Util;->HIFI_SOURCE:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/Util;->setOnlineMusicSource(Landroid/content/Context;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->popAllToMainActivity()V

    .line 7
    .line 8
    .line 9
    new-instance p1, Landroid/content/Intent;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    const-class v1, Lcom/auraudio/music/Activity/Main3Activity;

    .line 13
    .line 14
    const-string v2, "android.intent.action.MAIN"

    .line 15
    .line 16
    invoke-direct {p1, v2, v0, p0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;Landroid/content/Context;Ljava/lang/Class;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "to"

    .line 20
    .line 21
    const-string v1, "SHORTCUT_ONLINE"

    .line 22
    .line 23
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method private refreshVipInfo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->runnable:Ljava/lang/Runnable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$3;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$3;-><init>(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->runnable:Ljava/lang/Runnable;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mHibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget v1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->post:I

    .line 17
    .line 18
    add-int/lit8 v1, v1, 0x1

    .line 19
    .line 20
    iput v1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->post:I

    .line 21
    .line 22
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$4;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$4;-><init>(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->updateHifiVipData(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 28
    .line 29
    .line 30
    :cond_1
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

.method public static synthetic u3(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->lambda$onCreate$0(Z)V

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

.method private updataMemberActivated()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mHibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mHibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->updateVipInfo()V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mHibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 25
    .line 26
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$1;

    .line 27
    .line 28
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$1;-><init>(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->updateHifiVipData(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method private updateInformation(Lcom/auraudio/music/online/df/HiFiVipData;Lcom/auraudio/music/online/df/HiFiDownloadData;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto/16 :goto_0

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->hifi_vip_content:Landroid/widget/LinearLayout;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->progressBar:Landroid/widget/ProgressBar;

    .line 14
    .line 15
    const/16 v2, 0x8

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mJazzyViewPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mPagerAdapter:Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 26
    .line 27
    const/16 v1, 0x12c

    .line 28
    .line 29
    const/16 v2, 0x64

    .line 30
    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    new-instance p2, Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 34
    .line 35
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v3, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mJazzyViewPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 40
    .line 41
    invoke-direct {p2, v0, v3}, Lcom/auraudio/music/ui/adapters/PagerAdapter;-><init>(Landroidx/fragment/app/FragmentManager;Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;)V

    .line 42
    .line 43
    .line 44
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mPagerAdapter:Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 45
    .line 46
    new-instance p2, Lcom/auraudio/music/dingfang/HiFiVipTypeInfoFragment;

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/HiFiVipData;->getNewMonthlySet()Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-direct {p0, v0, v2}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->getMonth(Ljava/util/List;I)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-direct {p2, v0, v2}, Lcom/auraudio/music/dingfang/HiFiVipTypeInfoFragment;-><init>(Ljava/util/List;I)V

    .line 57
    .line 58
    .line 59
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->leftCategoryFragment:Lcom/auraudio/music/dingfang/HiFiVipTypeInfoFragment;

    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mPagerAdapter:Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 62
    .line 63
    invoke-virtual {v0, p2}, Lcom/auraudio/music/ui/adapters/PagerAdapter;->addFragment(Landroidx/fragment/app/Fragment;)V

    .line 64
    .line 65
    .line 66
    new-instance p2, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/HiFiVipData;->getNewMonthlySet()Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->getMonth(Ljava/util/List;I)Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-direct {p2, p1, v1}, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;-><init>(Ljava/util/List;I)V

    .line 77
    .line 78
    .line 79
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->rightCategoryFragment:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;

    .line 80
    .line 81
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mPagerAdapter:Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 82
    .line 83
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/adapters/PagerAdapter;->addFragment(Landroidx/fragment/app/Fragment;)V

    .line 84
    .line 85
    .line 86
    new-instance p1, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;

    .line 87
    .line 88
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mHibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 89
    .line 90
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getHiFiDownloadData()Lcom/auraudio/music/online/df/HiFiDownloadData;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {p2}, Lcom/auraudio/music/online/df/HiFiDownloadData;->getDownloadSet()Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-direct {p1, p2}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;-><init>(Ljava/util/List;)V

    .line 99
    .line 100
    .line 101
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->downloadTypeInfoFragment:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;

    .line 102
    .line 103
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mPagerAdapter:Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 104
    .line 105
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/adapters/PagerAdapter;->addFragment(Landroidx/fragment/app/Fragment;)V

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mJazzyViewPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 109
    .line 110
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mPagerAdapter:Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 111
    .line 112
    invoke-virtual {p1, p2}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->leftCategoryFragment:Lcom/auraudio/music/dingfang/HiFiVipTypeInfoFragment;

    .line 117
    .line 118
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/HiFiVipData;->getNewMonthlySet()Ljava/util/List;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-direct {p0, v3, v2}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->getMonth(Ljava/util/List;I)Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    invoke-virtual {v0, v2}, Lcom/auraudio/music/dingfang/HiFiVipTypeInfoFragment;->setData(Ljava/util/List;)V

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->rightCategoryFragment:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;

    .line 130
    .line 131
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/HiFiVipData;->getNewMonthlySet()Ljava/util/List;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->getMonth(Ljava/util/List;I)Ljava/util/List;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;->setData(Ljava/util/List;)V

    .line 140
    .line 141
    .line 142
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->downloadTypeInfoFragment:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;

    .line 143
    .line 144
    invoke-virtual {p2}, Lcom/auraudio/music/online/df/HiFiDownloadData;->getDownloadSet()Ljava/util/List;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    invoke-virtual {p1, p2}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->setData(Ljava/util/List;)V

    .line 149
    .line 150
    .line 151
    :cond_2
    :goto_0
    return-void
.end method

.method private updateUserCover()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mHibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;-><init>(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->userCover(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private updateVipInfo()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->membercenter_info:Landroid/widget/TextView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mHibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mHibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getHiFiDownloadData()Lcom/auraudio/music/online/df/HiFiDownloadData;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->hiFiDownloadData:Lcom/auraudio/music/online/df/HiFiDownloadData;

    .line 19
    .line 20
    const/16 v1, 0x8

    .line 21
    .line 22
    const-string v2, "\u9996"

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/online/df/HiFiDownloadData;->getEndDate()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->download_info_content:Landroid/widget/LinearLayout;

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->download_info_date:Landroid/widget/TextView;

    .line 43
    .line 44
    new-instance v3, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v4, "\u6709\u6548\u671f\u81f3\uff1a"

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    iget-object v4, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->hiFiDownloadData:Lcom/auraudio/music/online/df/HiFiDownloadData;

    .line 55
    .line 56
    invoke-virtual {v4}, Lcom/auraudio/music/online/df/HiFiDownloadData;->getEndDate()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 68
    .line 69
    .line 70
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->download_info_times:Landroid/widget/TextView;

    .line 71
    .line 72
    new-instance v3, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    const-string v4, "\u5269\u4f59\u4e0b\u8f7d\u91cf\uff1a"

    .line 78
    .line 79
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    iget-object v4, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->hiFiDownloadData:Lcom/auraudio/music/online/df/HiFiDownloadData;

    .line 83
    .line 84
    invoke-virtual {v4}, Lcom/auraudio/music/online/df/HiFiDownloadData;->getLeftCount()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->download_info_content:Landroid/widget/LinearLayout;

    .line 103
    .line 104
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 105
    .line 106
    .line 107
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mHibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 108
    .line 109
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getHifiVipData()Lcom/auraudio/music/online/df/HiFiVipData;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->hifiVipData:Lcom/auraudio/music/online/df/HiFiVipData;

    .line 114
    .line 115
    if-eqz v0, :cond_1

    .line 116
    .line 117
    const-string v3, "Y"

    .line 118
    .line 119
    invoke-virtual {v0}, Lcom/auraudio/music/online/df/HiFiVipData;->getInService()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_1

    .line 128
    .line 129
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->head_bg:Landroid/widget/ImageView;

    .line 130
    .line 131
    const v1, 0x7f080208

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->hifiVipData:Lcom/auraudio/music/online/df/HiFiVipData;

    .line 138
    .line 139
    invoke-virtual {v0}, Lcom/auraudio/music/online/df/HiFiVipData;->getEndDate()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->membercenter_surplus:Landroid/widget/TextView;

    .line 144
    .line 145
    new-instance v3, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 148
    .line 149
    .line 150
    const-string v4, "\u5f53\u6708\u5269\u4f59\u4e0b\u8f7d\u91cf\uff1a"

    .line 151
    .line 152
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    iget-object v4, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->hifiVipData:Lcom/auraudio/music/online/df/HiFiVipData;

    .line 156
    .line 157
    invoke-virtual {v4}, Lcom/auraudio/music/online/df/HiFiVipData;->getLeftCount()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 172
    .line 173
    .line 174
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->membercenter_date:Landroid/widget/TextView;

    .line 175
    .line 176
    new-instance v2, Ljava/lang/StringBuilder;

    .line 177
    .line 178
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 179
    .line 180
    .line 181
    const-string v3, "\u4f1a\u5458\u81f3\uff1a"

    .line 182
    .line 183
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 194
    .line 195
    .line 196
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->head_line:Landroid/view/View;

    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    const v2, 0x7f0600d9

    .line 203
    .line 204
    .line 205
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 210
    .line 211
    .line 212
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->land_head_bg:Landroid/widget/ImageView;

    .line 213
    .line 214
    const v1, 0x7f080202

    .line 215
    .line 216
    .line 217
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 218
    .line 219
    .line 220
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->land_sel_bg:Landroid/widget/ImageView;

    .line 221
    .line 222
    const v1, 0x7f080207

    .line 223
    .line 224
    .line 225
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 226
    .line 227
    .line 228
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->music_ic_bg:Landroid/widget/ImageView;

    .line 229
    .line 230
    const v1, 0x7f0801ff

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 234
    .line 235
    .line 236
    goto :goto_1

    .line 237
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->membercenter_date:Landroid/widget/TextView;

    .line 238
    .line 239
    const-string v2, "\u672a\u5f00\u901a\u4f1a\u5458"

    .line 240
    .line 241
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 242
    .line 243
    .line 244
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->head_bg:Landroid/widget/ImageView;

    .line 245
    .line 246
    const v2, 0x7f080205

    .line 247
    .line 248
    .line 249
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 250
    .line 251
    .line 252
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->head_line:Landroid/view/View;

    .line 253
    .line 254
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    const v3, 0x7f0600d8

    .line 259
    .line 260
    .line 261
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 262
    .line 263
    .line 264
    move-result v2

    .line 265
    invoke-virtual {v0, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 266
    .line 267
    .line 268
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->membercenter_surplus:Landroid/widget/TextView;

    .line 269
    .line 270
    const-string v2, "\u5f53\u6708\u5269\u4f59\u4e0b\u8f7d\u91cf\uff1a0\u9996"

    .line 271
    .line 272
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 273
    .line 274
    .line 275
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->download_info_content:Landroid/widget/LinearLayout;

    .line 276
    .line 277
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 278
    .line 279
    .line 280
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->land_head_bg:Landroid/widget/ImageView;

    .line 281
    .line 282
    const v1, 0x7f080200

    .line 283
    .line 284
    .line 285
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 286
    .line 287
    .line 288
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->land_sel_bg:Landroid/widget/ImageView;

    .line 289
    .line 290
    const v1, 0x7f080206

    .line 291
    .line 292
    .line 293
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 294
    .line 295
    .line 296
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->music_ic_bg:Landroid/widget/ImageView;

    .line 297
    .line 298
    const v1, 0x7f0801fe

    .line 299
    .line 300
    .line 301
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 302
    .line 303
    .line 304
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->hifiVipData:Lcom/auraudio/music/online/df/HiFiVipData;

    .line 305
    .line 306
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->hiFiDownloadData:Lcom/auraudio/music/online/df/HiFiDownloadData;

    .line 307
    .line 308
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->updateInformation(Lcom/auraudio/music/online/df/HiFiVipData;Lcom/auraudio/music/online/df/HiFiDownloadData;)V

    .line 309
    .line 310
    .line 311
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->left_title:Landroid/widget/TextView;

    .line 312
    .line 313
    const-string v1, "\u9ad8\u7ea7\u5305"

    .line 314
    .line 315
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 316
    .line 317
    .line 318
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->right_title:Landroid/widget/TextView;

    .line 319
    .line 320
    const-string v1, "\u8c6a\u534e\u5305"

    .line 321
    .line 322
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 323
    .line 324
    .line 325
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->three_title:Landroid/widget/TextView;

    .line 326
    .line 327
    const-string v1, "\u589e\u91cf\u5305"

    .line 328
    .line 329
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 330
    .line 331
    .line 332
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->lambda$onCreate$1(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a0490

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_2

    .line 9
    .line 10
    const v0, 0x7f0a0725

    .line 11
    .line 12
    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const v0, 0x7f0a088f

    .line 16
    .line 17
    .line 18
    if-eq p1, v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mJazzyViewPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 22
    .line 23
    const/4 v0, 0x2

    .line 24
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mJazzyViewPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mJazzyViewPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 39
    .line 40
    .line 41
    :goto_0
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d018d

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    const p1, 0x7f0a07d2

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 18
    .line 19
    const v0, 0x7f0a09db

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mJazzyViewPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 29
    .line 30
    new-instance v0, Lcom/auraudio/music/dingfang/D;

    .line 31
    .line 32
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/D;-><init>(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mJazzyViewPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 41
    .line 42
    .line 43
    const p1, 0x7f0a0490

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Landroid/widget/TextView;

    .line 51
    .line 52
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->left_title:Landroid/widget/TextView;

    .line 53
    .line 54
    const p1, 0x7f0a0725

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Landroid/widget/TextView;

    .line 62
    .line 63
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->right_title:Landroid/widget/TextView;

    .line 64
    .line 65
    const p1, 0x7f0a088f

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Landroid/widget/TextView;

    .line 73
    .line 74
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->three_title:Landroid/widget/TextView;

    .line 75
    .line 76
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->left_title:Landroid/widget/TextView;

    .line 77
    .line 78
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->right_title:Landroid/widget/TextView;

    .line 82
    .line 83
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 84
    .line 85
    .line 86
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->three_title:Landroid/widget/TextView;

    .line 87
    .line 88
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 89
    .line 90
    .line 91
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->left_title:Landroid/widget/TextView;

    .line 96
    .line 97
    const/4 v1, 0x0

    .line 98
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mJazzyViewPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 102
    .line 103
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$HiFiVipInfoChangeListener;

    .line 104
    .line 105
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$HiFiVipInfoChangeListener;-><init>(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 109
    .line 110
    .line 111
    const p1, 0x7f0a03e9

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    check-cast p1, Landroid/widget/ImageButton;

    .line 119
    .line 120
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$onBackClickListener;

    .line 121
    .line 122
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$onBackClickListener;-><init>(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 126
    .line 127
    .line 128
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->mHibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 137
    .line 138
    const p1, 0x7f0a0552

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    check-cast p1, Landroid/widget/TextView;

    .line 146
    .line 147
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->membercenter_info:Landroid/widget/TextView;

    .line 148
    .line 149
    const p1, 0x7f0a0555

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    check-cast p1, Landroid/widget/TextView;

    .line 157
    .line 158
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->membercenter_surplus:Landroid/widget/TextView;

    .line 159
    .line 160
    const p1, 0x7f0a0550

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    check-cast p1, Landroid/widget/TextView;

    .line 168
    .line 169
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->membercenter_date:Landroid/widget/TextView;

    .line 170
    .line 171
    const p1, 0x7f0a0273

    .line 172
    .line 173
    .line 174
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    check-cast p1, Landroid/widget/LinearLayout;

    .line 179
    .line 180
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->download_info_content:Landroid/widget/LinearLayout;

    .line 181
    .line 182
    const p1, 0x7f0a0274

    .line 183
    .line 184
    .line 185
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    check-cast p1, Landroid/widget/TextView;

    .line 190
    .line 191
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->download_info_date:Landroid/widget/TextView;

    .line 192
    .line 193
    const p1, 0x7f0a0275

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    check-cast p1, Landroid/widget/TextView;

    .line 201
    .line 202
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->download_info_times:Landroid/widget/TextView;

    .line 203
    .line 204
    const p1, 0x7f0a094a

    .line 205
    .line 206
    .line 207
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    check-cast p1, Landroid/widget/TextView;

    .line 212
    .line 213
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->tv_nav_title:Landroid/widget/TextView;

    .line 214
    .line 215
    const v0, 0x7f130316

    .line 216
    .line 217
    .line 218
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 219
    .line 220
    .line 221
    const p1, 0x7f0a03a0

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->head_line:Landroid/view/View;

    .line 229
    .line 230
    const p1, 0x7f0a039e

    .line 231
    .line 232
    .line 233
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    check-cast p1, Landroid/widget/ImageView;

    .line 238
    .line 239
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->head_bg:Landroid/widget/ImageView;

    .line 240
    .line 241
    const p1, 0x7f0a0476

    .line 242
    .line 243
    .line 244
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 245
    .line 246
    .line 247
    move-result-object p1

    .line 248
    check-cast p1, Landroid/widget/ImageView;

    .line 249
    .line 250
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->land_sel_bg:Landroid/widget/ImageView;

    .line 251
    .line 252
    const p1, 0x7f0a0474

    .line 253
    .line 254
    .line 255
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    check-cast p1, Landroid/widget/ImageView;

    .line 260
    .line 261
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->land_head_bg:Landroid/widget/ImageView;

    .line 262
    .line 263
    const p1, 0x7f0a05b7

    .line 264
    .line 265
    .line 266
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    check-cast p1, Landroid/widget/ImageView;

    .line 271
    .line 272
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->music_ic_bg:Landroid/widget/ImageView;

    .line 273
    .line 274
    const p1, 0x7f0a09b2

    .line 275
    .line 276
    .line 277
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 278
    .line 279
    .line 280
    move-result-object p1

    .line 281
    check-cast p1, Landroid/widget/ImageView;

    .line 282
    .line 283
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->user_icon:Landroid/widget/ImageView;

    .line 284
    .line 285
    const p1, 0x7f0a0469

    .line 286
    .line 287
    .line 288
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 289
    .line 290
    .line 291
    move-result-object p1

    .line 292
    check-cast p1, Landroid/widget/LinearLayout;

    .line 293
    .line 294
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->hifi_vip_content:Landroid/widget/LinearLayout;

    .line 295
    .line 296
    const/4 v0, 0x4

    .line 297
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 298
    .line 299
    .line 300
    const p1, 0x7f0a06b4

    .line 301
    .line 302
    .line 303
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 304
    .line 305
    .line 306
    move-result-object p1

    .line 307
    check-cast p1, Landroid/widget/ProgressBar;

    .line 308
    .line 309
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->progressBar:Landroid/widget/ProgressBar;

    .line 310
    .line 311
    const p1, 0x7f0a0902

    .line 312
    .line 313
    .line 314
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    check-cast p1, Landroid/widget/TextView;

    .line 319
    .line 320
    if-eqz p1, :cond_0

    .line 321
    .line 322
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 323
    .line 324
    .line 325
    const v0, 0x7f1306df

    .line 326
    .line 327
    .line 328
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 329
    .line 330
    .line 331
    new-instance v0, Lcom/auraudio/music/dingfang/E;

    .line 332
    .line 333
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/E;-><init>(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 337
    .line 338
    .line 339
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->updateUserCover()V

    .line 340
    .line 341
    .line 342
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->registerEventBus()V

    .line 343
    .line 344
    .line 345
    const p1, 0x7f0a01ec

    .line 346
    .line 347
    .line 348
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 349
    .line 350
    .line 351
    move-result-object p1

    .line 352
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 353
    .line 354
    .line 355
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->unregisterEventBus()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/PayResultEvent;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->isHiFiVip()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->paySuccess()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->refreshVipInfo()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1, p0}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->updataMemberActivated()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
