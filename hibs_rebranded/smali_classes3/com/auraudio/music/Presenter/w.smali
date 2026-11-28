.class public final synthetic Lcom/auraudio/music/Presenter/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/w;->a:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    return-void
.end method


# virtual methods
.method public final onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/w;->a:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    invoke-static {v0, p1, p2, p3}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->E(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    return-void
.end method
