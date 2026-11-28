.class Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AllSongPlaylistObserver;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider$ContentObserver;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "AllSongPlaylistObserver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AllSongPlaylistObserver;->this$0:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChange()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AllSongPlaylistObserver;->this$0:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->updateDatas()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
