.class public abstract Lcom/google/android/gms/internal/measurement/C2;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final g:Ljava/lang/Object;

.field public static volatile h:Lcom/google/android/gms/internal/measurement/r2;

.field public static final i:LO2/j;

.field public static final j:Ljava/util/concurrent/atomic/AtomicInteger;


# instance fields
.field public final a:Lcom/google/android/gms/internal/measurement/K2;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/Object;

.field public volatile d:I

.field public volatile e:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final f:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/measurement/C2;->g:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v0, LO2/j;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lcom/google/android/gms/internal/measurement/C2;->i:LO2/j;

    .line 19
    .line 20
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 23
    .line 24
    .line 25
    sput-object v0, Lcom/google/android/gms/internal/measurement/C2;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/measurement/K2;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/google/android/gms/internal/measurement/C2;->d:I

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/K2;->a:Landroid/net/Uri;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/C2;->a:Lcom/google/android/gms/internal/measurement/K2;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/google/android/gms/internal/measurement/C2;->b:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p3, p0, Lcom/google/android/gms/internal/measurement/C2;->c:Ljava/lang/Object;

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    iput-boolean p1, p0, Lcom/google/android/gms/internal/measurement/C2;->f:Z

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 25
    .line 26
    const-string p1, "Must pass a valid SharedPreferences file name or ContentProvider URI"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/google/android/gms/internal/measurement/C2;->f:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/google/android/gms/internal/measurement/C2;->i:LO2/j;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/google/android/gms/internal/measurement/C2;->b:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const-string v0, "flagName must not be null"

    .line 13
    .line 14
    invoke-static {v1, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    sget-object v0, Lcom/google/android/gms/internal/measurement/C2;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget v1, p0, Lcom/google/android/gms/internal/measurement/C2;->d:I

    .line 24
    .line 25
    if-ge v1, v0, :cond_8

    .line 26
    .line 27
    monitor-enter p0

    .line 28
    :try_start_0
    iget v1, p0, Lcom/google/android/gms/internal/measurement/C2;->d:I

    .line 29
    .line 30
    if-ge v1, v0, :cond_7

    .line 31
    .line 32
    sget-object v1, Lcom/google/android/gms/internal/measurement/C2;->h:Lcom/google/android/gms/internal/measurement/r2;

    .line 33
    .line 34
    sget-object v2, LTf/a;->a:LTf/a;

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    iget-object v4, v1, Lcom/google/android/gms/internal/measurement/r2;->b:LTf/r;

    .line 40
    .line 41
    if-eqz v4, :cond_1

    .line 42
    .line 43
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    invoke-interface {v4}, LTf/r;->get()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    check-cast v2, LTf/h;

    .line 51
    .line 52
    invoke-virtual {v2}, LTf/h;->b()Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_1

    .line 57
    .line 58
    invoke-virtual {v2}, LTf/h;->a()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    check-cast v3, Lcom/google/android/gms/internal/measurement/A2;

    .line 63
    .line 64
    iget-object v4, p0, Lcom/google/android/gms/internal/measurement/C2;->a:Lcom/google/android/gms/internal/measurement/K2;

    .line 65
    .line 66
    iget-object v5, v4, Lcom/google/android/gms/internal/measurement/K2;->a:Landroid/net/Uri;

    .line 67
    .line 68
    iget-object v4, v4, Lcom/google/android/gms/internal/measurement/K2;->c:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v6, p0, Lcom/google/android/gms/internal/measurement/C2;->b:Ljava/lang/String;

    .line 71
    .line 72
    invoke-interface {v3, v5, v4, v6}, Lcom/google/android/gms/internal/measurement/A2;->a(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    goto :goto_0

    .line 77
    :catchall_0
    move-exception v0

    .line 78
    goto :goto_4

    .line 79
    :cond_1
    :goto_0
    if-eqz v1, :cond_2

    .line 80
    .line 81
    const/4 v4, 0x1

    .line 82
    goto :goto_1

    .line 83
    :cond_2
    const/4 v4, 0x0

    .line 84
    :goto_1
    const-string v5, "Must call PhenotypeFlagInitializer.maybeInit() first"

    .line 85
    .line 86
    invoke-static {v5, v4}, LF3/m;->x(Ljava/lang/String;Z)V

    .line 87
    .line 88
    .line 89
    iget-object v4, p0, Lcom/google/android/gms/internal/measurement/C2;->a:Lcom/google/android/gms/internal/measurement/K2;

    .line 90
    .line 91
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, v1}, Lcom/google/android/gms/internal/measurement/C2;->d(Lcom/google/android/gms/internal/measurement/r2;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    if-eqz v4, :cond_3

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_3
    invoke-virtual {p0, v1}, Lcom/google/android/gms/internal/measurement/C2;->b(Lcom/google/android/gms/internal/measurement/r2;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    if-eqz v4, :cond_4

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_4
    iget-object v4, p0, Lcom/google/android/gms/internal/measurement/C2;->c:Ljava/lang/Object;

    .line 109
    .line 110
    :goto_2
    invoke-virtual {v2}, LTf/h;->b()Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-eqz v1, :cond_6

    .line 115
    .line 116
    if-nez v3, :cond_5

    .line 117
    .line 118
    iget-object v4, p0, Lcom/google/android/gms/internal/measurement/C2;->c:Ljava/lang/Object;

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_5
    invoke-virtual {p0, v3}, Lcom/google/android/gms/internal/measurement/C2;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    :cond_6
    :goto_3
    iput-object v4, p0, Lcom/google/android/gms/internal/measurement/C2;->e:Ljava/lang/Object;

    .line 126
    .line 127
    iput v0, p0, Lcom/google/android/gms/internal/measurement/C2;->d:I

    .line 128
    .line 129
    :cond_7
    monitor-exit p0

    .line 130
    goto :goto_5

    .line 131
    :goto_4
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 132
    throw v0

    .line 133
    :cond_8
    :goto_5
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/C2;->e:Ljava/lang/Object;

    .line 134
    .line 135
    return-object p0
.end method

.method public final b(Lcom/google/android/gms/internal/measurement/r2;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/C2;->a:Lcom/google/android/gms/internal/measurement/K2;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/google/android/gms/internal/measurement/K2;->d:Z

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_5

    .line 7
    .line 8
    iget-object p1, p1, Lcom/google/android/gms/internal/measurement/r2;->a:Landroid/content/Context;

    .line 9
    .line 10
    const-class v0, Lcom/google/android/gms/internal/measurement/x2;

    .line 11
    .line 12
    monitor-enter v0

    .line 13
    :try_start_0
    sget-object v2, Lcom/google/android/gms/internal/measurement/x2;->d:Lcom/google/android/gms/internal/measurement/x2;

    .line 14
    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    const-string v2, "com.google.android.providers.gsf.permission.READ_GSERVICES"

    .line 18
    .line 19
    invoke-static {p1, v2}, LL0/a;->i(Landroid/content/Context;Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    new-instance v2, Lcom/google/android/gms/internal/measurement/x2;

    .line 26
    .line 27
    invoke-direct {v2, p1}, Lcom/google/android/gms/internal/measurement/x2;-><init>(Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception p0

    .line 32
    goto :goto_2

    .line 33
    :cond_0
    new-instance v2, Lcom/google/android/gms/internal/measurement/x2;

    .line 34
    .line 35
    invoke-direct {v2}, Lcom/google/android/gms/internal/measurement/x2;-><init>()V

    .line 36
    .line 37
    .line 38
    :goto_0
    sput-object v2, Lcom/google/android/gms/internal/measurement/x2;->d:Lcom/google/android/gms/internal/measurement/x2;

    .line 39
    .line 40
    :cond_1
    sget-object v2, Lcom/google/android/gms/internal/measurement/x2;->d:Lcom/google/android/gms/internal/measurement/x2;

    .line 41
    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    iget-object v3, v2, Lcom/google/android/gms/internal/measurement/x2;->b:Lcom/google/android/gms/internal/measurement/y2;

    .line 45
    .line 46
    if-eqz v3, :cond_2

    .line 47
    .line 48
    iget-boolean v2, v2, Lcom/google/android/gms/internal/measurement/x2;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    if-nez v2, :cond_2

    .line 51
    .line 52
    :try_start_1
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    sget-object v2, Lcom/google/android/gms/internal/measurement/h2;->a:Landroid/net/Uri;

    .line 57
    .line 58
    sget-object v3, Lcom/google/android/gms/internal/measurement/x2;->d:Lcom/google/android/gms/internal/measurement/x2;

    .line 59
    .line 60
    iget-object v3, v3, Lcom/google/android/gms/internal/measurement/x2;->b:Lcom/google/android/gms/internal/measurement/y2;

    .line 61
    .line 62
    const/4 v4, 0x1

    .line 63
    invoke-virtual {p1, v2, v4, v3}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 64
    .line 65
    .line 66
    sget-object p1, Lcom/google/android/gms/internal/measurement/x2;->d:Lcom/google/android/gms/internal/measurement/x2;

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    iput-boolean v4, p1, Lcom/google/android/gms/internal/measurement/x2;->c:Z
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    .line 73
    :catch_0
    :cond_2
    :try_start_2
    sget-object p1, Lcom/google/android/gms/internal/measurement/x2;->d:Lcom/google/android/gms/internal/measurement/x2;

    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 79
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/C2;->a:Lcom/google/android/gms/internal/measurement/K2;

    .line 80
    .line 81
    iget-boolean v2, v0, Lcom/google/android/gms/internal/measurement/K2;->d:Z

    .line 82
    .line 83
    if-eqz v2, :cond_3

    .line 84
    .line 85
    move-object v2, v1

    .line 86
    goto :goto_1

    .line 87
    :cond_3
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/K2;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v2, p0, Lcom/google/android/gms/internal/measurement/C2;->b:Ljava/lang/String;

    .line 90
    .line 91
    if-eqz v0, :cond_4

    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    if-eqz v3, :cond_4

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_4
    invoke-static {v0, v2}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    :goto_1
    if-eqz v2, :cond_5

    .line 105
    .line 106
    invoke-virtual {p1, v2}, Lcom/google/android/gms/internal/measurement/x2;->n(Ljava/lang/String;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    check-cast p1, Ljava/lang/String;

    .line 111
    .line 112
    if-eqz p1, :cond_5

    .line 113
    .line 114
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/measurement/C2;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    return-object p0

    .line 119
    :goto_2
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 120
    throw p0

    .line 121
    :cond_5
    return-object v1
.end method

.method public abstract c(Ljava/lang/Object;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation
.end method

.method public final d(Lcom/google/android/gms/internal/measurement/r2;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/C2;->a:Lcom/google/android/gms/internal/measurement/K2;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/K2;->a:Landroid/net/Uri;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_8

    .line 7
    .line 8
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/r2;->a:Landroid/content/Context;

    .line 9
    .line 10
    sget-object v3, Lcom/google/android/gms/internal/measurement/B2;->a:LTf/h;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v3, "com.google.android.gms.phenotype"

    .line 17
    .line 18
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v3, 0x0

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    goto/16 :goto_1

    .line 26
    .line 27
    :cond_0
    sget-object v1, Lcom/google/android/gms/internal/measurement/B2;->a:LTf/h;

    .line 28
    .line 29
    invoke-virtual {v1}, LTf/h;->b()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    sget-object v0, Lcom/google/android/gms/internal/measurement/B2;->a:LTf/h;

    .line 36
    .line 37
    invoke-virtual {v0}, LTf/h;->a()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/lang/Boolean;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    sget-object v1, Lcom/google/android/gms/internal/measurement/B2;->b:Ljava/lang/Object;

    .line 49
    .line 50
    monitor-enter v1

    .line 51
    :try_start_0
    sget-object v4, Lcom/google/android/gms/internal/measurement/B2;->a:LTf/h;

    .line 52
    .line 53
    invoke-virtual {v4}, LTf/h;->b()Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-eqz v4, :cond_2

    .line 58
    .line 59
    sget-object v0, Lcom/google/android/gms/internal/measurement/B2;->a:LTf/h;

    .line 60
    .line 61
    invoke-virtual {v0}, LTf/h;->a()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Ljava/lang/Boolean;

    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    monitor-exit v1

    .line 72
    goto :goto_1

    .line 73
    :catchall_0
    move-exception p0

    .line 74
    goto/16 :goto_4

    .line 75
    .line 76
    :cond_2
    const-string v4, "com.google.android.gms"

    .line 77
    .line 78
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-eqz v4, :cond_3

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_3
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    const-string v5, "com.google.android.gms.phenotype"

    .line 94
    .line 95
    const/high16 v6, 0x10000000

    .line 96
    .line 97
    invoke-virtual {v4, v5, v6}, Landroid/content/pm/PackageManager;->resolveContentProvider(Ljava/lang/String;I)Landroid/content/pm/ProviderInfo;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    if-eqz v4, :cond_4

    .line 102
    .line 103
    const-string v5, "com.google.android.gms"

    .line 104
    .line 105
    iget-object v4, v4, Landroid/content/pm/ProviderInfo;->packageName:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    if-eqz v4, :cond_4

    .line 112
    .line 113
    :goto_0
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 114
    .line 115
    .line 116
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 117
    :try_start_1
    const-string v4, "com.google.android.gms"

    .line 118
    .line 119
    invoke-virtual {v0, v4, v3}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 120
    .line 121
    .line 122
    move-result-object v0
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 123
    :try_start_2
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 124
    .line 125
    and-int/lit16 v0, v0, 0x81

    .line 126
    .line 127
    if-eqz v0, :cond_4

    .line 128
    .line 129
    const/4 v3, 0x1

    .line 130
    :catch_0
    :cond_4
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    new-instance v3, LTf/m;

    .line 135
    .line 136
    invoke-direct {v3, v0}, LTf/m;-><init>(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    sput-object v3, Lcom/google/android/gms/internal/measurement/B2;->a:LTf/h;

    .line 140
    .line 141
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 142
    sget-object v0, Lcom/google/android/gms/internal/measurement/B2;->a:LTf/h;

    .line 143
    .line 144
    invoke-virtual {v0}, LTf/h;->a()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    check-cast v0, Ljava/lang/Boolean;

    .line 149
    .line 150
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    :goto_1
    if-eqz v3, :cond_5

    .line 155
    .line 156
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/C2;->a:Lcom/google/android/gms/internal/measurement/K2;

    .line 157
    .line 158
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    .line 160
    .line 161
    iget-object p1, p1, Lcom/google/android/gms/internal/measurement/r2;->a:Landroid/content/Context;

    .line 162
    .line 163
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/C2;->a:Lcom/google/android/gms/internal/measurement/K2;

    .line 168
    .line 169
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/K2;->a:Landroid/net/Uri;

    .line 170
    .line 171
    new-instance v1, Lcom/google/android/gms/internal/measurement/F2;

    .line 172
    .line 173
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 174
    .line 175
    .line 176
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/measurement/q2;->a(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/Runnable;)Lcom/google/android/gms/internal/measurement/q2;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    goto :goto_2

    .line 181
    :cond_5
    move-object p1, v2

    .line 182
    :goto_2
    if-eqz p1, :cond_7

    .line 183
    .line 184
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/C2;->a:Lcom/google/android/gms/internal/measurement/K2;

    .line 185
    .line 186
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/K2;->c:Ljava/lang/String;

    .line 187
    .line 188
    iget-object v1, p0, Lcom/google/android/gms/internal/measurement/C2;->b:Ljava/lang/String;

    .line 189
    .line 190
    if-eqz v0, :cond_6

    .line 191
    .line 192
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    if-eqz v3, :cond_6

    .line 197
    .line 198
    goto :goto_3

    .line 199
    :cond_6
    invoke-static {v0, v1}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    :goto_3
    invoke-interface {p1, v1}, Lcom/google/android/gms/internal/measurement/w2;->n(Ljava/lang/String;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    if-eqz p1, :cond_7

    .line 208
    .line 209
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/measurement/C2;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    return-object p0

    .line 214
    :cond_7
    return-object v2

    .line 215
    :goto_4
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 216
    throw p0

    .line 217
    :cond_8
    iget-object p0, p1, Lcom/google/android/gms/internal/measurement/r2;->a:Landroid/content/Context;

    .line 218
    .line 219
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 220
    .line 221
    .line 222
    throw v2
.end method
