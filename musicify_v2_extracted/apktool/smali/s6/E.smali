.class public final Ls6/E;
.super Lcom/google/android/gms/internal/play_billing/c;
.source "MusicApp"


# instance fields
.field public final f:Ls6/D;

.field public final g:Ljava/lang/Boolean;

.field public final h:I

.field public final synthetic i:Lcom/android/billingclient/api/b;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/b;Ls6/D;Ljava/lang/Boolean;I)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls6/E;->i:Lcom/android/billingclient/api/b;

    .line 5
    .line 6
    const-string p1, "com.android.vending.billing.IInAppBillingInitializeCallback"

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/play_billing/i;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Ls6/E;->f:Ls6/D;

    .line 12
    .line 13
    iput-object p3, p0, Ls6/E;->g:Ljava/lang/Boolean;

    .line 14
    .line 15
    iput p4, p0, Ls6/E;->h:I

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final j1(Ls6/D;Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;ZLjava/lang/String;I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, Ls6/E;->i:Lcom/android/billingclient/api/b;

    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lcom/android/billingclient/api/b;->E(I)V

    .line 5
    .line 6
    .line 7
    move-object v1, p5

    .line 8
    move p5, p4

    .line 9
    move-object p4, v1

    .line 10
    invoke-virtual/range {p1 .. p6}, Ls6/D;->b(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/String;ZI)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p2}, Ls6/D;->d(Lcom/android/billingclient/api/d;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
