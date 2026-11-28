.class public final Lru/rustore/sdk/pay/internal/w8;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lru/rustore/sdk/pay/internal/m4;

.field public final c:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lru/rustore/sdk/pay/internal/m4;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "countryCodeByCoordinatesProvider"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/w8;->a:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/w8;->b:Lru/rustore/sdk/pay/internal/m4;

    .line 17
    .line 18
    new-instance p1, Lru/rustore/sdk/pay/internal/w8$a;

    .line 19
    .line 20
    invoke-direct {p1, p0}, Lru/rustore/sdk/pay/internal/w8$a;-><init>(Lru/rustore/sdk/pay/internal/w8;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/w8;->c:Lkotlin/Lazy;

    .line 28
    .line 29
    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/w8;)Landroid/location/Location;
    .locals 3

    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/w8;->a:Landroid/content/Context;

    .line 9
    const-string v1, "android.permission.ACCESS_FINE_LOCATION"

    invoke-virtual {v0, v1}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_0

    .line 10
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/w8;->a:Landroid/content/Context;

    const-string v1, "android.permission.ACCESS_COARSE_LOCATION"

    invoke-virtual {v0, v1}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_0

    const/4 p0, 0x0

    return-object p0

    .line 11
    :cond_0
    const-string v0, "gps"

    invoke-virtual {p0, v0}, Lru/rustore/sdk/pay/internal/w8;->a(Ljava/lang/String;)Landroid/location/Location;

    move-result-object v0

    .line 12
    const-string v1, "network"

    invoke-virtual {p0, v1}, Lru/rustore/sdk/pay/internal/w8;->a(Ljava/lang/String;)Landroid/location/Location;

    move-result-object v1

    .line 13
    const-string v2, "passive"

    invoke-virtual {p0, v2}, Lru/rustore/sdk/pay/internal/w8;->a(Ljava/lang/String;)Landroid/location/Location;

    move-result-object p0

    if-nez v0, :cond_2

    if-nez v1, :cond_1

    return-object p0

    :cond_1
    return-object v1

    :cond_2
    return-object v0
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Landroid/location/Location;
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/w8;->c:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/location/LocationManager;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    .line 2
    invoke-virtual {v0, p1}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_2

    .line 3
    :try_start_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/w8;->c:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/location/LocationManager;

    if-eqz v0, :cond_0

    .line 4
    invoke-virtual {v0, p1}, Landroid/location/LocationManager;->getLastKnownLocation(Ljava/lang/String;)Landroid/location/Location;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    move-object p1, v1

    goto :goto_1

    .line 5
    :goto_0
    invoke-static {p1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object p1

    .line 6
    :goto_1
    instance-of v0, p1, Lkotlin/Result$Failure;

    if-eqz v0, :cond_1

    goto :goto_2

    :cond_1
    move-object v1, p1

    .line 7
    :goto_2
    check-cast v1, Landroid/location/Location;

    :cond_2
    return-object v1
.end method
