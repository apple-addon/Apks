.class public final Lcom/google/android/gms/internal/measurement/f1;
.super Lcom/google/android/gms/internal/measurement/C0$a;
.source "MusicApp"


# instance fields
.field public final synthetic e:Landroid/app/Activity;

.field public final synthetic f:Lcom/google/android/gms/internal/measurement/C0$c;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/measurement/C0$c;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/google/android/gms/internal/measurement/f1;->e:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/f1;->f:Lcom/google/android/gms/internal/measurement/C0$c;

    .line 4
    .line 5
    const/4 p2, 0x1

    .line 6
    iget-object p1, p1, Lcom/google/android/gms/internal/measurement/C0$c;->a:Lcom/google/android/gms/internal/measurement/C0;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/measurement/C0$a;-><init>(Lcom/google/android/gms/internal/measurement/C0;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/f1;->f:Lcom/google/android/gms/internal/measurement/C0$c;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/C0$c;->a:Lcom/google/android/gms/internal/measurement/C0;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/C0;->h:Lcom/google/android/gms/internal/measurement/k0;

    .line 6
    .line 7
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/google/android/gms/internal/measurement/f1;->e:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-static {v1}, Lcom/google/android/gms/internal/measurement/A0;->a0(Landroid/app/Activity;)Lcom/google/android/gms/internal/measurement/A0;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget-wide v2, p0, Lcom/google/android/gms/internal/measurement/C0$a;->b:J

    .line 17
    .line 18
    invoke-interface {v0, v1, v2, v3}, Lcom/google/android/gms/internal/measurement/k0;->onActivityDestroyedByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;J)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
