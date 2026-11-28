.class public final Lׅ/v41;
.super Lׅ/z41;
.source "_"


# virtual methods
.method public final H(Lׅ/x41;Lׅ/s11;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/z41;->H(Lׅ/x41;Lׅ/s11;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p1, Lׅ/x41;->В:Landroid/media/MediaRouter$RouteInfo;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/media/MediaRouter$RouteInfo;->getDeviceType()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iget-object p2, p2, Lׅ/s11;->A:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p2, Landroid/os/Bundle;

    .line 13
    .line 14
    const-string v0, "deviceType"

    .line 15
    .line 16
    invoke-virtual {p2, v0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
