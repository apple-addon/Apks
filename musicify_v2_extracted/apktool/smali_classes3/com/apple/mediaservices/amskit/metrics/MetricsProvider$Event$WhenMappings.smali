.class public final synthetic Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$WhenMappings;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "WhenMappings"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic $EnumSwitchMapping$0:[I

.field public static final synthetic $EnumSwitchMapping$1:[I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;->values()[Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v0, v0

    .line 6
    new-array v0, v0, [I

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    :try_start_0
    sget-object v2, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;->EpochMilliseconds:Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    aput v1, v0, v2
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    :catch_0
    const/4 v2, 0x2

    .line 18
    :try_start_1
    sget-object v3, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;->EpochSeconds:Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    aput v2, v0, v3
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    .line 25
    .line 26
    :catch_1
    :try_start_2
    sget-object v3, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;->ISO8601String:Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;

    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    const/4 v4, 0x3

    .line 33
    aput v4, v0, v3
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    .line 34
    .line 35
    :catch_2
    :try_start_3
    sget-object v3, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;->RFC5322String:Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;

    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    const/4 v4, 0x4

    .line 42
    aput v4, v0, v3
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    .line 43
    .line 44
    :catch_3
    :try_start_4
    sget-object v3, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;->RFC7231String:Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;

    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    const/4 v4, 0x5

    .line 51
    aput v4, v0, v3
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    .line 52
    .line 53
    :catch_4
    sput-object v0, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 54
    .line 55
    invoke-static {}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;->values()[Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    array-length v0, v0

    .line 60
    new-array v0, v0, [I

    .line 61
    .line 62
    :try_start_5
    sget-object v3, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;->DontClamp:Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;

    .line 63
    .line 64
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    aput v1, v0, v3
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    .line 69
    .line 70
    :catch_5
    :try_start_6
    sget-object v1, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;->Clamp:Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;

    .line 71
    .line 72
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    aput v2, v0, v1
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    .line 77
    .line 78
    :catch_6
    sput-object v0, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$WhenMappings;->$EnumSwitchMapping$1:[I

    .line 79
    .line 80
    return-void
.end method
