.class public final Lcom/google/android/gms/internal/measurement/O0;
.super Lcom/google/android/gms/internal/measurement/C0$a;
.source "MusicApp"


# instance fields
.field public final synthetic e:LRe/u3;

.field public final synthetic f:Lcom/google/android/gms/internal/measurement/C0;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/measurement/C0;LRe/u3;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/google/android/gms/internal/measurement/O0;->e:LRe/u3;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/O0;->f:Lcom/google/android/gms/internal/measurement/C0;

    .line 4
    .line 5
    const/4 p2, 0x1

    .line 6
    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/measurement/C0$a;-><init>(Lcom/google/android/gms/internal/measurement/C0;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/O0;->f:Lcom/google/android/gms/internal/measurement/C0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/C0;->h:Lcom/google/android/gms/internal/measurement/k0;

    .line 4
    .line 5
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lcom/google/android/gms/internal/measurement/N0;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/O0;->e:LRe/u3;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/google/android/gms/internal/measurement/N0;-><init>(LRe/u3;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v0, v1}, Lcom/google/android/gms/internal/measurement/k0;->retrieveAndUploadBatches(Lcom/google/android/gms/internal/measurement/q0;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
