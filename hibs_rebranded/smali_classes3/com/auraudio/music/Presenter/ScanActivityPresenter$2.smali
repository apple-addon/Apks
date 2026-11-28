.class Lcom/auraudio/music/Presenter/ScanActivityPresenter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/ScanActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/ScanActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/ScanActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/ScanActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScanConfig(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZZZ)V
    .locals 2

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    iget-object p4, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/ScanActivityPresenter;

    .line 4
    .line 5
    invoke-static {p4, p1, p2, p3}, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/ScanActivityPresenter;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZZ)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object p4, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/ScanActivityPresenter;

    .line 10
    .line 11
    invoke-static {p4}, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/ScanActivityPresenter;)Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object p4

    .line 15
    new-instance v0, Lcom/auraudio/music/Presenter/ScanActivityPresenter$UpdateScanConfigs;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/ScanActivityPresenter;

    .line 18
    .line 19
    invoke-direct {v0, v1, p1, p2, p3}, Lcom/auraudio/music/Presenter/ScanActivityPresenter$UpdateScanConfigs;-><init>(Lcom/auraudio/music/Presenter/ScanActivityPresenter;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZZ)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p4, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void
.end method
