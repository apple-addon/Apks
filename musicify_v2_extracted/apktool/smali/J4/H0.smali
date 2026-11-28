.class public final synthetic LJ4/H0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LJ4/z1$a;
.implements LJ4/G2$e;
.implements LJ4/i4$f;
.implements LPd/b$a;
.implements LDh/g;
.implements LDh/e;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/H0;->a:Ljava/lang/Object;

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
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/H0;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/settings/fragment/e;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 8
    .line 9
    const/4 v1, 0x6

    .line 10
    invoke-virtual {v0, p1, v1}, LKa/c;->t(Lcom/apple/android/medialibrary/results/l;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/e;->u1()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/H0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/pushnotifications/InappQueryResultAddOn;

    .line 4
    .line 5
    check-cast p1, Ld8/a;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/pushnotifications/InappQueryResultAddOn;->a(Lcom/apple/android/music/pushnotifications/InappQueryResultAddOn;Ld8/a;)Lzh/m;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public c(LJ4/q2$d;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/H0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lz3/F$a;

    .line 4
    .line 5
    invoke-interface {p1, p2, p0}, LJ4/q2$d;->h(ILz3/F$a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public d()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/H0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LNd/l;

    .line 4
    .line 5
    iget-object p0, p0, LNd/l;->i:LOd/c;

    .line 6
    .line 7
    invoke-interface {p0}, LOd/c;->a()V

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public f(LJ4/e1;)V
    .locals 5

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
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p1, LJ4/e1;->k:LF/b;

    .line 9
    .line 10
    invoke-virtual {v0}, LF/b;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    iget-object v0, p1, LJ4/e1;->q:LJ4/m4;

    .line 17
    .line 18
    iget-object v0, v0, LJ4/m4;->c:LJ4/u4;

    .line 19
    .line 20
    iget-wide v1, v0, LJ4/u4;->c:J

    .line 21
    .line 22
    iget-object p0, p0, LJ4/H0;->a:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, LJ4/u4;

    .line 25
    .line 26
    iget-wide v3, p0, LJ4/u4;->c:J

    .line 27
    .line 28
    cmp-long v1, v1, v3

    .line 29
    .line 30
    if-gez v1, :cond_2

    .line 31
    .line 32
    invoke-static {p0, v0}, LJ4/k4;->a(LJ4/u4;LJ4/u4;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget-object v0, p1, LJ4/e1;->q:LJ4/m4;

    .line 40
    .line 41
    invoke-virtual {v0, p0}, LJ4/m4;->j(LJ4/u4;)LJ4/m4;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    iput-object p0, p1, LJ4/e1;->q:LJ4/m4;

    .line 46
    .line 47
    :cond_2
    :goto_0
    return-void
.end method

.method public g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LJ4/b2;

    .line 2
    .line 3
    new-instance v0, LJ4/Z3;

    .line 4
    .line 5
    invoke-direct {v0, p2, p3}, LJ4/Z3;-><init>(LJ4/q2$e;I)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LJ4/H0;->a:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/i4$f;

    .line 11
    .line 12
    invoke-static {p1, p2, p3, p0, v0}, LJ4/i4;->j1(LJ4/G2;LJ4/q2$e;ILJ4/i4$f;LC3/o;)LZf/q;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/H0;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/m4;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/m4;->g:Lz3/E;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lz3/F$c;->onPlaybackParametersChanged(Lz3/E;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
