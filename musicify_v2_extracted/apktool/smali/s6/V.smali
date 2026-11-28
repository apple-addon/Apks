.class public final Ls6/V;
.super Lcom/google/android/gms/internal/play_billing/a;
.source "MusicApp"


# instance fields
.field public final f:Ls6/f;

.field public final g:Ls6/T;

.field public final h:I


# direct methods
.method public constructor <init>(Ls6/f;Ls6/T;I)V
    .locals 1

    .line 1
    const-string v0, "com.android.vending.billing.IInAppBillingDelegateToBackendCallback"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/play_billing/i;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ls6/V;->f:Ls6/f;

    .line 7
    .line 8
    iput-object p2, p0, Ls6/V;->g:Ls6/T;

    .line 9
    .line 10
    iput p3, p0, Ls6/V;->h:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final j1(Lcom/android/billingclient/api/d;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ls6/V;->f:Ls6/f;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzaR:Lcom/google/android/gms/internal/play_billing/A2;

    .line 6
    .line 7
    sget-object v1, Ls6/Q;->zza:Ls6/Q;

    .line 8
    .line 9
    invoke-virtual {v1}, Ls6/Q;->e()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget v2, p0, Ls6/V;->h:I

    .line 14
    .line 15
    iget-object p0, p0, Ls6/V;->g:Ls6/T;

    .line 16
    .line 17
    invoke-static {v0, p1, p0, v1, v2}, LJi/e;->j(Lcom/google/android/gms/internal/play_billing/A2;Lcom/android/billingclient/api/d;Ls6/T;II)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    invoke-interface {v0, p1, p0}, Ls6/f;->onBillingConfigResponse(Lcom/android/billingclient/api/d;Ls6/e;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
