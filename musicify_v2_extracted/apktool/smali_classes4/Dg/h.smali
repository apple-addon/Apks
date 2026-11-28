.class public final LDg/h;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LDg/k;

.field public final c:LDg/i;

.field public final d:Lg1/c;

.field public final e:LDg/a;

.field public final f:LDg/c;

.field public final g:Lvg/E;

.field public final h:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LDg/d;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LVe/l<",
            "LDg/d;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;LDg/k;Lg1/c;LDg/i;LDg/a;LDg/c;Lvg/E;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LDg/h;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    new-instance v2, LVe/l;

    .line 14
    .line 15
    invoke-direct {v2}, LVe/l;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, LDg/h;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 22
    .line 23
    iput-object p1, p0, LDg/h;->a:Landroid/content/Context;

    .line 24
    .line 25
    iput-object p2, p0, LDg/h;->b:LDg/k;

    .line 26
    .line 27
    iput-object p3, p0, LDg/h;->d:Lg1/c;

    .line 28
    .line 29
    iput-object p4, p0, LDg/h;->c:LDg/i;

    .line 30
    .line 31
    iput-object p5, p0, LDg/h;->e:LDg/a;

    .line 32
    .line 33
    iput-object p6, p0, LDg/h;->f:LDg/c;

    .line 34
    .line 35
    iput-object p7, p0, LDg/h;->g:Lvg/E;

    .line 36
    .line 37
    invoke-static {p3}, LDg/b;->b(Lg1/c;)LDg/d;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final a(LDg/e;)LDg/d;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, LDg/e;->SKIP_CACHE_LOOKUP:LDg/e;

    .line 3
    .line 4
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_3

    .line 9
    .line 10
    iget-object v1, p0, LDg/h;->e:LDg/a;

    .line 11
    .line 12
    invoke-virtual {v1}, LDg/a;->c()Lorg/json/JSONObject;

    .line 13
    .line 14
    .line 15
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 16
    const-string v2, "FirebaseCrashlytics"

    .line 17
    .line 18
    const/4 v3, 0x3

    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    :try_start_1
    iget-object v4, p0, LDg/h;->c:LDg/i;

    .line 22
    .line 23
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    const-string v5, "settings_version"

    .line 27
    .line 28
    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-eq v5, v3, :cond_0

    .line 33
    .line 34
    new-instance v5, LDg/b;

    .line 35
    .line 36
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    new-instance v5, LDg/l;

    .line 41
    .line 42
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 43
    .line 44
    .line 45
    :goto_0
    iget-object v4, v4, LDg/i;->a:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v4, Lg1/c;

    .line 48
    .line 49
    invoke-interface {v5, v4, v1}, LDg/j;->a(Lg1/c;Lorg/json/JSONObject;)LDg/d;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    invoke-static {v2, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 57
    .line 58
    .line 59
    iget-object p0, p0, LDg/h;->d:Lg1/c;

    .line 60
    .line 61
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 65
    .line 66
    .line 67
    move-result-wide v5

    .line 68
    sget-object p0, LDg/e;->IGNORE_CACHE_EXPIRATION:LDg/e;

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    const/4 p1, 0x2

    .line 75
    if-nez p0, :cond_1

    .line 76
    .line 77
    iget-wide v7, v4, LDg/d;->c:J

    .line 78
    .line 79
    cmp-long p0, v7, v5

    .line 80
    .line 81
    if-gez p0, :cond_1

    .line 82
    .line 83
    invoke-static {v2, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 84
    .line 85
    .line 86
    return-object v0

    .line 87
    :cond_1
    :try_start_2
    invoke-static {v2, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 88
    .line 89
    .line 90
    return-object v4

    .line 91
    :catch_0
    move-object v0, v4

    .line 92
    goto :goto_1

    .line 93
    :cond_2
    :try_start_3
    invoke-static {v2, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 94
    .line 95
    .line 96
    :catch_1
    :cond_3
    :goto_1
    return-object v0
.end method

.method public final b()LDg/d;
    .locals 0

    .line 1
    iget-object p0, p0, LDg/h;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LDg/d;

    .line 8
    .line 9
    return-object p0
.end method
