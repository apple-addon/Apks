.class Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$2;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->updateAlbumListInStyle(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;

.field final synthetic val$styleInfo:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$2;->val$styleInfo:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/helpers/MediaListOnChangeListener;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1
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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->access$002(Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;)Lt5/o0$a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$2;->val$styleInfo:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->audioCount()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-interface {p1, v0}, Lt5/o0$a;->x(I)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;)Lt5/o0$a;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p1}, Lt5/o0$a;->updateUI()V

    .line 28
    .line 29
    .line 30
    return-void
.end method
