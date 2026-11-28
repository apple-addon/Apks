.class public final synthetic LJ4/O2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/a3$g;


# instance fields
.field public final synthetic a:LJ4/a3;

.field public final synthetic b:LK4/y;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LJ4/a3;LK4/y;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/O2;->a:LJ4/a3;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/O2;->b:LK4/y;

    .line 7
    .line 8
    iput p3, p0, LJ4/O2;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final f(LJ4/q2$e;)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/O2;->a:LJ4/a3;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LJ4/O2;->b:LK4/y;

    .line 7
    .line 8
    iget-object v2, v1, LK4/y;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    const-string p0, "onAddQueueItem(): Media ID shouldn\'t be empty"

    .line 17
    .line 18
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-static {v1}, LJ4/t;->j(LK4/y;)Lz3/w;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-static {v1}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object v2, v0, LJ4/a3;->f:LJ4/G2;

    .line 31
    .line 32
    invoke-virtual {v2, p1, v1}, LJ4/G2;->r(LJ4/q2$e;LUf/l0;)LZf/q;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    new-instance v2, LJ4/c3;

    .line 37
    .line 38
    iget p0, p0, LJ4/O2;->c:I

    .line 39
    .line 40
    invoke-direct {v2, v0, p1, p0}, LJ4/c3;-><init>(LJ4/a3;LJ4/q2$e;I)V

    .line 41
    .line 42
    .line 43
    sget-object p0, LZf/h;->INSTANCE:LZf/h;

    .line 44
    .line 45
    new-instance p1, LZf/m$a;

    .line 46
    .line 47
    invoke-direct {p1, v1, v2}, LZf/m$a;-><init>(LZf/q;LZf/l;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v1, p1, p0}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method
