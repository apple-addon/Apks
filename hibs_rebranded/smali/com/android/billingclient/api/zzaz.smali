.class final Lcom/android/billingclient/api/zzaz;
.super Landroid/os/ResultReceiver;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/s;

.field public final synthetic b:Lcom/android/billingclient/api/j;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/j;Landroid/os/Handler;Lcom/android/billingclient/api/s;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lcom/android/billingclient/api/zzaz;->a:Lcom/android/billingclient/api/s;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/android/billingclient/api/zzaz;->b:Lcom/android/billingclient/api/j;

    .line 7
    .line 8
    invoke-direct {p0, p2}, Landroid/os/ResultReceiver;-><init>(Landroid/os/Handler;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final onReceiveResult(ILandroid/os/Bundle;)V
    .locals 5
    .param p2    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    invoke-static {}, Lcom/android/billingclient/api/o;->d()Lcom/android/billingclient/api/o$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/android/billingclient/api/o$a;->d(I)Lcom/android/billingclient/api/o$a;

    .line 6
    .line 7
    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/android/billingclient/api/zzaz;->b:Lcom/android/billingclient/api/j;

    .line 13
    .line 14
    iget-object p2, p0, Lcom/android/billingclient/api/zzaz;->a:Lcom/android/billingclient/api/s;

    .line 15
    .line 16
    sget-object v0, Lcom/android/billingclient/api/X0;->h:Lcom/android/billingclient/api/o;

    .line 17
    .line 18
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzie;->zzaI:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-static {p1, p2, v0, v1, v2}, Lcom/android/billingclient/api/j;->S(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/s;Lcom/android/billingclient/api/o;Lcom/google/android/gms/internal/play_billing/zzie;Ljava/lang/Exception;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    const-string p1, "BillingClient"

    .line 26
    .line 27
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzj(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v0, p1}, Lcom/android/billingclient/api/o$a;->b(Ljava/lang/String;)Lcom/android/billingclient/api/o$a;

    .line 32
    .line 33
    .line 34
    const-string p1, "INTERNAL_LOG_ERROR_REASON"

    .line 35
    .line 36
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    iget-object v1, p0, Lcom/android/billingclient/api/zzaz;->b:Lcom/android/billingclient/api/j;

    .line 41
    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/zzie;->zzb(I)Lcom/google/android/gms/internal/play_billing/zzie;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    sget-object p1, Lcom/google/android/gms/internal/play_billing/zzie;->zzw:Lcom/google/android/gms/internal/play_billing/zzie;

    .line 50
    .line 51
    :goto_0
    invoke-virtual {v0}, Lcom/android/billingclient/api/o$a;->a()Lcom/android/billingclient/api/o;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    const-string v3, "INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS"

    .line 56
    .line 57
    invoke-virtual {p2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    sget v3, Lcom/android/billingclient/api/U0;->a:I

    .line 62
    .line 63
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzil;->zza:Lcom/google/android/gms/internal/play_billing/zzil;

    .line 64
    .line 65
    const/16 v4, 0x19

    .line 66
    .line 67
    invoke-static {p1, v4, v2, p2, v3}, Lcom/android/billingclient/api/U0;->b(Lcom/google/android/gms/internal/play_billing/zzie;ILcom/android/billingclient/api/o;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzil;)Lcom/google/android/gms/internal/play_billing/zzhx;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-static {v1, p1}, Lcom/android/billingclient/api/j;->U(Lcom/android/billingclient/api/j;Lcom/google/android/gms/internal/play_billing/zzhx;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    iget-object p1, p0, Lcom/android/billingclient/api/zzaz;->a:Lcom/android/billingclient/api/s;

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/android/billingclient/api/o$a;->a()Lcom/android/billingclient/api/o;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/s;->a(Lcom/android/billingclient/api/o;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method
