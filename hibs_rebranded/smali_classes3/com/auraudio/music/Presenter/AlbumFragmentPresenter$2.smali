.class Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;->onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;->mView:Lt5/d$a;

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
    if-eqz p1, :cond_1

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;->mView:Lt5/d$a;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-interface {p1, v0}, Lt5/d$a;->z(Z)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;

    .line 17
    .line 18
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;->mView:Lt5/d$a;

    .line 19
    .line 20
    invoke-interface {p1}, Lt5/o;->updateUI()V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method
