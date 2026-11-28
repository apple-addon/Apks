.class Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$6;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->JugeThePlaylistExit()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/helpers/MediaListOnChangeListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChangeStart(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    return-void
.end method

.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$200(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$300(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$400(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 18
    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v2, "tag-n debug create playlist the playlist is exit?"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 42
    .line 43
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$500(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_0

    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 50
    .line 51
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$500(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 56
    .line 57
    invoke-static {v1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$200(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 62
    .line 63
    iget-object v2, v2, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 64
    .line 65
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    const v3, 0x7f1302dd

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-static {p1, v0, v1, v2}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$600(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 80
    .line 81
    const/4 v0, 0x0

    .line 82
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$502(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$6;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 87
    .line 88
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$700(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)V

    .line 89
    .line 90
    .line 91
    :goto_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method
