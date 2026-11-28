.class public final LAa/S0;
.super LIa/a;
.source "SourceFile"

# interfaces
.implements Lua/g;
.implements Loa/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/S0$g;,
        LAa/S0$e;,
        LAa/S0$k;,
        LAa/S0$l;,
        LAa/S0$i;,
        LAa/S0$c;,
        LAa/S0$o;,
        LAa/S0$m;,
        LAa/S0$n;,
        LAa/S0$a;,
        LAa/S0$f;,
        LAa/S0$p;,
        LAa/S0$h;,
        LAa/S0$d;,
        LAa/S0$j;,
        LAa/S0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LIa/a<",
        "TT;>;",
        "Lua/g<",
        "TT;>;",
        "Loa/c;"
    }
.end annotation


# static fields
.field public static final e:LAa/S0$b;


# instance fields
.field public final a:Lja/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/G<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LAa/S0$j<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field public final c:LAa/S0$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAa/S0$b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final d:Lja/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/G<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LAa/S0$o;

    .line 2
    .line 3
    invoke-direct {v0}, LAa/S0$o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LAa/S0;->e:LAa/S0$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lja/G;Lja/G;Ljava/util/concurrent/atomic/AtomicReference;LAa/S0$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lja/G<",
            "TT;>;",
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LAa/S0$j<",
            "TT;>;>;",
            "LAa/S0$b<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LIa/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/S0;->d:Lja/G;

    .line 5
    .line 6
    iput-object p2, p0, LAa/S0;->a:Lja/G;

    .line 7
    .line 8
    iput-object p3, p0, LAa/S0;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 9
    .line 10
    iput-object p4, p0, LAa/S0;->c:LAa/S0$b;

    .line 11
    .line 12
    return-void
.end method

.method public static o(Lja/G;I)LIa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TT;>;I)",
            "LIa/a<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    invoke-static {p0}, LAa/S0;->s(Lja/G;)LIa/a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v0, LAa/S0$i;

    .line 12
    .line 13
    invoke-direct {v0, p1}, LAa/S0$i;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0, v0}, LAa/S0;->r(Lja/G;LAa/S0$b;)LIa/a;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static p(Lja/G;JLjava/util/concurrent/TimeUnit;Lja/J;)LIa/a;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "LIa/a<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const v5, 0x7fffffff

    .line 2
    .line 3
    .line 4
    move-object v0, p0

    .line 5
    move-wide v1, p1

    .line 6
    move-object v3, p3

    .line 7
    move-object v4, p4

    .line 8
    invoke-static/range {v0 .. v5}, LAa/S0;->q(Lja/G;JLjava/util/concurrent/TimeUnit;Lja/J;I)LIa/a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static q(Lja/G;JLjava/util/concurrent/TimeUnit;Lja/J;I)LIa/a;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "I)",
            "LIa/a<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v6, LAa/S0$l;

    .line 2
    .line 3
    move-object v0, v6

    .line 4
    move v1, p5

    .line 5
    move-wide v2, p1

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    invoke-direct/range {v0 .. v5}, LAa/S0$l;-><init>(IJLjava/util/concurrent/TimeUnit;Lja/J;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, v6}, LAa/S0;->r(Lja/G;LAa/S0$b;)LIa/a;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static r(Lja/G;LAa/S0$b;)LIa/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TT;>;",
            "LAa/S0$b<",
            "TT;>;)",
            "LIa/a<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LAa/S0$k;

    .line 7
    .line 8
    invoke-direct {v1, v0, p1}, LAa/S0$k;-><init>(Ljava/util/concurrent/atomic/AtomicReference;LAa/S0$b;)V

    .line 9
    .line 10
    .line 11
    new-instance v2, LAa/S0;

    .line 12
    .line 13
    invoke-direct {v2, v1, p0, v0, p1}, LAa/S0;-><init>(Lja/G;Lja/G;Ljava/util/concurrent/atomic/AtomicReference;LAa/S0$b;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v2}, LLa/a;->O(LIa/a;)LIa/a;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static s(Lja/G;)LIa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT;>;)",
            "LIa/a<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, LAa/S0;->e:LAa/S0$b;

    .line 2
    .line 3
    invoke-static {p0, v0}, LAa/S0;->r(Lja/G;LAa/S0$b;)LIa/a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static t(Ljava/util/concurrent/Callable;Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "LIa/a<",
            "TU;>;>;",
            "Lra/o<",
            "-",
            "Lja/B<",
            "TU;>;+",
            "Lja/G<",
            "TR;>;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LAa/S0$e;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LAa/S0$e;-><init>(Ljava/util/concurrent/Callable;Lra/o;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static u(LIa/a;Lja/J;)LIa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LIa/a<",
            "TT;>;",
            "Lja/J;",
            ")",
            "LIa/a<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LAa/S0$g;

    .line 6
    .line 7
    invoke-direct {v0, p0, p1}, LAa/S0$g;-><init>(LIa/a;Lja/B;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LLa/a;->O(LIa/a;)LIa/a;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method


# virtual methods
.method public dispose()V
    .locals 2

    .line 1
    iget-object v0, p0, LAa/S0;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public h(Lra/g;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Loa/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    :goto_0
    iget-object v0, p0, LAa/S0;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LAa/S0$j;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, LAa/S0$j;->isDisposed()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    :cond_0
    iget-object v1, p0, LAa/S0;->c:LAa/S0$b;

    .line 18
    .line 19
    invoke-interface {v1}, LAa/S0$b;->call()LAa/S0$h;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    new-instance v2, LAa/S0$j;

    .line 24
    .line 25
    invoke-direct {v2, v1}, LAa/S0$j;-><init>(LAa/S0$h;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, LAa/S0;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 29
    .line 30
    invoke-static {v1, v0, v2}, Landroidx/lifecycle/v;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move-object v0, v2

    .line 38
    :cond_2
    iget-object v1, v0, LAa/S0$j;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    const/4 v2, 0x1

    .line 45
    const/4 v3, 0x0

    .line 46
    if-nez v1, :cond_3

    .line 47
    .line 48
    iget-object v1, v0, LAa/S0$j;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 49
    .line 50
    invoke-virtual {v1, v3, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    const/4 v1, 0x1

    .line 57
    goto :goto_1

    .line 58
    :cond_3
    const/4 v1, 0x0

    .line 59
    :goto_1
    :try_start_0
    invoke-interface {p1, v0}, Lra/g;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    .line 62
    if-eqz v1, :cond_4

    .line 63
    .line 64
    iget-object p1, p0, LAa/S0;->a:Lja/G;

    .line 65
    .line 66
    invoke-interface {p1, v0}, Lja/G;->subscribe(Lja/I;)V

    .line 67
    .line 68
    .line 69
    :cond_4
    return-void

    .line 70
    :catchall_0
    move-exception p1

    .line 71
    if-eqz v1, :cond_5

    .line 72
    .line 73
    iget-object v0, v0, LAa/S0$j;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 74
    .line 75
    invoke-virtual {v0, v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 76
    .line 77
    .line 78
    :cond_5
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    invoke-static {p1}, LHa/k;->e(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    throw p1
.end method

.method public isDisposed()Z
    .locals 1

    .line 1
    iget-object v0, p0, LAa/S0;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Loa/c;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    :goto_1
    return v0
.end method

.method public source()Lja/G;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/G<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/S0;->a:Lja/G;

    .line 2
    .line 3
    return-object v0
.end method

.method public subscribeActual(Lja/I;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/S0;->d:Lja/G;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lja/G;->subscribe(Lja/I;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
