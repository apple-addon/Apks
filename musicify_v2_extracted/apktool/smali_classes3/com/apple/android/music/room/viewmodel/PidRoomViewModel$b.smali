.class public final Lcom/apple/android/music/room/viewmodel/PidRoomViewModel$b;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->load()Landroidx/lifecycle/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel$b;->a:Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final handleException(Lei/e;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel$b;->a:Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->getPid()J

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;->access$getMSeeAllResult(Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 14
    .line 15
    sget-object v0, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-direct {p1, v0, v1, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
