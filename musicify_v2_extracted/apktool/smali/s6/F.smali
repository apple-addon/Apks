.class public final Ls6/F;
.super Lcom/google/android/gms/internal/play_billing/g;
.source "MusicApp"


# instance fields
.field public final f:Ljava/lang/ref/WeakReference;

.field public final g:Ls6/A;


# direct methods
.method public constructor <init>(Ljava/lang/ref/WeakReference;Ls6/A;)V
    .locals 1

    .line 1
    const-string v0, "com.android.vending.billing.IInAppBillingServiceCallback"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/play_billing/i;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ls6/F;->f:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    iput-object p2, p0, Ls6/F;->g:Ls6/A;

    .line 9
    .line 10
    return-void
.end method
