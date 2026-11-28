.class public final LC3/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/t;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC3/S$a;
    }
.end annotation


# static fields
.field public static final b:Ljava/util/ArrayList;


# instance fields
.field public final a:Landroid/os/Handler;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    const/16 v1, 0x32

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LC3/S;->b:Ljava/util/ArrayList;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Landroid/os/Handler;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC3/S;->a:Landroid/os/Handler;

    .line 5
    .line 6
    return-void
.end method

.method public static g()LC3/S$a;
    .locals 2

    .line 1
    sget-object v0, LC3/S;->b:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    new-instance v1, LC3/S$a;

    .line 11
    .line 12
    invoke-direct {v1}, LC3/S$a;-><init>()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    add-int/lit8 v1, v1, -0x1

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, LC3/S$a;

    .line 29
    .line 30
    :goto_0
    monitor-exit v0

    .line 31
    return-object v1

    .line 32
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    throw v1
.end method


# virtual methods
.method public final a(II)Z
    .locals 2

    .line 1
    iget-object p0, p0, LC3/S;->a:Landroid/os/Handler;

    .line 2
    .line 3
    int-to-long v0, p2

    .line 4
    invoke-virtual {p0, p1, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object p0, p0, LC3/S;->a:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final c(I)Z
    .locals 0

    .line 1
    iget-object p0, p0, LC3/S;->a:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final d(LC3/t$a;)Z
    .locals 1

    .line 1
    check-cast p1, LC3/S$a;

    .line 2
    .line 3
    iget-object v0, p1, LC3/S$a;->a:Landroid/os/Message;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LC3/S;->a:Landroid/os/Handler;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendMessageAtFrontOfQueue(Landroid/os/Message;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-virtual {p1}, LC3/S$a;->a()V

    .line 15
    .line 16
    .line 17
    return p0
.end method

.method public final e(Ljava/lang/Runnable;)Z
    .locals 2

    .line 1
    iget-object p0, p0, LC3/S;->a:Landroid/os/Handler;

    .line 2
    .line 3
    const-wide/16 v0, 0x3e8

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final f(J)Z
    .locals 1

    .line 1
    iget-object p0, p0, LC3/S;->a:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-virtual {p0, v0, p1, p2}, Landroid/os/Handler;->sendEmptyMessageAtTime(IJ)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public final getLooper()Landroid/os/Looper;
    .locals 0

    .line 1
    iget-object p0, p0, LC3/S;->a:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final obtainMessage(I)LC3/S$a;
    .locals 1

    .line 1
    invoke-static {}, LC3/S;->g()LC3/S$a;

    move-result-object v0

    iget-object p0, p0, LC3/S;->a:Landroid/os/Handler;

    invoke-virtual {p0, p1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    move-result-object p0

    .line 2
    iput-object p0, v0, LC3/S$a;->a:Landroid/os/Message;

    return-object v0
.end method

.method public final obtainMessage(III)LC3/S$a;
    .locals 1

    .line 5
    invoke-static {}, LC3/S;->g()LC3/S$a;

    move-result-object v0

    iget-object p0, p0, LC3/S;->a:Landroid/os/Handler;

    .line 6
    invoke-virtual {p0, p1, p2, p3}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    move-result-object p0

    .line 7
    iput-object p0, v0, LC3/S$a;->a:Landroid/os/Message;

    return-object v0
.end method

.method public final obtainMessage(IIILjava/lang/Object;)LC3/S$a;
    .locals 1

    .line 8
    invoke-static {}, LC3/S;->g()LC3/S$a;

    move-result-object v0

    iget-object p0, p0, LC3/S;->a:Landroid/os/Handler;

    .line 9
    invoke-virtual {p0, p1, p2, p3, p4}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    move-result-object p0

    .line 10
    iput-object p0, v0, LC3/S$a;->a:Landroid/os/Message;

    return-object v0
.end method

.method public final obtainMessage(ILjava/lang/Object;)LC3/S$a;
    .locals 1

    .line 3
    invoke-static {}, LC3/S;->g()LC3/S$a;

    move-result-object v0

    iget-object p0, p0, LC3/S;->a:Landroid/os/Handler;

    invoke-virtual {p0, p1, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p0

    .line 4
    iput-object p0, v0, LC3/S$a;->a:Landroid/os/Message;

    return-object v0
.end method

.method public final post(Ljava/lang/Runnable;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LC3/S;->a:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final removeMessages(I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_0
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LC3/S;->a:Landroid/os/Handler;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final sendEmptyMessage(I)Z
    .locals 0

    .line 1
    iget-object p0, p0, LC3/S;->a:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
