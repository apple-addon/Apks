.class public Lcom/apple/android/music/figarometrics/events/Event;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/figarometrics/events/Event$EventType;,
        Lcom/apple/android/music/figarometrics/events/Event$PageDetails;,
        Lcom/apple/android/music/figarometrics/events/Event$PageId;,
        Lcom/apple/android/music/figarometrics/events/Event$PageType;,
        Lcom/apple/android/music/figarometrics/events/Event$PageContext;
    }
.end annotation


# static fields
.field public static final ACTION_CONTEXT:Ljava/lang/String; = "actionContext"

.field public static final EVENT_TIME:Ljava/lang/String; = "eventTime"

.field public static final EVENT_TYPE:Ljava/lang/String; = "eventType"

.field public static final EVENT_VERSION:Ljava/lang/String; = "eventVersion"

.field public static final NAME:Ljava/lang/String; = "name"

.field public static final PAGE:Ljava/lang/String; = "page"

.field public static final PAGE_BANNER:Ljava/lang/String; = "pageBanner"

.field public static final PAGE_CONTEXT:Ljava/lang/String; = "pageContext"

.field public static final PAGE_DATA_SET_ID:Ljava/lang/String; = "data.reco.dataSetId"

.field public static final PAGE_DETAILS:Ljava/lang/String; = "pageDetails"

.field public static final PAGE_DISPLAY_TYPE:Ljava/lang/String; = "pageDisplayType"

.field public static final PAGE_ID:Ljava/lang/String; = "pageId"

.field public static final PAGE_SEARCH_TERM:Ljava/lang/String; = "searchTerm"

.field public static final PAGE_TYPE:Ljava/lang/String; = "pageType"

.field public static final PAGE_URL:Ljava/lang/String; = "pageUrl"

.field public static final SEGMENT:Ljava/lang/String; = "segment"

.field public static final TAG:Ljava/lang/String; = "MetricsEvent"

.field public static final TOPIC:Ljava/lang/String; = "topic"

.field public static final USER_AGENT:Ljava/lang/String; = "userAgent"


# instance fields
.field protected eventData:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field protected eventType:Lcom/apple/android/music/figarometrics/events/Event$EventType;

.field private hasBeenDuped:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/figarometrics/events/Event$EventType;)V
    .locals 2

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    iput-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventType:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 31
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 32
    invoke-static {}, Lcom/apple/android/music/figarometrics/events/Event;->getTimeStamp()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    const-string v1, "eventTime"

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventType:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    if-eqz p1, :cond_0

    .line 34
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string v1, "eventType"

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    invoke-virtual {p0}, Lcom/apple/android/music/figarometrics/events/Event;->getEventVersion()I

    move-result p0

    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p0

    const-string v0, "eventVersion"

    invoke-virtual {p1, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/figarometrics/events/Event$EventType;LN8/q;)V
    .locals 11

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventType:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 3
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 4
    invoke-interface {p2}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    move-result-object p1

    .line 5
    invoke-interface {p2}, LN8/q;->getMetricPageType()Ljava/lang/String;

    move-result-object v0

    .line 6
    invoke-interface {p2}, LN8/q;->getMetricPageId()Ljava/lang/String;

    move-result-object v1

    .line 7
    invoke-interface {p2}, LN8/q;->getMetricPage()Ljava/lang/String;

    move-result-object v2

    .line 8
    invoke-interface {p2}, LN8/q;->getMetricPageUrl()Ljava/lang/String;

    move-result-object v3

    .line 9
    invoke-interface {p2}, LN8/q;->getRefApp()Ljava/lang/String;

    move-result-object v4

    .line 10
    invoke-interface {p2}, LN8/q;->getRefUrl()Ljava/lang/String;

    move-result-object v5

    .line 11
    invoke-interface {p2}, LN8/q;->getMetricPageDetails()Ljava/util/HashMap;

    move-result-object v6

    .line 12
    invoke-interface {p2}, LN8/q;->getMetricPageSearchTerm()Ljava/lang/String;

    move-result-object v7

    .line 13
    iget-object v8, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    invoke-static {}, Lcom/apple/android/music/figarometrics/events/Event;->getTimeStamp()J

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    const-string v10, "eventTime"

    invoke-virtual {v8, v10, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    iget-object v8, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    iget-object v9, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventType:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    invoke-virtual {v9}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v9

    const-string v10, "eventType"

    invoke-virtual {v8, v10, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    iget-object v8, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    invoke-virtual {p0}, Lcom/apple/android/music/figarometrics/events/Event;->getEventVersion()I

    move-result v9

    invoke-static {v9}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v9

    const-string v10, "eventVersion"

    invoke-virtual {v8, v10, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v4, :cond_0

    .line 16
    iget-object v8, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string v9, "refApp"

    invoke-virtual {v8, v9, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    if-eqz v5, :cond_1

    .line 17
    iget-object v4, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string v8, "extRefUrl"

    invoke-virtual {v4, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    if-eqz p1, :cond_2

    .line 18
    iget-object v4, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string v5, "pageContext"

    invoke-virtual {v4, v5, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    if-eqz v0, :cond_3

    .line 19
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string v4, "pageType"

    invoke-virtual {p1, v4, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    if-eqz v1, :cond_4

    .line 20
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string v0, "pageId"

    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    if-eqz v2, :cond_5

    .line 21
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string v0, "page"

    invoke-virtual {p1, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    if-eqz v3, :cond_6

    .line 22
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string v0, "pageUrl"

    invoke-virtual {p1, v0, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    if-eqz v6, :cond_7

    .line 23
    invoke-virtual {v6}, Ljava/util/HashMap;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_7

    .line 24
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string v0, "pageDetails"

    invoke-virtual {p1, v0, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    if-eqz v7, :cond_8

    .line 25
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string v0, "searchTerm"

    invoke-virtual {p1, v0, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    :cond_8
    instance-of p1, p2, LN8/r;

    if-eqz p1, :cond_9

    .line 27
    check-cast p2, LN8/r;

    invoke-interface {p2}, LN8/r;->F0()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_9

    .line 28
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p2, "data.reco.dataSetId"

    invoke-virtual {p0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 36
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    .line 37
    :try_start_0
    invoke-static {p1}, LO8/b;->c(Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 38
    const-string v0, "eventType"

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lcom/apple/android/music/figarometrics/events/Event$EventType;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/figarometrics/events/Event$EventType;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventType:Lcom/apple/android/music/figarometrics/events/Event$EventType;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    return-void
.end method

.method public static duplicateEvent(Lcom/apple/android/music/figarometrics/events/Event;)Lcom/apple/android/music/figarometrics/events/Event;
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/figarometrics/events/Event;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventType:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/apple/android/music/figarometrics/events/Event;-><init>(Lcom/apple/android/music/figarometrics/events/Event$EventType;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/figarometrics/events/Event;->getEventData()Ljava/util/HashMap;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-object v2, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-virtual {p0, v1}, Lcom/apple/android/music/figarometrics/events/Event;->setHasBeenDuped(Z)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public static getTimeStamp()J
    .locals 2

    .line 1
    const-string v0, "UTC"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method


# virtual methods
.method public getEventData()Ljava/util/HashMap;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public getEventType()Lcom/apple/android/music/figarometrics/events/Event$EventType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventType:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 2
    .line 3
    return-object p0
.end method

.method public getEventVersion()I
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public getPage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 2
    .line 3
    const-string v0, "page"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/String;

    .line 10
    .line 11
    return-object p0
.end method

.method public hasBeenDuped()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->hasBeenDuped:Z

    .line 2
    .line 3
    return p0
.end method

.method public setHasBeenDuped(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->hasBeenDuped:Z

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Event{eventType="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventType:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", eventData="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const/16 p0, 0x7d

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public updatePage(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "page"

    .line 6
    .line 7
    invoke-virtual {p0, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public updatePageDetails(Ljava/util/HashMap;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 4
    .line 5
    const-string v0, "pageDetails"

    .line 6
    .line 7
    invoke-virtual {p0, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public updatePageId(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "pageId"

    .line 6
    .line 7
    invoke-virtual {p0, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
