.class public final Lcom/google/android/gms/internal/play_billing/M;
.super Lcom/google/android/gms/internal/play_billing/H;
.source "MusicApp"


# instance fields
.field public final transient d:Lcom/google/android/gms/internal/play_billing/O;

.field public final transient e:Lcom/google/android/gms/internal/play_billing/N;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/play_billing/O;Lcom/google/android/gms/internal/play_billing/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/internal/play_billing/H;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/M;->d:Lcom/google/android/gms/internal/play_billing/O;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/gms/internal/play_billing/M;->e:Lcom/google/android/gms/internal/play_billing/N;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/M;->d:Lcom/google/android/gms/internal/play_billing/O;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/O;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public final d([Ljava/lang/Object;)I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/M;->e:Lcom/google/android/gms/internal/play_billing/N;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/D;->d([Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final g()Lcom/google/android/gms/internal/play_billing/D;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/M;->e:Lcom/google/android/gms/internal/play_billing/N;

    .line 2
    .line 3
    return-object p0
.end method

.method public final synthetic iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/M;->e:Lcom/google/android/gms/internal/play_billing/N;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/play_billing/D;->A(I)Lcom/google/android/gms/internal/play_billing/A;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public final n()Lcom/google/android/gms/internal/play_billing/S;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/M;->e:Lcom/google/android/gms/internal/play_billing/N;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/play_billing/D;->A(I)Lcom/google/android/gms/internal/play_billing/A;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public final size()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/M;->d:Lcom/google/android/gms/internal/play_billing/O;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/android/gms/internal/play_billing/O;->f:I

    .line 4
    .line 5
    return p0
.end method
