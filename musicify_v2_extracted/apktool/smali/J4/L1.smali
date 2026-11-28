.class public final synthetic LJ4/L1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/R1;

.field public final synthetic b:LJ4/q2$e;

.field public final synthetic c:LK4/g$g;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LJ4/R1;LJ4/q2$e;LK4/g$g;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/L1;->a:LJ4/R1;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/L1;->b:LJ4/q2$e;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/L1;->c:LK4/g$g;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/L1;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LJ4/L1;->a:LJ4/R1;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/n3;->l:LJ4/k;

    .line 4
    .line 5
    iget-object v2, p0, LJ4/L1;->b:LJ4/q2$e;

    .line 6
    .line 7
    const v3, 0xc354

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2, v3}, LJ4/k;->m(LJ4/q2$e;I)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    iget-object v3, p0, LJ4/L1;->c:LK4/g$g;

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    invoke-virtual {v3, p0}, LK4/g$g;->f(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v1, v0, LJ4/R1;->x:LJ4/b2;

    .line 24
    .line 25
    invoke-virtual {v1, v2}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    iget-object v5, v1, LJ4/b2;->H:LJ4/A1$b$b;

    .line 30
    .line 31
    iget-object v6, v1, LJ4/b2;->G:LJ4/A1$b;

    .line 32
    .line 33
    iget-object p0, p0, LJ4/L1;->d:Ljava/lang/String;

    .line 34
    .line 35
    invoke-interface {v5, v6, v4, p0}, LJ4/A1$b$b;->o(LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;)LZf/o;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    new-instance v4, LJ4/W1;

    .line 40
    .line 41
    const/4 v5, 0x0

    .line 42
    invoke-direct {v4, v1, p0, v2, v5}, LJ4/W1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 43
    .line 44
    .line 45
    new-instance v2, LJ4/U1;

    .line 46
    .line 47
    invoke-direct {v2, v1}, LJ4/U1;-><init>(LJ4/b2;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v4, v2}, LZf/o;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 51
    .line 52
    .line 53
    new-instance v1, LJ4/N0;

    .line 54
    .line 55
    const/4 v2, 0x1

    .line 56
    invoke-direct {v1, v0, v2}, LJ4/N0;-><init>(Ljava/lang/Object;I)V

    .line 57
    .line 58
    .line 59
    invoke-static {p0, v1}, LC3/d0;->d0(LZf/q;LZf/g;)LZf/v;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    new-instance v0, LJ4/O1;

    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    invoke-direct {v0, p0, v1, v3}, LJ4/O1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    sget-object v1, LZf/h;->INSTANCE:LZf/h;

    .line 70
    .line 71
    invoke-virtual {p0, v0, v1}, LZf/b;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method
