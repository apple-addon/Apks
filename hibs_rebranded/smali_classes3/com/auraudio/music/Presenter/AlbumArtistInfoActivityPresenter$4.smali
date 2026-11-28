.class Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->onClickBatchModeButton()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public callbackUpdateSelect(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;)Lt5/j$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lt5/j$a;->X(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public callbackUpdateUI(I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;)Lt5/j$a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Lt5/j$a;->updateUI()V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method
