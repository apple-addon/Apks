.class public final synthetic LJ4/L2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/a3$g;


# instance fields
.field public final synthetic a:LJ4/a3;

.field public final synthetic b:Lz3/w;

.field public final synthetic c:Z

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(LJ4/a3;Lz3/w;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/L2;->a:LJ4/a3;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/L2;->b:Lz3/w;

    .line 7
    .line 8
    iput-boolean p3, p0, LJ4/L2;->c:Z

    .line 9
    .line 10
    iput-boolean p4, p0, LJ4/L2;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final f(LJ4/q2$e;)V
    .locals 8

    .line 1
    iget-object v0, p0, LJ4/L2;->a:LJ4/a3;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LJ4/L2;->b:Lz3/w;

    .line 7
    .line 8
    invoke-static {v1}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 9
    .line 10
    .line 11
    move-result-object v4

    .line 12
    const/4 v5, -0x1

    .line 13
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    iget-object v2, v0, LJ4/a3;->f:LJ4/G2;

    .line 19
    .line 20
    move-object v3, p1

    .line 21
    invoke-virtual/range {v2 .. v7}, LJ4/G2;->x(LJ4/q2$e;LUf/l0;IJ)LZf/q;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance v1, LJ4/a3$a;

    .line 26
    .line 27
    iget-boolean v2, p0, LJ4/L2;->c:Z

    .line 28
    .line 29
    iget-boolean p0, p0, LJ4/L2;->d:Z

    .line 30
    .line 31
    invoke-direct {v1, v0, v3, v2, p0}, LJ4/a3$a;-><init>(LJ4/a3;LJ4/q2$e;ZZ)V

    .line 32
    .line 33
    .line 34
    sget-object p0, LZf/h;->INSTANCE:LZf/h;

    .line 35
    .line 36
    new-instance v0, LZf/m$a;

    .line 37
    .line 38
    invoke-direct {v0, p1, v1}, LZf/m$a;-><init>(LZf/q;LZf/l;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {p1, v0, p0}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method
