.class public Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/P;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$OnItemClickListener;
    }
.end annotation


# instance fields
.field loginDialog:LP6/N0;

.field private mActivity:Landroid/app/Activity;

.field private mBaiduManager:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;

.field private mDropBoxManager:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

.field private mPrivateCloudList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LH4/t;",
            ">;"
        }
    .end annotation
.end field

.field private mSmbDialog:LP6/K0;

.field private mSmbManger:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

.field private mView:Lt5/P$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$getView$0()V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;LH4/t;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->findAndToDLNA(LH4/t;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)Lt5/P$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mView:Lt5/P$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mDropBoxManager:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$showOneDriveLogoutDialog$10(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Landroid/content/Context;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$checkCloudpan189LoginOut$8(Landroid/content/Context;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private declared-synchronized checkBaiduLoginIn(Landroid/content/Context;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->loginDialog:LP6/N0;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 7
    .line 8
    .line 9
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :try_start_1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;->getLoginUrl(Landroid/content/Context;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, LP6/N0;

    .line 21
    .line 22
    new-instance v2, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$3;

    .line 23
    .line 24
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$3;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;Landroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    const v3, 0x7f140154

    .line 28
    .line 29
    .line 30
    invoke-direct {v1, p1, v0, v2, v3}, LP6/N0;-><init>(Landroid/content/Context;Ljava/lang/String;LP6/N0$a;I)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->loginDialog:LP6/N0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    .line 35
    :try_start_2
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_1
    move-exception p1

    .line 40
    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 41
    .line 42
    .line 43
    :goto_0
    monitor-exit p0

    .line 44
    return-void

    .line 45
    :goto_1
    monitor-exit p0

    .line 46
    throw p1
.end method

.method private declared-synchronized checkBaiduLoginOut(Landroid/content/Context;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, LP6/A;

    .line 3
    .line 4
    const v1, 0x7f140154

    .line 5
    .line 6
    .line 7
    const/16 v2, 0x60

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const v3, 0x7f130380

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, "?"

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 50
    .line 51
    new-instance v2, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$4;

    .line 52
    .line 53
    invoke-direct {v2, p0, p1, v0}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$4;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;Landroid/content/Context;LP6/A;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 60
    .line 61
    new-instance v1, Lcom/auraudio/music/Presenter/U2;

    .line 62
    .line 63
    invoke-direct {v1, v0}, Lcom/auraudio/music/Presenter/U2;-><init>(LP6/A;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, LP6/A;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    monitor-exit p0

    .line 73
    return-void

    .line 74
    :catchall_0
    move-exception p1

    .line 75
    monitor-exit p0

    .line 76
    throw p1
.end method

.method private declared-synchronized checkCloudpan189LoginOut(Landroid/content/Context;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, LP6/A;

    .line 3
    .line 4
    const v1, 0x7f140154

    .line 5
    .line 6
    .line 7
    const/16 v2, 0x60

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const v3, 0x7f130380

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, "?"

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 50
    .line 51
    new-instance v2, Lcom/auraudio/music/Presenter/a3;

    .line 52
    .line 53
    invoke-direct {v2, p1, v0}, Lcom/auraudio/music/Presenter/a3;-><init>(Landroid/content/Context;LP6/A;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 60
    .line 61
    new-instance v1, Lcom/auraudio/music/Presenter/b3;

    .line 62
    .line 63
    invoke-direct {v1, v0}, Lcom/auraudio/music/Presenter/b3;-><init>(LP6/A;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, LP6/A;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    monitor-exit p0

    .line 73
    return-void

    .line 74
    :catchall_0
    move-exception p1

    .line 75
    monitor-exit p0

    .line 76
    throw p1
.end method

.method private declared-synchronized checkDeleteDevice(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, LP6/A;

    .line 3
    .line 4
    const v1, 0x7f140154

    .line 5
    .line 6
    .line 7
    const/16 v2, 0x60

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const v2, 0x7f130260

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 33
    .line 34
    new-instance v2, Lcom/auraudio/music/Presenter/S2;

    .line 35
    .line 36
    invoke-direct {v2, p0, v0, p2, p1}, Lcom/auraudio/music/Presenter/S2;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;LP6/A;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Landroid/content/Context;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 43
    .line 44
    new-instance p2, Lcom/auraudio/music/Presenter/T2;

    .line 45
    .line 46
    invoke-direct {p2, v0}, Lcom/auraudio/music/Presenter/T2;-><init>(LP6/A;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, LP6/A;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    monitor-exit p0

    .line 56
    return-void

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    monitor-exit p0

    .line 59
    throw p1
.end method

.method private declared-synchronized checkDropBoxLoginIn(Landroid/content/Context;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->getLoginUrl()Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, LP6/N0;

    .line 7
    .line 8
    new-instance v2, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$6;

    .line 9
    .line 10
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$6;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    const v3, 0x7f140154

    .line 14
    .line 15
    .line 16
    invoke-direct {v1, p1, v0, v2, v3}, LP6/N0;-><init>(Landroid/content/Context;Ljava/lang/String;LP6/N0$a;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    monitor-exit p0

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    monitor-exit p0

    .line 26
    throw p1
.end method

.method private declared-synchronized checkDropBoxLoginOut(Landroid/content/Context;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, LP6/A;

    .line 3
    .line 4
    const v1, 0x7f140154

    .line 5
    .line 6
    .line 7
    const/16 v2, 0x60

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const v3, 0x7f130380

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, "?"

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 50
    .line 51
    new-instance v2, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$7;

    .line 52
    .line 53
    invoke-direct {v2, p0, p1, v0}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$7;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;Landroid/content/Context;LP6/A;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 60
    .line 61
    new-instance v1, Lcom/auraudio/music/Presenter/V2;

    .line 62
    .line 63
    invoke-direct {v1, v0}, Lcom/auraudio/music/Presenter/V2;-><init>(LP6/A;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, LP6/A;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    monitor-exit p0

    .line 73
    return-void

    .line 74
    :catchall_0
    move-exception p1

    .line 75
    monitor-exit p0

    .line 76
    throw p1
.end method

.method private checkLanSmbAdd(Landroid/content/Context;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mSmbDialog:LP6/K0;

    invoke-virtual {p1}, LP6/K0;->T()V

    return-void
.end method

.method private checkLanSmbAdd(Landroid/content/Context;Lcom/hiby/music/sdk/net/smb/SmbDevice;LP6/K0$e;)V
    .locals 0

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mSmbDialog:LP6/K0;

    invoke-virtual {p1, p2, p3}, LP6/K0;->U(Lcom/hiby/music/sdk/net/smb/SmbDevice;LP6/K0$e;)V

    return-void
.end method

.method private declared-synchronized checkWebdavLoginOut(Landroid/content/Context;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, LP6/A;

    .line 3
    .line 4
    const v1, 0x7f140154

    .line 5
    .line 6
    .line 7
    const/16 v2, 0x60

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const v3, 0x7f130380

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, "?"

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 50
    .line 51
    new-instance v2, Lcom/auraudio/music/Presenter/W2;

    .line 52
    .line 53
    invoke-direct {v2, p1, v0}, Lcom/auraudio/music/Presenter/W2;-><init>(Landroid/content/Context;LP6/A;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 60
    .line 61
    new-instance v1, Lcom/auraudio/music/Presenter/X2;

    .line 62
    .line 63
    invoke-direct {v1, v0}, Lcom/auraudio/music/Presenter/X2;-><init>(LP6/A;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, LP6/A;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    monitor-exit p0

    .line 73
    return-void

    .line 74
    :catchall_0
    move-exception p1

    .line 75
    monitor-exit p0

    .line 76
    throw p1
.end method

.method public static synthetic d(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$showOneDrive2LogoutDialog$12(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$checkWebdavLoginOut$7(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;LH4/t;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$onItemLongClick$2(LH4/t;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private findAndToDLNA(LH4/t;)Z
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->getDlnaDevices()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const/4 v4, -0x1

    .line 20
    if-eqz v3, :cond_3

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;

    .line 27
    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    if-nez p1, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    iget-object v5, p1, LH4/t;->a:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v3, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    const/4 v2, -0x1

    .line 50
    :goto_1
    if-eq v4, v2, :cond_4

    .line 51
    .line 52
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->createRootPath(I)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 57
    .line 58
    .line 59
    new-instance p1, Landroid/content/Intent;

    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 62
    .line 63
    const-class v1, Lcom/auraudio/music/Activity/Activity3/DlnaActivity;

    .line 64
    .line 65
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 69
    .line 70
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 71
    .line 72
    .line 73
    const/4 p1, 0x1

    .line 74
    return p1

    .line 75
    :cond_4
    return v1
.end method

.method public static synthetic g(LP6/A;Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$OnItemClickListener;Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$showOptionMenu$16(LP6/A;Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$OnItemClickListener;Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic h(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$showBaiduSpeedTip$3(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$checkCloudpan189LoginOut$9(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private initBaiduData()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mBaiduManager:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;

    .line 6
    .line 7
    return-void
.end method

.method private initDropBoxData()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mDropBoxManager:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

    .line 6
    .line 7
    return-void
.end method

.method private initListData()V
    .locals 8

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasJellyfin()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 16
    .line 17
    new-instance v2, LH4/t;

    .line 18
    .line 19
    const/16 v3, 0xe

    .line 20
    .line 21
    invoke-direct {v2, v3, v1}, LH4/t;-><init>(ILjava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasEmby()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 34
    .line 35
    new-instance v2, LH4/t;

    .line 36
    .line 37
    const/16 v3, 0xd

    .line 38
    .line 39
    invoke-direct {v2, v3, v1}, LH4/t;-><init>(ILjava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasSubsonic()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 52
    .line 53
    new-instance v2, LH4/t;

    .line 54
    .line 55
    const/16 v3, 0xb

    .line 56
    .line 57
    invoke-direct {v2, v3, v1}, LH4/t;-><init>(ILjava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasSubsonic()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 70
    .line 71
    new-instance v2, LH4/t;

    .line 72
    .line 73
    const/16 v3, 0xc

    .line 74
    .line 75
    invoke-direct {v2, v3, v1}, LH4/t;-><init>(ILjava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    :cond_3
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasWebDav()Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_4

    .line 86
    .line 87
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 88
    .line 89
    new-instance v2, LH4/t;

    .line 90
    .line 91
    const/16 v3, 0x9

    .line 92
    .line 93
    invoke-direct {v2, v3, v1}, LH4/t;-><init>(ILjava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    :cond_4
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasCloud189()Z

    .line 100
    .line 101
    .line 102
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasBaiduYun()Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_5

    .line 107
    .line 108
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 109
    .line 110
    new-instance v2, LH4/t;

    .line 111
    .line 112
    const/4 v3, 0x0

    .line 113
    invoke-direct {v2, v3, v1}, LH4/t;-><init>(ILjava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    :cond_5
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasOneDrive()Z

    .line 120
    .line 121
    .line 122
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasOneDrive()Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_6

    .line 127
    .line 128
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 129
    .line 130
    new-instance v2, LH4/t;

    .line 131
    .line 132
    const/16 v3, 0xa

    .line 133
    .line 134
    invoke-direct {v2, v3, v1}, LH4/t;-><init>(ILjava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    :cond_6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 141
    .line 142
    new-instance v2, LH4/t;

    .line 143
    .line 144
    const/4 v3, 0x2

    .line 145
    invoke-direct {v2, v3, v1}, LH4/t;-><init>(ILjava/lang/String;)V

    .line 146
    .line 147
    .line 148
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 152
    .line 153
    new-instance v2, LH4/t;

    .line 154
    .line 155
    const/16 v4, 0x10

    .line 156
    .line 157
    invoke-direct {v2, v4, v1}, LH4/t;-><init>(ILjava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 168
    .line 169
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;->migrateSmbDevicesToItems(Landroid/content/Context;)V

    .line 170
    .line 171
    .line 172
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 177
    .line 178
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;->getServerItems(Landroid/content/Context;)Ljava/util/List;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    :cond_7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-eqz v2, :cond_9

    .line 191
    .line 192
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 197
    .line 198
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->getType()I

    .line 199
    .line 200
    .line 201
    move-result v4

    .line 202
    const/4 v5, 0x1

    .line 203
    if-ne v5, v4, :cond_8

    .line 204
    .line 205
    new-instance v4, LH4/t;

    .line 206
    .line 207
    const/4 v5, 0x6

    .line 208
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->getName()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    invoke-direct {v4, v5, v6}, LH4/t;-><init>(ILjava/lang/String;)V

    .line 213
    .line 214
    .line 215
    new-instance v5, Lcom/google/gson/Gson;

    .line 216
    .line 217
    invoke-direct {v5}, Lcom/google/gson/Gson;-><init>()V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->getTarget()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v6

    .line 224
    const-class v7, Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 225
    .line 226
    invoke-virtual {v5, v6, v7}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v5

    .line 230
    check-cast v5, Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 231
    .line 232
    invoke-virtual {v4, v5}, LH4/t;->d(Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v4, v2}, LH4/t;->c(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V

    .line 236
    .line 237
    .line 238
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 239
    .line 240
    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    goto :goto_0

    .line 244
    :cond_8
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->getType()I

    .line 245
    .line 246
    .line 247
    move-result v4

    .line 248
    if-ne v3, v4, :cond_7

    .line 249
    .line 250
    new-instance v4, LH4/t;

    .line 251
    .line 252
    const/4 v5, 0x5

    .line 253
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->getName()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    invoke-direct {v4, v5, v6}, LH4/t;-><init>(ILjava/lang/String;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v4, v2}, LH4/t;->c(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V

    .line 261
    .line 262
    .line 263
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 264
    .line 265
    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    goto :goto_0

    .line 269
    :cond_9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 270
    .line 271
    new-instance v2, LH4/t;

    .line 272
    .line 273
    const/4 v3, 0x3

    .line 274
    invoke-direct {v2, v3, v1}, LH4/t;-><init>(ILjava/lang/String;)V

    .line 275
    .line 276
    .line 277
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mView:Lt5/P$a;

    .line 281
    .line 282
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 283
    .line 284
    invoke-interface {v0, v1}, Lt5/P$a;->f(Ljava/util/List;)V

    .line 285
    .line 286
    .line 287
    return-void
.end method

.method private initSmbData()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mSmbManger:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 6
    .line 7
    new-instance v0, LP6/K0;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    invoke-direct {v0, v1}, LP6/K0;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mSmbDialog:LP6/K0;

    .line 15
    .line 16
    return-void
.end method

.method public static synthetic j(Landroid/content/Context;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$checkWebdavLoginOut$6(Landroid/content/Context;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$checkBaiduLoginOut$5(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$checkDeleteDevice$15(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$checkBaiduLoginOut$5(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$checkCloudpan189LoginOut$8(Landroid/content/Context;LP6/A;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->logout()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    const v0, 0x7f130382

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p0, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private static synthetic lambda$checkCloudpan189LoginOut$9(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$checkDeleteDevice$14(LP6/A;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Landroid/content/Context;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->getType()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    const/4 p4, 0x1

    .line 9
    if-ne p1, p4, :cond_1

    .line 10
    .line 11
    new-instance p1, Lcom/google/gson/Gson;

    .line 12
    .line 13
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->getTarget()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    const-class p4, Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 21
    .line 22
    invoke-virtual {p1, p2, p4}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 27
    .line 28
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 29
    .line 30
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->deleteSmbDevice(Landroid/content/Context;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const p2, 0x7f1301ec

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {p3, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const p2, 0x7f1301e8

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {p3, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->getType()I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    const/4 p4, 0x2

    .line 71
    if-ne p1, p4, :cond_2

    .line 72
    .line 73
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1, p3, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;->deleteServerItem(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V

    .line 78
    .line 79
    .line 80
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->updateData()V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method private static synthetic lambda$checkDeleteDevice$15(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$checkDropBoxLoginOut$13(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$checkWebdavLoginOut$6(Landroid/content/Context;LP6/A;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->logout()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    const v0, 0x7f130382

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p0, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private static synthetic lambda$checkWebdavLoginOut$7(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getView$0()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/L2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/L2;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$onItemLongClick$1(Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V
    .locals 1

    .line 1
    if-nez p4, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p4, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 5
    .line 6
    const v0, 0x7f1301a4

    .line 7
    .line 8
    .line 9
    invoke-virtual {p4, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p4

    .line 13
    invoke-virtual {p4, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p4

    .line 17
    if-eqz p4, :cond_2

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/hiby/music/sdk/net/smb/SmbDevice;->isShowDialog()Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_1

    .line 24
    .line 25
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mSmbDialog:LP6/K0;

    .line 26
    .line 27
    invoke-virtual {p2, p1}, LP6/K0;->V(Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mSmbDialog:LP6/K0;

    .line 32
    .line 33
    invoke-virtual {p2, p1}, LP6/K0;->u(Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    iget-object p4, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 38
    .line 39
    const v0, 0x7f13024b

    .line 40
    .line 41
    .line 42
    invoke-virtual {p4, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p4

    .line 46
    invoke-virtual {p4, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p4

    .line 50
    if-eqz p4, :cond_3

    .line 51
    .line 52
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 53
    .line 54
    new-instance p3, Lcom/auraudio/music/Presenter/d3;

    .line 55
    .line 56
    invoke-direct {p3, p0}, Lcom/auraudio/music/Presenter/d3;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)V

    .line 57
    .line 58
    .line 59
    invoke-direct {p0, p2, p1, p3}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->checkLanSmbAdd(Landroid/content/Context;Lcom/hiby/music/sdk/net/smb/SmbDevice;LP6/K0$e;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 64
    .line 65
    const p4, 0x7f1301de

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_4

    .line 77
    .line 78
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 79
    .line 80
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->checkDeleteDevice(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V

    .line 81
    .line 82
    .line 83
    :cond_4
    :goto_0
    return-void
.end method

.method private synthetic lambda$onItemLongClick$2(LH4/t;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V
    .locals 1

    .line 1
    if-nez p4, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p4, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 5
    .line 6
    const v0, 0x7f1301a4

    .line 7
    .line 8
    .line 9
    invoke-virtual {p4, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p4

    .line 13
    invoke-virtual {p4, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p4

    .line 17
    if-eqz p4, :cond_1

    .line 18
    .line 19
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->toDLNA(LH4/t;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 24
    .line 25
    const p4, 0x7f1301de

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 39
    .line 40
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->checkDeleteDevice(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    :goto_0
    return-void
.end method

.method private synthetic lambda$showBaiduSpeedTip$3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->checkBaiduLoginIn(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static synthetic lambda$showBaiduSpeedTip$4(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$showOneDrive2LogoutDialog$11(LP6/A;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->logout()V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 5
    .line 6
    const v0, 0x7f130382

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private static synthetic lambda$showOneDrive2LogoutDialog$12(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showOneDriveLogoutDialog$10(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$16(LP6/A;Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$OnItemClickListener;Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-interface {p2, p6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/lang/String;

    .line 11
    .line 12
    invoke-interface {p1, p0, p3}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$OnItemClickListener;->onItemClick(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public static synthetic m(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$showBaiduSpeedTip$4(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$onItemLongClick$1(Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V

    return-void
.end method

.method public static synthetic o(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$showOneDrive2LogoutDialog$11(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic p(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$checkDropBoxLoginOut$13(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic q(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;LP6/A;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Landroid/content/Context;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->lambda$checkDeleteDevice$14(LP6/A;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Landroid/content/Context;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private showBaiduSpeedTip(Landroid/content/Context;)V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x60

    .line 7
    .line 8
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    const v2, 0x7f1306da

    .line 18
    .line 19
    .line 20
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Landroid/widget/TextView;

    .line 28
    .line 29
    invoke-direct {v1, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    const v2, 0x7f1300b4

    .line 33
    .line 34
    .line 35
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    const/high16 v2, 0x41200000    # 10.0f

    .line 43
    .line 44
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    invoke-virtual {v1, p1, p1, p1, p1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 49
    .line 50
    .line 51
    const/4 p1, 0x0

    .line 52
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 53
    .line 54
    .line 55
    const/high16 p1, 0x41700000    # 15.0f

    .line 56
    .line 57
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 58
    .line 59
    .line 60
    const p1, -0x777778

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 67
    .line 68
    .line 69
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 70
    .line 71
    new-instance v1, Lcom/auraudio/music/Presenter/O2;

    .line 72
    .line 73
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Presenter/O2;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;LP6/A;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 77
    .line 78
    .line 79
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 80
    .line 81
    new-instance v1, Lcom/auraudio/music/Presenter/P2;

    .line 82
    .line 83
    invoke-direct {v1, v0}, Lcom/auraudio/music/Presenter/P2;-><init>(LP6/A;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, LP6/A;->show()V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method private declared-synchronized showOneDrive2LogoutDialog(Landroid/content/Context;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, LP6/A;

    .line 3
    .line 4
    const v1, 0x7f140154

    .line 5
    .line 6
    .line 7
    const/16 v2, 0x60

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const v2, 0x7f130380

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p1, "?"

    .line 36
    .line 37
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 45
    .line 46
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 50
    .line 51
    new-instance v1, Lcom/auraudio/music/Presenter/Y2;

    .line 52
    .line 53
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Presenter/Y2;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;LP6/A;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 60
    .line 61
    new-instance v1, Lcom/auraudio/music/Presenter/Z2;

    .line 62
    .line 63
    invoke-direct {v1, v0}, Lcom/auraudio/music/Presenter/Z2;-><init>(LP6/A;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, LP6/A;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    monitor-exit p0

    .line 73
    return-void

    .line 74
    :catchall_0
    move-exception p1

    .line 75
    monitor-exit p0

    .line 76
    throw p1
.end method

.method private declared-synchronized showOneDriveLogoutDialog(Landroid/content/Context;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, LP6/A;

    .line 3
    .line 4
    const v1, 0x7f140154

    .line 5
    .line 6
    .line 7
    const/16 v2, 0x60

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const v2, 0x7f130380

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p1, "?"

    .line 36
    .line 37
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 45
    .line 46
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 50
    .line 51
    new-instance v1, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$5;

    .line 52
    .line 53
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$5;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;LP6/A;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 60
    .line 61
    new-instance v1, Lcom/auraudio/music/Presenter/c3;

    .line 62
    .line 63
    invoke-direct {v1, v0}, Lcom/auraudio/music/Presenter/c3;-><init>(LP6/A;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, LP6/A;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    monitor-exit p0

    .line 73
    return-void

    .line 74
    :catchall_0
    move-exception p1

    .line 75
    monitor-exit p0

    .line 76
    throw p1
.end method

.method public static showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$OnItemClickListener;)V
    .locals 6

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f14016a

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x62

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const v2, 0x7f0d00e5

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v2}, LP6/A;->m(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 22
    .line 23
    .line 24
    new-instance v2, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    const v3, 0x7f1301a4

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->getType()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-ne v3, v1, :cond_0

    .line 44
    .line 45
    const v3, 0x7f13024b

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    :cond_0
    const v3, 0x7f1301de

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    const v4, 0x7f0a0258

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    check-cast v3, Landroid/widget/ListView;

    .line 77
    .line 78
    iget-object v4, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->getName()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 85
    .line 86
    .line 87
    new-instance v4, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 88
    .line 89
    const/4 v5, 0x0

    .line 90
    invoke-direct {v4, p0, v2, v5, v1}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3, v4}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 94
    .line 95
    .line 96
    new-instance p0, Lcom/auraudio/music/Presenter/R2;

    .line 97
    .line 98
    invoke-direct {p0, v0, p2, v2, p1}, Lcom/auraudio/music/Presenter/R2;-><init>(LP6/A;Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$OnItemClickListener;Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v3, p0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0}, LP6/A;->show()V

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method private toDLNA(LH4/t;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->findAndToDLNA(LH4/t;)Z

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-array v2, v1, [Z

    .line 11
    .line 12
    aput-boolean v0, v2, v0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 15
    .line 16
    instance-of v3, v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 17
    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 21
    .line 22
    const-string v3, ""

    .line 23
    .line 24
    invoke-virtual {v0, v3, v1}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 25
    .line 26
    .line 27
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$2;

    .line 32
    .line 33
    invoke-direct {v1, p0, v2, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$2;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;[ZLH4/t;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->search(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public dismissDialog()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mSmbDialog:LP6/K0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LP6/K0;->y()LP6/A;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public getView(Lt5/P$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mView:Lt5/P$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->initBaiduData()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->initDropBoxData()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->initSmbData()V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->initListData()V

    .line 15
    .line 16
    .line 17
    new-instance p1, Lcom/auraudio/music/Presenter/Q2;

    .line 18
    .line 19
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/Q2;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->setOnSmbDevicesChangedListener(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$OnSmbDevicesChangedListener;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mSmbDialog:LP6/K0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LP6/K0;->y()LP6/A;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->setOnSmbDevicesChangedListener(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$OnSmbDevicesChangedListener;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$1;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$1;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public onItemClick(Landroid/view/View;I)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz p1, :cond_a

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-le p1, p2, :cond_a

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, LH4/t;

    .line 18
    .line 19
    iget p2, p1, LH4/t;->b:I

    .line 20
    .line 21
    const-string v0, "type_smb_plugin_smbj_rpc"

    .line 22
    .line 23
    packed-switch p2, :pswitch_data_0

    .line 24
    .line 25
    .line 26
    :pswitch_0
    goto/16 :goto_0

    .line 27
    .line 28
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mView:Lt5/P$a;

    .line 29
    .line 30
    const/4 p2, 0x2

    .line 31
    invoke-interface {p1, p2}, Lt5/P$a;->T0(I)V

    .line 32
    .line 33
    .line 34
    goto/16 :goto_0

    .line 35
    .line 36
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mView:Lt5/P$a;

    .line 37
    .line 38
    invoke-interface {p1}, Lt5/P$a;->W0()V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_0

    .line 42
    .line 43
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mView:Lt5/P$a;

    .line 44
    .line 45
    invoke-interface {p1}, Lt5/P$a;->h1()V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_0

    .line 49
    .line 50
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mView:Lt5/P$a;

    .line 51
    .line 52
    invoke-interface {p1}, Lt5/P$a;->J0()V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_0

    .line 56
    .line 57
    :pswitch_5
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mView:Lt5/P$a;

    .line 58
    .line 59
    const-string p2, "Navidrome"

    .line 60
    .line 61
    invoke-interface {p1, p2}, Lt5/P$a;->a1(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_0

    .line 65
    .line 66
    :pswitch_6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mView:Lt5/P$a;

    .line 67
    .line 68
    const-string p2, "Subsonic"

    .line 69
    .line 70
    invoke-interface {p1, p2}, Lt5/P$a;->a1(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    goto/16 :goto_0

    .line 74
    .line 75
    :pswitch_7
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 76
    .line 77
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-nez p1, :cond_0

    .line 82
    .line 83
    return-void

    .line 84
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mView:Lt5/P$a;

    .line 85
    .line 86
    invoke-interface {p1}, Lt5/P$a;->i0()V

    .line 87
    .line 88
    .line 89
    goto/16 :goto_0

    .line 90
    .line 91
    :pswitch_8
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mView:Lt5/P$a;

    .line 92
    .line 93
    invoke-interface {p1}, Lt5/P$a;->g1()V

    .line 94
    .line 95
    .line 96
    goto/16 :goto_0

    .line 97
    .line 98
    :pswitch_9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 99
    .line 100
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-nez p1, :cond_1

    .line 105
    .line 106
    return-void

    .line 107
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mView:Lt5/P$a;

    .line 108
    .line 109
    invoke-interface {p1}, Lt5/P$a;->w0()V

    .line 110
    .line 111
    .line 112
    goto/16 :goto_0

    .line 113
    .line 114
    :pswitch_a
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 115
    .line 116
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-nez p1, :cond_2

    .line 121
    .line 122
    return-void

    .line 123
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mView:Lt5/P$a;

    .line 124
    .line 125
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 126
    .line 127
    const v0, 0x7f13036d

    .line 128
    .line 129
    .line 130
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    invoke-interface {p1, p2}, Lt5/P$a;->Q0(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    goto/16 :goto_0

    .line 138
    .line 139
    :pswitch_b
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 140
    .line 141
    invoke-static {p2}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 142
    .line 143
    .line 144
    move-result p2

    .line 145
    if-nez p2, :cond_3

    .line 146
    .line 147
    return-void

    .line 148
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 149
    .line 150
    .line 151
    move-result-object p2

    .line 152
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-virtual {p2, v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->savePluginTypeInSP(Landroid/content/Context;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1}, LH4/t;->b()Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    if-eqz p1, :cond_a

    .line 164
    .line 165
    invoke-virtual {p1}, Lcom/hiby/music/sdk/net/smb/SmbDevice;->isShowDialog()Z

    .line 166
    .line 167
    .line 168
    move-result p2

    .line 169
    if-eqz p2, :cond_4

    .line 170
    .line 171
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mSmbDialog:LP6/K0;

    .line 172
    .line 173
    invoke-virtual {p2, p1}, LP6/K0;->V(Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    .line 174
    .line 175
    .line 176
    goto :goto_0

    .line 177
    :cond_4
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mSmbDialog:LP6/K0;

    .line 178
    .line 179
    invoke-virtual {p2, p1}, LP6/K0;->u(Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    .line 180
    .line 181
    .line 182
    goto :goto_0

    .line 183
    :pswitch_c
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 184
    .line 185
    invoke-static {p2}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 186
    .line 187
    .line 188
    move-result p2

    .line 189
    if-nez p2, :cond_5

    .line 190
    .line 191
    return-void

    .line 192
    :cond_5
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->toDLNA(LH4/t;)V

    .line 193
    .line 194
    .line 195
    goto :goto_0

    .line 196
    :pswitch_d
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 201
    .line 202
    .line 203
    move-result-object p2

    .line 204
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->savePluginTypeInSP(Landroid/content/Context;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 208
    .line 209
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->checkLanSmbAdd(Landroid/content/Context;)V

    .line 210
    .line 211
    .line 212
    goto :goto_0

    .line 213
    :pswitch_e
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mView:Lt5/P$a;

    .line 214
    .line 215
    const/4 p2, 0x1

    .line 216
    invoke-interface {p1, p2}, Lt5/P$a;->T0(I)V

    .line 217
    .line 218
    .line 219
    goto :goto_0

    .line 220
    :pswitch_f
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 221
    .line 222
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    if-nez p1, :cond_6

    .line 227
    .line 228
    return-void

    .line 229
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mDropBoxManager:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

    .line 230
    .line 231
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->checkIsLogin()Z

    .line 232
    .line 233
    .line 234
    move-result p1

    .line 235
    if-eqz p1, :cond_7

    .line 236
    .line 237
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mView:Lt5/P$a;

    .line 238
    .line 239
    invoke-interface {p1}, Lt5/P$a;->M0()V

    .line 240
    .line 241
    .line 242
    goto :goto_0

    .line 243
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 244
    .line 245
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->checkDropBoxLoginIn(Landroid/content/Context;)V

    .line 246
    .line 247
    .line 248
    goto :goto_0

    .line 249
    :pswitch_10
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 250
    .line 251
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 252
    .line 253
    .line 254
    move-result p1

    .line 255
    if-nez p1, :cond_8

    .line 256
    .line 257
    return-void

    .line 258
    :cond_8
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 259
    .line 260
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;->checkIsLogin(Landroid/content/Context;)Z

    .line 261
    .line 262
    .line 263
    move-result p1

    .line 264
    if-eqz p1, :cond_9

    .line 265
    .line 266
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mView:Lt5/P$a;

    .line 267
    .line 268
    invoke-interface {p1}, Lt5/P$a;->U0()V

    .line 269
    .line 270
    .line 271
    goto :goto_0

    .line 272
    :cond_9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 273
    .line 274
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->showBaiduSpeedTip(Landroid/content/Context;)V

    .line 275
    .line 276
    .line 277
    :cond_a
    :goto_0
    return-void

    .line 278
    nop

    .line 279
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public onItemLongClick(Landroid/view/View;I)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz p1, :cond_c

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-le p1, p2, :cond_c

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mPrivateCloudList:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, LH4/t;

    .line 18
    .line 19
    iget p2, p1, LH4/t;->b:I

    .line 20
    .line 21
    if-eqz p2, :cond_a

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    if-eq p2, v0, :cond_8

    .line 25
    .line 26
    const/4 v0, 0x5

    .line 27
    if-eq p2, v0, :cond_7

    .line 28
    .line 29
    const/4 v0, 0x6

    .line 30
    if-eq p2, v0, :cond_5

    .line 31
    .line 32
    const/4 p1, 0x7

    .line 33
    if-eq p2, p1, :cond_4

    .line 34
    .line 35
    const/16 p1, 0x8

    .line 36
    .line 37
    if-eq p2, p1, :cond_2

    .line 38
    .line 39
    const/16 p1, 0xa

    .line 40
    .line 41
    if-eq p2, p1, :cond_0

    .line 42
    .line 43
    goto/16 :goto_0

    .line 44
    .line 45
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 46
    .line 47
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-nez p1, :cond_1

    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 55
    .line 56
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->checkIsLogin(Landroid/content/Context;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_c

    .line 61
    .line 62
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 63
    .line 64
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->showOneDrive2LogoutDialog(Landroid/content/Context;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 69
    .line 70
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_3

    .line 75
    .line 76
    return-void

    .line 77
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->checkIsLogin()Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_c

    .line 82
    .line 83
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 84
    .line 85
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->checkCloudpan189LoginOut(Landroid/content/Context;)V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 90
    .line 91
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_5
    invoke-virtual {p1}, LH4/t;->b()Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    if-nez p2, :cond_6

    .line 100
    .line 101
    return-void

    .line 102
    :cond_6
    invoke-virtual {p1}, LH4/t;->a()Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 107
    .line 108
    new-instance v1, Lcom/auraudio/music/Presenter/M2;

    .line 109
    .line 110
    invoke-direct {v1, p0, p2, p1}, Lcom/auraudio/music/Presenter/M2;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v0, p1, v1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$OnItemClickListener;)V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_7
    invoke-virtual {p1}, LH4/t;->a()Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 122
    .line 123
    new-instance v1, Lcom/auraudio/music/Presenter/N2;

    .line 124
    .line 125
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/Presenter/N2;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;LH4/t;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V

    .line 126
    .line 127
    .line 128
    invoke-static {v0, p2, v1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter$OnItemClickListener;)V

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_8
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 133
    .line 134
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    if-nez p1, :cond_9

    .line 139
    .line 140
    return-void

    .line 141
    :cond_9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mDropBoxManager:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

    .line 142
    .line 143
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->checkIsLogin()Z

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    if-eqz p1, :cond_c

    .line 148
    .line 149
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 150
    .line 151
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->checkDropBoxLoginOut(Landroid/content/Context;)V

    .line 152
    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_a
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 156
    .line 157
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    if-nez p1, :cond_b

    .line 162
    .line 163
    return-void

    .line 164
    :cond_b
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 165
    .line 166
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;->checkIsLogin(Landroid/content/Context;)Z

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    if-eqz p1, :cond_c

    .line 171
    .line 172
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 173
    .line 174
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->checkBaiduLoginOut(Landroid/content/Context;)V

    .line 175
    .line 176
    .line 177
    :cond_c
    :goto_0
    return-void
.end method

.method public updateData()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->initListData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
