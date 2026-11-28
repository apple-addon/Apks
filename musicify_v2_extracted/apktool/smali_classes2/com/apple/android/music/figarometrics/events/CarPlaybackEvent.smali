.class public Lcom/apple/android/music/figarometrics/events/CarPlaybackEvent;
.super Lcom/apple/android/music/figarometrics/events/Event;
.source "MusicApp"


# static fields
.field public static final AUTOMOTIVE_OS:Ljava/lang/String; = "Android Automotive OS"

.field public static final CLIENT_ID:Ljava/lang/String; = "clientId"

.field public static final KEY_ACTION_CONTEXT:Ljava/lang/String; = "actionContext"

.field public static final KEY_DSID:Ljava/lang/String; = "dsId"

.field public static final KEY_HARDWARE_BRAND:Ljava/lang/String; = "hardwareBrand"

.field public static final KEY_HARDWARE_FAMILY:Ljava/lang/String; = "hardwareFamily"

.field public static final KEY_HARDWARE_MODEL:Ljava/lang/String; = "hardwareModel"

.field public static final KEY_PLAYBACK_DURATION:Ljava/lang/String; = "playbackDuration"

.field public static final KEY_PLAYBACK_END_TIME:Ljava/lang/String; = "playbackEndTime"

.field public static final KEY_PLAYBACK_START_TIME:Ljava/lang/String; = "playbackStartTime"

.field public static final KEY_PLAY_COUNT:Ljava/lang/String; = "playCount"

.field public static final KEY_RANGE_END_TIME:Ljava/lang/String; = "rangeEndTime"

.field public static final KEY_RANGE_START_TIME:Ljava/lang/String; = "rangeStartTime"

.field public static final KEY_TIMEZONE_OFFSET:Ljava/lang/String; = "timezoneOffset"

.field public static final KEY_TOTAL_DURATION:Ljava/lang/String; = "totalDuration"

.field public static final KEY_VEHICLE_MANUFACTURER:Ljava/lang/String; = "vehicleManufacturer"

.field public static final SEGMENT:Ljava/lang/String; = "aaos_play_summary"

.field public static final TOPIC:Ljava/lang/String; = "xp_ase_music"


# direct methods
.method public constructor <init>(JJJ)V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/figarometrics/events/Event$EventType;->playsSummary:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/Event;-><init>(Lcom/apple/android/music/figarometrics/events/Event$EventType;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 7
    .line 8
    const-string v1, "topic"

    .line 9
    .line 10
    const-string v2, "xp_ase_music"

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 16
    .line 17
    const-string v1, "segment"

    .line 18
    .line 19
    const-string v2, "aaos_play_summary"

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-string p2, "playbackStartTime"

    .line 31
    .line 32
    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 36
    .line 37
    invoke-direct {p0, p3, p4}, Lcom/apple/android/music/figarometrics/events/CarPlaybackEvent;->getDeResDay(J)J

    .line 38
    .line 39
    .line 40
    move-result-wide p2

    .line 41
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    const-string p3, "playbackEndTime"

    .line 46
    .line 47
    invoke-virtual {p1, p3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 51
    .line 52
    invoke-static {p5, p6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    const-string p2, "playbackDuration"

    .line 57
    .line 58
    invoke-virtual {p0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method private getDeResDay(J)J
    .locals 0

    .line 1
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1, p2}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 6
    .line 7
    .line 8
    const/16 p1, 0xb

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    invoke-virtual {p0, p1, p2}, Ljava/util/Calendar;->set(II)V

    .line 12
    .line 13
    .line 14
    const/16 p1, 0xc

    .line 15
    .line 16
    invoke-virtual {p0, p1, p2}, Ljava/util/Calendar;->set(II)V

    .line 17
    .line 18
    .line 19
    const/16 p1, 0xd

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2}, Ljava/util/Calendar;->set(II)V

    .line 22
    .line 23
    .line 24
    const/16 p1, 0xe

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Ljava/util/Calendar;->set(II)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 30
    .line 31
    .line 32
    move-result-wide p0

    .line 33
    return-wide p0
.end method
