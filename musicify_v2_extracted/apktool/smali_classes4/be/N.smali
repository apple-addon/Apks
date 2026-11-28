.class public final synthetic Lbe/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lbe/P;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lbe/P;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbe/N;->a:Lbe/P;

    .line 5
    .line 6
    iput-object p2, p0, Lbe/N;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lbe/N;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final synthetic run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lbe/N;->a:Lbe/P;

    .line 2
    .line 3
    iget-object v1, v0, Lbe/P;->f:Lbe/Q;

    .line 4
    .line 5
    iget-object v1, v1, Lbe/Q;->D:Ljava/util/HashMap;

    .line 6
    .line 7
    iget-object v2, p0, Lbe/N;->b:Ljava/lang/String;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    :try_start_0
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    check-cast v3, Lbe/e$d;

    .line 15
    .line 16
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    iget-object p0, p0, Lbe/N;->c:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v0, v0, Lbe/P;->f:Lbe/Q;

    .line 22
    .line 23
    iget-object v0, v0, Lbe/Q;->B:Lcom/google/android/gms/cast/CastDevice;

    .line 24
    .line 25
    invoke-interface {v3, v0, v2, p0}, Lbe/e$d;->onMessageReceived(Lcom/google/android/gms/cast/CastDevice;Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    sget-object v0, Lbe/Q;->H:Lge/b;

    .line 34
    .line 35
    const-string v1, "Discarded message for unknown namespace \'%s\'"

    .line 36
    .line 37
    invoke-virtual {v0, v1, p0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    throw p0
.end method
