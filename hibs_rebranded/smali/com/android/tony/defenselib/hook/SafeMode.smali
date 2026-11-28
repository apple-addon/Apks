.class public Lcom/android/tony/defenselib/hook/SafeMode;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static volatile isSafeMode:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static isIsSafeMode()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/android/tony/defenselib/hook/SafeMode;->isSafeMode:Z

    .line 2
    .line 3
    return v0
.end method

.method public static declared-synchronized setIsSafeMode(Z)V
    .locals 1

    .line 1
    const-class v0, Lcom/android/tony/defenselib/hook/SafeMode;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sput-boolean p0, Lcom/android/tony/defenselib/hook/SafeMode;->isSafeMode:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p0

    .line 9
    monitor-exit v0

    .line 10
    throw p0
.end method
