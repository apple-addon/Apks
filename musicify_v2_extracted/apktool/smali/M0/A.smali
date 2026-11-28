.class public final LM0/A;
.super LM0/b;
.source "MusicApp"


# instance fields
.field public final o:LM0/b;

.field public final p:Z

.field public final q:Z

.field public r:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public s:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final t:J


# direct methods
.method public constructor <init>(LM0/b;Loi/l;Loi/l;ZZ)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM0/b;",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;ZZ)V"
        }
    .end annotation

    .line 1
    sget-object v0, LM0/n;->a:LCk/J;

    .line 2
    .line 3
    sget-object v4, LM0/l;->e:LM0/l;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, LM0/b;->y()Loi/l;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    :cond_0
    sget-object v0, LM0/n;->j:LM0/a;

    .line 14
    .line 15
    iget-object v0, v0, LM0/b;->e:Loi/l;

    .line 16
    .line 17
    :cond_1
    invoke-static {p2, v0, p4}, LM0/n;->k(Loi/l;Loi/l;Z)Loi/l;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    invoke-virtual {p1}, LM0/b;->i()Loi/l;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    if-nez p2, :cond_3

    .line 28
    .line 29
    :cond_2
    sget-object p2, LM0/n;->j:LM0/a;

    .line 30
    .line 31
    iget-object p2, p2, LM0/b;->f:Loi/l;

    .line 32
    .line 33
    :cond_3
    invoke-static {p3, p2}, LM0/n;->l(Loi/l;Loi/l;)Loi/l;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    const-wide/16 v2, 0x0

    .line 38
    .line 39
    move-object v1, p0

    .line 40
    invoke-direct/range {v1 .. v6}, LM0/b;-><init>(JLM0/l;Loi/l;Loi/l;)V

    .line 41
    .line 42
    .line 43
    iput-object p1, v1, LM0/A;->o:LM0/b;

    .line 44
    .line 45
    iput-boolean p4, v1, LM0/A;->p:Z

    .line 46
    .line 47
    iput-boolean p5, v1, LM0/A;->q:Z

    .line 48
    .line 49
    iget-object p0, v1, LM0/b;->e:Loi/l;

    .line 50
    .line 51
    iput-object p0, v1, LM0/A;->r:Loi/l;

    .line 52
    .line 53
    iget-object p0, v1, LM0/b;->f:Loi/l;

    .line 54
    .line 55
    iput-object p0, v1, LM0/A;->s:Loi/l;

    .line 56
    .line 57
    invoke-static {}, LF2/a;->e()J

    .line 58
    .line 59
    .line 60
    move-result-wide p0

    .line 61
    iput-wide p0, v1, LM0/A;->t:J

    .line 62
    .line 63
    return-void
.end method


# virtual methods
.method public final B(LF/L;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF/L<",
            "LM0/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, LH1/a;->p()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    throw p0
.end method

.method public final C(Loi/l;Loi/l;)LM0/b;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;)",
            "LM0/b;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM0/A;->r:Loi/l;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {p1, v0, v1}, LM0/n;->k(Loi/l;Loi/l;Z)Loi/l;

    .line 5
    .line 6
    .line 7
    move-result-object v4

    .line 8
    iget-object p1, p0, LM0/A;->s:Loi/l;

    .line 9
    .line 10
    invoke-static {p2, p1}, LM0/n;->l(Loi/l;Loi/l;)Loi/l;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    iget-boolean p1, p0, LM0/A;->p:Z

    .line 15
    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, LM0/A;->D()LM0/b;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const/4 p1, 0x0

    .line 23
    invoke-virtual {p0, p1, v5}, LM0/b;->C(Loi/l;Loi/l;)LM0/b;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    new-instance v2, LM0/A;

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    const/4 v7, 0x1

    .line 31
    invoke-direct/range {v2 .. v7}, LM0/A;-><init>(LM0/b;Loi/l;Loi/l;ZZ)V

    .line 32
    .line 33
    .line 34
    return-object v2

    .line 35
    :cond_0
    invoke-virtual {p0}, LM0/A;->D()LM0/b;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0, v4, v5}, LM0/b;->C(Loi/l;Loi/l;)LM0/b;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public final D()LM0/b;
    .locals 0

    .line 1
    iget-object p0, p0, LM0/A;->o:LM0/b;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    sget-object p0, LM0/n;->j:LM0/a;

    .line 6
    .line 7
    :cond_0
    return-object p0
.end method

.method public final c()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LM0/g;->c:Z

    .line 3
    .line 4
    iget-boolean v0, p0, LM0/A;->q:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, LM0/A;->o:LM0/b;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, LM0/b;->c()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final d()LM0/l;
    .locals 0

    .line 1
    invoke-virtual {p0}, LM0/A;->D()LM0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LM0/g;->d()LM0/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final e()Loi/l;
    .locals 0

    .line 1
    iget-object p0, p0, LM0/A;->r:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, LM0/A;->D()LM0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LM0/b;->f()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final g()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LM0/A;->D()LM0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LM0/g;->g()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final h()I
    .locals 0

    .line 1
    invoke-virtual {p0}, LM0/A;->D()LM0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LM0/b;->h()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final i()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LM0/A;->s:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final k()V
    .locals 0

    .line 1
    invoke-static {}, LH1/a;->p()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    throw p0
.end method

.method public final l()V
    .locals 0

    .line 1
    invoke-static {}, LH1/a;->p()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    throw p0
.end method

.method public final m()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM0/A;->D()LM0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LM0/b;->m()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final n(LM0/w;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM0/A;->D()LM0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, LM0/b;->n(LM0/w;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final r(LM0/l;)V
    .locals 0

    .line 1
    invoke-static {}, LH1/a;->p()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    throw p0
.end method

.method public final s(J)V
    .locals 0

    .line 1
    invoke-static {}, LH1/a;->p()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    throw p0
.end method

.method public final t(I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM0/A;->D()LM0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, LM0/b;->t(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final u(Loi/l;)LM0/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;)",
            "LM0/g;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM0/A;->r:Loi/l;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {p1, v0, v1}, LM0/n;->k(Loi/l;Loi/l;Z)Loi/l;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-boolean v0, p0, LM0/A;->p:Z

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, LM0/A;->D()LM0/b;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p0, v0}, LM0/b;->u(Loi/l;)LM0/g;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {p0, p1, v1}, LM0/n;->g(LM0/g;Loi/l;Z)LM0/g;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    invoke-virtual {p0}, LM0/A;->D()LM0/b;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p0, p1}, LM0/b;->u(Loi/l;)LM0/g;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public final w()LM0/i;
    .locals 0

    .line 1
    invoke-virtual {p0}, LM0/A;->D()LM0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LM0/b;->w()LM0/i;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final x()LF/L;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LF/L<",
            "LM0/w;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LM0/A;->D()LM0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LM0/b;->x()LF/L;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final y()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LM0/A;->r:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method
