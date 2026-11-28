.class public final LLe/n;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LLe/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LLe/v;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/HashMap;

.field public final c:Ljava/util/HashMap;

.field public final d:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(LLe/v;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LLe/n;->b:Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LLe/n;->c:Ljava/util/HashMap;

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LLe/n;->d:Ljava/util/HashMap;

    .line 24
    .line 25
    iput-object p1, p0, LLe/n;->a:LLe/v;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final a(LLe/q;Lle/h;LPe/j;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLe/n;->a:LLe/v;

    .line 2
    .line 3
    iget-object v0, v0, LLe/v;->a:LLe/w;

    .line 4
    .line 5
    invoke-virtual {v0}, Lne/b;->r()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p2, Lle/h;->c:Lle/h$a;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    :goto_0
    move-object v8, p2

    .line 14
    goto :goto_2

    .line 15
    :cond_0
    iget-object v1, p0, LLe/n;->d:Ljava/util/HashMap;

    .line 16
    .line 17
    monitor-enter v1

    .line 18
    :try_start_0
    iget-object v2, p0, LLe/n;->d:Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, LLe/k;

    .line 25
    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    new-instance v2, LLe/k;

    .line 29
    .line 30
    invoke-direct {v2, p2}, LLe/k;-><init>(Lle/h;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    move-object p2, v2

    .line 34
    goto :goto_1

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    move-object p0, v0

    .line 37
    goto :goto_3

    .line 38
    :goto_1
    iget-object v2, p0, LLe/n;->d:Ljava/util/HashMap;

    .line 39
    .line 40
    invoke-virtual {v2, v0, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    goto :goto_0

    .line 45
    :goto_2
    if-nez v8, :cond_2

    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    iget-object p0, p0, LLe/n;->a:LLe/v;

    .line 49
    .line 50
    invoke-virtual {p0}, LLe/v;->a()LLe/h;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    new-instance v3, LLe/s;

    .line 55
    .line 56
    const/4 v7, 0x0

    .line 57
    const/4 v4, 0x1

    .line 58
    const/4 v6, 0x0

    .line 59
    move-object v5, p1

    .line 60
    move-object v9, p3

    .line 61
    invoke-direct/range {v3 .. v9}, LLe/s;-><init>(ILLe/q;Landroid/os/IBinder;Landroid/app/PendingIntent;Landroid/os/IBinder;Landroid/os/IBinder;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p0, v3}, LLe/h;->A1(LLe/s;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :goto_3
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    throw p0
.end method

.method public final b()V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v1, p0, LLe/n;->b:Ljava/util/HashMap;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-object v0, p0, LLe/n;->b:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    move-object v6, v2

    .line 25
    check-cast v6, LLe/m;

    .line 26
    .line 27
    if-eqz v6, :cond_0

    .line 28
    .line 29
    iget-object v2, p0, LLe/n;->a:LLe/v;

    .line 30
    .line 31
    invoke-virtual {v2}, LLe/v;->a()LLe/h;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v3, LLe/s;

    .line 36
    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v8, 0x0

    .line 39
    const/4 v4, 0x2

    .line 40
    const/4 v5, 0x0

    .line 41
    const/4 v9, 0x0

    .line 42
    invoke-direct/range {v3 .. v9}, LLe/s;-><init>(ILLe/q;Landroid/os/IBinder;Landroid/app/PendingIntent;Landroid/os/IBinder;Landroid/os/IBinder;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v2, v3}, LLe/h;->A1(LLe/s;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception v0

    .line 50
    move-object p0, v0

    .line 51
    goto/16 :goto_5

    .line 52
    .line 53
    :cond_1
    iget-object v0, p0, LLe/n;->b:Ljava/util/HashMap;

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 56
    .line 57
    .line 58
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    iget-object v2, p0, LLe/n;->d:Ljava/util/HashMap;

    .line 60
    .line 61
    monitor-enter v2

    .line 62
    :try_start_1
    iget-object v0, p0, LLe/n;->d:Ljava/util/HashMap;

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_3

    .line 77
    .line 78
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    move-object v8, v1

    .line 83
    check-cast v8, LLe/k;

    .line 84
    .line 85
    if-eqz v8, :cond_2

    .line 86
    .line 87
    iget-object v1, p0, LLe/n;->a:LLe/v;

    .line 88
    .line 89
    invoke-virtual {v1}, LLe/v;->a()LLe/h;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    new-instance v3, LLe/s;

    .line 94
    .line 95
    const/4 v6, 0x0

    .line 96
    const/4 v7, 0x0

    .line 97
    const/4 v9, 0x0

    .line 98
    const/4 v4, 0x2

    .line 99
    const/4 v5, 0x0

    .line 100
    invoke-direct/range {v3 .. v9}, LLe/s;-><init>(ILLe/q;Landroid/os/IBinder;Landroid/app/PendingIntent;Landroid/os/IBinder;Landroid/os/IBinder;)V

    .line 101
    .line 102
    .line 103
    invoke-interface {v1, v3}, LLe/h;->A1(LLe/s;)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :catchall_1
    move-exception v0

    .line 108
    move-object p0, v0

    .line 109
    goto :goto_4

    .line 110
    :cond_3
    iget-object v0, p0, LLe/n;->d:Ljava/util/HashMap;

    .line 111
    .line 112
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 113
    .line 114
    .line 115
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 116
    iget-object v1, p0, LLe/n;->c:Ljava/util/HashMap;

    .line 117
    .line 118
    monitor-enter v1

    .line 119
    :try_start_2
    iget-object v0, p0, LLe/n;->c:Ljava/util/HashMap;

    .line 120
    .line 121
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    :cond_4
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_5

    .line 134
    .line 135
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    check-cast v2, LLe/l;

    .line 140
    .line 141
    if-eqz v2, :cond_4

    .line 142
    .line 143
    iget-object v3, p0, LLe/n;->a:LLe/v;

    .line 144
    .line 145
    invoke-virtual {v3}, LLe/v;->a()LLe/h;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    new-instance v4, LLe/z;

    .line 150
    .line 151
    const/4 v5, 0x2

    .line 152
    const/4 v6, 0x0

    .line 153
    invoke-direct {v4, v5, v6, v2, v6}, LLe/z;-><init>(ILLe/x;Landroid/os/IBinder;Landroid/os/IBinder;)V

    .line 154
    .line 155
    .line 156
    invoke-interface {v3, v4}, LLe/h;->U0(LLe/z;)V

    .line 157
    .line 158
    .line 159
    goto :goto_2

    .line 160
    :catchall_2
    move-exception v0

    .line 161
    move-object p0, v0

    .line 162
    goto :goto_3

    .line 163
    :cond_5
    iget-object p0, p0, LLe/n;->c:Ljava/util/HashMap;

    .line 164
    .line 165
    invoke-virtual {p0}, Ljava/util/HashMap;->clear()V

    .line 166
    .line 167
    .line 168
    monitor-exit v1

    .line 169
    return-void

    .line 170
    :goto_3
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 171
    throw p0

    .line 172
    :goto_4
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 173
    throw p0

    .line 174
    :goto_5
    :try_start_4
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 175
    throw p0
.end method
