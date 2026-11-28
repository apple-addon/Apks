.class public final synthetic LN5/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LN5/p;

.field public final synthetic b:LT1/c$d;

.field public final synthetic c:LN5/j0;


# direct methods
.method public synthetic constructor <init>(LN5/p;LT1/c$d;LN5/j0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN5/n;->a:LN5/p;

    .line 5
    .line 6
    iput-object p2, p0, LN5/n;->b:LT1/c$d;

    .line 7
    .line 8
    iput-object p3, p0, LN5/n;->c:LN5/j0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, LN5/n;->a:LN5/p;

    .line 2
    .line 3
    iget-object v1, p0, LN5/n;->b:LT1/c$d;

    .line 4
    .line 5
    iget-object p0, p0, LN5/n;->c:LN5/j0;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    :try_start_0
    iget-object v1, v1, LT1/c$d;->b:LT1/c$d$a;

    .line 11
    .line 12
    invoke-virtual {v1}, LT1/b;->get()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v1
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    goto :goto_0

    .line 23
    :catch_0
    const/4 v1, 0x1

    .line 24
    :goto_0
    iget-object v2, v0, LN5/p;->k:Ljava/lang/Object;

    .line 25
    .line 26
    monitor-enter v2

    .line 27
    :try_start_1
    iget-object v3, p0, LN5/j0;->a:LU5/z;

    .line 28
    .line 29
    invoke-static {v3}, LGj/f;->j(LU5/z;)LU5/r;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iget-object v4, v3, LU5/r;->a:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v0, v4}, LN5/p;->c(Ljava/lang/String;)LN5/j0;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    if-ne v5, p0, :cond_0

    .line 40
    .line 41
    invoke-virtual {v0, v4}, LN5/p;->b(Ljava/lang/String;)LN5/j0;

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :catchall_0
    move-exception p0

    .line 46
    goto :goto_3

    .line 47
    :cond_0
    :goto_1
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    iget-object p0, v0, LN5/p;->j:Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_1

    .line 65
    .line 66
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, LN5/b;

    .line 71
    .line 72
    invoke-interface {v0, v3, v1}, LN5/b;->d(LU5/r;Z)V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_1
    monitor-exit v2

    .line 77
    return-void

    .line 78
    :goto_3
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    throw p0
.end method
