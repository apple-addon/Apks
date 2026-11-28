.class Lcom/auraudio/music/Presenter/FileFragmentPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/SortCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/FileFragmentPresenter;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/FileFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/FileFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/FileFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/FileFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public UpdateDate(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/FileFragmentPresenter;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/auraudio/music/Presenter/FileFragmentPresenter;->mList_CurrentFolderFiles:Ljava/util/List;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileFragmentPresenter;->mView:Lt5/x$a;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lt5/x$a;->c(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
