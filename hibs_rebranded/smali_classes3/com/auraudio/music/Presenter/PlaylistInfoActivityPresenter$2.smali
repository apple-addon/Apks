.class Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter$2;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->getChangeListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/helpers/MediaListOnChangeListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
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

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->updateUI()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method
