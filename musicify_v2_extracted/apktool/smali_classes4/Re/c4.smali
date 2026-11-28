.class public final LRe/c4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/w1;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LRe/c4$c;,
        LRe/c4$a;,
        LRe/c4$b;
    }
.end annotation


# static fields
.field public static volatile m0:LRe/c4;


# instance fields
.field public H:Z

.field public L:J

.field public M:Ljava/util/ArrayList;

.field public final Q:Ljava/util/LinkedList;

.field public T:I

.field public U:I

.field public V:Z

.field public W:Z

.field public X:Z

.field public Y:Ljava/nio/channels/FileLock;

.field public Z:Ljava/nio/channels/FileChannel;

.field public final a:LRe/G0;

.field public a0:Ljava/util/ArrayList;

.field public final b:LRe/p0;

.field public b0:Ljava/util/ArrayList;

.field public c:LRe/o;

.field public c0:J

.field public d:LRe/v0;

.field public final d0:Ljava/util/HashMap;

.field public e:LRe/Q3;

.field public final e0:Ljava/util/HashMap;

.field public f:LRe/s4;

.field public final f0:Ljava/util/HashMap;

.field public final g:LRe/j4;

.field public final g0:Ljava/util/HashMap;

.field public h:LRe/A2;

.field public h0:LRe/D2;

.field public i0:Ljava/lang/String;

.field public j:LRe/t3;

.field public j0:LRe/e4;

.field public final k:LRe/b4;

.field public k0:J

.field public l:LRe/C0;

.field public final l0:LK2/K;

.field public final x:LRe/R0;

.field public final y:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(LE5/b;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LRe/c4;->y:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    .line 12
    new-instance v0, Ljava/util/LinkedList;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LRe/c4;->Q:Ljava/util/LinkedList;

    .line 18
    .line 19
    new-instance v0, Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, LRe/c4;->g0:Ljava/util/HashMap;

    .line 25
    .line 26
    new-instance v0, LK2/K;

    .line 27
    .line 28
    invoke-direct {v0, p0}, LK2/K;-><init>(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, LRe/c4;->l0:LK2/K;

    .line 32
    .line 33
    iget-object v0, p1, LE5/b;->a:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Landroid/content/Context;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-static {v0, v1, v1}, LRe/R0;->c(Landroid/content/Context;Lcom/google/android/gms/internal/measurement/x0;Ljava/lang/Long;)LRe/R0;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iput-object v0, p0, LRe/c4;->x:LRe/R0;

    .line 43
    .line 44
    const-wide/16 v0, -0x1

    .line 45
    .line 46
    iput-wide v0, p0, LRe/c4;->c0:J

    .line 47
    .line 48
    new-instance v0, LRe/b4;

    .line 49
    .line 50
    invoke-direct {v0, p0}, LRe/T3;-><init>(LRe/c4;)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, LRe/c4;->k:LRe/b4;

    .line 54
    .line 55
    new-instance v0, LRe/j4;

    .line 56
    .line 57
    invoke-direct {v0, p0}, LRe/Y3;-><init>(LRe/c4;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, LRe/Y3;->n()V

    .line 61
    .line 62
    .line 63
    iput-object v0, p0, LRe/c4;->g:LRe/j4;

    .line 64
    .line 65
    new-instance v0, LRe/p0;

    .line 66
    .line 67
    invoke-direct {v0, p0}, LRe/Y3;-><init>(LRe/c4;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, LRe/Y3;->n()V

    .line 71
    .line 72
    .line 73
    iput-object v0, p0, LRe/c4;->b:LRe/p0;

    .line 74
    .line 75
    new-instance v0, LRe/G0;

    .line 76
    .line 77
    invoke-direct {v0, p0}, LRe/G0;-><init>(LRe/c4;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, LRe/Y3;->n()V

    .line 81
    .line 82
    .line 83
    iput-object v0, p0, LRe/c4;->a:LRe/G0;

    .line 84
    .line 85
    new-instance v0, Ljava/util/HashMap;

    .line 86
    .line 87
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 88
    .line 89
    .line 90
    iput-object v0, p0, LRe/c4;->d0:Ljava/util/HashMap;

    .line 91
    .line 92
    new-instance v0, Ljava/util/HashMap;

    .line 93
    .line 94
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 95
    .line 96
    .line 97
    iput-object v0, p0, LRe/c4;->e0:Ljava/util/HashMap;

    .line 98
    .line 99
    new-instance v0, Ljava/util/HashMap;

    .line 100
    .line 101
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 102
    .line 103
    .line 104
    iput-object v0, p0, LRe/c4;->f0:Ljava/util/HashMap;

    .line 105
    .line 106
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    new-instance v1, LRe/d4;

    .line 111
    .line 112
    invoke-direct {v1, p0, p1}, LRe/d4;-><init>(LRe/c4;LE5/b;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 116
    .line 117
    .line 118
    return-void
.end method

.method public static d0(LRe/k4;)Ljava/lang/Boolean;
    .locals 2

    .line 1
    iget-object v0, p0, LRe/k4;->Q:Ljava/lang/Boolean;

    .line 2
    .line 3
    iget-object p0, p0, LRe/k4;->g0:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_3

    .line 10
    .line 11
    invoke-static {p0}, LE8/c;->a(Ljava/lang/String;)LE8/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object v1, LRe/g4;->a:[I

    .line 16
    .line 17
    iget-object p0, p0, LE8/c;->a:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, LRe/A1;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    aget p0, v1, p0

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    if-eq p0, v1, :cond_2

    .line 29
    .line 30
    const/4 v1, 0x2

    .line 31
    if-eq p0, v1, :cond_1

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    if-eq p0, v1, :cond_0

    .line 35
    .line 36
    const/4 v1, 0x4

    .line 37
    if-eq p0, v1, :cond_2

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_1
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_2
    const/4 p0, 0x0

    .line 47
    return-object p0

    .line 48
    :cond_3
    :goto_0
    return-object v0
.end method

.method public static f0(LRe/k4;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LRe/k4;->b:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, LRe/k4;->M:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 21
    return p0
.end method

.method public static g(Landroid/app/Service;)LRe/c4;
    .locals 2

    .line 1
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LRe/c4;->m0:LRe/c4;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    const-class v0, LRe/c4;

    .line 16
    .line 17
    monitor-enter v0

    .line 18
    :try_start_0
    sget-object v1, LRe/c4;->m0:LRe/c4;

    .line 19
    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    new-instance v1, LE5/b;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iput-object p0, v1, LE5/b;->a:Ljava/lang/Object;

    .line 38
    .line 39
    new-instance p0, LRe/c4;

    .line 40
    .line 41
    invoke-direct {p0, v1}, LRe/c4;-><init>(LE5/b;)V

    .line 42
    .line 43
    .line 44
    sput-object p0, LRe/c4;->m0:LRe/c4;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception p0

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    :goto_0
    monitor-exit v0

    .line 50
    goto :goto_2

    .line 51
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    throw p0

    .line 53
    :cond_1
    :goto_2
    sget-object p0, LRe/c4;->m0:LRe/c4;

    .line 54
    .line 55
    return-object p0
.end method

.method public static n(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/util/Map$Entry;

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Ljava/util/List;

    .line 54
    .line 55
    const/4 p1, 0x0

    .line 56
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Ljava/lang/String;

    .line 61
    .line 62
    return-object p0

    .line 63
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 64
    return-object p0
.end method

.method public static t(LRe/Y3;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    iget-boolean v0, p0, LRe/Y3;->c:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v1, "Component not initialized: "

    .line 19
    .line 20
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw v0

    .line 28
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string v0, "Upload Component not created"

    .line 31
    .line 32
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0
.end method

.method public static v(Lcom/google/android/gms/internal/measurement/J1$a;ILjava/lang/String;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/J1$a;->s()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const-string v3, "_err"

    .line 11
    .line 12
    if-ge v1, v2, :cond_1

    .line 13
    .line 14
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lcom/google/android/gms/internal/measurement/L1;

    .line 19
    .line 20
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0, v3}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    int-to-long v1, p1

    .line 42
    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/internal/measurement/L1$a;->m(J)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Lcom/google/android/gms/internal/measurement/L1;

    .line 50
    .line 51
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const-string v1, "_ev"

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, p2}, Lcom/google/android/gms/internal/measurement/L1$a;->o(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    check-cast p2, Lcom/google/android/gms/internal/measurement/L1;

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/measurement/J1$a;->n(Lcom/google/android/gms/internal/measurement/L1;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/measurement/J1$a;->n(Lcom/google/android/gms/internal/measurement/L1;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public static w(Lcom/google/android/gms/internal/measurement/J1$a;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/J1$a;->s()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-ge v1, v2, :cond_1

    .line 11
    .line 12
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Lcom/google/android/gms/internal/measurement/L1;

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 32
    .line 33
    check-cast p0, Lcom/google/android/gms/internal/measurement/J1;

    .line 34
    .line 35
    invoke-static {v1, p0}, Lcom/google/android/gms/internal/measurement/J1;->v(ILcom/google/android/gms/internal/measurement/J1;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/L1$a;Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 10

    .line 1
    const-string v0, "_o"

    .line 2
    .line 3
    const-string v1, "_sn"

    .line 4
    .line 5
    const-string v2, "_sc"

    .line 6
    .line 7
    const-string v3, "_si"

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 22
    .line 23
    check-cast v1, Lcom/google/android/gms/internal/measurement/L1;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {v1}, LRe/o4;->m0(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/16 v2, 0x100

    .line 34
    .line 35
    const/16 v3, 0x64

    .line 36
    .line 37
    const/16 v4, 0x1f4

    .line 38
    .line 39
    if-nez v1, :cond_1

    .line 40
    .line 41
    invoke-static {p1}, LRe/o4;->m0(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_0

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_0
    invoke-virtual {p0}, LRe/c4;->Y()LRe/j;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    sget-object v1, LRe/I;->f0:LRe/S;

    .line 56
    .line 57
    invoke-virtual {p1, p4, v1}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    invoke-static {p1, v4}, Ljava/lang/Math;->min(II)I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    invoke-static {p1, v3}, Ljava/lang/Math;->max(II)I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    :goto_0
    int-to-long v5, p1

    .line 70
    goto :goto_2

    .line 71
    :cond_1
    :goto_1
    invoke-virtual {p0}, LRe/c4;->Y()LRe/j;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    sget-object v1, LRe/I;->f0:LRe/S;

    .line 79
    .line 80
    invoke-virtual {p1, p4, v1}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    invoke-static {p1, v4}, Ljava/lang/Math;->min(II)I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    invoke-static {p1, v3}, Ljava/lang/Math;->max(II)I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    invoke-static {p1, v2}, Ljava/lang/Math;->max(II)I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    goto :goto_0

    .line 97
    :goto_2
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 98
    .line 99
    check-cast p1, Lcom/google/android/gms/internal/measurement/L1;

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/L1;->K()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    iget-object v1, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 106
    .line 107
    check-cast v1, Lcom/google/android/gms/internal/measurement/L1;

    .line 108
    .line 109
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/L1;->K()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    const/4 v7, 0x0

    .line 118
    invoke-virtual {p1, v7, v1}, Ljava/lang/String;->codePointCount(II)I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    int-to-long v7, p1

    .line 123
    invoke-virtual {p0}, LRe/c4;->h0()LRe/o4;

    .line 124
    .line 125
    .line 126
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 127
    .line 128
    check-cast p1, Lcom/google/android/gms/internal/measurement/L1;

    .line 129
    .line 130
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-virtual {p0}, LRe/c4;->Y()LRe/j;

    .line 135
    .line 136
    .line 137
    const/16 v1, 0x28

    .line 138
    .line 139
    const/4 v9, 0x1

    .line 140
    invoke-static {v1, p1, v9}, LRe/o4;->x(ILjava/lang/String;Z)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    cmp-long v1, v7, v5

    .line 145
    .line 146
    if-lez v1, :cond_4

    .line 147
    .line 148
    iget-object v1, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 149
    .line 150
    check-cast v1, Lcom/google/android/gms/internal/measurement/L1;

    .line 151
    .line 152
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-nez v0, :cond_4

    .line 161
    .line 162
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 163
    .line 164
    check-cast v0, Lcom/google/android/gms/internal/measurement/L1;

    .line 165
    .line 166
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    const-string v1, "_ev"

    .line 171
    .line 172
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    if-eqz v0, :cond_2

    .line 177
    .line 178
    invoke-virtual {p0}, LRe/c4;->h0()LRe/o4;

    .line 179
    .line 180
    .line 181
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 182
    .line 183
    check-cast p1, Lcom/google/android/gms/internal/measurement/L1;

    .line 184
    .line 185
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/L1;->K()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-virtual {p0}, LRe/c4;->Y()LRe/j;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 194
    .line 195
    .line 196
    sget-object p2, LRe/I;->f0:LRe/S;

    .line 197
    .line 198
    invoke-virtual {p0, p4, p2}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 199
    .line 200
    .line 201
    move-result p0

    .line 202
    invoke-static {p0, v4}, Ljava/lang/Math;->min(II)I

    .line 203
    .line 204
    .line 205
    move-result p0

    .line 206
    invoke-static {p0, v3}, Ljava/lang/Math;->max(II)I

    .line 207
    .line 208
    .line 209
    move-result p0

    .line 210
    invoke-static {p0, v2}, Ljava/lang/Math;->max(II)I

    .line 211
    .line 212
    .line 213
    move-result p0

    .line 214
    invoke-static {p0, p1, v9}, LRe/o4;->x(ILjava/lang/String;Z)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    invoke-virtual {p3, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    return-void

    .line 222
    :cond_2
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 227
    .line 228
    .line 229
    move-result-object p4

    .line 230
    iget-object p0, p0, LRe/m0;->l:LRe/o0;

    .line 231
    .line 232
    const-string v0, "Param value is too long; discarded. Name, value length"

    .line 233
    .line 234
    invoke-virtual {p0, v0, p1, p4}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    const-string p0, "_err"

    .line 238
    .line 239
    invoke-virtual {p3, p0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 240
    .line 241
    .line 242
    move-result-wide v2

    .line 243
    const-wide/16 v4, 0x0

    .line 244
    .line 245
    cmp-long p4, v2, v4

    .line 246
    .line 247
    if-nez p4, :cond_3

    .line 248
    .line 249
    const-wide/16 v2, 0x4

    .line 250
    .line 251
    invoke-virtual {p3, p0, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {p3, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    if-nez p0, :cond_3

    .line 259
    .line 260
    invoke-virtual {p3, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    const-string p0, "_el"

    .line 264
    .line 265
    invoke-virtual {p3, p0, v7, v8}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 266
    .line 267
    .line 268
    :cond_3
    iget-object p0, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 269
    .line 270
    check-cast p0, Lcom/google/android/gms/internal/measurement/L1;

    .line 271
    .line 272
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    invoke-virtual {p3, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    :cond_4
    return-void
.end method

.method public final B(Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;)V
    .locals 5

    .line 1
    iget-object v0, p0, LRe/c4;->c:LRe/o;

    .line 2
    .line 3
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget-object v0, p1, LRe/P;->a:LRe/R0;

    .line 13
    .line 14
    iget-object v1, v0, LRe/R0;->k:LRe/O0;

    .line 15
    .line 16
    invoke-static {v1}, LRe/R0;->h(LRe/x1;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, LRe/O0;->g()V

    .line 20
    .line 21
    .line 22
    iget-boolean v1, p1, LRe/P;->R:Z

    .line 23
    .line 24
    iget-boolean v2, p1, LRe/P;->z:Z

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v4, 0x1

    .line 28
    if-eq v2, p2, :cond_0

    .line 29
    .line 30
    move v2, v4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v2, v3

    .line 33
    :goto_0
    or-int/2addr v1, v2

    .line 34
    iput-boolean v1, p1, LRe/P;->R:Z

    .line 35
    .line 36
    iput-boolean p2, p1, LRe/P;->z:Z

    .line 37
    .line 38
    iget-object p2, v0, LRe/R0;->k:LRe/O0;

    .line 39
    .line 40
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 44
    .line 45
    .line 46
    iget-boolean p2, p1, LRe/P;->R:Z

    .line 47
    .line 48
    iget-object v1, p1, LRe/P;->A:Ljava/lang/Long;

    .line 49
    .line 50
    invoke-static {v1, p3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    xor-int/2addr v1, v4

    .line 55
    or-int/2addr p2, v1

    .line 56
    iput-boolean p2, p1, LRe/P;->R:Z

    .line 57
    .line 58
    iput-object p3, p1, LRe/P;->A:Ljava/lang/Long;

    .line 59
    .line 60
    iget-object p2, v0, LRe/R0;->k:LRe/O0;

    .line 61
    .line 62
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 66
    .line 67
    .line 68
    iget-boolean p2, p1, LRe/P;->R:Z

    .line 69
    .line 70
    iget-object p3, p1, LRe/P;->B:Ljava/lang/Long;

    .line 71
    .line 72
    invoke-static {p3, p4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p3

    .line 76
    xor-int/2addr p3, v4

    .line 77
    or-int/2addr p2, p3

    .line 78
    iput-boolean p2, p1, LRe/P;->R:Z

    .line 79
    .line 80
    iput-object p4, p1, LRe/P;->B:Ljava/lang/Long;

    .line 81
    .line 82
    invoke-virtual {p1}, LRe/P;->m()Z

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    if-eqz p2, :cond_1

    .line 87
    .line 88
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 89
    .line 90
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, p1, v3}, LRe/o;->D(LRe/P;Z)V

    .line 94
    .line 95
    .line 96
    :cond_1
    return-void
.end method

.method public final C(ZILjava/io/IOException;[BLjava/lang/String;Ljava/util/List;)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    invoke-static {v1}, LF9/k;->f(LRe/c4;)V

    .line 8
    .line 9
    .line 10
    const/4 v9, 0x0

    .line 11
    if-nez p4, :cond_0

    .line 12
    .line 13
    :try_start_0
    new-array v3, v9, [B
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    move v2, v9

    .line 18
    goto/16 :goto_f

    .line 19
    .line 20
    :cond_0
    move-object/from16 v3, p4

    .line 21
    .line 22
    :goto_0
    :try_start_1
    iget-object v10, v1, LRe/c4;->a0:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-static {v10}, Lne/m;->h(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    const/4 v11, 0x0

    .line 28
    iput-object v11, v1, LRe/c4;->a0:Ljava/util/ArrayList;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 29
    .line 30
    if-eqz p1, :cond_5

    .line 31
    .line 32
    const/16 v4, 0xc8

    .line 33
    .line 34
    if-eq v0, v4, :cond_1

    .line 35
    .line 36
    const/16 v4, 0xcc

    .line 37
    .line 38
    if-ne v0, v4, :cond_2

    .line 39
    .line 40
    :cond_1
    if-nez v2, :cond_2

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    :try_start_2
    new-instance v4, Ljava/lang/String;

    .line 44
    .line 45
    sget-object v5, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 46
    .line 47
    invoke-direct {v4, v3, v5}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    const/16 v5, 0x20

    .line 55
    .line 56
    invoke-static {v5, v3}, Ljava/lang/Math;->min(II)I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    invoke-virtual {v4, v9, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    iget-object v4, v4, LRe/m0;->l:LRe/o0;

    .line 69
    .line 70
    const-string v5, "Network upload failed. Will retry later. code, error"

    .line 71
    .line 72
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    invoke-virtual {v4, v5, v6, v2, v3}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-object v2, v1, LRe/c4;->j:LRe/t3;

    .line 80
    .line 81
    iget-object v2, v2, LRe/t3;->j:LRe/y0;

    .line 82
    .line 83
    invoke-virtual {v1}, LRe/c4;->b()Lse/a;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 91
    .line 92
    .line 93
    move-result-wide v3

    .line 94
    invoke-virtual {v2, v3, v4}, LRe/y0;->b(J)V

    .line 95
    .line 96
    .line 97
    const/16 v2, 0x1f7

    .line 98
    .line 99
    if-eq v0, v2, :cond_3

    .line 100
    .line 101
    const/16 v2, 0x1ad

    .line 102
    .line 103
    if-ne v0, v2, :cond_4

    .line 104
    .line 105
    :cond_3
    iget-object v0, v1, LRe/c4;->j:LRe/t3;

    .line 106
    .line 107
    iget-object v0, v0, LRe/t3;->g:LRe/y0;

    .line 108
    .line 109
    invoke-virtual {v1}, LRe/c4;->b()Lse/a;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 117
    .line 118
    .line 119
    move-result-wide v2

    .line 120
    invoke-virtual {v0, v2, v3}, LRe/y0;->b(J)V

    .line 121
    .line 122
    .line 123
    :cond_4
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 124
    .line 125
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0, v10}, LRe/o;->O(Ljava/util/ArrayList;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v1}, LRe/c4;->K()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 132
    .line 133
    .line 134
    move v2, v9

    .line 135
    goto/16 :goto_e

    .line 136
    .line 137
    :cond_5
    :goto_1
    :try_start_3
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    iget-object v2, v2, LRe/m0;->H:LRe/o0;

    .line 142
    .line 143
    const-string v4, "Network upload successful with code, uploadAttempted"

    .line 144
    .line 145
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    invoke-static/range {p1 .. p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 150
    .line 151
    .line 152
    move-result-object v6

    .line 153
    invoke-virtual {v2, v4, v5, v6}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 154
    .line 155
    .line 156
    if-eqz p1, :cond_6

    .line 157
    .line 158
    :try_start_4
    iget-object v2, v1, LRe/c4;->j:LRe/t3;

    .line 159
    .line 160
    iget-object v2, v2, LRe/t3;->h:LRe/y0;

    .line 161
    .line 162
    invoke-virtual {v1}, LRe/c4;->b()Lse/a;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 170
    .line 171
    .line 172
    move-result-wide v4

    .line 173
    invoke-virtual {v2, v4, v5}, LRe/y0;->b(J)V
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 174
    .line 175
    .line 176
    goto :goto_2

    .line 177
    :catch_0
    move-exception v0

    .line 178
    goto/16 :goto_d

    .line 179
    .line 180
    :cond_6
    :goto_2
    :try_start_5
    iget-object v2, v1, LRe/c4;->j:LRe/t3;

    .line 181
    .line 182
    iget-object v2, v2, LRe/t3;->j:LRe/y0;

    .line 183
    .line 184
    const-wide/16 v12, 0x0

    .line 185
    .line 186
    invoke-virtual {v2, v12, v13}, LRe/y0;->b(J)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1}, LRe/c4;->K()V
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 190
    .line 191
    .line 192
    if-eqz p1, :cond_7

    .line 193
    .line 194
    :try_start_6
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    iget-object v2, v2, LRe/m0;->H:LRe/o0;

    .line 199
    .line 200
    const-string v4, "Successful upload. Got network response. code, size"

    .line 201
    .line 202
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    array-length v3, v3

    .line 207
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    invoke-virtual {v2, v4, v0, v3}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_6
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 212
    .line 213
    .line 214
    goto :goto_3

    .line 215
    :cond_7
    :try_start_7
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 220
    .line 221
    const-string v2, "Purged empty bundles"

    .line 222
    .line 223
    invoke-virtual {v0, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    :goto_3
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 227
    .line 228
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0}, LRe/o;->v0()V
    :try_end_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 232
    .line 233
    .line 234
    :try_start_8
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    sget-object v2, LRe/I;->L0:LRe/S;

    .line 239
    .line 240
    invoke-virtual {v0, v11, v2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    const-wide/16 v14, -0x1

    .line 245
    .line 246
    if-eqz v0, :cond_e

    .line 247
    .line 248
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    sget-object v2, LRe/I;->O0:LRe/S;

    .line 253
    .line 254
    invoke-virtual {v0, v11, v2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    if-eqz v0, :cond_f

    .line 259
    .line 260
    new-instance v0, Ljava/util/HashMap;

    .line 261
    .line 262
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 263
    .line 264
    .line 265
    invoke-interface/range {p6 .. p6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 266
    .line 267
    .line 268
    move-result-object v16

    .line 269
    :cond_8
    :goto_4
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    if-eqz v2, :cond_b

    .line 274
    .line 275
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    check-cast v2, Landroid/util/Pair;

    .line 280
    .line 281
    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 282
    .line 283
    move-object v4, v3

    .line 284
    check-cast v4, Lcom/google/android/gms/internal/measurement/N1;

    .line 285
    .line 286
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 287
    .line 288
    check-cast v2, LRe/a4;

    .line 289
    .line 290
    iget-object v3, v2, LRe/a4;->c:LRe/B2;

    .line 291
    .line 292
    sget-object v5, LRe/B2;->zzd:LRe/B2;

    .line 293
    .line 294
    if-eq v3, v5, :cond_8

    .line 295
    .line 296
    iget-object v3, v1, LRe/c4;->c:LRe/o;

    .line 297
    .line 298
    invoke-static {v3}, LRe/c4;->t(LRe/Y3;)V

    .line 299
    .line 300
    .line 301
    iget-object v5, v2, LRe/a4;->a:Ljava/lang/String;

    .line 302
    .line 303
    iget-object v6, v2, LRe/a4;->b:Ljava/util/Map;

    .line 304
    .line 305
    if-nez v6, :cond_9

    .line 306
    .line 307
    sget-object v6, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 308
    .line 309
    :cond_9
    iget-object v7, v2, LRe/a4;->c:LRe/B2;

    .line 310
    .line 311
    const/4 v8, 0x0

    .line 312
    move-object v9, v2

    .line 313
    move-object v2, v3

    .line 314
    move-object/from16 v3, p5

    .line 315
    .line 316
    invoke-virtual/range {v2 .. v8}, LRe/o;->u(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/N1;Ljava/lang/String;Ljava/util/Map;LRe/B2;Ljava/lang/Long;)J

    .line 317
    .line 318
    .line 319
    move-result-wide v5

    .line 320
    iget-object v2, v9, LRe/a4;->c:LRe/B2;

    .line 321
    .line 322
    sget-object v3, LRe/B2;->zze:LRe/B2;

    .line 323
    .line 324
    if-ne v2, v3, :cond_a

    .line 325
    .line 326
    cmp-long v2, v5, v14

    .line 327
    .line 328
    if-eqz v2, :cond_a

    .line 329
    .line 330
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/N1;->E()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v2

    .line 334
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 335
    .line 336
    .line 337
    move-result v2

    .line 338
    if-nez v2, :cond_a

    .line 339
    .line 340
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/N1;->E()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 345
    .line 346
    .line 347
    move-result-object v3

    .line 348
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    goto :goto_5

    .line 352
    :catchall_1
    move-exception v0

    .line 353
    goto/16 :goto_c

    .line 354
    .line 355
    :cond_a
    :goto_5
    const/4 v9, 0x0

    .line 356
    goto :goto_4

    .line 357
    :cond_b
    invoke-interface/range {p6 .. p6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 358
    .line 359
    .line 360
    move-result-object v9

    .line 361
    :cond_c
    :goto_6
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 362
    .line 363
    .line 364
    move-result v2

    .line 365
    if-eqz v2, :cond_e

    .line 366
    .line 367
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    check-cast v2, Landroid/util/Pair;

    .line 372
    .line 373
    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 374
    .line 375
    move-object v4, v3

    .line 376
    check-cast v4, Lcom/google/android/gms/internal/measurement/N1;

    .line 377
    .line 378
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 379
    .line 380
    check-cast v2, LRe/a4;

    .line 381
    .line 382
    iget-object v3, v2, LRe/a4;->c:LRe/B2;

    .line 383
    .line 384
    sget-object v5, LRe/B2;->zzd:LRe/B2;

    .line 385
    .line 386
    if-ne v3, v5, :cond_c

    .line 387
    .line 388
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/N1;->E()Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v3

    .line 392
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    move-object v8, v3

    .line 397
    check-cast v8, Ljava/lang/Long;

    .line 398
    .line 399
    iget-object v3, v1, LRe/c4;->c:LRe/o;

    .line 400
    .line 401
    invoke-static {v3}, LRe/c4;->t(LRe/Y3;)V

    .line 402
    .line 403
    .line 404
    iget-object v5, v2, LRe/a4;->a:Ljava/lang/String;

    .line 405
    .line 406
    iget-object v6, v2, LRe/a4;->b:Ljava/util/Map;

    .line 407
    .line 408
    if-nez v6, :cond_d

    .line 409
    .line 410
    sget-object v6, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 411
    .line 412
    :cond_d
    iget-object v7, v2, LRe/a4;->c:LRe/B2;

    .line 413
    .line 414
    move-object v2, v3

    .line 415
    move-object/from16 v3, p5

    .line 416
    .line 417
    invoke-virtual/range {v2 .. v8}, LRe/o;->u(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/N1;Ljava/lang/String;Ljava/util/Map;LRe/B2;Ljava/lang/Long;)J

    .line 418
    .line 419
    .line 420
    goto :goto_6

    .line 421
    :cond_e
    move-object/from16 v3, p5

    .line 422
    .line 423
    goto :goto_8

    .line 424
    :cond_f
    invoke-interface/range {p6 .. p6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 429
    .line 430
    .line 431
    move-result v2

    .line 432
    if-eqz v2, :cond_e

    .line 433
    .line 434
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v2

    .line 438
    check-cast v2, Landroid/util/Pair;

    .line 439
    .line 440
    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 441
    .line 442
    move-object v4, v3

    .line 443
    check-cast v4, Lcom/google/android/gms/internal/measurement/N1;

    .line 444
    .line 445
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 446
    .line 447
    check-cast v2, LRe/a4;

    .line 448
    .line 449
    iget-object v3, v1, LRe/c4;->c:LRe/o;

    .line 450
    .line 451
    invoke-static {v3}, LRe/c4;->t(LRe/Y3;)V

    .line 452
    .line 453
    .line 454
    iget-object v5, v2, LRe/a4;->a:Ljava/lang/String;

    .line 455
    .line 456
    iget-object v6, v2, LRe/a4;->b:Ljava/util/Map;

    .line 457
    .line 458
    if-nez v6, :cond_10

    .line 459
    .line 460
    sget-object v6, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 461
    .line 462
    :cond_10
    iget-object v7, v2, LRe/a4;->c:LRe/B2;

    .line 463
    .line 464
    const/4 v8, 0x0

    .line 465
    move-object v2, v3

    .line 466
    move-object/from16 v3, p5

    .line 467
    .line 468
    invoke-virtual/range {v2 .. v8}, LRe/o;->u(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/N1;Ljava/lang/String;Ljava/util/Map;LRe/B2;Ljava/lang/Long;)J

    .line 469
    .line 470
    .line 471
    goto :goto_7

    .line 472
    :goto_8
    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 473
    .line 474
    .line 475
    move-result-object v2

    .line 476
    :goto_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 477
    .line 478
    .line 479
    move-result v0

    .line 480
    if-eqz v0, :cond_13

    .line 481
    .line 482
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v0

    .line 486
    move-object v4, v0

    .line 487
    check-cast v4, Ljava/lang/Long;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 488
    .line 489
    :try_start_9
    iget-object v5, v1, LRe/c4;->c:LRe/o;

    .line 490
    .line 491
    invoke-static {v5}, LRe/c4;->t(LRe/Y3;)V

    .line 492
    .line 493
    .line 494
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 495
    .line 496
    .line 497
    move-result-wide v6

    .line 498
    invoke-virtual {v5}, LRe/u1;->g()V

    .line 499
    .line 500
    .line 501
    invoke-virtual {v5}, LRe/Y3;->m()V

    .line 502
    .line 503
    .line 504
    invoke-virtual {v5}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 505
    .line 506
    .line 507
    move-result-object v0

    .line 508
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object v6

    .line 512
    filled-new-array {v6}, [Ljava/lang/String;

    .line 513
    .line 514
    .line 515
    move-result-object v6
    :try_end_9
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_9 .. :try_end_9} :catch_2
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 516
    :try_start_a
    const-string v7, "queue"

    .line 517
    .line 518
    const-string v8, "rowid=?"

    .line 519
    .line 520
    invoke-virtual {v0, v7, v8, v6}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 521
    .line 522
    .line 523
    move-result v0

    .line 524
    const/4 v6, 0x1

    .line 525
    if-ne v0, v6, :cond_11

    .line 526
    .line 527
    goto :goto_9

    .line 528
    :cond_11
    new-instance v0, Landroid/database/sqlite/SQLiteException;

    .line 529
    .line 530
    const-string v6, "Deleted fewer rows from queue than expected"

    .line 531
    .line 532
    invoke-direct {v0, v6}, Landroid/database/sqlite/SQLiteException;-><init>(Ljava/lang/String;)V

    .line 533
    .line 534
    .line 535
    throw v0
    :try_end_a
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 536
    :catch_1
    move-exception v0

    .line 537
    :try_start_b
    invoke-virtual {v5}, LRe/u1;->j()LRe/m0;

    .line 538
    .line 539
    .line 540
    move-result-object v5

    .line 541
    iget-object v5, v5, LRe/m0;->f:LRe/o0;

    .line 542
    .line 543
    const-string v6, "Failed to delete a bundle in a queue table"

    .line 544
    .line 545
    invoke-virtual {v5, v0, v6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 546
    .line 547
    .line 548
    throw v0
    :try_end_b
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_b .. :try_end_b} :catch_2
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 549
    :catch_2
    move-exception v0

    .line 550
    :try_start_c
    iget-object v5, v1, LRe/c4;->b0:Ljava/util/ArrayList;

    .line 551
    .line 552
    if-eqz v5, :cond_12

    .line 553
    .line 554
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 555
    .line 556
    .line 557
    move-result v4

    .line 558
    if-eqz v4, :cond_12

    .line 559
    .line 560
    goto :goto_9

    .line 561
    :cond_12
    throw v0

    .line 562
    :cond_13
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 563
    .line 564
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 565
    .line 566
    .line 567
    invoke-virtual {v0}, LRe/o;->z0()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 568
    .line 569
    .line 570
    :try_start_d
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 571
    .line 572
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 573
    .line 574
    .line 575
    invoke-virtual {v0}, LRe/o;->x0()V

    .line 576
    .line 577
    .line 578
    iput-object v11, v1, LRe/c4;->b0:Ljava/util/ArrayList;

    .line 579
    .line 580
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 581
    .line 582
    .line 583
    move-result-object v0

    .line 584
    sget-object v2, LRe/I;->L0:LRe/S;

    .line 585
    .line 586
    invoke-virtual {v0, v11, v2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 587
    .line 588
    .line 589
    move-result v0
    :try_end_d
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_d .. :try_end_d} :catch_0
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 590
    iget-object v2, v1, LRe/c4;->b:LRe/p0;

    .line 591
    .line 592
    if-eqz v0, :cond_14

    .line 593
    .line 594
    :try_start_e
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 595
    .line 596
    .line 597
    invoke-virtual {v2}, LRe/p0;->r()Z

    .line 598
    .line 599
    .line 600
    move-result v0

    .line 601
    if-eqz v0, :cond_14

    .line 602
    .line 603
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 604
    .line 605
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 606
    .line 607
    .line 608
    invoke-virtual {v0, v3}, LRe/o;->w0(Ljava/lang/String;)Z

    .line 609
    .line 610
    .line 611
    move-result v0

    .line 612
    if-eqz v0, :cond_14

    .line 613
    .line 614
    invoke-virtual {v1, v3}, LRe/c4;->Z(Ljava/lang/String;)V

    .line 615
    .line 616
    .line 617
    goto :goto_a

    .line 618
    :catchall_2
    move-exception v0

    .line 619
    const/4 v2, 0x0

    .line 620
    goto :goto_f

    .line 621
    :cond_14
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 622
    .line 623
    .line 624
    invoke-virtual {v2}, LRe/p0;->r()Z

    .line 625
    .line 626
    .line 627
    move-result v0

    .line 628
    if-eqz v0, :cond_15

    .line 629
    .line 630
    invoke-virtual {v1}, LRe/c4;->L()Z

    .line 631
    .line 632
    .line 633
    move-result v0

    .line 634
    if-eqz v0, :cond_15

    .line 635
    .line 636
    invoke-virtual {v1}, LRe/c4;->k0()V

    .line 637
    .line 638
    .line 639
    goto :goto_a

    .line 640
    :cond_15
    iput-wide v14, v1, LRe/c4;->c0:J

    .line 641
    .line 642
    invoke-virtual {v1}, LRe/c4;->K()V

    .line 643
    .line 644
    .line 645
    :goto_a
    iput-wide v12, v1, LRe/c4;->L:J

    .line 646
    .line 647
    :goto_b
    const/4 v2, 0x0

    .line 648
    goto :goto_e

    .line 649
    :goto_c
    iget-object v2, v1, LRe/c4;->c:LRe/o;

    .line 650
    .line 651
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 652
    .line 653
    .line 654
    invoke-virtual {v2}, LRe/o;->x0()V

    .line 655
    .line 656
    .line 657
    throw v0
    :try_end_e
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_e .. :try_end_e} :catch_0
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    .line 658
    :goto_d
    :try_start_f
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 659
    .line 660
    .line 661
    move-result-object v2

    .line 662
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 663
    .line 664
    const-string v3, "Database error while trying to delete uploaded bundles"

    .line 665
    .line 666
    invoke-virtual {v2, v0, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 667
    .line 668
    .line 669
    invoke-virtual {v1}, LRe/c4;->b()Lse/a;

    .line 670
    .line 671
    .line 672
    move-result-object v0

    .line 673
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 674
    .line 675
    .line 676
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 677
    .line 678
    .line 679
    move-result-wide v2

    .line 680
    iput-wide v2, v1, LRe/c4;->L:J

    .line 681
    .line 682
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 683
    .line 684
    .line 685
    move-result-object v0

    .line 686
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 687
    .line 688
    const-string v2, "Disable upload, time"

    .line 689
    .line 690
    iget-wide v3, v1, LRe/c4;->L:J

    .line 691
    .line 692
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 693
    .line 694
    .line 695
    move-result-object v3

    .line 696
    invoke-virtual {v0, v3, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_2

    .line 697
    .line 698
    .line 699
    goto :goto_b

    .line 700
    :goto_e
    iput-boolean v2, v1, LRe/c4;->W:Z

    .line 701
    .line 702
    invoke-virtual {v1}, LRe/c4;->I()V

    .line 703
    .line 704
    .line 705
    return-void

    .line 706
    :goto_f
    iput-boolean v2, v1, LRe/c4;->W:Z

    .line 707
    .line 708
    invoke-virtual {v1}, LRe/c4;->I()V

    .line 709
    .line 710
    .line 711
    throw v0
.end method

.method public final D(Lcom/google/android/gms/internal/measurement/J1$a;Lcom/google/android/gms/internal/measurement/J1$a;)Z
    .locals 8

    .line 1
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "_e"

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Lne/m;->b(Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, LRe/c4;->g0()LRe/j4;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/google/android/gms/internal/measurement/J1;

    .line 22
    .line 23
    const-string v2, "_sc"

    .line 24
    .line 25
    invoke-static {v0, v2}, LRe/j4;->x(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/L1;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v2, 0x0

    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    move-object v0, v2

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->K()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :goto_0
    invoke-virtual {p0}, LRe/c4;->g0()LRe/j4;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Lcom/google/android/gms/internal/measurement/J1;

    .line 46
    .line 47
    const-string v4, "_pc"

    .line 48
    .line 49
    invoke-static {v3, v4}, LRe/j4;->x(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/L1;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    if-nez v3, :cond_1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/L1;->K()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    :goto_1
    if-eqz v2, :cond_5

    .line 61
    .line 62
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_5

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    invoke-static {v0}, Lne/m;->b(Z)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, LRe/c4;->g0()LRe/j4;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, Lcom/google/android/gms/internal/measurement/J1;

    .line 87
    .line 88
    const-string v1, "_et"

    .line 89
    .line 90
    invoke-static {v0, v1}, LRe/j4;->x(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/L1;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    if-eqz v0, :cond_4

    .line 95
    .line 96
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->O()Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_4

    .line 101
    .line 102
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->F()J

    .line 103
    .line 104
    .line 105
    move-result-wide v2

    .line 106
    const-wide/16 v4, 0x0

    .line 107
    .line 108
    cmp-long v2, v2, v4

    .line 109
    .line 110
    if-gtz v2, :cond_2

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_2
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->F()J

    .line 114
    .line 115
    .line 116
    move-result-wide v2

    .line 117
    invoke-virtual {p0}, LRe/c4;->g0()LRe/j4;

    .line 118
    .line 119
    .line 120
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Lcom/google/android/gms/internal/measurement/J1;

    .line 125
    .line 126
    invoke-static {v0, v1}, LRe/j4;->x(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/L1;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    if-eqz v0, :cond_3

    .line 131
    .line 132
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->F()J

    .line 133
    .line 134
    .line 135
    move-result-wide v6

    .line 136
    cmp-long v4, v6, v4

    .line 137
    .line 138
    if-lez v4, :cond_3

    .line 139
    .line 140
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->F()J

    .line 141
    .line 142
    .line 143
    move-result-wide v4

    .line 144
    add-long/2addr v2, v4

    .line 145
    :cond_3
    invoke-virtual {p0}, LRe/c4;->g0()LRe/j4;

    .line 146
    .line 147
    .line 148
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-static {p2, v1, v0}, LRe/j4;->I(Lcom/google/android/gms/internal/measurement/J1$a;Ljava/lang/String;Ljava/lang/Long;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0}, LRe/c4;->g0()LRe/j4;

    .line 156
    .line 157
    .line 158
    const-wide/16 v0, 0x1

    .line 159
    .line 160
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    const-string p2, "_fr"

    .line 165
    .line 166
    invoke-static {p1, p2, p0}, LRe/j4;->I(Lcom/google/android/gms/internal/measurement/J1$a;Ljava/lang/String;Ljava/lang/Long;)V

    .line 167
    .line 168
    .line 169
    :cond_4
    :goto_2
    const/4 p0, 0x1

    .line 170
    return p0

    .line 171
    :cond_5
    const/4 p0, 0x0

    .line 172
    return p0
.end method

.method public final E(JLjava/lang/String;)V
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v6, p3

    .line 6
    .line 7
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v4, LRe/I;->h:LRe/S;

    .line 12
    .line 13
    invoke-virtual {v0, v6, v4}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    sget-object v5, LRe/I;->i:LRe/S;

    .line 22
    .line 23
    invoke-virtual {v4, v6, v5}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    const/4 v5, 0x0

    .line 28
    invoke-static {v5, v4}, Ljava/lang/Math;->max(II)I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    iget-object v7, v1, LRe/c4;->c:LRe/o;

    .line 33
    .line 34
    invoke-static {v7}, LRe/c4;->t(LRe/Y3;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v7}, LRe/u1;->g()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v7}, LRe/Y3;->m()V

    .line 41
    .line 42
    .line 43
    const/4 v8, 0x1

    .line 44
    if-lez v0, :cond_0

    .line 45
    .line 46
    move v9, v8

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move v9, v5

    .line 49
    :goto_0
    invoke-static {v9}, Lne/m;->b(Z)V

    .line 50
    .line 51
    .line 52
    if-lez v4, :cond_1

    .line 53
    .line 54
    move v9, v8

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    move v9, v5

    .line 57
    :goto_1
    invoke-static {v9}, Lne/m;->b(Z)V

    .line 58
    .line 59
    .line 60
    invoke-static {v6}, Lne/m;->e(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    :try_start_0
    invoke-virtual {v7}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 64
    .line 65
    .line 66
    move-result-object v11

    .line 67
    const-string v12, "queue"

    .line 68
    .line 69
    const-string v13, "rowid"

    .line 70
    .line 71
    const-string v14, "data"

    .line 72
    .line 73
    const-string v15, "retry_count"

    .line 74
    .line 75
    filled-new-array {v13, v14, v15}, [Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v13

    .line 79
    const-string v14, "app_id=?"

    .line 80
    .line 81
    filled-new-array {v6}, [Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v15

    .line 85
    const-string v18, "rowid"

    .line 86
    .line 87
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v19

    .line 91
    const/16 v16, 0x0

    .line 92
    .line 93
    const/16 v17, 0x0

    .line 94
    .line 95
    invoke-virtual/range {v11 .. v19}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 96
    .line 97
    .line 98
    move-result-object v11
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 99
    :try_start_1
    invoke-interface {v11}, Landroid/database/Cursor;->moveToFirst()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-nez v0, :cond_2

    .line 104
    .line 105
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 106
    .line 107
    invoke-interface {v11}, Landroid/database/Cursor;->close()V

    .line 108
    .line 109
    .line 110
    goto/16 :goto_a

    .line 111
    .line 112
    :catchall_0
    move-exception v0

    .line 113
    move-object v10, v11

    .line 114
    goto/16 :goto_31

    .line 115
    .line 116
    :catch_0
    move-exception v0

    .line 117
    goto/16 :goto_9

    .line 118
    .line 119
    :cond_2
    :try_start_2
    new-instance v12, Ljava/util/ArrayList;

    .line 120
    .line 121
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 122
    .line 123
    .line 124
    move v13, v5

    .line 125
    :goto_2
    invoke-interface {v11, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 126
    .line 127
    .line 128
    move-result-wide v14
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 129
    :try_start_3
    invoke-interface {v11, v8}, Landroid/database/Cursor;->getBlob(I)[B

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v7}, LRe/T3;->h()LRe/j4;

    .line 134
    .line 135
    .line 136
    move-result-object v8

    .line 137
    invoke-virtual {v8, v0}, LRe/j4;->V([B)[B

    .line 138
    .line 139
    .line 140
    move-result-object v0
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 141
    :try_start_4
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 142
    .line 143
    .line 144
    move-result v8

    .line 145
    if-nez v8, :cond_3

    .line 146
    .line 147
    array-length v8, v0
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 148
    add-int/2addr v8, v13

    .line 149
    if-gt v8, v4, :cond_b

    .line 150
    .line 151
    :cond_3
    :try_start_5
    invoke-static {}, Lcom/google/android/gms/internal/measurement/O1;->p2()Lcom/google/android/gms/internal/measurement/O1$a;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    invoke-static {v8, v0}, LRe/j4;->y(Lcom/google/android/gms/internal/measurement/t3$b;[B)Lcom/google/android/gms/internal/measurement/t3$b;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    check-cast v8, Lcom/google/android/gms/internal/measurement/O1$a;
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 160
    .line 161
    :try_start_6
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 162
    .line 163
    .line 164
    move-result v17

    .line 165
    if-nez v17, :cond_8

    .line 166
    .line 167
    invoke-virtual {v12, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v17

    .line 171
    move-object/from16 v10, v17

    .line 172
    .line 173
    check-cast v10, Landroid/util/Pair;

    .line 174
    .line 175
    iget-object v10, v10, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v10, Lcom/google/android/gms/internal/measurement/O1;

    .line 178
    .line 179
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 180
    .line 181
    .line 182
    move-result-object v17

    .line 183
    check-cast v17, Lcom/google/android/gms/internal/measurement/O1;

    .line 184
    .line 185
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/O1;->O()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    invoke-virtual/range {v17 .. v17}, Lcom/google/android/gms/internal/measurement/O1;->O()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v9

    .line 193
    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    if-eqz v5, :cond_b

    .line 198
    .line 199
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/O1;->N()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    invoke-virtual/range {v17 .. v17}, Lcom/google/android/gms/internal/measurement/O1;->N()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v5

    .line 211
    if-eqz v5, :cond_b

    .line 212
    .line 213
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/O1;->e0()Z

    .line 214
    .line 215
    .line 216
    move-result v5

    .line 217
    invoke-virtual/range {v17 .. v17}, Lcom/google/android/gms/internal/measurement/O1;->e0()Z

    .line 218
    .line 219
    .line 220
    move-result v9

    .line 221
    if-ne v5, v9, :cond_b

    .line 222
    .line 223
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/O1;->P()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    invoke-virtual/range {v17 .. v17}, Lcom/google/android/gms/internal/measurement/O1;->P()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v9

    .line 231
    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v5

    .line 235
    if-eqz v5, :cond_b

    .line 236
    .line 237
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/O1;->c0()Lcom/google/android/gms/internal/measurement/C3;

    .line 238
    .line 239
    .line 240
    move-result-object v5

    .line 241
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 246
    .line 247
    .line 248
    move-result v9
    :try_end_6
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 249
    const-string v10, "_npa"

    .line 250
    .line 251
    const-wide/16 v20, -0x1

    .line 252
    .line 253
    if-eqz v9, :cond_5

    .line 254
    .line 255
    :try_start_7
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v9

    .line 259
    check-cast v9, Lcom/google/android/gms/internal/measurement/T1;

    .line 260
    .line 261
    move-object/from16 v22, v5

    .line 262
    .line 263
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/T1;->H()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v5

    .line 267
    invoke-virtual {v10, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result v5

    .line 271
    if-eqz v5, :cond_4

    .line 272
    .line 273
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/T1;->C()J

    .line 274
    .line 275
    .line 276
    move-result-wide v22

    .line 277
    goto :goto_4

    .line 278
    :cond_4
    move-object/from16 v5, v22

    .line 279
    .line 280
    goto :goto_3

    .line 281
    :cond_5
    move-wide/from16 v22, v20

    .line 282
    .line 283
    :goto_4
    invoke-virtual/range {v17 .. v17}, Lcom/google/android/gms/internal/measurement/O1;->c0()Lcom/google/android/gms/internal/measurement/C3;

    .line 284
    .line 285
    .line 286
    move-result-object v5

    .line 287
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 288
    .line 289
    .line 290
    move-result-object v5

    .line 291
    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 292
    .line 293
    .line 294
    move-result v9

    .line 295
    if-eqz v9, :cond_7

    .line 296
    .line 297
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v9

    .line 301
    check-cast v9, Lcom/google/android/gms/internal/measurement/T1;

    .line 302
    .line 303
    move-object/from16 v17, v5

    .line 304
    .line 305
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/T1;->H()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v5

    .line 309
    invoke-virtual {v10, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v5

    .line 313
    if-eqz v5, :cond_6

    .line 314
    .line 315
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/T1;->C()J

    .line 316
    .line 317
    .line 318
    move-result-wide v20

    .line 319
    goto :goto_6

    .line 320
    :cond_6
    move-object/from16 v5, v17

    .line 321
    .line 322
    goto :goto_5

    .line 323
    :cond_7
    :goto_6
    cmp-long v5, v22, v20

    .line 324
    .line 325
    if-nez v5, :cond_b

    .line 326
    .line 327
    :cond_8
    const/4 v5, 0x2

    .line 328
    invoke-interface {v11, v5}, Landroid/database/Cursor;->isNull(I)Z

    .line 329
    .line 330
    .line 331
    move-result v9

    .line 332
    if-nez v9, :cond_9

    .line 333
    .line 334
    invoke-interface {v11, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 335
    .line 336
    .line 337
    move-result v9

    .line 338
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 339
    .line 340
    .line 341
    iget-object v5, v8, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 342
    .line 343
    check-cast v5, Lcom/google/android/gms/internal/measurement/O1;

    .line 344
    .line 345
    invoke-static {v5, v9}, Lcom/google/android/gms/internal/measurement/O1;->z1(Lcom/google/android/gms/internal/measurement/O1;I)V

    .line 346
    .line 347
    .line 348
    :cond_9
    array-length v0, v0

    .line 349
    add-int/2addr v13, v0

    .line 350
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 355
    .line 356
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 357
    .line 358
    .line 359
    move-result-object v5

    .line 360
    invoke-static {v0, v5}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    invoke-virtual {v12, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    goto :goto_7

    .line 368
    :catch_1
    move-exception v0

    .line 369
    invoke-virtual {v7}, LRe/u1;->j()LRe/m0;

    .line 370
    .line 371
    .line 372
    move-result-object v5

    .line 373
    iget-object v5, v5, LRe/m0;->f:LRe/o0;

    .line 374
    .line 375
    const-string v8, "Failed to merge queued bundle. appId"

    .line 376
    .line 377
    invoke-static {v6}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 378
    .line 379
    .line 380
    move-result-object v9

    .line 381
    invoke-virtual {v5, v8, v9, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 382
    .line 383
    .line 384
    goto :goto_7

    .line 385
    :catch_2
    move-exception v0

    .line 386
    invoke-virtual {v7}, LRe/u1;->j()LRe/m0;

    .line 387
    .line 388
    .line 389
    move-result-object v5

    .line 390
    iget-object v5, v5, LRe/m0;->f:LRe/o0;

    .line 391
    .line 392
    const-string v8, "Failed to unzip queued bundle. appId"

    .line 393
    .line 394
    invoke-static {v6}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 395
    .line 396
    .line 397
    move-result-object v9

    .line 398
    invoke-virtual {v5, v8, v9, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 399
    .line 400
    .line 401
    :goto_7
    invoke-interface {v11}, Landroid/database/Cursor;->moveToNext()Z

    .line 402
    .line 403
    .line 404
    move-result v0
    :try_end_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 405
    if-eqz v0, :cond_b

    .line 406
    .line 407
    if-le v13, v4, :cond_a

    .line 408
    .line 409
    goto :goto_8

    .line 410
    :cond_a
    const/4 v5, 0x0

    .line 411
    const/4 v8, 0x1

    .line 412
    goto/16 :goto_2

    .line 413
    .line 414
    :cond_b
    :goto_8
    invoke-interface {v11}, Landroid/database/Cursor;->close()V

    .line 415
    .line 416
    .line 417
    move-object v0, v12

    .line 418
    goto :goto_a

    .line 419
    :catchall_1
    move-exception v0

    .line 420
    const/4 v10, 0x0

    .line 421
    goto/16 :goto_31

    .line 422
    .line 423
    :catch_3
    move-exception v0

    .line 424
    const/4 v11, 0x0

    .line 425
    :goto_9
    :try_start_8
    invoke-virtual {v7}, LRe/u1;->j()LRe/m0;

    .line 426
    .line 427
    .line 428
    move-result-object v4

    .line 429
    iget-object v4, v4, LRe/m0;->f:LRe/o0;

    .line 430
    .line 431
    const-string v5, "Error querying bundles. appId"

    .line 432
    .line 433
    invoke-static {v6}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 434
    .line 435
    .line 436
    move-result-object v7

    .line 437
    invoke-virtual {v4, v5, v7, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 438
    .line 439
    .line 440
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 441
    .line 442
    if-eqz v11, :cond_c

    .line 443
    .line 444
    invoke-interface {v11}, Landroid/database/Cursor;->close()V

    .line 445
    .line 446
    .line 447
    :cond_c
    :goto_a
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 448
    .line 449
    .line 450
    move-result v4

    .line 451
    if-nez v4, :cond_59

    .line 452
    .line 453
    invoke-virtual {v1, v6}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 454
    .line 455
    .line 456
    move-result-object v4

    .line 457
    sget-object v5, LRe/y1$a;->zza:LRe/y1$a;

    .line 458
    .line 459
    invoke-virtual {v4, v5}, LRe/y1;->i(LRe/y1$a;)Z

    .line 460
    .line 461
    .line 462
    move-result v4

    .line 463
    if-eqz v4, :cond_10

    .line 464
    .line 465
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 466
    .line 467
    .line 468
    move-result-object v4

    .line 469
    :cond_d
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 470
    .line 471
    .line 472
    move-result v5

    .line 473
    if-eqz v5, :cond_e

    .line 474
    .line 475
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    move-result-object v5

    .line 479
    check-cast v5, Landroid/util/Pair;

    .line 480
    .line 481
    iget-object v5, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 482
    .line 483
    check-cast v5, Lcom/google/android/gms/internal/measurement/O1;

    .line 484
    .line 485
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/O1;->X()Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v7

    .line 489
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    .line 490
    .line 491
    .line 492
    move-result v7

    .line 493
    if-nez v7, :cond_d

    .line 494
    .line 495
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/O1;->X()Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    move-result-object v4

    .line 499
    goto :goto_b

    .line 500
    :cond_e
    const/4 v4, 0x0

    .line 501
    :goto_b
    if-eqz v4, :cond_10

    .line 502
    .line 503
    const/4 v5, 0x0

    .line 504
    :goto_c
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 505
    .line 506
    .line 507
    move-result v7

    .line 508
    if-ge v5, v7, :cond_10

    .line 509
    .line 510
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    move-result-object v7

    .line 514
    check-cast v7, Landroid/util/Pair;

    .line 515
    .line 516
    iget-object v7, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 517
    .line 518
    check-cast v7, Lcom/google/android/gms/internal/measurement/O1;

    .line 519
    .line 520
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/O1;->X()Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v8

    .line 524
    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    .line 525
    .line 526
    .line 527
    move-result v8

    .line 528
    if-nez v8, :cond_f

    .line 529
    .line 530
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/O1;->X()Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v7

    .line 534
    invoke-virtual {v7, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 535
    .line 536
    .line 537
    move-result v7

    .line 538
    if-nez v7, :cond_f

    .line 539
    .line 540
    const/4 v7, 0x0

    .line 541
    invoke-interface {v0, v7, v5}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 542
    .line 543
    .line 544
    move-result-object v0

    .line 545
    goto :goto_d

    .line 546
    :cond_f
    add-int/lit8 v5, v5, 0x1

    .line 547
    .line 548
    goto :goto_c

    .line 549
    :cond_10
    :goto_d
    invoke-static {}, Lcom/google/android/gms/internal/measurement/N1;->C()Lcom/google/android/gms/internal/measurement/N1$a;

    .line 550
    .line 551
    .line 552
    move-result-object v4

    .line 553
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 554
    .line 555
    .line 556
    move-result v5

    .line 557
    new-instance v7, Ljava/util/ArrayList;

    .line 558
    .line 559
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 560
    .line 561
    .line 562
    move-result v8

    .line 563
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 564
    .line 565
    .line 566
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 567
    .line 568
    .line 569
    move-result-object v8

    .line 570
    iget-object v8, v8, LRe/j;->d:LRe/l;

    .line 571
    .line 572
    const-string v9, "gaia_collection_enabled"

    .line 573
    .line 574
    invoke-interface {v8, v6, v9}, LRe/l;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 575
    .line 576
    .line 577
    move-result-object v8

    .line 578
    const-string v9, "1"

    .line 579
    .line 580
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 581
    .line 582
    .line 583
    move-result v8

    .line 584
    if-eqz v8, :cond_11

    .line 585
    .line 586
    invoke-virtual {v1, v6}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 587
    .line 588
    .line 589
    move-result-object v8

    .line 590
    sget-object v9, LRe/y1$a;->zza:LRe/y1$a;

    .line 591
    .line 592
    invoke-virtual {v8, v9}, LRe/y1;->i(LRe/y1$a;)Z

    .line 593
    .line 594
    .line 595
    move-result v8

    .line 596
    if-eqz v8, :cond_11

    .line 597
    .line 598
    const/4 v8, 0x1

    .line 599
    goto :goto_e

    .line 600
    :cond_11
    const/4 v8, 0x0

    .line 601
    :goto_e
    invoke-virtual {v1, v6}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 602
    .line 603
    .line 604
    move-result-object v9

    .line 605
    sget-object v10, LRe/y1$a;->zza:LRe/y1$a;

    .line 606
    .line 607
    invoke-virtual {v9, v10}, LRe/y1;->i(LRe/y1$a;)Z

    .line 608
    .line 609
    .line 610
    move-result v9

    .line 611
    invoke-virtual {v1, v6}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 612
    .line 613
    .line 614
    move-result-object v10

    .line 615
    sget-object v11, LRe/y1$a;->zzb:LRe/y1$a;

    .line 616
    .line 617
    invoke-virtual {v10, v11}, LRe/y1;->i(LRe/y1$a;)Z

    .line 618
    .line 619
    .line 620
    move-result v10

    .line 621
    sget-object v11, Lcom/google/android/gms/internal/measurement/F5;->b:Lcom/google/android/gms/internal/measurement/F5;

    .line 622
    .line 623
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/F5;->get()Ljava/lang/Object;

    .line 624
    .line 625
    .line 626
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 627
    .line 628
    .line 629
    move-result-object v11

    .line 630
    sget-object v12, LRe/I;->K0:LRe/S;

    .line 631
    .line 632
    invoke-virtual {v11, v6, v12}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 633
    .line 634
    .line 635
    move-result v11

    .line 636
    iget-object v12, v1, LRe/c4;->k:LRe/b4;

    .line 637
    .line 638
    iget-object v13, v12, LRe/u1;->a:LRe/R0;

    .line 639
    .line 640
    iget-object v14, v13, LRe/R0;->g:LRe/j;

    .line 641
    .line 642
    sget-object v15, LRe/I;->O0:LRe/S;

    .line 643
    .line 644
    move/from16 v17, v8

    .line 645
    .line 646
    const/4 v8, 0x0

    .line 647
    invoke-virtual {v14, v8, v15}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 648
    .line 649
    .line 650
    move-result v14

    .line 651
    const-string v8, "x-gtm-server-preview"

    .line 652
    .line 653
    if-eqz v14, :cond_1e

    .line 654
    .line 655
    invoke-virtual {v12}, LRe/T3;->i()LRe/o;

    .line 656
    .line 657
    .line 658
    move-result-object v14

    .line 659
    invoke-virtual {v14, v6}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 660
    .line 661
    .line 662
    move-result-object v14

    .line 663
    if-eqz v14, :cond_12

    .line 664
    .line 665
    invoke-virtual {v14}, LRe/P;->n()Z

    .line 666
    .line 667
    .line 668
    move-result v20

    .line 669
    if-nez v20, :cond_13

    .line 670
    .line 671
    :cond_12
    move-object/from16 v25, v4

    .line 672
    .line 673
    move/from16 v20, v9

    .line 674
    .line 675
    move/from16 v21, v10

    .line 676
    .line 677
    move/from16 v22, v11

    .line 678
    .line 679
    goto/16 :goto_15

    .line 680
    .line 681
    :cond_13
    move/from16 v20, v9

    .line 682
    .line 683
    invoke-static {}, Lcom/google/android/gms/internal/measurement/S1;->t()Lcom/google/android/gms/internal/measurement/S1$a;

    .line 684
    .line 685
    .line 686
    move-result-object v9

    .line 687
    move/from16 v21, v10

    .line 688
    .line 689
    sget-object v10, Lcom/google/android/gms/internal/measurement/S1$d;->zzb:Lcom/google/android/gms/internal/measurement/S1$d;

    .line 690
    .line 691
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 692
    .line 693
    .line 694
    move/from16 v22, v11

    .line 695
    .line 696
    iget-object v11, v9, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 697
    .line 698
    check-cast v11, Lcom/google/android/gms/internal/measurement/S1;

    .line 699
    .line 700
    invoke-static {v11, v10}, Lcom/google/android/gms/internal/measurement/S1;->w(Lcom/google/android/gms/internal/measurement/S1;Lcom/google/android/gms/internal/measurement/S1$d;)V

    .line 701
    .line 702
    .line 703
    invoke-virtual {v14}, LRe/P;->o()I

    .line 704
    .line 705
    .line 706
    move-result v11

    .line 707
    invoke-static {v11}, Lcom/google/android/gms/internal/measurement/S1$b;->e(I)Lcom/google/android/gms/internal/measurement/S1$b;

    .line 708
    .line 709
    .line 710
    move-result-object v11

    .line 711
    invoke-static {v11}, Lne/m;->h(Ljava/lang/Object;)V

    .line 712
    .line 713
    .line 714
    invoke-virtual {v9, v11}, Lcom/google/android/gms/internal/measurement/S1$a;->m(Lcom/google/android/gms/internal/measurement/S1$b;)V

    .line 715
    .line 716
    .line 717
    invoke-virtual {v14}, LRe/P;->g()Ljava/lang/String;

    .line 718
    .line 719
    .line 720
    move-result-object v11

    .line 721
    invoke-virtual {v12, v6, v11}, LRe/b4;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 722
    .line 723
    .line 724
    move-result v11

    .line 725
    if-nez v11, :cond_14

    .line 726
    .line 727
    sget-object v8, Lcom/google/android/gms/internal/measurement/S1$c;->zzc:Lcom/google/android/gms/internal/measurement/S1$c;

    .line 728
    .line 729
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 730
    .line 731
    .line 732
    iget-object v10, v9, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 733
    .line 734
    check-cast v10, Lcom/google/android/gms/internal/measurement/S1;

    .line 735
    .line 736
    invoke-static {v10, v8}, Lcom/google/android/gms/internal/measurement/S1;->v(Lcom/google/android/gms/internal/measurement/S1;Lcom/google/android/gms/internal/measurement/S1$c;)V

    .line 737
    .line 738
    .line 739
    new-instance v8, LRe/a4;

    .line 740
    .line 741
    invoke-virtual {v12, v6}, LRe/b4;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 742
    .line 743
    .line 744
    move-result-object v10

    .line 745
    sget-object v11, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 746
    .line 747
    sget-object v13, LRe/B2;->zza:LRe/B2;

    .line 748
    .line 749
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 750
    .line 751
    .line 752
    move-result-object v9

    .line 753
    check-cast v9, Lcom/google/android/gms/internal/measurement/S1;

    .line 754
    .line 755
    invoke-direct {v8, v10, v11, v13, v9}, LRe/a4;-><init>(Ljava/lang/String;Ljava/util/Map;LRe/B2;Lcom/google/android/gms/internal/measurement/S1;)V

    .line 756
    .line 757
    .line 758
    move-object/from16 v25, v4

    .line 759
    .line 760
    goto/16 :goto_19

    .line 761
    .line 762
    :cond_14
    invoke-virtual {v14}, LRe/P;->f()Ljava/lang/String;

    .line 763
    .line 764
    .line 765
    move-result-object v11

    .line 766
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 767
    .line 768
    .line 769
    move-object/from16 v23, v14

    .line 770
    .line 771
    iget-object v14, v9, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 772
    .line 773
    check-cast v14, Lcom/google/android/gms/internal/measurement/S1;

    .line 774
    .line 775
    invoke-static {v14, v10}, Lcom/google/android/gms/internal/measurement/S1;->w(Lcom/google/android/gms/internal/measurement/S1;Lcom/google/android/gms/internal/measurement/S1$d;)V

    .line 776
    .line 777
    .line 778
    invoke-virtual {v12}, LRe/T3;->l()LRe/G0;

    .line 779
    .line 780
    .line 781
    move-result-object v10

    .line 782
    invoke-virtual/range {v23 .. v23}, LRe/P;->f()Ljava/lang/String;

    .line 783
    .line 784
    .line 785
    move-result-object v14

    .line 786
    invoke-virtual {v10, v14}, LRe/G0;->z(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/t1;

    .line 787
    .line 788
    .line 789
    move-result-object v10

    .line 790
    if-eqz v10, :cond_15

    .line 791
    .line 792
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/t1;->N()Z

    .line 793
    .line 794
    .line 795
    move-result v14

    .line 796
    if-nez v14, :cond_16

    .line 797
    .line 798
    :cond_15
    move-object/from16 v25, v4

    .line 799
    .line 800
    goto/16 :goto_12

    .line 801
    .line 802
    :cond_16
    new-instance v14, Ljava/util/HashMap;

    .line 803
    .line 804
    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    .line 805
    .line 806
    .line 807
    invoke-virtual/range {v23 .. v23}, LRe/P;->l()Ljava/lang/String;

    .line 808
    .line 809
    .line 810
    move-result-object v24

    .line 811
    invoke-static/range {v24 .. v24}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 812
    .line 813
    .line 814
    move-result v24

    .line 815
    if-nez v24, :cond_17

    .line 816
    .line 817
    move-object/from16 v24, v10

    .line 818
    .line 819
    invoke-virtual/range {v23 .. v23}, LRe/P;->l()Ljava/lang/String;

    .line 820
    .line 821
    .line 822
    move-result-object v10

    .line 823
    invoke-virtual {v14, v8, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 824
    .line 825
    .line 826
    goto :goto_f

    .line 827
    :cond_17
    move-object/from16 v24, v10

    .line 828
    .line 829
    :goto_f
    invoke-virtual/range {v24 .. v24}, Lcom/google/android/gms/internal/measurement/t1;->E()Lcom/google/android/gms/internal/measurement/y1;

    .line 830
    .line 831
    .line 832
    move-result-object v8

    .line 833
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/y1;->w()Ljava/lang/String;

    .line 834
    .line 835
    .line 836
    move-result-object v8

    .line 837
    invoke-virtual/range {v23 .. v23}, LRe/P;->o()I

    .line 838
    .line 839
    .line 840
    move-result v10

    .line 841
    invoke-static {v10}, Lcom/google/android/gms/internal/measurement/S1$b;->e(I)Lcom/google/android/gms/internal/measurement/S1$b;

    .line 842
    .line 843
    .line 844
    move-result-object v10

    .line 845
    move-object/from16 v25, v4

    .line 846
    .line 847
    if-eqz v10, :cond_18

    .line 848
    .line 849
    sget-object v4, Lcom/google/android/gms/internal/measurement/S1$b;->zzb:Lcom/google/android/gms/internal/measurement/S1$b;

    .line 850
    .line 851
    if-eq v10, v4, :cond_18

    .line 852
    .line 853
    invoke-virtual {v9, v10}, Lcom/google/android/gms/internal/measurement/S1$a;->m(Lcom/google/android/gms/internal/measurement/S1$b;)V

    .line 854
    .line 855
    .line 856
    goto :goto_10

    .line 857
    :cond_18
    iget-object v4, v13, LRe/R0;->g:LRe/j;

    .line 858
    .line 859
    const/4 v10, 0x0

    .line 860
    invoke-virtual {v4, v10, v15}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 861
    .line 862
    .line 863
    move-result v4

    .line 864
    if-nez v4, :cond_19

    .line 865
    .line 866
    sget-object v4, Lcom/google/android/gms/internal/measurement/S1$b;->zzj:Lcom/google/android/gms/internal/measurement/S1$b;

    .line 867
    .line 868
    invoke-virtual {v9, v4}, Lcom/google/android/gms/internal/measurement/S1$a;->m(Lcom/google/android/gms/internal/measurement/S1$b;)V

    .line 869
    .line 870
    .line 871
    goto :goto_10

    .line 872
    :cond_19
    invoke-virtual/range {v23 .. v23}, LRe/P;->f()Ljava/lang/String;

    .line 873
    .line 874
    .line 875
    move-result-object v4

    .line 876
    invoke-static {v4}, LRe/b4;->o(Ljava/lang/String;)Z

    .line 877
    .line 878
    .line 879
    move-result v4

    .line 880
    if-eqz v4, :cond_1a

    .line 881
    .line 882
    sget-object v4, Lcom/google/android/gms/internal/measurement/S1$b;->zzk:Lcom/google/android/gms/internal/measurement/S1$b;

    .line 883
    .line 884
    invoke-virtual {v9, v4}, Lcom/google/android/gms/internal/measurement/S1$a;->m(Lcom/google/android/gms/internal/measurement/S1$b;)V

    .line 885
    .line 886
    .line 887
    goto :goto_10

    .line 888
    :cond_1a
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 889
    .line 890
    .line 891
    move-result v4

    .line 892
    if-eqz v4, :cond_1c

    .line 893
    .line 894
    sget-object v4, Lcom/google/android/gms/internal/measurement/S1$b;->zzl:Lcom/google/android/gms/internal/measurement/S1$b;

    .line 895
    .line 896
    invoke-virtual {v9, v4}, Lcom/google/android/gms/internal/measurement/S1$a;->m(Lcom/google/android/gms/internal/measurement/S1$b;)V

    .line 897
    .line 898
    .line 899
    :goto_10
    invoke-virtual/range {v24 .. v24}, Lcom/google/android/gms/internal/measurement/t1;->E()Lcom/google/android/gms/internal/measurement/y1;

    .line 900
    .line 901
    .line 902
    move-result-object v4

    .line 903
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 904
    .line 905
    .line 906
    invoke-virtual/range {v24 .. v24}, Lcom/google/android/gms/internal/measurement/t1;->E()Lcom/google/android/gms/internal/measurement/y1;

    .line 907
    .line 908
    .line 909
    move-result-object v4

    .line 910
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 911
    .line 912
    .line 913
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 914
    .line 915
    .line 916
    move-result v4

    .line 917
    if-nez v4, :cond_1b

    .line 918
    .line 919
    invoke-virtual {v12}, LRe/u1;->j()LRe/m0;

    .line 920
    .line 921
    .line 922
    move-result-object v4

    .line 923
    const-string v10, "[sgtm] Eligible for local service direct upload. appId"

    .line 924
    .line 925
    iget-object v4, v4, LRe/m0;->H:LRe/o0;

    .line 926
    .line 927
    invoke-virtual {v4, v11, v10}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 928
    .line 929
    .line 930
    sget-object v4, Lcom/google/android/gms/internal/measurement/S1$d;->zzd:Lcom/google/android/gms/internal/measurement/S1$d;

    .line 931
    .line 932
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 933
    .line 934
    .line 935
    iget-object v10, v9, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 936
    .line 937
    check-cast v10, Lcom/google/android/gms/internal/measurement/S1;

    .line 938
    .line 939
    invoke-static {v10, v4}, Lcom/google/android/gms/internal/measurement/S1;->w(Lcom/google/android/gms/internal/measurement/S1;Lcom/google/android/gms/internal/measurement/S1$d;)V

    .line 940
    .line 941
    .line 942
    sget-object v4, Lcom/google/android/gms/internal/measurement/S1$c;->zzb:Lcom/google/android/gms/internal/measurement/S1$c;

    .line 943
    .line 944
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 945
    .line 946
    .line 947
    iget-object v10, v9, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 948
    .line 949
    check-cast v10, Lcom/google/android/gms/internal/measurement/S1;

    .line 950
    .line 951
    invoke-static {v10, v4}, Lcom/google/android/gms/internal/measurement/S1;->v(Lcom/google/android/gms/internal/measurement/S1;Lcom/google/android/gms/internal/measurement/S1$c;)V

    .line 952
    .line 953
    .line 954
    new-instance v4, LRe/a4;

    .line 955
    .line 956
    sget-object v10, LRe/B2;->zzc:LRe/B2;

    .line 957
    .line 958
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 959
    .line 960
    .line 961
    move-result-object v11

    .line 962
    check-cast v11, Lcom/google/android/gms/internal/measurement/S1;

    .line 963
    .line 964
    invoke-direct {v4, v8, v14, v10, v11}, LRe/a4;-><init>(Ljava/lang/String;Ljava/util/Map;LRe/B2;Lcom/google/android/gms/internal/measurement/S1;)V

    .line 965
    .line 966
    .line 967
    goto :goto_13

    .line 968
    :cond_1b
    sget-object v4, Lcom/google/android/gms/internal/measurement/S1$c;->zze:Lcom/google/android/gms/internal/measurement/S1$c;

    .line 969
    .line 970
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 971
    .line 972
    .line 973
    iget-object v8, v9, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 974
    .line 975
    check-cast v8, Lcom/google/android/gms/internal/measurement/S1;

    .line 976
    .line 977
    invoke-static {v8, v4}, Lcom/google/android/gms/internal/measurement/S1;->v(Lcom/google/android/gms/internal/measurement/S1;Lcom/google/android/gms/internal/measurement/S1$c;)V

    .line 978
    .line 979
    .line 980
    invoke-virtual {v12}, LRe/u1;->j()LRe/m0;

    .line 981
    .line 982
    .line 983
    move-result-object v4

    .line 984
    invoke-virtual/range {v23 .. v23}, LRe/P;->f()Ljava/lang/String;

    .line 985
    .line 986
    .line 987
    move-result-object v8

    .line 988
    iget-object v4, v4, LRe/m0;->H:LRe/o0;

    .line 989
    .line 990
    const-string v10, "[sgtm] Local service, missing sgtm_server_url"

    .line 991
    .line 992
    invoke-virtual {v4, v8, v10}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 993
    .line 994
    .line 995
    :goto_11
    const/4 v4, 0x0

    .line 996
    goto :goto_13

    .line 997
    :cond_1c
    invoke-virtual {v12}, LRe/u1;->j()LRe/m0;

    .line 998
    .line 999
    .line 1000
    move-result-object v4

    .line 1001
    const-string v10, "[sgtm] Eligible for client side upload. appId"

    .line 1002
    .line 1003
    iget-object v4, v4, LRe/m0;->H:LRe/o0;

    .line 1004
    .line 1005
    invoke-virtual {v4, v11, v10}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1006
    .line 1007
    .line 1008
    sget-object v4, Lcom/google/android/gms/internal/measurement/S1$d;->zzc:Lcom/google/android/gms/internal/measurement/S1$d;

    .line 1009
    .line 1010
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1011
    .line 1012
    .line 1013
    iget-object v10, v9, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1014
    .line 1015
    check-cast v10, Lcom/google/android/gms/internal/measurement/S1;

    .line 1016
    .line 1017
    invoke-static {v10, v4}, Lcom/google/android/gms/internal/measurement/S1;->w(Lcom/google/android/gms/internal/measurement/S1;Lcom/google/android/gms/internal/measurement/S1$d;)V

    .line 1018
    .line 1019
    .line 1020
    sget-object v4, Lcom/google/android/gms/internal/measurement/S1$b;->zzb:Lcom/google/android/gms/internal/measurement/S1$b;

    .line 1021
    .line 1022
    invoke-virtual {v9, v4}, Lcom/google/android/gms/internal/measurement/S1$a;->m(Lcom/google/android/gms/internal/measurement/S1$b;)V

    .line 1023
    .line 1024
    .line 1025
    new-instance v4, LRe/a4;

    .line 1026
    .line 1027
    sget-object v10, LRe/B2;->zzd:LRe/B2;

    .line 1028
    .line 1029
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v11

    .line 1033
    check-cast v11, Lcom/google/android/gms/internal/measurement/S1;

    .line 1034
    .line 1035
    invoke-direct {v4, v8, v14, v10, v11}, LRe/a4;-><init>(Ljava/lang/String;Ljava/util/Map;LRe/B2;Lcom/google/android/gms/internal/measurement/S1;)V

    .line 1036
    .line 1037
    .line 1038
    goto :goto_13

    .line 1039
    :goto_12
    invoke-virtual {v12}, LRe/u1;->j()LRe/m0;

    .line 1040
    .line 1041
    .line 1042
    move-result-object v4

    .line 1043
    const-string v8, "[sgtm] Missing sgtm_setting in remote config. appId"

    .line 1044
    .line 1045
    iget-object v4, v4, LRe/m0;->H:LRe/o0;

    .line 1046
    .line 1047
    invoke-virtual {v4, v11, v8}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1048
    .line 1049
    .line 1050
    sget-object v4, Lcom/google/android/gms/internal/measurement/S1$c;->zzd:Lcom/google/android/gms/internal/measurement/S1$c;

    .line 1051
    .line 1052
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1053
    .line 1054
    .line 1055
    iget-object v8, v9, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1056
    .line 1057
    check-cast v8, Lcom/google/android/gms/internal/measurement/S1;

    .line 1058
    .line 1059
    invoke-static {v8, v4}, Lcom/google/android/gms/internal/measurement/S1;->v(Lcom/google/android/gms/internal/measurement/S1;Lcom/google/android/gms/internal/measurement/S1$c;)V

    .line 1060
    .line 1061
    .line 1062
    goto :goto_11

    .line 1063
    :goto_13
    if-eqz v4, :cond_1d

    .line 1064
    .line 1065
    :goto_14
    move-object v8, v4

    .line 1066
    goto/16 :goto_19

    .line 1067
    .line 1068
    :cond_1d
    new-instance v8, LRe/a4;

    .line 1069
    .line 1070
    invoke-virtual {v12, v6}, LRe/b4;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v4

    .line 1074
    sget-object v10, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 1075
    .line 1076
    sget-object v11, LRe/B2;->zza:LRe/B2;

    .line 1077
    .line 1078
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 1079
    .line 1080
    .line 1081
    move-result-object v9

    .line 1082
    check-cast v9, Lcom/google/android/gms/internal/measurement/S1;

    .line 1083
    .line 1084
    invoke-direct {v8, v4, v10, v11, v9}, LRe/a4;-><init>(Ljava/lang/String;Ljava/util/Map;LRe/B2;Lcom/google/android/gms/internal/measurement/S1;)V

    .line 1085
    .line 1086
    .line 1087
    goto/16 :goto_19

    .line 1088
    .line 1089
    :goto_15
    new-instance v8, LRe/a4;

    .line 1090
    .line 1091
    invoke-virtual {v12, v6}, LRe/b4;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1092
    .line 1093
    .line 1094
    move-result-object v4

    .line 1095
    sget-object v9, LRe/B2;->zza:LRe/B2;

    .line 1096
    .line 1097
    invoke-direct {v8, v4, v9}, LRe/a4;-><init>(Ljava/lang/String;LRe/B2;)V

    .line 1098
    .line 1099
    .line 1100
    goto/16 :goto_19

    .line 1101
    .line 1102
    :cond_1e
    move-object/from16 v25, v4

    .line 1103
    .line 1104
    move/from16 v20, v9

    .line 1105
    .line 1106
    move/from16 v21, v10

    .line 1107
    .line 1108
    move/from16 v22, v11

    .line 1109
    .line 1110
    invoke-virtual {v12}, LRe/T3;->i()LRe/o;

    .line 1111
    .line 1112
    .line 1113
    move-result-object v4

    .line 1114
    invoke-virtual {v4, v6}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v4

    .line 1118
    if-nez v4, :cond_1f

    .line 1119
    .line 1120
    new-instance v8, LRe/a4;

    .line 1121
    .line 1122
    invoke-virtual {v12, v6}, LRe/b4;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v4

    .line 1126
    sget-object v9, LRe/B2;->zza:LRe/B2;

    .line 1127
    .line 1128
    invoke-direct {v8, v4, v9}, LRe/a4;-><init>(Ljava/lang/String;LRe/B2;)V

    .line 1129
    .line 1130
    .line 1131
    goto/16 :goto_19

    .line 1132
    .line 1133
    :cond_1f
    invoke-virtual {v4}, LRe/P;->g()Ljava/lang/String;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v9

    .line 1137
    invoke-virtual {v12, v6, v9}, LRe/b4;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 1138
    .line 1139
    .line 1140
    move-result v9

    .line 1141
    if-nez v9, :cond_20

    .line 1142
    .line 1143
    new-instance v8, LRe/a4;

    .line 1144
    .line 1145
    invoke-virtual {v12, v6}, LRe/b4;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1146
    .line 1147
    .line 1148
    move-result-object v4

    .line 1149
    sget-object v9, LRe/B2;->zza:LRe/B2;

    .line 1150
    .line 1151
    invoke-direct {v8, v4, v9}, LRe/a4;-><init>(Ljava/lang/String;LRe/B2;)V

    .line 1152
    .line 1153
    .line 1154
    goto/16 :goto_19

    .line 1155
    .line 1156
    :cond_20
    invoke-virtual {v4}, LRe/P;->n()Z

    .line 1157
    .line 1158
    .line 1159
    move-result v9

    .line 1160
    if-nez v9, :cond_22

    .line 1161
    .line 1162
    :cond_21
    :goto_16
    const/4 v4, 0x0

    .line 1163
    goto/16 :goto_18

    .line 1164
    .line 1165
    :cond_22
    invoke-virtual {v12}, LRe/u1;->j()LRe/m0;

    .line 1166
    .line 1167
    .line 1168
    move-result-object v9

    .line 1169
    const-string v10, "sgtm upload enabled in manifest."

    .line 1170
    .line 1171
    iget-object v9, v9, LRe/m0;->H:LRe/o0;

    .line 1172
    .line 1173
    invoke-virtual {v9, v10}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1174
    .line 1175
    .line 1176
    invoke-virtual {v12}, LRe/T3;->l()LRe/G0;

    .line 1177
    .line 1178
    .line 1179
    move-result-object v9

    .line 1180
    invoke-virtual {v4}, LRe/P;->f()Ljava/lang/String;

    .line 1181
    .line 1182
    .line 1183
    move-result-object v10

    .line 1184
    invoke-virtual {v9, v10}, LRe/G0;->z(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/t1;

    .line 1185
    .line 1186
    .line 1187
    move-result-object v9

    .line 1188
    if-eqz v9, :cond_21

    .line 1189
    .line 1190
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t1;->N()Z

    .line 1191
    .line 1192
    .line 1193
    move-result v10

    .line 1194
    if-nez v10, :cond_23

    .line 1195
    .line 1196
    goto :goto_16

    .line 1197
    :cond_23
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t1;->E()Lcom/google/android/gms/internal/measurement/y1;

    .line 1198
    .line 1199
    .line 1200
    move-result-object v10

    .line 1201
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/y1;->x()Ljava/lang/String;

    .line 1202
    .line 1203
    .line 1204
    move-result-object v10

    .line 1205
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1206
    .line 1207
    .line 1208
    move-result v11

    .line 1209
    if-eqz v11, :cond_24

    .line 1210
    .line 1211
    goto :goto_16

    .line 1212
    :cond_24
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t1;->E()Lcom/google/android/gms/internal/measurement/y1;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v9

    .line 1216
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/y1;->v()Ljava/lang/String;

    .line 1217
    .line 1218
    .line 1219
    move-result-object v9

    .line 1220
    invoke-virtual {v12}, LRe/u1;->j()LRe/m0;

    .line 1221
    .line 1222
    .line 1223
    move-result-object v11

    .line 1224
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1225
    .line 1226
    .line 1227
    move-result v13

    .line 1228
    if-eqz v13, :cond_25

    .line 1229
    .line 1230
    const-string v13, "Y"

    .line 1231
    .line 1232
    goto :goto_17

    .line 1233
    :cond_25
    const-string v13, "N"

    .line 1234
    .line 1235
    :goto_17
    iget-object v11, v11, LRe/m0;->H:LRe/o0;

    .line 1236
    .line 1237
    const-string v14, "sgtm configured with upload_url, server_info"

    .line 1238
    .line 1239
    invoke-virtual {v11, v14, v10, v13}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1240
    .line 1241
    .line 1242
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1243
    .line 1244
    .line 1245
    move-result v11

    .line 1246
    if-eqz v11, :cond_26

    .line 1247
    .line 1248
    new-instance v4, LRe/a4;

    .line 1249
    .line 1250
    sget-object v8, LRe/B2;->zzc:LRe/B2;

    .line 1251
    .line 1252
    invoke-direct {v4, v10, v8}, LRe/a4;-><init>(Ljava/lang/String;LRe/B2;)V

    .line 1253
    .line 1254
    .line 1255
    goto :goto_18

    .line 1256
    :cond_26
    const-string v11, "x-sgtm-server-info"

    .line 1257
    .line 1258
    invoke-static {v11, v9}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 1259
    .line 1260
    .line 1261
    move-result-object v9

    .line 1262
    invoke-virtual {v4}, LRe/P;->l()Ljava/lang/String;

    .line 1263
    .line 1264
    .line 1265
    move-result-object v11

    .line 1266
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1267
    .line 1268
    .line 1269
    move-result v11

    .line 1270
    if-nez v11, :cond_27

    .line 1271
    .line 1272
    invoke-virtual {v4}, LRe/P;->l()Ljava/lang/String;

    .line 1273
    .line 1274
    .line 1275
    move-result-object v4

    .line 1276
    invoke-virtual {v9, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1277
    .line 1278
    .line 1279
    :cond_27
    new-instance v4, LRe/a4;

    .line 1280
    .line 1281
    sget-object v8, LRe/B2;->zzc:LRe/B2;

    .line 1282
    .line 1283
    const/4 v11, 0x0

    .line 1284
    invoke-direct {v4, v10, v9, v8, v11}, LRe/a4;-><init>(Ljava/lang/String;Ljava/util/Map;LRe/B2;Lcom/google/android/gms/internal/measurement/S1;)V

    .line 1285
    .line 1286
    .line 1287
    :goto_18
    if-eqz v4, :cond_28

    .line 1288
    .line 1289
    goto/16 :goto_14

    .line 1290
    .line 1291
    :cond_28
    new-instance v8, LRe/a4;

    .line 1292
    .line 1293
    invoke-virtual {v12, v6}, LRe/b4;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1294
    .line 1295
    .line 1296
    move-result-object v4

    .line 1297
    sget-object v9, LRe/B2;->zza:LRe/B2;

    .line 1298
    .line 1299
    invoke-direct {v8, v4, v9}, LRe/a4;-><init>(Ljava/lang/String;LRe/B2;)V

    .line 1300
    .line 1301
    .line 1302
    :goto_19
    const/4 v4, 0x0

    .line 1303
    :goto_1a
    const-string v9, "."

    .line 1304
    .line 1305
    iget-object v10, v1, LRe/c4;->g:LRe/j4;

    .line 1306
    .line 1307
    if-ge v4, v5, :cond_43

    .line 1308
    .line 1309
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1310
    .line 1311
    .line 1312
    move-result-object v11

    .line 1313
    check-cast v11, Landroid/util/Pair;

    .line 1314
    .line 1315
    iget-object v11, v11, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 1316
    .line 1317
    check-cast v11, Lcom/google/android/gms/internal/measurement/O1;

    .line 1318
    .line 1319
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 1320
    .line 1321
    .line 1322
    move-result-object v11

    .line 1323
    check-cast v11, Lcom/google/android/gms/internal/measurement/O1$a;

    .line 1324
    .line 1325
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1326
    .line 1327
    .line 1328
    move-result-object v13

    .line 1329
    check-cast v13, Landroid/util/Pair;

    .line 1330
    .line 1331
    iget-object v13, v13, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 1332
    .line 1333
    check-cast v13, Ljava/lang/Long;

    .line 1334
    .line 1335
    invoke-virtual {v7, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1336
    .line 1337
    .line 1338
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 1339
    .line 1340
    .line 1341
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1342
    .line 1343
    .line 1344
    iget-object v13, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1345
    .line 1346
    check-cast v13, Lcom/google/android/gms/internal/measurement/O1;

    .line 1347
    .line 1348
    invoke-static {v13}, Lcom/google/android/gms/internal/measurement/O1;->W1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 1349
    .line 1350
    .line 1351
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1352
    .line 1353
    .line 1354
    iget-object v13, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1355
    .line 1356
    check-cast v13, Lcom/google/android/gms/internal/measurement/O1;

    .line 1357
    .line 1358
    invoke-static {v13, v2, v3}, Lcom/google/android/gms/internal/measurement/O1;->R1(Lcom/google/android/gms/internal/measurement/O1;J)V

    .line 1359
    .line 1360
    .line 1361
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1362
    .line 1363
    .line 1364
    iget-object v13, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1365
    .line 1366
    check-cast v13, Lcom/google/android/gms/internal/measurement/O1;

    .line 1367
    .line 1368
    invoke-static {v13}, Lcom/google/android/gms/internal/measurement/O1;->h1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 1369
    .line 1370
    .line 1371
    if-nez v17, :cond_29

    .line 1372
    .line 1373
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1374
    .line 1375
    .line 1376
    iget-object v13, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1377
    .line 1378
    check-cast v13, Lcom/google/android/gms/internal/measurement/O1;

    .line 1379
    .line 1380
    invoke-static {v13}, Lcom/google/android/gms/internal/measurement/O1;->j1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 1381
    .line 1382
    .line 1383
    :cond_29
    if-nez v20, :cond_2a

    .line 1384
    .line 1385
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1386
    .line 1387
    .line 1388
    iget-object v13, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1389
    .line 1390
    check-cast v13, Lcom/google/android/gms/internal/measurement/O1;

    .line 1391
    .line 1392
    invoke-static {v13}, Lcom/google/android/gms/internal/measurement/O1;->M1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 1393
    .line 1394
    .line 1395
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1396
    .line 1397
    .line 1398
    iget-object v13, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1399
    .line 1400
    check-cast v13, Lcom/google/android/gms/internal/measurement/O1;

    .line 1401
    .line 1402
    invoke-static {v13}, Lcom/google/android/gms/internal/measurement/O1;->y1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 1403
    .line 1404
    .line 1405
    :cond_2a
    if-nez v21, :cond_2b

    .line 1406
    .line 1407
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1408
    .line 1409
    .line 1410
    iget-object v13, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1411
    .line 1412
    check-cast v13, Lcom/google/android/gms/internal/measurement/O1;

    .line 1413
    .line 1414
    invoke-static {v13}, Lcom/google/android/gms/internal/measurement/O1;->k0(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 1415
    .line 1416
    .line 1417
    :cond_2b
    iget-object v13, v1, LRe/c4;->a:LRe/G0;

    .line 1418
    .line 1419
    invoke-static {v13}, LRe/c4;->t(LRe/Y3;)V

    .line 1420
    .line 1421
    .line 1422
    invoke-virtual {v13}, LRe/u1;->g()V

    .line 1423
    .line 1424
    .line 1425
    invoke-virtual {v13, v6}, LRe/G0;->G(Ljava/lang/String;)V

    .line 1426
    .line 1427
    .line 1428
    iget-object v14, v13, LRe/G0;->e:LF/a;

    .line 1429
    .line 1430
    invoke-virtual {v14, v6}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1431
    .line 1432
    .line 1433
    move-result-object v15

    .line 1434
    check-cast v15, Ljava/util/Set;

    .line 1435
    .line 1436
    if-eqz v15, :cond_2c

    .line 1437
    .line 1438
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1439
    .line 1440
    .line 1441
    move-object/from16 v23, v0

    .line 1442
    .line 1443
    iget-object v0, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1444
    .line 1445
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 1446
    .line 1447
    check-cast v15, Ljava/util/Set;

    .line 1448
    .line 1449
    invoke-static {v0, v15}, Lcom/google/android/gms/internal/measurement/O1;->g1(Lcom/google/android/gms/internal/measurement/O1;Ljava/util/Set;)V

    .line 1450
    .line 1451
    .line 1452
    goto :goto_1b

    .line 1453
    :cond_2c
    move-object/from16 v23, v0

    .line 1454
    .line 1455
    :goto_1b
    invoke-static {v13}, LRe/c4;->t(LRe/Y3;)V

    .line 1456
    .line 1457
    .line 1458
    invoke-virtual {v13}, LRe/u1;->g()V

    .line 1459
    .line 1460
    .line 1461
    invoke-virtual {v13, v6}, LRe/G0;->G(Ljava/lang/String;)V

    .line 1462
    .line 1463
    .line 1464
    invoke-virtual {v14, v6}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1465
    .line 1466
    .line 1467
    move-result-object v0

    .line 1468
    if-eqz v0, :cond_2e

    .line 1469
    .line 1470
    invoke-virtual {v14, v6}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1471
    .line 1472
    .line 1473
    move-result-object v0

    .line 1474
    check-cast v0, Ljava/util/Set;

    .line 1475
    .line 1476
    const-string v15, "device_model"

    .line 1477
    .line 1478
    invoke-interface {v0, v15}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1479
    .line 1480
    .line 1481
    move-result v0

    .line 1482
    if-nez v0, :cond_2d

    .line 1483
    .line 1484
    invoke-virtual {v14, v6}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1485
    .line 1486
    .line 1487
    move-result-object v0

    .line 1488
    check-cast v0, Ljava/util/Set;

    .line 1489
    .line 1490
    const-string v15, "device_info"

    .line 1491
    .line 1492
    invoke-interface {v0, v15}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1493
    .line 1494
    .line 1495
    move-result v0

    .line 1496
    if-eqz v0, :cond_2e

    .line 1497
    .line 1498
    :cond_2d
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1499
    .line 1500
    .line 1501
    iget-object v0, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1502
    .line 1503
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 1504
    .line 1505
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/O1;->c1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 1506
    .line 1507
    .line 1508
    :cond_2e
    invoke-static {v13}, LRe/c4;->t(LRe/Y3;)V

    .line 1509
    .line 1510
    .line 1511
    invoke-virtual {v13, v6}, LRe/G0;->F(Ljava/lang/String;)Z

    .line 1512
    .line 1513
    .line 1514
    move-result v0

    .line 1515
    const/4 v15, -0x1

    .line 1516
    if-eqz v0, :cond_2f

    .line 1517
    .line 1518
    iget-object v0, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1519
    .line 1520
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 1521
    .line 1522
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1;->V()Ljava/lang/String;

    .line 1523
    .line 1524
    .line 1525
    move-result-object v0

    .line 1526
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1527
    .line 1528
    .line 1529
    move-result v24

    .line 1530
    if-nez v24, :cond_2f

    .line 1531
    .line 1532
    invoke-virtual {v0, v9}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 1533
    .line 1534
    .line 1535
    move-result v9

    .line 1536
    if-eq v9, v15, :cond_2f

    .line 1537
    .line 1538
    const/4 v15, 0x0

    .line 1539
    invoke-virtual {v0, v15, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 1540
    .line 1541
    .line 1542
    move-result-object v0

    .line 1543
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1544
    .line 1545
    .line 1546
    iget-object v9, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1547
    .line 1548
    check-cast v9, Lcom/google/android/gms/internal/measurement/O1;

    .line 1549
    .line 1550
    invoke-static {v9, v0}, Lcom/google/android/gms/internal/measurement/O1;->d2(Lcom/google/android/gms/internal/measurement/O1;Ljava/lang/String;)V

    .line 1551
    .line 1552
    .line 1553
    goto :goto_1c

    .line 1554
    :cond_2f
    const/4 v15, 0x0

    .line 1555
    :goto_1c
    invoke-static {v13}, LRe/c4;->t(LRe/Y3;)V

    .line 1556
    .line 1557
    .line 1558
    invoke-virtual {v13}, LRe/u1;->g()V

    .line 1559
    .line 1560
    .line 1561
    invoke-virtual {v13, v6}, LRe/G0;->G(Ljava/lang/String;)V

    .line 1562
    .line 1563
    .line 1564
    invoke-virtual {v14, v6}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1565
    .line 1566
    .line 1567
    move-result-object v0

    .line 1568
    if-eqz v0, :cond_30

    .line 1569
    .line 1570
    invoke-virtual {v14, v6}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1571
    .line 1572
    .line 1573
    move-result-object v0

    .line 1574
    check-cast v0, Ljava/util/Set;

    .line 1575
    .line 1576
    const-string v9, "user_id"

    .line 1577
    .line 1578
    invoke-interface {v0, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1579
    .line 1580
    .line 1581
    move-result v0

    .line 1582
    if-eqz v0, :cond_30

    .line 1583
    .line 1584
    const-string v0, "_id"

    .line 1585
    .line 1586
    invoke-static {v11, v0}, LRe/j4;->p(Lcom/google/android/gms/internal/measurement/O1$a;Ljava/lang/String;)I

    .line 1587
    .line 1588
    .line 1589
    move-result v0

    .line 1590
    const/4 v9, -0x1

    .line 1591
    if-eq v0, v9, :cond_30

    .line 1592
    .line 1593
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1594
    .line 1595
    .line 1596
    iget-object v9, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1597
    .line 1598
    check-cast v9, Lcom/google/android/gms/internal/measurement/O1;

    .line 1599
    .line 1600
    invoke-static {v9, v0}, Lcom/google/android/gms/internal/measurement/O1;->l0(Lcom/google/android/gms/internal/measurement/O1;I)V

    .line 1601
    .line 1602
    .line 1603
    :cond_30
    invoke-static {v13}, LRe/c4;->t(LRe/Y3;)V

    .line 1604
    .line 1605
    .line 1606
    invoke-virtual {v13}, LRe/u1;->g()V

    .line 1607
    .line 1608
    .line 1609
    invoke-virtual {v13, v6}, LRe/G0;->G(Ljava/lang/String;)V

    .line 1610
    .line 1611
    .line 1612
    invoke-virtual {v14, v6}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1613
    .line 1614
    .line 1615
    move-result-object v0

    .line 1616
    if-eqz v0, :cond_31

    .line 1617
    .line 1618
    invoke-virtual {v14, v6}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1619
    .line 1620
    .line 1621
    move-result-object v0

    .line 1622
    check-cast v0, Ljava/util/Set;

    .line 1623
    .line 1624
    const-string v9, "google_signals"

    .line 1625
    .line 1626
    invoke-interface {v0, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1627
    .line 1628
    .line 1629
    move-result v0

    .line 1630
    if-eqz v0, :cond_31

    .line 1631
    .line 1632
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1633
    .line 1634
    .line 1635
    iget-object v0, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1636
    .line 1637
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 1638
    .line 1639
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/O1;->j1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 1640
    .line 1641
    .line 1642
    :cond_31
    invoke-static {v13}, LRe/c4;->t(LRe/Y3;)V

    .line 1643
    .line 1644
    .line 1645
    invoke-virtual {v13, v6}, LRe/G0;->E(Ljava/lang/String;)Z

    .line 1646
    .line 1647
    .line 1648
    move-result v0

    .line 1649
    if-eqz v0, :cond_34

    .line 1650
    .line 1651
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1652
    .line 1653
    .line 1654
    iget-object v0, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1655
    .line 1656
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 1657
    .line 1658
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/O1;->k0(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 1659
    .line 1660
    .line 1661
    invoke-virtual {v1, v6}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 1662
    .line 1663
    .line 1664
    move-result-object v0

    .line 1665
    sget-object v9, LRe/y1$a;->zzb:LRe/y1$a;

    .line 1666
    .line 1667
    invoke-virtual {v0, v9}, LRe/y1;->i(LRe/y1$a;)Z

    .line 1668
    .line 1669
    .line 1670
    move-result v0

    .line 1671
    if-eqz v0, :cond_34

    .line 1672
    .line 1673
    iget-object v0, v1, LRe/c4;->f0:Ljava/util/HashMap;

    .line 1674
    .line 1675
    invoke-virtual {v0, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1676
    .line 1677
    .line 1678
    move-result-object v9

    .line 1679
    check-cast v9, LRe/c4$a;

    .line 1680
    .line 1681
    if-eqz v9, :cond_32

    .line 1682
    .line 1683
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 1684
    .line 1685
    .line 1686
    move-result-object v15

    .line 1687
    move/from16 v24, v4

    .line 1688
    .line 1689
    sget-object v4, LRe/I;->i0:LRe/S;

    .line 1690
    .line 1691
    invoke-virtual {v15, v6, v4}, LRe/j;->n(Ljava/lang/String;LRe/S;)J

    .line 1692
    .line 1693
    .line 1694
    move-result-wide v26

    .line 1695
    move v15, v5

    .line 1696
    iget-wide v4, v9, LRe/c4$a;->b:J

    .line 1697
    .line 1698
    add-long v26, v26, v4

    .line 1699
    .line 1700
    invoke-virtual {v1}, LRe/c4;->b()Lse/a;

    .line 1701
    .line 1702
    .line 1703
    move-result-object v4

    .line 1704
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1705
    .line 1706
    .line 1707
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1708
    .line 1709
    .line 1710
    move-result-wide v4

    .line 1711
    cmp-long v4, v26, v4

    .line 1712
    .line 1713
    if-gez v4, :cond_33

    .line 1714
    .line 1715
    goto :goto_1d

    .line 1716
    :cond_32
    move/from16 v24, v4

    .line 1717
    .line 1718
    move v15, v5

    .line 1719
    :goto_1d
    new-instance v9, LRe/c4$a;

    .line 1720
    .line 1721
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 1722
    .line 1723
    .line 1724
    move-result-object v4

    .line 1725
    invoke-virtual {v4}, LRe/o4;->t0()Ljava/lang/String;

    .line 1726
    .line 1727
    .line 1728
    move-result-object v4

    .line 1729
    invoke-direct {v9, v1, v4}, LRe/c4$a;-><init>(LRe/c4;Ljava/lang/String;)V

    .line 1730
    .line 1731
    .line 1732
    invoke-virtual {v0, v6, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1733
    .line 1734
    .line 1735
    :cond_33
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1736
    .line 1737
    .line 1738
    iget-object v0, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1739
    .line 1740
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 1741
    .line 1742
    iget-object v4, v9, LRe/c4$a;->a:Ljava/lang/String;

    .line 1743
    .line 1744
    invoke-static {v0, v4}, Lcom/google/android/gms/internal/measurement/O1;->O1(Lcom/google/android/gms/internal/measurement/O1;Ljava/lang/String;)V

    .line 1745
    .line 1746
    .line 1747
    goto :goto_1e

    .line 1748
    :cond_34
    move/from16 v24, v4

    .line 1749
    .line 1750
    move v15, v5

    .line 1751
    :goto_1e
    invoke-static {v13}, LRe/c4;->t(LRe/Y3;)V

    .line 1752
    .line 1753
    .line 1754
    invoke-virtual {v13}, LRe/u1;->g()V

    .line 1755
    .line 1756
    .line 1757
    invoke-virtual {v13, v6}, LRe/G0;->G(Ljava/lang/String;)V

    .line 1758
    .line 1759
    .line 1760
    invoke-virtual {v14, v6}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1761
    .line 1762
    .line 1763
    move-result-object v0

    .line 1764
    if-eqz v0, :cond_35

    .line 1765
    .line 1766
    invoke-virtual {v14, v6}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1767
    .line 1768
    .line 1769
    move-result-object v0

    .line 1770
    check-cast v0, Ljava/util/Set;

    .line 1771
    .line 1772
    const-string v4, "enhanced_user_id"

    .line 1773
    .line 1774
    invoke-interface {v0, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1775
    .line 1776
    .line 1777
    move-result v0

    .line 1778
    if-eqz v0, :cond_35

    .line 1779
    .line 1780
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1781
    .line 1782
    .line 1783
    iget-object v0, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1784
    .line 1785
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 1786
    .line 1787
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/O1;->Q1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 1788
    .line 1789
    .line 1790
    :cond_35
    if-nez v22, :cond_36

    .line 1791
    .line 1792
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1793
    .line 1794
    .line 1795
    iget-object v0, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1796
    .line 1797
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 1798
    .line 1799
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/O1;->Q1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 1800
    .line 1801
    .line 1802
    :cond_36
    if-nez v21, :cond_37

    .line 1803
    .line 1804
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1805
    .line 1806
    .line 1807
    iget-object v0, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1808
    .line 1809
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 1810
    .line 1811
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/O1;->R0(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 1812
    .line 1813
    .line 1814
    :cond_37
    iget-object v0, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1815
    .line 1816
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 1817
    .line 1818
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1;->X()Ljava/lang/String;

    .line 1819
    .line 1820
    .line 1821
    move-result-object v0

    .line 1822
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1823
    .line 1824
    .line 1825
    move-result v4

    .line 1826
    if-nez v4, :cond_38

    .line 1827
    .line 1828
    const-string v4, "00000000-0000-0000-0000-000000000000"

    .line 1829
    .line 1830
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1831
    .line 1832
    .line 1833
    move-result v0

    .line 1834
    if-eqz v0, :cond_3f

    .line 1835
    .line 1836
    :cond_38
    new-instance v0, Ljava/util/ArrayList;

    .line 1837
    .line 1838
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/O1$a;->v()Ljava/util/List;

    .line 1839
    .line 1840
    .line 1841
    move-result-object v4

    .line 1842
    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 1843
    .line 1844
    .line 1845
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1846
    .line 1847
    .line 1848
    move-result-object v4

    .line 1849
    const/4 v5, 0x0

    .line 1850
    const/4 v9, 0x0

    .line 1851
    const/4 v13, 0x0

    .line 1852
    const/4 v14, 0x0

    .line 1853
    :goto_1f
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1854
    .line 1855
    .line 1856
    move-result v26

    .line 1857
    if-eqz v26, :cond_3d

    .line 1858
    .line 1859
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1860
    .line 1861
    .line 1862
    move-result-object v26

    .line 1863
    move-object/from16 v27, v4

    .line 1864
    .line 1865
    move-object/from16 v4, v26

    .line 1866
    .line 1867
    check-cast v4, Lcom/google/android/gms/internal/measurement/J1;

    .line 1868
    .line 1869
    move/from16 v26, v5

    .line 1870
    .line 1871
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/J1;->I()Ljava/lang/String;

    .line 1872
    .line 1873
    .line 1874
    move-result-object v5

    .line 1875
    move/from16 v28, v9

    .line 1876
    .line 1877
    const-string v9, "_fx"

    .line 1878
    .line 1879
    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1880
    .line 1881
    .line 1882
    move-result v5

    .line 1883
    if-eqz v5, :cond_39

    .line 1884
    .line 1885
    invoke-interface/range {v27 .. v27}, Ljava/util/Iterator;->remove()V

    .line 1886
    .line 1887
    .line 1888
    move-object/from16 v4, v27

    .line 1889
    .line 1890
    const/4 v5, 0x1

    .line 1891
    const/4 v9, 0x1

    .line 1892
    goto :goto_1f

    .line 1893
    :cond_39
    const-string v5, "_f"

    .line 1894
    .line 1895
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/J1;->I()Ljava/lang/String;

    .line 1896
    .line 1897
    .line 1898
    move-result-object v9

    .line 1899
    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1900
    .line 1901
    .line 1902
    move-result v5

    .line 1903
    if-eqz v5, :cond_3c

    .line 1904
    .line 1905
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 1906
    .line 1907
    .line 1908
    const-string v5, "_pfo"

    .line 1909
    .line 1910
    invoke-static {v4, v5}, LRe/j4;->x(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/L1;

    .line 1911
    .line 1912
    .line 1913
    move-result-object v5

    .line 1914
    if-eqz v5, :cond_3a

    .line 1915
    .line 1916
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/L1;->F()J

    .line 1917
    .line 1918
    .line 1919
    move-result-wide v28

    .line 1920
    invoke-static/range {v28 .. v29}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1921
    .line 1922
    .line 1923
    move-result-object v13

    .line 1924
    :cond_3a
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 1925
    .line 1926
    .line 1927
    const-string v5, "_uwa"

    .line 1928
    .line 1929
    invoke-static {v4, v5}, LRe/j4;->x(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/L1;

    .line 1930
    .line 1931
    .line 1932
    move-result-object v4

    .line 1933
    if-eqz v4, :cond_3b

    .line 1934
    .line 1935
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/L1;->F()J

    .line 1936
    .line 1937
    .line 1938
    move-result-wide v4

    .line 1939
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1940
    .line 1941
    .line 1942
    move-result-object v4

    .line 1943
    move-object v14, v4

    .line 1944
    :cond_3b
    const/4 v9, 0x1

    .line 1945
    goto :goto_20

    .line 1946
    :cond_3c
    move/from16 v9, v28

    .line 1947
    .line 1948
    :goto_20
    move/from16 v5, v26

    .line 1949
    .line 1950
    move-object/from16 v4, v27

    .line 1951
    .line 1952
    goto :goto_1f

    .line 1953
    :cond_3d
    move/from16 v26, v5

    .line 1954
    .line 1955
    move/from16 v28, v9

    .line 1956
    .line 1957
    if-eqz v26, :cond_3e

    .line 1958
    .line 1959
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1960
    .line 1961
    .line 1962
    iget-object v4, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1963
    .line 1964
    check-cast v4, Lcom/google/android/gms/internal/measurement/O1;

    .line 1965
    .line 1966
    invoke-static {v4}, Lcom/google/android/gms/internal/measurement/O1;->o1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 1967
    .line 1968
    .line 1969
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1970
    .line 1971
    .line 1972
    iget-object v4, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1973
    .line 1974
    check-cast v4, Lcom/google/android/gms/internal/measurement/O1;

    .line 1975
    .line 1976
    invoke-static {v4, v0}, Lcom/google/android/gms/internal/measurement/O1;->o0(Lcom/google/android/gms/internal/measurement/O1;Ljava/util/ArrayList;)V

    .line 1977
    .line 1978
    .line 1979
    :cond_3e
    if-eqz v28, :cond_3f

    .line 1980
    .line 1981
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/O1$a;->f0()Ljava/lang/String;

    .line 1982
    .line 1983
    .line 1984
    move-result-object v0

    .line 1985
    const/4 v4, 0x1

    .line 1986
    invoke-virtual {v1, v0, v4, v13, v14}, LRe/c4;->B(Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;)V

    .line 1987
    .line 1988
    .line 1989
    :cond_3f
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/O1$a;->y()I

    .line 1990
    .line 1991
    .line 1992
    move-result v0

    .line 1993
    if-eqz v0, :cond_42

    .line 1994
    .line 1995
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 1996
    .line 1997
    .line 1998
    move-result-object v0

    .line 1999
    sget-object v4, LRe/I;->A0:LRe/S;

    .line 2000
    .line 2001
    invoke-virtual {v0, v6, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 2002
    .line 2003
    .line 2004
    move-result v0

    .line 2005
    if-eqz v0, :cond_40

    .line 2006
    .line 2007
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 2008
    .line 2009
    .line 2010
    move-result-object v0

    .line 2011
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 2012
    .line 2013
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    .line 2014
    .line 2015
    .line 2016
    move-result-object v0

    .line 2017
    invoke-static {v10}, LRe/c4;->t(LRe/Y3;)V

    .line 2018
    .line 2019
    .line 2020
    invoke-virtual {v10, v0}, LRe/j4;->q([B)J

    .line 2021
    .line 2022
    .line 2023
    move-result-wide v4

    .line 2024
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2025
    .line 2026
    .line 2027
    iget-object v0, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2028
    .line 2029
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 2030
    .line 2031
    invoke-static {v0, v4, v5}, Lcom/google/android/gms/internal/measurement/O1;->m0(Lcom/google/android/gms/internal/measurement/O1;J)V

    .line 2032
    .line 2033
    .line 2034
    :cond_40
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 2035
    .line 2036
    .line 2037
    move-result-object v0

    .line 2038
    sget-object v4, LRe/I;->O0:LRe/S;

    .line 2039
    .line 2040
    const/4 v10, 0x0

    .line 2041
    invoke-virtual {v0, v10, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 2042
    .line 2043
    .line 2044
    move-result v0

    .line 2045
    if-eqz v0, :cond_41

    .line 2046
    .line 2047
    iget-object v0, v8, LRe/a4;->d:Lcom/google/android/gms/internal/measurement/S1;

    .line 2048
    .line 2049
    if-eqz v0, :cond_41

    .line 2050
    .line 2051
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2052
    .line 2053
    .line 2054
    iget-object v4, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2055
    .line 2056
    check-cast v4, Lcom/google/android/gms/internal/measurement/O1;

    .line 2057
    .line 2058
    invoke-static {v4, v0}, Lcom/google/android/gms/internal/measurement/O1;->D(Lcom/google/android/gms/internal/measurement/O1;Lcom/google/android/gms/internal/measurement/S1;)V

    .line 2059
    .line 2060
    .line 2061
    :cond_41
    invoke-virtual/range {v25 .. v25}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2062
    .line 2063
    .line 2064
    move-object/from16 v0, v25

    .line 2065
    .line 2066
    iget-object v4, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2067
    .line 2068
    check-cast v4, Lcom/google/android/gms/internal/measurement/N1;

    .line 2069
    .line 2070
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 2071
    .line 2072
    .line 2073
    move-result-object v5

    .line 2074
    check-cast v5, Lcom/google/android/gms/internal/measurement/O1;

    .line 2075
    .line 2076
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/measurement/N1;->x(Lcom/google/android/gms/internal/measurement/N1;Lcom/google/android/gms/internal/measurement/O1;)V

    .line 2077
    .line 2078
    .line 2079
    goto :goto_21

    .line 2080
    :cond_42
    move-object/from16 v0, v25

    .line 2081
    .line 2082
    :goto_21
    add-int/lit8 v4, v24, 0x1

    .line 2083
    .line 2084
    move-object/from16 v25, v0

    .line 2085
    .line 2086
    move v5, v15

    .line 2087
    move-object/from16 v0, v23

    .line 2088
    .line 2089
    goto/16 :goto_1a

    .line 2090
    .line 2091
    :cond_43
    move-object/from16 v0, v25

    .line 2092
    .line 2093
    iget-object v4, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2094
    .line 2095
    check-cast v4, Lcom/google/android/gms/internal/measurement/N1;

    .line 2096
    .line 2097
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/N1;->t()I

    .line 2098
    .line 2099
    .line 2100
    move-result v4

    .line 2101
    if-nez v4, :cond_44

    .line 2102
    .line 2103
    invoke-virtual {v1, v7}, LRe/c4;->F(Ljava/util/ArrayList;)V

    .line 2104
    .line 2105
    .line 2106
    sget-object v7, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 2107
    .line 2108
    const/16 v3, 0xcc

    .line 2109
    .line 2110
    const/4 v4, 0x0

    .line 2111
    const/4 v2, 0x0

    .line 2112
    const/4 v5, 0x0

    .line 2113
    invoke-virtual/range {v1 .. v7}, LRe/c4;->C(ZILjava/io/IOException;[BLjava/lang/String;Ljava/util/List;)V

    .line 2114
    .line 2115
    .line 2116
    return-void

    .line 2117
    :cond_44
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 2118
    .line 2119
    .line 2120
    move-result-object v4

    .line 2121
    check-cast v4, Lcom/google/android/gms/internal/measurement/N1;

    .line 2122
    .line 2123
    new-instance v5, Ljava/util/ArrayList;

    .line 2124
    .line 2125
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 2126
    .line 2127
    .line 2128
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 2129
    .line 2130
    .line 2131
    move-result-object v11

    .line 2132
    sget-object v13, LRe/I;->O0:LRe/S;

    .line 2133
    .line 2134
    const/4 v14, 0x0

    .line 2135
    invoke-virtual {v11, v14, v13}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 2136
    .line 2137
    .line 2138
    move-result v11

    .line 2139
    iget-object v13, v8, LRe/a4;->c:LRe/B2;

    .line 2140
    .line 2141
    if-eqz v11, :cond_45

    .line 2142
    .line 2143
    sget-object v11, LRe/B2;->zzd:LRe/B2;

    .line 2144
    .line 2145
    if-ne v13, v11, :cond_45

    .line 2146
    .line 2147
    const/4 v11, 0x1

    .line 2148
    goto :goto_22

    .line 2149
    :cond_45
    const/4 v11, 0x0

    .line 2150
    :goto_22
    sget-object v14, LRe/B2;->zzc:LRe/B2;

    .line 2151
    .line 2152
    if-eq v13, v14, :cond_48

    .line 2153
    .line 2154
    if-eqz v11, :cond_46

    .line 2155
    .line 2156
    goto :goto_23

    .line 2157
    :cond_46
    move-object v0, v4

    .line 2158
    :cond_47
    move-object v4, v5

    .line 2159
    goto/16 :goto_2e

    .line 2160
    .line 2161
    :cond_48
    :goto_23
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 2162
    .line 2163
    .line 2164
    move-result-object v4

    .line 2165
    check-cast v4, Lcom/google/android/gms/internal/measurement/N1;

    .line 2166
    .line 2167
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/N1;->G()Ljava/util/List;

    .line 2168
    .line 2169
    .line 2170
    move-result-object v4

    .line 2171
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2172
    .line 2173
    .line 2174
    move-result-object v4

    .line 2175
    :cond_49
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 2176
    .line 2177
    .line 2178
    move-result v13

    .line 2179
    if-eqz v13, :cond_4a

    .line 2180
    .line 2181
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2182
    .line 2183
    .line 2184
    move-result-object v13

    .line 2185
    check-cast v13, Lcom/google/android/gms/internal/measurement/O1;

    .line 2186
    .line 2187
    invoke-virtual {v13}, Lcom/google/android/gms/internal/measurement/O1;->A0()Z

    .line 2188
    .line 2189
    .line 2190
    move-result v13

    .line 2191
    if-eqz v13, :cond_49

    .line 2192
    .line 2193
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 2194
    .line 2195
    .line 2196
    move-result-object v4

    .line 2197
    invoke-virtual {v4}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 2198
    .line 2199
    .line 2200
    move-result-object v4

    .line 2201
    goto :goto_24

    .line 2202
    :cond_4a
    const/4 v4, 0x0

    .line 2203
    :goto_24
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 2204
    .line 2205
    .line 2206
    move-result-object v13

    .line 2207
    check-cast v13, Lcom/google/android/gms/internal/measurement/N1;

    .line 2208
    .line 2209
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 2210
    .line 2211
    .line 2212
    move-result-object v14

    .line 2213
    invoke-virtual {v14}, LRe/O0;->g()V

    .line 2214
    .line 2215
    .line 2216
    invoke-virtual {v1}, LRe/c4;->j0()V

    .line 2217
    .line 2218
    .line 2219
    invoke-static {v13}, Lcom/google/android/gms/internal/measurement/N1;->u(Lcom/google/android/gms/internal/measurement/N1;)Lcom/google/android/gms/internal/measurement/N1$a;

    .line 2220
    .line 2221
    .line 2222
    move-result-object v14

    .line 2223
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2224
    .line 2225
    .line 2226
    move-result v15

    .line 2227
    if-nez v15, :cond_4b

    .line 2228
    .line 2229
    invoke-virtual {v14}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2230
    .line 2231
    .line 2232
    iget-object v15, v14, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2233
    .line 2234
    check-cast v15, Lcom/google/android/gms/internal/measurement/N1;

    .line 2235
    .line 2236
    invoke-static {v15, v4}, Lcom/google/android/gms/internal/measurement/N1;->y(Lcom/google/android/gms/internal/measurement/N1;Ljava/lang/String;)V

    .line 2237
    .line 2238
    .line 2239
    :cond_4b
    iget-object v15, v1, LRe/c4;->a:LRe/G0;

    .line 2240
    .line 2241
    invoke-static {v15}, LRe/c4;->t(LRe/Y3;)V

    .line 2242
    .line 2243
    .line 2244
    invoke-virtual {v15, v6}, LRe/G0;->D(Ljava/lang/String;)Ljava/lang/String;

    .line 2245
    .line 2246
    .line 2247
    move-result-object v15

    .line 2248
    invoke-static {v15}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2249
    .line 2250
    .line 2251
    move-result v17

    .line 2252
    if-nez v17, :cond_4c

    .line 2253
    .line 2254
    invoke-virtual {v14}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2255
    .line 2256
    .line 2257
    move-object/from16 v25, v0

    .line 2258
    .line 2259
    iget-object v0, v14, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2260
    .line 2261
    check-cast v0, Lcom/google/android/gms/internal/measurement/N1;

    .line 2262
    .line 2263
    invoke-static {v0, v15}, Lcom/google/android/gms/internal/measurement/N1;->B(Lcom/google/android/gms/internal/measurement/N1;Ljava/lang/String;)V

    .line 2264
    .line 2265
    .line 2266
    goto :goto_25

    .line 2267
    :cond_4c
    move-object/from16 v25, v0

    .line 2268
    .line 2269
    :goto_25
    new-instance v0, Ljava/util/ArrayList;

    .line 2270
    .line 2271
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2272
    .line 2273
    .line 2274
    invoke-virtual {v13}, Lcom/google/android/gms/internal/measurement/N1;->G()Ljava/util/List;

    .line 2275
    .line 2276
    .line 2277
    move-result-object v13

    .line 2278
    invoke-interface {v13}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2279
    .line 2280
    .line 2281
    move-result-object v13

    .line 2282
    :goto_26
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 2283
    .line 2284
    .line 2285
    move-result v15

    .line 2286
    if-eqz v15, :cond_4d

    .line 2287
    .line 2288
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2289
    .line 2290
    .line 2291
    move-result-object v15

    .line 2292
    check-cast v15, Lcom/google/android/gms/internal/measurement/O1;

    .line 2293
    .line 2294
    invoke-static {v15}, Lcom/google/android/gms/internal/measurement/O1;->v(Lcom/google/android/gms/internal/measurement/O1;)Lcom/google/android/gms/internal/measurement/O1$a;

    .line 2295
    .line 2296
    .line 2297
    move-result-object v15

    .line 2298
    invoke-virtual {v15}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2299
    .line 2300
    .line 2301
    move/from16 v17, v11

    .line 2302
    .line 2303
    iget-object v11, v15, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2304
    .line 2305
    check-cast v11, Lcom/google/android/gms/internal/measurement/O1;

    .line 2306
    .line 2307
    invoke-static {v11}, Lcom/google/android/gms/internal/measurement/O1;->j1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 2308
    .line 2309
    .line 2310
    invoke-virtual {v15}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 2311
    .line 2312
    .line 2313
    move-result-object v11

    .line 2314
    check-cast v11, Lcom/google/android/gms/internal/measurement/O1;

    .line 2315
    .line 2316
    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2317
    .line 2318
    .line 2319
    move/from16 v11, v17

    .line 2320
    .line 2321
    goto :goto_26

    .line 2322
    :cond_4d
    move/from16 v17, v11

    .line 2323
    .line 2324
    invoke-virtual {v14}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2325
    .line 2326
    .line 2327
    iget-object v11, v14, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2328
    .line 2329
    check-cast v11, Lcom/google/android/gms/internal/measurement/N1;

    .line 2330
    .line 2331
    invoke-static {v11}, Lcom/google/android/gms/internal/measurement/N1;->A(Lcom/google/android/gms/internal/measurement/N1;)V

    .line 2332
    .line 2333
    .line 2334
    invoke-virtual {v14}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2335
    .line 2336
    .line 2337
    iget-object v11, v14, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2338
    .line 2339
    check-cast v11, Lcom/google/android/gms/internal/measurement/N1;

    .line 2340
    .line 2341
    invoke-static {v11, v0}, Lcom/google/android/gms/internal/measurement/N1;->z(Lcom/google/android/gms/internal/measurement/N1;Ljava/util/ArrayList;)V

    .line 2342
    .line 2343
    .line 2344
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 2345
    .line 2346
    .line 2347
    move-result-object v0

    .line 2348
    sget-object v11, LRe/I;->M0:LRe/S;

    .line 2349
    .line 2350
    const/4 v13, 0x0

    .line 2351
    invoke-virtual {v0, v13, v11}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 2352
    .line 2353
    .line 2354
    move-result v0

    .line 2355
    if-eqz v0, :cond_4f

    .line 2356
    .line 2357
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 2358
    .line 2359
    .line 2360
    move-result-object v0

    .line 2361
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2362
    .line 2363
    .line 2364
    move-result v13

    .line 2365
    if-eqz v13, :cond_4e

    .line 2366
    .line 2367
    const-string v13, "null"

    .line 2368
    .line 2369
    goto :goto_27

    .line 2370
    :cond_4e
    iget-object v13, v14, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2371
    .line 2372
    check-cast v13, Lcom/google/android/gms/internal/measurement/N1;

    .line 2373
    .line 2374
    invoke-virtual {v13}, Lcom/google/android/gms/internal/measurement/N1;->E()Ljava/lang/String;

    .line 2375
    .line 2376
    .line 2377
    move-result-object v13

    .line 2378
    :goto_27
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 2379
    .line 2380
    const-string v15, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: "

    .line 2381
    .line 2382
    invoke-virtual {v0, v13, v15}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2383
    .line 2384
    .line 2385
    goto :goto_28

    .line 2386
    :cond_4f
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 2387
    .line 2388
    .line 2389
    move-result-object v0

    .line 2390
    const-string v13, "[sgtm] Processed MeasurementBatch for sGTM."

    .line 2391
    .line 2392
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 2393
    .line 2394
    invoke-virtual {v0, v13}, LRe/o0;->b(Ljava/lang/String;)V

    .line 2395
    .line 2396
    .line 2397
    :goto_28
    invoke-virtual {v14}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 2398
    .line 2399
    .line 2400
    move-result-object v0

    .line 2401
    check-cast v0, Lcom/google/android/gms/internal/measurement/N1;

    .line 2402
    .line 2403
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2404
    .line 2405
    .line 2406
    move-result v13

    .line 2407
    if-nez v13, :cond_54

    .line 2408
    .line 2409
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 2410
    .line 2411
    .line 2412
    move-result-object v13

    .line 2413
    const/4 v14, 0x0

    .line 2414
    invoke-virtual {v13, v14, v11}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 2415
    .line 2416
    .line 2417
    move-result v11

    .line 2418
    if-eqz v11, :cond_54

    .line 2419
    .line 2420
    invoke-virtual/range {v25 .. v25}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 2421
    .line 2422
    .line 2423
    move-result-object v11

    .line 2424
    check-cast v11, Lcom/google/android/gms/internal/measurement/N1;

    .line 2425
    .line 2426
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 2427
    .line 2428
    .line 2429
    move-result-object v13

    .line 2430
    invoke-virtual {v13}, LRe/O0;->g()V

    .line 2431
    .line 2432
    .line 2433
    invoke-virtual {v1}, LRe/c4;->j0()V

    .line 2434
    .line 2435
    .line 2436
    invoke-static {}, Lcom/google/android/gms/internal/measurement/N1;->C()Lcom/google/android/gms/internal/measurement/N1$a;

    .line 2437
    .line 2438
    .line 2439
    move-result-object v13

    .line 2440
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 2441
    .line 2442
    .line 2443
    move-result-object v14

    .line 2444
    const-string v15, "[sgtm] Processing Google Signal, sgtmJoinId:"

    .line 2445
    .line 2446
    iget-object v14, v14, LRe/m0;->H:LRe/o0;

    .line 2447
    .line 2448
    invoke-virtual {v14, v4, v15}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2449
    .line 2450
    .line 2451
    invoke-virtual {v13}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2452
    .line 2453
    .line 2454
    iget-object v14, v13, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2455
    .line 2456
    check-cast v14, Lcom/google/android/gms/internal/measurement/N1;

    .line 2457
    .line 2458
    invoke-static {v14, v4}, Lcom/google/android/gms/internal/measurement/N1;->y(Lcom/google/android/gms/internal/measurement/N1;Ljava/lang/String;)V

    .line 2459
    .line 2460
    .line 2461
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/N1;->G()Ljava/util/List;

    .line 2462
    .line 2463
    .line 2464
    move-result-object v4

    .line 2465
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2466
    .line 2467
    .line 2468
    move-result-object v4

    .line 2469
    :goto_29
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 2470
    .line 2471
    .line 2472
    move-result v11

    .line 2473
    if-eqz v11, :cond_50

    .line 2474
    .line 2475
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2476
    .line 2477
    .line 2478
    move-result-object v11

    .line 2479
    check-cast v11, Lcom/google/android/gms/internal/measurement/O1;

    .line 2480
    .line 2481
    invoke-static {}, Lcom/google/android/gms/internal/measurement/O1;->p2()Lcom/google/android/gms/internal/measurement/O1$a;

    .line 2482
    .line 2483
    .line 2484
    move-result-object v14

    .line 2485
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/O1;->R()Ljava/lang/String;

    .line 2486
    .line 2487
    .line 2488
    move-result-object v15

    .line 2489
    invoke-virtual {v14}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2490
    .line 2491
    .line 2492
    move-object/from16 v20, v4

    .line 2493
    .line 2494
    iget-object v4, v14, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2495
    .line 2496
    check-cast v4, Lcom/google/android/gms/internal/measurement/O1;

    .line 2497
    .line 2498
    invoke-static {v4, v15}, Lcom/google/android/gms/internal/measurement/O1;->K1(Lcom/google/android/gms/internal/measurement/O1;Ljava/lang/String;)V

    .line 2499
    .line 2500
    .line 2501
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/O1;->b1()I

    .line 2502
    .line 2503
    .line 2504
    move-result v4

    .line 2505
    invoke-virtual {v14}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2506
    .line 2507
    .line 2508
    iget-object v11, v14, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2509
    .line 2510
    check-cast v11, Lcom/google/android/gms/internal/measurement/O1;

    .line 2511
    .line 2512
    invoke-static {v11, v4}, Lcom/google/android/gms/internal/measurement/O1;->p1(Lcom/google/android/gms/internal/measurement/O1;I)V

    .line 2513
    .line 2514
    .line 2515
    invoke-virtual {v13}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2516
    .line 2517
    .line 2518
    iget-object v4, v13, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2519
    .line 2520
    check-cast v4, Lcom/google/android/gms/internal/measurement/N1;

    .line 2521
    .line 2522
    invoke-virtual {v14}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 2523
    .line 2524
    .line 2525
    move-result-object v11

    .line 2526
    check-cast v11, Lcom/google/android/gms/internal/measurement/O1;

    .line 2527
    .line 2528
    invoke-static {v4, v11}, Lcom/google/android/gms/internal/measurement/N1;->x(Lcom/google/android/gms/internal/measurement/N1;Lcom/google/android/gms/internal/measurement/O1;)V

    .line 2529
    .line 2530
    .line 2531
    move-object/from16 v4, v20

    .line 2532
    .line 2533
    goto :goto_29

    .line 2534
    :cond_50
    invoke-virtual {v13}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 2535
    .line 2536
    .line 2537
    move-result-object v4

    .line 2538
    check-cast v4, Lcom/google/android/gms/internal/measurement/N1;

    .line 2539
    .line 2540
    invoke-virtual {v12}, LRe/T3;->l()LRe/G0;

    .line 2541
    .line 2542
    .line 2543
    move-result-object v11

    .line 2544
    invoke-virtual {v11, v6}, LRe/G0;->D(Ljava/lang/String;)Ljava/lang/String;

    .line 2545
    .line 2546
    .line 2547
    move-result-object v11

    .line 2548
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2549
    .line 2550
    .line 2551
    move-result v12

    .line 2552
    if-nez v12, :cond_52

    .line 2553
    .line 2554
    sget-object v12, LRe/I;->s:LRe/S;

    .line 2555
    .line 2556
    const/4 v14, 0x0

    .line 2557
    invoke-virtual {v12, v14}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2558
    .line 2559
    .line 2560
    move-result-object v12

    .line 2561
    check-cast v12, Ljava/lang/String;

    .line 2562
    .line 2563
    invoke-static {v12}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 2564
    .line 2565
    .line 2566
    move-result-object v12

    .line 2567
    invoke-virtual {v12}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 2568
    .line 2569
    .line 2570
    move-result-object v13

    .line 2571
    invoke-virtual {v12}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 2572
    .line 2573
    .line 2574
    move-result-object v12

    .line 2575
    new-instance v14, Ljava/lang/StringBuilder;

    .line 2576
    .line 2577
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 2578
    .line 2579
    .line 2580
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2581
    .line 2582
    .line 2583
    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2584
    .line 2585
    .line 2586
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2587
    .line 2588
    .line 2589
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2590
    .line 2591
    .line 2592
    move-result-object v9

    .line 2593
    invoke-virtual {v13, v9}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 2594
    .line 2595
    .line 2596
    new-instance v9, LRe/a4;

    .line 2597
    .line 2598
    invoke-virtual {v13}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 2599
    .line 2600
    .line 2601
    move-result-object v11

    .line 2602
    invoke-virtual {v11}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 2603
    .line 2604
    .line 2605
    move-result-object v11

    .line 2606
    if-eqz v17, :cond_51

    .line 2607
    .line 2608
    sget-object v12, LRe/B2;->zze:LRe/B2;

    .line 2609
    .line 2610
    goto :goto_2a

    .line 2611
    :cond_51
    sget-object v12, LRe/B2;->zzb:LRe/B2;

    .line 2612
    .line 2613
    :goto_2a
    invoke-direct {v9, v11, v12}, LRe/a4;-><init>(Ljava/lang/String;LRe/B2;)V

    .line 2614
    .line 2615
    .line 2616
    goto :goto_2c

    .line 2617
    :cond_52
    new-instance v9, LRe/a4;

    .line 2618
    .line 2619
    sget-object v11, LRe/I;->s:LRe/S;

    .line 2620
    .line 2621
    const/4 v14, 0x0

    .line 2622
    invoke-virtual {v11, v14}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2623
    .line 2624
    .line 2625
    move-result-object v11

    .line 2626
    check-cast v11, Ljava/lang/String;

    .line 2627
    .line 2628
    if-eqz v17, :cond_53

    .line 2629
    .line 2630
    sget-object v12, LRe/B2;->zze:LRe/B2;

    .line 2631
    .line 2632
    goto :goto_2b

    .line 2633
    :cond_53
    sget-object v12, LRe/B2;->zzb:LRe/B2;

    .line 2634
    .line 2635
    :goto_2b
    invoke-direct {v9, v11, v12}, LRe/a4;-><init>(Ljava/lang/String;LRe/B2;)V

    .line 2636
    .line 2637
    .line 2638
    :goto_2c
    invoke-static {v4, v9}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 2639
    .line 2640
    .line 2641
    move-result-object v4

    .line 2642
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2643
    .line 2644
    .line 2645
    :cond_54
    if-eqz v17, :cond_47

    .line 2646
    .line 2647
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 2648
    .line 2649
    .line 2650
    move-result-object v4

    .line 2651
    check-cast v4, Lcom/google/android/gms/internal/measurement/N1$a;

    .line 2652
    .line 2653
    const/4 v9, 0x0

    .line 2654
    :goto_2d
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/N1;->t()I

    .line 2655
    .line 2656
    .line 2657
    move-result v10

    .line 2658
    if-ge v9, v10, :cond_55

    .line 2659
    .line 2660
    invoke-virtual {v0, v9}, Lcom/google/android/gms/internal/measurement/N1;->v(I)Lcom/google/android/gms/internal/measurement/O1;

    .line 2661
    .line 2662
    .line 2663
    move-result-object v10

    .line 2664
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 2665
    .line 2666
    .line 2667
    move-result-object v10

    .line 2668
    check-cast v10, Lcom/google/android/gms/internal/measurement/O1$a;

    .line 2669
    .line 2670
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2671
    .line 2672
    .line 2673
    iget-object v11, v10, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2674
    .line 2675
    check-cast v11, Lcom/google/android/gms/internal/measurement/O1;

    .line 2676
    .line 2677
    invoke-static {v11}, Lcom/google/android/gms/internal/measurement/O1;->Y1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 2678
    .line 2679
    .line 2680
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2681
    .line 2682
    .line 2683
    iget-object v11, v10, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2684
    .line 2685
    check-cast v11, Lcom/google/android/gms/internal/measurement/O1;

    .line 2686
    .line 2687
    invoke-static {v11, v2, v3}, Lcom/google/android/gms/internal/measurement/O1;->z(Lcom/google/android/gms/internal/measurement/O1;J)V

    .line 2688
    .line 2689
    .line 2690
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2691
    .line 2692
    .line 2693
    iget-object v11, v4, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2694
    .line 2695
    check-cast v11, Lcom/google/android/gms/internal/measurement/N1;

    .line 2696
    .line 2697
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 2698
    .line 2699
    .line 2700
    move-result-object v10

    .line 2701
    check-cast v10, Lcom/google/android/gms/internal/measurement/O1;

    .line 2702
    .line 2703
    invoke-static {v11, v9, v10}, Lcom/google/android/gms/internal/measurement/N1;->w(Lcom/google/android/gms/internal/measurement/N1;ILcom/google/android/gms/internal/measurement/O1;)V

    .line 2704
    .line 2705
    .line 2706
    add-int/lit8 v9, v9, 0x1

    .line 2707
    .line 2708
    goto :goto_2d

    .line 2709
    :cond_55
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 2710
    .line 2711
    .line 2712
    move-result-object v0

    .line 2713
    check-cast v0, Lcom/google/android/gms/internal/measurement/N1;

    .line 2714
    .line 2715
    invoke-static {v0, v8}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 2716
    .line 2717
    .line 2718
    move-result-object v0

    .line 2719
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2720
    .line 2721
    .line 2722
    invoke-virtual {v1, v7}, LRe/c4;->F(Ljava/util/ArrayList;)V

    .line 2723
    .line 2724
    .line 2725
    const/4 v2, 0x0

    .line 2726
    const/16 v3, 0xcc

    .line 2727
    .line 2728
    const/4 v4, 0x0

    .line 2729
    move-object v7, v5

    .line 2730
    const/4 v5, 0x0

    .line 2731
    invoke-virtual/range {v1 .. v7}, LRe/c4;->C(ZILjava/io/IOException;[BLjava/lang/String;Ljava/util/List;)V

    .line 2732
    .line 2733
    .line 2734
    iget-object v0, v8, LRe/a4;->a:Ljava/lang/String;

    .line 2735
    .line 2736
    invoke-virtual {v1, v6, v0}, LRe/c4;->S(Ljava/lang/String;Ljava/lang/String;)Z

    .line 2737
    .line 2738
    .line 2739
    move-result v0

    .line 2740
    if-eqz v0, :cond_59

    .line 2741
    .line 2742
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 2743
    .line 2744
    .line 2745
    move-result-object v0

    .line 2746
    const-string v2, "[sgtm] Sending sgtm batches available notification to app"

    .line 2747
    .line 2748
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 2749
    .line 2750
    invoke-virtual {v0, v6, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2751
    .line 2752
    .line 2753
    new-instance v0, Landroid/content/Intent;

    .line 2754
    .line 2755
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 2756
    .line 2757
    .line 2758
    const-string v2, "com.google.android.gms.measurement.BATCHES_AVAILABLE"

    .line 2759
    .line 2760
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 2761
    .line 2762
    .line 2763
    invoke-virtual {v0, v6}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 2764
    .line 2765
    .line 2766
    iget-object v1, v1, LRe/c4;->x:LRe/R0;

    .line 2767
    .line 2768
    iget-object v1, v1, LRe/R0;->a:Landroid/content/Context;

    .line 2769
    .line 2770
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2771
    .line 2772
    const/16 v3, 0x22

    .line 2773
    .line 2774
    if-ge v2, v3, :cond_56

    .line 2775
    .line 2776
    invoke-virtual {v1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 2777
    .line 2778
    .line 2779
    goto :goto_30

    .line 2780
    :cond_56
    invoke-static {}, Lee/l;->a()Landroid/app/BroadcastOptions;

    .line 2781
    .line 2782
    .line 2783
    move-result-object v2

    .line 2784
    invoke-static {v2}, Lee/m;->a(Landroid/app/BroadcastOptions;)Landroid/app/BroadcastOptions;

    .line 2785
    .line 2786
    .line 2787
    move-result-object v2

    .line 2788
    invoke-static {v2}, Lee/n;->a(Landroid/app/BroadcastOptions;)Landroid/os/Bundle;

    .line 2789
    .line 2790
    .line 2791
    move-result-object v2

    .line 2792
    invoke-static {v1, v0, v2}, Lee/o;->b(Landroid/content/Context;Landroid/content/Intent;Landroid/os/Bundle;)V

    .line 2793
    .line 2794
    .line 2795
    goto :goto_30

    .line 2796
    :goto_2e
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 2797
    .line 2798
    .line 2799
    move-result-object v5

    .line 2800
    sget-object v9, LRe/I;->N0:LRe/S;

    .line 2801
    .line 2802
    const/4 v14, 0x0

    .line 2803
    invoke-virtual {v5, v14, v9}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 2804
    .line 2805
    .line 2806
    move-result v5

    .line 2807
    iget-object v9, v1, LRe/c4;->b:LRe/p0;

    .line 2808
    .line 2809
    if-eqz v5, :cond_57

    .line 2810
    .line 2811
    invoke-static {v9}, LRe/c4;->t(LRe/Y3;)V

    .line 2812
    .line 2813
    .line 2814
    invoke-virtual {v9}, LRe/p0;->r()Z

    .line 2815
    .line 2816
    .line 2817
    move-result v5

    .line 2818
    if-nez v5, :cond_57

    .line 2819
    .line 2820
    goto :goto_30

    .line 2821
    :cond_57
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 2822
    .line 2823
    .line 2824
    move-result-object v5

    .line 2825
    const/4 v11, 0x2

    .line 2826
    invoke-virtual {v5, v11}, LRe/m0;->q(I)Z

    .line 2827
    .line 2828
    .line 2829
    move-result v5

    .line 2830
    if-eqz v5, :cond_58

    .line 2831
    .line 2832
    invoke-static {v10}, LRe/c4;->t(LRe/Y3;)V

    .line 2833
    .line 2834
    .line 2835
    invoke-virtual {v10, v0}, LRe/j4;->z(Lcom/google/android/gms/internal/measurement/N1;)Ljava/lang/String;

    .line 2836
    .line 2837
    .line 2838
    move-result-object v10

    .line 2839
    goto :goto_2f

    .line 2840
    :cond_58
    move-object v10, v14

    .line 2841
    :goto_2f
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 2842
    .line 2843
    .line 2844
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    .line 2845
    .line 2846
    .line 2847
    move-result-object v5

    .line 2848
    invoke-virtual {v1, v7}, LRe/c4;->F(Ljava/util/ArrayList;)V

    .line 2849
    .line 2850
    .line 2851
    iget-object v7, v1, LRe/c4;->j:LRe/t3;

    .line 2852
    .line 2853
    iget-object v7, v7, LRe/t3;->j:LRe/y0;

    .line 2854
    .line 2855
    invoke-virtual {v7, v2, v3}, LRe/y0;->b(J)V

    .line 2856
    .line 2857
    .line 2858
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 2859
    .line 2860
    .line 2861
    move-result-object v2

    .line 2862
    array-length v3, v5

    .line 2863
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2864
    .line 2865
    .line 2866
    move-result-object v3

    .line 2867
    iget-object v2, v2, LRe/m0;->H:LRe/o0;

    .line 2868
    .line 2869
    const-string v5, "Uploading data. app, uncompressed size, data"

    .line 2870
    .line 2871
    invoke-virtual {v2, v5, v6, v3, v10}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2872
    .line 2873
    .line 2874
    const/4 v2, 0x1

    .line 2875
    iput-boolean v2, v1, LRe/c4;->W:Z

    .line 2876
    .line 2877
    invoke-static {v9}, LRe/c4;->t(LRe/Y3;)V

    .line 2878
    .line 2879
    .line 2880
    new-instance v2, LP/c;

    .line 2881
    .line 2882
    invoke-direct {v2, v1, v6, v4}, LP/c;-><init>(LRe/c4;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 2883
    .line 2884
    .line 2885
    invoke-virtual {v9, v6, v8, v0, v2}, LRe/p0;->p(Ljava/lang/String;LRe/a4;Lcom/google/android/gms/internal/measurement/N1;LRe/s0;)V

    .line 2886
    .line 2887
    .line 2888
    :cond_59
    :goto_30
    return-void

    .line 2889
    :goto_31
    if-eqz v10, :cond_5a

    .line 2890
    .line 2891
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 2892
    .line 2893
    .line 2894
    :cond_5a
    throw v0
.end method

.method public final F(Ljava/util/ArrayList;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    xor-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    invoke-static {v0}, Lne/m;->b(Z)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LRe/c4;->a0:Ljava/util/ArrayList;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string p1, "Set uploading progress before finishing the previous upload"

    .line 19
    .line 20
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, LRe/c4;->a0:Ljava/util/ArrayList;

    .line 32
    .line 33
    return-void
.end method

.method public final G(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 2
    .line 3
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "events"

    .line 7
    .line 8
    invoke-virtual {p0, v0, p1, p2}, LRe/o;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LRe/C;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_1

    .line 13
    .line 14
    iget-wide p0, p0, LRe/C;->c:J

    .line 15
    .line 16
    const-wide/16 v0, 0x1

    .line 17
    .line 18
    cmp-long p0, p0, v0

    .line 19
    .line 20
    if-gez p0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0

    .line 25
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 26
    return p0
.end method

.method public final H()LRe/v0;
    .locals 1

    .line 1
    iget-object p0, p0, LRe/c4;->d:LRe/v0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v0, "Network broadcast receiver not created"

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public final I()V
    .locals 4

    .line 1
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 6
    .line 7
    .line 8
    iget-boolean v0, p0, LRe/c4;->V:Z

    .line 9
    .line 10
    if-nez v0, :cond_3

    .line 11
    .line 12
    iget-boolean v0, p0, LRe/c4;->W:Z

    .line 13
    .line 14
    if-nez v0, :cond_3

    .line 15
    .line 16
    iget-boolean v0, p0, LRe/c4;->X:Z

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "Stopping uploading service(s)"

    .line 26
    .line 27
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, LRe/c4;->M:Ljava/util/ArrayList;

    .line 33
    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Ljava/lang/Runnable;

    .line 52
    .line 53
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    iget-object p0, p0, LRe/c4;->M:Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-interface {p0}, Ljava/util/List;->clear()V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_3
    :goto_1
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iget-boolean v1, p0, LRe/c4;->V:Z

    .line 71
    .line 72
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    iget-boolean v2, p0, LRe/c4;->W:Z

    .line 77
    .line 78
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    iget-boolean p0, p0, LRe/c4;->X:Z

    .line 83
    .line 84
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 89
    .line 90
    const-string v3, "Not stopping services. fetch, network, upload"

    .line 91
    .line 92
    invoke-virtual {v0, v3, v1, v2, p0}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public final J()V
    .locals 6

    .line 1
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LRe/c4;->Q:Ljava/util/LinkedList;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_3

    .line 15
    .line 16
    iget-object v0, p0, LRe/c4;->j0:LRe/e4;

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    new-instance v0, LRe/e4;

    .line 21
    .line 22
    iget-object v1, p0, LRe/c4;->x:LRe/R0;

    .line 23
    .line 24
    invoke-direct {v0, p0, v1}, LRe/e4;-><init>(LRe/c4;LRe/w1;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, LRe/c4;->j0:LRe/e4;

    .line 28
    .line 29
    :cond_0
    iget-object v0, p0, LRe/c4;->j0:LRe/e4;

    .line 30
    .line 31
    iget-wide v0, v0, LRe/v;->c:J

    .line 32
    .line 33
    const-wide/16 v2, 0x0

    .line 34
    .line 35
    cmp-long v0, v0, v2

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    invoke-virtual {p0}, LRe/c4;->b()Lse/a;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    iget-wide v4, p0, LRe/c4;->k0:J

    .line 52
    .line 53
    sub-long/2addr v0, v4

    .line 54
    sget-object v4, LRe/I;->z0:LRe/S;

    .line 55
    .line 56
    const/4 v5, 0x0

    .line 57
    invoke-virtual {v4, v5}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    check-cast v4, Ljava/lang/Integer;

    .line 62
    .line 63
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    int-to-long v4, v4

    .line 68
    sub-long/2addr v4, v0

    .line 69
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 70
    .line 71
    .line 72
    move-result-wide v0

    .line 73
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    iget-object v2, v2, LRe/m0;->H:LRe/o0;

    .line 82
    .line 83
    const-string v4, "Scheduling notify next app runnable, delay in ms"

    .line 84
    .line 85
    invoke-virtual {v2, v3, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iget-object v2, p0, LRe/c4;->j0:LRe/e4;

    .line 89
    .line 90
    if-nez v2, :cond_2

    .line 91
    .line 92
    new-instance v2, LRe/e4;

    .line 93
    .line 94
    iget-object v3, p0, LRe/c4;->x:LRe/R0;

    .line 95
    .line 96
    invoke-direct {v2, p0, v3}, LRe/e4;-><init>(LRe/c4;LRe/w1;)V

    .line 97
    .line 98
    .line 99
    iput-object v2, p0, LRe/c4;->j0:LRe/e4;

    .line 100
    .line 101
    :cond_2
    iget-object p0, p0, LRe/c4;->j0:LRe/e4;

    .line 102
    .line 103
    invoke-virtual {p0, v0, v1}, LRe/v;->b(J)V

    .line 104
    .line 105
    .line 106
    :cond_3
    return-void
.end method

.method public final K()V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static {v0}, LF9/k;->f(LRe/c4;)V

    .line 4
    .line 5
    .line 6
    iget-wide v2, v0, LRe/c4;->L:J

    .line 7
    .line 8
    const-wide/16 v4, 0x0

    .line 9
    .line 10
    cmp-long v2, v2, v4

    .line 11
    .line 12
    if-lez v2, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, LRe/c4;->b()Lse/a;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 22
    .line 23
    .line 24
    move-result-wide v2

    .line 25
    iget-wide v6, v0, LRe/c4;->L:J

    .line 26
    .line 27
    sub-long/2addr v2, v6

    .line 28
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(J)J

    .line 29
    .line 30
    .line 31
    move-result-wide v2

    .line 32
    const-wide/32 v6, 0x36ee80

    .line 33
    .line 34
    .line 35
    sub-long/2addr v6, v2

    .line 36
    cmp-long v2, v6, v4

    .line 37
    .line 38
    if-lez v2, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 49
    .line 50
    const-string v3, "Upload has been suspended. Will update scheduling later in approximately ms"

    .line 51
    .line 52
    invoke-virtual {v1, v2, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, LRe/c4;->H()LRe/v0;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1}, LRe/v0;->a()V

    .line 60
    .line 61
    .line 62
    iget-object v0, v0, LRe/c4;->e:LRe/Q3;

    .line 63
    .line 64
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, LRe/Q3;->p()V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_0
    iput-wide v4, v0, LRe/c4;->L:J

    .line 72
    .line 73
    :cond_1
    iget-object v2, v0, LRe/c4;->x:LRe/R0;

    .line 74
    .line 75
    invoke-virtual {v2}, LRe/R0;->l()Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_1a

    .line 80
    .line 81
    invoke-virtual {v0}, LRe/c4;->L()Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-nez v2, :cond_2

    .line 86
    .line 87
    goto/16 :goto_b

    .line 88
    .line 89
    :cond_2
    invoke-virtual {v0}, LRe/c4;->b()Lse/a;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 97
    .line 98
    .line 99
    move-result-wide v2

    .line 100
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 101
    .line 102
    .line 103
    sget-object v6, LRe/I;->N:LRe/S;

    .line 104
    .line 105
    const/4 v7, 0x0

    .line 106
    invoke-virtual {v6, v7}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    check-cast v6, Ljava/lang/Long;

    .line 111
    .line 112
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 113
    .line 114
    .line 115
    move-result-wide v8

    .line 116
    invoke-static {v4, v5, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 117
    .line 118
    .line 119
    move-result-wide v8

    .line 120
    iget-object v6, v0, LRe/c4;->c:LRe/o;

    .line 121
    .line 122
    invoke-static {v6}, LRe/c4;->t(LRe/Y3;)V

    .line 123
    .line 124
    .line 125
    const-string v10, "select count(1) > 0 from raw_events where realtime = 1"

    .line 126
    .line 127
    invoke-virtual {v6, v10, v7}, LRe/o;->X(Ljava/lang/String;[Ljava/lang/String;)J

    .line 128
    .line 129
    .line 130
    move-result-wide v10

    .line 131
    cmp-long v6, v10, v4

    .line 132
    .line 133
    if-eqz v6, :cond_3

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_3
    iget-object v6, v0, LRe/c4;->c:LRe/o;

    .line 137
    .line 138
    invoke-static {v6}, LRe/c4;->t(LRe/Y3;)V

    .line 139
    .line 140
    .line 141
    const-string v11, "select count(1) > 0 from queue where has_realtime = 1"

    .line 142
    .line 143
    invoke-virtual {v6, v11, v7}, LRe/o;->X(Ljava/lang/String;[Ljava/lang/String;)J

    .line 144
    .line 145
    .line 146
    move-result-wide v11

    .line 147
    cmp-long v6, v11, v4

    .line 148
    .line 149
    if-eqz v6, :cond_4

    .line 150
    .line 151
    :goto_0
    const/4 v6, 0x1

    .line 152
    goto :goto_1

    .line 153
    :cond_4
    const/4 v6, 0x0

    .line 154
    :goto_1
    if-eqz v6, :cond_6

    .line 155
    .line 156
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 157
    .line 158
    .line 159
    move-result-object v11

    .line 160
    const-string v12, "debug.firebase.analytics.app"

    .line 161
    .line 162
    invoke-virtual {v11, v12}, LRe/j;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v11

    .line 166
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 167
    .line 168
    .line 169
    move-result v12

    .line 170
    if-nez v12, :cond_5

    .line 171
    .line 172
    const-string v12, ".none."

    .line 173
    .line 174
    invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v11

    .line 178
    if-nez v11, :cond_5

    .line 179
    .line 180
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 181
    .line 182
    .line 183
    sget-object v11, LRe/I;->I:LRe/S;

    .line 184
    .line 185
    invoke-virtual {v11, v7}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v11

    .line 189
    check-cast v11, Ljava/lang/Long;

    .line 190
    .line 191
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 192
    .line 193
    .line 194
    move-result-wide v11

    .line 195
    invoke-static {v4, v5, v11, v12}, Ljava/lang/Math;->max(JJ)J

    .line 196
    .line 197
    .line 198
    move-result-wide v11

    .line 199
    goto :goto_2

    .line 200
    :cond_5
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 201
    .line 202
    .line 203
    sget-object v11, LRe/I;->H:LRe/S;

    .line 204
    .line 205
    invoke-virtual {v11, v7}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v11

    .line 209
    check-cast v11, Ljava/lang/Long;

    .line 210
    .line 211
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 212
    .line 213
    .line 214
    move-result-wide v11

    .line 215
    invoke-static {v4, v5, v11, v12}, Ljava/lang/Math;->max(JJ)J

    .line 216
    .line 217
    .line 218
    move-result-wide v11

    .line 219
    goto :goto_2

    .line 220
    :cond_6
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 221
    .line 222
    .line 223
    sget-object v11, LRe/I;->G:LRe/S;

    .line 224
    .line 225
    invoke-virtual {v11, v7}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v11

    .line 229
    check-cast v11, Ljava/lang/Long;

    .line 230
    .line 231
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 232
    .line 233
    .line 234
    move-result-wide v11

    .line 235
    invoke-static {v4, v5, v11, v12}, Ljava/lang/Math;->max(JJ)J

    .line 236
    .line 237
    .line 238
    move-result-wide v11

    .line 239
    :goto_2
    iget-object v13, v0, LRe/c4;->j:LRe/t3;

    .line 240
    .line 241
    iget-object v13, v13, LRe/t3;->h:LRe/y0;

    .line 242
    .line 243
    invoke-virtual {v13}, LRe/y0;->a()J

    .line 244
    .line 245
    .line 246
    move-result-wide v13

    .line 247
    iget-object v15, v0, LRe/c4;->j:LRe/t3;

    .line 248
    .line 249
    iget-object v15, v15, LRe/t3;->j:LRe/y0;

    .line 250
    .line 251
    invoke-virtual {v15}, LRe/y0;->a()J

    .line 252
    .line 253
    .line 254
    move-result-wide v15

    .line 255
    const/16 v17, 0x1

    .line 256
    .line 257
    iget-object v1, v0, LRe/c4;->c:LRe/o;

    .line 258
    .line 259
    invoke-static {v1}, LRe/c4;->t(LRe/Y3;)V

    .line 260
    .line 261
    .line 262
    const-string v10, "select max(bundle_end_timestamp) from queue"

    .line 263
    .line 264
    move-wide/from16 v18, v2

    .line 265
    .line 266
    invoke-virtual {v1, v4, v5, v10, v7}, LRe/o;->r(JLjava/lang/String;[Ljava/lang/String;)J

    .line 267
    .line 268
    .line 269
    move-result-wide v1

    .line 270
    iget-object v3, v0, LRe/c4;->c:LRe/o;

    .line 271
    .line 272
    invoke-static {v3}, LRe/c4;->t(LRe/Y3;)V

    .line 273
    .line 274
    .line 275
    const-string v10, "select max(timestamp) from raw_events"

    .line 276
    .line 277
    move-wide/from16 v20, v8

    .line 278
    .line 279
    invoke-virtual {v3, v4, v5, v10, v7}, LRe/o;->r(JLjava/lang/String;[Ljava/lang/String;)J

    .line 280
    .line 281
    .line 282
    move-result-wide v8

    .line 283
    invoke-static {v1, v2, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 284
    .line 285
    .line 286
    move-result-wide v1

    .line 287
    cmp-long v3, v1, v4

    .line 288
    .line 289
    iget-object v8, v0, LRe/c4;->g:LRe/j4;

    .line 290
    .line 291
    if-nez v3, :cond_8

    .line 292
    .line 293
    :cond_7
    move-wide v1, v4

    .line 294
    goto/16 :goto_4

    .line 295
    .line 296
    :cond_8
    sub-long v1, v1, v18

    .line 297
    .line 298
    invoke-static {v1, v2}, Ljava/lang/Math;->abs(J)J

    .line 299
    .line 300
    .line 301
    move-result-wide v1

    .line 302
    sub-long v2, v18, v1

    .line 303
    .line 304
    sub-long v13, v13, v18

    .line 305
    .line 306
    invoke-static {v13, v14}, Ljava/lang/Math;->abs(J)J

    .line 307
    .line 308
    .line 309
    move-result-wide v9

    .line 310
    sub-long v9, v18, v9

    .line 311
    .line 312
    sub-long v15, v15, v18

    .line 313
    .line 314
    invoke-static/range {v15 .. v16}, Ljava/lang/Math;->abs(J)J

    .line 315
    .line 316
    .line 317
    move-result-wide v13

    .line 318
    sub-long v13, v18, v13

    .line 319
    .line 320
    invoke-static {v9, v10, v13, v14}, Ljava/lang/Math;->max(JJ)J

    .line 321
    .line 322
    .line 323
    move-result-wide v9

    .line 324
    add-long v15, v2, v20

    .line 325
    .line 326
    if-eqz v6, :cond_9

    .line 327
    .line 328
    cmp-long v1, v9, v4

    .line 329
    .line 330
    if-lez v1, :cond_9

    .line 331
    .line 332
    invoke-static {v2, v3, v9, v10}, Ljava/lang/Math;->min(JJ)J

    .line 333
    .line 334
    .line 335
    move-result-wide v15

    .line 336
    add-long/2addr v15, v11

    .line 337
    :cond_9
    invoke-static {v8}, LRe/c4;->t(LRe/Y3;)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v8, v9, v10, v11, v12}, LRe/j4;->P(JJ)Z

    .line 341
    .line 342
    .line 343
    move-result v1

    .line 344
    if-nez v1, :cond_a

    .line 345
    .line 346
    add-long v15, v9, v11

    .line 347
    .line 348
    :cond_a
    cmp-long v1, v13, v4

    .line 349
    .line 350
    if-eqz v1, :cond_b

    .line 351
    .line 352
    cmp-long v1, v13, v2

    .line 353
    .line 354
    if-ltz v1, :cond_b

    .line 355
    .line 356
    const/4 v1, 0x0

    .line 357
    :goto_3
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 358
    .line 359
    .line 360
    sget-object v2, LRe/I;->P:LRe/S;

    .line 361
    .line 362
    invoke-virtual {v2, v7}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    check-cast v2, Ljava/lang/Integer;

    .line 367
    .line 368
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 369
    .line 370
    .line 371
    move-result v2

    .line 372
    const/4 v3, 0x0

    .line 373
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 374
    .line 375
    .line 376
    move-result v2

    .line 377
    const/16 v3, 0x14

    .line 378
    .line 379
    invoke-static {v3, v2}, Ljava/lang/Math;->min(II)I

    .line 380
    .line 381
    .line 382
    move-result v2

    .line 383
    if-ge v1, v2, :cond_7

    .line 384
    .line 385
    const-wide/16 v2, 0x1

    .line 386
    .line 387
    shl-long/2addr v2, v1

    .line 388
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 389
    .line 390
    .line 391
    sget-object v6, LRe/I;->O:LRe/S;

    .line 392
    .line 393
    invoke-virtual {v6, v7}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v6

    .line 397
    check-cast v6, Ljava/lang/Long;

    .line 398
    .line 399
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 400
    .line 401
    .line 402
    move-result-wide v9

    .line 403
    invoke-static {v4, v5, v9, v10}, Ljava/lang/Math;->max(JJ)J

    .line 404
    .line 405
    .line 406
    move-result-wide v9

    .line 407
    mul-long/2addr v9, v2

    .line 408
    add-long/2addr v15, v9

    .line 409
    cmp-long v2, v15, v13

    .line 410
    .line 411
    if-lez v2, :cond_c

    .line 412
    .line 413
    :cond_b
    move-wide v1, v15

    .line 414
    goto :goto_4

    .line 415
    :cond_c
    add-int/lit8 v1, v1, 0x1

    .line 416
    .line 417
    goto :goto_3

    .line 418
    :goto_4
    cmp-long v3, v1, v4

    .line 419
    .line 420
    if-nez v3, :cond_d

    .line 421
    .line 422
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 423
    .line 424
    .line 425
    move-result-object v1

    .line 426
    const-string v2, "Next upload time is 0"

    .line 427
    .line 428
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 429
    .line 430
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {v0}, LRe/c4;->H()LRe/v0;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    invoke-virtual {v1}, LRe/v0;->a()V

    .line 438
    .line 439
    .line 440
    iget-object v0, v0, LRe/c4;->e:LRe/Q3;

    .line 441
    .line 442
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v0}, LRe/Q3;->p()V

    .line 446
    .line 447
    .line 448
    return-void

    .line 449
    :cond_d
    iget-object v3, v0, LRe/c4;->b:LRe/p0;

    .line 450
    .line 451
    invoke-static {v3}, LRe/c4;->t(LRe/Y3;)V

    .line 452
    .line 453
    .line 454
    invoke-virtual {v3}, LRe/p0;->r()Z

    .line 455
    .line 456
    .line 457
    move-result v3

    .line 458
    if-nez v3, :cond_f

    .line 459
    .line 460
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 461
    .line 462
    .line 463
    move-result-object v1

    .line 464
    const-string v2, "No network"

    .line 465
    .line 466
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 467
    .line 468
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 469
    .line 470
    .line 471
    invoke-virtual {v0}, LRe/c4;->H()LRe/v0;

    .line 472
    .line 473
    .line 474
    move-result-object v1

    .line 475
    iget-object v2, v1, LRe/v0;->a:LRe/c4;

    .line 476
    .line 477
    invoke-virtual {v2}, LRe/c4;->j0()V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v2}, LRe/c4;->k()LRe/O0;

    .line 481
    .line 482
    .line 483
    move-result-object v3

    .line 484
    invoke-virtual {v3}, LRe/O0;->g()V

    .line 485
    .line 486
    .line 487
    iget-boolean v3, v1, LRe/v0;->b:Z

    .line 488
    .line 489
    if-eqz v3, :cond_e

    .line 490
    .line 491
    goto :goto_5

    .line 492
    :cond_e
    iget-object v3, v2, LRe/c4;->x:LRe/R0;

    .line 493
    .line 494
    iget-object v3, v3, LRe/R0;->a:Landroid/content/Context;

    .line 495
    .line 496
    new-instance v4, Landroid/content/IntentFilter;

    .line 497
    .line 498
    const-string v5, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 499
    .line 500
    invoke-direct {v4, v5}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 501
    .line 502
    .line 503
    invoke-virtual {v3, v1, v4}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 504
    .line 505
    .line 506
    iget-object v3, v2, LRe/c4;->b:LRe/p0;

    .line 507
    .line 508
    invoke-static {v3}, LRe/c4;->t(LRe/Y3;)V

    .line 509
    .line 510
    .line 511
    invoke-virtual {v3}, LRe/p0;->r()Z

    .line 512
    .line 513
    .line 514
    move-result v3

    .line 515
    iput-boolean v3, v1, LRe/v0;->c:Z

    .line 516
    .line 517
    invoke-virtual {v2}, LRe/c4;->j()LRe/m0;

    .line 518
    .line 519
    .line 520
    move-result-object v2

    .line 521
    iget-boolean v3, v1, LRe/v0;->c:Z

    .line 522
    .line 523
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 524
    .line 525
    .line 526
    move-result-object v3

    .line 527
    iget-object v2, v2, LRe/m0;->H:LRe/o0;

    .line 528
    .line 529
    const-string v4, "Registering connectivity change receiver. Network connected"

    .line 530
    .line 531
    invoke-virtual {v2, v3, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 532
    .line 533
    .line 534
    move/from16 v2, v17

    .line 535
    .line 536
    iput-boolean v2, v1, LRe/v0;->b:Z

    .line 537
    .line 538
    :goto_5
    iget-object v0, v0, LRe/c4;->e:LRe/Q3;

    .line 539
    .line 540
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 541
    .line 542
    .line 543
    invoke-virtual {v0}, LRe/Q3;->p()V

    .line 544
    .line 545
    .line 546
    return-void

    .line 547
    :cond_f
    iget-object v3, v0, LRe/c4;->j:LRe/t3;

    .line 548
    .line 549
    iget-object v3, v3, LRe/t3;->g:LRe/y0;

    .line 550
    .line 551
    invoke-virtual {v3}, LRe/y0;->a()J

    .line 552
    .line 553
    .line 554
    move-result-wide v9

    .line 555
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 556
    .line 557
    .line 558
    sget-object v3, LRe/I;->F:LRe/S;

    .line 559
    .line 560
    invoke-virtual {v3, v7}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    move-result-object v3

    .line 564
    check-cast v3, Ljava/lang/Long;

    .line 565
    .line 566
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 567
    .line 568
    .line 569
    move-result-wide v11

    .line 570
    invoke-static {v4, v5, v11, v12}, Ljava/lang/Math;->max(JJ)J

    .line 571
    .line 572
    .line 573
    move-result-wide v11

    .line 574
    invoke-static {v8}, LRe/c4;->t(LRe/Y3;)V

    .line 575
    .line 576
    .line 577
    invoke-virtual {v8, v9, v10, v11, v12}, LRe/j4;->P(JJ)Z

    .line 578
    .line 579
    .line 580
    move-result v3

    .line 581
    if-nez v3, :cond_10

    .line 582
    .line 583
    add-long/2addr v9, v11

    .line 584
    invoke-static {v1, v2, v9, v10}, Ljava/lang/Math;->max(JJ)J

    .line 585
    .line 586
    .line 587
    move-result-wide v1

    .line 588
    :cond_10
    invoke-virtual {v0}, LRe/c4;->H()LRe/v0;

    .line 589
    .line 590
    .line 591
    move-result-object v3

    .line 592
    invoke-virtual {v3}, LRe/v0;->a()V

    .line 593
    .line 594
    .line 595
    invoke-virtual {v0}, LRe/c4;->b()Lse/a;

    .line 596
    .line 597
    .line 598
    move-result-object v3

    .line 599
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 600
    .line 601
    .line 602
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 603
    .line 604
    .line 605
    move-result-wide v8

    .line 606
    sub-long/2addr v1, v8

    .line 607
    cmp-long v3, v1, v4

    .line 608
    .line 609
    if-gtz v3, :cond_11

    .line 610
    .line 611
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 612
    .line 613
    .line 614
    sget-object v1, LRe/I;->J:LRe/S;

    .line 615
    .line 616
    invoke-virtual {v1, v7}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 617
    .line 618
    .line 619
    move-result-object v1

    .line 620
    check-cast v1, Ljava/lang/Long;

    .line 621
    .line 622
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 623
    .line 624
    .line 625
    move-result-wide v1

    .line 626
    invoke-static {v4, v5, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 627
    .line 628
    .line 629
    move-result-wide v1

    .line 630
    iget-object v3, v0, LRe/c4;->j:LRe/t3;

    .line 631
    .line 632
    iget-object v3, v3, LRe/t3;->h:LRe/y0;

    .line 633
    .line 634
    invoke-virtual {v0}, LRe/c4;->b()Lse/a;

    .line 635
    .line 636
    .line 637
    move-result-object v6

    .line 638
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 639
    .line 640
    .line 641
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 642
    .line 643
    .line 644
    move-result-wide v8

    .line 645
    invoke-virtual {v3, v8, v9}, LRe/y0;->b(J)V

    .line 646
    .line 647
    .line 648
    :cond_11
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 649
    .line 650
    .line 651
    move-result-object v3

    .line 652
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 653
    .line 654
    .line 655
    move-result-object v6

    .line 656
    iget-object v3, v3, LRe/m0;->H:LRe/o0;

    .line 657
    .line 658
    const-string v8, "Upload scheduled in approximately ms"

    .line 659
    .line 660
    invoke-virtual {v3, v6, v8}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 661
    .line 662
    .line 663
    iget-object v0, v0, LRe/c4;->e:LRe/Q3;

    .line 664
    .line 665
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 666
    .line 667
    .line 668
    invoke-virtual {v0}, LRe/Y3;->m()V

    .line 669
    .line 670
    .line 671
    iget-object v3, v0, LRe/u1;->a:LRe/R0;

    .line 672
    .line 673
    iget-object v6, v3, LRe/R0;->a:Landroid/content/Context;

    .line 674
    .line 675
    invoke-static {v6}, LRe/o4;->R(Landroid/content/Context;)Z

    .line 676
    .line 677
    .line 678
    move-result v8

    .line 679
    if-nez v8, :cond_12

    .line 680
    .line 681
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 682
    .line 683
    .line 684
    move-result-object v8

    .line 685
    const-string v9, "Receiver not registered/enabled"

    .line 686
    .line 687
    iget-object v8, v8, LRe/m0;->y:LRe/o0;

    .line 688
    .line 689
    invoke-virtual {v8, v9}, LRe/o0;->b(Ljava/lang/String;)V

    .line 690
    .line 691
    .line 692
    :cond_12
    invoke-static {v6}, LRe/o4;->e0(Landroid/content/Context;)Z

    .line 693
    .line 694
    .line 695
    move-result v6

    .line 696
    if-nez v6, :cond_13

    .line 697
    .line 698
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 699
    .line 700
    .line 701
    move-result-object v6

    .line 702
    const-string v8, "Service not registered/enabled"

    .line 703
    .line 704
    iget-object v6, v6, LRe/m0;->y:LRe/o0;

    .line 705
    .line 706
    invoke-virtual {v6, v8}, LRe/o0;->b(Ljava/lang/String;)V

    .line 707
    .line 708
    .line 709
    :cond_13
    invoke-virtual {v0}, LRe/Q3;->p()V

    .line 710
    .line 711
    .line 712
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 713
    .line 714
    .line 715
    move-result-object v6

    .line 716
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 717
    .line 718
    .line 719
    move-result-object v8

    .line 720
    iget-object v6, v6, LRe/m0;->H:LRe/o0;

    .line 721
    .line 722
    const-string v9, "Scheduling upload, millis"

    .line 723
    .line 724
    invoke-virtual {v6, v8, v9}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 725
    .line 726
    .line 727
    iget-object v6, v3, LRe/R0;->H:Lse/a;

    .line 728
    .line 729
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 730
    .line 731
    .line 732
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 733
    .line 734
    .line 735
    sget-object v6, LRe/I;->K:LRe/S;

    .line 736
    .line 737
    invoke-virtual {v6, v7}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 738
    .line 739
    .line 740
    move-result-object v6

    .line 741
    check-cast v6, Ljava/lang/Long;

    .line 742
    .line 743
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 744
    .line 745
    .line 746
    move-result-wide v6

    .line 747
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 748
    .line 749
    .line 750
    move-result-wide v6

    .line 751
    cmp-long v6, v1, v6

    .line 752
    .line 753
    if-gez v6, :cond_15

    .line 754
    .line 755
    invoke-virtual {v0}, LRe/Q3;->r()LRe/v;

    .line 756
    .line 757
    .line 758
    move-result-object v6

    .line 759
    iget-wide v6, v6, LRe/v;->c:J

    .line 760
    .line 761
    cmp-long v4, v6, v4

    .line 762
    .line 763
    if-eqz v4, :cond_14

    .line 764
    .line 765
    goto :goto_6

    .line 766
    :cond_14
    invoke-virtual {v0}, LRe/Q3;->r()LRe/v;

    .line 767
    .line 768
    .line 769
    move-result-object v4

    .line 770
    invoke-virtual {v4, v1, v2}, LRe/v;->b(J)V

    .line 771
    .line 772
    .line 773
    :cond_15
    :goto_6
    new-instance v4, Landroid/content/ComponentName;

    .line 774
    .line 775
    iget-object v3, v3, LRe/R0;->a:Landroid/content/Context;

    .line 776
    .line 777
    const-string v5, "com.google.android.gms.measurement.AppMeasurementJobService"

    .line 778
    .line 779
    invoke-direct {v4, v3, v5}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 780
    .line 781
    .line 782
    invoke-virtual {v0}, LRe/Q3;->q()I

    .line 783
    .line 784
    .line 785
    move-result v0

    .line 786
    new-instance v5, Landroid/os/PersistableBundle;

    .line 787
    .line 788
    invoke-direct {v5}, Landroid/os/PersistableBundle;-><init>()V

    .line 789
    .line 790
    .line 791
    const-string v6, "action"

    .line 792
    .line 793
    const-string v7, "com.google.android.gms.measurement.UPLOAD"

    .line 794
    .line 795
    invoke-virtual {v5, v6, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 796
    .line 797
    .line 798
    new-instance v6, Landroid/app/job/JobInfo$Builder;

    .line 799
    .line 800
    invoke-direct {v6, v0, v4}, Landroid/app/job/JobInfo$Builder;-><init>(ILandroid/content/ComponentName;)V

    .line 801
    .line 802
    .line 803
    invoke-virtual {v6, v1, v2}, Landroid/app/job/JobInfo$Builder;->setMinimumLatency(J)Landroid/app/job/JobInfo$Builder;

    .line 804
    .line 805
    .line 806
    move-result-object v0

    .line 807
    const/16 v17, 0x1

    .line 808
    .line 809
    shl-long v1, v1, v17

    .line 810
    .line 811
    invoke-virtual {v0, v1, v2}, Landroid/app/job/JobInfo$Builder;->setOverrideDeadline(J)Landroid/app/job/JobInfo$Builder;

    .line 812
    .line 813
    .line 814
    move-result-object v0

    .line 815
    invoke-virtual {v0, v5}, Landroid/app/job/JobInfo$Builder;->setExtras(Landroid/os/PersistableBundle;)Landroid/app/job/JobInfo$Builder;

    .line 816
    .line 817
    .line 818
    move-result-object v0

    .line 819
    invoke-virtual {v0}, Landroid/app/job/JobInfo$Builder;->build()Landroid/app/job/JobInfo;

    .line 820
    .line 821
    .line 822
    move-result-object v0

    .line 823
    const-string v1, "com.google.android.gms"

    .line 824
    .line 825
    const-string v2, "UploadAlarm"

    .line 826
    .line 827
    sget-object v4, Lcom/google/android/gms/internal/measurement/f0;->b:Ljava/lang/reflect/Method;

    .line 828
    .line 829
    const-string v4, "jobscheduler"

    .line 830
    .line 831
    invoke-virtual {v3, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 832
    .line 833
    .line 834
    move-result-object v4

    .line 835
    check-cast v4, Landroid/app/job/JobScheduler;

    .line 836
    .line 837
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 838
    .line 839
    .line 840
    sget-object v5, Lcom/google/android/gms/internal/measurement/f0;->b:Ljava/lang/reflect/Method;

    .line 841
    .line 842
    if-eqz v5, :cond_19

    .line 843
    .line 844
    const-string v6, "android.permission.UPDATE_DEVICE_STATS"

    .line 845
    .line 846
    invoke-virtual {v3, v6}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 847
    .line 848
    .line 849
    move-result v3

    .line 850
    if-eqz v3, :cond_16

    .line 851
    .line 852
    goto :goto_a

    .line 853
    :cond_16
    new-instance v3, Lcom/google/android/gms/internal/measurement/f0;

    .line 854
    .line 855
    invoke-direct {v3, v4}, Lcom/google/android/gms/internal/measurement/f0;-><init>(Landroid/app/job/JobScheduler;)V

    .line 856
    .line 857
    .line 858
    sget-object v4, Lcom/google/android/gms/internal/measurement/f0;->c:Ljava/lang/reflect/Method;

    .line 859
    .line 860
    if-eqz v4, :cond_18

    .line 861
    .line 862
    :try_start_0
    const-class v6, Landroid/os/UserHandle;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 863
    .line 864
    const/4 v7, 0x0

    .line 865
    :try_start_1
    new-array v8, v7, [Ljava/lang/Object;

    .line 866
    .line 867
    invoke-virtual {v4, v6, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 868
    .line 869
    .line 870
    move-result-object v4

    .line 871
    check-cast v4, Ljava/lang/Integer;

    .line 872
    .line 873
    if-eqz v4, :cond_17

    .line 874
    .line 875
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 876
    .line 877
    .line 878
    move-result v10
    :try_end_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_1

    .line 879
    goto :goto_8

    .line 880
    :cond_17
    :goto_7
    move v10, v7

    .line 881
    goto :goto_8

    .line 882
    :catch_0
    const/4 v7, 0x0

    .line 883
    :catch_1
    const-string v4, "JobSchedulerCompat"

    .line 884
    .line 885
    const/4 v6, 0x6

    .line 886
    invoke-static {v4, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 887
    .line 888
    .line 889
    goto :goto_7

    .line 890
    :cond_18
    const/4 v7, 0x0

    .line 891
    goto :goto_7

    .line 892
    :goto_8
    iget-object v3, v3, Lcom/google/android/gms/internal/measurement/f0;->a:Landroid/app/job/JobScheduler;

    .line 893
    .line 894
    :try_start_2
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 895
    .line 896
    .line 897
    move-result-object v4

    .line 898
    filled-new-array {v0, v1, v4, v2}, [Ljava/lang/Object;

    .line 899
    .line 900
    .line 901
    move-result-object v1

    .line 902
    invoke-virtual {v5, v3, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 903
    .line 904
    .line 905
    move-result-object v1

    .line 906
    check-cast v1, Ljava/lang/Integer;
    :try_end_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_2 .. :try_end_2} :catch_2

    .line 907
    .line 908
    goto :goto_9

    .line 909
    :catch_2
    invoke-virtual {v3, v0}, Landroid/app/job/JobScheduler;->schedule(Landroid/app/job/JobInfo;)I

    .line 910
    .line 911
    .line 912
    :goto_9
    return-void

    .line 913
    :cond_19
    :goto_a
    invoke-virtual {v4, v0}, Landroid/app/job/JobScheduler;->schedule(Landroid/app/job/JobInfo;)I

    .line 914
    .line 915
    .line 916
    return-void

    .line 917
    :cond_1a
    :goto_b
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 918
    .line 919
    .line 920
    move-result-object v1

    .line 921
    const-string v2, "Nothing to upload or uploading impossible"

    .line 922
    .line 923
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 924
    .line 925
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 926
    .line 927
    .line 928
    invoke-virtual {v0}, LRe/c4;->H()LRe/v0;

    .line 929
    .line 930
    .line 931
    move-result-object v1

    .line 932
    invoke-virtual {v1}, LRe/v0;->a()V

    .line 933
    .line 934
    .line 935
    iget-object v0, v0, LRe/c4;->e:LRe/Q3;

    .line 936
    .line 937
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 938
    .line 939
    .line 940
    invoke-virtual {v0}, LRe/Q3;->p()V

    .line 941
    .line 942
    .line 943
    return-void
.end method

.method public final L()Z
    .locals 4

    .line 1
    invoke-static {p0}, LF9/k;->f(LRe/c4;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LRe/c4;->c:LRe/o;

    .line 5
    .line 6
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 7
    .line 8
    .line 9
    const-string v1, "select count(1) > 0 from raw_events"

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {v0, v1, v2}, LRe/o;->X(Ljava/lang/String;[Ljava/lang/String;)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    const-wide/16 v2, 0x0

    .line 17
    .line 18
    cmp-long v0, v0, v2

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 24
    .line 25
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, LRe/o;->q()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-nez p0, :cond_1

    .line 37
    .line 38
    :goto_0
    const/4 p0, 0x1

    .line 39
    return p0

    .line 40
    :cond_1
    const/4 p0, 0x0

    .line 41
    return p0
.end method

.method public final M(Ljava/lang/String;)LRe/y1;
    .locals 3

    .line 1
    invoke-static {p0}, LF9/k;->f(LRe/c4;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LRe/c4;->d0:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, LRe/y1;

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, LRe/c4;->c:LRe/o;

    .line 15
    .line 16
    invoke-static {v1}, LRe/c4;->t(LRe/Y3;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p1}, LRe/o;->n0(Ljava/lang/String;)LRe/y1;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    sget-object v1, LRe/y1;->c:LRe/y1;

    .line 26
    .line 27
    :cond_0
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, LRe/O0;->g()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, LRe/c4;->j0()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 41
    .line 42
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, p1, v1}, LRe/o;->c0(Ljava/lang/String;LRe/y1;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-object v1
.end method

.method public final N(LRe/i;LRe/k4;)V
    .locals 11

    .line 1
    iget-object v0, p1, LRe/i;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LRe/i;->b:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p1, LRe/i;->c:LRe/i4;

    .line 12
    .line 13
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, LRe/i;->c:LRe/i4;

    .line 17
    .line 18
    iget-object v0, v0, LRe/i4;->b:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, LRe/c4;->j0()V

    .line 31
    .line 32
    .line 33
    invoke-static {p2}, LRe/c4;->f0(LRe/k4;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    iget-boolean v0, p2, LRe/k4;->h:Z

    .line 41
    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0, p2}, LRe/c4;->e(LRe/k4;)LRe/P;

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    new-instance v0, LRe/i;

    .line 49
    .line 50
    invoke-direct {v0, p1}, LRe/i;-><init>(LRe/i;)V

    .line 51
    .line 52
    .line 53
    const/4 p1, 0x0

    .line 54
    iput-boolean p1, v0, LRe/i;->e:Z

    .line 55
    .line 56
    iget-object v1, p0, LRe/c4;->c:LRe/o;

    .line 57
    .line 58
    invoke-static {v1}, LRe/c4;->t(LRe/Y3;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, LRe/o;->v0()V

    .line 62
    .line 63
    .line 64
    :try_start_0
    iget-object v1, p0, LRe/c4;->c:LRe/o;

    .line 65
    .line 66
    invoke-static {v1}, LRe/c4;->t(LRe/Y3;)V

    .line 67
    .line 68
    .line 69
    iget-object v2, v0, LRe/i;->a:Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iget-object v3, v0, LRe/i;->c:LRe/i4;

    .line 75
    .line 76
    iget-object v3, v3, LRe/i4;->b:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v1, v2, v3}, LRe/o;->f0(Ljava/lang/String;Ljava/lang/String;)LRe/i;

    .line 79
    .line 80
    .line 81
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    iget-object v2, p0, LRe/c4;->x:LRe/R0;

    .line 83
    .line 84
    if-eqz v1, :cond_2

    .line 85
    .line 86
    :try_start_1
    iget-object v3, v1, LRe/i;->b:Ljava/lang/String;

    .line 87
    .line 88
    iget-object v4, v0, LRe/i;->b:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    if-nez v3, :cond_2

    .line 95
    .line 96
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    iget-object v3, v3, LRe/m0;->j:LRe/o0;

    .line 101
    .line 102
    const-string v4, "Updating a conditional user property with different origin. name, origin, origin (from DB)"

    .line 103
    .line 104
    iget-object v5, v2, LRe/R0;->y:LRe/f0;

    .line 105
    .line 106
    iget-object v6, v0, LRe/i;->c:LRe/i4;

    .line 107
    .line 108
    iget-object v6, v6, LRe/i4;->b:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v5, v6}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    iget-object v6, v0, LRe/i;->b:Ljava/lang/String;

    .line 115
    .line 116
    iget-object v7, v1, LRe/i;->b:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v3, v4, v5, v6, v7}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :catchall_0
    move-exception v0

    .line 123
    move-object p1, v0

    .line 124
    goto/16 :goto_4

    .line 125
    .line 126
    :cond_2
    :goto_0
    if-eqz v1, :cond_3

    .line 127
    .line 128
    iget-boolean v3, v1, LRe/i;->e:Z

    .line 129
    .line 130
    if-eqz v3, :cond_3

    .line 131
    .line 132
    iget-object v4, v1, LRe/i;->b:Ljava/lang/String;

    .line 133
    .line 134
    iput-object v4, v0, LRe/i;->b:Ljava/lang/String;

    .line 135
    .line 136
    iget-wide v4, v1, LRe/i;->d:J

    .line 137
    .line 138
    iput-wide v4, v0, LRe/i;->d:J

    .line 139
    .line 140
    iget-wide v4, v1, LRe/i;->h:J

    .line 141
    .line 142
    iput-wide v4, v0, LRe/i;->h:J

    .line 143
    .line 144
    iget-object v4, v1, LRe/i;->f:Ljava/lang/String;

    .line 145
    .line 146
    iput-object v4, v0, LRe/i;->f:Ljava/lang/String;

    .line 147
    .line 148
    iget-object v4, v1, LRe/i;->j:LRe/G;

    .line 149
    .line 150
    iput-object v4, v0, LRe/i;->j:LRe/G;

    .line 151
    .line 152
    iput-boolean v3, v0, LRe/i;->e:Z

    .line 153
    .line 154
    new-instance v5, LRe/i4;

    .line 155
    .line 156
    iget-object v3, v0, LRe/i;->c:LRe/i4;

    .line 157
    .line 158
    iget-object v9, v3, LRe/i4;->b:Ljava/lang/String;

    .line 159
    .line 160
    iget-object v4, v1, LRe/i;->c:LRe/i4;

    .line 161
    .line 162
    iget-wide v6, v4, LRe/i4;->c:J

    .line 163
    .line 164
    invoke-virtual {v3}, LRe/i4;->a()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v8

    .line 168
    iget-object v1, v1, LRe/i;->c:LRe/i4;

    .line 169
    .line 170
    iget-object v10, v1, LRe/i4;->f:Ljava/lang/String;

    .line 171
    .line 172
    invoke-direct/range {v5 .. v10}, LRe/i4;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    iput-object v5, v0, LRe/i;->c:LRe/i4;

    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_3
    iget-object v1, v0, LRe/i;->f:Ljava/lang/String;

    .line 179
    .line 180
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    if-eqz v1, :cond_4

    .line 185
    .line 186
    new-instance v3, LRe/i4;

    .line 187
    .line 188
    iget-object p1, v0, LRe/i;->c:LRe/i4;

    .line 189
    .line 190
    iget-object v7, p1, LRe/i4;->b:Ljava/lang/String;

    .line 191
    .line 192
    iget-wide v4, v0, LRe/i;->d:J

    .line 193
    .line 194
    invoke-virtual {p1}, LRe/i4;->a()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v6

    .line 198
    iget-object p1, v0, LRe/i;->c:LRe/i4;

    .line 199
    .line 200
    iget-object v8, p1, LRe/i4;->f:Ljava/lang/String;

    .line 201
    .line 202
    invoke-direct/range {v3 .. v8}, LRe/i4;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    iput-object v3, v0, LRe/i;->c:LRe/i4;

    .line 206
    .line 207
    const/4 p1, 0x1

    .line 208
    iput-boolean p1, v0, LRe/i;->e:Z

    .line 209
    .line 210
    :cond_4
    :goto_1
    iget-boolean v1, v0, LRe/i;->e:Z

    .line 211
    .line 212
    if-eqz v1, :cond_6

    .line 213
    .line 214
    iget-object v1, v0, LRe/i;->c:LRe/i4;

    .line 215
    .line 216
    new-instance v3, LRe/l4;

    .line 217
    .line 218
    iget-object v4, v0, LRe/i;->a:Ljava/lang/String;

    .line 219
    .line 220
    invoke-static {v4}, Lne/m;->h(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    iget-object v5, v0, LRe/i;->b:Ljava/lang/String;

    .line 224
    .line 225
    iget-object v6, v1, LRe/i4;->b:Ljava/lang/String;

    .line 226
    .line 227
    iget-wide v7, v1, LRe/i4;->c:J

    .line 228
    .line 229
    invoke-virtual {v1}, LRe/i4;->a()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v9

    .line 233
    invoke-static {v9}, Lne/m;->h(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    invoke-direct/range {v3 .. v9}, LRe/l4;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    iget-object v1, v3, LRe/l4;->e:Ljava/lang/Object;

    .line 240
    .line 241
    iget-object v4, v3, LRe/l4;->c:Ljava/lang/String;

    .line 242
    .line 243
    iget-object v5, p0, LRe/c4;->c:LRe/o;

    .line 244
    .line 245
    invoke-static {v5}, LRe/c4;->t(LRe/Y3;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v5, v3}, LRe/o;->R(LRe/l4;)Z

    .line 249
    .line 250
    .line 251
    move-result v3

    .line 252
    if-eqz v3, :cond_5

    .line 253
    .line 254
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    iget-object v3, v3, LRe/m0;->y:LRe/o0;

    .line 259
    .line 260
    const-string v5, "User property updated immediately"

    .line 261
    .line 262
    iget-object v6, v0, LRe/i;->a:Ljava/lang/String;

    .line 263
    .line 264
    iget-object v7, v2, LRe/R0;->y:LRe/f0;

    .line 265
    .line 266
    invoke-virtual {v7, v4}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v4

    .line 270
    invoke-virtual {v3, v5, v6, v4, v1}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    goto :goto_2

    .line 274
    :cond_5
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    iget-object v3, v3, LRe/m0;->f:LRe/o0;

    .line 279
    .line 280
    const-string v5, "(2)Too many active user properties, ignoring"

    .line 281
    .line 282
    iget-object v6, v0, LRe/i;->a:Ljava/lang/String;

    .line 283
    .line 284
    invoke-static {v6}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 285
    .line 286
    .line 287
    move-result-object v6

    .line 288
    iget-object v7, v2, LRe/R0;->y:LRe/f0;

    .line 289
    .line 290
    invoke-virtual {v7, v4}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v4

    .line 294
    invoke-virtual {v3, v5, v6, v4, v1}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    :goto_2
    if-eqz p1, :cond_6

    .line 298
    .line 299
    iget-object p1, v0, LRe/i;->j:LRe/G;

    .line 300
    .line 301
    if-eqz p1, :cond_6

    .line 302
    .line 303
    new-instance v1, LRe/G;

    .line 304
    .line 305
    iget-wide v3, v0, LRe/i;->d:J

    .line 306
    .line 307
    invoke-direct {v1, p1, v3, v4}, LRe/G;-><init>(LRe/G;J)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {p0, v1, p2}, LRe/c4;->V(LRe/G;LRe/k4;)V

    .line 311
    .line 312
    .line 313
    :cond_6
    iget-object p1, p0, LRe/c4;->c:LRe/o;

    .line 314
    .line 315
    invoke-static {p1}, LRe/c4;->t(LRe/Y3;)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {p1, v0}, LRe/o;->P(LRe/i;)Z

    .line 319
    .line 320
    .line 321
    move-result p1

    .line 322
    if-eqz p1, :cond_7

    .line 323
    .line 324
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    iget-object p1, p1, LRe/m0;->y:LRe/o0;

    .line 329
    .line 330
    const-string p2, "Conditional property added"

    .line 331
    .line 332
    iget-object v1, v0, LRe/i;->a:Ljava/lang/String;

    .line 333
    .line 334
    iget-object v2, v2, LRe/R0;->y:LRe/f0;

    .line 335
    .line 336
    iget-object v3, v0, LRe/i;->c:LRe/i4;

    .line 337
    .line 338
    iget-object v3, v3, LRe/i4;->b:Ljava/lang/String;

    .line 339
    .line 340
    invoke-virtual {v2, v3}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    iget-object v0, v0, LRe/i;->c:LRe/i4;

    .line 345
    .line 346
    invoke-virtual {v0}, LRe/i4;->a()Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    invoke-virtual {p1, p2, v1, v2, v0}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    goto :goto_3

    .line 354
    :cond_7
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 355
    .line 356
    .line 357
    move-result-object p1

    .line 358
    iget-object p1, p1, LRe/m0;->f:LRe/o0;

    .line 359
    .line 360
    const-string p2, "Too many conditional properties, ignoring"

    .line 361
    .line 362
    iget-object v1, v0, LRe/i;->a:Ljava/lang/String;

    .line 363
    .line 364
    invoke-static {v1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    iget-object v2, v2, LRe/R0;->y:LRe/f0;

    .line 369
    .line 370
    iget-object v3, v0, LRe/i;->c:LRe/i4;

    .line 371
    .line 372
    iget-object v3, v3, LRe/i4;->b:Ljava/lang/String;

    .line 373
    .line 374
    invoke-virtual {v2, v3}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v2

    .line 378
    iget-object v0, v0, LRe/i;->c:LRe/i4;

    .line 379
    .line 380
    invoke-virtual {v0}, LRe/i4;->a()Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    invoke-virtual {p1, p2, v1, v2, v0}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 385
    .line 386
    .line 387
    :goto_3
    iget-object p1, p0, LRe/c4;->c:LRe/o;

    .line 388
    .line 389
    invoke-static {p1}, LRe/c4;->t(LRe/Y3;)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {p1}, LRe/o;->z0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 393
    .line 394
    .line 395
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 396
    .line 397
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {p0}, LRe/o;->x0()V

    .line 401
    .line 402
    .line 403
    return-void

    .line 404
    :goto_4
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 405
    .line 406
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {p0}, LRe/o;->x0()V

    .line 410
    .line 411
    .line 412
    throw p1
.end method

.method public final O(LRe/G;LRe/k4;)V
    .locals 9

    .line 1
    iget-object v0, p2, LRe/k4;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, LRe/q0;->b(LRe/G;)LRe/q0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0}, LRe/c4;->h0()LRe/o4;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, LRe/c4;->c:LRe/o;

    .line 15
    .line 16
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 17
    .line 18
    .line 19
    iget-object v3, p2, LRe/k4;->a:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v2}, LRe/u1;->g()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2}, LRe/Y3;->m()V

    .line 25
    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    :try_start_0
    invoke-virtual {v2}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v5, "select parameters from default_event_params where app_id=?"

    .line 33
    .line 34
    filled-new-array {v3}, [Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    invoke-virtual {v0, v5, v6}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 39
    .line 40
    .line 41
    move-result-object v5
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 42
    :try_start_1
    invoke-interface {v5}, Landroid/database/Cursor;->moveToFirst()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_0

    .line 47
    .line 48
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 53
    .line 54
    const-string v6, "Default event parameters not found"

    .line 55
    .line 56
    invoke-virtual {v0, v6}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    .line 58
    .line 59
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :catchall_0
    move-exception v0

    .line 64
    move-object p0, v0

    .line 65
    move-object v4, v5

    .line 66
    goto/16 :goto_2

    .line 67
    .line 68
    :catch_0
    move-exception v0

    .line 69
    goto :goto_0

    .line 70
    :cond_0
    const/4 v0, 0x0

    .line 71
    :try_start_2
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 72
    .line 73
    .line 74
    move-result-object v0
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 75
    :try_start_3
    invoke-static {}, Lcom/google/android/gms/internal/measurement/J1;->G()Lcom/google/android/gms/internal/measurement/J1$a;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    invoke-static {v6, v0}, LRe/j4;->y(Lcom/google/android/gms/internal/measurement/t3$b;[B)Lcom/google/android/gms/internal/measurement/t3$b;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Lcom/google/android/gms/internal/measurement/J1$a;

    .line 84
    .line 85
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Lcom/google/android/gms/internal/measurement/J1;
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 90
    .line 91
    :try_start_4
    invoke-virtual {v2}, LRe/T3;->h()LRe/j4;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/J1;->J()Lcom/google/android/gms/internal/measurement/C3;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-static {v0}, LRe/j4;->t(Ljava/util/List;)Landroid/os/Bundle;

    .line 99
    .line 100
    .line 101
    move-result-object v4
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 102
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :catch_1
    move-exception v0

    .line 107
    :try_start_5
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    iget-object v6, v6, LRe/m0;->f:LRe/o0;

    .line 112
    .line 113
    const-string v7, "Failed to retrieve default event parameters. appId"

    .line 114
    .line 115
    invoke-static {v3}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 116
    .line 117
    .line 118
    move-result-object v8

    .line 119
    invoke-virtual {v6, v7, v8, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 120
    .line 121
    .line 122
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :catchall_1
    move-exception v0

    .line 127
    move-object p0, v0

    .line 128
    goto/16 :goto_2

    .line 129
    .line 130
    :catch_2
    move-exception v0

    .line 131
    move-object v5, v4

    .line 132
    :goto_0
    :try_start_6
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 137
    .line 138
    const-string v6, "Error selecting default event parameters"

    .line 139
    .line 140
    invoke-virtual {v2, v0, v6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 141
    .line 142
    .line 143
    if-eqz v5, :cond_1

    .line 144
    .line 145
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 146
    .line 147
    .line 148
    :cond_1
    :goto_1
    iget-object v0, p1, LRe/q0;->d:Landroid/os/Bundle;

    .line 149
    .line 150
    invoke-virtual {v1, v0, v4}, LRe/o4;->D(Landroid/os/Bundle;Landroid/os/Bundle;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0}, LRe/c4;->h0()LRe/o4;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-virtual {p0}, LRe/c4;->Y()LRe/j;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    .line 163
    .line 164
    sget-object v2, LRe/I;->W:LRe/S;

    .line 165
    .line 166
    invoke-virtual {v1, v3, v2}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    const/16 v2, 0x64

    .line 171
    .line 172
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    const/16 v2, 0x19

    .line 177
    .line 178
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    invoke-virtual {v0, p1, v1}, LRe/o4;->y(LRe/q0;I)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p1}, LRe/q0;->a()LRe/G;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    const-string v0, "_cmp"

    .line 190
    .line 191
    iget-object v1, p1, LRe/G;->a:Ljava/lang/String;

    .line 192
    .line 193
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    if-eqz v0, :cond_2

    .line 198
    .line 199
    iget-object v0, p1, LRe/G;->b:LRe/F;

    .line 200
    .line 201
    iget-object v1, v0, LRe/F;->a:Landroid/os/Bundle;

    .line 202
    .line 203
    const-string v2, "_cis"

    .line 204
    .line 205
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    const-string v2, "referrer API v2"

    .line 210
    .line 211
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v1

    .line 215
    if-eqz v1, :cond_2

    .line 216
    .line 217
    iget-object v0, v0, LRe/F;->a:Landroid/os/Bundle;

    .line 218
    .line 219
    const-string v1, "gclid"

    .line 220
    .line 221
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    if-nez v0, :cond_2

    .line 230
    .line 231
    new-instance v2, LRe/i4;

    .line 232
    .line 233
    const-string v7, "auto"

    .line 234
    .line 235
    const-string v6, "_lgclid"

    .line 236
    .line 237
    iget-wide v3, p1, LRe/G;->d:J

    .line 238
    .line 239
    invoke-direct/range {v2 .. v7}, LRe/i4;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0, v2, p2}, LRe/c4;->u(LRe/i4;LRe/k4;)V

    .line 243
    .line 244
    .line 245
    :cond_2
    invoke-virtual {p0, p1, p2}, LRe/c4;->q(LRe/G;LRe/k4;)V

    .line 246
    .line 247
    .line 248
    return-void

    .line 249
    :goto_2
    if-eqz v4, :cond_3

    .line 250
    .line 251
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 252
    .line 253
    .line 254
    :cond_3
    throw p0
.end method

.method public final P(LRe/P;)V
    .locals 12

    .line 1
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, LRe/P;->j()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, LRe/P;->d()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p1}, LRe/P;->f()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const/16 v3, 0xcc

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    const/4 v5, 0x0

    .line 39
    const/4 v6, 0x0

    .line 40
    move-object v1, p0

    .line 41
    invoke-virtual/range {v1 .. v6}, LRe/c4;->y(Ljava/lang/String;ILjava/io/IOException;[BLjava/util/Map;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    move-object v1, p0

    .line 46
    invoke-virtual {p1}, LRe/P;->f()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-string v2, "Fetching remote configuration"

    .line 58
    .line 59
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 60
    .line 61
    invoke-virtual {v0, p0, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, v1, LRe/c4;->a:LRe/G0;

    .line 65
    .line 66
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, p0}, LRe/G0;->z(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/t1;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, LRe/u1;->g()V

    .line 77
    .line 78
    .line 79
    iget-object v3, v0, LRe/G0;->y:LF/a;

    .line 80
    .line 81
    invoke-virtual {v3, p0}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    check-cast v3, Ljava/lang/String;

    .line 86
    .line 87
    const/4 v4, 0x0

    .line 88
    if-eqz v2, :cond_4

    .line 89
    .line 90
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-nez v2, :cond_1

    .line 95
    .line 96
    new-instance v2, LF/a;

    .line 97
    .line 98
    invoke-direct {v2}, LF/a;-><init>()V

    .line 99
    .line 100
    .line 101
    const-string v5, "If-Modified-Since"

    .line 102
    .line 103
    invoke-virtual {v2, v5, v3}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_1
    move-object v2, v4

    .line 108
    :goto_0
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0}, LRe/u1;->g()V

    .line 112
    .line 113
    .line 114
    iget-object v0, v0, LRe/G0;->H:LF/a;

    .line 115
    .line 116
    invoke-virtual {v0, p0}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    check-cast p0, Ljava/lang/String;

    .line 121
    .line 122
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-nez v0, :cond_3

    .line 127
    .line 128
    if-nez v2, :cond_2

    .line 129
    .line 130
    new-instance v2, LF/a;

    .line 131
    .line 132
    invoke-direct {v2}, LF/a;-><init>()V

    .line 133
    .line 134
    .line 135
    :cond_2
    const-string v0, "If-None-Match"

    .line 136
    .line 137
    invoke-interface {v2, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    :cond_3
    move-object v10, v2

    .line 141
    goto :goto_1

    .line 142
    :cond_4
    move-object v10, v4

    .line 143
    :goto_1
    const/4 p0, 0x1

    .line 144
    iput-boolean p0, v1, LRe/c4;->V:Z

    .line 145
    .line 146
    iget-object v6, v1, LRe/c4;->b:LRe/p0;

    .line 147
    .line 148
    invoke-static {v6}, LRe/c4;->t(LRe/Y3;)V

    .line 149
    .line 150
    .line 151
    new-instance v11, LE1/S;

    .line 152
    .line 153
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 154
    .line 155
    .line 156
    iput-object v1, v11, LE1/S;->a:Ljava/lang/Object;

    .line 157
    .line 158
    invoke-virtual {v6}, LRe/u1;->g()V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v6}, LRe/Y3;->m()V

    .line 162
    .line 163
    .line 164
    new-instance p0, Landroid/net/Uri$Builder;

    .line 165
    .line 166
    invoke-direct {p0}, Landroid/net/Uri$Builder;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p1}, LRe/P;->j()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    if-eqz v1, :cond_5

    .line 178
    .line 179
    invoke-virtual {p1}, LRe/P;->d()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    :cond_5
    sget-object v1, LRe/I;->f:LRe/S;

    .line 184
    .line 185
    invoke-virtual {v1, v4}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    check-cast v1, Ljava/lang/String;

    .line 190
    .line 191
    invoke-virtual {p0, v1}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    sget-object v2, LRe/I;->g:LRe/S;

    .line 196
    .line 197
    invoke-virtual {v2, v4}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    check-cast v2, Ljava/lang/String;

    .line 202
    .line 203
    invoke-virtual {v1, v2}, Landroid/net/Uri$Builder;->encodedAuthority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    new-instance v2, Ljava/lang/StringBuilder;

    .line 208
    .line 209
    const-string v3, "config/app/"

    .line 210
    .line 211
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-virtual {v1, v0}, Landroid/net/Uri$Builder;->path(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    const-string v1, "platform"

    .line 226
    .line 227
    const-string v2, "android"

    .line 228
    .line 229
    invoke-virtual {v0, v1, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    const-string v1, "gmp_version"

    .line 234
    .line 235
    const-string v2, "118003"

    .line 236
    .line 237
    invoke-virtual {v0, v1, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    const-string v1, "runtime_version"

    .line 242
    .line 243
    const-string v2, "0"

    .line 244
    .line 245
    invoke-virtual {v0, v1, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 246
    .line 247
    .line 248
    invoke-virtual {p0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    :try_start_0
    new-instance v0, Ljava/net/URI;

    .line 257
    .line 258
    invoke-direct {v0, p0}, Ljava/net/URI;-><init>(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v0}, Ljava/net/URI;->toURL()Ljava/net/URL;

    .line 262
    .line 263
    .line 264
    move-result-object v8

    .line 265
    invoke-virtual {v6}, LRe/u1;->k()LRe/O0;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    new-instance v5, LRe/t0;

    .line 270
    .line 271
    invoke-virtual {p1}, LRe/P;->f()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v7

    .line 275
    const/4 v9, 0x0

    .line 276
    invoke-direct/range {v5 .. v11}, LRe/t0;-><init>(LRe/p0;Ljava/lang/String;Ljava/net/URL;[BLjava/util/Map;LRe/s0;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v0, v5}, LRe/O0;->p(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_0

    .line 280
    .line 281
    .line 282
    return-void

    .line 283
    :catch_0
    invoke-virtual {v6}, LRe/u1;->j()LRe/m0;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    invoke-virtual {p1}, LRe/P;->f()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object p1

    .line 291
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 292
    .line 293
    .line 294
    move-result-object p1

    .line 295
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 296
    .line 297
    const-string v1, "Failed to parse config URL. Not fetching. appId"

    .line 298
    .line 299
    invoke-virtual {v0, v1, p1, p0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    return-void
.end method

.method public final Q(LRe/P;Lcom/google/android/gms/internal/measurement/O1$a;)V
    .locals 11

    .line 1
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, LRe/c4;->j0()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/google/android/gms/internal/measurement/E1;->D()Lcom/google/android/gms/internal/measurement/E1$a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p1, LRe/P;->a:LRe/R0;

    .line 16
    .line 17
    iget-object v2, v1, LRe/R0;->k:LRe/O0;

    .line 18
    .line 19
    invoke-static {v2}, LRe/R0;->h(LRe/x1;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, LRe/O0;->g()V

    .line 23
    .line 24
    .line 25
    iget-object v2, p1, LRe/P;->I:[B

    .line 26
    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    :try_start_0
    invoke-static {v0, v2}, LRe/j4;->y(Lcom/google/android/gms/internal/measurement/t3$b;[B)Lcom/google/android/gms/internal/measurement/t3$b;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Lcom/google/android/gms/internal/measurement/E1$a;
    :try_end_0
    .catch Lcom/google/android/gms/internal/measurement/B3; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    move-object v0, v2

    .line 36
    goto :goto_0

    .line 37
    :catch_0
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {p1}, LRe/P;->f()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-static {v3}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    iget-object v2, v2, LRe/m0;->j:LRe/o0;

    .line 50
    .line 51
    const-string v4, "Failed to parse locally stored ad campaign info. appId"

    .line 52
    .line 53
    invoke-virtual {v2, v3, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    :goto_0
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/O1$a;->v()Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    :cond_1
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_f

    .line 69
    .line 70
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    check-cast v3, Lcom/google/android/gms/internal/measurement/J1;

    .line 75
    .line 76
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/J1;->I()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    const-string v5, "_cmp"

    .line 81
    .line 82
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-eqz v4, :cond_1

    .line 87
    .line 88
    const-string v4, "gclid"

    .line 89
    .line 90
    invoke-static {v3, v4}, LRe/j4;->R(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Ljava/io/Serializable;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    const-string v5, ""

    .line 95
    .line 96
    if-nez v4, :cond_2

    .line 97
    .line 98
    move-object v4, v5

    .line 99
    :cond_2
    check-cast v4, Ljava/lang/String;

    .line 100
    .line 101
    const-string v6, "gbraid"

    .line 102
    .line 103
    invoke-static {v3, v6}, LRe/j4;->R(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Ljava/io/Serializable;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    if-nez v6, :cond_3

    .line 108
    .line 109
    move-object v6, v5

    .line 110
    :cond_3
    check-cast v6, Ljava/lang/String;

    .line 111
    .line 112
    const-string v7, "gad_source"

    .line 113
    .line 114
    invoke-static {v3, v7}, LRe/j4;->R(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Ljava/io/Serializable;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    if-nez v7, :cond_4

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_4
    move-object v5, v7

    .line 122
    :goto_2
    check-cast v5, Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 125
    .line 126
    .line 127
    move-result v7

    .line 128
    if-eqz v7, :cond_5

    .line 129
    .line 130
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 131
    .line 132
    .line 133
    move-result v7

    .line 134
    if-nez v7, :cond_1

    .line 135
    .line 136
    :cond_5
    const-wide/16 v7, 0x0

    .line 137
    .line 138
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 139
    .line 140
    .line 141
    move-result-object v9

    .line 142
    const-string v10, "click_timestamp"

    .line 143
    .line 144
    invoke-static {v3, v10}, LRe/j4;->R(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Ljava/io/Serializable;

    .line 145
    .line 146
    .line 147
    move-result-object v10

    .line 148
    if-nez v10, :cond_6

    .line 149
    .line 150
    goto :goto_3

    .line 151
    :cond_6
    move-object v9, v10

    .line 152
    :goto_3
    check-cast v9, Ljava/lang/Long;

    .line 153
    .line 154
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 155
    .line 156
    .line 157
    move-result-wide v9

    .line 158
    cmp-long v7, v9, v7

    .line 159
    .line 160
    if-gtz v7, :cond_7

    .line 161
    .line 162
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/J1;->F()J

    .line 163
    .line 164
    .line 165
    move-result-wide v9

    .line 166
    :cond_7
    const-string v7, "_cis"

    .line 167
    .line 168
    invoke-static {v3, v7}, LRe/j4;->R(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Ljava/io/Serializable;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    const-string v7, "referrer API v2"

    .line 173
    .line 174
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    if-eqz v3, :cond_b

    .line 179
    .line 180
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 181
    .line 182
    check-cast v3, Lcom/google/android/gms/internal/measurement/E1;

    .line 183
    .line 184
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/E1;->x()J

    .line 185
    .line 186
    .line 187
    move-result-wide v7

    .line 188
    cmp-long v3, v9, v7

    .line 189
    .line 190
    if-lez v3, :cond_1

    .line 191
    .line 192
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    if-eqz v3, :cond_8

    .line 197
    .line 198
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 199
    .line 200
    .line 201
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 202
    .line 203
    check-cast v3, Lcom/google/android/gms/internal/measurement/E1;

    .line 204
    .line 205
    invoke-static {v3}, Lcom/google/android/gms/internal/measurement/E1;->L(Lcom/google/android/gms/internal/measurement/E1;)V

    .line 206
    .line 207
    .line 208
    goto :goto_4

    .line 209
    :cond_8
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 210
    .line 211
    .line 212
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 213
    .line 214
    check-cast v3, Lcom/google/android/gms/internal/measurement/E1;

    .line 215
    .line 216
    invoke-static {v3, v4}, Lcom/google/android/gms/internal/measurement/E1;->M(Lcom/google/android/gms/internal/measurement/E1;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    :goto_4
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 220
    .line 221
    .line 222
    move-result v3

    .line 223
    if-eqz v3, :cond_9

    .line 224
    .line 225
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 226
    .line 227
    .line 228
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 229
    .line 230
    check-cast v3, Lcom/google/android/gms/internal/measurement/E1;

    .line 231
    .line 232
    invoke-static {v3}, Lcom/google/android/gms/internal/measurement/E1;->I(Lcom/google/android/gms/internal/measurement/E1;)V

    .line 233
    .line 234
    .line 235
    goto :goto_5

    .line 236
    :cond_9
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 237
    .line 238
    .line 239
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 240
    .line 241
    check-cast v3, Lcom/google/android/gms/internal/measurement/E1;

    .line 242
    .line 243
    invoke-static {v3, v6}, Lcom/google/android/gms/internal/measurement/E1;->J(Lcom/google/android/gms/internal/measurement/E1;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    :goto_5
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 247
    .line 248
    .line 249
    move-result v3

    .line 250
    if-eqz v3, :cond_a

    .line 251
    .line 252
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 253
    .line 254
    .line 255
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 256
    .line 257
    check-cast v3, Lcom/google/android/gms/internal/measurement/E1;

    .line 258
    .line 259
    invoke-static {v3}, Lcom/google/android/gms/internal/measurement/E1;->F(Lcom/google/android/gms/internal/measurement/E1;)V

    .line 260
    .line 261
    .line 262
    goto :goto_6

    .line 263
    :cond_a
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 264
    .line 265
    .line 266
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 267
    .line 268
    check-cast v3, Lcom/google/android/gms/internal/measurement/E1;

    .line 269
    .line 270
    invoke-static {v3, v5}, Lcom/google/android/gms/internal/measurement/E1;->G(Lcom/google/android/gms/internal/measurement/E1;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    :goto_6
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 274
    .line 275
    .line 276
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 277
    .line 278
    check-cast v3, Lcom/google/android/gms/internal/measurement/E1;

    .line 279
    .line 280
    invoke-static {v3, v9, v10}, Lcom/google/android/gms/internal/measurement/E1;->z(Lcom/google/android/gms/internal/measurement/E1;J)V

    .line 281
    .line 282
    .line 283
    goto/16 :goto_1

    .line 284
    .line 285
    :cond_b
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 286
    .line 287
    check-cast v3, Lcom/google/android/gms/internal/measurement/E1;

    .line 288
    .line 289
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/E1;->t()J

    .line 290
    .line 291
    .line 292
    move-result-wide v7

    .line 293
    cmp-long v3, v9, v7

    .line 294
    .line 295
    if-lez v3, :cond_1

    .line 296
    .line 297
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 298
    .line 299
    .line 300
    move-result v3

    .line 301
    if-eqz v3, :cond_c

    .line 302
    .line 303
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 304
    .line 305
    .line 306
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 307
    .line 308
    check-cast v3, Lcom/google/android/gms/internal/measurement/E1;

    .line 309
    .line 310
    invoke-static {v3}, Lcom/google/android/gms/internal/measurement/E1;->B(Lcom/google/android/gms/internal/measurement/E1;)V

    .line 311
    .line 312
    .line 313
    goto :goto_7

    .line 314
    :cond_c
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 315
    .line 316
    .line 317
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 318
    .line 319
    check-cast v3, Lcom/google/android/gms/internal/measurement/E1;

    .line 320
    .line 321
    invoke-static {v3, v4}, Lcom/google/android/gms/internal/measurement/E1;->C(Lcom/google/android/gms/internal/measurement/E1;Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    :goto_7
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 325
    .line 326
    .line 327
    move-result v3

    .line 328
    if-eqz v3, :cond_d

    .line 329
    .line 330
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 331
    .line 332
    .line 333
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 334
    .line 335
    check-cast v3, Lcom/google/android/gms/internal/measurement/E1;

    .line 336
    .line 337
    invoke-static {v3}, Lcom/google/android/gms/internal/measurement/E1;->y(Lcom/google/android/gms/internal/measurement/E1;)V

    .line 338
    .line 339
    .line 340
    goto :goto_8

    .line 341
    :cond_d
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 342
    .line 343
    .line 344
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 345
    .line 346
    check-cast v3, Lcom/google/android/gms/internal/measurement/E1;

    .line 347
    .line 348
    invoke-static {v3, v6}, Lcom/google/android/gms/internal/measurement/E1;->A(Lcom/google/android/gms/internal/measurement/E1;Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    :goto_8
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 352
    .line 353
    .line 354
    move-result v3

    .line 355
    if-eqz v3, :cond_e

    .line 356
    .line 357
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 358
    .line 359
    .line 360
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 361
    .line 362
    check-cast v3, Lcom/google/android/gms/internal/measurement/E1;

    .line 363
    .line 364
    invoke-static {v3}, Lcom/google/android/gms/internal/measurement/E1;->u(Lcom/google/android/gms/internal/measurement/E1;)V

    .line 365
    .line 366
    .line 367
    goto :goto_9

    .line 368
    :cond_e
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 369
    .line 370
    .line 371
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 372
    .line 373
    check-cast v3, Lcom/google/android/gms/internal/measurement/E1;

    .line 374
    .line 375
    invoke-static {v3, v5}, Lcom/google/android/gms/internal/measurement/E1;->w(Lcom/google/android/gms/internal/measurement/E1;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    :goto_9
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 379
    .line 380
    .line 381
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 382
    .line 383
    check-cast v3, Lcom/google/android/gms/internal/measurement/E1;

    .line 384
    .line 385
    invoke-static {v3, v9, v10}, Lcom/google/android/gms/internal/measurement/E1;->v(Lcom/google/android/gms/internal/measurement/E1;J)V

    .line 386
    .line 387
    .line 388
    goto/16 :goto_1

    .line 389
    .line 390
    :cond_f
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 391
    .line 392
    .line 393
    move-result-object v2

    .line 394
    check-cast v2, Lcom/google/android/gms/internal/measurement/E1;

    .line 395
    .line 396
    invoke-static {}, Lcom/google/android/gms/internal/measurement/E1;->H()Lcom/google/android/gms/internal/measurement/E1;

    .line 397
    .line 398
    .line 399
    move-result-object v3

    .line 400
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/measurement/t3;->equals(Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v2

    .line 404
    if-nez v2, :cond_10

    .line 405
    .line 406
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 407
    .line 408
    .line 409
    move-result-object v2

    .line 410
    check-cast v2, Lcom/google/android/gms/internal/measurement/E1;

    .line 411
    .line 412
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 413
    .line 414
    .line 415
    iget-object p2, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 416
    .line 417
    check-cast p2, Lcom/google/android/gms/internal/measurement/O1;

    .line 418
    .line 419
    invoke-static {p2, v2}, Lcom/google/android/gms/internal/measurement/O1;->A(Lcom/google/android/gms/internal/measurement/O1;Lcom/google/android/gms/internal/measurement/E1;)V

    .line 420
    .line 421
    .line 422
    :cond_10
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 423
    .line 424
    .line 425
    move-result-object p2

    .line 426
    check-cast p2, Lcom/google/android/gms/internal/measurement/E1;

    .line 427
    .line 428
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    .line 429
    .line 430
    .line 431
    move-result-object p2

    .line 432
    iget-object v0, v1, LRe/R0;->k:LRe/O0;

    .line 433
    .line 434
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 438
    .line 439
    .line 440
    iget-boolean v0, p1, LRe/P;->R:Z

    .line 441
    .line 442
    iget-object v1, p1, LRe/P;->I:[B

    .line 443
    .line 444
    const/4 v2, 0x0

    .line 445
    if-eq v1, p2, :cond_11

    .line 446
    .line 447
    const/4 v1, 0x1

    .line 448
    goto :goto_a

    .line 449
    :cond_11
    move v1, v2

    .line 450
    :goto_a
    or-int/2addr v0, v1

    .line 451
    iput-boolean v0, p1, LRe/P;->R:Z

    .line 452
    .line 453
    iput-object p2, p1, LRe/P;->I:[B

    .line 454
    .line 455
    invoke-virtual {p1}, LRe/P;->m()Z

    .line 456
    .line 457
    .line 458
    move-result p2

    .line 459
    if-eqz p2, :cond_12

    .line 460
    .line 461
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 462
    .line 463
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 464
    .line 465
    .line 466
    invoke-virtual {p0, p1, v2}, LRe/o;->D(LRe/P;Z)V

    .line 467
    .line 468
    .line 469
    :cond_12
    return-void
.end method

.method public final R(JLjava/lang/String;)Z
    .locals 46

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, "1"

    .line 4
    .line 5
    const-string v3, "_ai"

    .line 6
    .line 7
    const-string v4, "purchase"

    .line 8
    .line 9
    const-string v5, "items"

    .line 10
    .line 11
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, LRe/o;->v0()V

    .line 16
    .line 17
    .line 18
    :try_start_0
    new-instance v6, LRe/c4$b;

    .line 19
    .line 20
    invoke-direct {v6, v1}, LRe/c4$b;-><init>(LRe/c4;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 24
    .line 25
    .line 26
    move-result-object v7

    .line 27
    iget-wide v8, v1, LRe/c4;->c0:J

    .line 28
    .line 29
    invoke-virtual {v7}, LRe/u1;->g()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v7}, LRe/Y3;->m()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 33
    .line 34
    .line 35
    const/4 v11, 0x1

    .line 36
    const-wide/16 v13, -0x1

    .line 37
    .line 38
    const/4 v15, 0x0

    .line 39
    :try_start_1
    invoke-virtual {v7}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static/range {p3 .. p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result v16
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_9
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    const-string v17, ""

    .line 48
    .line 49
    if-eqz v16, :cond_3

    .line 50
    .line 51
    cmp-long v16, v8, v13

    .line 52
    .line 53
    if-eqz v16, :cond_0

    .line 54
    .line 55
    move-wide/from16 v25, v13

    .line 56
    .line 57
    :try_start_2
    invoke-static {v8, v9}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v13

    .line 61
    invoke-static/range {p1 .. p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v14

    .line 65
    filled-new-array {v13, v14}, [Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v13

    .line 69
    goto :goto_1

    .line 70
    :catchall_0
    move-exception v0

    .line 71
    const/4 v10, 0x0

    .line 72
    goto/16 :goto_4c

    .line 73
    .line 74
    :catch_0
    move-exception v0

    .line 75
    move-object/from16 v12, p3

    .line 76
    .line 77
    :goto_0
    const/4 v10, 0x0

    .line 78
    goto/16 :goto_8

    .line 79
    .line 80
    :cond_0
    move-wide/from16 v25, v13

    .line 81
    .line 82
    invoke-static/range {p1 .. p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v13

    .line 86
    filled-new-array {v13}, [Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v13

    .line 90
    :goto_1
    if-eqz v16, :cond_1

    .line 91
    .line 92
    const-string v17, "rowid <= ? and "

    .line 93
    .line 94
    :cond_1
    move-object/from16 v14, v17

    .line 95
    .line 96
    new-instance v10, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    const-string v12, "select app_id, metadata_fingerprint from raw_events where "

    .line 99
    .line 100
    invoke-direct {v10, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v12, "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;"

    .line 107
    .line 108
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v10

    .line 115
    invoke-virtual {v0, v10, v13}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 116
    .line 117
    .line 118
    move-result-object v10
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 119
    :try_start_3
    invoke-interface {v10}, Landroid/database/Cursor;->moveToFirst()Z

    .line 120
    .line 121
    .line 122
    move-result v12
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 123
    if-nez v12, :cond_2

    .line 124
    .line 125
    :try_start_4
    invoke-interface {v10}, Landroid/database/Cursor;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 126
    .line 127
    .line 128
    goto/16 :goto_9

    .line 129
    .line 130
    :catchall_1
    move-exception v0

    .line 131
    goto/16 :goto_4d

    .line 132
    .line 133
    :cond_2
    :try_start_5
    invoke-interface {v10, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v12
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 137
    :try_start_6
    invoke-interface {v10, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v13

    .line 141
    invoke-interface {v10}, Landroid/database/Cursor;->close()V
    :try_end_6
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 142
    .line 143
    .line 144
    goto :goto_5

    .line 145
    :catchall_2
    move-exception v0

    .line 146
    goto/16 :goto_4c

    .line 147
    .line 148
    :catch_1
    move-exception v0

    .line 149
    goto/16 :goto_8

    .line 150
    .line 151
    :catch_2
    move-exception v0

    .line 152
    move-object/from16 v12, p3

    .line 153
    .line 154
    goto/16 :goto_8

    .line 155
    .line 156
    :cond_3
    move-wide/from16 v25, v13

    .line 157
    .line 158
    cmp-long v10, v8, v25

    .line 159
    .line 160
    if-eqz v10, :cond_4

    .line 161
    .line 162
    :try_start_7
    invoke-static {v8, v9}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v12
    :try_end_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_7 .. :try_end_7} :catch_4
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 166
    move-object/from16 v13, p3

    .line 167
    .line 168
    :try_start_8
    filled-new-array {v13, v12}, [Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v12

    .line 172
    goto :goto_4

    .line 173
    :catch_3
    move-exception v0

    .line 174
    :goto_2
    move-object v12, v13

    .line 175
    goto :goto_0

    .line 176
    :catch_4
    move-exception v0

    .line 177
    :goto_3
    move-object/from16 v13, p3

    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_4
    move-object/from16 v13, p3

    .line 181
    .line 182
    filled-new-array {v13}, [Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v12

    .line 186
    :goto_4
    if-eqz v10, :cond_5

    .line 187
    .line 188
    const-string v17, " and rowid <= ?"

    .line 189
    .line 190
    :cond_5
    move-object/from16 v10, v17

    .line 191
    .line 192
    new-instance v14, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    const-string v11, "select metadata_fingerprint from raw_events where app_id = ?"

    .line 195
    .line 196
    invoke-direct {v14, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    const-string v10, " order by rowid limit 1;"

    .line 203
    .line 204
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v10

    .line 211
    invoke-virtual {v0, v10, v12}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 212
    .line 213
    .line 214
    move-result-object v10
    :try_end_8
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_8 .. :try_end_8} :catch_3
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 215
    :try_start_9
    invoke-interface {v10}, Landroid/database/Cursor;->moveToFirst()Z

    .line 216
    .line 217
    .line 218
    move-result v11
    :try_end_9
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_9 .. :try_end_9} :catch_8
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 219
    if-nez v11, :cond_6

    .line 220
    .line 221
    :try_start_a
    invoke-interface {v10}, Landroid/database/Cursor;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 222
    .line 223
    .line 224
    goto/16 :goto_9

    .line 225
    .line 226
    :cond_6
    :try_start_b
    invoke-interface {v10, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v11

    .line 230
    invoke-interface {v10}, Landroid/database/Cursor;->close()V
    :try_end_b
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_b .. :try_end_b} :catch_8
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 231
    .line 232
    .line 233
    move-object v12, v13

    .line 234
    move-object v13, v11

    .line 235
    :goto_5
    :try_start_c
    const-string v17, "raw_events_metadata"

    .line 236
    .line 237
    const-string v11, "metadata"

    .line 238
    .line 239
    filled-new-array {v11}, [Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v18

    .line 243
    const-string v19, "app_id = ? and metadata_fingerprint = ?"

    .line 244
    .line 245
    filled-new-array {v12, v13}, [Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v20

    .line 249
    const-string v23, "rowid"

    .line 250
    .line 251
    const-string v24, "2"

    .line 252
    .line 253
    const/16 v21, 0x0

    .line 254
    .line 255
    const/16 v22, 0x0

    .line 256
    .line 257
    move-object/from16 v16, v0

    .line 258
    .line 259
    invoke-virtual/range {v16 .. v24}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 260
    .line 261
    .line 262
    move-result-object v10

    .line 263
    invoke-interface {v10}, Landroid/database/Cursor;->moveToFirst()Z

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    if-nez v0, :cond_7

    .line 268
    .line 269
    invoke-virtual {v7}, LRe/u1;->j()LRe/m0;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    invoke-virtual {v0}, LRe/m0;->s()LRe/o0;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    const-string v8, "Raw event metadata record is missing. appId"

    .line 278
    .line 279
    invoke-static {v12}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 280
    .line 281
    .line 282
    move-result-object v9

    .line 283
    invoke-virtual {v0, v9, v8}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_c
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_c .. :try_end_c} :catch_1
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    .line 284
    .line 285
    .line 286
    :try_start_d
    invoke-interface {v10}, Landroid/database/Cursor;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    .line 287
    .line 288
    .line 289
    goto/16 :goto_9

    .line 290
    .line 291
    :cond_7
    :try_start_e
    invoke-interface {v10, v15}, Landroid/database/Cursor;->getBlob(I)[B

    .line 292
    .line 293
    .line 294
    move-result-object v0
    :try_end_e
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_e .. :try_end_e} :catch_1
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    .line 295
    :try_start_f
    invoke-static {}, Lcom/google/android/gms/internal/measurement/O1;->p2()Lcom/google/android/gms/internal/measurement/O1$a;

    .line 296
    .line 297
    .line 298
    move-result-object v11

    .line 299
    invoke-static {v11, v0}, LRe/j4;->y(Lcom/google/android/gms/internal/measurement/t3$b;[B)Lcom/google/android/gms/internal/measurement/t3$b;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1$a;

    .line 304
    .line 305
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;
    :try_end_f
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_f .. :try_end_f} :catch_1
    .catchall {:try_start_f .. :try_end_f} :catchall_2

    .line 310
    .line 311
    :try_start_10
    invoke-interface {v10}, Landroid/database/Cursor;->moveToNext()Z

    .line 312
    .line 313
    .line 314
    move-result v11

    .line 315
    if-eqz v11, :cond_8

    .line 316
    .line 317
    invoke-virtual {v7}, LRe/u1;->j()LRe/m0;

    .line 318
    .line 319
    .line 320
    move-result-object v11

    .line 321
    invoke-virtual {v11}, LRe/m0;->u()LRe/o0;

    .line 322
    .line 323
    .line 324
    move-result-object v11

    .line 325
    const-string v14, "Get multiple raw event metadata records, expected one. appId"

    .line 326
    .line 327
    invoke-static {v12}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 328
    .line 329
    .line 330
    move-result-object v15

    .line 331
    invoke-virtual {v11, v15, v14}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    :cond_8
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v6, v0}, LRe/c4$b;->a(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 338
    .line 339
    .line 340
    cmp-long v0, v8, v25

    .line 341
    .line 342
    if-eqz v0, :cond_9

    .line 343
    .line 344
    const-string v0, "app_id = ? and metadata_fingerprint = ? and rowid <= ?"

    .line 345
    .line 346
    invoke-static {v8, v9}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v8

    .line 350
    filled-new-array {v12, v13, v8}, [Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v8

    .line 354
    :goto_6
    move-object/from16 v19, v0

    .line 355
    .line 356
    move-object/from16 v20, v8

    .line 357
    .line 358
    goto :goto_7

    .line 359
    :cond_9
    const-string v0, "app_id = ? and metadata_fingerprint = ?"

    .line 360
    .line 361
    filled-new-array {v12, v13}, [Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v8

    .line 365
    goto :goto_6

    .line 366
    :goto_7
    const-string v17, "raw_events"

    .line 367
    .line 368
    const-string v0, "rowid"

    .line 369
    .line 370
    const-string v8, "name"

    .line 371
    .line 372
    const-string v9, "timestamp"

    .line 373
    .line 374
    const-string v11, "data"

    .line 375
    .line 376
    filled-new-array {v0, v8, v9, v11}, [Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v18

    .line 380
    const-string v23, "rowid"

    .line 381
    .line 382
    const/16 v21, 0x0

    .line 383
    .line 384
    const/16 v22, 0x0

    .line 385
    .line 386
    const/16 v24, 0x0

    .line 387
    .line 388
    invoke-virtual/range {v16 .. v24}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 389
    .line 390
    .line 391
    move-result-object v8
    :try_end_10
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_10 .. :try_end_10} :catch_1
    .catchall {:try_start_10 .. :try_end_10} :catchall_2

    .line 392
    :try_start_11
    invoke-interface {v8}, Landroid/database/Cursor;->moveToFirst()Z

    .line 393
    .line 394
    .line 395
    move-result v0

    .line 396
    if-nez v0, :cond_a

    .line 397
    .line 398
    invoke-virtual {v7}, LRe/u1;->j()LRe/m0;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    invoke-virtual {v0}, LRe/m0;->u()LRe/o0;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    const-string v9, "Raw event data disappeared while in transaction. appId"

    .line 407
    .line 408
    invoke-static {v12}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 409
    .line 410
    .line 411
    move-result-object v10

    .line 412
    invoke-virtual {v0, v10, v9}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_11
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_11 .. :try_end_11} :catch_5
    .catchall {:try_start_11 .. :try_end_11} :catchall_3

    .line 413
    .line 414
    .line 415
    :try_start_12
    invoke-interface {v8}, Landroid/database/Cursor;->close()V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    .line 416
    .line 417
    .line 418
    goto/16 :goto_9

    .line 419
    .line 420
    :catchall_3
    move-exception v0

    .line 421
    move-object v10, v8

    .line 422
    goto/16 :goto_4c

    .line 423
    .line 424
    :catch_5
    move-exception v0

    .line 425
    move-object v10, v8

    .line 426
    goto/16 :goto_8

    .line 427
    .line 428
    :cond_a
    const/4 v9, 0x0

    .line 429
    :try_start_13
    invoke-interface {v8, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 430
    .line 431
    .line 432
    move-result-wide v10

    .line 433
    const/4 v9, 0x3

    .line 434
    invoke-interface {v8, v9}, Landroid/database/Cursor;->getBlob(I)[B

    .line 435
    .line 436
    .line 437
    move-result-object v0
    :try_end_13
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_13 .. :try_end_13} :catch_5
    .catchall {:try_start_13 .. :try_end_13} :catchall_3

    .line 438
    :try_start_14
    invoke-static {}, Lcom/google/android/gms/internal/measurement/J1;->G()Lcom/google/android/gms/internal/measurement/J1$a;

    .line 439
    .line 440
    .line 441
    move-result-object v9

    .line 442
    invoke-static {v9, v0}, LRe/j4;->y(Lcom/google/android/gms/internal/measurement/t3$b;[B)Lcom/google/android/gms/internal/measurement/t3$b;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    check-cast v0, Lcom/google/android/gms/internal/measurement/J1$a;
    :try_end_14
    .catch Ljava/io/IOException; {:try_start_14 .. :try_end_14} :catch_6
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_14 .. :try_end_14} :catch_5
    .catchall {:try_start_14 .. :try_end_14} :catchall_3

    .line 447
    .line 448
    const/4 v9, 0x1

    .line 449
    :try_start_15
    invoke-interface {v8, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v13

    .line 453
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 454
    .line 455
    .line 456
    iget-object v9, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 457
    .line 458
    check-cast v9, Lcom/google/android/gms/internal/measurement/J1;

    .line 459
    .line 460
    invoke-static {v9, v13}, Lcom/google/android/gms/internal/measurement/J1;->B(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)V

    .line 461
    .line 462
    .line 463
    const/4 v9, 0x2

    .line 464
    invoke-interface {v8, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 465
    .line 466
    .line 467
    move-result-wide v13

    .line 468
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 469
    .line 470
    .line 471
    iget-object v9, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 472
    .line 473
    check-cast v9, Lcom/google/android/gms/internal/measurement/J1;

    .line 474
    .line 475
    invoke-static {v13, v14, v9}, Lcom/google/android/gms/internal/measurement/J1;->D(JLcom/google/android/gms/internal/measurement/J1;)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 479
    .line 480
    .line 481
    move-result-object v0

    .line 482
    check-cast v0, Lcom/google/android/gms/internal/measurement/J1;

    .line 483
    .line 484
    invoke-virtual {v6, v10, v11, v0}, LRe/c4$b;->b(JLcom/google/android/gms/internal/measurement/J1;)Z

    .line 485
    .line 486
    .line 487
    move-result v0
    :try_end_15
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_15 .. :try_end_15} :catch_5
    .catchall {:try_start_15 .. :try_end_15} :catchall_3

    .line 488
    if-nez v0, :cond_b

    .line 489
    .line 490
    :try_start_16
    invoke-interface {v8}, Landroid/database/Cursor;->close()V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_1

    .line 491
    .line 492
    .line 493
    goto :goto_9

    .line 494
    :catch_6
    move-exception v0

    .line 495
    :try_start_17
    invoke-virtual {v7}, LRe/u1;->j()LRe/m0;

    .line 496
    .line 497
    .line 498
    move-result-object v9

    .line 499
    invoke-virtual {v9}, LRe/m0;->s()LRe/o0;

    .line 500
    .line 501
    .line 502
    move-result-object v9

    .line 503
    const-string v10, "Data loss. Failed to merge raw event. appId"

    .line 504
    .line 505
    invoke-static {v12}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 506
    .line 507
    .line 508
    move-result-object v11

    .line 509
    invoke-virtual {v9, v10, v11, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 510
    .line 511
    .line 512
    :cond_b
    invoke-interface {v8}, Landroid/database/Cursor;->moveToNext()Z

    .line 513
    .line 514
    .line 515
    move-result v0
    :try_end_17
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_17 .. :try_end_17} :catch_5
    .catchall {:try_start_17 .. :try_end_17} :catchall_3

    .line 516
    if-nez v0, :cond_a

    .line 517
    .line 518
    :try_start_18
    invoke-interface {v8}, Landroid/database/Cursor;->close()V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_1

    .line 519
    .line 520
    .line 521
    goto :goto_9

    .line 522
    :catch_7
    move-exception v0

    .line 523
    :try_start_19
    invoke-virtual {v7}, LRe/u1;->j()LRe/m0;

    .line 524
    .line 525
    .line 526
    move-result-object v8

    .line 527
    invoke-virtual {v8}, LRe/m0;->s()LRe/o0;

    .line 528
    .line 529
    .line 530
    move-result-object v8

    .line 531
    const-string v9, "Data loss. Failed to merge raw event metadata. appId"

    .line 532
    .line 533
    invoke-static {v12}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 534
    .line 535
    .line 536
    move-result-object v11

    .line 537
    invoke-virtual {v8, v9, v11, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_19
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_19 .. :try_end_19} :catch_1
    .catchall {:try_start_19 .. :try_end_19} :catchall_2

    .line 538
    .line 539
    .line 540
    :try_start_1a
    invoke-interface {v10}, Landroid/database/Cursor;->close()V
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_1

    .line 541
    .line 542
    .line 543
    goto :goto_9

    .line 544
    :catch_8
    move-exception v0

    .line 545
    move-object v12, v13

    .line 546
    goto :goto_8

    .line 547
    :catch_9
    move-exception v0

    .line 548
    move-wide/from16 v25, v13

    .line 549
    .line 550
    goto/16 :goto_3

    .line 551
    .line 552
    :goto_8
    :try_start_1b
    invoke-virtual {v7}, LRe/u1;->j()LRe/m0;

    .line 553
    .line 554
    .line 555
    move-result-object v7

    .line 556
    invoke-virtual {v7}, LRe/m0;->s()LRe/o0;

    .line 557
    .line 558
    .line 559
    move-result-object v7

    .line 560
    const-string v8, "Data loss. Error selecting raw event. appId"

    .line 561
    .line 562
    invoke-static {v12}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 563
    .line 564
    .line 565
    move-result-object v9

    .line 566
    invoke-virtual {v7, v8, v9, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_2

    .line 567
    .line 568
    .line 569
    if-eqz v10, :cond_c

    .line 570
    .line 571
    :try_start_1c
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 572
    .line 573
    .line 574
    :cond_c
    :goto_9
    iget-object v0, v6, LRe/c4$b;->c:Ljava/util/ArrayList;

    .line 575
    .line 576
    if-eqz v0, :cond_7b

    .line 577
    .line 578
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 579
    .line 580
    .line 581
    move-result v0

    .line 582
    if-eqz v0, :cond_d

    .line 583
    .line 584
    goto/16 :goto_4b

    .line 585
    .line 586
    :cond_d
    iget-object v0, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 587
    .line 588
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 589
    .line 590
    .line 591
    move-result-object v0

    .line 592
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1$a;

    .line 593
    .line 594
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 595
    .line 596
    .line 597
    iget-object v7, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 598
    .line 599
    check-cast v7, Lcom/google/android/gms/internal/measurement/O1;

    .line 600
    .line 601
    invoke-static {v7}, Lcom/google/android/gms/internal/measurement/O1;->o1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 602
    .line 603
    .line 604
    const/4 v8, 0x0

    .line 605
    const/4 v9, 0x0

    .line 606
    const/4 v10, 0x0

    .line 607
    const/4 v11, 0x0

    .line 608
    const/4 v12, 0x0

    .line 609
    const/4 v13, 0x0

    .line 610
    const/4 v14, -0x1

    .line 611
    const/4 v15, -0x1

    .line 612
    :goto_a
    iget-object v7, v6, LRe/c4$b;->c:Ljava/util/ArrayList;

    .line 613
    .line 614
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 615
    .line 616
    .line 617
    move-result v7
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_1

    .line 618
    move-object/from16 p2, v8

    .line 619
    .line 620
    const-string v8, "_et"

    .line 621
    .line 622
    move-object/from16 p3, v10

    .line 623
    .line 624
    const-string v10, "_fr"

    .line 625
    .line 626
    move/from16 v16, v11

    .line 627
    .line 628
    const-string v11, "_e"

    .line 629
    .line 630
    move/from16 v17, v13

    .line 631
    .line 632
    const-string v13, "_c"

    .line 633
    .line 634
    move-object/from16 v19, v8

    .line 635
    .line 636
    move/from16 v18, v9

    .line 637
    .line 638
    if-ge v12, v7, :cond_3c

    .line 639
    .line 640
    :try_start_1d
    iget-object v7, v6, LRe/c4$b;->c:Ljava/util/ArrayList;

    .line 641
    .line 642
    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v7

    .line 646
    check-cast v7, Lcom/google/android/gms/internal/measurement/J1;

    .line 647
    .line 648
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 649
    .line 650
    .line 651
    move-result-object v7

    .line 652
    check-cast v7, Lcom/google/android/gms/internal/measurement/J1$a;

    .line 653
    .line 654
    invoke-virtual {v1}, LRe/c4;->e0()LRe/G0;

    .line 655
    .line 656
    .line 657
    move-result-object v8

    .line 658
    iget-object v9, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 659
    .line 660
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 661
    .line 662
    .line 663
    move-result-object v9

    .line 664
    move/from16 v22, v12

    .line 665
    .line 666
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 667
    .line 668
    .line 669
    move-result-object v12

    .line 670
    invoke-virtual {v8, v9, v12}, LRe/G0;->C(Ljava/lang/String;Ljava/lang/String;)Z

    .line 671
    .line 672
    .line 673
    move-result v8
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_1

    .line 674
    const-string v9, "_err"

    .line 675
    .line 676
    iget-object v12, v1, LRe/c4;->x:LRe/R0;

    .line 677
    .line 678
    if-eqz v8, :cond_10

    .line 679
    .line 680
    :try_start_1e
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 681
    .line 682
    .line 683
    move-result-object v8

    .line 684
    invoke-virtual {v8}, LRe/m0;->u()LRe/o0;

    .line 685
    .line 686
    .line 687
    move-result-object v8

    .line 688
    const-string v10, "Dropping blocked raw event. appId"

    .line 689
    .line 690
    iget-object v11, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 691
    .line 692
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 693
    .line 694
    .line 695
    move-result-object v11

    .line 696
    invoke-static {v11}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 697
    .line 698
    .line 699
    move-result-object v11

    .line 700
    invoke-virtual {v12}, LRe/R0;->q()LRe/f0;

    .line 701
    .line 702
    .line 703
    move-result-object v12

    .line 704
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 705
    .line 706
    .line 707
    move-result-object v13

    .line 708
    invoke-virtual {v12, v13}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 709
    .line 710
    .line 711
    move-result-object v12

    .line 712
    invoke-virtual {v8, v10, v11, v12}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 713
    .line 714
    .line 715
    invoke-virtual {v1}, LRe/c4;->e0()LRe/G0;

    .line 716
    .line 717
    .line 718
    move-result-object v8

    .line 719
    iget-object v10, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 720
    .line 721
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 722
    .line 723
    .line 724
    move-result-object v10

    .line 725
    const-string v11, "measurement.upload.blacklist_internal"

    .line 726
    .line 727
    invoke-virtual {v8, v10, v11}, LRe/G0;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 728
    .line 729
    .line 730
    move-result-object v8

    .line 731
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 732
    .line 733
    .line 734
    move-result v8

    .line 735
    if-nez v8, :cond_f

    .line 736
    .line 737
    invoke-virtual {v1}, LRe/c4;->e0()LRe/G0;

    .line 738
    .line 739
    .line 740
    move-result-object v8

    .line 741
    iget-object v10, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 742
    .line 743
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 744
    .line 745
    .line 746
    move-result-object v10

    .line 747
    const-string v11, "measurement.upload.blacklist_public"

    .line 748
    .line 749
    invoke-virtual {v8, v10, v11}, LRe/G0;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 750
    .line 751
    .line 752
    move-result-object v8

    .line 753
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 754
    .line 755
    .line 756
    move-result v8

    .line 757
    if-eqz v8, :cond_e

    .line 758
    .line 759
    goto :goto_b

    .line 760
    :cond_e
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 761
    .line 762
    .line 763
    move-result-object v8

    .line 764
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 765
    .line 766
    .line 767
    move-result v8

    .line 768
    if-nez v8, :cond_f

    .line 769
    .line 770
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 771
    .line 772
    .line 773
    iget-object v8, v1, LRe/c4;->l0:LK2/K;

    .line 774
    .line 775
    iget-object v9, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 776
    .line 777
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 778
    .line 779
    .line 780
    move-result-object v30

    .line 781
    const-string v32, "_ev"

    .line 782
    .line 783
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 784
    .line 785
    .line 786
    move-result-object v33

    .line 787
    const/16 v34, 0x0

    .line 788
    .line 789
    const/16 v31, 0xb

    .line 790
    .line 791
    move-object/from16 v29, v8

    .line 792
    .line 793
    invoke-static/range {v29 .. v34}, LRe/o4;->A(LRe/n4;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 794
    .line 795
    .line 796
    :cond_f
    :goto_b
    move-object/from16 v23, v2

    .line 797
    .line 798
    move-object/from16 v31, v3

    .line 799
    .line 800
    move-object/from16 v32, v4

    .line 801
    .line 802
    move-object v12, v5

    .line 803
    move/from16 v13, v17

    .line 804
    .line 805
    move/from16 v4, v22

    .line 806
    .line 807
    :goto_c
    move-object/from16 v8, p2

    .line 808
    .line 809
    move-object/from16 v10, p3

    .line 810
    .line 811
    move/from16 v11, v16

    .line 812
    .line 813
    move/from16 v9, v18

    .line 814
    .line 815
    goto/16 :goto_28

    .line 816
    .line 817
    :cond_10
    invoke-static {}, Lcom/google/android/gms/internal/measurement/H4;->a()Z

    .line 818
    .line 819
    .line 820
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 821
    .line 822
    .line 823
    move-result-object v8

    .line 824
    move-object/from16 v23, v2

    .line 825
    .line 826
    sget-object v2, LRe/I;->f1:LRe/S;

    .line 827
    .line 828
    move-object/from16 v24, v12

    .line 829
    .line 830
    const/4 v12, 0x0

    .line 831
    invoke-virtual {v8, v12, v2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 832
    .line 833
    .line 834
    move-result v2

    .line 835
    if-eqz v2, :cond_11

    .line 836
    .line 837
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 838
    .line 839
    .line 840
    move-result-object v2

    .line 841
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 842
    .line 843
    .line 844
    move-result v8
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_1

    .line 845
    const-string v12, "ecommerce_purchase"

    .line 846
    .line 847
    move/from16 v29, v8

    .line 848
    .line 849
    const-string v8, "_iap"

    .line 850
    .line 851
    if-nez v29, :cond_12

    .line 852
    .line 853
    :try_start_1f
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 854
    .line 855
    .line 856
    move-result v29

    .line 857
    if-nez v29, :cond_12

    .line 858
    .line 859
    invoke-virtual {v2, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 860
    .line 861
    .line 862
    move-result v2

    .line 863
    if-eqz v2, :cond_11

    .line 864
    .line 865
    goto :goto_d

    .line 866
    :cond_11
    move-object/from16 v29, v5

    .line 867
    .line 868
    goto :goto_f

    .line 869
    :cond_12
    :goto_d
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 870
    .line 871
    .line 872
    move-result-object v2

    .line 873
    move-object/from16 v29, v5

    .line 874
    .line 875
    const-string v5, "_cbs"

    .line 876
    .line 877
    invoke-virtual {v2, v5}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 878
    .line 879
    .line 880
    if-nez v16, :cond_13

    .line 881
    .line 882
    iget-object v5, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 883
    .line 884
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 885
    .line 886
    .line 887
    move-result-object v5

    .line 888
    invoke-virtual {v1, v5, v4}, LRe/c4;->G(Ljava/lang/String;Ljava/lang/String;)Z

    .line 889
    .line 890
    .line 891
    move-result v16

    .line 892
    if-eqz v16, :cond_13

    .line 893
    .line 894
    invoke-virtual {v1, v5, v8}, LRe/c4;->G(Ljava/lang/String;Ljava/lang/String;)Z

    .line 895
    .line 896
    .line 897
    move-result v8

    .line 898
    if-eqz v8, :cond_13

    .line 899
    .line 900
    invoke-virtual {v1, v5, v12}, LRe/c4;->G(Ljava/lang/String;Ljava/lang/String;)Z

    .line 901
    .line 902
    .line 903
    move-result v5

    .line 904
    if-eqz v5, :cond_13

    .line 905
    .line 906
    const-string v5, "new_buyer"

    .line 907
    .line 908
    goto :goto_e

    .line 909
    :cond_13
    const-string v5, "returning_buyer"

    .line 910
    .line 911
    :goto_e
    invoke-virtual {v2, v5}, Lcom/google/android/gms/internal/measurement/L1$a;->o(Ljava/lang/String;)V

    .line 912
    .line 913
    .line 914
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 915
    .line 916
    .line 917
    move-result-object v2

    .line 918
    check-cast v2, Lcom/google/android/gms/internal/measurement/L1;

    .line 919
    .line 920
    invoke-virtual {v7, v2}, Lcom/google/android/gms/internal/measurement/J1$a;->n(Lcom/google/android/gms/internal/measurement/L1;)V

    .line 921
    .line 922
    .line 923
    const/16 v16, 0x1

    .line 924
    .line 925
    :goto_f
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 926
    .line 927
    .line 928
    move-result-object v2

    .line 929
    sget-object v5, LRe/D1;->d:[Ljava/lang/String;

    .line 930
    .line 931
    sget-object v8, LRe/D1;->b:[Ljava/lang/String;

    .line 932
    .line 933
    invoke-static {v3, v5, v8}, LP0/o;->q(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 934
    .line 935
    .line 936
    move-result-object v5

    .line 937
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 938
    .line 939
    .line 940
    move-result v2

    .line 941
    if-eqz v2, :cond_15

    .line 942
    .line 943
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 944
    .line 945
    .line 946
    iget-object v2, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 947
    .line 948
    check-cast v2, Lcom/google/android/gms/internal/measurement/J1;

    .line 949
    .line 950
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/measurement/J1;->B(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)V

    .line 951
    .line 952
    .line 953
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 954
    .line 955
    .line 956
    move-result-object v2

    .line 957
    invoke-virtual {v2}, LRe/m0;->t()LRe/o0;

    .line 958
    .line 959
    .line 960
    move-result-object v2

    .line 961
    const-string v5, "Renaming ad_impression to _ai"

    .line 962
    .line 963
    invoke-virtual {v2, v5}, LRe/o0;->b(Ljava/lang/String;)V

    .line 964
    .line 965
    .line 966
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 967
    .line 968
    .line 969
    move-result-object v2

    .line 970
    const/4 v5, 0x5

    .line 971
    invoke-virtual {v2, v5}, LRe/m0;->q(I)Z

    .line 972
    .line 973
    .line 974
    move-result v2

    .line 975
    if-eqz v2, :cond_15

    .line 976
    .line 977
    const/4 v2, 0x0

    .line 978
    :goto_10
    iget-object v5, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 979
    .line 980
    check-cast v5, Lcom/google/android/gms/internal/measurement/J1;

    .line 981
    .line 982
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/J1;->C()I

    .line 983
    .line 984
    .line 985
    move-result v5

    .line 986
    if-ge v2, v5, :cond_15

    .line 987
    .line 988
    const-string v5, "ad_platform"

    .line 989
    .line 990
    invoke-virtual {v7, v2}, Lcom/google/android/gms/internal/measurement/J1$a;->p(I)Lcom/google/android/gms/internal/measurement/L1;

    .line 991
    .line 992
    .line 993
    move-result-object v8

    .line 994
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 995
    .line 996
    .line 997
    move-result-object v8

    .line 998
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 999
    .line 1000
    .line 1001
    move-result v5

    .line 1002
    if-eqz v5, :cond_14

    .line 1003
    .line 1004
    invoke-virtual {v7, v2}, Lcom/google/android/gms/internal/measurement/J1$a;->p(I)Lcom/google/android/gms/internal/measurement/L1;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v5

    .line 1008
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/L1;->K()Ljava/lang/String;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v5

    .line 1012
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 1013
    .line 1014
    .line 1015
    move-result v5

    .line 1016
    if-nez v5, :cond_14

    .line 1017
    .line 1018
    const-string v5, "admob"

    .line 1019
    .line 1020
    invoke-virtual {v7, v2}, Lcom/google/android/gms/internal/measurement/J1$a;->p(I)Lcom/google/android/gms/internal/measurement/L1;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v8

    .line 1024
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->K()Ljava/lang/String;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v8

    .line 1028
    invoke-virtual {v5, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 1029
    .line 1030
    .line 1031
    move-result v5

    .line 1032
    if-eqz v5, :cond_14

    .line 1033
    .line 1034
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v5

    .line 1038
    iget-object v5, v5, LRe/m0;->l:LRe/o0;

    .line 1039
    .line 1040
    const-string v8, "AdMob ad impression logged from app. Potentially duplicative."

    .line 1041
    .line 1042
    invoke-virtual {v5, v8}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1043
    .line 1044
    .line 1045
    :cond_14
    add-int/lit8 v2, v2, 0x1

    .line 1046
    .line 1047
    goto :goto_10

    .line 1048
    :cond_15
    invoke-virtual {v1}, LRe/c4;->e0()LRe/G0;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v2

    .line 1052
    iget-object v5, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 1053
    .line 1054
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 1055
    .line 1056
    .line 1057
    move-result-object v5

    .line 1058
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v8

    .line 1062
    invoke-virtual {v2, v5, v8}, LRe/G0;->B(Ljava/lang/String;Ljava/lang/String;)Z

    .line 1063
    .line 1064
    .line 1065
    move-result v2

    .line 1066
    if-nez v2, :cond_19

    .line 1067
    .line 1068
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 1069
    .line 1070
    .line 1071
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v5

    .line 1075
    invoke-static {v5}, Lne/m;->e(Ljava/lang/String;)V

    .line 1076
    .line 1077
    .line 1078
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 1079
    .line 1080
    .line 1081
    move-result v8

    .line 1082
    const v12, 0x17333

    .line 1083
    .line 1084
    .line 1085
    if-eq v8, v12, :cond_16

    .line 1086
    .line 1087
    goto :goto_11

    .line 1088
    :cond_16
    const-string v8, "_ui"

    .line 1089
    .line 1090
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1091
    .line 1092
    .line 1093
    move-result v5

    .line 1094
    if-eqz v5, :cond_17

    .line 1095
    .line 1096
    goto :goto_13

    .line 1097
    :cond_17
    :goto_11
    move/from16 v30, v2

    .line 1098
    .line 1099
    move-object/from16 v31, v3

    .line 1100
    .line 1101
    move-object/from16 v32, v4

    .line 1102
    .line 1103
    :cond_18
    :goto_12
    move/from16 v9, v18

    .line 1104
    .line 1105
    goto/16 :goto_19

    .line 1106
    .line 1107
    :cond_19
    :goto_13
    move/from16 v30, v2

    .line 1108
    .line 1109
    const/4 v5, 0x0

    .line 1110
    const/4 v8, 0x0

    .line 1111
    const/4 v12, 0x0

    .line 1112
    :goto_14
    iget-object v2, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1113
    .line 1114
    check-cast v2, Lcom/google/android/gms/internal/measurement/J1;

    .line 1115
    .line 1116
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/J1;->C()I

    .line 1117
    .line 1118
    .line 1119
    move-result v2
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_1

    .line 1120
    move-object/from16 v31, v3

    .line 1121
    .line 1122
    const-string v3, "_r"

    .line 1123
    .line 1124
    if-ge v12, v2, :cond_1c

    .line 1125
    .line 1126
    :try_start_20
    invoke-virtual {v7, v12}, Lcom/google/android/gms/internal/measurement/J1$a;->p(I)Lcom/google/android/gms/internal/measurement/L1;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v2

    .line 1130
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 1131
    .line 1132
    .line 1133
    move-result-object v2

    .line 1134
    invoke-virtual {v13, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1135
    .line 1136
    .line 1137
    move-result v2

    .line 1138
    if-eqz v2, :cond_1a

    .line 1139
    .line 1140
    invoke-virtual {v7, v12}, Lcom/google/android/gms/internal/measurement/J1$a;->p(I)Lcom/google/android/gms/internal/measurement/L1;

    .line 1141
    .line 1142
    .line 1143
    move-result-object v2

    .line 1144
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v2

    .line 1148
    check-cast v2, Lcom/google/android/gms/internal/measurement/L1$a;

    .line 1149
    .line 1150
    move-object/from16 v32, v4

    .line 1151
    .line 1152
    const-wide/16 v3, 0x1

    .line 1153
    .line 1154
    invoke-virtual {v2, v3, v4}, Lcom/google/android/gms/internal/measurement/L1$a;->m(J)V

    .line 1155
    .line 1156
    .line 1157
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v2

    .line 1161
    check-cast v2, Lcom/google/android/gms/internal/measurement/L1;

    .line 1162
    .line 1163
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1164
    .line 1165
    .line 1166
    iget-object v3, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1167
    .line 1168
    check-cast v3, Lcom/google/android/gms/internal/measurement/J1;

    .line 1169
    .line 1170
    invoke-static {v3, v12, v2}, Lcom/google/android/gms/internal/measurement/J1;->y(Lcom/google/android/gms/internal/measurement/J1;ILcom/google/android/gms/internal/measurement/L1;)V

    .line 1171
    .line 1172
    .line 1173
    const/4 v5, 0x1

    .line 1174
    goto :goto_15

    .line 1175
    :cond_1a
    move-object/from16 v32, v4

    .line 1176
    .line 1177
    invoke-virtual {v7, v12}, Lcom/google/android/gms/internal/measurement/J1$a;->p(I)Lcom/google/android/gms/internal/measurement/L1;

    .line 1178
    .line 1179
    .line 1180
    move-result-object v2

    .line 1181
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v2

    .line 1185
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1186
    .line 1187
    .line 1188
    move-result v2

    .line 1189
    if-eqz v2, :cond_1b

    .line 1190
    .line 1191
    invoke-virtual {v7, v12}, Lcom/google/android/gms/internal/measurement/J1$a;->p(I)Lcom/google/android/gms/internal/measurement/L1;

    .line 1192
    .line 1193
    .line 1194
    move-result-object v2

    .line 1195
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v2

    .line 1199
    check-cast v2, Lcom/google/android/gms/internal/measurement/L1$a;

    .line 1200
    .line 1201
    const-wide/16 v3, 0x1

    .line 1202
    .line 1203
    invoke-virtual {v2, v3, v4}, Lcom/google/android/gms/internal/measurement/L1$a;->m(J)V

    .line 1204
    .line 1205
    .line 1206
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v2

    .line 1210
    check-cast v2, Lcom/google/android/gms/internal/measurement/L1;

    .line 1211
    .line 1212
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1213
    .line 1214
    .line 1215
    iget-object v3, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1216
    .line 1217
    check-cast v3, Lcom/google/android/gms/internal/measurement/J1;

    .line 1218
    .line 1219
    invoke-static {v3, v12, v2}, Lcom/google/android/gms/internal/measurement/J1;->y(Lcom/google/android/gms/internal/measurement/J1;ILcom/google/android/gms/internal/measurement/L1;)V

    .line 1220
    .line 1221
    .line 1222
    const/4 v8, 0x1

    .line 1223
    :cond_1b
    :goto_15
    add-int/lit8 v12, v12, 0x1

    .line 1224
    .line 1225
    move-object/from16 v3, v31

    .line 1226
    .line 1227
    move-object/from16 v4, v32

    .line 1228
    .line 1229
    goto :goto_14

    .line 1230
    :cond_1c
    move-object/from16 v32, v4

    .line 1231
    .line 1232
    if-nez v5, :cond_1d

    .line 1233
    .line 1234
    if-eqz v30, :cond_1d

    .line 1235
    .line 1236
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 1237
    .line 1238
    .line 1239
    move-result-object v2

    .line 1240
    invoke-virtual {v2}, LRe/m0;->t()LRe/o0;

    .line 1241
    .line 1242
    .line 1243
    move-result-object v2

    .line 1244
    const-string v4, "Marking event as conversion"

    .line 1245
    .line 1246
    invoke-virtual/range {v24 .. v24}, LRe/R0;->q()LRe/f0;

    .line 1247
    .line 1248
    .line 1249
    move-result-object v5

    .line 1250
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 1251
    .line 1252
    .line 1253
    move-result-object v12

    .line 1254
    invoke-virtual {v5, v12}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 1255
    .line 1256
    .line 1257
    move-result-object v5

    .line 1258
    invoke-virtual {v2, v5, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1259
    .line 1260
    .line 1261
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 1262
    .line 1263
    .line 1264
    move-result-object v2

    .line 1265
    invoke-virtual {v2, v13}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 1266
    .line 1267
    .line 1268
    const-wide/16 v4, 0x1

    .line 1269
    .line 1270
    invoke-virtual {v2, v4, v5}, Lcom/google/android/gms/internal/measurement/L1$a;->m(J)V

    .line 1271
    .line 1272
    .line 1273
    invoke-virtual {v7, v2}, Lcom/google/android/gms/internal/measurement/J1$a;->m(Lcom/google/android/gms/internal/measurement/L1$a;)V

    .line 1274
    .line 1275
    .line 1276
    :cond_1d
    if-nez v8, :cond_1e

    .line 1277
    .line 1278
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 1279
    .line 1280
    .line 1281
    move-result-object v2

    .line 1282
    invoke-virtual {v2}, LRe/m0;->t()LRe/o0;

    .line 1283
    .line 1284
    .line 1285
    move-result-object v2

    .line 1286
    const-string v4, "Marking event as real-time"

    .line 1287
    .line 1288
    invoke-virtual/range {v24 .. v24}, LRe/R0;->q()LRe/f0;

    .line 1289
    .line 1290
    .line 1291
    move-result-object v5

    .line 1292
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 1293
    .line 1294
    .line 1295
    move-result-object v8

    .line 1296
    invoke-virtual {v5, v8}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 1297
    .line 1298
    .line 1299
    move-result-object v5

    .line 1300
    invoke-virtual {v2, v5, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1301
    .line 1302
    .line 1303
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 1304
    .line 1305
    .line 1306
    move-result-object v2

    .line 1307
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 1308
    .line 1309
    .line 1310
    const-wide/16 v4, 0x1

    .line 1311
    .line 1312
    invoke-virtual {v2, v4, v5}, Lcom/google/android/gms/internal/measurement/L1$a;->m(J)V

    .line 1313
    .line 1314
    .line 1315
    invoke-virtual {v7, v2}, Lcom/google/android/gms/internal/measurement/J1$a;->m(Lcom/google/android/gms/internal/measurement/L1$a;)V

    .line 1316
    .line 1317
    .line 1318
    :cond_1e
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 1319
    .line 1320
    .line 1321
    move-result-object v33

    .line 1322
    invoke-virtual {v1}, LRe/c4;->l0()J

    .line 1323
    .line 1324
    .line 1325
    move-result-wide v34

    .line 1326
    iget-object v2, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 1327
    .line 1328
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 1329
    .line 1330
    .line 1331
    move-result-object v36

    .line 1332
    const/16 v37, 0x0

    .line 1333
    .line 1334
    const/16 v38, 0x1

    .line 1335
    .line 1336
    const/16 v39, 0x0

    .line 1337
    .line 1338
    const/16 v40, 0x0

    .line 1339
    .line 1340
    invoke-virtual/range {v33 .. v40}, LRe/o;->w(JLjava/lang/String;ZZZZ)LRe/s;

    .line 1341
    .line 1342
    .line 1343
    move-result-object v2

    .line 1344
    iget-wide v4, v2, LRe/s;->e:J

    .line 1345
    .line 1346
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v2

    .line 1350
    iget-object v8, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 1351
    .line 1352
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 1353
    .line 1354
    .line 1355
    move-result-object v8

    .line 1356
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1357
    .line 1358
    .line 1359
    sget-object v12, LRe/I;->p:LRe/S;

    .line 1360
    .line 1361
    invoke-virtual {v2, v8, v12}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 1362
    .line 1363
    .line 1364
    move-result v2

    .line 1365
    move-wide/from16 v20, v4

    .line 1366
    .line 1367
    int-to-long v4, v2

    .line 1368
    cmp-long v2, v20, v4

    .line 1369
    .line 1370
    if-lez v2, :cond_1f

    .line 1371
    .line 1372
    invoke-static {v7, v3}, LRe/c4;->w(Lcom/google/android/gms/internal/measurement/J1$a;Ljava/lang/String;)V

    .line 1373
    .line 1374
    .line 1375
    goto :goto_16

    .line 1376
    :cond_1f
    const/16 v18, 0x1

    .line 1377
    .line 1378
    :goto_16
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 1379
    .line 1380
    .line 1381
    move-result-object v2

    .line 1382
    invoke-static {v2}, LRe/o4;->o0(Ljava/lang/String;)Z

    .line 1383
    .line 1384
    .line 1385
    move-result v2

    .line 1386
    if-eqz v2, :cond_18

    .line 1387
    .line 1388
    if-eqz v30, :cond_18

    .line 1389
    .line 1390
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 1391
    .line 1392
    .line 1393
    move-result-object v33

    .line 1394
    invoke-virtual {v1}, LRe/c4;->l0()J

    .line 1395
    .line 1396
    .line 1397
    move-result-wide v34

    .line 1398
    iget-object v2, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 1399
    .line 1400
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 1401
    .line 1402
    .line 1403
    move-result-object v36

    .line 1404
    const/16 v37, 0x1

    .line 1405
    .line 1406
    const/16 v38, 0x0

    .line 1407
    .line 1408
    const/16 v39, 0x0

    .line 1409
    .line 1410
    const/16 v40, 0x0

    .line 1411
    .line 1412
    invoke-virtual/range {v33 .. v40}, LRe/o;->w(JLjava/lang/String;ZZZZ)LRe/s;

    .line 1413
    .line 1414
    .line 1415
    move-result-object v2

    .line 1416
    iget-wide v2, v2, LRe/s;->c:J

    .line 1417
    .line 1418
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 1419
    .line 1420
    .line 1421
    move-result-object v4

    .line 1422
    iget-object v5, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 1423
    .line 1424
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 1425
    .line 1426
    .line 1427
    move-result-object v5

    .line 1428
    sget-object v8, LRe/I;->o:LRe/S;

    .line 1429
    .line 1430
    invoke-virtual {v4, v5, v8}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 1431
    .line 1432
    .line 1433
    move-result v4

    .line 1434
    int-to-long v4, v4

    .line 1435
    cmp-long v2, v2, v4

    .line 1436
    .line 1437
    if-lez v2, :cond_18

    .line 1438
    .line 1439
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 1440
    .line 1441
    .line 1442
    move-result-object v2

    .line 1443
    invoke-virtual {v2}, LRe/m0;->u()LRe/o0;

    .line 1444
    .line 1445
    .line 1446
    move-result-object v2

    .line 1447
    const-string v3, "Too many conversions. Not logging as conversion. appId"

    .line 1448
    .line 1449
    iget-object v4, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 1450
    .line 1451
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 1452
    .line 1453
    .line 1454
    move-result-object v4

    .line 1455
    invoke-static {v4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 1456
    .line 1457
    .line 1458
    move-result-object v4

    .line 1459
    invoke-virtual {v2, v4, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1460
    .line 1461
    .line 1462
    const/4 v2, -0x1

    .line 1463
    const/4 v3, 0x0

    .line 1464
    const/4 v4, 0x0

    .line 1465
    const/4 v5, 0x0

    .line 1466
    :goto_17
    iget-object v8, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1467
    .line 1468
    check-cast v8, Lcom/google/android/gms/internal/measurement/J1;

    .line 1469
    .line 1470
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/J1;->C()I

    .line 1471
    .line 1472
    .line 1473
    move-result v8

    .line 1474
    if-ge v5, v8, :cond_22

    .line 1475
    .line 1476
    invoke-virtual {v7, v5}, Lcom/google/android/gms/internal/measurement/J1$a;->p(I)Lcom/google/android/gms/internal/measurement/L1;

    .line 1477
    .line 1478
    .line 1479
    move-result-object v8

    .line 1480
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 1481
    .line 1482
    .line 1483
    move-result-object v12

    .line 1484
    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1485
    .line 1486
    .line 1487
    move-result v12

    .line 1488
    if-eqz v12, :cond_20

    .line 1489
    .line 1490
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 1491
    .line 1492
    .line 1493
    move-result-object v2

    .line 1494
    check-cast v2, Lcom/google/android/gms/internal/measurement/L1$a;

    .line 1495
    .line 1496
    move-object v3, v2

    .line 1497
    move v2, v5

    .line 1498
    goto :goto_18

    .line 1499
    :cond_20
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 1500
    .line 1501
    .line 1502
    move-result-object v8

    .line 1503
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1504
    .line 1505
    .line 1506
    move-result v8

    .line 1507
    if-eqz v8, :cond_21

    .line 1508
    .line 1509
    const/4 v4, 0x1

    .line 1510
    :cond_21
    :goto_18
    add-int/lit8 v5, v5, 0x1

    .line 1511
    .line 1512
    goto :goto_17

    .line 1513
    :cond_22
    if-eqz v4, :cond_23

    .line 1514
    .line 1515
    if-eqz v3, :cond_23

    .line 1516
    .line 1517
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1518
    .line 1519
    .line 1520
    iget-object v3, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1521
    .line 1522
    check-cast v3, Lcom/google/android/gms/internal/measurement/J1;

    .line 1523
    .line 1524
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/measurement/J1;->v(ILcom/google/android/gms/internal/measurement/J1;)V

    .line 1525
    .line 1526
    .line 1527
    goto/16 :goto_12

    .line 1528
    .line 1529
    :cond_23
    if-eqz v3, :cond_24

    .line 1530
    .line 1531
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/t3$b;->clone()Ljava/lang/Object;

    .line 1532
    .line 1533
    .line 1534
    move-result-object v3

    .line 1535
    check-cast v3, Lcom/google/android/gms/internal/measurement/t3$b;

    .line 1536
    .line 1537
    check-cast v3, Lcom/google/android/gms/internal/measurement/L1$a;

    .line 1538
    .line 1539
    invoke-virtual {v3, v9}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 1540
    .line 1541
    .line 1542
    const-wide/16 v4, 0xa

    .line 1543
    .line 1544
    invoke-virtual {v3, v4, v5}, Lcom/google/android/gms/internal/measurement/L1$a;->m(J)V

    .line 1545
    .line 1546
    .line 1547
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 1548
    .line 1549
    .line 1550
    move-result-object v3

    .line 1551
    check-cast v3, Lcom/google/android/gms/internal/measurement/L1;

    .line 1552
    .line 1553
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1554
    .line 1555
    .line 1556
    iget-object v4, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1557
    .line 1558
    check-cast v4, Lcom/google/android/gms/internal/measurement/J1;

    .line 1559
    .line 1560
    invoke-static {v4, v2, v3}, Lcom/google/android/gms/internal/measurement/J1;->y(Lcom/google/android/gms/internal/measurement/J1;ILcom/google/android/gms/internal/measurement/L1;)V

    .line 1561
    .line 1562
    .line 1563
    goto/16 :goto_12

    .line 1564
    .line 1565
    :cond_24
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 1566
    .line 1567
    .line 1568
    move-result-object v2

    .line 1569
    invoke-virtual {v2}, LRe/m0;->s()LRe/o0;

    .line 1570
    .line 1571
    .line 1572
    move-result-object v2

    .line 1573
    const-string v3, "Did not find conversion parameter. appId"

    .line 1574
    .line 1575
    iget-object v4, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 1576
    .line 1577
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 1578
    .line 1579
    .line 1580
    move-result-object v4

    .line 1581
    invoke-static {v4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 1582
    .line 1583
    .line 1584
    move-result-object v4

    .line 1585
    invoke-virtual {v2, v4, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1586
    .line 1587
    .line 1588
    goto/16 :goto_12

    .line 1589
    .line 1590
    :goto_19
    if-eqz v30, :cond_2d

    .line 1591
    .line 1592
    new-instance v2, Ljava/util/ArrayList;

    .line 1593
    .line 1594
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->s()Ljava/util/List;

    .line 1595
    .line 1596
    .line 1597
    move-result-object v3

    .line 1598
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 1599
    .line 1600
    .line 1601
    const/4 v3, 0x0

    .line 1602
    const/4 v4, -0x1

    .line 1603
    const/4 v5, -0x1

    .line 1604
    :goto_1a
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 1605
    .line 1606
    .line 1607
    move-result v8
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_1

    .line 1608
    const-string v12, "currency"

    .line 1609
    .line 1610
    move/from16 v18, v9

    .line 1611
    .line 1612
    const-string v9, "value"

    .line 1613
    .line 1614
    if-ge v3, v8, :cond_27

    .line 1615
    .line 1616
    :try_start_21
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1617
    .line 1618
    .line 1619
    move-result-object v8

    .line 1620
    check-cast v8, Lcom/google/android/gms/internal/measurement/L1;

    .line 1621
    .line 1622
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 1623
    .line 1624
    .line 1625
    move-result-object v8

    .line 1626
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1627
    .line 1628
    .line 1629
    move-result v8

    .line 1630
    if-eqz v8, :cond_25

    .line 1631
    .line 1632
    move v4, v3

    .line 1633
    goto :goto_1b

    .line 1634
    :cond_25
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1635
    .line 1636
    .line 1637
    move-result-object v8

    .line 1638
    check-cast v8, Lcom/google/android/gms/internal/measurement/L1;

    .line 1639
    .line 1640
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 1641
    .line 1642
    .line 1643
    move-result-object v8

    .line 1644
    invoke-virtual {v12, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1645
    .line 1646
    .line 1647
    move-result v8

    .line 1648
    if-eqz v8, :cond_26

    .line 1649
    .line 1650
    move v5, v3

    .line 1651
    :cond_26
    :goto_1b
    add-int/lit8 v3, v3, 0x1

    .line 1652
    .line 1653
    move/from16 v9, v18

    .line 1654
    .line 1655
    goto :goto_1a

    .line 1656
    :cond_27
    const/4 v3, -0x1

    .line 1657
    if-eq v4, v3, :cond_28

    .line 1658
    .line 1659
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1660
    .line 1661
    .line 1662
    move-result-object v3

    .line 1663
    check-cast v3, Lcom/google/android/gms/internal/measurement/L1;

    .line 1664
    .line 1665
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/L1;->O()Z

    .line 1666
    .line 1667
    .line 1668
    move-result v3

    .line 1669
    if-nez v3, :cond_29

    .line 1670
    .line 1671
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1672
    .line 1673
    .line 1674
    move-result-object v3

    .line 1675
    check-cast v3, Lcom/google/android/gms/internal/measurement/L1;

    .line 1676
    .line 1677
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/L1;->M()Z

    .line 1678
    .line 1679
    .line 1680
    move-result v3

    .line 1681
    if-nez v3, :cond_29

    .line 1682
    .line 1683
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 1684
    .line 1685
    .line 1686
    move-result-object v2

    .line 1687
    iget-object v2, v2, LRe/m0;->l:LRe/o0;

    .line 1688
    .line 1689
    const-string v3, "Value must be specified with a numeric type."

    .line 1690
    .line 1691
    invoke-virtual {v2, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1692
    .line 1693
    .line 1694
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1695
    .line 1696
    .line 1697
    iget-object v2, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1698
    .line 1699
    check-cast v2, Lcom/google/android/gms/internal/measurement/J1;

    .line 1700
    .line 1701
    invoke-static {v4, v2}, Lcom/google/android/gms/internal/measurement/J1;->v(ILcom/google/android/gms/internal/measurement/J1;)V

    .line 1702
    .line 1703
    .line 1704
    invoke-static {v7, v13}, LRe/c4;->w(Lcom/google/android/gms/internal/measurement/J1$a;Ljava/lang/String;)V

    .line 1705
    .line 1706
    .line 1707
    const/16 v2, 0x12

    .line 1708
    .line 1709
    invoke-static {v7, v2, v9}, LRe/c4;->v(Lcom/google/android/gms/internal/measurement/J1$a;ILjava/lang/String;)V

    .line 1710
    .line 1711
    .line 1712
    :goto_1c
    const/4 v3, -0x1

    .line 1713
    :cond_28
    const/4 v9, 0x3

    .line 1714
    goto :goto_1f

    .line 1715
    :cond_29
    const/4 v3, -0x1

    .line 1716
    if-ne v5, v3, :cond_2a

    .line 1717
    .line 1718
    const/4 v9, 0x3

    .line 1719
    goto :goto_1e

    .line 1720
    :cond_2a
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1721
    .line 1722
    .line 1723
    move-result-object v2

    .line 1724
    check-cast v2, Lcom/google/android/gms/internal/measurement/L1;

    .line 1725
    .line 1726
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/L1;->K()Ljava/lang/String;

    .line 1727
    .line 1728
    .line 1729
    move-result-object v2

    .line 1730
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1731
    .line 1732
    .line 1733
    move-result v5

    .line 1734
    const/4 v9, 0x3

    .line 1735
    if-eq v5, v9, :cond_2b

    .line 1736
    .line 1737
    goto :goto_1e

    .line 1738
    :cond_2b
    const/4 v5, 0x0

    .line 1739
    :goto_1d
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1740
    .line 1741
    .line 1742
    move-result v8

    .line 1743
    if-ge v5, v8, :cond_2e

    .line 1744
    .line 1745
    invoke-virtual {v2, v5}, Ljava/lang/String;->codePointAt(I)I

    .line 1746
    .line 1747
    .line 1748
    move-result v8

    .line 1749
    invoke-static {v8}, Ljava/lang/Character;->isLetter(I)Z

    .line 1750
    .line 1751
    .line 1752
    move-result v20

    .line 1753
    if-nez v20, :cond_2c

    .line 1754
    .line 1755
    :goto_1e
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 1756
    .line 1757
    .line 1758
    move-result-object v2

    .line 1759
    iget-object v2, v2, LRe/m0;->l:LRe/o0;

    .line 1760
    .line 1761
    const-string v5, "Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter."

    .line 1762
    .line 1763
    invoke-virtual {v2, v5}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1764
    .line 1765
    .line 1766
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 1767
    .line 1768
    .line 1769
    iget-object v2, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1770
    .line 1771
    check-cast v2, Lcom/google/android/gms/internal/measurement/J1;

    .line 1772
    .line 1773
    invoke-static {v4, v2}, Lcom/google/android/gms/internal/measurement/J1;->v(ILcom/google/android/gms/internal/measurement/J1;)V

    .line 1774
    .line 1775
    .line 1776
    invoke-static {v7, v13}, LRe/c4;->w(Lcom/google/android/gms/internal/measurement/J1$a;Ljava/lang/String;)V

    .line 1777
    .line 1778
    .line 1779
    const/16 v2, 0x13

    .line 1780
    .line 1781
    invoke-static {v7, v2, v12}, LRe/c4;->v(Lcom/google/android/gms/internal/measurement/J1$a;ILjava/lang/String;)V

    .line 1782
    .line 1783
    .line 1784
    goto :goto_1f

    .line 1785
    :cond_2c
    invoke-static {v8}, Ljava/lang/Character;->charCount(I)I

    .line 1786
    .line 1787
    .line 1788
    move-result v8

    .line 1789
    add-int/2addr v5, v8

    .line 1790
    goto :goto_1d

    .line 1791
    :cond_2d
    move/from16 v18, v9

    .line 1792
    .line 1793
    goto :goto_1c

    .line 1794
    :cond_2e
    :goto_1f
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 1795
    .line 1796
    .line 1797
    move-result-object v2

    .line 1798
    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1799
    .line 1800
    .line 1801
    move-result v2

    .line 1802
    const-wide/16 v4, 0x3e8

    .line 1803
    .line 1804
    if-eqz v2, :cond_30

    .line 1805
    .line 1806
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 1807
    .line 1808
    .line 1809
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 1810
    .line 1811
    .line 1812
    move-result-object v2

    .line 1813
    check-cast v2, Lcom/google/android/gms/internal/measurement/J1;

    .line 1814
    .line 1815
    invoke-static {v2, v10}, LRe/j4;->x(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/L1;

    .line 1816
    .line 1817
    .line 1818
    move-result-object v2

    .line 1819
    if-nez v2, :cond_32

    .line 1820
    .line 1821
    if-eqz p3, :cond_2f

    .line 1822
    .line 1823
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/J1$a;->q()J

    .line 1824
    .line 1825
    .line 1826
    move-result-wide v10

    .line 1827
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->q()J

    .line 1828
    .line 1829
    .line 1830
    move-result-wide v12

    .line 1831
    sub-long/2addr v10, v12

    .line 1832
    invoke-static {v10, v11}, Ljava/lang/Math;->abs(J)J

    .line 1833
    .line 1834
    .line 1835
    move-result-wide v10

    .line 1836
    cmp-long v2, v10, v4

    .line 1837
    .line 1838
    if-gtz v2, :cond_2f

    .line 1839
    .line 1840
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/t3$b;->clone()Ljava/lang/Object;

    .line 1841
    .line 1842
    .line 1843
    move-result-object v2

    .line 1844
    check-cast v2, Lcom/google/android/gms/internal/measurement/t3$b;

    .line 1845
    .line 1846
    check-cast v2, Lcom/google/android/gms/internal/measurement/J1$a;

    .line 1847
    .line 1848
    invoke-virtual {v1, v7, v2}, LRe/c4;->D(Lcom/google/android/gms/internal/measurement/J1$a;Lcom/google/android/gms/internal/measurement/J1$a;)Z

    .line 1849
    .line 1850
    .line 1851
    move-result v4

    .line 1852
    if-eqz v4, :cond_2f

    .line 1853
    .line 1854
    invoke-virtual {v0, v15, v2}, Lcom/google/android/gms/internal/measurement/O1$a;->m(ILcom/google/android/gms/internal/measurement/J1$a;)V

    .line 1855
    .line 1856
    .line 1857
    :goto_20
    const/4 v2, 0x0

    .line 1858
    const/4 v4, 0x0

    .line 1859
    goto :goto_21

    .line 1860
    :cond_2f
    move-object/from16 v4, p3

    .line 1861
    .line 1862
    move-object v2, v7

    .line 1863
    move/from16 v14, v17

    .line 1864
    .line 1865
    goto :goto_21

    .line 1866
    :cond_30
    const-string v2, "_vs"

    .line 1867
    .line 1868
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 1869
    .line 1870
    .line 1871
    move-result-object v8

    .line 1872
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1873
    .line 1874
    .line 1875
    move-result v2

    .line 1876
    if-eqz v2, :cond_32

    .line 1877
    .line 1878
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 1879
    .line 1880
    .line 1881
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 1882
    .line 1883
    .line 1884
    move-result-object v2

    .line 1885
    check-cast v2, Lcom/google/android/gms/internal/measurement/J1;

    .line 1886
    .line 1887
    move-object/from16 v8, v19

    .line 1888
    .line 1889
    invoke-static {v2, v8}, LRe/j4;->x(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/L1;

    .line 1890
    .line 1891
    .line 1892
    move-result-object v2

    .line 1893
    if-nez v2, :cond_32

    .line 1894
    .line 1895
    if-eqz p2, :cond_31

    .line 1896
    .line 1897
    invoke-virtual/range {p2 .. p2}, Lcom/google/android/gms/internal/measurement/J1$a;->q()J

    .line 1898
    .line 1899
    .line 1900
    move-result-wide v10

    .line 1901
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->q()J

    .line 1902
    .line 1903
    .line 1904
    move-result-wide v12

    .line 1905
    sub-long/2addr v10, v12

    .line 1906
    invoke-static {v10, v11}, Ljava/lang/Math;->abs(J)J

    .line 1907
    .line 1908
    .line 1909
    move-result-wide v10

    .line 1910
    cmp-long v2, v10, v4

    .line 1911
    .line 1912
    if-gtz v2, :cond_31

    .line 1913
    .line 1914
    invoke-virtual/range {p2 .. p2}, Lcom/google/android/gms/internal/measurement/t3$b;->clone()Ljava/lang/Object;

    .line 1915
    .line 1916
    .line 1917
    move-result-object v2

    .line 1918
    check-cast v2, Lcom/google/android/gms/internal/measurement/t3$b;

    .line 1919
    .line 1920
    check-cast v2, Lcom/google/android/gms/internal/measurement/J1$a;

    .line 1921
    .line 1922
    invoke-virtual {v1, v2, v7}, LRe/c4;->D(Lcom/google/android/gms/internal/measurement/J1$a;Lcom/google/android/gms/internal/measurement/J1$a;)Z

    .line 1923
    .line 1924
    .line 1925
    move-result v4

    .line 1926
    if-eqz v4, :cond_31

    .line 1927
    .line 1928
    invoke-virtual {v0, v14, v2}, Lcom/google/android/gms/internal/measurement/O1$a;->m(ILcom/google/android/gms/internal/measurement/J1$a;)V

    .line 1929
    .line 1930
    .line 1931
    goto :goto_20

    .line 1932
    :cond_31
    move-object/from16 v2, p2

    .line 1933
    .line 1934
    move-object v4, v7

    .line 1935
    move/from16 v15, v17

    .line 1936
    .line 1937
    goto :goto_21

    .line 1938
    :cond_32
    move-object/from16 v2, p2

    .line 1939
    .line 1940
    move-object/from16 v4, p3

    .line 1941
    .line 1942
    :goto_21
    iget-object v5, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1943
    .line 1944
    check-cast v5, Lcom/google/android/gms/internal/measurement/J1;

    .line 1945
    .line 1946
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/J1;->C()I

    .line 1947
    .line 1948
    .line 1949
    move-result v5

    .line 1950
    if-eqz v5, :cond_3a

    .line 1951
    .line 1952
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 1953
    .line 1954
    .line 1955
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->s()Ljava/util/List;

    .line 1956
    .line 1957
    .line 1958
    move-result-object v5

    .line 1959
    invoke-static {v5}, LRe/j4;->t(Ljava/util/List;)Landroid/os/Bundle;

    .line 1960
    .line 1961
    .line 1962
    move-result-object v5

    .line 1963
    const/4 v8, 0x0

    .line 1964
    :goto_22
    iget-object v10, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1965
    .line 1966
    check-cast v10, Lcom/google/android/gms/internal/measurement/J1;

    .line 1967
    .line 1968
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/J1;->C()I

    .line 1969
    .line 1970
    .line 1971
    move-result v10

    .line 1972
    if-ge v8, v10, :cond_37

    .line 1973
    .line 1974
    invoke-virtual {v7, v8}, Lcom/google/android/gms/internal/measurement/J1$a;->p(I)Lcom/google/android/gms/internal/measurement/L1;

    .line 1975
    .line 1976
    .line 1977
    move-result-object v10

    .line 1978
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 1979
    .line 1980
    .line 1981
    move-result-object v11

    .line 1982
    move-object/from16 v12, v29

    .line 1983
    .line 1984
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1985
    .line 1986
    .line 1987
    move-result v11

    .line 1988
    if-eqz v11, :cond_35

    .line 1989
    .line 1990
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/L1;->L()Ljava/util/List;

    .line 1991
    .line 1992
    .line 1993
    move-result-object v11

    .line 1994
    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    .line 1995
    .line 1996
    .line 1997
    move-result v11

    .line 1998
    if-nez v11, :cond_35

    .line 1999
    .line 2000
    iget-object v11, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2001
    .line 2002
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 2003
    .line 2004
    .line 2005
    move-result-object v11

    .line 2006
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/L1;->L()Ljava/util/List;

    .line 2007
    .line 2008
    .line 2009
    move-result-object v10

    .line 2010
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 2011
    .line 2012
    .line 2013
    move-result v13

    .line 2014
    new-array v13, v13, [Landroid/os/Bundle;

    .line 2015
    .line 2016
    const/4 v3, 0x0

    .line 2017
    :goto_23
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 2018
    .line 2019
    .line 2020
    move-result v9

    .line 2021
    if-ge v3, v9, :cond_34

    .line 2022
    .line 2023
    invoke-interface {v10, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2024
    .line 2025
    .line 2026
    move-result-object v9

    .line 2027
    check-cast v9, Lcom/google/android/gms/internal/measurement/L1;

    .line 2028
    .line 2029
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 2030
    .line 2031
    .line 2032
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/L1;->L()Ljava/util/List;

    .line 2033
    .line 2034
    .line 2035
    move-result-object v19

    .line 2036
    move-object/from16 p2, v2

    .line 2037
    .line 2038
    invoke-static/range {v19 .. v19}, LRe/j4;->t(Ljava/util/List;)Landroid/os/Bundle;

    .line 2039
    .line 2040
    .line 2041
    move-result-object v2

    .line 2042
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/L1;->L()Ljava/util/List;

    .line 2043
    .line 2044
    .line 2045
    move-result-object v9

    .line 2046
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2047
    .line 2048
    .line 2049
    move-result-object v9

    .line 2050
    :goto_24
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 2051
    .line 2052
    .line 2053
    move-result v19

    .line 2054
    if-eqz v19, :cond_33

    .line 2055
    .line 2056
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2057
    .line 2058
    .line 2059
    move-result-object v19

    .line 2060
    check-cast v19, Lcom/google/android/gms/internal/measurement/L1;

    .line 2061
    .line 2062
    move/from16 v20, v3

    .line 2063
    .line 2064
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 2065
    .line 2066
    .line 2067
    move-result-object v3

    .line 2068
    invoke-virtual/range {v19 .. v19}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 2069
    .line 2070
    .line 2071
    move-result-object v19

    .line 2072
    move-object/from16 p3, v4

    .line 2073
    .line 2074
    move-object/from16 v4, v19

    .line 2075
    .line 2076
    check-cast v4, Lcom/google/android/gms/internal/measurement/L1$a;

    .line 2077
    .line 2078
    invoke-virtual {v1, v3, v4, v2, v11}, LRe/c4;->A(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/L1$a;Landroid/os/Bundle;Ljava/lang/String;)V

    .line 2079
    .line 2080
    .line 2081
    move-object/from16 v4, p3

    .line 2082
    .line 2083
    move/from16 v3, v20

    .line 2084
    .line 2085
    goto :goto_24

    .line 2086
    :cond_33
    move/from16 v20, v3

    .line 2087
    .line 2088
    move-object/from16 p3, v4

    .line 2089
    .line 2090
    aput-object v2, v13, v20

    .line 2091
    .line 2092
    add-int/lit8 v3, v20, 0x1

    .line 2093
    .line 2094
    move-object/from16 v2, p2

    .line 2095
    .line 2096
    move-object/from16 v4, p3

    .line 2097
    .line 2098
    goto :goto_23

    .line 2099
    :cond_34
    move-object/from16 p2, v2

    .line 2100
    .line 2101
    move-object/from16 p3, v4

    .line 2102
    .line 2103
    invoke-virtual {v5, v12, v13}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 2104
    .line 2105
    .line 2106
    goto :goto_25

    .line 2107
    :cond_35
    move-object/from16 p2, v2

    .line 2108
    .line 2109
    move-object/from16 p3, v4

    .line 2110
    .line 2111
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 2112
    .line 2113
    .line 2114
    move-result-object v2

    .line 2115
    invoke-virtual {v2, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2116
    .line 2117
    .line 2118
    move-result v2

    .line 2119
    if-nez v2, :cond_36

    .line 2120
    .line 2121
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 2122
    .line 2123
    .line 2124
    move-result-object v2

    .line 2125
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 2126
    .line 2127
    .line 2128
    move-result-object v3

    .line 2129
    check-cast v3, Lcom/google/android/gms/internal/measurement/L1$a;

    .line 2130
    .line 2131
    iget-object v4, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2132
    .line 2133
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 2134
    .line 2135
    .line 2136
    move-result-object v4

    .line 2137
    invoke-virtual {v1, v2, v3, v5, v4}, LRe/c4;->A(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/L1$a;Landroid/os/Bundle;Ljava/lang/String;)V

    .line 2138
    .line 2139
    .line 2140
    :cond_36
    :goto_25
    add-int/lit8 v8, v8, 0x1

    .line 2141
    .line 2142
    move-object/from16 v2, p2

    .line 2143
    .line 2144
    move-object/from16 v4, p3

    .line 2145
    .line 2146
    move-object/from16 v29, v12

    .line 2147
    .line 2148
    const/4 v3, -0x1

    .line 2149
    const/4 v9, 0x3

    .line 2150
    goto/16 :goto_22

    .line 2151
    .line 2152
    :cond_37
    move-object/from16 p2, v2

    .line 2153
    .line 2154
    move-object/from16 p3, v4

    .line 2155
    .line 2156
    move-object/from16 v12, v29

    .line 2157
    .line 2158
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2159
    .line 2160
    .line 2161
    iget-object v2, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2162
    .line 2163
    check-cast v2, Lcom/google/android/gms/internal/measurement/J1;

    .line 2164
    .line 2165
    invoke-static {v2}, Lcom/google/android/gms/internal/measurement/J1;->x(Lcom/google/android/gms/internal/measurement/J1;)V

    .line 2166
    .line 2167
    .line 2168
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 2169
    .line 2170
    .line 2171
    move-result-object v2

    .line 2172
    new-instance v3, Ljava/util/ArrayList;

    .line 2173
    .line 2174
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 2175
    .line 2176
    .line 2177
    invoke-virtual {v5}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 2178
    .line 2179
    .line 2180
    move-result-object v4

    .line 2181
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 2182
    .line 2183
    .line 2184
    move-result-object v4

    .line 2185
    :cond_38
    :goto_26
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 2186
    .line 2187
    .line 2188
    move-result v8

    .line 2189
    if-eqz v8, :cond_39

    .line 2190
    .line 2191
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2192
    .line 2193
    .line 2194
    move-result-object v8

    .line 2195
    check-cast v8, Ljava/lang/String;

    .line 2196
    .line 2197
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 2198
    .line 2199
    .line 2200
    move-result-object v9

    .line 2201
    invoke-virtual {v9, v8}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 2202
    .line 2203
    .line 2204
    invoke-virtual {v5, v8}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 2205
    .line 2206
    .line 2207
    move-result-object v8

    .line 2208
    if-eqz v8, :cond_38

    .line 2209
    .line 2210
    invoke-virtual {v2, v9, v8}, LRe/j4;->J(Lcom/google/android/gms/internal/measurement/L1$a;Ljava/lang/Object;)V

    .line 2211
    .line 2212
    .line 2213
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 2214
    .line 2215
    .line 2216
    move-result-object v8

    .line 2217
    check-cast v8, Lcom/google/android/gms/internal/measurement/L1;

    .line 2218
    .line 2219
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2220
    .line 2221
    .line 2222
    goto :goto_26

    .line 2223
    :cond_39
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 2224
    .line 2225
    .line 2226
    move-result v2

    .line 2227
    const/4 v4, 0x0

    .line 2228
    :goto_27
    if-ge v4, v2, :cond_3b

    .line 2229
    .line 2230
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 2231
    .line 2232
    .line 2233
    move-result-object v5

    .line 2234
    add-int/lit8 v4, v4, 0x1

    .line 2235
    .line 2236
    check-cast v5, Lcom/google/android/gms/internal/measurement/L1;

    .line 2237
    .line 2238
    invoke-virtual {v7, v5}, Lcom/google/android/gms/internal/measurement/J1$a;->n(Lcom/google/android/gms/internal/measurement/L1;)V

    .line 2239
    .line 2240
    .line 2241
    goto :goto_27

    .line 2242
    :cond_3a
    move-object/from16 p2, v2

    .line 2243
    .line 2244
    move-object/from16 p3, v4

    .line 2245
    .line 2246
    move-object/from16 v12, v29

    .line 2247
    .line 2248
    :cond_3b
    iget-object v2, v6, LRe/c4$b;->c:Ljava/util/ArrayList;

    .line 2249
    .line 2250
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 2251
    .line 2252
    .line 2253
    move-result-object v3

    .line 2254
    check-cast v3, Lcom/google/android/gms/internal/measurement/J1;

    .line 2255
    .line 2256
    move/from16 v4, v22

    .line 2257
    .line 2258
    invoke-virtual {v2, v4, v3}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 2259
    .line 2260
    .line 2261
    add-int/lit8 v13, v17, 0x1

    .line 2262
    .line 2263
    invoke-virtual {v0, v7}, Lcom/google/android/gms/internal/measurement/O1$a;->p(Lcom/google/android/gms/internal/measurement/J1$a;)V

    .line 2264
    .line 2265
    .line 2266
    goto/16 :goto_c

    .line 2267
    .line 2268
    :goto_28
    add-int/lit8 v2, v4, 0x1

    .line 2269
    .line 2270
    move-object v5, v12

    .line 2271
    move-object/from16 v3, v31

    .line 2272
    .line 2273
    move-object/from16 v4, v32

    .line 2274
    .line 2275
    move v12, v2

    .line 2276
    move-object/from16 v2, v23

    .line 2277
    .line 2278
    goto/16 :goto_a

    .line 2279
    .line 2280
    :cond_3c
    move-object/from16 v8, v19

    .line 2281
    .line 2282
    const-wide/16 v2, 0x0

    .line 2283
    .line 2284
    move-wide v14, v2

    .line 2285
    move/from16 v4, v17

    .line 2286
    .line 2287
    const/4 v5, 0x0

    .line 2288
    :goto_29
    if-ge v5, v4, :cond_40

    .line 2289
    .line 2290
    iget-object v7, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2291
    .line 2292
    check-cast v7, Lcom/google/android/gms/internal/measurement/O1;

    .line 2293
    .line 2294
    invoke-virtual {v7, v5}, Lcom/google/android/gms/internal/measurement/O1;->u(I)Lcom/google/android/gms/internal/measurement/J1;

    .line 2295
    .line 2296
    .line 2297
    move-result-object v7

    .line 2298
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1;->I()Ljava/lang/String;

    .line 2299
    .line 2300
    .line 2301
    move-result-object v9

    .line 2302
    invoke-virtual {v11, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2303
    .line 2304
    .line 2305
    move-result v9

    .line 2306
    if-eqz v9, :cond_3e

    .line 2307
    .line 2308
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 2309
    .line 2310
    .line 2311
    invoke-static {v7, v10}, LRe/j4;->x(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/L1;

    .line 2312
    .line 2313
    .line 2314
    move-result-object v9

    .line 2315
    if-eqz v9, :cond_3e

    .line 2316
    .line 2317
    invoke-virtual {v0, v5}, Lcom/google/android/gms/internal/measurement/O1$a;->w(I)V

    .line 2318
    .line 2319
    .line 2320
    add-int/lit8 v4, v4, -0x1

    .line 2321
    .line 2322
    add-int/lit8 v5, v5, -0x1

    .line 2323
    .line 2324
    :cond_3d
    :goto_2a
    const/16 v27, 0x1

    .line 2325
    .line 2326
    goto :goto_2c

    .line 2327
    :cond_3e
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 2328
    .line 2329
    .line 2330
    invoke-static {v7, v8}, LRe/j4;->x(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/L1;

    .line 2331
    .line 2332
    .line 2333
    move-result-object v7

    .line 2334
    if-eqz v7, :cond_3d

    .line 2335
    .line 2336
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/L1;->O()Z

    .line 2337
    .line 2338
    .line 2339
    move-result v9

    .line 2340
    if-eqz v9, :cond_3f

    .line 2341
    .line 2342
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/L1;->F()J

    .line 2343
    .line 2344
    .line 2345
    move-result-wide v16

    .line 2346
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2347
    .line 2348
    .line 2349
    move-result-object v7

    .line 2350
    goto :goto_2b

    .line 2351
    :cond_3f
    const/4 v7, 0x0

    .line 2352
    :goto_2b
    if-eqz v7, :cond_3d

    .line 2353
    .line 2354
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 2355
    .line 2356
    .line 2357
    move-result-wide v16

    .line 2358
    cmp-long v9, v16, v2

    .line 2359
    .line 2360
    if-lez v9, :cond_3d

    .line 2361
    .line 2362
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 2363
    .line 2364
    .line 2365
    move-result-wide v16

    .line 2366
    add-long v14, v14, v16

    .line 2367
    .line 2368
    goto :goto_2a

    .line 2369
    :goto_2c
    add-int/lit8 v5, v5, 0x1

    .line 2370
    .line 2371
    goto :goto_29

    .line 2372
    :cond_40
    const/4 v9, 0x0

    .line 2373
    invoke-virtual {v1, v0, v14, v15, v9}, LRe/c4;->x(Lcom/google/android/gms/internal/measurement/O1$a;JZ)V

    .line 2374
    .line 2375
    .line 2376
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1$a;->v()Ljava/util/List;

    .line 2377
    .line 2378
    .line 2379
    move-result-object v4

    .line 2380
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2381
    .line 2382
    .line 2383
    move-result-object v4

    .line 2384
    :cond_41
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 2385
    .line 2386
    .line 2387
    move-result v5
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_1

    .line 2388
    const-string v7, "_se"

    .line 2389
    .line 2390
    if-eqz v5, :cond_42

    .line 2391
    .line 2392
    :try_start_22
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2393
    .line 2394
    .line 2395
    move-result-object v5

    .line 2396
    check-cast v5, Lcom/google/android/gms/internal/measurement/J1;

    .line 2397
    .line 2398
    const-string v8, "_s"

    .line 2399
    .line 2400
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/J1;->I()Ljava/lang/String;

    .line 2401
    .line 2402
    .line 2403
    move-result-object v5

    .line 2404
    invoke-virtual {v8, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2405
    .line 2406
    .line 2407
    move-result v5

    .line 2408
    if-eqz v5, :cond_41

    .line 2409
    .line 2410
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 2411
    .line 2412
    .line 2413
    move-result-object v4

    .line 2414
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1$a;->f0()Ljava/lang/String;

    .line 2415
    .line 2416
    .line 2417
    move-result-object v5

    .line 2418
    invoke-virtual {v4, v5, v7}, LRe/o;->o0(Ljava/lang/String;Ljava/lang/String;)V

    .line 2419
    .line 2420
    .line 2421
    :cond_42
    const-string v4, "_sid"

    .line 2422
    .line 2423
    invoke-static {v0, v4}, LRe/j4;->p(Lcom/google/android/gms/internal/measurement/O1$a;Ljava/lang/String;)I

    .line 2424
    .line 2425
    .line 2426
    move-result v4

    .line 2427
    if-ltz v4, :cond_43

    .line 2428
    .line 2429
    const/4 v9, 0x1

    .line 2430
    invoke-virtual {v1, v0, v14, v15, v9}, LRe/c4;->x(Lcom/google/android/gms/internal/measurement/O1$a;JZ)V

    .line 2431
    .line 2432
    .line 2433
    goto :goto_2d

    .line 2434
    :cond_43
    invoke-static {v0, v7}, LRe/j4;->p(Lcom/google/android/gms/internal/measurement/O1$a;Ljava/lang/String;)I

    .line 2435
    .line 2436
    .line 2437
    move-result v4

    .line 2438
    if-ltz v4, :cond_44

    .line 2439
    .line 2440
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2441
    .line 2442
    .line 2443
    iget-object v5, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2444
    .line 2445
    check-cast v5, Lcom/google/android/gms/internal/measurement/O1;

    .line 2446
    .line 2447
    invoke-static {v5, v4}, Lcom/google/android/gms/internal/measurement/O1;->l0(Lcom/google/android/gms/internal/measurement/O1;I)V

    .line 2448
    .line 2449
    .line 2450
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 2451
    .line 2452
    .line 2453
    move-result-object v4

    .line 2454
    invoke-virtual {v4}, LRe/m0;->s()LRe/o0;

    .line 2455
    .line 2456
    .line 2457
    move-result-object v4

    .line 2458
    const-string v5, "Session engagement user property is in the bundle without session ID. appId"

    .line 2459
    .line 2460
    iget-object v7, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2461
    .line 2462
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 2463
    .line 2464
    .line 2465
    move-result-object v7

    .line 2466
    invoke-static {v7}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 2467
    .line 2468
    .line 2469
    move-result-object v7

    .line 2470
    invoke-virtual {v4, v7, v5}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2471
    .line 2472
    .line 2473
    :cond_44
    :goto_2d
    iget-object v4, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2474
    .line 2475
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 2476
    .line 2477
    .line 2478
    move-result-object v4

    .line 2479
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 2480
    .line 2481
    .line 2482
    move-result-object v5

    .line 2483
    invoke-virtual {v5}, LRe/O0;->g()V

    .line 2484
    .line 2485
    .line 2486
    invoke-virtual {v1}, LRe/c4;->j0()V

    .line 2487
    .line 2488
    .line 2489
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 2490
    .line 2491
    .line 2492
    move-result-object v5

    .line 2493
    invoke-virtual {v5, v4}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 2494
    .line 2495
    .line 2496
    move-result-object v5

    .line 2497
    if-nez v5, :cond_45

    .line 2498
    .line 2499
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 2500
    .line 2501
    .line 2502
    move-result-object v5

    .line 2503
    invoke-virtual {v5}, LRe/m0;->s()LRe/o0;

    .line 2504
    .line 2505
    .line 2506
    move-result-object v5

    .line 2507
    const-string v7, "Cannot fix consent fields without appInfo. appId"

    .line 2508
    .line 2509
    invoke-static {v4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 2510
    .line 2511
    .line 2512
    move-result-object v4

    .line 2513
    invoke-virtual {v5, v4, v7}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2514
    .line 2515
    .line 2516
    goto :goto_2e

    .line 2517
    :cond_45
    invoke-virtual {v1, v5, v0}, LRe/c4;->s(LRe/P;Lcom/google/android/gms/internal/measurement/O1$a;)V

    .line 2518
    .line 2519
    .line 2520
    :goto_2e
    iget-object v4, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2521
    .line 2522
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 2523
    .line 2524
    .line 2525
    move-result-object v4

    .line 2526
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 2527
    .line 2528
    .line 2529
    move-result-object v5

    .line 2530
    invoke-virtual {v5}, LRe/O0;->g()V

    .line 2531
    .line 2532
    .line 2533
    invoke-virtual {v1}, LRe/c4;->j0()V

    .line 2534
    .line 2535
    .line 2536
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 2537
    .line 2538
    .line 2539
    move-result-object v5

    .line 2540
    invoke-virtual {v5, v4}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 2541
    .line 2542
    .line 2543
    move-result-object v5

    .line 2544
    if-nez v5, :cond_46

    .line 2545
    .line 2546
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 2547
    .line 2548
    .line 2549
    move-result-object v5

    .line 2550
    invoke-virtual {v5}, LRe/m0;->u()LRe/o0;

    .line 2551
    .line 2552
    .line 2553
    move-result-object v5

    .line 2554
    const-string v7, "Cannot populate ad_campaign_info without appInfo. appId"

    .line 2555
    .line 2556
    invoke-static {v4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 2557
    .line 2558
    .line 2559
    move-result-object v4

    .line 2560
    invoke-virtual {v5, v4, v7}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2561
    .line 2562
    .line 2563
    goto :goto_2f

    .line 2564
    :cond_46
    invoke-virtual {v1, v5, v0}, LRe/c4;->Q(LRe/P;Lcom/google/android/gms/internal/measurement/O1$a;)V

    .line 2565
    .line 2566
    .line 2567
    :goto_2f
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2568
    .line 2569
    .line 2570
    iget-object v4, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2571
    .line 2572
    check-cast v4, Lcom/google/android/gms/internal/measurement/O1;

    .line 2573
    .line 2574
    const-wide v7, 0x7fffffffffffffffL

    .line 2575
    .line 2576
    .line 2577
    .line 2578
    .line 2579
    invoke-static {v4, v7, v8}, Lcom/google/android/gms/internal/measurement/O1;->J1(Lcom/google/android/gms/internal/measurement/O1;J)V

    .line 2580
    .line 2581
    .line 2582
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2583
    .line 2584
    .line 2585
    iget-object v4, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2586
    .line 2587
    check-cast v4, Lcom/google/android/gms/internal/measurement/O1;

    .line 2588
    .line 2589
    const-wide/high16 v7, -0x8000000000000000L

    .line 2590
    .line 2591
    invoke-static {v4, v7, v8}, Lcom/google/android/gms/internal/measurement/O1;->q1(Lcom/google/android/gms/internal/measurement/O1;J)V

    .line 2592
    .line 2593
    .line 2594
    const/4 v4, 0x0

    .line 2595
    :goto_30
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1$a;->y()I

    .line 2596
    .line 2597
    .line 2598
    move-result v5

    .line 2599
    if-ge v4, v5, :cond_49

    .line 2600
    .line 2601
    iget-object v5, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2602
    .line 2603
    check-cast v5, Lcom/google/android/gms/internal/measurement/O1;

    .line 2604
    .line 2605
    invoke-virtual {v5, v4}, Lcom/google/android/gms/internal/measurement/O1;->u(I)Lcom/google/android/gms/internal/measurement/J1;

    .line 2606
    .line 2607
    .line 2608
    move-result-object v5

    .line 2609
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/J1;->F()J

    .line 2610
    .line 2611
    .line 2612
    move-result-wide v7

    .line 2613
    iget-object v9, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2614
    .line 2615
    check-cast v9, Lcom/google/android/gms/internal/measurement/O1;

    .line 2616
    .line 2617
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/O1;->g2()J

    .line 2618
    .line 2619
    .line 2620
    move-result-wide v9

    .line 2621
    cmp-long v7, v7, v9

    .line 2622
    .line 2623
    if-gez v7, :cond_47

    .line 2624
    .line 2625
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/J1;->F()J

    .line 2626
    .line 2627
    .line 2628
    move-result-wide v7

    .line 2629
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2630
    .line 2631
    .line 2632
    iget-object v9, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2633
    .line 2634
    check-cast v9, Lcom/google/android/gms/internal/measurement/O1;

    .line 2635
    .line 2636
    invoke-static {v9, v7, v8}, Lcom/google/android/gms/internal/measurement/O1;->J1(Lcom/google/android/gms/internal/measurement/O1;J)V

    .line 2637
    .line 2638
    .line 2639
    :cond_47
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/J1;->F()J

    .line 2640
    .line 2641
    .line 2642
    move-result-wide v7

    .line 2643
    iget-object v9, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2644
    .line 2645
    check-cast v9, Lcom/google/android/gms/internal/measurement/O1;

    .line 2646
    .line 2647
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/O1;->X1()J

    .line 2648
    .line 2649
    .line 2650
    move-result-wide v9

    .line 2651
    cmp-long v7, v7, v9

    .line 2652
    .line 2653
    if-lez v7, :cond_48

    .line 2654
    .line 2655
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/J1;->F()J

    .line 2656
    .line 2657
    .line 2658
    move-result-wide v7

    .line 2659
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2660
    .line 2661
    .line 2662
    iget-object v5, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2663
    .line 2664
    check-cast v5, Lcom/google/android/gms/internal/measurement/O1;

    .line 2665
    .line 2666
    invoke-static {v5, v7, v8}, Lcom/google/android/gms/internal/measurement/O1;->q1(Lcom/google/android/gms/internal/measurement/O1;J)V

    .line 2667
    .line 2668
    .line 2669
    :cond_48
    add-int/lit8 v4, v4, 0x1

    .line 2670
    .line 2671
    goto :goto_30

    .line 2672
    :cond_49
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1$a;->b0()V

    .line 2673
    .line 2674
    .line 2675
    iget-object v4, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2676
    .line 2677
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 2678
    .line 2679
    .line 2680
    move-result-object v4

    .line 2681
    invoke-virtual {v1, v4}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 2682
    .line 2683
    .line 2684
    move-result-object v4

    .line 2685
    iget-object v5, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2686
    .line 2687
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/O1;->O()Ljava/lang/String;

    .line 2688
    .line 2689
    .line 2690
    move-result-object v5

    .line 2691
    const/16 v7, 0x64

    .line 2692
    .line 2693
    invoke-static {v7, v5}, LRe/y1;->c(ILjava/lang/String;)LRe/y1;

    .line 2694
    .line 2695
    .line 2696
    move-result-object v5

    .line 2697
    invoke-virtual {v4, v5}, LRe/y1;->d(LRe/y1;)LRe/y1;

    .line 2698
    .line 2699
    .line 2700
    move-result-object v4

    .line 2701
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 2702
    .line 2703
    .line 2704
    move-result-object v5

    .line 2705
    iget-object v7, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2706
    .line 2707
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 2708
    .line 2709
    .line 2710
    move-result-object v7

    .line 2711
    invoke-virtual {v5, v7}, LRe/o;->l0(Ljava/lang/String;)LRe/y1;

    .line 2712
    .line 2713
    .line 2714
    move-result-object v5

    .line 2715
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 2716
    .line 2717
    .line 2718
    move-result-object v7

    .line 2719
    iget-object v8, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2720
    .line 2721
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 2722
    .line 2723
    .line 2724
    move-result-object v8

    .line 2725
    invoke-virtual {v7, v8, v4}, LRe/o;->J(Ljava/lang/String;LRe/y1;)V

    .line 2726
    .line 2727
    .line 2728
    invoke-virtual {v4}, LRe/y1;->m()Z

    .line 2729
    .line 2730
    .line 2731
    move-result v7

    .line 2732
    if-nez v7, :cond_4a

    .line 2733
    .line 2734
    invoke-virtual {v5}, LRe/y1;->m()Z

    .line 2735
    .line 2736
    .line 2737
    move-result v7

    .line 2738
    if-eqz v7, :cond_4a

    .line 2739
    .line 2740
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 2741
    .line 2742
    .line 2743
    move-result-object v5

    .line 2744
    iget-object v7, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2745
    .line 2746
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 2747
    .line 2748
    .line 2749
    move-result-object v7

    .line 2750
    invoke-virtual {v5, v7}, LRe/o;->t0(Ljava/lang/String;)V

    .line 2751
    .line 2752
    .line 2753
    goto :goto_31

    .line 2754
    :cond_4a
    invoke-virtual {v4}, LRe/y1;->m()Z

    .line 2755
    .line 2756
    .line 2757
    move-result v7

    .line 2758
    if-eqz v7, :cond_4b

    .line 2759
    .line 2760
    invoke-virtual {v5}, LRe/y1;->m()Z

    .line 2761
    .line 2762
    .line 2763
    move-result v5

    .line 2764
    if-nez v5, :cond_4b

    .line 2765
    .line 2766
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 2767
    .line 2768
    .line 2769
    move-result-object v5

    .line 2770
    iget-object v7, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2771
    .line 2772
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 2773
    .line 2774
    .line 2775
    move-result-object v7

    .line 2776
    invoke-virtual {v5, v7}, LRe/o;->u0(Ljava/lang/String;)V

    .line 2777
    .line 2778
    .line 2779
    :cond_4b
    :goto_31
    sget-object v5, LRe/y1$a;->zza:LRe/y1$a;

    .line 2780
    .line 2781
    invoke-virtual {v4, v5}, LRe/y1;->i(LRe/y1$a;)Z

    .line 2782
    .line 2783
    .line 2784
    move-result v7

    .line 2785
    if-nez v7, :cond_4c

    .line 2786
    .line 2787
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2788
    .line 2789
    .line 2790
    iget-object v7, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2791
    .line 2792
    check-cast v7, Lcom/google/android/gms/internal/measurement/O1;

    .line 2793
    .line 2794
    invoke-static {v7}, Lcom/google/android/gms/internal/measurement/O1;->M1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 2795
    .line 2796
    .line 2797
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2798
    .line 2799
    .line 2800
    iget-object v7, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2801
    .line 2802
    check-cast v7, Lcom/google/android/gms/internal/measurement/O1;

    .line 2803
    .line 2804
    invoke-static {v7}, Lcom/google/android/gms/internal/measurement/O1;->y1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 2805
    .line 2806
    .line 2807
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2808
    .line 2809
    .line 2810
    iget-object v7, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2811
    .line 2812
    check-cast v7, Lcom/google/android/gms/internal/measurement/O1;

    .line 2813
    .line 2814
    invoke-static {v7}, Lcom/google/android/gms/internal/measurement/O1;->j1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 2815
    .line 2816
    .line 2817
    :cond_4c
    invoke-virtual {v4}, LRe/y1;->m()Z

    .line 2818
    .line 2819
    .line 2820
    move-result v7

    .line 2821
    if-nez v7, :cond_4d

    .line 2822
    .line 2823
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2824
    .line 2825
    .line 2826
    iget-object v7, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2827
    .line 2828
    check-cast v7, Lcom/google/android/gms/internal/measurement/O1;

    .line 2829
    .line 2830
    invoke-static {v7}, Lcom/google/android/gms/internal/measurement/O1;->k0(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 2831
    .line 2832
    .line 2833
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2834
    .line 2835
    .line 2836
    iget-object v7, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2837
    .line 2838
    check-cast v7, Lcom/google/android/gms/internal/measurement/O1;

    .line 2839
    .line 2840
    invoke-static {v7}, Lcom/google/android/gms/internal/measurement/O1;->Q1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 2841
    .line 2842
    .line 2843
    :cond_4d
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 2844
    .line 2845
    .line 2846
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 2847
    .line 2848
    .line 2849
    move-result-object v7

    .line 2850
    iget-object v8, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2851
    .line 2852
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 2853
    .line 2854
    .line 2855
    move-result-object v8

    .line 2856
    sget-object v9, LRe/I;->U0:LRe/S;

    .line 2857
    .line 2858
    invoke-virtual {v7, v8, v9}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 2859
    .line 2860
    .line 2861
    move-result v7

    .line 2862
    if-eqz v7, :cond_56

    .line 2863
    .line 2864
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 2865
    .line 2866
    .line 2867
    iget-object v7, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2868
    .line 2869
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 2870
    .line 2871
    .line 2872
    move-result-object v7

    .line 2873
    invoke-static {v7}, LRe/o4;->j0(Ljava/lang/String;)Z

    .line 2874
    .line 2875
    .line 2876
    move-result v7

    .line 2877
    if-eqz v7, :cond_56

    .line 2878
    .line 2879
    iget-object v7, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2880
    .line 2881
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 2882
    .line 2883
    .line 2884
    move-result-object v7

    .line 2885
    invoke-virtual {v1, v7}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 2886
    .line 2887
    .line 2888
    move-result-object v7

    .line 2889
    invoke-virtual {v7, v5}, LRe/y1;->i(LRe/y1$a;)Z

    .line 2890
    .line 2891
    .line 2892
    move-result v5

    .line 2893
    if-eqz v5, :cond_56

    .line 2894
    .line 2895
    iget-object v5, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2896
    .line 2897
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/O1;->d0()Z

    .line 2898
    .line 2899
    .line 2900
    move-result v5

    .line 2901
    if-eqz v5, :cond_56

    .line 2902
    .line 2903
    const/4 v5, 0x0

    .line 2904
    :goto_32
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1$a;->y()I

    .line 2905
    .line 2906
    .line 2907
    move-result v7

    .line 2908
    if-ge v5, v7, :cond_56

    .line 2909
    .line 2910
    iget-object v7, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2911
    .line 2912
    check-cast v7, Lcom/google/android/gms/internal/measurement/O1;

    .line 2913
    .line 2914
    invoke-virtual {v7, v5}, Lcom/google/android/gms/internal/measurement/O1;->u(I)Lcom/google/android/gms/internal/measurement/J1;

    .line 2915
    .line 2916
    .line 2917
    move-result-object v7

    .line 2918
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 2919
    .line 2920
    .line 2921
    move-result-object v7

    .line 2922
    check-cast v7, Lcom/google/android/gms/internal/measurement/J1$a;

    .line 2923
    .line 2924
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->s()Ljava/util/List;

    .line 2925
    .line 2926
    .line 2927
    move-result-object v8

    .line 2928
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2929
    .line 2930
    .line 2931
    move-result-object v8

    .line 2932
    :cond_4e
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 2933
    .line 2934
    .line 2935
    move-result v9

    .line 2936
    if-eqz v9, :cond_55

    .line 2937
    .line 2938
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2939
    .line 2940
    .line 2941
    move-result-object v9

    .line 2942
    check-cast v9, Lcom/google/android/gms/internal/measurement/L1;

    .line 2943
    .line 2944
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 2945
    .line 2946
    .line 2947
    move-result-object v9

    .line 2948
    invoke-virtual {v13, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2949
    .line 2950
    .line 2951
    move-result v9

    .line 2952
    if-eqz v9, :cond_4e

    .line 2953
    .line 2954
    iget-object v8, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2955
    .line 2956
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/O1;->t()I

    .line 2957
    .line 2958
    .line 2959
    move-result v8

    .line 2960
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 2961
    .line 2962
    .line 2963
    move-result-object v9

    .line 2964
    iget-object v10, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2965
    .line 2966
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 2967
    .line 2968
    .line 2969
    move-result-object v10

    .line 2970
    sget-object v11, LRe/I;->j0:LRe/S;

    .line 2971
    .line 2972
    invoke-virtual {v9, v10, v11}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 2973
    .line 2974
    .line 2975
    move-result v9

    .line 2976
    if-lt v8, v9, :cond_53

    .line 2977
    .line 2978
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 2979
    .line 2980
    .line 2981
    move-result-object v8

    .line 2982
    iget-object v9, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 2983
    .line 2984
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 2985
    .line 2986
    .line 2987
    move-result-object v9

    .line 2988
    sget-object v10, LRe/I;->w0:LRe/S;

    .line 2989
    .line 2990
    invoke-virtual {v8, v9, v10}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 2991
    .line 2992
    .line 2993
    move-result v8
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_1

    .line 2994
    iget-object v9, v1, LRe/c4;->Q:Ljava/util/LinkedList;

    .line 2995
    .line 2996
    const-string v10, "Generated trigger URI. appId, uri"

    .line 2997
    .line 2998
    const-string v11, "_tr"

    .line 2999
    .line 3000
    const-string v12, "_tu"

    .line 3001
    .line 3002
    if-lez v8, :cond_51

    .line 3003
    .line 3004
    :try_start_23
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 3005
    .line 3006
    .line 3007
    move-result-object v29

    .line 3008
    invoke-virtual {v1}, LRe/c4;->l0()J

    .line 3009
    .line 3010
    .line 3011
    move-result-wide v30

    .line 3012
    iget-object v14, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3013
    .line 3014
    invoke-virtual {v14}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3015
    .line 3016
    .line 3017
    move-result-object v32

    .line 3018
    const/16 v33, 0x0

    .line 3019
    .line 3020
    const/16 v34, 0x0

    .line 3021
    .line 3022
    const/16 v35, 0x0

    .line 3023
    .line 3024
    const/16 v36, 0x1

    .line 3025
    .line 3026
    invoke-virtual/range {v29 .. v36}, LRe/o;->w(JLjava/lang/String;ZZZZ)LRe/s;

    .line 3027
    .line 3028
    .line 3029
    move-result-object v14

    .line 3030
    iget-wide v14, v14, LRe/s;->g:J

    .line 3031
    .line 3032
    move-wide/from16 p1, v2

    .line 3033
    .line 3034
    int-to-long v2, v8

    .line 3035
    cmp-long v2, v14, v2

    .line 3036
    .line 3037
    if-lez v2, :cond_4f

    .line 3038
    .line 3039
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 3040
    .line 3041
    .line 3042
    move-result-object v2

    .line 3043
    const-string v3, "_tnr"

    .line 3044
    .line 3045
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 3046
    .line 3047
    .line 3048
    const-wide/16 v8, 0x1

    .line 3049
    .line 3050
    invoke-virtual {v2, v8, v9}, Lcom/google/android/gms/internal/measurement/L1$a;->m(J)V

    .line 3051
    .line 3052
    .line 3053
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 3054
    .line 3055
    .line 3056
    move-result-object v2

    .line 3057
    check-cast v2, Lcom/google/android/gms/internal/measurement/L1;

    .line 3058
    .line 3059
    invoke-virtual {v7, v2}, Lcom/google/android/gms/internal/measurement/J1$a;->n(Lcom/google/android/gms/internal/measurement/L1;)V

    .line 3060
    .line 3061
    .line 3062
    goto/16 :goto_35

    .line 3063
    .line 3064
    :cond_4f
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 3065
    .line 3066
    .line 3067
    move-result-object v2

    .line 3068
    iget-object v3, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3069
    .line 3070
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3071
    .line 3072
    .line 3073
    move-result-object v3

    .line 3074
    sget-object v8, LRe/I;->W0:LRe/S;

    .line 3075
    .line 3076
    invoke-virtual {v2, v3, v8}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 3077
    .line 3078
    .line 3079
    move-result v2

    .line 3080
    if-eqz v2, :cond_50

    .line 3081
    .line 3082
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 3083
    .line 3084
    .line 3085
    move-result-object v2

    .line 3086
    invoke-virtual {v2}, LRe/o4;->t0()Ljava/lang/String;

    .line 3087
    .line 3088
    .line 3089
    move-result-object v2

    .line 3090
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 3091
    .line 3092
    .line 3093
    move-result-object v3

    .line 3094
    invoke-virtual {v3, v12}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 3095
    .line 3096
    .line 3097
    invoke-virtual {v3, v2}, Lcom/google/android/gms/internal/measurement/L1$a;->o(Ljava/lang/String;)V

    .line 3098
    .line 3099
    .line 3100
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 3101
    .line 3102
    .line 3103
    move-result-object v3

    .line 3104
    check-cast v3, Lcom/google/android/gms/internal/measurement/L1;

    .line 3105
    .line 3106
    invoke-virtual {v7, v3}, Lcom/google/android/gms/internal/measurement/J1$a;->n(Lcom/google/android/gms/internal/measurement/L1;)V

    .line 3107
    .line 3108
    .line 3109
    goto :goto_33

    .line 3110
    :cond_50
    const/4 v2, 0x0

    .line 3111
    :goto_33
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 3112
    .line 3113
    .line 3114
    move-result-object v3

    .line 3115
    invoke-virtual {v3, v11}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 3116
    .line 3117
    .line 3118
    const-wide/16 v11, 0x1

    .line 3119
    .line 3120
    invoke-virtual {v3, v11, v12}, Lcom/google/android/gms/internal/measurement/L1$a;->m(J)V

    .line 3121
    .line 3122
    .line 3123
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 3124
    .line 3125
    .line 3126
    move-result-object v3

    .line 3127
    check-cast v3, Lcom/google/android/gms/internal/measurement/L1;

    .line 3128
    .line 3129
    invoke-virtual {v7, v3}, Lcom/google/android/gms/internal/measurement/J1$a;->n(Lcom/google/android/gms/internal/measurement/L1;)V

    .line 3130
    .line 3131
    .line 3132
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 3133
    .line 3134
    .line 3135
    move-result-object v3

    .line 3136
    iget-object v8, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3137
    .line 3138
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3139
    .line 3140
    .line 3141
    move-result-object v8

    .line 3142
    invoke-virtual {v3, v8, v0, v7, v2}, LRe/j4;->s(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/O1$a;Lcom/google/android/gms/internal/measurement/J1$a;Ljava/lang/String;)LRe/O3;

    .line 3143
    .line 3144
    .line 3145
    move-result-object v2

    .line 3146
    if-eqz v2, :cond_54

    .line 3147
    .line 3148
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 3149
    .line 3150
    .line 3151
    move-result-object v3

    .line 3152
    invoke-virtual {v3}, LRe/m0;->t()LRe/o0;

    .line 3153
    .line 3154
    .line 3155
    move-result-object v3

    .line 3156
    iget-object v8, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3157
    .line 3158
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3159
    .line 3160
    .line 3161
    move-result-object v8

    .line 3162
    iget-object v11, v2, LRe/O3;->a:Ljava/lang/String;

    .line 3163
    .line 3164
    invoke-virtual {v3, v10, v8, v11}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 3165
    .line 3166
    .line 3167
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 3168
    .line 3169
    .line 3170
    move-result-object v3

    .line 3171
    iget-object v8, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3172
    .line 3173
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3174
    .line 3175
    .line 3176
    move-result-object v8

    .line 3177
    invoke-virtual {v3, v8, v2}, LRe/o;->K(Ljava/lang/String;LRe/O3;)V

    .line 3178
    .line 3179
    .line 3180
    iget-object v2, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3181
    .line 3182
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3183
    .line 3184
    .line 3185
    move-result-object v2

    .line 3186
    invoke-virtual {v9, v2}, Ljava/util/LinkedList;->contains(Ljava/lang/Object;)Z

    .line 3187
    .line 3188
    .line 3189
    move-result v2

    .line 3190
    if-nez v2, :cond_54

    .line 3191
    .line 3192
    iget-object v2, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3193
    .line 3194
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3195
    .line 3196
    .line 3197
    move-result-object v2

    .line 3198
    invoke-virtual {v9, v2}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 3199
    .line 3200
    .line 3201
    goto/16 :goto_35

    .line 3202
    .line 3203
    :cond_51
    move-wide/from16 p1, v2

    .line 3204
    .line 3205
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 3206
    .line 3207
    .line 3208
    move-result-object v2

    .line 3209
    iget-object v3, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3210
    .line 3211
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3212
    .line 3213
    .line 3214
    move-result-object v3

    .line 3215
    sget-object v8, LRe/I;->W0:LRe/S;

    .line 3216
    .line 3217
    invoke-virtual {v2, v3, v8}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 3218
    .line 3219
    .line 3220
    move-result v2

    .line 3221
    if-eqz v2, :cond_52

    .line 3222
    .line 3223
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 3224
    .line 3225
    .line 3226
    move-result-object v2

    .line 3227
    invoke-virtual {v2}, LRe/o4;->t0()Ljava/lang/String;

    .line 3228
    .line 3229
    .line 3230
    move-result-object v2

    .line 3231
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 3232
    .line 3233
    .line 3234
    move-result-object v3

    .line 3235
    invoke-virtual {v3, v12}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 3236
    .line 3237
    .line 3238
    invoke-virtual {v3, v2}, Lcom/google/android/gms/internal/measurement/L1$a;->o(Ljava/lang/String;)V

    .line 3239
    .line 3240
    .line 3241
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 3242
    .line 3243
    .line 3244
    move-result-object v3

    .line 3245
    check-cast v3, Lcom/google/android/gms/internal/measurement/L1;

    .line 3246
    .line 3247
    invoke-virtual {v7, v3}, Lcom/google/android/gms/internal/measurement/J1$a;->n(Lcom/google/android/gms/internal/measurement/L1;)V

    .line 3248
    .line 3249
    .line 3250
    goto :goto_34

    .line 3251
    :cond_52
    const/4 v2, 0x0

    .line 3252
    :goto_34
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 3253
    .line 3254
    .line 3255
    move-result-object v3

    .line 3256
    invoke-virtual {v3, v11}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 3257
    .line 3258
    .line 3259
    const-wide/16 v11, 0x1

    .line 3260
    .line 3261
    invoke-virtual {v3, v11, v12}, Lcom/google/android/gms/internal/measurement/L1$a;->m(J)V

    .line 3262
    .line 3263
    .line 3264
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 3265
    .line 3266
    .line 3267
    move-result-object v3

    .line 3268
    check-cast v3, Lcom/google/android/gms/internal/measurement/L1;

    .line 3269
    .line 3270
    invoke-virtual {v7, v3}, Lcom/google/android/gms/internal/measurement/J1$a;->n(Lcom/google/android/gms/internal/measurement/L1;)V

    .line 3271
    .line 3272
    .line 3273
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 3274
    .line 3275
    .line 3276
    move-result-object v3

    .line 3277
    iget-object v8, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3278
    .line 3279
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3280
    .line 3281
    .line 3282
    move-result-object v8

    .line 3283
    invoke-virtual {v3, v8, v0, v7, v2}, LRe/j4;->s(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/O1$a;Lcom/google/android/gms/internal/measurement/J1$a;Ljava/lang/String;)LRe/O3;

    .line 3284
    .line 3285
    .line 3286
    move-result-object v2

    .line 3287
    if-eqz v2, :cond_54

    .line 3288
    .line 3289
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 3290
    .line 3291
    .line 3292
    move-result-object v3

    .line 3293
    invoke-virtual {v3}, LRe/m0;->t()LRe/o0;

    .line 3294
    .line 3295
    .line 3296
    move-result-object v3

    .line 3297
    iget-object v8, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3298
    .line 3299
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3300
    .line 3301
    .line 3302
    move-result-object v8

    .line 3303
    iget-object v11, v2, LRe/O3;->a:Ljava/lang/String;

    .line 3304
    .line 3305
    invoke-virtual {v3, v10, v8, v11}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 3306
    .line 3307
    .line 3308
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 3309
    .line 3310
    .line 3311
    move-result-object v3

    .line 3312
    iget-object v8, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3313
    .line 3314
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3315
    .line 3316
    .line 3317
    move-result-object v8

    .line 3318
    invoke-virtual {v3, v8, v2}, LRe/o;->K(Ljava/lang/String;LRe/O3;)V

    .line 3319
    .line 3320
    .line 3321
    iget-object v2, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3322
    .line 3323
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3324
    .line 3325
    .line 3326
    move-result-object v2

    .line 3327
    invoke-virtual {v9, v2}, Ljava/util/LinkedList;->contains(Ljava/lang/Object;)Z

    .line 3328
    .line 3329
    .line 3330
    move-result v2

    .line 3331
    if-nez v2, :cond_54

    .line 3332
    .line 3333
    iget-object v2, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3334
    .line 3335
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3336
    .line 3337
    .line 3338
    move-result-object v2

    .line 3339
    invoke-virtual {v9, v2}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 3340
    .line 3341
    .line 3342
    goto :goto_35

    .line 3343
    :cond_53
    move-wide/from16 p1, v2

    .line 3344
    .line 3345
    :cond_54
    :goto_35
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 3346
    .line 3347
    .line 3348
    move-result-object v2

    .line 3349
    check-cast v2, Lcom/google/android/gms/internal/measurement/J1;

    .line 3350
    .line 3351
    invoke-virtual {v0, v5, v2}, Lcom/google/android/gms/internal/measurement/O1$a;->n(ILcom/google/android/gms/internal/measurement/J1;)V

    .line 3352
    .line 3353
    .line 3354
    goto :goto_36

    .line 3355
    :cond_55
    move-wide/from16 p1, v2

    .line 3356
    .line 3357
    :goto_36
    add-int/lit8 v5, v5, 0x1

    .line 3358
    .line 3359
    move-wide/from16 v2, p1

    .line 3360
    .line 3361
    goto/16 :goto_32

    .line 3362
    .line 3363
    :cond_56
    move-wide/from16 p1, v2

    .line 3364
    .line 3365
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 3366
    .line 3367
    .line 3368
    iget-object v2, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 3369
    .line 3370
    check-cast v2, Lcom/google/android/gms/internal/measurement/O1;

    .line 3371
    .line 3372
    invoke-static {v2}, Lcom/google/android/gms/internal/measurement/O1;->R0(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 3373
    .line 3374
    .line 3375
    invoke-virtual {v1}, LRe/c4;->U()LRe/s4;

    .line 3376
    .line 3377
    .line 3378
    move-result-object v7

    .line 3379
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1$a;->f0()Ljava/lang/String;

    .line 3380
    .line 3381
    .line 3382
    move-result-object v8

    .line 3383
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1$a;->v()Ljava/util/List;

    .line 3384
    .line 3385
    .line 3386
    move-result-object v9

    .line 3387
    iget-object v2, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 3388
    .line 3389
    check-cast v2, Lcom/google/android/gms/internal/measurement/O1;

    .line 3390
    .line 3391
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/O1;->c0()Lcom/google/android/gms/internal/measurement/C3;

    .line 3392
    .line 3393
    .line 3394
    move-result-object v2

    .line 3395
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 3396
    .line 3397
    .line 3398
    move-result-object v10

    .line 3399
    iget-object v2, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 3400
    .line 3401
    check-cast v2, Lcom/google/android/gms/internal/measurement/O1;

    .line 3402
    .line 3403
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/O1;->g2()J

    .line 3404
    .line 3405
    .line 3406
    move-result-wide v2

    .line 3407
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 3408
    .line 3409
    .line 3410
    move-result-object v11

    .line 3411
    iget-object v2, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 3412
    .line 3413
    check-cast v2, Lcom/google/android/gms/internal/measurement/O1;

    .line 3414
    .line 3415
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/O1;->X1()J

    .line 3416
    .line 3417
    .line 3418
    move-result-wide v2

    .line 3419
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 3420
    .line 3421
    .line 3422
    move-result-object v12

    .line 3423
    invoke-virtual {v4}, LRe/y1;->m()Z

    .line 3424
    .line 3425
    .line 3426
    move-result v2

    .line 3427
    const/16 v27, 0x1

    .line 3428
    .line 3429
    xor-int/lit8 v13, v2, 0x1

    .line 3430
    .line 3431
    invoke-virtual/range {v7 .. v13}, LRe/s4;->q(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Z)Ljava/util/ArrayList;

    .line 3432
    .line 3433
    .line 3434
    move-result-object v2

    .line 3435
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/measurement/O1$a;->r(Ljava/util/ArrayList;)V

    .line 3436
    .line 3437
    .line 3438
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 3439
    .line 3440
    .line 3441
    move-result-object v2

    .line 3442
    iget-object v3, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3443
    .line 3444
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3445
    .line 3446
    .line 3447
    move-result-object v3

    .line 3448
    invoke-virtual {v2, v3}, LRe/j;->s(Ljava/lang/String;)Z

    .line 3449
    .line 3450
    .line 3451
    move-result v2

    .line 3452
    if-eqz v2, :cond_6d

    .line 3453
    .line 3454
    new-instance v2, Ljava/util/HashMap;

    .line 3455
    .line 3456
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 3457
    .line 3458
    .line 3459
    new-instance v3, Ljava/util/ArrayList;

    .line 3460
    .line 3461
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 3462
    .line 3463
    .line 3464
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 3465
    .line 3466
    .line 3467
    move-result-object v4

    .line 3468
    invoke-virtual {v4}, LRe/o4;->v0()Ljava/security/SecureRandom;

    .line 3469
    .line 3470
    .line 3471
    move-result-object v4

    .line 3472
    const/4 v5, 0x0

    .line 3473
    :goto_37
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1$a;->y()I

    .line 3474
    .line 3475
    .line 3476
    move-result v7
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_1

    .line 3477
    const-string v8, "events"

    .line 3478
    .line 3479
    if-ge v5, v7, :cond_6b

    .line 3480
    .line 3481
    :try_start_24
    iget-object v7, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 3482
    .line 3483
    check-cast v7, Lcom/google/android/gms/internal/measurement/O1;

    .line 3484
    .line 3485
    invoke-virtual {v7, v5}, Lcom/google/android/gms/internal/measurement/O1;->u(I)Lcom/google/android/gms/internal/measurement/J1;

    .line 3486
    .line 3487
    .line 3488
    move-result-object v7

    .line 3489
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 3490
    .line 3491
    .line 3492
    move-result-object v7

    .line 3493
    check-cast v7, Lcom/google/android/gms/internal/measurement/J1$a;

    .line 3494
    .line 3495
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 3496
    .line 3497
    .line 3498
    move-result-object v9

    .line 3499
    const-string v10, "_ep"

    .line 3500
    .line 3501
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3502
    .line 3503
    .line 3504
    move-result v9
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_1

    .line 3505
    const-string v10, "_efs"

    .line 3506
    .line 3507
    const-string v11, "_sr"

    .line 3508
    .line 3509
    if-eqz v9, :cond_5b

    .line 3510
    .line 3511
    :try_start_25
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 3512
    .line 3513
    .line 3514
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 3515
    .line 3516
    .line 3517
    move-result-object v9

    .line 3518
    check-cast v9, Lcom/google/android/gms/internal/measurement/J1;

    .line 3519
    .line 3520
    const-string v12, "_en"

    .line 3521
    .line 3522
    invoke-static {v9, v12}, LRe/j4;->R(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Ljava/io/Serializable;

    .line 3523
    .line 3524
    .line 3525
    move-result-object v9

    .line 3526
    check-cast v9, Ljava/lang/String;

    .line 3527
    .line 3528
    invoke-virtual {v2, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3529
    .line 3530
    .line 3531
    move-result-object v12

    .line 3532
    check-cast v12, LRe/C;

    .line 3533
    .line 3534
    if-nez v12, :cond_57

    .line 3535
    .line 3536
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 3537
    .line 3538
    .line 3539
    move-result-object v12

    .line 3540
    iget-object v13, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3541
    .line 3542
    invoke-virtual {v13}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3543
    .line 3544
    .line 3545
    move-result-object v13

    .line 3546
    invoke-static {v9}, Lne/m;->h(Ljava/lang/Object;)V

    .line 3547
    .line 3548
    .line 3549
    invoke-virtual {v12, v8, v13, v9}, LRe/o;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LRe/C;

    .line 3550
    .line 3551
    .line 3552
    move-result-object v12

    .line 3553
    if-eqz v12, :cond_57

    .line 3554
    .line 3555
    invoke-virtual {v2, v9, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3556
    .line 3557
    .line 3558
    :cond_57
    if-eqz v12, :cond_5a

    .line 3559
    .line 3560
    iget-object v8, v12, LRe/C;->i:Ljava/lang/Long;

    .line 3561
    .line 3562
    if-nez v8, :cond_5a

    .line 3563
    .line 3564
    iget-object v8, v12, LRe/C;->j:Ljava/lang/Long;

    .line 3565
    .line 3566
    if-eqz v8, :cond_58

    .line 3567
    .line 3568
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 3569
    .line 3570
    .line 3571
    move-result-wide v8

    .line 3572
    const-wide/16 v20, 0x1

    .line 3573
    .line 3574
    cmp-long v8, v8, v20

    .line 3575
    .line 3576
    if-lez v8, :cond_58

    .line 3577
    .line 3578
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 3579
    .line 3580
    .line 3581
    iget-object v8, v12, LRe/C;->j:Ljava/lang/Long;

    .line 3582
    .line 3583
    invoke-static {v7, v11, v8}, LRe/j4;->I(Lcom/google/android/gms/internal/measurement/J1$a;Ljava/lang/String;Ljava/lang/Long;)V

    .line 3584
    .line 3585
    .line 3586
    :cond_58
    iget-object v8, v12, LRe/C;->k:Ljava/lang/Boolean;

    .line 3587
    .line 3588
    if-eqz v8, :cond_59

    .line 3589
    .line 3590
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 3591
    .line 3592
    .line 3593
    move-result v8

    .line 3594
    if-eqz v8, :cond_59

    .line 3595
    .line 3596
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 3597
    .line 3598
    .line 3599
    const-wide/16 v20, 0x1

    .line 3600
    .line 3601
    invoke-static/range {v20 .. v21}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 3602
    .line 3603
    .line 3604
    move-result-object v8

    .line 3605
    invoke-static {v7, v10, v8}, LRe/j4;->I(Lcom/google/android/gms/internal/measurement/J1$a;Ljava/lang/String;Ljava/lang/Long;)V

    .line 3606
    .line 3607
    .line 3608
    :cond_59
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 3609
    .line 3610
    .line 3611
    move-result-object v8

    .line 3612
    check-cast v8, Lcom/google/android/gms/internal/measurement/J1;

    .line 3613
    .line 3614
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 3615
    .line 3616
    .line 3617
    :cond_5a
    invoke-virtual {v0, v5, v7}, Lcom/google/android/gms/internal/measurement/O1$a;->m(ILcom/google/android/gms/internal/measurement/J1$a;)V

    .line 3618
    .line 3619
    .line 3620
    :goto_38
    const-wide/16 v20, 0x1

    .line 3621
    .line 3622
    goto/16 :goto_40

    .line 3623
    .line 3624
    :cond_5b
    invoke-virtual {v1}, LRe/c4;->e0()LRe/G0;

    .line 3625
    .line 3626
    .line 3627
    move-result-object v9

    .line 3628
    iget-object v12, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3629
    .line 3630
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3631
    .line 3632
    .line 3633
    move-result-object v12

    .line 3634
    invoke-virtual {v9, v12}, LRe/G0;->p(Ljava/lang/String;)J

    .line 3635
    .line 3636
    .line 3637
    move-result-wide v12

    .line 3638
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 3639
    .line 3640
    .line 3641
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->q()J

    .line 3642
    .line 3643
    .line 3644
    move-result-wide v14

    .line 3645
    const-wide/32 v16, 0xea60

    .line 3646
    .line 3647
    .line 3648
    mul-long v12, v12, v16

    .line 3649
    .line 3650
    add-long/2addr v14, v12

    .line 3651
    const-wide/32 v16, 0x5265c00

    .line 3652
    .line 3653
    .line 3654
    div-long v14, v14, v16

    .line 3655
    .line 3656
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 3657
    .line 3658
    .line 3659
    move-result-object v9

    .line 3660
    check-cast v9, Lcom/google/android/gms/internal/measurement/J1;

    .line 3661
    .line 3662
    const-string v1, "_dbg"

    .line 3663
    .line 3664
    move-object/from16 p3, v9

    .line 3665
    .line 3666
    const-wide/16 v20, 0x1

    .line 3667
    .line 3668
    invoke-static/range {v20 .. v21}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 3669
    .line 3670
    .line 3671
    move-result-object v9

    .line 3672
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 3673
    .line 3674
    .line 3675
    move-result v19

    .line 3676
    if-nez v19, :cond_5e

    .line 3677
    .line 3678
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/J1;->J()Lcom/google/android/gms/internal/measurement/C3;

    .line 3679
    .line 3680
    .line 3681
    move-result-object v19

    .line 3682
    invoke-interface/range {v19 .. v19}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 3683
    .line 3684
    .line 3685
    move-result-object v19

    .line 3686
    :goto_39
    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->hasNext()Z

    .line 3687
    .line 3688
    .line 3689
    move-result v22

    .line 3690
    if-eqz v22, :cond_5e

    .line 3691
    .line 3692
    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 3693
    .line 3694
    .line 3695
    move-result-object v22

    .line 3696
    check-cast v22, Lcom/google/android/gms/internal/measurement/L1;

    .line 3697
    .line 3698
    move-wide/from16 v23, v12

    .line 3699
    .line 3700
    invoke-virtual/range {v22 .. v22}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 3701
    .line 3702
    .line 3703
    move-result-object v12

    .line 3704
    invoke-virtual {v1, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3705
    .line 3706
    .line 3707
    move-result v12

    .line 3708
    if-eqz v12, :cond_5d

    .line 3709
    .line 3710
    invoke-virtual/range {v22 .. v22}, Lcom/google/android/gms/internal/measurement/L1;->F()J

    .line 3711
    .line 3712
    .line 3713
    move-result-wide v12

    .line 3714
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 3715
    .line 3716
    .line 3717
    move-result-object v1

    .line 3718
    invoke-virtual {v9, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 3719
    .line 3720
    .line 3721
    move-result v1

    .line 3722
    if-nez v1, :cond_5c

    .line 3723
    .line 3724
    goto :goto_3a

    .line 3725
    :cond_5c
    const/4 v9, 0x1

    .line 3726
    goto :goto_3b

    .line 3727
    :cond_5d
    move-wide/from16 v12, v23

    .line 3728
    .line 3729
    goto :goto_39

    .line 3730
    :cond_5e
    move-wide/from16 v23, v12

    .line 3731
    .line 3732
    :goto_3a
    invoke-virtual/range {p0 .. p0}, LRe/c4;->e0()LRe/G0;

    .line 3733
    .line 3734
    .line 3735
    move-result-object v1

    .line 3736
    iget-object v9, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3737
    .line 3738
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3739
    .line 3740
    .line 3741
    move-result-object v9

    .line 3742
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 3743
    .line 3744
    .line 3745
    move-result-object v12

    .line 3746
    invoke-virtual {v1, v9, v12}, LRe/G0;->x(Ljava/lang/String;Ljava/lang/String;)I

    .line 3747
    .line 3748
    .line 3749
    move-result v1

    .line 3750
    move v9, v1

    .line 3751
    :goto_3b
    if-gtz v9, :cond_5f

    .line 3752
    .line 3753
    invoke-virtual/range {p0 .. p0}, LRe/c4;->j()LRe/m0;

    .line 3754
    .line 3755
    .line 3756
    move-result-object v1

    .line 3757
    invoke-virtual {v1}, LRe/m0;->u()LRe/o0;

    .line 3758
    .line 3759
    .line 3760
    move-result-object v1

    .line 3761
    const-string v8, "Sample rate must be positive. event, rate"

    .line 3762
    .line 3763
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 3764
    .line 3765
    .line 3766
    move-result-object v10

    .line 3767
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3768
    .line 3769
    .line 3770
    move-result-object v9

    .line 3771
    invoke-virtual {v1, v8, v10, v9}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 3772
    .line 3773
    .line 3774
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 3775
    .line 3776
    .line 3777
    move-result-object v1

    .line 3778
    check-cast v1, Lcom/google/android/gms/internal/measurement/J1;

    .line 3779
    .line 3780
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 3781
    .line 3782
    .line 3783
    invoke-virtual {v0, v5, v7}, Lcom/google/android/gms/internal/measurement/O1$a;->m(ILcom/google/android/gms/internal/measurement/J1$a;)V

    .line 3784
    .line 3785
    .line 3786
    goto/16 :goto_38

    .line 3787
    .line 3788
    :cond_5f
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 3789
    .line 3790
    .line 3791
    move-result-object v1

    .line 3792
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3793
    .line 3794
    .line 3795
    move-result-object v1

    .line 3796
    check-cast v1, LRe/C;

    .line 3797
    .line 3798
    if-nez v1, :cond_60

    .line 3799
    .line 3800
    invoke-virtual/range {p0 .. p0}, LRe/c4;->a0()LRe/o;

    .line 3801
    .line 3802
    .line 3803
    move-result-object v1

    .line 3804
    iget-object v12, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3805
    .line 3806
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3807
    .line 3808
    .line 3809
    move-result-object v12

    .line 3810
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 3811
    .line 3812
    .line 3813
    move-result-object v13

    .line 3814
    invoke-virtual {v1, v8, v12, v13}, LRe/o;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LRe/C;

    .line 3815
    .line 3816
    .line 3817
    move-result-object v1

    .line 3818
    if-nez v1, :cond_60

    .line 3819
    .line 3820
    invoke-virtual/range {p0 .. p0}, LRe/c4;->j()LRe/m0;

    .line 3821
    .line 3822
    .line 3823
    move-result-object v1

    .line 3824
    invoke-virtual {v1}, LRe/m0;->u()LRe/o0;

    .line 3825
    .line 3826
    .line 3827
    move-result-object v1

    .line 3828
    const-string v8, "Event being bundled has no eventAggregate. appId, eventName"

    .line 3829
    .line 3830
    iget-object v12, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3831
    .line 3832
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3833
    .line 3834
    .line 3835
    move-result-object v12

    .line 3836
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 3837
    .line 3838
    .line 3839
    move-result-object v13

    .line 3840
    invoke-virtual {v1, v8, v12, v13}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 3841
    .line 3842
    .line 3843
    new-instance v29, LRe/C;

    .line 3844
    .line 3845
    iget-object v1, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 3846
    .line 3847
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 3848
    .line 3849
    .line 3850
    move-result-object v30

    .line 3851
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 3852
    .line 3853
    .line 3854
    move-result-object v31

    .line 3855
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->q()J

    .line 3856
    .line 3857
    .line 3858
    move-result-wide v38

    .line 3859
    const/16 v42, 0x0

    .line 3860
    .line 3861
    const/16 v43, 0x0

    .line 3862
    .line 3863
    const/16 v44, 0x0

    .line 3864
    .line 3865
    const/16 v45, 0x0

    .line 3866
    .line 3867
    const-wide/16 v32, 0x1

    .line 3868
    .line 3869
    const-wide/16 v34, 0x1

    .line 3870
    .line 3871
    const-wide/16 v36, 0x1

    .line 3872
    .line 3873
    const-wide/16 v40, 0x0

    .line 3874
    .line 3875
    invoke-direct/range {v29 .. v45}, LRe/C;-><init>(Ljava/lang/String;Ljava/lang/String;JJJJJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V

    .line 3876
    .line 3877
    .line 3878
    move-object/from16 v1, v29

    .line 3879
    .line 3880
    :cond_60
    invoke-virtual/range {p0 .. p0}, LRe/c4;->g0()LRe/j4;

    .line 3881
    .line 3882
    .line 3883
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 3884
    .line 3885
    .line 3886
    move-result-object v8

    .line 3887
    check-cast v8, Lcom/google/android/gms/internal/measurement/J1;

    .line 3888
    .line 3889
    const-string v12, "_eid"

    .line 3890
    .line 3891
    invoke-static {v8, v12}, LRe/j4;->R(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Ljava/io/Serializable;

    .line 3892
    .line 3893
    .line 3894
    move-result-object v8

    .line 3895
    check-cast v8, Ljava/lang/Long;

    .line 3896
    .line 3897
    if-eqz v8, :cond_61

    .line 3898
    .line 3899
    const/4 v12, 0x1

    .line 3900
    :goto_3c
    const/4 v13, 0x1

    .line 3901
    goto :goto_3d

    .line 3902
    :cond_61
    const/4 v12, 0x0

    .line 3903
    goto :goto_3c

    .line 3904
    :goto_3d
    if-ne v9, v13, :cond_64

    .line 3905
    .line 3906
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 3907
    .line 3908
    .line 3909
    move-result-object v8

    .line 3910
    check-cast v8, Lcom/google/android/gms/internal/measurement/J1;

    .line 3911
    .line 3912
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 3913
    .line 3914
    .line 3915
    if-eqz v12, :cond_63

    .line 3916
    .line 3917
    iget-object v8, v1, LRe/C;->i:Ljava/lang/Long;

    .line 3918
    .line 3919
    if-nez v8, :cond_62

    .line 3920
    .line 3921
    iget-object v8, v1, LRe/C;->j:Ljava/lang/Long;

    .line 3922
    .line 3923
    if-nez v8, :cond_62

    .line 3924
    .line 3925
    iget-object v8, v1, LRe/C;->k:Ljava/lang/Boolean;

    .line 3926
    .line 3927
    if-eqz v8, :cond_63

    .line 3928
    .line 3929
    :cond_62
    const/4 v12, 0x0

    .line 3930
    invoke-virtual {v1, v12, v12, v12}, LRe/C;->b(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)LRe/C;

    .line 3931
    .line 3932
    .line 3933
    move-result-object v1

    .line 3934
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 3935
    .line 3936
    .line 3937
    move-result-object v8

    .line 3938
    invoke-virtual {v2, v8, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3939
    .line 3940
    .line 3941
    :cond_63
    invoke-virtual {v0, v5, v7}, Lcom/google/android/gms/internal/measurement/O1$a;->m(ILcom/google/android/gms/internal/measurement/J1$a;)V

    .line 3942
    .line 3943
    .line 3944
    goto/16 :goto_38

    .line 3945
    .line 3946
    :cond_64
    invoke-virtual {v4, v9}, Ljava/util/Random;->nextInt(I)I

    .line 3947
    .line 3948
    .line 3949
    move-result v13

    .line 3950
    if-nez v13, :cond_66

    .line 3951
    .line 3952
    invoke-virtual/range {p0 .. p0}, LRe/c4;->g0()LRe/j4;

    .line 3953
    .line 3954
    .line 3955
    int-to-long v8, v9

    .line 3956
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 3957
    .line 3958
    .line 3959
    move-result-object v10

    .line 3960
    invoke-static {v7, v11, v10}, LRe/j4;->I(Lcom/google/android/gms/internal/measurement/J1$a;Ljava/lang/String;Ljava/lang/Long;)V

    .line 3961
    .line 3962
    .line 3963
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 3964
    .line 3965
    .line 3966
    move-result-object v10

    .line 3967
    check-cast v10, Lcom/google/android/gms/internal/measurement/J1;

    .line 3968
    .line 3969
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 3970
    .line 3971
    .line 3972
    if-eqz v12, :cond_65

    .line 3973
    .line 3974
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 3975
    .line 3976
    .line 3977
    move-result-object v8

    .line 3978
    const/4 v12, 0x0

    .line 3979
    invoke-virtual {v1, v12, v8, v12}, LRe/C;->b(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)LRe/C;

    .line 3980
    .line 3981
    .line 3982
    move-result-object v1

    .line 3983
    :cond_65
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 3984
    .line 3985
    .line 3986
    move-result-object v8

    .line 3987
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->q()J

    .line 3988
    .line 3989
    .line 3990
    move-result-wide v40

    .line 3991
    new-instance v29, LRe/C;

    .line 3992
    .line 3993
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 3994
    .line 3995
    .line 3996
    move-result-object v42

    .line 3997
    iget-object v9, v1, LRe/C;->j:Ljava/lang/Long;

    .line 3998
    .line 3999
    iget-object v10, v1, LRe/C;->k:Ljava/lang/Boolean;

    .line 4000
    .line 4001
    iget-object v11, v1, LRe/C;->a:Ljava/lang/String;

    .line 4002
    .line 4003
    iget-object v12, v1, LRe/C;->b:Ljava/lang/String;

    .line 4004
    .line 4005
    iget-wide v13, v1, LRe/C;->c:J

    .line 4006
    .line 4007
    move-object/from16 v44, v9

    .line 4008
    .line 4009
    move-object/from16 v45, v10

    .line 4010
    .line 4011
    iget-wide v9, v1, LRe/C;->d:J

    .line 4012
    .line 4013
    move-wide/from16 v34, v9

    .line 4014
    .line 4015
    iget-wide v9, v1, LRe/C;->e:J

    .line 4016
    .line 4017
    move-wide/from16 v36, v9

    .line 4018
    .line 4019
    iget-wide v9, v1, LRe/C;->f:J

    .line 4020
    .line 4021
    iget-object v1, v1, LRe/C;->i:Ljava/lang/Long;

    .line 4022
    .line 4023
    move-object/from16 v43, v1

    .line 4024
    .line 4025
    move-wide/from16 v38, v9

    .line 4026
    .line 4027
    move-object/from16 v30, v11

    .line 4028
    .line 4029
    move-object/from16 v31, v12

    .line 4030
    .line 4031
    move-wide/from16 v32, v13

    .line 4032
    .line 4033
    invoke-direct/range {v29 .. v45}, LRe/C;-><init>(Ljava/lang/String;Ljava/lang/String;JJJJJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V

    .line 4034
    .line 4035
    .line 4036
    move-object/from16 v1, v29

    .line 4037
    .line 4038
    invoke-virtual {v2, v8, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4039
    .line 4040
    .line 4041
    const-wide/16 v20, 0x1

    .line 4042
    .line 4043
    goto/16 :goto_3f

    .line 4044
    .line 4045
    :cond_66
    iget-object v13, v1, LRe/C;->h:Ljava/lang/Long;

    .line 4046
    .line 4047
    if-eqz v13, :cond_67

    .line 4048
    .line 4049
    invoke-virtual {v13}, Ljava/lang/Long;->longValue()J

    .line 4050
    .line 4051
    .line 4052
    move-result-wide v16

    .line 4053
    goto :goto_3e

    .line 4054
    :cond_67
    invoke-virtual/range {p0 .. p0}, LRe/c4;->h0()LRe/o4;

    .line 4055
    .line 4056
    .line 4057
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->o()J

    .line 4058
    .line 4059
    .line 4060
    move-result-wide v29

    .line 4061
    add-long v22, v23, v29

    .line 4062
    .line 4063
    div-long v16, v22, v16

    .line 4064
    .line 4065
    :goto_3e
    cmp-long v13, v16, v14

    .line 4066
    .line 4067
    if-eqz v13, :cond_69

    .line 4068
    .line 4069
    invoke-virtual/range {p0 .. p0}, LRe/c4;->g0()LRe/j4;

    .line 4070
    .line 4071
    .line 4072
    const-wide/16 v20, 0x1

    .line 4073
    .line 4074
    invoke-static/range {v20 .. v21}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4075
    .line 4076
    .line 4077
    move-result-object v8

    .line 4078
    invoke-static {v7, v10, v8}, LRe/j4;->I(Lcom/google/android/gms/internal/measurement/J1$a;Ljava/lang/String;Ljava/lang/Long;)V

    .line 4079
    .line 4080
    .line 4081
    invoke-virtual/range {p0 .. p0}, LRe/c4;->g0()LRe/j4;

    .line 4082
    .line 4083
    .line 4084
    int-to-long v8, v9

    .line 4085
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4086
    .line 4087
    .line 4088
    move-result-object v10

    .line 4089
    invoke-static {v7, v11, v10}, LRe/j4;->I(Lcom/google/android/gms/internal/measurement/J1$a;Ljava/lang/String;Ljava/lang/Long;)V

    .line 4090
    .line 4091
    .line 4092
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 4093
    .line 4094
    .line 4095
    move-result-object v10

    .line 4096
    check-cast v10, Lcom/google/android/gms/internal/measurement/J1;

    .line 4097
    .line 4098
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4099
    .line 4100
    .line 4101
    if-eqz v12, :cond_68

    .line 4102
    .line 4103
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4104
    .line 4105
    .line 4106
    move-result-object v8

    .line 4107
    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4108
    .line 4109
    const/4 v12, 0x0

    .line 4110
    invoke-virtual {v1, v12, v8, v9}, LRe/C;->b(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)LRe/C;

    .line 4111
    .line 4112
    .line 4113
    move-result-object v1

    .line 4114
    :cond_68
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 4115
    .line 4116
    .line 4117
    move-result-object v8

    .line 4118
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->q()J

    .line 4119
    .line 4120
    .line 4121
    move-result-wide v40

    .line 4122
    new-instance v29, LRe/C;

    .line 4123
    .line 4124
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4125
    .line 4126
    .line 4127
    move-result-object v42

    .line 4128
    iget-object v9, v1, LRe/C;->j:Ljava/lang/Long;

    .line 4129
    .line 4130
    iget-object v10, v1, LRe/C;->k:Ljava/lang/Boolean;

    .line 4131
    .line 4132
    iget-object v11, v1, LRe/C;->a:Ljava/lang/String;

    .line 4133
    .line 4134
    iget-object v12, v1, LRe/C;->b:Ljava/lang/String;

    .line 4135
    .line 4136
    iget-wide v13, v1, LRe/C;->c:J

    .line 4137
    .line 4138
    move-object/from16 v44, v9

    .line 4139
    .line 4140
    move-object/from16 v45, v10

    .line 4141
    .line 4142
    iget-wide v9, v1, LRe/C;->d:J

    .line 4143
    .line 4144
    move-wide/from16 v34, v9

    .line 4145
    .line 4146
    iget-wide v9, v1, LRe/C;->e:J

    .line 4147
    .line 4148
    move-wide/from16 v36, v9

    .line 4149
    .line 4150
    iget-wide v9, v1, LRe/C;->f:J

    .line 4151
    .line 4152
    iget-object v1, v1, LRe/C;->i:Ljava/lang/Long;

    .line 4153
    .line 4154
    move-object/from16 v43, v1

    .line 4155
    .line 4156
    move-wide/from16 v38, v9

    .line 4157
    .line 4158
    move-object/from16 v30, v11

    .line 4159
    .line 4160
    move-object/from16 v31, v12

    .line 4161
    .line 4162
    move-wide/from16 v32, v13

    .line 4163
    .line 4164
    invoke-direct/range {v29 .. v45}, LRe/C;-><init>(Ljava/lang/String;Ljava/lang/String;JJJJJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V

    .line 4165
    .line 4166
    .line 4167
    move-object/from16 v1, v29

    .line 4168
    .line 4169
    invoke-virtual {v2, v8, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4170
    .line 4171
    .line 4172
    goto :goto_3f

    .line 4173
    :cond_69
    const-wide/16 v20, 0x1

    .line 4174
    .line 4175
    if-eqz v12, :cond_6a

    .line 4176
    .line 4177
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 4178
    .line 4179
    .line 4180
    move-result-object v9

    .line 4181
    const/4 v12, 0x0

    .line 4182
    invoke-virtual {v1, v8, v12, v12}, LRe/C;->b(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)LRe/C;

    .line 4183
    .line 4184
    .line 4185
    move-result-object v1

    .line 4186
    invoke-virtual {v2, v9, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4187
    .line 4188
    .line 4189
    :cond_6a
    :goto_3f
    invoke-virtual {v0, v5, v7}, Lcom/google/android/gms/internal/measurement/O1$a;->m(ILcom/google/android/gms/internal/measurement/J1$a;)V

    .line 4190
    .line 4191
    .line 4192
    :goto_40
    add-int/lit8 v5, v5, 0x1

    .line 4193
    .line 4194
    move-object/from16 v1, p0

    .line 4195
    .line 4196
    goto/16 :goto_37

    .line 4197
    .line 4198
    :cond_6b
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 4199
    .line 4200
    .line 4201
    move-result v1

    .line 4202
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1$a;->y()I

    .line 4203
    .line 4204
    .line 4205
    move-result v4

    .line 4206
    if-ge v1, v4, :cond_6c

    .line 4207
    .line 4208
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 4209
    .line 4210
    .line 4211
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 4212
    .line 4213
    check-cast v1, Lcom/google/android/gms/internal/measurement/O1;

    .line 4214
    .line 4215
    invoke-static {v1}, Lcom/google/android/gms/internal/measurement/O1;->o1(Lcom/google/android/gms/internal/measurement/O1;)V

    .line 4216
    .line 4217
    .line 4218
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 4219
    .line 4220
    .line 4221
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 4222
    .line 4223
    check-cast v1, Lcom/google/android/gms/internal/measurement/O1;

    .line 4224
    .line 4225
    invoke-static {v1, v3}, Lcom/google/android/gms/internal/measurement/O1;->o0(Lcom/google/android/gms/internal/measurement/O1;Ljava/util/ArrayList;)V

    .line 4226
    .line 4227
    .line 4228
    :cond_6c
    invoke-virtual {v2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 4229
    .line 4230
    .line 4231
    move-result-object v1

    .line 4232
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4233
    .line 4234
    .line 4235
    move-result-object v1

    .line 4236
    :goto_41
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 4237
    .line 4238
    .line 4239
    move-result v2

    .line 4240
    if-eqz v2, :cond_6d

    .line 4241
    .line 4242
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 4243
    .line 4244
    .line 4245
    move-result-object v2

    .line 4246
    check-cast v2, Ljava/util/Map$Entry;

    .line 4247
    .line 4248
    invoke-virtual/range {p0 .. p0}, LRe/c4;->a0()LRe/o;

    .line 4249
    .line 4250
    .line 4251
    move-result-object v3

    .line 4252
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 4253
    .line 4254
    .line 4255
    move-result-object v2

    .line 4256
    check-cast v2, LRe/C;

    .line 4257
    .line 4258
    invoke-virtual {v3, v8, v2}, LRe/o;->I(Ljava/lang/String;LRe/C;)V

    .line 4259
    .line 4260
    .line 4261
    goto :goto_41

    .line 4262
    :cond_6d
    iget-object v1, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 4263
    .line 4264
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 4265
    .line 4266
    .line 4267
    move-result-object v1

    .line 4268
    invoke-virtual/range {p0 .. p0}, LRe/c4;->a0()LRe/o;

    .line 4269
    .line 4270
    .line 4271
    move-result-object v2

    .line 4272
    invoke-virtual {v2, v1}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 4273
    .line 4274
    .line 4275
    move-result-object v2

    .line 4276
    if-nez v2, :cond_6e

    .line 4277
    .line 4278
    invoke-virtual/range {p0 .. p0}, LRe/c4;->j()LRe/m0;

    .line 4279
    .line 4280
    .line 4281
    move-result-object v2

    .line 4282
    invoke-virtual {v2}, LRe/m0;->s()LRe/o0;

    .line 4283
    .line 4284
    .line 4285
    move-result-object v2

    .line 4286
    const-string v3, "Bundling raw events w/o app info. appId"

    .line 4287
    .line 4288
    iget-object v4, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 4289
    .line 4290
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 4291
    .line 4292
    .line 4293
    move-result-object v4

    .line 4294
    invoke-static {v4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 4295
    .line 4296
    .line 4297
    move-result-object v4

    .line 4298
    invoke-virtual {v2, v4, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4299
    .line 4300
    .line 4301
    goto/16 :goto_46

    .line 4302
    .line 4303
    :cond_6e
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1$a;->y()I

    .line 4304
    .line 4305
    .line 4306
    move-result v3

    .line 4307
    if-lez v3, :cond_73

    .line 4308
    .line 4309
    iget-object v3, v2, LRe/P;->a:LRe/R0;

    .line 4310
    .line 4311
    iget-object v3, v3, LRe/R0;->k:LRe/O0;

    .line 4312
    .line 4313
    invoke-static {v3}, LRe/R0;->h(LRe/x1;)V

    .line 4314
    .line 4315
    .line 4316
    invoke-virtual {v3}, LRe/O0;->g()V

    .line 4317
    .line 4318
    .line 4319
    iget-wide v3, v2, LRe/P;->i:J

    .line 4320
    .line 4321
    cmp-long v5, v3, p1

    .line 4322
    .line 4323
    if-eqz v5, :cond_6f

    .line 4324
    .line 4325
    invoke-virtual {v0, v3, v4}, Lcom/google/android/gms/internal/measurement/O1$a;->M(J)V

    .line 4326
    .line 4327
    .line 4328
    goto :goto_42

    .line 4329
    :cond_6f
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1$a;->X()V

    .line 4330
    .line 4331
    .line 4332
    :goto_42
    iget-object v5, v2, LRe/P;->a:LRe/R0;

    .line 4333
    .line 4334
    iget-object v5, v5, LRe/R0;->k:LRe/O0;

    .line 4335
    .line 4336
    invoke-static {v5}, LRe/R0;->h(LRe/x1;)V

    .line 4337
    .line 4338
    .line 4339
    invoke-virtual {v5}, LRe/O0;->g()V

    .line 4340
    .line 4341
    .line 4342
    iget-wide v7, v2, LRe/P;->h:J

    .line 4343
    .line 4344
    cmp-long v5, v7, p1

    .line 4345
    .line 4346
    if-nez v5, :cond_70

    .line 4347
    .line 4348
    goto :goto_43

    .line 4349
    :cond_70
    move-wide v3, v7

    .line 4350
    :goto_43
    cmp-long v5, v3, p1

    .line 4351
    .line 4352
    if-eqz v5, :cond_71

    .line 4353
    .line 4354
    invoke-virtual {v0, v3, v4}, Lcom/google/android/gms/internal/measurement/O1$a;->O(J)V

    .line 4355
    .line 4356
    .line 4357
    goto :goto_44

    .line 4358
    :cond_71
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1$a;->Y()V

    .line 4359
    .line 4360
    .line 4361
    :goto_44
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1$a;->y()I

    .line 4362
    .line 4363
    .line 4364
    move-result v3

    .line 4365
    int-to-long v3, v3

    .line 4366
    invoke-virtual {v2, v3, v4}, LRe/P;->a(J)V

    .line 4367
    .line 4368
    .line 4369
    iget-object v3, v2, LRe/P;->a:LRe/R0;

    .line 4370
    .line 4371
    iget-object v3, v3, LRe/R0;->k:LRe/O0;

    .line 4372
    .line 4373
    invoke-static {v3}, LRe/R0;->h(LRe/x1;)V

    .line 4374
    .line 4375
    .line 4376
    invoke-virtual {v3}, LRe/O0;->g()V

    .line 4377
    .line 4378
    .line 4379
    iget-wide v3, v2, LRe/P;->G:J

    .line 4380
    .line 4381
    long-to-int v3, v3

    .line 4382
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 4383
    .line 4384
    .line 4385
    iget-object v4, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 4386
    .line 4387
    check-cast v4, Lcom/google/android/gms/internal/measurement/O1;

    .line 4388
    .line 4389
    invoke-static {v4, v3}, Lcom/google/android/gms/internal/measurement/O1;->p1(Lcom/google/android/gms/internal/measurement/O1;I)V

    .line 4390
    .line 4391
    .line 4392
    iget-object v3, v2, LRe/P;->a:LRe/R0;

    .line 4393
    .line 4394
    iget-object v3, v3, LRe/R0;->k:LRe/O0;

    .line 4395
    .line 4396
    invoke-static {v3}, LRe/R0;->h(LRe/x1;)V

    .line 4397
    .line 4398
    .line 4399
    invoke-virtual {v3}, LRe/O0;->g()V

    .line 4400
    .line 4401
    .line 4402
    iget-wide v3, v2, LRe/P;->g:J

    .line 4403
    .line 4404
    long-to-int v3, v3

    .line 4405
    invoke-virtual {v0, v3}, Lcom/google/android/gms/internal/measurement/O1$a;->I(I)V

    .line 4406
    .line 4407
    .line 4408
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 4409
    .line 4410
    check-cast v3, Lcom/google/android/gms/internal/measurement/O1;

    .line 4411
    .line 4412
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/O1;->g2()J

    .line 4413
    .line 4414
    .line 4415
    move-result-wide v3

    .line 4416
    invoke-virtual {v2, v3, v4}, LRe/P;->R(J)V

    .line 4417
    .line 4418
    .line 4419
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 4420
    .line 4421
    check-cast v3, Lcom/google/android/gms/internal/measurement/O1;

    .line 4422
    .line 4423
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/O1;->X1()J

    .line 4424
    .line 4425
    .line 4426
    move-result-wide v3

    .line 4427
    invoke-virtual {v2, v3, v4}, LRe/P;->P(J)V

    .line 4428
    .line 4429
    .line 4430
    invoke-virtual {v2}, LRe/P;->e()Ljava/lang/String;

    .line 4431
    .line 4432
    .line 4433
    move-result-object v3

    .line 4434
    if-eqz v3, :cond_72

    .line 4435
    .line 4436
    invoke-virtual {v0, v3}, Lcom/google/android/gms/internal/measurement/O1$a;->W(Ljava/lang/String;)V

    .line 4437
    .line 4438
    .line 4439
    goto :goto_45

    .line 4440
    :cond_72
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1$a;->T()V

    .line 4441
    .line 4442
    .line 4443
    :goto_45
    invoke-virtual/range {p0 .. p0}, LRe/c4;->a0()LRe/o;

    .line 4444
    .line 4445
    .line 4446
    move-result-object v3

    .line 4447
    const/4 v9, 0x0

    .line 4448
    invoke-virtual {v3, v2, v9}, LRe/o;->D(LRe/P;Z)V

    .line 4449
    .line 4450
    .line 4451
    :cond_73
    :goto_46
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1$a;->y()I

    .line 4452
    .line 4453
    .line 4454
    move-result v2

    .line 4455
    if-lez v2, :cond_77

    .line 4456
    .line 4457
    invoke-virtual/range {p0 .. p0}, LRe/c4;->e0()LRe/G0;

    .line 4458
    .line 4459
    .line 4460
    move-result-object v2

    .line 4461
    iget-object v3, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 4462
    .line 4463
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 4464
    .line 4465
    .line 4466
    move-result-object v3

    .line 4467
    invoke-virtual {v2, v3}, LRe/G0;->z(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/t1;

    .line 4468
    .line 4469
    .line 4470
    move-result-object v2

    .line 4471
    if-eqz v2, :cond_75

    .line 4472
    .line 4473
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/t1;->O()Z

    .line 4474
    .line 4475
    .line 4476
    move-result v3

    .line 4477
    if-nez v3, :cond_74

    .line 4478
    .line 4479
    goto :goto_47

    .line 4480
    :cond_74
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/t1;->z()J

    .line 4481
    .line 4482
    .line 4483
    move-result-wide v2

    .line 4484
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 4485
    .line 4486
    .line 4487
    iget-object v4, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 4488
    .line 4489
    check-cast v4, Lcom/google/android/gms/internal/measurement/O1;

    .line 4490
    .line 4491
    invoke-static {v4, v2, v3}, Lcom/google/android/gms/internal/measurement/O1;->T0(Lcom/google/android/gms/internal/measurement/O1;J)V

    .line 4492
    .line 4493
    .line 4494
    goto :goto_48

    .line 4495
    :cond_75
    :goto_47
    iget-object v2, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 4496
    .line 4497
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/O1;->T()Ljava/lang/String;

    .line 4498
    .line 4499
    .line 4500
    move-result-object v2

    .line 4501
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 4502
    .line 4503
    .line 4504
    move-result v2

    .line 4505
    if-eqz v2, :cond_76

    .line 4506
    .line 4507
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 4508
    .line 4509
    .line 4510
    iget-object v2, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 4511
    .line 4512
    check-cast v2, Lcom/google/android/gms/internal/measurement/O1;

    .line 4513
    .line 4514
    move-wide/from16 v3, v25

    .line 4515
    .line 4516
    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/measurement/O1;->T0(Lcom/google/android/gms/internal/measurement/O1;J)V

    .line 4517
    .line 4518
    .line 4519
    goto :goto_48

    .line 4520
    :cond_76
    invoke-virtual/range {p0 .. p0}, LRe/c4;->j()LRe/m0;

    .line 4521
    .line 4522
    .line 4523
    move-result-object v2

    .line 4524
    invoke-virtual {v2}, LRe/m0;->u()LRe/o0;

    .line 4525
    .line 4526
    .line 4527
    move-result-object v2

    .line 4528
    const-string v3, "Did not find measurement config or missing version info. appId"

    .line 4529
    .line 4530
    iget-object v4, v6, LRe/c4$b;->a:Lcom/google/android/gms/internal/measurement/O1;

    .line 4531
    .line 4532
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 4533
    .line 4534
    .line 4535
    move-result-object v4

    .line 4536
    invoke-static {v4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 4537
    .line 4538
    .line 4539
    move-result-object v4

    .line 4540
    invoke-virtual {v2, v4, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4541
    .line 4542
    .line 4543
    :goto_48
    invoke-virtual/range {p0 .. p0}, LRe/c4;->a0()LRe/o;

    .line 4544
    .line 4545
    .line 4546
    move-result-object v2

    .line 4547
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 4548
    .line 4549
    .line 4550
    move-result-object v0

    .line 4551
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 4552
    .line 4553
    move/from16 v9, v18

    .line 4554
    .line 4555
    invoke-virtual {v2, v0, v9}, LRe/o;->G(Lcom/google/android/gms/internal/measurement/O1;Z)V

    .line 4556
    .line 4557
    .line 4558
    :cond_77
    invoke-virtual/range {p0 .. p0}, LRe/c4;->a0()LRe/o;

    .line 4559
    .line 4560
    .line 4561
    move-result-object v0

    .line 4562
    iget-object v2, v6, LRe/c4$b;->b:Ljava/util/ArrayList;

    .line 4563
    .line 4564
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 4565
    .line 4566
    .line 4567
    invoke-virtual {v0}, LRe/u1;->g()V

    .line 4568
    .line 4569
    .line 4570
    invoke-virtual {v0}, LRe/Y3;->m()V

    .line 4571
    .line 4572
    .line 4573
    new-instance v3, Ljava/lang/StringBuilder;

    .line 4574
    .line 4575
    const-string v4, "rowid in ("

    .line 4576
    .line 4577
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4578
    .line 4579
    .line 4580
    const/4 v15, 0x0

    .line 4581
    :goto_49
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 4582
    .line 4583
    .line 4584
    move-result v4

    .line 4585
    if-ge v15, v4, :cond_79

    .line 4586
    .line 4587
    if-eqz v15, :cond_78

    .line 4588
    .line 4589
    const-string v4, ","

    .line 4590
    .line 4591
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4592
    .line 4593
    .line 4594
    :cond_78
    invoke-virtual {v2, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4595
    .line 4596
    .line 4597
    move-result-object v4

    .line 4598
    check-cast v4, Ljava/lang/Long;

    .line 4599
    .line 4600
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 4601
    .line 4602
    .line 4603
    move-result-wide v4

    .line 4604
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 4605
    .line 4606
    .line 4607
    add-int/lit8 v15, v15, 0x1

    .line 4608
    .line 4609
    goto :goto_49

    .line 4610
    :cond_79
    const-string v4, ")"

    .line 4611
    .line 4612
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4613
    .line 4614
    .line 4615
    invoke-virtual {v0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 4616
    .line 4617
    .line 4618
    move-result-object v4

    .line 4619
    const-string v5, "raw_events"

    .line 4620
    .line 4621
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 4622
    .line 4623
    .line 4624
    move-result-object v3

    .line 4625
    const/4 v12, 0x0

    .line 4626
    invoke-virtual {v4, v5, v3, v12}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 4627
    .line 4628
    .line 4629
    move-result v3

    .line 4630
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 4631
    .line 4632
    .line 4633
    move-result v4

    .line 4634
    if-eq v3, v4, :cond_7a

    .line 4635
    .line 4636
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 4637
    .line 4638
    .line 4639
    move-result-object v0

    .line 4640
    invoke-virtual {v0}, LRe/m0;->s()LRe/o0;

    .line 4641
    .line 4642
    .line 4643
    move-result-object v0

    .line 4644
    const-string v4, "Deleted fewer rows from raw events table than expected"

    .line 4645
    .line 4646
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4647
    .line 4648
    .line 4649
    move-result-object v3

    .line 4650
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 4651
    .line 4652
    .line 4653
    move-result v2

    .line 4654
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4655
    .line 4656
    .line 4657
    move-result-object v2

    .line 4658
    invoke-virtual {v0, v4, v3, v2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4659
    .line 4660
    .line 4661
    :cond_7a
    invoke-virtual/range {p0 .. p0}, LRe/c4;->a0()LRe/o;

    .line 4662
    .line 4663
    .line 4664
    move-result-object v2

    .line 4665
    invoke-virtual {v2}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 4666
    .line 4667
    .line 4668
    move-result-object v0
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_1

    .line 4669
    :try_start_26
    const-string v3, "delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)"

    .line 4670
    .line 4671
    filled-new-array {v1, v1}, [Ljava/lang/String;

    .line 4672
    .line 4673
    .line 4674
    move-result-object v4

    .line 4675
    invoke-virtual {v0, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_26
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_26 .. :try_end_26} :catch_a
    .catchall {:try_start_26 .. :try_end_26} :catchall_1

    .line 4676
    .line 4677
    .line 4678
    goto :goto_4a

    .line 4679
    :catch_a
    move-exception v0

    .line 4680
    :try_start_27
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 4681
    .line 4682
    .line 4683
    move-result-object v2

    .line 4684
    invoke-virtual {v2}, LRe/m0;->s()LRe/o0;

    .line 4685
    .line 4686
    .line 4687
    move-result-object v2

    .line 4688
    const-string v3, "Failed to remove unused event metadata. appId"

    .line 4689
    .line 4690
    invoke-static {v1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 4691
    .line 4692
    .line 4693
    move-result-object v1

    .line 4694
    invoke-virtual {v2, v3, v1, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4695
    .line 4696
    .line 4697
    :goto_4a
    invoke-virtual/range {p0 .. p0}, LRe/c4;->a0()LRe/o;

    .line 4698
    .line 4699
    .line 4700
    move-result-object v0

    .line 4701
    invoke-virtual {v0}, LRe/o;->z0()V
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_1

    .line 4702
    .line 4703
    .line 4704
    invoke-virtual/range {p0 .. p0}, LRe/c4;->a0()LRe/o;

    .line 4705
    .line 4706
    .line 4707
    move-result-object v0

    .line 4708
    invoke-virtual {v0}, LRe/o;->x0()V

    .line 4709
    .line 4710
    .line 4711
    const/16 v27, 0x1

    .line 4712
    .line 4713
    return v27

    .line 4714
    :cond_7b
    :goto_4b
    :try_start_28
    invoke-virtual/range {p0 .. p0}, LRe/c4;->a0()LRe/o;

    .line 4715
    .line 4716
    .line 4717
    move-result-object v0

    .line 4718
    invoke-virtual {v0}, LRe/o;->z0()V
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_1

    .line 4719
    .line 4720
    .line 4721
    invoke-virtual/range {p0 .. p0}, LRe/c4;->a0()LRe/o;

    .line 4722
    .line 4723
    .line 4724
    move-result-object v0

    .line 4725
    invoke-virtual {v0}, LRe/o;->x0()V

    .line 4726
    .line 4727
    .line 4728
    const/16 v28, 0x0

    .line 4729
    .line 4730
    return v28

    .line 4731
    :goto_4c
    if-eqz v10, :cond_7c

    .line 4732
    .line 4733
    :try_start_29
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 4734
    .line 4735
    .line 4736
    :cond_7c
    throw v0
    :try_end_29
    .catchall {:try_start_29 .. :try_end_29} :catchall_1

    .line 4737
    :goto_4d
    invoke-virtual/range {p0 .. p0}, LRe/c4;->a0()LRe/o;

    .line 4738
    .line 4739
    .line 4740
    move-result-object v1

    .line 4741
    invoke-virtual {v1}, LRe/o;->x0()V

    .line 4742
    .line 4743
    .line 4744
    throw v0
.end method

.method public final S(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3

    .line 1
    iget-object v0, p0, LRe/c4;->c:LRe/o;

    .line 2
    .line 3
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, LRe/c4;->g0:Ljava/util/HashMap;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, LRe/c4;->h0()LRe/o4;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {v0}, LRe/P;->l()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, p1, v0}, LRe/o4;->k0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v1, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    return v2

    .line 33
    :cond_0
    invoke-virtual {v1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, LRe/c4$c;

    .line 38
    .line 39
    if-nez p0, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object p1, p0, LRe/c4$c;->a:LRe/c4;

    .line 43
    .line 44
    invoke-virtual {p1}, LRe/c4;->b()Lse/a;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 52
    .line 53
    .line 54
    move-result-wide p1

    .line 55
    iget-wide v0, p0, LRe/c4$c;->c:J

    .line 56
    .line 57
    cmp-long p0, p1, v0

    .line 58
    .line 59
    if-ltz p0, :cond_2

    .line 60
    .line 61
    :goto_0
    return v2

    .line 62
    :cond_2
    const/4 p0, 0x0

    .line 63
    return p0
.end method

.method public final T(Ljava/lang/String;)LRe/k4;
    .locals 41

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LRe/c4;->c:LRe/o;

    .line 6
    .line 7
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v2, v1}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const/4 v3, 0x0

    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    invoke-virtual {v2}, LRe/P;->h()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    goto/16 :goto_0

    .line 28
    .line 29
    :cond_0
    invoke-virtual {v0, v2}, LRe/c4;->l(LRe/P;)Ljava/lang/Boolean;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    if-eqz v4, :cond_1

    .line 34
    .line 35
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 50
    .line 51
    const-string v2, "App version does not match; dropping. appId"

    .line 52
    .line 53
    invoke-virtual {v0, v1, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-object v3

    .line 57
    :cond_1
    new-instance v0, LRe/k4;

    .line 58
    .line 59
    invoke-virtual {v2}, LRe/P;->j()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    move-object v4, v3

    .line 64
    invoke-virtual {v2}, LRe/P;->h()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    move-object v6, v4

    .line 69
    invoke-virtual {v2}, LRe/P;->y()J

    .line 70
    .line 71
    .line 72
    move-result-wide v4

    .line 73
    iget-object v7, v2, LRe/P;->a:LRe/R0;

    .line 74
    .line 75
    iget-object v8, v7, LRe/R0;->k:LRe/O0;

    .line 76
    .line 77
    invoke-static {v8}, LRe/R0;->h(LRe/x1;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v8}, LRe/O0;->g()V

    .line 81
    .line 82
    .line 83
    move-object v8, v6

    .line 84
    iget-object v6, v2, LRe/P;->l:Ljava/lang/String;

    .line 85
    .line 86
    iget-object v9, v7, LRe/R0;->k:LRe/O0;

    .line 87
    .line 88
    invoke-static {v9}, LRe/R0;->h(LRe/x1;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v9}, LRe/O0;->g()V

    .line 92
    .line 93
    .line 94
    iget-wide v9, v2, LRe/P;->m:J

    .line 95
    .line 96
    iget-object v11, v7, LRe/R0;->k:LRe/O0;

    .line 97
    .line 98
    invoke-static {v11}, LRe/R0;->h(LRe/x1;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v11}, LRe/O0;->g()V

    .line 102
    .line 103
    .line 104
    move-wide v11, v9

    .line 105
    iget-wide v9, v2, LRe/P;->n:J

    .line 106
    .line 107
    iget-object v13, v7, LRe/R0;->k:LRe/O0;

    .line 108
    .line 109
    invoke-static {v13}, LRe/R0;->h(LRe/x1;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v13}, LRe/O0;->g()V

    .line 113
    .line 114
    .line 115
    move-wide v13, v11

    .line 116
    iget-boolean v12, v2, LRe/P;->o:Z

    .line 117
    .line 118
    move-wide v15, v13

    .line 119
    invoke-virtual {v2}, LRe/P;->i()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v14

    .line 123
    iget-object v11, v7, LRe/R0;->k:LRe/O0;

    .line 124
    .line 125
    invoke-static {v11}, LRe/R0;->h(LRe/x1;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v11}, LRe/O0;->g()V

    .line 129
    .line 130
    .line 131
    iget-boolean v11, v2, LRe/P;->p:Z

    .line 132
    .line 133
    invoke-virtual {v2}, LRe/P;->d()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v20

    .line 137
    invoke-virtual {v2}, LRe/P;->U()Ljava/lang/Boolean;

    .line 138
    .line 139
    .line 140
    move-result-object v21

    .line 141
    invoke-virtual {v2}, LRe/P;->N()J

    .line 142
    .line 143
    .line 144
    move-result-wide v22

    .line 145
    iget-object v13, v7, LRe/R0;->k:LRe/O0;

    .line 146
    .line 147
    invoke-static {v13}, LRe/R0;->h(LRe/x1;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v13}, LRe/O0;->g()V

    .line 151
    .line 152
    .line 153
    iget-object v13, v2, LRe/P;->t:Ljava/util/ArrayList;

    .line 154
    .line 155
    invoke-virtual/range {p0 .. p1}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 156
    .line 157
    .line 158
    move-result-object v17

    .line 159
    invoke-virtual/range {v17 .. v17}, LRe/y1;->l()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v25

    .line 163
    invoke-virtual {v2}, LRe/P;->n()Z

    .line 164
    .line 165
    .line 166
    move-result v28

    .line 167
    move-object/from16 v17, v0

    .line 168
    .line 169
    iget-object v0, v7, LRe/R0;->k:LRe/O0;

    .line 170
    .line 171
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 175
    .line 176
    .line 177
    iget-wide v0, v2, LRe/P;->w:J

    .line 178
    .line 179
    move-wide/from16 v29, v0

    .line 180
    .line 181
    invoke-virtual/range {p0 .. p1}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-virtual/range {p0 .. p1}, LRe/c4;->W(Ljava/lang/String;)LRe/y;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    iget-object v1, v1, LRe/y;->b:Ljava/lang/String;

    .line 190
    .line 191
    move-object/from16 v32, v1

    .line 192
    .line 193
    iget-object v1, v7, LRe/R0;->k:LRe/O0;

    .line 194
    .line 195
    invoke-static {v1}, LRe/R0;->h(LRe/x1;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1}, LRe/O0;->g()V

    .line 199
    .line 200
    .line 201
    iget v1, v2, LRe/P;->y:I

    .line 202
    .line 203
    iget-object v7, v7, LRe/R0;->k:LRe/O0;

    .line 204
    .line 205
    invoke-static {v7}, LRe/R0;->h(LRe/x1;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v7}, LRe/O0;->g()V

    .line 209
    .line 210
    .line 211
    move-object v7, v3

    .line 212
    move-wide/from16 v18, v4

    .line 213
    .line 214
    iget-wide v3, v2, LRe/P;->C:J

    .line 215
    .line 216
    invoke-virtual {v2}, LRe/P;->l()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v36

    .line 220
    invoke-virtual {v2}, LRe/P;->k()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v37

    .line 224
    invoke-virtual {v2}, LRe/P;->o()I

    .line 225
    .line 226
    .line 227
    move-result v40

    .line 228
    const-string v26, ""

    .line 229
    .line 230
    const/16 v27, 0x0

    .line 231
    .line 232
    move-wide/from16 v34, v3

    .line 233
    .line 234
    move-wide/from16 v4, v18

    .line 235
    .line 236
    move/from16 v18, v11

    .line 237
    .line 238
    const/4 v11, 0x0

    .line 239
    move-object/from16 v24, v13

    .line 240
    .line 241
    const/4 v13, 0x0

    .line 242
    move-object v3, v7

    .line 243
    move-object v2, v8

    .line 244
    move-wide v7, v15

    .line 245
    const-wide/16 v15, 0x0

    .line 246
    .line 247
    move-object/from16 v19, v17

    .line 248
    .line 249
    const/16 v17, 0x0

    .line 250
    .line 251
    move-object/from16 v31, v19

    .line 252
    .line 253
    const/16 v19, 0x0

    .line 254
    .line 255
    iget v0, v0, LRe/y1;->b:I

    .line 256
    .line 257
    const-wide/16 v38, 0x0

    .line 258
    .line 259
    move-object/from16 v33, v31

    .line 260
    .line 261
    move/from16 v31, v0

    .line 262
    .line 263
    move-object/from16 v0, v33

    .line 264
    .line 265
    move/from16 v33, v1

    .line 266
    .line 267
    move-object/from16 v1, p1

    .line 268
    .line 269
    invoke-direct/range {v0 .. v40}, LRe/k4;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JJLjava/lang/String;ZZLjava/lang/String;JIZZLjava/lang/String;Ljava/lang/Boolean;JLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJILjava/lang/String;IJLjava/lang/String;Ljava/lang/String;JI)V

    .line 270
    .line 271
    .line 272
    move-object/from16 v31, v0

    .line 273
    .line 274
    return-object v31

    .line 275
    :cond_2
    :goto_0
    invoke-virtual/range {p0 .. p0}, LRe/c4;->j()LRe/m0;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    const-string v2, "No app data available; dropping"

    .line 280
    .line 281
    iget-object v0, v0, LRe/m0;->y:LRe/o0;

    .line 282
    .line 283
    invoke-virtual {v0, v1, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    return-object v3
.end method

.method public final U()LRe/s4;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/c4;->f:LRe/s4;

    .line 2
    .line 3
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final V(LRe/G;LRe/k4;)V
    .locals 46

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const-string v3, "events"

    .line 8
    .line 9
    const-string v4, "_sno"

    .line 10
    .line 11
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object v5, v2, LRe/k4;->W:Ljava/lang/String;

    .line 15
    .line 16
    iget-wide v6, v2, LRe/k4;->e:J

    .line 17
    .line 18
    iget-object v8, v2, LRe/k4;->Y:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v9, v2, LRe/k4;->c:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v10, v2, LRe/k4;->d:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v11, v2, LRe/k4;->a:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v11}, Lne/m;->e(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 30
    .line 31
    .line 32
    move-result-wide v12

    .line 33
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 34
    .line 35
    .line 36
    move-result-object v14

    .line 37
    invoke-virtual {v14}, LRe/O0;->g()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, LRe/c4;->j0()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 44
    .line 45
    .line 46
    iget-object v14, v2, LRe/k4;->b:Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 49
    .line 50
    .line 51
    move-result v15

    .line 52
    move-wide/from16 v16, v12

    .line 53
    .line 54
    iget-object v12, v2, LRe/k4;->M:Ljava/lang/String;

    .line 55
    .line 56
    if-eqz v15, :cond_0

    .line 57
    .line 58
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 59
    .line 60
    .line 61
    move-result v13

    .line 62
    if-eqz v13, :cond_0

    .line 63
    .line 64
    return-void

    .line 65
    :cond_0
    iget-boolean v13, v2, LRe/k4;->h:Z

    .line 66
    .line 67
    if-nez v13, :cond_1

    .line 68
    .line 69
    invoke-virtual {v1, v2}, LRe/c4;->e(LRe/k4;)LRe/P;

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_1
    invoke-virtual {v1}, LRe/c4;->e0()LRe/G0;

    .line 74
    .line 75
    .line 76
    move-result-object v15

    .line 77
    move/from16 v31, v13

    .line 78
    .line 79
    iget-object v13, v2, LRe/k4;->a:Ljava/lang/String;

    .line 80
    .line 81
    move-object/from16 v32, v12

    .line 82
    .line 83
    iget-object v12, v0, LRe/G;->a:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {v15, v13, v12}, LRe/G0;->C(Ljava/lang/String;Ljava/lang/String;)Z

    .line 86
    .line 87
    .line 88
    move-result v15

    .line 89
    const/16 v33, 0x1

    .line 90
    .line 91
    move/from16 v18, v15

    .line 92
    .line 93
    const-string v15, "_err"

    .line 94
    .line 95
    move-object/from16 v34, v5

    .line 96
    .line 97
    iget-object v5, v1, LRe/c4;->l0:LK2/K;

    .line 98
    .line 99
    move-object/from16 v19, v5

    .line 100
    .line 101
    iget-object v5, v1, LRe/c4;->x:LRe/R0;

    .line 102
    .line 103
    move-object/from16 v35, v14

    .line 104
    .line 105
    if-eqz v18, :cond_6

    .line 106
    .line 107
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {v2}, LRe/m0;->u()LRe/o0;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-static {v13}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-virtual {v5}, LRe/R0;->q()LRe/f0;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-virtual {v4, v12}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    const-string v5, "Dropping blocked event. appId"

    .line 128
    .line 129
    invoke-virtual {v2, v5, v3, v4}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1}, LRe/c4;->e0()LRe/G0;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    const-string v3, "measurement.upload.blacklist_internal"

    .line 137
    .line 138
    invoke-virtual {v2, v13, v3}, LRe/G0;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    const-string v3, "1"

    .line 143
    .line 144
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    if-nez v2, :cond_3

    .line 149
    .line 150
    invoke-virtual {v1}, LRe/c4;->e0()LRe/G0;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    const-string v4, "measurement.upload.blacklist_public"

    .line 155
    .line 156
    invoke-virtual {v2, v13, v4}, LRe/G0;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    if-eqz v2, :cond_2

    .line 165
    .line 166
    goto :goto_0

    .line 167
    :cond_2
    const/16 v33, 0x0

    .line 168
    .line 169
    :cond_3
    :goto_0
    if-nez v33, :cond_4

    .line 170
    .line 171
    invoke-virtual {v15, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    if-nez v2, :cond_4

    .line 176
    .line 177
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 178
    .line 179
    .line 180
    const/16 v20, 0xb

    .line 181
    .line 182
    const-string v21, "_ev"

    .line 183
    .line 184
    iget-object v0, v0, LRe/G;->a:Ljava/lang/String;

    .line 185
    .line 186
    const/16 v23, 0x0

    .line 187
    .line 188
    move-object/from16 v22, v0

    .line 189
    .line 190
    move-object/from16 v18, v19

    .line 191
    .line 192
    move-object/from16 v19, v13

    .line 193
    .line 194
    invoke-static/range {v18 .. v23}, LRe/o4;->A(LRe/n4;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 195
    .line 196
    .line 197
    move-object/from16 v12, v19

    .line 198
    .line 199
    goto :goto_1

    .line 200
    :cond_4
    move-object v12, v13

    .line 201
    :goto_1
    if-eqz v33, :cond_5

    .line 202
    .line 203
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-virtual {v0, v12}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    if-eqz v0, :cond_5

    .line 212
    .line 213
    iget-object v2, v0, LRe/P;->a:LRe/R0;

    .line 214
    .line 215
    iget-object v3, v2, LRe/R0;->k:LRe/O0;

    .line 216
    .line 217
    invoke-static {v3}, LRe/R0;->h(LRe/x1;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v3}, LRe/O0;->g()V

    .line 221
    .line 222
    .line 223
    iget-wide v3, v0, LRe/P;->T:J

    .line 224
    .line 225
    iget-object v2, v2, LRe/R0;->k:LRe/O0;

    .line 226
    .line 227
    invoke-static {v2}, LRe/R0;->h(LRe/x1;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v2}, LRe/O0;->g()V

    .line 231
    .line 232
    .line 233
    iget-wide v5, v0, LRe/P;->S:J

    .line 234
    .line 235
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 236
    .line 237
    .line 238
    move-result-wide v2

    .line 239
    invoke-virtual {v1}, LRe/c4;->b()Lse/a;

    .line 240
    .line 241
    .line 242
    move-result-object v4

    .line 243
    invoke-virtual {v4}, Lse/a;->a()J

    .line 244
    .line 245
    .line 246
    move-result-wide v4

    .line 247
    sub-long/2addr v4, v2

    .line 248
    invoke-static {v4, v5}, Ljava/lang/Math;->abs(J)J

    .line 249
    .line 250
    .line 251
    move-result-wide v2

    .line 252
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 253
    .line 254
    .line 255
    sget-object v4, LRe/I;->M:LRe/S;

    .line 256
    .line 257
    const/4 v5, 0x0

    .line 258
    invoke-virtual {v4, v5}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v4

    .line 262
    check-cast v4, Ljava/lang/Long;

    .line 263
    .line 264
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 265
    .line 266
    .line 267
    move-result-wide v4

    .line 268
    cmp-long v2, v2, v4

    .line 269
    .line 270
    if-lez v2, :cond_5

    .line 271
    .line 272
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    invoke-virtual {v2}, LRe/m0;->r()LRe/o0;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    const-string v3, "Fetching config for blocked app"

    .line 281
    .line 282
    invoke-virtual {v2, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v1, v0}, LRe/c4;->P(LRe/P;)V

    .line 286
    .line 287
    .line 288
    :cond_5
    return-void

    .line 289
    :cond_6
    move-object v12, v13

    .line 290
    move-object/from16 v13, v19

    .line 291
    .line 292
    invoke-static {v0}, LRe/q0;->b(LRe/G;)LRe/q0;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 297
    .line 298
    .line 299
    move-result-object v14

    .line 300
    move-object/from16 v25, v13

    .line 301
    .line 302
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 303
    .line 304
    .line 305
    move-result-object v13

    .line 306
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 307
    .line 308
    .line 309
    move-wide/from16 v36, v6

    .line 310
    .line 311
    sget-object v6, LRe/I;->W:LRe/S;

    .line 312
    .line 313
    invoke-virtual {v13, v12, v6}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 314
    .line 315
    .line 316
    move-result v6

    .line 317
    const/16 v7, 0x64

    .line 318
    .line 319
    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    .line 320
    .line 321
    .line 322
    move-result v6

    .line 323
    const/16 v13, 0x19

    .line 324
    .line 325
    invoke-static {v6, v13}, Ljava/lang/Math;->max(II)I

    .line 326
    .line 327
    .line 328
    move-result v6

    .line 329
    invoke-virtual {v14, v0, v6}, LRe/o4;->y(LRe/q0;I)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 333
    .line 334
    .line 335
    move-result-object v6

    .line 336
    sget-object v13, LRe/I;->e0:LRe/S;

    .line 337
    .line 338
    invoke-virtual {v6, v12, v13}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 339
    .line 340
    .line 341
    move-result v6

    .line 342
    const/16 v13, 0x23

    .line 343
    .line 344
    invoke-static {v6, v13}, Ljava/lang/Math;->min(II)I

    .line 345
    .line 346
    .line 347
    move-result v6

    .line 348
    const/16 v13, 0xa

    .line 349
    .line 350
    invoke-static {v6, v13}, Ljava/lang/Math;->max(II)I

    .line 351
    .line 352
    .line 353
    move-result v6

    .line 354
    new-instance v13, Ljava/util/TreeSet;

    .line 355
    .line 356
    iget-object v14, v0, LRe/q0;->d:Landroid/os/Bundle;

    .line 357
    .line 358
    invoke-virtual {v14}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 359
    .line 360
    .line 361
    move-result-object v7

    .line 362
    invoke-direct {v13, v7}, Ljava/util/TreeSet;-><init>(Ljava/util/Collection;)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v13}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 366
    .line 367
    .line 368
    move-result-object v7

    .line 369
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 370
    .line 371
    .line 372
    move-result v13

    .line 373
    if-eqz v13, :cond_8

    .line 374
    .line 375
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v13

    .line 379
    check-cast v13, Ljava/lang/String;

    .line 380
    .line 381
    move-object/from16 v18, v7

    .line 382
    .line 383
    const-string v7, "items"

    .line 384
    .line 385
    invoke-virtual {v7, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v7

    .line 389
    if-eqz v7, :cond_7

    .line 390
    .line 391
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 392
    .line 393
    .line 394
    move-result-object v7

    .line 395
    invoke-virtual {v14, v13}, Landroid/os/Bundle;->getParcelableArray(Ljava/lang/String;)[Landroid/os/Parcelable;

    .line 396
    .line 397
    .line 398
    move-result-object v13

    .line 399
    invoke-virtual {v7, v13, v6}, LRe/o4;->O([Landroid/os/Parcelable;I)V

    .line 400
    .line 401
    .line 402
    :cond_7
    move-object/from16 v7, v18

    .line 403
    .line 404
    goto :goto_2

    .line 405
    :cond_8
    invoke-virtual {v0}, LRe/q0;->a()LRe/G;

    .line 406
    .line 407
    .line 408
    move-result-object v6

    .line 409
    iget-object v7, v6, LRe/G;->c:Ljava/lang/String;

    .line 410
    .line 411
    iget-object v13, v6, LRe/G;->a:Ljava/lang/String;

    .line 412
    .line 413
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    const/4 v14, 0x2

    .line 418
    invoke-virtual {v0, v14}, LRe/m0;->q(I)Z

    .line 419
    .line 420
    .line 421
    move-result v0

    .line 422
    if-eqz v0, :cond_9

    .line 423
    .line 424
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    invoke-virtual {v0}, LRe/m0;->t()LRe/o0;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    invoke-virtual {v5}, LRe/R0;->q()LRe/f0;

    .line 433
    .line 434
    .line 435
    move-result-object v14

    .line 436
    invoke-virtual {v14, v6}, LRe/f0;->a(LRe/G;)Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v14

    .line 440
    move-object/from16 v38, v8

    .line 441
    .line 442
    const-string v8, "Logging event"

    .line 443
    .line 444
    invoke-virtual {v0, v14, v8}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    goto :goto_3

    .line 448
    :cond_9
    move-object/from16 v38, v8

    .line 449
    .line 450
    :goto_3
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 451
    .line 452
    .line 453
    move-result-object v0

    .line 454
    invoke-virtual {v0}, LRe/o;->v0()V

    .line 455
    .line 456
    .line 457
    :try_start_0
    invoke-virtual {v1, v2}, LRe/c4;->e(LRe/k4;)LRe/P;

    .line 458
    .line 459
    .line 460
    const-string v0, "ecommerce_purchase"

    .line 461
    .line 462
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 463
    .line 464
    .line 465
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 466
    const-string v8, "refund"

    .line 467
    .line 468
    if-nez v0, :cond_b

    .line 469
    .line 470
    :try_start_1
    const-string v0, "purchase"

    .line 471
    .line 472
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    move-result v0

    .line 476
    if-nez v0, :cond_b

    .line 477
    .line 478
    invoke-virtual {v8, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    move-result v0

    .line 482
    if-eqz v0, :cond_a

    .line 483
    .line 484
    goto :goto_4

    .line 485
    :cond_a
    const/4 v0, 0x0

    .line 486
    goto :goto_5

    .line 487
    :catchall_0
    move-exception v0

    .line 488
    move-object v3, v1

    .line 489
    goto/16 :goto_2a

    .line 490
    .line 491
    :cond_b
    :goto_4
    move/from16 v0, v33

    .line 492
    .line 493
    :goto_5
    const-string v14, "_iap"

    .line 494
    .line 495
    invoke-virtual {v14, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 496
    .line 497
    .line 498
    move-result v14
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 499
    move/from16 v18, v14

    .line 500
    .line 501
    const-string v14, "value"

    .line 502
    .line 503
    move-object/from16 v39, v9

    .line 504
    .line 505
    iget-object v9, v6, LRe/G;->b:LRe/F;

    .line 506
    .line 507
    if-nez v18, :cond_c

    .line 508
    .line 509
    if-eqz v0, :cond_d

    .line 510
    .line 511
    :cond_c
    move-object/from16 v40, v10

    .line 512
    .line 513
    goto :goto_6

    .line 514
    :cond_d
    move-object/from16 v42, v3

    .line 515
    .line 516
    move-object/from16 v43, v4

    .line 517
    .line 518
    move-object/from16 v41, v5

    .line 519
    .line 520
    move-object/from16 v40, v10

    .line 521
    .line 522
    :cond_e
    move-object/from16 v19, v12

    .line 523
    .line 524
    :cond_f
    move-object/from16 v3, v25

    .line 525
    .line 526
    goto/16 :goto_d

    .line 527
    .line 528
    :goto_6
    :try_start_2
    invoke-virtual {v9}, LRe/F;->d0()Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 532
    move-object/from16 v41, v5

    .line 533
    .line 534
    iget-object v5, v9, LRe/F;->a:Landroid/os/Bundle;

    .line 535
    .line 536
    if-eqz v0, :cond_12

    .line 537
    .line 538
    :try_start_3
    invoke-virtual {v9}, LRe/F;->a0()Ljava/lang/Double;

    .line 539
    .line 540
    .line 541
    move-result-object v0

    .line 542
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 543
    .line 544
    .line 545
    move-result-wide v18

    .line 546
    const-wide v20, 0x412e848000000000L    # 1000000.0

    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    mul-double v18, v18, v20

    .line 552
    .line 553
    const-wide/16 v22, 0x0

    .line 554
    .line 555
    cmpl-double v0, v18, v22

    .line 556
    .line 557
    if-nez v0, :cond_10

    .line 558
    .line 559
    move-object/from16 v42, v3

    .line 560
    .line 561
    move-object/from16 v43, v4

    .line 562
    .line 563
    invoke-virtual {v5, v14}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 564
    .line 565
    .line 566
    move-result-wide v3

    .line 567
    long-to-double v3, v3

    .line 568
    mul-double v18, v3, v20

    .line 569
    .line 570
    goto :goto_7

    .line 571
    :cond_10
    move-object/from16 v42, v3

    .line 572
    .line 573
    move-object/from16 v43, v4

    .line 574
    .line 575
    :goto_7
    const-wide/high16 v3, 0x43e0000000000000L    # 9.223372036854776E18

    .line 576
    .line 577
    cmpg-double v0, v18, v3

    .line 578
    .line 579
    if-gtz v0, :cond_11

    .line 580
    .line 581
    const-wide/high16 v3, -0x3c20000000000000L    # -9.223372036854776E18

    .line 582
    .line 583
    cmpl-double v0, v18, v3

    .line 584
    .line 585
    if-ltz v0, :cond_11

    .line 586
    .line 587
    invoke-static/range {v18 .. v19}, Ljava/lang/Math;->round(D)J

    .line 588
    .line 589
    .line 590
    move-result-wide v3

    .line 591
    invoke-virtual {v8, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 592
    .line 593
    .line 594
    move-result v0

    .line 595
    if-eqz v0, :cond_13

    .line 596
    .line 597
    neg-long v3, v3

    .line 598
    goto :goto_8

    .line 599
    :cond_11
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 600
    .line 601
    .line 602
    move-result-object v0

    .line 603
    invoke-virtual {v0}, LRe/m0;->u()LRe/o0;

    .line 604
    .line 605
    .line 606
    move-result-object v0

    .line 607
    const-string v2, "Data lost. Currency value is too big. appId"

    .line 608
    .line 609
    invoke-static {v12}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 610
    .line 611
    .line 612
    move-result-object v3

    .line 613
    invoke-static/range {v18 .. v19}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 614
    .line 615
    .line 616
    move-result-object v4

    .line 617
    invoke-virtual {v0, v2, v3, v4}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 618
    .line 619
    .line 620
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 621
    .line 622
    .line 623
    move-result-object v0

    .line 624
    invoke-virtual {v0}, LRe/o;->z0()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 625
    .line 626
    .line 627
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 628
    .line 629
    .line 630
    move-result-object v0

    .line 631
    invoke-virtual {v0}, LRe/o;->x0()V

    .line 632
    .line 633
    .line 634
    return-void

    .line 635
    :cond_12
    move-object/from16 v42, v3

    .line 636
    .line 637
    move-object/from16 v43, v4

    .line 638
    .line 639
    :try_start_4
    invoke-virtual {v5, v14}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 640
    .line 641
    .line 642
    move-result-wide v3

    .line 643
    :cond_13
    :goto_8
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 644
    .line 645
    .line 646
    move-result v0

    .line 647
    if-nez v0, :cond_e

    .line 648
    .line 649
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 650
    .line 651
    invoke-virtual {v10, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 652
    .line 653
    .line 654
    move-result-object v0

    .line 655
    const-string v5, "[A-Z]{3}"

    .line 656
    .line 657
    invoke-virtual {v0, v5}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 658
    .line 659
    .line 660
    move-result v5

    .line 661
    if-eqz v5, :cond_e

    .line 662
    .line 663
    new-instance v5, Ljava/lang/StringBuilder;

    .line 664
    .line 665
    const-string v8, "_ltv_"

    .line 666
    .line 667
    invoke-direct {v5, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 668
    .line 669
    .line 670
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 671
    .line 672
    .line 673
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 674
    .line 675
    .line 676
    move-result-object v5

    .line 677
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 678
    .line 679
    .line 680
    move-result-object v0

    .line 681
    invoke-virtual {v0, v12, v5}, LRe/o;->j0(Ljava/lang/String;Ljava/lang/String;)LRe/l4;

    .line 682
    .line 683
    .line 684
    move-result-object v0

    .line 685
    if-eqz v0, :cond_14

    .line 686
    .line 687
    iget-object v0, v0, LRe/l4;->e:Ljava/lang/Object;

    .line 688
    .line 689
    instance-of v8, v0, Ljava/lang/Long;

    .line 690
    .line 691
    if-nez v8, :cond_15

    .line 692
    .line 693
    :cond_14
    move-object/from16 v21, v5

    .line 694
    .line 695
    goto :goto_a

    .line 696
    :cond_15
    check-cast v0, Ljava/lang/Long;

    .line 697
    .line 698
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 699
    .line 700
    .line 701
    move-result-wide v18

    .line 702
    move-wide/from16 v19, v18

    .line 703
    .line 704
    new-instance v18, LRe/l4;

    .line 705
    .line 706
    iget-object v0, v6, LRe/G;->c:Ljava/lang/String;

    .line 707
    .line 708
    invoke-virtual {v1}, LRe/c4;->b()Lse/a;

    .line 709
    .line 710
    .line 711
    move-result-object v8

    .line 712
    invoke-virtual {v8}, Lse/a;->a()J

    .line 713
    .line 714
    .line 715
    move-result-wide v22

    .line 716
    add-long v3, v19, v3

    .line 717
    .line 718
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 719
    .line 720
    .line 721
    move-result-object v24

    .line 722
    move-object/from16 v20, v0

    .line 723
    .line 724
    move-object/from16 v21, v5

    .line 725
    .line 726
    move-object/from16 v19, v12

    .line 727
    .line 728
    invoke-direct/range {v18 .. v24}, LRe/l4;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Object;)V

    .line 729
    .line 730
    .line 731
    move-object/from16 v12, v19

    .line 732
    .line 733
    move-object/from16 v19, v12

    .line 734
    .line 735
    :goto_9
    move-object/from16 v0, v18

    .line 736
    .line 737
    goto :goto_c

    .line 738
    :goto_a
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 739
    .line 740
    .line 741
    move-result-object v5

    .line 742
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 743
    .line 744
    .line 745
    move-result-object v0

    .line 746
    sget-object v8, LRe/I;->S:LRe/S;

    .line 747
    .line 748
    invoke-virtual {v0, v12, v8}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 749
    .line 750
    .line 751
    move-result v0

    .line 752
    add-int/lit8 v0, v0, -0x1

    .line 753
    .line 754
    invoke-static {v12}, Lne/m;->e(Ljava/lang/String;)V

    .line 755
    .line 756
    .line 757
    invoke-virtual {v5}, LRe/u1;->g()V

    .line 758
    .line 759
    .line 760
    invoke-virtual {v5}, LRe/Y3;->m()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 761
    .line 762
    .line 763
    :try_start_5
    invoke-virtual {v5}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 764
    .line 765
    .line 766
    move-result-object v8

    .line 767
    const-string v10, "delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like \'!_ltv!_%\' escape \'!\'order by set_timestamp desc limit ?,10);"

    .line 768
    .line 769
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 770
    .line 771
    .line 772
    move-result-object v0

    .line 773
    filled-new-array {v12, v12, v0}, [Ljava/lang/String;

    .line 774
    .line 775
    .line 776
    move-result-object v0

    .line 777
    invoke-virtual {v8, v10, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 778
    .line 779
    .line 780
    goto :goto_b

    .line 781
    :catch_0
    move-exception v0

    .line 782
    :try_start_6
    invoke-virtual {v5}, LRe/u1;->j()LRe/m0;

    .line 783
    .line 784
    .line 785
    move-result-object v5

    .line 786
    invoke-virtual {v5}, LRe/m0;->s()LRe/o0;

    .line 787
    .line 788
    .line 789
    move-result-object v5

    .line 790
    const-string v8, "Error pruning currencies. appId"

    .line 791
    .line 792
    invoke-static {v12}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 793
    .line 794
    .line 795
    move-result-object v10

    .line 796
    invoke-virtual {v5, v8, v10, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 797
    .line 798
    .line 799
    :goto_b
    new-instance v18, LRe/l4;

    .line 800
    .line 801
    iget-object v0, v6, LRe/G;->c:Ljava/lang/String;

    .line 802
    .line 803
    invoke-virtual {v1}, LRe/c4;->b()Lse/a;

    .line 804
    .line 805
    .line 806
    move-result-object v5

    .line 807
    invoke-virtual {v5}, Lse/a;->a()J

    .line 808
    .line 809
    .line 810
    move-result-wide v22

    .line 811
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 812
    .line 813
    .line 814
    move-result-object v24

    .line 815
    move-object/from16 v20, v0

    .line 816
    .line 817
    move-object/from16 v19, v12

    .line 818
    .line 819
    invoke-direct/range {v18 .. v24}, LRe/l4;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Object;)V

    .line 820
    .line 821
    .line 822
    goto :goto_9

    .line 823
    :goto_c
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 824
    .line 825
    .line 826
    move-result-object v3

    .line 827
    invoke-virtual {v3, v0}, LRe/o;->R(LRe/l4;)Z

    .line 828
    .line 829
    .line 830
    move-result v3

    .line 831
    if-nez v3, :cond_f

    .line 832
    .line 833
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 834
    .line 835
    .line 836
    move-result-object v3

    .line 837
    invoke-virtual {v3}, LRe/m0;->s()LRe/o0;

    .line 838
    .line 839
    .line 840
    move-result-object v3

    .line 841
    const-string v4, "Too many unique user properties are set. Ignoring user property. appId"

    .line 842
    .line 843
    invoke-static/range {v19 .. v19}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 844
    .line 845
    .line 846
    move-result-object v5

    .line 847
    invoke-virtual/range {v41 .. v41}, LRe/R0;->q()LRe/f0;

    .line 848
    .line 849
    .line 850
    move-result-object v8

    .line 851
    iget-object v10, v0, LRe/l4;->c:Ljava/lang/String;

    .line 852
    .line 853
    invoke-virtual {v8, v10}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 854
    .line 855
    .line 856
    move-result-object v8

    .line 857
    iget-object v0, v0, LRe/l4;->e:Ljava/lang/Object;

    .line 858
    .line 859
    invoke-virtual {v3, v4, v5, v8, v0}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 860
    .line 861
    .line 862
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 863
    .line 864
    .line 865
    const/16 v20, 0x9

    .line 866
    .line 867
    const/16 v21, 0x0

    .line 868
    .line 869
    const/16 v22, 0x0

    .line 870
    .line 871
    const/16 v23, 0x0

    .line 872
    .line 873
    move-object/from16 v18, v25

    .line 874
    .line 875
    invoke-static/range {v18 .. v23}, LRe/o4;->A(LRe/n4;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 876
    .line 877
    .line 878
    move-object/from16 v3, v18

    .line 879
    .line 880
    :goto_d
    invoke-static {v13}, LRe/o4;->o0(Ljava/lang/String;)Z

    .line 881
    .line 882
    .line 883
    move-result v25

    .line 884
    invoke-virtual {v15, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 885
    .line 886
    .line 887
    move-result v27

    .line 888
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 889
    .line 890
    .line 891
    invoke-static {v9}, LRe/o4;->p(LRe/F;)J

    .line 892
    .line 893
    .line 894
    move-result-wide v4

    .line 895
    move-object v8, v3

    .line 896
    move-wide/from16 v20, v4

    .line 897
    .line 898
    const-wide/16 v3, 0x1

    .line 899
    .line 900
    add-long v22, v20, v3

    .line 901
    .line 902
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 903
    .line 904
    .line 905
    move-result-object v18

    .line 906
    move-object/from16 v21, v19

    .line 907
    .line 908
    invoke-virtual {v1}, LRe/c4;->l0()J

    .line 909
    .line 910
    .line 911
    move-result-wide v19

    .line 912
    const/16 v26, 0x0

    .line 913
    .line 914
    const/16 v28, 0x0

    .line 915
    .line 916
    const/16 v29, 0x0

    .line 917
    .line 918
    const/16 v30, 0x0

    .line 919
    .line 920
    const/16 v24, 0x1

    .line 921
    .line 922
    invoke-virtual/range {v18 .. v30}, LRe/o;->v(JLjava/lang/String;JZZZZZZZ)LRe/s;

    .line 923
    .line 924
    .line 925
    move-result-object v0

    .line 926
    move-object/from16 v19, v21

    .line 927
    .line 928
    move/from16 v5, v25

    .line 929
    .line 930
    move-wide/from16 v28, v3

    .line 931
    .line 932
    iget-wide v3, v0, LRe/s;->b:J

    .line 933
    .line 934
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 935
    .line 936
    .line 937
    sget-object v10, LRe/I;->l:LRe/S;

    .line 938
    .line 939
    const/4 v12, 0x0

    .line 940
    invoke-virtual {v10, v12}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 941
    .line 942
    .line 943
    move-result-object v10

    .line 944
    check-cast v10, Ljava/lang/Integer;

    .line 945
    .line 946
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 947
    .line 948
    .line 949
    move-result v10

    .line 950
    move-wide/from16 v20, v3

    .line 951
    .line 952
    int-to-long v3, v10

    .line 953
    sub-long v3, v20, v3

    .line 954
    .line 955
    move-wide/from16 v20, v3

    .line 956
    .line 957
    const-wide/16 v3, 0x0

    .line 958
    .line 959
    cmp-long v10, v20, v3

    .line 960
    .line 961
    const-wide/16 v22, 0x3e8

    .line 962
    .line 963
    if-lez v10, :cond_17

    .line 964
    .line 965
    rem-long v3, v20, v22

    .line 966
    .line 967
    cmp-long v2, v3, v28

    .line 968
    .line 969
    if-nez v2, :cond_16

    .line 970
    .line 971
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 972
    .line 973
    .line 974
    move-result-object v2

    .line 975
    invoke-virtual {v2}, LRe/m0;->s()LRe/o0;

    .line 976
    .line 977
    .line 978
    move-result-object v2

    .line 979
    const-string v3, "Data loss. Too many events logged. appId, count"

    .line 980
    .line 981
    invoke-static/range {v19 .. v19}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 982
    .line 983
    .line 984
    move-result-object v4

    .line 985
    iget-wide v5, v0, LRe/s;->b:J

    .line 986
    .line 987
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 988
    .line 989
    .line 990
    move-result-object v0

    .line 991
    invoke-virtual {v2, v3, v4, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 992
    .line 993
    .line 994
    :cond_16
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 995
    .line 996
    .line 997
    move-result-object v0

    .line 998
    invoke-virtual {v0}, LRe/o;->z0()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 999
    .line 1000
    .line 1001
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v0

    .line 1005
    invoke-virtual {v0}, LRe/o;->x0()V

    .line 1006
    .line 1007
    .line 1008
    return-void

    .line 1009
    :cond_17
    if-eqz v5, :cond_1a

    .line 1010
    .line 1011
    move-wide/from16 v44, v3

    .line 1012
    .line 1013
    :try_start_7
    iget-wide v3, v0, LRe/s;->a:J

    .line 1014
    .line 1015
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 1016
    .line 1017
    .line 1018
    sget-object v10, LRe/I;->n:LRe/S;

    .line 1019
    .line 1020
    const/4 v12, 0x0

    .line 1021
    invoke-virtual {v10, v12}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1022
    .line 1023
    .line 1024
    move-result-object v10

    .line 1025
    check-cast v10, Ljava/lang/Integer;

    .line 1026
    .line 1027
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 1028
    .line 1029
    .line 1030
    move-result v10

    .line 1031
    move-wide/from16 v20, v3

    .line 1032
    .line 1033
    int-to-long v3, v10

    .line 1034
    sub-long v3, v20, v3

    .line 1035
    .line 1036
    cmp-long v10, v3, v44

    .line 1037
    .line 1038
    if-lez v10, :cond_19

    .line 1039
    .line 1040
    rem-long v3, v3, v22

    .line 1041
    .line 1042
    cmp-long v2, v3, v28

    .line 1043
    .line 1044
    if-nez v2, :cond_18

    .line 1045
    .line 1046
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v2

    .line 1050
    invoke-virtual {v2}, LRe/m0;->s()LRe/o0;

    .line 1051
    .line 1052
    .line 1053
    move-result-object v2

    .line 1054
    const-string v3, "Data loss. Too many public events logged. appId, count"

    .line 1055
    .line 1056
    invoke-static/range {v19 .. v19}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v4

    .line 1060
    iget-wide v9, v0, LRe/s;->a:J

    .line 1061
    .line 1062
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1063
    .line 1064
    .line 1065
    move-result-object v0

    .line 1066
    invoke-virtual {v2, v3, v4, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1067
    .line 1068
    .line 1069
    :cond_18
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 1070
    .line 1071
    .line 1072
    const-string v21, "_ev"

    .line 1073
    .line 1074
    iget-object v0, v6, LRe/G;->a:Ljava/lang/String;

    .line 1075
    .line 1076
    const/16 v23, 0x0

    .line 1077
    .line 1078
    const/16 v20, 0x10

    .line 1079
    .line 1080
    move-object/from16 v22, v0

    .line 1081
    .line 1082
    move-object/from16 v18, v8

    .line 1083
    .line 1084
    invoke-static/range {v18 .. v23}, LRe/o4;->A(LRe/n4;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 1085
    .line 1086
    .line 1087
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v0

    .line 1091
    invoke-virtual {v0}, LRe/o;->z0()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 1092
    .line 1093
    .line 1094
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v0

    .line 1098
    invoke-virtual {v0}, LRe/o;->x0()V

    .line 1099
    .line 1100
    .line 1101
    return-void

    .line 1102
    :cond_19
    :goto_e
    move-object v3, v8

    .line 1103
    move-object/from16 v12, v19

    .line 1104
    .line 1105
    goto :goto_f

    .line 1106
    :cond_1a
    move-wide/from16 v44, v3

    .line 1107
    .line 1108
    goto :goto_e

    .line 1109
    :goto_f
    if-eqz v27, :cond_1c

    .line 1110
    .line 1111
    move-object v8, v3

    .line 1112
    :try_start_8
    iget-wide v3, v0, LRe/s;->d:J

    .line 1113
    .line 1114
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v10

    .line 1118
    sget-object v15, LRe/I;->m:LRe/S;

    .line 1119
    .line 1120
    invoke-virtual {v10, v11, v15}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 1121
    .line 1122
    .line 1123
    move-result v10

    .line 1124
    const v15, 0xf4240

    .line 1125
    .line 1126
    .line 1127
    invoke-static {v15, v10}, Ljava/lang/Math;->min(II)I

    .line 1128
    .line 1129
    .line 1130
    move-result v10

    .line 1131
    const/4 v15, 0x0

    .line 1132
    invoke-static {v15, v10}, Ljava/lang/Math;->max(II)I

    .line 1133
    .line 1134
    .line 1135
    move-result v10

    .line 1136
    move-wide/from16 v18, v3

    .line 1137
    .line 1138
    int-to-long v3, v10

    .line 1139
    sub-long v3, v18, v3

    .line 1140
    .line 1141
    cmp-long v10, v3, v44

    .line 1142
    .line 1143
    if-lez v10, :cond_1d

    .line 1144
    .line 1145
    cmp-long v2, v3, v28

    .line 1146
    .line 1147
    if-nez v2, :cond_1b

    .line 1148
    .line 1149
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v2

    .line 1153
    invoke-virtual {v2}, LRe/m0;->s()LRe/o0;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v2

    .line 1157
    const-string v3, "Too many error events logged. appId, count"

    .line 1158
    .line 1159
    invoke-static {v12}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 1160
    .line 1161
    .line 1162
    move-result-object v4

    .line 1163
    iget-wide v5, v0, LRe/s;->d:J

    .line 1164
    .line 1165
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1166
    .line 1167
    .line 1168
    move-result-object v0

    .line 1169
    invoke-virtual {v2, v3, v4, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1170
    .line 1171
    .line 1172
    :cond_1b
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 1173
    .line 1174
    .line 1175
    move-result-object v0

    .line 1176
    invoke-virtual {v0}, LRe/o;->z0()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 1177
    .line 1178
    .line 1179
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 1180
    .line 1181
    .line 1182
    move-result-object v0

    .line 1183
    invoke-virtual {v0}, LRe/o;->x0()V

    .line 1184
    .line 1185
    .line 1186
    return-void

    .line 1187
    :cond_1c
    move-object v8, v3

    .line 1188
    :cond_1d
    :try_start_9
    invoke-virtual {v9}, LRe/F;->b0()Landroid/os/Bundle;

    .line 1189
    .line 1190
    .line 1191
    move-result-object v0

    .line 1192
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v3

    .line 1196
    const-string v4, "_o"

    .line 1197
    .line 1198
    invoke-virtual {v3, v0, v4, v7}, LRe/o4;->E(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1199
    .line 1200
    .line 1201
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 1202
    .line 1203
    .line 1204
    move-result-object v3

    .line 1205
    iget-object v4, v2, LRe/k4;->f0:Ljava/lang/String;

    .line 1206
    .line 1207
    invoke-virtual {v3, v12, v4}, LRe/o4;->k0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 1208
    .line 1209
    .line 1210
    move-result v3
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 1211
    const-string v4, "_r"

    .line 1212
    .line 1213
    if-eqz v3, :cond_1e

    .line 1214
    .line 1215
    :try_start_a
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 1216
    .line 1217
    .line 1218
    move-result-object v3

    .line 1219
    const-string v9, "_dbg"

    .line 1220
    .line 1221
    invoke-static/range {v28 .. v29}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v10

    .line 1225
    invoke-virtual {v3, v0, v9, v10}, LRe/o4;->E(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1226
    .line 1227
    .line 1228
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 1229
    .line 1230
    .line 1231
    move-result-object v3

    .line 1232
    invoke-static/range {v28 .. v29}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v9

    .line 1236
    invoke-virtual {v3, v0, v4, v9}, LRe/o4;->E(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1237
    .line 1238
    .line 1239
    :cond_1e
    const-string v3, "_s"

    .line 1240
    .line 1241
    invoke-virtual {v3, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1242
    .line 1243
    .line 1244
    move-result v3

    .line 1245
    if-eqz v3, :cond_1f

    .line 1246
    .line 1247
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 1248
    .line 1249
    .line 1250
    move-result-object v3

    .line 1251
    move-object/from16 v9, v43

    .line 1252
    .line 1253
    invoke-virtual {v3, v11, v9}, LRe/o;->j0(Ljava/lang/String;Ljava/lang/String;)LRe/l4;

    .line 1254
    .line 1255
    .line 1256
    move-result-object v3

    .line 1257
    if-eqz v3, :cond_1f

    .line 1258
    .line 1259
    iget-object v10, v3, LRe/l4;->e:Ljava/lang/Object;

    .line 1260
    .line 1261
    instance-of v10, v10, Ljava/lang/Long;

    .line 1262
    .line 1263
    if-eqz v10, :cond_1f

    .line 1264
    .line 1265
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 1266
    .line 1267
    .line 1268
    move-result-object v10

    .line 1269
    iget-object v3, v3, LRe/l4;->e:Ljava/lang/Object;

    .line 1270
    .line 1271
    invoke-virtual {v10, v0, v9, v3}, LRe/o4;->E(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1272
    .line 1273
    .line 1274
    :cond_1f
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 1275
    .line 1276
    .line 1277
    move-result-object v3

    .line 1278
    sget-object v9, LRe/I;->g1:LRe/S;

    .line 1279
    .line 1280
    const/4 v10, 0x0

    .line 1281
    invoke-virtual {v3, v10, v9}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 1282
    .line 1283
    .line 1284
    move-result v3

    .line 1285
    if-eqz v3, :cond_20

    .line 1286
    .line 1287
    const-string v3, "am"

    .line 1288
    .line 1289
    invoke-static {v7, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1290
    .line 1291
    .line 1292
    move-result v3

    .line 1293
    if-eqz v3, :cond_20

    .line 1294
    .line 1295
    const-string v3, "_ai"

    .line 1296
    .line 1297
    invoke-virtual {v13, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1298
    .line 1299
    .line 1300
    move-result v3

    .line 1301
    if-eqz v3, :cond_20

    .line 1302
    .line 1303
    invoke-virtual {v0, v14}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 1304
    .line 1305
    .line 1306
    move-result-object v3

    .line 1307
    if-eqz v3, :cond_20

    .line 1308
    .line 1309
    instance-of v7, v3, Ljava/lang/String;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 1310
    .line 1311
    if-eqz v7, :cond_20

    .line 1312
    .line 1313
    :try_start_b
    check-cast v3, Ljava/lang/String;

    .line 1314
    .line 1315
    invoke-static {v3}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 1316
    .line 1317
    .line 1318
    move-result-wide v9

    .line 1319
    invoke-virtual {v0, v14}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 1320
    .line 1321
    .line 1322
    invoke-virtual {v0, v14, v9, v10}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V
    :try_end_b
    .catch Ljava/lang/NumberFormatException; {:try_start_b .. :try_end_b} :catch_1
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 1323
    .line 1324
    .line 1325
    :catch_1
    :cond_20
    :try_start_c
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 1326
    .line 1327
    .line 1328
    move-result-object v3

    .line 1329
    invoke-virtual {v3, v12}, LRe/o;->t(Ljava/lang/String;)J

    .line 1330
    .line 1331
    .line 1332
    move-result-wide v9

    .line 1333
    cmp-long v3, v9, v44

    .line 1334
    .line 1335
    if-lez v3, :cond_21

    .line 1336
    .line 1337
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 1338
    .line 1339
    .line 1340
    move-result-object v3

    .line 1341
    invoke-virtual {v3}, LRe/m0;->u()LRe/o0;

    .line 1342
    .line 1343
    .line 1344
    move-result-object v3

    .line 1345
    const-string v7, "Data lost. Too many events stored on disk, deleted. appId"

    .line 1346
    .line 1347
    invoke-static {v12}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v13

    .line 1351
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1352
    .line 1353
    .line 1354
    move-result-object v9

    .line 1355
    invoke-virtual {v3, v7, v13, v9}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1356
    .line 1357
    .line 1358
    :cond_21
    new-instance v18, LRe/D;

    .line 1359
    .line 1360
    iget-object v3, v1, LRe/c4;->x:LRe/R0;

    .line 1361
    .line 1362
    iget-object v7, v6, LRe/G;->c:Ljava/lang/String;

    .line 1363
    .line 1364
    iget-object v9, v6, LRe/G;->a:Ljava/lang/String;

    .line 1365
    .line 1366
    iget-wide v13, v6, LRe/G;->d:J

    .line 1367
    .line 1368
    const-wide/16 v25, 0x0

    .line 1369
    .line 1370
    move-object/from16 v27, v0

    .line 1371
    .line 1372
    move-object/from16 v19, v3

    .line 1373
    .line 1374
    move-object/from16 v20, v7

    .line 1375
    .line 1376
    move-object/from16 v22, v9

    .line 1377
    .line 1378
    move-object/from16 v21, v12

    .line 1379
    .line 1380
    move-wide/from16 v23, v13

    .line 1381
    .line 1382
    invoke-direct/range {v18 .. v27}, LRe/D;-><init>(LRe/R0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLandroid/os/Bundle;)V

    .line 1383
    .line 1384
    .line 1385
    move-object/from16 v0, v18

    .line 1386
    .line 1387
    iget-object v3, v0, LRe/D;->b:Ljava/lang/String;

    .line 1388
    .line 1389
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 1390
    .line 1391
    .line 1392
    move-result-object v6

    .line 1393
    move-object/from16 v7, v42

    .line 1394
    .line 1395
    invoke-virtual {v6, v7, v12, v3}, LRe/o;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LRe/C;

    .line 1396
    .line 1397
    .line 1398
    move-result-object v6

    .line 1399
    if-nez v6, :cond_23

    .line 1400
    .line 1401
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 1402
    .line 1403
    .line 1404
    move-result-object v6

    .line 1405
    invoke-virtual {v6, v12}, LRe/o;->e0(Ljava/lang/String;)J

    .line 1406
    .line 1407
    .line 1408
    move-result-wide v9

    .line 1409
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 1410
    .line 1411
    .line 1412
    move-result-object v6

    .line 1413
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1414
    .line 1415
    .line 1416
    sget-object v13, LRe/I;->V:LRe/S;

    .line 1417
    .line 1418
    invoke-virtual {v6, v12, v13}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 1419
    .line 1420
    .line 1421
    move-result v6

    .line 1422
    const/16 v14, 0x7d0

    .line 1423
    .line 1424
    invoke-static {v6, v14}, Ljava/lang/Math;->min(II)I

    .line 1425
    .line 1426
    .line 1427
    move-result v6

    .line 1428
    const/16 v15, 0x1f4

    .line 1429
    .line 1430
    invoke-static {v6, v15}, Ljava/lang/Math;->max(II)I

    .line 1431
    .line 1432
    .line 1433
    move-result v6

    .line 1434
    int-to-long v14, v6

    .line 1435
    cmp-long v6, v9, v14

    .line 1436
    .line 1437
    if-ltz v6, :cond_22

    .line 1438
    .line 1439
    if-eqz v5, :cond_22

    .line 1440
    .line 1441
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 1442
    .line 1443
    .line 1444
    move-result-object v0

    .line 1445
    invoke-virtual {v0}, LRe/m0;->s()LRe/o0;

    .line 1446
    .line 1447
    .line 1448
    move-result-object v0

    .line 1449
    const-string v2, "Too many event names used, ignoring event. appId, name, supported count"

    .line 1450
    .line 1451
    invoke-static {v12}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 1452
    .line 1453
    .line 1454
    move-result-object v4

    .line 1455
    invoke-virtual/range {v41 .. v41}, LRe/R0;->q()LRe/f0;

    .line 1456
    .line 1457
    .line 1458
    move-result-object v5

    .line 1459
    invoke-virtual {v5, v3}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 1460
    .line 1461
    .line 1462
    move-result-object v3

    .line 1463
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 1464
    .line 1465
    .line 1466
    move-result-object v5

    .line 1467
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1468
    .line 1469
    .line 1470
    invoke-virtual {v5, v12, v13}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 1471
    .line 1472
    .line 1473
    move-result v5

    .line 1474
    const/16 v6, 0x7d0

    .line 1475
    .line 1476
    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    .line 1477
    .line 1478
    .line 1479
    move-result v5

    .line 1480
    const/16 v6, 0x1f4

    .line 1481
    .line 1482
    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    .line 1483
    .line 1484
    .line 1485
    move-result v5

    .line 1486
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1487
    .line 1488
    .line 1489
    move-result-object v5

    .line 1490
    invoke-virtual {v0, v2, v4, v3, v5}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1491
    .line 1492
    .line 1493
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 1494
    .line 1495
    .line 1496
    const/16 v20, 0x8

    .line 1497
    .line 1498
    const/16 v21, 0x0

    .line 1499
    .line 1500
    const/16 v22, 0x0

    .line 1501
    .line 1502
    const/16 v23, 0x0

    .line 1503
    .line 1504
    move-object/from16 v18, v8

    .line 1505
    .line 1506
    move-object/from16 v19, v12

    .line 1507
    .line 1508
    invoke-static/range {v18 .. v23}, LRe/o4;->A(LRe/n4;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 1509
    .line 1510
    .line 1511
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 1512
    .line 1513
    .line 1514
    move-result-object v0

    .line 1515
    invoke-virtual {v0}, LRe/o;->x0()V

    .line 1516
    .line 1517
    .line 1518
    return-void

    .line 1519
    :cond_22
    :try_start_d
    new-instance v5, LRe/C;

    .line 1520
    .line 1521
    iget-wide v9, v0, LRe/D;->d:J

    .line 1522
    .line 1523
    invoke-direct {v5, v12, v3, v9, v10}, LRe/C;-><init>(Ljava/lang/String;Ljava/lang/String;J)V

    .line 1524
    .line 1525
    .line 1526
    move-object/from16 v3, v41

    .line 1527
    .line 1528
    goto :goto_10

    .line 1529
    :cond_23
    iget-wide v9, v6, LRe/C;->f:J

    .line 1530
    .line 1531
    move-object/from16 v3, v41

    .line 1532
    .line 1533
    invoke-virtual {v0, v3, v9, v10}, LRe/D;->a(LRe/R0;J)LRe/D;

    .line 1534
    .line 1535
    .line 1536
    move-result-object v0

    .line 1537
    iget-wide v9, v0, LRe/D;->d:J

    .line 1538
    .line 1539
    invoke-virtual {v6, v9, v10}, LRe/C;->a(J)LRe/C;

    .line 1540
    .line 1541
    .line 1542
    move-result-object v5

    .line 1543
    :goto_10
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 1544
    .line 1545
    .line 1546
    move-result-object v6

    .line 1547
    invoke-virtual {v6, v7, v5}, LRe/o;->I(Ljava/lang/String;LRe/C;)V

    .line 1548
    .line 1549
    .line 1550
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 1551
    .line 1552
    .line 1553
    move-result-object v5

    .line 1554
    invoke-virtual {v5}, LRe/O0;->g()V

    .line 1555
    .line 1556
    .line 1557
    invoke-virtual {v1}, LRe/c4;->j0()V

    .line 1558
    .line 1559
    .line 1560
    iget-object v5, v0, LRe/D;->a:Ljava/lang/String;

    .line 1561
    .line 1562
    invoke-static {v5}, Lne/m;->e(Ljava/lang/String;)V

    .line 1563
    .line 1564
    .line 1565
    iget-object v5, v0, LRe/D;->a:Ljava/lang/String;

    .line 1566
    .line 1567
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1568
    .line 1569
    .line 1570
    move-result v5

    .line 1571
    invoke-static {v5}, Lne/m;->b(Z)V

    .line 1572
    .line 1573
    .line 1574
    invoke-static {}, Lcom/google/android/gms/internal/measurement/O1;->p2()Lcom/google/android/gms/internal/measurement/O1$a;

    .line 1575
    .line 1576
    .line 1577
    move-result-object v5

    .line 1578
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/O1$a;->N()V

    .line 1579
    .line 1580
    .line 1581
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/O1$a;->Z()V

    .line 1582
    .line 1583
    .line 1584
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1585
    .line 1586
    .line 1587
    move-result v6

    .line 1588
    if-nez v6, :cond_24

    .line 1589
    .line 1590
    invoke-virtual {v5, v11}, Lcom/google/android/gms/internal/measurement/O1$a;->x(Ljava/lang/String;)V

    .line 1591
    .line 1592
    .line 1593
    :cond_24
    invoke-static/range {v40 .. v40}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1594
    .line 1595
    .line 1596
    move-result v6

    .line 1597
    if-nez v6, :cond_25

    .line 1598
    .line 1599
    move-object/from16 v6, v40

    .line 1600
    .line 1601
    invoke-virtual {v5, v6}, Lcom/google/android/gms/internal/measurement/O1$a;->E(Ljava/lang/String;)V

    .line 1602
    .line 1603
    .line 1604
    goto :goto_11

    .line 1605
    :cond_25
    move-object/from16 v6, v40

    .line 1606
    .line 1607
    :goto_11
    invoke-static/range {v39 .. v39}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1608
    .line 1609
    .line 1610
    move-result v7

    .line 1611
    if-nez v7, :cond_26

    .line 1612
    .line 1613
    move-object/from16 v7, v39

    .line 1614
    .line 1615
    invoke-virtual {v5, v7}, Lcom/google/android/gms/internal/measurement/O1$a;->H(Ljava/lang/String;)V

    .line 1616
    .line 1617
    .line 1618
    goto :goto_12

    .line 1619
    :cond_26
    move-object/from16 v7, v39

    .line 1620
    .line 1621
    :goto_12
    invoke-static/range {v38 .. v38}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1622
    .line 1623
    .line 1624
    move-result v9

    .line 1625
    if-nez v9, :cond_27

    .line 1626
    .line 1627
    move-object/from16 v9, v38

    .line 1628
    .line 1629
    invoke-virtual {v5, v9}, Lcom/google/android/gms/internal/measurement/O1$a;->c0(Ljava/lang/String;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 1630
    .line 1631
    .line 1632
    goto :goto_13

    .line 1633
    :cond_27
    move-object/from16 v9, v38

    .line 1634
    .line 1635
    :goto_13
    const-wide/32 v12, -0x80000000

    .line 1636
    .line 1637
    .line 1638
    iget-wide v14, v2, LRe/k4;->k:J

    .line 1639
    .line 1640
    cmp-long v10, v14, v12

    .line 1641
    .line 1642
    if-eqz v10, :cond_28

    .line 1643
    .line 1644
    long-to-int v10, v14

    .line 1645
    :try_start_e
    invoke-virtual {v5, v10}, Lcom/google/android/gms/internal/measurement/O1$a;->F(I)V

    .line 1646
    .line 1647
    .line 1648
    :cond_28
    move-wide/from16 v12, v36

    .line 1649
    .line 1650
    invoke-virtual {v5, v12, v13}, Lcom/google/android/gms/internal/measurement/O1$a;->J(J)V

    .line 1651
    .line 1652
    .line 1653
    invoke-static/range {v35 .. v35}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1654
    .line 1655
    .line 1656
    move-result v10

    .line 1657
    if-nez v10, :cond_29

    .line 1658
    .line 1659
    move-object/from16 v10, v35

    .line 1660
    .line 1661
    invoke-virtual {v5, v10}, Lcom/google/android/gms/internal/measurement/O1$a;->V(Ljava/lang/String;)V

    .line 1662
    .line 1663
    .line 1664
    goto :goto_14

    .line 1665
    :cond_29
    move-object/from16 v10, v35

    .line 1666
    .line 1667
    :goto_14
    invoke-static {v11}, Lne/m;->h(Ljava/lang/Object;)V

    .line 1668
    .line 1669
    .line 1670
    move-object/from16 v38, v9

    .line 1671
    .line 1672
    invoke-virtual {v1, v11}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 1673
    .line 1674
    .line 1675
    move-result-object v9

    .line 1676
    move-object/from16 v40, v6

    .line 1677
    .line 1678
    move-wide/from16 v36, v12

    .line 1679
    .line 1680
    move-object/from16 v12, v34

    .line 1681
    .line 1682
    const/16 v13, 0x64

    .line 1683
    .line 1684
    invoke-static {v13, v12}, LRe/y1;->c(ILjava/lang/String;)LRe/y1;

    .line 1685
    .line 1686
    .line 1687
    move-result-object v6

    .line 1688
    invoke-virtual {v9, v6}, LRe/y1;->d(LRe/y1;)LRe/y1;

    .line 1689
    .line 1690
    .line 1691
    move-result-object v6

    .line 1692
    invoke-virtual {v6}, LRe/y1;->k()Ljava/lang/String;

    .line 1693
    .line 1694
    .line 1695
    move-result-object v9

    .line 1696
    invoke-virtual {v5, v9}, Lcom/google/android/gms/internal/measurement/O1$a;->K(Ljava/lang/String;)V

    .line 1697
    .line 1698
    .line 1699
    iget-object v9, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 1700
    .line 1701
    check-cast v9, Lcom/google/android/gms/internal/measurement/O1;

    .line 1702
    .line 1703
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/O1;->T()Ljava/lang/String;

    .line 1704
    .line 1705
    .line 1706
    move-result-object v9

    .line 1707
    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    .line 1708
    .line 1709
    .line 1710
    move-result v9

    .line 1711
    if-eqz v9, :cond_2a

    .line 1712
    .line 1713
    invoke-static/range {v32 .. v32}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1714
    .line 1715
    .line 1716
    move-result v9

    .line 1717
    if-nez v9, :cond_2a

    .line 1718
    .line 1719
    move-object/from16 v9, v32

    .line 1720
    .line 1721
    invoke-virtual {v5, v9}, Lcom/google/android/gms/internal/measurement/O1$a;->t(Ljava/lang/String;)V

    .line 1722
    .line 1723
    .line 1724
    :cond_2a
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 1725
    .line 1726
    .line 1727
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 1728
    .line 1729
    .line 1730
    move-result-object v9

    .line 1731
    sget-object v13, LRe/I;->U0:LRe/S;

    .line 1732
    .line 1733
    invoke-virtual {v9, v11, v13}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 1734
    .line 1735
    .line 1736
    move-result v9

    .line 1737
    if-eqz v9, :cond_34

    .line 1738
    .line 1739
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 1740
    .line 1741
    .line 1742
    invoke-static {v11}, LRe/o4;->j0(Ljava/lang/String;)Z

    .line 1743
    .line 1744
    .line 1745
    move-result v9

    .line 1746
    if-eqz v9, :cond_34

    .line 1747
    .line 1748
    iget v9, v2, LRe/k4;->d0:I

    .line 1749
    .line 1750
    invoke-virtual {v5, v9}, Lcom/google/android/gms/internal/measurement/O1$a;->C(I)V

    .line 1751
    .line 1752
    .line 1753
    move-wide/from16 v18, v14

    .line 1754
    .line 1755
    iget-wide v13, v2, LRe/k4;->e0:J

    .line 1756
    .line 1757
    sget-object v9, LRe/y1$a;->zza:LRe/y1$a;

    .line 1758
    .line 1759
    invoke-virtual {v6, v9}, LRe/y1;->i(LRe/y1$a;)Z

    .line 1760
    .line 1761
    .line 1762
    move-result v6

    .line 1763
    const-wide/16 v20, 0x20

    .line 1764
    .line 1765
    if-nez v6, :cond_2b

    .line 1766
    .line 1767
    cmp-long v6, v13, v44

    .line 1768
    .line 1769
    if-eqz v6, :cond_2b

    .line 1770
    .line 1771
    const-wide/16 v22, -0x2

    .line 1772
    .line 1773
    and-long v13, v13, v22

    .line 1774
    .line 1775
    or-long v13, v13, v20

    .line 1776
    .line 1777
    :cond_2b
    cmp-long v6, v13, v28

    .line 1778
    .line 1779
    if-nez v6, :cond_2c

    .line 1780
    .line 1781
    move/from16 v6, v33

    .line 1782
    .line 1783
    goto :goto_15

    .line 1784
    :cond_2c
    const/4 v6, 0x0

    .line 1785
    :goto_15
    invoke-virtual {v5, v6}, Lcom/google/android/gms/internal/measurement/O1$a;->s(Z)V

    .line 1786
    .line 1787
    .line 1788
    cmp-long v6, v13, v44

    .line 1789
    .line 1790
    if-eqz v6, :cond_35

    .line 1791
    .line 1792
    invoke-static {}, Lcom/google/android/gms/internal/measurement/G1;->t()Lcom/google/android/gms/internal/measurement/G1$a;

    .line 1793
    .line 1794
    .line 1795
    move-result-object v6

    .line 1796
    and-long v22, v13, v28

    .line 1797
    .line 1798
    cmp-long v9, v22, v44

    .line 1799
    .line 1800
    if-eqz v9, :cond_2d

    .line 1801
    .line 1802
    move/from16 v9, v33

    .line 1803
    .line 1804
    goto :goto_16

    .line 1805
    :cond_2d
    const/4 v9, 0x0

    .line 1806
    :goto_16
    invoke-virtual {v6, v9}, Lcom/google/android/gms/internal/measurement/G1$a;->o(Z)V

    .line 1807
    .line 1808
    .line 1809
    const-wide/16 v22, 0x2

    .line 1810
    .line 1811
    and-long v22, v13, v22

    .line 1812
    .line 1813
    cmp-long v9, v22, v44

    .line 1814
    .line 1815
    if-eqz v9, :cond_2e

    .line 1816
    .line 1817
    move/from16 v9, v33

    .line 1818
    .line 1819
    goto :goto_17

    .line 1820
    :cond_2e
    const/4 v9, 0x0

    .line 1821
    :goto_17
    invoke-virtual {v6, v9}, Lcom/google/android/gms/internal/measurement/G1$a;->q(Z)V

    .line 1822
    .line 1823
    .line 1824
    const-wide/16 v22, 0x4

    .line 1825
    .line 1826
    and-long v22, v13, v22

    .line 1827
    .line 1828
    cmp-long v9, v22, v44

    .line 1829
    .line 1830
    if-eqz v9, :cond_2f

    .line 1831
    .line 1832
    move/from16 v9, v33

    .line 1833
    .line 1834
    goto :goto_18

    .line 1835
    :cond_2f
    const/4 v9, 0x0

    .line 1836
    :goto_18
    invoke-virtual {v6, v9}, Lcom/google/android/gms/internal/measurement/G1$a;->r(Z)V

    .line 1837
    .line 1838
    .line 1839
    const-wide/16 v22, 0x8

    .line 1840
    .line 1841
    and-long v22, v13, v22

    .line 1842
    .line 1843
    cmp-long v9, v22, v44

    .line 1844
    .line 1845
    if-eqz v9, :cond_30

    .line 1846
    .line 1847
    move/from16 v9, v33

    .line 1848
    .line 1849
    goto :goto_19

    .line 1850
    :cond_30
    const/4 v9, 0x0

    .line 1851
    :goto_19
    invoke-virtual {v6, v9}, Lcom/google/android/gms/internal/measurement/G1$a;->s(Z)V

    .line 1852
    .line 1853
    .line 1854
    const-wide/16 v22, 0x10

    .line 1855
    .line 1856
    and-long v22, v13, v22

    .line 1857
    .line 1858
    cmp-long v9, v22, v44

    .line 1859
    .line 1860
    if-eqz v9, :cond_31

    .line 1861
    .line 1862
    move/from16 v9, v33

    .line 1863
    .line 1864
    goto :goto_1a

    .line 1865
    :cond_31
    const/4 v9, 0x0

    .line 1866
    :goto_1a
    invoke-virtual {v6, v9}, Lcom/google/android/gms/internal/measurement/G1$a;->n(Z)V

    .line 1867
    .line 1868
    .line 1869
    and-long v20, v13, v20

    .line 1870
    .line 1871
    cmp-long v9, v20, v44

    .line 1872
    .line 1873
    if-eqz v9, :cond_32

    .line 1874
    .line 1875
    move/from16 v9, v33

    .line 1876
    .line 1877
    goto :goto_1b

    .line 1878
    :cond_32
    const/4 v9, 0x0

    .line 1879
    :goto_1b
    invoke-virtual {v6, v9}, Lcom/google/android/gms/internal/measurement/G1$a;->m(Z)V

    .line 1880
    .line 1881
    .line 1882
    const-wide/16 v20, 0x40

    .line 1883
    .line 1884
    and-long v13, v13, v20

    .line 1885
    .line 1886
    cmp-long v9, v13, v44

    .line 1887
    .line 1888
    if-eqz v9, :cond_33

    .line 1889
    .line 1890
    move/from16 v9, v33

    .line 1891
    .line 1892
    goto :goto_1c

    .line 1893
    :cond_33
    const/4 v9, 0x0

    .line 1894
    :goto_1c
    invoke-virtual {v6, v9}, Lcom/google/android/gms/internal/measurement/G1$a;->p(Z)V

    .line 1895
    .line 1896
    .line 1897
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 1898
    .line 1899
    .line 1900
    move-result-object v6

    .line 1901
    check-cast v6, Lcom/google/android/gms/internal/measurement/G1;

    .line 1902
    .line 1903
    invoke-virtual {v5, v6}, Lcom/google/android/gms/internal/measurement/O1$a;->o(Lcom/google/android/gms/internal/measurement/G1;)V

    .line 1904
    .line 1905
    .line 1906
    goto :goto_1d

    .line 1907
    :cond_34
    move-wide/from16 v18, v14

    .line 1908
    .line 1909
    :cond_35
    :goto_1d
    iget-wide v13, v2, LRe/k4;->f:J

    .line 1910
    .line 1911
    cmp-long v6, v13, v44

    .line 1912
    .line 1913
    if-eqz v6, :cond_36

    .line 1914
    .line 1915
    invoke-virtual {v5, v13, v14}, Lcom/google/android/gms/internal/measurement/O1$a;->D(J)V

    .line 1916
    .line 1917
    .line 1918
    :cond_36
    iget-wide v13, v2, LRe/k4;->T:J

    .line 1919
    .line 1920
    invoke-virtual {v5, v13, v14}, Lcom/google/android/gms/internal/measurement/O1$a;->G(J)V

    .line 1921
    .line 1922
    .line 1923
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 1924
    .line 1925
    .line 1926
    move-result-object v6

    .line 1927
    invoke-virtual {v6}, LRe/j4;->W()Ljava/util/ArrayList;

    .line 1928
    .line 1929
    .line 1930
    move-result-object v6

    .line 1931
    if-eqz v6, :cond_37

    .line 1932
    .line 1933
    invoke-virtual {v5, v6}, Lcom/google/android/gms/internal/measurement/O1$a;->A(Ljava/util/ArrayList;)V

    .line 1934
    .line 1935
    .line 1936
    :cond_37
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 1937
    .line 1938
    .line 1939
    move-result-object v6

    .line 1940
    sget-object v9, LRe/I;->l1:LRe/S;

    .line 1941
    .line 1942
    const/4 v13, 0x0

    .line 1943
    invoke-virtual {v6, v13, v9}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 1944
    .line 1945
    .line 1946
    move-result v6

    .line 1947
    if-eqz v6, :cond_38

    .line 1948
    .line 1949
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/O1$a;->S()V

    .line 1950
    .line 1951
    .line 1952
    :cond_38
    invoke-virtual {v1, v11}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 1953
    .line 1954
    .line 1955
    move-result-object v6

    .line 1956
    const/16 v13, 0x64

    .line 1957
    .line 1958
    invoke-static {v13, v12}, LRe/y1;->c(ILjava/lang/String;)LRe/y1;

    .line 1959
    .line 1960
    .line 1961
    move-result-object v9

    .line 1962
    invoke-virtual {v6, v9}, LRe/y1;->d(LRe/y1;)LRe/y1;

    .line 1963
    .line 1964
    .line 1965
    move-result-object v6

    .line 1966
    sget-object v9, LRe/y1$a;->zza:LRe/y1$a;

    .line 1967
    .line 1968
    invoke-virtual {v6, v9}, LRe/y1;->i(LRe/y1$a;)Z

    .line 1969
    .line 1970
    .line 1971
    move-result v12
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    .line 1972
    iget-boolean v13, v2, LRe/k4;->H:Z

    .line 1973
    .line 1974
    if-eqz v12, :cond_3d

    .line 1975
    .line 1976
    if-eqz v13, :cond_3d

    .line 1977
    .line 1978
    :try_start_f
    iget-object v12, v1, LRe/c4;->j:LRe/t3;

    .line 1979
    .line 1980
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1981
    .line 1982
    .line 1983
    invoke-virtual {v6, v9}, LRe/y1;->i(LRe/y1$a;)Z

    .line 1984
    .line 1985
    .line 1986
    move-result v14

    .line 1987
    if-eqz v14, :cond_39

    .line 1988
    .line 1989
    invoke-virtual {v12, v11}, LRe/t3;->q(Ljava/lang/String;)Landroid/util/Pair;

    .line 1990
    .line 1991
    .line 1992
    move-result-object v12

    .line 1993
    goto :goto_1e

    .line 1994
    :cond_39
    new-instance v12, Landroid/util/Pair;

    .line 1995
    .line 1996
    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1997
    .line 1998
    const-string v15, ""

    .line 1999
    .line 2000
    invoke-direct {v12, v15, v14}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2001
    .line 2002
    .line 2003
    :goto_1e
    iget-object v14, v12, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 2004
    .line 2005
    check-cast v14, Ljava/lang/CharSequence;

    .line 2006
    .line 2007
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2008
    .line 2009
    .line 2010
    move-result v14

    .line 2011
    if-nez v14, :cond_3d

    .line 2012
    .line 2013
    if-eqz v13, :cond_3d

    .line 2014
    .line 2015
    iget-object v14, v12, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 2016
    .line 2017
    check-cast v14, Ljava/lang/String;

    .line 2018
    .line 2019
    invoke-virtual {v5, v14}, Lcom/google/android/gms/internal/measurement/O1$a;->a0(Ljava/lang/String;)V

    .line 2020
    .line 2021
    .line 2022
    iget-object v14, v12, Landroid/util/Pair;->second:Ljava/lang/Object;
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    .line 2023
    .line 2024
    if-eqz v14, :cond_3a

    .line 2025
    .line 2026
    :try_start_10
    check-cast v14, Ljava/lang/Boolean;

    .line 2027
    .line 2028
    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2029
    .line 2030
    .line 2031
    move-result v14

    .line 2032
    invoke-virtual {v5, v14}, Lcom/google/android/gms/internal/measurement/O1$a;->B(Z)V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    .line 2033
    .line 2034
    .line 2035
    :cond_3a
    :try_start_11
    iget-object v14, v0, LRe/D;->b:Ljava/lang/String;

    .line 2036
    .line 2037
    const-string v15, "_fx"

    .line 2038
    .line 2039
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2040
    .line 2041
    .line 2042
    move-result v14

    .line 2043
    if-nez v14, :cond_3d

    .line 2044
    .line 2045
    iget-object v12, v12, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 2046
    .line 2047
    check-cast v12, Ljava/lang/String;

    .line 2048
    .line 2049
    const-string v14, "00000000-0000-0000-0000-000000000000"

    .line 2050
    .line 2051
    invoke-virtual {v12, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2052
    .line 2053
    .line 2054
    move-result v12

    .line 2055
    if-nez v12, :cond_3d

    .line 2056
    .line 2057
    invoke-virtual {v1}, LRe/c4;->a0()LRe/o;

    .line 2058
    .line 2059
    .line 2060
    move-result-object v12

    .line 2061
    invoke-virtual {v12, v11}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 2062
    .line 2063
    .line 2064
    move-result-object v12
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    .line 2065
    if-eqz v12, :cond_3d

    .line 2066
    .line 2067
    iget-object v14, v12, LRe/P;->a:LRe/R0;

    .line 2068
    .line 2069
    :try_start_12
    iget-object v15, v14, LRe/R0;->k:LRe/O0;

    .line 2070
    .line 2071
    invoke-static {v15}, LRe/R0;->h(LRe/x1;)V

    .line 2072
    .line 2073
    .line 2074
    invoke-virtual {v15}, LRe/O0;->g()V

    .line 2075
    .line 2076
    .line 2077
    iget-boolean v15, v12, LRe/P;->z:Z

    .line 2078
    .line 2079
    if-eqz v15, :cond_3d

    .line 2080
    .line 2081
    move-object/from16 v39, v7

    .line 2082
    .line 2083
    const/4 v7, 0x0

    .line 2084
    const/4 v15, 0x0

    .line 2085
    invoke-virtual {v1, v11, v7, v15, v15}, LRe/c4;->B(Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;)V

    .line 2086
    .line 2087
    .line 2088
    new-instance v7, Landroid/os/Bundle;

    .line 2089
    .line 2090
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 2091
    .line 2092
    .line 2093
    iget-object v15, v14, LRe/R0;->k:LRe/O0;

    .line 2094
    .line 2095
    invoke-static {v15}, LRe/R0;->h(LRe/x1;)V

    .line 2096
    .line 2097
    .line 2098
    invoke-virtual {v15}, LRe/O0;->g()V

    .line 2099
    .line 2100
    .line 2101
    iget-object v15, v12, LRe/P;->A:Ljava/lang/Long;

    .line 2102
    .line 2103
    if-eqz v15, :cond_3b

    .line 2104
    .line 2105
    move-object/from16 v20, v15

    .line 2106
    .line 2107
    const-string v15, "_pfo"

    .line 2108
    .line 2109
    move-object/from16 p1, v9

    .line 2110
    .line 2111
    move-object/from16 v35, v10

    .line 2112
    .line 2113
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Long;->longValue()J

    .line 2114
    .line 2115
    .line 2116
    move-result-wide v9

    .line 2117
    move-wide/from16 v1, v44

    .line 2118
    .line 2119
    invoke-static {v1, v2, v9, v10}, Ljava/lang/Math;->max(JJ)J

    .line 2120
    .line 2121
    .line 2122
    move-result-wide v9

    .line 2123
    invoke-virtual {v7, v15, v9, v10}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 2124
    .line 2125
    .line 2126
    goto :goto_1f

    .line 2127
    :catchall_1
    move-exception v0

    .line 2128
    move-object/from16 v3, p0

    .line 2129
    .line 2130
    goto/16 :goto_2a

    .line 2131
    .line 2132
    :cond_3b
    move-object/from16 p1, v9

    .line 2133
    .line 2134
    move-object/from16 v35, v10

    .line 2135
    .line 2136
    :goto_1f
    iget-object v1, v14, LRe/R0;->k:LRe/O0;

    .line 2137
    .line 2138
    invoke-static {v1}, LRe/R0;->h(LRe/x1;)V

    .line 2139
    .line 2140
    .line 2141
    invoke-virtual {v1}, LRe/O0;->g()V

    .line 2142
    .line 2143
    .line 2144
    iget-object v1, v12, LRe/P;->B:Ljava/lang/Long;

    .line 2145
    .line 2146
    if-eqz v1, :cond_3c

    .line 2147
    .line 2148
    const-string v2, "_uwa"

    .line 2149
    .line 2150
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 2151
    .line 2152
    .line 2153
    move-result-wide v9

    .line 2154
    invoke-virtual {v7, v2, v9, v10}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 2155
    .line 2156
    .line 2157
    :cond_3c
    move-wide/from16 v1, v28

    .line 2158
    .line 2159
    invoke-virtual {v7, v4, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 2160
    .line 2161
    .line 2162
    const-string v1, "_fx"

    .line 2163
    .line 2164
    invoke-virtual {v8, v11, v1, v7}, LK2/K;->p(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 2165
    .line 2166
    .line 2167
    goto :goto_20

    .line 2168
    :cond_3d
    move-object/from16 v39, v7

    .line 2169
    .line 2170
    move-object/from16 p1, v9

    .line 2171
    .line 2172
    move-object/from16 v35, v10

    .line 2173
    .line 2174
    :goto_20
    invoke-virtual {v3}, LRe/R0;->n()LRe/A;

    .line 2175
    .line 2176
    .line 2177
    move-result-object v1

    .line 2178
    invoke-virtual {v1}, LRe/x1;->h()V

    .line 2179
    .line 2180
    .line 2181
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 2182
    .line 2183
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/O1$a;->P()V

    .line 2184
    .line 2185
    .line 2186
    invoke-virtual {v3}, LRe/R0;->n()LRe/A;

    .line 2187
    .line 2188
    .line 2189
    move-result-object v1

    .line 2190
    invoke-virtual {v1}, LRe/x1;->h()V

    .line 2191
    .line 2192
    .line 2193
    sget-object v1, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 2194
    .line 2195
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2196
    .line 2197
    .line 2198
    iget-object v2, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2199
    .line 2200
    check-cast v2, Lcom/google/android/gms/internal/measurement/O1;

    .line 2201
    .line 2202
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/measurement/O1;->d2(Lcom/google/android/gms/internal/measurement/O1;Ljava/lang/String;)V

    .line 2203
    .line 2204
    .line 2205
    invoke-virtual {v3}, LRe/R0;->n()LRe/A;

    .line 2206
    .line 2207
    .line 2208
    move-result-object v1

    .line 2209
    invoke-virtual {v1}, LRe/A;->m()J

    .line 2210
    .line 2211
    .line 2212
    move-result-wide v1

    .line 2213
    long-to-int v1, v1

    .line 2214
    invoke-virtual {v5, v1}, Lcom/google/android/gms/internal/measurement/O1$a;->Q(I)V

    .line 2215
    .line 2216
    .line 2217
    invoke-virtual {v3}, LRe/R0;->n()LRe/A;

    .line 2218
    .line 2219
    .line 2220
    move-result-object v1

    .line 2221
    invoke-virtual {v1}, LRe/A;->n()Ljava/lang/String;

    .line 2222
    .line 2223
    .line 2224
    move-result-object v1

    .line 2225
    invoke-virtual {v5, v1}, Lcom/google/android/gms/internal/measurement/O1$a;->e0(Ljava/lang/String;)V

    .line 2226
    .line 2227
    .line 2228
    move-object/from16 v2, p2

    .line 2229
    .line 2230
    iget-wide v7, v2, LRe/k4;->a0:J

    .line 2231
    .line 2232
    invoke-virtual {v5, v7, v8}, Lcom/google/android/gms/internal/measurement/O1$a;->R(J)V

    .line 2233
    .line 2234
    .line 2235
    invoke-virtual {v3}, LRe/R0;->i()Z

    .line 2236
    .line 2237
    .line 2238
    move-result v1

    .line 2239
    if-eqz v1, :cond_3f

    .line 2240
    .line 2241
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/O1$a;->f0()Ljava/lang/String;

    .line 2242
    .line 2243
    .line 2244
    const/4 v12, 0x0

    .line 2245
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2246
    .line 2247
    .line 2248
    move-result v1

    .line 2249
    if-eqz v1, :cond_3e

    .line 2250
    .line 2251
    goto :goto_21

    .line 2252
    :cond_3e
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2253
    .line 2254
    .line 2255
    iget-object v0, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2256
    .line 2257
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 2258
    .line 2259
    invoke-static {v0, v12}, Lcom/google/android/gms/internal/measurement/O1;->K1(Lcom/google/android/gms/internal/measurement/O1;Ljava/lang/String;)V

    .line 2260
    .line 2261
    .line 2262
    throw v12

    .line 2263
    :cond_3f
    :goto_21
    invoke-virtual/range {p0 .. p0}, LRe/c4;->a0()LRe/o;

    .line 2264
    .line 2265
    .line 2266
    move-result-object v1

    .line 2267
    invoke-virtual {v1, v11}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 2268
    .line 2269
    .line 2270
    move-result-object v1

    .line 2271
    if-nez v1, :cond_41

    .line 2272
    .line 2273
    new-instance v1, LRe/P;

    .line 2274
    .line 2275
    invoke-direct {v1, v3, v11}, LRe/P;-><init>(LRe/R0;Ljava/lang/String;)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    .line 2276
    .line 2277
    .line 2278
    move-object/from16 v3, p0

    .line 2279
    .line 2280
    :try_start_13
    invoke-virtual {v3, v6}, LRe/c4;->m(LRe/y1;)Ljava/lang/String;

    .line 2281
    .line 2282
    .line 2283
    move-result-object v7

    .line 2284
    invoke-virtual {v1, v7}, LRe/P;->q(Ljava/lang/String;)V

    .line 2285
    .line 2286
    .line 2287
    iget-object v7, v2, LRe/k4;->l:Ljava/lang/String;

    .line 2288
    .line 2289
    invoke-virtual {v1, v7}, LRe/P;->A(Ljava/lang/String;)V

    .line 2290
    .line 2291
    .line 2292
    move-object/from16 v10, v35

    .line 2293
    .line 2294
    invoke-virtual {v1, v10}, LRe/P;->C(Ljava/lang/String;)V

    .line 2295
    .line 2296
    .line 2297
    move-object/from16 v7, p1

    .line 2298
    .line 2299
    invoke-virtual {v6, v7}, LRe/y1;->i(LRe/y1$a;)Z

    .line 2300
    .line 2301
    .line 2302
    move-result v7

    .line 2303
    if-eqz v7, :cond_40

    .line 2304
    .line 2305
    iget-object v7, v3, LRe/c4;->j:LRe/t3;

    .line 2306
    .line 2307
    invoke-virtual {v7, v11, v13}, LRe/t3;->p(Ljava/lang/String;Z)Ljava/lang/String;

    .line 2308
    .line 2309
    .line 2310
    move-result-object v7

    .line 2311
    invoke-virtual {v1, v7}, LRe/P;->G(Ljava/lang/String;)V

    .line 2312
    .line 2313
    .line 2314
    :cond_40
    const-wide/16 v7, 0x0

    .line 2315
    .line 2316
    goto :goto_22

    .line 2317
    :catchall_2
    move-exception v0

    .line 2318
    goto/16 :goto_2a

    .line 2319
    .line 2320
    :goto_22
    invoke-virtual {v1, v7, v8}, LRe/P;->Q(J)V

    .line 2321
    .line 2322
    .line 2323
    invoke-virtual {v1, v7, v8}, LRe/P;->R(J)V

    .line 2324
    .line 2325
    .line 2326
    invoke-virtual {v1, v7, v8}, LRe/P;->P(J)V

    .line 2327
    .line 2328
    .line 2329
    move-object/from16 v7, v39

    .line 2330
    .line 2331
    invoke-virtual {v1, v7}, LRe/P;->x(Ljava/lang/String;)V

    .line 2332
    .line 2333
    .line 2334
    move-wide/from16 v7, v18

    .line 2335
    .line 2336
    invoke-virtual {v1, v7, v8}, LRe/P;->p(J)V

    .line 2337
    .line 2338
    .line 2339
    move-object/from16 v7, v40

    .line 2340
    .line 2341
    invoke-virtual {v1, v7}, LRe/P;->u(Ljava/lang/String;)V

    .line 2342
    .line 2343
    .line 2344
    move-wide/from16 v12, v36

    .line 2345
    .line 2346
    invoke-virtual {v1, v12, v13}, LRe/P;->M(J)V

    .line 2347
    .line 2348
    .line 2349
    iget-wide v7, v2, LRe/k4;->f:J

    .line 2350
    .line 2351
    invoke-virtual {v1, v7, v8}, LRe/P;->J(J)V

    .line 2352
    .line 2353
    .line 2354
    move/from16 v7, v31

    .line 2355
    .line 2356
    invoke-virtual {v1, v7}, LRe/P;->r(Z)V

    .line 2357
    .line 2358
    .line 2359
    iget-wide v7, v2, LRe/k4;->T:J

    .line 2360
    .line 2361
    invoke-virtual {v1, v7, v8}, LRe/P;->K(J)V

    .line 2362
    .line 2363
    .line 2364
    invoke-virtual {v3}, LRe/c4;->a0()LRe/o;

    .line 2365
    .line 2366
    .line 2367
    move-result-object v2

    .line 2368
    const/4 v15, 0x0

    .line 2369
    invoke-virtual {v2, v1, v15}, LRe/o;->D(LRe/P;Z)V

    .line 2370
    .line 2371
    .line 2372
    goto :goto_23

    .line 2373
    :cond_41
    const/4 v15, 0x0

    .line 2374
    move-object/from16 v3, p0

    .line 2375
    .line 2376
    :goto_23
    invoke-virtual {v6}, LRe/y1;->m()Z

    .line 2377
    .line 2378
    .line 2379
    move-result v2

    .line 2380
    if-eqz v2, :cond_42

    .line 2381
    .line 2382
    invoke-virtual {v1}, LRe/P;->g()Ljava/lang/String;

    .line 2383
    .line 2384
    .line 2385
    move-result-object v2

    .line 2386
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2387
    .line 2388
    .line 2389
    move-result v2

    .line 2390
    if-nez v2, :cond_42

    .line 2391
    .line 2392
    invoke-virtual {v1}, LRe/P;->g()Ljava/lang/String;

    .line 2393
    .line 2394
    .line 2395
    move-result-object v2

    .line 2396
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2397
    .line 2398
    .line 2399
    invoke-virtual {v5, v2}, Lcom/google/android/gms/internal/measurement/O1$a;->z(Ljava/lang/String;)V

    .line 2400
    .line 2401
    .line 2402
    :cond_42
    invoke-virtual {v1}, LRe/P;->i()Ljava/lang/String;

    .line 2403
    .line 2404
    .line 2405
    move-result-object v2

    .line 2406
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2407
    .line 2408
    .line 2409
    move-result v2

    .line 2410
    if-nez v2, :cond_43

    .line 2411
    .line 2412
    invoke-virtual {v1}, LRe/P;->i()Ljava/lang/String;

    .line 2413
    .line 2414
    .line 2415
    move-result-object v2

    .line 2416
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2417
    .line 2418
    .line 2419
    invoke-virtual {v5, v2}, Lcom/google/android/gms/internal/measurement/O1$a;->U(Ljava/lang/String;)V

    .line 2420
    .line 2421
    .line 2422
    :cond_43
    invoke-virtual {v3}, LRe/c4;->a0()LRe/o;

    .line 2423
    .line 2424
    .line 2425
    move-result-object v2

    .line 2426
    invoke-virtual {v2, v11}, LRe/o;->s0(Ljava/lang/String;)Ljava/util/List;

    .line 2427
    .line 2428
    .line 2429
    move-result-object v2

    .line 2430
    move v6, v15

    .line 2431
    :goto_24
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 2432
    .line 2433
    .line 2434
    move-result v7

    .line 2435
    if-ge v6, v7, :cond_47

    .line 2436
    .line 2437
    invoke-static {}, Lcom/google/android/gms/internal/measurement/T1;->F()Lcom/google/android/gms/internal/measurement/T1$a;

    .line 2438
    .line 2439
    .line 2440
    move-result-object v7

    .line 2441
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2442
    .line 2443
    .line 2444
    move-result-object v8

    .line 2445
    check-cast v8, LRe/l4;

    .line 2446
    .line 2447
    iget-object v8, v8, LRe/l4;->c:Ljava/lang/String;

    .line 2448
    .line 2449
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2450
    .line 2451
    .line 2452
    iget-object v9, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2453
    .line 2454
    check-cast v9, Lcom/google/android/gms/internal/measurement/T1;

    .line 2455
    .line 2456
    invoke-static {v9, v8}, Lcom/google/android/gms/internal/measurement/T1;->w(Lcom/google/android/gms/internal/measurement/T1;Ljava/lang/String;)V

    .line 2457
    .line 2458
    .line 2459
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2460
    .line 2461
    .line 2462
    move-result-object v8

    .line 2463
    check-cast v8, LRe/l4;

    .line 2464
    .line 2465
    iget-wide v8, v8, LRe/l4;->d:J

    .line 2466
    .line 2467
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2468
    .line 2469
    .line 2470
    iget-object v10, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2471
    .line 2472
    check-cast v10, Lcom/google/android/gms/internal/measurement/T1;

    .line 2473
    .line 2474
    invoke-static {v10, v8, v9}, Lcom/google/android/gms/internal/measurement/T1;->A(Lcom/google/android/gms/internal/measurement/T1;J)V

    .line 2475
    .line 2476
    .line 2477
    invoke-virtual {v3}, LRe/c4;->g0()LRe/j4;

    .line 2478
    .line 2479
    .line 2480
    move-result-object v8

    .line 2481
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2482
    .line 2483
    .line 2484
    move-result-object v9

    .line 2485
    check-cast v9, LRe/l4;

    .line 2486
    .line 2487
    iget-object v9, v9, LRe/l4;->e:Ljava/lang/Object;

    .line 2488
    .line 2489
    invoke-virtual {v8, v7, v9}, LRe/j4;->K(Lcom/google/android/gms/internal/measurement/T1$a;Ljava/lang/Object;)V

    .line 2490
    .line 2491
    .line 2492
    invoke-virtual {v5, v7}, Lcom/google/android/gms/internal/measurement/O1$a;->q(Lcom/google/android/gms/internal/measurement/T1$a;)V

    .line 2493
    .line 2494
    .line 2495
    const-string v7, "_sid"

    .line 2496
    .line 2497
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2498
    .line 2499
    .line 2500
    move-result-object v8

    .line 2501
    check-cast v8, LRe/l4;

    .line 2502
    .line 2503
    iget-object v8, v8, LRe/l4;->c:Ljava/lang/String;

    .line 2504
    .line 2505
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2506
    .line 2507
    .line 2508
    move-result v7

    .line 2509
    if-eqz v7, :cond_45

    .line 2510
    .line 2511
    iget-object v7, v1, LRe/P;->a:LRe/R0;

    .line 2512
    .line 2513
    iget-object v7, v7, LRe/R0;->k:LRe/O0;

    .line 2514
    .line 2515
    invoke-static {v7}, LRe/R0;->h(LRe/x1;)V

    .line 2516
    .line 2517
    .line 2518
    invoke-virtual {v7}, LRe/O0;->g()V

    .line 2519
    .line 2520
    .line 2521
    iget-wide v7, v1, LRe/P;->x:J

    .line 2522
    .line 2523
    const-wide/16 v44, 0x0

    .line 2524
    .line 2525
    cmp-long v7, v7, v44

    .line 2526
    .line 2527
    if-eqz v7, :cond_45

    .line 2528
    .line 2529
    invoke-virtual {v3}, LRe/c4;->g0()LRe/j4;

    .line 2530
    .line 2531
    .line 2532
    move-result-object v7

    .line 2533
    invoke-static/range {v38 .. v38}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2534
    .line 2535
    .line 2536
    move-result v8

    .line 2537
    if-eqz v8, :cond_44

    .line 2538
    .line 2539
    move-object/from16 v9, v38

    .line 2540
    .line 2541
    const-wide/16 v7, 0x0

    .line 2542
    .line 2543
    goto :goto_25

    .line 2544
    :cond_44
    const-string v8, "UTF-8"

    .line 2545
    .line 2546
    invoke-static {v8}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 2547
    .line 2548
    .line 2549
    move-result-object v8

    .line 2550
    move-object/from16 v9, v38

    .line 2551
    .line 2552
    invoke-virtual {v9, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 2553
    .line 2554
    .line 2555
    move-result-object v8

    .line 2556
    invoke-virtual {v7, v8}, LRe/j4;->q([B)J

    .line 2557
    .line 2558
    .line 2559
    move-result-wide v7

    .line 2560
    :goto_25
    iget-object v10, v1, LRe/P;->a:LRe/R0;

    .line 2561
    .line 2562
    iget-object v10, v10, LRe/R0;->k:LRe/O0;

    .line 2563
    .line 2564
    invoke-static {v10}, LRe/R0;->h(LRe/x1;)V

    .line 2565
    .line 2566
    .line 2567
    invoke-virtual {v10}, LRe/O0;->g()V

    .line 2568
    .line 2569
    .line 2570
    iget-wide v10, v1, LRe/P;->x:J

    .line 2571
    .line 2572
    cmp-long v7, v7, v10

    .line 2573
    .line 2574
    if-eqz v7, :cond_46

    .line 2575
    .line 2576
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2577
    .line 2578
    .line 2579
    iget-object v7, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 2580
    .line 2581
    check-cast v7, Lcom/google/android/gms/internal/measurement/O1;

    .line 2582
    .line 2583
    invoke-static {v7}, Lcom/google/android/gms/internal/measurement/O1;->Q1(Lcom/google/android/gms/internal/measurement/O1;)V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_2

    .line 2584
    .line 2585
    .line 2586
    goto :goto_26

    .line 2587
    :cond_45
    move-object/from16 v9, v38

    .line 2588
    .line 2589
    :cond_46
    :goto_26
    add-int/lit8 v6, v6, 0x1

    .line 2590
    .line 2591
    move-object/from16 v38, v9

    .line 2592
    .line 2593
    goto/16 :goto_24

    .line 2594
    .line 2595
    :cond_47
    :try_start_14
    invoke-virtual {v3}, LRe/c4;->a0()LRe/o;

    .line 2596
    .line 2597
    .line 2598
    move-result-object v1

    .line 2599
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 2600
    .line 2601
    .line 2602
    move-result-object v2

    .line 2603
    check-cast v2, Lcom/google/android/gms/internal/measurement/O1;

    .line 2604
    .line 2605
    invoke-virtual {v1, v2}, LRe/o;->s(Lcom/google/android/gms/internal/measurement/O1;)J

    .line 2606
    .line 2607
    .line 2608
    move-result-wide v1
    :try_end_14
    .catch Ljava/io/IOException; {:try_start_14 .. :try_end_14} :catch_2
    .catchall {:try_start_14 .. :try_end_14} :catchall_2

    .line 2609
    :try_start_15
    invoke-virtual {v3}, LRe/c4;->a0()LRe/o;

    .line 2610
    .line 2611
    .line 2612
    move-result-object v5

    .line 2613
    iget-object v6, v0, LRe/D;->f:LRe/F;

    .line 2614
    .line 2615
    if-eqz v6, :cond_4a

    .line 2616
    .line 2617
    invoke-virtual {v6}, LRe/F;->iterator()Ljava/util/Iterator;

    .line 2618
    .line 2619
    .line 2620
    move-result-object v6

    .line 2621
    :cond_48
    move-object v7, v6

    .line 2622
    check-cast v7, LRe/E;

    .line 2623
    .line 2624
    invoke-virtual {v7}, LRe/E;->hasNext()Z

    .line 2625
    .line 2626
    .line 2627
    move-result v8

    .line 2628
    if-eqz v8, :cond_49

    .line 2629
    .line 2630
    invoke-virtual {v7}, LRe/E;->next()Ljava/lang/Object;

    .line 2631
    .line 2632
    .line 2633
    move-result-object v7

    .line 2634
    check-cast v7, Ljava/lang/String;

    .line 2635
    .line 2636
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2637
    .line 2638
    .line 2639
    move-result v7

    .line 2640
    if-eqz v7, :cond_48

    .line 2641
    .line 2642
    :goto_27
    move/from16 v15, v33

    .line 2643
    .line 2644
    goto :goto_28

    .line 2645
    :cond_49
    invoke-virtual {v3}, LRe/c4;->e0()LRe/G0;

    .line 2646
    .line 2647
    .line 2648
    move-result-object v4

    .line 2649
    iget-object v6, v0, LRe/D;->a:Ljava/lang/String;

    .line 2650
    .line 2651
    iget-object v7, v0, LRe/D;->b:Ljava/lang/String;

    .line 2652
    .line 2653
    invoke-virtual {v4, v6, v7}, LRe/G0;->B(Ljava/lang/String;Ljava/lang/String;)Z

    .line 2654
    .line 2655
    .line 2656
    move-result v4

    .line 2657
    invoke-virtual {v3}, LRe/c4;->a0()LRe/o;

    .line 2658
    .line 2659
    .line 2660
    move-result-object v6

    .line 2661
    invoke-virtual {v3}, LRe/c4;->l0()J

    .line 2662
    .line 2663
    .line 2664
    move-result-wide v7

    .line 2665
    iget-object v9, v0, LRe/D;->a:Ljava/lang/String;

    .line 2666
    .line 2667
    const/4 v10, 0x0

    .line 2668
    const/4 v11, 0x0

    .line 2669
    const/4 v12, 0x0

    .line 2670
    const/4 v13, 0x0

    .line 2671
    invoke-virtual/range {v6 .. v13}, LRe/o;->w(JLjava/lang/String;ZZZZ)LRe/s;

    .line 2672
    .line 2673
    .line 2674
    move-result-object v6

    .line 2675
    if-eqz v4, :cond_4a

    .line 2676
    .line 2677
    iget-wide v6, v6, LRe/s;->e:J

    .line 2678
    .line 2679
    invoke-virtual {v3}, LRe/c4;->Y()LRe/j;

    .line 2680
    .line 2681
    .line 2682
    move-result-object v4

    .line 2683
    iget-object v8, v0, LRe/D;->a:Ljava/lang/String;

    .line 2684
    .line 2685
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2686
    .line 2687
    .line 2688
    sget-object v9, LRe/I;->p:LRe/S;

    .line 2689
    .line 2690
    invoke-virtual {v4, v8, v9}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 2691
    .line 2692
    .line 2693
    move-result v4

    .line 2694
    int-to-long v8, v4

    .line 2695
    cmp-long v4, v6, v8

    .line 2696
    .line 2697
    if-gez v4, :cond_4a

    .line 2698
    .line 2699
    goto :goto_27

    .line 2700
    :cond_4a
    :goto_28
    invoke-virtual {v5, v0, v1, v2, v15}, LRe/o;->Q(LRe/D;JZ)Z

    .line 2701
    .line 2702
    .line 2703
    move-result v0

    .line 2704
    if-eqz v0, :cond_4b

    .line 2705
    .line 2706
    const-wide/16 v1, 0x0

    .line 2707
    .line 2708
    iput-wide v1, v3, LRe/c4;->L:J

    .line 2709
    .line 2710
    goto :goto_29

    .line 2711
    :catch_2
    move-exception v0

    .line 2712
    invoke-virtual {v3}, LRe/c4;->j()LRe/m0;

    .line 2713
    .line 2714
    .line 2715
    move-result-object v1

    .line 2716
    invoke-virtual {v1}, LRe/m0;->s()LRe/o0;

    .line 2717
    .line 2718
    .line 2719
    move-result-object v1

    .line 2720
    const-string v2, "Data loss. Failed to insert raw event metadata. appId"

    .line 2721
    .line 2722
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/O1$a;->f0()Ljava/lang/String;

    .line 2723
    .line 2724
    .line 2725
    move-result-object v4

    .line 2726
    invoke-static {v4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 2727
    .line 2728
    .line 2729
    move-result-object v4

    .line 2730
    invoke-virtual {v1, v2, v4, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2731
    .line 2732
    .line 2733
    :cond_4b
    :goto_29
    invoke-virtual {v3}, LRe/c4;->a0()LRe/o;

    .line 2734
    .line 2735
    .line 2736
    move-result-object v0

    .line 2737
    invoke-virtual {v0}, LRe/o;->z0()V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_2

    .line 2738
    .line 2739
    .line 2740
    invoke-virtual {v3}, LRe/c4;->a0()LRe/o;

    .line 2741
    .line 2742
    .line 2743
    move-result-object v0

    .line 2744
    invoke-virtual {v0}, LRe/o;->x0()V

    .line 2745
    .line 2746
    .line 2747
    invoke-virtual {v3}, LRe/c4;->K()V

    .line 2748
    .line 2749
    .line 2750
    invoke-virtual {v3}, LRe/c4;->j()LRe/m0;

    .line 2751
    .line 2752
    .line 2753
    move-result-object v0

    .line 2754
    invoke-virtual {v0}, LRe/m0;->t()LRe/o0;

    .line 2755
    .line 2756
    .line 2757
    move-result-object v0

    .line 2758
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 2759
    .line 2760
    .line 2761
    move-result-wide v1

    .line 2762
    sub-long v1, v1, v16

    .line 2763
    .line 2764
    const-wide/32 v3, 0x7a120

    .line 2765
    .line 2766
    .line 2767
    add-long/2addr v1, v3

    .line 2768
    const-wide/32 v3, 0xf4240

    .line 2769
    .line 2770
    .line 2771
    div-long/2addr v1, v3

    .line 2772
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2773
    .line 2774
    .line 2775
    move-result-object v1

    .line 2776
    const-string v2, "Background event processing time, ms"

    .line 2777
    .line 2778
    invoke-virtual {v0, v1, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2779
    .line 2780
    .line 2781
    return-void

    .line 2782
    :goto_2a
    invoke-virtual {v3}, LRe/c4;->a0()LRe/o;

    .line 2783
    .line 2784
    .line 2785
    move-result-object v1

    .line 2786
    invoke-virtual {v1}, LRe/o;->x0()V

    .line 2787
    .line 2788
    .line 2789
    throw v0
.end method

.method public final W(Ljava/lang/String;)LRe/y;
    .locals 3

    .line 1
    invoke-static {p0}, LF9/k;->f(LRe/c4;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LRe/c4;->e0:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, LRe/y;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 15
    .line 16
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 26
    .line 27
    .line 28
    filled-new-array {p1}, [Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string v2, "select dma_consent_settings from consent_settings where app_id=? limit 1;"

    .line 33
    .line 34
    invoke-virtual {p0, v2, v1}, LRe/o;->z(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-static {p0}, LRe/y;->b(Ljava/lang/String;)LRe/y;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {v0, p1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_0
    return-object v1
.end method

.method public final X(LRe/k4;)V
    .locals 32

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const-string v3, "_sysu"

    .line 6
    .line 7
    const-string v4, "_sys"

    .line 8
    .line 9
    const-string v5, "_pfo"

    .line 10
    .line 11
    const-string v6, "com.android.vending"

    .line 12
    .line 13
    const-string v0, "_npa"

    .line 14
    .line 15
    const-string v7, "_uwa"

    .line 16
    .line 17
    const-string v8, "app_id=?"

    .line 18
    .line 19
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 20
    .line 21
    .line 22
    move-result-object v9

    .line 23
    invoke-virtual {v9}, LRe/O0;->g()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, LRe/c4;->j0()V

    .line 27
    .line 28
    .line 29
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object v9, v2, LRe/k4;->a:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {v9}, Lne/m;->e(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v2}, LRe/c4;->f0(LRe/k4;)Z

    .line 38
    .line 39
    .line 40
    move-result v10

    .line 41
    if-nez v10, :cond_0

    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    iget-object v10, v1, LRe/c4;->c:LRe/o;

    .line 45
    .line 46
    invoke-static {v10}, LRe/c4;->t(LRe/Y3;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v10, v9}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 50
    .line 51
    .line 52
    move-result-object v10

    .line 53
    const/4 v11, 0x0

    .line 54
    const-wide/16 v12, 0x0

    .line 55
    .line 56
    iget-object v14, v2, LRe/k4;->b:Ljava/lang/String;

    .line 57
    .line 58
    if-eqz v10, :cond_1

    .line 59
    .line 60
    invoke-virtual {v10}, LRe/P;->j()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v15

    .line 64
    invoke-static {v15}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 65
    .line 66
    .line 67
    move-result v15

    .line 68
    if-eqz v15, :cond_1

    .line 69
    .line 70
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 71
    .line 72
    .line 73
    move-result v15

    .line 74
    if-nez v15, :cond_1

    .line 75
    .line 76
    invoke-virtual {v10, v12, v13}, LRe/P;->w(J)V

    .line 77
    .line 78
    .line 79
    iget-object v15, v1, LRe/c4;->c:LRe/o;

    .line 80
    .line 81
    invoke-static {v15}, LRe/c4;->t(LRe/Y3;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v15, v10, v11}, LRe/o;->D(LRe/P;Z)V

    .line 85
    .line 86
    .line 87
    iget-object v10, v1, LRe/c4;->a:LRe/G0;

    .line 88
    .line 89
    invoke-static {v10}, LRe/c4;->t(LRe/Y3;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v10}, LRe/u1;->g()V

    .line 93
    .line 94
    .line 95
    iget-object v10, v10, LRe/G0;->h:LF/a;

    .line 96
    .line 97
    invoke-virtual {v10, v9}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    :cond_1
    iget-boolean v10, v2, LRe/k4;->h:Z

    .line 101
    .line 102
    if-nez v10, :cond_2

    .line 103
    .line 104
    invoke-virtual/range {p0 .. p1}, LRe/c4;->e(LRe/k4;)LRe/P;

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_2
    move-wide v15, v12

    .line 109
    iget-wide v12, v2, LRe/k4;->x:J

    .line 110
    .line 111
    cmp-long v10, v12, v15

    .line 112
    .line 113
    if-nez v10, :cond_3

    .line 114
    .line 115
    invoke-virtual {v1}, LRe/c4;->b()Lse/a;

    .line 116
    .line 117
    .line 118
    move-result-object v10

    .line 119
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 123
    .line 124
    .line 125
    move-result-wide v12

    .line 126
    :cond_3
    move-wide/from16 v18, v12

    .line 127
    .line 128
    iget-object v10, v1, LRe/c4;->x:LRe/R0;

    .line 129
    .line 130
    invoke-virtual {v10}, LRe/R0;->n()LRe/A;

    .line 131
    .line 132
    .line 133
    move-result-object v12

    .line 134
    iget-object v10, v10, LRe/R0;->a:Landroid/content/Context;

    .line 135
    .line 136
    invoke-virtual {v12}, LRe/u1;->g()V

    .line 137
    .line 138
    .line 139
    const/4 v12, 0x1

    .line 140
    iget v13, v2, LRe/k4;->y:I

    .line 141
    .line 142
    if-eqz v13, :cond_4

    .line 143
    .line 144
    if-eq v13, v12, :cond_4

    .line 145
    .line 146
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 147
    .line 148
    .line 149
    move-result-object v15

    .line 150
    invoke-static {v9}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 151
    .line 152
    .line 153
    move-result-object v11

    .line 154
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object v13

    .line 158
    iget-object v15, v15, LRe/m0;->j:LRe/o0;

    .line 159
    .line 160
    const-string v12, "Incorrect app type, assuming installed app. appId, appType"

    .line 161
    .line 162
    invoke-virtual {v15, v12, v11, v13}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    const/4 v13, 0x0

    .line 166
    :cond_4
    iget-object v11, v1, LRe/c4;->c:LRe/o;

    .line 167
    .line 168
    invoke-static {v11}, LRe/c4;->t(LRe/Y3;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v11}, LRe/o;->v0()V

    .line 172
    .line 173
    .line 174
    :try_start_0
    iget-object v11, v1, LRe/c4;->c:LRe/o;

    .line 175
    .line 176
    invoke-static {v11}, LRe/c4;->t(LRe/Y3;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v11, v9, v0}, LRe/o;->j0(Ljava/lang/String;Ljava/lang/String;)LRe/l4;

    .line 180
    .line 181
    .line 182
    move-result-object v11

    .line 183
    invoke-static {v2}, LRe/c4;->d0(LRe/k4;)Ljava/lang/Boolean;

    .line 184
    .line 185
    .line 186
    move-result-object v12

    .line 187
    move-object/from16 v26, v3

    .line 188
    .line 189
    move-object/from16 v27, v4

    .line 190
    .line 191
    if-eqz v11, :cond_5

    .line 192
    .line 193
    const-string v15, "auto"

    .line 194
    .line 195
    const-wide/16 v28, 0x1

    .line 196
    .line 197
    iget-object v3, v11, LRe/l4;->b:Ljava/lang/String;

    .line 198
    .line 199
    invoke-virtual {v15, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    if-eqz v3, :cond_9

    .line 204
    .line 205
    goto :goto_0

    .line 206
    :catchall_0
    move-exception v0

    .line 207
    goto/16 :goto_15

    .line 208
    .line 209
    :cond_5
    const-wide/16 v28, 0x1

    .line 210
    .line 211
    :goto_0
    if-eqz v12, :cond_8

    .line 212
    .line 213
    new-instance v17, LRe/i4;

    .line 214
    .line 215
    const-string v21, "_npa"

    .line 216
    .line 217
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    if-eqz v0, :cond_6

    .line 222
    .line 223
    move-wide/from16 v15, v28

    .line 224
    .line 225
    goto :goto_1

    .line 226
    :cond_6
    const-wide/16 v15, 0x0

    .line 227
    .line 228
    :goto_1
    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 229
    .line 230
    .line 231
    move-result-object v20

    .line 232
    const-string v22, "auto"

    .line 233
    .line 234
    invoke-direct/range {v17 .. v22}, LRe/i4;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    move-object/from16 v0, v17

    .line 238
    .line 239
    if-eqz v11, :cond_7

    .line 240
    .line 241
    iget-object v3, v11, LRe/l4;->e:Ljava/lang/Object;

    .line 242
    .line 243
    iget-object v4, v0, LRe/i4;->d:Ljava/lang/Long;

    .line 244
    .line 245
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v3

    .line 249
    if-nez v3, :cond_9

    .line 250
    .line 251
    :cond_7
    invoke-virtual {v1, v0, v2}, LRe/c4;->u(LRe/i4;LRe/k4;)V

    .line 252
    .line 253
    .line 254
    goto :goto_2

    .line 255
    :cond_8
    if-eqz v11, :cond_9

    .line 256
    .line 257
    invoke-virtual {v1, v0, v2}, LRe/c4;->z(Ljava/lang/String;LRe/k4;)V

    .line 258
    .line 259
    .line 260
    :cond_9
    :goto_2
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 261
    .line 262
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 263
    .line 264
    .line 265
    invoke-static {v9}, Lne/m;->h(Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v0, v9}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 269
    .line 270
    .line 271
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 272
    const-string v3, "events"

    .line 273
    .line 274
    if-eqz v0, :cond_b

    .line 275
    .line 276
    :try_start_1
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 277
    .line 278
    .line 279
    invoke-virtual {v0}, LRe/P;->j()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v11

    .line 283
    iget-object v12, v2, LRe/k4;->M:Ljava/lang/String;

    .line 284
    .line 285
    invoke-virtual {v0}, LRe/P;->d()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v15

    .line 289
    invoke-static {v14, v11, v12, v15}, LRe/o4;->V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 290
    .line 291
    .line 292
    move-result v11

    .line 293
    if-eqz v11, :cond_b

    .line 294
    .line 295
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 296
    .line 297
    .line 298
    move-result-object v11

    .line 299
    iget-object v11, v11, LRe/m0;->j:LRe/o0;

    .line 300
    .line 301
    const-string v12, "New GMP App Id passed in. Removing cached database data. appId"

    .line 302
    .line 303
    invoke-virtual {v0}, LRe/P;->f()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v14

    .line 307
    invoke-static {v14}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 308
    .line 309
    .line 310
    move-result-object v14

    .line 311
    invoke-virtual {v11, v14, v12}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    iget-object v11, v1, LRe/c4;->c:LRe/o;

    .line 315
    .line 316
    invoke-static {v11}, LRe/c4;->t(LRe/Y3;)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v0}, LRe/P;->f()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v12

    .line 323
    invoke-virtual {v11}, LRe/Y3;->m()V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v11}, LRe/u1;->g()V

    .line 327
    .line 328
    .line 329
    invoke-static {v12}, Lne/m;->e(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 330
    .line 331
    .line 332
    :try_start_2
    invoke-virtual {v11}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    filled-new-array {v12}, [Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v14

    .line 340
    invoke-virtual {v0, v3, v8, v14}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 341
    .line 342
    .line 343
    move-result v15

    .line 344
    const-string v4, "user_attributes"

    .line 345
    .line 346
    invoke-virtual {v0, v4, v8, v14}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 347
    .line 348
    .line 349
    move-result v4

    .line 350
    add-int/2addr v15, v4

    .line 351
    const-string v4, "conditional_properties"

    .line 352
    .line 353
    invoke-virtual {v0, v4, v8, v14}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 354
    .line 355
    .line 356
    move-result v4

    .line 357
    add-int/2addr v15, v4

    .line 358
    const-string v4, "apps"

    .line 359
    .line 360
    invoke-virtual {v0, v4, v8, v14}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 361
    .line 362
    .line 363
    move-result v4

    .line 364
    add-int/2addr v15, v4

    .line 365
    const-string v4, "raw_events"

    .line 366
    .line 367
    invoke-virtual {v0, v4, v8, v14}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 368
    .line 369
    .line 370
    move-result v4

    .line 371
    add-int/2addr v15, v4

    .line 372
    const-string v4, "raw_events_metadata"

    .line 373
    .line 374
    invoke-virtual {v0, v4, v8, v14}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 375
    .line 376
    .line 377
    move-result v4

    .line 378
    add-int/2addr v15, v4

    .line 379
    const-string v4, "event_filters"

    .line 380
    .line 381
    invoke-virtual {v0, v4, v8, v14}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 382
    .line 383
    .line 384
    move-result v4

    .line 385
    add-int/2addr v15, v4

    .line 386
    const-string v4, "property_filters"

    .line 387
    .line 388
    invoke-virtual {v0, v4, v8, v14}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 389
    .line 390
    .line 391
    move-result v4

    .line 392
    add-int/2addr v15, v4

    .line 393
    const-string v4, "audience_filter_values"

    .line 394
    .line 395
    invoke-virtual {v0, v4, v8, v14}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 396
    .line 397
    .line 398
    move-result v4

    .line 399
    add-int/2addr v15, v4

    .line 400
    const-string v4, "consent_settings"

    .line 401
    .line 402
    invoke-virtual {v0, v4, v8, v14}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 403
    .line 404
    .line 405
    move-result v4

    .line 406
    add-int/2addr v15, v4

    .line 407
    const-string v4, "default_event_params"

    .line 408
    .line 409
    invoke-virtual {v0, v4, v8, v14}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 410
    .line 411
    .line 412
    move-result v4

    .line 413
    add-int/2addr v15, v4

    .line 414
    const-string v4, "trigger_uris"

    .line 415
    .line 416
    invoke-virtual {v0, v4, v8, v14}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 417
    .line 418
    .line 419
    move-result v0

    .line 420
    add-int/2addr v15, v0

    .line 421
    if-lez v15, :cond_a

    .line 422
    .line 423
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 428
    .line 429
    const-string v4, "Deleted application data. app, records"

    .line 430
    .line 431
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 432
    .line 433
    .line 434
    move-result-object v8

    .line 435
    invoke-virtual {v0, v4, v12, v8}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 436
    .line 437
    .line 438
    goto :goto_3

    .line 439
    :catch_0
    move-exception v0

    .line 440
    :try_start_3
    invoke-virtual {v11}, LRe/u1;->j()LRe/m0;

    .line 441
    .line 442
    .line 443
    move-result-object v4

    .line 444
    iget-object v4, v4, LRe/m0;->f:LRe/o0;

    .line 445
    .line 446
    const-string v8, "Error deleting application data. appId, error"

    .line 447
    .line 448
    invoke-static {v12}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 449
    .line 450
    .line 451
    move-result-object v11

    .line 452
    invoke-virtual {v4, v8, v11, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 453
    .line 454
    .line 455
    :cond_a
    :goto_3
    const/4 v0, 0x0

    .line 456
    :cond_b
    if-eqz v0, :cond_f

    .line 457
    .line 458
    invoke-virtual {v0}, LRe/P;->y()J

    .line 459
    .line 460
    .line 461
    move-result-wide v11

    .line 462
    const-wide/32 v14, -0x80000000

    .line 463
    .line 464
    .line 465
    cmp-long v4, v11, v14

    .line 466
    .line 467
    if-eqz v4, :cond_c

    .line 468
    .line 469
    invoke-virtual {v0}, LRe/P;->y()J

    .line 470
    .line 471
    .line 472
    move-result-wide v11

    .line 473
    move-wide/from16 v16, v14

    .line 474
    .line 475
    iget-wide v14, v2, LRe/k4;->k:J

    .line 476
    .line 477
    cmp-long v4, v11, v14

    .line 478
    .line 479
    if-eqz v4, :cond_d

    .line 480
    .line 481
    const/4 v4, 0x1

    .line 482
    goto :goto_4

    .line 483
    :cond_c
    move-wide/from16 v16, v14

    .line 484
    .line 485
    :cond_d
    const/4 v4, 0x0

    .line 486
    :goto_4
    invoke-virtual {v0}, LRe/P;->h()Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object v8

    .line 490
    invoke-virtual {v0}, LRe/P;->y()J

    .line 491
    .line 492
    .line 493
    move-result-wide v11

    .line 494
    cmp-long v0, v11, v16

    .line 495
    .line 496
    if-nez v0, :cond_e

    .line 497
    .line 498
    if-eqz v8, :cond_e

    .line 499
    .line 500
    iget-object v0, v2, LRe/k4;->c:Ljava/lang/String;

    .line 501
    .line 502
    invoke-virtual {v8, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 503
    .line 504
    .line 505
    move-result v0

    .line 506
    if-nez v0, :cond_e

    .line 507
    .line 508
    const/4 v0, 0x1

    .line 509
    goto :goto_5

    .line 510
    :cond_e
    const/4 v0, 0x0

    .line 511
    :goto_5
    or-int/2addr v0, v4

    .line 512
    if-eqz v0, :cond_f

    .line 513
    .line 514
    new-instance v0, Landroid/os/Bundle;

    .line 515
    .line 516
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 517
    .line 518
    .line 519
    const-string v4, "_pv"

    .line 520
    .line 521
    invoke-virtual {v0, v4, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 522
    .line 523
    .line 524
    new-instance v17, LRe/G;

    .line 525
    .line 526
    move-wide/from16 v21, v18

    .line 527
    .line 528
    const-string v18, "_au"

    .line 529
    .line 530
    new-instance v4, LRe/F;

    .line 531
    .line 532
    invoke-direct {v4, v0}, LRe/F;-><init>(Landroid/os/Bundle;)V

    .line 533
    .line 534
    .line 535
    const-string v20, "auto"

    .line 536
    .line 537
    move-object/from16 v19, v4

    .line 538
    .line 539
    invoke-direct/range {v17 .. v22}, LRe/G;-><init>(Ljava/lang/String;LRe/F;Ljava/lang/String;J)V

    .line 540
    .line 541
    .line 542
    move-object/from16 v0, v17

    .line 543
    .line 544
    move-wide/from16 v18, v21

    .line 545
    .line 546
    invoke-virtual {v1, v0, v2}, LRe/c4;->q(LRe/G;LRe/k4;)V

    .line 547
    .line 548
    .line 549
    :cond_f
    invoke-virtual/range {p0 .. p1}, LRe/c4;->e(LRe/k4;)LRe/P;

    .line 550
    .line 551
    .line 552
    if-nez v13, :cond_10

    .line 553
    .line 554
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 555
    .line 556
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 557
    .line 558
    .line 559
    const-string v4, "_f"

    .line 560
    .line 561
    invoke-virtual {v0, v3, v9, v4}, LRe/o;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LRe/C;

    .line 562
    .line 563
    .line 564
    move-result-object v0

    .line 565
    goto :goto_6

    .line 566
    :cond_10
    const/4 v4, 0x1

    .line 567
    if-ne v13, v4, :cond_11

    .line 568
    .line 569
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 570
    .line 571
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 572
    .line 573
    .line 574
    const-string v4, "_v"

    .line 575
    .line 576
    invoke-virtual {v0, v3, v9, v4}, LRe/o;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LRe/C;

    .line 577
    .line 578
    .line 579
    move-result-object v0

    .line 580
    goto :goto_6

    .line 581
    :cond_11
    const/4 v0, 0x0

    .line 582
    :goto_6
    if-nez v0, :cond_25

    .line 583
    .line 584
    const-wide/32 v3, 0x36ee80

    .line 585
    .line 586
    .line 587
    div-long v11, v18, v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 588
    .line 589
    add-long v11, v11, v28

    .line 590
    .line 591
    mul-long/2addr v11, v3

    .line 592
    const-string v3, "_dac"

    .line 593
    .line 594
    iget-boolean v4, v2, LRe/k4;->L:Z

    .line 595
    .line 596
    const-string v8, "_et"

    .line 597
    .line 598
    const-string v14, "_r"

    .line 599
    .line 600
    const-string v15, "_c"

    .line 601
    .line 602
    if-nez v13, :cond_23

    .line 603
    .line 604
    :try_start_4
    new-instance v17, LRe/i4;

    .line 605
    .line 606
    const-string v21, "_fot"

    .line 607
    .line 608
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 609
    .line 610
    .line 611
    move-result-object v20

    .line 612
    const-string v22, "auto"

    .line 613
    .line 614
    invoke-direct/range {v17 .. v22}, LRe/i4;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 615
    .line 616
    .line 617
    move-object/from16 v0, v17

    .line 618
    .line 619
    invoke-virtual {v1, v0, v2}, LRe/c4;->u(LRe/i4;LRe/k4;)V

    .line 620
    .line 621
    .line 622
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 623
    .line 624
    .line 625
    move-result-object v0

    .line 626
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 627
    .line 628
    .line 629
    iget-object v0, v1, LRe/c4;->l:LRe/C0;

    .line 630
    .line 631
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 632
    .line 633
    .line 634
    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    .line 635
    .line 636
    .line 637
    move-result v11
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 638
    iget-object v12, v0, LRe/C0;->a:LRe/R0;

    .line 639
    .line 640
    if-eqz v11, :cond_12

    .line 641
    .line 642
    :try_start_5
    iget-object v0, v12, LRe/R0;->j:LRe/m0;

    .line 643
    .line 644
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 645
    .line 646
    .line 647
    iget-object v0, v0, LRe/m0;->k:LRe/o0;

    .line 648
    .line 649
    const-string v6, "Install Referrer Reporter was called with invalid app package name"

    .line 650
    .line 651
    invoke-virtual {v0, v6}, LRe/o0;->b(Ljava/lang/String;)V

    .line 652
    .line 653
    .line 654
    move/from16 v30, v4

    .line 655
    .line 656
    :goto_7
    move-object/from16 v31, v10

    .line 657
    .line 658
    goto/16 :goto_a

    .line 659
    .line 660
    :cond_12
    iget-object v11, v12, LRe/R0;->k:LRe/O0;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 661
    .line 662
    iget-object v13, v12, LRe/R0;->a:Landroid/content/Context;

    .line 663
    .line 664
    :try_start_6
    invoke-static {v11}, LRe/R0;->h(LRe/x1;)V

    .line 665
    .line 666
    .line 667
    invoke-virtual {v11}, LRe/O0;->g()V

    .line 668
    .line 669
    .line 670
    invoke-virtual {v0}, LRe/C0;->a()Z

    .line 671
    .line 672
    .line 673
    move-result v11
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 674
    move/from16 v30, v4

    .line 675
    .line 676
    iget-object v4, v12, LRe/R0;->j:LRe/m0;

    .line 677
    .line 678
    if-nez v11, :cond_13

    .line 679
    .line 680
    :try_start_7
    invoke-static {v4}, LRe/R0;->h(LRe/x1;)V

    .line 681
    .line 682
    .line 683
    iget-object v0, v4, LRe/m0;->x:LRe/o0;

    .line 684
    .line 685
    const-string v4, "Install Referrer Reporter is not available"

    .line 686
    .line 687
    invoke-virtual {v0, v4}, LRe/o0;->b(Ljava/lang/String;)V

    .line 688
    .line 689
    .line 690
    goto :goto_7

    .line 691
    :cond_13
    new-instance v11, LRe/D0;

    .line 692
    .line 693
    invoke-direct {v11, v0, v9}, LRe/D0;-><init>(LRe/C0;Ljava/lang/String;)V

    .line 694
    .line 695
    .line 696
    iget-object v12, v12, LRe/R0;->k:LRe/O0;

    .line 697
    .line 698
    invoke-static {v12}, LRe/R0;->h(LRe/x1;)V

    .line 699
    .line 700
    .line 701
    invoke-virtual {v12}, LRe/O0;->g()V

    .line 702
    .line 703
    .line 704
    new-instance v12, Landroid/content/Intent;

    .line 705
    .line 706
    move-object/from16 v16, v0

    .line 707
    .line 708
    const-string v0, "com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE"

    .line 709
    .line 710
    invoke-direct {v12, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 711
    .line 712
    .line 713
    new-instance v0, Landroid/content/ComponentName;

    .line 714
    .line 715
    move-object/from16 v31, v10

    .line 716
    .line 717
    const-string v10, "com.google.android.finsky.externalreferrer.GetInstallReferrerService"

    .line 718
    .line 719
    invoke-direct {v0, v6, v10}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 720
    .line 721
    .line 722
    invoke-virtual {v12, v0}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 723
    .line 724
    .line 725
    invoke-virtual {v13}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 726
    .line 727
    .line 728
    move-result-object v0

    .line 729
    if-nez v0, :cond_14

    .line 730
    .line 731
    invoke-static {v4}, LRe/R0;->h(LRe/x1;)V

    .line 732
    .line 733
    .line 734
    iget-object v0, v4, LRe/m0;->k:LRe/o0;

    .line 735
    .line 736
    const-string v4, "Failed to obtain Package Manager to verify binding conditions for Install Referrer"

    .line 737
    .line 738
    invoke-virtual {v0, v4}, LRe/o0;->b(Ljava/lang/String;)V

    .line 739
    .line 740
    .line 741
    goto/16 :goto_a

    .line 742
    .line 743
    :cond_14
    const/4 v10, 0x0

    .line 744
    invoke-virtual {v0, v12, v10}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 745
    .line 746
    .line 747
    move-result-object v0

    .line 748
    if-eqz v0, :cond_17

    .line 749
    .line 750
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 751
    .line 752
    .line 753
    move-result v17

    .line 754
    if-nez v17, :cond_17

    .line 755
    .line 756
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 757
    .line 758
    .line 759
    move-result-object v0

    .line 760
    check-cast v0, Landroid/content/pm/ResolveInfo;

    .line 761
    .line 762
    iget-object v0, v0, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 763
    .line 764
    if-eqz v0, :cond_18

    .line 765
    .line 766
    iget-object v10, v0, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 767
    .line 768
    iget-object v0, v0, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 769
    .line 770
    if-eqz v0, :cond_16

    .line 771
    .line 772
    invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 773
    .line 774
    .line 775
    move-result v0

    .line 776
    if-eqz v0, :cond_16

    .line 777
    .line 778
    invoke-virtual/range {v16 .. v16}, LRe/C0;->a()Z

    .line 779
    .line 780
    .line 781
    move-result v0

    .line 782
    if-eqz v0, :cond_16

    .line 783
    .line 784
    new-instance v0, Landroid/content/Intent;

    .line 785
    .line 786
    invoke-direct {v0, v12}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 787
    .line 788
    .line 789
    :try_start_8
    invoke-static {}, Lre/a;->b()Lre/a;

    .line 790
    .line 791
    .line 792
    move-result-object v6

    .line 793
    const/4 v10, 0x1

    .line 794
    invoke-virtual {v6, v13, v0, v11, v10}, Lre/a;->a(Landroid/content/Context;Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 795
    .line 796
    .line 797
    move-result v0

    .line 798
    invoke-static {v4}, LRe/R0;->h(LRe/x1;)V

    .line 799
    .line 800
    .line 801
    iget-object v6, v4, LRe/m0;->H:LRe/o0;

    .line 802
    .line 803
    const-string v10, "Install Referrer Service is"

    .line 804
    .line 805
    if-eqz v0, :cond_15

    .line 806
    .line 807
    const-string v0, "available"

    .line 808
    .line 809
    goto :goto_8

    .line 810
    :catch_1
    move-exception v0

    .line 811
    goto :goto_9

    .line 812
    :cond_15
    const-string v0, "not available"

    .line 813
    .line 814
    :goto_8
    invoke-virtual {v6, v0, v10}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_8
    .catch Ljava/lang/RuntimeException; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 815
    .line 816
    .line 817
    goto :goto_a

    .line 818
    :goto_9
    :try_start_9
    invoke-static {v4}, LRe/R0;->h(LRe/x1;)V

    .line 819
    .line 820
    .line 821
    iget-object v4, v4, LRe/m0;->f:LRe/o0;

    .line 822
    .line 823
    const-string v6, "Exception occurred while binding to Install Referrer Service"

    .line 824
    .line 825
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 826
    .line 827
    .line 828
    move-result-object v0

    .line 829
    invoke-virtual {v4, v0, v6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 830
    .line 831
    .line 832
    goto :goto_a

    .line 833
    :cond_16
    invoke-static {v4}, LRe/R0;->h(LRe/x1;)V

    .line 834
    .line 835
    .line 836
    iget-object v0, v4, LRe/m0;->j:LRe/o0;

    .line 837
    .line 838
    const-string v4, "Play Store version 8.3.73 or higher required for Install Referrer"

    .line 839
    .line 840
    invoke-virtual {v0, v4}, LRe/o0;->b(Ljava/lang/String;)V

    .line 841
    .line 842
    .line 843
    goto :goto_a

    .line 844
    :cond_17
    invoke-static {v4}, LRe/R0;->h(LRe/x1;)V

    .line 845
    .line 846
    .line 847
    iget-object v0, v4, LRe/m0;->x:LRe/o0;

    .line 848
    .line 849
    const-string v4, "Play Service for fetching Install Referrer is unavailable on device"

    .line 850
    .line 851
    invoke-virtual {v0, v4}, LRe/o0;->b(Ljava/lang/String;)V

    .line 852
    .line 853
    .line 854
    :cond_18
    :goto_a
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 855
    .line 856
    .line 857
    move-result-object v0

    .line 858
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 859
    .line 860
    .line 861
    invoke-virtual {v1}, LRe/c4;->j0()V

    .line 862
    .line 863
    .line 864
    new-instance v4, Landroid/os/Bundle;

    .line 865
    .line 866
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 867
    .line 868
    .line 869
    move-wide/from16 v10, v28

    .line 870
    .line 871
    invoke-virtual {v4, v15, v10, v11}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 872
    .line 873
    .line 874
    invoke-virtual {v4, v14, v10, v11}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 875
    .line 876
    .line 877
    const-wide/16 v12, 0x0

    .line 878
    .line 879
    invoke-virtual {v4, v7, v12, v13}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 880
    .line 881
    .line 882
    invoke-virtual {v4, v5, v12, v13}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 883
    .line 884
    .line 885
    move-object/from16 v6, v27

    .line 886
    .line 887
    invoke-virtual {v4, v6, v12, v13}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 888
    .line 889
    .line 890
    move-object/from16 v14, v26

    .line 891
    .line 892
    invoke-virtual {v4, v14, v12, v13}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 893
    .line 894
    .line 895
    invoke-virtual {v4, v8, v10, v11}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 896
    .line 897
    .line 898
    if-eqz v30, :cond_19

    .line 899
    .line 900
    invoke-virtual {v4, v3, v10, v11}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 901
    .line 902
    .line 903
    :cond_19
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 904
    .line 905
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 906
    .line 907
    .line 908
    invoke-static {v9}, Lne/m;->e(Ljava/lang/String;)V

    .line 909
    .line 910
    .line 911
    invoke-virtual {v0}, LRe/u1;->g()V

    .line 912
    .line 913
    .line 914
    invoke-virtual {v0}, LRe/Y3;->m()V

    .line 915
    .line 916
    .line 917
    invoke-virtual {v0, v9}, LRe/o;->W(Ljava/lang/String;)J

    .line 918
    .line 919
    .line 920
    move-result-wide v10

    .line 921
    invoke-virtual/range {v31 .. v31}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 922
    .line 923
    .line 924
    move-result-object v0

    .line 925
    if-nez v0, :cond_1b

    .line 926
    .line 927
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 928
    .line 929
    .line 930
    move-result-object v0

    .line 931
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 932
    .line 933
    const-string v3, "PackageManager is null, first open report might be inaccurate. appId"

    .line 934
    .line 935
    invoke-static {v9}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 936
    .line 937
    .line 938
    move-result-object v6

    .line 939
    invoke-virtual {v0, v6, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 940
    .line 941
    .line 942
    :cond_1a
    :goto_b
    const-wide/16 v15, 0x0

    .line 943
    .line 944
    goto/16 :goto_13

    .line 945
    .line 946
    :cond_1b
    :try_start_a
    invoke-static/range {v31 .. v31}, Lue/c;->a(Landroid/content/Context;)Lue/b;

    .line 947
    .line 948
    .line 949
    move-result-object v0

    .line 950
    const/4 v3, 0x0

    .line 951
    invoke-virtual {v0, v3, v9}, Lue/b;->b(ILjava/lang/String;)Landroid/content/pm/PackageInfo;

    .line 952
    .line 953
    .line 954
    move-result-object v0
    :try_end_a
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_a .. :try_end_a} :catch_2
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 955
    goto :goto_c

    .line 956
    :catch_2
    move-exception v0

    .line 957
    :try_start_b
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 958
    .line 959
    .line 960
    move-result-object v3

    .line 961
    iget-object v3, v3, LRe/m0;->f:LRe/o0;

    .line 962
    .line 963
    const-string v8, "Package info is null, first open report might be inaccurate. appId"

    .line 964
    .line 965
    invoke-static {v9}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 966
    .line 967
    .line 968
    move-result-object v12

    .line 969
    invoke-virtual {v3, v8, v12, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 970
    .line 971
    .line 972
    const/4 v0, 0x0

    .line 973
    :goto_c
    if-eqz v0, :cond_20

    .line 974
    .line 975
    iget-wide v12, v0, Landroid/content/pm/PackageInfo;->firstInstallTime:J

    .line 976
    .line 977
    const-wide/16 v15, 0x0

    .line 978
    .line 979
    cmp-long v3, v12, v15

    .line 980
    .line 981
    if-eqz v3, :cond_20

    .line 982
    .line 983
    move-wide/from16 v20, v12

    .line 984
    .line 985
    iget-wide v12, v0, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    .line 986
    .line 987
    cmp-long v0, v20, v12

    .line 988
    .line 989
    if-eqz v0, :cond_1e

    .line 990
    .line 991
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 992
    .line 993
    .line 994
    move-result-object v0

    .line 995
    sget-object v3, LRe/I;->G0:LRe/S;

    .line 996
    .line 997
    const/4 v8, 0x0

    .line 998
    invoke-virtual {v0, v8, v3}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 999
    .line 1000
    .line 1001
    move-result v0

    .line 1002
    if-eqz v0, :cond_1c

    .line 1003
    .line 1004
    const-wide/16 v15, 0x0

    .line 1005
    .line 1006
    cmp-long v0, v10, v15

    .line 1007
    .line 1008
    if-nez v0, :cond_1d

    .line 1009
    .line 1010
    const-wide/16 v12, 0x1

    .line 1011
    .line 1012
    invoke-virtual {v4, v7, v12, v13}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 1013
    .line 1014
    .line 1015
    goto :goto_d

    .line 1016
    :cond_1c
    const-wide/16 v12, 0x1

    .line 1017
    .line 1018
    invoke-virtual {v4, v7, v12, v13}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 1019
    .line 1020
    .line 1021
    :cond_1d
    :goto_d
    const/4 v0, 0x0

    .line 1022
    goto :goto_e

    .line 1023
    :cond_1e
    const/4 v8, 0x0

    .line 1024
    const/4 v0, 0x1

    .line 1025
    :goto_e
    new-instance v17, LRe/i4;

    .line 1026
    .line 1027
    const-string v21, "_fi"

    .line 1028
    .line 1029
    if-eqz v0, :cond_1f

    .line 1030
    .line 1031
    const-wide/16 v23, 0x1

    .line 1032
    .line 1033
    goto :goto_f

    .line 1034
    :cond_1f
    const-wide/16 v23, 0x0

    .line 1035
    .line 1036
    :goto_f
    invoke-static/range {v23 .. v24}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v20

    .line 1040
    const-string v22, "auto"

    .line 1041
    .line 1042
    invoke-direct/range {v17 .. v22}, LRe/i4;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 1043
    .line 1044
    .line 1045
    move-object/from16 v0, v17

    .line 1046
    .line 1047
    invoke-virtual {v1, v0, v2}, LRe/c4;->u(LRe/i4;LRe/k4;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 1048
    .line 1049
    .line 1050
    goto :goto_10

    .line 1051
    :cond_20
    const/4 v8, 0x0

    .line 1052
    :goto_10
    :try_start_c
    invoke-static/range {v31 .. v31}, Lue/c;->a(Landroid/content/Context;)Lue/b;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v0

    .line 1056
    const/4 v3, 0x0

    .line 1057
    invoke-virtual {v0, v3, v9}, Lue/b;->a(ILjava/lang/String;)Landroid/content/pm/ApplicationInfo;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v0
    :try_end_c
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_c .. :try_end_c} :catch_3
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 1061
    goto :goto_11

    .line 1062
    :catch_3
    move-exception v0

    .line 1063
    :try_start_d
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v3

    .line 1067
    iget-object v3, v3, LRe/m0;->f:LRe/o0;

    .line 1068
    .line 1069
    const-string v7, "Application info is null, first open report might be inaccurate. appId"

    .line 1070
    .line 1071
    invoke-static {v9}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v9

    .line 1075
    invoke-virtual {v3, v7, v9, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1076
    .line 1077
    .line 1078
    move-object v0, v8

    .line 1079
    :goto_11
    if-eqz v0, :cond_1a

    .line 1080
    .line 1081
    iget v3, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 1082
    .line 1083
    const/16 v25, 0x1

    .line 1084
    .line 1085
    and-int/lit8 v3, v3, 0x1

    .line 1086
    .line 1087
    if-eqz v3, :cond_21

    .line 1088
    .line 1089
    const-wide/16 v12, 0x1

    .line 1090
    .line 1091
    invoke-virtual {v4, v6, v12, v13}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 1092
    .line 1093
    .line 1094
    goto :goto_12

    .line 1095
    :cond_21
    const-wide/16 v12, 0x1

    .line 1096
    .line 1097
    :goto_12
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 1098
    .line 1099
    and-int/lit16 v0, v0, 0x80

    .line 1100
    .line 1101
    if-eqz v0, :cond_1a

    .line 1102
    .line 1103
    invoke-virtual {v4, v14, v12, v13}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 1104
    .line 1105
    .line 1106
    goto/16 :goto_b

    .line 1107
    .line 1108
    :goto_13
    cmp-long v0, v10, v15

    .line 1109
    .line 1110
    if-ltz v0, :cond_22

    .line 1111
    .line 1112
    invoke-virtual {v4, v5, v10, v11}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 1113
    .line 1114
    .line 1115
    :cond_22
    new-instance v17, LRe/G;

    .line 1116
    .line 1117
    move-wide/from16 v21, v18

    .line 1118
    .line 1119
    const-string v18, "_f"

    .line 1120
    .line 1121
    new-instance v0, LRe/F;

    .line 1122
    .line 1123
    invoke-direct {v0, v4}, LRe/F;-><init>(Landroid/os/Bundle;)V

    .line 1124
    .line 1125
    .line 1126
    const-string v20, "auto"

    .line 1127
    .line 1128
    move-object/from16 v19, v0

    .line 1129
    .line 1130
    invoke-direct/range {v17 .. v22}, LRe/G;-><init>(Ljava/lang/String;LRe/F;Ljava/lang/String;J)V

    .line 1131
    .line 1132
    .line 1133
    move-object/from16 v0, v17

    .line 1134
    .line 1135
    invoke-virtual {v1, v0, v2}, LRe/c4;->O(LRe/G;LRe/k4;)V

    .line 1136
    .line 1137
    .line 1138
    goto :goto_14

    .line 1139
    :cond_23
    move/from16 v30, v4

    .line 1140
    .line 1141
    const/4 v4, 0x1

    .line 1142
    if-ne v13, v4, :cond_26

    .line 1143
    .line 1144
    new-instance v17, LRe/i4;

    .line 1145
    .line 1146
    const-string v21, "_fvt"

    .line 1147
    .line 1148
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v20

    .line 1152
    const-string v22, "auto"

    .line 1153
    .line 1154
    invoke-direct/range {v17 .. v22}, LRe/i4;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 1155
    .line 1156
    .line 1157
    move-object/from16 v0, v17

    .line 1158
    .line 1159
    invoke-virtual {v1, v0, v2}, LRe/c4;->u(LRe/i4;LRe/k4;)V

    .line 1160
    .line 1161
    .line 1162
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 1163
    .line 1164
    .line 1165
    move-result-object v0

    .line 1166
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 1167
    .line 1168
    .line 1169
    invoke-virtual {v1}, LRe/c4;->j0()V

    .line 1170
    .line 1171
    .line 1172
    new-instance v0, Landroid/os/Bundle;

    .line 1173
    .line 1174
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 1175
    .line 1176
    .line 1177
    const-wide/16 v12, 0x1

    .line 1178
    .line 1179
    invoke-virtual {v0, v15, v12, v13}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 1180
    .line 1181
    .line 1182
    invoke-virtual {v0, v14, v12, v13}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 1183
    .line 1184
    .line 1185
    invoke-virtual {v0, v8, v12, v13}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 1186
    .line 1187
    .line 1188
    if-eqz v30, :cond_24

    .line 1189
    .line 1190
    invoke-virtual {v0, v3, v12, v13}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 1191
    .line 1192
    .line 1193
    :cond_24
    new-instance v17, LRe/G;

    .line 1194
    .line 1195
    move-wide/from16 v21, v18

    .line 1196
    .line 1197
    const-string v18, "_v"

    .line 1198
    .line 1199
    new-instance v3, LRe/F;

    .line 1200
    .line 1201
    invoke-direct {v3, v0}, LRe/F;-><init>(Landroid/os/Bundle;)V

    .line 1202
    .line 1203
    .line 1204
    const-string v20, "auto"

    .line 1205
    .line 1206
    move-object/from16 v19, v3

    .line 1207
    .line 1208
    invoke-direct/range {v17 .. v22}, LRe/G;-><init>(Ljava/lang/String;LRe/F;Ljava/lang/String;J)V

    .line 1209
    .line 1210
    .line 1211
    move-object/from16 v0, v17

    .line 1212
    .line 1213
    invoke-virtual {v1, v0, v2}, LRe/c4;->O(LRe/G;LRe/k4;)V

    .line 1214
    .line 1215
    .line 1216
    goto :goto_14

    .line 1217
    :cond_25
    iget-boolean v0, v2, LRe/k4;->j:Z

    .line 1218
    .line 1219
    if-eqz v0, :cond_26

    .line 1220
    .line 1221
    new-instance v0, Landroid/os/Bundle;

    .line 1222
    .line 1223
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 1224
    .line 1225
    .line 1226
    new-instance v17, LRe/G;

    .line 1227
    .line 1228
    move-wide/from16 v21, v18

    .line 1229
    .line 1230
    const-string v18, "_cd"

    .line 1231
    .line 1232
    new-instance v3, LRe/F;

    .line 1233
    .line 1234
    invoke-direct {v3, v0}, LRe/F;-><init>(Landroid/os/Bundle;)V

    .line 1235
    .line 1236
    .line 1237
    const-string v20, "auto"

    .line 1238
    .line 1239
    move-object/from16 v19, v3

    .line 1240
    .line 1241
    invoke-direct/range {v17 .. v22}, LRe/G;-><init>(Ljava/lang/String;LRe/F;Ljava/lang/String;J)V

    .line 1242
    .line 1243
    .line 1244
    move-object/from16 v0, v17

    .line 1245
    .line 1246
    invoke-virtual {v1, v0, v2}, LRe/c4;->O(LRe/G;LRe/k4;)V

    .line 1247
    .line 1248
    .line 1249
    :cond_26
    :goto_14
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 1250
    .line 1251
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 1252
    .line 1253
    .line 1254
    invoke-virtual {v0}, LRe/o;->z0()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 1255
    .line 1256
    .line 1257
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 1258
    .line 1259
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 1260
    .line 1261
    .line 1262
    invoke-virtual {v0}, LRe/o;->x0()V

    .line 1263
    .line 1264
    .line 1265
    return-void

    .line 1266
    :goto_15
    iget-object v1, v1, LRe/c4;->c:LRe/o;

    .line 1267
    .line 1268
    invoke-static {v1}, LRe/c4;->t(LRe/Y3;)V

    .line 1269
    .line 1270
    .line 1271
    invoke-virtual {v1}, LRe/o;->x0()V

    .line 1272
    .line 1273
    .line 1274
    throw v0
.end method

.method public final Y()LRe/j;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/c4;->x:LRe/R0;

    .line 2
    .line 3
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->g:LRe/j;

    .line 7
    .line 8
    return-object p0
.end method

.method public final Z(Ljava/lang/String;)V
    .locals 9

    .line 1
    invoke-static {p0}, LF9/k;->f(LRe/c4;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LRe/c4;->X:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    :try_start_0
    iget-object v2, p0, LRe/c4;->x:LRe/R0;

    .line 9
    .line 10
    invoke-virtual {v2}, LRe/R0;->s()LRe/K2;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    iget-object v2, v2, LRe/K2;->e:Ljava/lang/Boolean;

    .line 15
    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object p1, p1, LRe/m0;->j:LRe/o0;

    .line 23
    .line 24
    const-string v0, "Upload data called on the client side before use of service was decided"

    .line 25
    .line 26
    invoke-virtual {p1, v0}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    iput-boolean v1, p0, LRe/c4;->X:Z

    .line 30
    .line 31
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto/16 :goto_0

    .line 37
    .line 38
    :cond_0
    :try_start_1
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iget-object p1, p1, LRe/m0;->f:LRe/o0;

    .line 49
    .line 50
    const-string v0, "Upload called in the client side when service should be used"

    .line 51
    .line 52
    invoke-virtual {p1, v0}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    .line 54
    .line 55
    iput-boolean v1, p0, LRe/c4;->X:Z

    .line 56
    .line 57
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    :try_start_2
    iget-wide v2, p0, LRe/c4;->L:J

    .line 62
    .line 63
    const-wide/16 v4, 0x0

    .line 64
    .line 65
    cmp-long v2, v2, v4

    .line 66
    .line 67
    if-lez v2, :cond_2

    .line 68
    .line 69
    invoke-virtual {p0}, LRe/c4;->K()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 70
    .line 71
    .line 72
    iput-boolean v1, p0, LRe/c4;->X:Z

    .line 73
    .line 74
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_2
    :try_start_3
    iget-object v2, p0, LRe/c4;->b:LRe/p0;

    .line 79
    .line 80
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2}, LRe/p0;->r()Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-nez v2, :cond_3

    .line 88
    .line 89
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    iget-object p1, p1, LRe/m0;->H:LRe/o0;

    .line 94
    .line 95
    const-string v0, "Network not connected, ignoring upload request"

    .line 96
    .line 97
    invoke-virtual {p1, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0}, LRe/c4;->K()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 101
    .line 102
    .line 103
    iput-boolean v1, p0, LRe/c4;->X:Z

    .line 104
    .line 105
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_3
    :try_start_4
    iget-object v2, p0, LRe/c4;->c:LRe/o;

    .line 110
    .line 111
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, p1}, LRe/o;->w0(Ljava/lang/String;)Z

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-nez v2, :cond_4

    .line 119
    .line 120
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 125
    .line 126
    const-string v2, "[sgtm] Upload queue has no batches for appId"

    .line 127
    .line 128
    invoke-virtual {v0, p1, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 129
    .line 130
    .line 131
    iput-boolean v1, p0, LRe/c4;->X:Z

    .line 132
    .line 133
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_4
    :try_start_5
    iget-object v2, p0, LRe/c4;->c:LRe/o;

    .line 138
    .line 139
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v2, p1}, LRe/o;->p0(Ljava/lang/String;)LRe/h4;

    .line 143
    .line 144
    .line 145
    move-result-object v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 146
    if-nez v2, :cond_5

    .line 147
    .line 148
    iput-boolean v1, p0, LRe/c4;->X:Z

    .line 149
    .line 150
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :cond_5
    :try_start_6
    iget-object v3, v2, LRe/h4;->b:Lcom/google/android/gms/internal/measurement/N1;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 155
    .line 156
    if-nez v3, :cond_6

    .line 157
    .line 158
    iput-boolean v1, p0, LRe/c4;->X:Z

    .line 159
    .line 160
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :cond_6
    :try_start_7
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    iget-object v4, v4, LRe/m0;->H:LRe/o0;

    .line 169
    .line 170
    const-string v5, "[sgtm] Uploading data from upload queue. appId, type, url"

    .line 171
    .line 172
    iget-object v6, v2, LRe/h4;->e:LRe/B2;

    .line 173
    .line 174
    iget-object v7, v2, LRe/h4;->c:Ljava/lang/String;

    .line 175
    .line 176
    invoke-virtual {v4, v5, p1, v6, v7}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    .line 180
    .line 181
    .line 182
    move-result-object v4

    .line 183
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    const/4 v6, 0x2

    .line 188
    invoke-virtual {v5, v6}, LRe/m0;->q(I)Z

    .line 189
    .line 190
    .line 191
    move-result v5

    .line 192
    if-eqz v5, :cond_7

    .line 193
    .line 194
    iget-object v5, p0, LRe/c4;->g:LRe/j4;

    .line 195
    .line 196
    invoke-static {v5}, LRe/c4;->t(LRe/Y3;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v5, v3}, LRe/j4;->z(Lcom/google/android/gms/internal/measurement/N1;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 204
    .line 205
    .line 206
    move-result-object v6

    .line 207
    iget-object v6, v6, LRe/m0;->H:LRe/o0;

    .line 208
    .line 209
    const-string v7, "[sgtm] Uploading data from upload queue. appId, uncompressed size, data"

    .line 210
    .line 211
    array-length v4, v4

    .line 212
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 213
    .line 214
    .line 215
    move-result-object v4

    .line 216
    invoke-virtual {v6, v7, p1, v4, v5}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    :cond_7
    iput-boolean v0, p0, LRe/c4;->W:Z

    .line 220
    .line 221
    iget-object v0, p0, LRe/c4;->b:LRe/p0;

    .line 222
    .line 223
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 224
    .line 225
    .line 226
    new-instance v4, LRe/a4;

    .line 227
    .line 228
    iget-object v5, v2, LRe/h4;->c:Ljava/lang/String;

    .line 229
    .line 230
    iget-object v6, v2, LRe/h4;->d:Ljava/util/HashMap;

    .line 231
    .line 232
    iget-object v7, v2, LRe/h4;->e:LRe/B2;

    .line 233
    .line 234
    const/4 v8, 0x0

    .line 235
    invoke-direct {v4, v5, v6, v7, v8}, LRe/a4;-><init>(Ljava/lang/String;Ljava/util/Map;LRe/B2;Lcom/google/android/gms/internal/measurement/S1;)V

    .line 236
    .line 237
    .line 238
    new-instance v5, LK9/c;

    .line 239
    .line 240
    invoke-direct {v5, p0, p1, v2}, LK9/c;-><init>(LRe/c4;Ljava/lang/String;LRe/h4;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0, p1, v4, v3, v5}, LRe/p0;->p(Ljava/lang/String;LRe/a4;Lcom/google/android/gms/internal/measurement/N1;LRe/s0;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 244
    .line 245
    .line 246
    iput-boolean v1, p0, LRe/c4;->X:Z

    .line 247
    .line 248
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 249
    .line 250
    .line 251
    return-void

    .line 252
    :goto_0
    iput-boolean v1, p0, LRe/c4;->X:Z

    .line 253
    .line 254
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 255
    .line 256
    .line 257
    throw p1
.end method

.method public final a()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/c4;->x:LRe/R0;

    .line 2
    .line 3
    iget-object p0, p0, LRe/R0;->a:Landroid/content/Context;

    .line 4
    .line 5
    return-object p0
.end method

.method public final a0()LRe/o;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 2
    .line 3
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final b()Lse/a;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/c4;->x:LRe/R0;

    .line 2
    .line 3
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->H:Lse/a;

    .line 7
    .line 8
    return-object p0
.end method

.method public final b0(LRe/k4;)V
    .locals 11

    .line 1
    invoke-static {p0}, LF9/k;->f(LRe/c4;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LRe/k4;->a:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p1, LRe/k4;->c0:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v0}, LRe/y;->b(Ljava/lang/String;)LRe/y;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 20
    .line 21
    const-string v2, "Setting DMA consent for package"

    .line 22
    .line 23
    iget-object v6, p1, LRe/k4;->a:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v1, v2, v6, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, LRe/O0;->g()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, LRe/c4;->j0()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v6}, LRe/c4;->i(Ljava/lang/String;)Landroid/os/Bundle;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const/16 v1, 0x64

    .line 43
    .line 44
    invoke-static {v1, p1}, LRe/y;->a(ILandroid/os/Bundle;)LRe/y;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, LRe/y;->d()LRe/A1;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iget-object v2, p0, LRe/c4;->e0:Ljava/util/HashMap;

    .line 53
    .line 54
    invoke-virtual {v2, v6, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    iget-object v2, p0, LRe/c4;->c:LRe/o;

    .line 58
    .line 59
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 60
    .line 61
    .line 62
    invoke-static {v6}, Lne/m;->h(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2}, LRe/u1;->g()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2}, LRe/Y3;->m()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, v6}, LRe/o;->n0(Ljava/lang/String;)LRe/y1;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    sget-object v4, LRe/y1;->c:LRe/y1;

    .line 79
    .line 80
    if-ne v3, v4, :cond_0

    .line 81
    .line 82
    invoke-virtual {v2, v6, v4}, LRe/o;->c0(Ljava/lang/String;LRe/y1;)V

    .line 83
    .line 84
    .line 85
    :cond_0
    new-instance v3, Landroid/content/ContentValues;

    .line 86
    .line 87
    invoke-direct {v3}, Landroid/content/ContentValues;-><init>()V

    .line 88
    .line 89
    .line 90
    const-string v4, "app_id"

    .line 91
    .line 92
    invoke-virtual {v3, v4, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const-string v4, "dma_consent_settings"

    .line 96
    .line 97
    iget-object v0, v0, LRe/y;->b:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {v3, v4, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2, v3}, LRe/o;->E(Landroid/content/ContentValues;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v6}, LRe/c4;->i(Ljava/lang/String;)Landroid/os/Bundle;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-static {v1, v0}, LRe/y;->a(ILandroid/os/Bundle;)LRe/y;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0}, LRe/y;->d()LRe/A1;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-static {p0}, LF9/k;->f(LRe/c4;)V

    .line 118
    .line 119
    .line 120
    sget-object v1, LRe/A1;->zzc:LRe/A1;

    .line 121
    .line 122
    const/4 v2, 0x0

    .line 123
    const/4 v3, 0x1

    .line 124
    if-ne p1, v1, :cond_1

    .line 125
    .line 126
    sget-object v4, LRe/A1;->zzd:LRe/A1;

    .line 127
    .line 128
    if-ne v0, v4, :cond_1

    .line 129
    .line 130
    move v4, v3

    .line 131
    goto :goto_0

    .line 132
    :cond_1
    move v4, v2

    .line 133
    :goto_0
    sget-object v5, LRe/A1;->zzd:LRe/A1;

    .line 134
    .line 135
    if-ne p1, v5, :cond_2

    .line 136
    .line 137
    if-ne v0, v1, :cond_2

    .line 138
    .line 139
    move v2, v3

    .line 140
    :cond_2
    if-nez v4, :cond_4

    .line 141
    .line 142
    if-eqz v2, :cond_3

    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_3
    return-void

    .line 146
    :cond_4
    :goto_1
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    const-string v0, "Generated _dcu event for"

    .line 151
    .line 152
    iget-object p1, p1, LRe/m0;->H:LRe/o0;

    .line 153
    .line 154
    invoke-virtual {p1, v6, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    new-instance p1, Landroid/os/Bundle;

    .line 158
    .line 159
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 160
    .line 161
    .line 162
    iget-object v3, p0, LRe/c4;->c:LRe/o;

    .line 163
    .line 164
    invoke-static {v3}, LRe/c4;->t(LRe/Y3;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0}, LRe/c4;->l0()J

    .line 168
    .line 169
    .line 170
    move-result-wide v4

    .line 171
    const/4 v7, 0x0

    .line 172
    const/4 v8, 0x0

    .line 173
    const/4 v9, 0x0

    .line 174
    const/4 v10, 0x0

    .line 175
    invoke-virtual/range {v3 .. v10}, LRe/o;->w(JLjava/lang/String;ZZZZ)LRe/s;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    iget-wide v0, v0, LRe/s;->f:J

    .line 180
    .line 181
    invoke-virtual {p0}, LRe/c4;->Y()LRe/j;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    sget-object v3, LRe/I;->k0:LRe/S;

    .line 186
    .line 187
    invoke-virtual {v2, v6, v3}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    int-to-long v2, v2

    .line 192
    cmp-long v0, v0, v2

    .line 193
    .line 194
    if-gez v0, :cond_5

    .line 195
    .line 196
    const-string v0, "_r"

    .line 197
    .line 198
    const-wide/16 v1, 0x1

    .line 199
    .line 200
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 201
    .line 202
    .line 203
    iget-object v3, p0, LRe/c4;->c:LRe/o;

    .line 204
    .line 205
    invoke-static {v3}, LRe/c4;->t(LRe/Y3;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p0}, LRe/c4;->l0()J

    .line 209
    .line 210
    .line 211
    move-result-wide v4

    .line 212
    const/4 v7, 0x0

    .line 213
    const/4 v8, 0x0

    .line 214
    const/4 v9, 0x1

    .line 215
    const/4 v10, 0x0

    .line 216
    invoke-virtual/range {v3 .. v10}, LRe/o;->w(JLjava/lang/String;ZZZZ)LRe/s;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    iget-wide v2, v0, LRe/s;->f:J

    .line 225
    .line 226
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 231
    .line 232
    const-string v2, "_dcu realtime event count"

    .line 233
    .line 234
    invoke-virtual {v1, v2, v6, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    :cond_5
    iget-object p0, p0, LRe/c4;->l0:LK2/K;

    .line 238
    .line 239
    const-string v0, "_dcu"

    .line 240
    .line 241
    invoke-virtual {p0, v6, v0, p1}, LK2/K;->p(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 242
    .line 243
    .line 244
    return-void
.end method

.method public final c(Ljava/lang/String;LRe/k;)I
    .locals 4

    .line 1
    iget-object v0, p0, LRe/c4;->a:LRe/G0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LRe/G0;->y(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/q1;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    sget-object p0, LRe/y1$a;->zzd:LRe/y1$a;

    .line 11
    .line 12
    sget-object p1, LRe/n;->zzi:LRe/n;

    .line 13
    .line 14
    invoke-virtual {p2, p0, p1}, LRe/k;->b(LRe/y1$a;LRe/n;)V

    .line 15
    .line 16
    .line 17
    return v2

    .line 18
    :cond_0
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 19
    .line 20
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, LRe/P;->k()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-static {p0}, LE8/c;->a(Ljava/lang/String;)LE8/c;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    sget-object v1, LRe/A1;->zzb:LRe/A1;

    .line 38
    .line 39
    iget-object p0, p0, LE8/c;->a:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, LRe/A1;

    .line 42
    .line 43
    if-ne p0, v1, :cond_1

    .line 44
    .line 45
    sget-object p0, LRe/y1$a;->zzd:LRe/y1$a;

    .line 46
    .line 47
    invoke-virtual {v0, p1, p0}, LRe/G0;->s(Ljava/lang/String;LRe/y1$a;)LRe/A1;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    sget-object v3, LRe/A1;->zza:LRe/A1;

    .line 52
    .line 53
    if-eq v1, v3, :cond_1

    .line 54
    .line 55
    sget-object p1, LRe/n;->zzh:LRe/n;

    .line 56
    .line 57
    invoke-virtual {p2, p0, p1}, LRe/k;->b(LRe/y1$a;LRe/n;)V

    .line 58
    .line 59
    .line 60
    sget-object p0, LRe/A1;->zzd:LRe/A1;

    .line 61
    .line 62
    if-ne v1, p0, :cond_2

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    sget-object p0, LRe/y1$a;->zzd:LRe/y1$a;

    .line 66
    .line 67
    sget-object v1, LRe/n;->zzb:LRe/n;

    .line 68
    .line 69
    invoke-virtual {p2, p0, v1}, LRe/k;->b(LRe/y1$a;LRe/n;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, p1, p0}, LRe/G0;->A(Ljava/lang/String;LRe/y1$a;)Z

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    if-eqz p0, :cond_2

    .line 77
    .line 78
    :goto_0
    const/4 p0, 0x0

    .line 79
    return p0

    .line 80
    :cond_2
    return v2
.end method

.method public final c0(LRe/k4;)V
    .locals 3

    .line 1
    invoke-static {p0}, LF9/k;->f(LRe/c4;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LRe/k4;->a:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget v0, p1, LRe/k4;->b0:I

    .line 10
    .line 11
    iget-object v1, p1, LRe/k4;->W:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, LRe/y1;->c(ILjava/lang/String;)LRe/y1;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object p1, p1, LRe/k4;->a:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "Setting storage consent for package"

    .line 27
    .line 28
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 29
    .line 30
    invoke-virtual {v1, v2, p1, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, LRe/O0;->g()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, LRe/c4;->j0()V

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, LRe/c4;->d0:Ljava/util/HashMap;

    .line 44
    .line 45
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 49
    .line 50
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1, v0}, LRe/o;->c0(Ljava/lang/String;LRe/y1;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final d(Ljava/lang/String;LRe/y;LRe/y1;LRe/k;)LRe/y;
    .locals 8

    .line 1
    iget-object p0, p0, LRe/c4;->a:LRe/G0;

    .line 2
    .line 3
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LRe/G0;->y(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/q1;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "-"

    .line 11
    .line 12
    const/16 v2, 0x5a

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p2}, LRe/y;->d()LRe/A1;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    sget-object p1, LRe/A1;->zzc:LRe/A1;

    .line 21
    .line 22
    if-ne p0, p1, :cond_0

    .line 23
    .line 24
    sget-object p0, LRe/y1$a;->zzc:LRe/y1$a;

    .line 25
    .line 26
    iget v2, p2, LRe/y;->a:I

    .line 27
    .line 28
    invoke-virtual {p4, p0, v2}, LRe/k;->a(LRe/y1$a;I)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    sget-object p0, LRe/y1$a;->zzc:LRe/y1$a;

    .line 33
    .line 34
    sget-object p1, LRe/n;->zzi:LRe/n;

    .line 35
    .line 36
    invoke-virtual {p4, p0, p1}, LRe/k;->b(LRe/y1$a;LRe/n;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    new-instance p0, LRe/y;

    .line 40
    .line 41
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 42
    .line 43
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-direct {p0, p1, v2, p2, v1}, LRe/y;-><init>(Ljava/lang/Boolean;ILjava/lang/Boolean;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-object p0

    .line 49
    :cond_1
    invoke-virtual {p2}, LRe/y;->d()LRe/A1;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sget-object v3, LRe/A1;->zzd:LRe/A1;

    .line 54
    .line 55
    const/4 v4, 0x1

    .line 56
    const/4 v5, 0x0

    .line 57
    if-eq v0, v3, :cond_c

    .line 58
    .line 59
    sget-object v3, LRe/A1;->zzc:LRe/A1;

    .line 60
    .line 61
    if-ne v0, v3, :cond_2

    .line 62
    .line 63
    goto/16 :goto_5

    .line 64
    .line 65
    :cond_2
    sget-object p2, LRe/A1;->zzb:LRe/A1;

    .line 66
    .line 67
    if-ne v0, p2, :cond_3

    .line 68
    .line 69
    sget-object p2, LRe/y1$a;->zzc:LRe/y1$a;

    .line 70
    .line 71
    invoke-virtual {p0, p1, p2}, LRe/G0;->s(Ljava/lang/String;LRe/y1$a;)LRe/A1;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sget-object v3, LRe/A1;->zza:LRe/A1;

    .line 76
    .line 77
    if-eq v0, v3, :cond_3

    .line 78
    .line 79
    sget-object p3, LRe/n;->zzh:LRe/n;

    .line 80
    .line 81
    invoke-virtual {p4, p2, p3}, LRe/k;->b(LRe/y1$a;LRe/n;)V

    .line 82
    .line 83
    .line 84
    goto/16 :goto_6

    .line 85
    .line 86
    :cond_3
    sget-object p2, LRe/y1$a;->zzc:LRe/y1$a;

    .line 87
    .line 88
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, p1}, LRe/G0;->G(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, p1}, LRe/G0;->y(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/q1;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    const/4 v3, 0x0

    .line 99
    if-nez v0, :cond_4

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_4
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/q1;->w()Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    if-eqz v6, :cond_6

    .line 115
    .line 116
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    check-cast v6, Lcom/google/android/gms/internal/measurement/q1$c;

    .line 121
    .line 122
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/q1$c;->u()Lcom/google/android/gms/internal/measurement/q1$e;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    invoke-static {v7}, LRe/G0;->r(Lcom/google/android/gms/internal/measurement/q1$e;)LRe/y1$a;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    if-ne p2, v7, :cond_5

    .line 131
    .line 132
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/q1$c;->t()Lcom/google/android/gms/internal/measurement/q1$e;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    invoke-static {p2}, LRe/G0;->r(Lcom/google/android/gms/internal/measurement/q1$e;)LRe/y1$a;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    :cond_6
    :goto_1
    iget-object p2, p3, LRe/y1;->a:Ljava/util/EnumMap;

    .line 141
    .line 142
    sget-object p3, LRe/y1$a;->zza:LRe/y1$a;

    .line 143
    .line 144
    invoke-virtual {p2, p3}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    check-cast p2, LRe/A1;

    .line 149
    .line 150
    if-nez p2, :cond_7

    .line 151
    .line 152
    sget-object p2, LRe/A1;->zza:LRe/A1;

    .line 153
    .line 154
    :cond_7
    sget-object v0, LRe/A1;->zzd:LRe/A1;

    .line 155
    .line 156
    if-eq p2, v0, :cond_9

    .line 157
    .line 158
    sget-object v6, LRe/A1;->zzc:LRe/A1;

    .line 159
    .line 160
    if-ne p2, v6, :cond_8

    .line 161
    .line 162
    goto :goto_2

    .line 163
    :cond_8
    move v6, v5

    .line 164
    goto :goto_3

    .line 165
    :cond_9
    :goto_2
    move v6, v4

    .line 166
    :goto_3
    if-ne v3, p3, :cond_a

    .line 167
    .line 168
    if-eqz v6, :cond_a

    .line 169
    .line 170
    sget-object p3, LRe/y1$a;->zzc:LRe/y1$a;

    .line 171
    .line 172
    sget-object v0, LRe/n;->zzc:LRe/n;

    .line 173
    .line 174
    invoke-virtual {p4, p3, v0}, LRe/k;->b(LRe/y1$a;LRe/n;)V

    .line 175
    .line 176
    .line 177
    :goto_4
    move-object v0, p2

    .line 178
    goto :goto_6

    .line 179
    :cond_a
    sget-object p2, LRe/y1$a;->zzc:LRe/y1$a;

    .line 180
    .line 181
    sget-object p3, LRe/n;->zzb:LRe/n;

    .line 182
    .line 183
    invoke-virtual {p4, p2, p3}, LRe/k;->b(LRe/y1$a;LRe/n;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0, p1, p2}, LRe/G0;->A(Ljava/lang/String;LRe/y1$a;)Z

    .line 187
    .line 188
    .line 189
    move-result p2

    .line 190
    if-eqz p2, :cond_b

    .line 191
    .line 192
    goto :goto_6

    .line 193
    :cond_b
    sget-object p2, LRe/A1;->zzc:LRe/A1;

    .line 194
    .line 195
    goto :goto_4

    .line 196
    :cond_c
    :goto_5
    sget-object p3, LRe/y1$a;->zzc:LRe/y1$a;

    .line 197
    .line 198
    iget v2, p2, LRe/y;->a:I

    .line 199
    .line 200
    invoke-virtual {p4, p3, v2}, LRe/k;->a(LRe/y1$a;I)V

    .line 201
    .line 202
    .line 203
    :goto_6
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p0, p1}, LRe/G0;->G(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0, p1}, LRe/G0;->y(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/q1;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    if-nez p2, :cond_d

    .line 214
    .line 215
    goto :goto_7

    .line 216
    :cond_d
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/q1;->z()Z

    .line 217
    .line 218
    .line 219
    move-result p3

    .line 220
    if-eqz p3, :cond_f

    .line 221
    .line 222
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/q1;->y()Z

    .line 223
    .line 224
    .line 225
    move-result p2

    .line 226
    if-eqz p2, :cond_e

    .line 227
    .line 228
    goto :goto_7

    .line 229
    :cond_e
    move v4, v5

    .line 230
    :cond_f
    :goto_7
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 234
    .line 235
    .line 236
    invoke-virtual {p0, p1}, LRe/G0;->G(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    new-instance p2, Ljava/util/TreeSet;

    .line 240
    .line 241
    invoke-direct {p2}, Ljava/util/TreeSet;-><init>()V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p0, p1}, LRe/G0;->y(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/q1;

    .line 245
    .line 246
    .line 247
    move-result-object p0

    .line 248
    if-nez p0, :cond_10

    .line 249
    .line 250
    goto :goto_9

    .line 251
    :cond_10
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/q1;->u()Lcom/google/android/gms/internal/measurement/C3;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    :goto_8
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 260
    .line 261
    .line 262
    move-result p1

    .line 263
    if-eqz p1, :cond_11

    .line 264
    .line 265
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    check-cast p1, Lcom/google/android/gms/internal/measurement/q1$f;

    .line 270
    .line 271
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/q1$f;->t()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    invoke-virtual {p2, p1}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    goto :goto_8

    .line 279
    :cond_11
    :goto_9
    sget-object p0, LRe/A1;->zzc:LRe/A1;

    .line 280
    .line 281
    if-eq v0, p0, :cond_14

    .line 282
    .line 283
    invoke-virtual {p2}, Ljava/util/TreeSet;->isEmpty()Z

    .line 284
    .line 285
    .line 286
    move-result p0

    .line 287
    if-eqz p0, :cond_12

    .line 288
    .line 289
    goto :goto_a

    .line 290
    :cond_12
    new-instance p0, LRe/y;

    .line 291
    .line 292
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 293
    .line 294
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 295
    .line 296
    .line 297
    move-result-object p3

    .line 298
    const-string p4, ""

    .line 299
    .line 300
    if-eqz v4, :cond_13

    .line 301
    .line 302
    invoke-static {p4, p2}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object p4

    .line 306
    :cond_13
    invoke-direct {p0, p1, v2, p3, p4}, LRe/y;-><init>(Ljava/lang/Boolean;ILjava/lang/Boolean;Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    return-object p0

    .line 310
    :cond_14
    :goto_a
    new-instance p0, LRe/y;

    .line 311
    .line 312
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 313
    .line 314
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 315
    .line 316
    .line 317
    move-result-object p2

    .line 318
    invoke-direct {p0, p1, v2, p2, v1}, LRe/y;-><init>(Ljava/lang/Boolean;ILjava/lang/Boolean;Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    return-object p0
.end method

.method public final e(LRe/k4;)LRe/P;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual {v0}, LRe/c4;->k()LRe/O0;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, LRe/O0;->g()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, LRe/c4;->j0()V

    .line 13
    .line 14
    .line 15
    invoke-static {v1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, v1, LRe/k4;->a:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {v2}, Lne/m;->e(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v3, v1, LRe/k4;->X:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-nez v4, :cond_0

    .line 30
    .line 31
    iget-object v4, v0, LRe/c4;->f0:Ljava/util/HashMap;

    .line 32
    .line 33
    new-instance v5, LRe/c4$a;

    .line 34
    .line 35
    invoke-direct {v5, v0, v3}, LRe/c4$a;-><init>(LRe/c4;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v4, v2, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    :cond_0
    iget-object v3, v0, LRe/c4;->c:LRe/o;

    .line 42
    .line 43
    invoke-static {v3}, LRe/c4;->t(LRe/Y3;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3, v2}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v0, v2}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    const/16 v5, 0x64

    .line 55
    .line 56
    iget-object v6, v1, LRe/k4;->W:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v5, v6}, LRe/y1;->c(ILjava/lang/String;)LRe/y1;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-virtual {v4, v5}, LRe/y1;->d(LRe/y1;)LRe/y1;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    sget-object v5, LRe/y1$a;->zza:LRe/y1$a;

    .line 67
    .line 68
    invoke-virtual {v4, v5}, LRe/y1;->i(LRe/y1$a;)Z

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    const-string v7, ""

    .line 73
    .line 74
    iget-boolean v8, v1, LRe/k4;->H:Z

    .line 75
    .line 76
    if-eqz v6, :cond_1

    .line 77
    .line 78
    iget-object v6, v0, LRe/c4;->j:LRe/t3;

    .line 79
    .line 80
    invoke-virtual {v6, v2, v8}, LRe/t3;->p(Ljava/lang/String;Z)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    goto :goto_0

    .line 85
    :cond_1
    move-object v6, v7

    .line 86
    :goto_0
    const/4 v9, 0x0

    .line 87
    const/4 v10, 0x1

    .line 88
    if-nez v3, :cond_4

    .line 89
    .line 90
    new-instance v3, LRe/P;

    .line 91
    .line 92
    iget-object v7, v0, LRe/c4;->x:LRe/R0;

    .line 93
    .line 94
    invoke-direct {v3, v7, v2}, LRe/P;-><init>(LRe/R0;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    sget-object v2, LRe/y1$a;->zzb:LRe/y1$a;

    .line 98
    .line 99
    invoke-virtual {v4, v2}, LRe/y1;->i(LRe/y1$a;)Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_2

    .line 104
    .line 105
    invoke-virtual {v0, v4}, LRe/c4;->m(LRe/y1;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v3, v2}, LRe/P;->q(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    :cond_2
    invoke-virtual {v4, v5}, LRe/y1;->i(LRe/y1$a;)Z

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-eqz v2, :cond_3

    .line 117
    .line 118
    invoke-virtual {v3, v6}, LRe/P;->G(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    :cond_3
    :goto_1
    move v4, v9

    .line 122
    goto/16 :goto_4

    .line 123
    .line 124
    :cond_4
    invoke-virtual {v4, v5}, LRe/y1;->i(LRe/y1$a;)Z

    .line 125
    .line 126
    .line 127
    move-result v11

    .line 128
    if-eqz v11, :cond_8

    .line 129
    .line 130
    if-eqz v6, :cond_8

    .line 131
    .line 132
    iget-object v11, v3, LRe/P;->a:LRe/R0;

    .line 133
    .line 134
    iget-object v12, v11, LRe/R0;->k:LRe/O0;

    .line 135
    .line 136
    invoke-static {v12}, LRe/R0;->h(LRe/x1;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v12}, LRe/O0;->g()V

    .line 140
    .line 141
    .line 142
    iget-object v12, v3, LRe/P;->e:Ljava/lang/String;

    .line 143
    .line 144
    invoke-virtual {v6, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v12

    .line 148
    if-nez v12, :cond_8

    .line 149
    .line 150
    iget-object v11, v11, LRe/R0;->k:LRe/O0;

    .line 151
    .line 152
    invoke-static {v11}, LRe/R0;->h(LRe/x1;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v11}, LRe/O0;->g()V

    .line 156
    .line 157
    .line 158
    iget-object v11, v3, LRe/P;->e:Ljava/lang/String;

    .line 159
    .line 160
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 161
    .line 162
    .line 163
    move-result v11

    .line 164
    invoke-virtual {v3, v6}, LRe/P;->G(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    if-eqz v8, :cond_7

    .line 168
    .line 169
    iget-object v6, v0, LRe/c4;->j:LRe/t3;

    .line 170
    .line 171
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v4, v5}, LRe/y1;->i(LRe/y1$a;)Z

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    if-eqz v5, :cond_5

    .line 179
    .line 180
    invoke-virtual {v6, v2}, LRe/t3;->q(Ljava/lang/String;)Landroid/util/Pair;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    goto :goto_2

    .line 185
    :cond_5
    new-instance v5, Landroid/util/Pair;

    .line 186
    .line 187
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 188
    .line 189
    invoke-direct {v5, v7, v6}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    :goto_2
    iget-object v5, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 193
    .line 194
    const-string v6, "00000000-0000-0000-0000-000000000000"

    .line 195
    .line 196
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v5

    .line 200
    if-nez v5, :cond_7

    .line 201
    .line 202
    if-nez v11, :cond_7

    .line 203
    .line 204
    sget-object v5, LRe/y1$a;->zzb:LRe/y1$a;

    .line 205
    .line 206
    invoke-virtual {v4, v5}, LRe/y1;->i(LRe/y1$a;)Z

    .line 207
    .line 208
    .line 209
    move-result v5

    .line 210
    if-eqz v5, :cond_6

    .line 211
    .line 212
    invoke-virtual {v0, v4}, LRe/c4;->m(LRe/y1;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v4

    .line 216
    invoke-virtual {v3, v4}, LRe/P;->q(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    move v4, v9

    .line 220
    goto :goto_3

    .line 221
    :cond_6
    move v4, v10

    .line 222
    :goto_3
    iget-object v5, v0, LRe/c4;->c:LRe/o;

    .line 223
    .line 224
    invoke-static {v5}, LRe/c4;->t(LRe/Y3;)V

    .line 225
    .line 226
    .line 227
    const-string v6, "_id"

    .line 228
    .line 229
    invoke-virtual {v5, v2, v6}, LRe/o;->j0(Ljava/lang/String;Ljava/lang/String;)LRe/l4;

    .line 230
    .line 231
    .line 232
    move-result-object v5

    .line 233
    if-eqz v5, :cond_9

    .line 234
    .line 235
    iget-object v5, v0, LRe/c4;->c:LRe/o;

    .line 236
    .line 237
    invoke-static {v5}, LRe/c4;->t(LRe/Y3;)V

    .line 238
    .line 239
    .line 240
    const-string v6, "_lair"

    .line 241
    .line 242
    invoke-virtual {v5, v2, v6}, LRe/o;->j0(Ljava/lang/String;Ljava/lang/String;)LRe/l4;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    if-nez v2, :cond_9

    .line 247
    .line 248
    invoke-virtual {v0}, LRe/c4;->b()Lse/a;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    .line 254
    .line 255
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 256
    .line 257
    .line 258
    move-result-wide v15

    .line 259
    new-instance v11, LRe/l4;

    .line 260
    .line 261
    const-wide/16 v5, 0x1

    .line 262
    .line 263
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 264
    .line 265
    .line 266
    move-result-object v17

    .line 267
    const-string v13, "auto"

    .line 268
    .line 269
    const-string v14, "_lair"

    .line 270
    .line 271
    iget-object v12, v1, LRe/k4;->a:Ljava/lang/String;

    .line 272
    .line 273
    invoke-direct/range {v11 .. v17}, LRe/l4;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Object;)V

    .line 274
    .line 275
    .line 276
    iget-object v2, v0, LRe/c4;->c:LRe/o;

    .line 277
    .line 278
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v2, v11}, LRe/o;->R(LRe/l4;)Z

    .line 282
    .line 283
    .line 284
    goto :goto_4

    .line 285
    :cond_7
    invoke-virtual {v3}, LRe/P;->g()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    if-eqz v2, :cond_3

    .line 294
    .line 295
    sget-object v2, LRe/y1$a;->zzb:LRe/y1$a;

    .line 296
    .line 297
    invoke-virtual {v4, v2}, LRe/y1;->i(LRe/y1$a;)Z

    .line 298
    .line 299
    .line 300
    move-result v2

    .line 301
    if-eqz v2, :cond_3

    .line 302
    .line 303
    invoke-virtual {v0, v4}, LRe/c4;->m(LRe/y1;)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    invoke-virtual {v3, v2}, LRe/P;->q(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    goto/16 :goto_1

    .line 311
    .line 312
    :cond_8
    invoke-virtual {v3}, LRe/P;->g()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 317
    .line 318
    .line 319
    move-result v2

    .line 320
    if-eqz v2, :cond_3

    .line 321
    .line 322
    sget-object v2, LRe/y1$a;->zzb:LRe/y1$a;

    .line 323
    .line 324
    invoke-virtual {v4, v2}, LRe/y1;->i(LRe/y1$a;)Z

    .line 325
    .line 326
    .line 327
    move-result v2

    .line 328
    if-eqz v2, :cond_3

    .line 329
    .line 330
    invoke-virtual {v0, v4}, LRe/c4;->m(LRe/y1;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v2

    .line 334
    invoke-virtual {v3, v2}, LRe/P;->q(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    goto/16 :goto_1

    .line 338
    .line 339
    :cond_9
    :goto_4
    iget-object v2, v1, LRe/k4;->b:Ljava/lang/String;

    .line 340
    .line 341
    invoke-virtual {v3, v2}, LRe/P;->C(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    iget-object v2, v1, LRe/k4;->M:Ljava/lang/String;

    .line 345
    .line 346
    invoke-virtual {v3, v2}, LRe/P;->b(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    iget-object v2, v1, LRe/k4;->l:Ljava/lang/String;

    .line 350
    .line 351
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 352
    .line 353
    .line 354
    move-result v5

    .line 355
    if-nez v5, :cond_a

    .line 356
    .line 357
    invoke-virtual {v3, v2}, LRe/P;->A(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    :cond_a
    iget-wide v5, v1, LRe/k4;->e:J

    .line 361
    .line 362
    const-wide/16 v11, 0x0

    .line 363
    .line 364
    cmp-long v2, v5, v11

    .line 365
    .line 366
    if-eqz v2, :cond_b

    .line 367
    .line 368
    invoke-virtual {v3, v5, v6}, LRe/P;->M(J)V

    .line 369
    .line 370
    .line 371
    :cond_b
    iget-object v2, v1, LRe/k4;->c:Ljava/lang/String;

    .line 372
    .line 373
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 374
    .line 375
    .line 376
    move-result v5

    .line 377
    if-nez v5, :cond_c

    .line 378
    .line 379
    invoke-virtual {v3, v2}, LRe/P;->x(Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    :cond_c
    iget-wide v5, v1, LRe/k4;->k:J

    .line 383
    .line 384
    invoke-virtual {v3, v5, v6}, LRe/P;->p(J)V

    .line 385
    .line 386
    .line 387
    iget-object v2, v1, LRe/k4;->d:Ljava/lang/String;

    .line 388
    .line 389
    if-eqz v2, :cond_d

    .line 390
    .line 391
    invoke-virtual {v3, v2}, LRe/P;->u(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    :cond_d
    iget-wide v5, v1, LRe/k4;->f:J

    .line 395
    .line 396
    invoke-virtual {v3, v5, v6}, LRe/P;->J(J)V

    .line 397
    .line 398
    .line 399
    iget-boolean v2, v1, LRe/k4;->h:Z

    .line 400
    .line 401
    invoke-virtual {v3, v2}, LRe/P;->r(Z)V

    .line 402
    .line 403
    .line 404
    iget-object v2, v1, LRe/k4;->g:Ljava/lang/String;

    .line 405
    .line 406
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 407
    .line 408
    .line 409
    move-result v5

    .line 410
    if-nez v5, :cond_e

    .line 411
    .line 412
    invoke-virtual {v3, v2}, LRe/P;->E(Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    :cond_e
    iget-object v2, v3, LRe/P;->a:LRe/R0;

    .line 416
    .line 417
    iget-object v5, v2, LRe/R0;->k:LRe/O0;

    .line 418
    .line 419
    invoke-static {v5}, LRe/R0;->h(LRe/x1;)V

    .line 420
    .line 421
    .line 422
    invoke-virtual {v5}, LRe/O0;->g()V

    .line 423
    .line 424
    .line 425
    iget-boolean v5, v3, LRe/P;->R:Z

    .line 426
    .line 427
    iget-boolean v6, v3, LRe/P;->p:Z

    .line 428
    .line 429
    if-eq v6, v8, :cond_f

    .line 430
    .line 431
    move v6, v10

    .line 432
    goto :goto_5

    .line 433
    :cond_f
    move v6, v9

    .line 434
    :goto_5
    or-int/2addr v5, v6

    .line 435
    iput-boolean v5, v3, LRe/P;->R:Z

    .line 436
    .line 437
    iput-boolean v8, v3, LRe/P;->p:Z

    .line 438
    .line 439
    iget-object v5, v2, LRe/R0;->k:LRe/O0;

    .line 440
    .line 441
    invoke-static {v5}, LRe/R0;->h(LRe/x1;)V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v5}, LRe/O0;->g()V

    .line 445
    .line 446
    .line 447
    iget-boolean v5, v3, LRe/P;->R:Z

    .line 448
    .line 449
    iget-object v6, v3, LRe/P;->r:Ljava/lang/Boolean;

    .line 450
    .line 451
    iget-object v7, v1, LRe/k4;->Q:Ljava/lang/Boolean;

    .line 452
    .line 453
    invoke-static {v6, v7}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 454
    .line 455
    .line 456
    move-result v6

    .line 457
    xor-int/2addr v6, v10

    .line 458
    or-int/2addr v5, v6

    .line 459
    iput-boolean v5, v3, LRe/P;->R:Z

    .line 460
    .line 461
    iput-object v7, v3, LRe/P;->r:Ljava/lang/Boolean;

    .line 462
    .line 463
    iget-wide v5, v1, LRe/k4;->T:J

    .line 464
    .line 465
    invoke-virtual {v3, v5, v6}, LRe/P;->K(J)V

    .line 466
    .line 467
    .line 468
    iget-object v5, v2, LRe/R0;->k:LRe/O0;

    .line 469
    .line 470
    invoke-static {v5}, LRe/R0;->h(LRe/x1;)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v5}, LRe/O0;->g()V

    .line 474
    .line 475
    .line 476
    iget-boolean v5, v3, LRe/P;->R:Z

    .line 477
    .line 478
    iget-object v6, v3, LRe/P;->u:Ljava/lang/String;

    .line 479
    .line 480
    iget-object v7, v1, LRe/k4;->Y:Ljava/lang/String;

    .line 481
    .line 482
    invoke-static {v6, v7}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 483
    .line 484
    .line 485
    move-result v6

    .line 486
    xor-int/2addr v6, v10

    .line 487
    or-int/2addr v5, v6

    .line 488
    iput-boolean v5, v3, LRe/P;->R:Z

    .line 489
    .line 490
    iput-object v7, v3, LRe/P;->u:Ljava/lang/String;

    .line 491
    .line 492
    sget-object v5, Lcom/google/android/gms/internal/measurement/U4;->b:Lcom/google/android/gms/internal/measurement/U4;

    .line 493
    .line 494
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/U4;->get()Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 498
    .line 499
    .line 500
    move-result-object v5

    .line 501
    sget-object v6, LRe/I;->J0:LRe/S;

    .line 502
    .line 503
    const/4 v7, 0x0

    .line 504
    invoke-virtual {v5, v7, v6}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 505
    .line 506
    .line 507
    move-result v5

    .line 508
    if-eqz v5, :cond_10

    .line 509
    .line 510
    iget-object v5, v1, LRe/k4;->U:Ljava/util/List;

    .line 511
    .line 512
    invoke-virtual {v3, v5}, LRe/P;->c(Ljava/util/List;)V

    .line 513
    .line 514
    .line 515
    goto :goto_6

    .line 516
    :cond_10
    sget-object v5, Lcom/google/android/gms/internal/measurement/U4;->b:Lcom/google/android/gms/internal/measurement/U4;

    .line 517
    .line 518
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/U4;->get()Ljava/lang/Object;

    .line 519
    .line 520
    .line 521
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 522
    .line 523
    .line 524
    move-result-object v5

    .line 525
    sget-object v6, LRe/I;->I0:LRe/S;

    .line 526
    .line 527
    invoke-virtual {v5, v7, v6}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 528
    .line 529
    .line 530
    move-result v5

    .line 531
    if-eqz v5, :cond_11

    .line 532
    .line 533
    invoke-virtual {v3, v7}, LRe/P;->c(Ljava/util/List;)V

    .line 534
    .line 535
    .line 536
    :cond_11
    :goto_6
    iget-object v5, v2, LRe/R0;->k:LRe/O0;

    .line 537
    .line 538
    invoke-static {v5}, LRe/R0;->h(LRe/x1;)V

    .line 539
    .line 540
    .line 541
    invoke-virtual {v5}, LRe/O0;->g()V

    .line 542
    .line 543
    .line 544
    iget-boolean v5, v3, LRe/P;->R:Z

    .line 545
    .line 546
    iget-boolean v6, v3, LRe/P;->v:Z

    .line 547
    .line 548
    iget-boolean v8, v1, LRe/k4;->Z:Z

    .line 549
    .line 550
    if-eq v6, v8, :cond_12

    .line 551
    .line 552
    move v6, v10

    .line 553
    goto :goto_7

    .line 554
    :cond_12
    move v6, v9

    .line 555
    :goto_7
    or-int/2addr v5, v6

    .line 556
    iput-boolean v5, v3, LRe/P;->R:Z

    .line 557
    .line 558
    iput-boolean v8, v3, LRe/P;->v:Z

    .line 559
    .line 560
    iget-object v5, v2, LRe/R0;->k:LRe/O0;

    .line 561
    .line 562
    invoke-static {v5}, LRe/R0;->h(LRe/x1;)V

    .line 563
    .line 564
    .line 565
    invoke-virtual {v5}, LRe/O0;->g()V

    .line 566
    .line 567
    .line 568
    iget-boolean v5, v3, LRe/P;->R:Z

    .line 569
    .line 570
    iget-object v6, v3, LRe/P;->D:Ljava/lang/String;

    .line 571
    .line 572
    iget-object v8, v1, LRe/k4;->f0:Ljava/lang/String;

    .line 573
    .line 574
    if-eq v6, v8, :cond_13

    .line 575
    .line 576
    move v6, v10

    .line 577
    goto :goto_8

    .line 578
    :cond_13
    move v6, v9

    .line 579
    :goto_8
    or-int/2addr v5, v6

    .line 580
    iput-boolean v5, v3, LRe/P;->R:Z

    .line 581
    .line 582
    iput-object v8, v3, LRe/P;->D:Ljava/lang/String;

    .line 583
    .line 584
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 585
    .line 586
    .line 587
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 588
    .line 589
    .line 590
    move-result-object v5

    .line 591
    sget-object v6, LRe/I;->U0:LRe/S;

    .line 592
    .line 593
    invoke-virtual {v5, v7, v6}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 594
    .line 595
    .line 596
    move-result v5

    .line 597
    if-eqz v5, :cond_15

    .line 598
    .line 599
    iget-object v5, v2, LRe/R0;->k:LRe/O0;

    .line 600
    .line 601
    invoke-static {v5}, LRe/R0;->h(LRe/x1;)V

    .line 602
    .line 603
    .line 604
    invoke-virtual {v5}, LRe/O0;->g()V

    .line 605
    .line 606
    .line 607
    iget-boolean v5, v3, LRe/P;->R:Z

    .line 608
    .line 609
    iget v6, v3, LRe/P;->y:I

    .line 610
    .line 611
    iget v8, v1, LRe/k4;->d0:I

    .line 612
    .line 613
    if-eq v6, v8, :cond_14

    .line 614
    .line 615
    move v6, v10

    .line 616
    goto :goto_9

    .line 617
    :cond_14
    move v6, v9

    .line 618
    :goto_9
    or-int/2addr v5, v6

    .line 619
    iput-boolean v5, v3, LRe/P;->R:Z

    .line 620
    .line 621
    iput v8, v3, LRe/P;->y:I

    .line 622
    .line 623
    :cond_15
    iget-wide v5, v1, LRe/k4;->a0:J

    .line 624
    .line 625
    invoke-virtual {v3, v5, v6}, LRe/P;->T(J)V

    .line 626
    .line 627
    .line 628
    iget-object v5, v2, LRe/R0;->k:LRe/O0;

    .line 629
    .line 630
    invoke-static {v5}, LRe/R0;->h(LRe/x1;)V

    .line 631
    .line 632
    .line 633
    invoke-virtual {v5}, LRe/O0;->g()V

    .line 634
    .line 635
    .line 636
    iget-boolean v5, v3, LRe/P;->R:Z

    .line 637
    .line 638
    iget-object v6, v3, LRe/P;->H:Ljava/lang/String;

    .line 639
    .line 640
    iget-object v8, v1, LRe/k4;->g0:Ljava/lang/String;

    .line 641
    .line 642
    if-eq v6, v8, :cond_16

    .line 643
    .line 644
    move v6, v10

    .line 645
    goto :goto_a

    .line 646
    :cond_16
    move v6, v9

    .line 647
    :goto_a
    or-int/2addr v5, v6

    .line 648
    iput-boolean v5, v3, LRe/P;->R:Z

    .line 649
    .line 650
    iput-object v8, v3, LRe/P;->H:Ljava/lang/String;

    .line 651
    .line 652
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 653
    .line 654
    .line 655
    move-result-object v5

    .line 656
    sget-object v6, LRe/I;->O0:LRe/S;

    .line 657
    .line 658
    invoke-virtual {v5, v7, v6}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 659
    .line 660
    .line 661
    move-result v5

    .line 662
    if-eqz v5, :cond_18

    .line 663
    .line 664
    iget-object v2, v2, LRe/R0;->k:LRe/O0;

    .line 665
    .line 666
    invoke-static {v2}, LRe/R0;->h(LRe/x1;)V

    .line 667
    .line 668
    .line 669
    invoke-virtual {v2}, LRe/O0;->g()V

    .line 670
    .line 671
    .line 672
    iget-boolean v2, v3, LRe/P;->R:Z

    .line 673
    .line 674
    iget v5, v3, LRe/P;->J:I

    .line 675
    .line 676
    iget v1, v1, LRe/k4;->i0:I

    .line 677
    .line 678
    if-eq v5, v1, :cond_17

    .line 679
    .line 680
    move v9, v10

    .line 681
    :cond_17
    or-int/2addr v2, v9

    .line 682
    iput-boolean v2, v3, LRe/P;->R:Z

    .line 683
    .line 684
    iput v1, v3, LRe/P;->J:I

    .line 685
    .line 686
    :cond_18
    invoke-virtual {v3}, LRe/P;->m()Z

    .line 687
    .line 688
    .line 689
    move-result v1

    .line 690
    if-nez v1, :cond_1a

    .line 691
    .line 692
    if-eqz v4, :cond_19

    .line 693
    .line 694
    goto :goto_b

    .line 695
    :cond_19
    return-object v3

    .line 696
    :cond_1a
    :goto_b
    iget-object v0, v0, LRe/c4;->c:LRe/o;

    .line 697
    .line 698
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 699
    .line 700
    .line 701
    invoke-virtual {v0, v3, v4}, LRe/o;->D(LRe/P;Z)V

    .line 702
    .line 703
    .line 704
    return-object v3
.end method

.method public final e0()LRe/G0;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/c4;->a:LRe/G0;

    .line 2
    .line 3
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final f()LRe/e;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/c4;->x:LRe/R0;

    .line 2
    .line 3
    iget-object p0, p0, LRe/R0;->f:LRe/e;

    .line 4
    .line 5
    return-object p0
.end method

.method public final g0()LRe/j4;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/c4;->g:LRe/j4;

    .line 2
    .line 3
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final h(LRe/G;Ljava/lang/String;)Landroid/os/Bundle;
    .locals 4

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, LRe/G;->b:LRe/F;

    .line 7
    .line 8
    iget-object p1, p1, LRe/F;->a:Landroid/os/Bundle;

    .line 9
    .line 10
    const-string v1, "_sid"

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 20
    .line 21
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 22
    .line 23
    .line 24
    const-string p1, "_sno"

    .line 25
    .line 26
    invoke-virtual {p0, p2, p1}, LRe/o;->j0(Ljava/lang/String;Ljava/lang/String;)LRe/l4;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    iget-object p0, p0, LRe/l4;->e:Ljava/lang/Object;

    .line 33
    .line 34
    instance-of p2, p0, Ljava/lang/Long;

    .line 35
    .line 36
    if-eqz p2, :cond_0

    .line 37
    .line 38
    check-cast p0, Ljava/lang/Long;

    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 41
    .line 42
    .line 43
    move-result-wide v1

    .line 44
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-object v0
.end method

.method public final h0()LRe/o4;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/c4;->x:LRe/R0;

    .line 2
    .line 3
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->x:LRe/o4;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->g(LRe/u1;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final i(Ljava/lang/String;)Landroid/os/Bundle;
    .locals 11

    .line 1
    invoke-static {p0}, LF9/k;->f(LRe/c4;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LRe/c4;->a:LRe/G0;

    .line 5
    .line 6
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p1}, LRe/G0;->y(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/q1;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return-object v1

    .line 17
    :cond_0
    new-instance v0, Landroid/os/Bundle;

    .line 18
    .line 19
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    new-instance v3, Landroid/os/Bundle;

    .line 27
    .line 28
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 29
    .line 30
    .line 31
    iget-object v4, v2, LRe/y1;->a:Ljava/util/EnumMap;

    .line 32
    .line 33
    invoke-virtual {v4}, Ljava/util/EnumMap;->entrySet()Ljava/util/Set;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    :cond_1
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    const/4 v6, 0x3

    .line 46
    const/4 v7, 0x2

    .line 47
    const-string v8, "denied"

    .line 48
    .line 49
    const-string v9, "granted"

    .line 50
    .line 51
    if-eqz v5, :cond_4

    .line 52
    .line 53
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    check-cast v5, Ljava/util/Map$Entry;

    .line 58
    .line 59
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v10

    .line 63
    check-cast v10, LRe/A1;

    .line 64
    .line 65
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 66
    .line 67
    .line 68
    move-result v10

    .line 69
    if-eq v10, v7, :cond_3

    .line 70
    .line 71
    if-eq v10, v6, :cond_2

    .line 72
    .line 73
    move-object v8, v1

    .line 74
    goto :goto_1

    .line 75
    :cond_2
    move-object v8, v9

    .line 76
    :cond_3
    :goto_1
    if-eqz v8, :cond_1

    .line 77
    .line 78
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    check-cast v5, LRe/y1$a;

    .line 83
    .line 84
    iget-object v5, v5, LRe/y1$a;->zze:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v3, v5, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_4
    invoke-virtual {v0, v3}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, p1}, LRe/c4;->W(Ljava/lang/String;)LRe/y;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    new-instance v4, LRe/k;

    .line 98
    .line 99
    invoke-direct {v4}, LRe/k;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, p1, v3, v2, v4}, LRe/c4;->d(Ljava/lang/String;LRe/y;LRe/y1;LRe/k;)LRe/y;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    new-instance v3, Landroid/os/Bundle;

    .line 107
    .line 108
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 109
    .line 110
    .line 111
    iget-object v4, v2, LRe/y;->e:Ljava/util/EnumMap;

    .line 112
    .line 113
    invoke-virtual {v4}, Ljava/util/EnumMap;->entrySet()Ljava/util/Set;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    :cond_5
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    if-eqz v5, :cond_8

    .line 126
    .line 127
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    check-cast v5, Ljava/util/Map$Entry;

    .line 132
    .line 133
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v10

    .line 137
    check-cast v10, LRe/A1;

    .line 138
    .line 139
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 140
    .line 141
    .line 142
    move-result v10

    .line 143
    if-eq v10, v7, :cond_7

    .line 144
    .line 145
    if-eq v10, v6, :cond_6

    .line 146
    .line 147
    move-object v10, v1

    .line 148
    goto :goto_3

    .line 149
    :cond_6
    move-object v10, v9

    .line 150
    goto :goto_3

    .line 151
    :cond_7
    move-object v10, v8

    .line 152
    :goto_3
    if-eqz v10, :cond_5

    .line 153
    .line 154
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    check-cast v5, LRe/y1$a;

    .line 159
    .line 160
    iget-object v5, v5, LRe/y1$a;->zze:Ljava/lang/String;

    .line 161
    .line 162
    invoke-virtual {v3, v5, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_8
    iget-object v1, v2, LRe/y;->c:Ljava/lang/Boolean;

    .line 167
    .line 168
    if-eqz v1, :cond_9

    .line 169
    .line 170
    const-string v4, "is_dma_region"

    .line 171
    .line 172
    invoke-virtual {v1}, Ljava/lang/Boolean;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {v3, v4, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    :cond_9
    iget-object v1, v2, LRe/y;->d:Ljava/lang/String;

    .line 180
    .line 181
    if-eqz v1, :cond_a

    .line 182
    .line 183
    const-string v2, "cps_display_str"

    .line 184
    .line 185
    invoke-virtual {v3, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    :cond_a
    invoke-virtual {v0, v3}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 189
    .line 190
    .line 191
    iget-object v1, p0, LRe/c4;->c:LRe/o;

    .line 192
    .line 193
    invoke-static {v1}, LRe/c4;->t(LRe/Y3;)V

    .line 194
    .line 195
    .line 196
    const-string v2, "_npa"

    .line 197
    .line 198
    invoke-virtual {v1, p1, v2}, LRe/o;->j0(Ljava/lang/String;Ljava/lang/String;)LRe/l4;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    if-eqz v1, :cond_b

    .line 203
    .line 204
    const-wide/16 p0, 0x1

    .line 205
    .line 206
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    iget-object p1, v1, LRe/l4;->e:Ljava/lang/Object;

    .line 211
    .line 212
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result p0

    .line 216
    goto :goto_4

    .line 217
    :cond_b
    new-instance v1, LRe/k;

    .line 218
    .line 219
    invoke-direct {v1}, LRe/k;-><init>()V

    .line 220
    .line 221
    .line 222
    invoke-virtual {p0, p1, v1}, LRe/c4;->c(Ljava/lang/String;LRe/k;)I

    .line 223
    .line 224
    .line 225
    move-result p0

    .line 226
    :goto_4
    const/4 p1, 0x1

    .line 227
    if-ne p0, p1, :cond_c

    .line 228
    .line 229
    goto :goto_5

    .line 230
    :cond_c
    move-object v8, v9

    .line 231
    :goto_5
    const-string p0, "ad_personalization"

    .line 232
    .line 233
    invoke-virtual {v0, p0, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    return-object v0
.end method

.method public final i0()V
    .locals 10

    .line 1
    invoke-static {p0}, LF9/k;->f(LRe/c4;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, LRe/c4;->H:Z

    .line 5
    .line 6
    if-nez v0, :cond_a

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, LRe/c4;->H:Z

    .line 10
    .line 11
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, LRe/O0;->g()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LRe/c4;->Y:Ljava/nio/channels/FileLock;

    .line 19
    .line 20
    iget-object v2, p0, LRe/c4;->x:LRe/R0;

    .line 21
    .line 22
    const-string v3, "Storage concurrent access okay"

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/nio/channels/FileLock;->isValid()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 37
    .line 38
    invoke-virtual {v1, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-object v1, v2, LRe/R0;->a:Landroid/content/Context;

    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    new-instance v4, Ljava/io/File;

    .line 49
    .line 50
    sget v5, Lcom/google/android/gms/internal/measurement/c0;->a:I

    .line 51
    .line 52
    new-instance v5, Ljava/io/File;

    .line 53
    .line 54
    const-string v6, "google_app_measurement.db"

    .line 55
    .line 56
    invoke-direct {v5, v1, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-direct {v4, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :try_start_0
    new-instance v1, Ljava/io/RandomAccessFile;

    .line 67
    .line 68
    const-string v5, "rw"

    .line 69
    .line 70
    invoke-direct {v1, v4, v5}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/io/RandomAccessFile;->getChannel()Ljava/nio/channels/FileChannel;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    iput-object v1, p0, LRe/c4;->Z:Ljava/nio/channels/FileChannel;

    .line 78
    .line 79
    invoke-virtual {v1}, Ljava/nio/channels/FileChannel;->tryLock()Ljava/nio/channels/FileLock;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    iput-object v1, p0, LRe/c4;->Y:Ljava/nio/channels/FileLock;

    .line 84
    .line 85
    if-eqz v1, :cond_9

    .line 86
    .line 87
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 92
    .line 93
    invoke-virtual {v1, v3}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/nio/channels/OverlappingFileLockException; {:try_start_0 .. :try_end_0} :catch_2

    .line 94
    .line 95
    .line 96
    :goto_0
    iget-object v1, p0, LRe/c4;->Z:Ljava/nio/channels/FileChannel;

    .line 97
    .line 98
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-virtual {v3}, LRe/O0;->g()V

    .line 103
    .line 104
    .line 105
    const-string v3, "Bad channel to read from"

    .line 106
    .line 107
    const-wide/16 v4, 0x0

    .line 108
    .line 109
    const/4 v6, 0x4

    .line 110
    const/4 v7, 0x0

    .line 111
    if-eqz v1, :cond_3

    .line 112
    .line 113
    invoke-virtual {v1}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->isOpen()Z

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    if-nez v8, :cond_1

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_1
    invoke-static {v6}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    :try_start_1
    invoke-virtual {v1, v4, v5}, Ljava/nio/channels/FileChannel;->position(J)Ljava/nio/channels/FileChannel;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1, v8}, Ljava/nio/channels/FileChannel;->read(Ljava/nio/ByteBuffer;)I

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-eq v1, v6, :cond_2

    .line 132
    .line 133
    const/4 v8, -0x1

    .line 134
    if-eq v1, v8, :cond_4

    .line 135
    .line 136
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    iget-object v8, v8, LRe/m0;->j:LRe/o0;

    .line 141
    .line 142
    const-string v9, "Unexpected data length. Bytes read"

    .line 143
    .line 144
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-virtual {v8, v1, v9}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    goto :goto_3

    .line 152
    :catch_0
    move-exception v1

    .line 153
    goto :goto_1

    .line 154
    :cond_2
    invoke-virtual {v8}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v8}, Ljava/nio/ByteBuffer;->getInt()I

    .line 158
    .line 159
    .line 160
    move-result v7
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 161
    goto :goto_3

    .line 162
    :goto_1
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 163
    .line 164
    .line 165
    move-result-object v8

    .line 166
    const-string v9, "Failed to read from channel"

    .line 167
    .line 168
    iget-object v8, v8, LRe/m0;->f:LRe/o0;

    .line 169
    .line 170
    invoke-virtual {v8, v1, v9}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    goto :goto_3

    .line 174
    :cond_3
    :goto_2
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 179
    .line 180
    invoke-virtual {v1, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    :cond_4
    :goto_3
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual {v1}, LRe/j0;->n()V

    .line 188
    .line 189
    .line 190
    iget v1, v1, LRe/b0;->e:I

    .line 191
    .line 192
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    invoke-virtual {v2}, LRe/O0;->g()V

    .line 197
    .line 198
    .line 199
    if-le v7, v1, :cond_5

    .line 200
    .line 201
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 214
    .line 215
    const-string v2, "Panic: can\'t downgrade version. Previous, current version"

    .line 216
    .line 217
    invoke-virtual {p0, v2, v0, v1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    goto/16 :goto_b

    .line 221
    .line 222
    :cond_5
    if-ge v7, v1, :cond_a

    .line 223
    .line 224
    iget-object v2, p0, LRe/c4;->Z:Ljava/nio/channels/FileChannel;

    .line 225
    .line 226
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 227
    .line 228
    .line 229
    move-result-object v8

    .line 230
    invoke-virtual {v8}, LRe/O0;->g()V

    .line 231
    .line 232
    .line 233
    if-eqz v2, :cond_8

    .line 234
    .line 235
    invoke-virtual {v2}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->isOpen()Z

    .line 236
    .line 237
    .line 238
    move-result v8

    .line 239
    if-nez v8, :cond_6

    .line 240
    .line 241
    goto :goto_6

    .line 242
    :cond_6
    invoke-static {v6}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    invoke-virtual {v3, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 247
    .line 248
    .line 249
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 250
    .line 251
    .line 252
    :try_start_2
    invoke-virtual {v2, v4, v5}, Ljava/nio/channels/FileChannel;->truncate(J)Ljava/nio/channels/FileChannel;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v2, v3}, Ljava/nio/channels/FileChannel;->write(Ljava/nio/ByteBuffer;)I

    .line 256
    .line 257
    .line 258
    invoke-virtual {v2, v0}, Ljava/nio/channels/FileChannel;->force(Z)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v2}, Ljava/nio/channels/FileChannel;->size()J

    .line 262
    .line 263
    .line 264
    move-result-wide v3

    .line 265
    const-wide/16 v5, 0x4

    .line 266
    .line 267
    cmp-long v0, v3, v5

    .line 268
    .line 269
    if-eqz v0, :cond_7

    .line 270
    .line 271
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 276
    .line 277
    const-string v3, "Error writing to channel. Bytes written"

    .line 278
    .line 279
    invoke-virtual {v2}, Ljava/nio/channels/FileChannel;->size()J

    .line 280
    .line 281
    .line 282
    move-result-wide v4

    .line 283
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    invoke-virtual {v0, v2, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 288
    .line 289
    .line 290
    goto :goto_4

    .line 291
    :catch_1
    move-exception v0

    .line 292
    goto :goto_5

    .line 293
    :cond_7
    :goto_4
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 294
    .line 295
    .line 296
    move-result-object p0

    .line 297
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 306
    .line 307
    const-string v2, "Storage version upgraded. Previous, current version"

    .line 308
    .line 309
    invoke-virtual {p0, v2, v0, v1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    goto :goto_b

    .line 313
    :goto_5
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 314
    .line 315
    .line 316
    move-result-object v2

    .line 317
    const-string v3, "Failed to write to channel"

    .line 318
    .line 319
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 320
    .line 321
    invoke-virtual {v2, v0, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    goto :goto_7

    .line 325
    :cond_8
    :goto_6
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 330
    .line 331
    invoke-virtual {v0, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    :goto_7
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 335
    .line 336
    .line 337
    move-result-object p0

    .line 338
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 347
    .line 348
    const-string v2, "Storage version upgrade failed. Previous, current version"

    .line 349
    .line 350
    invoke-virtual {p0, v2, v0, v1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    goto :goto_b

    .line 354
    :catch_2
    move-exception v0

    .line 355
    goto :goto_8

    .line 356
    :catch_3
    move-exception v0

    .line 357
    goto :goto_9

    .line 358
    :catch_4
    move-exception v0

    .line 359
    goto :goto_a

    .line 360
    :cond_9
    :try_start_3
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 365
    .line 366
    const-string v1, "Storage concurrent data access panic"

    .line 367
    .line 368
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/io/FileNotFoundException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/nio/channels/OverlappingFileLockException; {:try_start_3 .. :try_end_3} :catch_2

    .line 369
    .line 370
    .line 371
    goto :goto_b

    .line 372
    :goto_8
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 373
    .line 374
    .line 375
    move-result-object p0

    .line 376
    const-string v1, "Storage lock already acquired"

    .line 377
    .line 378
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 379
    .line 380
    invoke-virtual {p0, v0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    goto :goto_b

    .line 384
    :goto_9
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 385
    .line 386
    .line 387
    move-result-object p0

    .line 388
    const-string v1, "Failed to access storage lock file"

    .line 389
    .line 390
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 391
    .line 392
    invoke-virtual {p0, v0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    goto :goto_b

    .line 396
    :goto_a
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 397
    .line 398
    .line 399
    move-result-object p0

    .line 400
    const-string v1, "Failed to acquire storage lock"

    .line 401
    .line 402
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 403
    .line 404
    invoke-virtual {p0, v0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 405
    .line 406
    .line 407
    :cond_a
    :goto_b
    return-void
.end method

.method public final j()LRe/m0;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/c4;->x:LRe/R0;

    .line 2
    .line 3
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->j:LRe/m0;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final j0()V
    .locals 1

    .line 1
    iget-object p0, p0, LRe/c4;->y:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string v0, "UploadController is not initialized"

    .line 13
    .line 14
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method public final k()LRe/O0;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/c4;->x:LRe/R0;

    .line 2
    .line 3
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRe/R0;->k:LRe/O0;

    .line 7
    .line 8
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final k0()V
    .locals 11

    .line 1
    invoke-static {p0}, LF9/k;->f(LRe/c4;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LRe/c4;->X:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :try_start_0
    iget-object v1, p0, LRe/c4;->x:LRe/R0;

    .line 9
    .line 10
    invoke-virtual {v1}, LRe/R0;->s()LRe/K2;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v1, v1, LRe/K2;->e:Ljava/lang/Boolean;

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v1, v1, LRe/m0;->j:LRe/o0;

    .line 23
    .line 24
    const-string v2, "Upload data called on the client side before use of service was decided"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    iput-boolean v0, p0, LRe/c4;->X:Z

    .line 30
    .line 31
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catchall_0
    move-exception v1

    .line 36
    goto/16 :goto_5

    .line 37
    .line 38
    :cond_0
    :try_start_1
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 49
    .line 50
    const-string v2, "Upload called in the client side when service should be used"

    .line 51
    .line 52
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    .line 54
    .line 55
    iput-boolean v0, p0, LRe/c4;->X:Z

    .line 56
    .line 57
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    :try_start_2
    iget-wide v1, p0, LRe/c4;->L:J

    .line 62
    .line 63
    const-wide/16 v3, 0x0

    .line 64
    .line 65
    cmp-long v1, v1, v3

    .line 66
    .line 67
    if-lez v1, :cond_2

    .line 68
    .line 69
    invoke-virtual {p0}, LRe/c4;->K()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 70
    .line 71
    .line 72
    iput-boolean v0, p0, LRe/c4;->X:Z

    .line 73
    .line 74
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_2
    :try_start_3
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v1}, LRe/O0;->g()V

    .line 83
    .line 84
    .line 85
    iget-object v1, p0, LRe/c4;->a0:Ljava/util/ArrayList;

    .line 86
    .line 87
    if-eqz v1, :cond_3

    .line 88
    .line 89
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 94
    .line 95
    const-string v2, "Uploading requested multiple times"

    .line 96
    .line 97
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 98
    .line 99
    .line 100
    iput-boolean v0, p0, LRe/c4;->X:Z

    .line 101
    .line 102
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_3
    :try_start_4
    iget-object v1, p0, LRe/c4;->b:LRe/p0;

    .line 107
    .line 108
    invoke-static {v1}, LRe/c4;->t(LRe/Y3;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1}, LRe/p0;->r()Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-nez v1, :cond_4

    .line 116
    .line 117
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 122
    .line 123
    const-string v2, "Network not connected, ignoring upload request"

    .line 124
    .line 125
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0}, LRe/c4;->K()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 129
    .line 130
    .line 131
    iput-boolean v0, p0, LRe/c4;->X:Z

    .line 132
    .line 133
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_4
    :try_start_5
    invoke-virtual {p0}, LRe/c4;->b()Lse/a;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 145
    .line 146
    .line 147
    move-result-wide v1

    .line 148
    invoke-virtual {p0}, LRe/c4;->Y()LRe/j;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    sget-object v6, LRe/I;->g0:LRe/S;

    .line 153
    .line 154
    const/4 v7, 0x0

    .line 155
    invoke-virtual {v5, v7, v6}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    invoke-virtual {p0}, LRe/c4;->Y()LRe/j;

    .line 160
    .line 161
    .line 162
    sget-object v6, LRe/I;->e:LRe/S;

    .line 163
    .line 164
    invoke-virtual {v6, v7}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v6

    .line 168
    check-cast v6, Ljava/lang/Long;

    .line 169
    .line 170
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 171
    .line 172
    .line 173
    move-result-wide v8

    .line 174
    sub-long v8, v1, v8

    .line 175
    .line 176
    move v6, v0

    .line 177
    :goto_0
    if-ge v6, v5, :cond_5

    .line 178
    .line 179
    invoke-virtual {p0, v8, v9, v7}, LRe/c4;->R(JLjava/lang/String;)Z

    .line 180
    .line 181
    .line 182
    move-result v10

    .line 183
    if-eqz v10, :cond_5

    .line 184
    .line 185
    add-int/lit8 v6, v6, 0x1

    .line 186
    .line 187
    goto :goto_0

    .line 188
    :cond_5
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 189
    .line 190
    .line 191
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    invoke-virtual {v5}, LRe/O0;->g()V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0}, LRe/c4;->J()V

    .line 199
    .line 200
    .line 201
    iget-object v5, p0, LRe/c4;->j:LRe/t3;

    .line 202
    .line 203
    iget-object v5, v5, LRe/t3;->h:LRe/y0;

    .line 204
    .line 205
    invoke-virtual {v5}, LRe/y0;->a()J

    .line 206
    .line 207
    .line 208
    move-result-wide v5

    .line 209
    cmp-long v3, v5, v3

    .line 210
    .line 211
    if-eqz v3, :cond_6

    .line 212
    .line 213
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    iget-object v3, v3, LRe/m0;->y:LRe/o0;

    .line 218
    .line 219
    const-string v4, "Uploading events. Elapsed time since last upload attempt (ms)"

    .line 220
    .line 221
    sub-long v5, v1, v5

    .line 222
    .line 223
    invoke-static {v5, v6}, Ljava/lang/Math;->abs(J)J

    .line 224
    .line 225
    .line 226
    move-result-wide v5

    .line 227
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    invoke-virtual {v3, v5, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    :cond_6
    iget-object v3, p0, LRe/c4;->c:LRe/o;

    .line 235
    .line 236
    invoke-static {v3}, LRe/c4;->t(LRe/Y3;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v3}, LRe/o;->q()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 244
    .line 245
    .line 246
    move-result v4

    .line 247
    const-wide/16 v5, -0x1

    .line 248
    .line 249
    if-nez v4, :cond_b

    .line 250
    .line 251
    iget-wide v8, p0, LRe/c4;->c0:J

    .line 252
    .line 253
    cmp-long v4, v8, v5

    .line 254
    .line 255
    if-nez v4, :cond_a

    .line 256
    .line 257
    iget-object v4, p0, LRe/c4;->c:LRe/o;

    .line 258
    .line 259
    invoke-static {v4}, LRe/c4;->t(LRe/Y3;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 260
    .line 261
    .line 262
    :try_start_6
    invoke-virtual {v4}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 263
    .line 264
    .line 265
    move-result-object v8

    .line 266
    const-string v9, "select rowid from raw_events order by rowid desc limit 1;"

    .line 267
    .line 268
    invoke-virtual {v8, v9, v7}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 269
    .line 270
    .line 271
    move-result-object v7

    .line 272
    invoke-interface {v7}, Landroid/database/Cursor;->moveToFirst()Z

    .line 273
    .line 274
    .line 275
    move-result v8
    :try_end_6
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 276
    if-nez v8, :cond_7

    .line 277
    .line 278
    :try_start_7
    invoke-interface {v7}, Landroid/database/Cursor;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 279
    .line 280
    .line 281
    goto :goto_1

    .line 282
    :cond_7
    :try_start_8
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 283
    .line 284
    .line 285
    move-result-wide v5
    :try_end_8
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 286
    :try_start_9
    invoke-interface {v7}, Landroid/database/Cursor;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 287
    .line 288
    .line 289
    goto :goto_1

    .line 290
    :catchall_1
    move-exception v1

    .line 291
    goto :goto_2

    .line 292
    :catch_0
    move-exception v8

    .line 293
    :try_start_a
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 294
    .line 295
    .line 296
    move-result-object v4

    .line 297
    iget-object v4, v4, LRe/m0;->f:LRe/o0;

    .line 298
    .line 299
    const-string v9, "Error querying raw events"

    .line 300
    .line 301
    invoke-virtual {v4, v8, v9}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 302
    .line 303
    .line 304
    if-eqz v7, :cond_8

    .line 305
    .line 306
    :try_start_b
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 307
    .line 308
    .line 309
    :cond_8
    :goto_1
    iput-wide v5, p0, LRe/c4;->c0:J

    .line 310
    .line 311
    goto :goto_3

    .line 312
    :goto_2
    if-eqz v7, :cond_9

    .line 313
    .line 314
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 315
    .line 316
    .line 317
    :cond_9
    throw v1

    .line 318
    :cond_a
    :goto_3
    invoke-virtual {p0, v1, v2, v3}, LRe/c4;->E(JLjava/lang/String;)V

    .line 319
    .line 320
    .line 321
    goto :goto_4

    .line 322
    :cond_b
    iput-wide v5, p0, LRe/c4;->c0:J

    .line 323
    .line 324
    iget-object v3, p0, LRe/c4;->c:LRe/o;

    .line 325
    .line 326
    invoke-static {v3}, LRe/c4;->t(LRe/Y3;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {p0}, LRe/c4;->Y()LRe/j;

    .line 330
    .line 331
    .line 332
    sget-object v4, LRe/I;->e:LRe/S;

    .line 333
    .line 334
    invoke-virtual {v4, v7}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v4

    .line 338
    check-cast v4, Ljava/lang/Long;

    .line 339
    .line 340
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 341
    .line 342
    .line 343
    move-result-wide v4

    .line 344
    sub-long/2addr v1, v4

    .line 345
    invoke-virtual {v3, v1, v2}, LRe/o;->Y(J)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v1

    .line 349
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 350
    .line 351
    .line 352
    move-result v2

    .line 353
    if-nez v2, :cond_c

    .line 354
    .line 355
    iget-object v2, p0, LRe/c4;->c:LRe/o;

    .line 356
    .line 357
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v2, v1}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 361
    .line 362
    .line 363
    move-result-object v1

    .line 364
    if-eqz v1, :cond_c

    .line 365
    .line 366
    invoke-virtual {p0, v1}, LRe/c4;->P(LRe/P;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 367
    .line 368
    .line 369
    :cond_c
    :goto_4
    iput-boolean v0, p0, LRe/c4;->X:Z

    .line 370
    .line 371
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 372
    .line 373
    .line 374
    return-void

    .line 375
    :goto_5
    iput-boolean v0, p0, LRe/c4;->X:Z

    .line 376
    .line 377
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 378
    .line 379
    .line 380
    throw v1
.end method

.method public final l(LRe/P;)Ljava/lang/Boolean;
    .locals 4

    .line 1
    :try_start_0
    invoke-virtual {p1}, LRe/P;->y()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    const-wide/32 v2, -0x80000000

    .line 6
    .line 7
    .line 8
    cmp-long v0, v0, v2

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iget-object p0, p0, LRe/c4;->x:LRe/R0;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    :try_start_1
    iget-object p0, p0, LRe/R0;->a:Landroid/content/Context;

    .line 16
    .line 17
    invoke-static {p0}, Lue/c;->a(Landroid/content/Context;)Lue/b;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p1}, LRe/P;->f()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0, v1, v0}, Lue/b;->b(ILjava/lang/String;)Landroid/content/pm/PackageInfo;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    iget p0, p0, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 30
    .line 31
    invoke-virtual {p1}, LRe/P;->y()J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    int-to-long p0, p0

    .line 36
    cmp-long p0, v0, p0

    .line 37
    .line 38
    if-nez p0, :cond_1

    .line 39
    .line 40
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_0
    iget-object p0, p0, LRe/R0;->a:Landroid/content/Context;

    .line 44
    .line 45
    invoke-static {p0}, Lue/c;->a(Landroid/content/Context;)Lue/b;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {p1}, LRe/P;->f()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p0, v1, v0}, Lue/b;->b(ILjava/lang/String;)Landroid/content/pm/PackageInfo;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    iget-object p0, p0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {p1}, LRe/P;->h()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-eqz p1, :cond_1

    .line 64
    .line 65
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-eqz p0, :cond_1

    .line 70
    .line 71
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    .line 72
    .line 73
    return-object p0

    .line 74
    :cond_1
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 75
    .line 76
    return-object p0

    .line 77
    :catch_0
    const/4 p0, 0x0

    .line 78
    return-object p0
.end method

.method public final l0()J
    .locals 7

    .line 1
    invoke-virtual {p0}, LRe/c4;->b()Lse/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    iget-object p0, p0, LRe/c4;->j:LRe/t3;

    .line 13
    .line 14
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 18
    .line 19
    .line 20
    iget-object v2, p0, LRe/t3;->k:LRe/y0;

    .line 21
    .line 22
    invoke-virtual {v2}, LRe/y0;->a()J

    .line 23
    .line 24
    .line 25
    move-result-wide v3

    .line 26
    const-wide/16 v5, 0x0

    .line 27
    .line 28
    cmp-long v5, v3, v5

    .line 29
    .line 30
    if-nez v5, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p0}, LRe/o4;->v0()Ljava/security/SecureRandom;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const v3, 0x5265c00

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v3}, Ljava/util/Random;->nextInt(I)I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    int-to-long v3, p0

    .line 48
    const-wide/16 v5, 0x1

    .line 49
    .line 50
    add-long/2addr v3, v5

    .line 51
    invoke-virtual {v2, v3, v4}, LRe/y0;->b(J)V

    .line 52
    .line 53
    .line 54
    :cond_0
    add-long/2addr v0, v3

    .line 55
    const-wide/16 v2, 0x3e8

    .line 56
    .line 57
    div-long/2addr v0, v2

    .line 58
    const-wide/16 v2, 0x3c

    .line 59
    .line 60
    div-long/2addr v0, v2

    .line 61
    div-long/2addr v0, v2

    .line 62
    const-wide/16 v2, 0x18

    .line 63
    .line 64
    div-long/2addr v0, v2

    .line 65
    return-wide v0
.end method

.method public final m(LRe/y1;)Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, LRe/y1$a;->zzb:LRe/y1$a;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, LRe/y1;->i(LRe/y1$a;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/16 p1, 0x10

    .line 10
    .line 11
    new-array p1, p1, [B

    .line 12
    .line 13
    invoke-virtual {p0}, LRe/c4;->h0()LRe/o4;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, LRe/o4;->v0()Ljava/security/SecureRandom;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0, p1}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 25
    .line 26
    new-instance v0, Ljava/math/BigInteger;

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    invoke-direct {v0, v1, p1}, Ljava/math/BigInteger;-><init>(I[B)V

    .line 30
    .line 31
    .line 32
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const-string v0, "%032x"

    .line 37
    .line 38
    invoke-static {p0, v0, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_0
    const/4 p0, 0x0

    .line 44
    return-object p0
.end method

.method public final o(LRe/k4;Landroid/os/Bundle;)Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRe/k4;",
            "Landroid/os/Bundle;",
            ")",
            "Ljava/util/List<",
            "LRe/O3;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LRe/c4;->Y()LRe/j;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p1, LRe/k4;->a:Ljava/lang/String;

    .line 16
    .line 17
    sget-object v2, LRe/I;->U0:LRe/S;

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_8

    .line 24
    .line 25
    iget-object p1, p1, LRe/k4;->a:Ljava/lang/String;

    .line 26
    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto/16 :goto_7

    .line 30
    .line 31
    :cond_0
    const/4 v1, 0x0

    .line 32
    if-eqz p2, :cond_3

    .line 33
    .line 34
    const-string v0, "uriSources"

    .line 35
    .line 36
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    const-string v0, "uriTimestamps"

    .line 41
    .line 42
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getLongArray(Ljava/lang/String;)[J

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    if-eqz v2, :cond_3

    .line 47
    .line 48
    if-eqz p2, :cond_2

    .line 49
    .line 50
    array-length v0, p2

    .line 51
    array-length v3, v2

    .line 52
    if-eq v0, v3, :cond_1

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_1
    move v3, v1

    .line 56
    :goto_0
    array-length v0, v2

    .line 57
    if-ge v3, v0, :cond_3

    .line 58
    .line 59
    iget-object v4, p0, LRe/c4;->c:LRe/o;

    .line 60
    .line 61
    invoke-static {v4}, LRe/c4;->t(LRe/Y3;)V

    .line 62
    .line 63
    .line 64
    aget v0, v2, v3

    .line 65
    .line 66
    aget-wide v5, p2, v3

    .line 67
    .line 68
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4}, LRe/u1;->g()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v4}, LRe/Y3;->m()V

    .line 75
    .line 76
    .line 77
    :try_start_0
    invoke-virtual {v4}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    const-string v8, "trigger_uris"

    .line 82
    .line 83
    const-string v9, "app_id=? and source=? and timestamp_millis<=?"

    .line 84
    .line 85
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v10

    .line 89
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v11

    .line 93
    filled-new-array {p1, v10, v11}, [Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v10

    .line 97
    invoke-virtual {v7, v8, v9, v10}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    move-result v7

    .line 101
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 102
    .line 103
    .line 104
    move-result-object v8

    .line 105
    iget-object v8, v8, LRe/m0;->H:LRe/o0;

    .line 106
    .line 107
    new-instance v9, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    const-string v10, "Pruned "

    .line 110
    .line 111
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string v7, " trigger URIs. appId, source, timestamp"

    .line 118
    .line 119
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    invoke-virtual {v8, v7, p1, v0, v5}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :catch_0
    move-exception v0

    .line 139
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    iget-object v4, v4, LRe/m0;->f:LRe/o0;

    .line 148
    .line 149
    const-string v6, "Error pruning trigger URIs. appId"

    .line 150
    .line 151
    invoke-virtual {v4, v6, v5, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_2
    :goto_2
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 158
    .line 159
    .line 160
    move-result-object p2

    .line 161
    const-string v0, "Uri sources and timestamps do not match"

    .line 162
    .line 163
    iget-object p2, p2, LRe/m0;->f:LRe/o0;

    .line 164
    .line 165
    invoke-virtual {p2, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    :cond_3
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 169
    .line 170
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 171
    .line 172
    .line 173
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 180
    .line 181
    .line 182
    new-instance p2, Ljava/util/ArrayList;

    .line 183
    .line 184
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 185
    .line 186
    .line 187
    const/4 v2, 0x0

    .line 188
    :try_start_1
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    const-string v4, "trigger_uris"

    .line 193
    .line 194
    const-string v0, "trigger_uri"

    .line 195
    .line 196
    const-string v5, "timestamp_millis"

    .line 197
    .line 198
    const-string v6, "source"

    .line 199
    .line 200
    filled-new-array {v0, v5, v6}, [Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v5

    .line 204
    const-string v6, "app_id=?"

    .line 205
    .line 206
    filled-new-array {p1}, [Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v7

    .line 210
    const-string v10, "rowid"

    .line 211
    .line 212
    const/4 v9, 0x0

    .line 213
    const/4 v11, 0x0

    .line 214
    const/4 v8, 0x0

    .line 215
    invoke-virtual/range {v3 .. v11}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 220
    .line 221
    .line 222
    move-result v0
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 223
    if-nez v0, :cond_4

    .line 224
    .line 225
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 226
    .line 227
    .line 228
    goto :goto_5

    .line 229
    :cond_4
    :try_start_2
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    if-nez v0, :cond_5

    .line 234
    .line 235
    const-string v0, ""

    .line 236
    .line 237
    goto :goto_3

    .line 238
    :catchall_0
    move-exception v0

    .line 239
    move-object p0, v0

    .line 240
    goto :goto_6

    .line 241
    :catch_1
    move-exception v0

    .line 242
    move-object p2, v0

    .line 243
    goto :goto_4

    .line 244
    :cond_5
    :goto_3
    const/4 v3, 0x1

    .line 245
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 246
    .line 247
    .line 248
    move-result-wide v3

    .line 249
    const/4 v5, 0x2

    .line 250
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 251
    .line 252
    .line 253
    move-result v5

    .line 254
    new-instance v6, LRe/O3;

    .line 255
    .line 256
    invoke-direct {v6, v5, v3, v4, v0}, LRe/O3;-><init>(IJLjava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {p2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 263
    .line 264
    .line 265
    move-result v0
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 266
    if-nez v0, :cond_4

    .line 267
    .line 268
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 269
    .line 270
    .line 271
    goto :goto_5

    .line 272
    :goto_4
    :try_start_3
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 277
    .line 278
    const-string v0, "Error querying trigger uris. appId"

    .line 279
    .line 280
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 281
    .line 282
    .line 283
    move-result-object p1

    .line 284
    invoke-virtual {p0, v0, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    sget-object p2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 288
    .line 289
    if-eqz v2, :cond_6

    .line 290
    .line 291
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 292
    .line 293
    .line 294
    :cond_6
    :goto_5
    return-object p2

    .line 295
    :goto_6
    if-eqz v2, :cond_7

    .line 296
    .line 297
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 298
    .line 299
    .line 300
    :cond_7
    throw p0

    .line 301
    :cond_8
    :goto_7
    new-instance p0, Ljava/util/ArrayList;

    .line 302
    .line 303
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 304
    .line 305
    .line 306
    return-object p0
.end method

.method public final p(LRe/i;LRe/k4;)V
    .locals 9

    .line 1
    iget-object v0, p1, LRe/i;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LRe/i;->c:LRe/i4;

    .line 7
    .line 8
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p1, LRe/i;->c:LRe/i4;

    .line 12
    .line 13
    iget-object v0, v0, LRe/i4;->b:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, LRe/c4;->j0()V

    .line 26
    .line 27
    .line 28
    invoke-static {p2}, LRe/c4;->f0(LRe/k4;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    iget-boolean v0, p2, LRe/k4;->h:Z

    .line 36
    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0, p2}, LRe/c4;->e(LRe/k4;)LRe/P;

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    iget-object v0, p0, LRe/c4;->c:LRe/o;

    .line 44
    .line 45
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, LRe/o;->v0()V

    .line 49
    .line 50
    .line 51
    :try_start_0
    invoke-virtual {p0, p2}, LRe/c4;->e(LRe/k4;)LRe/P;

    .line 52
    .line 53
    .line 54
    iget-object v0, p1, LRe/i;->a:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, LRe/c4;->c:LRe/o;

    .line 60
    .line 61
    invoke-static {v1}, LRe/c4;->t(LRe/Y3;)V

    .line 62
    .line 63
    .line 64
    iget-object v2, p1, LRe/i;->c:LRe/i4;

    .line 65
    .line 66
    iget-object v2, v2, LRe/i4;->b:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {v1, v0, v2}, LRe/o;->f0(Ljava/lang/String;Ljava/lang/String;)LRe/i;

    .line 69
    .line 70
    .line 71
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    iget-object v2, p0, LRe/c4;->x:LRe/R0;

    .line 73
    .line 74
    if-eqz v1, :cond_4

    .line 75
    .line 76
    :try_start_1
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    iget-object v3, v3, LRe/m0;->y:LRe/o0;

    .line 81
    .line 82
    const-string v4, "Removing conditional user property"

    .line 83
    .line 84
    iget-object v5, p1, LRe/i;->a:Ljava/lang/String;

    .line 85
    .line 86
    iget-object v2, v2, LRe/R0;->y:LRe/f0;

    .line 87
    .line 88
    iget-object v6, p1, LRe/i;->c:LRe/i4;

    .line 89
    .line 90
    iget-object v6, v6, LRe/i4;->b:Ljava/lang/String;

    .line 91
    .line 92
    invoke-virtual {v2, v6}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {v3, v4, v5, v2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    iget-object v2, p0, LRe/c4;->c:LRe/o;

    .line 100
    .line 101
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 102
    .line 103
    .line 104
    iget-object v3, p1, LRe/i;->c:LRe/i4;

    .line 105
    .line 106
    iget-object v3, v3, LRe/i4;->b:Ljava/lang/String;

    .line 107
    .line 108
    invoke-virtual {v2, v0, v3}, LRe/o;->N(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    iget-boolean v2, v1, LRe/i;->e:Z

    .line 112
    .line 113
    if-eqz v2, :cond_2

    .line 114
    .line 115
    iget-object v2, p0, LRe/c4;->c:LRe/o;

    .line 116
    .line 117
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 118
    .line 119
    .line 120
    iget-object v3, p1, LRe/i;->c:LRe/i4;

    .line 121
    .line 122
    iget-object v3, v3, LRe/i4;->b:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v2, v0, v3}, LRe/o;->o0(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :catchall_0
    move-exception v0

    .line 129
    move-object p1, v0

    .line 130
    goto :goto_4

    .line 131
    :cond_2
    :goto_0
    iget-object p1, p1, LRe/i;->l:LRe/G;

    .line 132
    .line 133
    if-eqz p1, :cond_5

    .line 134
    .line 135
    :try_start_2
    iget-object v0, p1, LRe/G;->b:LRe/F;

    .line 136
    .line 137
    if-eqz v0, :cond_3

    .line 138
    .line 139
    invoke-virtual {v0}, LRe/F;->b0()Landroid/os/Bundle;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    :goto_1
    move-object v4, v0

    .line 144
    goto :goto_2

    .line 145
    :cond_3
    const/4 v0, 0x0

    .line 146
    goto :goto_1

    .line 147
    :goto_2
    invoke-virtual {p0}, LRe/c4;->h0()LRe/o4;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    iget-object v3, p1, LRe/G;->a:Ljava/lang/String;

    .line 152
    .line 153
    iget-object v5, v1, LRe/i;->b:Ljava/lang/String;

    .line 154
    .line 155
    iget-wide v6, p1, LRe/G;->d:J

    .line 156
    .line 157
    const/4 v8, 0x1

    .line 158
    invoke-virtual/range {v2 .. v8}, LRe/o4;->r(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;JZ)LRe/G;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, p1, p2}, LRe/c4;->V(LRe/G;LRe/k4;)V

    .line 166
    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_4
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    iget-object p2, p2, LRe/m0;->j:LRe/o0;

    .line 174
    .line 175
    const-string v0, "Conditional user property doesn\'t exist"

    .line 176
    .line 177
    iget-object v1, p1, LRe/i;->a:Ljava/lang/String;

    .line 178
    .line 179
    invoke-static {v1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    iget-object v2, v2, LRe/R0;->y:LRe/f0;

    .line 184
    .line 185
    iget-object p1, p1, LRe/i;->c:LRe/i4;

    .line 186
    .line 187
    iget-object p1, p1, LRe/i4;->b:Ljava/lang/String;

    .line 188
    .line 189
    invoke-virtual {v2, p1}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    invoke-virtual {p2, v0, v1, p1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    :cond_5
    :goto_3
    iget-object p1, p0, LRe/c4;->c:LRe/o;

    .line 197
    .line 198
    invoke-static {p1}, LRe/c4;->t(LRe/Y3;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p1}, LRe/o;->z0()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 202
    .line 203
    .line 204
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 205
    .line 206
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0}, LRe/o;->x0()V

    .line 210
    .line 211
    .line 212
    return-void

    .line 213
    :goto_4
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 214
    .line 215
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p0}, LRe/o;->x0()V

    .line 219
    .line 220
    .line 221
    throw p1
.end method

.method public final q(LRe/G;LRe/k4;)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    const-string v2, "_s"

    .line 6
    .line 7
    const-string v3, "_sid"

    .line 8
    .line 9
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v4, v0, LRe/k4;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v4}, Lne/m;->e(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-virtual {v5}, LRe/O0;->g()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, LRe/c4;->j0()V

    .line 25
    .line 26
    .line 27
    invoke-static/range {p1 .. p1}, LRe/q0;->b(LRe/G;)LRe/q0;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    invoke-virtual {v6}, LRe/O0;->g()V

    .line 36
    .line 37
    .line 38
    iget-object v6, v1, LRe/c4;->h0:LRe/D2;

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    if-eqz v6, :cond_1

    .line 42
    .line 43
    iget-object v6, v1, LRe/c4;->i0:Ljava/lang/String;

    .line 44
    .line 45
    if-eqz v6, :cond_1

    .line 46
    .line 47
    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    if-nez v6, :cond_0

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    iget-object v6, v1, LRe/c4;->h0:LRe/D2;

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    :goto_0
    move-object v6, v7

    .line 58
    :goto_1
    iget-object v8, v5, LRe/q0;->d:Landroid/os/Bundle;

    .line 59
    .line 60
    const/4 v9, 0x0

    .line 61
    invoke-static {v6, v8, v9}, LRe/o4;->z(LRe/D2;Landroid/os/Bundle;Z)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v5}, LRe/q0;->a()LRe/G;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    invoke-virtual {v1}, LRe/c4;->g0()LRe/j4;

    .line 69
    .line 70
    .line 71
    iget-object v6, v0, LRe/k4;->b:Ljava/lang/String;

    .line 72
    .line 73
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    if-eqz v6, :cond_2

    .line 78
    .line 79
    iget-object v6, v0, LRe/k4;->M:Ljava/lang/String;

    .line 80
    .line 81
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_2

    .line 86
    .line 87
    return-void

    .line 88
    :cond_2
    iget-boolean v6, v0, LRe/k4;->h:Z

    .line 89
    .line 90
    if-nez v6, :cond_3

    .line 91
    .line 92
    invoke-virtual {v1, v0}, LRe/c4;->e(LRe/k4;)LRe/P;

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_3
    iget-object v6, v0, LRe/k4;->U:Ljava/util/List;

    .line 97
    .line 98
    if-eqz v6, :cond_5

    .line 99
    .line 100
    iget-object v8, v5, LRe/G;->a:Ljava/lang/String;

    .line 101
    .line 102
    invoke-interface {v6, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v6

    .line 106
    if-eqz v6, :cond_4

    .line 107
    .line 108
    iget-object v6, v5, LRe/G;->b:LRe/F;

    .line 109
    .line 110
    invoke-virtual {v6}, LRe/F;->b0()Landroid/os/Bundle;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    const-string v8, "ga_safelisted"

    .line 115
    .line 116
    const-wide/16 v10, 0x1

    .line 117
    .line 118
    invoke-virtual {v6, v8, v10, v11}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 119
    .line 120
    .line 121
    new-instance v12, LRe/G;

    .line 122
    .line 123
    new-instance v14, LRe/F;

    .line 124
    .line 125
    invoke-direct {v14, v6}, LRe/F;-><init>(Landroid/os/Bundle;)V

    .line 126
    .line 127
    .line 128
    iget-wide v10, v5, LRe/G;->d:J

    .line 129
    .line 130
    iget-object v13, v5, LRe/G;->a:Ljava/lang/String;

    .line 131
    .line 132
    iget-object v15, v5, LRe/G;->c:Ljava/lang/String;

    .line 133
    .line 134
    move-wide/from16 v16, v10

    .line 135
    .line 136
    invoke-direct/range {v12 .. v17}, LRe/G;-><init>(Ljava/lang/String;LRe/F;Ljava/lang/String;J)V

    .line 137
    .line 138
    .line 139
    move-object v5, v12

    .line 140
    goto :goto_2

    .line 141
    :cond_4
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    iget-object v1, v5, LRe/G;->c:Ljava/lang/String;

    .line 146
    .line 147
    iget-object v0, v0, LRe/m0;->y:LRe/o0;

    .line 148
    .line 149
    const-string v2, "Dropping non-safelisted event. appId, event name, origin"

    .line 150
    .line 151
    invoke-virtual {v0, v2, v4, v8, v1}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :cond_5
    :goto_2
    iget-object v6, v1, LRe/c4;->c:LRe/o;

    .line 156
    .line 157
    invoke-static {v6}, LRe/c4;->t(LRe/Y3;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v6}, LRe/o;->v0()V

    .line 161
    .line 162
    .line 163
    :try_start_0
    sget-object v6, Lcom/google/android/gms/internal/measurement/E5;->b:Lcom/google/android/gms/internal/measurement/E5;

    .line 164
    .line 165
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/E5;->get()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    sget-object v8, LRe/I;->j1:LRe/S;

    .line 173
    .line 174
    invoke-virtual {v6, v7, v8}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 175
    .line 176
    .line 177
    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 178
    const-wide/16 v10, 0x0

    .line 179
    .line 180
    iget-object v8, v5, LRe/G;->a:Ljava/lang/String;

    .line 181
    .line 182
    if-eqz v6, :cond_8

    .line 183
    .line 184
    :try_start_1
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v6

    .line 188
    if-eqz v6, :cond_8

    .line 189
    .line 190
    iget-object v6, v1, LRe/c4;->c:LRe/o;

    .line 191
    .line 192
    invoke-static {v6}, LRe/c4;->t(LRe/Y3;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v6, v4, v2}, LRe/o;->q0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 196
    .line 197
    .line 198
    move-result v2

    .line 199
    if-nez v2, :cond_8

    .line 200
    .line 201
    iget-object v2, v5, LRe/G;->b:LRe/F;

    .line 202
    .line 203
    iget-object v2, v2, LRe/F;->a:Landroid/os/Bundle;

    .line 204
    .line 205
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 206
    .line 207
    .line 208
    move-result-wide v12

    .line 209
    cmp-long v2, v12, v10

    .line 210
    .line 211
    if-eqz v2, :cond_8

    .line 212
    .line 213
    iget-object v2, v1, LRe/c4;->c:LRe/o;

    .line 214
    .line 215
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 216
    .line 217
    .line 218
    const-string v6, "_f"

    .line 219
    .line 220
    invoke-virtual {v2, v4, v6}, LRe/o;->q0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    if-nez v2, :cond_7

    .line 225
    .line 226
    iget-object v2, v1, LRe/c4;->c:LRe/o;

    .line 227
    .line 228
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 229
    .line 230
    .line 231
    const-string v6, "_v"

    .line 232
    .line 233
    invoke-virtual {v2, v4, v6}, LRe/o;->q0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 234
    .line 235
    .line 236
    move-result v2

    .line 237
    if-eqz v2, :cond_6

    .line 238
    .line 239
    goto :goto_3

    .line 240
    :cond_6
    iget-object v2, v1, LRe/c4;->c:LRe/o;

    .line 241
    .line 242
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v1}, LRe/c4;->b()Lse/a;

    .line 246
    .line 247
    .line 248
    move-result-object v6

    .line 249
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 250
    .line 251
    .line 252
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 253
    .line 254
    .line 255
    move-result-wide v6

    .line 256
    const-wide/16 v12, 0x3a98

    .line 257
    .line 258
    sub-long/2addr v6, v12

    .line 259
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 260
    .line 261
    .line 262
    move-result-object v6

    .line 263
    invoke-virtual {v1, v5, v4}, LRe/c4;->h(LRe/G;Ljava/lang/String;)Landroid/os/Bundle;

    .line 264
    .line 265
    .line 266
    move-result-object v7

    .line 267
    invoke-virtual {v2, v4, v6, v3, v7}, LRe/o;->M(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 268
    .line 269
    .line 270
    goto :goto_4

    .line 271
    :catchall_0
    move-exception v0

    .line 272
    goto/16 :goto_e

    .line 273
    .line 274
    :cond_7
    :goto_3
    iget-object v2, v1, LRe/c4;->c:LRe/o;

    .line 275
    .line 276
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v1, v5, v4}, LRe/c4;->h(LRe/G;Ljava/lang/String;)Landroid/os/Bundle;

    .line 280
    .line 281
    .line 282
    move-result-object v6

    .line 283
    invoke-virtual {v2, v4, v7, v3, v6}, LRe/o;->M(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 284
    .line 285
    .line 286
    :cond_8
    :goto_4
    iget-object v2, v1, LRe/c4;->c:LRe/o;

    .line 287
    .line 288
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 289
    .line 290
    .line 291
    invoke-static {v4}, Lne/m;->e(Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v2}, LRe/u1;->g()V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v2}, LRe/Y3;->m()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 298
    .line 299
    .line 300
    move-object/from16 v3, p1

    .line 301
    .line 302
    iget-wide v6, v3, LRe/G;->d:J

    .line 303
    .line 304
    cmp-long v3, v6, v10

    .line 305
    .line 306
    if-gez v3, :cond_9

    .line 307
    .line 308
    :try_start_2
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    iget-object v2, v2, LRe/m0;->j:LRe/o0;

    .line 313
    .line 314
    const-string v10, "Invalid time querying timed out conditional properties"

    .line 315
    .line 316
    invoke-static {v4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 317
    .line 318
    .line 319
    move-result-object v11

    .line 320
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 321
    .line 322
    .line 323
    move-result-object v12

    .line 324
    invoke-virtual {v2, v10, v11, v12}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 328
    .line 329
    goto :goto_5

    .line 330
    :cond_9
    const-string v10, "active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout"

    .line 331
    .line 332
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v11

    .line 336
    filled-new-array {v4, v11}, [Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v11

    .line 340
    invoke-virtual {v2, v10, v11}, LRe/o;->C(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/List;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    :goto_5
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    :cond_a
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 349
    .line 350
    .line 351
    move-result v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 352
    iget-object v11, v1, LRe/c4;->x:LRe/R0;

    .line 353
    .line 354
    if-eqz v10, :cond_c

    .line 355
    .line 356
    :try_start_3
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v10

    .line 360
    check-cast v10, LRe/i;

    .line 361
    .line 362
    if-eqz v10, :cond_a

    .line 363
    .line 364
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 365
    .line 366
    .line 367
    move-result-object v12

    .line 368
    iget-object v12, v12, LRe/m0;->H:LRe/o0;

    .line 369
    .line 370
    const-string v13, "User property timed out"

    .line 371
    .line 372
    iget-object v14, v10, LRe/i;->a:Ljava/lang/String;

    .line 373
    .line 374
    iget-object v11, v11, LRe/R0;->y:LRe/f0;

    .line 375
    .line 376
    iget-object v15, v10, LRe/i;->c:LRe/i4;

    .line 377
    .line 378
    iget-object v15, v15, LRe/i4;->b:Ljava/lang/String;

    .line 379
    .line 380
    invoke-virtual {v11, v15}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v11

    .line 384
    iget-object v15, v10, LRe/i;->c:LRe/i4;

    .line 385
    .line 386
    invoke-virtual {v15}, LRe/i4;->a()Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v15

    .line 390
    invoke-virtual {v12, v13, v14, v11, v15}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 391
    .line 392
    .line 393
    iget-object v11, v10, LRe/i;->g:LRe/G;

    .line 394
    .line 395
    if-eqz v11, :cond_b

    .line 396
    .line 397
    new-instance v12, LRe/G;

    .line 398
    .line 399
    invoke-direct {v12, v11, v6, v7}, LRe/G;-><init>(LRe/G;J)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v1, v12, v0}, LRe/c4;->V(LRe/G;LRe/k4;)V

    .line 403
    .line 404
    .line 405
    :cond_b
    iget-object v11, v1, LRe/c4;->c:LRe/o;

    .line 406
    .line 407
    invoke-static {v11}, LRe/c4;->t(LRe/Y3;)V

    .line 408
    .line 409
    .line 410
    iget-object v10, v10, LRe/i;->c:LRe/i4;

    .line 411
    .line 412
    iget-object v10, v10, LRe/i4;->b:Ljava/lang/String;

    .line 413
    .line 414
    invoke-virtual {v11, v4, v10}, LRe/o;->N(Ljava/lang/String;Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    goto :goto_6

    .line 418
    :cond_c
    iget-object v2, v1, LRe/c4;->c:LRe/o;

    .line 419
    .line 420
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 421
    .line 422
    .line 423
    invoke-static {v4}, Lne/m;->e(Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v2}, LRe/u1;->g()V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v2}, LRe/Y3;->m()V

    .line 430
    .line 431
    .line 432
    if-gez v3, :cond_d

    .line 433
    .line 434
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 435
    .line 436
    .line 437
    move-result-object v2

    .line 438
    iget-object v2, v2, LRe/m0;->j:LRe/o0;

    .line 439
    .line 440
    const-string v10, "Invalid time querying expired conditional properties"

    .line 441
    .line 442
    invoke-static {v4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 443
    .line 444
    .line 445
    move-result-object v12

    .line 446
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 447
    .line 448
    .line 449
    move-result-object v13

    .line 450
    invoke-virtual {v2, v10, v12, v13}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 454
    .line 455
    goto :goto_7

    .line 456
    :cond_d
    const-string v10, "active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live"

    .line 457
    .line 458
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v12

    .line 462
    filled-new-array {v4, v12}, [Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v12

    .line 466
    invoke-virtual {v2, v10, v12}, LRe/o;->C(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/List;

    .line 467
    .line 468
    .line 469
    move-result-object v2

    .line 470
    :goto_7
    new-instance v10, Ljava/util/ArrayList;

    .line 471
    .line 472
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 473
    .line 474
    .line 475
    move-result v12

    .line 476
    invoke-direct {v10, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 477
    .line 478
    .line 479
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 480
    .line 481
    .line 482
    move-result-object v2

    .line 483
    :cond_e
    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 484
    .line 485
    .line 486
    move-result v12

    .line 487
    if-eqz v12, :cond_10

    .line 488
    .line 489
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    move-result-object v12

    .line 493
    check-cast v12, LRe/i;

    .line 494
    .line 495
    if-eqz v12, :cond_e

    .line 496
    .line 497
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 498
    .line 499
    .line 500
    move-result-object v13

    .line 501
    iget-object v13, v13, LRe/m0;->H:LRe/o0;

    .line 502
    .line 503
    const-string v14, "User property expired"

    .line 504
    .line 505
    iget-object v15, v12, LRe/i;->a:Ljava/lang/String;

    .line 506
    .line 507
    iget-object v9, v11, LRe/R0;->y:LRe/f0;

    .line 508
    .line 509
    move-object/from16 p1, v2

    .line 510
    .line 511
    iget-object v2, v12, LRe/i;->c:LRe/i4;

    .line 512
    .line 513
    iget-object v2, v2, LRe/i4;->b:Ljava/lang/String;

    .line 514
    .line 515
    invoke-virtual {v9, v2}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v2

    .line 519
    iget-object v9, v12, LRe/i;->c:LRe/i4;

    .line 520
    .line 521
    invoke-virtual {v9}, LRe/i4;->a()Ljava/lang/Object;

    .line 522
    .line 523
    .line 524
    move-result-object v9

    .line 525
    invoke-virtual {v13, v14, v15, v2, v9}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 526
    .line 527
    .line 528
    iget-object v2, v1, LRe/c4;->c:LRe/o;

    .line 529
    .line 530
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 531
    .line 532
    .line 533
    iget-object v9, v12, LRe/i;->c:LRe/i4;

    .line 534
    .line 535
    iget-object v9, v9, LRe/i4;->b:Ljava/lang/String;

    .line 536
    .line 537
    invoke-virtual {v2, v4, v9}, LRe/o;->o0(Ljava/lang/String;Ljava/lang/String;)V

    .line 538
    .line 539
    .line 540
    iget-object v2, v12, LRe/i;->l:LRe/G;

    .line 541
    .line 542
    if-eqz v2, :cond_f

    .line 543
    .line 544
    invoke-virtual {v10, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 545
    .line 546
    .line 547
    :cond_f
    iget-object v2, v1, LRe/c4;->c:LRe/o;

    .line 548
    .line 549
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 550
    .line 551
    .line 552
    iget-object v9, v12, LRe/i;->c:LRe/i4;

    .line 553
    .line 554
    iget-object v9, v9, LRe/i4;->b:Ljava/lang/String;

    .line 555
    .line 556
    invoke-virtual {v2, v4, v9}, LRe/o;->N(Ljava/lang/String;Ljava/lang/String;)V

    .line 557
    .line 558
    .line 559
    move-object/from16 v2, p1

    .line 560
    .line 561
    const/4 v9, 0x0

    .line 562
    goto :goto_8

    .line 563
    :cond_10
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 564
    .line 565
    .line 566
    move-result v2

    .line 567
    const/4 v9, 0x0

    .line 568
    :goto_9
    if-ge v9, v2, :cond_11

    .line 569
    .line 570
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    move-result-object v12

    .line 574
    add-int/lit8 v9, v9, 0x1

    .line 575
    .line 576
    check-cast v12, LRe/G;

    .line 577
    .line 578
    new-instance v13, LRe/G;

    .line 579
    .line 580
    invoke-direct {v13, v12, v6, v7}, LRe/G;-><init>(LRe/G;J)V

    .line 581
    .line 582
    .line 583
    invoke-virtual {v1, v13, v0}, LRe/c4;->V(LRe/G;LRe/k4;)V

    .line 584
    .line 585
    .line 586
    goto :goto_9

    .line 587
    :cond_11
    iget-object v2, v1, LRe/c4;->c:LRe/o;

    .line 588
    .line 589
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 590
    .line 591
    .line 592
    invoke-static {v4}, Lne/m;->e(Ljava/lang/String;)V

    .line 593
    .line 594
    .line 595
    invoke-static {v8}, Lne/m;->e(Ljava/lang/String;)V

    .line 596
    .line 597
    .line 598
    invoke-virtual {v2}, LRe/u1;->g()V

    .line 599
    .line 600
    .line 601
    invoke-virtual {v2}, LRe/Y3;->m()V

    .line 602
    .line 603
    .line 604
    if-gez v3, :cond_12

    .line 605
    .line 606
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 607
    .line 608
    .line 609
    move-result-object v3

    .line 610
    iget-object v3, v3, LRe/m0;->j:LRe/o0;

    .line 611
    .line 612
    const-string v9, "Invalid time querying triggered conditional properties"

    .line 613
    .line 614
    invoke-static {v4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 615
    .line 616
    .line 617
    move-result-object v4

    .line 618
    iget-object v2, v2, LRe/u1;->a:LRe/R0;

    .line 619
    .line 620
    iget-object v2, v2, LRe/R0;->y:LRe/f0;

    .line 621
    .line 622
    invoke-virtual {v2, v8}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object v2

    .line 626
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 627
    .line 628
    .line 629
    move-result-object v8

    .line 630
    invoke-virtual {v3, v9, v4, v2, v8}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 631
    .line 632
    .line 633
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 634
    .line 635
    goto :goto_a

    .line 636
    :cond_12
    const-string v3, "active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout"

    .line 637
    .line 638
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v9

    .line 642
    filled-new-array {v4, v8, v9}, [Ljava/lang/String;

    .line 643
    .line 644
    .line 645
    move-result-object v4

    .line 646
    invoke-virtual {v2, v3, v4}, LRe/o;->C(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/List;

    .line 647
    .line 648
    .line 649
    move-result-object v2

    .line 650
    :goto_a
    new-instance v3, Ljava/util/ArrayList;

    .line 651
    .line 652
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 653
    .line 654
    .line 655
    move-result v4

    .line 656
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 657
    .line 658
    .line 659
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 660
    .line 661
    .line 662
    move-result-object v2

    .line 663
    :cond_13
    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 664
    .line 665
    .line 666
    move-result v4

    .line 667
    if-eqz v4, :cond_16

    .line 668
    .line 669
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 670
    .line 671
    .line 672
    move-result-object v4

    .line 673
    check-cast v4, LRe/i;

    .line 674
    .line 675
    if-eqz v4, :cond_13

    .line 676
    .line 677
    iget-object v8, v4, LRe/i;->c:LRe/i4;

    .line 678
    .line 679
    new-instance v12, LRe/l4;

    .line 680
    .line 681
    iget-object v13, v4, LRe/i;->a:Ljava/lang/String;

    .line 682
    .line 683
    invoke-static {v13}, Lne/m;->h(Ljava/lang/Object;)V

    .line 684
    .line 685
    .line 686
    iget-object v14, v4, LRe/i;->b:Ljava/lang/String;

    .line 687
    .line 688
    iget-object v15, v8, LRe/i4;->b:Ljava/lang/String;

    .line 689
    .line 690
    invoke-virtual {v8}, LRe/i4;->a()Ljava/lang/Object;

    .line 691
    .line 692
    .line 693
    move-result-object v18

    .line 694
    invoke-static/range {v18 .. v18}, Lne/m;->h(Ljava/lang/Object;)V

    .line 695
    .line 696
    .line 697
    move-wide/from16 v16, v6

    .line 698
    .line 699
    invoke-direct/range {v12 .. v18}, LRe/l4;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Object;)V

    .line 700
    .line 701
    .line 702
    move-wide/from16 v6, v16

    .line 703
    .line 704
    iget-object v8, v12, LRe/l4;->e:Ljava/lang/Object;

    .line 705
    .line 706
    iget-object v9, v12, LRe/l4;->c:Ljava/lang/String;

    .line 707
    .line 708
    iget-object v10, v1, LRe/c4;->c:LRe/o;

    .line 709
    .line 710
    invoke-static {v10}, LRe/c4;->t(LRe/Y3;)V

    .line 711
    .line 712
    .line 713
    invoke-virtual {v10, v12}, LRe/o;->R(LRe/l4;)Z

    .line 714
    .line 715
    .line 716
    move-result v10

    .line 717
    if-eqz v10, :cond_14

    .line 718
    .line 719
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 720
    .line 721
    .line 722
    move-result-object v10

    .line 723
    iget-object v10, v10, LRe/m0;->H:LRe/o0;

    .line 724
    .line 725
    const-string v13, "User property triggered"

    .line 726
    .line 727
    iget-object v14, v4, LRe/i;->a:Ljava/lang/String;

    .line 728
    .line 729
    iget-object v15, v11, LRe/R0;->y:LRe/f0;

    .line 730
    .line 731
    invoke-virtual {v15, v9}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 732
    .line 733
    .line 734
    move-result-object v9

    .line 735
    invoke-virtual {v10, v13, v14, v9, v8}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 736
    .line 737
    .line 738
    goto :goto_c

    .line 739
    :cond_14
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 740
    .line 741
    .line 742
    move-result-object v10

    .line 743
    iget-object v10, v10, LRe/m0;->f:LRe/o0;

    .line 744
    .line 745
    const-string v13, "Too many active user properties, ignoring"

    .line 746
    .line 747
    iget-object v14, v4, LRe/i;->a:Ljava/lang/String;

    .line 748
    .line 749
    invoke-static {v14}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 750
    .line 751
    .line 752
    move-result-object v14

    .line 753
    iget-object v15, v11, LRe/R0;->y:LRe/f0;

    .line 754
    .line 755
    invoke-virtual {v15, v9}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 756
    .line 757
    .line 758
    move-result-object v9

    .line 759
    invoke-virtual {v10, v13, v14, v9, v8}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 760
    .line 761
    .line 762
    :goto_c
    iget-object v8, v4, LRe/i;->j:LRe/G;

    .line 763
    .line 764
    if-eqz v8, :cond_15

    .line 765
    .line 766
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 767
    .line 768
    .line 769
    :cond_15
    new-instance v8, LRe/i4;

    .line 770
    .line 771
    invoke-direct {v8, v12}, LRe/i4;-><init>(LRe/l4;)V

    .line 772
    .line 773
    .line 774
    iput-object v8, v4, LRe/i;->c:LRe/i4;

    .line 775
    .line 776
    const/4 v8, 0x1

    .line 777
    iput-boolean v8, v4, LRe/i;->e:Z

    .line 778
    .line 779
    iget-object v8, v1, LRe/c4;->c:LRe/o;

    .line 780
    .line 781
    invoke-static {v8}, LRe/c4;->t(LRe/Y3;)V

    .line 782
    .line 783
    .line 784
    invoke-virtual {v8, v4}, LRe/o;->P(LRe/i;)Z

    .line 785
    .line 786
    .line 787
    goto :goto_b

    .line 788
    :cond_16
    invoke-virtual {v1, v5, v0}, LRe/c4;->V(LRe/G;LRe/k4;)V

    .line 789
    .line 790
    .line 791
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 792
    .line 793
    .line 794
    move-result v2

    .line 795
    const/4 v9, 0x0

    .line 796
    :goto_d
    if-ge v9, v2, :cond_17

    .line 797
    .line 798
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 799
    .line 800
    .line 801
    move-result-object v4

    .line 802
    add-int/lit8 v9, v9, 0x1

    .line 803
    .line 804
    check-cast v4, LRe/G;

    .line 805
    .line 806
    new-instance v5, LRe/G;

    .line 807
    .line 808
    invoke-direct {v5, v4, v6, v7}, LRe/G;-><init>(LRe/G;J)V

    .line 809
    .line 810
    .line 811
    invoke-virtual {v1, v5, v0}, LRe/c4;->V(LRe/G;LRe/k4;)V

    .line 812
    .line 813
    .line 814
    goto :goto_d

    .line 815
    :cond_17
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 816
    .line 817
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 818
    .line 819
    .line 820
    invoke-virtual {v0}, LRe/o;->z0()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 821
    .line 822
    .line 823
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 824
    .line 825
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 826
    .line 827
    .line 828
    invoke-virtual {v0}, LRe/o;->x0()V

    .line 829
    .line 830
    .line 831
    return-void

    .line 832
    :goto_e
    iget-object v1, v1, LRe/c4;->c:LRe/o;

    .line 833
    .line 834
    invoke-static {v1}, LRe/c4;->t(LRe/Y3;)V

    .line 835
    .line 836
    .line 837
    invoke-virtual {v1}, LRe/o;->x0()V

    .line 838
    .line 839
    .line 840
    throw v0
.end method

.method public final r(LRe/G;Ljava/lang/String;)V
    .locals 43

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    iget-object v2, v0, LRe/c4;->c:LRe/o;

    .line 8
    .line 9
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v3}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-eqz v2, :cond_3

    .line 17
    .line 18
    invoke-virtual {v2}, LRe/P;->h()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    goto/16 :goto_1

    .line 29
    .line 30
    :cond_0
    invoke-virtual {v0, v2}, LRe/c4;->l(LRe/P;)Ljava/lang/Boolean;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    if-nez v4, :cond_1

    .line 35
    .line 36
    const-string v4, "_ui"

    .line 37
    .line 38
    iget-object v5, v1, LRe/G;->a:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-nez v4, :cond_2

    .line 45
    .line 46
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-static {v3}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    iget-object v4, v4, LRe/m0;->j:LRe/o0;

    .line 55
    .line 56
    const-string v6, "Could not find package. appId"

    .line 57
    .line 58
    invoke-virtual {v4, v5, v6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-nez v4, :cond_2

    .line 67
    .line 68
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {v3}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 77
    .line 78
    const-string v2, "App version does not match; dropping event. appId"

    .line 79
    .line 80
    invoke-virtual {v0, v1, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_2
    :goto_0
    new-instance v4, LRe/k4;

    .line 85
    .line 86
    move-object v5, v4

    .line 87
    invoke-virtual {v2}, LRe/P;->j()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    move-object v6, v5

    .line 92
    invoke-virtual {v2}, LRe/P;->h()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    move-object v8, v6

    .line 97
    invoke-virtual {v2}, LRe/P;->y()J

    .line 98
    .line 99
    .line 100
    move-result-wide v6

    .line 101
    iget-object v9, v2, LRe/P;->a:LRe/R0;

    .line 102
    .line 103
    iget-object v10, v9, LRe/R0;->k:LRe/O0;

    .line 104
    .line 105
    invoke-static {v10}, LRe/R0;->h(LRe/x1;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v10}, LRe/O0;->g()V

    .line 109
    .line 110
    .line 111
    move-object v10, v8

    .line 112
    iget-object v8, v2, LRe/P;->l:Ljava/lang/String;

    .line 113
    .line 114
    iget-object v11, v9, LRe/R0;->k:LRe/O0;

    .line 115
    .line 116
    invoke-static {v11}, LRe/R0;->h(LRe/x1;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v11}, LRe/O0;->g()V

    .line 120
    .line 121
    .line 122
    iget-wide v11, v2, LRe/P;->m:J

    .line 123
    .line 124
    iget-object v13, v9, LRe/R0;->k:LRe/O0;

    .line 125
    .line 126
    invoke-static {v13}, LRe/R0;->h(LRe/x1;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v13}, LRe/O0;->g()V

    .line 130
    .line 131
    .line 132
    move-wide v13, v11

    .line 133
    iget-wide v11, v2, LRe/P;->n:J

    .line 134
    .line 135
    iget-object v15, v9, LRe/R0;->k:LRe/O0;

    .line 136
    .line 137
    invoke-static {v15}, LRe/R0;->h(LRe/x1;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v15}, LRe/O0;->g()V

    .line 141
    .line 142
    .line 143
    move-wide v15, v13

    .line 144
    iget-boolean v14, v2, LRe/P;->o:Z

    .line 145
    .line 146
    move-wide/from16 v17, v15

    .line 147
    .line 148
    invoke-virtual {v2}, LRe/P;->i()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v16

    .line 152
    iget-object v13, v9, LRe/R0;->k:LRe/O0;

    .line 153
    .line 154
    invoke-static {v13}, LRe/R0;->h(LRe/x1;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v13}, LRe/O0;->g()V

    .line 158
    .line 159
    .line 160
    iget-boolean v13, v2, LRe/P;->p:Z

    .line 161
    .line 162
    invoke-virtual {v2}, LRe/P;->d()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v22

    .line 166
    invoke-virtual {v2}, LRe/P;->U()Ljava/lang/Boolean;

    .line 167
    .line 168
    .line 169
    move-result-object v23

    .line 170
    invoke-virtual {v2}, LRe/P;->N()J

    .line 171
    .line 172
    .line 173
    move-result-wide v24

    .line 174
    iget-object v15, v9, LRe/R0;->k:LRe/O0;

    .line 175
    .line 176
    invoke-static {v15}, LRe/R0;->h(LRe/x1;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v15}, LRe/O0;->g()V

    .line 180
    .line 181
    .line 182
    iget-object v15, v2, LRe/P;->t:Ljava/util/ArrayList;

    .line 183
    .line 184
    invoke-virtual {v0, v3}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 185
    .line 186
    .line 187
    move-result-object v19

    .line 188
    invoke-virtual/range {v19 .. v19}, LRe/y1;->l()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v27

    .line 192
    invoke-virtual {v2}, LRe/P;->n()Z

    .line 193
    .line 194
    .line 195
    move-result v30

    .line 196
    move-object/from16 v19, v4

    .line 197
    .line 198
    iget-object v4, v9, LRe/R0;->k:LRe/O0;

    .line 199
    .line 200
    invoke-static {v4}, LRe/R0;->h(LRe/x1;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v4}, LRe/O0;->g()V

    .line 204
    .line 205
    .line 206
    move-object/from16 v20, v5

    .line 207
    .line 208
    iget-wide v4, v2, LRe/P;->w:J

    .line 209
    .line 210
    move-wide/from16 v31, v4

    .line 211
    .line 212
    invoke-virtual {v0, v3}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 213
    .line 214
    .line 215
    move-result-object v4

    .line 216
    invoke-virtual {v0, v3}, LRe/c4;->W(Ljava/lang/String;)LRe/y;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    iget-object v5, v5, LRe/y;->b:Ljava/lang/String;

    .line 221
    .line 222
    iget-object v3, v9, LRe/R0;->k:LRe/O0;

    .line 223
    .line 224
    invoke-static {v3}, LRe/R0;->h(LRe/x1;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v3}, LRe/O0;->g()V

    .line 228
    .line 229
    .line 230
    iget v3, v2, LRe/P;->y:I

    .line 231
    .line 232
    iget-object v9, v9, LRe/R0;->k:LRe/O0;

    .line 233
    .line 234
    invoke-static {v9}, LRe/R0;->h(LRe/x1;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v9}, LRe/O0;->g()V

    .line 238
    .line 239
    .line 240
    move-object/from16 v34, v5

    .line 241
    .line 242
    move-wide/from16 v28, v6

    .line 243
    .line 244
    iget-wide v5, v2, LRe/P;->C:J

    .line 245
    .line 246
    invoke-virtual {v2}, LRe/P;->l()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v38

    .line 250
    invoke-virtual {v2}, LRe/P;->k()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v39

    .line 254
    invoke-virtual {v2}, LRe/P;->o()I

    .line 255
    .line 256
    .line 257
    move-result v42

    .line 258
    move-wide/from16 v36, v5

    .line 259
    .line 260
    move-wide/from16 v6, v28

    .line 261
    .line 262
    const-string v28, ""

    .line 263
    .line 264
    const/16 v29, 0x0

    .line 265
    .line 266
    move-object/from16 v5, v20

    .line 267
    .line 268
    move/from16 v20, v13

    .line 269
    .line 270
    const/4 v13, 0x0

    .line 271
    move-object/from16 v26, v15

    .line 272
    .line 273
    const/4 v15, 0x0

    .line 274
    move-object v2, v10

    .line 275
    move-wide/from16 v9, v17

    .line 276
    .line 277
    const-wide/16 v17, 0x0

    .line 278
    .line 279
    move-object/from16 v21, v19

    .line 280
    .line 281
    const/16 v19, 0x0

    .line 282
    .line 283
    move-object/from16 v33, v21

    .line 284
    .line 285
    const/16 v21, 0x0

    .line 286
    .line 287
    iget v4, v4, LRe/y1;->b:I

    .line 288
    .line 289
    const-wide/16 v40, 0x0

    .line 290
    .line 291
    move-object/from16 v35, v33

    .line 292
    .line 293
    move/from16 v33, v4

    .line 294
    .line 295
    move-object/from16 v4, v35

    .line 296
    .line 297
    move/from16 v35, v3

    .line 298
    .line 299
    move-object/from16 v3, p2

    .line 300
    .line 301
    invoke-direct/range {v2 .. v42}, LRe/k4;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JJLjava/lang/String;ZZLjava/lang/String;JIZZLjava/lang/String;Ljava/lang/Boolean;JLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJILjava/lang/String;IJLjava/lang/String;Ljava/lang/String;JI)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v0, v1, v2}, LRe/c4;->O(LRe/G;LRe/k4;)V

    .line 305
    .line 306
    .line 307
    return-void

    .line 308
    :cond_3
    :goto_1
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    const-string v1, "No app data available; dropping event"

    .line 313
    .line 314
    iget-object v0, v0, LRe/m0;->y:LRe/o0;

    .line 315
    .line 316
    invoke-virtual {v0, v3, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    return-void
.end method

.method public final s(LRe/P;Lcom/google/android/gms/internal/measurement/O1$a;)V
    .locals 10

    .line 1
    invoke-static {p0}, LF9/k;->f(LRe/c4;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 5
    .line 6
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1;->N()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Ljava/util/EnumMap;

    .line 13
    .line 14
    const-class v2, LRe/y1$a;

    .line 15
    .line 16
    invoke-direct {v1, v2}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-static {}, LRe/y1$a;->values()[LRe/y1$a;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    array-length v3, v3

    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v5, 0x1

    .line 30
    if-lt v2, v3, :cond_2

    .line 31
    .line 32
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    const/16 v3, 0x31

    .line 37
    .line 38
    if-eq v2, v3, :cond_0

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_0
    invoke-static {}, LRe/y1$a;->values()[LRe/y1$a;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    array-length v3, v2

    .line 46
    move v6, v4

    .line 47
    move v7, v5

    .line 48
    :goto_0
    if-ge v6, v3, :cond_1

    .line 49
    .line 50
    aget-object v8, v2, v6

    .line 51
    .line 52
    add-int/lit8 v9, v7, 0x1

    .line 53
    .line 54
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    invoke-static {v7}, LRe/n;->e(C)LRe/n;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    invoke-virtual {v1, v8, v7}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    add-int/lit8 v6, v6, 0x1

    .line 66
    .line 67
    move v7, v9

    .line 68
    goto :goto_0

    .line 69
    :cond_1
    new-instance v0, LRe/k;

    .line 70
    .line 71
    invoke-direct {v0, v1}, LRe/k;-><init>(Ljava/util/EnumMap;)V

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_2
    :goto_1
    new-instance v0, LRe/k;

    .line 76
    .line 77
    invoke-direct {v0}, LRe/k;-><init>()V

    .line 78
    .line 79
    .line 80
    :goto_2
    invoke-virtual {p1}, LRe/P;->f()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v2}, LRe/O0;->g()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, LRe/c4;->j0()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, v1}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    sget-object v2, LRe/g4;->a:[I

    .line 99
    .line 100
    iget-object v3, v1, LRe/y1;->a:Ljava/util/EnumMap;

    .line 101
    .line 102
    sget-object v6, LRe/y1$a;->zza:LRe/y1$a;

    .line 103
    .line 104
    invoke-virtual {v3, v6}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    check-cast v7, LRe/A1;

    .line 109
    .line 110
    if-nez v7, :cond_3

    .line 111
    .line 112
    sget-object v7, LRe/A1;->zza:LRe/A1;

    .line 113
    .line 114
    :cond_3
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    aget v7, v2, v7

    .line 119
    .line 120
    const/4 v8, 0x3

    .line 121
    const/4 v9, 0x2

    .line 122
    iget v1, v1, LRe/y1;->b:I

    .line 123
    .line 124
    if-eq v7, v5, :cond_5

    .line 125
    .line 126
    if-eq v7, v9, :cond_4

    .line 127
    .line 128
    if-eq v7, v8, :cond_4

    .line 129
    .line 130
    sget-object v7, LRe/n;->zzi:LRe/n;

    .line 131
    .line 132
    invoke-virtual {v0, v6, v7}, LRe/k;->b(LRe/y1$a;LRe/n;)V

    .line 133
    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_4
    invoke-virtual {v0, v6, v1}, LRe/k;->a(LRe/y1$a;I)V

    .line 137
    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_5
    sget-object v7, LRe/n;->zzh:LRe/n;

    .line 141
    .line 142
    invoke-virtual {v0, v6, v7}, LRe/k;->b(LRe/y1$a;LRe/n;)V

    .line 143
    .line 144
    .line 145
    :goto_3
    sget-object v6, LRe/y1$a;->zzb:LRe/y1$a;

    .line 146
    .line 147
    invoke-virtual {v3, v6}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    check-cast v3, LRe/A1;

    .line 152
    .line 153
    if-nez v3, :cond_6

    .line 154
    .line 155
    sget-object v3, LRe/A1;->zza:LRe/A1;

    .line 156
    .line 157
    :cond_6
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    aget v2, v2, v3

    .line 162
    .line 163
    if-eq v2, v5, :cond_8

    .line 164
    .line 165
    if-eq v2, v9, :cond_7

    .line 166
    .line 167
    if-eq v2, v8, :cond_7

    .line 168
    .line 169
    sget-object v1, LRe/n;->zzi:LRe/n;

    .line 170
    .line 171
    invoke-virtual {v0, v6, v1}, LRe/k;->b(LRe/y1$a;LRe/n;)V

    .line 172
    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_7
    invoke-virtual {v0, v6, v1}, LRe/k;->a(LRe/y1$a;I)V

    .line 176
    .line 177
    .line 178
    goto :goto_4

    .line 179
    :cond_8
    sget-object v1, LRe/n;->zzh:LRe/n;

    .line 180
    .line 181
    invoke-virtual {v0, v6, v1}, LRe/k;->b(LRe/y1$a;LRe/n;)V

    .line 182
    .line 183
    .line 184
    :goto_4
    invoke-virtual {p1}, LRe/P;->f()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    invoke-virtual {v2}, LRe/O0;->g()V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0}, LRe/c4;->j0()V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0, v1}, LRe/c4;->W(Ljava/lang/String;)LRe/y;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    invoke-virtual {p0, v1}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    invoke-virtual {p0, v1, v2, v3, v0}, LRe/c4;->d(Ljava/lang/String;LRe/y;LRe/y1;LRe/k;)LRe/y;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    iget-object v2, v1, LRe/y;->c:Ljava/lang/Boolean;

    .line 211
    .line 212
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 220
    .line 221
    .line 222
    iget-object v3, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 223
    .line 224
    check-cast v3, Lcom/google/android/gms/internal/measurement/O1;

    .line 225
    .line 226
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/measurement/O1;->p0(Lcom/google/android/gms/internal/measurement/O1;Z)V

    .line 227
    .line 228
    .line 229
    iget-object v1, v1, LRe/y;->d:Ljava/lang/String;

    .line 230
    .line 231
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    if-nez v2, :cond_9

    .line 236
    .line 237
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 238
    .line 239
    .line 240
    iget-object v2, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 241
    .line 242
    check-cast v2, Lcom/google/android/gms/internal/measurement/O1;

    .line 243
    .line 244
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/measurement/O1;->B1(Lcom/google/android/gms/internal/measurement/O1;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    :cond_9
    invoke-static {p0}, LF9/k;->f(LRe/c4;)V

    .line 248
    .line 249
    .line 250
    iget-object v1, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 251
    .line 252
    check-cast v1, Lcom/google/android/gms/internal/measurement/O1;

    .line 253
    .line 254
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->c0()Lcom/google/android/gms/internal/measurement/C3;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    :cond_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 267
    .line 268
    .line 269
    move-result v2

    .line 270
    const-string v3, "_npa"

    .line 271
    .line 272
    if-eqz v2, :cond_b

    .line 273
    .line 274
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v2

    .line 278
    check-cast v2, Lcom/google/android/gms/internal/measurement/T1;

    .line 279
    .line 280
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/T1;->H()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v6

    .line 284
    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result v6

    .line 288
    if-eqz v6, :cond_a

    .line 289
    .line 290
    goto :goto_5

    .line 291
    :cond_b
    const/4 v2, 0x0

    .line 292
    :goto_5
    if-eqz v2, :cond_13

    .line 293
    .line 294
    sget-object v1, LRe/y1$a;->zzd:LRe/y1$a;

    .line 295
    .line 296
    iget-object v6, v0, LRe/k;->a:Ljava/util/EnumMap;

    .line 297
    .line 298
    invoke-virtual {v6, v1}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v6

    .line 302
    check-cast v6, LRe/n;

    .line 303
    .line 304
    if-nez v6, :cond_c

    .line 305
    .line 306
    sget-object v6, LRe/n;->zza:LRe/n;

    .line 307
    .line 308
    :cond_c
    sget-object v7, LRe/n;->zza:LRe/n;

    .line 309
    .line 310
    if-ne v6, v7, :cond_14

    .line 311
    .line 312
    iget-object v6, p0, LRe/c4;->c:LRe/o;

    .line 313
    .line 314
    invoke-static {v6}, LRe/c4;->t(LRe/Y3;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {p1}, LRe/P;->f()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v7

    .line 321
    invoke-virtual {v6, v7, v3}, LRe/o;->j0(Ljava/lang/String;Ljava/lang/String;)LRe/l4;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    if-eqz v3, :cond_f

    .line 326
    .line 327
    const-string v2, "tcf"

    .line 328
    .line 329
    iget-object v3, v3, LRe/l4;->b:Ljava/lang/String;

    .line 330
    .line 331
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v2

    .line 335
    if-eqz v2, :cond_d

    .line 336
    .line 337
    sget-object v2, LRe/n;->zzg:LRe/n;

    .line 338
    .line 339
    invoke-virtual {v0, v1, v2}, LRe/k;->b(LRe/y1$a;LRe/n;)V

    .line 340
    .line 341
    .line 342
    goto/16 :goto_7

    .line 343
    .line 344
    :cond_d
    const-string v2, "app"

    .line 345
    .line 346
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 347
    .line 348
    .line 349
    move-result v2

    .line 350
    if-eqz v2, :cond_e

    .line 351
    .line 352
    sget-object v2, LRe/n;->zzf:LRe/n;

    .line 353
    .line 354
    invoke-virtual {v0, v1, v2}, LRe/k;->b(LRe/y1$a;LRe/n;)V

    .line 355
    .line 356
    .line 357
    goto/16 :goto_7

    .line 358
    .line 359
    :cond_e
    sget-object v2, LRe/n;->zzd:LRe/n;

    .line 360
    .line 361
    invoke-virtual {v0, v1, v2}, LRe/k;->b(LRe/y1$a;LRe/n;)V

    .line 362
    .line 363
    .line 364
    goto/16 :goto_7

    .line 365
    .line 366
    :cond_f
    invoke-virtual {p1}, LRe/P;->U()Ljava/lang/Boolean;

    .line 367
    .line 368
    .line 369
    move-result-object v3

    .line 370
    if-eqz v3, :cond_12

    .line 371
    .line 372
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 373
    .line 374
    .line 375
    move-result v6

    .line 376
    if-eqz v6, :cond_10

    .line 377
    .line 378
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/T1;->C()J

    .line 379
    .line 380
    .line 381
    move-result-wide v6

    .line 382
    const-wide/16 v8, 0x1

    .line 383
    .line 384
    cmp-long v6, v6, v8

    .line 385
    .line 386
    if-nez v6, :cond_12

    .line 387
    .line 388
    :cond_10
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 389
    .line 390
    .line 391
    move-result v3

    .line 392
    if-nez v3, :cond_11

    .line 393
    .line 394
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/T1;->C()J

    .line 395
    .line 396
    .line 397
    move-result-wide v2

    .line 398
    const-wide/16 v6, 0x0

    .line 399
    .line 400
    cmp-long v2, v2, v6

    .line 401
    .line 402
    if-eqz v2, :cond_11

    .line 403
    .line 404
    goto :goto_6

    .line 405
    :cond_11
    sget-object v2, LRe/n;->zzd:LRe/n;

    .line 406
    .line 407
    invoke-virtual {v0, v1, v2}, LRe/k;->b(LRe/y1$a;LRe/n;)V

    .line 408
    .line 409
    .line 410
    goto :goto_7

    .line 411
    :cond_12
    :goto_6
    sget-object v2, LRe/n;->zzf:LRe/n;

    .line 412
    .line 413
    invoke-virtual {v0, v1, v2}, LRe/k;->b(LRe/y1$a;LRe/n;)V

    .line 414
    .line 415
    .line 416
    goto :goto_7

    .line 417
    :cond_13
    invoke-virtual {p1}, LRe/P;->f()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v1

    .line 421
    invoke-virtual {p0, v1, v0}, LRe/c4;->c(Ljava/lang/String;LRe/k;)I

    .line 422
    .line 423
    .line 424
    move-result v1

    .line 425
    invoke-static {}, Lcom/google/android/gms/internal/measurement/T1;->F()Lcom/google/android/gms/internal/measurement/T1$a;

    .line 426
    .line 427
    .line 428
    move-result-object v2

    .line 429
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 430
    .line 431
    .line 432
    iget-object v6, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 433
    .line 434
    check-cast v6, Lcom/google/android/gms/internal/measurement/T1;

    .line 435
    .line 436
    invoke-static {v6, v3}, Lcom/google/android/gms/internal/measurement/T1;->w(Lcom/google/android/gms/internal/measurement/T1;Ljava/lang/String;)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {p0}, LRe/c4;->b()Lse/a;

    .line 440
    .line 441
    .line 442
    move-result-object v3

    .line 443
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 444
    .line 445
    .line 446
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 447
    .line 448
    .line 449
    move-result-wide v6

    .line 450
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 451
    .line 452
    .line 453
    iget-object v3, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 454
    .line 455
    check-cast v3, Lcom/google/android/gms/internal/measurement/T1;

    .line 456
    .line 457
    invoke-static {v3, v6, v7}, Lcom/google/android/gms/internal/measurement/T1;->A(Lcom/google/android/gms/internal/measurement/T1;J)V

    .line 458
    .line 459
    .line 460
    int-to-long v6, v1

    .line 461
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 462
    .line 463
    .line 464
    iget-object v3, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 465
    .line 466
    check-cast v3, Lcom/google/android/gms/internal/measurement/T1;

    .line 467
    .line 468
    invoke-static {v3, v6, v7}, Lcom/google/android/gms/internal/measurement/T1;->v(Lcom/google/android/gms/internal/measurement/T1;J)V

    .line 469
    .line 470
    .line 471
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 472
    .line 473
    .line 474
    move-result-object v2

    .line 475
    check-cast v2, Lcom/google/android/gms/internal/measurement/T1;

    .line 476
    .line 477
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 478
    .line 479
    .line 480
    iget-object v3, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 481
    .line 482
    check-cast v3, Lcom/google/android/gms/internal/measurement/O1;

    .line 483
    .line 484
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/measurement/O1;->E(Lcom/google/android/gms/internal/measurement/O1;Lcom/google/android/gms/internal/measurement/T1;)V

    .line 485
    .line 486
    .line 487
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 488
    .line 489
    .line 490
    move-result-object v2

    .line 491
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 492
    .line 493
    .line 494
    move-result-object v1

    .line 495
    const-string v3, "Setting user property"

    .line 496
    .line 497
    const-string v6, "non_personalized_ads(_npa)"

    .line 498
    .line 499
    iget-object v2, v2, LRe/m0;->H:LRe/o0;

    .line 500
    .line 501
    invoke-virtual {v2, v3, v6, v1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 502
    .line 503
    .line 504
    :cond_14
    :goto_7
    invoke-virtual {v0}, LRe/k;->toString()Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v0

    .line 508
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 509
    .line 510
    .line 511
    iget-object v1, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 512
    .line 513
    check-cast v1, Lcom/google/android/gms/internal/measurement/O1;

    .line 514
    .line 515
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/measurement/O1;->r1(Lcom/google/android/gms/internal/measurement/O1;Ljava/lang/String;)V

    .line 516
    .line 517
    .line 518
    iget-object p0, p0, LRe/c4;->a:LRe/G0;

    .line 519
    .line 520
    invoke-virtual {p1}, LRe/P;->f()Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object p1

    .line 524
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 525
    .line 526
    .line 527
    invoke-virtual {p0, p1}, LRe/G0;->G(Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    invoke-virtual {p0, p1}, LRe/G0;->y(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/q1;

    .line 531
    .line 532
    .line 533
    move-result-object p0

    .line 534
    if-nez p0, :cond_15

    .line 535
    .line 536
    goto :goto_8

    .line 537
    :cond_15
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/q1;->z()Z

    .line 538
    .line 539
    .line 540
    move-result p1

    .line 541
    if-eqz p1, :cond_17

    .line 542
    .line 543
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/q1;->y()Z

    .line 544
    .line 545
    .line 546
    move-result p0

    .line 547
    if-eqz p0, :cond_16

    .line 548
    .line 549
    goto :goto_8

    .line 550
    :cond_16
    move p0, v4

    .line 551
    goto :goto_9

    .line 552
    :cond_17
    :goto_8
    move p0, v5

    .line 553
    :goto_9
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/O1$a;->v()Ljava/util/List;

    .line 554
    .line 555
    .line 556
    move-result-object p1

    .line 557
    move v0, v4

    .line 558
    :goto_a
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 559
    .line 560
    .line 561
    move-result v1

    .line 562
    if-ge v0, v1, :cond_1f

    .line 563
    .line 564
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 565
    .line 566
    .line 567
    move-result-object v1

    .line 568
    check-cast v1, Lcom/google/android/gms/internal/measurement/J1;

    .line 569
    .line 570
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/J1;->I()Ljava/lang/String;

    .line 571
    .line 572
    .line 573
    move-result-object v1

    .line 574
    const-string v2, "_tcf"

    .line 575
    .line 576
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 577
    .line 578
    .line 579
    move-result v1

    .line 580
    if-eqz v1, :cond_1e

    .line 581
    .line 582
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 583
    .line 584
    .line 585
    move-result-object p1

    .line 586
    check-cast p1, Lcom/google/android/gms/internal/measurement/J1;

    .line 587
    .line 588
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 589
    .line 590
    .line 591
    move-result-object p1

    .line 592
    check-cast p1, Lcom/google/android/gms/internal/measurement/J1$a;

    .line 593
    .line 594
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/J1$a;->s()Ljava/util/List;

    .line 595
    .line 596
    .line 597
    move-result-object v1

    .line 598
    move v2, v4

    .line 599
    :goto_b
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 600
    .line 601
    .line 602
    move-result v3

    .line 603
    if-ge v2, v3, :cond_1d

    .line 604
    .line 605
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    move-result-object v3

    .line 609
    check-cast v3, Lcom/google/android/gms/internal/measurement/L1;

    .line 610
    .line 611
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 612
    .line 613
    .line 614
    move-result-object v3

    .line 615
    const-string v6, "_tcfd"

    .line 616
    .line 617
    invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 618
    .line 619
    .line 620
    move-result v3

    .line 621
    if-eqz v3, :cond_1c

    .line 622
    .line 623
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 624
    .line 625
    .line 626
    move-result-object v1

    .line 627
    check-cast v1, Lcom/google/android/gms/internal/measurement/L1;

    .line 628
    .line 629
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/L1;->K()Ljava/lang/String;

    .line 630
    .line 631
    .line 632
    move-result-object v1

    .line 633
    if-eqz p0, :cond_1b

    .line 634
    .line 635
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 636
    .line 637
    .line 638
    move-result p0

    .line 639
    const/4 v3, 0x4

    .line 640
    if-gt p0, v3, :cond_18

    .line 641
    .line 642
    goto :goto_e

    .line 643
    :cond_18
    invoke-virtual {v1}, Ljava/lang/String;->toCharArray()[C

    .line 644
    .line 645
    .line 646
    move-result-object p0

    .line 647
    move v1, v5

    .line 648
    :goto_c
    const/16 v7, 0x40

    .line 649
    .line 650
    const-string v8, "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_"

    .line 651
    .line 652
    if-ge v1, v7, :cond_1a

    .line 653
    .line 654
    aget-char v7, p0, v3

    .line 655
    .line 656
    invoke-virtual {v8, v1}, Ljava/lang/String;->charAt(I)C

    .line 657
    .line 658
    .line 659
    move-result v9

    .line 660
    if-ne v7, v9, :cond_19

    .line 661
    .line 662
    move v4, v1

    .line 663
    goto :goto_d

    .line 664
    :cond_19
    add-int/lit8 v1, v1, 0x1

    .line 665
    .line 666
    goto :goto_c

    .line 667
    :cond_1a
    :goto_d
    or-int/lit8 v1, v4, 0x1

    .line 668
    .line 669
    invoke-virtual {v8, v1}, Ljava/lang/String;->charAt(I)C

    .line 670
    .line 671
    .line 672
    move-result v1

    .line 673
    aput-char v1, p0, v3

    .line 674
    .line 675
    invoke-static {p0}, Ljava/lang/String;->valueOf([C)Ljava/lang/String;

    .line 676
    .line 677
    .line 678
    move-result-object v1

    .line 679
    :cond_1b
    :goto_e
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 680
    .line 681
    .line 682
    move-result-object p0

    .line 683
    invoke-virtual {p0, v6}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 684
    .line 685
    .line 686
    invoke-virtual {p0, v1}, Lcom/google/android/gms/internal/measurement/L1$a;->o(Ljava/lang/String;)V

    .line 687
    .line 688
    .line 689
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 690
    .line 691
    .line 692
    iget-object v1, p1, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 693
    .line 694
    check-cast v1, Lcom/google/android/gms/internal/measurement/J1;

    .line 695
    .line 696
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 697
    .line 698
    .line 699
    move-result-object p0

    .line 700
    check-cast p0, Lcom/google/android/gms/internal/measurement/L1;

    .line 701
    .line 702
    invoke-static {v1, v2, p0}, Lcom/google/android/gms/internal/measurement/J1;->y(Lcom/google/android/gms/internal/measurement/J1;ILcom/google/android/gms/internal/measurement/L1;)V

    .line 703
    .line 704
    .line 705
    goto :goto_f

    .line 706
    :cond_1c
    add-int/lit8 v2, v2, 0x1

    .line 707
    .line 708
    goto :goto_b

    .line 709
    :cond_1d
    :goto_f
    invoke-virtual {p2, v0, p1}, Lcom/google/android/gms/internal/measurement/O1$a;->m(ILcom/google/android/gms/internal/measurement/J1$a;)V

    .line 710
    .line 711
    .line 712
    return-void

    .line 713
    :cond_1e
    add-int/lit8 v0, v0, 0x1

    .line 714
    .line 715
    goto/16 :goto_a

    .line 716
    .line 717
    :cond_1f
    return-void
.end method

.method public final u(LRe/i4;LRe/k4;)V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const-string v3, "_id"

    .line 8
    .line 9
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-virtual {v4}, LRe/O0;->g()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, LRe/c4;->j0()V

    .line 17
    .line 18
    .line 19
    invoke-static {v2}, LRe/c4;->f0(LRe/k4;)Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-nez v4, :cond_0

    .line 24
    .line 25
    goto/16 :goto_0

    .line 26
    .line 27
    :cond_0
    iget-boolean v4, v2, LRe/k4;->h:Z

    .line 28
    .line 29
    if-nez v4, :cond_1

    .line 30
    .line 31
    invoke-virtual {v1, v2}, LRe/c4;->e(LRe/k4;)LRe/P;

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    iget-object v5, v0, LRe/i4;->b:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v4, v5}, LRe/o4;->a0(Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    const/4 v4, 0x1

    .line 46
    const/16 v5, 0x18

    .line 47
    .line 48
    iget-object v9, v1, LRe/c4;->l0:LK2/K;

    .line 49
    .line 50
    const/4 v6, 0x0

    .line 51
    iget-object v7, v0, LRe/i4;->b:Ljava/lang/String;

    .line 52
    .line 53
    if-eqz v8, :cond_3

    .line 54
    .line 55
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 59
    .line 60
    .line 61
    invoke-static {v5, v7, v4}, LRe/o4;->x(ILjava/lang/String;Z)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    if-eqz v7, :cond_2

    .line 66
    .line 67
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    :cond_2
    move v11, v6

    .line 72
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 73
    .line 74
    .line 75
    iget-object v7, v2, LRe/k4;->a:Ljava/lang/String;

    .line 76
    .line 77
    move-object v6, v9

    .line 78
    const-string v9, "_ev"

    .line 79
    .line 80
    invoke-static/range {v6 .. v11}, LRe/o4;->A(LRe/n4;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_3
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    invoke-virtual {v0}, LRe/i4;->a()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    invoke-virtual {v8, v10, v7}, LRe/o4;->m(Ljava/lang/Object;Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    move-result v11

    .line 96
    if-eqz v11, :cond_6

    .line 97
    .line 98
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 102
    .line 103
    .line 104
    invoke-static {v5, v7, v4}, LRe/o4;->x(ILjava/lang/String;Z)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v13

    .line 108
    invoke-virtual {v0}, LRe/i4;->a()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    if-eqz v0, :cond_5

    .line 113
    .line 114
    instance-of v3, v0, Ljava/lang/String;

    .line 115
    .line 116
    if-nez v3, :cond_4

    .line 117
    .line 118
    instance-of v3, v0, Ljava/lang/CharSequence;

    .line 119
    .line 120
    if-eqz v3, :cond_5

    .line 121
    .line 122
    :cond_4
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    :cond_5
    move v14, v6

    .line 131
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 132
    .line 133
    .line 134
    iget-object v10, v2, LRe/k4;->a:Ljava/lang/String;

    .line 135
    .line 136
    const-string v12, "_ev"

    .line 137
    .line 138
    invoke-static/range {v9 .. v14}, LRe/o4;->A(LRe/n4;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :cond_6
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    invoke-virtual {v0}, LRe/i4;->a()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    invoke-virtual {v4, v5, v7}, LRe/o4;->g0(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v16

    .line 154
    if-nez v16, :cond_7

    .line 155
    .line 156
    :goto_0
    return-void

    .line 157
    :cond_7
    const-string v4, "_sid"

    .line 158
    .line 159
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    const-wide/16 v17, 0x0

    .line 164
    .line 165
    iget-object v11, v2, LRe/k4;->a:Ljava/lang/String;

    .line 166
    .line 167
    if-eqz v5, :cond_b

    .line 168
    .line 169
    invoke-static {v11}, Lne/m;->h(Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    iget-object v5, v1, LRe/c4;->c:LRe/o;

    .line 173
    .line 174
    invoke-static {v5}, LRe/c4;->t(LRe/Y3;)V

    .line 175
    .line 176
    .line 177
    const-string v8, "_sno"

    .line 178
    .line 179
    invoke-virtual {v5, v11, v8}, LRe/o;->j0(Ljava/lang/String;Ljava/lang/String;)LRe/l4;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    if-eqz v5, :cond_8

    .line 184
    .line 185
    iget-object v8, v5, LRe/l4;->e:Ljava/lang/Object;

    .line 186
    .line 187
    instance-of v10, v8, Ljava/lang/Long;

    .line 188
    .line 189
    if-eqz v10, :cond_8

    .line 190
    .line 191
    check-cast v8, Ljava/lang/Long;

    .line 192
    .line 193
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 194
    .line 195
    .line 196
    move-result-wide v12

    .line 197
    goto :goto_1

    .line 198
    :cond_8
    if-eqz v5, :cond_9

    .line 199
    .line 200
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 201
    .line 202
    .line 203
    move-result-object v8

    .line 204
    iget-object v5, v5, LRe/l4;->e:Ljava/lang/Object;

    .line 205
    .line 206
    iget-object v8, v8, LRe/m0;->j:LRe/o0;

    .line 207
    .line 208
    const-string v10, "Retrieved last session number from database does not contain a valid (long) value"

    .line 209
    .line 210
    invoke-virtual {v8, v5, v10}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    :cond_9
    iget-object v5, v1, LRe/c4;->c:LRe/o;

    .line 214
    .line 215
    invoke-static {v5}, LRe/c4;->t(LRe/Y3;)V

    .line 216
    .line 217
    .line 218
    const-string v8, "events"

    .line 219
    .line 220
    const-string v10, "_s"

    .line 221
    .line 222
    invoke-virtual {v5, v8, v11, v10}, LRe/o;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LRe/C;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    if-eqz v5, :cond_a

    .line 227
    .line 228
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 229
    .line 230
    .line 231
    move-result-object v8

    .line 232
    iget-wide v12, v5, LRe/C;->c:J

    .line 233
    .line 234
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    iget-object v8, v8, LRe/m0;->H:LRe/o0;

    .line 239
    .line 240
    const-string v10, "Backfill the session number. Last used session number"

    .line 241
    .line 242
    invoke-virtual {v8, v5, v10}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    goto :goto_1

    .line 246
    :cond_a
    move-wide/from16 v12, v17

    .line 247
    .line 248
    :goto_1
    const-wide/16 v14, 0x1

    .line 249
    .line 250
    add-long/2addr v12, v14

    .line 251
    new-instance v19, LRe/i4;

    .line 252
    .line 253
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 254
    .line 255
    .line 256
    move-result-object v22

    .line 257
    iget-wide v12, v0, LRe/i4;->c:J

    .line 258
    .line 259
    iget-object v5, v0, LRe/i4;->f:Ljava/lang/String;

    .line 260
    .line 261
    const-string v23, "_sno"

    .line 262
    .line 263
    move-object/from16 v24, v5

    .line 264
    .line 265
    move-wide/from16 v20, v12

    .line 266
    .line 267
    invoke-direct/range {v19 .. v24}, LRe/i4;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    move-object/from16 v5, v19

    .line 271
    .line 272
    invoke-virtual {v1, v5, v2}, LRe/c4;->u(LRe/i4;LRe/k4;)V

    .line 273
    .line 274
    .line 275
    :cond_b
    new-instance v10, LRe/l4;

    .line 276
    .line 277
    invoke-static {v11}, Lne/m;->h(Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    iget-object v12, v0, LRe/i4;->f:Ljava/lang/String;

    .line 281
    .line 282
    invoke-static {v12}, Lne/m;->h(Ljava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    iget-object v13, v0, LRe/i4;->b:Ljava/lang/String;

    .line 286
    .line 287
    iget-wide v14, v0, LRe/i4;->c:J

    .line 288
    .line 289
    invoke-direct/range {v10 .. v16}, LRe/l4;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    move-object/from16 v0, v16

    .line 293
    .line 294
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 295
    .line 296
    .line 297
    move-result-object v5

    .line 298
    iget-object v8, v1, LRe/c4;->x:LRe/R0;

    .line 299
    .line 300
    iget-object v12, v8, LRe/R0;->y:LRe/f0;

    .line 301
    .line 302
    iget-object v13, v10, LRe/l4;->c:Ljava/lang/String;

    .line 303
    .line 304
    invoke-virtual {v12, v13}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v12

    .line 308
    iget-object v5, v5, LRe/m0;->H:LRe/o0;

    .line 309
    .line 310
    const-string v14, "Setting user property"

    .line 311
    .line 312
    invoke-virtual {v5, v14, v12, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 313
    .line 314
    .line 315
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 316
    .line 317
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v0}, LRe/o;->v0()V

    .line 321
    .line 322
    .line 323
    :try_start_0
    invoke-virtual {v3, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 327
    iget-object v5, v10, LRe/l4;->e:Ljava/lang/Object;

    .line 328
    .line 329
    if-eqz v0, :cond_c

    .line 330
    .line 331
    :try_start_1
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 332
    .line 333
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v0, v11, v3}, LRe/o;->j0(Ljava/lang/String;Ljava/lang/String;)LRe/l4;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    if-eqz v0, :cond_c

    .line 341
    .line 342
    iget-object v0, v0, LRe/l4;->e:Ljava/lang/Object;

    .line 343
    .line 344
    invoke-virtual {v5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 345
    .line 346
    .line 347
    move-result v0

    .line 348
    if-nez v0, :cond_c

    .line 349
    .line 350
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 351
    .line 352
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 353
    .line 354
    .line 355
    const-string v3, "_lair"

    .line 356
    .line 357
    invoke-virtual {v0, v11, v3}, LRe/o;->o0(Ljava/lang/String;Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    goto :goto_2

    .line 361
    :catchall_0
    move-exception v0

    .line 362
    goto/16 :goto_5

    .line 363
    .line 364
    :cond_c
    :goto_2
    invoke-virtual {v1, v2}, LRe/c4;->e(LRe/k4;)LRe/P;

    .line 365
    .line 366
    .line 367
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 368
    .line 369
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 370
    .line 371
    .line 372
    invoke-virtual {v0, v10}, LRe/o;->R(LRe/l4;)Z

    .line 373
    .line 374
    .line 375
    move-result v0

    .line 376
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    move-result v3

    .line 380
    if-eqz v3, :cond_e

    .line 381
    .line 382
    iget-object v3, v1, LRe/c4;->g:LRe/j4;

    .line 383
    .line 384
    invoke-static {v3}, LRe/c4;->t(LRe/Y3;)V

    .line 385
    .line 386
    .line 387
    iget-object v4, v2, LRe/k4;->Y:Ljava/lang/String;

    .line 388
    .line 389
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 390
    .line 391
    .line 392
    move-result v7

    .line 393
    if-eqz v7, :cond_d

    .line 394
    .line 395
    :goto_3
    move-wide/from16 v3, v17

    .line 396
    .line 397
    goto :goto_4

    .line 398
    :cond_d
    const-string v7, "UTF-8"

    .line 399
    .line 400
    invoke-static {v7}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 401
    .line 402
    .line 403
    move-result-object v7

    .line 404
    invoke-virtual {v4, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 405
    .line 406
    .line 407
    move-result-object v4

    .line 408
    invoke-virtual {v3, v4}, LRe/j4;->q([B)J

    .line 409
    .line 410
    .line 411
    move-result-wide v17

    .line 412
    goto :goto_3

    .line 413
    :goto_4
    iget-object v7, v1, LRe/c4;->c:LRe/o;

    .line 414
    .line 415
    invoke-static {v7}, LRe/c4;->t(LRe/Y3;)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {v7, v11}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 419
    .line 420
    .line 421
    move-result-object v7

    .line 422
    if-eqz v7, :cond_e

    .line 423
    .line 424
    invoke-virtual {v7, v3, v4}, LRe/P;->S(J)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v7}, LRe/P;->m()Z

    .line 428
    .line 429
    .line 430
    move-result v3

    .line 431
    if-eqz v3, :cond_e

    .line 432
    .line 433
    iget-object v3, v1, LRe/c4;->c:LRe/o;

    .line 434
    .line 435
    invoke-static {v3}, LRe/c4;->t(LRe/Y3;)V

    .line 436
    .line 437
    .line 438
    invoke-virtual {v3, v7, v6}, LRe/o;->D(LRe/P;Z)V

    .line 439
    .line 440
    .line 441
    :cond_e
    iget-object v3, v1, LRe/c4;->c:LRe/o;

    .line 442
    .line 443
    invoke-static {v3}, LRe/c4;->t(LRe/Y3;)V

    .line 444
    .line 445
    .line 446
    invoke-virtual {v3}, LRe/o;->z0()V

    .line 447
    .line 448
    .line 449
    if-nez v0, :cond_f

    .line 450
    .line 451
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 452
    .line 453
    .line 454
    move-result-object v0

    .line 455
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 456
    .line 457
    const-string v3, "Too many unique user properties are set. Ignoring user property"

    .line 458
    .line 459
    iget-object v4, v8, LRe/R0;->y:LRe/f0;

    .line 460
    .line 461
    invoke-virtual {v4, v13}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v4

    .line 465
    invoke-virtual {v0, v3, v4, v5}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v1}, LRe/c4;->h0()LRe/o4;

    .line 469
    .line 470
    .line 471
    iget-object v10, v2, LRe/k4;->a:Ljava/lang/String;

    .line 472
    .line 473
    const/16 v11, 0x9

    .line 474
    .line 475
    const/4 v12, 0x0

    .line 476
    const/4 v13, 0x0

    .line 477
    const/4 v14, 0x0

    .line 478
    invoke-static/range {v9 .. v14}, LRe/o4;->A(LRe/n4;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 479
    .line 480
    .line 481
    :cond_f
    iget-object v0, v1, LRe/c4;->c:LRe/o;

    .line 482
    .line 483
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 484
    .line 485
    .line 486
    invoke-virtual {v0}, LRe/o;->x0()V

    .line 487
    .line 488
    .line 489
    return-void

    .line 490
    :goto_5
    iget-object v1, v1, LRe/c4;->c:LRe/o;

    .line 491
    .line 492
    invoke-static {v1}, LRe/c4;->t(LRe/Y3;)V

    .line 493
    .line 494
    .line 495
    invoke-virtual {v1}, LRe/o;->x0()V

    .line 496
    .line 497
    .line 498
    throw v0
.end method

.method public final x(Lcom/google/android/gms/internal/measurement/O1$a;JZ)V
    .locals 9

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    const-string v0, "_se"

    .line 4
    .line 5
    :goto_0
    move-object v4, v0

    .line 6
    goto :goto_1

    .line 7
    :cond_0
    const-string v0, "_lte"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :goto_1
    iget-object v0, p0, LRe/c4;->c:LRe/o;

    .line 11
    .line 12
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1$a;->f0()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1, v4}, LRe/o;->j0(Ljava/lang/String;Ljava/lang/String;)LRe/l4;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    iget-object v0, v0, LRe/l4;->e:Ljava/lang/Object;

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_1
    new-instance v1, LRe/l4;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1$a;->f0()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {p0}, LRe/c4;->b()Lse/a;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 44
    .line 45
    .line 46
    move-result-wide v5

    .line 47
    check-cast v0, Ljava/lang/Long;

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 50
    .line 51
    .line 52
    move-result-wide v7

    .line 53
    add-long/2addr v7, p2

    .line 54
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    const-string v3, "auto"

    .line 59
    .line 60
    invoke-direct/range {v1 .. v7}, LRe/l4;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_2
    :goto_2
    new-instance v1, LRe/l4;

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1$a;->f0()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {p0}, LRe/c4;->b()Lse/a;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 78
    .line 79
    .line 80
    move-result-wide v5

    .line 81
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    const-string v3, "auto"

    .line 86
    .line 87
    invoke-direct/range {v1 .. v7}, LRe/l4;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :goto_3
    invoke-static {}, Lcom/google/android/gms/internal/measurement/T1;->F()Lcom/google/android/gms/internal/measurement/T1$a;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 95
    .line 96
    .line 97
    iget-object v2, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 98
    .line 99
    check-cast v2, Lcom/google/android/gms/internal/measurement/T1;

    .line 100
    .line 101
    invoke-static {v2, v4}, Lcom/google/android/gms/internal/measurement/T1;->w(Lcom/google/android/gms/internal/measurement/T1;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, LRe/c4;->b()Lse/a;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 112
    .line 113
    .line 114
    move-result-wide v2

    .line 115
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 116
    .line 117
    .line 118
    iget-object v5, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 119
    .line 120
    check-cast v5, Lcom/google/android/gms/internal/measurement/T1;

    .line 121
    .line 122
    invoke-static {v5, v2, v3}, Lcom/google/android/gms/internal/measurement/T1;->A(Lcom/google/android/gms/internal/measurement/T1;J)V

    .line 123
    .line 124
    .line 125
    iget-object v2, v1, LRe/l4;->e:Ljava/lang/Object;

    .line 126
    .line 127
    move-object v3, v2

    .line 128
    check-cast v3, Ljava/lang/Long;

    .line 129
    .line 130
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 131
    .line 132
    .line 133
    move-result-wide v5

    .line 134
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 135
    .line 136
    .line 137
    iget-object v3, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 138
    .line 139
    check-cast v3, Lcom/google/android/gms/internal/measurement/T1;

    .line 140
    .line 141
    invoke-static {v3, v5, v6}, Lcom/google/android/gms/internal/measurement/T1;->v(Lcom/google/android/gms/internal/measurement/T1;J)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    check-cast v0, Lcom/google/android/gms/internal/measurement/T1;

    .line 149
    .line 150
    invoke-static {p1, v4}, LRe/j4;->p(Lcom/google/android/gms/internal/measurement/O1$a;Ljava/lang/String;)I

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-ltz v3, :cond_3

    .line 155
    .line 156
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 157
    .line 158
    .line 159
    iget-object p1, p1, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 160
    .line 161
    check-cast p1, Lcom/google/android/gms/internal/measurement/O1;

    .line 162
    .line 163
    invoke-static {p1, v3, v0}, Lcom/google/android/gms/internal/measurement/O1;->y(Lcom/google/android/gms/internal/measurement/O1;ILcom/google/android/gms/internal/measurement/T1;)V

    .line 164
    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_3
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 168
    .line 169
    .line 170
    iget-object p1, p1, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 171
    .line 172
    check-cast p1, Lcom/google/android/gms/internal/measurement/O1;

    .line 173
    .line 174
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/measurement/O1;->E(Lcom/google/android/gms/internal/measurement/O1;Lcom/google/android/gms/internal/measurement/T1;)V

    .line 175
    .line 176
    .line 177
    :goto_4
    const-wide/16 v3, 0x0

    .line 178
    .line 179
    cmp-long p1, p2, v3

    .line 180
    .line 181
    if-lez p1, :cond_5

    .line 182
    .line 183
    iget-object p1, p0, LRe/c4;->c:LRe/o;

    .line 184
    .line 185
    invoke-static {p1}, LRe/c4;->t(LRe/Y3;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1, v1}, LRe/o;->R(LRe/l4;)Z

    .line 189
    .line 190
    .line 191
    if-eqz p4, :cond_4

    .line 192
    .line 193
    const-string p1, "session-scoped"

    .line 194
    .line 195
    goto :goto_5

    .line 196
    :cond_4
    const-string p1, "lifetime"

    .line 197
    .line 198
    :goto_5
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    const-string p2, "Updated engagement user property. scope, value"

    .line 203
    .line 204
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 205
    .line 206
    invoke-virtual {p0, p2, p1, v2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    :cond_5
    return-void
.end method

.method public final y(Ljava/lang/String;ILjava/io/IOException;[BLjava/util/Map;)V
    .locals 8

    .line 1
    iget-object v0, p0, LRe/c4;->b:LRe/p0;

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, LRe/O0;->g()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LRe/c4;->j0()V

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    if-nez p4, :cond_0

    .line 18
    .line 19
    :try_start_0
    new-array p4, v1, [B

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto/16 :goto_8

    .line 24
    .line 25
    :cond_0
    :goto_0
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iget-object v2, v2, LRe/m0;->H:LRe/o0;

    .line 30
    .line 31
    const-string v3, "onConfigFetched. Response size"

    .line 32
    .line 33
    array-length v4, p4

    .line 34
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v2, v4, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v2, p0, LRe/c4;->c:LRe/o;

    .line 42
    .line 43
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2}, LRe/o;->v0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    :try_start_1
    iget-object v2, p0, LRe/c4;->c:LRe/o;

    .line 50
    .line 51
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, p1}, LRe/o;->h0(Ljava/lang/String;)LRe/P;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    const/16 v3, 0xc8

    .line 59
    .line 60
    const/16 v4, 0x130

    .line 61
    .line 62
    if-eq p2, v3, :cond_1

    .line 63
    .line 64
    const/16 v3, 0xcc

    .line 65
    .line 66
    if-eq p2, v3, :cond_1

    .line 67
    .line 68
    if-ne p2, v4, :cond_2

    .line 69
    .line 70
    :cond_1
    if-nez p3, :cond_2

    .line 71
    .line 72
    const/4 v3, 0x1

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    move v3, v1

    .line 75
    :goto_1
    if-nez v2, :cond_3

    .line 76
    .line 77
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    iget-object p2, p2, LRe/m0;->j:LRe/o0;

    .line 82
    .line 83
    const-string p3, "App does not exist in onConfigFetched. appId"

    .line 84
    .line 85
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p2, p1, p3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 90
    .line 91
    .line 92
    goto/16 :goto_6

    .line 93
    .line 94
    :catchall_1
    move-exception p1

    .line 95
    goto/16 :goto_7

    .line 96
    .line 97
    :cond_3
    iget-object v5, p0, LRe/c4;->a:LRe/G0;

    .line 98
    .line 99
    const/16 v6, 0x194

    .line 100
    .line 101
    const/4 v7, 0x0

    .line 102
    if-nez v3, :cond_7

    .line 103
    .line 104
    if-ne p2, v6, :cond_4

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_4
    :try_start_2
    invoke-virtual {p0}, LRe/c4;->b()Lse/a;

    .line 108
    .line 109
    .line 110
    move-result-object p4

    .line 111
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 115
    .line 116
    .line 117
    move-result-wide p4

    .line 118
    invoke-virtual {v2, p4, p5}, LRe/P;->L(J)V

    .line 119
    .line 120
    .line 121
    iget-object p4, p0, LRe/c4;->c:LRe/o;

    .line 122
    .line 123
    invoke-static {p4}, LRe/c4;->t(LRe/Y3;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p4, v2, v1}, LRe/o;->D(LRe/P;Z)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 130
    .line 131
    .line 132
    move-result-object p4

    .line 133
    iget-object p4, p4, LRe/m0;->H:LRe/o0;

    .line 134
    .line 135
    const-string p5, "Fetching config failed. code, error"

    .line 136
    .line 137
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {p4, p5, v0, p3}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    invoke-static {v5}, LRe/c4;->t(LRe/Y3;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v5}, LRe/u1;->g()V

    .line 148
    .line 149
    .line 150
    iget-object p3, v5, LRe/G0;->y:LF/a;

    .line 151
    .line 152
    invoke-virtual {p3, p1, v7}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    iget-object p1, p0, LRe/c4;->j:LRe/t3;

    .line 156
    .line 157
    iget-object p1, p1, LRe/t3;->j:LRe/y0;

    .line 158
    .line 159
    invoke-virtual {p0}, LRe/c4;->b()Lse/a;

    .line 160
    .line 161
    .line 162
    move-result-object p3

    .line 163
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 167
    .line 168
    .line 169
    move-result-wide p3

    .line 170
    invoke-virtual {p1, p3, p4}, LRe/y0;->b(J)V

    .line 171
    .line 172
    .line 173
    const/16 p1, 0x1f7

    .line 174
    .line 175
    if-eq p2, p1, :cond_5

    .line 176
    .line 177
    const/16 p1, 0x1ad

    .line 178
    .line 179
    if-ne p2, p1, :cond_6

    .line 180
    .line 181
    :cond_5
    iget-object p1, p0, LRe/c4;->j:LRe/t3;

    .line 182
    .line 183
    iget-object p1, p1, LRe/t3;->g:LRe/y0;

    .line 184
    .line 185
    invoke-virtual {p0}, LRe/c4;->b()Lse/a;

    .line 186
    .line 187
    .line 188
    move-result-object p2

    .line 189
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 190
    .line 191
    .line 192
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 193
    .line 194
    .line 195
    move-result-wide p2

    .line 196
    invoke-virtual {p1, p2, p3}, LRe/y0;->b(J)V

    .line 197
    .line 198
    .line 199
    :cond_6
    invoke-virtual {p0}, LRe/c4;->K()V

    .line 200
    .line 201
    .line 202
    goto/16 :goto_6

    .line 203
    .line 204
    :cond_7
    :goto_2
    const-string p3, "Last-Modified"

    .line 205
    .line 206
    invoke-static {p3, p5}, LRe/c4;->n(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p3

    .line 210
    const-string v3, "ETag"

    .line 211
    .line 212
    invoke-static {v3, p5}, LRe/c4;->n(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p5

    .line 216
    if-eq p2, v6, :cond_9

    .line 217
    .line 218
    if-ne p2, v4, :cond_8

    .line 219
    .line 220
    goto :goto_3

    .line 221
    :cond_8
    invoke-static {v5}, LRe/c4;->t(LRe/Y3;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v5, p1, p3, p5, p4}, LRe/G0;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)V

    .line 225
    .line 226
    .line 227
    goto :goto_4

    .line 228
    :cond_9
    :goto_3
    invoke-static {v5}, LRe/c4;->t(LRe/Y3;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v5, p1}, LRe/G0;->z(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/t1;

    .line 232
    .line 233
    .line 234
    move-result-object p3

    .line 235
    if-nez p3, :cond_a

    .line 236
    .line 237
    invoke-static {v5}, LRe/c4;->t(LRe/Y3;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v5, p1, v7, v7, v7}, LRe/G0;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)V

    .line 241
    .line 242
    .line 243
    :cond_a
    :goto_4
    invoke-virtual {p0}, LRe/c4;->b()Lse/a;

    .line 244
    .line 245
    .line 246
    move-result-object p3

    .line 247
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 248
    .line 249
    .line 250
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 251
    .line 252
    .line 253
    move-result-wide v3

    .line 254
    invoke-virtual {v2, v3, v4}, LRe/P;->w(J)V

    .line 255
    .line 256
    .line 257
    iget-object p3, p0, LRe/c4;->c:LRe/o;

    .line 258
    .line 259
    invoke-static {p3}, LRe/c4;->t(LRe/Y3;)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {p3, v2, v1}, LRe/o;->D(LRe/P;Z)V

    .line 263
    .line 264
    .line 265
    if-ne p2, v6, :cond_b

    .line 266
    .line 267
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 268
    .line 269
    .line 270
    move-result-object p2

    .line 271
    iget-object p2, p2, LRe/m0;->l:LRe/o0;

    .line 272
    .line 273
    const-string p3, "Config not found. Using empty config. appId"

    .line 274
    .line 275
    invoke-virtual {p2, p1, p3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    goto :goto_5

    .line 279
    :cond_b
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    iget-object p1, p1, LRe/m0;->H:LRe/o0;

    .line 284
    .line 285
    const-string p3, "Successfully fetched config. Got network response. code, size"

    .line 286
    .line 287
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 288
    .line 289
    .line 290
    move-result-object p2

    .line 291
    array-length p4, p4

    .line 292
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 293
    .line 294
    .line 295
    move-result-object p4

    .line 296
    invoke-virtual {p1, p3, p2, p4}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    :goto_5
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v0}, LRe/p0;->r()Z

    .line 303
    .line 304
    .line 305
    move-result p1

    .line 306
    if-eqz p1, :cond_c

    .line 307
    .line 308
    invoke-virtual {p0}, LRe/c4;->L()Z

    .line 309
    .line 310
    .line 311
    move-result p1

    .line 312
    if-eqz p1, :cond_c

    .line 313
    .line 314
    invoke-virtual {p0}, LRe/c4;->k0()V

    .line 315
    .line 316
    .line 317
    goto :goto_6

    .line 318
    :cond_c
    invoke-virtual {p0}, LRe/c4;->Y()LRe/j;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    sget-object p2, LRe/I;->L0:LRe/S;

    .line 323
    .line 324
    invoke-virtual {p1, v7, p2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 325
    .line 326
    .line 327
    move-result p1

    .line 328
    if-eqz p1, :cond_d

    .line 329
    .line 330
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v0}, LRe/p0;->r()Z

    .line 334
    .line 335
    .line 336
    move-result p1

    .line 337
    if-eqz p1, :cond_d

    .line 338
    .line 339
    iget-object p1, p0, LRe/c4;->c:LRe/o;

    .line 340
    .line 341
    invoke-static {p1}, LRe/c4;->t(LRe/Y3;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v2}, LRe/P;->f()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object p2

    .line 348
    invoke-virtual {p1, p2}, LRe/o;->w0(Ljava/lang/String;)Z

    .line 349
    .line 350
    .line 351
    move-result p1

    .line 352
    if-eqz p1, :cond_d

    .line 353
    .line 354
    invoke-virtual {v2}, LRe/P;->f()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object p1

    .line 358
    invoke-virtual {p0, p1}, LRe/c4;->Z(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    goto :goto_6

    .line 362
    :cond_d
    invoke-virtual {p0}, LRe/c4;->K()V

    .line 363
    .line 364
    .line 365
    :goto_6
    iget-object p1, p0, LRe/c4;->c:LRe/o;

    .line 366
    .line 367
    invoke-static {p1}, LRe/c4;->t(LRe/Y3;)V

    .line 368
    .line 369
    .line 370
    invoke-virtual {p1}, LRe/o;->z0()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 371
    .line 372
    .line 373
    :try_start_3
    iget-object p1, p0, LRe/c4;->c:LRe/o;

    .line 374
    .line 375
    invoke-static {p1}, LRe/c4;->t(LRe/Y3;)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {p1}, LRe/o;->x0()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 379
    .line 380
    .line 381
    iput-boolean v1, p0, LRe/c4;->V:Z

    .line 382
    .line 383
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 384
    .line 385
    .line 386
    return-void

    .line 387
    :goto_7
    :try_start_4
    iget-object p2, p0, LRe/c4;->c:LRe/o;

    .line 388
    .line 389
    invoke-static {p2}, LRe/c4;->t(LRe/Y3;)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {p2}, LRe/o;->x0()V

    .line 393
    .line 394
    .line 395
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 396
    :goto_8
    iput-boolean v1, p0, LRe/c4;->V:Z

    .line 397
    .line 398
    invoke-virtual {p0}, LRe/c4;->I()V

    .line 399
    .line 400
    .line 401
    throw p1
.end method

.method public final z(Ljava/lang/String;LRe/k4;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, LRe/c4;->j0()V

    .line 9
    .line 10
    .line 11
    invoke-static {p2}, LRe/c4;->f0(LRe/k4;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-boolean v0, p2, LRe/k4;->h:Z

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0, p2}, LRe/c4;->e(LRe/k4;)LRe/P;

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    invoke-static {p2}, LRe/c4;->d0(LRe/k4;)Ljava/lang/Boolean;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v1, "_npa"

    .line 31
    .line 32
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const-string v1, "Falling back to manifest metadata value for ad personalization"

    .line 45
    .line 46
    iget-object p1, p1, LRe/m0;->y:LRe/o0;

    .line 47
    .line 48
    invoke-virtual {p1, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    new-instance v2, LRe/i4;

    .line 52
    .line 53
    invoke-virtual {p0}, LRe/c4;->b()Lse/a;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 61
    .line 62
    .line 63
    move-result-wide v3

    .line 64
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_2

    .line 69
    .line 70
    const-wide/16 v0, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    const-wide/16 v0, 0x0

    .line 74
    .line 75
    :goto_0
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    const-string v7, "auto"

    .line 80
    .line 81
    const-string v6, "_npa"

    .line 82
    .line 83
    invoke-direct/range {v2 .. v7}, LRe/i4;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, v2, p2}, LRe/c4;->u(LRe/i4;LRe/k4;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_3
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iget-object v1, p0, LRe/c4;->x:LRe/R0;

    .line 95
    .line 96
    iget-object v2, v1, LRe/R0;->y:LRe/f0;

    .line 97
    .line 98
    invoke-virtual {v2, p1}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    iget-object v0, v0, LRe/m0;->y:LRe/o0;

    .line 103
    .line 104
    const-string v3, "Removing user property"

    .line 105
    .line 106
    invoke-virtual {v0, v2, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, LRe/c4;->c:LRe/o;

    .line 110
    .line 111
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0}, LRe/o;->v0()V

    .line 115
    .line 116
    .line 117
    :try_start_0
    invoke-virtual {p0, p2}, LRe/c4;->e(LRe/k4;)LRe/P;

    .line 118
    .line 119
    .line 120
    const-string v0, "_id"

    .line 121
    .line 122
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 126
    iget-object p2, p2, LRe/k4;->a:Ljava/lang/String;

    .line 127
    .line 128
    if-eqz v0, :cond_4

    .line 129
    .line 130
    :try_start_1
    iget-object v0, p0, LRe/c4;->c:LRe/o;

    .line 131
    .line 132
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 133
    .line 134
    .line 135
    invoke-static {p2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    const-string v2, "_lair"

    .line 139
    .line 140
    invoke-virtual {v0, p2, v2}, LRe/o;->o0(Ljava/lang/String;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :catchall_0
    move-exception v0

    .line 145
    move-object p1, v0

    .line 146
    goto :goto_2

    .line 147
    :cond_4
    :goto_1
    iget-object v0, p0, LRe/c4;->c:LRe/o;

    .line 148
    .line 149
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 150
    .line 151
    .line 152
    invoke-static {p2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0, p2, p1}, LRe/o;->o0(Ljava/lang/String;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    iget-object p2, p0, LRe/c4;->c:LRe/o;

    .line 159
    .line 160
    invoke-static {p2}, LRe/c4;->t(LRe/Y3;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p2}, LRe/o;->z0()V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    iget-object p2, p2, LRe/m0;->y:LRe/o0;

    .line 171
    .line 172
    const-string v0, "User property removed"

    .line 173
    .line 174
    iget-object v1, v1, LRe/R0;->y:LRe/f0;

    .line 175
    .line 176
    invoke-virtual {v1, p1}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    invoke-virtual {p2, p1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 181
    .line 182
    .line 183
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 184
    .line 185
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0}, LRe/o;->x0()V

    .line 189
    .line 190
    .line 191
    return-void

    .line 192
    :goto_2
    iget-object p0, p0, LRe/c4;->c:LRe/o;

    .line 193
    .line 194
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0}, LRe/o;->x0()V

    .line 198
    .line 199
    .line 200
    throw p1
.end method
