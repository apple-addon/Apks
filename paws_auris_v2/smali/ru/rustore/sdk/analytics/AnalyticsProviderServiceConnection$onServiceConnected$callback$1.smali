.class public final Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection$onServiceConnected$callback$1;
.super Lׅ/o4;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;->onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic A:Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection$onServiceConnected$callback$1;->A:Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string p1, "ru.vk.store.provider.analytics.AnalyticsProviderCallback"

    .line 7
    .line 8
    invoke-virtual {p0, p0, p1}, Landroid/os/Binder;->attachInterface(Landroid/os/IInterface;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final onError(ILjava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection$onServiceConnected$callback$1;->A:Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;

    .line 2
    .line 3
    iget-object p1, p1, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;->х:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    new-instance v0, Lru/rustore/sdk/core/exception/RuStoreException;

    .line 6
    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    const-string p2, ""

    .line 10
    .line 11
    :cond_0
    invoke-direct {v0, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final onSuccess()V
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection$onServiceConnected$callback$1;->A:Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;->A:Lkotlin/jvm/functions/Function0;

    .line 4
    .line 5
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-void
.end method
