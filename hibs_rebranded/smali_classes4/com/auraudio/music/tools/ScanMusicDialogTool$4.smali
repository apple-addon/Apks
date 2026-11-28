.class Lcom/auraudio/music/tools/ScanMusicDialogTool$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/ScanMusicDialogTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$4;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/tools/ScanMusicDialogTool$4;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool$4;->lambda$onStartReady$1()V

    return-void
.end method

.method public static synthetic b(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool$4;->lambda$onStartFail$2(Landroid/app/Activity;)V

    return-void
.end method

.method public static synthetic c(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool$4;->lambda$onTimeOut$0(Landroid/app/Activity;)V

    return-void
.end method

.method private static synthetic lambda$onStartFail$2(Landroid/app/Activity;)V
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

.method private synthetic lambda$onStartReady$1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$4;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$500(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static synthetic lambda$onTimeOut$0(Landroid/app/Activity;)V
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
    const v1, 0x7f1306d6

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


# virtual methods
.method public onStartFail()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$4;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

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
    new-instance v1, Lcom/auraudio/music/tools/d2;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Lcom/auraudio/music/tools/d2;-><init>(Landroid/app/Activity;)V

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

.method public onStartReady()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->OnPauseAll()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$4;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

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
    new-instance v1, Lcom/auraudio/music/tools/b2;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/b2;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool$4;)V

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

.method public onTimeOut()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$4;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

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
    new-instance v1, Lcom/auraudio/music/tools/c2;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Lcom/auraudio/music/tools/c2;-><init>(Landroid/app/Activity;)V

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
