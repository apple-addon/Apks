.class public final LS0/d;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements LS0/c;
.implements Lo1/k0;
.implements LS0/b;


# instance fields
.field public final L:LS0/f;

.field public M:Z

.field public Q:LS0/t;

.field public T:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LS0/f;",
            "Llh/f;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LS0/f;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS0/f;",
            "Loi/l<",
            "-",
            "LS0/f;",
            "Llh/f;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS0/d;->L:LS0/f;

    .line 5
    .line 6
    iput-object p2, p0, LS0/d;->T:Loi/l;

    .line 7
    .line 8
    iput-object p0, p1, LS0/f;->a:LS0/b;

    .line 9
    .line 10
    new-instance p2, LS0/d$a;

    .line 11
    .line 12
    invoke-direct {p2, p0}, LS0/d$a;-><init>(LS0/d;)V

    .line 13
    .line 14
    .line 15
    iput-object p2, p1, LS0/f;->d:LS0/d$a;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final W0()V
    .locals 2

    .line 1
    iget-object v0, p0, LS0/d;->Q:LS0/t;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LS0/t;->d()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, LS0/d;->M:Z

    .line 10
    .line 11
    iget-object v0, p0, LS0/d;->L:LS0/f;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    iput-object v1, v0, LS0/f;->b:Llh/f;

    .line 15
    .line 16
    invoke-static {p0}, Lo1/s;->a(Lo1/r;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final Z()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LS0/d;->W0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final c()J
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-static {p0, v0}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    iget-wide v0, p0, Lm1/y0;->c:J

    .line 7
    .line 8
    invoke-static {v0, v1}, LO1/m;->c(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method

.method public final getDensity()LO1/c;
    .locals 0

    .line 1
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lo1/E;->b0:LO1/c;

    .line 6
    .line 7
    return-object p0
.end method

.method public final getLayoutDirection()LO1/n;
    .locals 0

    .line 1
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lo1/E;->c0:LO1/n;

    .line 6
    .line 7
    return-object p0
.end method

.method public final i(Lo1/H;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, LS0/d;->M:Z

    .line 2
    .line 3
    iget-object v1, p0, LS0/d;->L:LS0/f;

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, v1, LS0/f;->b:Llh/f;

    .line 9
    .line 10
    iput-object p1, v1, LS0/f;->c:Lo1/H;

    .line 11
    .line 12
    new-instance v0, LS0/e;

    .line 13
    .line 14
    invoke-direct {v0, p0, v1}, LS0/e;-><init>(LS0/d;LS0/f;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p0, v0}, Lo1/l0;->a(LO0/i$c;Loi/a;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, v1, LS0/f;->b:Llh/f;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p0, LS0/d;->M:Z

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const-string p0, "DrawResult not defined, did you forget to call onDraw?"

    .line 29
    .line 30
    invoke-static {p0}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    throw p0

    .line 35
    :cond_1
    :goto_0
    iget-object p0, v1, LS0/f;->b:Llh/f;

    .line 36
    .line 37
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, Llh/f;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Loi/l;

    .line 43
    .line 44
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final k2()V
    .locals 0

    .line 1
    iget-object p0, p0, LS0/d;->Q:LS0/t;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LS0/t;->d()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final l2()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LS0/d;->W0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final o1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LS0/d;->W0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final p()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LS0/d;->W0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final u0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LS0/d;->W0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
