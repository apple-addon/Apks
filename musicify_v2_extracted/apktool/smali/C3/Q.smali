.class public final LC3/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/j;


# virtual methods
.method public final createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)LC3/S;
    .locals 1

    .line 1
    new-instance p0, LC3/S;

    .line 2
    .line 3
    new-instance v0, Landroid/os/Handler;

    .line 4
    .line 5
    invoke-direct {v0, p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, v0}, LC3/S;-><init>(Landroid/os/Handler;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final elapsedRealtime()J
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method
