.class public Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->Z3(Ljava/lang/String;[B)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$d;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSendFileDatasAction(III)V
    .locals 0

    .line 1
    if-ne p3, p2, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$d;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 4
    .line 5
    const/4 p2, 0x1

    .line 6
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->G3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public onSendFileDatasCallback(I)V
    .locals 1

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$d;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 4
    .line 5
    const v0, 0x7f1307cb

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$d;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->G3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public onSendFileInitAction(Ljava/lang/String;I)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$d;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 2
    .line 3
    const-string p2, ""

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$d;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->H3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 p2, 0x1

    .line 16
    const-wide/16 v0, 0x2710

    .line 17
    .line 18
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onSendFileInitCallback(I)V
    .locals 1

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$d;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 4
    .line 5
    const v0, 0x7f1307cb

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$d;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->G3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
