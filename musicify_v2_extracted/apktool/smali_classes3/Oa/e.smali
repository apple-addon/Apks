.class public final LOa/e;
.super Landroid/net/ConnectivityManager$NetworkCallback;
.source "MusicApp"


# static fields
.field public static final a:LOa/e;

.field public static final b:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroid/net/Network;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:LQj/y0;

.field public static final d:LQj/l0;

.field public static volatile e:Landroid/net/ConnectivityManager;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LOa/e;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/net/ConnectivityManager$NetworkCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LOa/e;->a:LOa/e;

    .line 7
    .line 8
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 13
    .line 14
    sget-object v1, LXj/b;->b:LXj/b;

    .line 15
    .line 16
    invoke-static {v0, v1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 25
    .line 26
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-static {v1}, Ljava/util/Collections;->synchronizedSet(Ljava/util/Set;)Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sput-object v1, LOa/e;->b:Ljava/util/Set;

    .line 34
    .line 35
    sget-object v1, LOa/f$c;->a:LOa/f$c;

    .line 36
    .line 37
    invoke-static {v1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    sput-object v1, LOa/e;->c:LQj/y0;

    .line 42
    .line 43
    invoke-static {v1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    new-instance v2, LOa/e$a;

    .line 48
    .line 49
    invoke-direct {v2, v1}, LOa/e$a;-><init>(LQj/l0;)V

    .line 50
    .line 51
    .line 52
    sget-object v1, LQj/u0$a;->a:LE5/c;

    .line 53
    .line 54
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 55
    .line 56
    invoke-static {v2, v0, v1, v3}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    sput-object v0, LOa/e;->d:LQj/l0;

    .line 61
    .line 62
    return-void
.end method

.method public static a()LOa/g;
    .locals 2

    .line 1
    sget-object v0, LOa/e;->e:Landroid/net/ConnectivityManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LOa/g;->UNKNOWN:LOa/g;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    sget-object v0, LOa/g;->UNKNOWN:LOa/g;

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_1
    invoke-virtual {v0, v1}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    sget-object v0, LOa/g;->UNKNOWN:LOa/g;

    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_2
    const/4 v1, 0x1

    .line 27
    invoke-virtual {v0, v1}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    sget-object v0, LOa/g;->WIFI:LOa/g;

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_3
    const/4 v1, 0x0

    .line 37
    invoke-virtual {v0, v1}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_4

    .line 42
    .line 43
    sget-object v0, LOa/g;->CELLULAR:LOa/g;

    .line 44
    .line 45
    return-object v0

    .line 46
    :cond_4
    const/4 v1, 0x3

    .line 47
    invoke-virtual {v0, v1}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_6

    .line 52
    .line 53
    const/16 v1, 0x8

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_5

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_5
    sget-object v0, LOa/g;->UNKNOWN:LOa/g;

    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_6
    :goto_0
    sget-object v0, LOa/g;->WIRED:LOa/g;

    .line 66
    .line 67
    return-object v0
.end method


# virtual methods
.method public final onAvailable(Landroid/net/Network;)V
    .locals 8

    .line 1
    const-string p0, "network"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, LOa/e;->b:Ljava/util/Set;

    .line 7
    .line 8
    const-string v0, "availableNetworks"

    .line 9
    .line 10
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    monitor-enter p0

    .line 14
    :try_start_0
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    sget-object p1, LOa/e;->a:LOa/e;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-static {}, LOa/e;->a()LOa/g;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    sget-object v0, LOa/e;->c:LQj/y0;

    .line 27
    .line 28
    new-instance v1, LOa/f$a;

    .line 29
    .line 30
    invoke-direct {v1, p1}, LOa/f$a;-><init>(LOa/g;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    invoke-virtual {v0, p1, v1}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-object v2, p0

    .line 41
    check-cast v2, Ljava/lang/Iterable;

    .line 42
    .line 43
    const/16 v7, 0x3f

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    const/4 v4, 0x0

    .line 47
    const/4 v5, 0x0

    .line 48
    const/4 v6, 0x0

    .line 49
    invoke-static/range {v2 .. v7}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    new-instance v0, LP9/a;

    .line 53
    .line 54
    sget-object v1, Lcom/apple/android/music/viewmodel/e;->NETWORK_AVAILABILITY_CHANGE:Lcom/apple/android/music/viewmodel/e;

    .line 55
    .line 56
    invoke-direct {v0, v1, p1}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 60
    .line 61
    .line 62
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    .line 64
    monitor-exit p0

    .line 65
    return-void

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    move-object p1, v0

    .line 68
    monitor-exit p0

    .line 69
    throw p1
.end method

.method public final onLost(Landroid/net/Network;)V
    .locals 7

    .line 1
    const-string p0, "network"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, LOa/e;->b:Ljava/util/Set;

    .line 7
    .line 8
    const-string v0, "availableNetworks"

    .line 9
    .line 10
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    monitor-enter p0

    .line 14
    :try_start_0
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-object v1, p0

    .line 18
    check-cast v1, Ljava/lang/Iterable;

    .line 19
    .line 20
    const/16 v6, 0x3f

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x0

    .line 26
    invoke-static/range {v1 .. v6}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    invoke-interface {p0}, Ljava/util/Set;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    sget-object p1, LOa/e;->a:LOa/e;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    sget-object p1, LOa/e;->c:LQj/y0;

    .line 44
    .line 45
    sget-object v0, LOa/f$b;->a:LOa/f$b;

    .line 46
    .line 47
    invoke-virtual {p1, v0}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    new-instance p1, LP9/a;

    .line 51
    .line 52
    sget-object v0, Lcom/apple/android/music/viewmodel/e;->NETWORK_AVAILABILITY_CHANGE:Lcom/apple/android/music/viewmodel/e;

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    invoke-direct {p1, v0, v1}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-static {p1}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception v0

    .line 63
    move-object p1, v0

    .line 64
    goto :goto_1

    .line 65
    :cond_0
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    .line 67
    monitor-exit p0

    .line 68
    return-void

    .line 69
    :goto_1
    monitor-exit p0

    .line 70
    throw p1
.end method
