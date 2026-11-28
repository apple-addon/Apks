.class public final LRe/e3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LRe/D2;

.field public final synthetic b:LRe/K2;


# direct methods
.method public constructor <init>(LRe/K2;LRe/D2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LRe/e3;->a:LRe/D2;

    .line 5
    .line 6
    iput-object p1, p0, LRe/e3;->b:LRe/K2;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget-object v1, p0, LRe/e3;->b:LRe/K2;

    .line 2
    .line 3
    iget-object v2, v1, LRe/K2;->d:LRe/U;

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "Failed to send current screen to service"

    .line 12
    .line 13
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    :try_start_0
    iget-object p0, p0, LRe/e3;->a:LRe/D2;

    .line 20
    .line 21
    if-nez p0, :cond_1

    .line 22
    .line 23
    iget-object p0, v1, LRe/u1;->a:LRe/R0;

    .line 24
    .line 25
    iget-object p0, p0, LRe/R0;->a:Landroid/content/Context;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    const-wide/16 v3, 0x0

    .line 32
    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v6, 0x0

    .line 35
    invoke-interface/range {v2 .. v7}, LRe/U;->B0(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catch_0
    move-exception v0

    .line 40
    move-object p0, v0

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    iget-wide v3, p0, LRe/D2;->c:J

    .line 43
    .line 44
    iget-object v5, p0, LRe/D2;->a:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v6, p0, LRe/D2;->b:Ljava/lang/String;

    .line 47
    .line 48
    iget-object p0, v1, LRe/u1;->a:LRe/R0;

    .line 49
    .line 50
    iget-object p0, p0, LRe/R0;->a:Landroid/content/Context;

    .line 51
    .line 52
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    invoke-interface/range {v2 .. v7}, LRe/U;->B0(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    invoke-virtual {v1}, LRe/K2;->A()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :goto_1
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const-string v1, "Failed to send current screen to the service"

    .line 68
    .line 69
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 70
    .line 71
    invoke-virtual {v0, p0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method
