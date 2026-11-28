.class public final LM0/B;
.super LM0/g;
.source "MusicApp"


# instance fields
.field public final e:LM0/g;

.field public final f:Z

.field public final g:Z

.field public h:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final i:J


# direct methods
.method public constructor <init>(LM0/g;Loi/l;ZZ)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM0/g;",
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
    sget-object v0, LM0/l;->e:LM0/l;

    .line 4
    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    invoke-direct {p0, v1, v2, v0}, LM0/g;-><init>(JLM0/l;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, LM0/B;->e:LM0/g;

    .line 11
    .line 12
    iput-boolean p3, p0, LM0/B;->f:Z

    .line 13
    .line 14
    iput-boolean p4, p0, LM0/B;->g:Z

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, LM0/g;->e()Loi/l;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-nez p1, :cond_1

    .line 23
    .line 24
    :cond_0
    sget-object p1, LM0/n;->j:LM0/a;

    .line 25
    .line 26
    iget-object p1, p1, LM0/b;->e:Loi/l;

    .line 27
    .line 28
    :cond_1
    invoke-static {p2, p1, p3}, LM0/n;->k(Loi/l;Loi/l;Z)Loi/l;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, LM0/B;->h:Loi/l;

    .line 33
    .line 34
    invoke-static {}, LF2/a;->e()J

    .line 35
    .line 36
    .line 37
    move-result-wide p1

    .line 38
    iput-wide p1, p0, LM0/B;->i:J

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LM0/g;->c:Z

    .line 3
    .line 4
    iget-boolean v0, p0, LM0/B;->g:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, LM0/B;->e:LM0/g;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, LM0/g;->c()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final d()LM0/l;
    .locals 0

    .line 1
    invoke-virtual {p0}, LM0/B;->v()LM0/g;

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
    iget-object p0, p0, LM0/B;->h:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, LM0/B;->v()LM0/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LM0/g;->f()Z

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
    invoke-virtual {p0}, LM0/B;->v()LM0/g;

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
    const/4 p0, 0x0

    .line 2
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
    invoke-virtual {p0}, LM0/B;->v()LM0/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LM0/g;->m()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final n(LM0/w;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM0/B;->v()LM0/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, LM0/g;->n(LM0/w;)V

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
    iget-object v0, p0, LM0/B;->h:Loi/l;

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
    iget-boolean v0, p0, LM0/B;->f:Z

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, LM0/B;->v()LM0/g;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p0, v0}, LM0/g;->u(Loi/l;)LM0/g;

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
    invoke-virtual {p0}, LM0/B;->v()LM0/g;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p0, p1}, LM0/g;->u(Loi/l;)LM0/g;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public final v()LM0/g;
    .locals 0

    .line 1
    iget-object p0, p0, LM0/B;->e:LM0/g;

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
