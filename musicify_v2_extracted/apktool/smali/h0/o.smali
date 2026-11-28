.class public final Lh0/o;
.super Lo1/m;
.source "MusicApp"

# interfaces
.implements Lo1/h;
.implements Li0/h;


# instance fields
.field public Q:Lh0/q;

.field public T:Lgi/i;

.field public U:Lgi/i;

.field public V:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "Lm1/A;",
            "LU0/d;",
            ">;"
        }
    .end annotation
.end field

.field public W:LNj/J0;

.field public final X:Lz0/M;

.field public Y:LU0/d;


# direct methods
.method public constructor <init>(Lh0/q;Loi/l;Loi/l;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh0/q;",
            "Loi/l<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Loi/l<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Loi/l<",
            "-",
            "Lm1/A;",
            "LU0/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lo1/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh0/o;->Q:Lh0/q;

    .line 5
    .line 6
    check-cast p2, Lgi/i;

    .line 7
    .line 8
    iput-object p2, p0, Lh0/o;->T:Lgi/i;

    .line 9
    .line 10
    check-cast p3, Lgi/i;

    .line 11
    .line 12
    iput-object p3, p0, Lh0/o;->U:Lgi/i;

    .line 13
    .line 14
    iput-object p4, p0, Lh0/o;->V:Loi/l;

    .line 15
    .line 16
    new-instance p1, LI/Q;

    .line 17
    .line 18
    const/16 p2, 0x9

    .line 19
    .line 20
    invoke-direct {p1, p0, p2}, LI/Q;-><init>(Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lh0/o;->X:Lz0/M;

    .line 28
    .line 29
    sget-object p1, LU0/d;->e:LU0/d;

    .line 30
    .line 31
    iput-object p1, p0, Lh0/o;->Y:LU0/d;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final I(Lm1/A;)LU0/d;
    .locals 1

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lh0/o;->Y:LU0/d;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iget-object v0, p0, Lh0/o;->V:Loi/l;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, LU0/d;

    .line 15
    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    iget-object p0, p0, Lh0/o;->Y:LU0/d;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_1
    iput-object p1, p0, Lh0/o;->Y:LU0/d;

    .line 22
    .line 23
    return-object p1
.end method

.method public final N(Lm1/A;)J
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lh0/o;->I(Lm1/A;)LU0/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LU0/d;->f()J

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    return-wide p0
.end method

.method public final Y()Le0/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lh0/o;->X:Lz0/M;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Le0/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public final j2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lh0/o;->Q:Lh0/q;

    .line 2
    .line 3
    sget-object v1, Lh0/p;->Attached:Lh0/p;

    .line 4
    .line 5
    iput-object v1, v0, Lh0/q;->b:Lh0/p;

    .line 6
    .line 7
    iput-object p0, v0, Lh0/q;->a:Lh0/o;

    .line 8
    .line 9
    return-void
.end method

.method public final k2()V
    .locals 1

    .line 1
    iget-object p0, p0, Lh0/o;->Q:Lh0/q;

    .line 2
    .line 3
    sget-object v0, Lh0/p;->Detached:Lh0/p;

    .line 4
    .line 5
    iput-object v0, p0, Lh0/q;->b:Lh0/p;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lh0/q;->a:Lh0/o;

    .line 9
    .line 10
    return-void
.end method
