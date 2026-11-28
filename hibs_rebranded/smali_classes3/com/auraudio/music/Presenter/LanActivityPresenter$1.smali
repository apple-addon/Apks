.class Lcom/auraudio/music/Presenter/LanActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;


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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LanActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDismissProgress(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LanActivityPresenter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, p1, v1}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/LanActivityPresenter;Ljava/util/List;Ljava/util/List;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onResponse(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LanActivityPresenter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, p1, v1}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/LanActivityPresenter;Ljava/util/List;Ljava/util/List;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
