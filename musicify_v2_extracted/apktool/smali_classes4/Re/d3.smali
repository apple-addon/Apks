.class public final LRe/d3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LRe/k4;

.field public final synthetic b:Z

.field public final synthetic c:LRe/F;

.field public final synthetic d:Landroid/os/Bundle;

.field public final synthetic e:LRe/K2;


# direct methods
.method public constructor <init>(LRe/K2;LRe/k4;ZLRe/F;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LRe/d3;->a:LRe/k4;

    .line 5
    .line 6
    iput-boolean p3, p0, LRe/d3;->b:Z

    .line 7
    .line 8
    iput-object p4, p0, LRe/d3;->c:LRe/F;

    .line 9
    .line 10
    iput-object p5, p0, LRe/d3;->d:Landroid/os/Bundle;

    .line 11
    .line 12
    iput-object p1, p0, LRe/d3;->e:LRe/K2;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, LRe/d3;->e:LRe/K2;

    .line 2
    .line 3
    iget-object v1, v0, LRe/K2;->d:LRe/U;

    .line 4
    .line 5
    const-string v2, "Failed to send default event parameters to service"

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 14
    .line 15
    invoke-virtual {p0, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v3, v0, LRe/u1;->a:LRe/R0;

    .line 20
    .line 21
    iget-object v3, v3, LRe/R0;->g:LRe/j;

    .line 22
    .line 23
    sget-object v4, LRe/I;->m1:LRe/S;

    .line 24
    .line 25
    const/4 v5, 0x0

    .line 26
    invoke-virtual {v3, v5, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    iget-object v4, p0, LRe/d3;->a:LRe/k4;

    .line 31
    .line 32
    if-eqz v3, :cond_2

    .line 33
    .line 34
    iget-boolean v2, p0, LRe/d3;->b:Z

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget-object v5, p0, LRe/d3;->c:LRe/F;

    .line 40
    .line 41
    :goto_0
    invoke-virtual {v0, v1, v5, v4}, LRe/K2;->q(LRe/U;Loe/a;LRe/k4;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_2
    :try_start_0
    iget-object p0, p0, LRe/d3;->d:Landroid/os/Bundle;

    .line 46
    .line 47
    invoke-interface {v1, v4, p0}, LRe/U;->C(LRe/k4;Landroid/os/Bundle;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, LRe/K2;->A()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :catch_0
    move-exception p0

    .line 55
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 60
    .line 61
    invoke-virtual {v0, p0, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method
