.class public final LRc/s;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final d:Ljava/io/File;

.field public static volatile e:LRc/s;


# instance fields
.field public final a:I

.field public b:I

.field public c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    const-string v1, "/proc/self/fd"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LRc/s;->d:Ljava/io/File;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LRc/s;->c:Z

    .line 6
    .line 7
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 11
    .line 12
    .line 13
    const/16 v0, 0x4e20

    .line 14
    .line 15
    iput v0, p0, LRc/s;->a:I

    .line 16
    .line 17
    return-void
.end method

.method public static a()LRc/s;
    .locals 2

    .line 1
    sget-object v0, LRc/s;->e:LRc/s;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, LRc/s;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, LRc/s;->e:LRc/s;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, LRc/s;

    .line 13
    .line 14
    invoke-direct {v1}, LRc/s;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, LRc/s;->e:LRc/s;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, LRc/s;->e:LRc/s;

    .line 27
    .line 28
    return-object v0
.end method


# virtual methods
.method public final b(IIZZ)Z
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    const-string p0, "HardwareConfig"

    .line 6
    .line 7
    invoke-static {p0, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 8
    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    if-eqz p4, :cond_1

    .line 12
    .line 13
    const-string p0, "HardwareConfig"

    .line 14
    .line 15
    invoke-static {p0, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 16
    .line 17
    .line 18
    return v1

    .line 19
    :cond_1
    if-ltz p1, :cond_6

    .line 20
    .line 21
    if-gez p2, :cond_2

    .line 22
    .line 23
    goto :goto_3

    .line 24
    :cond_2
    monitor-enter p0

    .line 25
    :try_start_0
    iget p1, p0, LRc/s;->b:I

    .line 26
    .line 27
    const/4 p2, 0x1

    .line 28
    add-int/2addr p1, p2

    .line 29
    iput p1, p0, LRc/s;->b:I

    .line 30
    .line 31
    const/16 p3, 0x32

    .line 32
    .line 33
    if-lt p1, p3, :cond_4

    .line 34
    .line 35
    iput v1, p0, LRc/s;->b:I

    .line 36
    .line 37
    sget-object p1, LRc/s;->d:Ljava/io/File;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/io/File;->list()[Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    array-length p1, p1

    .line 44
    iget p3, p0, LRc/s;->a:I

    .line 45
    .line 46
    int-to-long p3, p3

    .line 47
    int-to-long v2, p1

    .line 48
    cmp-long p1, v2, p3

    .line 49
    .line 50
    if-gez p1, :cond_3

    .line 51
    .line 52
    move p1, p2

    .line 53
    goto :goto_0

    .line 54
    :cond_3
    move p1, v1

    .line 55
    :goto_0
    iput-boolean p1, p0, LRc/s;->c:Z

    .line 56
    .line 57
    if-nez p1, :cond_4

    .line 58
    .line 59
    const-string p1, "Downsampler"

    .line 60
    .line 61
    const/4 p3, 0x5

    .line 62
    invoke-static {p1, p3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :catchall_0
    move-exception p1

    .line 67
    goto :goto_2

    .line 68
    :cond_4
    :goto_1
    iget-boolean p1, p0, LRc/s;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    .line 70
    monitor-exit p0

    .line 71
    if-nez p1, :cond_5

    .line 72
    .line 73
    const-string p0, "HardwareConfig"

    .line 74
    .line 75
    invoke-static {p0, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 76
    .line 77
    .line 78
    return v1

    .line 79
    :cond_5
    return p2

    .line 80
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    throw p1

    .line 82
    :cond_6
    :goto_3
    const-string p0, "HardwareConfig"

    .line 83
    .line 84
    invoke-static {p0, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 85
    .line 86
    .line 87
    return v1
.end method
