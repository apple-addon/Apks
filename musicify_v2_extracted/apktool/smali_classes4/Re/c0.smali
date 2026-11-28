.class public final LRe/c0;
.super Lcom/google/android/gms/internal/measurement/S;
.source "MusicApp"

# interfaces
.implements LRe/a0;


# virtual methods
.method public final r1(LRe/W3;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/S;->s()Landroid/os/Parcel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/measurement/U;->c(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/measurement/S;->M3(Landroid/os/Parcel;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
