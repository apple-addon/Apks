.class public final Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;
.super Lcom/apple/android/music/figarometrics/events/NetworkEvent;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u001d\n\u0002\u0010\u0002\n\u0002\u0008\u0006\u0018\u0000 +2\u00020\u0001:\u0001+B\u0019\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0006\u0010%\u001a\u00020&J\u0010\u0010\'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0008H\u0002J\u0010\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020\u0003H\u0002R\u001a\u0010\u0007\u001a\u00020\u0008X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\t\u0010\n\"\u0004\u0008\u000b\u0010\u000cR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000e\u0010\u000f\"\u0004\u0008\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0013\u0010\u000f\"\u0004\u0008\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u0008X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0016\u0010\n\"\u0004\u0008\u0017\u0010\u000cR\u001a\u0010\u0018\u001a\u00020\u0008X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0019\u0010\n\"\u0004\u0008\u001a\u0010\u000cR\u001a\u0010\u001b\u001a\u00020\u0008X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001c\u0010\n\"\u0004\u0008\u001d\u0010\u000cR$\u0010\u001f\u001a\u00020\u00082\u0006\u0010\u001e\u001a\u00020\u0008@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008 \u0010\n\"\u0004\u0008!\u0010\u000cR$\u0010\"\u001a\u00020\u00082\u0006\u0010\u001e\u001a\u00020\u0008@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008#\u0010\n\"\u0004\u0008$\u0010\u000c\u00a8\u0006,"
    }
    d2 = {
        "Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;",
        "Lcom/apple/android/music/figarometrics/events/NetworkEvent;",
        "idComponent",
        "",
        "typeComponent",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "componentAppearTime",
        "",
        "getComponentAppearTime",
        "()J",
        "setComponentAppearTime",
        "(J)V",
        "componentId",
        "getComponentId",
        "()Ljava/lang/String;",
        "setComponentId",
        "(Ljava/lang/String;)V",
        "componentType",
        "getComponentType",
        "setComponentType",
        "componentPlaceholderAppearTime",
        "getComponentPlaceholderAppearTime",
        "setComponentPlaceholderAppearTime",
        "componentMotionActivationTime",
        "getComponentMotionActivationTime",
        "setComponentMotionActivationTime",
        "componentRequestTime",
        "getComponentRequestTime",
        "setComponentRequestTime",
        "value",
        "componentEndTime",
        "getComponentEndTime",
        "setComponentEndTime",
        "componentInterruptTime",
        "getComponentInterruptTime",
        "setComponentInterruptTime",
        "collectData",
        "",
        "getDate",
        "time",
        "logEventData",
        "data",
        "Companion",
        "SV_FigaroMetrics_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final COMPONENT_APPEAR_TIME:Ljava/lang/String;

.field private static final COMPONENT_END_TIME:Ljava/lang/String;

.field private static final COMPONENT_ID:Ljava/lang/String;

.field private static final COMPONENT_INTERRUPT_TIME:Ljava/lang/String;

.field private static final COMPONENT_MOTION_ACTIVATION_TIME:Ljava/lang/String;

.field private static final COMPONENT_PLACEHOLDER_APPEAR_TIME:Ljava/lang/String;

.field private static final COMPONENT_REQUEST_TIME:Ljava/lang/String;

.field private static final COMPONENT_TYPE:Ljava/lang/String;

.field public static final Companion:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent$Companion;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private componentAppearTime:J

.field private componentEndTime:J

.field private componentId:Ljava/lang/String;

.field private componentInterruptTime:J

.field private componentMotionActivationTime:J

.field private componentPlaceholderAppearTime:J

.field private componentRequestTime:J

.field private componentType:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->Companion:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent$Companion;

    .line 8
    .line 9
    const-string v0, "ComponentRenderEvent"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    const-string v0, "componentAppearTime"

    .line 14
    .line 15
    sput-object v0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->COMPONENT_APPEAR_TIME:Ljava/lang/String;

    .line 16
    .line 17
    const-string v0, "componentId"

    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->COMPONENT_ID:Ljava/lang/String;

    .line 20
    .line 21
    const-string v0, "componentType"

    .line 22
    .line 23
    sput-object v0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->COMPONENT_TYPE:Ljava/lang/String;

    .line 24
    .line 25
    const-string v0, "componentPlaceholderAppearTime"

    .line 26
    .line 27
    sput-object v0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->COMPONENT_PLACEHOLDER_APPEAR_TIME:Ljava/lang/String;

    .line 28
    .line 29
    const-string v0, "componentMotionActivationTime"

    .line 30
    .line 31
    sput-object v0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->COMPONENT_MOTION_ACTIVATION_TIME:Ljava/lang/String;

    .line 32
    .line 33
    const-string v0, "componentRequestTime"

    .line 34
    .line 35
    sput-object v0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->COMPONENT_REQUEST_TIME:Ljava/lang/String;

    .line 36
    .line 37
    const-string v0, "componentEndTime"

    .line 38
    .line 39
    sput-object v0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->COMPONENT_END_TIME:Ljava/lang/String;

    .line 40
    .line 41
    const-string v0, "componentInterruptTime"

    .line 42
    .line 43
    sput-object v0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->COMPONENT_INTERRUPT_TIME:Ljava/lang/String;

    .line 44
    .line 45
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "typeComponent"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/figarometrics/events/Event$EventType;->componentRender:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 7
    .line 8
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/NetworkEvent;-><init>(Lcom/apple/android/music/figarometrics/events/Event$EventType;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iput-wide v0, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentAppearTime:J

    .line 16
    .line 17
    iput-object p1, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentId:Ljava/lang/String;

    .line 18
    .line 19
    iput-object p2, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentType:Ljava/lang/String;

    .line 20
    .line 21
    const-wide/16 p1, -0x1

    .line 22
    .line 23
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentPlaceholderAppearTime:J

    .line 24
    .line 25
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentMotionActivationTime:J

    .line 26
    .line 27
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentRequestTime:J

    .line 28
    .line 29
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentEndTime:J

    .line 30
    .line 31
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentInterruptTime:J

    .line 32
    .line 33
    return-void
.end method

.method private final getDate(J)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance p0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    const-string v0, "MMM dd HH:mm:ss.SSS"

    .line 4
    .line 5
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p0, v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Ljava/util/Date;

    .line 13
    .line 14
    invoke-direct {v0, p1, p2}, Ljava/util/Date;-><init>(J)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string p1, "format(...)"

    .line 22
    .line 23
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-object p0
.end method

.method private final logEventData(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final collectData()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentId:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, ": "

    .line 4
    .line 5
    const-string v2, "eventData"

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->COMPONENT_ID:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v4, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentId:Ljava/lang/String;

    .line 24
    .line 25
    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentId:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v3, v1, v0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->COMPONENT_TYPE:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v4, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentType:Ljava/lang/String;

    .line 45
    .line 46
    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentType:Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {v3, v1, v0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-wide v3, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentAppearTime:J

    .line 59
    .line 60
    const-wide/16 v5, -0x1

    .line 61
    .line 62
    cmp-long v0, v3, v5

    .line 63
    .line 64
    if-eqz v0, :cond_2

    .line 65
    .line 66
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 67
    .line 68
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->COMPONENT_APPEAR_TIME:Ljava/lang/String;

    .line 72
    .line 73
    iget-wide v7, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentAppearTime:J

    .line 74
    .line 75
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    iget-wide v7, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentAppearTime:J

    .line 83
    .line 84
    invoke-direct {p0, v7, v8}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->getDate(J)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-static {v3, v1, v0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    :cond_2
    iget-wide v3, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentPlaceholderAppearTime:J

    .line 96
    .line 97
    cmp-long v0, v3, v5

    .line 98
    .line 99
    if-eqz v0, :cond_3

    .line 100
    .line 101
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 102
    .line 103
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->COMPONENT_PLACEHOLDER_APPEAR_TIME:Ljava/lang/String;

    .line 107
    .line 108
    iget-wide v7, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentPlaceholderAppearTime:J

    .line 109
    .line 110
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    iget-wide v7, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentPlaceholderAppearTime:J

    .line 118
    .line 119
    invoke-direct {p0, v7, v8}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->getDate(J)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-static {v3, v1, v0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    :cond_3
    iget-wide v3, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentRequestTime:J

    .line 131
    .line 132
    cmp-long v0, v3, v5

    .line 133
    .line 134
    if-eqz v0, :cond_4

    .line 135
    .line 136
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 137
    .line 138
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->COMPONENT_REQUEST_TIME:Ljava/lang/String;

    .line 142
    .line 143
    iget-wide v7, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentRequestTime:J

    .line 144
    .line 145
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    iget-wide v7, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentRequestTime:J

    .line 153
    .line 154
    invoke-direct {p0, v7, v8}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->getDate(J)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-static {v3, v1, v0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    :cond_4
    iget-wide v3, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentEndTime:J

    .line 166
    .line 167
    cmp-long v0, v3, v5

    .line 168
    .line 169
    if-eqz v0, :cond_5

    .line 170
    .line 171
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 172
    .line 173
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->COMPONENT_END_TIME:Ljava/lang/String;

    .line 177
    .line 178
    iget-wide v7, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentEndTime:J

    .line 179
    .line 180
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    iget-wide v7, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentEndTime:J

    .line 188
    .line 189
    invoke-direct {p0, v7, v8}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->getDate(J)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    invoke-static {v3, v1, v0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    :cond_5
    iget-wide v3, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentInterruptTime:J

    .line 201
    .line 202
    cmp-long v0, v3, v5

    .line 203
    .line 204
    if-eqz v0, :cond_6

    .line 205
    .line 206
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 207
    .line 208
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->COMPONENT_INTERRUPT_TIME:Ljava/lang/String;

    .line 212
    .line 213
    iget-wide v7, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentInterruptTime:J

    .line 214
    .line 215
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    iget-wide v7, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentInterruptTime:J

    .line 223
    .line 224
    invoke-direct {p0, v7, v8}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->getDate(J)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-static {v3, v1, v0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    :cond_6
    iget-wide v3, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentMotionActivationTime:J

    .line 236
    .line 237
    cmp-long v0, v3, v5

    .line 238
    .line 239
    if-eqz v0, :cond_7

    .line 240
    .line 241
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 242
    .line 243
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->COMPONENT_MOTION_ACTIVATION_TIME:Ljava/lang/String;

    .line 247
    .line 248
    iget-wide v3, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentMotionActivationTime:J

    .line 249
    .line 250
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    iget-wide v3, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentMotionActivationTime:J

    .line 258
    .line 259
    invoke-direct {p0, v3, v4}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->getDate(J)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-static {v2, v1, v0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    :cond_7
    return-void
.end method

.method public final getComponentAppearTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentAppearTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getComponentEndTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentEndTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getComponentId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getComponentInterruptTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentInterruptTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getComponentMotionActivationTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentMotionActivationTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getComponentPlaceholderAppearTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentPlaceholderAppearTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getComponentRequestTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentRequestTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getComponentType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setComponentAppearTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentAppearTime:J

    .line 2
    .line 3
    return-void
.end method

.method public final setComponentEndTime(J)V
    .locals 2

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentEndTime:J

    .line 2
    .line 3
    const-wide/16 v0, -0x1

    .line 4
    .line 5
    cmp-long p1, p1, v0

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->setComponentInterruptTime(J)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final setComponentId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setComponentInterruptTime(J)V
    .locals 2

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentInterruptTime:J

    .line 2
    .line 3
    const-wide/16 v0, -0x1

    .line 4
    .line 5
    cmp-long p1, p1, v0

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->setComponentEndTime(J)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final setComponentMotionActivationTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentMotionActivationTime:J

    .line 2
    .line 3
    return-void
.end method

.method public final setComponentPlaceholderAppearTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentPlaceholderAppearTime:J

    .line 2
    .line 3
    return-void
.end method

.method public final setComponentRequestTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentRequestTime:J

    .line 2
    .line 3
    return-void
.end method

.method public final setComponentType(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->componentType:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method
