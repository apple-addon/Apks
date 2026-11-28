.class public final Lׅ/m11;
.super Landroid/media/MediaRouter$SimpleCallback;
.source "_"


# instance fields
.field public final В:Lׅ/c21;


# direct methods
.method public constructor <init>(Lׅ/c21;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/media/MediaRouter$SimpleCallback;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/m11;->В:Lׅ/c21;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onRouteChanged(Landroid/media/MediaRouter;Landroid/media/MediaRouter$RouteInfo;)V
    .locals 2

    .line 1
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 p2, 0x17

    .line 4
    .line 5
    if-ge p1, p2, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lׅ/m11;->В:Lׅ/c21;

    .line 8
    .line 9
    iget-object p2, p1, Lׅ/c21;->у:Lׅ/x8;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p2, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    iget-object p1, p1, Lׅ/c21;->у:Lׅ/x8;

    .line 17
    .line 18
    const-wide/16 v0, 0x3e8

    .line 19
    .line 20
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final onRouteSelected(Landroid/media/MediaRouter;ILandroid/media/MediaRouter$RouteInfo;)V
    .locals 2

    .line 1
    const/high16 p1, 0x800000

    .line 2
    .line 3
    and-int/2addr p1, p2

    .line 4
    const/4 p2, 0x1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    sget-boolean p3, Lׅ/e21;->В:Z

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/m11;->В:Lׅ/c21;

    .line 13
    .line 14
    if-eqz p3, :cond_1

    .line 15
    .line 16
    sget-boolean p3, Lׅ/e21;->B:Z

    .line 17
    .line 18
    if-nez p3, :cond_1

    .line 19
    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    iget-object p1, v0, Lׅ/c21;->о:Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lׅ/gl1;

    .line 29
    .line 30
    iget p1, p1, Lׅ/gl1;->В:I

    .line 31
    .line 32
    const/4 p3, 0x5

    .line 33
    if-eq p1, p3, :cond_1

    .line 34
    .line 35
    const/4 p3, 0x4

    .line 36
    if-eq p1, p3, :cond_1

    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    iget-object p1, v0, Lׅ/c21;->у:Lׅ/x8;

    .line 40
    .line 41
    iget-object p3, v0, Lׅ/c21;->у:Lׅ/x8;

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p3, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 47
    .line 48
    .line 49
    const-wide/16 v0, 0x0

    .line 50
    .line 51
    invoke-virtual {p3, p2, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final onRouteVolumeChanged(Landroid/media/MediaRouter;Landroid/media/MediaRouter$RouteInfo;)V
    .locals 0

    .line 1
    return-void
.end method
