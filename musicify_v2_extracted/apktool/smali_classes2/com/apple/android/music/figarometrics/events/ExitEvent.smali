.class public Lcom/apple/android/music/figarometrics/events/ExitEvent;
.super Lcom/apple/android/music/figarometrics/events/Event;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/figarometrics/events/ExitEvent$ExitType;
    }
.end annotation


# direct methods
.method public constructor <init>(LN8/q;Lcom/apple/android/music/figarometrics/events/ExitEvent$ExitType;Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/figarometrics/events/Event$EventType;->exit:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/figarometrics/events/Event;-><init>(Lcom/apple/android/music/figarometrics/events/Event$EventType;LN8/q;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 7
    .line 8
    const-string v0, "type"

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p1, v0, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 20
    .line 21
    const-string p1, "destinationUrl"

    .line 22
    .line 23
    invoke-virtual {p0, p1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method
