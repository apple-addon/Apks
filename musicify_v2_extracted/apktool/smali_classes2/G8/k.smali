.class public final synthetic LG8/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements LC3/w$a;
.implements LW0/i;
.implements Landroidx/fragment/app/M;
.implements LDh/g;
.implements Lcom/google/android/exoplayer2/util/Predicate;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG8/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p1, "addDownloadableAlbum query operation resulted in ERROR "

    .line 9
    .line 10
    iget-object p0, p0, LG8/k;->a:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, LG8/x;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, LG8/x;->k(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LG8/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/common/N;

    .line 4
    .line 5
    check-cast p1, Lcom/apple/android/music/common/O;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/common/N;->o(Lcom/apple/android/music/common/N;Lcom/apple/android/music/common/O;)LIh/q;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public b(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "reqKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "leaveCollab"

    .line 7
    .line 8
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    iget-object p0, p0, LG8/k;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    new-instance v0, Landroid/os/Bundle;

    .line 32
    .line 33
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 34
    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->setResultBundle(Landroid/os/Bundle;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
.end method

.method public evaluate(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LG8/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;

    .line 4
    .line 5
    check-cast p1, Lcom/google/android/exoplayer2/Format;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->e(Lcom/apple/android/music/playback/player/PlayerTrackSelector;Lcom/google/android/exoplayer2/Format;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public h(D)D
    .locals 1

    .line 1
    sget-object v0, LW0/e;->a:[F

    .line 2
    .line 3
    iget-object p0, p0, LG8/k;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LW0/p;

    .line 6
    .line 7
    invoke-static {p0, p1, p2}, LW0/e;->b(LW0/p;D)D

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LG8/k;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/m4;

    .line 6
    .line 7
    iget-wide v0, p0, LJ4/m4;->D:J

    .line 8
    .line 9
    invoke-interface {p1, v0, v1}, Lz3/F$c;->onSeekForwardIncrementChanged(J)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
