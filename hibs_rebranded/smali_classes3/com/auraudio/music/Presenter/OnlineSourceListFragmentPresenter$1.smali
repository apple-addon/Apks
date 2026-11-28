.class Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public callback(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_ListMenuString:Ljava/util/List;

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, p1}, Lcom/auraudio/music/tools/MenuListTool;->stringList2IntegerList(Ljava/util/List;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, v0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_ListMenuInteger:Ljava/util/List;

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 16
    .line 17
    iget-object v0, p1, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_ListMenuString:Ljava/util/List;

    .line 18
    .line 19
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 23
    .line 24
    iget-object v0, p1, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mView:Lt5/B$a;

    .line 25
    .line 26
    iget-object p1, p1, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_ListMenuInteger:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v0, p1}, Lt5/B$a;->updateMenuView(Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
