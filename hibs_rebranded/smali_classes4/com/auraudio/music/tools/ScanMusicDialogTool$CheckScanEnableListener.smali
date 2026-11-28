.class Lcom/auraudio/music/tools/ScanMusicDialogTool$CheckScanEnableListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/ScanMusicDialogTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "CheckScanEnableListener"
.end annotation


# instance fields
.field private isclickScanAll:Z

.field final synthetic this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$CheckScanEnableListener;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$CheckScanEnableListener;->isclickScanAll:Z

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool$CheckScanEnableListener;->lambda$onDisable$1(Landroid/app/Activity;)V

    return-void
.end method

.method public static synthetic b(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool$CheckScanEnableListener;->lambda$onTimeOut$0(Landroid/app/Activity;)V

    return-void
.end method

.method private static synthetic lambda$onDisable$1(Landroid/app/Activity;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const v1, 0x7f130041

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {v0, p0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private static synthetic lambda$onTimeOut$0(Landroid/app/Activity;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f1306d6

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public onDisable()V
    .locals 2

    .line 1
    const-string v0, "ScanMusicDialogTool"

    .line 2
    .line 3
    const-string v1, "#Check Scan sate# Check Scan enable Listener, onDisable."

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$CheckScanEnableListener;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$300(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Landroid/app/Activity;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    new-instance v1, Lcom/auraudio/music/tools/h2;

    .line 23
    .line 24
    invoke-direct {v1, v0}, Lcom/auraudio/music/tools/h2;-><init>(Landroid/app/Activity;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public onEnable()V
    .locals 3

    .line 1
    const-string v0, "ScanMusicDialogTool"

    .line 2
    .line 3
    const-string v1, "#Check Scan sate# Check Scan enable Listener, onEnable."

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$CheckScanEnableListener;->isclickScanAll:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$CheckScanEnableListener;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->startScan()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$CheckScanEnableListener;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 21
    .line 22
    invoke-static {v1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$300(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Landroid/app/Activity;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-class v2, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;

    .line 27
    .line 28
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$CheckScanEnableListener;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 32
    .line 33
    invoke-static {v1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$300(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Landroid/app/Activity;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const/16 v2, 0x22b8

    .line 38
    .line 39
    invoke-virtual {v1, v0, v2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-void
.end method

.method public onTimeOut()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$CheckScanEnableListener;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$300(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    new-instance v1, Lcom/auraudio/music/tools/i2;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Lcom/auraudio/music/tools/i2;-><init>(Landroid/app/Activity;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
