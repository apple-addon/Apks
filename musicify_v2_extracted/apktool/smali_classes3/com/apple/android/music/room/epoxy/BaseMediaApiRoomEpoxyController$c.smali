.class public final Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController$c;
.super LSh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->listenToMediaLibraryState()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LSh/a<",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
        ">;"
    }
.end annotation


# instance fields
.field public b:Z

.field public final synthetic c:Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController$c;->c:Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;

    .line 2
    .line 3
    invoke-direct {p0}, LSh/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController$c;->b:Z

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 2
    .line 3
    const-string v0, "state"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 9
    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController$c;->b:Z

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController$c;->c:Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->getMViewModel()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->reload()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, LSh/a;->dispose()V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    return-void
.end method
