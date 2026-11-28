.class public final LNg/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LNg/g;
.implements LNg/h;


# instance fields
.field public final a:LNg/d;

.field public final b:Landroid/content/Context;

.field public final c:LPg/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPg/b<",
            "LXg/g;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "LNg/f;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;LPg/b;Ljava/util/concurrent/Executor;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "LNg/f;",
            ">;",
            "LPg/b<",
            "LXg/g;",
            ">;",
            "Ljava/util/concurrent/Executor;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, LNg/d;

    invoke-direct {v0, p1, p2}, LNg/d;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object v0, p0, LNg/e;->a:LNg/d;

    .line 4
    iput-object p3, p0, LNg/e;->d:Ljava/util/Set;

    .line 5
    iput-object p5, p0, LNg/e;->e:Ljava/util/concurrent/Executor;

    .line 6
    iput-object p4, p0, LNg/e;->c:LPg/b;

    .line 7
    iput-object p1, p0, LNg/e;->b:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final a()LVe/F;
    .locals 1

    .line 1
    iget-object v0, p0, LNg/e;->b:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lr2/i;->a(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string p0, ""

    .line 10
    .line 11
    invoke-static {p0}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance v0, LNg/c;

    .line 17
    .line 18
    invoke-direct {v0, p0}, LNg/c;-><init>(LNg/e;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, LNg/e;->e:Ljava/util/concurrent/Executor;

    .line 22
    .line 23
    invoke-static {p0, v0}, LVe/n;->c(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)LVe/F;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public final declared-synchronized b()LNg/h$a;
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    iget-object v2, p0, LNg/e;->a:LNg/d;

    .line 7
    .line 8
    invoke-virtual {v2}, LNg/d;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    check-cast v2, LNg/i;

    .line 13
    .line 14
    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    :try_start_1
    invoke-virtual {v2, v0, v1}, LNg/i;->g(J)Z

    .line 16
    .line 17
    .line 18
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 19
    :try_start_2
    monitor-exit v2

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    monitor-enter v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 23
    :try_start_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    invoke-virtual {v2, v0, v1}, LNg/i;->d(J)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, v2, LNg/i;->a:Landroid/content/SharedPreferences;

    .line 32
    .line 33
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const-string v3, "last-used-date"

    .line 38
    .line 39
    invoke-interface {v1, v3, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v0}, LNg/i;->f(Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 47
    .line 48
    .line 49
    :try_start_4
    monitor-exit v2

    .line 50
    sget-object v0, LNg/h$a;->GLOBAL:LNg/h$a;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 51
    .line 52
    monitor-exit p0

    .line 53
    return-object v0

    .line 54
    :catchall_0
    move-exception v0

    .line 55
    goto :goto_0

    .line 56
    :catchall_1
    move-exception v0

    .line 57
    :try_start_5
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 58
    :try_start_6
    throw v0

    .line 59
    :cond_0
    sget-object v0, LNg/h$a;->NONE:LNg/h$a;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 60
    .line 61
    monitor-exit p0

    .line 62
    return-object v0

    .line 63
    :catchall_2
    move-exception v0

    .line 64
    :try_start_7
    monitor-exit v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 65
    :try_start_8
    throw v0

    .line 66
    :goto_0
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 67
    throw v0
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-object v0, p0, LNg/e;->d:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-gtz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v1}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, LNg/e;->b:Landroid/content/Context;

    .line 15
    .line 16
    invoke-static {v0}, Lr2/i;->a(Landroid/content/Context;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-static {v1}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    new-instance v0, LNg/b;

    .line 27
    .line 28
    invoke-direct {v0, p0}, LNg/b;-><init>(LNg/e;)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, LNg/e;->e:Ljava/util/concurrent/Executor;

    .line 32
    .line 33
    invoke-static {p0, v0}, LVe/n;->c(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)LVe/F;

    .line 34
    .line 35
    .line 36
    return-void
.end method
