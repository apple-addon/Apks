.class public final synthetic LJ3/N0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LJ3/N0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ3/N0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ3/N0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, LJ3/N0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ3/N0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lvg/z;

    .line 9
    .line 10
    iget-object p0, p0, LJ3/N0;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Ljava/util/HashMap;

    .line 13
    .line 14
    iget-object v0, v0, Lvg/z;->h:Lvg/u;

    .line 15
    .line 16
    iget-object v0, v0, Lvg/u;->d:Lxg/o;

    .line 17
    .line 18
    iget-object v0, v0, Lxg/o;->d:Lxg/o$a;

    .line 19
    .line 20
    monitor-enter v0

    .line 21
    :try_start_0
    iget-object v1, v0, Lxg/o$a;->a:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->getReference()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lxg/e;

    .line 28
    .line 29
    invoke-virtual {v1, p0}, Lxg/e;->c(Ljava/util/Map;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, v0, Lxg/o$a;->a:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->getReference()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Lxg/e;

    .line 39
    .line 40
    const/4 v2, 0x1

    .line 41
    invoke-virtual {p0, v1, v2}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->set(Ljava/lang/Object;Z)V

    .line 42
    .line 43
    .line 44
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    invoke-virtual {v0}, Lxg/o$a;->a()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    throw p0

    .line 52
    :pswitch_0
    iget-object v0, p0, LJ3/N0;->c:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v0, Landroid/media/metrics/PlaybackMetrics;

    .line 55
    .line 56
    iget-object p0, p0, LJ3/N0;->b:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p0, LJ3/O0;

    .line 59
    .line 60
    iget-object p0, p0, LJ3/O0;->d:Landroid/media/metrics/PlaybackSession;

    .line 61
    .line 62
    invoke-static {p0, v0}, LJ3/y0;->a(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackMetrics;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    nop

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
