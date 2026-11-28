.class public abstract Lׅ/aa;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:I

.field public static final B:I

.field public static final А:I

.field public static В:Landroid/os/IBinder;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x24

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    sput v0, Lׅ/aa;->B:I

    .line 10
    .line 11
    sput v2, Lׅ/aa;->А:I

    .line 12
    .line 13
    const/4 v0, 0x5

    .line 14
    sput v0, Lׅ/aa;->A:I

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const/16 v1, 0x1c

    .line 18
    .line 19
    if-lt v0, v1, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    sput v0, Lׅ/aa;->B:I

    .line 23
    .line 24
    const/4 v0, 0x3

    .line 25
    sput v0, Lׅ/aa;->А:I

    .line 26
    .line 27
    sput v2, Lׅ/aa;->A:I

    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    const/16 v0, 0x44

    .line 31
    .line 32
    sput v0, Lׅ/aa;->B:I

    .line 33
    .line 34
    const/16 v0, 0x46

    .line 35
    .line 36
    sput v0, Lׅ/aa;->А:I

    .line 37
    .line 38
    const/16 v0, 0x47

    .line 39
    .line 40
    sput v0, Lׅ/aa;->A:I

    .line 41
    .line 42
    return-void
.end method

.method public static В()Landroid/os/IBinder;
    .locals 2

    .line 1
    const-class v0, Lׅ/aa;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lׅ/aa;->В:Landroid/os/IBinder;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lׅ/lp1;->С()Landroid/os/IBinder;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sput-object v1, Lׅ/aa;->В:Landroid/os/IBinder;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    :goto_0
    sget-object v1, Lׅ/aa;->В:Landroid/os/IBinder;

    .line 18
    .line 19
    monitor-exit v0

    .line 20
    return-object v1

    .line 21
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v1
.end method
