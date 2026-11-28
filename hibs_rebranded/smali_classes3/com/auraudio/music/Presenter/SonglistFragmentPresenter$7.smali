.class Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->showIsCoverOldPlaylistToCreateNewPlaylistDialog(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

.field final synthetic val$commanDialog:LP6/A;

.field final synthetic val$locationPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

.field final synthetic val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/medialist/MediaList;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$7;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$7;->val$locationPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$7;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$7;->val$commanDialog:LP6/A;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "**locationPlaylist instanceof Playlist: "

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$7;->val$locationPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 14
    .line 15
    instance-of v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$7;->val$locationPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 28
    .line 29
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$7;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    iput-boolean v1, v0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->IsCreatePlaylistBym3u:Z

    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$7;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->delete(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;)Z

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$7;->val$commanDialog:LP6/A;

    .line 44
    .line 45
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 46
    .line 47
    .line 48
    :cond_0
    return-void
.end method
