.class public Lcom/apple/android/music/library/model/LibraryViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "LibraryViewModel"


# instance fields
.field private editSessionPlaylistResponse:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;"
        }
    .end annotation
.end field

.field private libraryStateLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/library/model/LibraryState;",
            ">;"
        }
    .end annotation
.end field

.field private playlistSessionEventMutableLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/medialibrary/playlist/events/f;",
            ">;"
        }
    .end annotation
.end field

.field private previousLibraryStateObserved:Lcom/apple/android/music/library/model/LibraryState;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 5
    .line 6
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/library/model/LibraryViewModel;->libraryStateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 10
    .line 11
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 12
    .line 13
    iput-object v1, p0, Lcom/apple/android/music/library/model/LibraryViewModel;->previousLibraryStateObserved:Lcom/apple/android/music/library/model/LibraryState;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/apple/android/music/library/model/LibraryViewModel;->playlistSessionEventMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 24
    .line 25
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/library/model/LibraryViewModel;->editSessionPlaylistResponse:Landroidx/lifecycle/MutableLiveData;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public getLibraryStateLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/library/model/LibraryState;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/model/LibraryViewModel;->libraryStateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaylistEditSessionItem()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/model/LibraryViewModel;->editSessionPlaylistResponse:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaylistSessionEventMutableLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/medialibrary/playlist/events/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/model/LibraryViewModel;->playlistSessionEventMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPreviousLibraryStateObserved()Lcom/apple/android/music/library/model/LibraryState;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/model/LibraryViewModel;->previousLibraryStateObserved:Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    return-object p0
.end method

.method public setLibraryStateLiveData(Lcom/apple/android/music/library/model/LibraryState;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/model/LibraryViewModel;->libraryStateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eq v0, p1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/library/model/LibraryViewModel;->libraryStateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/apple/android/music/library/model/LibraryState;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryViewModel;->setPreviousLibraryStateObserved(Lcom/apple/android/music/library/model/LibraryState;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/library/model/LibraryViewModel;->libraryStateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryViewModel;->getPreviousLibraryStateObserved()Lcom/apple/android/music/library/model/LibraryState;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public setPlaylistSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/model/LibraryViewModel;->playlistSessionEventMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 4
    .line 5
    new-instance p1, Lcom/apple/android/medialibrary/playlist/events/f;

    .line 6
    .line 7
    sget-object v0, Lcom/apple/android/medialibrary/playlist/events/f$a;->PROCESSING_COMPLETE:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 8
    .line 9
    invoke-direct {p1, v0}, Lcom/apple/android/medialibrary/playlist/events/f;-><init>(Lcom/apple/android/medialibrary/playlist/events/f$a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/model/LibraryViewModel;->playlistSessionEventMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public setPreviousLibraryStateObserved(Lcom/apple/android/music/library/model/LibraryState;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/model/LibraryViewModel;->previousLibraryStateObserved:Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    return-void
.end method

.method public updatePlaylistEditSessionItem(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/model/LibraryViewModel;->editSessionPlaylistResponse:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
