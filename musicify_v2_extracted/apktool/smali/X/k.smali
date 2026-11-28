.class public final LX/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LW/o0;


# instance fields
.field public final synthetic a:LX/d;

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(LX/d;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX/k;->a:LX/d;

    .line 5
    .line 6
    iput-boolean p2, p0, LX/k;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    .line 1
    iget-object p0, p0, LX/k;->a:LX/d;

    .line 2
    .line 3
    invoke-virtual {p0}, LX/U;->n()LX/B;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LX/B;->d()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0}, LX/U;->n()LX/B;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, LX/B;->f()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    add-int/2addr p0, v0

    .line 20
    return p0
.end method

.method public final b()F
    .locals 2

    .line 1
    iget-object p0, p0, LX/k;->a:LX/d;

    .line 2
    .line 3
    invoke-virtual {p0}, LX/U;->n()LX/B;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, LX/d;->o()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    invoke-static {v0, p0}, LX/X;->a(LX/B;I)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    long-to-float p0, v0

    .line 16
    return p0
.end method

.method public final c()Lw1/d;
    .locals 2

    .line 1
    iget-boolean v0, p0, LX/k;->b:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object p0, p0, LX/k;->a:LX/d;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lw1/d;

    .line 9
    .line 10
    invoke-virtual {p0}, LX/d;->o()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-direct {v0, p0, v1}, Lw1/d;-><init>(II)V

    .line 15
    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    new-instance v0, Lw1/d;

    .line 19
    .line 20
    invoke-virtual {p0}, LX/d;->o()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    invoke-direct {v0, v1, p0}, Lw1/d;-><init>(II)V

    .line 25
    .line 26
    .line 27
    return-object v0
.end method

.method public final d(ILW/r0$a;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object p0, p0, LX/k;->a:LX/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, LX/V;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, LX/V;-><init>(LX/d;ILkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LK/O0;->Default:LK/O0;

    .line 13
    .line 14
    invoke-virtual {p0, p1, v0, p2}, LX/U;->a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 19
    .line 20
    if-ne p0, p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    :goto_0
    if-ne p0, p1, :cond_1

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method

.method public final e()I
    .locals 4

    .line 1
    iget-object p0, p0, LX/k;->a:LX/d;

    .line 2
    .line 3
    invoke-virtual {p0}, LX/U;->n()LX/B;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LX/B;->a()LO/D0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, LO/D0;->Vertical:LO/D0;

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, LX/U;->n()LX/B;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, LX/B;->c()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    const-wide v2, 0xffffffffL

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    and-long/2addr v0, v2

    .line 29
    :goto_0
    long-to-int p0, v0

    .line 30
    return p0

    .line 31
    :cond_0
    invoke-virtual {p0}, LX/U;->n()LX/B;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-interface {p0}, LX/B;->c()J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    const/16 p0, 0x20

    .line 40
    .line 41
    shr-long/2addr v0, p0

    .line 42
    goto :goto_0
.end method

.method public final f()F
    .locals 2

    .line 1
    iget-object p0, p0, LX/k;->a:LX/d;

    .line 2
    .line 3
    invoke-static {p0}, LJ2/a;->c(LX/U;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    long-to-float p0, v0

    .line 8
    return p0
.end method
