.class public final Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private active_:Z

.field private bitField0_:I

.field private bitField1_:I

.field private canScrub_:I

.field private command_:I

.field private currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

.field private currentQueueEndAction_:I

.field private disabledReason_:I

.field private enabled_:Z

.field private localizedShortTitle_:Ljava/lang/Object;

.field private localizedTitle_:Ljava/lang/Object;

.field private maximumRating_:F

.field private minimumRating_:F

.field private numAvailableSkips_:I

.field private playbackSessionIdentifier_:Ljava/lang/Object;

.field private preferredInterval_:Lcom/google/protobuf/K$b;

.field private preferredPlaybackRate_:F

.field private presentationStyle_:I

.field private proactiveCommandOptionsBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private proactiveCommandOptions_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

.field private repeatMode_:I

.field private shuffleMode_:I

.field private skipFrequency_:I

.field private skipInterval_:I

.field private sleepTimerFireDate_:D

.field private sleepTimerStopMode_:I

.field private sleepTimerTime_:D

.field private supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

.field private supportedInsertionPositions_:Lcom/google/protobuf/K$g;

.field private supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

.field private supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;",
            "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private supportedPlaybackSessionIdentifiers_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;",
            ">;"
        }
    .end annotation
.end field

.field private supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

.field private supportedQueueEndActions_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private supportedRate_:Lcom/google/protobuf/K$f;

.field private tailInsertionContentItemID_:Ljava/lang/Object;

.field private upNextItemCount_:I

.field private vocalsControlActive_:Z

.field private vocalsControlContinuous_:Z

.field private vocalsControlLevel_:F

.field private vocalsControlMaxLevel_:F

.field private vocalsControlMinLevel_:F


# direct methods
.method private constructor <init>()V
    .locals 4

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->command_:I

    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$600()Lcom/google/protobuf/K$b;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 6
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 7
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedShortTitle_:Ljava/lang/Object;

    .line 8
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$900()Lcom/google/protobuf/K$f;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->repeatMode_:I

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->shuffleMode_:I

    .line 11
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$1200()Lcom/google/protobuf/K$g;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 12
    sget-object v2, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 13
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$1500()Lcom/google/protobuf/K$g;

    move-result-object v3

    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 14
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 15
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 16
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentQueueEndAction_:I

    .line 18
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    .line 19
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->disabledReason_:I

    .line 20
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 21
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerStopMode_:I

    .line 22
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 23
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 3

    .line 24
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    const/4 p1, 0x0

    .line 25
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->command_:I

    .line 26
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$600()Lcom/google/protobuf/K$b;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 27
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedShortTitle_:Ljava/lang/Object;

    .line 29
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$900()Lcom/google/protobuf/K$f;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 30
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->repeatMode_:I

    .line 31
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->shuffleMode_:I

    .line 32
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$1200()Lcom/google/protobuf/K$g;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 33
    sget-object v1, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 34
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$1500()Lcom/google/protobuf/K$g;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 35
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 36
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 37
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 38
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentQueueEndAction_:I

    .line 39
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    .line 40
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->disabledReason_:I

    .line 41
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 42
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerStopMode_:I

    .line 43
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 44
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V
    .locals 6

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->command_:I

    .line 8
    .line 9
    invoke-static {v1, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->r(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    and-int/lit8 v2, v0, 0x2

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->enabled_:Z

    .line 20
    .line 21
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->v(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Z)V

    .line 22
    .line 23
    .line 24
    or-int/lit8 v1, v1, 0x2

    .line 25
    .line 26
    :cond_1
    and-int/lit8 v2, v0, 0x4

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->active_:Z

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Z)V

    .line 33
    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x4

    .line 36
    .line 37
    :cond_2
    and-int/lit8 v2, v0, 0x10

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->x(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x8

    .line 47
    .line 48
    :cond_3
    and-int/lit8 v2, v0, 0x20

    .line 49
    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedShortTitle_:Ljava/lang/Object;

    .line 53
    .line 54
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->w(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    or-int/lit8 v1, v1, 0x10

    .line 58
    .line 59
    :cond_4
    and-int/lit8 v2, v0, 0x40

    .line 60
    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->minimumRating_:F

    .line 64
    .line 65
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->z(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;F)V

    .line 66
    .line 67
    .line 68
    or-int/lit8 v1, v1, 0x20

    .line 69
    .line 70
    :cond_5
    and-int/lit16 v2, v0, 0x80

    .line 71
    .line 72
    if-eqz v2, :cond_6

    .line 73
    .line 74
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->maximumRating_:F

    .line 75
    .line 76
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->y(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;F)V

    .line 77
    .line 78
    .line 79
    or-int/lit8 v1, v1, 0x40

    .line 80
    .line 81
    :cond_6
    and-int/lit16 v2, v0, 0x200

    .line 82
    .line 83
    if-eqz v2, :cond_7

    .line 84
    .line 85
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->repeatMode_:I

    .line 86
    .line 87
    invoke-static {v2, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->G(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 88
    .line 89
    .line 90
    or-int/lit16 v1, v1, 0x80

    .line 91
    .line 92
    :cond_7
    and-int/lit16 v2, v0, 0x400

    .line 93
    .line 94
    if-eqz v2, :cond_8

    .line 95
    .line 96
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->shuffleMode_:I

    .line 97
    .line 98
    invoke-static {v2, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->H(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 99
    .line 100
    .line 101
    or-int/lit16 v1, v1, 0x100

    .line 102
    .line 103
    :cond_8
    and-int/lit16 v2, v0, 0x800

    .line 104
    .line 105
    if-eqz v2, :cond_9

    .line 106
    .line 107
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->presentationStyle_:I

    .line 108
    .line 109
    invoke-static {v2, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->E(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 110
    .line 111
    .line 112
    or-int/lit16 v1, v1, 0x200

    .line 113
    .line 114
    :cond_9
    and-int/lit16 v2, v0, 0x1000

    .line 115
    .line 116
    if-eqz v2, :cond_a

    .line 117
    .line 118
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->skipInterval_:I

    .line 119
    .line 120
    invoke-static {v2, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->J(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 121
    .line 122
    .line 123
    or-int/lit16 v1, v1, 0x400

    .line 124
    .line 125
    :cond_a
    and-int/lit16 v2, v0, 0x2000

    .line 126
    .line 127
    if-eqz v2, :cond_b

    .line 128
    .line 129
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->numAvailableSkips_:I

    .line 130
    .line 131
    invoke-static {v2, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->A(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 132
    .line 133
    .line 134
    or-int/lit16 v1, v1, 0x800

    .line 135
    .line 136
    :cond_b
    and-int/lit16 v2, v0, 0x4000

    .line 137
    .line 138
    if-eqz v2, :cond_c

    .line 139
    .line 140
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->skipFrequency_:I

    .line 141
    .line 142
    invoke-static {v2, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->I(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 143
    .line 144
    .line 145
    or-int/lit16 v1, v1, 0x1000

    .line 146
    .line 147
    :cond_c
    const v2, 0x8000

    .line 148
    .line 149
    .line 150
    and-int v3, v0, v2

    .line 151
    .line 152
    if-eqz v3, :cond_d

    .line 153
    .line 154
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->canScrub_:I

    .line 155
    .line 156
    invoke-static {v3, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->q(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 157
    .line 158
    .line 159
    or-int/lit16 v1, v1, 0x2000

    .line 160
    .line 161
    :cond_d
    const/high16 v3, 0x80000

    .line 162
    .line 163
    and-int v4, v0, v3

    .line 164
    .line 165
    if-eqz v4, :cond_e

    .line 166
    .line 167
    iget v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->upNextItemCount_:I

    .line 168
    .line 169
    invoke-static {v4, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->V(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 170
    .line 171
    .line 172
    or-int/lit16 v1, v1, 0x4000

    .line 173
    .line 174
    :cond_e
    const/high16 v4, 0x100000

    .line 175
    .line 176
    and-int v5, v0, v4

    .line 177
    .line 178
    if-eqz v5, :cond_f

    .line 179
    .line 180
    iget v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredPlaybackRate_:F

    .line 181
    .line 182
    invoke-static {p1, v5}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->D(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;F)V

    .line 183
    .line 184
    .line 185
    or-int/2addr v1, v2

    .line 186
    :cond_f
    const/high16 v2, 0x800000

    .line 187
    .line 188
    and-int/2addr v2, v0

    .line 189
    if-eqz v2, :cond_10

    .line 190
    .line 191
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 192
    .line 193
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->B(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    const/high16 v2, 0x10000

    .line 197
    .line 198
    or-int/2addr v1, v2

    .line 199
    :cond_10
    const/high16 v2, 0x1000000

    .line 200
    .line 201
    and-int/2addr v2, v0

    .line 202
    if-eqz v2, :cond_11

    .line 203
    .line 204
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentQueueEndAction_:I

    .line 205
    .line 206
    invoke-static {v2, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->t(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 207
    .line 208
    .line 209
    const/high16 v2, 0x20000

    .line 210
    .line 211
    or-int/2addr v1, v2

    .line 212
    :cond_11
    const/high16 v2, 0x4000000

    .line 213
    .line 214
    and-int/2addr v2, v0

    .line 215
    if-eqz v2, :cond_12

    .line 216
    .line 217
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->disabledReason_:I

    .line 218
    .line 219
    invoke-static {v2, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->u(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 220
    .line 221
    .line 222
    const/high16 v2, 0x40000

    .line 223
    .line 224
    or-int/2addr v1, v2

    .line 225
    :cond_12
    const/high16 v2, 0x10000000

    .line 226
    .line 227
    and-int/2addr v2, v0

    .line 228
    if-eqz v2, :cond_14

    .line 229
    .line 230
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptionsBuilder_:Lcom/google/protobuf/C0;

    .line 231
    .line 232
    if-nez v2, :cond_13

    .line 233
    .line 234
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptions_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 235
    .line 236
    goto :goto_1

    .line 237
    :cond_13
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 242
    .line 243
    :goto_1
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->F(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V

    .line 244
    .line 245
    .line 246
    or-int/2addr v1, v3

    .line 247
    :cond_14
    const/high16 v2, 0x20000000

    .line 248
    .line 249
    and-int/2addr v2, v0

    .line 250
    if-eqz v2, :cond_15

    .line 251
    .line 252
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlActive_:Z

    .line 253
    .line 254
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->W(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Z)V

    .line 255
    .line 256
    .line 257
    or-int/2addr v1, v4

    .line 258
    :cond_15
    const/high16 v2, 0x40000000    # 2.0f

    .line 259
    .line 260
    and-int/2addr v2, v0

    .line 261
    if-eqz v2, :cond_16

    .line 262
    .line 263
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlLevel_:F

    .line 264
    .line 265
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->Y(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;F)V

    .line 266
    .line 267
    .line 268
    const/high16 v2, 0x200000

    .line 269
    .line 270
    or-int/2addr v1, v2

    .line 271
    :cond_16
    const/high16 v2, -0x80000000

    .line 272
    .line 273
    and-int/2addr v0, v2

    .line 274
    if-eqz v0, :cond_17

    .line 275
    .line 276
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlMaxLevel_:F

    .line 277
    .line 278
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->Z(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;F)V

    .line 279
    .line 280
    .line 281
    const/high16 p0, 0x400000

    .line 282
    .line 283
    or-int/2addr v1, p0

    .line 284
    :cond_17
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)I

    .line 285
    .line 286
    .line 287
    move-result p0

    .line 288
    or-int/2addr p0, v1

    .line 289
    invoke-static {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->p(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 290
    .line 291
    .line 292
    return-void
.end method

.method private buildPartial1(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlMinLevel_:F

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->a0(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;F)V

    .line 10
    .line 11
    .line 12
    const/high16 v1, 0x800000

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    :goto_0
    and-int/lit8 v2, v0, 0x2

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlContinuous_:Z

    .line 21
    .line 22
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->X(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Z)V

    .line 23
    .line 24
    .line 25
    const/high16 v2, 0x1000000

    .line 26
    .line 27
    or-int/2addr v1, v2

    .line 28
    :cond_1
    and-int/lit8 v2, v0, 0x4

    .line 29
    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerTime_:D

    .line 33
    .line 34
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->M(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;D)V

    .line 35
    .line 36
    .line 37
    const/high16 v2, 0x2000000

    .line 38
    .line 39
    or-int/2addr v1, v2

    .line 40
    :cond_2
    and-int/lit8 v2, v0, 0x8

    .line 41
    .line 42
    if-eqz v2, :cond_3

    .line 43
    .line 44
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerStopMode_:I

    .line 45
    .line 46
    invoke-static {v2, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->L(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 47
    .line 48
    .line 49
    const/high16 v2, 0x4000000

    .line 50
    .line 51
    or-int/2addr v1, v2

    .line 52
    :cond_3
    and-int/lit8 v2, v0, 0x10

    .line 53
    .line 54
    if-eqz v2, :cond_4

    .line 55
    .line 56
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerFireDate_:D

    .line 57
    .line 58
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->K(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;D)V

    .line 59
    .line 60
    .line 61
    const/high16 v2, 0x8000000

    .line 62
    .line 63
    or-int/2addr v1, v2

    .line 64
    :cond_4
    and-int/lit8 v0, v0, 0x20

    .line 65
    .line 66
    if-eqz v0, :cond_5

    .line 67
    .line 68
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 69
    .line 70
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->U(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    const/high16 p0, 0x10000000

    .line 74
    .line 75
    or-int/2addr v1, p0

    .line 76
    :cond_5
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)I

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    or-int/2addr p0, v1

    .line 81
    invoke-static {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->p(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method private buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x8

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 9
    .line 10
    check-cast v1, Lcom/google/protobuf/d;

    .line 11
    .line 12
    iput-boolean v2, v1, Lcom/google/protobuf/d;->a:Z

    .line 13
    .line 14
    and-int/lit8 v0, v0, -0x9

    .line 15
    .line 16
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 19
    .line 20
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->C(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Lcom/google/protobuf/K$b;)V

    .line 21
    .line 22
    .line 23
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 24
    .line 25
    and-int/lit16 v1, v0, 0x100

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 30
    .line 31
    check-cast v1, Lcom/google/protobuf/d;

    .line 32
    .line 33
    iput-boolean v2, v1, Lcom/google/protobuf/d;->a:Z

    .line 34
    .line 35
    and-int/lit16 v0, v0, -0x101

    .line 36
    .line 37
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 38
    .line 39
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 40
    .line 41
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->T(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Lcom/google/protobuf/K$f;)V

    .line 42
    .line 43
    .line 44
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 45
    .line 46
    const/high16 v1, 0x10000

    .line 47
    .line 48
    and-int/2addr v1, v0

    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 52
    .line 53
    check-cast v1, Lcom/google/protobuf/d;

    .line 54
    .line 55
    iput-boolean v2, v1, Lcom/google/protobuf/d;->a:Z

    .line 56
    .line 57
    const v1, -0x10001

    .line 58
    .line 59
    .line 60
    and-int/2addr v0, v1

    .line 61
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 62
    .line 63
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 64
    .line 65
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->P(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Lcom/google/protobuf/K$g;)V

    .line 66
    .line 67
    .line 68
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 69
    .line 70
    const/high16 v1, 0x20000

    .line 71
    .line 72
    and-int/2addr v0, v1

    .line 73
    if-eqz v0, :cond_3

    .line 74
    .line 75
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 76
    .line 77
    invoke-interface {v0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 82
    .line 83
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 84
    .line 85
    const v1, -0x20001

    .line 86
    .line 87
    .line 88
    and-int/2addr v0, v1

    .line 89
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 90
    .line 91
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 92
    .line 93
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->N(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Lcom/google/protobuf/Q;)V

    .line 94
    .line 95
    .line 96
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 97
    .line 98
    const/high16 v1, 0x40000

    .line 99
    .line 100
    and-int/2addr v1, v0

    .line 101
    if-eqz v1, :cond_4

    .line 102
    .line 103
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 104
    .line 105
    check-cast v1, Lcom/google/protobuf/d;

    .line 106
    .line 107
    iput-boolean v2, v1, Lcom/google/protobuf/d;->a:Z

    .line 108
    .line 109
    const v1, -0x40001

    .line 110
    .line 111
    .line 112
    and-int/2addr v0, v1

    .line 113
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 114
    .line 115
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 116
    .line 117
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->O(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Lcom/google/protobuf/K$g;)V

    .line 118
    .line 119
    .line 120
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 121
    .line 122
    const/high16 v1, 0x200000

    .line 123
    .line 124
    and-int/2addr v0, v1

    .line 125
    if-eqz v0, :cond_5

    .line 126
    .line 127
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 128
    .line 129
    invoke-interface {v0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 134
    .line 135
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 136
    .line 137
    const v1, -0x200001

    .line 138
    .line 139
    .line 140
    and-int/2addr v0, v1

    .line 141
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 142
    .line 143
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 144
    .line 145
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->R(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Lcom/google/protobuf/Q;)V

    .line 146
    .line 147
    .line 148
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 149
    .line 150
    const/high16 v1, 0x400000

    .line 151
    .line 152
    and-int/2addr v0, v1

    .line 153
    if-eqz v0, :cond_6

    .line 154
    .line 155
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 156
    .line 157
    invoke-interface {v0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 162
    .line 163
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 164
    .line 165
    const v1, -0x400001

    .line 166
    .line 167
    .line 168
    and-int/2addr v0, v1

    .line 169
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 170
    .line 171
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 172
    .line 173
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->s(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Lcom/google/protobuf/Q;)V

    .line 174
    .line 175
    .line 176
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 177
    .line 178
    const/high16 v1, 0x2000000

    .line 179
    .line 180
    and-int/2addr v0, v1

    .line 181
    if-eqz v0, :cond_7

    .line 182
    .line 183
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    .line 184
    .line 185
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    .line 190
    .line 191
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 192
    .line 193
    const v1, -0x2000001

    .line 194
    .line 195
    .line 196
    and-int/2addr v0, v1

    .line 197
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 198
    .line 199
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    .line 200
    .line 201
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->S(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Ljava/util/List;)V

    .line 202
    .line 203
    .line 204
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    .line 205
    .line 206
    if-nez v0, :cond_9

    .line 207
    .line 208
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 209
    .line 210
    const/high16 v1, 0x8000000

    .line 211
    .line 212
    and-int/2addr v0, v1

    .line 213
    if-eqz v0, :cond_8

    .line 214
    .line 215
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 216
    .line 217
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 222
    .line 223
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 224
    .line 225
    const v1, -0x8000001

    .line 226
    .line 227
    .line 228
    and-int/2addr v0, v1

    .line 229
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 230
    .line 231
    :cond_8
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 232
    .line 233
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->Q(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Ljava/util/List;)V

    .line 234
    .line 235
    .line 236
    return-void

    .line 237
    :cond_9
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->Q(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Ljava/util/List;)V

    .line 242
    .line 243
    .line 244
    return-void
.end method

.method private ensureCurrentPlaybackSessionTypesIsMutable()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x400000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lcom/google/protobuf/P;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Lcom/google/protobuf/P;-><init>(Lcom/google/protobuf/Q;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 16
    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensurePreferredIntervalIsMutable()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x8

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$700(Lcom/google/protobuf/K$b;)Lcom/google/protobuf/K$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 14
    .line 15
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    or-int/lit8 v0, v0, 0x8

    .line 18
    .line 19
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method private ensureSupportedCustomQueueIdentifierIsMutable()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x20000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lcom/google/protobuf/P;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Lcom/google/protobuf/P;-><init>(Lcom/google/protobuf/Q;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 16
    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensureSupportedInsertionPositionsIsMutable()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x40000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$1600(Lcom/google/protobuf/K$g;)Lcom/google/protobuf/K$g;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 17
    .line 18
    or-int/2addr v0, v1

    .line 19
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method private ensureSupportedPlaybackQueueTypesIsMutable()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x10000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$1300(Lcom/google/protobuf/K$g;)Lcom/google/protobuf/K$g;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 17
    .line 18
    or-int/2addr v0, v1

    .line 19
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method private ensureSupportedPlaybackSessionIdentifiersIsMutable()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x8000000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 16
    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensureSupportedPlaybackSessionTypesIsMutable()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x200000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lcom/google/protobuf/P;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Lcom/google/protobuf/P;-><init>(Lcom/google/protobuf/Q;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 16
    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensureSupportedQueueEndActionsIsMutable()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x2000000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    .line 16
    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensureSupportedRateIsMutable()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x100

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$1000(Lcom/google/protobuf/K$f;)Lcom/google/protobuf/K$f;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 14
    .line 15
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    or-int/lit16 v0, v0, 0x100

    .line 18
    .line 19
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRCommandInfoProto;->internal_static_CommandInfoProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method private getProactiveCommandOptionsFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptionsBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getProactiveCommandOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-direct {v0, v1, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptionsBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptions_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptionsBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getSupportedPlaybackSessionIdentifiersFieldBuilder()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;",
            "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    const/high16 v3, 0x8000000

    .line 12
    .line 13
    and-int/2addr v2, v3

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v2, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 34
    .line 35
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    .line 36
    .line 37
    return-object p0
.end method

.method private maybeForceBuilderInitialization()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$000()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSupportedPlaybackSessionIdentifiersFieldBuilder()Lcom/google/protobuf/z0;

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getProactiveCommandOptionsFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method


# virtual methods
.method public addAllCurrentPlaybackSessionTypes(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureCurrentPlaybackSessionTypesIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public addAllPreferredInterval(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Ljava/lang/Double;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensurePreferredIntervalIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public addAllSupportedCustomQueueIdentifier(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedCustomQueueIdentifierIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public addAllSupportedInsertionPositions(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Ljava/lang/Integer;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedInsertionPositionsIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public addAllSupportedPlaybackQueueTypes(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Ljava/lang/Integer;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackQueueTypesIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public addAllSupportedPlaybackSessionIdentifiers(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackSessionIdentifiersIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 9
    .line 10
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public addAllSupportedPlaybackSessionTypes(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackSessionTypesIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public addAllSupportedQueueEndActions(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedQueueEndActionsIsMutable()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->getNumber()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 35
    .line 36
    .line 37
    return-object p0
.end method

.method public addAllSupportedRate(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Ljava/lang/Float;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedRateIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public addCurrentPlaybackSessionTypes(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureCurrentPlaybackSessionTypesIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public addCurrentPlaybackSessionTypesBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureCurrentPlaybackSessionTypesIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public addPreferredInterval(D)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensurePreferredIntervalIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 5
    .line 6
    check-cast v0, Lcom/google/protobuf/r;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/r;->e(D)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public addSupportedCustomQueueIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedCustomQueueIdentifierIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public addSupportedCustomQueueIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedCustomQueueIdentifierIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public addSupportedInsertionPositions(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedInsertionPositionsIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 5
    .line 6
    check-cast v0, Lcom/google/protobuf/J;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/google/protobuf/J;->e(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public addSupportedPlaybackQueueTypes(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackQueueTypesIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 5
    .line 6
    check-cast v0, Lcom/google/protobuf/J;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/google/protobuf/J;->e(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public addSupportedPlaybackSessionIdentifiers(ILcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackSessionIdentifiersIsMutable()V

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addSupportedPlaybackSessionIdentifiers(ILcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackSessionIdentifiersIsMutable()V

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addSupportedPlaybackSessionIdentifiers(Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackSessionIdentifiersIsMutable()V

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addSupportedPlaybackSessionIdentifiers(Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackSessionIdentifiersIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addSupportedPlaybackSessionIdentifiersBuilder()Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSupportedPlaybackSessionIdentifiersFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 2
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/protobuf/z0;->d(Lcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    return-object p0
.end method

.method public addSupportedPlaybackSessionIdentifiersBuilder(I)Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;
    .locals 1

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSupportedPlaybackSessionIdentifiersFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;

    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/z0;->c(ILcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    return-object p0
.end method

.method public addSupportedPlaybackSessionTypes(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackSessionTypesIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public addSupportedPlaybackSessionTypesBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackSessionTypesIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public addSupportedQueueEndActions(Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedQueueEndActionsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->getNumber()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public addSupportedRate(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedRateIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 5
    .line 6
    check-cast v0, Lcom/google/protobuf/F;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/google/protobuf/F;->e(F)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    .line 5
    :cond_0
    invoke-static {p0}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    move-result-object p0

    throw p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;)V

    .line 4
    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 6
    :cond_0
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    if-eqz v1, :cond_1

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->buildPartial1(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V

    .line 7
    :cond_1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 6

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->command_:I

    .line 9
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->enabled_:Z

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->active_:Z

    .line 11
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$100()Lcom/google/protobuf/K$b;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 12
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 13
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedShortTitle_:Ljava/lang/Object;

    const/4 v2, 0x0

    .line 14
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->minimumRating_:F

    .line 15
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->maximumRating_:F

    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$200()Lcom/google/protobuf/K$f;

    move-result-object v3

    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->repeatMode_:I

    .line 18
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->shuffleMode_:I

    .line 19
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->presentationStyle_:I

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->skipInterval_:I

    .line 21
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->numAvailableSkips_:I

    .line 22
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->skipFrequency_:I

    .line 23
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->canScrub_:I

    .line 24
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$300()Lcom/google/protobuf/K$g;

    move-result-object v3

    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 25
    sget-object v3, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 26
    iget v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const v5, -0x20001

    and-int/2addr v4, v5

    iput v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 27
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$400()Lcom/google/protobuf/K$g;

    move-result-object v4

    iput-object v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 28
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->upNextItemCount_:I

    .line 29
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredPlaybackRate_:F

    .line 30
    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 31
    iget v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 32
    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    const v3, -0x600001

    and-int/2addr v3, v4

    .line 33
    iput v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 34
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 35
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentQueueEndAction_:I

    .line 36
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    const v5, -0x2600001

    and-int/2addr v4, v5

    .line 37
    iput v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 38
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->disabledReason_:I

    .line 39
    iget-object v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    const/4 v5, 0x0

    if-nez v4, :cond_0

    .line 40
    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    goto :goto_0

    .line 41
    :cond_0
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 42
    invoke-virtual {v4}, Lcom/google/protobuf/z0;->h()V

    .line 43
    :goto_0
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const v4, -0x8000001

    and-int/2addr v3, v4

    iput v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 44
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptions_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 45
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptionsBuilder_:Lcom/google/protobuf/C0;

    if-eqz v3, :cond_1

    .line 46
    iput-object v5, v3, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 47
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptionsBuilder_:Lcom/google/protobuf/C0;

    .line 48
    :cond_1
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlActive_:Z

    .line 49
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlLevel_:F

    .line 50
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlMaxLevel_:F

    .line 51
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlMinLevel_:F

    .line 52
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlContinuous_:Z

    const-wide/16 v2, 0x0

    .line 53
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerTime_:D

    .line 54
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerStopMode_:I

    .line 55
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerFireDate_:D

    .line 56
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->tailInsertionContentItemID_:Ljava/lang/Object;

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearActive()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->active_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearCanScrub()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x8001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->canScrub_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearCommand()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->command_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearCurrentPlaybackSessionTypes()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const v1, -0x400001

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, v1

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearCurrentQueueEndAction()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x1000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentQueueEndAction_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearDisabledReason()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x4000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->disabledReason_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearEnabled()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->enabled_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearLocalizedShortTitle()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getLocalizedShortTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedShortTitle_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x21

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearLocalizedTitle()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getLocalizedTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x11

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearMaximumRating()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x81

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->maximumRating_:F

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearMinimumRating()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x41

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->minimumRating_:F

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearNumAvailableSkips()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x2001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->numAvailableSkips_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearPlaybackSessionIdentifier()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPlaybackSessionIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x800001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearPreferredInterval()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$800()Lcom/google/protobuf/K$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    and-int/lit8 v0, v0, -0x9

    .line 10
    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearPreferredPlaybackRate()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x100001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredPlaybackRate_:F

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearPresentationStyle()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x801

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->presentationStyle_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearProactiveCommandOptions()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x10000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptions_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptionsBuilder_:Lcom/google/protobuf/C0;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptionsBuilder_:Lcom/google/protobuf/C0;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public clearRepeatMode()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x201

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->repeatMode_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearShuffleMode()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x401

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->shuffleMode_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearSkipFrequency()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x4001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->skipFrequency_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearSkipInterval()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x1001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->skipInterval_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearSleepTimerFireDate()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerFireDate_:D

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearSleepTimerStopMode()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerStopMode_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearSleepTimerTime()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerTime_:D

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearSupportedCustomQueueIdentifier()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const v1, -0x20001

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, v1

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearSupportedInsertionPositions()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$1700()Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const v1, -0x40001

    .line 10
    .line 11
    .line 12
    and-int/2addr v0, v1

    .line 13
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public clearSupportedPlaybackQueueTypes()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$1400()Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const v1, -0x10001

    .line 10
    .line 11
    .line 12
    and-int/2addr v0, v1

    .line 13
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public clearSupportedPlaybackSessionIdentifiers()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    const v1, -0x8000001

    .line 12
    .line 13
    .line 14
    and-int/2addr v0, v1

    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method public clearSupportedPlaybackSessionTypes()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const v1, -0x200001

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, v1

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearSupportedQueueEndActions()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const v1, -0x2000001

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, v1

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearSupportedRate()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$1100()Lcom/google/protobuf/K$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    and-int/lit16 v0, v0, -0x101

    .line 10
    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearTailInsertionContentItemID()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getTailInsertionContentItemID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x21

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearUpNextItemCount()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x80001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->upNextItemCount_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearVocalsControlActive()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x20000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlActive_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearVocalsControlContinuous()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlContinuous_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearVocalsControlLevel()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x40000001    # -1.9999999f

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlLevel_:F

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearVocalsControlMaxLevel()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, 0x7fffffff

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlMaxLevel_:F

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearVocalsControlMinLevel()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlMinLevel_:F

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getActive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->active_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getCanScrub()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->canScrub_:I

    .line 2
    .line 3
    return p0
.end method

.method public getCommand()Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->command_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getCurrentPlaybackSessionTypes(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public getCurrentPlaybackSessionTypesBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/google/protobuf/Q;->t(I)Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getCurrentPlaybackSessionTypesCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getCurrentPlaybackSessionTypesList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    invoke-interface {p0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getCurrentPlaybackSessionTypesList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getCurrentPlaybackSessionTypesList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getCurrentQueueEndAction()Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentQueueEndAction_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->Clear:Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRCommandInfoProto;->internal_static_CommandInfoProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDisabledReason()Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->disabledReason_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;->Unknown:Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->enabled_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getLocalizedShortTitle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedShortTitle_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedShortTitle_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getLocalizedShortTitleBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedShortTitle_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedShortTitle_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getLocalizedTitle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getLocalizedTitleBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getMaximumRating()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->maximumRating_:F

    .line 2
    .line 3
    return p0
.end method

.method public getMinimumRating()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->minimumRating_:F

    .line 2
    .line 3
    return p0
.end method

.method public getNumAvailableSkips()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->numAvailableSkips_:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackSessionIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getPlaybackSessionIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getPreferredInterval(I)D
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 2
    .line 3
    check-cast p0, Lcom/google/protobuf/r;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/google/protobuf/r;->f(I)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/google/protobuf/r;->b:[D

    .line 9
    .line 10
    aget-wide p0, p0, p1

    .line 11
    .line 12
    return-wide p0
.end method

.method public getPreferredIntervalCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getPreferredIntervalList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x8

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 8
    .line 9
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 15
    .line 16
    return-object p0
.end method

.method public getPreferredPlaybackRate()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredPlaybackRate_:F

    .line 2
    .line 3
    return p0
.end method

.method public getPresentationStyle()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->presentationStyle_:I

    .line 2
    .line 3
    return p0
.end method

.method public getProactiveCommandOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptionsBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptions_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0

    .line 14
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getProactiveCommandOptionsBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x10000000

    .line 4
    .line 5
    or-int/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getProactiveCommandOptionsFieldBuilder()Lcom/google/protobuf/C0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 20
    .line 21
    return-object p0
.end method

.method public getProactiveCommandOptionsOrBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptionsBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->f()Lcom/google/protobuf/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptions_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getRepeatMode()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->repeatMode_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;->RepeatModeProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getShuffleMode()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->shuffleMode_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;->ShuffleModeProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getSkipFrequency()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->skipFrequency_:I

    .line 2
    .line 3
    return p0
.end method

.method public getSkipInterval()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->skipInterval_:I

    .line 2
    .line 3
    return p0
.end method

.method public getSleepTimerFireDate()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerFireDate_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSleepTimerStopMode()Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerStopMode_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;->SleepTimerStopModeProtobuf_Off:Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getSleepTimerTime()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerTime_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSupportedCustomQueueIdentifier(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public getSupportedCustomQueueIdentifierBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/google/protobuf/Q;->t(I)Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getSupportedCustomQueueIdentifierCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getSupportedCustomQueueIdentifierList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    invoke-interface {p0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getSupportedCustomQueueIdentifierList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSupportedCustomQueueIdentifierList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getSupportedInsertionPositions(I)I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    check-cast p0, Lcom/google/protobuf/J;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/google/protobuf/J;->g(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public getSupportedInsertionPositionsCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getSupportedInsertionPositionsList()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x40000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 9
    .line 10
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 16
    .line 17
    return-object p0
.end method

.method public getSupportedPlaybackQueueTypes(I)I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    check-cast p0, Lcom/google/protobuf/J;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/google/protobuf/J;->g(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public getSupportedPlaybackQueueTypesCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getSupportedPlaybackQueueTypesList()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x10000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 9
    .line 10
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 16
    .line 17
    return-object p0
.end method

.method public getSupportedPlaybackSessionIdentifiers(I)Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    invoke-virtual {v0, p1, p0}, Lcom/google/protobuf/z0;->m(IZ)Lcom/google/protobuf/a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;

    .line 20
    .line 21
    return-object p0
.end method

.method public getSupportedPlaybackSessionIdentifiersBuilder(I)Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSupportedPlaybackSessionIdentifiersFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/protobuf/z0;->k(I)Lcom/google/protobuf/a$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;

    .line 10
    .line 11
    return-object p0
.end method

.method public getSupportedPlaybackSessionIdentifiersBuilderList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSupportedPlaybackSessionIdentifiersFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/z0;->l()Lcom/google/protobuf/z0$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getSupportedPlaybackSessionIdentifiersCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public getSupportedPlaybackSessionIdentifiersList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 6
    .line 7
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->n()Lcom/google/protobuf/z0$b;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getSupportedPlaybackSessionIdentifiersOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoOrBuilder;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->o(I)Lcom/google/protobuf/j0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoOrBuilder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getSupportedPlaybackSessionIdentifiersOrBuilderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->p()Lcom/google/protobuf/z0$c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getSupportedPlaybackSessionTypes(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public getSupportedPlaybackSessionTypesBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/google/protobuf/Q;->t(I)Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getSupportedPlaybackSessionTypesCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getSupportedPlaybackSessionTypesList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    invoke-interface {p0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getSupportedPlaybackSessionTypesList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSupportedPlaybackSessionTypesList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getSupportedQueueEndActions(I)Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->b0()Lcom/google/protobuf/K$h$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-interface {v0, p0}, Lcom/google/protobuf/K$h$a;->convert(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 18
    .line 19
    return-object p0
.end method

.method public getSupportedQueueEndActionsCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getSupportedQueueEndActionsList()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/protobuf/K$h;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->b0()Lcom/google/protobuf/K$h$a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/K$h;-><init>(Ljava/util/List;Lcom/google/protobuf/K$h$a;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public getSupportedRate(I)F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 2
    .line 3
    check-cast p0, Lcom/google/protobuf/F;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/google/protobuf/F;->f(I)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/google/protobuf/F;->b:[F

    .line 9
    .line 10
    aget p0, p0, p1

    .line 11
    .line 12
    return p0
.end method

.method public getSupportedRateCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getSupportedRateList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x100

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 8
    .line 9
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 15
    .line 16
    return-object p0
.end method

.method public getTailInsertionContentItemID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getTailInsertionContentItemIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getUpNextItemCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->upNextItemCount_:I

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlActive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlActive_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlContinuous()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlContinuous_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlLevel()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlLevel_:F

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlMaxLevel()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlMaxLevel_:F

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlMinLevel()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlMinLevel_:F

    .line 2
    .line 3
    return p0
.end method

.method public hasActive()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x4

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasCanScrub()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v0, 0x8000

    .line 4
    .line 5
    .line 6
    and-int/2addr p0, v0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public hasCommand()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    and-int/2addr p0, v0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public hasCurrentQueueEndAction()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x1000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasDisabledReason()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x4000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasEnabled()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x2

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasLocalizedShortTitle()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x20

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasLocalizedTitle()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x10

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasMaximumRating()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x80

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasMinimumRating()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x40

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasNumAvailableSkips()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x2000

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasPlaybackSessionIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x800000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasPreferredPlaybackRate()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x100000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasPresentationStyle()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x800

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasProactiveCommandOptions()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x10000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasRepeatMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x200

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasShuffleMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x400

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasSkipFrequency()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x4000

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasSkipInterval()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x1000

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasSleepTimerFireDate()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x10

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasSleepTimerStopMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x8

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasSleepTimerTime()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x4

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasTailInsertionContentItemID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x20

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasUpNextItemCount()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x80000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasVocalsControlActive()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x20000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasVocalsControlContinuous()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x2

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasVocalsControlLevel()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x40000000    # 2.0f

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasVocalsControlMaxLevel()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, -0x80000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasVocalsControlMinLevel()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    and-int/2addr p0, v0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRCommandInfoProto;->internal_static_CommandInfoProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->hasProactiveCommandOptions()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getProactiveCommandOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->isInitialized()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x1

    .line 20
    return p0
.end method

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 3

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasCommand()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getCommand()Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setCommand(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 13
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasEnabled()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getEnabled()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setEnabled(Z)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 15
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasActive()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getActive()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setActive(Z)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 17
    :cond_3
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/K$b;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 19
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/K$b;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 20
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x9

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 21
    :cond_4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensurePreferredIntervalIsMutable()V

    .line 22
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/K$b;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 23
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 24
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasLocalizedTitle()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 25
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 26
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 27
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 28
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasLocalizedShortTitle()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 29
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedShortTitle_:Ljava/lang/Object;

    .line 30
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 31
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 32
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasMinimumRating()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getMinimumRating()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setMinimumRating(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 34
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasMaximumRating()Z

    move-result v0

    if-eqz v0, :cond_9

    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getMaximumRating()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setMaximumRating(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 36
    :cond_9
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/K$f;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_b

    .line 37
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 38
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/K$f;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 39
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    and-int/lit16 v0, v0, -0x101

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto :goto_1

    .line 40
    :cond_a
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedRateIsMutable()V

    .line 41
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/K$f;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 42
    :goto_1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 43
    :cond_b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasRepeatMode()Z

    move-result v0

    if-eqz v0, :cond_c

    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getRepeatMode()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setRepeatMode(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 45
    :cond_c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasShuffleMode()Z

    move-result v0

    if-eqz v0, :cond_d

    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getShuffleMode()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setShuffleMode(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 47
    :cond_d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasPresentationStyle()Z

    move-result v0

    if-eqz v0, :cond_e

    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPresentationStyle()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setPresentationStyle(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 49
    :cond_e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSkipInterval()Z

    move-result v0

    if-eqz v0, :cond_f

    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSkipInterval()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSkipInterval(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 51
    :cond_f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasNumAvailableSkips()Z

    move-result v0

    if-eqz v0, :cond_10

    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getNumAvailableSkips()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setNumAvailableSkips(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 53
    :cond_10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSkipFrequency()Z

    move-result v0

    if-eqz v0, :cond_11

    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSkipFrequency()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSkipFrequency(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 55
    :cond_11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasCanScrub()Z

    move-result v0

    if-eqz v0, :cond_12

    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getCanScrub()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setCanScrub(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 57
    :cond_12
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/K$g;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_14

    .line 58
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_13

    .line 59
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/K$g;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 60
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const v1, -0x10001

    and-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto :goto_2

    .line 61
    :cond_13
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackQueueTypesIsMutable()V

    .line 62
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/K$g;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 63
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 64
    :cond_14
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_16

    .line 65
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_15

    .line 66
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 67
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const v1, -0x20001

    and-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto :goto_3

    .line 68
    :cond_15
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedCustomQueueIdentifierIsMutable()V

    .line 69
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 70
    :goto_3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 71
    :cond_16
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/K$g;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_18

    .line 72
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_17

    .line 73
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/K$g;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 74
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const v1, -0x40001

    and-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto :goto_4

    .line 75
    :cond_17
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedInsertionPositionsIsMutable()V

    .line 76
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/K$g;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 77
    :goto_4
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 78
    :cond_18
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasUpNextItemCount()Z

    move-result v0

    if-eqz v0, :cond_19

    .line 79
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getUpNextItemCount()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setUpNextItemCount(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 80
    :cond_19
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasPreferredPlaybackRate()Z

    move-result v0

    if-eqz v0, :cond_1a

    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPreferredPlaybackRate()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setPreferredPlaybackRate(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 82
    :cond_1a
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1c

    .line 83
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1b

    .line 84
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 85
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const v1, -0x200001

    and-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto :goto_5

    .line 86
    :cond_1b
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackSessionTypesIsMutable()V

    .line 87
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 88
    :goto_5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 89
    :cond_1c
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1e

    .line 90
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1d

    .line 91
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 92
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const v1, -0x400001

    and-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto :goto_6

    .line 93
    :cond_1d
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureCurrentPlaybackSessionTypesIsMutable()V

    .line 94
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 95
    :goto_6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 96
    :cond_1e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasPlaybackSessionIdentifier()Z

    move-result v0

    if-eqz v0, :cond_1f

    .line 97
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 98
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const/high16 v1, 0x800000

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 99
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 100
    :cond_1f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasCurrentQueueEndAction()Z

    move-result v0

    if-eqz v0, :cond_20

    .line 101
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getCurrentQueueEndAction()Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setCurrentQueueEndAction(Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 102
    :cond_20
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_22

    .line 103
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_21

    .line 104
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    .line 105
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const v1, -0x2000001

    and-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto :goto_7

    .line 106
    :cond_21
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedQueueEndActionsIsMutable()V

    .line 107
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 108
    :goto_7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 109
    :cond_22
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasDisabledReason()Z

    move-result v0

    if-eqz v0, :cond_23

    .line 110
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getDisabledReason()Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setDisabledReason(Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 111
    :cond_23
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    const v1, -0x8000001

    if-nez v0, :cond_25

    .line 112
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_28

    .line 113
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_24

    .line 114
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 115
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    and-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto :goto_8

    .line 116
    :cond_24
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackSessionIdentifiersIsMutable()V

    .line 117
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 118
    :goto_8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_9

    .line 119
    :cond_25
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_28

    .line 120
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    .line 121
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 122
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_27

    .line 123
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    const/4 v2, 0x0

    .line 124
    iput-object v2, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 125
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    .line 126
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 127
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    and-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 128
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->access$500()Z

    move-result v0

    if-eqz v0, :cond_26

    .line 129
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getSupportedPlaybackSessionIdentifiersFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object v2

    :cond_26
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    goto :goto_9

    .line 130
    :cond_27
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 131
    :cond_28
    :goto_9
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasProactiveCommandOptions()Z

    move-result v0

    if-eqz v0, :cond_29

    .line 132
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getProactiveCommandOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->mergeProactiveCommandOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 133
    :cond_29
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlActive()Z

    move-result v0

    if-eqz v0, :cond_2a

    .line 134
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlActive()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setVocalsControlActive(Z)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 135
    :cond_2a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlLevel()Z

    move-result v0

    if-eqz v0, :cond_2b

    .line 136
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlLevel()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setVocalsControlLevel(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 137
    :cond_2b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlMaxLevel()Z

    move-result v0

    if-eqz v0, :cond_2c

    .line 138
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlMaxLevel()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setVocalsControlMaxLevel(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 139
    :cond_2c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlMinLevel()Z

    move-result v0

    if-eqz v0, :cond_2d

    .line 140
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlMinLevel()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setVocalsControlMinLevel(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 141
    :cond_2d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlContinuous()Z

    move-result v0

    if-eqz v0, :cond_2e

    .line 142
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlContinuous()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setVocalsControlContinuous(Z)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 143
    :cond_2e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSleepTimerTime()Z

    move-result v0

    if-eqz v0, :cond_2f

    .line 144
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSleepTimerTime()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSleepTimerTime(D)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 145
    :cond_2f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSleepTimerStopMode()Z

    move-result v0

    if-eqz v0, :cond_30

    .line 146
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSleepTimerStopMode()Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSleepTimerStopMode(Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 147
    :cond_30
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSleepTimerFireDate()Z

    move-result v0

    if-eqz v0, :cond_31

    .line 148
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSleepTimerFireDate()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setSleepTimerFireDate(D)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 149
    :cond_31
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasTailInsertionContentItemID()Z

    move-result v0

    if-eqz v0, :cond_32

    .line 150
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->n(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 151
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 152
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 153
    :cond_32
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    .line 154
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 155
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_f

    .line 156
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/16 v2, 0x1b

    const/4 v3, 0x1

    sparse-switch v1, :sswitch_data_0

    .line 157
    invoke-super {p0, p1, p2, v1}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    move-result v1

    if-nez v1, :cond_0

    :sswitch_0
    move v0, v3

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_7

    :catch_0
    move-exception p1

    goto/16 :goto_6

    .line 158
    :sswitch_1
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 159
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    or-int/lit8 v1, v1, 0x20

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    goto :goto_0

    .line 160
    :sswitch_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->n()D

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerFireDate_:D

    .line 161
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    or-int/lit8 v1, v1, 0x10

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    goto :goto_0

    .line 162
    :sswitch_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 163
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;

    move-result-object v2

    if-nez v2, :cond_1

    const/16 v2, 0x26

    .line 164
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto :goto_0

    .line 165
    :cond_1
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerStopMode_:I

    .line 166
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    or-int/lit8 v1, v1, 0x8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    goto :goto_0

    .line 167
    :sswitch_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->n()D

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerTime_:D

    .line 168
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    goto :goto_0

    .line 169
    :sswitch_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlContinuous_:Z

    .line 170
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    goto :goto_0

    .line 171
    :sswitch_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->r()F

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlMinLevel_:F

    .line 172
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    or-int/2addr v1, v3

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    goto :goto_0

    .line 173
    :sswitch_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->r()F

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlMaxLevel_:F

    .line 174
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const/high16 v2, -0x80000000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 175
    :sswitch_8
    invoke-virtual {p1}, Lcom/google/protobuf/i;->r()F

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlLevel_:F

    .line 176
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x40000000    # 2.0f

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 177
    :sswitch_9
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlActive_:Z

    .line 178
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x20000000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 179
    :sswitch_a
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getProactiveCommandOptionsFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 180
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 181
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x10000000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 182
    :sswitch_b
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;->PARSER:Lcom/google/protobuf/s0;

    .line 183
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;

    .line 184
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    if-nez v2, :cond_2

    .line 185
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackSessionIdentifiersIsMutable()V

    .line 186
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 187
    :cond_2
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    goto/16 :goto_0

    .line 188
    :sswitch_c
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 189
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;

    move-result-object v2

    if-nez v2, :cond_3

    const/16 v2, 0x1c

    .line 190
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 191
    :cond_3
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->disabledReason_:I

    .line 192
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x4000000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 193
    :sswitch_d
    invoke-virtual {p1}, Lcom/google/protobuf/i;->x()I

    move-result v1

    .line 194
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->k(I)I

    move-result v1

    .line 195
    :goto_1
    invoke-virtual {p1}, Lcom/google/protobuf/i;->e()I

    move-result v3

    if-lez v3, :cond_5

    .line 196
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v3

    .line 197
    invoke-static {v3}, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    move-result-object v4

    if-nez v4, :cond_4

    .line 198
    invoke-virtual {p0, v2, v3}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto :goto_1

    .line 199
    :cond_4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedQueueEndActionsIsMutable()V

    .line 200
    iget-object v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 201
    :cond_5
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->j(I)V

    goto/16 :goto_0

    .line 202
    :sswitch_e
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 203
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    move-result-object v3

    if-nez v3, :cond_6

    .line 204
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 205
    :cond_6
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedQueueEndActionsIsMutable()V

    .line 206
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 207
    :sswitch_f
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 208
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    move-result-object v2

    if-nez v2, :cond_7

    const/16 v2, 0x1a

    .line 209
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 210
    :cond_7
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentQueueEndAction_:I

    .line 211
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x1000000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 212
    :sswitch_10
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 213
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x800000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 214
    :sswitch_11
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    .line 215
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureCurrentPlaybackSessionTypesIsMutable()V

    .line 216
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    goto/16 :goto_0

    .line 217
    :sswitch_12
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    .line 218
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackSessionTypesIsMutable()V

    .line 219
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    goto/16 :goto_0

    .line 220
    :sswitch_13
    invoke-virtual {p1}, Lcom/google/protobuf/i;->r()F

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredPlaybackRate_:F

    .line 221
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x100000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 222
    :sswitch_14
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->upNextItemCount_:I

    .line 223
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x80000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 224
    :sswitch_15
    invoke-virtual {p1}, Lcom/google/protobuf/i;->x()I

    move-result v1

    .line 225
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->k(I)I

    move-result v1

    .line 226
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedInsertionPositionsIsMutable()V

    .line 227
    :goto_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->e()I

    move-result v2

    if-lez v2, :cond_8

    .line 228
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v3

    check-cast v2, Lcom/google/protobuf/J;

    invoke-virtual {v2, v3}, Lcom/google/protobuf/J;->e(I)V

    goto :goto_2

    .line 229
    :cond_8
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->j(I)V

    goto/16 :goto_0

    .line 230
    :sswitch_16
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    .line 231
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedInsertionPositionsIsMutable()V

    .line 232
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    check-cast v2, Lcom/google/protobuf/J;

    invoke-virtual {v2, v1}, Lcom/google/protobuf/J;->e(I)V

    goto/16 :goto_0

    .line 233
    :sswitch_17
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    .line 234
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedCustomQueueIdentifierIsMutable()V

    .line 235
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    goto/16 :goto_0

    .line 236
    :sswitch_18
    invoke-virtual {p1}, Lcom/google/protobuf/i;->x()I

    move-result v1

    .line 237
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->k(I)I

    move-result v1

    .line 238
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackQueueTypesIsMutable()V

    .line 239
    :goto_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->e()I

    move-result v2

    if-lez v2, :cond_9

    .line 240
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v3

    check-cast v2, Lcom/google/protobuf/J;

    invoke-virtual {v2, v3}, Lcom/google/protobuf/J;->e(I)V

    goto :goto_3

    .line 241
    :cond_9
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->j(I)V

    goto/16 :goto_0

    .line 242
    :sswitch_19
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    .line 243
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackQueueTypesIsMutable()V

    .line 244
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    check-cast v2, Lcom/google/protobuf/J;

    invoke-virtual {v2, v1}, Lcom/google/protobuf/J;->e(I)V

    goto/16 :goto_0

    .line 245
    :sswitch_1a
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->canScrub_:I

    .line 246
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const v2, 0x8000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 247
    :sswitch_1b
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->skipFrequency_:I

    .line 248
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x4000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 249
    :sswitch_1c
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->numAvailableSkips_:I

    .line 250
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x2000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 251
    :sswitch_1d
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->skipInterval_:I

    .line 252
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x1000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 253
    :sswitch_1e
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->presentationStyle_:I

    .line 254
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x800

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 255
    :sswitch_1f
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 256
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    move-result-object v2

    if-nez v2, :cond_a

    const/16 v2, 0xb

    .line 257
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 258
    :cond_a
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->shuffleMode_:I

    .line 259
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x400

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 260
    :sswitch_20
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 261
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    move-result-object v2

    if-nez v2, :cond_b

    const/16 v2, 0xa

    .line 262
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 263
    :cond_b
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->repeatMode_:I

    .line 264
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x200

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 265
    :sswitch_21
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedShortTitle_:Ljava/lang/Object;

    .line 266
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x20

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 267
    :sswitch_22
    invoke-virtual {p1}, Lcom/google/protobuf/i;->r()F

    move-result v1

    .line 268
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedRateIsMutable()V

    .line 269
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    check-cast v2, Lcom/google/protobuf/F;

    invoke-virtual {v2, v1}, Lcom/google/protobuf/F;->e(F)V

    goto/16 :goto_0

    .line 270
    :sswitch_23
    invoke-virtual {p1}, Lcom/google/protobuf/i;->x()I

    move-result v1

    .line 271
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->k(I)I

    move-result v1

    .line 272
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedRateIsMutable()V

    .line 273
    :goto_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->e()I

    move-result v2

    if-lez v2, :cond_c

    .line 274
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    invoke-virtual {p1}, Lcom/google/protobuf/i;->r()F

    move-result v3

    check-cast v2, Lcom/google/protobuf/F;

    invoke-virtual {v2, v3}, Lcom/google/protobuf/F;->e(F)V

    goto :goto_4

    .line 275
    :cond_c
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->j(I)V

    goto/16 :goto_0

    .line 276
    :sswitch_24
    invoke-virtual {p1}, Lcom/google/protobuf/i;->r()F

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->maximumRating_:F

    .line 277
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x80

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 278
    :sswitch_25
    invoke-virtual {p1}, Lcom/google/protobuf/i;->r()F

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->minimumRating_:F

    .line 279
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x40

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 280
    :sswitch_26
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 281
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x10

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 282
    :sswitch_27
    invoke-virtual {p1}, Lcom/google/protobuf/i;->x()I

    move-result v1

    .line 283
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->k(I)I

    move-result v1

    .line 284
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensurePreferredIntervalIsMutable()V

    .line 285
    :goto_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->e()I

    move-result v2

    if-lez v2, :cond_d

    .line 286
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    invoke-virtual {p1}, Lcom/google/protobuf/i;->n()D

    move-result-wide v3

    check-cast v2, Lcom/google/protobuf/r;

    invoke-virtual {v2, v3, v4}, Lcom/google/protobuf/r;->e(D)V

    goto :goto_5

    .line 287
    :cond_d
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->j(I)V

    goto/16 :goto_0

    .line 288
    :sswitch_28
    invoke-virtual {p1}, Lcom/google/protobuf/i;->n()D

    move-result-wide v1

    .line 289
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensurePreferredIntervalIsMutable()V

    .line 290
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    check-cast v3, Lcom/google/protobuf/r;

    invoke-virtual {v3, v1, v2}, Lcom/google/protobuf/r;->e(D)V

    goto/16 :goto_0

    .line 291
    :sswitch_29
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->active_:Z

    .line 292
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 293
    :sswitch_2a
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->enabled_:Z

    .line 294
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 295
    :sswitch_2b
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 296
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    move-result-object v2

    if-nez v2, :cond_e

    .line 297
    invoke-virtual {p0, v3, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 298
    :cond_e
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->command_:I

    .line 299
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v3

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 300
    :goto_6
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 301
    :goto_7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 302
    throw p1

    .line 303
    :cond_f
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0x8 -> :sswitch_2b
        0x10 -> :sswitch_2a
        0x18 -> :sswitch_29
        0x21 -> :sswitch_28
        0x22 -> :sswitch_27
        0x2a -> :sswitch_26
        0x35 -> :sswitch_25
        0x3d -> :sswitch_24
        0x42 -> :sswitch_23
        0x45 -> :sswitch_22
        0x4a -> :sswitch_21
        0x50 -> :sswitch_20
        0x58 -> :sswitch_1f
        0x60 -> :sswitch_1e
        0x68 -> :sswitch_1d
        0x70 -> :sswitch_1c
        0x78 -> :sswitch_1b
        0x80 -> :sswitch_1a
        0x88 -> :sswitch_19
        0x8a -> :sswitch_18
        0x92 -> :sswitch_17
        0x98 -> :sswitch_16
        0x9a -> :sswitch_15
        0xa8 -> :sswitch_14
        0xb5 -> :sswitch_13
        0xba -> :sswitch_12
        0xc2 -> :sswitch_11
        0xca -> :sswitch_10
        0xd0 -> :sswitch_f
        0xd8 -> :sswitch_e
        0xda -> :sswitch_d
        0xe0 -> :sswitch_c
        0xea -> :sswitch_b
        0xf2 -> :sswitch_a
        0xf8 -> :sswitch_9
        0x105 -> :sswitch_8
        0x10d -> :sswitch_7
        0x115 -> :sswitch_6
        0x118 -> :sswitch_5
        0x121 -> :sswitch_4
        0x130 -> :sswitch_3
        0x139 -> :sswitch_2
        0x142 -> :sswitch_1
    .end sparse-switch
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/a$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/b$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public mergeProactiveCommandOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptionsBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    const/high16 v1, 0x10000000

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptions_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->getProactiveCommandOptionsBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptions_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 37
    .line 38
    or-int/2addr p1, v1

    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public removeSupportedPlaybackSessionIdentifiers(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackSessionIdentifiersIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->s(I)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public setActive(Z)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->active_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setCanScrub(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->canScrub_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const v0, 0x8000

    .line 6
    .line 7
    .line 8
    or-int/2addr p1, v0

    .line 9
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public setCommand(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->command_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setCurrentPlaybackSessionTypes(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureCurrentPlaybackSessionTypesIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setCurrentQueueEndAction(Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    const/high16 v1, 0x1000000

    .line 7
    .line 8
    or-int/2addr v0, v1

    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->getNumber()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->currentQueueEndAction_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public setDisabledReason(Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    const/high16 v1, 0x4000000

    .line 7
    .line 8
    or-int/2addr v0, v1

    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;->getNumber()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->disabledReason_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public setEnabled(Z)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->enabled_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setLocalizedShortTitle(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedShortTitle_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLocalizedShortTitleBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedShortTitle_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLocalizedTitle(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x10

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLocalizedTitleBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x10

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setMaximumRating(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->maximumRating_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x80

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setMinimumRating(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->minimumRating_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x40

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setNumAvailableSkips(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->numAvailableSkips_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x2000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setPlaybackSessionIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x800000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setPlaybackSessionIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x800000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setPreferredInterval(ID)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensurePreferredIntervalIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 5
    .line 6
    check-cast v0, Lcom/google/protobuf/r;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/google/protobuf/d;->d()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/google/protobuf/r;->f(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, Lcom/google/protobuf/r;->b:[D

    .line 15
    .line 16
    aget-wide v1, v0, p1

    .line 17
    .line 18
    aput-wide p2, v0, p1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public setPreferredPlaybackRate(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->preferredPlaybackRate_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x100000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setPresentationStyle(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->presentationStyle_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x800

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setProactiveCommandOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptionsBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptions_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x10000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setProactiveCommandOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptionsBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->proactiveCommandOptions_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x10000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setRepeatMode(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit16 v0, v0, 0x200

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->repeatMode_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setShuffleMode(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit16 v0, v0, 0x400

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->shuffleMode_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setSkipFrequency(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->skipFrequency_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x4000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setSkipInterval(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->skipInterval_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x1000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setSleepTimerFireDate(D)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerFireDate_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x10

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setSleepTimerStopMode(Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x8

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerStopMode_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setSleepTimerTime(D)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->sleepTimerTime_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setSupportedCustomQueueIdentifier(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedCustomQueueIdentifierIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSupportedInsertionPositions(II)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedInsertionPositionsIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 5
    .line 6
    check-cast v0, Lcom/google/protobuf/J;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/google/protobuf/d;->d()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/google/protobuf/J;->f(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, Lcom/google/protobuf/J;->b:[I

    .line 15
    .line 16
    aget v1, v0, p1

    .line 17
    .line 18
    aput p2, v0, p1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public setSupportedPlaybackQueueTypes(II)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackQueueTypesIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 5
    .line 6
    check-cast v0, Lcom/google/protobuf/J;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/google/protobuf/d;->d()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/google/protobuf/J;->f(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, Lcom/google/protobuf/J;->b:[I

    .line 15
    .line 16
    aget v1, v0, p1

    .line 17
    .line 18
    aput p2, v0, p1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public setSupportedPlaybackSessionIdentifiers(ILcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackSessionIdentifiersIsMutable()V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setSupportedPlaybackSessionIdentifiers(ILcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiersBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackSessionIdentifiersIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setSupportedPlaybackSessionTypes(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedPlaybackSessionTypesIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSupportedQueueEndActions(ILcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedQueueEndActionsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedQueueEndActions_:Ljava/util/List;

    .line 8
    .line 9
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->getNumber()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public setSupportedRate(IF)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->ensureSupportedRateIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 5
    .line 6
    check-cast v0, Lcom/google/protobuf/F;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/google/protobuf/d;->d()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/google/protobuf/F;->f(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, Lcom/google/protobuf/F;->b:[F

    .line 15
    .line 16
    aget v1, v0, p1

    .line 17
    .line 18
    aput p2, v0, p1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public setTailInsertionContentItemID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setTailInsertionContentItemIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setUpNextItemCount(I)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->upNextItemCount_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x80000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setVocalsControlActive(Z)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlActive_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x20000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setVocalsControlContinuous(Z)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlContinuous_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setVocalsControlLevel(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlLevel_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x40000000    # 2.0f

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setVocalsControlMaxLevel(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlMaxLevel_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setVocalsControlMinLevel(F)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->vocalsControlMinLevel_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method
