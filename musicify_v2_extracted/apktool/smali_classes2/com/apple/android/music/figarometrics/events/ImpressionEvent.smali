.class public Lcom/apple/android/music/figarometrics/events/ImpressionEvent;
.super Lcom/apple/android/music/figarometrics/events/Event;
.source "MusicApp"


# direct methods
.method public constructor <init>(LN8/q;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/figarometrics/events/Event$EventType;->impressions:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/figarometrics/events/Event;-><init>(Lcom/apple/android/music/figarometrics/events/Event$EventType;LN8/q;)V

    .line 2
    invoke-interface {p1}, LN8/q;->getMetricImpressionLogger()LN8/d;

    move-result-object p1

    .line 3
    invoke-virtual {p1}, LN8/d;->f()Ljava/util/ArrayList;

    move-result-object p1

    .line 4
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string v0, "impressions"

    invoke-virtual {p0, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public constructor <init>(LN8/q;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN8/q;",
            "Ljava/util/List<",
            "LN8/c;",
            ">;)V"
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/music/figarometrics/events/Event$EventType;->impressions:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/figarometrics/events/Event;-><init>(Lcom/apple/android/music/figarometrics/events/Event$EventType;LN8/q;)V

    .line 7
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_0

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p1, "impressions"

    invoke-virtual {p0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method


# virtual methods
.method public getEventVersion()I
    .locals 0

    .line 1
    const/4 p0, 0x3

    .line 2
    return p0
.end method
