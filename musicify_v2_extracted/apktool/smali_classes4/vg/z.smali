.class public final Lvg/z;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lvg/E;

.field public final c:LRe/C3;

.field public final d:J

.field public e:Lvg/A;

.field public f:Lvg/A;

.field public g:Z

.field public h:Lvg/u;

.field public final i:Lvg/K;

.field public final j:LBg/g;

.field public final k:LG8/p;

.field public final l:LJ4/P0;

.field public final m:Lvg/l;

.field public final n:Lsg/c;

.field public final o:Lsg/h;

.field public final p:Lwg/i;


# direct methods
.method public constructor <init>(Lkg/f;Lvg/K;Lsg/c;Lvg/E;LG8/p;LJ4/P0;LBg/g;Lvg/l;Lsg/h;Lwg/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Lvg/z;->b:Lvg/E;

    .line 5
    .line 6
    invoke-virtual {p1}, Lkg/f;->a()V

    .line 7
    .line 8
    .line 9
    iget-object p1, p1, Lkg/f;->a:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p1, p0, Lvg/z;->a:Landroid/content/Context;

    .line 12
    .line 13
    iput-object p2, p0, Lvg/z;->i:Lvg/K;

    .line 14
    .line 15
    iput-object p3, p0, Lvg/z;->n:Lsg/c;

    .line 16
    .line 17
    iput-object p5, p0, Lvg/z;->k:LG8/p;

    .line 18
    .line 19
    iput-object p6, p0, Lvg/z;->l:LJ4/P0;

    .line 20
    .line 21
    iput-object p7, p0, Lvg/z;->j:LBg/g;

    .line 22
    .line 23
    iput-object p8, p0, Lvg/z;->m:Lvg/l;

    .line 24
    .line 25
    iput-object p9, p0, Lvg/z;->o:Lsg/h;

    .line 26
    .line 27
    iput-object p10, p0, Lvg/z;->p:Lwg/i;

    .line 28
    .line 29
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 30
    .line 31
    .line 32
    move-result-wide p1

    .line 33
    iput-wide p1, p0, Lvg/z;->d:J

    .line 34
    .line 35
    new-instance p1, LRe/C3;

    .line 36
    .line 37
    invoke-direct {p1}, LRe/C3;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lvg/z;->c:LRe/C3;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final a(LDg/h;)V
    .locals 5

    .line 1
    invoke-static {}, Lwg/i;->a()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lwg/i;->a()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lvg/z;->e:Lvg/A;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    :try_start_0
    iget-object v1, v0, Lvg/A;->a:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v0, v0, Lvg/A;->b:LBg/g;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    new-instance v2, Ljava/io/File;

    .line 20
    .line 21
    iget-object v0, v0, LBg/g;->c:Ljava/io/File;

    .line 22
    .line 23
    invoke-direct {v2, v0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/io/File;->createNewFile()Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    :catch_0
    const-string v0, "FirebaseCrashlytics"

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 33
    .line 34
    .line 35
    :try_start_1
    iget-object v2, p0, Lvg/z;->k:LG8/p;

    .line 36
    .line 37
    new-instance v3, Lvg/y;

    .line 38
    .line 39
    invoke-direct {v3, p0}, Lvg/y;-><init>(Lvg/z;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2, v3}, LG8/p;->a(Lug/a;)V

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lvg/z;->h:Lvg/u;

    .line 46
    .line 47
    invoke-virtual {v2}, Lvg/u;->f()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1}, LDg/h;->b()LDg/d;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    iget-object v2, v2, LDg/d;->b:LDg/d$a;

    .line 55
    .line 56
    iget-boolean v2, v2, LDg/d$a;->a:Z

    .line 57
    .line 58
    if-eqz v2, :cond_2

    .line 59
    .line 60
    iget-object v2, p0, Lvg/z;->h:Lvg/u;

    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    invoke-static {}, Lwg/i;->a()V

    .line 66
    .line 67
    .line 68
    iget-object v3, v2, Lvg/u;->n:Lvg/D;

    .line 69
    .line 70
    const/4 v4, 0x1

    .line 71
    if-eqz v3, :cond_0

    .line 72
    .line 73
    iget-object v3, v3, Lvg/D;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 74
    .line 75
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-eqz v3, :cond_0

    .line 80
    .line 81
    move v3, v4

    .line 82
    goto :goto_0

    .line 83
    :cond_0
    const/4 v3, 0x0

    .line 84
    :goto_0
    if-eqz v3, :cond_1

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_1
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 88
    .line 89
    .line 90
    :try_start_2
    invoke-virtual {v2, v4, p1, v4}, Lvg/u;->b(ZLDg/h;Z)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 91
    .line 92
    .line 93
    :try_start_3
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 94
    .line 95
    .line 96
    :catch_1
    :goto_1
    iget-object v0, p0, Lvg/z;->h:Lvg/u;

    .line 97
    .line 98
    iget-object p1, p1, LDg/h;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 99
    .line 100
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, LVe/l;

    .line 105
    .line 106
    iget-object p1, p1, LVe/l;->a:LVe/F;

    .line 107
    .line 108
    invoke-virtual {v0, p1}, Lvg/u;->g(LVe/F;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 109
    .line 110
    .line 111
    invoke-static {}, Lwg/i;->a()V

    .line 112
    .line 113
    .line 114
    :try_start_4
    iget-object p0, p0, Lvg/z;->e:Lvg/A;

    .line 115
    .line 116
    iget-object p1, p0, Lvg/A;->a:Ljava/lang/String;

    .line 117
    .line 118
    iget-object p0, p0, Lvg/A;->b:LBg/g;

    .line 119
    .line 120
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    new-instance v0, Ljava/io/File;

    .line 124
    .line 125
    iget-object p0, p0, LBg/g;->c:Ljava/io/File;

    .line 126
    .line 127
    invoke-direct {v0, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    :goto_2
    invoke-virtual {v0}, Ljava/io/File;->delete()Z
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 131
    .line 132
    .line 133
    goto :goto_4

    .line 134
    :catchall_0
    move-exception p1

    .line 135
    goto :goto_3

    .line 136
    :cond_2
    const/4 p1, 0x3

    .line 137
    :try_start_5
    invoke-static {v0, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 138
    .line 139
    .line 140
    new-instance p1, Ljava/lang/RuntimeException;

    .line 141
    .line 142
    const-string v0, "Collection of crash reports disabled in Crashlytics settings."

    .line 143
    .line 144
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    throw p1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 148
    :goto_3
    invoke-static {}, Lwg/i;->a()V

    .line 149
    .line 150
    .line 151
    :try_start_6
    iget-object p0, p0, Lvg/z;->e:Lvg/A;

    .line 152
    .line 153
    iget-object v0, p0, Lvg/A;->a:Ljava/lang/String;

    .line 154
    .line 155
    iget-object p0, p0, Lvg/A;->b:LBg/g;

    .line 156
    .line 157
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 158
    .line 159
    .line 160
    new-instance v1, Ljava/io/File;

    .line 161
    .line 162
    iget-object p0, p0, LBg/g;->c:Ljava/io/File;

    .line 163
    .line 164
    invoke-direct {v1, p0, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1}, Ljava/io/File;->delete()Z
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2

    .line 168
    .line 169
    .line 170
    :catch_2
    throw p1

    .line 171
    :catch_3
    invoke-static {}, Lwg/i;->a()V

    .line 172
    .line 173
    .line 174
    :try_start_7
    iget-object p0, p0, Lvg/z;->e:Lvg/A;

    .line 175
    .line 176
    iget-object p1, p0, Lvg/A;->a:Ljava/lang/String;

    .line 177
    .line 178
    iget-object p0, p0, Lvg/A;->b:LBg/g;

    .line 179
    .line 180
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    new-instance v0, Ljava/io/File;

    .line 184
    .line 185
    iget-object p0, p0, LBg/g;->c:Ljava/io/File;

    .line 186
    .line 187
    invoke-direct {v0, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_4

    .line 188
    .line 189
    .line 190
    goto :goto_2

    .line 191
    :catch_4
    :goto_4
    return-void
.end method

.method public final b(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lvg/z;->b:Lvg/E;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    move-object v0, p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    :try_start_0
    iget-object v0, p0, Lvg/E;->b:Lkg/f;

    .line 9
    .line 10
    invoke-virtual {v0}, Lkg/f;->a()V

    .line 11
    .line 12
    .line 13
    iget-object v0, v0, Lkg/f;->a:Landroid/content/Context;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lvg/E;->a(Landroid/content/Context;)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :goto_0
    iput-object v0, p0, Lvg/E;->f:Ljava/lang/Boolean;

    .line 20
    .line 21
    iget-object v0, p0, Lvg/E;->a:Landroid/content/SharedPreferences;

    .line 22
    .line 23
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "firebase_crashlytics_collection_enabled"

    .line 28
    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 40
    .line 41
    .line 42
    :goto_1
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lvg/E;->c:Ljava/lang/Object;

    .line 46
    .line 47
    monitor-enter p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 48
    :try_start_1
    invoke-virtual {p0}, Lvg/E;->b()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    iget-boolean v0, p0, Lvg/E;->e:Z

    .line 55
    .line 56
    if-nez v0, :cond_3

    .line 57
    .line 58
    iget-object v0, p0, Lvg/E;->d:LVe/l;

    .line 59
    .line 60
    const/4 v1, 0x0

    .line 61
    invoke-virtual {v0, v1}, LVe/l;->d(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    const/4 v0, 0x1

    .line 65
    iput-boolean v0, p0, Lvg/E;->e:Z

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :catchall_0
    move-exception v0

    .line 69
    goto :goto_3

    .line 70
    :cond_2
    iget-boolean v0, p0, Lvg/E;->e:Z

    .line 71
    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    new-instance v0, LVe/l;

    .line 75
    .line 76
    invoke-direct {v0}, LVe/l;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object v0, p0, Lvg/E;->d:LVe/l;

    .line 80
    .line 81
    const/4 v0, 0x0

    .line 82
    iput-boolean v0, p0, Lvg/E;->e:Z

    .line 83
    .line 84
    :cond_3
    :goto_2
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    monitor-exit p0

    .line 86
    return-void

    .line 87
    :goto_3
    :try_start_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 88
    :try_start_3
    throw v0

    .line 89
    :catchall_1
    move-exception p1

    .line 90
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 91
    throw p1
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lvg/z;->p:Lwg/i;

    .line 2
    .line 3
    iget-object v0, v0, Lwg/i;->a:Lwg/b;

    .line 4
    .line 5
    new-instance v1, Lvg/v;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p2}, Lvg/v;-><init>(Lvg/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lwg/b;->a(Ljava/lang/Runnable;)LVe/k;

    .line 11
    .line 12
    .line 13
    return-void
.end method
