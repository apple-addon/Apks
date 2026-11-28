.class public final Lcom/google/android/gms/internal/play_billing/Y0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lcom/google/android/gms/internal/play_billing/W0;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/play_billing/W0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/Y0;->a:Lcom/google/android/gms/internal/play_billing/W0;

    .line 5
    .line 6
    iput-object p0, p1, Lcom/google/android/gms/internal/play_billing/W0;->a:Lcom/google/android/gms/internal/play_billing/Y0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/T1;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p2, Lcom/google/android/gms/internal/play_billing/K0;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/Y0;->a:Lcom/google/android/gms/internal/play_billing/W0;

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    invoke-virtual {v0, p1, v1}, Lcom/google/android/gms/internal/play_billing/W0;->q(II)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, p3}, Lcom/google/android/gms/internal/play_billing/K0;->c(Lcom/google/android/gms/internal/play_billing/T1;)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/play_billing/W0;->s(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p3, p2, p0}, Lcom/google/android/gms/internal/play_billing/T1;->f(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/Y0;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
