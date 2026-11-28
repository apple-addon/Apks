.class public interface abstract Ls6/P;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    sget-object v1, Lcom/google/android/gms/internal/play_billing/F2;->zzb:Lcom/google/android/gms/internal/play_billing/F2;

    .line 2
    .line 3
    sget-object v3, Lcom/google/android/gms/internal/play_billing/F2;->zzc:Lcom/google/android/gms/internal/play_billing/F2;

    .line 4
    .line 5
    sget-object v5, Lcom/google/android/gms/internal/play_billing/F2;->zzd:Lcom/google/android/gms/internal/play_billing/F2;

    .line 6
    .line 7
    const-string v0, "com.android.vending.billing.PURCHASES_UPDATED"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/y;->a(Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)V

    .line 10
    .line 11
    .line 12
    const-string v2, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED"

    .line 13
    .line 14
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/y;->a(Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)V

    .line 15
    .line 16
    .line 17
    const-string v4, "com.android.vending.billing.ALTERNATIVE_BILLING"

    .line 18
    .line 19
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/play_billing/y;->a(Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/F2;)V

    .line 20
    .line 21
    .line 22
    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/4 v1, 0x0

    .line 27
    const/4 v2, 0x3

    .line 28
    invoke-static {v2, v0, v1}, Lcom/google/android/gms/internal/play_billing/O;->a(I[Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/F;)Lcom/google/android/gms/internal/play_billing/O;

    .line 29
    .line 30
    .line 31
    return-void
.end method
