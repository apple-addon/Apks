.class public Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$SimplePlayEventListener;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SimplePlayEventListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$SimplePlayEventListener;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAudioStarted(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;->onAudioStarted(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$SimplePlayEventListener;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, LJ4/p;->T(Landroid/app/Activity;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
