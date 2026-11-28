.class public final Lcom/apple/mediaservices/amskit/idms/LivenessWorkerKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001d\u0010\u0000\u001a\u00020\u0001\"\n\u0008\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\u0008\u001a&\u0010\u0006\u001a\u00020\u00012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00030\u00082\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n\u00a8\u0006\u000b"
    }
    d2 = {
        "scheduleIdMSLiveness",
        "",
        "W",
        "Lcom/apple/mediaservices/amskit/idms/LivenessWorker;",
        "application",
        "Landroid/content/Context;",
        "scheduleNextLiveness",
        "workerClass",
        "Ljava/lang/Class;",
        "nextTimePoint",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "AMSKit_fullRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final scheduleIdMSLiveness(Landroid/content/Context;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<W:",
            "Lcom/apple/mediaservices/amskit/idms/LivenessWorker;",
            ">(",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lkotlin/jvm/internal/l;->l()V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    throw p0
.end method

.method public static final scheduleNextLiveness(Ljava/lang/Class;Landroid/content/Context;Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/apple/mediaservices/amskit/idms/LivenessWorker;",
            ">;",
            "Landroid/content/Context;",
            "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "workerClass"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "application"

    .line 9
    .line 10
    move-object/from16 v2, p1

    .line 11
    .line 12
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v1, "nextTimePoint"

    .line 16
    .line 17
    move-object/from16 v3, p2

    .line 18
    .line 19
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 23
    .line 24
    .line 25
    move-result-wide v4

    .line 26
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->toMs()J

    .line 27
    .line 28
    .line 29
    move-result-wide v6

    .line 30
    sub-long/2addr v6, v4

    .line 31
    const-wide/16 v3, 0x0

    .line 32
    .line 33
    cmp-long v1, v6, v3

    .line 34
    .line 35
    if-gez v1, :cond_0

    .line 36
    .line 37
    move-wide v6, v3

    .line 38
    :cond_0
    const/16 v1, 0x3e8

    .line 39
    .line 40
    int-to-long v3, v1

    .line 41
    div-long v3, v6, v3

    .line 42
    .line 43
    new-instance v1, Landroidx/work/impl/utils/h;

    .line 44
    .line 45
    sget-object v1, LM5/s;->NOT_REQUIRED:LM5/s;

    .line 46
    .line 47
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 48
    .line 49
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 50
    .line 51
    .line 52
    sget-object v10, LM5/s;->CONNECTED:LM5/s;

    .line 53
    .line 54
    const-string v3, "networkType"

    .line 55
    .line 56
    invoke-static {v10, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    new-instance v9, Landroidx/work/impl/utils/h;

    .line 60
    .line 61
    const/4 v3, 0x0

    .line 62
    invoke-direct {v9, v3}, Landroidx/work/impl/utils/h;-><init>(Landroid/net/NetworkRequest;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v1}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 66
    .line 67
    .line 68
    move-result-object v19

    .line 69
    new-instance v8, LM5/e;

    .line 70
    .line 71
    const/4 v12, 0x0

    .line 72
    const-wide/16 v15, -0x1

    .line 73
    .line 74
    const/4 v11, 0x0

    .line 75
    const/4 v13, 0x0

    .line 76
    const/4 v14, 0x0

    .line 77
    move-wide/from16 v17, v15

    .line 78
    .line 79
    invoke-direct/range {v8 .. v19}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 80
    .line 81
    .line 82
    new-instance v1, LM5/u$a;

    .line 83
    .line 84
    invoke-direct {v1, v0}, LM5/E$a;-><init>(Ljava/lang/Class;)V

    .line 85
    .line 86
    .line 87
    iget-object v0, v1, LM5/E$a;->b:LU5/z;

    .line 88
    .line 89
    iput-object v8, v0, LU5/z;->j:LM5/e;

    .line 90
    .line 91
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 92
    .line 93
    invoke-virtual {v1, v6, v7, v0}, LM5/E$a;->d(JLjava/util/concurrent/TimeUnit;)LM5/E$a;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, LM5/u$a;

    .line 98
    .line 99
    invoke-virtual {v0}, LM5/E$a;->a()LM5/E;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    check-cast v0, LM5/u;

    .line 104
    .line 105
    invoke-static {v2}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    const-string v2, "getInstance(...)"

    .line 110
    .line 111
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    sget-object v2, LM5/j;->REPLACE:LM5/j;

    .line 115
    .line 116
    const-string v3, "heartbeat"

    .line 117
    .line 118
    invoke-virtual {v1, v3, v2, v0}, LM5/D;->a(Ljava/lang/String;LM5/j;LM5/u;)LM5/v;

    .line 119
    .line 120
    .line 121
    return-void
.end method
