.class Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mView:Lt5/i$a;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lt5/o;->X(I)V

    .line 6
    .line 7
    .line 8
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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mView:Lt5/i$a;

    .line 10
    .line 11
    invoke-interface {p1}, Lt5/o;->updateUI()V

    .line 12
    .line 13
    .line 14
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;

    .line 15
    .line 16
    iget-object v0, p1, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mView:Lt5/i$a;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    const/16 p1, 0x8

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;

    .line 32
    .line 33
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mView:Lt5/i$a;

    .line 34
    .line 35
    invoke-interface {p1}, Lt5/i$a;->j()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    :goto_1
    invoke-interface {v0, p1}, Lt5/i$a;->i(I)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
