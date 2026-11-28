.class public final Lׅ/v0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Lׅ/zo1;

.field public final B:Lcom/maxmpz/widget/StateBus;

.field public final K:Lׅ/t0;

.field public final X:Landroid/os/HandlerThread;

.field public x:Landroid/os/Handler;

.field public final y:Landroid/os/Handler;

.field public final А:Landroid/media/AudioManager;

.field public final В:Landroid/content/Context;

.field public К:Z

.field public Х:Lׅ/g7;

.field public у:Z

.field public х:Lׅ/ch;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/zo1;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/HandlerThread;

    .line 5
    .line 6
    const-string v1, "abs-vol-poll"

    .line 7
    .line 8
    invoke-direct {v0, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lׅ/v0;->X:Landroid/os/HandlerThread;

    .line 12
    .line 13
    new-instance v0, Landroid/os/Handler;

    .line 14
    .line 15
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lׅ/v0;->y:Landroid/os/Handler;

    .line 23
    .line 24
    new-instance v0, Lׅ/t0;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-direct {v0, v1, p0}, Lׅ/t0;-><init>(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lׅ/v0;->K:Lׅ/t0;

    .line 31
    .line 32
    iput-object p1, p0, Lׅ/v0;->В:Landroid/content/Context;

    .line 33
    .line 34
    const-string v0, "audio"

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Landroid/media/AudioManager;

    .line 41
    .line 42
    iput-object v0, p0, Lׅ/v0;->А:Landroid/media/AudioManager;

    .line 43
    .line 44
    const v0, 0x7f0d0033

    .line 45
    .line 46
    .line 47
    invoke-static {p1, v0}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, Lׅ/v0;->B:Lcom/maxmpz/widget/StateBus;

    .line 52
    .line 53
    iput-object p2, p0, Lׅ/v0;->A:Lׅ/zo1;

    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public final В()I
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/v0;->Х:Lׅ/g7;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {v0}, Lׅ/g7;->х()I

    .line 6
    .line 7
    .line 8
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    if-nez v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x2

    .line 16
    return v0

    .line 17
    :cond_1
    const/4 v1, -0x3

    .line 18
    if-ne v0, v1, :cond_2

    .line 19
    .line 20
    const/4 v0, 0x4

    .line 21
    return v0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    const-string v1, "AbsVolPollerViaBluetoothA2dp"

    .line 24
    .line 25
    const-string v2, ""

    .line 26
    .line 27
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 28
    .line 29
    .line 30
    :cond_2
    const/4 v0, 0x0

    .line 31
    return v0
.end method
