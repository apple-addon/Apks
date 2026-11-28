.class public final LK/l0;
.super Lo1/m;
.source "MusicApp"

# interfaces
.implements Lo1/G0;
.implements Lo1/t;
.implements Lo1/h;
.implements Lo1/k0;
.implements Lo1/L0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK/l0$a;
    }
.end annotation


# static fields
.field public static final Y:LK/l0$a;


# instance fields
.field public Q:LQ/k;

.field public final T:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public U:LQ/d;

.field public V:Lm1/w0$a;

.field public W:Lo1/d0;

.field public final X:LT0/I;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LK/l0$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LK/l0;->Y:LK/l0$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(LQ/k;ILoi/l;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Lo1/m;-><init>()V

    .line 2
    iput-object p1, p0, LK/l0;->Q:LQ/k;

    .line 3
    iput-object p3, p0, LK/l0;->T:Loi/l;

    .line 4
    new-instance v0, LK/l0$d;

    .line 5
    const-string v5, "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V"

    const/4 v6, 0x0

    const/4 v1, 0x2

    const-class v3, LK/l0;

    const-string v4, "onFocusStateChange"

    move-object v2, p0

    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 6
    new-instance p0, LT0/J;

    const/16 p1, 0xa

    invoke-direct {p0, p2, v0, p1}, LT0/J;-><init>(ILoi/p;I)V

    .line 7
    invoke-virtual {v2, p0}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    iput-object p0, v2, LK/l0;->X:LT0/I;

    return-void
.end method

.method public synthetic constructor <init>(LQ/k;LCk/j0;I)V
    .locals 0

    and-int/lit8 p3, p3, 0x4

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    const/4 p3, 0x1

    .line 8
    invoke-direct {p0, p1, p3, p2}, LK/l0;-><init>(LQ/k;ILoi/l;)V

    return-void
.end method


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 9

    .line 1
    iget-object v0, p0, LK/l0;->X:LT0/I;

    .line 2
    .line 3
    invoke-interface {v0}, LT0/I;->H()LT0/G;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LT0/H;

    .line 8
    .line 9
    invoke-virtual {v0}, LT0/H;->a()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    sget-object v1, Lw1/H;->a:[Lvi/l;

    .line 14
    .line 15
    sget-object v1, Lw1/D;->k:Lw1/K;

    .line 16
    .line 17
    sget-object v2, Lw1/H;->a:[Lvi/l;

    .line 18
    .line 19
    const/4 v3, 0x4

    .line 20
    aget-object v2, v2, v3

    .line 21
    .line 22
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {p1, v1, v0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    new-instance v2, LK/l0$b;

    .line 30
    .line 31
    const-string v7, "requestFocus()Z"

    .line 32
    .line 33
    const/4 v8, 0x0

    .line 34
    const/4 v3, 0x0

    .line 35
    const-class v5, LK/l0;

    .line 36
    .line 37
    const-string v6, "requestFocus"

    .line 38
    .line 39
    move-object v4, p0

    .line 40
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lw1/p;->w:Lw1/K;

    .line 44
    .line 45
    new-instance v0, Lw1/a;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-direct {v0, v1, v2}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p1, p0, v0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final g2()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final l2()V
    .locals 1

    .line 1
    iget-object v0, p0, LK/l0;->V:Lm1/w0$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lm1/w0$a;->release()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LK/l0;->V:Lm1/w0$a;

    .line 10
    .line 11
    return-void
.end method

.method public final m(Lo1/d0;)V
    .locals 1

    .line 1
    iput-object p1, p0, LK/l0;->W:Lo1/d0;

    .line 2
    .line 3
    iget-object v0, p0, LK/l0;->X:LT0/I;

    .line 4
    .line 5
    invoke-interface {v0}, LT0/I;->H()LT0/G;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LT0/H;

    .line 10
    .line 11
    invoke-virtual {v0}, LT0/H;->a()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p1}, Lo1/d0;->n1()LO0/i$c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-boolean p1, p1, LO0/i$c;->H:Z

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    iget-object p1, p0, LK/l0;->W:Lo1/d0;

    .line 28
    .line 29
    if-eqz p1, :cond_3

    .line 30
    .line 31
    invoke-virtual {p1}, Lo1/d0;->n1()LO0/i$c;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-boolean p1, p1, LO0/i$c;->H:Z

    .line 36
    .line 37
    if-eqz p1, :cond_3

    .line 38
    .line 39
    invoke-virtual {p0}, LK/l0;->v2()LK/n0;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    if-nez p0, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    throw v0

    .line 47
    :cond_2
    invoke-virtual {p0}, LK/l0;->v2()LK/n0;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    if-nez p0, :cond_4

    .line 52
    .line 53
    :cond_3
    :goto_0
    return-void

    .line 54
    :cond_4
    throw v0
.end method

.method public final u0()V
    .locals 3

    .line 1
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LK/k0;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, v0, v2, p0}, LK/k0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0, v1}, Lo1/l0;->a(LO0/i$c;Loi/a;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lm1/w0;

    .line 18
    .line 19
    iget-object v1, p0, LK/l0;->X:LT0/I;

    .line 20
    .line 21
    invoke-interface {v1}, LT0/I;->H()LT0/G;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, LT0/H;

    .line 26
    .line 27
    invoke-virtual {v1}, LT0/H;->a()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    iget-object v1, p0, LK/l0;->V:Lm1/w0$a;

    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    invoke-interface {v1}, Lm1/w0$a;->release()V

    .line 38
    .line 39
    .line 40
    :cond_0
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-interface {v0}, Lm1/w0;->a()LW/b0;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 v0, 0x0

    .line 48
    :goto_0
    iput-object v0, p0, LK/l0;->V:Lm1/w0$a;

    .line 49
    .line 50
    :cond_2
    return-void
.end method

.method public final u2(LQ/k;LQ/j;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LUj/d;

    .line 10
    .line 11
    sget-object v1, LNj/r0$a;->a:LNj/r0$a;

    .line 12
    .line 13
    iget-object v0, v0, LUj/d;->a:Lei/e;

    .line 14
    .line 15
    invoke-interface {v0, v1}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, LNj/r0;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    new-instance v2, LK/j0;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-direct {v2, p1, v3, p2}, LK/j0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {v0, v2}, LNj/r0;->G(Loi/l;)LNj/a0;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v0, v1

    .line 36
    :goto_0
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    new-instance v2, LK/l0$c;

    .line 41
    .line 42
    invoke-direct {v2, p1, p2, v0, v1}, LK/l0$c;-><init>(LQ/k;LQ/j;LNj/a0;Lkotlin/coroutines/Continuation;)V

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x3

    .line 46
    invoke-static {p0, v1, v1, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    invoke-interface {p1, p2}, LQ/k;->a(LQ/j;)Z

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final v2()LK/n0;
    .locals 1

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LK/n0;->L:LK/n0$a;

    .line 6
    .line 7
    invoke-static {p0, v0}, LR6/b;->h(LO0/i$c;Ljava/lang/Object;)Lo1/L0;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    instance-of v0, p0, LK/n0;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    check-cast p0, LK/n0;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public final w2(LQ/k;)V
    .locals 3

    .line 1
    iget-object v0, p0, LK/l0;->Q:LQ/k;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LK/l0;->Q:LQ/k;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, LK/l0;->U:LQ/d;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    new-instance v2, LQ/e;

    .line 18
    .line 19
    invoke-direct {v2, v1}, LQ/e;-><init>(LQ/d;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v2}, LQ/k;->a(LQ/j;)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    iput-object v0, p0, LK/l0;->U:LQ/d;

    .line 27
    .line 28
    iput-object p1, p0, LK/l0;->Q:LQ/k;

    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public final x()Ljava/lang/Object;
    .locals 0

    .line 1
    sget-object p0, LK/l0;->Y:LK/l0$a;

    .line 2
    .line 3
    return-object p0
.end method
