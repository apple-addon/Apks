.class public final Lae/j;
.super Lae/d;
.source "MusicApp"


# instance fields
.field public final synthetic f:Lae/k;


# direct methods
.method public constructor <init>(Lae/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lae/j;->f:Lae/k;

    .line 2
    .line 3
    invoke-direct {p0}, Lae/d;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final S2(Lcom/google/android/gms/common/api/Status;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lae/j;->f:Lae/k;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->g(Lke/k;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
