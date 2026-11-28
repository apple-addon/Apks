.class public Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ValidFragment"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;
    }
.end annotation


# static fields
.field private static downloadSets:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/DownloadSet;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final TAG:Ljava/lang/String;

.field private cbAgree:Landroid/widget/CheckBox;

.field private dialog:LP6/A;

.field private downtime_tv:Landroid/widget/TextView;

.field private isloadingCompelete:Z

.field private mCategoryListViewAdapter:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;

.field private mRootView:Landroid/view/View;

.field private online_homepage_lv:Landroid/widget/ListView;

.field private online_homepage_rl:Landroid/widget/RelativeLayout;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 6
    const-string v0, "SonyHiResHomePage"

    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->TAG:Ljava/lang/String;

    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->isloadingCompelete:Z

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/DownloadSet;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    const-string v0, "SonyHiResHomePage"

    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->TAG:Ljava/lang/String;

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->isloadingCompelete:Z

    .line 4
    sput-object p1, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->downloadSets:Ljava/util/List;

    return-void
.end method

.method public static synthetic access$100()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->downloadSets:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->showHiFiVipTips(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->isBindMobile()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;)Landroid/widget/CheckBox;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->cbAgree:Landroid/widget/CheckBox;

    .line 2
    .line 3
    return-object p0
.end method

.method private initAdapter()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;-><init>(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->mCategoryListViewAdapter:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->online_homepage_lv:Landroid/widget/ListView;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->online_homepage_lv:Landroid/widget/ListView;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private initView(Landroid/view/View;)V
    .locals 5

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->online_homepage_lv:Landroid/widget/ListView;

    .line 11
    .line 12
    const v0, 0x7f0a0628

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->online_homepage_rl:Landroid/widget/RelativeLayout;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->online_homepage_lv:Landroid/widget/ListView;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->initAdapter()V

    .line 30
    .line 31
    .line 32
    const v0, 0x7f0a0508

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroid/widget/CheckBox;

    .line 40
    .line 41
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->cbAgree:Landroid/widget/CheckBox;

    .line 42
    .line 43
    const/4 v2, 0x1

    .line 44
    invoke-virtual {v0, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 45
    .line 46
    .line 47
    const v0, 0x7f0a097b

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Landroid/widget/TextView;

    .line 55
    .line 56
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iget-object v3, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->cbAgree:Landroid/widget/CheckBox;

    .line 61
    .line 62
    const v4, 0x7f0804c4

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v3, v4}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 66
    .line 67
    .line 68
    new-instance v0, Lcom/auraudio/music/dingfang/B;

    .line 69
    .line 70
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/B;-><init>(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-static {v0}, Lcom/auraudio/music/tools/VipTool;->getLang(Landroid/content/Context;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const/4 v3, 0x2

    .line 85
    new-array v3, v3, [Ljava/lang/Object;

    .line 86
    .line 87
    aput-object v0, v3, v1

    .line 88
    .line 89
    const-string v0, "HiFiVip"

    .line 90
    .line 91
    aput-object v0, v3, v2

    .line 92
    .line 93
    const-string v0, "http://track.auraudio.com/Manual/Find?l=%s&p=HiByMusic%s"

    .line 94
    .line 95
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/VipTool;->initTermsOfService(Landroid/widget/TextView;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method private isBindMobile()Z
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
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMobile()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    xor-int/lit8 v0, v0, 0x1

    .line 20
    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method private synthetic lambda$initView$0(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->cbAgree:Landroid/widget/CheckBox;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private synthetic lambda$showHiFiVipTips$1(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->dialog:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private showHiFiVipTips(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->dialog:LP6/A;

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
    new-instance v0, LP6/A;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const v2, 0x7f140154

    .line 19
    .line 20
    .line 21
    const/16 v3, 0x5e

    .line 22
    .line 23
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->dialog:LP6/A;

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->dialog:LP6/A;

    .line 33
    .line 34
    const v1, 0x7f0d00ca

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->dialog:LP6/A;

    .line 41
    .line 42
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 43
    .line 44
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const v2, 0x7f1306da

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->dialog:LP6/A;

    .line 59
    .line 60
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const v1, 0x7f0a092c

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Landroid/widget/TextView;

    .line 72
    .line 73
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->dialog:LP6/A;

    .line 77
    .line 78
    iget-object p1, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 79
    .line 80
    new-instance v0, Lcom/auraudio/music/dingfang/C;

    .line 81
    .line 82
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/C;-><init>(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->dialog:LP6/A;

    .line 89
    .line 90
    invoke-virtual {p1}, LP6/A;->show()V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method private updateUI(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/DownloadSet;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->mCategoryListViewAdapter:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;->access$000(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public static synthetic y1(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->lambda$showHiFiVipTips$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z1(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->lambda$initView$0(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .line 1
    const p3, 0x7f0d018a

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
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->mRootView:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->initView(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->downloadSets:Ljava/util/List;

    .line 15
    .line 16
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->updateUI(Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->mRootView:Landroid/view/View;

    .line 20
    .line 21
    return-object p1
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setData(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/DownloadSet;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->updateUI(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
