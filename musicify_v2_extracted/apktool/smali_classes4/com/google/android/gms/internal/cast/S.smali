.class public final Lcom/google/android/gms/internal/cast/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/cast/E;


# instance fields
.field public final synthetic a:Lcom/google/android/gms/internal/cast/U;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/cast/U;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/S;->a:Lcom/google/android/gms/internal/cast/U;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/S;->a:Lcom/google/android/gms/internal/cast/U;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/U;->b()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b()V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/S;->a:Lcom/google/android/gms/internal/cast/U;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    new-array v0, v0, [Ljava/lang/Object;

    .line 8
    .line 9
    sget-object v1, Lcom/google/android/gms/internal/cast/U;->f:Lge/b;

    .line 10
    .line 11
    const-string v2, "Stopping RouteDiscovery."

    .line 12
    .line 13
    invoke-virtual {v1, v2, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/U;->c:Ljava/util/Map;

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-ne v0, v1, :cond_2

    .line 30
    .line 31
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/U;->e:Lcom/google/android/gms/internal/cast/a0;

    .line 32
    .line 33
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/a0;->b:LN4/m;

    .line 34
    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/a0;->a:Landroid/content/Context;

    .line 38
    .line 39
    invoke-static {v1}, LN4/m;->d(Landroid/content/Context;)LN4/m;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iput-object v1, v0, Lcom/google/android/gms/internal/cast/a0;->b:LN4/m;

    .line 44
    .line 45
    :cond_0
    iget-object v0, v0, Lcom/google/android/gms/internal/cast/a0;->b:LN4/m;

    .line 46
    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    invoke-virtual {v0, p0}, LN4/m;->j(LN4/m$a;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void

    .line 53
    :cond_2
    new-instance v0, Lcom/google/android/gms/internal/cast/s0;

    .line 54
    .line 55
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/cast/s0;-><init>(Landroid/os/Looper;)V

    .line 60
    .line 61
    .line 62
    new-instance v1, LRe/G2;

    .line 63
    .line 64
    const/4 v2, 0x1

    .line 65
    invoke-direct {v1, p0, v2}, LRe/G2;-><init>(Ljava/lang/Object;I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 69
    .line 70
    .line 71
    return-void
.end method
