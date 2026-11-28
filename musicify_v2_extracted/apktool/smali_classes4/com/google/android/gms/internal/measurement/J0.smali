.class public final Lcom/google/android/gms/internal/measurement/J0;
.super Lcom/google/android/gms/internal/measurement/C0$a;
.source "MusicApp"


# instance fields
.field public final synthetic e:Lcom/google/android/gms/internal/measurement/A0;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Lcom/google/android/gms/internal/measurement/C0;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/measurement/C0;Lcom/google/android/gms/internal/measurement/A0;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/google/android/gms/internal/measurement/J0;->e:Lcom/google/android/gms/internal/measurement/A0;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/google/android/gms/internal/measurement/J0;->f:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/google/android/gms/internal/measurement/J0;->g:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/J0;->h:Lcom/google/android/gms/internal/measurement/C0;

    .line 8
    .line 9
    const/4 p2, 0x1

    .line 10
    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/measurement/C0$a;-><init>(Lcom/google/android/gms/internal/measurement/C0;Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/J0;->h:Lcom/google/android/gms/internal/measurement/C0;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/C0;->h:Lcom/google/android/gms/internal/measurement/k0;

    .line 4
    .line 5
    invoke-static {v1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lcom/google/android/gms/internal/measurement/J0;->e:Lcom/google/android/gms/internal/measurement/A0;

    .line 9
    .line 10
    iget-object v3, p0, Lcom/google/android/gms/internal/measurement/J0;->f:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v4, p0, Lcom/google/android/gms/internal/measurement/J0;->g:Ljava/lang/String;

    .line 13
    .line 14
    iget-wide v5, p0, Lcom/google/android/gms/internal/measurement/C0$a;->a:J

    .line 15
    .line 16
    invoke-interface/range {v1 .. v6}, Lcom/google/android/gms/internal/measurement/k0;->setCurrentScreenByScionActivityInfo(Lcom/google/android/gms/internal/measurement/A0;Ljava/lang/String;Ljava/lang/String;J)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
