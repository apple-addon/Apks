.class public final LU/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LW/o0;


# instance fields
.field public final a:Lz0/M;

.field public final synthetic b:LU/L;

.field public final synthetic c:Z


# direct methods
.method public constructor <init>(LU/L;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU/f;->b:LU/L;

    .line 5
    .line 6
    iput-boolean p2, p0, LU/f;->c:Z

    .line 7
    .line 8
    new-instance p2, LFj/m;

    .line 9
    .line 10
    const/4 v0, 0x3

    .line 11
    invoke-direct {p2, p1, v0}, LFj/m;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    invoke-static {p2}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, LU/f;->a:Lz0/M;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    .line 1
    iget-object p0, p0, LU/f;->b:LU/L;

    .line 2
    .line 3
    invoke-virtual {p0}, LU/L;->j()LU/w;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LU/w;->d()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0}, LU/L;->j()LU/w;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, LU/w;->f()I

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
    iget-object p0, p0, LU/f;->b:LU/L;

    .line 2
    .line 3
    invoke-virtual {p0}, LU/L;->h()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, LU/L;->i()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {p0}, LU/L;->d()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    mul-int/lit16 v0, v0, 0x1f4

    .line 18
    .line 19
    add-int/2addr v0, v1

    .line 20
    int-to-float p0, v0

    .line 21
    const/16 v0, 0x64

    .line 22
    .line 23
    int-to-float v0, v0

    .line 24
    add-float/2addr p0, v0

    .line 25
    return p0

    .line 26
    :cond_0
    mul-int/lit16 v0, v0, 0x1f4

    .line 27
    .line 28
    add-int/2addr v0, v1

    .line 29
    int-to-float p0, v0

    .line 30
    return p0
.end method

.method public final c()Lw1/d;
    .locals 2

    .line 1
    iget-object v0, p0, LU/f;->a:Lz0/M;

    .line 2
    .line 3
    iget-boolean p0, p0, LU/f;->c:Z

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    new-instance p0, Lw1/d;

    .line 9
    .line 10
    invoke-virtual {v0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-direct {p0, v0, v1}, Lw1/d;-><init>(II)V

    .line 21
    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    new-instance p0, Lw1/d;

    .line 25
    .line 26
    invoke-virtual {v0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/Number;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-direct {p0, v1, v0}, Lw1/d;-><init>(II)V

    .line 37
    .line 38
    .line 39
    return-object p0
.end method

.method public final d(ILW/r0$a;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, LU/L;->x:LL0/u;

    .line 2
    .line 3
    iget-object p0, p0, LU/f;->b:LU/L;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    new-instance v0, LU/M;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v0, p0, p1, v2, v1}, LU/M;-><init>(LU/L;IILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    sget-object p1, LK/O0;->Default:LK/O0;

    .line 16
    .line 17
    invoke-virtual {p0, p1, v0, p2}, LU/L;->a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 22
    .line 23
    if-ne p0, p1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    :goto_0
    if-ne p0, p1, :cond_1

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method

.method public final e()I
    .locals 4

    .line 1
    iget-object p0, p0, LU/f;->b:LU/L;

    .line 2
    .line 3
    invoke-virtual {p0}, LU/L;->j()LU/w;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LU/w;->a()LO/D0;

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
    invoke-virtual {p0}, LU/L;->j()LU/w;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, LU/w;->c()J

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
    invoke-virtual {p0}, LU/L;->j()LU/w;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-interface {p0}, LU/w;->c()J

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
    .locals 1

    .line 1
    iget-object p0, p0, LU/f;->b:LU/L;

    .line 2
    .line 3
    invoke-virtual {p0}, LU/L;->h()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, LU/L;->i()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    mul-int/lit16 v0, v0, 0x1f4

    .line 12
    .line 13
    add-int/2addr v0, p0

    .line 14
    int-to-float p0, v0

    .line 15
    return p0
.end method
