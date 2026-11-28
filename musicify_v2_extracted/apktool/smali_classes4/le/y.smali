.class public final Lle/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lke/g$a;
.implements Lke/g$b;


# instance fields
.field public final f:Ljava/util/LinkedList;

.field public final g:Lke/a$f;

.field public final h:Lle/a;

.field public final i:Lle/r;

.field public final j:Ljava/util/HashSet;

.field public final k:Ljava/util/HashMap;

.field public final l:I

.field public final m:Lle/O;

.field public n:Z

.field public final o:Ljava/util/ArrayList;

.field public p:Lje/b;

.field public q:I

.field public final synthetic r:Lle/e;


# direct methods
.method public constructor <init>(Lle/e;Lke/f;)V
    .locals 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lle/y;->r:Lle/e;

    .line 8
    .line 9
    new-instance v0, Ljava/util/LinkedList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lle/y;->f:Ljava/util/LinkedList;

    .line 15
    .line 16
    new-instance v0, Ljava/util/HashSet;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lle/y;->j:Ljava/util/HashSet;

    .line 22
    .line 23
    new-instance v0, Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lle/y;->k:Ljava/util/HashMap;

    .line 29
    .line 30
    new-instance v0, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lle/y;->o:Ljava/util/ArrayList;

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    iput-object v0, p0, Lle/y;->p:Lje/b;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    iput v1, p0, Lle/y;->q:I

    .line 42
    .line 43
    iget-object v1, p1, Lle/e;->H:LGe/f;

    .line 44
    .line 45
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-virtual {p2}, Lke/f;->a()Lne/d$a;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    new-instance v5, Lne/d;

    .line 54
    .line 55
    iget-object v2, v1, Lne/d$a;->a:Landroid/accounts/Account;

    .line 56
    .line 57
    iget-object v3, v1, Lne/d$a;->b:LF/b;

    .line 58
    .line 59
    iget-object v6, v1, Lne/d$a;->c:Ljava/lang/String;

    .line 60
    .line 61
    iget-object v1, v1, Lne/d$a;->d:Ljava/lang/String;

    .line 62
    .line 63
    invoke-direct {v5, v2, v3, v6, v1}, Lne/d;-><init>(Landroid/accounts/Account;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object v1, p2, Lke/f;->d:Lke/a;

    .line 67
    .line 68
    iget-object v2, v1, Lke/a;->a:Lke/a$a;

    .line 69
    .line 70
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object v6, p2, Lke/f;->e:Lke/a$d;

    .line 74
    .line 75
    iget-object v3, p2, Lke/f;->a:Landroid/content/Context;

    .line 76
    .line 77
    move-object v8, p0

    .line 78
    move-object v7, p0

    .line 79
    invoke-virtual/range {v2 .. v8}, Lke/a$a;->b(Landroid/content/Context;Landroid/os/Looper;Lne/d;Ljava/lang/Object;Lke/g$a;Lke/g$b;)Lke/a$f;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    iget-object v1, p2, Lke/f;->c:LEe/g;

    .line 84
    .line 85
    if-eqz v1, :cond_1

    .line 86
    .line 87
    instance-of v2, p0, Lne/b;

    .line 88
    .line 89
    if-nez v2, :cond_0

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    move-object v2, p0

    .line 93
    check-cast v2, Lne/b;

    .line 94
    .line 95
    iput-object v1, v2, Lne/b;->W:LEe/g;

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_1
    :goto_0
    if-eqz v1, :cond_3

    .line 99
    .line 100
    instance-of v1, p0, Lle/j;

    .line 101
    .line 102
    if-nez v1, :cond_2

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_2
    move-object v1, p0

    .line 106
    check-cast v1, Lle/j;

    .line 107
    .line 108
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_3
    :goto_1
    iget-object v1, p2, Lke/f;->b:Ljava/lang/String;

    .line 113
    .line 114
    if-eqz v1, :cond_4

    .line 115
    .line 116
    instance-of v2, p0, Lne/b;

    .line 117
    .line 118
    if-eqz v2, :cond_4

    .line 119
    .line 120
    move-object v2, p0

    .line 121
    check-cast v2, Lne/b;

    .line 122
    .line 123
    iput-object v1, v2, Lne/b;->V:Ljava/lang/String;

    .line 124
    .line 125
    :cond_4
    if-eqz v1, :cond_5

    .line 126
    .line 127
    instance-of v1, p0, Lle/j;

    .line 128
    .line 129
    if-eqz v1, :cond_5

    .line 130
    .line 131
    move-object v1, p0

    .line 132
    check-cast v1, Lle/j;

    .line 133
    .line 134
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    .line 136
    .line 137
    :cond_5
    :goto_2
    iput-object p0, v7, Lle/y;->g:Lke/a$f;

    .line 138
    .line 139
    iget-object v1, p2, Lke/f;->f:Lle/a;

    .line 140
    .line 141
    iput-object v1, v7, Lle/y;->h:Lle/a;

    .line 142
    .line 143
    new-instance v1, Lle/r;

    .line 144
    .line 145
    invoke-direct {v1}, Lle/r;-><init>()V

    .line 146
    .line 147
    .line 148
    iput-object v1, v7, Lle/y;->i:Lle/r;

    .line 149
    .line 150
    iget v1, p2, Lke/f;->h:I

    .line 151
    .line 152
    iput v1, v7, Lle/y;->l:I

    .line 153
    .line 154
    invoke-interface {p0}, Lke/a$f;->g()Z

    .line 155
    .line 156
    .line 157
    move-result p0

    .line 158
    if-eqz p0, :cond_6

    .line 159
    .line 160
    iget-object p0, p1, Lle/e;->e:Landroid/content/Context;

    .line 161
    .line 162
    iget-object p1, p1, Lle/e;->H:LGe/f;

    .line 163
    .line 164
    new-instance v0, Lle/O;

    .line 165
    .line 166
    invoke-virtual {p2}, Lke/f;->a()Lne/d$a;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    new-instance v1, Lne/d;

    .line 171
    .line 172
    iget-object v2, p2, Lne/d$a;->a:Landroid/accounts/Account;

    .line 173
    .line 174
    iget-object v3, p2, Lne/d$a;->b:LF/b;

    .line 175
    .line 176
    iget-object v4, p2, Lne/d$a;->c:Ljava/lang/String;

    .line 177
    .line 178
    iget-object p2, p2, Lne/d$a;->d:Ljava/lang/String;

    .line 179
    .line 180
    invoke-direct {v1, v2, v3, v4, p2}, Lne/d;-><init>(Landroid/accounts/Account;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    invoke-direct {v0, p0, p1, v1}, Lle/O;-><init>(Landroid/content/Context;LGe/f;Lne/d;)V

    .line 184
    .line 185
    .line 186
    iput-object v0, v7, Lle/y;->m:Lle/O;

    .line 187
    .line 188
    return-void

    .line 189
    :cond_6
    iput-object v0, v7, Lle/y;->m:Lle/O;

    .line 190
    .line 191
    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lle/y;->r:Lle/e;

    .line 2
    .line 3
    iget-object v1, v0, Lle/e;->H:LGe/f;

    .line 4
    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-ne v2, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lle/y;->b(I)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance v1, Lle/w;

    .line 20
    .line 21
    invoke-direct {v1, p0, p1}, Lle/w;-><init>(Lle/y;I)V

    .line 22
    .line 23
    .line 24
    iget-object p0, v0, Lle/e;->H:LGe/f;

    .line 25
    .line 26
    invoke-virtual {p0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final a()V
    .locals 5

    .line 1
    iget-object v0, p0, Lle/y;->g:Lke/a$f;

    .line 2
    .line 3
    iget-object v1, p0, Lle/y;->r:Lle/e;

    .line 4
    .line 5
    iget-object v2, v1, Lle/e;->H:LGe/f;

    .line 6
    .line 7
    invoke-static {v2}, Lne/m;->c(Landroid/os/Handler;)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    iput-object v2, p0, Lle/y;->p:Lje/b;

    .line 12
    .line 13
    sget-object v2, Lje/b;->f:Lje/b;

    .line 14
    .line 15
    invoke-virtual {p0, v2}, Lle/y;->j(Lje/b;)V

    .line 16
    .line 17
    .line 18
    iget-boolean v2, p0, Lle/y;->n:Z

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    iget-object v2, v1, Lle/e;->H:LGe/f;

    .line 23
    .line 24
    const/16 v3, 0xb

    .line 25
    .line 26
    iget-object v4, p0, Lle/y;->h:Lle/a;

    .line 27
    .line 28
    invoke-virtual {v2, v3, v4}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object v1, v1, Lle/e;->H:LGe/f;

    .line 32
    .line 33
    const/16 v2, 0x9

    .line 34
    .line 35
    invoke-virtual {v1, v2, v4}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    iput-boolean v1, p0, Lle/y;->n:Z

    .line 40
    .line 41
    :cond_0
    iget-object v1, p0, Lle/y;->k:Ljava/util/HashMap;

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_2

    .line 56
    .line 57
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Lle/J;

    .line 62
    .line 63
    iget-object v2, v2, Lle/J;->a:Lle/K;

    .line 64
    .line 65
    iget-object v3, v2, Lle/l;->b:[Lje/d;

    .line 66
    .line 67
    invoke-virtual {p0, v3}, Lle/y;->k([Lje/d;)Lje/d;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    if-eqz v3, :cond_1

    .line 72
    .line 73
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    :try_start_0
    new-instance v3, LVe/l;

    .line 78
    .line 79
    invoke-direct {v3}, LVe/l;-><init>()V

    .line 80
    .line 81
    .line 82
    iget-object v2, v2, Lle/K;->d:Lle/m$a;

    .line 83
    .line 84
    iget-object v2, v2, Lle/m$a;->a:Lle/n;

    .line 85
    .line 86
    invoke-interface {v2, v0, v3}, Lle/n;->accept(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :catch_0
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :catch_1
    const/4 v1, 0x3

    .line 95
    invoke-virtual {p0, v1}, Lle/y;->A(I)V

    .line 96
    .line 97
    .line 98
    const-string v1, "DeadObjectException thrown while calling register listener method."

    .line 99
    .line 100
    invoke-interface {v0, v1}, Lke/a$f;->a(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    invoke-virtual {p0}, Lle/y;->d()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0}, Lle/y;->h()V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public final b(I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lle/y;->r:Lle/e;

    .line 2
    .line 3
    iget-object v0, v0, Lle/e;->H:LGe/f;

    .line 4
    .line 5
    invoke-static {v0}, Lne/m;->c(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lle/y;->p:Lje/b;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    iput-boolean v1, p0, Lle/y;->n:Z

    .line 13
    .line 14
    iget-object v2, p0, Lle/y;->g:Lke/a$f;

    .line 15
    .line 16
    invoke-interface {v2}, Lke/a$f;->o()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iget-object v3, p0, Lle/y;->i:Lle/r;

    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    new-instance v4, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v5, "The connection to Google Play services was lost"

    .line 28
    .line 29
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    if-ne p1, v1, :cond_0

    .line 33
    .line 34
    const-string p1, " due to service disconnection."

    .line 35
    .line 36
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v5, 0x3

    .line 41
    if-ne p1, v5, :cond_1

    .line 42
    .line 43
    const-string p1, " due to dead object exception."

    .line 44
    .line 45
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    :cond_1
    :goto_0
    if-eqz v2, :cond_2

    .line 49
    .line 50
    const-string p1, " Last reason for disconnect: "

    .line 51
    .line 52
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    :cond_2
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    new-instance v2, Lcom/google/android/gms/common/api/Status;

    .line 63
    .line 64
    const/16 v4, 0x14

    .line 65
    .line 66
    invoke-direct {v2, v4, p1, v0, v0}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, v1, v2}, Lle/r;->a(ZLcom/google/android/gms/common/api/Status;)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lle/y;->r:Lle/e;

    .line 73
    .line 74
    iget-object v0, p1, Lle/e;->H:LGe/f;

    .line 75
    .line 76
    iget-object v1, p0, Lle/y;->h:Lle/a;

    .line 77
    .line 78
    const/16 v2, 0x9

    .line 79
    .line 80
    invoke-static {v0, v2, v1}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    const-wide/16 v3, 0x1388

    .line 85
    .line 86
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 87
    .line 88
    .line 89
    iget-object v0, p1, Lle/e;->H:LGe/f;

    .line 90
    .line 91
    const/16 v2, 0xb

    .line 92
    .line 93
    invoke-static {v0, v2, v1}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    const-wide/32 v2, 0x1d4c0

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 101
    .line 102
    .line 103
    iget-object p1, p1, Lle/e;->g:Lne/A;

    .line 104
    .line 105
    iget-object p1, p1, Lne/A;->a:Landroid/util/SparseIntArray;

    .line 106
    .line 107
    monitor-enter p1

    .line 108
    :try_start_0
    invoke-virtual {p1}, Landroid/util/SparseIntArray;->clear()V

    .line 109
    .line 110
    .line 111
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 112
    iget-object p0, p0, Lle/y;->k:Ljava/util/HashMap;

    .line 113
    .line 114
    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    if-eqz p1, :cond_3

    .line 127
    .line 128
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    check-cast p1, Lle/J;

    .line 133
    .line 134
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_3
    return-void

    .line 139
    :catchall_0
    move-exception p0

    .line 140
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 141
    throw p0
.end method

.method public final c(Lje/b;)Z
    .locals 4

    .line 1
    sget-object v0, Lle/e;->T:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lle/y;->r:Lle/e;

    .line 5
    .line 6
    iget-object v2, v1, Lle/e;->l:Lle/s;

    .line 7
    .line 8
    if-eqz v2, :cond_2

    .line 9
    .line 10
    iget-object v2, v1, Lle/e;->x:LF/b;

    .line 11
    .line 12
    iget-object v3, p0, Lle/y;->h:Lle/a;

    .line 13
    .line 14
    invoke-virtual {v2, v3}, LF/b;->contains(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    iget-object v1, v1, Lle/e;->l:Lle/s;

    .line 21
    .line 22
    iget p0, p0, Lle/y;->l:I

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    new-instance v2, Lle/a0;

    .line 28
    .line 29
    invoke-direct {v2, p1, p0}, Lle/a0;-><init>(Lje/b;I)V

    .line 30
    .line 31
    .line 32
    iget-object p0, v1, Lle/c0;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 33
    .line 34
    :cond_0
    const/4 p1, 0x0

    .line 35
    invoke-virtual {p0, p1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    iget-object p0, v1, Lle/c0;->d:LGe/f;

    .line 42
    .line 43
    new-instance p1, Lle/b0;

    .line 44
    .line 45
    invoke-direct {p1, v1, v2}, Lle/b0;-><init>(Lle/c0;Lle/a0;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_0

    .line 57
    .line 58
    :goto_0
    monitor-exit v0

    .line 59
    const/4 p0, 0x1

    .line 60
    return p0

    .line 61
    :catchall_0
    move-exception p0

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    monitor-exit v0

    .line 64
    const/4 p0, 0x0

    .line 65
    return p0

    .line 66
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    throw p0
.end method

.method public final d()V
    .locals 6

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lle/y;->f:Ljava/util/LinkedList;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v2, :cond_2

    .line 14
    .line 15
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    check-cast v4, Lle/Y;

    .line 20
    .line 21
    iget-object v5, p0, Lle/y;->g:Lke/a$f;

    .line 22
    .line 23
    invoke-interface {v5}, Lke/a$f;->k()Z

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    if-nez v5, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    invoke-virtual {p0, v4}, Lle/y;->e(Lle/Y;)Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1, v4}, Ljava/util/LinkedList;->remove(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    :goto_1
    return-void
.end method

.method public final e(Lle/Y;)Z
    .locals 8

    .line 1
    instance-of v0, p1, Lle/H;

    .line 2
    .line 3
    const-string v1, "DeadObjectException thrown while running ApiCallRunner."

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lle/y;->g:Lke/a$f;

    .line 9
    .line 10
    invoke-interface {v0}, Lke/a$f;->g()Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    iget-object v4, p0, Lle/y;->i:Lle/r;

    .line 15
    .line 16
    invoke-virtual {p1, v4, v3}, Lle/Y;->c(Lle/r;Z)V

    .line 17
    .line 18
    .line 19
    :try_start_0
    invoke-virtual {p1, p0}, Lle/Y;->d(Lle/y;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    return v2

    .line 23
    :catch_0
    invoke-virtual {p0, v2}, Lle/y;->A(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0, v1}, Lke/a$f;->a(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move-object v0, p1

    .line 31
    check-cast v0, Lle/H;

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Lle/H;->f(Lle/y;)[Lje/d;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {p0, v3}, Lle/y;->k([Lje/d;)Lje/d;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    if-nez v3, :cond_1

    .line 42
    .line 43
    iget-object v0, p0, Lle/y;->g:Lke/a$f;

    .line 44
    .line 45
    invoke-interface {v0}, Lke/a$f;->g()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    iget-object v4, p0, Lle/y;->i:Lle/r;

    .line 50
    .line 51
    invoke-virtual {p1, v4, v3}, Lle/Y;->c(Lle/r;Z)V

    .line 52
    .line 53
    .line 54
    :try_start_1
    invoke-virtual {p1, p0}, Lle/Y;->d(Lle/y;)V
    :try_end_1
    .catch Landroid/os/DeadObjectException; {:try_start_1 .. :try_end_1} :catch_1

    .line 55
    .line 56
    .line 57
    return v2

    .line 58
    :catch_1
    invoke-virtual {p0, v2}, Lle/y;->A(I)V

    .line 59
    .line 60
    .line 61
    invoke-interface {v0, v1}, Lke/a$f;->a(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :goto_0
    return v2

    .line 65
    :cond_1
    iget-object p1, p0, Lle/y;->g:Lke/a$f;

    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iget-object v1, v3, Lje/d;->a:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v3}, Lje/d;->a0()J

    .line 78
    .line 79
    .line 80
    move-result-wide v4

    .line 81
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    add-int/lit8 p1, p1, 0x35

    .line 90
    .line 91
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    add-int/2addr p1, v1

    .line 100
    const/4 v1, 0x2

    .line 101
    add-int/2addr p1, v1

    .line 102
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    new-instance v5, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    add-int/2addr p1, v4

    .line 109
    add-int/2addr p1, v1

    .line 110
    invoke-direct {v5, p1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 111
    .line 112
    .line 113
    iget-object p1, p0, Lle/y;->r:Lle/e;

    .line 114
    .line 115
    iget-boolean v4, p1, Lle/e;->L:Z

    .line 116
    .line 117
    if-eqz v4, :cond_5

    .line 118
    .line 119
    invoke-virtual {v0, p0}, Lle/H;->g(Lle/y;)Z

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    if-eqz v4, :cond_5

    .line 124
    .line 125
    iget-object v0, p0, Lle/y;->h:Lle/a;

    .line 126
    .line 127
    new-instance v2, Lle/z;

    .line 128
    .line 129
    invoke-direct {v2, v0, v3}, Lle/z;-><init>(Lle/a;Lje/d;)V

    .line 130
    .line 131
    .line 132
    iget-object v0, p0, Lle/y;->o:Ljava/util/ArrayList;

    .line 133
    .line 134
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 135
    .line 136
    .line 137
    move-result v4

    .line 138
    const-wide/16 v5, 0x1388

    .line 139
    .line 140
    const/16 v7, 0xf

    .line 141
    .line 142
    if-ltz v4, :cond_2

    .line 143
    .line 144
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    check-cast p0, Lle/z;

    .line 149
    .line 150
    iget-object v0, p1, Lle/e;->H:LGe/f;

    .line 151
    .line 152
    invoke-virtual {v0, v7, p0}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    iget-object v0, p1, Lle/e;->H:LGe/f;

    .line 156
    .line 157
    invoke-static {v0, v7, p0}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    iget-object p1, p1, Lle/e;->H:LGe/f;

    .line 162
    .line 163
    invoke-virtual {p1, p0, v5, v6}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 164
    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_2
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    iget-object v0, p1, Lle/e;->H:LGe/f;

    .line 171
    .line 172
    invoke-static {v0, v7, v2}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    iget-object v4, p1, Lle/e;->H:LGe/f;

    .line 177
    .line 178
    invoke-virtual {v4, v0, v5, v6}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 179
    .line 180
    .line 181
    iget-object v0, p1, Lle/e;->H:LGe/f;

    .line 182
    .line 183
    const/16 v4, 0x10

    .line 184
    .line 185
    invoke-static {v0, v4, v2}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    iget-object v2, p1, Lle/e;->H:LGe/f;

    .line 190
    .line 191
    const-wide/32 v4, 0x1d4c0

    .line 192
    .line 193
    .line 194
    invoke-virtual {v2, v0, v4, v5}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 195
    .line 196
    .line 197
    new-instance v0, Lje/b;

    .line 198
    .line 199
    const/4 v2, 0x0

    .line 200
    invoke-direct {v0, v1, v2, v2}, Lje/b;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p0, v0}, Lle/y;->c(Lje/b;)Z

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    if-nez v1, :cond_3

    .line 208
    .line 209
    iget p0, p0, Lle/y;->l:I

    .line 210
    .line 211
    invoke-virtual {p1, v0, p0}, Lle/e;->g(Lje/b;I)Z

    .line 212
    .line 213
    .line 214
    move-result p0

    .line 215
    if-eqz p0, :cond_4

    .line 216
    .line 217
    iget-object p0, v3, Lje/d;->a:Ljava/lang/String;

    .line 218
    .line 219
    invoke-virtual {v3}, Lje/d;->a0()J

    .line 220
    .line 221
    .line 222
    move-result-wide v0

    .line 223
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 228
    .line 229
    .line 230
    move-result p0

    .line 231
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    add-int/lit8 p0, p0, 0x37

    .line 236
    .line 237
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 238
    .line 239
    .line 240
    move-result p1

    .line 241
    new-instance v0, Ljava/lang/StringBuilder;

    .line 242
    .line 243
    add-int/2addr p0, p1

    .line 244
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 245
    .line 246
    .line 247
    goto :goto_1

    .line 248
    :cond_3
    iget-object p0, v3, Lje/d;->a:Ljava/lang/String;

    .line 249
    .line 250
    invoke-virtual {v3}, Lje/d;->a0()J

    .line 251
    .line 252
    .line 253
    move-result-wide v0

    .line 254
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 259
    .line 260
    .line 261
    move-result p0

    .line 262
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    add-int/lit8 p0, p0, 0x3d

    .line 267
    .line 268
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 269
    .line 270
    .line 271
    move-result p1

    .line 272
    new-instance v0, Ljava/lang/StringBuilder;

    .line 273
    .line 274
    add-int/2addr p0, p1

    .line 275
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 276
    .line 277
    .line 278
    :cond_4
    :goto_1
    const/4 p0, 0x0

    .line 279
    return p0

    .line 280
    :cond_5
    new-instance p0, Lke/m;

    .line 281
    .line 282
    invoke-direct {p0, v3}, Lke/m;-><init>(Lje/d;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v0, p0}, Lle/Y;->b(Ljava/lang/RuntimeException;)V

    .line 286
    .line 287
    .line 288
    return v2
.end method

.method public final f(Lcom/google/android/gms/common/api/Status;Ljava/lang/RuntimeException;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lle/y;->r:Lle/e;

    .line 2
    .line 3
    iget-object v0, v0, Lle/e;->H:LGe/f;

    .line 4
    .line 5
    invoke-static {v0}, Lne/m;->c(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    move v2, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v2, v0

    .line 15
    :goto_0
    if-eqz p2, :cond_1

    .line 16
    .line 17
    move v0, v1

    .line 18
    :cond_1
    if-eq v2, v0, :cond_6

    .line 19
    .line 20
    iget-object p0, p0, Lle/y;->f:Ljava/util/LinkedList;

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :cond_2
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_5

    .line 31
    .line 32
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lle/Y;

    .line 37
    .line 38
    if-eqz p3, :cond_3

    .line 39
    .line 40
    iget v1, v0, Lle/Y;->a:I

    .line 41
    .line 42
    const/4 v2, 0x2

    .line 43
    if-ne v1, v2, :cond_2

    .line 44
    .line 45
    :cond_3
    if-eqz p1, :cond_4

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Lle/Y;->a(Lcom/google/android/gms/common/api/Status;)V

    .line 48
    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_4
    invoke-virtual {v0, p2}, Lle/Y;->b(Ljava/lang/RuntimeException;)V

    .line 52
    .line 53
    .line 54
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_5
    return-void

    .line 59
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 60
    .line 61
    const-string p1, "Status XOR exception should be null"

    .line 62
    .line 63
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p0
.end method

.method public final g(Lcom/google/android/gms/common/api/Status;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lle/y;->r:Lle/e;

    .line 2
    .line 3
    iget-object v0, v0, Lle/e;->H:LGe/f;

    .line 4
    .line 5
    invoke-static {v0}, Lne/m;->c(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, p1, v0, v1}, Lle/y;->f(Lcom/google/android/gms/common/api/Status;Ljava/lang/RuntimeException;Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final h()V
    .locals 4

    .line 1
    iget-object v0, p0, Lle/y;->r:Lle/e;

    .line 2
    .line 3
    iget-object v1, v0, Lle/e;->H:LGe/f;

    .line 4
    .line 5
    const/16 v2, 0xc

    .line 6
    .line 7
    iget-object p0, p0, Lle/y;->h:Lle/a;

    .line 8
    .line 9
    invoke-virtual {v1, v2, p0}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, v0, Lle/e;->H:LGe/f;

    .line 13
    .line 14
    invoke-virtual {v1, v2, p0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    iget-wide v2, v0, Lle/e;->a:J

    .line 19
    .line 20
    invoke-virtual {v1, p0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final i(Z)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lle/y;->r:Lle/e;

    .line 2
    .line 3
    iget-object v0, v0, Lle/e;->H:LGe/f;

    .line 4
    .line 5
    invoke-static {v0}, Lne/m;->c(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lle/y;->g:Lke/a$f;

    .line 9
    .line 10
    invoke-interface {v0}, Lke/a$f;->k()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    iget-object v1, p0, Lle/y;->k:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    iget-object v1, p0, Lle/y;->i:Lle/r;

    .line 25
    .line 26
    iget-object v2, v1, Lle/r;->a:Ljava/util/Map;

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    iget-object v1, v1, Lle/r;->b:Ljava/util/Map;

    .line 35
    .line 36
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const-string p0, "Timing out service connection."

    .line 44
    .line 45
    invoke-interface {v0, p0}, Lke/a$f;->a(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const/4 p0, 0x1

    .line 49
    return p0

    .line 50
    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p0}, Lle/y;->h()V

    .line 53
    .line 54
    .line 55
    :cond_2
    const/4 p0, 0x0

    .line 56
    return p0
.end method

.method public final j(Lje/b;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lle/y;->j:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lle/Z;

    .line 18
    .line 19
    sget-object v1, Lje/b;->f:Lje/b;

    .line 20
    .line 21
    invoke-static {p1, v1}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    iget-object p0, p0, Lle/y;->g:Lke/a$f;

    .line 28
    .line 29
    invoke-interface {p0}, Lke/a$f;->c()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    const/4 p0, 0x0

    .line 36
    throw p0

    .line 37
    :cond_1
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final j1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lle/y;->r:Lle/e;

    .line 2
    .line 3
    iget-object v1, v0, Lle/e;->H:LGe/f;

    .line 4
    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-ne v2, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lle/y;->a()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance v1, Lie/p;

    .line 20
    .line 21
    invoke-direct {v1, p0}, Lie/p;-><init>(Lle/y;)V

    .line 22
    .line 23
    .line 24
    iget-object p0, v0, Lle/e;->H:LGe/f;

    .line 25
    .line 26
    invoke-virtual {p0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final k([Lje/d;)Lje/d;
    .locals 7

    .line 1
    if-eqz p1, :cond_5

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_3

    .line 7
    :cond_0
    iget-object p0, p0, Lle/y;->g:Lke/a$f;

    .line 8
    .line 9
    invoke-interface {p0}, Lke/a$f;->n()[Lje/d;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const/4 v0, 0x0

    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    new-array p0, v0, [Lje/d;

    .line 17
    .line 18
    :cond_1
    new-instance v1, LF/a;

    .line 19
    .line 20
    array-length v2, p0

    .line 21
    invoke-direct {v1, v2}, LF/b0;-><init>(I)V

    .line 22
    .line 23
    .line 24
    move v2, v0

    .line 25
    :goto_0
    array-length v3, p0

    .line 26
    if-ge v2, v3, :cond_2

    .line 27
    .line 28
    aget-object v3, p0, v2

    .line 29
    .line 30
    iget-object v4, v3, Lje/d;->a:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v3}, Lje/d;->a0()J

    .line 33
    .line 34
    .line 35
    move-result-wide v5

    .line 36
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v1, v4, v3}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    add-int/lit8 v2, v2, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    array-length p0, p1

    .line 47
    :goto_1
    if-ge v0, p0, :cond_5

    .line 48
    .line 49
    aget-object v2, p1, v0

    .line 50
    .line 51
    iget-object v3, v2, Lje/d;->a:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v1, v3}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Ljava/lang/Long;

    .line 58
    .line 59
    if-eqz v3, :cond_4

    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 62
    .line 63
    .line 64
    move-result-wide v3

    .line 65
    invoke-virtual {v2}, Lje/d;->a0()J

    .line 66
    .line 67
    .line 68
    move-result-wide v5

    .line 69
    cmp-long v3, v3, v5

    .line 70
    .line 71
    if-gez v3, :cond_3

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_4
    :goto_2
    return-object v2

    .line 78
    :cond_5
    :goto_3
    const/4 p0, 0x0

    .line 79
    return-object p0
.end method

.method public final l(Lje/b;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lle/y;->r:Lle/e;

    .line 2
    .line 3
    iget-object v0, v0, Lle/e;->H:LGe/f;

    .line 4
    .line 5
    invoke-static {v0}, Lne/m;->c(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lle/y;->g:Lke/a$f;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    new-instance v5, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    add-int/lit8 v3, v3, 0x19

    .line 33
    .line 34
    add-int/2addr v3, v4

    .line 35
    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 36
    .line 37
    .line 38
    const-string v3, "onSignInFailed for "

    .line 39
    .line 40
    const-string v4, " with "

    .line 41
    .line 42
    invoke-static {v5, v3, v1, v4, v2}, LI3/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v0, v1}, Lke/a$f;->a(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    invoke-virtual {p0, p1, v0}, Lle/y;->m(Lje/b;Ljava/lang/RuntimeException;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final m(Lje/b;Ljava/lang/RuntimeException;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lle/y;->r:Lle/e;

    .line 2
    .line 3
    iget-object v1, v0, Lle/e;->H:LGe/f;

    .line 4
    .line 5
    invoke-static {v1}, Lne/m;->c(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lle/y;->m:Lle/O;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, v1, Lle/O;->k:LSe/f;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {v1}, Lke/a$f;->j()V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v1, p0, Lle/y;->r:Lle/e;

    .line 20
    .line 21
    iget-object v1, v1, Lle/e;->H:LGe/f;

    .line 22
    .line 23
    invoke-static {v1}, Lne/m;->c(Landroid/os/Handler;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    iput-object v1, p0, Lle/y;->p:Lje/b;

    .line 28
    .line 29
    iget-object v2, v0, Lle/e;->g:Lne/A;

    .line 30
    .line 31
    iget-object v2, v2, Lne/A;->a:Landroid/util/SparseIntArray;

    .line 32
    .line 33
    monitor-enter v2

    .line 34
    :try_start_0
    invoke-virtual {v2}, Landroid/util/SparseIntArray;->clear()V

    .line 35
    .line 36
    .line 37
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    invoke-virtual {p0, p1}, Lle/y;->j(Lje/b;)V

    .line 39
    .line 40
    .line 41
    iget-object v2, p0, Lle/y;->g:Lke/a$f;

    .line 42
    .line 43
    instance-of v2, v2, Lpe/d;

    .line 44
    .line 45
    const/4 v3, 0x1

    .line 46
    if-eqz v2, :cond_1

    .line 47
    .line 48
    iget v2, p1, Lje/b;->b:I

    .line 49
    .line 50
    const/16 v4, 0x18

    .line 51
    .line 52
    if-eq v2, v4, :cond_1

    .line 53
    .line 54
    iput-boolean v3, v0, Lle/e;->b:Z

    .line 55
    .line 56
    iget-object v2, v0, Lle/e;->H:LGe/f;

    .line 57
    .line 58
    const/16 v4, 0x13

    .line 59
    .line 60
    invoke-virtual {v2, v4}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    const-wide/32 v5, 0x493e0

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2, v4, v5, v6}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 68
    .line 69
    .line 70
    :cond_1
    iget v2, p1, Lje/b;->b:I

    .line 71
    .line 72
    const/4 v4, 0x4

    .line 73
    if-ne v2, v4, :cond_2

    .line 74
    .line 75
    sget-object p1, Lle/e;->Q:Lcom/google/android/gms/common/api/Status;

    .line 76
    .line 77
    invoke-virtual {p0, p1}, Lle/y;->g(Lcom/google/android/gms/common/api/Status;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_2
    const/16 v4, 0x19

    .line 82
    .line 83
    if-ne v2, v4, :cond_3

    .line 84
    .line 85
    iget-object p2, p0, Lle/y;->h:Lle/a;

    .line 86
    .line 87
    invoke-static {p2, p1}, Lle/e;->c(Lle/a;Lje/b;)Lcom/google/android/gms/common/api/Status;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p0, p1}, Lle/y;->g(Lcom/google/android/gms/common/api/Status;)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_3
    iget-object v2, p0, Lle/y;->f:Ljava/util/LinkedList;

    .line 96
    .line 97
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    if-eqz v4, :cond_4

    .line 102
    .line 103
    iput-object p1, p0, Lle/y;->p:Lje/b;

    .line 104
    .line 105
    return-void

    .line 106
    :cond_4
    if-eqz p2, :cond_5

    .line 107
    .line 108
    iget-object p1, v0, Lle/e;->H:LGe/f;

    .line 109
    .line 110
    invoke-static {p1}, Lne/m;->c(Landroid/os/Handler;)V

    .line 111
    .line 112
    .line 113
    const/4 p1, 0x0

    .line 114
    invoke-virtual {p0, v1, p2, p1}, Lle/y;->f(Lcom/google/android/gms/common/api/Status;Ljava/lang/RuntimeException;Z)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_5
    iget-boolean p2, v0, Lle/e;->L:Z

    .line 119
    .line 120
    if-eqz p2, :cond_a

    .line 121
    .line 122
    iget-object p2, p0, Lle/y;->h:Lle/a;

    .line 123
    .line 124
    invoke-static {p2, p1}, Lle/e;->c(Lle/a;Lje/b;)Lcom/google/android/gms/common/api/Status;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    invoke-virtual {p0, v4, v1, v3}, Lle/y;->f(Lcom/google/android/gms/common/api/Status;Ljava/lang/RuntimeException;Z)V

    .line 129
    .line 130
    .line 131
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    if-eqz v1, :cond_6

    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_6
    invoke-virtual {p0, p1}, Lle/y;->c(Lje/b;)Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-nez v1, :cond_9

    .line 143
    .line 144
    iget v1, p0, Lle/y;->l:I

    .line 145
    .line 146
    invoke-virtual {v0, p1, v1}, Lle/e;->g(Lje/b;I)Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-nez v1, :cond_9

    .line 151
    .line 152
    iget v1, p1, Lje/b;->b:I

    .line 153
    .line 154
    const/16 v2, 0x12

    .line 155
    .line 156
    if-ne v1, v2, :cond_7

    .line 157
    .line 158
    iput-boolean v3, p0, Lle/y;->n:Z

    .line 159
    .line 160
    :cond_7
    iget-boolean v1, p0, Lle/y;->n:Z

    .line 161
    .line 162
    if-eqz v1, :cond_8

    .line 163
    .line 164
    iget-object p0, v0, Lle/e;->H:LGe/f;

    .line 165
    .line 166
    const/16 p1, 0x9

    .line 167
    .line 168
    invoke-static {p0, p1, p2}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    const-wide/16 v0, 0x1388

    .line 173
    .line 174
    invoke-virtual {p0, p1, v0, v1}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :cond_8
    invoke-static {p2, p1}, Lle/e;->c(Lle/a;Lje/b;)Lcom/google/android/gms/common/api/Status;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-virtual {p0, p1}, Lle/y;->g(Lcom/google/android/gms/common/api/Status;)V

    .line 183
    .line 184
    .line 185
    :cond_9
    :goto_0
    return-void

    .line 186
    :cond_a
    iget-object p2, p0, Lle/y;->h:Lle/a;

    .line 187
    .line 188
    invoke-static {p2, p1}, Lle/e;->c(Lle/a;Lje/b;)Lcom/google/android/gms/common/api/Status;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-virtual {p0, p1}, Lle/y;->g(Lcom/google/android/gms/common/api/Status;)V

    .line 193
    .line 194
    .line 195
    return-void

    .line 196
    :catchall_0
    move-exception p0

    .line 197
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 198
    throw p0
.end method

.method public final n(Lle/Y;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lle/y;->r:Lle/e;

    .line 2
    .line 3
    iget-object v0, v0, Lle/e;->H:LGe/f;

    .line 4
    .line 5
    invoke-static {v0}, Lne/m;->c(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lle/y;->g:Lke/a$f;

    .line 9
    .line 10
    invoke-interface {v0}, Lke/a$f;->k()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget-object v1, p0, Lle/y;->f:Ljava/util/LinkedList;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lle/y;->e(Lle/Y;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Lle/y;->h()V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-virtual {v1, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    invoke-virtual {v1, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lle/y;->p:Lje/b;

    .line 36
    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    iget v0, p1, Lje/b;->b:I

    .line 40
    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    iget-object v0, p1, Lje/b;->c:Landroid/app/PendingIntent;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    invoke-virtual {p0, p1, v0}, Lle/y;->m(Lje/b;Ljava/lang/RuntimeException;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_2
    invoke-virtual {p0}, Lle/y;->p()V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final o()V
    .locals 6

    .line 1
    iget-object v0, p0, Lle/y;->r:Lle/e;

    .line 2
    .line 3
    iget-object v0, v0, Lle/e;->H:LGe/f;

    .line 4
    .line 5
    invoke-static {v0}, Lne/m;->c(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lle/e;->M:Lcom/google/android/gms/common/api/Status;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lle/y;->g(Lcom/google/android/gms/common/api/Status;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lle/y;->i:Lle/r;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {v1, v2, v0}, Lle/r;->a(ZLcom/google/android/gms/common/api/Status;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lle/y;->k:Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-array v1, v2, [Lle/h$a;

    .line 29
    .line 30
    invoke-interface {v0, v1}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, [Lle/h$a;

    .line 35
    .line 36
    array-length v1, v0

    .line 37
    :goto_0
    if-ge v2, v1, :cond_0

    .line 38
    .line 39
    aget-object v3, v0, v2

    .line 40
    .line 41
    new-instance v4, Lle/X;

    .line 42
    .line 43
    new-instance v5, LVe/l;

    .line 44
    .line 45
    invoke-direct {v5}, LVe/l;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-direct {v4, v3, v5}, Lle/X;-><init>(Lle/h$a;LVe/l;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v4}, Lle/y;->n(Lle/Y;)V

    .line 52
    .line 53
    .line 54
    add-int/lit8 v2, v2, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    new-instance v0, Lje/b;

    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    const/4 v2, 0x4

    .line 61
    invoke-direct {v0, v2, v1, v1}, Lje/b;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, v0}, Lle/y;->j(Lje/b;)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Lle/y;->g:Lke/a$f;

    .line 68
    .line 69
    invoke-interface {v0}, Lke/a$f;->k()Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_1

    .line 74
    .line 75
    new-instance v1, LG5/m;

    .line 76
    .line 77
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    iput-object p0, v1, LG5/m;->a:Ljava/lang/Object;

    .line 84
    .line 85
    invoke-interface {v0, v1}, Lke/a$f;->d(LG5/m;)V

    .line 86
    .line 87
    .line 88
    :cond_1
    return-void
.end method

.method public final p()V
    .locals 12

    .line 1
    iget-object v0, p0, Lle/y;->r:Lle/e;

    .line 2
    .line 3
    iget-object v1, v0, Lle/e;->H:LGe/f;

    .line 4
    .line 5
    invoke-static {v1}, Lne/m;->c(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lle/y;->g:Lke/a$f;

    .line 9
    .line 10
    invoke-interface {v1}, Lke/a$f;->k()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_6

    .line 15
    .line 16
    invoke-interface {v1}, Lke/a$f;->b()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    goto/16 :goto_3

    .line 23
    .line 24
    :cond_0
    const/16 v2, 0xa

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    :try_start_0
    iget-object v4, v0, Lle/e;->g:Lne/A;

    .line 28
    .line 29
    iget-object v5, v0, Lle/e;->e:Landroid/content/Context;

    .line 30
    .line 31
    invoke-virtual {v4, v5, v1}, Lne/A;->a(Landroid/content/Context;Lke/a$f;)I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    new-instance v0, Lje/b;

    .line 38
    .line 39
    invoke-direct {v0, v4, v3, v3}, Lje/b;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0}, Lje/b;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    add-int/lit8 v1, v1, 0x23

    .line 59
    .line 60
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    add-int/2addr v1, v4

    .line 65
    new-instance v4, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v0, v3}, Lle/y;->m(Lje/b;Ljava/lang/RuntimeException;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :catch_0
    move-exception v0

    .line 75
    goto :goto_2

    .line 76
    :cond_1
    new-instance v4, Lle/B;

    .line 77
    .line 78
    iget-object v5, p0, Lle/y;->h:Lle/a;

    .line 79
    .line 80
    invoke-direct {v4, v0, v1, v5}, Lle/B;-><init>(Lle/e;Lke/a$f;Lle/a;)V

    .line 81
    .line 82
    .line 83
    invoke-interface {v1}, Lke/a$f;->g()Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_5

    .line 88
    .line 89
    iget-object v10, p0, Lle/y;->m:Lle/O;

    .line 90
    .line 91
    invoke-static {v10}, Lne/m;->h(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, v10, Lle/O;->k:LSe/f;

    .line 95
    .line 96
    if-eqz v0, :cond_2

    .line 97
    .line 98
    invoke-interface {v0}, Lke/a$f;->j()V

    .line 99
    .line 100
    .line 101
    :cond_2
    invoke-static {v10}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    iget-object v8, v10, Lle/O;->j:Lne/d;

    .line 110
    .line 111
    iput-object v0, v8, Lne/d;->h:Ljava/lang/Integer;

    .line 112
    .line 113
    iget-object v0, v10, Lle/O;->g:LGe/f;

    .line 114
    .line 115
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    iget-object v6, v10, Lle/O;->f:Landroid/content/Context;

    .line 120
    .line 121
    iget-object v9, v8, Lne/d;->g:LSe/a;

    .line 122
    .line 123
    iget-object v5, v10, Lle/O;->h:LSe/b;

    .line 124
    .line 125
    move-object v11, v10

    .line 126
    invoke-virtual/range {v5 .. v11}, LSe/b;->b(Landroid/content/Context;Landroid/os/Looper;Lne/d;Ljava/lang/Object;Lke/g$a;Lke/g$b;)Lke/a$f;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    check-cast v5, LSe/f;

    .line 131
    .line 132
    iput-object v5, v10, Lle/O;->k:LSe/f;

    .line 133
    .line 134
    iput-object v4, v10, Lle/O;->l:Lle/B;

    .line 135
    .line 136
    iget-object v5, v10, Lle/O;->i:Ljava/util/Set;

    .line 137
    .line 138
    if-eqz v5, :cond_4

    .line 139
    .line 140
    invoke-interface {v5}, Ljava/util/Set;->isEmpty()Z

    .line 141
    .line 142
    .line 143
    move-result v5

    .line 144
    if-eqz v5, :cond_3

    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_3
    iget-object v0, v10, Lle/O;->k:LSe/f;

    .line 148
    .line 149
    invoke-interface {v0}, LSe/f;->f()V

    .line 150
    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_4
    :goto_0
    new-instance v5, Landroidx/biometric/e;

    .line 154
    .line 155
    invoke-direct {v5, v10}, Landroidx/biometric/e;-><init>(Lle/O;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 159
    .line 160
    .line 161
    :cond_5
    :goto_1
    :try_start_1
    invoke-interface {v1, v4}, Lke/a$f;->l(Lne/b$c;)V
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :catch_1
    move-exception v0

    .line 166
    new-instance v1, Lje/b;

    .line 167
    .line 168
    invoke-direct {v1, v2, v3, v3}, Lje/b;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0, v1, v0}, Lle/y;->m(Lje/b;Ljava/lang/RuntimeException;)V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :goto_2
    new-instance v1, Lje/b;

    .line 176
    .line 177
    invoke-direct {v1, v2, v3, v3}, Lje/b;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, v1, v0}, Lle/y;->m(Lje/b;Ljava/lang/RuntimeException;)V

    .line 181
    .line 182
    .line 183
    :cond_6
    :goto_3
    return-void
.end method

.method public final s(Lje/b;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lle/y;->m(Lje/b;Ljava/lang/RuntimeException;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
