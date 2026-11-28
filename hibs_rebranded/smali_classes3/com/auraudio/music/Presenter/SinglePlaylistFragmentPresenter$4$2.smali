.class Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4;->onScanEnd()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4$2;->this$1:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4$2;->this$1:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4;->this$0:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->access$200(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;)Lt5/W$a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lt5/o;->H0()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4$2;->this$1:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4;

    .line 16
    .line 17
    iget-object v0, v0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4;->this$0:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->updateDatas()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    :catch_0
    :cond_0
    return-void
.end method
