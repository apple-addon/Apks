.class public final Lcom/google/android/gms/internal/measurement/i2;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lcom/google/android/gms/internal/measurement/k2;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-class v0, Lcom/google/android/gms/internal/measurement/j2;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/google/android/gms/internal/measurement/j2;->b:Lcom/google/android/gms/internal/measurement/k2;

    .line 5
    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    new-instance v1, Lcom/google/android/gms/internal/measurement/k2;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/google/android/gms/internal/measurement/k2;-><init>()V

    .line 11
    .line 12
    .line 13
    const-class v2, Lcom/google/android/gms/internal/measurement/j2;

    .line 14
    .line 15
    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 16
    :try_start_1
    sget-object v3, Lcom/google/android/gms/internal/measurement/j2;->b:Lcom/google/android/gms/internal/measurement/k2;

    .line 17
    .line 18
    if-nez v3, :cond_0

    .line 19
    .line 20
    sput-object v1, Lcom/google/android/gms/internal/measurement/j2;->b:Lcom/google/android/gms/internal/measurement/k2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    .line 22
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    :try_start_3
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string v3, "init() already called"

    .line 27
    .line 28
    invoke-direct {v1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw v1

    .line 32
    :catchall_0
    move-exception v1

    .line 33
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 34
    :try_start_4
    throw v1

    .line 35
    :catchall_1
    move-exception v1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    :goto_0
    sget-object v1, Lcom/google/android/gms/internal/measurement/j2;->b:Lcom/google/android/gms/internal/measurement/k2;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 38
    .line 39
    monitor-exit v0

    .line 40
    sput-object v1, Lcom/google/android/gms/internal/measurement/i2;->a:Lcom/google/android/gms/internal/measurement/k2;

    .line 41
    .line 42
    return-void

    .line 43
    :goto_1
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 44
    throw v1
.end method
