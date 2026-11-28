.class public abstract Lru/rustore/sdk/analytics/event/AnalyticsEvent;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final В:Ljava/util/Map;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lkotlin/collections/MapsKt;->А()Ljava/util/Map;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lru/rustore/sdk/analytics/event/AnalyticsEvent;->В:Ljava/util/Map;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getEventData()Ljava/util/Map;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/analytics/event/AnalyticsEvent;->В:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract getEventName()Ljava/lang/String;
.end method
