.class public final Lae/i;
.super Lae/l;
.source "MusicApp"


# virtual methods
.method public final bridge synthetic d(Lcom/google/android/gms/common/api/Status;)Lke/k;
    .locals 0

    .line 1
    return-object p1
.end method

.method public final l(Lke/a$b;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    check-cast p1, Lae/g;

    .line 2
    .line 3
    invoke-virtual {p1}, Lne/b;->z()Landroid/os/IInterface;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lae/r;

    .line 8
    .line 9
    new-instance v1, Lae/h;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lae/h;-><init>(Lae/i;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, LEe/a;->s()Landroid/os/Parcel;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    sget v2, LEe/q;->a:I

    .line 19
    .line 20
    invoke-virtual {p0, v1}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p1, Lae/g;->f0:Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;

    .line 24
    .line 25
    invoke-static {p0, p1}, LEe/q;->c(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 26
    .line 27
    .line 28
    const/16 p1, 0x66

    .line 29
    .line 30
    invoke-virtual {v0, p0, p1}, LEe/a;->A(Landroid/os/Parcel;I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
