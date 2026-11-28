.class Lcom/auraudio/music/Presenter/LanActivityPresenter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/LanActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/LanActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/LanActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/LanActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/LanActivityPresenter$2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LanActivityPresenter$2;->lambda$onDismissProgress$0()V

    return-void
.end method

.method private synthetic lambda$onDismissProgress$0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/LanActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/LanActivityPresenter;)Lt5/A$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-interface {v0, v1}, Lt5/A$a;->u0(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public onDismissProgress(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/LanActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/LanActivityPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Presenter/P1;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/P1;-><init>(Lcom/auraudio/music/Presenter/LanActivityPresenter$2;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/LanActivityPresenter;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-static {p1, v1, v0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/LanActivityPresenter;Ljava/util/List;Ljava/util/List;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public onResponse(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/LanActivityPresenter;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {p1, v1, v0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/LanActivityPresenter;Ljava/util/List;Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
