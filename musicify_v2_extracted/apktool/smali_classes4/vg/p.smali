.class public final Lvg/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "LVe/k<",
        "Ljava/lang/Void;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Ljava/lang/Throwable;

.field public final synthetic c:Ljava/lang/Thread;

.field public final synthetic d:LDg/h;

.field public final synthetic e:Lvg/u;


# direct methods
.method public constructor <init>(Lvg/u;JLjava/lang/Throwable;Ljava/lang/Thread;LDg/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lvg/p;->e:Lvg/u;

    .line 5
    .line 6
    iput-wide p2, p0, Lvg/p;->a:J

    .line 7
    .line 8
    iput-object p4, p0, Lvg/p;->b:Ljava/lang/Throwable;

    .line 9
    .line 10
    iput-object p5, p0, Lvg/p;->c:Ljava/lang/Thread;

    .line 11
    .line 12
    iput-object p6, p0, Lvg/p;->d:LDg/h;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-wide/16 v1, 0x3e8

    .line 4
    .line 5
    iget-wide v3, v0, Lvg/p;->a:J

    .line 6
    .line 7
    div-long v1, v3, v1

    .line 8
    .line 9
    iget-object v5, v0, Lvg/p;->e:Lvg/u;

    .line 10
    .line 11
    invoke-virtual {v5}, Lvg/u;->e()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v6

    .line 15
    const/4 v7, 0x0

    .line 16
    if-nez v6, :cond_0

    .line 17
    .line 18
    invoke-static {v7}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0

    .line 23
    :cond_0
    iget-object v8, v5, Lvg/u;->c:Lvg/A;

    .line 24
    .line 25
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    :try_start_0
    iget-object v9, v8, Lvg/A;->a:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v8, v8, Lvg/A;->b:LBg/g;

    .line 31
    .line 32
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    new-instance v10, Ljava/io/File;

    .line 36
    .line 37
    iget-object v8, v8, LBg/g;->c:Ljava/io/File;

    .line 38
    .line 39
    invoke-direct {v10, v8, v9}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v10}, Ljava/io/File;->createNewFile()Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    :catch_0
    iget-object v11, v5, Lvg/u;->m:Lvg/S;

    .line 46
    .line 47
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    const-string v8, "FirebaseCrashlytics"

    .line 51
    .line 52
    const/4 v9, 0x2

    .line 53
    invoke-static {v8, v9}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 54
    .line 55
    .line 56
    new-instance v15, Lxg/c;

    .line 57
    .line 58
    sget-object v8, Lbi/y;->a:Lbi/y;

    .line 59
    .line 60
    invoke-direct {v15, v6, v1, v2, v8}, Lxg/c;-><init>(Ljava/lang/String;JLjava/util/Map;)V

    .line 61
    .line 62
    .line 63
    const-string v14, "crash"

    .line 64
    .line 65
    const/16 v16, 0x1

    .line 66
    .line 67
    iget-object v12, v0, Lvg/p;->b:Ljava/lang/Throwable;

    .line 68
    .line 69
    iget-object v13, v0, Lvg/p;->c:Ljava/lang/Thread;

    .line 70
    .line 71
    invoke-virtual/range {v11 .. v16}, Lvg/S;->e(Ljava/lang/Throwable;Ljava/lang/Thread;Ljava/lang/String;Lxg/c;Z)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5, v3, v4}, Lvg/u;->d(J)V

    .line 75
    .line 76
    .line 77
    iget-object v1, v0, Lvg/p;->d:LDg/h;

    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    invoke-virtual {v5, v2, v1, v2}, Lvg/u;->b(ZLDg/h;Z)V

    .line 81
    .line 82
    .line 83
    new-instance v2, Lvg/g;

    .line 84
    .line 85
    invoke-direct {v2}, Lvg/g;-><init>()V

    .line 86
    .line 87
    .line 88
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 89
    .line 90
    iget-object v2, v2, Lvg/g;->a:Ljava/lang/String;

    .line 91
    .line 92
    invoke-virtual {v5, v2, v3}, Lvg/u;->c(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 93
    .line 94
    .line 95
    iget-object v2, v5, Lvg/u;->b:Lvg/E;

    .line 96
    .line 97
    invoke-virtual {v2}, Lvg/E;->b()Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-nez v2, :cond_1

    .line 102
    .line 103
    invoke-static {v7}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    return-object v0

    .line 108
    :cond_1
    iget-object v1, v1, LDg/h;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, LVe/l;

    .line 115
    .line 116
    iget-object v1, v1, LVe/l;->a:LVe/F;

    .line 117
    .line 118
    iget-object v2, v5, Lvg/u;->e:Lwg/i;

    .line 119
    .line 120
    iget-object v2, v2, Lwg/i;->a:Lwg/b;

    .line 121
    .line 122
    new-instance v3, Lvg/o;

    .line 123
    .line 124
    invoke-direct {v3, v0, v6}, Lvg/o;-><init>(Lvg/p;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1, v2, v3}, LVe/F;->q(Ljava/util/concurrent/Executor;LVe/j;)LVe/k;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    return-object v0
.end method
