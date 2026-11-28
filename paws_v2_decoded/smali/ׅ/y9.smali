.class public abstract Lׅ/y9;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static A:Landroid/os/IBinder;

.field public static B:Ljava/lang/Class;

.field public static А:Ljava/lang/reflect/Method;

.field public static final В:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x7

    .line 11
    :goto_0
    sput v0, Lׅ/y9;->В:I

    .line 12
    .line 13
    sget-boolean v0, Lׅ/p31;->В:Z

    .line 14
    .line 15
    return-void
.end method

.method public static В()Landroid/os/IBinder;
    .locals 8

    .line 1
    const-class v0, Lׅ/y9;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lׅ/y9;->A:Landroid/os/IBinder;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-interface {v1}, Landroid/os/IBinder;->isBinderAlive()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    const-string v1, "AudioPolicy"

    .line 16
    .line 17
    const-string v3, "obtainBinder dropping dead binder"

    .line 18
    .line 19
    invoke-static {v1, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    sput-object v2, Lׅ/y9;->A:Landroid/os/IBinder;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    sget-object v1, Lׅ/y9;->A:Landroid/os/IBinder;

    .line 28
    .line 29
    if-nez v1, :cond_2

    .line 30
    .line 31
    sget-object v1, Lׅ/y9;->B:Ljava/lang/Class;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x1

    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    const-string v1, "android.os.ServiceManager"

    .line 38
    .line 39
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    sput-object v1, Lׅ/y9;->B:Ljava/lang/Class;

    .line 44
    .line 45
    const-string v5, "getService"

    .line 46
    .line 47
    new-array v6, v4, [Ljava/lang/Class;

    .line 48
    .line 49
    const-class v7, Ljava/lang/String;

    .line 50
    .line 51
    aput-object v7, v6, v3

    .line 52
    .line 53
    invoke-virtual {v1, v5, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    sput-object v1, Lׅ/y9;->А:Ljava/lang/reflect/Method;

    .line 58
    .line 59
    :cond_1
    sget-object v1, Lׅ/y9;->А:Ljava/lang/reflect/Method;

    .line 60
    .line 61
    new-array v4, v4, [Ljava/lang/Object;

    .line 62
    .line 63
    const-string v5, "media.audio_policy"

    .line 64
    .line 65
    aput-object v5, v4, v3

    .line 66
    .line 67
    invoke-virtual {v1, v2, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Landroid/os/IBinder;

    .line 72
    .line 73
    sput-object v1, Lׅ/y9;->A:Landroid/os/IBinder;

    .line 74
    .line 75
    :cond_2
    sget-object v1, Lׅ/y9;->A:Landroid/os/IBinder;

    .line 76
    .line 77
    monitor-exit v0

    .line 78
    return-object v1

    .line 79
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    throw v1
.end method
