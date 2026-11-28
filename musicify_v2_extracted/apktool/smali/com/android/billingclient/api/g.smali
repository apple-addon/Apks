.class public final Lcom/android/billingclient/api/g;
.super Lcom/google/android/gms/internal/play_billing/b;
.source "MusicApp"


# instance fields
.field public final f:Ls6/f;

.field public final g:Ls6/T;

.field public final h:I


# direct methods
.method public constructor <init>(Ls6/f;Ls6/T;I)V
    .locals 1

    .line 1
    const-string v0, "com.android.vending.billing.IInAppBillingGetBillingConfigCallback"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/play_billing/i;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/android/billingclient/api/g;->f:Ls6/f;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/android/billingclient/api/g;->g:Ls6/T;

    .line 9
    .line 10
    iput p3, p0, Lcom/android/billingclient/api/g;->h:I

    .line 11
    .line 12
    return-void
.end method
