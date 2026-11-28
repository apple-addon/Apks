.class public final Lׅ/n11;
.super Landroid/media/MediaRouter2$RouteCallback;
.source "_"


# instance fields
.field public final В:Lׅ/c21;


# direct methods
.method public constructor <init>(Lׅ/c21;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/media/MediaRouter2$RouteCallback;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/n11;->В:Lׅ/c21;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onRoutesChanged(Ljava/util/List;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lׅ/n11;->В:Lׅ/c21;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/c21;->у:Lׅ/x8;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lׅ/n11;->В:Lׅ/c21;

    .line 10
    .line 11
    iget-object p1, p1, Lׅ/c21;->о:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lׅ/gl1;

    .line 18
    .line 19
    iget p1, p1, Lׅ/gl1;->В:I

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    if-ne p1, v1, :cond_0

    .line 23
    .line 24
    const-wide/16 v1, 0x0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const-wide/16 v1, 0x3e8

    .line 28
    .line 29
    :goto_0
    iget-object p1, p0, Lׅ/n11;->В:Lׅ/c21;

    .line 30
    .line 31
    iget-object p1, p1, Lׅ/c21;->у:Lׅ/x8;

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final onRoutesUpdated(Ljava/util/List;)V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    sget-boolean v0, Lׅ/e21;->Х:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/n11;->В:Lׅ/c21;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/c21;->Х:Landroid/media/MediaRouter2;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, Lׅ/e0;->К(Ljava/util/List;)Landroid/media/RouteListingPreference;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v0, p1}, Landroid/media/MediaRouter2;->setRouteListingPreference(Landroid/media/RouteListingPreference;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object p1, p0, Lׅ/n11;->В:Lׅ/c21;

    .line 25
    .line 26
    iget-object p1, p1, Lׅ/c21;->у:Lׅ/x8;

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lׅ/n11;->В:Lׅ/c21;

    .line 33
    .line 34
    iget-object p1, p1, Lׅ/c21;->у:Lׅ/x8;

    .line 35
    .line 36
    const-wide/16 v1, 0x3e8

    .line 37
    .line 38
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 39
    .line 40
    .line 41
    return-void
.end method
