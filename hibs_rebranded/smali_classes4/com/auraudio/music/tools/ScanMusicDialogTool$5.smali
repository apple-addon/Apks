.class Lcom/auraudio/music/tools/ScanMusicDialogTool$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;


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
    iput-object p1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/tools/ScanMusicDialogTool$5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->lambda$onTimeout$2()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/tools/ScanMusicDialogTool$5;Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->lambda$onTimeout$1(Landroid/app/Activity;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/tools/ScanMusicDialogTool$5;Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->lambda$onCancelComplete$0(Landroid/app/Activity;)V

    return-void
.end method

.method private synthetic lambda$onCancelComplete$0(Landroid/app/Activity;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    const v1, 0x7f1305cf

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method private synthetic lambda$onTimeout$1(Landroid/app/Activity;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    const v1, 0x7f1306d6

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$600(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 33
    .line 34
    invoke-static {p1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$1100(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method private synthetic lambda$onTimeout$2()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$600(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$1100(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public onCancelComplete()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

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
    new-instance v1, Lcom/auraudio/music/tools/e2;

    .line 16
    .line 17
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/tools/e2;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool$5;Landroid/app/Activity;)V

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

.method public onCancelFail()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$300(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$800(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    new-instance v1, Lcom/auraudio/music/tools/ScanMusicDialogTool$5$1;

    .line 16
    .line 17
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool$5$1;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool$5;Landroid/app/Activity;)V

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

.method public onTimeout()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$300(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$800(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    new-instance v1, Lcom/auraudio/music/tools/f2;

    .line 16
    .line 17
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/tools/f2;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool$5;Landroid/app/Activity;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v0, Lcom/auraudio/music/tools/g2;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/g2;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool$5;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    return-void
.end method
