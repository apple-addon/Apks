.class public Lcom/apple/android/music/figarometrics/events/SearchEvent;
.super Lcom/apple/android/music/figarometrics/events/Event;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;,
        Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;,
        Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;
    }
.end annotation


# static fields
.field public static final SEARCH_TERM:Ljava/lang/String; = "searchTerm"

.field public static final SEARCH_URL:Ljava/lang/String; = "actionUrl"


# direct methods
.method public constructor <init>(LN8/q;Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;ILjava/lang/String;Lcom/apple/android/music/figarometrics/events/Event$EventType;)V
    .locals 12

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object/from16 v4, p4

    move/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    .line 1
    invoke-direct/range {v0 .. v11}, Lcom/apple/android/music/figarometrics/events/SearchEvent;-><init>(LN8/q;Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;ILjava/lang/String;Lcom/apple/android/music/figarometrics/events/Event$EventType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    return-void
.end method

.method public constructor <init>(LN8/q;Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;ILjava/lang/String;Lcom/apple/android/music/figarometrics/events/Event$EventType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN8/q;",
            "Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;",
            "Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;",
            "Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;",
            "I",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/figarometrics/events/Event$EventType;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p7, p1}, Lcom/apple/android/music/figarometrics/events/Event;-><init>(Lcom/apple/android/music/figarometrics/events/Event$EventType;LN8/q;)V

    if-eqz p2, :cond_0

    .line 4
    iget-object p7, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string v0, "actionType"

    invoke-virtual {p7, v0, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    if-eqz p3, :cond_1

    .line 5
    iget-object p2, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p7, "targetType"

    invoke-virtual {p2, p7, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    if-eqz p6, :cond_2

    .line 6
    iget-object p2, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p3, "searchTerm"

    invoke-virtual {p2, p3, p6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    if-eqz p8, :cond_3

    .line 7
    iget-object p2, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p3, "targetId"

    invoke-virtual {p2, p3, p8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    if-eqz p9, :cond_4

    .line 8
    iget-object p2, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p3, "actionUrl"

    invoke-virtual {p2, p3, p9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    :cond_4
    invoke-interface {p1}, LN8/q;->isMetricImpressionEnabled()Z

    move-result p2

    if-eqz p2, :cond_5

    .line 10
    invoke-interface {p1}, LN8/q;->getMetricImpressionLogger()LN8/d;

    move-result-object p1

    if-eqz p1, :cond_5

    .line 11
    invoke-virtual {p1}, LN8/d;->c()Ljava/util/ArrayList;

    move-result-object p1

    .line 12
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_5

    .line 13
    iget-object p2, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p3, "impressions"

    invoke-virtual {p2, p3, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    :cond_5
    const-string p1, "location"

    if-eqz p4, :cond_6

    .line 15
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 16
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    const-string p5, "locationPosition"

    invoke-virtual {p2, p5, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    const-string p3, "locationType"

    invoke-virtual {p2, p3, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    const-string p3, "name"

    invoke-virtual {p4}, Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;->getLocationName()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p2, p3, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    iget-object p3, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    invoke-virtual {p3, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_6
    if-eqz p10, :cond_7

    .line 20
    iget-object p2, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    invoke-interface {p10}, Ljava/util/List;->toArray()[Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p2, p1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    :goto_0
    if-eqz p11, :cond_8

    .line 21
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p1, "actionDetails"

    invoke-virtual {p0, p1, p11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_8
    return-void
.end method

.method public constructor <init>(LN8/q;Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lcom/apple/android/music/figarometrics/events/Event$EventType;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN8/q;",
            "Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;",
            "Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lcom/apple/android/music/figarometrics/events/Event$EventType;",
            ")V"
        }
    .end annotation

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object/from16 v8, p4

    move-object/from16 v6, p5

    move-object/from16 v9, p6

    move-object/from16 v10, p7

    move-object/from16 v11, p8

    move-object/from16 v7, p9

    .line 2
    invoke-direct/range {v0 .. v11}, Lcom/apple/android/music/figarometrics/events/SearchEvent;-><init>(LN8/q;Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;Lcom/apple/android/music/figarometrics/events/SearchEvent$LocationType;ILjava/lang/String;Lcom/apple/android/music/figarometrics/events/Event$EventType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    return-void
.end method
