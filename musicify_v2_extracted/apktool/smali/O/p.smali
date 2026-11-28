.class public final LO/p;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public b:LSb/k0;

.field public c:LSb/o4;

.field public d:LI/R0;

.field public e:LI/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/y<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final f:LK/Q0;

.field public final g:Lz0/C0;

.field public final h:Lz0/C0;

.field public final i:Lz0/M;

.field public final j:Lz0/z0;

.field public final k:Lz0/z0;

.field public final l:Lz0/C0;

.field public final m:Lz0/C0;

.field public final n:LO/o;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(LSb/C4;LO/z;LE7/b;)V
    .locals 9
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, LE7/b;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LE7/b;-><init>(I)V

    iput-object v0, p0, LO/p;->a:Loi/l;

    .line 3
    new-instance v0, LK/Q0;

    invoke-direct {v0}, LK/Q0;-><init>()V

    iput-object v0, p0, LO/p;->f:LK/Q0;

    .line 4
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v1

    iput-object v1, p0, LO/p;->g:Lz0/C0;

    .line 5
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v2

    iput-object v2, p0, LO/p;->h:Lz0/C0;

    .line 6
    new-instance v3, LO/l;

    const/4 v4, 0x0

    invoke-direct {v3, p0, v4}, LO/l;-><init>(Ljava/lang/Object;I)V

    invoke-static {v3}, LC4/f;->f(Loi/a;)Lz0/M;

    move-result-object v3

    iput-object v3, p0, LO/p;->i:Lz0/M;

    .line 7
    new-instance v3, Lz0/z0;

    const/high16 v4, 0x7fc00000    # Float.NaN

    invoke-direct {v3, v4}, Lz0/z0;-><init>(F)V

    .line 8
    iput-object v3, p0, LO/p;->j:Lz0/z0;

    .line 9
    sget-object v3, Lz0/G1;->a:Lz0/G1;

    new-instance v4, LCk/d0;

    const/4 v5, 0x1

    invoke-direct {v4, p0, v5}, LCk/d0;-><init>(Ljava/lang/Object;I)V

    invoke-static {v4, v3}, LC4/f;->g(Loi/a;Lz0/t1;)Lz0/M;

    .line 10
    new-instance v3, Lz0/z0;

    const/4 v4, 0x0

    invoke-direct {v3, v4}, Lz0/z0;-><init>(F)V

    .line 11
    iput-object v3, p0, LO/p;->k:Lz0/z0;

    const/4 v3, 0x0

    .line 12
    invoke-static {v3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v5

    iput-object v5, p0, LO/p;->l:Lz0/C0;

    .line 13
    new-instance v6, LO/z;

    sget-object v7, Lbi/x;->a:Lbi/x;

    const/4 v8, 0x0

    new-array v8, v8, [F

    invoke-direct {v6, v7, v8}, LO/z;-><init>(Ljava/util/List;[F)V

    .line 14
    invoke-static {v6}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v6

    iput-object v6, p0, LO/p;->m:Lz0/C0;

    .line 15
    new-instance v7, LO/o;

    invoke-direct {v7, p0}, LO/o;-><init>(LO/p;)V

    iput-object v7, p0, LO/p;->n:LO/o;

    .line 16
    iput-object p3, p0, LO/p;->a:Loi/l;

    .line 17
    invoke-virtual {v6, p2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 18
    iget-object p2, v0, LK/Q0;->b:LZj/c;

    invoke-virtual {p2}, LZj/c;->f()Z

    move-result p3

    if-eqz p3, :cond_1

    .line 19
    :try_start_0
    invoke-virtual {p0}, LO/p;->c()LO/Y;

    move-result-object p0

    invoke-interface {p0, p1}, LO/Y;->c(Ljava/lang/Object;)F

    move-result p0

    .line 20
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    move-result p3

    if-nez p3, :cond_0

    .line 21
    invoke-virtual {v7, p0, v4}, LO/o;->a(FF)V

    .line 22
    invoke-virtual {v5, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 23
    :cond_0
    invoke-virtual {v1, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 24
    invoke-virtual {v2, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    invoke-virtual {p2, v3}, LZj/c;->b(Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p0

    invoke-virtual {p2, v3}, LZj/c;->b(Ljava/lang/Object;)V

    .line 26
    throw p0

    :cond_1
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;LK/O0;Loi/r;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p4, LO/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, LO/m;

    .line 7
    .line 8
    iget v1, v0, LO/m;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LO/m;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LO/m;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, LO/m;-><init>(LO/p;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, LO/m;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LO/m;->c:I

    .line 30
    .line 31
    iget-object v3, p0, LO/p;->l:Lz0/C0;

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v5, :cond_1

    .line 38
    .line 39
    :try_start_0
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, LO/p;->c()LO/Y;

    .line 57
    .line 58
    .line 59
    move-result-object p4

    .line 60
    invoke-interface {p4, p1}, LO/Y;->d(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p4

    .line 64
    if-eqz p4, :cond_4

    .line 65
    .line 66
    :try_start_1
    iget-object p4, p0, LO/p;->f:LK/Q0;

    .line 67
    .line 68
    new-instance v2, LO/n;

    .line 69
    .line 70
    invoke-direct {v2, p0, p1, p3, v4}, LO/n;-><init>(LO/p;Ljava/lang/Object;Loi/r;Lkotlin/coroutines/Continuation;)V

    .line 71
    .line 72
    .line 73
    iput v5, v0, LO/m;->c:I

    .line 74
    .line 75
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    new-instance p0, LK/R0;

    .line 79
    .line 80
    invoke-direct {p0, p2, p4, v2, v4}, LK/R0;-><init>(LK/O0;LK/Q0;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 81
    .line 82
    .line 83
    invoke-static {p0, v0}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 87
    if-ne p0, v1, :cond_3

    .line 88
    .line 89
    return-object v1

    .line 90
    :cond_3
    :goto_1
    invoke-virtual {v3, v4}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    goto :goto_3

    .line 94
    :goto_2
    invoke-virtual {v3, v4}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    throw p0

    .line 98
    :cond_4
    iget-object p2, p0, LO/p;->a:Loi/l;

    .line 99
    .line 100
    invoke-interface {p2, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    check-cast p2, Ljava/lang/Boolean;

    .line 105
    .line 106
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 107
    .line 108
    .line 109
    move-result p2

    .line 110
    if-eqz p2, :cond_5

    .line 111
    .line 112
    iget-object p2, p0, LO/p;->h:Lz0/C0;

    .line 113
    .line 114
    invoke-virtual {p2, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    iget-object p0, p0, LO/p;->g:Lz0/C0;

    .line 118
    .line 119
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    return-object p0
.end method

.method public final b(F)V
    .locals 2

    .line 1
    iget-object v0, p0, LO/p;->j:Lz0/z0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    :goto_0
    add-float/2addr v0, p1

    .line 20
    invoke-virtual {p0}, LO/p;->c()LO/Y;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p1}, LO/Y;->e()F

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-virtual {p0}, LO/p;->c()LO/Y;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-interface {v1}, LO/Y;->f()F

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-static {v0, p1, v1}, Lui/j;->g(FFF)F

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-virtual {p0}, LO/p;->e()F

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, LO/p;->n:LO/o;

    .line 44
    .line 45
    invoke-static {p0, p1}, LO/b;->b(LO/b;F)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final c()LO/Y;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LO/Y<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LO/p;->m:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LO/Y;

    .line 8
    .line 9
    return-object p0
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-object v0, p0, LO/p;->b:LSb/k0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LO/p;->c:LSb/o4;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO/p;->d:LI/R0;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, LO/p;->e:LI/y;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final e()F
    .locals 1

    .line 1
    iget-object p0, p0, LO/p;->j:Lz0/z0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-string v0, "The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?"

    .line 14
    .line 15
    invoke-static {v0}, LR/d;->c(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0
.end method
