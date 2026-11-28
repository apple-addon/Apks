.class public final synthetic LJ4/P2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/a3$g;
.implements LJ4/i4$f;
.implements LDh/c;
.implements Lcom/google/android/exoplayer2/trackselection/TrackSelectionUtil$AdaptiveTrackSelectionFactory;
.implements LVe/b;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/P2;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    check-cast p2, Ljava/util/List;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/P2;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 8
    .line 9
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->u(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Lcom/apple/android/medialibrary/results/l;Ljava/util/List;)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public c(LVe/k;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/P2;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lvg/p;

    .line 4
    .line 5
    invoke-virtual {p0}, Lvg/p;->call()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LVe/k;

    .line 10
    .line 11
    return-object p0
.end method

.method public createAdaptiveTrackSelection(Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;)Lcom/google/android/exoplayer2/trackselection/TrackSelection;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/P2;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/google/android/exoplayer2/trackselection/FixedTrackSelection$Factory;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/trackselection/FixedTrackSelection$Factory;->a(Lcom/google/android/exoplayer2/trackselection/FixedTrackSelection$Factory;Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;)Lcom/google/android/exoplayer2/trackselection/TrackSelection;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public f(LJ4/q2$e;)V
    .locals 1

    .line 1
    iget-object p0, p0, LJ4/P2;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/a3;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/a3;->f:LJ4/G2;

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p0, p1, v0}, LJ4/G2;->m(LJ4/q2$e;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LJ4/b2;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    iget-object v0, p1, LJ4/b2;->H:LJ4/A1$b$b;

    .line 8
    .line 9
    iget-object v1, p1, LJ4/b2;->G:LJ4/A1$b;

    .line 10
    .line 11
    iget-object p0, p0, LJ4/P2;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Ljava/lang/String;

    .line 14
    .line 15
    invoke-interface {v0, v1, p3, p0}, LJ4/A1$b$b;->o(LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;)LZf/o;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    new-instance p3, LJ4/W1;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-direct {p3, p1, p0, p2, v0}, LJ4/W1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 23
    .line 24
    .line 25
    new-instance p2, LJ4/U1;

    .line 26
    .line 27
    invoke-direct {p2, p1}, LJ4/U1;-><init>(LJ4/b2;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p3, p2}, LZf/o;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method
