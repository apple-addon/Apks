.class public final LK4/A$b$a;
.super Landroid/os/Handler;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK4/A$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:LK4/A$b;


# direct methods
.method public constructor <init>(LK4/A$b;Landroid/os/Looper;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK4/A$b$a;->a:LK4/A$b;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 3

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, LK4/A$b$a;->a:LK4/A$b;

    .line 7
    .line 8
    iget-object v0, v0, LK4/A$b;->a:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v0

    .line 11
    :try_start_0
    iget-object v1, p0, LK4/A$b$a;->a:LK4/A$b;

    .line 12
    .line 13
    iget-object v1, v1, LK4/A$b;->c:Ljava/lang/ref/WeakReference;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, LK4/A$c;

    .line 20
    .line 21
    iget-object p0, p0, LK4/A$b$a;->a:LK4/A$b;

    .line 22
    .line 23
    iget-object v2, p0, LK4/A$b;->d:LK4/A$b$a;

    .line 24
    .line 25
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-interface {v1}, LK4/A$c;->getCallback()LK4/A$b;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-ne p0, v0, :cond_1

    .line 33
    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, LK4/B$b;

    .line 40
    .line 41
    invoke-interface {v1, p0}, LK4/A$c;->a(LK4/B$b;)V

    .line 42
    .line 43
    .line 44
    const/4 p0, 0x0

    .line 45
    invoke-interface {v1, p0}, LK4/A$c;->a(LK4/B$b;)V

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
    :cond_1
    :goto_0
    return-void
.end method
