.class public final Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;
.super Landroidx/work/Worker;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/work/Worker;",
        "LDh/e<",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;",
        "Landroidx/work/Worker;",
        "LDh/e;",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/work/WorkerParameters;",
        "workerParameters",
        "<init>",
        "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V",
        "medialibrary_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public a:LHh/i;

.field public final b:Ljava/util/concurrent/CountDownLatch;

.field public c:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "workerParameters"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Ljava/util/concurrent/CountDownLatch;

    .line 15
    .line 16
    const/4 p2, 0x1

    .line 17
    invoke-direct {p1, p2}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;->b:Ljava/util/concurrent/CountDownLatch;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 2
    .line 3
    const-string v0, "state"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;->h()V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;->a:LHh/i;

    .line 19
    .line 20
    if-eqz p0, :cond_2

    .line 21
    .line 22
    invoke-static {p0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 27
    .line 28
    if-ne p1, v0, :cond_2

    .line 29
    .line 30
    iget-object p1, p0, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;->a:LHh/i;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    invoke-static {p1}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    iget-object p0, p0, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;->b:Ljava/util/concurrent/CountDownLatch;

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 40
    .line 41
    .line 42
    :cond_2
    return-void
.end method

.method public final doWork()Landroidx/work/c$a;
    .locals 7
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ApplySharedPref"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;->g()Landroid/content/SharedPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "lastExecutedForRevision"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;->g()Landroid/content/SharedPreferences;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    const-string v4, "inProgressRevision"

    .line 17
    .line 18
    invoke-interface {v3, v4, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x2

    .line 23
    if-ne v2, v3, :cond_0

    .line 24
    .line 25
    new-instance v5, Ljava/lang/Exception;

    .line 26
    .line 27
    const-string v6, "RefreshMetadataWorker last execution did not finish "

    .line 28
    .line 29
    invoke-static {v2, v6}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    invoke-direct {v5, v6}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v5}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    if-eqz v6, :cond_0

    .line 44
    .line 45
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    invoke-virtual {v6, v5}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    if-eq v0, v3, :cond_6

    .line 53
    .line 54
    if-eq v2, v3, :cond_6

    .line 55
    .line 56
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    move-object v2, v0

    .line 63
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 64
    .line 65
    iget-object v2, v2, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    const/4 v2, 0x0

    .line 69
    :goto_0
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    sget-object v5, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 73
    .line 74
    if-eq v2, v5, :cond_5

    .line 75
    .line 76
    if-eqz v0, :cond_5

    .line 77
    .line 78
    if-nez v2, :cond_2

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_2
    sget-object v5, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 82
    .line 83
    if-ne v2, v5, :cond_3

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;->h()V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_3
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 90
    .line 91
    sget-object v2, LWh/a;->c:LOh/f;

    .line 92
    .line 93
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->p:LXh/c;

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Lzh/i;->l(LOh/f;)LKh/u;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    sget-object v2, LFh/a;->e:LFh/a$j;

    .line 100
    .line 101
    invoke-virtual {v0, p0, v2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    iput-object v0, p0, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;->a:LHh/i;

    .line 106
    .line 107
    :goto_1
    iget-object v0, p0, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;->b:Ljava/util/concurrent/CountDownLatch;

    .line 108
    .line 109
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;->g()Landroid/content/SharedPreferences;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-interface {v0, v4}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 125
    .line 126
    .line 127
    iget-boolean v0, p0, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;->c:Z

    .line 128
    .line 129
    if-eqz v0, :cond_4

    .line 130
    .line 131
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;->g()Landroid/content/SharedPreferences;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-interface {p0, v1, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 144
    .line 145
    .line 146
    new-instance p0, Landroidx/work/c$a$c;

    .line 147
    .line 148
    invoke-direct {p0}, Landroidx/work/c$a$c;-><init>()V

    .line 149
    .line 150
    .line 151
    return-object p0

    .line 152
    :cond_4
    new-instance p0, Landroidx/work/c$a$b;

    .line 153
    .line 154
    invoke-direct {p0}, Landroidx/work/c$a$b;-><init>()V

    .line 155
    .line 156
    .line 157
    return-object p0

    .line 158
    :cond_5
    :goto_2
    new-instance p0, Landroidx/work/c$a$b;

    .line 159
    .line 160
    invoke-direct {p0}, Landroidx/work/c$a$b;-><init>()V

    .line 161
    .line 162
    .line 163
    return-object p0

    .line 164
    :cond_6
    new-instance p0, Landroidx/work/c$a$c;

    .line 165
    .line 166
    invoke-direct {p0}, Landroidx/work/c$a$c;-><init>()V

    .line 167
    .line 168
    .line 169
    return-object p0
.end method

.method public final g()Landroid/content/SharedPreferences;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/work/c;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "getApplicationContext(...)"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "refresh_metadata_prefs"

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v0, "getSharedPreferences(...)"

    .line 18
    .line 19
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public final h()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;->b:Ljava/util/concurrent/CountDownLatch;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;->g()Landroid/content/SharedPreferences;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "inProgressRevision"

    .line 22
    .line 23
    const/4 v3, 0x2

    .line 24
    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 29
    .line 30
    .line 31
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    iget-object v1, v0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 40
    .line 41
    new-instance v2, LI6/x;

    .line 42
    .line 43
    iget-object v3, v0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 44
    .line 45
    iget-object v3, v3, LE5/b;->a:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v3, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    const-string v4, "x"

    .line 54
    .line 55
    invoke-direct {v2, v3, v4, v0}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 56
    .line 57
    .line 58
    iput-object v1, v2, LI6/x;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 59
    .line 60
    sget-object v1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 61
    .line 62
    sget-object v3, LWh/a;->a:LOh/o;

    .line 63
    .line 64
    new-instance v3, LOh/d;

    .line 65
    .line 66
    invoke-direct {v3, v1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2, v3}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    new-instance v3, LG6/i;

    .line 74
    .line 75
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 76
    .line 77
    invoke-direct {v3, v2, v0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 78
    .line 79
    .line 80
    new-instance v4, LMh/f;

    .line 81
    .line 82
    invoke-direct {v4, v1, v3}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 83
    .line 84
    .line 85
    new-instance v1, LG6/h;

    .line 86
    .line 87
    invoke-direct {v1, v2, v0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 88
    .line 89
    .line 90
    new-instance v3, LMh/d;

    .line 91
    .line 92
    invoke-direct {v3, v4, v1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 93
    .line 94
    .line 95
    new-instance v1, LG6/j;

    .line 96
    .line 97
    invoke-direct {v1, v2, v0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 98
    .line 99
    .line 100
    new-instance v0, LMh/g;

    .line 101
    .line 102
    invoke-direct {v0, v3, v1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_1
    new-instance v1, LA6/b;

    .line 107
    .line 108
    new-instance v2, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    const-string v3, "Unable to Lookup and Refresh Catalog Items in Library because the library is not Ready and Writable yet."

    .line 111
    .line 112
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 116
    .line 117
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-direct {v1, v0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-static {v1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    :goto_0
    sget-object v1, LWh/a;->c:LOh/f;

    .line 132
    .line 133
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    new-instance v1, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker$a;

    .line 138
    .line 139
    invoke-direct {v1, p0}, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker$a;-><init>(Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;)V

    .line 140
    .line 141
    .line 142
    new-instance v2, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker$b;

    .line 143
    .line 144
    invoke-direct {v2, p0}, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker$b;-><init>(Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 148
    .line 149
    .line 150
    return-void
.end method
