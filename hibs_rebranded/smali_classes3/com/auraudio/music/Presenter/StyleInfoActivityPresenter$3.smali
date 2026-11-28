.class Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->onClickPlayAllMusicButton()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChangeStart(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V
    .locals 0

    return-void
.end method

.method public onChanged(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->getStyleInfo()Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->playRandomAllSongs(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->getStyleInfo()Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->setChangedListener(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onChangedError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method
