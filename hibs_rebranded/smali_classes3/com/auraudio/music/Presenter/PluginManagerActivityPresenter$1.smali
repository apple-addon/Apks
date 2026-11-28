.class Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->initData()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFailedOnline(Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$3;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$3;-><init>(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onSuccessLocal(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$2;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$2;-><init>(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onSuccessOnline(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onSuccessOnline: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "PluginManagerActivityPr"

    .line 19
    .line 20
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Landroid/app/Activity;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;

    .line 30
    .line 31
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;-><init>(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;Ljava/util/List;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
