.class public abstract Lׅ/t80;
.super Lׅ/ed;
.source "_"

# interfaces
.implements Lׅ/v5;


# instance fields
.field public final с:Ljava/util/Set;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;ILׅ/y6;Lׅ/y80;Lׅ/z80;I)V
    .locals 10

    .line 1
    sget-object v1, Lׅ/rq2;->X:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    sget-object v0, Lׅ/rq2;->x:Lׅ/rq2;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lׅ/rq2;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-direct {v0, v2, v3}, Lׅ/rq2;-><init>(Landroid/content/Context;Landroid/os/Looper;)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lׅ/rq2;->x:Lׅ/rq2;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    move-object p1, v0

    .line 26
    goto :goto_2

    .line 27
    :cond_0
    :goto_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    sget-object v5, Lׅ/rq2;->x:Lׅ/rq2;

    .line 29
    .line 30
    sget-object v0, Lׅ/w80;->А:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-static {p5}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-static/range {p6 .. p6}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    new-instance v7, Lׅ/xz1;

    .line 39
    .line 40
    const/16 v0, 0x9

    .line 41
    .line 42
    invoke-direct {v7, v0, p5}, Lׅ/xz1;-><init>(ILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    new-instance v8, Lׅ/xz1;

    .line 46
    .line 47
    const/16 p5, 0xa

    .line 48
    .line 49
    move-object/from16 v0, p6

    .line 50
    .line 51
    invoke-direct {v8, p5, v0}, Lׅ/xz1;-><init>(ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object p5, p4, Lׅ/y6;->A:Ljava/io/Serializable;

    .line 55
    .line 56
    move-object v9, p5

    .line 57
    check-cast v9, Ljava/lang/String;

    .line 58
    .line 59
    move-object v2, p0

    .line 60
    move-object v3, p1

    .line 61
    move-object v4, p2

    .line 62
    move v6, p3

    .line 63
    invoke-direct/range {v2 .. v9}, Lׅ/ed;-><init>(Landroid/content/Context;Landroid/os/Looper;Lׅ/rq2;ILׅ/xz1;Lׅ/xz1;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p4, Lׅ/y6;->B:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p1, Ljava/util/Set;

    .line 69
    .line 70
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result p3

    .line 78
    if-eqz p3, :cond_2

    .line 79
    .line 80
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p3

    .line 84
    check-cast p3, Lcom/google/android/gms/common/api/Scope;

    .line 85
    .line 86
    invoke-interface {p1, p3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result p3

    .line 90
    if-eqz p3, :cond_1

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 94
    .line 95
    const-string p2, "Expanding scopes is not permitted, use implied scopes instead"

    .line 96
    .line 97
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p1

    .line 101
    :cond_2
    iput-object p1, p0, Lׅ/t80;->с:Ljava/util/Set;

    .line 102
    .line 103
    return-void

    .line 104
    :goto_2
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 105
    throw p1
.end method
