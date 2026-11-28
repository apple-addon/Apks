.class final Lcom/android/billingclient/api/zzcc;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field public final synthetic В:Lcom/android/billingclient/api/zzce;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/zzce;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/billingclient/api/zzcc;->В:Lcom/android/billingclient/api/zzce;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 4

    .line 1
    const-string p1, "BillingClientTesting"

    .line 2
    .line 3
    const-string v0, "Billing Override Service connected."

    .line 4
    .line 5
    invoke-static {p1, v0}, Lׅ/zi2;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/android/billingclient/api/zzcc;->В:Lcom/android/billingclient/api/zzce;

    .line 9
    .line 10
    sget v0, Lׅ/fg2;->A:I

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    const/4 p2, 0x0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-string v1, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService"

    .line 18
    .line 19
    invoke-interface {p2, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    instance-of v3, v2, Lׅ/kg2;

    .line 24
    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    move-object p2, v2

    .line 28
    check-cast p2, Lׅ/kg2;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    new-instance v2, Lׅ/bg2;

    .line 32
    .line 33
    invoke-direct {v2, p2, v1, v0}, Lׅ/kc2;-><init>(Landroid/os/IBinder;Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    move-object p2, v2

    .line 37
    :goto_0
    iput-object p2, p1, Lcom/android/billingclient/api/zzce;->n:Lׅ/kg2;

    .line 38
    .line 39
    iput v0, p1, Lcom/android/billingclient/api/zzce;->m:I

    .line 40
    .line 41
    sget p2, Lcom/android/billingclient/api/zzcg;->zza:I

    .line 42
    .line 43
    sget-object p2, Lׅ/ko2;->A:Lׅ/ko2;

    .line 44
    .line 45
    const/16 v0, 0x1a

    .line 46
    .line 47
    invoke-static {v0, p2}, Lcom/android/billingclient/api/zzcg;->zzc(ILׅ/ko2;)Lׅ/fo2;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    iget-object p1, p1, Lcom/android/billingclient/api/BillingClientImpl;->x:Lcom/android/billingclient/api/zzcl;

    .line 52
    .line 53
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/zzch;->zzf(Lׅ/fo2;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    .line 1
    const-string p1, "BillingClientTesting"

    .line 2
    .line 3
    const-string v0, "Billing Override Service disconnected."

    .line 4
    .line 5
    invoke-static {p1, v0}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/android/billingclient/api/zzcc;->В:Lcom/android/billingclient/api/zzce;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p1, Lcom/android/billingclient/api/zzce;->n:Lׅ/kg2;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput v0, p1, Lcom/android/billingclient/api/zzce;->m:I

    .line 15
    .line 16
    return-void
.end method
