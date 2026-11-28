.class final Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ConnectivityActionReceiver"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\tJ\u0018\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\tH\u0002J\u0008\u0010\u0014\u001a\u00020\u000cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u00080\u0007j\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u0008`\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;",
        "Landroid/content/BroadcastReceiver;",
        "<init>",
        "()V",
        "mainHandler",
        "Landroid/os/Handler;",
        "bandwidthMeters",
        "Ljava/util/ArrayList;",
        "Ljava/lang/ref/WeakReference;",
        "Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;",
        "Lkotlin/collections/ArrayList;",
        "register",
        "",
        "bandwidthMeter",
        "onReceive",
        "context",
        "Landroid/content/Context;",
        "intent",
        "Landroid/content/Intent;",
        "updateBandwidthMeter",
        "removeClearedReferences",
        "Companion",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver$Companion;

.field private static staticInstance:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;


# instance fields
.field private final bandwidthMeters:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;",
            ">;>;"
        }
    .end annotation
.end field

.field private final mainHandler:Landroid/os/Handler;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->Companion:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 3
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->mainHandler:Landroid/os/Handler;

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->bandwidthMeters:Ljava/util/ArrayList;

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->register$lambda$0(Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getStaticInstance$cp()Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->staticInstance:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$setStaticInstance$cp(Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->staticInstance:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;

    .line 2
    .line 3
    return-void
.end method

.method private static final register$lambda$0(Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->updateBandwidthMeter(Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final removeClearedReferences()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->bandwidthMeters:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    if-ltz v0, :cond_2

    .line 10
    .line 11
    :goto_0
    add-int/lit8 v1, v0, -0x1

    .line 12
    .line 13
    iget-object v2, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->bandwidthMeters:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const-string v3, "get(...)"

    .line 20
    .line 21
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast v2, Ljava/lang/ref/WeakReference;

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;

    .line 31
    .line 32
    if-nez v2, :cond_0

    .line 33
    .line 34
    iget-object v2, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->bandwidthMeters:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    :cond_0
    if-gez v1, :cond_1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move v0, v1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    :goto_1
    return-void
.end method

.method private final updateBandwidthMeter(Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->access$onConnectivityAction(Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public declared-synchronized onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "context"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string p1, "intent"

    .line 8
    .line 9
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->isInitialStickyBroadcast()Z

    .line 13
    .line 14
    .line 15
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :cond_0
    :try_start_1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->removeClearedReferences()V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->bandwidthMeters:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const/4 p2, 0x0

    .line 30
    :goto_0
    if-ge p2, p1, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->bandwidthMeters:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "get(...)"

    .line 39
    .line 40
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;

    .line 50
    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->updateBandwidthMeter(Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    goto :goto_2

    .line 59
    :cond_1
    :goto_1
    add-int/lit8 p2, p2, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    monitor-exit p0

    .line 63
    return-void

    .line 64
    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 65
    throw p1
.end method

.method public final declared-synchronized register(Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "bandwidthMeter"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->removeClearedReferences()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->bandwidthMeters:Ljava/util/ArrayList;

    .line 11
    .line 12
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    invoke-direct {v1, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->mainHandler:Landroid/os/Handler;

    .line 21
    .line 22
    new-instance v1, Lcom/apple/android/music/playback/player/c;

    .line 23
    .line 24
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/playback/player/c;-><init>(Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    monitor-exit p0

    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    throw p1
.end method
