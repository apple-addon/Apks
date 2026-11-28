.class final Lcom/android/billingclient/api/zzs;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Lcom/android/billingclient/api/zzch;

.field public final B:Lcom/android/billingclient/api/PurchasesUpdatedListener;

.field public X:Z

.field public final А:Lcom/android/billingclient/api/UserChoiceBillingListener;

.field public final В:Landroid/content/Context;

.field public final Х:Lcom/android/billingclient/api/zzr;

.field public final х:Lcom/android/billingclient/api/zzr;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/android/billingclient/api/PurchasesUpdatedListener;Lcom/android/billingclient/api/UserChoiceBillingListener;Lcom/android/billingclient/api/zzcl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/billingclient/api/zzs;->В:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/android/billingclient/api/zzs;->B:Lcom/android/billingclient/api/PurchasesUpdatedListener;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/android/billingclient/api/zzs;->А:Lcom/android/billingclient/api/UserChoiceBillingListener;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/android/billingclient/api/zzs;->A:Lcom/android/billingclient/api/zzch;

    .line 11
    .line 12
    new-instance p1, Lcom/android/billingclient/api/zzr;

    .line 13
    .line 14
    const/4 p2, 0x1

    .line 15
    invoke-direct {p1, p0, p2}, Lcom/android/billingclient/api/zzr;-><init>(Lcom/android/billingclient/api/zzs;Z)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lcom/android/billingclient/api/zzs;->х:Lcom/android/billingclient/api/zzr;

    .line 19
    .line 20
    new-instance p1, Lcom/android/billingclient/api/zzr;

    .line 21
    .line 22
    const/4 p2, 0x0

    .line 23
    invoke-direct {p1, p0, p2}, Lcom/android/billingclient/api/zzr;-><init>(Lcom/android/billingclient/api/zzs;Z)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lcom/android/billingclient/api/zzs;->Х:Lcom/android/billingclient/api/zzr;

    .line 27
    .line 28
    return-void
.end method
