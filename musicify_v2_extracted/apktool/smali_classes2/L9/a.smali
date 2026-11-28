.class public final LL9/a;
.super Lcom/apple/android/music/figarometrics/events/Event;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LL9/a$a;
    }
.end annotation


# direct methods
.method public constructor <init>(LN8/q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V
    .locals 1

    .line 28
    sget-object v0, Lcom/apple/android/music/figarometrics/events/Event$EventType;->dialog:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/figarometrics/events/Event;-><init>(Lcom/apple/android/music/figarometrics/events/Event$EventType;LN8/q;)V

    if-eqz p2, :cond_0

    .line 29
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string v0, "dialogId"

    invoke-virtual {p1, v0, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    if-eqz p3, :cond_1

    .line 30
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p2, "dialogType"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    if-eqz p4, :cond_2

    .line 31
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p2, "title"

    invoke-virtual {p1, p2, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    if-eqz p5, :cond_3

    .line 32
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p2, "message"

    invoke-virtual {p1, p2, p5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p2, "options"

    invoke-static {p6}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p7, :cond_4

    .line 34
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p2, "targetId"

    invoke-virtual {p1, p2, p7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    if-eqz p8, :cond_5

    .line 35
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p2, "targetType"

    invoke-virtual {p1, p2, p8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    if-eqz p9, :cond_6

    .line 36
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p2, "actionType"

    invoke-virtual {p1, p2, p9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    if-eqz p10, :cond_7

    .line 37
    invoke-static {p10}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    .line 38
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p2, "userActions"

    invoke-virtual {p0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/ArrayList;ILjava/lang/String;)V
    .locals 5

    const-string v0, "alert"

    .line 1
    sget-object v1, Lcom/apple/android/music/figarometrics/events/Event$EventType;->dialog:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    invoke-direct {p0, v1}, Lcom/apple/android/music/figarometrics/events/Event;-><init>(Lcom/apple/android/music/figarometrics/events/Event$EventType;)V

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string v2, "dialogType"

    invoke-static {v0}, LL9/a$a;->valueOf(Ljava/lang/String;)LL9/a$a;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 3
    :catch_0
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string v1, "dialogId"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p4, :cond_0

    .line 4
    invoke-virtual {p4}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_0

    .line 5
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string v0, "details"

    invoke-virtual {p1, v0, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    :cond_0
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object p1

    .line 7
    new-instance p4, Ljava/util/ArrayList;

    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v1

    const-string v2, "actionType"

    const-string v3, "targetId"

    if-ge v0, v1, :cond_4

    .line 9
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 12
    const-string v4, ""

    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const v3, 0x7f140ada

    .line 13
    invoke-virtual {p1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 14
    const-string v4, "navigate"

    goto :goto_1

    :cond_1
    const v3, 0x7f140adb

    .line 15
    invoke-virtual {p1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    .line 16
    const-string v4, "signIn"

    goto :goto_1

    :cond_2
    const v3, 0x7f140295

    .line 17
    invoke-virtual {p1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 18
    const-string v4, "cancel"

    .line 19
    :cond_3
    :goto_1
    invoke-virtual {v1, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    invoke-virtual {p4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 21
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    const-string p2, "userActions"

    invoke-virtual {p1, p2, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 23
    invoke-virtual {p4, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/Map;

    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    .line 24
    invoke-virtual {p1, v2, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 26
    invoke-virtual {p4, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    .line 27
    invoke-virtual {p0, v3, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
