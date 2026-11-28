.class public final synthetic LJ4/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;
.implements LC3/w$a;
.implements LJ4/z1$a;
.implements LW0/i;
.implements LDh/g;
.implements Lcom/airbnb/epoxy/b0;
.implements Lcom/google/android/exoplayer2/util/Predicate;
.implements Lcom/apple/android/music/settings/fragment/p$a;
.implements LPg/a$a;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/U;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/U;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/common/N;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    sget p0, Lzh/c;->a:I

    .line 11
    .line 12
    sget-object p0, LIh/f;->b:LIh/f;

    .line 13
    .line 14
    return-object p0
.end method

.method public b(Landroid/view/View;Z)V
    .locals 1

    .line 1
    if-eqz p2, :cond_3

    .line 2
    .line 3
    invoke-static {}, Lja/L0;->f()Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string p1, "getContext(...)"

    .line 14
    .line 15
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const p1, 0x7f0a008c

    .line 19
    .line 20
    .line 21
    const/4 p2, 0x0

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p0, p1, p2, v0}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iget-object p0, p0, LJ4/U;->a:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 30
    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isExplicitOffCountryFlag()Z

    .line 34
    .line 35
    .line 36
    :cond_1
    const/4 p2, 0x1

    .line 37
    if-eqz p0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isExplicitOffCountryFlag()Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-ne p0, p2, :cond_2

    .line 44
    .line 45
    invoke-static {p2}, Lja/U;->d(Z)V

    .line 46
    .line 47
    .line 48
    :cond_2
    invoke-static {p2}, Lja/L0;->g(Z)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {p0, p2}, Lcom/apple/android/music/utils/i;->A(Landroid/content/Context;Z)V

    .line 56
    .line 57
    .line 58
    :cond_3
    return-void
.end method

.method public d(LPg/b;)V
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/U;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lsg/c;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const-string v0, "FirebaseCrashlytics"

    .line 9
    .line 10
    const/4 v1, 0x3

    .line 11
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, LPg/b;->get()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lsg/a;

    .line 19
    .line 20
    iget-object p0, p0, Lsg/c;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public e(LJ4/r;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/U;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/e1;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/e1;->c:LJ4/z1;

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, LJ4/r;->f0(LJ4/q;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public evaluate(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/U;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;

    .line 4
    .line 5
    check-cast p1, Lcom/google/android/exoplayer2/Format;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->g(Lcom/apple/android/music/playback/player/PlayerTrackSelector;Lcom/google/android/exoplayer2/Format;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public f(LJ4/e1;)V
    .locals 12

    .line 1
    invoke-virtual {p1}, LJ4/e1;->k()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p1, LJ4/e1;->u:LUf/l0;

    .line 9
    .line 10
    iget-object v1, p1, LJ4/e1;->v:LUf/l0;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/U;->a:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Landroid/os/Bundle;

    .line 15
    .line 16
    iput-object p0, p1, LJ4/e1;->I:Landroid/os/Bundle;

    .line 17
    .line 18
    iget-object v2, p1, LJ4/e1;->t:LUf/E;

    .line 19
    .line 20
    iget-object v3, p1, LJ4/e1;->s:LUf/E;

    .line 21
    .line 22
    iget-object v4, p1, LJ4/e1;->w:LJ4/s4;

    .line 23
    .line 24
    iget-object v5, p1, LJ4/e1;->z:Lz3/F$a;

    .line 25
    .line 26
    invoke-static {v2, v3, v4, v5, p0}, LJ4/e1;->L0(Ljava/util/List;Ljava/util/List;LJ4/s4;Lz3/F$a;Landroid/os/Bundle;)LUf/l0;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    iput-object v6, p1, LJ4/e1;->u:LUf/l0;

    .line 31
    .line 32
    iget-object v7, p1, LJ4/e1;->s:LUf/E;

    .line 33
    .line 34
    iget-object v8, p1, LJ4/e1;->I:Landroid/os/Bundle;

    .line 35
    .line 36
    iget-object v9, p1, LJ4/e1;->w:LJ4/s4;

    .line 37
    .line 38
    iget-object v10, p1, LJ4/e1;->z:Lz3/F$a;

    .line 39
    .line 40
    invoke-virtual {p1}, LJ4/e1;->x0()I

    .line 41
    .line 42
    .line 43
    move-result v11

    .line 44
    invoke-static/range {v6 .. v11}, LJ4/e1;->K0(LUf/l0;Ljava/util/List;Landroid/os/Bundle;LJ4/s4;Lz3/F$a;I)LUf/l0;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    iput-object v2, p1, LJ4/e1;->v:LUf/l0;

    .line 49
    .line 50
    iget-object v2, p1, LJ4/e1;->u:LUf/l0;

    .line 51
    .line 52
    invoke-virtual {v2, v0}, LUf/E;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    iget-object v2, p1, LJ4/e1;->v:LUf/l0;

    .line 57
    .line 58
    invoke-virtual {v2, v1}, LUf/E;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, LJ4/e1;->t0()LJ4/B;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    iget-object v3, v1, LJ4/B;->e:Landroid/os/Handler;

    .line 73
    .line 74
    invoke-virtual {v3}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    if-ne v2, v3, :cond_1

    .line 79
    .line 80
    const/4 v2, 0x1

    .line 81
    goto :goto_0

    .line 82
    :cond_1
    const/4 v2, 0x0

    .line 83
    :goto_0
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1}, LJ4/e1;->t0()LJ4/B;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    iget-object v1, v1, LJ4/B;->d:LJ4/B$a;

    .line 91
    .line 92
    invoke-interface {v1, p1, p0}, LJ4/B$a;->u(LJ4/B;Landroid/os/Bundle;)V

    .line 93
    .line 94
    .line 95
    if-nez v0, :cond_2

    .line 96
    .line 97
    invoke-interface {v1}, LJ4/B$a;->j()V

    .line 98
    .line 99
    .line 100
    :cond_2
    return-void
.end method

.method public h(D)D
    .locals 4

    .line 1
    iget-object p0, p0, LJ4/U;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LW0/p;

    .line 4
    .line 5
    iget-wide v0, p0, LW0/p;->b:D

    .line 6
    .line 7
    iget-wide v2, p0, LW0/p;->e:D

    .line 8
    .line 9
    cmpl-double v2, p1, v2

    .line 10
    .line 11
    if-ltz v2, :cond_0

    .line 12
    .line 13
    mul-double/2addr v0, p1

    .line 14
    iget-wide p1, p0, LW0/p;->c:D

    .line 15
    .line 16
    add-double/2addr v0, p1

    .line 17
    iget-wide p1, p0, LW0/p;->a:D

    .line 18
    .line 19
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->pow(DD)D

    .line 20
    .line 21
    .line 22
    move-result-wide p1

    .line 23
    iget-wide v0, p0, LW0/p;->f:D

    .line 24
    .line 25
    add-double/2addr p1, v0

    .line 26
    return-wide p1

    .line 27
    :cond_0
    iget-wide v0, p0, LW0/p;->d:D

    .line 28
    .line 29
    mul-double/2addr v0, p1

    .line 30
    iget-wide p0, p0, LW0/p;->g:D

    .line 31
    .line 32
    add-double/2addr v0, p0

    .line 33
    return-wide v0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/U;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/m4;

    .line 6
    .line 7
    iget-wide v0, p0, LJ4/m4;->C:J

    .line 8
    .line 9
    invoke-interface {p1, v0, v1}, Lz3/F$c;->onSeekBackIncrementChanged(J)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/k0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/U;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->i(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
