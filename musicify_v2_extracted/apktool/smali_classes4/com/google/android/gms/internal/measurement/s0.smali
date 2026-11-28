.class public final Lcom/google/android/gms/internal/measurement/s0;
.super Lcom/google/android/gms/internal/measurement/S;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/q0;


# virtual methods
.method public final k1()V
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
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/measurement/S;->M3(Landroid/os/Parcel;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
