.class public final synthetic Lcom/auraudio/music/Presenter/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/AudioFragmentPresenter;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/player/IPlayer;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/AudioFragmentPresenter;Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/d0;->a:Lcom/auraudio/music/Presenter/AudioFragmentPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/d0;->b:Lcom/auraudio/music/smartplayer/player/IPlayer;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/d0;->a:Lcom/auraudio/music/Presenter/AudioFragmentPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/d0;->b:Lcom/auraudio/music/smartplayer/player/IPlayer;

    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->a(Lcom/auraudio/music/Presenter/AudioFragmentPresenter;Lcom/auraudio/music/smartplayer/player/IPlayer;)V

    return-void
.end method
