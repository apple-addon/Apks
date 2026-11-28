.class public final Lcom/google/android/gms/internal/measurement/N0;
.super Lcom/google/android/gms/internal/measurement/V;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/q0;


# instance fields
.field public final synthetic f:LRe/u3;


# direct methods
.method public constructor <init>(LRe/u3;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/N0;->f:LRe/u3;

    .line 2
    .line 3
    const-string p1, "com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/measurement/V;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final k1()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/N0;->f:LRe/u3;

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/u3;->run()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final s(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/4 p2, 0x2

    .line 2
    if-ne p1, p2, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/N0;->k1()V

    .line 5
    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method
