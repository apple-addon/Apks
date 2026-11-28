.class Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4;
.super Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4;->this$0:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScanEnd()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4;->this$0:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->access$300(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4$2;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4$2;-><init>(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onScanStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4;->this$0:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->access$300(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4$1;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4$1;-><init>(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
