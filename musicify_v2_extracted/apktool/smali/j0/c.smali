.class public final Lj0/c;
.super Lo1/m;
.source "MusicApp"

# interfaces
.implements Lo1/D0;
.implements LT0/j;
.implements LT0/E;


# instance fields
.field public Q:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public T:Z

.field public final U:Li1/O;


# direct methods
.method public constructor <init>(Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lo1/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lj0/c;->Q:Loi/a;

    .line 5
    .line 6
    new-instance p1, Lj0/c$a;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Lj0/c$a;-><init>(Lj0/c;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Li1/M;->a(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Li1/T;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lj0/c;->U:Li1/O;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final S0()J
    .locals 4

    .line 1
    sget-object v0, Lj0/b;->a:Lo1/q;

    .line 2
    .line 3
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p0, p0, Lo1/E;->b0:LO1/c;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget v1, Lo1/J0;->b:I

    .line 13
    .line 14
    iget v1, v0, Lo1/q;->a:F

    .line 15
    .line 16
    invoke-interface {p0, v1}, LO1/c;->x0(F)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget v2, v0, Lo1/q;->b:F

    .line 21
    .line 22
    invoke-interface {p0, v2}, LO1/c;->x0(F)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    iget v3, v0, Lo1/q;->c:F

    .line 27
    .line 28
    invoke-interface {p0, v3}, LO1/c;->x0(F)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    iget v0, v0, Lo1/q;->d:F

    .line 33
    .line 34
    invoke-interface {p0, v0}, LO1/c;->x0(F)I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    invoke-static {v1, v2, v3, p0}, Lo1/J0$a;->b(IIII)J

    .line 39
    .line 40
    .line 41
    move-result-wide v0

    .line 42
    return-wide v0
.end method

.method public final d(LT0/H;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, LT0/H;->a()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput-boolean p1, p0, Lj0/c;->T:Z

    .line 6
    .line 7
    return-void
.end method

.method public final m1()V
    .locals 0

    .line 1
    iget-object p0, p0, Lj0/c;->U:Li1/O;

    .line 2
    .line 3
    invoke-interface {p0}, Lo1/D0;->m1()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final p0(Li1/o;Li1/p;J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lj0/c;->U:Li1/O;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3, p4}, Lo1/D0;->p0(Li1/o;Li1/p;J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
