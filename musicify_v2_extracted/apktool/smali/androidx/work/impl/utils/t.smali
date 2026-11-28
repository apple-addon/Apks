.class public final synthetic Landroidx/work/impl/utils/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Landroidx/work/impl/utils/u;

.field public final synthetic b:Ljava/util/UUID;

.field public final synthetic c:LM5/k;

.field public final synthetic d:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroidx/work/impl/utils/u;Ljava/util/UUID;LM5/k;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/work/impl/utils/t;->a:Landroidx/work/impl/utils/u;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/work/impl/utils/t;->b:Ljava/util/UUID;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/work/impl/utils/t;->c:LM5/k;

    .line 9
    .line 10
    iput-object p4, p0, Landroidx/work/impl/utils/t;->d:Landroid/content/Context;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/t;->a:Landroidx/work/impl/utils/u;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/work/impl/utils/t;->b:Ljava/util/UUID;

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/work/impl/utils/t;->c:LM5/k;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/work/impl/utils/t;->d:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget-object v3, v0, Landroidx/work/impl/utils/u;->c:LU5/A;

    .line 17
    .line 18
    invoke-interface {v3, v1}, LU5/A;->i(Ljava/lang/String;)LU5/z;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    if-eqz v3, :cond_2

    .line 23
    .line 24
    iget-object v4, v3, LU5/z;->b:LM5/C$b;

    .line 25
    .line 26
    invoke-virtual {v4}, LM5/C$b;->a()Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-nez v4, :cond_2

    .line 31
    .line 32
    iget-object v0, v0, Landroidx/work/impl/utils/u;->b:LT5/a;

    .line 33
    .line 34
    check-cast v0, LN5/p;

    .line 35
    .line 36
    iget-object v4, v0, LN5/p;->k:Ljava/lang/Object;

    .line 37
    .line 38
    monitor-enter v4

    .line 39
    :try_start_0
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    iget-object v5, v0, LN5/p;->g:Ljava/util/HashMap;

    .line 47
    .line 48
    invoke-virtual {v5, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    check-cast v5, LN5/j0;

    .line 53
    .line 54
    if-eqz v5, :cond_1

    .line 55
    .line 56
    iget-object v6, v0, LN5/p;->a:Landroid/os/PowerManager$WakeLock;

    .line 57
    .line 58
    if-nez v6, :cond_0

    .line 59
    .line 60
    iget-object v6, v0, LN5/p;->b:Landroid/content/Context;

    .line 61
    .line 62
    invoke-static {v6}, Landroidx/work/impl/utils/p;->a(Landroid/content/Context;)Landroid/os/PowerManager$WakeLock;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    iput-object v6, v0, LN5/p;->a:Landroid/os/PowerManager$WakeLock;

    .line 67
    .line 68
    invoke-virtual {v6}, Landroid/os/PowerManager$WakeLock;->acquire()V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :catchall_0
    move-exception p0

    .line 73
    goto :goto_1

    .line 74
    :cond_0
    :goto_0
    iget-object v6, v0, LN5/p;->f:Ljava/util/HashMap;

    .line 75
    .line 76
    invoke-virtual {v6, v1, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    iget-object v1, v0, LN5/p;->b:Landroid/content/Context;

    .line 80
    .line 81
    iget-object v5, v5, LN5/j0;->a:LU5/z;

    .line 82
    .line 83
    invoke-static {v5}, LGj/f;->j(LU5/z;)LU5/r;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    invoke-static {v1, v5, v2}, LT5/b;->a(Landroid/content/Context;LU5/r;LM5/k;)Landroid/content/Intent;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    iget-object v0, v0, LN5/p;->b:Landroid/content/Context;

    .line 92
    .line 93
    invoke-virtual {v0, v1}, Landroid/content/Context;->startForegroundService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 94
    .line 95
    .line 96
    :cond_1
    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    invoke-static {v3}, LGj/f;->j(LU5/z;)LU5/r;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    sget v1, LT5/b;->k:I

    .line 102
    .line 103
    new-instance v1, Landroid/content/Intent;

    .line 104
    .line 105
    const-class v3, Landroidx/work/impl/foreground/SystemForegroundService;

    .line 106
    .line 107
    invoke-direct {v1, p0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 108
    .line 109
    .line 110
    const-string v3, "ACTION_NOTIFY"

    .line 111
    .line 112
    invoke-virtual {v1, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 113
    .line 114
    .line 115
    iget v3, v2, LM5/k;->a:I

    .line 116
    .line 117
    const-string v4, "KEY_NOTIFICATION_ID"

    .line 118
    .line 119
    invoke-virtual {v1, v4, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 120
    .line 121
    .line 122
    const-string v3, "KEY_FOREGROUND_SERVICE_TYPE"

    .line 123
    .line 124
    iget v4, v2, LM5/k;->b:I

    .line 125
    .line 126
    invoke-virtual {v1, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 127
    .line 128
    .line 129
    const-string v3, "KEY_NOTIFICATION"

    .line 130
    .line 131
    iget-object v2, v2, LM5/k;->c:Landroid/app/Notification;

    .line 132
    .line 133
    invoke-virtual {v1, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 134
    .line 135
    .line 136
    iget-object v2, v0, LU5/r;->a:Ljava/lang/String;

    .line 137
    .line 138
    const-string v3, "KEY_WORKSPEC_ID"

    .line 139
    .line 140
    invoke-virtual {v1, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 141
    .line 142
    .line 143
    const-string v2, "KEY_GENERATION"

    .line 144
    .line 145
    iget v0, v0, LU5/r;->b:I

    .line 146
    .line 147
    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0, v1}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 151
    .line 152
    .line 153
    const/4 p0, 0x0

    .line 154
    return-object p0

    .line 155
    :goto_1
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 156
    throw p0

    .line 157
    :cond_2
    const-string p0, "Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result."

    .line 158
    .line 159
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 160
    .line 161
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    throw v0
.end method
