.class public final Lru/rustore/sdk/analytics/event/common/SdkInfoAnalyticsEvent;
.super Lru/rustore/sdk/analytics/event/AnalyticsEvent;
.source "_"


# instance fields
.field public final B:Ljava/lang/String;

.field public final А:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "version"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "type"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lru/rustore/sdk/analytics/event/AnalyticsEvent;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v0, "sdkInfo"

    .line 20
    .line 21
    iput-object v0, p0, Lru/rustore/sdk/analytics/event/common/SdkInfoAnalyticsEvent;->B:Ljava/lang/String;

    .line 22
    .line 23
    new-instance v0, Lkotlin/Pair;

    .line 24
    .line 25
    const-string v1, "sdkName"

    .line 26
    .line 27
    invoke-direct {v0, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    new-instance p1, Lkotlin/Pair;

    .line 31
    .line 32
    const-string v1, "sdkVersion"

    .line 33
    .line 34
    invoke-direct {p1, v1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    new-instance p2, Lkotlin/Pair;

    .line 38
    .line 39
    const-string v1, "sdkType"

    .line 40
    .line 41
    invoke-direct {p2, v1, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const/4 p3, 0x3

    .line 45
    new-array p3, p3, [Lkotlin/Pair;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    aput-object v0, p3, v1

    .line 49
    .line 50
    const/4 v0, 0x1

    .line 51
    aput-object p1, p3, v0

    .line 52
    .line 53
    const/4 p1, 0x2

    .line 54
    aput-object p2, p3, p1

    .line 55
    .line 56
    invoke-static {p3}, Lkotlin/collections/MapsKt;->Х([Lkotlin/Pair;)Ljava/util/Map;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iput-object p1, p0, Lru/rustore/sdk/analytics/event/common/SdkInfoAnalyticsEvent;->А:Ljava/lang/Object;

    .line 61
    .line 62
    return-void
.end method


# virtual methods
.method public final getEventData()Ljava/util/Map;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/analytics/event/common/SdkInfoAnalyticsEvent;->А:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/analytics/event/common/SdkInfoAnalyticsEvent;->B:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
