.class public final synthetic LJ4/k2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/o2;

.field public final synthetic b:LJ4/q2;

.field public final synthetic c:LUf/E;

.field public final synthetic d:LJ4/j2;

.field public final synthetic e:Z

.field public final synthetic f:LT1/c$a;


# direct methods
.method public synthetic constructor <init>(LJ4/o2;LJ4/q2;LUf/E;LJ4/j2;ZLT1/c$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/k2;->a:LJ4/o2;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/k2;->b:LJ4/q2;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/k2;->c:LUf/E;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/k2;->d:LJ4/j2;

    .line 11
    .line 12
    iput-boolean p5, p0, LJ4/k2;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, LJ4/k2;->f:LT1/c$a;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v2, p0, LJ4/k2;->b:LJ4/q2;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/k2;->c:LUf/E;

    .line 4
    .line 5
    iget-object v1, p0, LJ4/k2;->d:LJ4/j2;

    .line 6
    .line 7
    iget-boolean v4, p0, LJ4/k2;->e:Z

    .line 8
    .line 9
    iget-object v5, p0, LJ4/k2;->f:LT1/c$a;

    .line 10
    .line 11
    iget-object p0, p0, LJ4/k2;->a:LJ4/o2;

    .line 12
    .line 13
    :try_start_0
    iget-object v3, p0, LJ4/o2;->j:LJ4/c2$a;

    .line 14
    .line 15
    iget-object v6, p0, LJ4/o2;->b:LJ4/n;

    .line 16
    .line 17
    check-cast v3, LJ4/p;

    .line 18
    .line 19
    invoke-virtual {v3, v2, v0, v6, v1}, LJ4/p;->a(LJ4/q2;LUf/E;LJ4/n;LJ4/j2;)LJ4/c2;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    iget-object v6, p0, LJ4/o2;->e:LJ4/e2;

    .line 24
    .line 25
    new-instance v0, LJ4/l2;

    .line 26
    .line 27
    move-object v1, p0

    .line 28
    invoke-direct/range {v0 .. v5}, LJ4/l2;-><init>(LJ4/o2;LJ4/q2;LJ4/c2;ZLT1/c$a;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v6, v0}, LJ4/e2;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catch_0
    move-exception v0

    .line 36
    move-object p0, v0

    .line 37
    invoke-virtual {v5, p0}, LT1/c$a;->c(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method
