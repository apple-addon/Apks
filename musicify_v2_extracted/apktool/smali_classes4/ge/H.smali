.class public final Lge/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lge/J;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lge/I;Lge/J;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lge/H;->a:Lge/J;

    .line 5
    .line 6
    iput-object p3, p0, Lge/H;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, Lge/H;->c:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lge/H;->a:Lge/J;

    .line 2
    .line 3
    iget-object v1, v0, Lge/J;->i0:Ljava/util/HashMap;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget-object v0, v0, Lge/J;->i0:Ljava/util/HashMap;

    .line 7
    .line 8
    iget-object v2, p0, Lge/H;->b:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lbe/e$d;

    .line 15
    .line 16
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lge/H;->a:Lge/J;

    .line 20
    .line 21
    iget-object v2, p0, Lge/H;->b:Ljava/lang/String;

    .line 22
    .line 23
    iget-object p0, p0, Lge/H;->c:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v1, v1, Lge/J;->g0:Lcom/google/android/gms/cast/CastDevice;

    .line 26
    .line 27
    invoke-interface {v0, v1, v2, p0}, Lbe/e$d;->onMessageReceived(Lcom/google/android/gms/cast/CastDevice;Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    iget-object p0, p0, Lge/H;->b:Ljava/lang/String;

    .line 32
    .line 33
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    sget-object v0, Lge/J;->y0:Lge/b;

    .line 38
    .line 39
    const-string v1, "Discarded message for unknown namespace \'%s\'"

    .line 40
    .line 41
    invoke-virtual {v0, v1, p0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :catchall_0
    move-exception p0

    .line 46
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    throw p0
.end method
