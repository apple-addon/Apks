.class public Lcom/apple/android/music/room/RoomFragment;
.super Lcom/apple/android/music/room/BaseRoomFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/room/RoomFragment$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/room/BaseRoomFragment<",
        "Lcom/apple/android/music/model/rooms/RoomResponse;",
        ">;"
    }
.end annotation


# instance fields
.field public j:Z

.field public k:Lcom/apple/android/music/common/C0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/room/BaseRoomFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/room/RoomFragment;->j:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final A1(Lcom/apple/android/music/model/BaseResponse;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/model/rooms/RoomResponse;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/model/rooms/RoomResponse;->getComponentName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "artist_see_all_page"

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const-string p1, "artist_see_all"

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const-string p1, "room"

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final r1(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/room/BaseRoomFragment;->r1(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "show_radio_provider"

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iput-boolean p1, p0, Lcom/apple/android/music/room/RoomFragment;->j:Z

    .line 12
    .line 13
    return-void
.end method

.method public final s1()Lq8/w0;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/room/RoomFragment$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/room/RoomFragment$a;-><init>(Lcom/apple/android/music/room/RoomFragment;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final x1()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 8
    .line 9
    iget-boolean v2, v1, Lcom/apple/android/music/room/BaseRoomViewModel;->isFromCache:Z

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    if-ne v0, v3, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/apple/android/music/room/BaseRoomViewModel;->isShouldShowAsTracklist()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_3

    .line 22
    .line 23
    :cond_1
    const/16 v1, 0x2a

    .line 24
    .line 25
    if-ne v0, v1, :cond_2

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    const/16 v1, 0x9

    .line 29
    .line 30
    if-ne v0, v1, :cond_4

    .line 31
    .line 32
    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->isHomogeneous()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_4

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->t1()I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    return p0

    .line 45
    :cond_4
    :goto_1
    return v3
.end method

.method public final y1()Lcom/apple/android/music/common/x;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/room/RoomFragment;->j:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance p0, Lcom/apple/android/music/room/RoomFragment$b;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/room/n;-><init>()V

    .line 8
    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v0, Lcom/apple/android/music/room/n;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->isShouldShowAsTracklist()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    invoke-direct {v0}, Lcom/apple/android/music/common/x;-><init>()V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    iput v1, v0, Lcom/apple/android/music/room/n;->d:I

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    iput-boolean v1, v0, Lcom/apple/android/music/room/n;->e:Z

    .line 27
    .line 28
    iput-boolean p0, v0, Lcom/apple/android/music/room/n;->c:Z

    .line 29
    .line 30
    return-object v0
.end method

.method public final z1()Lcom/apple/android/music/room/BaseRoomViewModel;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/room/BaseRoomViewModel<",
            "Lcom/apple/android/music/model/rooms/RoomResponse;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lic/b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lic/b;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v2, "store"

    .line 17
    .line 18
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v2, "defaultCreationExtras"

    .line 22
    .line 23
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance v2, Lu3/d;

    .line 27
    .line 28
    invoke-direct {v2, v1, v0, p0}, Lu3/d;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 29
    .line 30
    .line 31
    const-class p0, Lcom/apple/android/music/room/viewmodel/RoomViewModel;

    .line 32
    .line 33
    invoke-static {p0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-interface {p0}, Lvi/d;->h()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    const-string v1, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v2, v0, p0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 54
    .line 55
    return-object p0

    .line 56
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 57
    .line 58
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 59
    .line 60
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0
.end method
