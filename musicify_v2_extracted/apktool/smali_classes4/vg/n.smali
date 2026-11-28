.class public final Lvg/n;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lvg/u;


# direct methods
.method public constructor <init>(Lvg/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lvg/n;->a:Lvg/u;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LDg/h;Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    iget-object v1, p0, Lvg/n;->a:Lvg/u;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    const-string p0, "FirebaseCrashlytics"

    .line 11
    .line 12
    const/4 v0, 0x3

    .line 13
    invoke-static {p0, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 14
    .line 15
    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide v2

    .line 20
    iget-object p0, v1, Lvg/u;->e:Lwg/i;

    .line 21
    .line 22
    iget-object p0, p0, Lwg/i;->a:Lwg/b;

    .line 23
    .line 24
    new-instance v0, Lvg/p;

    .line 25
    .line 26
    move-object v6, p1

    .line 27
    move-object v5, p2

    .line 28
    move-object v4, p3

    .line 29
    invoke-direct/range {v0 .. v6}, Lvg/p;-><init>(Lvg/u;JLjava/lang/Throwable;Ljava/lang/Thread;LDg/h;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lwg/b;->b:Ljava/lang/Object;

    .line 33
    .line 34
    monitor-enter p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    :try_start_1
    iget-object p2, p0, Lwg/b;->c:LVe/k;

    .line 36
    .line 37
    iget-object p3, p0, Lwg/b;->a:Ljava/util/concurrent/ExecutorService;

    .line 38
    .line 39
    new-instance v2, LJ4/P2;

    .line 40
    .line 41
    invoke-direct {v2, v0}, LJ4/P2;-><init>(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2, p3, v2}, LVe/k;->i(Ljava/util/concurrent/Executor;LVe/b;)LVe/k;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    iput-object p2, p0, Lwg/b;->c:LVe/k;

    .line 49
    .line 50
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 51
    :try_start_2
    invoke-static {p2}, Lvg/T;->a(LVe/k;)V
    :try_end_2
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception v0

    .line 56
    move-object p0, v0

    .line 57
    goto :goto_1

    .line 58
    :catch_0
    :goto_0
    monitor-exit v1

    .line 59
    return-void

    .line 60
    :catchall_1
    move-exception v0

    .line 61
    move-object p0, v0

    .line 62
    :try_start_3
    monitor-exit p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 63
    :try_start_4
    throw p0

    .line 64
    :goto_1
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 65
    throw p0
.end method
