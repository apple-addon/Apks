.class public final Lׅ/kt0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Lׅ/ls0;

.field public final А:Ljava/util/HashMap;

.field public final В:Lׅ/g7;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/ls0;)V
    .locals 3

    .line 1
    new-instance v0, Lׅ/g7;

    .line 2
    .line 3
    const/16 v1, 0x15

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, p1, v2}, Lׅ/g7;-><init>(ILjava/lang/Object;Z)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance p1, Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lׅ/kt0;->А:Ljava/util/HashMap;

    .line 18
    .line 19
    iput-object v0, p0, Lׅ/kt0;->В:Lׅ/g7;

    .line 20
    .line 21
    iput-object p2, p0, Lׅ/kt0;->B:Lׅ/ls0;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final declared-synchronized В(Ljava/lang/String;)Lׅ/q32;
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lׅ/kt0;->А:Ljava/util/HashMap;

    .line 3
    .line 4
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/kt0;->А:Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lׅ/q32;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-object p1

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    :try_start_1
    iget-object v0, p0, Lׅ/kt0;->В:Lׅ/g7;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Lׅ/g7;->о(Ljava/lang/String;)Lcom/google/android/datatransport/cct/CctBackendFactory;

    .line 25
    .line 26
    .line 27
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    monitor-exit p0

    .line 31
    const/4 p1, 0x0

    .line 32
    return-object p1

    .line 33
    :cond_1
    :try_start_2
    iget-object v1, p0, Lׅ/kt0;->B:Lׅ/ls0;

    .line 34
    .line 35
    iget-object v2, v1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v2, Landroid/content/Context;

    .line 38
    .line 39
    iget-object v3, v1, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v3, Lׅ/zl;

    .line 42
    .line 43
    iget-object v1, v1, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v1, Lׅ/zl;

    .line 46
    .line 47
    new-instance v4, Lׅ/db;

    .line 48
    .line 49
    invoke-direct {v4, v2, v3, v1, p1}, Lׅ/db;-><init>(Landroid/content/Context;Lׅ/zl;Lׅ/zl;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v4}, Lcom/google/android/datatransport/cct/CctBackendFactory;->create(Lׅ/lp;)Lׅ/q32;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iget-object v1, p0, Lׅ/kt0;->А:Ljava/util/HashMap;

    .line 57
    .line 58
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 59
    .line 60
    .line 61
    monitor-exit p0

    .line 62
    return-object v0

    .line 63
    :goto_0
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 64
    throw p1
.end method
