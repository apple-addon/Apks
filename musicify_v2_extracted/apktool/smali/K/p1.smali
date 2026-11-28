.class public final LK/p1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO/e1;


# static fields
.field public static final j:LL0/u;


# instance fields
.field public final a:Lz0/A0;

.field public final b:Lz0/A0;

.field public final c:Lz0/A0;

.field public final d:LQ/l;

.field public final e:Lz0/A0;

.field public f:F

.field public final g:LO/D;

.field public final h:Lz0/M;

.field public final i:Lz0/M;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LK/o1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LK/o1;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, LI/b1;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v1, v2}, LI/b1;-><init>(I)V

    .line 11
    .line 12
    .line 13
    new-instance v2, LL0/u;

    .line 14
    .line 15
    invoke-direct {v2, v0, v1}, LL0/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    sput-object v2, LK/p1;->j:LL0/u;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lz0/A0;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Lz0/A0;-><init>(I)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LK/p1;->a:Lz0/A0;

    .line 10
    .line 11
    new-instance p1, Lz0/A0;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-direct {p1, v0}, Lz0/A0;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, LK/p1;->b:Lz0/A0;

    .line 18
    .line 19
    new-instance p1, Lz0/A0;

    .line 20
    .line 21
    invoke-direct {p1, v0}, Lz0/A0;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LK/p1;->c:Lz0/A0;

    .line 25
    .line 26
    new-instance p1, LQ/l;

    .line 27
    .line 28
    invoke-direct {p1}, LQ/l;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, LK/p1;->d:LQ/l;

    .line 32
    .line 33
    new-instance p1, Lz0/A0;

    .line 34
    .line 35
    const v0, 0x7fffffff

    .line 36
    .line 37
    .line 38
    invoke-direct {p1, v0}, Lz0/A0;-><init>(I)V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, LK/p1;->e:Lz0/A0;

    .line 42
    .line 43
    new-instance p1, LK/n1;

    .line 44
    .line 45
    const/4 v0, 0x0

    .line 46
    invoke-direct {p1, p0, v0}, LK/n1;-><init>(Ljava/lang/Object;I)V

    .line 47
    .line 48
    .line 49
    new-instance v0, LO/D;

    .line 50
    .line 51
    invoke-direct {v0, p1}, LO/D;-><init>(Loi/l;)V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, LK/p1;->g:LO/D;

    .line 55
    .line 56
    new-instance p1, LAa/f;

    .line 57
    .line 58
    const/4 v0, 0x2

    .line 59
    invoke-direct {p1, p0, v0}, LAa/f;-><init>(Ljava/lang/Object;I)V

    .line 60
    .line 61
    .line 62
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iput-object p1, p0, LK/p1;->h:Lz0/M;

    .line 67
    .line 68
    new-instance p1, LBa/A;

    .line 69
    .line 70
    invoke-direct {p1, p0, v0}, LBa/A;-><init>(Ljava/lang/Object;I)V

    .line 71
    .line 72
    .line 73
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    iput-object p1, p0, LK/p1;->i:Lz0/M;

    .line 78
    .line 79
    return-void
.end method


# virtual methods
.method public final a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK/O0;",
            "Loi/p<",
            "-",
            "LO/O0;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LK/p1;->g:LO/D;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LO/D;->a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 8
    .line 9
    if-ne p0, p1, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, LK/p1;->g:LO/D;

    .line 2
    .line 3
    invoke-virtual {p0}, LO/D;->b()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final c()Z
    .locals 0

    .line 1
    iget-object p0, p0, LK/p1;->i:Lz0/M;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final d()Z
    .locals 0

    .line 1
    iget-object p0, p0, LK/p1;->h:Lz0/M;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final e(F)F
    .locals 0

    .line 1
    iget-object p0, p0, LK/p1;->g:LO/D;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LO/D;->e(F)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final f(I)V
    .locals 4

    .line 1
    iget-object v0, p0, LK/p1;->a:Lz0/A0;

    .line 2
    .line 3
    iget-object p0, p0, LK/p1;->e:Lz0/A0;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lz0/q1;->f(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, LM0/g;->e()Loi/l;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    :goto_0
    invoke-static {p0}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    :try_start_0
    invoke-virtual {v0}, Lz0/q1;->p()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-le v3, p1, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Lz0/q1;->f(I)V

    .line 31
    .line 32
    .line 33
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    invoke-static {p0, v2, v1}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    invoke-static {p0, v2, v1}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 41
    .line 42
    .line 43
    throw p1
.end method
