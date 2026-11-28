.class public final Lw0/n4;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Z

.field public final b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lw0/o4;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public c:LI/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lx0/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lx0/v<",
            "Lw0/o4;",
            ">;"
        }
    .end annotation
.end field

.field public e:LI/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/E<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public f:LI/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/E<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLoi/a;Loi/a;Lw0/o4;Loi/l;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lw0/n4;->a:Z

    .line 5
    .line 6
    iput-object p5, p0, Lw0/n4;->b:Loi/l;

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    sget-object p1, Lw0/o4;->PartiallyExpanded:Lw0/o4;

    .line 11
    .line 12
    if-eq p4, p1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 16
    .line 17
    const-string p1, "The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true."

    .line 18
    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :cond_1
    :goto_0
    sget-object p1, Lw0/k4;->b:LI/R0;

    .line 24
    .line 25
    iput-object p1, p0, Lw0/n4;->c:LI/l;

    .line 26
    .line 27
    new-instance v0, Lx0/v;

    .line 28
    .line 29
    new-instance v2, Lbb/a;

    .line 30
    .line 31
    const/4 p1, 0x7

    .line 32
    invoke-direct {v2, p2, p1}, Lbb/a;-><init>(Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    new-instance v4, LI/A0;

    .line 36
    .line 37
    const/16 p1, 0x11

    .line 38
    .line 39
    invoke-direct {v4, p0, p1}, LI/A0;-><init>(Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    move-object v3, p3

    .line 43
    move-object v1, p4

    .line 44
    move-object v5, p5

    .line 45
    invoke-direct/range {v0 .. v5}, Lx0/v;-><init>(Lw0/o4;Lbb/a;Loi/a;LI/A0;Loi/l;)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lw0/n4;->d:Lx0/v;

    .line 49
    .line 50
    invoke-static {}, LI/m;->d()LI/j0;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, Lw0/n4;->e:LI/E;

    .line 55
    .line 56
    invoke-static {}, LI/m;->d()LI/j0;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iput-object p1, p0, Lw0/n4;->f:LI/E;

    .line 61
    .line 62
    return-void
.end method

.method public static a(Lw0/n4;Lw0/o4;LI/E;Lgi/i;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lw0/n4;->d:Lx0/v;

    .line 2
    .line 3
    iget-object v0, v0, Lx0/v;->k:Lz0/z0;

    .line 4
    .line 5
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    new-instance v1, Lw0/m4;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v1, p0, v0, p2, v2}, Lw0/m4;-><init>(Lw0/n4;FLI/E;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lw0/n4;->d:Lx0/v;

    .line 19
    .line 20
    sget-object p2, LK/O0;->Default:LK/O0;

    .line 21
    .line 22
    invoke-virtual {p0, p1, p2, v1, p3}, Lx0/v;->b(Ljava/lang/Object;LK/O0;Loi/r;Lgi/c;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 27
    .line 28
    if-ne p0, p1, :cond_0

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method


# virtual methods
.method public final b(Lgi/i;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lw0/o4;->Expanded:Lw0/o4;

    .line 2
    .line 3
    iget-object v1, p0, Lw0/n4;->b:Loi/l;

    .line 4
    .line 5
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iget-object v1, p0, Lw0/n4;->e:LI/E;

    .line 18
    .line 19
    invoke-static {p0, v0, v1, p1}, Lw0/n4;->a(Lw0/n4;Lw0/o4;LI/E;Lgi/i;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 24
    .line 25
    if-ne p0, p1, :cond_0

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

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

.method public final c(Lgi/i;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lw0/o4;->Hidden:Lw0/o4;

    .line 2
    .line 3
    iget-object v1, p0, Lw0/n4;->b:Loi/l;

    .line 4
    .line 5
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iget-object v1, p0, Lw0/n4;->f:LI/E;

    .line 18
    .line 19
    invoke-static {p0, v0, v1, p1}, Lw0/n4;->a(Lw0/n4;Lw0/o4;LI/E;Lgi/i;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 24
    .line 25
    if-ne p0, p1, :cond_0

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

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

.method public final d()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lw0/n4;->d:Lx0/v;

    .line 2
    .line 3
    iget-object p0, p0, Lx0/v;->g:Lz0/C0;

    .line 4
    .line 5
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v0, Lw0/o4;->Hidden:Lw0/o4;

    .line 10
    .line 11
    if-eq p0, v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public final e(Lgi/i;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lw0/n4;->a:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    sget-object v0, Lw0/o4;->PartiallyExpanded:Lw0/o4;

    .line 6
    .line 7
    iget-object v1, p0, Lw0/n4;->b:Loi/l;

    .line 8
    .line 9
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    iget-object v1, p0, Lw0/n4;->f:LI/E;

    .line 22
    .line 23
    invoke-static {p0, v0, v1, p1}, Lw0/n4;->a(Lw0/n4;Lw0/o4;LI/E;Lgi/i;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    if-ne p0, p1, :cond_0

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    const-string p1, "Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function."

    .line 41
    .line 42
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p0
.end method

.method public final f(Lgi/i;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lw0/n4;->d:Lx0/v;

    .line 2
    .line 3
    invoke-virtual {v0}, Lx0/v;->e()Lx0/V;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lw0/o4;->PartiallyExpanded:Lw0/o4;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lx0/V;->f(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v1, Lw0/o4;->Expanded:Lw0/o4;

    .line 17
    .line 18
    :goto_0
    iget-object v0, p0, Lw0/n4;->b:Loi/l;

    .line 19
    .line 20
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/lang/Boolean;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, Lw0/n4;->e:LI/E;

    .line 33
    .line 34
    invoke-static {p0, v1, v0, p1}, Lw0/n4;->a(Lw0/n4;Lw0/o4;LI/E;Lgi/i;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 39
    .line 40
    if-ne p0, p1, :cond_1

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0
.end method
