.class public final Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi$AMDJob;,
        Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 16

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Llb/a;->a()LCk/b0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v0, v0, LCk/b0;->a:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Landroid/content/Context;

    .line 20
    .line 21
    invoke-static {v0}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "getInstance(...)"

    .line 26
    .line 27
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-class v3, Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi$AMDJob;

    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v1, v4}, LN5/Z;->c(Ljava/lang/String;)LM5/w;

    .line 37
    .line 38
    .line 39
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi;->a()V

    .line 40
    .line 41
    .line 42
    new-instance v1, Landroidx/work/impl/utils/h;

    .line 43
    .line 44
    sget-object v1, LM5/s;->NOT_REQUIRED:LM5/s;

    .line 45
    .line 46
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 47
    .line 48
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 49
    .line 50
    .line 51
    sget-object v6, LM5/s;->UNMETERED:LM5/s;

    .line 52
    .line 53
    const-string v4, "networkType"

    .line 54
    .line 55
    invoke-static {v6, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    new-instance v5, Landroidx/work/impl/utils/h;

    .line 59
    .line 60
    const/4 v4, 0x0

    .line 61
    invoke-direct {v5, v4}, Landroidx/work/impl/utils/h;-><init>(Landroid/net/NetworkRequest;)V

    .line 62
    .line 63
    .line 64
    invoke-static {v1}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 65
    .line 66
    .line 67
    move-result-object v15

    .line 68
    new-instance v4, LM5/e;

    .line 69
    .line 70
    const/4 v9, 0x0

    .line 71
    const/4 v10, 0x0

    .line 72
    const/4 v7, 0x1

    .line 73
    const/4 v8, 0x0

    .line 74
    const-wide/16 v11, -0x1

    .line 75
    .line 76
    move-wide v13, v11

    .line 77
    invoke-direct/range {v4 .. v15}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 78
    .line 79
    .line 80
    new-instance v1, LM5/B$a;

    .line 81
    .line 82
    const-wide/16 v5, 0x1

    .line 83
    .line 84
    sget-object v7, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 85
    .line 86
    invoke-direct {v1, v3, v5, v6, v7}, LM5/B$a;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V

    .line 87
    .line 88
    .line 89
    iget-object v5, v1, LM5/E$a;->b:LU5/z;

    .line 90
    .line 91
    iput-object v4, v5, LU5/z;->j:LM5/e;

    .line 92
    .line 93
    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    iget-object v5, v1, LM5/E$a;->c:Ljava/util/Set;

    .line 98
    .line 99
    invoke-interface {v5, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1}, LM5/E$a;->a()LM5/E;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, LM5/B;

    .line 107
    .line 108
    invoke-static {v0}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    sget-object v3, LM5/i;->KEEP:LM5/i;

    .line 120
    .line 121
    invoke-virtual {v0, v2, v3, v1}, LN5/Z;->d(Ljava/lang/String;LM5/i;LM5/B;)LM5/v;

    .line 122
    .line 123
    .line 124
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi;->b()Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p0, :cond_2

    .line 7
    .line 8
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Llb/a;->a()LCk/b0;

    .line 13
    .line 14
    .line 15
    const-class p0, Lnb/c;

    .line 16
    .line 17
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 18
    .line 19
    invoke-virtual {v1, p0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    monitor-enter p0

    .line 24
    :try_start_0
    sget-object v1, Lcom/google/android/gms/internal/measurement/j2;->d:Lnb/c;

    .line 25
    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    new-instance v1, Lnb/c;

    .line 29
    .line 30
    invoke-direct {v1}, Lnb/c;-><init>()V

    .line 31
    .line 32
    .line 33
    sput-object v1, Lcom/google/android/gms/internal/measurement/j2;->d:Lnb/c;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    :goto_0
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    monitor-exit p0

    .line 41
    sget-object p0, Lcom/google/android/gms/internal/measurement/j2;->d:Lnb/c;

    .line 42
    .line 43
    if-eqz p0, :cond_1

    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    const-string p0, "sStoreClientConnectorTempInstance"

    .line 47
    .line 48
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw v0

    .line 52
    :goto_1
    monitor-exit p0

    .line 53
    throw v0

    .line 54
    :cond_2
    throw v0
.end method

.method public final b()Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi$a;
    .locals 6

    .line 1
    const-string p0, "Content: "

    .line 2
    .line 3
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Llb/a;->a()LCk/b0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v0, v0, LCk/b0;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Landroid/content/Context;

    .line 14
    .line 15
    new-instance v1, Ljava/io/File;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v2, "va_model.ptl"

    .line 22
    .line 23
    invoke-direct {v1, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v1, 0x0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    return-object v1

    .line 34
    :cond_0
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Llb/a;->i()Ljava/io/File;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v2, Ljava/io/File;

    .line 43
    .line 44
    const-class v3, Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi$a;

    .line 45
    .line 46
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 47
    .line 48
    invoke-virtual {v4, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-interface {v3}, Lvi/d;->i()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    if-nez v3, :cond_1

    .line 57
    .line 58
    const-string v3, "unknown"

    .line 59
    .line 60
    :cond_1
    const-string v4, ".json"

    .line 61
    .line 62
    invoke-virtual {v3, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-direct {v2, v0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    sget-object v0, Ljb/n;->a:Ljb/n;

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    const-class v0, Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi$a;

    .line 78
    .line 79
    monitor-enter v0

    .line 80
    :try_start_0
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-nez v3, :cond_2

    .line 85
    .line 86
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    .line 88
    .line 89
    monitor-exit v0

    .line 90
    goto :goto_1

    .line 91
    :catchall_0
    move-exception p0

    .line 92
    goto :goto_2

    .line 93
    :cond_2
    :try_start_1
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 94
    .line 95
    const-string v4, "UTF_8"

    .line 96
    .line 97
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v2, v3}, Lli/d;->j(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 104
    :try_start_2
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    if-nez v4, :cond_3

    .line 109
    .line 110
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 111
    .line 112
    .line 113
    monitor-exit v0

    .line 114
    goto :goto_1

    .line 115
    :cond_3
    :try_start_3
    invoke-static {}, Ljb/n;->c()Lcom/google/gson/Gson;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    const-class v5, Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi$a;

    .line 120
    .line 121
    invoke-virtual {v4, v3, v5}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 125
    if-nez p0, :cond_4

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_4
    move-object v1, p0

    .line 129
    :goto_0
    monitor-exit v0

    .line 130
    :goto_1
    check-cast v1, Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi$a;

    .line 131
    .line 132
    return-object v1

    .line 133
    :catch_0
    move-exception v1

    .line 134
    :try_start_4
    sget-object v4, Ljb/n;->a:Ljb/n;

    .line 135
    .line 136
    const-string v5, "Failed to parse JSON"

    .line 137
    .line 138
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    .line 141
    const/4 v4, 0x1

    .line 142
    invoke-static {v5, v1, v2, v4, v3}, Ljb/n;->d(Ljava/lang/String;Ljava/lang/Exception;Ljava/io/File;ZLjava/lang/String;)V

    .line 143
    .line 144
    .line 145
    new-instance v4, Ljava/lang/RuntimeException;

    .line 146
    .line 147
    invoke-virtual {p0, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    invoke-direct {v4, p0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 152
    .line 153
    .line 154
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-virtual {p0, v4}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 159
    .line 160
    .line 161
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->sendUnsentReports()V

    .line 166
    .line 167
    .line 168
    invoke-static {v2}, LE/a;->e(Ljava/io/File;)V

    .line 169
    .line 170
    .line 171
    throw v1

    .line 172
    :catch_1
    move-exception p0

    .line 173
    sget-object v1, Ljb/n;->a:Ljb/n;

    .line 174
    .line 175
    const-string v3, "Failed to read preferences file"

    .line 176
    .line 177
    const/16 v4, 0x18

    .line 178
    .line 179
    invoke-static {v1, v3, p0, v2, v4}, Ljb/n;->e(Ljb/n;Ljava/lang/String;Ljava/lang/Exception;Ljava/io/File;I)V

    .line 180
    .line 181
    .line 182
    invoke-static {v2}, LE/a;->e(Ljava/io/File;)V

    .line 183
    .line 184
    .line 185
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 186
    :goto_2
    monitor-exit v0

    .line 187
    throw p0
.end method
