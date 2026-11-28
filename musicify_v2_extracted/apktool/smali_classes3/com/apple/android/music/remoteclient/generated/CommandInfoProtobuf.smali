.class public final Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    }
.end annotation


# static fields
.field public static final ACTIVE_FIELD_NUMBER:I = 0x3

.field public static final CANSCRUB_FIELD_NUMBER:I = 0x10

.field public static final COMMAND_FIELD_NUMBER:I = 0x1

.field public static final CURRENTPLAYBACKSESSIONTYPES_FIELD_NUMBER:I = 0x18

.field public static final CURRENTQUEUEENDACTION_FIELD_NUMBER:I = 0x1a

.field private static final DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

.field public static final DISABLEDREASON_FIELD_NUMBER:I = 0x1c

.field public static final ENABLED_FIELD_NUMBER:I = 0x2

.field public static final LOCALIZEDSHORTTITLE_FIELD_NUMBER:I = 0x9

.field public static final LOCALIZEDTITLE_FIELD_NUMBER:I = 0x5

.field public static final MAXIMUMRATING_FIELD_NUMBER:I = 0x7

.field public static final MINIMUMRATING_FIELD_NUMBER:I = 0x6

.field public static final NUMAVAILABLESKIPS_FIELD_NUMBER:I = 0xe

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PLAYBACKSESSIONIDENTIFIER_FIELD_NUMBER:I = 0x19

.field public static final PREFERREDINTERVAL_FIELD_NUMBER:I = 0x4

.field public static final PREFERREDPLAYBACKRATE_FIELD_NUMBER:I = 0x16

.field public static final PRESENTATIONSTYLE_FIELD_NUMBER:I = 0xc

.field public static final PROACTIVECOMMANDOPTIONS_FIELD_NUMBER:I = 0x1e

.field public static final REPEATMODE_FIELD_NUMBER:I = 0xa

.field public static final SHUFFLEMODE_FIELD_NUMBER:I = 0xb

.field public static final SKIPFREQUENCY_FIELD_NUMBER:I = 0xf

.field public static final SKIPINTERVAL_FIELD_NUMBER:I = 0xd

.field public static final SLEEPTIMERFIREDATE_FIELD_NUMBER:I = 0x27

.field public static final SLEEPTIMERSTOPMODE_FIELD_NUMBER:I = 0x26

.field public static final SLEEPTIMERTIME_FIELD_NUMBER:I = 0x24

.field public static final SUPPORTEDCUSTOMQUEUEIDENTIFIER_FIELD_NUMBER:I = 0x12

.field public static final SUPPORTEDINSERTIONPOSITIONS_FIELD_NUMBER:I = 0x13

.field public static final SUPPORTEDPLAYBACKQUEUETYPES_FIELD_NUMBER:I = 0x11

.field public static final SUPPORTEDPLAYBACKSESSIONIDENTIFIERS_FIELD_NUMBER:I = 0x1d

.field public static final SUPPORTEDPLAYBACKSESSIONTYPES_FIELD_NUMBER:I = 0x17

.field public static final SUPPORTEDQUEUEENDACTIONS_FIELD_NUMBER:I = 0x1b

.field public static final SUPPORTEDRATE_FIELD_NUMBER:I = 0x8

.field public static final TAILINSERTIONCONTENTITEMID_FIELD_NUMBER:I = 0x28

.field public static final UPNEXTITEMCOUNT_FIELD_NUMBER:I = 0x15

.field public static final VOCALSCONTROLACTIVE_FIELD_NUMBER:I = 0x1f

.field public static final VOCALSCONTROLCONTINUOUS_FIELD_NUMBER:I = 0x23

.field public static final VOCALSCONTROLLEVEL_FIELD_NUMBER:I = 0x20

.field public static final VOCALSCONTROLMAXLEVEL_FIELD_NUMBER:I = 0x21

.field public static final VOCALSCONTROLMINLEVEL_FIELD_NUMBER:I = 0x22

.field private static final serialVersionUID:J

.field private static final supportedQueueEndActions_converter_:Lcom/google/protobuf/K$h$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/K$h$a<",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private active_:Z

.field private bitField0_:I

.field private canScrub_:I

.field private command_:I

.field private currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

.field private currentQueueEndAction_:I

.field private disabledReason_:I

.field private enabled_:Z

.field private volatile localizedShortTitle_:Ljava/lang/Object;

.field private volatile localizedTitle_:Ljava/lang/Object;

.field private maximumRating_:F

.field private memoizedIsInitialized:B

.field private minimumRating_:F

.field private numAvailableSkips_:I

.field private volatile playbackSessionIdentifier_:Ljava/lang/Object;

.field private preferredInterval_:Lcom/google/protobuf/K$b;

.field private preferredPlaybackRate_:F

.field private presentationStyle_:I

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

.field private volatile tailInsertionContentItemID_:Ljava/lang/Object;

.field private upNextItemCount_:I

.field private vocalsControlActive_:Z

.field private vocalsControlContinuous_:Z

.field private vocalsControlLevel_:F

.field private vocalsControlMaxLevel_:F

.field private vocalsControlMinLevel_:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_converter_:Lcom/google/protobuf/K$h$a;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 14
    .line 15
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$2;

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$2;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 21
    .line 22
    return-void
.end method

.method private constructor <init>()V
    .locals 4

    .line 32
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    const/4 v0, 0x0

    .line 33
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->command_:I

    .line 34
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->enabled_:Z

    .line 35
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->active_:Z

    .line 36
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedTitle_:Ljava/lang/Object;

    .line 37
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedShortTitle_:Ljava/lang/Object;

    const/4 v2, 0x0

    .line 38
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->minimumRating_:F

    .line 39
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->maximumRating_:F

    .line 40
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->repeatMode_:I

    .line 41
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->shuffleMode_:I

    .line 42
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->presentationStyle_:I

    .line 43
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->skipInterval_:I

    .line 44
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->numAvailableSkips_:I

    .line 45
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->skipFrequency_:I

    .line 46
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->canScrub_:I

    .line 47
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->upNextItemCount_:I

    .line 48
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->preferredPlaybackRate_:F

    .line 49
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 50
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentQueueEndAction_:I

    .line 51
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->disabledReason_:I

    .line 52
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlActive_:Z

    .line 53
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlLevel_:F

    .line 54
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlMaxLevel_:F

    .line 55
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlMinLevel_:F

    .line 56
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlContinuous_:Z

    const-wide/16 v2, 0x0

    .line 57
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerTime_:D

    .line 58
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerStopMode_:I

    .line 59
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerFireDate_:D

    .line 60
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->tailInsertionContentItemID_:Ljava/lang/Object;

    const/4 v2, -0x1

    .line 61
    iput-byte v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->memoizedIsInitialized:B

    .line 62
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->command_:I

    .line 63
    invoke-static {}, Lcom/google/protobuf/I;->emptyDoubleList()Lcom/google/protobuf/K$b;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 64
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedTitle_:Ljava/lang/Object;

    .line 65
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedShortTitle_:Ljava/lang/Object;

    .line 66
    invoke-static {}, Lcom/google/protobuf/I;->emptyFloatList()Lcom/google/protobuf/K$f;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 67
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->repeatMode_:I

    .line 68
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->shuffleMode_:I

    .line 69
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 70
    sget-object v2, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 71
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    move-result-object v3

    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 72
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 73
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 74
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 75
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentQueueEndAction_:I

    .line 76
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_:Ljava/util/List;

    .line 77
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->disabledReason_:I

    .line 78
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 79
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerStopMode_:I

    .line 80
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->tailInsertionContentItemID_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$b;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/I$b<",
            "*>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Lcom/google/protobuf/I;-><init>(Lcom/google/protobuf/I$b;)V

    const/4 p1, 0x0

    .line 3
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->command_:I

    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->enabled_:Z

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->active_:Z

    .line 6
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedTitle_:Ljava/lang/Object;

    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedShortTitle_:Ljava/lang/Object;

    const/4 v1, 0x0

    .line 8
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->minimumRating_:F

    .line 9
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->maximumRating_:F

    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->repeatMode_:I

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->shuffleMode_:I

    .line 12
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->presentationStyle_:I

    .line 13
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->skipInterval_:I

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->numAvailableSkips_:I

    .line 15
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->skipFrequency_:I

    .line 16
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->canScrub_:I

    .line 17
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->upNextItemCount_:I

    .line 18
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->preferredPlaybackRate_:F

    .line 19
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 20
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentQueueEndAction_:I

    .line 21
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->disabledReason_:I

    .line 22
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlActive_:Z

    .line 23
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlLevel_:F

    .line 24
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlMaxLevel_:F

    .line 25
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlMinLevel_:F

    .line 26
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlContinuous_:Z

    const-wide/16 v1, 0x0

    .line 27
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerTime_:D

    .line 28
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerStopMode_:I

    .line 29
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerFireDate_:D

    .line 30
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->tailInsertionContentItemID_:Ljava/lang/Object;

    const/4 p1, -0x1

    .line 31
    iput-byte p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method public static bridge synthetic A(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->numAvailableSkips_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic B(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic C(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Lcom/google/protobuf/K$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic D(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->preferredPlaybackRate_:F

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic E(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->presentationStyle_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic F(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->proactiveCommandOptions_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic G(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->repeatMode_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic H(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->shuffleMode_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic I(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->skipFrequency_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic J(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->skipInterval_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic K(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerFireDate_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic L(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerStopMode_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic M(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerTime_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic N(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Lcom/google/protobuf/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic O(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Lcom/google/protobuf/K$g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic P(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Lcom/google/protobuf/K$g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Q(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Ljava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic R(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Lcom/google/protobuf/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic S(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Ljava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic T(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Lcom/google/protobuf/K$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic U(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic V(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->upNextItemCount_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic W(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlActive_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic X(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlContinuous_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Y(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlLevel_:F

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Z(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlMaxLevel_:F

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic a0(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlMinLevel_:F

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic access$000()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$100()Lcom/google/protobuf/K$b;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/protobuf/I;->emptyDoubleList()Lcom/google/protobuf/K$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic access$1000(Lcom/google/protobuf/K$f;)Lcom/google/protobuf/K$f;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/protobuf/I;->mutableCopy(Lcom/google/protobuf/K$f;)Lcom/google/protobuf/K$f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$1100()Lcom/google/protobuf/K$f;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/protobuf/I;->emptyFloatList()Lcom/google/protobuf/K$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic access$1200()Lcom/google/protobuf/K$g;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic access$1300(Lcom/google/protobuf/K$g;)Lcom/google/protobuf/K$g;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/protobuf/I;->mutableCopy(Lcom/google/protobuf/K$g;)Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$1400()Lcom/google/protobuf/K$g;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic access$1500()Lcom/google/protobuf/K$g;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic access$1600(Lcom/google/protobuf/K$g;)Lcom/google/protobuf/K$g;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/protobuf/I;->mutableCopy(Lcom/google/protobuf/K$g;)Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$1700()Lcom/google/protobuf/K$g;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic access$200()Lcom/google/protobuf/K$f;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/protobuf/I;->emptyFloatList()Lcom/google/protobuf/K$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic access$300()Lcom/google/protobuf/K$g;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic access$400()Lcom/google/protobuf/K$g;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic access$500()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$600()Lcom/google/protobuf/K$b;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/protobuf/I;->emptyDoubleList()Lcom/google/protobuf/K$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic access$700(Lcom/google/protobuf/K$b;)Lcom/google/protobuf/K$b;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/protobuf/I;->mutableCopy(Lcom/google/protobuf/K$b;)Lcom/google/protobuf/K$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$800()Lcom/google/protobuf/K$b;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/protobuf/I;->emptyDoubleList()Lcom/google/protobuf/K$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic access$900()Lcom/google/protobuf/K$f;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/protobuf/I;->emptyFloatList()Lcom/google/protobuf/K$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic b0()Lcom/google/protobuf/K$h$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_converter_:Lcom/google/protobuf/K$h$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedShortTitle_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedTitle_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/K$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRCommandInfoProto;->internal_static_CommandInfoProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/K$g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/K$g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic j(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic k(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic l(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic m(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/google/protobuf/K$f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic n(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static newBuilder()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic o(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->active_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic p(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic q(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->canScrub_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic r(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->command_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic s(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Lcom/google/protobuf/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic t(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentQueueEndAction_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic u(ILcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->disabledReason_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic v(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->enabled_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic w(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedShortTitle_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic x(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedTitle_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic y(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->maximumRating_:F

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic z(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->minimumRating_:F

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    invoke-super {p0, p1}, Lcom/google/protobuf/a;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_1
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasCommand()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasCommand()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x0

    .line 25
    if-eq v1, v2, :cond_2

    .line 26
    .line 27
    return v3

    .line 28
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasCommand()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->command_:I

    .line 35
    .line 36
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->command_:I

    .line 37
    .line 38
    if-eq v1, v2, :cond_3

    .line 39
    .line 40
    return v3

    .line 41
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasEnabled()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasEnabled()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eq v1, v2, :cond_4

    .line 50
    .line 51
    return v3

    .line 52
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasEnabled()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_5

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getEnabled()Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getEnabled()Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eq v1, v2, :cond_5

    .line 67
    .line 68
    return v3

    .line 69
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasActive()Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasActive()Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-eq v1, v2, :cond_6

    .line 78
    .line 79
    return v3

    .line 80
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasActive()Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_7

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getActive()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getActive()Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-eq v1, v2, :cond_7

    .line 95
    .line 96
    return v3

    .line 97
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPreferredIntervalList()Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPreferredIntervalList()Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    if-nez v1, :cond_8

    .line 110
    .line 111
    return v3

    .line 112
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasLocalizedTitle()Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasLocalizedTitle()Z

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-eq v1, v2, :cond_9

    .line 121
    .line 122
    return v3

    .line 123
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasLocalizedTitle()Z

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    if-eqz v1, :cond_a

    .line 128
    .line 129
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getLocalizedTitle()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getLocalizedTitle()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-nez v1, :cond_a

    .line 142
    .line 143
    return v3

    .line 144
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasLocalizedShortTitle()Z

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasLocalizedShortTitle()Z

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    if-eq v1, v2, :cond_b

    .line 153
    .line 154
    return v3

    .line 155
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasLocalizedShortTitle()Z

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    if-eqz v1, :cond_c

    .line 160
    .line 161
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getLocalizedShortTitle()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getLocalizedShortTitle()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    if-nez v1, :cond_c

    .line 174
    .line 175
    return v3

    .line 176
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasMinimumRating()Z

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasMinimumRating()Z

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    if-eq v1, v2, :cond_d

    .line 185
    .line 186
    return v3

    .line 187
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasMinimumRating()Z

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-eqz v1, :cond_e

    .line 192
    .line 193
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getMinimumRating()F

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getMinimumRating()F

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    if-eq v1, v2, :cond_e

    .line 210
    .line 211
    return v3

    .line 212
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasMaximumRating()Z

    .line 213
    .line 214
    .line 215
    move-result v1

    .line 216
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasMaximumRating()Z

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    if-eq v1, v2, :cond_f

    .line 221
    .line 222
    return v3

    .line 223
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasMaximumRating()Z

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    if-eqz v1, :cond_10

    .line 228
    .line 229
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getMaximumRating()F

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 234
    .line 235
    .line 236
    move-result v1

    .line 237
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getMaximumRating()F

    .line 238
    .line 239
    .line 240
    move-result v2

    .line 241
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 242
    .line 243
    .line 244
    move-result v2

    .line 245
    if-eq v1, v2, :cond_10

    .line 246
    .line 247
    return v3

    .line 248
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedRateList()Ljava/util/List;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedRateList()Ljava/util/List;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    if-nez v1, :cond_11

    .line 261
    .line 262
    return v3

    .line 263
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasRepeatMode()Z

    .line 264
    .line 265
    .line 266
    move-result v1

    .line 267
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasRepeatMode()Z

    .line 268
    .line 269
    .line 270
    move-result v2

    .line 271
    if-eq v1, v2, :cond_12

    .line 272
    .line 273
    return v3

    .line 274
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasRepeatMode()Z

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    if-eqz v1, :cond_13

    .line 279
    .line 280
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->repeatMode_:I

    .line 281
    .line 282
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->repeatMode_:I

    .line 283
    .line 284
    if-eq v1, v2, :cond_13

    .line 285
    .line 286
    return v3

    .line 287
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasShuffleMode()Z

    .line 288
    .line 289
    .line 290
    move-result v1

    .line 291
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasShuffleMode()Z

    .line 292
    .line 293
    .line 294
    move-result v2

    .line 295
    if-eq v1, v2, :cond_14

    .line 296
    .line 297
    return v3

    .line 298
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasShuffleMode()Z

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    if-eqz v1, :cond_15

    .line 303
    .line 304
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->shuffleMode_:I

    .line 305
    .line 306
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->shuffleMode_:I

    .line 307
    .line 308
    if-eq v1, v2, :cond_15

    .line 309
    .line 310
    return v3

    .line 311
    :cond_15
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasPresentationStyle()Z

    .line 312
    .line 313
    .line 314
    move-result v1

    .line 315
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasPresentationStyle()Z

    .line 316
    .line 317
    .line 318
    move-result v2

    .line 319
    if-eq v1, v2, :cond_16

    .line 320
    .line 321
    return v3

    .line 322
    :cond_16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasPresentationStyle()Z

    .line 323
    .line 324
    .line 325
    move-result v1

    .line 326
    if-eqz v1, :cond_17

    .line 327
    .line 328
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPresentationStyle()I

    .line 329
    .line 330
    .line 331
    move-result v1

    .line 332
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPresentationStyle()I

    .line 333
    .line 334
    .line 335
    move-result v2

    .line 336
    if-eq v1, v2, :cond_17

    .line 337
    .line 338
    return v3

    .line 339
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSkipInterval()Z

    .line 340
    .line 341
    .line 342
    move-result v1

    .line 343
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSkipInterval()Z

    .line 344
    .line 345
    .line 346
    move-result v2

    .line 347
    if-eq v1, v2, :cond_18

    .line 348
    .line 349
    return v3

    .line 350
    :cond_18
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSkipInterval()Z

    .line 351
    .line 352
    .line 353
    move-result v1

    .line 354
    if-eqz v1, :cond_19

    .line 355
    .line 356
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSkipInterval()I

    .line 357
    .line 358
    .line 359
    move-result v1

    .line 360
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSkipInterval()I

    .line 361
    .line 362
    .line 363
    move-result v2

    .line 364
    if-eq v1, v2, :cond_19

    .line 365
    .line 366
    return v3

    .line 367
    :cond_19
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasNumAvailableSkips()Z

    .line 368
    .line 369
    .line 370
    move-result v1

    .line 371
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasNumAvailableSkips()Z

    .line 372
    .line 373
    .line 374
    move-result v2

    .line 375
    if-eq v1, v2, :cond_1a

    .line 376
    .line 377
    return v3

    .line 378
    :cond_1a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasNumAvailableSkips()Z

    .line 379
    .line 380
    .line 381
    move-result v1

    .line 382
    if-eqz v1, :cond_1b

    .line 383
    .line 384
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getNumAvailableSkips()I

    .line 385
    .line 386
    .line 387
    move-result v1

    .line 388
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getNumAvailableSkips()I

    .line 389
    .line 390
    .line 391
    move-result v2

    .line 392
    if-eq v1, v2, :cond_1b

    .line 393
    .line 394
    return v3

    .line 395
    :cond_1b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSkipFrequency()Z

    .line 396
    .line 397
    .line 398
    move-result v1

    .line 399
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSkipFrequency()Z

    .line 400
    .line 401
    .line 402
    move-result v2

    .line 403
    if-eq v1, v2, :cond_1c

    .line 404
    .line 405
    return v3

    .line 406
    :cond_1c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSkipFrequency()Z

    .line 407
    .line 408
    .line 409
    move-result v1

    .line 410
    if-eqz v1, :cond_1d

    .line 411
    .line 412
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSkipFrequency()I

    .line 413
    .line 414
    .line 415
    move-result v1

    .line 416
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSkipFrequency()I

    .line 417
    .line 418
    .line 419
    move-result v2

    .line 420
    if-eq v1, v2, :cond_1d

    .line 421
    .line 422
    return v3

    .line 423
    :cond_1d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasCanScrub()Z

    .line 424
    .line 425
    .line 426
    move-result v1

    .line 427
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasCanScrub()Z

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    if-eq v1, v2, :cond_1e

    .line 432
    .line 433
    return v3

    .line 434
    :cond_1e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasCanScrub()Z

    .line 435
    .line 436
    .line 437
    move-result v1

    .line 438
    if-eqz v1, :cond_1f

    .line 439
    .line 440
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getCanScrub()I

    .line 441
    .line 442
    .line 443
    move-result v1

    .line 444
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getCanScrub()I

    .line 445
    .line 446
    .line 447
    move-result v2

    .line 448
    if-eq v1, v2, :cond_1f

    .line 449
    .line 450
    return v3

    .line 451
    :cond_1f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedPlaybackQueueTypesList()Ljava/util/List;

    .line 452
    .line 453
    .line 454
    move-result-object v1

    .line 455
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedPlaybackQueueTypesList()Ljava/util/List;

    .line 456
    .line 457
    .line 458
    move-result-object v2

    .line 459
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 460
    .line 461
    .line 462
    move-result v1

    .line 463
    if-nez v1, :cond_20

    .line 464
    .line 465
    return v3

    .line 466
    :cond_20
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedCustomQueueIdentifierList()Lcom/google/protobuf/w0;

    .line 467
    .line 468
    .line 469
    move-result-object v1

    .line 470
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedCustomQueueIdentifierList()Lcom/google/protobuf/w0;

    .line 471
    .line 472
    .line 473
    move-result-object v2

    .line 474
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 475
    .line 476
    .line 477
    move-result v1

    .line 478
    if-nez v1, :cond_21

    .line 479
    .line 480
    return v3

    .line 481
    :cond_21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedInsertionPositionsList()Ljava/util/List;

    .line 482
    .line 483
    .line 484
    move-result-object v1

    .line 485
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedInsertionPositionsList()Ljava/util/List;

    .line 486
    .line 487
    .line 488
    move-result-object v2

    .line 489
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 490
    .line 491
    .line 492
    move-result v1

    .line 493
    if-nez v1, :cond_22

    .line 494
    .line 495
    return v3

    .line 496
    :cond_22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasUpNextItemCount()Z

    .line 497
    .line 498
    .line 499
    move-result v1

    .line 500
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasUpNextItemCount()Z

    .line 501
    .line 502
    .line 503
    move-result v2

    .line 504
    if-eq v1, v2, :cond_23

    .line 505
    .line 506
    return v3

    .line 507
    :cond_23
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasUpNextItemCount()Z

    .line 508
    .line 509
    .line 510
    move-result v1

    .line 511
    if-eqz v1, :cond_24

    .line 512
    .line 513
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getUpNextItemCount()I

    .line 514
    .line 515
    .line 516
    move-result v1

    .line 517
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getUpNextItemCount()I

    .line 518
    .line 519
    .line 520
    move-result v2

    .line 521
    if-eq v1, v2, :cond_24

    .line 522
    .line 523
    return v3

    .line 524
    :cond_24
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasPreferredPlaybackRate()Z

    .line 525
    .line 526
    .line 527
    move-result v1

    .line 528
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasPreferredPlaybackRate()Z

    .line 529
    .line 530
    .line 531
    move-result v2

    .line 532
    if-eq v1, v2, :cond_25

    .line 533
    .line 534
    return v3

    .line 535
    :cond_25
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasPreferredPlaybackRate()Z

    .line 536
    .line 537
    .line 538
    move-result v1

    .line 539
    if-eqz v1, :cond_26

    .line 540
    .line 541
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPreferredPlaybackRate()F

    .line 542
    .line 543
    .line 544
    move-result v1

    .line 545
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 546
    .line 547
    .line 548
    move-result v1

    .line 549
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPreferredPlaybackRate()F

    .line 550
    .line 551
    .line 552
    move-result v2

    .line 553
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 554
    .line 555
    .line 556
    move-result v2

    .line 557
    if-eq v1, v2, :cond_26

    .line 558
    .line 559
    return v3

    .line 560
    :cond_26
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedPlaybackSessionTypesList()Lcom/google/protobuf/w0;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedPlaybackSessionTypesList()Lcom/google/protobuf/w0;

    .line 565
    .line 566
    .line 567
    move-result-object v2

    .line 568
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 569
    .line 570
    .line 571
    move-result v1

    .line 572
    if-nez v1, :cond_27

    .line 573
    .line 574
    return v3

    .line 575
    :cond_27
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getCurrentPlaybackSessionTypesList()Lcom/google/protobuf/w0;

    .line 576
    .line 577
    .line 578
    move-result-object v1

    .line 579
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getCurrentPlaybackSessionTypesList()Lcom/google/protobuf/w0;

    .line 580
    .line 581
    .line 582
    move-result-object v2

    .line 583
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 584
    .line 585
    .line 586
    move-result v1

    .line 587
    if-nez v1, :cond_28

    .line 588
    .line 589
    return v3

    .line 590
    :cond_28
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasPlaybackSessionIdentifier()Z

    .line 591
    .line 592
    .line 593
    move-result v1

    .line 594
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasPlaybackSessionIdentifier()Z

    .line 595
    .line 596
    .line 597
    move-result v2

    .line 598
    if-eq v1, v2, :cond_29

    .line 599
    .line 600
    return v3

    .line 601
    :cond_29
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasPlaybackSessionIdentifier()Z

    .line 602
    .line 603
    .line 604
    move-result v1

    .line 605
    if-eqz v1, :cond_2a

    .line 606
    .line 607
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPlaybackSessionIdentifier()Ljava/lang/String;

    .line 608
    .line 609
    .line 610
    move-result-object v1

    .line 611
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPlaybackSessionIdentifier()Ljava/lang/String;

    .line 612
    .line 613
    .line 614
    move-result-object v2

    .line 615
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 616
    .line 617
    .line 618
    move-result v1

    .line 619
    if-nez v1, :cond_2a

    .line 620
    .line 621
    return v3

    .line 622
    :cond_2a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasCurrentQueueEndAction()Z

    .line 623
    .line 624
    .line 625
    move-result v1

    .line 626
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasCurrentQueueEndAction()Z

    .line 627
    .line 628
    .line 629
    move-result v2

    .line 630
    if-eq v1, v2, :cond_2b

    .line 631
    .line 632
    return v3

    .line 633
    :cond_2b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasCurrentQueueEndAction()Z

    .line 634
    .line 635
    .line 636
    move-result v1

    .line 637
    if-eqz v1, :cond_2c

    .line 638
    .line 639
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentQueueEndAction_:I

    .line 640
    .line 641
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentQueueEndAction_:I

    .line 642
    .line 643
    if-eq v1, v2, :cond_2c

    .line 644
    .line 645
    return v3

    .line 646
    :cond_2c
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_:Ljava/util/List;

    .line 647
    .line 648
    iget-object v2, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_:Ljava/util/List;

    .line 649
    .line 650
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 651
    .line 652
    .line 653
    move-result v1

    .line 654
    if-nez v1, :cond_2d

    .line 655
    .line 656
    return v3

    .line 657
    :cond_2d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasDisabledReason()Z

    .line 658
    .line 659
    .line 660
    move-result v1

    .line 661
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasDisabledReason()Z

    .line 662
    .line 663
    .line 664
    move-result v2

    .line 665
    if-eq v1, v2, :cond_2e

    .line 666
    .line 667
    return v3

    .line 668
    :cond_2e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasDisabledReason()Z

    .line 669
    .line 670
    .line 671
    move-result v1

    .line 672
    if-eqz v1, :cond_2f

    .line 673
    .line 674
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->disabledReason_:I

    .line 675
    .line 676
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->disabledReason_:I

    .line 677
    .line 678
    if-eq v1, v2, :cond_2f

    .line 679
    .line 680
    return v3

    .line 681
    :cond_2f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedPlaybackSessionIdentifiersList()Ljava/util/List;

    .line 682
    .line 683
    .line 684
    move-result-object v1

    .line 685
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedPlaybackSessionIdentifiersList()Ljava/util/List;

    .line 686
    .line 687
    .line 688
    move-result-object v2

    .line 689
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 690
    .line 691
    .line 692
    move-result v1

    .line 693
    if-nez v1, :cond_30

    .line 694
    .line 695
    return v3

    .line 696
    :cond_30
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasProactiveCommandOptions()Z

    .line 697
    .line 698
    .line 699
    move-result v1

    .line 700
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasProactiveCommandOptions()Z

    .line 701
    .line 702
    .line 703
    move-result v2

    .line 704
    if-eq v1, v2, :cond_31

    .line 705
    .line 706
    return v3

    .line 707
    :cond_31
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasProactiveCommandOptions()Z

    .line 708
    .line 709
    .line 710
    move-result v1

    .line 711
    if-eqz v1, :cond_32

    .line 712
    .line 713
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getProactiveCommandOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 714
    .line 715
    .line 716
    move-result-object v1

    .line 717
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getProactiveCommandOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 718
    .line 719
    .line 720
    move-result-object v2

    .line 721
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->equals(Ljava/lang/Object;)Z

    .line 722
    .line 723
    .line 724
    move-result v1

    .line 725
    if-nez v1, :cond_32

    .line 726
    .line 727
    return v3

    .line 728
    :cond_32
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlActive()Z

    .line 729
    .line 730
    .line 731
    move-result v1

    .line 732
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlActive()Z

    .line 733
    .line 734
    .line 735
    move-result v2

    .line 736
    if-eq v1, v2, :cond_33

    .line 737
    .line 738
    return v3

    .line 739
    :cond_33
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlActive()Z

    .line 740
    .line 741
    .line 742
    move-result v1

    .line 743
    if-eqz v1, :cond_34

    .line 744
    .line 745
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlActive()Z

    .line 746
    .line 747
    .line 748
    move-result v1

    .line 749
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlActive()Z

    .line 750
    .line 751
    .line 752
    move-result v2

    .line 753
    if-eq v1, v2, :cond_34

    .line 754
    .line 755
    return v3

    .line 756
    :cond_34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlLevel()Z

    .line 757
    .line 758
    .line 759
    move-result v1

    .line 760
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlLevel()Z

    .line 761
    .line 762
    .line 763
    move-result v2

    .line 764
    if-eq v1, v2, :cond_35

    .line 765
    .line 766
    return v3

    .line 767
    :cond_35
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlLevel()Z

    .line 768
    .line 769
    .line 770
    move-result v1

    .line 771
    if-eqz v1, :cond_36

    .line 772
    .line 773
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlLevel()F

    .line 774
    .line 775
    .line 776
    move-result v1

    .line 777
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 778
    .line 779
    .line 780
    move-result v1

    .line 781
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlLevel()F

    .line 782
    .line 783
    .line 784
    move-result v2

    .line 785
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 786
    .line 787
    .line 788
    move-result v2

    .line 789
    if-eq v1, v2, :cond_36

    .line 790
    .line 791
    return v3

    .line 792
    :cond_36
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlMaxLevel()Z

    .line 793
    .line 794
    .line 795
    move-result v1

    .line 796
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlMaxLevel()Z

    .line 797
    .line 798
    .line 799
    move-result v2

    .line 800
    if-eq v1, v2, :cond_37

    .line 801
    .line 802
    return v3

    .line 803
    :cond_37
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlMaxLevel()Z

    .line 804
    .line 805
    .line 806
    move-result v1

    .line 807
    if-eqz v1, :cond_38

    .line 808
    .line 809
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlMaxLevel()F

    .line 810
    .line 811
    .line 812
    move-result v1

    .line 813
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 814
    .line 815
    .line 816
    move-result v1

    .line 817
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlMaxLevel()F

    .line 818
    .line 819
    .line 820
    move-result v2

    .line 821
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 822
    .line 823
    .line 824
    move-result v2

    .line 825
    if-eq v1, v2, :cond_38

    .line 826
    .line 827
    return v3

    .line 828
    :cond_38
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlMinLevel()Z

    .line 829
    .line 830
    .line 831
    move-result v1

    .line 832
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlMinLevel()Z

    .line 833
    .line 834
    .line 835
    move-result v2

    .line 836
    if-eq v1, v2, :cond_39

    .line 837
    .line 838
    return v3

    .line 839
    :cond_39
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlMinLevel()Z

    .line 840
    .line 841
    .line 842
    move-result v1

    .line 843
    if-eqz v1, :cond_3a

    .line 844
    .line 845
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlMinLevel()F

    .line 846
    .line 847
    .line 848
    move-result v1

    .line 849
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 850
    .line 851
    .line 852
    move-result v1

    .line 853
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlMinLevel()F

    .line 854
    .line 855
    .line 856
    move-result v2

    .line 857
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 858
    .line 859
    .line 860
    move-result v2

    .line 861
    if-eq v1, v2, :cond_3a

    .line 862
    .line 863
    return v3

    .line 864
    :cond_3a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlContinuous()Z

    .line 865
    .line 866
    .line 867
    move-result v1

    .line 868
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlContinuous()Z

    .line 869
    .line 870
    .line 871
    move-result v2

    .line 872
    if-eq v1, v2, :cond_3b

    .line 873
    .line 874
    return v3

    .line 875
    :cond_3b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlContinuous()Z

    .line 876
    .line 877
    .line 878
    move-result v1

    .line 879
    if-eqz v1, :cond_3c

    .line 880
    .line 881
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlContinuous()Z

    .line 882
    .line 883
    .line 884
    move-result v1

    .line 885
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlContinuous()Z

    .line 886
    .line 887
    .line 888
    move-result v2

    .line 889
    if-eq v1, v2, :cond_3c

    .line 890
    .line 891
    return v3

    .line 892
    :cond_3c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSleepTimerTime()Z

    .line 893
    .line 894
    .line 895
    move-result v1

    .line 896
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSleepTimerTime()Z

    .line 897
    .line 898
    .line 899
    move-result v2

    .line 900
    if-eq v1, v2, :cond_3d

    .line 901
    .line 902
    return v3

    .line 903
    :cond_3d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSleepTimerTime()Z

    .line 904
    .line 905
    .line 906
    move-result v1

    .line 907
    if-eqz v1, :cond_3e

    .line 908
    .line 909
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSleepTimerTime()D

    .line 910
    .line 911
    .line 912
    move-result-wide v1

    .line 913
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 914
    .line 915
    .line 916
    move-result-wide v1

    .line 917
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSleepTimerTime()D

    .line 918
    .line 919
    .line 920
    move-result-wide v4

    .line 921
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 922
    .line 923
    .line 924
    move-result-wide v4

    .line 925
    cmp-long v1, v1, v4

    .line 926
    .line 927
    if-eqz v1, :cond_3e

    .line 928
    .line 929
    return v3

    .line 930
    :cond_3e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSleepTimerStopMode()Z

    .line 931
    .line 932
    .line 933
    move-result v1

    .line 934
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSleepTimerStopMode()Z

    .line 935
    .line 936
    .line 937
    move-result v2

    .line 938
    if-eq v1, v2, :cond_3f

    .line 939
    .line 940
    return v3

    .line 941
    :cond_3f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSleepTimerStopMode()Z

    .line 942
    .line 943
    .line 944
    move-result v1

    .line 945
    if-eqz v1, :cond_40

    .line 946
    .line 947
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerStopMode_:I

    .line 948
    .line 949
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerStopMode_:I

    .line 950
    .line 951
    if-eq v1, v2, :cond_40

    .line 952
    .line 953
    return v3

    .line 954
    :cond_40
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSleepTimerFireDate()Z

    .line 955
    .line 956
    .line 957
    move-result v1

    .line 958
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSleepTimerFireDate()Z

    .line 959
    .line 960
    .line 961
    move-result v2

    .line 962
    if-eq v1, v2, :cond_41

    .line 963
    .line 964
    return v3

    .line 965
    :cond_41
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSleepTimerFireDate()Z

    .line 966
    .line 967
    .line 968
    move-result v1

    .line 969
    if-eqz v1, :cond_42

    .line 970
    .line 971
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSleepTimerFireDate()D

    .line 972
    .line 973
    .line 974
    move-result-wide v1

    .line 975
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 976
    .line 977
    .line 978
    move-result-wide v1

    .line 979
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSleepTimerFireDate()D

    .line 980
    .line 981
    .line 982
    move-result-wide v4

    .line 983
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 984
    .line 985
    .line 986
    move-result-wide v4

    .line 987
    cmp-long v1, v1, v4

    .line 988
    .line 989
    if-eqz v1, :cond_42

    .line 990
    .line 991
    return v3

    .line 992
    :cond_42
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasTailInsertionContentItemID()Z

    .line 993
    .line 994
    .line 995
    move-result v1

    .line 996
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasTailInsertionContentItemID()Z

    .line 997
    .line 998
    .line 999
    move-result v2

    .line 1000
    if-eq v1, v2, :cond_43

    .line 1001
    .line 1002
    return v3

    .line 1003
    :cond_43
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasTailInsertionContentItemID()Z

    .line 1004
    .line 1005
    .line 1006
    move-result v1

    .line 1007
    if-eqz v1, :cond_44

    .line 1008
    .line 1009
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getTailInsertionContentItemID()Ljava/lang/String;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v1

    .line 1013
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getTailInsertionContentItemID()Ljava/lang/String;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v2

    .line 1017
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1018
    .line 1019
    .line 1020
    move-result v1

    .line 1021
    if-nez v1, :cond_44

    .line 1022
    .line 1023
    return v3

    .line 1024
    :cond_44
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 1025
    .line 1026
    .line 1027
    move-result-object p0

    .line 1028
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 1029
    .line 1030
    .line 1031
    move-result-object p1

    .line 1032
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 1033
    .line 1034
    .line 1035
    move-result p0

    .line 1036
    if-nez p0, :cond_45

    .line 1037
    .line 1038
    return v3

    .line 1039
    :cond_45
    return v0
.end method

.method public getActive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->active_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getCanScrub()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->canScrub_:I

    .line 2
    .line 3
    return p0
.end method

.method public getCommand()Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->command_:I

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    return-object p0
.end method

.method public bridge synthetic getCurrentPlaybackSessionTypesList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getCurrentPlaybackSessionTypesList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getCurrentQueueEndAction()Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentQueueEndAction_:I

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
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDisabledReason()Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->disabledReason_:I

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
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->enabled_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getLocalizedShortTitle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedShortTitle_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedShortTitle_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getLocalizedShortTitleBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedShortTitle_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedShortTitle_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedTitle_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedTitle_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getLocalizedTitleBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedTitle_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedTitle_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->maximumRating_:F

    .line 2
    .line 3
    return p0
.end method

.method public getMinimumRating()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->minimumRating_:F

    .line 2
    .line 3
    return p0
.end method

.method public getNumAvailableSkips()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->numAvailableSkips_:I

    .line 2
    .line 3
    return p0
.end method

.method public getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackSessionIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getPlaybackSessionIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->preferredInterval_:Lcom/google/protobuf/K$b;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->preferredInterval_:Lcom/google/protobuf/K$b;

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
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPreferredPlaybackRate()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->preferredPlaybackRate_:F

    .line 2
    .line 3
    return p0
.end method

.method public getPresentationStyle()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->presentationStyle_:I

    .line 2
    .line 3
    return p0
.end method

.method public getProactiveCommandOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->proactiveCommandOptions_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getProactiveCommandOptionsOrBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->proactiveCommandOptions_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getRepeatMode()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->repeatMode_:I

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

.method public getSerializedSize()I
    .locals 7

    .line 1
    iget v0, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->command_:I

    .line 15
    .line 16
    invoke-static {v1, v0}, Lcom/google/protobuf/k;->f(II)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    move v0, v2

    .line 22
    :goto_0
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    and-int/2addr v1, v3

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    invoke-static {v3}, Lcom/google/protobuf/k;->b(I)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    add-int/2addr v0, v1

    .line 33
    :cond_2
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 34
    .line 35
    and-int/lit8 v1, v1, 0x4

    .line 36
    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    add-int/2addr v0, v1

    .line 45
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPreferredIntervalList()Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    mul-int/lit8 v1, v1, 0x8

    .line 54
    .line 55
    add-int/2addr v1, v0

    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPreferredIntervalList()Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    add-int/2addr v0, v1

    .line 65
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 66
    .line 67
    and-int/lit8 v1, v1, 0x8

    .line 68
    .line 69
    if-eqz v1, :cond_4

    .line 70
    .line 71
    const/4 v1, 0x5

    .line 72
    iget-object v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedTitle_:Ljava/lang/Object;

    .line 73
    .line 74
    invoke-static {v1, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    add-int/2addr v0, v1

    .line 79
    :cond_4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 80
    .line 81
    const/16 v4, 0x20

    .line 82
    .line 83
    and-int/2addr v1, v4

    .line 84
    if-eqz v1, :cond_5

    .line 85
    .line 86
    const/4 v1, 0x6

    .line 87
    invoke-static {v1}, Lcom/google/protobuf/k;->i(I)I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    add-int/2addr v0, v1

    .line 92
    :cond_5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 93
    .line 94
    and-int/lit8 v1, v1, 0x40

    .line 95
    .line 96
    if-eqz v1, :cond_6

    .line 97
    .line 98
    const/4 v1, 0x7

    .line 99
    invoke-static {v1}, Lcom/google/protobuf/k;->i(I)I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    add-int/2addr v0, v1

    .line 104
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedRateList()Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    mul-int/lit8 v1, v1, 0x4

    .line 113
    .line 114
    add-int/2addr v1, v0

    .line 115
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedRateList()Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    add-int/2addr v0, v1

    .line 124
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 125
    .line 126
    const/16 v5, 0x10

    .line 127
    .line 128
    and-int/2addr v1, v5

    .line 129
    if-eqz v1, :cond_7

    .line 130
    .line 131
    const/16 v1, 0x9

    .line 132
    .line 133
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedShortTitle_:Ljava/lang/Object;

    .line 134
    .line 135
    invoke-static {v1, v6}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    add-int/2addr v0, v1

    .line 140
    :cond_7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 141
    .line 142
    and-int/lit16 v1, v1, 0x80

    .line 143
    .line 144
    if-eqz v1, :cond_8

    .line 145
    .line 146
    const/16 v1, 0xa

    .line 147
    .line 148
    iget v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->repeatMode_:I

    .line 149
    .line 150
    invoke-static {v1, v6}, Lcom/google/protobuf/k;->f(II)I

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    add-int/2addr v0, v1

    .line 155
    :cond_8
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 156
    .line 157
    and-int/lit16 v1, v1, 0x100

    .line 158
    .line 159
    if-eqz v1, :cond_9

    .line 160
    .line 161
    const/16 v1, 0xb

    .line 162
    .line 163
    iget v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->shuffleMode_:I

    .line 164
    .line 165
    invoke-static {v1, v6}, Lcom/google/protobuf/k;->f(II)I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    add-int/2addr v0, v1

    .line 170
    :cond_9
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 171
    .line 172
    and-int/lit16 v1, v1, 0x200

    .line 173
    .line 174
    if-eqz v1, :cond_a

    .line 175
    .line 176
    const/16 v1, 0xc

    .line 177
    .line 178
    iget v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->presentationStyle_:I

    .line 179
    .line 180
    invoke-static {v1, v6}, Lcom/google/protobuf/k;->k(II)I

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    add-int/2addr v0, v1

    .line 185
    :cond_a
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 186
    .line 187
    and-int/lit16 v1, v1, 0x400

    .line 188
    .line 189
    if-eqz v1, :cond_b

    .line 190
    .line 191
    const/16 v1, 0xd

    .line 192
    .line 193
    iget v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->skipInterval_:I

    .line 194
    .line 195
    invoke-static {v1, v6}, Lcom/google/protobuf/k;->k(II)I

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    add-int/2addr v0, v1

    .line 200
    :cond_b
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 201
    .line 202
    and-int/lit16 v1, v1, 0x800

    .line 203
    .line 204
    if-eqz v1, :cond_c

    .line 205
    .line 206
    const/16 v1, 0xe

    .line 207
    .line 208
    iget v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->numAvailableSkips_:I

    .line 209
    .line 210
    invoke-static {v1, v6}, Lcom/google/protobuf/k;->k(II)I

    .line 211
    .line 212
    .line 213
    move-result v1

    .line 214
    add-int/2addr v0, v1

    .line 215
    :cond_c
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 216
    .line 217
    and-int/lit16 v1, v1, 0x1000

    .line 218
    .line 219
    if-eqz v1, :cond_d

    .line 220
    .line 221
    const/16 v1, 0xf

    .line 222
    .line 223
    iget v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->skipFrequency_:I

    .line 224
    .line 225
    invoke-static {v1, v6}, Lcom/google/protobuf/k;->k(II)I

    .line 226
    .line 227
    .line 228
    move-result v1

    .line 229
    add-int/2addr v0, v1

    .line 230
    :cond_d
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 231
    .line 232
    and-int/lit16 v1, v1, 0x2000

    .line 233
    .line 234
    if-eqz v1, :cond_e

    .line 235
    .line 236
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->canScrub_:I

    .line 237
    .line 238
    invoke-static {v5, v1}, Lcom/google/protobuf/k;->k(II)I

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    add-int/2addr v0, v1

    .line 243
    :cond_e
    move v1, v2

    .line 244
    move v5, v1

    .line 245
    :goto_1
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 246
    .line 247
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 248
    .line 249
    .line 250
    move-result v6

    .line 251
    if-ge v1, v6, :cond_f

    .line 252
    .line 253
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 254
    .line 255
    check-cast v6, Lcom/google/protobuf/J;

    .line 256
    .line 257
    invoke-virtual {v6, v1}, Lcom/google/protobuf/J;->g(I)I

    .line 258
    .line 259
    .line 260
    move-result v6

    .line 261
    invoke-static {v6}, Lcom/google/protobuf/k;->l(I)I

    .line 262
    .line 263
    .line 264
    move-result v6

    .line 265
    add-int/2addr v5, v6

    .line 266
    add-int/lit8 v1, v1, 0x1

    .line 267
    .line 268
    goto :goto_1

    .line 269
    :cond_f
    add-int/2addr v0, v5

    .line 270
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedPlaybackQueueTypesList()Ljava/util/List;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    mul-int/2addr v1, v3

    .line 279
    add-int/2addr v1, v0

    .line 280
    move v0, v2

    .line 281
    move v5, v0

    .line 282
    :goto_2
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 283
    .line 284
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 285
    .line 286
    .line 287
    move-result v6

    .line 288
    if-ge v0, v6, :cond_10

    .line 289
    .line 290
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 291
    .line 292
    invoke-interface {v6, v0}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v6

    .line 296
    invoke-static {v6}, Lcom/google/protobuf/I;->computeStringSizeNoTag(Ljava/lang/Object;)I

    .line 297
    .line 298
    .line 299
    move-result v6

    .line 300
    add-int/2addr v5, v6

    .line 301
    add-int/lit8 v0, v0, 0x1

    .line 302
    .line 303
    goto :goto_2

    .line 304
    :cond_10
    add-int/2addr v1, v5

    .line 305
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedCustomQueueIdentifierList()Lcom/google/protobuf/w0;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 310
    .line 311
    .line 312
    move-result v0

    .line 313
    mul-int/2addr v0, v3

    .line 314
    add-int/2addr v0, v1

    .line 315
    move v1, v2

    .line 316
    move v5, v1

    .line 317
    :goto_3
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 318
    .line 319
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 320
    .line 321
    .line 322
    move-result v6

    .line 323
    if-ge v1, v6, :cond_11

    .line 324
    .line 325
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 326
    .line 327
    check-cast v6, Lcom/google/protobuf/J;

    .line 328
    .line 329
    invoke-virtual {v6, v1}, Lcom/google/protobuf/J;->g(I)I

    .line 330
    .line 331
    .line 332
    move-result v6

    .line 333
    invoke-static {v6}, Lcom/google/protobuf/k;->l(I)I

    .line 334
    .line 335
    .line 336
    move-result v6

    .line 337
    add-int/2addr v5, v6

    .line 338
    add-int/lit8 v1, v1, 0x1

    .line 339
    .line 340
    goto :goto_3

    .line 341
    :cond_11
    add-int/2addr v0, v5

    .line 342
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedInsertionPositionsList()Ljava/util/List;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 347
    .line 348
    .line 349
    move-result v1

    .line 350
    mul-int/2addr v1, v3

    .line 351
    add-int/2addr v1, v0

    .line 352
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 353
    .line 354
    and-int/lit16 v0, v0, 0x4000

    .line 355
    .line 356
    if-eqz v0, :cond_12

    .line 357
    .line 358
    const/16 v0, 0x15

    .line 359
    .line 360
    iget v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->upNextItemCount_:I

    .line 361
    .line 362
    invoke-static {v0, v5}, Lcom/google/protobuf/k;->k(II)I

    .line 363
    .line 364
    .line 365
    move-result v0

    .line 366
    add-int/2addr v1, v0

    .line 367
    :cond_12
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 368
    .line 369
    const v5, 0x8000

    .line 370
    .line 371
    .line 372
    and-int/2addr v0, v5

    .line 373
    if-eqz v0, :cond_13

    .line 374
    .line 375
    const/16 v0, 0x16

    .line 376
    .line 377
    invoke-static {v0}, Lcom/google/protobuf/k;->i(I)I

    .line 378
    .line 379
    .line 380
    move-result v0

    .line 381
    add-int/2addr v1, v0

    .line 382
    :cond_13
    move v0, v2

    .line 383
    move v5, v0

    .line 384
    :goto_4
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 385
    .line 386
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 387
    .line 388
    .line 389
    move-result v6

    .line 390
    if-ge v0, v6, :cond_14

    .line 391
    .line 392
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 393
    .line 394
    invoke-interface {v6, v0}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v6

    .line 398
    invoke-static {v6}, Lcom/google/protobuf/I;->computeStringSizeNoTag(Ljava/lang/Object;)I

    .line 399
    .line 400
    .line 401
    move-result v6

    .line 402
    add-int/2addr v5, v6

    .line 403
    add-int/lit8 v0, v0, 0x1

    .line 404
    .line 405
    goto :goto_4

    .line 406
    :cond_14
    add-int/2addr v1, v5

    .line 407
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedPlaybackSessionTypesList()Lcom/google/protobuf/w0;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 412
    .line 413
    .line 414
    move-result v0

    .line 415
    mul-int/2addr v0, v3

    .line 416
    add-int/2addr v0, v1

    .line 417
    move v1, v2

    .line 418
    move v5, v1

    .line 419
    :goto_5
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 420
    .line 421
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 422
    .line 423
    .line 424
    move-result v6

    .line 425
    if-ge v1, v6, :cond_15

    .line 426
    .line 427
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 428
    .line 429
    invoke-interface {v6, v1}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    move-result-object v6

    .line 433
    invoke-static {v6}, Lcom/google/protobuf/I;->computeStringSizeNoTag(Ljava/lang/Object;)I

    .line 434
    .line 435
    .line 436
    move-result v6

    .line 437
    add-int/2addr v5, v6

    .line 438
    add-int/lit8 v1, v1, 0x1

    .line 439
    .line 440
    goto :goto_5

    .line 441
    :cond_15
    add-int/2addr v0, v5

    .line 442
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getCurrentPlaybackSessionTypesList()Lcom/google/protobuf/w0;

    .line 443
    .line 444
    .line 445
    move-result-object v1

    .line 446
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 447
    .line 448
    .line 449
    move-result v1

    .line 450
    mul-int/2addr v1, v3

    .line 451
    add-int/2addr v1, v0

    .line 452
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 453
    .line 454
    const/high16 v5, 0x10000

    .line 455
    .line 456
    and-int/2addr v0, v5

    .line 457
    if-eqz v0, :cond_16

    .line 458
    .line 459
    const/16 v0, 0x19

    .line 460
    .line 461
    iget-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 462
    .line 463
    invoke-static {v0, v5}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 464
    .line 465
    .line 466
    move-result v0

    .line 467
    add-int/2addr v1, v0

    .line 468
    :cond_16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 469
    .line 470
    const/high16 v5, 0x20000

    .line 471
    .line 472
    and-int/2addr v0, v5

    .line 473
    if-eqz v0, :cond_17

    .line 474
    .line 475
    const/16 v0, 0x1a

    .line 476
    .line 477
    iget v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentQueueEndAction_:I

    .line 478
    .line 479
    invoke-static {v0, v5}, Lcom/google/protobuf/k;->f(II)I

    .line 480
    .line 481
    .line 482
    move-result v0

    .line 483
    add-int/2addr v1, v0

    .line 484
    :cond_17
    move v0, v2

    .line 485
    move v5, v0

    .line 486
    :goto_6
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_:Ljava/util/List;

    .line 487
    .line 488
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 489
    .line 490
    .line 491
    move-result v6

    .line 492
    if-ge v0, v6, :cond_18

    .line 493
    .line 494
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_:Ljava/util/List;

    .line 495
    .line 496
    invoke-interface {v6, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v6

    .line 500
    check-cast v6, Ljava/lang/Integer;

    .line 501
    .line 502
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 503
    .line 504
    .line 505
    move-result v6

    .line 506
    invoke-static {v6}, Lcom/google/protobuf/k;->l(I)I

    .line 507
    .line 508
    .line 509
    move-result v6

    .line 510
    add-int/2addr v5, v6

    .line 511
    add-int/lit8 v0, v0, 0x1

    .line 512
    .line 513
    goto :goto_6

    .line 514
    :cond_18
    add-int/2addr v1, v5

    .line 515
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_:Ljava/util/List;

    .line 516
    .line 517
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 518
    .line 519
    .line 520
    move-result v0

    .line 521
    mul-int/2addr v0, v3

    .line 522
    add-int/2addr v0, v1

    .line 523
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 524
    .line 525
    const/high16 v3, 0x40000

    .line 526
    .line 527
    and-int/2addr v1, v3

    .line 528
    if-eqz v1, :cond_19

    .line 529
    .line 530
    const/16 v1, 0x1c

    .line 531
    .line 532
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->disabledReason_:I

    .line 533
    .line 534
    invoke-static {v1, v3}, Lcom/google/protobuf/k;->f(II)I

    .line 535
    .line 536
    .line 537
    move-result v1

    .line 538
    add-int/2addr v0, v1

    .line 539
    :cond_19
    :goto_7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 540
    .line 541
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 542
    .line 543
    .line 544
    move-result v1

    .line 545
    if-ge v2, v1, :cond_1a

    .line 546
    .line 547
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 548
    .line 549
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v1

    .line 553
    check-cast v1, Lcom/google/protobuf/g0;

    .line 554
    .line 555
    const/16 v3, 0x1d

    .line 556
    .line 557
    invoke-static {v3, v1}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 558
    .line 559
    .line 560
    move-result v1

    .line 561
    add-int/2addr v0, v1

    .line 562
    add-int/lit8 v2, v2, 0x1

    .line 563
    .line 564
    goto :goto_7

    .line 565
    :cond_1a
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 566
    .line 567
    const/high16 v2, 0x80000

    .line 568
    .line 569
    and-int/2addr v1, v2

    .line 570
    if-eqz v1, :cond_1b

    .line 571
    .line 572
    const/16 v1, 0x1e

    .line 573
    .line 574
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getProactiveCommandOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 575
    .line 576
    .line 577
    move-result-object v2

    .line 578
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 579
    .line 580
    .line 581
    move-result v1

    .line 582
    add-int/2addr v0, v1

    .line 583
    :cond_1b
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 584
    .line 585
    const/high16 v2, 0x100000

    .line 586
    .line 587
    and-int/2addr v1, v2

    .line 588
    if-eqz v1, :cond_1c

    .line 589
    .line 590
    const/16 v1, 0x1f

    .line 591
    .line 592
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 593
    .line 594
    .line 595
    move-result v1

    .line 596
    add-int/2addr v0, v1

    .line 597
    :cond_1c
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 598
    .line 599
    const/high16 v2, 0x200000

    .line 600
    .line 601
    and-int/2addr v1, v2

    .line 602
    if-eqz v1, :cond_1d

    .line 603
    .line 604
    invoke-static {v4}, Lcom/google/protobuf/k;->i(I)I

    .line 605
    .line 606
    .line 607
    move-result v1

    .line 608
    add-int/2addr v0, v1

    .line 609
    :cond_1d
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 610
    .line 611
    const/high16 v2, 0x400000

    .line 612
    .line 613
    and-int/2addr v1, v2

    .line 614
    if-eqz v1, :cond_1e

    .line 615
    .line 616
    const/16 v1, 0x21

    .line 617
    .line 618
    invoke-static {v1}, Lcom/google/protobuf/k;->i(I)I

    .line 619
    .line 620
    .line 621
    move-result v1

    .line 622
    add-int/2addr v0, v1

    .line 623
    :cond_1e
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 624
    .line 625
    const/high16 v2, 0x800000

    .line 626
    .line 627
    and-int/2addr v1, v2

    .line 628
    if-eqz v1, :cond_1f

    .line 629
    .line 630
    const/16 v1, 0x22

    .line 631
    .line 632
    invoke-static {v1}, Lcom/google/protobuf/k;->i(I)I

    .line 633
    .line 634
    .line 635
    move-result v1

    .line 636
    add-int/2addr v0, v1

    .line 637
    :cond_1f
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 638
    .line 639
    const/high16 v2, 0x1000000

    .line 640
    .line 641
    and-int/2addr v1, v2

    .line 642
    if-eqz v1, :cond_20

    .line 643
    .line 644
    const/16 v1, 0x23

    .line 645
    .line 646
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 647
    .line 648
    .line 649
    move-result v1

    .line 650
    add-int/2addr v0, v1

    .line 651
    :cond_20
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 652
    .line 653
    const/high16 v2, 0x2000000

    .line 654
    .line 655
    and-int/2addr v1, v2

    .line 656
    if-eqz v1, :cond_21

    .line 657
    .line 658
    const/16 v1, 0x24

    .line 659
    .line 660
    invoke-static {v1}, Lcom/google/protobuf/k;->e(I)I

    .line 661
    .line 662
    .line 663
    move-result v1

    .line 664
    add-int/2addr v0, v1

    .line 665
    :cond_21
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 666
    .line 667
    const/high16 v2, 0x4000000

    .line 668
    .line 669
    and-int/2addr v1, v2

    .line 670
    if-eqz v1, :cond_22

    .line 671
    .line 672
    const/16 v1, 0x26

    .line 673
    .line 674
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerStopMode_:I

    .line 675
    .line 676
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->f(II)I

    .line 677
    .line 678
    .line 679
    move-result v1

    .line 680
    add-int/2addr v0, v1

    .line 681
    :cond_22
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 682
    .line 683
    const/high16 v2, 0x8000000

    .line 684
    .line 685
    and-int/2addr v1, v2

    .line 686
    if-eqz v1, :cond_23

    .line 687
    .line 688
    const/16 v1, 0x27

    .line 689
    .line 690
    invoke-static {v1}, Lcom/google/protobuf/k;->e(I)I

    .line 691
    .line 692
    .line 693
    move-result v1

    .line 694
    add-int/2addr v0, v1

    .line 695
    :cond_23
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 696
    .line 697
    const/high16 v2, 0x10000000

    .line 698
    .line 699
    and-int/2addr v1, v2

    .line 700
    if-eqz v1, :cond_24

    .line 701
    .line 702
    const/16 v1, 0x28

    .line 703
    .line 704
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 705
    .line 706
    invoke-static {v1, v2}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 707
    .line 708
    .line 709
    move-result v1

    .line 710
    add-int/2addr v0, v1

    .line 711
    :cond_24
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 712
    .line 713
    .line 714
    move-result-object v1

    .line 715
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 716
    .line 717
    .line 718
    move-result v1

    .line 719
    add-int/2addr v1, v0

    .line 720
    iput v1, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 721
    .line 722
    return v1
.end method

.method public getShuffleMode()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->shuffleMode_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->skipFrequency_:I

    .line 2
    .line 3
    return p0
.end method

.method public getSkipInterval()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->skipInterval_:I

    .line 2
    .line 3
    return p0
.end method

.method public getSleepTimerFireDate()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerFireDate_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSleepTimerStopMode()Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerStopMode_:I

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
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerTime_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSupportedCustomQueueIdentifier(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    return-object p0
.end method

.method public bridge synthetic getSupportedCustomQueueIdentifierList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedCustomQueueIdentifierList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getSupportedInsertionPositions(I)I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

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
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSupportedPlaybackQueueTypes(I)I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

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
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSupportedPlaybackSessionIdentifiers(I)Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;

    .line 8
    .line 9
    return-object p0
.end method

.method public getSupportedPlaybackSessionIdentifiersCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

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

.method public getSupportedPlaybackSessionIdentifiersList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSupportedPlaybackSessionIdentifiersOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoOrBuilder;

    .line 8
    .line 9
    return-object p0
.end method

.method public getSupportedPlaybackSessionIdentifiersOrBuilderList()Ljava/util/List;
    .locals 0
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSupportedPlaybackSessionTypes(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    return-object p0
.end method

.method public bridge synthetic getSupportedPlaybackSessionTypesList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedPlaybackSessionTypesList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getSupportedQueueEndActions(I)Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_converter_:Lcom/google/protobuf/K$h$a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-interface {v0, p0}, Lcom/google/protobuf/K$h$a;->convert(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 16
    .line 17
    return-object p0
.end method

.method public getSupportedQueueEndActionsCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_:Ljava/util/List;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_:Ljava/util/List;

    .line 4
    .line 5
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_converter_:Lcom/google/protobuf/K$h$a;

    .line 6
    .line 7
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/K$h;-><init>(Ljava/util/List;Lcom/google/protobuf/K$h$a;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public getSupportedRate(I)F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedRate_:Lcom/google/protobuf/K$f;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedRate_:Lcom/google/protobuf/K$f;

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
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTailInsertionContentItemID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->tailInsertionContentItemID_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getTailInsertionContentItemIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->tailInsertionContentItemID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->tailInsertionContentItemID_:Ljava/lang/Object;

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

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUpNextItemCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->upNextItemCount_:I

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlActive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlActive_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlContinuous()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlContinuous_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlLevel()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlLevel_:F

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlMaxLevel()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlMaxLevel_:F

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlMinLevel()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlMinLevel_:F

    .line 2
    .line 3
    return p0
.end method

.method public hasActive()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasCommand()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x20000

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x40000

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasLocalizedTitle()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasMaximumRating()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasMinimumRating()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasNumAvailableSkips()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasPlaybackSessionIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x10000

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasPresentationStyle()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasProactiveCommandOptions()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasRepeatMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasShuffleMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x100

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasSkipInterval()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasSleepTimerFireDate()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x8000000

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

.method public hasSleepTimerStopMode()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasSleepTimerTime()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x2000000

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

.method public hasTailInsertionContentItemID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasUpNextItemCount()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasVocalsControlActive()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasVocalsControlContinuous()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hasVocalsControlLevel()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x200000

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x400000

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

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

.method public hashCode()I
    .locals 6

    .line 1
    iget v0, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    add-int/lit16 v0, v0, 0x30b

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasCommand()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/16 v2, 0x35

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/16 v1, 0x25

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->command_:I

    .line 32
    .line 33
    add-int/2addr v0, v1

    .line 34
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasEnabled()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    const/16 v1, 0x25

    .line 41
    .line 42
    const/4 v3, 0x2

    .line 43
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getEnabled()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    add-int/2addr v0, v1

    .line 56
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasActive()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_3

    .line 61
    .line 62
    const/16 v1, 0x25

    .line 63
    .line 64
    const/4 v3, 0x3

    .line 65
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getActive()Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    add-int/2addr v0, v1

    .line 78
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPreferredIntervalCount()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-lez v1, :cond_4

    .line 83
    .line 84
    const/16 v1, 0x25

    .line 85
    .line 86
    const/4 v3, 0x4

    .line 87
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPreferredIntervalList()Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    add-int/2addr v0, v1

    .line 100
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasLocalizedTitle()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_5

    .line 105
    .line 106
    const/16 v1, 0x25

    .line 107
    .line 108
    const/4 v3, 0x5

    .line 109
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getLocalizedTitle()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    add-int/2addr v0, v1

    .line 122
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasLocalizedShortTitle()Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-eqz v1, :cond_6

    .line 127
    .line 128
    const/16 v1, 0x25

    .line 129
    .line 130
    const/16 v3, 0x9

    .line 131
    .line 132
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getLocalizedShortTitle()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    add-int/2addr v0, v1

    .line 145
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasMinimumRating()Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-eqz v1, :cond_7

    .line 150
    .line 151
    const/16 v1, 0x25

    .line 152
    .line 153
    const/4 v3, 0x6

    .line 154
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getMinimumRating()F

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    add-int/2addr v0, v1

    .line 167
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasMaximumRating()Z

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    if-eqz v1, :cond_8

    .line 172
    .line 173
    const/16 v1, 0x25

    .line 174
    .line 175
    const/4 v3, 0x7

    .line 176
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getMaximumRating()F

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    add-int/2addr v0, v1

    .line 189
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedRateCount()I

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-lez v1, :cond_9

    .line 194
    .line 195
    const/16 v1, 0x25

    .line 196
    .line 197
    const/16 v3, 0x8

    .line 198
    .line 199
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedRateList()Ljava/util/List;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    add-int/2addr v0, v1

    .line 212
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasRepeatMode()Z

    .line 213
    .line 214
    .line 215
    move-result v1

    .line 216
    if-eqz v1, :cond_a

    .line 217
    .line 218
    const/16 v1, 0x25

    .line 219
    .line 220
    const/16 v3, 0xa

    .line 221
    .line 222
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->repeatMode_:I

    .line 227
    .line 228
    add-int/2addr v0, v1

    .line 229
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasShuffleMode()Z

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    if-eqz v1, :cond_b

    .line 234
    .line 235
    const/16 v1, 0x25

    .line 236
    .line 237
    const/16 v3, 0xb

    .line 238
    .line 239
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->shuffleMode_:I

    .line 244
    .line 245
    add-int/2addr v0, v1

    .line 246
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasPresentationStyle()Z

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    if-eqz v1, :cond_c

    .line 251
    .line 252
    const/16 v1, 0x25

    .line 253
    .line 254
    const/16 v3, 0xc

    .line 255
    .line 256
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 257
    .line 258
    .line 259
    move-result v0

    .line 260
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPresentationStyle()I

    .line 261
    .line 262
    .line 263
    move-result v1

    .line 264
    add-int/2addr v0, v1

    .line 265
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSkipInterval()Z

    .line 266
    .line 267
    .line 268
    move-result v1

    .line 269
    if-eqz v1, :cond_d

    .line 270
    .line 271
    const/16 v1, 0x25

    .line 272
    .line 273
    const/16 v3, 0xd

    .line 274
    .line 275
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSkipInterval()I

    .line 280
    .line 281
    .line 282
    move-result v1

    .line 283
    add-int/2addr v0, v1

    .line 284
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasNumAvailableSkips()Z

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    if-eqz v1, :cond_e

    .line 289
    .line 290
    const/16 v1, 0x25

    .line 291
    .line 292
    const/16 v3, 0xe

    .line 293
    .line 294
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 295
    .line 296
    .line 297
    move-result v0

    .line 298
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getNumAvailableSkips()I

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    add-int/2addr v0, v1

    .line 303
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSkipFrequency()Z

    .line 304
    .line 305
    .line 306
    move-result v1

    .line 307
    if-eqz v1, :cond_f

    .line 308
    .line 309
    const/16 v1, 0x25

    .line 310
    .line 311
    const/16 v3, 0xf

    .line 312
    .line 313
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSkipFrequency()I

    .line 318
    .line 319
    .line 320
    move-result v1

    .line 321
    add-int/2addr v0, v1

    .line 322
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasCanScrub()Z

    .line 323
    .line 324
    .line 325
    move-result v1

    .line 326
    if-eqz v1, :cond_10

    .line 327
    .line 328
    const/16 v1, 0x25

    .line 329
    .line 330
    const/16 v3, 0x10

    .line 331
    .line 332
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 333
    .line 334
    .line 335
    move-result v0

    .line 336
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getCanScrub()I

    .line 337
    .line 338
    .line 339
    move-result v1

    .line 340
    add-int/2addr v0, v1

    .line 341
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedPlaybackQueueTypesCount()I

    .line 342
    .line 343
    .line 344
    move-result v1

    .line 345
    if-lez v1, :cond_11

    .line 346
    .line 347
    const/16 v1, 0x25

    .line 348
    .line 349
    const/16 v3, 0x11

    .line 350
    .line 351
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 352
    .line 353
    .line 354
    move-result v0

    .line 355
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedPlaybackQueueTypesList()Ljava/util/List;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 360
    .line 361
    .line 362
    move-result v1

    .line 363
    add-int/2addr v0, v1

    .line 364
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedCustomQueueIdentifierCount()I

    .line 365
    .line 366
    .line 367
    move-result v1

    .line 368
    if-lez v1, :cond_12

    .line 369
    .line 370
    const/16 v1, 0x25

    .line 371
    .line 372
    const/16 v3, 0x12

    .line 373
    .line 374
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 375
    .line 376
    .line 377
    move-result v0

    .line 378
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedCustomQueueIdentifierList()Lcom/google/protobuf/w0;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 383
    .line 384
    .line 385
    move-result v1

    .line 386
    add-int/2addr v0, v1

    .line 387
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedInsertionPositionsCount()I

    .line 388
    .line 389
    .line 390
    move-result v1

    .line 391
    if-lez v1, :cond_13

    .line 392
    .line 393
    const/16 v1, 0x25

    .line 394
    .line 395
    const/16 v3, 0x13

    .line 396
    .line 397
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 398
    .line 399
    .line 400
    move-result v0

    .line 401
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedInsertionPositionsList()Ljava/util/List;

    .line 402
    .line 403
    .line 404
    move-result-object v1

    .line 405
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 406
    .line 407
    .line 408
    move-result v1

    .line 409
    add-int/2addr v0, v1

    .line 410
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasUpNextItemCount()Z

    .line 411
    .line 412
    .line 413
    move-result v1

    .line 414
    if-eqz v1, :cond_14

    .line 415
    .line 416
    const/16 v1, 0x25

    .line 417
    .line 418
    const/16 v3, 0x15

    .line 419
    .line 420
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 421
    .line 422
    .line 423
    move-result v0

    .line 424
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getUpNextItemCount()I

    .line 425
    .line 426
    .line 427
    move-result v1

    .line 428
    add-int/2addr v0, v1

    .line 429
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasPreferredPlaybackRate()Z

    .line 430
    .line 431
    .line 432
    move-result v1

    .line 433
    if-eqz v1, :cond_15

    .line 434
    .line 435
    const/16 v1, 0x25

    .line 436
    .line 437
    const/16 v3, 0x16

    .line 438
    .line 439
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 440
    .line 441
    .line 442
    move-result v0

    .line 443
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPreferredPlaybackRate()F

    .line 444
    .line 445
    .line 446
    move-result v1

    .line 447
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 448
    .line 449
    .line 450
    move-result v1

    .line 451
    add-int/2addr v0, v1

    .line 452
    :cond_15
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedPlaybackSessionTypesCount()I

    .line 453
    .line 454
    .line 455
    move-result v1

    .line 456
    if-lez v1, :cond_16

    .line 457
    .line 458
    const/16 v1, 0x25

    .line 459
    .line 460
    const/16 v3, 0x17

    .line 461
    .line 462
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 463
    .line 464
    .line 465
    move-result v0

    .line 466
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedPlaybackSessionTypesList()Lcom/google/protobuf/w0;

    .line 467
    .line 468
    .line 469
    move-result-object v1

    .line 470
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 471
    .line 472
    .line 473
    move-result v1

    .line 474
    add-int/2addr v0, v1

    .line 475
    :cond_16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getCurrentPlaybackSessionTypesCount()I

    .line 476
    .line 477
    .line 478
    move-result v1

    .line 479
    if-lez v1, :cond_17

    .line 480
    .line 481
    const/16 v1, 0x25

    .line 482
    .line 483
    const/16 v3, 0x18

    .line 484
    .line 485
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 486
    .line 487
    .line 488
    move-result v0

    .line 489
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getCurrentPlaybackSessionTypesList()Lcom/google/protobuf/w0;

    .line 490
    .line 491
    .line 492
    move-result-object v1

    .line 493
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 494
    .line 495
    .line 496
    move-result v1

    .line 497
    add-int/2addr v0, v1

    .line 498
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasPlaybackSessionIdentifier()Z

    .line 499
    .line 500
    .line 501
    move-result v1

    .line 502
    if-eqz v1, :cond_18

    .line 503
    .line 504
    const/16 v1, 0x25

    .line 505
    .line 506
    const/16 v3, 0x19

    .line 507
    .line 508
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 509
    .line 510
    .line 511
    move-result v0

    .line 512
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getPlaybackSessionIdentifier()Ljava/lang/String;

    .line 513
    .line 514
    .line 515
    move-result-object v1

    .line 516
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 517
    .line 518
    .line 519
    move-result v1

    .line 520
    add-int/2addr v0, v1

    .line 521
    :cond_18
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasCurrentQueueEndAction()Z

    .line 522
    .line 523
    .line 524
    move-result v1

    .line 525
    if-eqz v1, :cond_19

    .line 526
    .line 527
    const/16 v1, 0x25

    .line 528
    .line 529
    const/16 v3, 0x1a

    .line 530
    .line 531
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 532
    .line 533
    .line 534
    move-result v0

    .line 535
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentQueueEndAction_:I

    .line 536
    .line 537
    add-int/2addr v0, v1

    .line 538
    :cond_19
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedQueueEndActionsCount()I

    .line 539
    .line 540
    .line 541
    move-result v1

    .line 542
    if-lez v1, :cond_1a

    .line 543
    .line 544
    const/16 v1, 0x25

    .line 545
    .line 546
    const/16 v3, 0x1b

    .line 547
    .line 548
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 549
    .line 550
    .line 551
    move-result v0

    .line 552
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_:Ljava/util/List;

    .line 553
    .line 554
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 555
    .line 556
    .line 557
    move-result v1

    .line 558
    add-int/2addr v0, v1

    .line 559
    :cond_1a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasDisabledReason()Z

    .line 560
    .line 561
    .line 562
    move-result v1

    .line 563
    if-eqz v1, :cond_1b

    .line 564
    .line 565
    const/16 v1, 0x25

    .line 566
    .line 567
    const/16 v3, 0x1c

    .line 568
    .line 569
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 570
    .line 571
    .line 572
    move-result v0

    .line 573
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->disabledReason_:I

    .line 574
    .line 575
    add-int/2addr v0, v1

    .line 576
    :cond_1b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedPlaybackSessionIdentifiersCount()I

    .line 577
    .line 578
    .line 579
    move-result v1

    .line 580
    const/16 v3, 0x1d

    .line 581
    .line 582
    if-lez v1, :cond_1c

    .line 583
    .line 584
    const/16 v1, 0x25

    .line 585
    .line 586
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 587
    .line 588
    .line 589
    move-result v0

    .line 590
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSupportedPlaybackSessionIdentifiersList()Ljava/util/List;

    .line 591
    .line 592
    .line 593
    move-result-object v1

    .line 594
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 595
    .line 596
    .line 597
    move-result v1

    .line 598
    add-int/2addr v0, v1

    .line 599
    :cond_1c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasProactiveCommandOptions()Z

    .line 600
    .line 601
    .line 602
    move-result v1

    .line 603
    if-eqz v1, :cond_1d

    .line 604
    .line 605
    const/16 v1, 0x25

    .line 606
    .line 607
    const/16 v4, 0x1e

    .line 608
    .line 609
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 610
    .line 611
    .line 612
    move-result v0

    .line 613
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getProactiveCommandOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 614
    .line 615
    .line 616
    move-result-object v1

    .line 617
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hashCode()I

    .line 618
    .line 619
    .line 620
    move-result v1

    .line 621
    add-int/2addr v0, v1

    .line 622
    :cond_1d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlActive()Z

    .line 623
    .line 624
    .line 625
    move-result v1

    .line 626
    if-eqz v1, :cond_1e

    .line 627
    .line 628
    const/16 v1, 0x25

    .line 629
    .line 630
    const/16 v4, 0x1f

    .line 631
    .line 632
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 633
    .line 634
    .line 635
    move-result v0

    .line 636
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlActive()Z

    .line 637
    .line 638
    .line 639
    move-result v1

    .line 640
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 641
    .line 642
    .line 643
    move-result v1

    .line 644
    add-int/2addr v0, v1

    .line 645
    :cond_1e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlLevel()Z

    .line 646
    .line 647
    .line 648
    move-result v1

    .line 649
    if-eqz v1, :cond_1f

    .line 650
    .line 651
    const/16 v1, 0x25

    .line 652
    .line 653
    const/16 v4, 0x20

    .line 654
    .line 655
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 656
    .line 657
    .line 658
    move-result v0

    .line 659
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlLevel()F

    .line 660
    .line 661
    .line 662
    move-result v1

    .line 663
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 664
    .line 665
    .line 666
    move-result v1

    .line 667
    add-int/2addr v0, v1

    .line 668
    :cond_1f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlMaxLevel()Z

    .line 669
    .line 670
    .line 671
    move-result v1

    .line 672
    if-eqz v1, :cond_20

    .line 673
    .line 674
    const/16 v1, 0x25

    .line 675
    .line 676
    const/16 v4, 0x21

    .line 677
    .line 678
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 679
    .line 680
    .line 681
    move-result v0

    .line 682
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlMaxLevel()F

    .line 683
    .line 684
    .line 685
    move-result v1

    .line 686
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 687
    .line 688
    .line 689
    move-result v1

    .line 690
    add-int/2addr v0, v1

    .line 691
    :cond_20
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlMinLevel()Z

    .line 692
    .line 693
    .line 694
    move-result v1

    .line 695
    if-eqz v1, :cond_21

    .line 696
    .line 697
    const/16 v1, 0x25

    .line 698
    .line 699
    const/16 v4, 0x22

    .line 700
    .line 701
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 702
    .line 703
    .line 704
    move-result v0

    .line 705
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlMinLevel()F

    .line 706
    .line 707
    .line 708
    move-result v1

    .line 709
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 710
    .line 711
    .line 712
    move-result v1

    .line 713
    add-int/2addr v0, v1

    .line 714
    :cond_21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasVocalsControlContinuous()Z

    .line 715
    .line 716
    .line 717
    move-result v1

    .line 718
    if-eqz v1, :cond_22

    .line 719
    .line 720
    const/16 v1, 0x25

    .line 721
    .line 722
    const/16 v4, 0x23

    .line 723
    .line 724
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 725
    .line 726
    .line 727
    move-result v0

    .line 728
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getVocalsControlContinuous()Z

    .line 729
    .line 730
    .line 731
    move-result v1

    .line 732
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 733
    .line 734
    .line 735
    move-result v1

    .line 736
    add-int/2addr v0, v1

    .line 737
    :cond_22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSleepTimerTime()Z

    .line 738
    .line 739
    .line 740
    move-result v1

    .line 741
    if-eqz v1, :cond_23

    .line 742
    .line 743
    const/16 v1, 0x25

    .line 744
    .line 745
    const/16 v4, 0x24

    .line 746
    .line 747
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 748
    .line 749
    .line 750
    move-result v0

    .line 751
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSleepTimerTime()D

    .line 752
    .line 753
    .line 754
    move-result-wide v4

    .line 755
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 756
    .line 757
    .line 758
    move-result-wide v4

    .line 759
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 760
    .line 761
    .line 762
    move-result v1

    .line 763
    add-int/2addr v0, v1

    .line 764
    :cond_23
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSleepTimerStopMode()Z

    .line 765
    .line 766
    .line 767
    move-result v1

    .line 768
    if-eqz v1, :cond_24

    .line 769
    .line 770
    const/16 v1, 0x25

    .line 771
    .line 772
    const/16 v4, 0x26

    .line 773
    .line 774
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 775
    .line 776
    .line 777
    move-result v0

    .line 778
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerStopMode_:I

    .line 779
    .line 780
    add-int/2addr v0, v1

    .line 781
    :cond_24
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasSleepTimerFireDate()Z

    .line 782
    .line 783
    .line 784
    move-result v1

    .line 785
    if-eqz v1, :cond_25

    .line 786
    .line 787
    const/16 v1, 0x25

    .line 788
    .line 789
    const/16 v4, 0x27

    .line 790
    .line 791
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 792
    .line 793
    .line 794
    move-result v0

    .line 795
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getSleepTimerFireDate()D

    .line 796
    .line 797
    .line 798
    move-result-wide v4

    .line 799
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 800
    .line 801
    .line 802
    move-result-wide v4

    .line 803
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 804
    .line 805
    .line 806
    move-result v1

    .line 807
    add-int/2addr v0, v1

    .line 808
    :cond_25
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasTailInsertionContentItemID()Z

    .line 809
    .line 810
    .line 811
    move-result v1

    .line 812
    if-eqz v1, :cond_26

    .line 813
    .line 814
    const/16 v1, 0x25

    .line 815
    .line 816
    const/16 v4, 0x28

    .line 817
    .line 818
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 819
    .line 820
    .line 821
    move-result v0

    .line 822
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getTailInsertionContentItemID()Ljava/lang/String;

    .line 823
    .line 824
    .line 825
    move-result-object v1

    .line 826
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 827
    .line 828
    .line 829
    move-result v1

    .line 830
    add-int/2addr v0, v1

    .line 831
    :cond_26
    mul-int/2addr v0, v3

    .line 832
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 833
    .line 834
    .line 835
    move-result-object v1

    .line 836
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 837
    .line 838
    .line 839
    move-result v1

    .line 840
    add-int/2addr v1, v0

    .line 841
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 842
    .line 843
    return v1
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
    .locals 3

    .line 1
    iget-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->memoizedIsInitialized:B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v2, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->hasProactiveCommandOptions()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getProactiveCommandOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->isInitialized()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    iput-byte v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->memoizedIsInitialized:B

    .line 28
    .line 29
    return v2

    .line 30
    :cond_2
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->memoizedIsInitialized:B

    .line 31
    .line 32
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public writeTo(Lcom/google/protobuf/k;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->command_:I

    .line 8
    .line 9
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    and-int/2addr v0, v1

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->enabled_:Z

    .line 19
    .line 20
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->x(IZ)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    and-int/2addr v0, v1

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    const/4 v0, 0x3

    .line 30
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->active_:Z

    .line 31
    .line 32
    invoke-virtual {p1, v0, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 33
    .line 34
    .line 35
    :cond_2
    const/4 v0, 0x0

    .line 36
    move v2, v0

    .line 37
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 38
    .line 39
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-ge v2, v3, :cond_3

    .line 44
    .line 45
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->preferredInterval_:Lcom/google/protobuf/K$b;

    .line 46
    .line 47
    check-cast v3, Lcom/google/protobuf/r;

    .line 48
    .line 49
    invoke-virtual {v3, v2}, Lcom/google/protobuf/r;->f(I)V

    .line 50
    .line 51
    .line 52
    iget-object v3, v3, Lcom/google/protobuf/r;->b:[D

    .line 53
    .line 54
    aget-wide v3, v3, v2

    .line 55
    .line 56
    invoke-virtual {p1, v1, v3, v4}, Lcom/google/protobuf/k;->B(ID)V

    .line 57
    .line 58
    .line 59
    add-int/lit8 v2, v2, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 63
    .line 64
    const/16 v2, 0x8

    .line 65
    .line 66
    and-int/2addr v1, v2

    .line 67
    if-eqz v1, :cond_4

    .line 68
    .line 69
    const/4 v1, 0x5

    .line 70
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedTitle_:Ljava/lang/Object;

    .line 71
    .line 72
    invoke-static {p1, v1, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 76
    .line 77
    const/16 v3, 0x20

    .line 78
    .line 79
    and-int/2addr v1, v3

    .line 80
    if-eqz v1, :cond_5

    .line 81
    .line 82
    const/4 v1, 0x6

    .line 83
    iget v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->minimumRating_:F

    .line 84
    .line 85
    invoke-virtual {p1, v4, v1}, Lcom/google/protobuf/k;->G(FI)V

    .line 86
    .line 87
    .line 88
    :cond_5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 89
    .line 90
    and-int/lit8 v1, v1, 0x40

    .line 91
    .line 92
    if-eqz v1, :cond_6

    .line 93
    .line 94
    const/4 v1, 0x7

    .line 95
    iget v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->maximumRating_:F

    .line 96
    .line 97
    invoke-virtual {p1, v4, v1}, Lcom/google/protobuf/k;->G(FI)V

    .line 98
    .line 99
    .line 100
    :cond_6
    move v1, v0

    .line 101
    :goto_1
    iget-object v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 102
    .line 103
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-ge v1, v4, :cond_7

    .line 108
    .line 109
    iget-object v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedRate_:Lcom/google/protobuf/K$f;

    .line 110
    .line 111
    check-cast v4, Lcom/google/protobuf/F;

    .line 112
    .line 113
    invoke-virtual {v4, v1}, Lcom/google/protobuf/F;->f(I)V

    .line 114
    .line 115
    .line 116
    iget-object v4, v4, Lcom/google/protobuf/F;->b:[F

    .line 117
    .line 118
    aget v4, v4, v1

    .line 119
    .line 120
    invoke-virtual {p1, v4, v2}, Lcom/google/protobuf/k;->G(FI)V

    .line 121
    .line 122
    .line 123
    add-int/lit8 v1, v1, 0x1

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 127
    .line 128
    const/16 v2, 0x10

    .line 129
    .line 130
    and-int/2addr v1, v2

    .line 131
    if-eqz v1, :cond_8

    .line 132
    .line 133
    const/16 v1, 0x9

    .line 134
    .line 135
    iget-object v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->localizedShortTitle_:Ljava/lang/Object;

    .line 136
    .line 137
    invoke-static {p1, v1, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_8
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 141
    .line 142
    and-int/lit16 v1, v1, 0x80

    .line 143
    .line 144
    if-eqz v1, :cond_9

    .line 145
    .line 146
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->repeatMode_:I

    .line 147
    .line 148
    const/16 v4, 0xa

    .line 149
    .line 150
    invoke-virtual {p1, v4, v1}, Lcom/google/protobuf/k;->H(II)V

    .line 151
    .line 152
    .line 153
    :cond_9
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 154
    .line 155
    and-int/lit16 v1, v1, 0x100

    .line 156
    .line 157
    if-eqz v1, :cond_a

    .line 158
    .line 159
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->shuffleMode_:I

    .line 160
    .line 161
    const/16 v4, 0xb

    .line 162
    .line 163
    invoke-virtual {p1, v4, v1}, Lcom/google/protobuf/k;->H(II)V

    .line 164
    .line 165
    .line 166
    :cond_a
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 167
    .line 168
    and-int/lit16 v1, v1, 0x200

    .line 169
    .line 170
    if-eqz v1, :cond_b

    .line 171
    .line 172
    const/16 v1, 0xc

    .line 173
    .line 174
    iget v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->presentationStyle_:I

    .line 175
    .line 176
    invoke-virtual {p1, v1, v4}, Lcom/google/protobuf/k;->H(II)V

    .line 177
    .line 178
    .line 179
    :cond_b
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 180
    .line 181
    and-int/lit16 v1, v1, 0x400

    .line 182
    .line 183
    if-eqz v1, :cond_c

    .line 184
    .line 185
    const/16 v1, 0xd

    .line 186
    .line 187
    iget v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->skipInterval_:I

    .line 188
    .line 189
    invoke-virtual {p1, v1, v4}, Lcom/google/protobuf/k;->H(II)V

    .line 190
    .line 191
    .line 192
    :cond_c
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 193
    .line 194
    and-int/lit16 v1, v1, 0x800

    .line 195
    .line 196
    if-eqz v1, :cond_d

    .line 197
    .line 198
    const/16 v1, 0xe

    .line 199
    .line 200
    iget v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->numAvailableSkips_:I

    .line 201
    .line 202
    invoke-virtual {p1, v1, v4}, Lcom/google/protobuf/k;->H(II)V

    .line 203
    .line 204
    .line 205
    :cond_d
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 206
    .line 207
    and-int/lit16 v1, v1, 0x1000

    .line 208
    .line 209
    if-eqz v1, :cond_e

    .line 210
    .line 211
    const/16 v1, 0xf

    .line 212
    .line 213
    iget v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->skipFrequency_:I

    .line 214
    .line 215
    invoke-virtual {p1, v1, v4}, Lcom/google/protobuf/k;->H(II)V

    .line 216
    .line 217
    .line 218
    :cond_e
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 219
    .line 220
    and-int/lit16 v1, v1, 0x2000

    .line 221
    .line 222
    if-eqz v1, :cond_f

    .line 223
    .line 224
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->canScrub_:I

    .line 225
    .line 226
    invoke-virtual {p1, v2, v1}, Lcom/google/protobuf/k;->H(II)V

    .line 227
    .line 228
    .line 229
    :cond_f
    move v1, v0

    .line 230
    :goto_2
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 231
    .line 232
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 233
    .line 234
    .line 235
    move-result v2

    .line 236
    if-ge v1, v2, :cond_10

    .line 237
    .line 238
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackQueueTypes_:Lcom/google/protobuf/K$g;

    .line 239
    .line 240
    check-cast v2, Lcom/google/protobuf/J;

    .line 241
    .line 242
    invoke-virtual {v2, v1}, Lcom/google/protobuf/J;->g(I)I

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    const/16 v4, 0x11

    .line 247
    .line 248
    invoke-virtual {p1, v4, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 249
    .line 250
    .line 251
    add-int/lit8 v1, v1, 0x1

    .line 252
    .line 253
    goto :goto_2

    .line 254
    :cond_10
    move v1, v0

    .line 255
    :goto_3
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 256
    .line 257
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 258
    .line 259
    .line 260
    move-result v2

    .line 261
    if-ge v1, v2, :cond_11

    .line 262
    .line 263
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedCustomQueueIdentifier_:Lcom/google/protobuf/Q;

    .line 264
    .line 265
    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v2

    .line 269
    const/16 v4, 0x12

    .line 270
    .line 271
    invoke-static {p1, v4, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    add-int/lit8 v1, v1, 0x1

    .line 275
    .line 276
    goto :goto_3

    .line 277
    :cond_11
    move v1, v0

    .line 278
    :goto_4
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 279
    .line 280
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 281
    .line 282
    .line 283
    move-result v2

    .line 284
    if-ge v1, v2, :cond_12

    .line 285
    .line 286
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedInsertionPositions_:Lcom/google/protobuf/K$g;

    .line 287
    .line 288
    check-cast v2, Lcom/google/protobuf/J;

    .line 289
    .line 290
    invoke-virtual {v2, v1}, Lcom/google/protobuf/J;->g(I)I

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    const/16 v4, 0x13

    .line 295
    .line 296
    invoke-virtual {p1, v4, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 297
    .line 298
    .line 299
    add-int/lit8 v1, v1, 0x1

    .line 300
    .line 301
    goto :goto_4

    .line 302
    :cond_12
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 303
    .line 304
    and-int/lit16 v1, v1, 0x4000

    .line 305
    .line 306
    if-eqz v1, :cond_13

    .line 307
    .line 308
    const/16 v1, 0x15

    .line 309
    .line 310
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->upNextItemCount_:I

    .line 311
    .line 312
    invoke-virtual {p1, v1, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 313
    .line 314
    .line 315
    :cond_13
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 316
    .line 317
    const v2, 0x8000

    .line 318
    .line 319
    .line 320
    and-int/2addr v1, v2

    .line 321
    if-eqz v1, :cond_14

    .line 322
    .line 323
    const/16 v1, 0x16

    .line 324
    .line 325
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->preferredPlaybackRate_:F

    .line 326
    .line 327
    invoke-virtual {p1, v2, v1}, Lcom/google/protobuf/k;->G(FI)V

    .line 328
    .line 329
    .line 330
    :cond_14
    move v1, v0

    .line 331
    :goto_5
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 332
    .line 333
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    if-ge v1, v2, :cond_15

    .line 338
    .line 339
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 340
    .line 341
    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v2

    .line 345
    const/16 v4, 0x17

    .line 346
    .line 347
    invoke-static {p1, v4, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 348
    .line 349
    .line 350
    add-int/lit8 v1, v1, 0x1

    .line 351
    .line 352
    goto :goto_5

    .line 353
    :cond_15
    move v1, v0

    .line 354
    :goto_6
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 355
    .line 356
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 357
    .line 358
    .line 359
    move-result v2

    .line 360
    if-ge v1, v2, :cond_16

    .line 361
    .line 362
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentPlaybackSessionTypes_:Lcom/google/protobuf/Q;

    .line 363
    .line 364
    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    const/16 v4, 0x18

    .line 369
    .line 370
    invoke-static {p1, v4, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    add-int/lit8 v1, v1, 0x1

    .line 374
    .line 375
    goto :goto_6

    .line 376
    :cond_16
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 377
    .line 378
    const/high16 v2, 0x10000

    .line 379
    .line 380
    and-int/2addr v1, v2

    .line 381
    if-eqz v1, :cond_17

    .line 382
    .line 383
    const/16 v1, 0x19

    .line 384
    .line 385
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 386
    .line 387
    invoke-static {p1, v1, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 388
    .line 389
    .line 390
    :cond_17
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 391
    .line 392
    const/high16 v2, 0x20000

    .line 393
    .line 394
    and-int/2addr v1, v2

    .line 395
    if-eqz v1, :cond_18

    .line 396
    .line 397
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->currentQueueEndAction_:I

    .line 398
    .line 399
    const/16 v2, 0x1a

    .line 400
    .line 401
    invoke-virtual {p1, v2, v1}, Lcom/google/protobuf/k;->H(II)V

    .line 402
    .line 403
    .line 404
    :cond_18
    move v1, v0

    .line 405
    :goto_7
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_:Ljava/util/List;

    .line 406
    .line 407
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 408
    .line 409
    .line 410
    move-result v2

    .line 411
    if-ge v1, v2, :cond_19

    .line 412
    .line 413
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedQueueEndActions_:Ljava/util/List;

    .line 414
    .line 415
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v2

    .line 419
    check-cast v2, Ljava/lang/Integer;

    .line 420
    .line 421
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 422
    .line 423
    .line 424
    move-result v2

    .line 425
    const/16 v4, 0x1b

    .line 426
    .line 427
    invoke-virtual {p1, v4, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 428
    .line 429
    .line 430
    add-int/lit8 v1, v1, 0x1

    .line 431
    .line 432
    goto :goto_7

    .line 433
    :cond_19
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 434
    .line 435
    const/high16 v2, 0x40000

    .line 436
    .line 437
    and-int/2addr v1, v2

    .line 438
    if-eqz v1, :cond_1a

    .line 439
    .line 440
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->disabledReason_:I

    .line 441
    .line 442
    const/16 v2, 0x1c

    .line 443
    .line 444
    invoke-virtual {p1, v2, v1}, Lcom/google/protobuf/k;->H(II)V

    .line 445
    .line 446
    .line 447
    :cond_1a
    :goto_8
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 448
    .line 449
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 450
    .line 451
    .line 452
    move-result v1

    .line 453
    if-ge v0, v1, :cond_1b

    .line 454
    .line 455
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->supportedPlaybackSessionIdentifiers_:Ljava/util/List;

    .line 456
    .line 457
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 458
    .line 459
    .line 460
    move-result-object v1

    .line 461
    check-cast v1, Lcom/google/protobuf/g0;

    .line 462
    .line 463
    const/16 v2, 0x1d

    .line 464
    .line 465
    invoke-virtual {p1, v2, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 466
    .line 467
    .line 468
    add-int/lit8 v0, v0, 0x1

    .line 469
    .line 470
    goto :goto_8

    .line 471
    :cond_1b
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 472
    .line 473
    const/high16 v1, 0x80000

    .line 474
    .line 475
    and-int/2addr v0, v1

    .line 476
    if-eqz v0, :cond_1c

    .line 477
    .line 478
    const/16 v0, 0x1e

    .line 479
    .line 480
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getProactiveCommandOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 481
    .line 482
    .line 483
    move-result-object v1

    .line 484
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 485
    .line 486
    .line 487
    :cond_1c
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 488
    .line 489
    const/high16 v1, 0x100000

    .line 490
    .line 491
    and-int/2addr v0, v1

    .line 492
    if-eqz v0, :cond_1d

    .line 493
    .line 494
    const/16 v0, 0x1f

    .line 495
    .line 496
    iget-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlActive_:Z

    .line 497
    .line 498
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->x(IZ)V

    .line 499
    .line 500
    .line 501
    :cond_1d
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 502
    .line 503
    const/high16 v1, 0x200000

    .line 504
    .line 505
    and-int/2addr v0, v1

    .line 506
    if-eqz v0, :cond_1e

    .line 507
    .line 508
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlLevel_:F

    .line 509
    .line 510
    invoke-virtual {p1, v0, v3}, Lcom/google/protobuf/k;->G(FI)V

    .line 511
    .line 512
    .line 513
    :cond_1e
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 514
    .line 515
    const/high16 v1, 0x400000

    .line 516
    .line 517
    and-int/2addr v0, v1

    .line 518
    if-eqz v0, :cond_1f

    .line 519
    .line 520
    const/16 v0, 0x21

    .line 521
    .line 522
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlMaxLevel_:F

    .line 523
    .line 524
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->G(FI)V

    .line 525
    .line 526
    .line 527
    :cond_1f
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 528
    .line 529
    const/high16 v1, 0x800000

    .line 530
    .line 531
    and-int/2addr v0, v1

    .line 532
    if-eqz v0, :cond_20

    .line 533
    .line 534
    const/16 v0, 0x22

    .line 535
    .line 536
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlMinLevel_:F

    .line 537
    .line 538
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->G(FI)V

    .line 539
    .line 540
    .line 541
    :cond_20
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 542
    .line 543
    const/high16 v1, 0x1000000

    .line 544
    .line 545
    and-int/2addr v0, v1

    .line 546
    if-eqz v0, :cond_21

    .line 547
    .line 548
    const/16 v0, 0x23

    .line 549
    .line 550
    iget-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->vocalsControlContinuous_:Z

    .line 551
    .line 552
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->x(IZ)V

    .line 553
    .line 554
    .line 555
    :cond_21
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 556
    .line 557
    const/high16 v1, 0x2000000

    .line 558
    .line 559
    and-int/2addr v0, v1

    .line 560
    if-eqz v0, :cond_22

    .line 561
    .line 562
    const/16 v0, 0x24

    .line 563
    .line 564
    iget-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerTime_:D

    .line 565
    .line 566
    invoke-virtual {p1, v0, v1, v2}, Lcom/google/protobuf/k;->B(ID)V

    .line 567
    .line 568
    .line 569
    :cond_22
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 570
    .line 571
    const/high16 v1, 0x4000000

    .line 572
    .line 573
    and-int/2addr v0, v1

    .line 574
    if-eqz v0, :cond_23

    .line 575
    .line 576
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerStopMode_:I

    .line 577
    .line 578
    const/16 v1, 0x26

    .line 579
    .line 580
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 581
    .line 582
    .line 583
    :cond_23
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 584
    .line 585
    const/high16 v1, 0x8000000

    .line 586
    .line 587
    and-int/2addr v0, v1

    .line 588
    if-eqz v0, :cond_24

    .line 589
    .line 590
    const/16 v0, 0x27

    .line 591
    .line 592
    iget-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->sleepTimerFireDate_:D

    .line 593
    .line 594
    invoke-virtual {p1, v0, v1, v2}, Lcom/google/protobuf/k;->B(ID)V

    .line 595
    .line 596
    .line 597
    :cond_24
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->bitField0_:I

    .line 598
    .line 599
    const/high16 v1, 0x10000000

    .line 600
    .line 601
    and-int/2addr v0, v1

    .line 602
    if-eqz v0, :cond_25

    .line 603
    .line 604
    const/16 v0, 0x28

    .line 605
    .line 606
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->tailInsertionContentItemID_:Ljava/lang/Object;

    .line 607
    .line 608
    invoke-static {p1, v0, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 609
    .line 610
    .line 611
    :cond_25
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 612
    .line 613
    .line 614
    move-result-object p0

    .line 615
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 616
    .line 617
    .line 618
    return-void
.end method
