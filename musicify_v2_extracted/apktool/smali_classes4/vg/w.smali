.class public final synthetic Lvg/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lvg/z;

.field public final synthetic b:Ljava/lang/Throwable;

.field public final synthetic c:Ljava/util/Map;


# direct methods
.method public synthetic constructor <init>(Lvg/z;Ljava/lang/Throwable;Ljava/util/Map;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lvg/w;->a:Lvg/z;

    .line 5
    .line 6
    iput-object p2, p0, Lvg/w;->b:Ljava/lang/Throwable;

    .line 7
    .line 8
    iput-object p3, p0, Lvg/w;->c:Ljava/util/Map;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lvg/w;->a:Lvg/z;

    .line 2
    .line 3
    iget-object v0, v0, Lvg/z;->h:Lvg/u;

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v1

    .line 16
    iget-object v4, v0, Lvg/u;->n:Lvg/D;

    .line 17
    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    iget-object v4, v4, Lvg/D;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 21
    .line 22
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    const-wide/16 v4, 0x3e8

    .line 30
    .line 31
    div-long/2addr v1, v4

    .line 32
    invoke-virtual {v0}, Lvg/u;->e()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    if-nez v4, :cond_1

    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    new-instance v5, Lxg/c;

    .line 40
    .line 41
    iget-object v6, p0, Lvg/w;->c:Ljava/util/Map;

    .line 42
    .line 43
    invoke-direct {v5, v4, v1, v2, v6}, Lxg/c;-><init>(Ljava/lang/String;JLjava/util/Map;)V

    .line 44
    .line 45
    .line 46
    iget-object v1, v0, Lvg/u;->m:Lvg/S;

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    const-string v0, "FirebaseCrashlytics"

    .line 52
    .line 53
    const/4 v2, 0x2

    .line 54
    invoke-static {v0, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 55
    .line 56
    .line 57
    iget-object v2, p0, Lvg/w;->b:Ljava/lang/Throwable;

    .line 58
    .line 59
    const-string v4, "error"

    .line 60
    .line 61
    const/4 v6, 0x0

    .line 62
    invoke-virtual/range {v1 .. v6}, Lvg/S;->e(Ljava/lang/Throwable;Ljava/lang/Thread;Ljava/lang/String;Lxg/c;Z)V

    .line 63
    .line 64
    .line 65
    return-void
.end method
