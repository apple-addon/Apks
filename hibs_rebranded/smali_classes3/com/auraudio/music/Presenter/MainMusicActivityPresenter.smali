.class public Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/F;
.implements Lt5/E;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$MyHander;,
        Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$SimplePlayEventListener;,
        Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner;,
        Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$DialogMenuOnClickListener;
    }
.end annotation


# static fields
.field public static final ISEXTERNALPLAY:Ljava/lang/String; = "isExternalPlay"

.field public static final IS_NEED_TO_SHOW_DIALOG:Ljava/lang/String; = "is_need_to_Show_dialog"

.field public static final REALTEK_SETUP_SOUND_CARD_USER:Ljava/lang/String; = "realtek_setup_sound_card_user"

.field public static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private final EWEAT_AUDIO_OUTPUT_TYPE:Ljava/lang/String;

.field private connection:Landroid/content/ServiceConnection;

.field private final initDriveModeRunnable:Ljava/lang/Runnable;

.field private isSlideEnable:Z

.field lastSelectedPosition:I

.field mActivity:Landroid/app/Activity;

.field private mBlurForRenderScript:Landroid/graphics/Bitmap;

.field mContext:Landroid/content/Context;

.field private mCurrentItemPosition:I

.field private mFinalSongPath:Ljava/lang/String;

.field private mHander:Landroid/os/Handler;

.field private mHibyLinkTool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

.field private mIsNeedShowInlocal:Z

.field private mIsShowScanDialog:Z

.field private mList_Fragments:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field private mLocalFragment:Landroidx/fragment/app/Fragment;

.field private mPlayEventListener:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$SimplePlayEventListener;

.field private mResponseListener:Lcom/android/billingclient/api/D;

.field private mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

.field private mScanUtil:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

.field mView:Lt5/F$a;

.field mViewPager:Landroidx/viewpager/widget/ViewPager;

.field private musicChannelDialog:Landroid/app/Dialog;

.field private playStatus:Z

.field private post:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mList_Fragments:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->playStatus:Z

    .line 13
    .line 14
    const-string v1, "1"

    .line 15
    .line 16
    iput-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->EWEAT_AUDIO_OUTPUT_TYPE:Ljava/lang/String;

    .line 17
    .line 18
    iput v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mCurrentItemPosition:I

    .line 19
    .line 20
    new-instance v1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$MyHander;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v1, v2}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$MyHander;-><init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$1;)V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mHander:Landroid/os/Handler;

    .line 27
    .line 28
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mIsNeedShowInlocal:Z

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    iput-boolean v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->isSlideEnable:Z

    .line 32
    .line 33
    iput v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->post:I

    .line 34
    .line 35
    new-instance v0, Lcom/auraudio/music/Presenter/W1;

    .line 36
    .line 37
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/W1;-><init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->initDriveModeRunnable:Ljava/lang/Runnable;

    .line 41
    .line 42
    return-void
.end method

.method public static synthetic a(Landroid/view/View;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->lambda$showOnlineMusicChange$0(Landroid/view/View;Landroid/content/DialogInterface;)V

    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->checkMmqState(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->recordOnlineClick(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->notifyShowCloseButton()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mFinalSongPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->externalPlay(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->tidalLogout()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;Ljava/lang/Throwable;Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->toCheckGoogleBill(Ljava/lang/Throwable;Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;Lcom/android/billingclient/api/Purchase;Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->checkMmqState(Lcom/android/billingclient/api/Purchase;Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mIsShowScanDialog:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->checkHibyLinkConnectState()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mHander:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->isSlideEnable:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->updateViewPagerCurrentItem(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)I
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->getOnlineSourceItemPosition()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->initDriveMode()V

    return-void
.end method

.method private checkHibyLinkConnectState()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mHibyLinkTool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->checkIsConnected()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mHibyLinkTool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->resumeConnectState()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->loadLastIsClient(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mHibyLinkTool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->checkLastDevice()V

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method private checkMmqState(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private checkMmqState(Lcom/android/billingclient/api/Purchase;Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private externalPlay(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->invalidCurrentList()V

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->insertAndPlay(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method private getCurrentFragmentType()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mList_Fragments:Ljava/util/List;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mCurrentItemPosition:I

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LM6/s1;

    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    invoke-virtual {v0}, LM6/s1;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    invoke-virtual {v0}, LM6/s1;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    invoke-virtual {v0}, LM6/s1;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    instance-of v2, v2, Lcom/auraudio/music/ui/adapters3/v;

    .line 39
    .line 40
    if-nez v2, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-virtual {v0}, LM6/s1;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v2}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-virtual {v0}, LM6/s1;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lcom/auraudio/music/ui/adapters3/v;

    .line 60
    .line 61
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/adapters3/v;->getItem(I)Landroidx/fragment/app/Fragment;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    instance-of v2, v0, Lm6/s;

    .line 66
    .line 67
    if-eqz v2, :cond_1

    .line 68
    .line 69
    const/4 v0, 0x2

    .line 70
    return v0

    .line 71
    :cond_1
    instance-of v0, v0, Le6/p;

    .line 72
    .line 73
    if-eqz v0, :cond_2

    .line 74
    .line 75
    const/4 v0, 0x3

    .line 76
    return v0

    .line 77
    :cond_2
    :goto_0
    return v1
.end method

.method private getFragmentItemPosition(Ljava/lang/Class;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/fragment/app/Fragment;",
            ">;)I"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mList_Fragments:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mList_Fragments:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p1, v1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    return v0

    .line 23
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 p1, -0x1

    .line 27
    return p1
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

.method private getHibyLinkItemPosition()I
    .locals 1

    .line 1
    const-class v0, LM6/K0;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->getFragmentItemPosition(Ljava/lang/Class;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private getOnlineSourceItemPosition()I
    .locals 1

    .line 1
    const-class v0, LM6/s1;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->getFragmentItemPosition(Ljava/lang/Class;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private initAfterScanFinshToConnectHibyLinkEvent()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mIsShowScanDialog:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$5;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$5;-><init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->addScanFileCallback(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method private initDSPManager()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-static {v1}, Lcom/hiby/music/sdk/util/DspUtil;->getSavePath(Landroid/content/Context;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/util/DspUtil;->OnDspChainLoad(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private initDriveMode()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->drive_mode:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-lez v1, :cond_0

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    :cond_0
    if-eqz v0, :cond_1

    .line 28
    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 32
    .line 33
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->startAudioPlayActivity()V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_1

    .line 51
    .line 52
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->play()Z

    .line 61
    .line 62
    .line 63
    :cond_1
    return-void
.end method

.method private initDriveModeWithDelayed()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->initDriveModeRunnable:Ljava/lang/Runnable;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->initDriveModeRunnable:Ljava/lang/Runnable;

    .line 23
    .line 24
    const-wide/16 v2, 0x7d0

    .line 25
    .line 26
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method private initExternalPlay()V
    .locals 7

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/Activity/StartSecondActivity;->f:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 8
    .line 9
    const-string v3, ""

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x0

    .line 27
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    const-string v5, "isExternalPlay"

    .line 32
    .line 33
    iget-object v6, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 34
    .line 35
    invoke-virtual {v4, v5, v2, v6}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 36
    .line 37
    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mFinalSongPath:Ljava/lang/String;

    .line 41
    .line 42
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->externalPlay(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sget-object v4, Lcom/auraudio/music/Activity/StartSecondActivity;->f:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v5, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 52
    .line 53
    invoke-virtual {v0, v4, v3, v5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iget-object v4, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 61
    .line 62
    const-string v5, "cmd_play_path"

    .line 63
    .line 64
    invoke-virtual {v0, v5, v4, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-nez v4, :cond_2

    .line 73
    .line 74
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->externalPlay(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iget-object v4, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 82
    .line 83
    invoke-virtual {v0, v5, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 84
    .line 85
    .line 86
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iget-object v4, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 91
    .line 92
    const-string v5, "cmd_play_mode"

    .line 93
    .line 94
    invoke-virtual {v0, v5, v4, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-nez v4, :cond_2

    .line 103
    .line 104
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->setPlayMode(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iget-object v4, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 112
    .line 113
    invoke-virtual {v0, v5, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 114
    .line 115
    .line 116
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    sget-object v3, Lcom/auraudio/music/smartplayer/utils/NameString;->drive_mode:Ljava/lang/String;

    .line 121
    .line 122
    iget-object v4, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 123
    .line 124
    invoke-virtual {v0, v3, v4, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v2, :cond_4

    .line 129
    .line 130
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    if-nez v1, :cond_4

    .line 135
    .line 136
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mContext:Landroid/content/Context;

    .line 137
    .line 138
    invoke-static {v1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-nez v1, :cond_4

    .line 143
    .line 144
    const-class v1, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 145
    .line 146
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-static {v1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->isStack(Ljava/lang/String;)Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-eqz v0, :cond_3

    .line 155
    .line 156
    if-nez v1, :cond_4

    .line 157
    .line 158
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 159
    .line 160
    check-cast v0, Lcom/auraudio/music/Activity/Main3Activity;

    .line 161
    .line 162
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->startAudioPlayActivity()V

    .line 163
    .line 164
    .line 165
    :cond_4
    return-void
.end method

.method private initPlayerStateChangeLisenner()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner;-><init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/SmartAv;->addMediaEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private initViewPager()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mView:Lt5/F$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/F$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    .line 8
    .line 9
    new-instance v1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$6;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$6;-><init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private static synthetic lambda$showOnlineMusicChange$0(Landroid/view/View;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    const p1, 0x7f0a0981

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    const p1, 0x8008

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    invoke-virtual {p0, p1}, Landroid/view/View;->setFocusable(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->requestFocus()Z

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method private notifyFragmentHidden(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mList_Fragments:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    if-ltz p1, :cond_2

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mList_Fragments:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-lt p1, v0, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mList_Fragments:Ljava/util/List;

    .line 22
    .line 23
    iget v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->lastSelectedPosition:I

    .line 24
    .line 25
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    :try_start_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mList_Fragments:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Landroidx/fragment/app/Fragment;

    .line 47
    .line 48
    const/4 v0, 0x0

    .line 49
    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :catchall_1
    move-exception p1

    .line 54
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    :goto_1
    return-void
.end method

.method private notifyShowCloseButton()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mList_Fragments:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mList_Fragments:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mView:Lt5/F$a;

    .line 25
    .line 26
    instance-of v0, v0, Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mIsNeedShowInlocal:Z

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    :goto_0
    invoke-interface {v1, v0}, Lt5/F$a;->Z1(Z)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method private recordOnlineClick(I)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->isLogin(Landroid/content/Context;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const/4 v0, 0x3

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mContext:Landroid/content/Context;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->SONY_SOURCE:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    const/4 v0, 0x2

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mContext:Landroid/content/Context;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->HIFI_SOURCE:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    const/4 v0, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_3
    const/4 v0, -0x1

    .line 51
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->getInStance()Lcom/auraudio/music/tools/StatisticTool;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    const-string v2, "index"

    .line 56
    .line 57
    invoke-virtual {v1, v2, v0, p1}, Lcom/auraudio/music/tools/StatisticTool;->recordOnlineVisitStatistics(Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method private setPlayMode(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, -0x1

    .line 9
    sparse-switch v0, :sswitch_data_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :sswitch_0
    const-string v0, "order"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x3

    .line 23
    goto :goto_0

    .line 24
    :sswitch_1
    const-string v0, "single"

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x2

    .line 34
    goto :goto_0

    .line 35
    :sswitch_2
    const-string v0, "random"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 v1, 0x1

    .line 45
    goto :goto_0

    .line 46
    :sswitch_3
    const-string v0, "list_loop"

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_3

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    const/4 v1, 0x0

    .line 56
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 57
    .line 58
    .line 59
    new-instance v0, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    const-string v1, "setPlayMode unKnow :"

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    const-string v0, ""

    .line 77
    .line 78
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :pswitch_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 87
    .line 88
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :pswitch_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->SINGLE:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 97
    .line 98
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :pswitch_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 107
    .line 108
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :pswitch_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->LIST_LOOP:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 117
    .line 118
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 119
    .line 120
    .line 121
    :goto_1
    return-void

    .line 122
    nop

    .line 123
    :sswitch_data_0
    .sparse-switch
        -0x48f97e5b -> :sswitch_3
        -0x37ed1b3d -> :sswitch_2
        -0x35c77bb8 -> :sswitch_1
        0x651874e -> :sswitch_0
    .end sparse-switch

    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private showEnsureLogoutDialog()V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x60

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 20
    .line 21
    const/high16 v3, 0x41700000    # 15.0f

    .line 22
    .line 23
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    int-to-float v3, v3

    .line 28
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->px2dip(Landroid/content/Context;F)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    int-to-float v2, v2

    .line 33
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 34
    .line 35
    .line 36
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 37
    .line 38
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 39
    .line 40
    const v3, 0x7f130265

    .line 41
    .line 42
    .line 43
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 51
    .line 52
    new-instance v2, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$7;

    .line 53
    .line 54
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$7;-><init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;LP6/A;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 58
    .line 59
    .line 60
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 61
    .line 62
    new-instance v2, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$8;

    .line 63
    .line 64
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$8;-><init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;LP6/A;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, LP6/A;->show()V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method private tidalLogout()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->TIDAL_SOURCE:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$9;

    .line 20
    .line 21
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$9;-><init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->logout(Lc6/a;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->QOBUZ_SOURCE:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mContext:Landroid/content/Context;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->clearLoginStatus(Landroid/content/Context;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 46
    .line 47
    const v1, 0x7f130382

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    new-instance v1, LH4/D;

    .line 62
    .line 63
    sget-object v2, LH4/D;->y:Ljava/lang/String;

    .line 64
    .line 65
    const/16 v3, 0x2c

    .line 66
    .line 67
    invoke-direct {v1, v2, v3}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    :goto_0
    return-void
.end method

.method private toCheckGoogleBill(Ljava/lang/Throwable;Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private updateViewPagerCurrentItem(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mCurrentItemPosition:I

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mView:Lt5/F$a;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lt5/F$a;->W0(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->notifyFragmentHidden(I)V

    .line 13
    .line 14
    .line 15
    iput p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->lastSelectedPosition:I

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public LocalFragmentChange(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mIsNeedShowInlocal:Z

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->notifyShowCloseButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public cancelInitDriveMode()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->initDriveModeRunnable:Ljava/lang/Runnable;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public changeMusicChannel()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    const-string v2, "show_music_change"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasChangeMusic()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, v3}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->showOnlineMusicChange(Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public dismissChangeDialog()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->musicChannelDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->musicChannelDialog:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->musicChannelDialog:Landroid/app/Dialog;

    .line 18
    .line 19
    return-void
.end method

.method public getBackgroundBitmap()Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mBlurForRenderScript:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const v1, 0x7f08047e

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mContext:Landroid/content/Context;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1, v0}, Lcom/auraudio/music/tools/BitmapTool;->doBlurForRenderScript(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mBlurForRenderScript:Landroid/graphics/Bitmap;

    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mBlurForRenderScript:Landroid/graphics/Bitmap;

    .line 31
    .line 32
    return-object v0
.end method

.method public getDatas()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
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
    new-instance v1, Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 7
    .line 8
    invoke-direct {v1}, Lcom/auraudio/music/ui/fragment3/LocalFragment;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mLocalFragment:Landroidx/fragment/app/Fragment;

    .line 12
    .line 13
    new-instance v1, LM6/a1;

    .line 14
    .line 15
    invoke-direct {v1}, LM6/a1;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mLocalFragment:Landroidx/fragment/app/Fragment;

    .line 19
    .line 20
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mContext:Landroid/content/Context;

    .line 27
    .line 28
    invoke-static {v1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mLocalFragment:Landroidx/fragment/app/Fragment;

    .line 35
    .line 36
    check-cast v1, Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 37
    .line 38
    invoke-virtual {v1, p0}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->S1(Lt5/E;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasOnline()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/ui/fragment/d1;->A1()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_1

    .line 52
    .line 53
    new-instance v1, LM6/s1;

    .line 54
    .line 55
    invoke-direct {v1}, LM6/s1;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiBylinkClient()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_2

    .line 66
    .line 67
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiBylinkServer()Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_3

    .line 72
    .line 73
    :cond_2
    new-instance v1, LM6/K0;

    .line 74
    .line 75
    invoke-direct {v1}, LM6/K0;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mList_Fragments:Ljava/util/List;

    .line 82
    .line 83
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 84
    .line 85
    .line 86
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mList_Fragments:Ljava/util/List;

    .line 87
    .line 88
    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 89
    .line 90
    .line 91
    return-object v0
.end method

.method public getPlayViewDatas()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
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
    new-instance v1, LM6/g1;

    .line 7
    .line 8
    invoke-direct {v1}, LM6/g1;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1, p0}, LM6/g1;->X1(Lt5/F;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public getView(Lt5/F$a;Landroid/app/Activity;)V
    .locals 2

    .line 1
    iput-object p2, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mView:Lt5/F$a;

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->isShowScanDialog(Landroid/content/Context;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mIsShowScanDialog:Z

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-string v0, "is_need_to_Show_dialog"

    .line 22
    .line 23
    iget-boolean v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mIsShowScanDialog:Z

    .line 24
    .line 25
    invoke-virtual {p1, v0, v1, p2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->initViewPager()V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mView:Lt5/F$a;

    .line 32
    .line 33
    iget v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mCurrentItemPosition:I

    .line 34
    .line 35
    invoke-interface {p1, v0}, Lt5/F$a;->W0(I)V

    .line 36
    .line 37
    .line 38
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->initAfterScanFinshToConnectHibyLinkEvent()V

    .line 39
    .line 40
    .line 41
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->initOnceAfterGetPermission(Landroid/content/Context;)V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-nez p1, :cond_0

    .line 53
    .line 54
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    new-instance v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$1;

    .line 59
    .line 60
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;Landroid/app/Activity;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->loginByCache(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->hasLogin()Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_2

    .line 72
    .line 73
    invoke-static {}, LV4/a;->o()LV4/a;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, LV4/a;->n()Landroid/content/Context;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    if-eqz v0, :cond_1

    .line 82
    .line 83
    invoke-static {}, LV4/a;->o()LV4/a;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0}, LV4/a;->r()V

    .line 88
    .line 89
    .line 90
    :cond_1
    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->checkMmqState(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    .line 91
    .line 92
    .line 93
    :cond_2
    :goto_0
    return-void
.end method

.method public initHibyLink()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getInstance(Landroid/app/Activity;)Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mHibyLinkTool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getScanUtil(Landroid/app/Activity;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mScanUtil:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mIsShowScanDialog:Z

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->checkHibyLinkConnectState()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->onFacebookActivityResult(IILandroid/content/Intent;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mScanUtil:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    const/16 v1, 0x521

    .line 17
    .line 18
    if-ne p1, v1, :cond_2

    .line 19
    .line 20
    invoke-virtual {v0, p1, p2, p3}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->onBluetoothActivityResult(IILandroid/content/Intent;)Z

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    const/16 v1, 0x522

    .line 25
    .line 26
    if-ne p1, v1, :cond_3

    .line 27
    .line 28
    invoke-virtual {v0, p1, p2, p3}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->onBleActivityResult(IILandroid/content/Intent;)Z

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_3
    const/16 v1, 0x523

    .line 33
    .line 34
    if-ne p1, v1, :cond_4

    .line 35
    .line 36
    invoke-virtual {v0, p1, p2, p3}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->onGpsActivityResult(IILandroid/content/Intent;)Z

    .line 37
    .line 38
    .line 39
    :cond_4
    :goto_0
    return-void
.end method

.method public onClickHibyLinkButton()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->getHibyLinkItemPosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ltz v0, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iput v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mCurrentItemPosition:I

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 15
    .line 16
    .line 17
    :cond_1
    :goto_0
    return-void
.end method

.method public onClickLocalMusicButton()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mCurrentItemPosition:I

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    .line 5
    .line 6
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x1

    .line 14
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mContext:Landroid/content/Context;

    .line 15
    .line 16
    const-string v3, "onclick_type"

    .line 17
    .line 18
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onClickOnlineSourceButton(Z)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->getOnlineSourceItemPosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ltz v0, :cond_3

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iput v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mCurrentItemPosition:I

    .line 13
    .line 14
    invoke-virtual {v1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    .line 19
    .line 20
    iget v2, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mCurrentItemPosition:I

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 26
    .line 27
    instance-of v2, v1, Lcom/auraudio/music/Activity/Main3Activity;

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    check-cast v1, Lcom/auraudio/music/Activity/Main3Activity;

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/Main3Activity;->U3()V

    .line 34
    .line 35
    .line 36
    :cond_1
    if-eqz p1, :cond_3

    .line 37
    .line 38
    iget p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mCurrentItemPosition:I

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    if-eq p1, v0, :cond_2

    .line 42
    .line 43
    invoke-direct {p0, v1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->recordOnlineClick(I)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasChangeMusic()Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_3

    .line 52
    .line 53
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->showOnlineMusicChange(Z)V

    .line 54
    .line 55
    .line 56
    :cond_3
    :goto_0
    return-void
.end method

.method public onClickSearchButton()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    const-string v1, "extra_search_type"

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mContext:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onClickSongListButton()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mCurrentItemPosition:I

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    .line 5
    .line 6
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x2

    .line 14
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mContext:Landroid/content/Context;

    .line 15
    .line 16
    const-string v3, "onclick_type"

    .line 17
    .line 18
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onClickUserIcon()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mView:Lt5/F$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/F$a;->V1()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onCreate()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->initDSPManager()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->initDriveModeWithDelayed()V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->removeListenerSetting()V

    .line 8
    .line 9
    .line 10
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, LJ4/p;->T(Landroid/app/Activity;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/auraudio/music/service/HibyService;->e(Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mPlayEventListener:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$SimplePlayEventListener;

    .line 25
    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    new-instance v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$SimplePlayEventListener;

    .line 29
    .line 30
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$SimplePlayEventListener;-><init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mPlayEventListener:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$SimplePlayEventListener;

    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mPlayEventListener:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$SimplePlayEventListener;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mList_Fragments:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->setActivity(Landroid/app/Activity;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mHibyLinkTool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->invalidDatas()V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->onDestroy()V

    .line 22
    .line 23
    .line 24
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mIsShowScanDialog:Z

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

    .line 29
    .line 30
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->removeScanFileCallback(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mPlayEventListener:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$SimplePlayEventListener;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mPlayEventListener:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$SimplePlayEventListener;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, LJ4/p;->U()V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->initDriveModeRunnable:Ljava/lang/Runnable;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public onEvent(Lw6/a;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mView:Lt5/F$a;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/F$a;->q0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLongClickTidalButton()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->getOnlineSourceItemPosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ltz v0, :cond_6

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-virtual {v1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-ne v1, v0, :cond_5

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasTidalMusic()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_4

    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_4

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 46
    .line 47
    invoke-static {v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->getHiByLinkButtonState(Landroid/content/Context;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mContext:Landroid/content/Context;

    .line 55
    .line 56
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->TIDAL_SOURCE:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 69
    .line 70
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->isLogin(Landroid/content/Context;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_6

    .line 75
    .line 76
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->showEnsureLogoutDialog()V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_3
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->QOBUZ_SOURCE:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_6

    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 89
    .line 90
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->isLogin(Landroid/content/Context;)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_6

    .line 95
    .line 96
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->showEnsureLogoutDialog()V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_4
    :goto_0
    return-void

    .line 101
    :cond_5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    .line 102
    .line 103
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 104
    .line 105
    .line 106
    :cond_6
    :goto_1
    return-void
.end method

.method public onPause()V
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

.method public onPlayerErrorEvent(Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;->getErrorCode()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/16 v0, 0x201

    .line 6
    .line 7
    if-eq p1, v0, :cond_2

    .line 8
    .line 9
    const/16 v0, 0x204

    .line 10
    .line 11
    if-eq p1, v0, :cond_1

    .line 12
    .line 13
    const/16 v0, 0x205

    .line 14
    .line 15
    if-eq p1, v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const v1, 0x7f13051c

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const v1, 0x7f13051b

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const v1, 0x7f1301cb

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    :goto_0
    return-void
.end method

.method public onRecreateContentView()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mList_Fragments:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mLocalFragment:Landroidx/fragment/app/Fragment;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    check-cast v0, Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->G1()Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->getmList_Fragments()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->getmList_Fragments()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 44
    .line 45
    instance-of v2, v1, LM6/w1;

    .line 46
    .line 47
    if-eqz v2, :cond_1

    .line 48
    .line 49
    check-cast v1, LM6/w1;

    .line 50
    .line 51
    invoke-virtual {v1}, LM6/w1;->u1()V

    .line 52
    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mView:Lt5/F$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/F$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mList_Fragments:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mView:Lt5/F$a;

    .line 18
    .line 19
    invoke-interface {v0}, Lt5/F$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iput v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mCurrentItemPosition:I

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mList_Fragments:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_1

    .line 50
    .line 51
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mContext:Landroid/content/Context;

    .line 59
    .line 60
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_2

    .line 65
    .line 66
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->notifyShowCloseButton()V

    .line 67
    .line 68
    .line 69
    :cond_2
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->initExternalPlay()V

    .line 70
    .line 71
    .line 72
    invoke-static {}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->getInstance()Lcom/auraudio/music/tools/SaveInstanceStateObj;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->clear()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public onWindowFocusChange(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->updateUI()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public showOnlineMusicChange(Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->musicChannelDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, Landroid/app/Dialog;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 15
    .line 16
    const v2, 0x7f140159

    .line 17
    .line 18
    .line 19
    invoke-direct {v0, v1, v2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->musicChannelDialog:Landroid/app/Dialog;

    .line 23
    .line 24
    new-instance v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$DialogMenuOnClickListener;

    .line 25
    .line 26
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$DialogMenuOnClickListener;-><init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;Z)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 30
    .line 31
    const v2, 0x7f0d0250

    .line 32
    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-static {v1, v2, v3}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const v2, 0x7f0a0796

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Landroid/widget/TextView;

    .line 47
    .line 48
    const v3, 0x7f0a0797

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Landroid/widget/TextView;

    .line 56
    .line 57
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-eqz v4, :cond_1

    .line 62
    .line 63
    const v4, 0x7f1306ce

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(I)V

    .line 67
    .line 68
    .line 69
    const v4, 0x7f130559

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(I)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    iget-object v4, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 77
    .line 78
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsLoadDingFangContent(Landroid/content/Context;)Z

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    iget-object v5, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 83
    .line 84
    invoke-static {v5}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsLoadSonyHiresContent(Landroid/content/Context;)Z

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    if-eqz v4, :cond_4

    .line 89
    .line 90
    if-nez v5, :cond_2

    .line 91
    .line 92
    goto/16 :goto_1

    .line 93
    .line 94
    :cond_2
    const v4, 0x7f130315

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(I)V

    .line 98
    .line 99
    .line 100
    const v4, 0x7f130637

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(I)V

    .line 104
    .line 105
    .line 106
    :goto_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    const/4 v5, 0x1

    .line 111
    invoke-virtual {v4, v2, v5}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 112
    .line 113
    .line 114
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    invoke-virtual {v4, v3, v5}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 125
    .line 126
    .line 127
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->musicChannelDialog:Landroid/app/Dialog;

    .line 128
    .line 129
    invoke-virtual {v0, v5}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 130
    .line 131
    .line 132
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->musicChannelDialog:Landroid/app/Dialog;

    .line 133
    .line 134
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->musicChannelDialog:Landroid/app/Dialog;

    .line 138
    .line 139
    new-instance v2, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$10;

    .line 140
    .line 141
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$10;-><init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;Z)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v2}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 145
    .line 146
    .line 147
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 148
    .line 149
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    if-eqz p1, :cond_3

    .line 154
    .line 155
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->musicChannelDialog:Landroid/app/Dialog;

    .line 156
    .line 157
    new-instance v0, Lcom/auraudio/music/Presenter/V1;

    .line 158
    .line 159
    invoke-direct {v0, v1}, Lcom/auraudio/music/Presenter/V1;-><init>(Landroid/view/View;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setOnShowListener(Landroid/content/DialogInterface$OnShowListener;)V

    .line 163
    .line 164
    .line 165
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->musicChannelDialog:Landroid/app/Dialog;

    .line 166
    .line 167
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 168
    .line 169
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    const v1, 0x7f1304a3

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setTitle(Ljava/lang/CharSequence;)V

    .line 181
    .line 182
    .line 183
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->musicChannelDialog:Landroid/app/Dialog;

    .line 184
    .line 185
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 186
    .line 187
    .line 188
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->musicChannelDialog:Landroid/app/Dialog;

    .line 189
    .line 190
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    const/16 v0, 0x11

    .line 195
    .line 196
    invoke-virtual {p1, v0}, Landroid/view/Window;->setGravity(I)V

    .line 197
    .line 198
    .line 199
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 200
    .line 201
    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {p1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    int-to-double v2, v0

    .line 218
    const-wide v4, 0x3fe999999999999aL    # 0.8

    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    mul-double v2, v2, v4

    .line 224
    .line 225
    double-to-int v0, v2

    .line 226
    iput v0, v1, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 227
    .line 228
    invoke-virtual {p1, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 229
    .line 230
    .line 231
    return-void

    .line 232
    :cond_4
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->musicChannelDialog:Landroid/app/Dialog;

    .line 233
    .line 234
    if-eqz p1, :cond_5

    .line 235
    .line 236
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 237
    .line 238
    .line 239
    move-result p1

    .line 240
    if-eqz p1, :cond_5

    .line 241
    .line 242
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->musicChannelDialog:Landroid/app/Dialog;

    .line 243
    .line 244
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 245
    .line 246
    .line 247
    :cond_5
    return-void
.end method

.method public updataAlbumBackground(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mLocalFragment:Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mLocalFragment:Landroidx/fragment/app/Fragment;

    .line 14
    .line 15
    check-cast v0, Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->getBackgroundBitmap()Landroid/graphics/Bitmap;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->T1(Landroid/graphics/Bitmap;Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public updataBackground(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mView:Lt5/F$a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/F$a;->updataBackground(Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mView:Lt5/F$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/F$a;->E1()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
