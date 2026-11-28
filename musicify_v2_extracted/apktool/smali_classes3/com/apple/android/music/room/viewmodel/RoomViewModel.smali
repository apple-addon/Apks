.class public Lcom/apple/android/music/room/viewmodel/RoomViewModel;
.super Lcom/apple/android/music/room/BaseRoomViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/room/BaseRoomViewModel<",
        "Lcom/apple/android/music/model/rooms/RoomResponse;",
        ">;"
    }
.end annotation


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


# virtual methods
.method public bridge synthetic getPageSectionDataSource(Lcom/apple/android/music/model/BaseResponse;)Lcom/apple/android/music/common/w0;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/model/rooms/RoomResponse;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/room/viewmodel/RoomViewModel;->getPageSectionDataSource(Lcom/apple/android/music/model/rooms/RoomResponse;)Lcom/apple/android/music/common/w0;

    move-result-object p0

    return-object p0
.end method

.method public getPageSectionDataSource(Lcom/apple/android/music/model/rooms/RoomResponse;)Lcom/apple/android/music/common/w0;
    .locals 0

    .line 2
    new-instance p0, Lcom/apple/android/music/room/m;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/common/w0;-><init>()V

    .line 4
    invoke-interface {p1}, Lcom/apple/android/music/model/PageModuleResponse;->getRootPageModule()Lcom/apple/android/music/model/PageModule;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/room/m;->c:Lcom/apple/android/music/model/PageModule;

    return-object p0
.end method

.method public getResponseType()Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Lcom/apple/android/music/model/rooms/RoomResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-class p0, Lcom/apple/android/music/model/rooms/RoomResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic updateDataSourceWithNextPageData(Lcom/apple/android/music/model/BaseResponse;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/model/rooms/RoomResponse;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/room/viewmodel/RoomViewModel;->updateDataSourceWithNextPageData(Lcom/apple/android/music/model/rooms/RoomResponse;)V

    return-void
.end method

.method public updateDataSourceWithNextPageData(Lcom/apple/android/music/model/rooms/RoomResponse;)V
    .locals 1

    .line 2
    invoke-virtual {p1}, Lcom/apple/android/music/model/rooms/RoomResponse;->getRootPageModule()Lcom/apple/android/music/model/PageModule;

    move-result-object p1

    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    move-result-object p1

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/model/PageModule;

    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    invoke-virtual {p1}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 5
    iget-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->notifyPageChanged(Lcom/apple/android/music/common/w0;)V

    :cond_0
    return-void
.end method
