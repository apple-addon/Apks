.class public final LO/A0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/e;


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;


# virtual methods
.method public b(LVe/k;)V
    .locals 1

    .line 1
    iget-object p1, p0, LO/A0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, LPf/p;

    .line 4
    .line 5
    iget-object p0, p0, LO/A0;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, LVe/l;

    .line 8
    .line 9
    iget-object v0, p1, LPf/p;->f:Ljava/lang/Object;

    .line 10
    .line 11
    monitor-enter v0

    .line 12
    :try_start_0
    iget-object p1, p1, LPf/p;->e:Ljava/util/HashSet;

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p0

    .line 20
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p0
.end method
