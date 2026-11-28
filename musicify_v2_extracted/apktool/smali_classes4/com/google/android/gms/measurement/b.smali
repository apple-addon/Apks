.class public final Lcom/google/android/gms/measurement/b;
.super Lcom/google/android/gms/measurement/AppMeasurement$a;
.source "MusicApp"


# instance fields
.field public final a:LRe/R0;

.field public final b:LRe/I1;


# direct methods
.method public constructor <init>(LRe/R0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lcom/google/android/gms/measurement/b;->a:LRe/R0;

    .line 8
    .line 9
    iget-object p1, p1, LRe/R0;->M:LRe/I1;

    .line 10
    .line 11
    invoke-static {p1}, LRe/R0;->e(LRe/j0;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/google/android/gms/measurement/b;->b:LRe/I1;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final e()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/measurement/b;->a:LRe/R0;

    .line 2
    .line 3
    iget-object p0, p0, LRe/R0;->x:LRe/o4;

    .line 4
    .line 5
    invoke-static {p0}, LRe/R0;->g(LRe/u1;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, LRe/o4;->r0()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method

.method public final g()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/measurement/b;->b:LRe/I1;

    .line 2
    .line 3
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 4
    .line 5
    iget-object p0, p0, LRe/R0;->L:LRe/F2;

    .line 6
    .line 7
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, LRe/F2;->c:LRe/D2;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, LRe/D2;->b:Ljava/lang/String;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public final h()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/measurement/b;->b:LRe/I1;

    .line 2
    .line 3
    iget-object p0, p0, LRe/I1;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/String;

    .line 10
    .line 11
    return-object p0
.end method

.method public final i()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/measurement/b;->b:LRe/I1;

    .line 2
    .line 3
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 4
    .line 5
    iget-object p0, p0, LRe/R0;->L:LRe/F2;

    .line 6
    .line 7
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, LRe/F2;->c:LRe/D2;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, LRe/D2;->a:Ljava/lang/String;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public final j()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/measurement/b;->b:LRe/I1;

    .line 2
    .line 3
    iget-object p0, p0, LRe/I1;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/String;

    .line 10
    .line 11
    return-object p0
.end method

.method public final n(Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const/16 p0, 0x19

    .line 5
    .line 6
    return p0
.end method

.method public final o(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/measurement/b;->b:LRe/I1;

    .line 2
    .line 3
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 4
    .line 5
    iget-object v0, v0, LRe/R0;->H:Lse/a;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    invoke-virtual {p0, p1, v0, v1}, LRe/I1;->w(Landroid/os/Bundle;J)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final p(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/measurement/b;->a:LRe/R0;

    .line 2
    .line 3
    iget-object p0, p0, LRe/R0;->M:LRe/I1;

    .line 4
    .line 5
    invoke-static {p0}, LRe/R0;->e(LRe/j0;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, p3}, LRe/I1;->z(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final q(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/measurement/b;->a:LRe/R0;

    .line 2
    .line 3
    iget-object v0, p0, LRe/R0;->Q:LRe/w;

    .line 4
    .line 5
    invoke-static {v0}, LRe/R0;->d(LRe/O;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LRe/R0;->H:Lse/a;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    invoke-virtual {v0, v1, v2, p1}, LRe/w;->r(JLjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final r(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/measurement/b;->b:LRe/I1;

    .line 2
    .line 3
    iget-object p0, v0, LRe/u1;->a:LRe/R0;

    .line 4
    .line 5
    iget-object p0, p0, LRe/R0;->H:Lse/a;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 11
    .line 12
    .line 13
    move-result-wide v6

    .line 14
    const/4 v4, 0x1

    .line 15
    const/4 v5, 0x1

    .line 16
    move-object v1, p1

    .line 17
    move-object v2, p2

    .line 18
    move-object v3, p3

    .line 19
    invoke-virtual/range {v0 .. v7}, LRe/I1;->A(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;ZZJ)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final s(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/measurement/b;->a:LRe/R0;

    .line 2
    .line 3
    iget-object v0, p0, LRe/R0;->Q:LRe/w;

    .line 4
    .line 5
    invoke-static {v0}, LRe/R0;->d(LRe/O;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LRe/R0;->H:Lse/a;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    invoke-virtual {v0, v1, v2, p1}, LRe/w;->o(JLjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final t(Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v1, p0, Lcom/google/android/gms/measurement/b;->b:LRe/I1;

    .line 2
    .line 3
    invoke-virtual {v1}, LRe/u1;->k()LRe/O0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, LRe/O0;->t()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string p1, "Cannot get user properties from analytics worker thread"

    .line 18
    .line 19
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 20
    .line 21
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_0
    invoke-static {}, LRe/e;->g()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const-string p1, "Cannot get user properties from main thread"

    .line 38
    .line 39
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 40
    .line 41
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_1
    new-instance v2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 48
    .line 49
    invoke-direct {v2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 50
    .line 51
    .line 52
    iget-object p0, v1, LRe/u1;->a:LRe/R0;

    .line 53
    .line 54
    iget-object p0, p0, LRe/R0;->k:LRe/O0;

    .line 55
    .line 56
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 57
    .line 58
    .line 59
    new-instance v0, LRe/m2;

    .line 60
    .line 61
    move-object v3, p1

    .line 62
    move-object v4, p2

    .line 63
    move v5, p3

    .line 64
    invoke-direct/range {v0 .. v5}, LRe/m2;-><init>(LRe/I1;Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 65
    .line 66
    .line 67
    move-object p2, v1

    .line 68
    move-object v1, v2

    .line 69
    move p1, v5

    .line 70
    const-wide/16 v2, 0x1388

    .line 71
    .line 72
    const-string v4, "get user properties"

    .line 73
    .line 74
    move-object v5, v0

    .line 75
    move-object v0, p0

    .line 76
    invoke-virtual/range {v0 .. v5}, LRe/O0;->n(Ljava/util/concurrent/atomic/AtomicReference;JLjava/lang/String;Ljava/lang/Runnable;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    check-cast p0, Ljava/util/List;

    .line 84
    .line 85
    if-nez p0, :cond_2

    .line 86
    .line 87
    invoke-virtual {p2}, LRe/u1;->j()LRe/m0;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 96
    .line 97
    const-string p2, "Timed out waiting for handle get user properties, includeInternal"

    .line 98
    .line 99
    invoke-virtual {p0, p1, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 103
    .line 104
    return-object p0

    .line 105
    :cond_2
    new-instance p1, LF/a;

    .line 106
    .line 107
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    invoke-direct {p1, p2}, LF/b0;-><init>(I)V

    .line 112
    .line 113
    .line 114
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    :cond_3
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 119
    .line 120
    .line 121
    move-result p2

    .line 122
    if-eqz p2, :cond_4

    .line 123
    .line 124
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    check-cast p2, LRe/i4;

    .line 129
    .line 130
    invoke-virtual {p2}, LRe/i4;->a()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p3

    .line 134
    if-eqz p3, :cond_3

    .line 135
    .line 136
    iget-object p2, p2, LRe/i4;->b:Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual {p1, p2, p3}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_4
    return-object p1
.end method

.method public final u(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/measurement/b;->b:LRe/I1;

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LRe/O0;->t()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string p1, "Cannot get conditional user properties from analytics worker thread"

    .line 19
    .line 20
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance p0, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 28
    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_0
    invoke-static {}, LRe/e;->g()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const-string p1, "Cannot get conditional user properties from main thread"

    .line 42
    .line 43
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 44
    .line 45
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    new-instance p0, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 51
    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_1
    new-instance v3, Ljava/util/concurrent/atomic/AtomicReference;

    .line 55
    .line 56
    invoke-direct {v3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 60
    .line 61
    iget-object v2, v0, LRe/R0;->k:LRe/O0;

    .line 62
    .line 63
    invoke-static {v2}, LRe/R0;->h(LRe/x1;)V

    .line 64
    .line 65
    .line 66
    new-instance v7, LRe/j2;

    .line 67
    .line 68
    invoke-direct {v7, p0, v3, p1, p2}, LRe/j2;-><init>(LRe/I1;Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-wide/16 v4, 0x1388

    .line 72
    .line 73
    const-string v6, "get conditional user properties"

    .line 74
    .line 75
    invoke-virtual/range {v2 .. v7}, LRe/O0;->n(Ljava/util/concurrent/atomic/AtomicReference;JLjava/lang/String;Ljava/lang/Runnable;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    check-cast p1, Ljava/util/List;

    .line 83
    .line 84
    if-nez p1, :cond_2

    .line 85
    .line 86
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 91
    .line 92
    const-string p1, "Timed out waiting for get conditional user properties"

    .line 93
    .line 94
    const/4 p2, 0x0

    .line 95
    invoke-virtual {p0, p2, p1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    new-instance p0, Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 101
    .line 102
    .line 103
    return-object p0

    .line 104
    :cond_2
    invoke-static {p1}, LRe/o4;->c0(Ljava/util/List;)Ljava/util/ArrayList;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    return-object p0
.end method
