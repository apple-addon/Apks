.class public final Lw0/T1;
.super Lo1/m;
.source "MusicApp"

# interfaces
.implements Lo1/h;


# instance fields
.field public Q:Z

.field public T:Z

.field public U:LQ/k;

.field public V:F

.field public W:F

.field public X:Z

.field public Y:LNj/J0;

.field public Z:Lw0/u5;

.field public a0:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "LV0/y;",
            "LI/r;",
            ">;"
        }
    .end annotation
.end field

.field public b0:LV0/f0;

.field public final c0:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "LO1/f;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final d0:LS0/c;


# direct methods
.method public constructor <init>(ZZLQ/k;Lw0/u5;LV0/f0;FF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo1/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lw0/T1;->Q:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lw0/T1;->T:Z

    .line 7
    .line 8
    iput-object p3, p0, Lw0/T1;->U:LQ/k;

    .line 9
    .line 10
    iput p6, p0, Lw0/T1;->V:F

    .line 11
    .line 12
    iput p7, p0, Lw0/T1;->W:F

    .line 13
    .line 14
    iput-object p4, p0, Lw0/T1;->Z:Lw0/u5;

    .line 15
    .line 16
    iput-object p5, p0, Lw0/T1;->b0:LV0/f0;

    .line 17
    .line 18
    new-instance p2, LI/c;

    .line 19
    .line 20
    iget-boolean p3, p0, Lw0/T1;->X:Z

    .line 21
    .line 22
    if-eqz p3, :cond_0

    .line 23
    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move p6, p7

    .line 28
    :goto_0
    new-instance p1, LO1/f;

    .line 29
    .line 30
    invoke-direct {p1, p6}, LO1/f;-><init>(F)V

    .line 31
    .line 32
    .line 33
    sget-object p3, LI/i1;->c:LI/T0;

    .line 34
    .line 35
    const/4 p4, 0x0

    .line 36
    const/16 p5, 0xc

    .line 37
    .line 38
    invoke-direct {p2, p1, p3, p4, p5}, LI/c;-><init>(Ljava/lang/Object;LI/S0;Ljava/lang/Object;I)V

    .line 39
    .line 40
    .line 41
    iput-object p2, p0, Lw0/T1;->c0:LI/c;

    .line 42
    .line 43
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/m0;

    .line 44
    .line 45
    const/16 p2, 0x9

    .line 46
    .line 47
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/m0;-><init>(Ljava/lang/Object;I)V

    .line 48
    .line 49
    .line 50
    new-instance p2, LS0/d;

    .line 51
    .line 52
    new-instance p3, LS0/f;

    .line 53
    .line 54
    invoke-direct {p3}, LS0/f;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-direct {p2, p3, p1}, LS0/d;-><init>(LS0/f;Loi/l;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, p2}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 61
    .line 62
    .line 63
    iput-object p2, p0, Lw0/T1;->d0:LS0/c;

    .line 64
    .line 65
    return-void
.end method

.method public static final u2(Lw0/T1;Lgi/i;)Ljava/lang/Object;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lw0/T1;->X:Z

    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lw0/T1;->U:LQ/k;

    .line 10
    .line 11
    invoke-interface {v1}, LQ/k;->c()LQj/o0;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Lw0/U1;

    .line 16
    .line 17
    invoke-direct {v2, v0, p0}, Lw0/U1;-><init>(Ljava/util/ArrayList;Lw0/T1;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-static {v1, v2, p1}, LQj/o0;->l(LQj/o0;LQj/h;Lkotlin/coroutines/Continuation;)Lfi/a;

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
.end method


# virtual methods
.method public final g2()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final j2()V
    .locals 6

    .line 1
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lw0/T1$c;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lw0/T1$c;-><init>(Lw0/T1;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lw0/T1;->Y:LNj/J0;

    .line 17
    .line 18
    iget-object v0, p0, Lw0/T1;->a0:LI/c;

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lw0/T1;->Z:Lw0/u5;

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    sget-object v0, Lw0/B5;->a:Lw0/B5;

    .line 27
    .line 28
    sget-object v0, Lw0/q0;->a:Lz0/E1;

    .line 29
    .line 30
    invoke-static {p0, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lw0/o0;

    .line 35
    .line 36
    sget-object v1, Lp0/B0;->a:Lz0/T;

    .line 37
    .line 38
    invoke-static {p0, v1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lp0/A0;

    .line 43
    .line 44
    invoke-static {v0, v1}, Lw0/B5;->f(Lw0/o0;Lp0/A0;)Lw0/u5;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    :cond_0
    iget-boolean v1, p0, Lw0/T1;->Q:Z

    .line 49
    .line 50
    iget-boolean v3, p0, Lw0/T1;->T:Z

    .line 51
    .line 52
    iget-boolean v4, p0, Lw0/T1;->X:Z

    .line 53
    .line 54
    invoke-virtual {v0, v1, v3, v4}, Lw0/u5;->c(ZZZ)J

    .line 55
    .line 56
    .line 57
    move-result-wide v0

    .line 58
    new-instance v3, LI/c;

    .line 59
    .line 60
    new-instance v4, LV0/y;

    .line 61
    .line 62
    invoke-direct {v4, v0, v1}, LV0/y;-><init>(J)V

    .line 63
    .line 64
    .line 65
    sget-object v5, LH/a0;->a:LH/a0$a;

    .line 66
    .line 67
    invoke-static {v0, v1}, LV0/y;->f(J)LW0/c;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v5, v0}, LH/a0$a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, LI/S0;

    .line 76
    .line 77
    const/16 v1, 0xc

    .line 78
    .line 79
    invoke-direct {v3, v4, v0, v2, v1}, LI/c;-><init>(Ljava/lang/Object;LI/S0;Ljava/lang/Object;I)V

    .line 80
    .line 81
    .line 82
    iput-object v3, p0, Lw0/T1;->a0:LI/c;

    .line 83
    .line 84
    :cond_1
    return-void
.end method

.method public final v2()V
    .locals 4

    .line 1
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lw0/T1$a;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lw0/T1$a;-><init>(Lw0/T1;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lw0/T1$b;

    .line 20
    .line 21
    invoke-direct {v1, p0, v2}, Lw0/T1$b;-><init>(Lw0/T1;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 25
    .line 26
    .line 27
    return-void
.end method
