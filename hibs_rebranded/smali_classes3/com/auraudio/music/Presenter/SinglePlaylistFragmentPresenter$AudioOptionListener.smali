.class Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener;
.super Lcom/auraudio/music/tools/AudioOption$AudioOptionCallback;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "AudioOptionListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener;->this$0:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;

    invoke-direct {p0}, Lcom/auraudio/music/tools/AudioOption$AudioOptionCallback;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener;-><init>(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;)V

    return-void
.end method


# virtual methods
.method public removeFromDB(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener;->this$0:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->updateUI()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public updateNum(I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener;->this$0:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mHandler:Landroid/os/Handler;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener$1;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener$1;-><init>(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
