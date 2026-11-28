.class public Lcom/auraudio/music/Presenter/FileFragmentPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/x;


# instance fields
.field mActivity:Landroid/app/Activity;

.field mContext:Landroid/content/Context;

.field mFileModel:Lt5/w;

.field mList_CurrentFolderFiles:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field mView:Lt5/x$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public backToParentDir()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileFragmentPresenter;->mFileModel:Lt5/w;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/w;->backToParentDir()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/FileFragmentPresenter;->updateDatas()V

    .line 8
    .line 9
    .line 10
    return v0
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getView(Lt5/x$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/FileFragmentPresenter;->mView:Lt5/x$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/FileFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/Presenter/FileFragmentPresenter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    new-instance p1, LH4/l;

    .line 8
    .line 9
    invoke-direct {p1, p2}, LH4/l;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lcom/auraudio/music/Presenter/FileFragmentPresenter;->mFileModel:Lt5/w;

    .line 13
    .line 14
    return-void
.end method

.method public goToDir(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileFragmentPresenter;->mFileModel:Lt5/w;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/w;->goToDir(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/FileFragmentPresenter;->updateDatas()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 0

    return-void
.end method

.method public onDestroy()V
    .locals 0

    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    return-void
.end method

.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    return-void
.end method

.method public onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    return-void
.end method

.method public updateDatas()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileFragmentPresenter;->mFileModel:Lt5/w;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/FileFragmentPresenter$1;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/FileFragmentPresenter$1;-><init>(Lcom/auraudio/music/Presenter/FileFragmentPresenter;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lt5/w;->a(Lcom/auraudio/music/tools/SortCallback;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileFragmentPresenter;->mFileModel:Lt5/w;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/Presenter/FileFragmentPresenter$2;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/FileFragmentPresenter$2;-><init>(Lcom/auraudio/music/Presenter/FileFragmentPresenter;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Lt5/w;->d(Lt5/w$a;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileFragmentPresenter;->mView:Lt5/x$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/o;->updateUI()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
