.class public abstract LEe/w;
.super LEe/p;
.source "MusicApp"


# virtual methods
.method public final s(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/4 p3, 0x1

    .line 2
    if-ne p1, p3, :cond_0

    .line 3
    .line 4
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 5
    .line 6
    invoke-static {p2, p1}, LEe/q;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/google/android/gms/common/api/Status;

    .line 11
    .line 12
    sget-object v0, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 13
    .line 14
    invoke-static {p2, v0}, LEe/q;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Landroid/app/PendingIntent;

    .line 19
    .line 20
    invoke-static {p2}, LEe/q;->b(Landroid/os/Parcel;)V

    .line 21
    .line 22
    .line 23
    check-cast p0, LEe/k;

    .line 24
    .line 25
    iget-object p0, p0, LEe/k;->f:LVe/l;

    .line 26
    .line 27
    invoke-static {p1, v0, p0}, LC3/b;->m(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;LVe/l;)V

    .line 28
    .line 29
    .line 30
    return p3

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0
.end method
