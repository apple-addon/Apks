.class public Lcom/apple/android/music/browse/TopChartRoomViewModel;
.super Lcom/apple/android/music/room/BaseRoomViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/room/BaseRoomViewModel<",
        "Lcom/apple/android/music/model/TopChartRoomResponse;",
        ">;"
    }
.end annotation


# instance fields
.field private chartGenreList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation
.end field

.field private selectedChartGenre:Lcom/apple/android/music/model/Link;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private setChartGenreList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartRoomViewModel;->chartGenreList:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public getChartGenreList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartRoomViewModel;->chartGenreList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic getPageSectionDataSource(Lcom/apple/android/music/model/BaseResponse;)Lcom/apple/android/music/common/w0;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/model/TopChartRoomResponse;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/browse/TopChartRoomViewModel;->getPageSectionDataSource(Lcom/apple/android/music/model/TopChartRoomResponse;)Lcom/apple/android/music/common/w0;

    move-result-object p0

    return-object p0
.end method

.method public getPageSectionDataSource(Lcom/apple/android/music/model/TopChartRoomResponse;)Lcom/apple/android/music/common/w0;
    .locals 2

    .line 2
    iget-object v0, p1, Lcom/apple/android/music/model/TopChartRoomResponse;->pageData:Lcom/apple/android/music/model/TopChartRoomData;

    iget-object v0, v0, Lcom/apple/android/music/model/TopChartRoomData;->selectedTopChartGenre:Lcom/apple/android/music/model/Link;

    invoke-virtual {p0, v0}, Lcom/apple/android/music/browse/TopChartRoomViewModel;->setSelectedChartGenre(Lcom/apple/android/music/model/Link;)V

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/browse/TopChartRoomViewModel;->getChartGenreList()Ljava/util/List;

    move-result-object v0

    .line 4
    iget-object v1, p1, Lcom/apple/android/music/model/TopChartRoomResponse;->pageData:Lcom/apple/android/music/model/TopChartRoomData;

    iget-object v1, v1, Lcom/apple/android/music/model/TopChartRoomData;->topChartGenreLinks:Lcom/apple/android/music/model/Link;

    if-nez v0, :cond_0

    if-eqz v1, :cond_0

    .line 5
    invoke-virtual {v1}, Lcom/apple/android/music/model/Link;->getChildren()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    invoke-virtual {v1}, Lcom/apple/android/music/model/Link;->getChildren()Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-direct {p0, v0}, Lcom/apple/android/music/browse/TopChartRoomViewModel;->setChartGenreList(Ljava/util/List;)V

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/browse/TopChartRoomViewModel;->getChartGenreList()Ljava/util/List;

    move-result-object p0

    iget-object v0, p1, Lcom/apple/android/music/model/TopChartRoomResponse;->pageData:Lcom/apple/android/music/model/TopChartRoomData;

    iget-object v0, v0, Lcom/apple/android/music/model/TopChartRoomData;->topChartGenreLinks:Lcom/apple/android/music/model/Link;

    const/4 v1, 0x0

    invoke-interface {p0, v1, v0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 8
    :cond_0
    new-instance p0, Lcom/apple/android/music/browse/r;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/common/w0;-><init>()V

    .line 10
    new-instance v0, Lcom/apple/android/music/browse/e;

    invoke-interface {p1}, Lcom/apple/android/music/model/PageModuleResponse;->getRootPageModule()Lcom/apple/android/music/model/PageModule;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    move-result-object v1

    invoke-interface {p1}, Lcom/apple/android/music/model/PageModuleResponse;->getRootPageModule()Lcom/apple/android/music/model/PageModule;

    move-result-object p1

    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/browse/e;-><init>(Ljava/util/List;Ljava/util/List;)V

    iput-object v0, p0, Lcom/apple/android/music/browse/r;->c:Lcom/apple/android/music/browse/e;

    return-object p0
.end method

.method public getResponseType()Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Lcom/apple/android/music/model/TopChartRoomResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-class p0, Lcom/apple/android/music/model/TopChartRoomResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSelectedChartGenre()Lcom/apple/android/music/model/Link;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartRoomViewModel;->selectedChartGenre:Lcom/apple/android/music/model/Link;

    .line 2
    .line 3
    return-object p0
.end method

.method public setSelectedChartGenre(Lcom/apple/android/music/model/Link;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartRoomViewModel;->selectedChartGenre:Lcom/apple/android/music/model/Link;

    .line 2
    .line 3
    return-void
.end method

.method public bridge synthetic updateDataSourceWithNextPageData(Lcom/apple/android/music/model/BaseResponse;)V
    .locals 0

    .line 2
    check-cast p1, Lcom/apple/android/music/model/TopChartRoomResponse;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/browse/TopChartRoomViewModel;->updateDataSourceWithNextPageData(Lcom/apple/android/music/model/TopChartRoomResponse;)V

    return-void
.end method

.method public updateDataSourceWithNextPageData(Lcom/apple/android/music/model/TopChartRoomResponse;)V
    .locals 0

    .line 1
    return-void
.end method
