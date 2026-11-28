.class public LJ4/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/B$a;,
        LJ4/B$b;,
        LJ4/B$c;
    }
.end annotation


# instance fields
.field public final a:Lz3/M$d;

.field public b:Z

.field public final c:LJ4/B$b;

.field public final d:LJ4/B$a;

.field public final e:Landroid/os/Handler;

.field public final f:J

.field public g:Z

.field public final h:LJ4/D;


# direct methods
.method public constructor <init>(Landroid/content/Context;LJ4/w4;Landroid/os/Bundle;LJ4/B$a;Landroid/os/Looper;LJ4/D;LJ4/e;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "context must not be null"

    .line 5
    .line 6
    invoke-static {p1, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v0, "token must not be null"

    .line 10
    .line 11
    invoke-static {p2, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v1, "Init "

    .line 17
    .line 18
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v1, " [AndroidXMedia3/1.10.1] ["

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    sget-object v1, LC3/d0;->e:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v1, "]"

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v0}, LC3/x;->f(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    new-instance v0, Lz3/M$d;

    .line 55
    .line 56
    invoke-direct {v0}, Lz3/M$d;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, LJ4/B;->a:Lz3/M$d;

    .line 60
    .line 61
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    iput-wide v0, p0, LJ4/B;->f:J

    .line 67
    .line 68
    iput-object p4, p0, LJ4/B;->d:LJ4/B$a;

    .line 69
    .line 70
    new-instance p4, Landroid/os/Handler;

    .line 71
    .line 72
    invoke-direct {p4, p5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 73
    .line 74
    .line 75
    iput-object p4, p0, LJ4/B;->e:Landroid/os/Handler;

    .line 76
    .line 77
    iput-object p6, p0, LJ4/B;->h:LJ4/D;

    .line 78
    .line 79
    move-object v0, p0

    .line 80
    move-object v1, p1

    .line 81
    move-object v2, p2

    .line 82
    move-object v3, p3

    .line 83
    move-object v4, p5

    .line 84
    move-object v5, p7

    .line 85
    invoke-virtual/range {v0 .. v5}, LJ4/B;->d(Landroid/content/Context;LJ4/w4;Landroid/os/Bundle;Landroid/os/Looper;LJ4/e;)LJ4/B$b;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    iput-object p0, v0, LJ4/B;->c:LJ4/B$b;

    .line 90
    .line 91
    invoke-interface {p0}, LJ4/B$b;->n0()V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public static o0(LZf/q;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    :try_start_0
    invoke-static {p0}, LZf/m;->i1(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, LJ4/B;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    invoke-virtual {p0}, LJ4/B;->release()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catch_0
    move-exception p0

    .line 20
    const-string v0, "MediaController future failed (so we couldn\'t release it)"

    .line 21
    .line 22
    invoke-static {v0, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final A()Lz3/Q;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->A()Lz3/Q;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    sget-object p0, Lz3/Q;->b:Lz3/Q;

    .line 18
    .line 19
    return-object p0
.end method

.method public final B()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->B()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final C()LB3/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->C()LB3/c;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    sget-object p0, LB3/c;->d:LB3/c;

    .line 18
    .line 19
    return-object p0
.end method

.method public final D(Z)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring setDeviceMuted()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->D(Z)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final E(Lz3/y;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    const-string v0, "playlistMetadata must not be null"

    .line 5
    .line 6
    invoke-static {p1, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 10
    .line 11
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const-string p0, "The controller is not connected. Ignoring setPlaylistMetadata()."

    .line 18
    .line 19
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->E(Lz3/y;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final F()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring mute()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->F()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final G()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring increaseDeviceVolume()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->G()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final H()Lz3/P;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    sget-object p0, Lz3/P;->J:Lz3/P;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->H()Lz3/P;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final I()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring seekToNext()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->I()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final J()I
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->J()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public final K()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->K()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    return-wide v0

    .line 17
    :cond_0
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    return-wide v0
.end method

.method public final L()Lz3/F$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    sget-object p0, Lz3/F$a;->b:Lz3/F$a;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->L()Lz3/F$a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final M(Lz3/P;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string v0, "The controller is not connected. Ignoring setTrackSelectionParameters()."

    .line 13
    .line 14
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->M(Lz3/P;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final N()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->N()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    return-wide v0

    .line 17
    :cond_0
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    return-wide v0
.end method

.method public final O()Lz3/W;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->O()Lz3/W;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    sget-object p0, Lz3/W;->d:Lz3/W;

    .line 18
    .line 19
    return-object p0
.end method

.method public final P(Lz3/w;I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring replaceMediaItem()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1, p2}, LJ4/B$b;->P(Lz3/w;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final Q()Lz3/o;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    sget-object p0, Lz3/o;->e:Lz3/o;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->Q()Lz3/o;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final R(II)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring setDeviceVolume()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1, p2}, LJ4/B$b;->R(II)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final S(Lz3/w;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    const-string v0, "mediaItems must not be null"

    .line 5
    .line 6
    invoke-static {p1, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 10
    .line 11
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const-string p0, "The controller is not connected. Ignoring setMediaItems()."

    .line 18
    .line 19
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->S(Lz3/w;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final T(Ljava/util/List;IJ)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;IJ)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    const-string v0, "mediaItems must not be null"

    .line 5
    .line 6
    invoke-static {p1, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    move v1, v0

    .line 11
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_1

    .line 16
    .line 17
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    move v2, v0

    .line 26
    :goto_1
    const-string v3, "items must not contain null, index=%s"

    .line 27
    .line 28
    invoke-static {v1, v3, v2}, LF3/m;->k(ILjava/lang/String;Z)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 35
    .line 36
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    const-string p0, "The controller is not connected. Ignoring setMediaItems()."

    .line 43
    .line 44
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    invoke-interface {p0, p1, p2, p3, p4}, LJ4/B$b;->T(Ljava/util/List;IJ)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final U()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->U()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    return-wide v0

    .line 17
    :cond_0
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    return-wide v0
.end method

.method public final V(ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring addMediaItems()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1, p2}, LJ4/B$b;->V(ILjava/util/List;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final W(Lz3/w;J)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    const-string v0, "mediaItems must not be null"

    .line 5
    .line 6
    invoke-static {p1, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 10
    .line 11
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const-string p0, "The controller is not connected. Ignoring setMediaItem()."

    .line 18
    .line 19
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    invoke-interface {p0, p1, p2, p3}, LJ4/B$b;->W(Lz3/w;J)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final X()Lz3/y;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->X()Lz3/y;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    sget-object p0, Lz3/y;->L:Lz3/y;

    .line 18
    .line 19
    return-object p0
.end method

.method public final Y(Lz3/F$c;)V
    .locals 1

    .line 1
    const-string v0, "listener must not be null"

    .line 2
    .line 3
    invoke-static {p1, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 7
    .line 8
    invoke-interface {p0, p1}, LJ4/B$b;->Y(Lz3/F$c;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final Z()I
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->Z()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, -0x1

    .line 18
    return p0
.end method

.method public final a()Lz3/D;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->a()Lz3/D;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public final a0(II)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring moveMediaItem()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1, p2}, LJ4/B$b;->a0(II)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final b(Lz3/E;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring setPlaybackParameters()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->b(Lz3/E;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final b0(III)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring moveMediaItems()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1, p2, p3}, LJ4/B$b;->b0(III)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final c()Lz3/w;
    .locals 4

    .line 1
    invoke-virtual {p0}, LJ4/B;->getCurrentTimeline()Lz3/M;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-virtual {p0}, LJ4/B;->Z()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const-wide/16 v2, 0x0

    .line 18
    .line 19
    iget-object p0, p0, LJ4/B;->a:Lz3/M$d;

    .line 20
    .line 21
    invoke-virtual {v0, v1, p0, v2, v3}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    iget-object p0, p0, Lz3/M$d;->c:Lz3/w;

    .line 26
    .line 27
    return-object p0
.end method

.method public final c0(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring addMediaItems()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->c0(Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public d(Landroid/content/Context;LJ4/w4;Landroid/os/Bundle;Landroid/os/Looper;LJ4/e;)LJ4/B$b;
    .locals 8

    .line 1
    iget-object v0, p2, LJ4/w4;->a:LJ4/w4$a;

    .line 2
    .line 3
    invoke-interface {v0}, LJ4/w4$a;->B()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v1, LJ4/o1;

    .line 10
    .line 11
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-object v3, p0

    .line 15
    move-object v2, p1

    .line 16
    move-object v4, p2

    .line 17
    move-object v5, p3

    .line 18
    move-object v6, p4

    .line 19
    move-object v7, p5

    .line 20
    invoke-direct/range {v1 .. v7}, LJ4/o1;-><init>(Landroid/content/Context;LJ4/B;LJ4/w4;Landroid/os/Bundle;Landroid/os/Looper;LJ4/e;)V

    .line 21
    .line 22
    .line 23
    return-object v1

    .line 24
    :cond_0
    move-object p5, p4

    .line 25
    move-object p4, p3

    .line 26
    move-object p3, p2

    .line 27
    move-object p2, p0

    .line 28
    new-instance p0, LJ4/e1;

    .line 29
    .line 30
    invoke-direct/range {p0 .. p5}, LJ4/e1;-><init>(Landroid/content/Context;LJ4/B;LJ4/w4;Landroid/os/Bundle;Landroid/os/Looper;)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method

.method public final d0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->d0()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public final e()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final e0(I)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring setDeviceVolume()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->e0(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final f()I
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ4/B;->getCurrentTimeline()Lz3/M;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lz3/M;->o()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final f0(LJ4/i4$g;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring setVideoSurfaceHolder()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->f0(LJ4/i4$g;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final g()Landroid/os/Bundle;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->m0()Landroid/os/Bundle;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    sget-object p0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 18
    .line 19
    return-object p0
.end method

.method public final g0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring seekForward()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->g0()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final getApplicationLooper()Landroid/os/Looper;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/B;->e:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getAudioAttributes()Lz3/f;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    sget-object p0, Lz3/f;->i:Lz3/f;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->getAudioAttributes()Lz3/f;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final getBufferedPercentage()I
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getBufferedPercentage()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public final getBufferedPosition()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getBufferedPosition()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    return-wide v0

    .line 17
    :cond_0
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    return-wide v0
.end method

.method public final getContentBufferedPosition()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getContentBufferedPosition()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    return-wide v0

    .line 17
    :cond_0
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    return-wide v0
.end method

.method public final getContentDuration()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getContentDuration()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    return-wide v0

    .line 17
    :cond_0
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    return-wide v0
.end method

.method public final getContentPosition()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getContentPosition()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    return-wide v0

    .line 17
    :cond_0
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    return-wide v0
.end method

.method public final getCurrentAdGroupIndex()I
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getCurrentAdGroupIndex()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, -0x1

    .line 18
    return p0
.end method

.method public final getCurrentAdIndexInAdGroup()I
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getCurrentAdIndexInAdGroup()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, -0x1

    .line 18
    return p0
.end method

.method public final getCurrentPeriodIndex()I
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getCurrentPeriodIndex()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, -0x1

    .line 18
    return p0
.end method

.method public final getCurrentPosition()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getCurrentPosition()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    return-wide v0

    .line 17
    :cond_0
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    return-wide v0
.end method

.method public final getCurrentTimeline()Lz3/M;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getCurrentTimeline()Lz3/M;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    sget-object p0, Lz3/M;->a:Lz3/M$a;

    .line 18
    .line 19
    return-object p0
.end method

.method public final getDuration()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getDuration()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    return-wide v0

    .line 17
    :cond_0
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    return-wide v0
.end method

.method public final getPlayWhenReady()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getPlayWhenReady()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final getPlaybackParameters()Lz3/E;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getPlaybackParameters()Lz3/E;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    sget-object p0, Lz3/E;->d:Lz3/E;

    .line 18
    .line 19
    return-object p0
.end method

.method public final getPlaybackState()I
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getPlaybackState()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method public final getPlaybackSuppressionReason()I
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getPlaybackSuppressionReason()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public final getRepeatMode()I
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getRepeatMode()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public final getShuffleModeEnabled()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getShuffleModeEnabled()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final getTotalBufferedDuration()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getTotalBufferedDuration()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    return-wide v0

    .line 17
    :cond_0
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    return-wide v0
.end method

.method public final getVolume()F
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->getVolume()F

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_0
    const/high16 p0, 0x3f800000    # 1.0f

    .line 18
    .line 19
    return p0
.end method

.method public final h(I)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ4/B;->L()Lz3/F$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lz3/F$a;->a(I)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final h0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring seekBack()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->h0()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final i()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LJ4/B;->getCurrentTimeline()Lz3/M;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, LJ4/B;->Z()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const-wide/16 v2, 0x0

    .line 19
    .line 20
    iget-object p0, p0, LJ4/B;->a:Lz3/M$d;

    .line 21
    .line 22
    invoke-virtual {v0, v1, p0, v2, v3}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    iget-boolean p0, p0, Lz3/M$d;->j:Z

    .line 27
    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public final i0()Lz3/y;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->i0()Lz3/y;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    sget-object p0, Lz3/y;->L:Lz3/y;

    .line 18
    .line 19
    return-object p0
.end method

.method public final isLoading()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->isLoading()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final isPlaying()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->isPlaying()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final isPlayingAd()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->isPlayingAd()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final j(F)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring setPlaybackSpeed()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->j(F)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final j0(Ljava/util/List;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    const-string v0, "mediaItems must not be null"

    .line 5
    .line 6
    invoke-static {p1, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    move v1, v0

    .line 11
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_1

    .line 16
    .line 17
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    move v2, v0

    .line 26
    :goto_1
    const-string v3, "items must not contain null, index=%s"

    .line 27
    .line 28
    invoke-static {v1, v3, v2}, LF3/m;->k(ILjava/lang/String;Z)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 35
    .line 36
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    const-string p0, "The controller is not connected. Ignoring setMediaItems()."

    .line 43
    .line 44
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    invoke-interface {p0, p1}, LJ4/B$b;->j0(Ljava/util/List;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final k()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LJ4/B;->getCurrentTimeline()Lz3/M;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, LJ4/B;->Z()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const-wide/16 v2, 0x0

    .line 19
    .line 20
    iget-object p0, p0, LJ4/B;->a:Lz3/M$d;

    .line 21
    .line 22
    invoke-virtual {v0, v1, p0, v2, v3}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    iget-boolean p0, p0, Lz3/M$d;->i:Z

    .line 27
    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public final k0()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LJ4/B$b;->k0()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    return-wide v0

    .line 17
    :cond_0
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    return-wide v0
.end method

.method public final l()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring clearMediaItems()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->l()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final l0()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LJ4/B;->getCurrentTimeline()Lz3/M;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, LJ4/B;->Z()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const-wide/16 v2, 0x0

    .line 19
    .line 20
    iget-object p0, p0, LJ4/B;->a:Lz3/M$d;

    .line 21
    .line 22
    invoke-virtual {v0, v1, p0, v2, v3}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Lz3/M$d;->a()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    return p0

    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    return p0
.end method

.method public final m(Lz3/F$c;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    const-string v0, "listener must not be null"

    .line 5
    .line 6
    invoke-static {p1, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 10
    .line 11
    invoke-interface {p0, p1}, LJ4/B$b;->m(Lz3/F$c;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final m0()V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LJ4/B;->e:Landroid/os/Handler;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    move v0, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 18
    .line 19
    .line 20
    iget-boolean v0, p0, LJ4/B;->g:Z

    .line 21
    .line 22
    xor-int/2addr v0, v2

    .line 23
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 24
    .line 25
    .line 26
    iput-boolean v2, p0, LJ4/B;->g:Z

    .line 27
    .line 28
    iget-object p0, p0, LJ4/B;->h:LJ4/D;

    .line 29
    .line 30
    iput-boolean v2, p0, LJ4/D;->k:Z

    .line 31
    .line 32
    iget-object v0, p0, LJ4/D;->j:LJ4/B;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0, v0}, LZf/b;->l(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public final n()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring seekToPreviousMediaItem()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->n()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final n0(LC3/o;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC3/o<",
            "LJ4/B$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LJ4/B;->e:Landroid/os/Handler;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, LJ4/B;->d:LJ4/B$a;

    .line 20
    .line 21
    invoke-interface {p1, p0}, LC3/o;->accept(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final o(IZ)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring setDeviceMuted()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1, p2}, LJ4/B$b;->o(IZ)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final p()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring decreaseDeviceVolume()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->p()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final p0(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/B;->e:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {p0, p1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final pause()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring pause()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->pause()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final play()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring play()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->play()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final prepare()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring prepare()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->prepare()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final q(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring increaseDeviceVolume()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->q(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/r4;",
            "Landroid/os/Bundle;",
            ")",
            "LZf/q<",
            "LJ4/v4;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget v0, p1, LJ4/r4;->a:I

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    const-string v1, "command must be a custom command"

    .line 12
    .line 13
    invoke-static {v1, v0}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 17
    .line 18
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-interface {p0, p1, p2}, LJ4/B$b;->p0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    const/16 p0, -0x64

    .line 30
    .line 31
    invoke-static {p0}, LF9/i;->e(I)LZf/o;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public final r(Lz3/w;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    const-string v0, "mediaItems must not be null"

    .line 5
    .line 6
    invoke-static {p1, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 10
    .line 11
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const-string p0, "The controller is not connected. Ignoring setMediaItem()."

    .line 18
    .line 19
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->r(Lz3/w;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final r0()V
    .locals 1

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, LJ4/B;->e:Landroid/os/Handler;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-ne v0, p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    :goto_0
    const-string v0, "MediaController method is called from a wrong thread. See javadoc of MediaController for details."

    .line 17
    .line 18
    invoke-static {v0, p0}, LF3/m;->x(Ljava/lang/String;Z)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final release()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, LJ4/B;->b:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_2

    .line 9
    .line 10
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v1, "Release "

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v1, " [AndroidXMedia3/1.10.1] ["

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    sget-object v1, LC3/d0;->e:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v1, "] ["

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    sget-object v1, Lz3/x;->a:Ljava/util/HashSet;

    .line 44
    .line 45
    const-class v1, Lz3/x;

    .line 46
    .line 47
    monitor-enter v1

    .line 48
    :try_start_0
    sget-object v2, Lz3/x;->b:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    monitor-exit v1

    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v1, "]"

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-static {v0}, LC3/x;->f(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const/4 v0, 0x1

    .line 67
    iput-boolean v0, p0, LJ4/B;->b:Z

    .line 68
    .line 69
    iget-object v1, p0, LJ4/B;->e:Landroid/os/Handler;

    .line 70
    .line 71
    const/4 v2, 0x0

    .line 72
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :try_start_1
    iget-object v1, p0, LJ4/B;->c:LJ4/B$b;

    .line 76
    .line 77
    invoke-interface {v1}, LJ4/B$b;->release()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :catch_0
    move-exception v1

    .line 82
    const-string v2, "Exception while releasing impl"

    .line 83
    .line 84
    invoke-static {v2, v1}, LC3/x;->c(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 85
    .line 86
    .line 87
    :goto_0
    iget-boolean v1, p0, LJ4/B;->g:Z

    .line 88
    .line 89
    if-eqz v1, :cond_2

    .line 90
    .line 91
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    iget-object v2, p0, LJ4/B;->e:Landroid/os/Handler;

    .line 96
    .line 97
    invoke-virtual {v2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    if-ne v1, v2, :cond_1

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_1
    const/4 v0, 0x0

    .line 105
    :goto_1
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 106
    .line 107
    .line 108
    iget-object v0, p0, LJ4/B;->d:LJ4/B$a;

    .line 109
    .line 110
    invoke-interface {v0, p0}, LJ4/B$a;->l(LJ4/B;)V

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_2
    iput-boolean v0, p0, LJ4/B;->g:Z

    .line 115
    .line 116
    iget-object p0, p0, LJ4/B;->h:LJ4/D;

    .line 117
    .line 118
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    new-instance v0, Ljava/lang/SecurityException;

    .line 122
    .line 123
    const-string v1, "Session rejected the connection request."

    .line 124
    .line 125
    invoke-direct {v0, v1}, Ljava/lang/SecurityException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, v0}, LZf/b;->m(Ljava/lang/Throwable;)Z

    .line 129
    .line 130
    .line 131
    :goto_2
    return-void

    .line 132
    :catchall_0
    move-exception p0

    .line 133
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 134
    throw p0
.end method

.method public final s(IILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring replaceMediaItems()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1, p2, p3}, LJ4/B$b;->s(IILjava/util/List;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final seekTo(IJ)V
    .locals 1

    .line 5
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 6
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    invoke-interface {p0}, LJ4/B$b;->k()Z

    move-result v0

    if-nez v0, :cond_0

    .line 7
    const-string p0, "The controller is not connected. Ignoring seekTo()."

    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    return-void

    .line 8
    :cond_0
    invoke-interface {p0, p1, p2, p3}, LJ4/B$b;->seekTo(IJ)V

    return-void
.end method

.method public final seekTo(J)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    invoke-interface {p0}, LJ4/B$b;->k()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    const-string p0, "The controller is not connected. Ignoring seekTo()."

    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    invoke-interface {p0, p1, p2}, LJ4/B$b;->seekTo(J)V

    return-void
.end method

.method public final seekToDefaultPosition()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    invoke-interface {p0}, LJ4/B$b;->k()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    const-string p0, "The controller is not connected. Ignoring seekTo()."

    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->seekToDefaultPosition()V

    return-void
.end method

.method public final seekToDefaultPosition(I)V
    .locals 1

    .line 5
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 6
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    invoke-interface {p0}, LJ4/B$b;->k()Z

    move-result v0

    if-nez v0, :cond_0

    .line 7
    const-string p0, "The controller is not connected. Ignoring seekTo()."

    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    return-void

    .line 8
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->seekToDefaultPosition(I)V

    return-void
.end method

.method public final setPlayWhenReady(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0, p1}, LJ4/B$b;->setPlayWhenReady(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final setRepeatMode(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring setRepeatMode()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->setRepeatMode(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final setShuffleModeEnabled(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring setShuffleMode()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->setShuffleModeEnabled(Z)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final setVideoSurface(Landroid/view/Surface;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring setVideoSurface()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->setVideoSurface(Landroid/view/Surface;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final setVolume(F)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    cmpl-float v0, p1, v0

    .line 6
    .line 7
    if-ltz v0, :cond_0

    .line 8
    .line 9
    const/high16 v0, 0x3f800000    # 1.0f

    .line 10
    .line 11
    cmpg-float v0, p1, v0

    .line 12
    .line 13
    if-gtz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    const-string v1, "volume must be between 0 and 1"

    .line 19
    .line 20
    invoke-static {v1, v0}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 24
    .line 25
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    const-string p0, "The controller is not connected. Ignoring setVolume()."

    .line 32
    .line 33
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    invoke-interface {p0, p1}, LJ4/B$b;->setVolume(F)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final stop()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring stop()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->stop()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final t(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring removeMediaItem()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->t(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final u(Lz3/f;Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring setAudioAttributes()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1, p2}, LJ4/B$b;->u(Lz3/f;Z)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final v(II)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring removeMediaItems()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1, p2}, LJ4/B$b;->v(II)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final w()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring seekToPrevious()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->w()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final x()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring unmute()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->x()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final y()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring seekToNextMediaItem()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0}, LJ4/B$b;->y()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final z(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/B;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/B;->c:LJ4/B$b;

    .line 5
    .line 6
    invoke-interface {p0}, LJ4/B$b;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string p0, "The controller is not connected. Ignoring decreaseDeviceVolume()."

    .line 13
    .line 14
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p0, p1}, LJ4/B$b;->z(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
