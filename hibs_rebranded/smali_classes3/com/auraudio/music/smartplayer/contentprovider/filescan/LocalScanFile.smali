.class public Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnScanListener;,
        Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnFilesPermissionListener;
    }
.end annotation


# static fields
.field private static final CURRENTPATH:Ljava/lang/String; = "currentPath"

.field public static final KEY_IS_USE_PARALLEL_SCAN:Ljava/lang/String; = "is_use_parallel_scan"

.field private static final REQUEST_CODE:I = 0x400

.field private static final mRootPath:Ljava/lang/String; = "/storage"


# instance fields
.field private mActivity:Landroid/app/Activity;

.field private mContext:Landroid/content/Context;

.field private mParallelScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

.field private mPathsFromRoot:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation
.end field

.field private mRxPermissions:Lp9/b;

.field private mScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

.field private onFilesPermissionListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnFilesPermissionListener;

.field private onScanListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnScanListener;

.field private useParallelScan:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->syncScanConfig()V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 12
    .line 13
    invoke-direct {p1, v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 17
    .line 18
    new-instance p1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 21
    .line 22
    invoke-direct {p1, v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;-><init>(Landroid/content/Context;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mParallelScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 26
    .line 27
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->lambda$doStart$0(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;Z)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->showPersionDialog(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->requestPermissions(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnFilesPermissionListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->onFilesPermissionListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnFilesPermissionListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->showToast()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnScanListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->onScanListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnScanListener;

    .line 2
    .line 3
    return-object p0
.end method

.method private doStart(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;Z)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/a;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/a;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;Z)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private synthetic lambda$doStart$0(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;Z)V
    .locals 1

    .line 1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;->onStartReady()V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/auraudio/music/smartplayer/event/OnScanningEvent;

    .line 5
    .line 6
    const-string v0, "..."

    .line 7
    .line 8
    invoke-direct {p1, v0}, Lcom/auraudio/music/smartplayer/event/OnScanningEvent;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$5;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$5;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Lcom/auraudio/music/smartplayer/event/OnScanningEvent;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->syncScanConfig()V

    .line 17
    .line 18
    .line 19
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->useParallelScan:Z

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mParallelScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 24
    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1, v0, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->scan(Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;Z)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1, v0, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->scan(Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;Z)V

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    return-void
.end method

.method private requestPermissions(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;)V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    new-instance p1, Landroid/content/Intent;

    .line 8
    .line 9
    const-string v0, "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION"

    .line 10
    .line 11
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v1, "package:"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mActivity:Landroid/app/Activity;

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mActivity:Landroid/app/Activity;

    .line 45
    .line 46
    const/16 v1, 0x400

    .line 47
    .line 48
    invoke-virtual {v0, p1, v1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mRxPermissions:Lp9/b;

    .line 53
    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->onFilesPermissionListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnFilesPermissionListener;

    .line 57
    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnFilesPermissionListener;->onRequestFilesPermissionBefore()V

    .line 61
    .line 62
    .line 63
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mRxPermissions:Lp9/b;

    .line 64
    .line 65
    const-string v1, "android.permission.READ_EXTERNAL_STORAGE"

    .line 66
    .line 67
    const-string v2, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 68
    .line 69
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v0, v1}, Lp9/b;->n([Ljava/lang/String;)Lja/B;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    new-instance v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$4;

    .line 78
    .line 79
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$4;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_2
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;->onEnable()V

    .line 87
    .line 88
    .line 89
    :goto_0
    return-void
.end method

.method private showPersionDialog(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;)V
    .locals 6

    .line 1
    new-instance v0, Landroid/app/Dialog;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mActivity:Landroid/app/Activity;

    .line 13
    .line 14
    sget v2, Lcom/auraudio/music/smartplayer/R$layout;->dialog_comman_permssiton:I

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-static {v1, v2, v3}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    sget v2, Lcom/auraudio/music/smartplayer/R$id;->title:I

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Landroid/widget/TextView;

    .line 31
    .line 32
    sget v3, Lcom/auraudio/music/smartplayer/R$id;->btn_ensure:I

    .line 33
    .line 34
    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Landroid/widget/TextView;

    .line 39
    .line 40
    sget v4, Lcom/auraudio/music/smartplayer/R$id;->message:I

    .line 41
    .line 42
    invoke-virtual {v1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    check-cast v4, Landroid/widget/TextView;

    .line 47
    .line 48
    sget v5, Lcom/auraudio/music/smartplayer/R$id;->checkbox_per:I

    .line 49
    .line 50
    invoke-virtual {v1, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Landroid/widget/CheckBox;

    .line 55
    .line 56
    sget v5, Lcom/auraudio/music/smartplayer/R$string;->tips:I

    .line 57
    .line 58
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(I)V

    .line 59
    .line 60
    .line 61
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->ensure:I

    .line 62
    .line 63
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(I)V

    .line 64
    .line 65
    .line 66
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->perssion_requrest_message:I

    .line 67
    .line 68
    invoke-virtual {v4, v2}, Landroid/widget/TextView;->setText(I)V

    .line 69
    .line 70
    .line 71
    new-instance v2, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$2;

    .line 72
    .line 73
    invoke-direct {v2, p0, p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$2;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;Landroid/app/Dialog;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v3, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 77
    .line 78
    .line 79
    new-instance p1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$3;

    .line 80
    .line 81
    invoke-direct {p1, p0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$3;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Landroid/widget/CheckBox;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, p1}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method private showToast()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->pession_error:I

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private syncScanConfig()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->useParallelScan:Z

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v2, "is_use_parallel_scan"

    .line 14
    .line 15
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 16
    .line 17
    invoke-virtual {v0, v2, v3, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->useParallelScan:Z

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public DeleteDB()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setStopAndPlaylistNull()V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 11
    .line 12
    .line 13
    const-class v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 23
    .line 24
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 25
    .line 26
    .line 27
    const-class v1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Album;->clearCache()V

    .line 37
    .line 38
    .line 39
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 40
    .line 41
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 42
    .line 43
    .line 44
    const-class v1, Lcom/auraudio/music/smartplayer/meta/Style;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Style;->clearCache()V

    .line 54
    .line 55
    .line 56
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 57
    .line 58
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 59
    .line 60
    .line 61
    const-class v1, Lcom/auraudio/music/smartplayer/meta/Artist;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 68
    .line 69
    .line 70
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Artist;->clearCache()V

    .line 71
    .line 72
    .line 73
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 74
    .line 75
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 76
    .line 77
    .line 78
    const-class v1, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 85
    .line 86
    .line 87
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->clearCache()V

    .line 88
    .line 89
    .line 90
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->invalidFilterCache()V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public checkIsBelongToRoot(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->getPathsFromRoot()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    return v0

    .line 12
    :cond_1
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_3

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    const/4 p1, 0x1

    .line 43
    return p1

    .line 44
    :cond_3
    return v0
.end method

.method public checkIsRoot(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public checkScanEnable(ZLcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;Z)V
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "PATH"

    .line 3
    .line 4
    if-eqz p3, :cond_1

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    invoke-virtual {p1, v1, v0, p3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setSringArraySharedPreference(Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;->onEnable()V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    const-string v4, "permission_request_flag"

    .line 29
    .line 30
    invoke-virtual {p3, v4, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 31
    .line 32
    .line 33
    move-result p3

    .line 34
    if-eqz p3, :cond_2

    .line 35
    .line 36
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->showToast()V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    new-instance p3, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v2, "#Check Scan sate# checkEnableScan isScanAll "

    .line 46
    .line 47
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v2, ", mSvanFiles "

    .line 54
    .line 55
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 59
    .line 60
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    const-string v2, "LocalScanFile"

    .line 68
    .line 69
    invoke-static {v2, p3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    if-eqz p2, :cond_6

    .line 73
    .line 74
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 75
    .line 76
    if-nez p3, :cond_3

    .line 77
    .line 78
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mParallelScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 79
    .line 80
    if-eqz p3, :cond_5

    .line 81
    .line 82
    :cond_3
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mActivity:Landroid/app/Activity;

    .line 83
    .line 84
    if-eqz p3, :cond_5

    .line 85
    .line 86
    if-eqz p1, :cond_4

    .line 87
    .line 88
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 93
    .line 94
    invoke-virtual {p1, v1, v0, p3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setSringArraySharedPreference(Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;)V

    .line 95
    .line 96
    .line 97
    :cond_4
    invoke-static {p2}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 102
    .line 103
    .line 104
    move-result-object p3

    .line 105
    invoke-virtual {p1, p3}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    new-instance p3, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$1;

    .line 110
    .line 111
    invoke-direct {p3, p0, p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$1;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, p3}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_5
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;->onDisable()V

    .line 119
    .line 120
    .line 121
    :cond_6
    :goto_0
    return-void
.end method

.method public check_has_scan(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$CheckHasScan;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Ljava/io/File;

    .line 14
    .line 15
    const-string v2, "filestructure.txt"

    .line 16
    .line 17
    invoke-direct {v1, v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$CheckHasScan;->onCheckHasScan(Z)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x1

    .line 32
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$CheckHasScan;->onCheckHasScan(Z)V

    .line 33
    .line 34
    .line 35
    :cond_1
    :goto_0
    return-void
.end method

.method public clearData()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->DeleteDB()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public clearPathsFromRoot()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mPathsFromRoot:Ljava/util/List;

    .line 3
    .line 4
    return-void
.end method

.method public getCurrentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    const-string v2, "currentPath"

    .line 8
    .line 9
    const-string v3, ""

    .line 10
    .line 11
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    return-object v2

    .line 23
    :cond_0
    new-instance v1, Ljava/io/File;

    .line 24
    .line 25
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 35
    .line 36
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-object v1

    .line 40
    :cond_1
    return-object v2
.end method

.method public getLastSelectPath()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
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
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v2, "PATH"

    .line 11
    .line 12
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getSringArraySharedPreference(Ljava/lang/String;Landroid/content/Context;)[Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    array-length v2, v1

    .line 19
    const/4 v3, 0x0

    .line 20
    :goto_0
    if-ge v3, v2, :cond_1

    .line 21
    .line 22
    aget-object v4, v1, v3

    .line 23
    .line 24
    const-string v5, ""

    .line 25
    .line 26
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-nez v5, :cond_0

    .line 31
    .line 32
    const-string v5, "scanf_null"

    .line 33
    .line 34
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-nez v5, :cond_0

    .line 39
    .line 40
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return-object v0
.end method

.method public getPathsFromRoot()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mPathsFromRoot:Ljava/util/List;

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
    if-nez v0, :cond_1

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageUtils;->initSDcardList(Landroid/content/Context;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mPathsFromRoot:Ljava/util/List;

    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Ljava/io/File;

    .line 49
    .line 50
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-direct {v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 60
    .line 61
    invoke-direct {v2, v3, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 62
    .line 63
    .line 64
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mPathsFromRoot:Ljava/util/List;

    .line 65
    .line 66
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mPathsFromRoot:Ljava/util/List;

    .line 71
    .line 72
    return-object v0
.end method

.method public getRootName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "storage"

    .line 2
    .line 3
    return-object v0
.end method

.method public get_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$7;->$SwitchMap$com$hiby$music$smartplayer$contentprovider$filescan$IScanFile$ScanConfig:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eq v0, v1, :cond_4

    .line 12
    .line 13
    const/4 v3, 0x2

    .line 14
    if-eq v0, v3, :cond_3

    .line 15
    .line 16
    const/4 v3, 0x3

    .line 17
    if-eq v0, v3, :cond_2

    .line 18
    .line 19
    const/4 v3, 0x4

    .line 20
    if-eq v0, v3, :cond_1

    .line 21
    .line 22
    const/4 v3, 0x5

    .line 23
    if-eq v0, v3, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v3, "ignore_mmq_meta_scan"

    .line 31
    .line 32
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 33
    .line 34
    invoke-virtual {v0, v3, v4, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sget-object v3, Lcom/auraudio/music/smartplayer/utils/NameString;->Create_M3U_Playlist:Ljava/lang/String;

    .line 44
    .line 45
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 46
    .line 47
    invoke-virtual {v0, v3, v4, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->Limit_length:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 59
    .line 60
    invoke-virtual {v0, v2, v3, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    goto :goto_0

    .line 65
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->Limit_size:Ljava/lang/String;

    .line 70
    .line 71
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 72
    .line 73
    invoke-virtual {v0, v2, v3, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    goto :goto_0

    .line 78
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    sget-object v3, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    .line 83
    .line 84
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 85
    .line 86
    invoke-virtual {v0, v3, v4, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    :goto_0
    if-eqz p2, :cond_5

    .line 91
    .line 92
    invoke-interface {p2, p1, v1, v2, v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;->onScanConfig(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZZZ)V

    .line 93
    .line 94
    .line 95
    :cond_5
    return-void
.end method

.method public get_scan_state(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;)V
    .locals 8

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->useParallelScan:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mParallelScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->scanfile_name:Ljava/lang/String;

    .line 12
    .line 13
    sget v3, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->song_count:I

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->isScan()Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    sget-boolean v5, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->isSorting:Z

    .line 20
    .line 21
    sget v6, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->maxSortProgress:I

    .line 22
    .line 23
    sget v7, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->curSortProgress:I

    .line 24
    .line 25
    move-object v1, p1

    .line 26
    invoke-interface/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;->onScanState(Ljava/lang/String;IZZII)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    sget-object v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->scanfile_name:Ljava/lang/String;

    .line 35
    .line 36
    sget v3, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->song_count:I

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->isScan()Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    sget-boolean v5, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->isSorting:Z

    .line 43
    .line 44
    sget v6, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->maxSortProgress:I

    .line 45
    .line 46
    sget v7, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->curSortProgress:I

    .line 47
    .line 48
    move-object v1, p1

    .line 49
    invoke-interface/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;->onScanState(Ljava/lang/String;IZZII)V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_0
    return-void
.end method

.method public init(Landroid/app/Activity;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v0, Lp9/b;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Lp9/b;-><init>(Landroid/app/Activity;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mRxPermissions:Lp9/b;

    .line 9
    .line 10
    return-void
.end method

.method public isScan()Z
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->useParallelScan:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mParallelScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->isScan()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->isScan()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v0, 0x0

    .line 29
    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v4, "#Check Scan sate# mScanFiles != null is "

    .line 35
    .line 36
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 40
    .line 41
    if-eqz v4, :cond_2

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    :cond_2
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v1, ", mScanFiles.isScan is "

    .line 48
    .line 49
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 53
    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->isScan()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    goto :goto_1

    .line 65
    :cond_3
    const-string v1, "null"

    .line 66
    .line 67
    :goto_1
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    const-string v2, "LocalScanFile"

    .line 75
    .line 76
    invoke-static {v2, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    new-instance v1, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string v3, "#Check Scan sate# isScan"

    .line 85
    .line 86
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-static {v2, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    return v0
.end method

.method public onDestory()V
    .locals 0

    return-void
.end method

.method public saveCurrentPath(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)V
    .locals 2

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "currentPath"

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {p1, v1, v0, p2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 28
    .line 29
    invoke-virtual {p2, v1, p1, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 38
    .line 39
    invoke-virtual {p1, v1, v0, p2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-void
.end method

.method public saveSelectPath(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    new-array v0, v0, [Ljava/lang/String;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-ge v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Ljava/lang/String;

    .line 25
    .line 26
    aput-object v2, v0, v1

    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    :cond_1
    const-string p1, "PATH"

    .line 33
    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-string v1, "scanf_null"

    .line 41
    .line 42
    filled-new-array {v1}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 47
    .line 48
    invoke-virtual {v0, p1, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setSringArraySharedPreference(Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;)V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 57
    .line 58
    invoke-virtual {v1, p1, v0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setSringArraySharedPreference(Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;)V

    .line 59
    .line 60
    .line 61
    :goto_1
    return-void
.end method

.method public scan_cancel(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$6;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$6;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;)V

    .line 6
    .line 7
    .line 8
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->useParallelScan:Z

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mParallelScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;->scan_cancel(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScanCancelListender;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;->scan_cancel(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScanCancelListender;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;->onCancelFail()V

    .line 29
    .line 30
    .line 31
    :cond_2
    :goto_0
    return-void
.end method

.method public scan_start(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;Z)V
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "#Check Scan sate# scan_start, start != null is "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v3, 0x0

    .line 18
    :goto_0
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v3, ", mScanFiles != null is "

    .line 22
    .line 23
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 27
    .line 28
    if-eqz v3, :cond_1

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    :cond_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "LocalScanFile"

    .line 39
    .line 40
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    if-eqz p1, :cond_4

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles;

    .line 46
    .line 47
    if-nez v0, :cond_3

    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mParallelScanFiles:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelScanFiles;

    .line 50
    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;->onStartFail()V

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_3
    :goto_1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->doStart(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;Z)V

    .line 59
    .line 60
    .line 61
    :cond_4
    :goto_2
    return-void
.end method

.method public setOnFilesPermissionListener(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnFilesPermissionListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->onFilesPermissionListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnFilesPermissionListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnScanListener(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnScanListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->onScanListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnScanListener;

    .line 2
    .line 3
    return-void
.end method

.method public set_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZLcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$7;->$SwitchMap$com$hiby$music$smartplayer$contentprovider$filescan$IScanFile$ScanConfig:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_4

    .line 11
    .line 12
    const/4 v2, 0x2

    .line 13
    if-eq v0, v2, :cond_3

    .line 14
    .line 15
    const/4 v2, 0x3

    .line 16
    if-eq v0, v2, :cond_2

    .line 17
    .line 18
    const/4 v2, 0x4

    .line 19
    if-eq v0, v2, :cond_1

    .line 20
    .line 21
    const/4 v2, 0x5

    .line 22
    if-eq v0, v2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v2, "ignore_mmq_meta_scan"

    .line 30
    .line 31
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {v0, v2, p2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->Create_M3U_Playlist:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 44
    .line 45
    invoke-virtual {v0, v2, p2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->Limit_length:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 56
    .line 57
    invoke-virtual {v0, v2, p2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->Limit_size:Ljava/lang/String;

    .line 66
    .line 67
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 68
    .line 69
    invoke-virtual {v0, v2, p2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    .line 78
    .line 79
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->mContext:Landroid/content/Context;

    .line 80
    .line 81
    invoke-virtual {v0, v2, p2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 82
    .line 83
    .line 84
    :goto_0
    if-eqz p3, :cond_5

    .line 85
    .line 86
    invoke-interface {p3, p1, v1, p2, v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;->onScanConfig(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZZZ)V

    .line 87
    .line 88
    .line 89
    :cond_5
    return-void
.end method
