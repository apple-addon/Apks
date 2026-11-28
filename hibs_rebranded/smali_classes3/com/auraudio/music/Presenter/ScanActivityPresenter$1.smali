.class Lcom/auraudio/music/Presenter/ScanActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$CheckHasScan;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/ScanActivityPresenter;->onClickFilterSwitchButton(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/ScanActivityPresenter;

.field final synthetic val$isChecked:Z

.field final synthetic val$mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/ScanActivityPresenter;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter$1;->val$mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter$1;->val$isChecked:Z

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onCheckHasScan(Z)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanActivityPresenter;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/ScanActivityPresenter;)Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v0, Lcom/auraudio/music/Presenter/ScanActivityPresenter$1$1;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/ScanActivityPresenter$1$1;-><init>(Lcom/auraudio/music/Presenter/ScanActivityPresenter$1;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter$1;->val$mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 19
    .line 20
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;->FILTER_NOSONG_FILE:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 21
    .line 22
    iget-boolean v1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter$1;->val$isChecked:Z

    .line 23
    .line 24
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanActivityPresenter;

    .line 25
    .line 26
    invoke-static {v2}, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/ScanActivityPresenter;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {p1, v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->set_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZLcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V

    .line 31
    .line 32
    .line 33
    new-instance p1, Landroid/content/Intent;

    .line 34
    .line 35
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/NameString;->Scan_appoint:Ljava/lang/String;

    .line 36
    .line 37
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanActivityPresenter;

    .line 41
    .line 42
    invoke-static {v0}, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/ScanActivityPresenter;)Landroid/app/Activity;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0, p1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 51
    .line 52
    .line 53
    :goto_0
    return-void
.end method
