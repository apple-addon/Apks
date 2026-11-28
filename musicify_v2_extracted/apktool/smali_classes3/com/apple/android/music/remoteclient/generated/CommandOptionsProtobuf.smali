.class public final Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;,
        Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SendOptions;,
        Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$ReplaceIntent;,
        Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SessionPriority;,
        Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType;
    }
.end annotation


# static fields
.field public static final ALWAYSIGNOREDURINGCALL_FIELD_NUMBER:I = 0x44

.field public static final ALWAYSIGNOREDURINGSHAREPLAY_FIELD_NUMBER:I = 0x45

.field public static final APPLICATIONUSERIDENTITY_FIELD_NUMBER:I = 0x4d

.field public static final ASSISTANTCOMMANDSENDTIMESTAMP_FIELD_NUMBER:I = 0x40

.field public static final ASSISTANTTTSENDTIMESTAMP_FIELD_NUMBER:I = 0x3f

.field public static final ASSOCIATEDPARTICIPANTIDENTIFIER_FIELD_NUMBER:I = 0x54

.field public static final BEGINSEEK_FIELD_NUMBER:I = 0x28

.field public static final COMMANDID_FIELD_NUMBER:I = 0x20

.field public static final COMMANDSEQUENCEUUID_FIELD_NUMBER:I = 0x46

.field public static final COMMANDTIMEOUT_FIELD_NUMBER:I = 0x3e

.field public static final CONTENTITEMID_FIELD_NUMBER:I = 0x18

.field public static final CONTEXTID_FIELD_NUMBER:I = 0x13

.field private static final DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

.field public static final DESIREDSESSIONID_FIELD_NUMBER:I = 0x43

.field public static final DESTINATIONAPPDISPLAYID_FIELD_NUMBER:I = 0x10

.field public static final DESTINATIONDEVICEUIDS_FIELD_NUMBER:I = 0x42

.field public static final ENDSEEK_FIELD_NUMBER:I = 0x29

.field public static final EVENTNOTICEIDENTIFIER_FIELD_NUMBER:I = 0x3c

.field public static final EVENTNOTICETYPE_FIELD_NUMBER:I = 0x3b

.field public static final EXTERNALPLAYERCOMMAND_FIELD_NUMBER:I = 0x4

.field public static final HOMEKITUSERIDENTIFIER_FIELD_NUMBER:I = 0x31

.field public static final INSERTAFTERCONTENTITEMID_FIELD_NUMBER:I = 0x1d

.field public static final INSERTBEFORECONTENTITEMID_FIELD_NUMBER:I = 0x2c

.field public static final LANGUAGEOPTION_FIELD_NUMBER:I = 0x1b

.field public static final MEDIATYPE_FIELD_NUMBER:I = 0x3

.field public static final NEGATIVE_FIELD_NUMBER:I = 0x8

.field public static final NOWPLAYINGCONTENTITEMID_FIELD_NUMBER:I = 0x1e

.field public static final ORIGINATEDFROMREMOTEDEVICE_FIELD_NUMBER:I = 0x47

.field public static final ORIGINATINGDEVICEUID_FIELD_NUMBER:I = 0x41

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PLAYBACKAUTHORIZATIONTOKEN_FIELD_NUMBER:I = 0x3a

.field public static final PLAYBACKPOSITION_FIELD_NUMBER:I = 0x9

.field public static final PLAYBACKQUEUECONTEXT_FIELD_NUMBER:I = 0x1c

.field public static final PLAYBACKQUEUEDESTINATIONOFFSET_FIELD_NUMBER:I = 0x1a

.field public static final PLAYBACKQUEUEINSERTIONPOSITION_FIELD_NUMBER:I = 0x17

.field public static final PLAYBACKQUEUEOFFSET_FIELD_NUMBER:I = 0x19

.field public static final PLAYBACKRATE_FIELD_NUMBER:I = 0x6

.field public static final PLAYBACKSESSIONFILEPATH_FIELD_NUMBER:I = 0x35

.field public static final PLAYBACKSESSIONIDENTIFIER_FIELD_NUMBER:I = 0x33

.field public static final PLAYBACKSESSIONMETADATA_FIELD_NUMBER:I = 0x37

.field public static final PLAYBACKSESSIONPRIORITY_FIELD_NUMBER:I = 0x34

.field public static final PLAYBACKSESSIONREVISION_FIELD_NUMBER:I = 0x36

.field public static final PLAYBACKSESSIONTYPE_FIELD_NUMBER:I = 0x38

.field public static final PLAYBACKSESSION_FIELD_NUMBER:I = 0x2a

.field public static final PREPAREFORSETQUEUEISPROACTIVE_FIELD_NUMBER:I = 0x4a

.field public static final PREPAREFORSETQUEUEPROACTIVEREASONTYPE_FIELD_NUMBER:I = 0x4c

.field public static final PREPAREFORSETQUEUEPROACTIVEREASON_FIELD_NUMBER:I = 0x4b

.field public static final PRESERVESQUEUEENDACTION_FIELD_NUMBER:I = 0x30

.field public static final PRESERVESREPEATMODE_FIELD_NUMBER:I = 0x2e

.field public static final PRESERVESSHUFFLEMODE_FIELD_NUMBER:I = 0x2f

.field public static final QUEUEENDACTION_FIELD_NUMBER:I = 0x2d

.field public static final RADIOSTATIONHASH_FIELD_NUMBER:I = 0xe

.field public static final RADIOSTATIONID_FIELD_NUMBER:I = 0xd

.field public static final RATING_FIELD_NUMBER:I = 0x7

.field public static final REMOTECONTROLINTERFACE_FIELD_NUMBER:I = 0x22

.field public static final REPEATMODE_FIELD_NUMBER:I = 0xa

.field public static final REPLACEINTENT_FIELD_NUMBER:I = 0x1f

.field public static final REQUESTDEFERMENTTOPLAYBACKQUEUEPOSITION_FIELD_NUMBER:I = 0x12

.field public static final SENDERID_FIELD_NUMBER:I = 0x21

.field public static final SENDOPTIONS_FIELD_NUMBER:I = 0x11

.field public static final SHAREDPLAYBACKSESSIONIDENTIFIER_FIELD_NUMBER:I = 0x3d

.field public static final SHOULDBEGINRADIOPLAYBACK_FIELD_NUMBER:I = 0x16

.field public static final SHOULDOVERRIDEMANUALLYCURATEDQUEUE_FIELD_NUMBER:I = 0x14

.field public static final SHUFFLEMODE_FIELD_NUMBER:I = 0xb

.field public static final SIRISEARCHDATASETIDENTIFIER_FIELD_NUMBER:I = 0x49

.field public static final SIRITURNIDENTIFIER_FIELD_NUMBER:I = 0x48

.field public static final SKIPINTERVAL_FIELD_NUMBER:I = 0x5

.field public static final SLEEPTIMERSTOPMODE_FIELD_NUMBER:I = 0x56

.field public static final SLEEPTIMERTIME_FIELD_NUMBER:I = 0x55

.field public static final SOURCEID_FIELD_NUMBER:I = 0x2

.field public static final STATIONURL_FIELD_NUMBER:I = 0x15

.field public static final SYSTEMAPPPLAYBACKQUEUEDATA_FIELD_NUMBER:I = 0xf

.field public static final SYSTEMAPPPLAYBACKQUEUE_FIELD_NUMBER:I = 0x4e

.field public static final TRACKID_FIELD_NUMBER:I = 0xc

.field public static final TRUECOMPLETION_FIELD_NUMBER:I = 0x39

.field public static final USERIDENTITYDATA_FIELD_NUMBER:I = 0x2b

.field public static final VERIFYSUPPORTEDCOMMANDS_FIELD_NUMBER:I = 0x32

.field public static final VOCALSCONTROLACTIVE_FIELD_NUMBER:I = 0x4f

.field public static final VOCALSCONTROLCONTINUOUS_FIELD_NUMBER:I = 0x53

.field public static final VOCALSCONTROLLEVEL_FIELD_NUMBER:I = 0x50

.field public static final VOCALSCONTROLMAXLEVEL_FIELD_NUMBER:I = 0x52

.field public static final VOCALSCONTROLMINLEVEL_FIELD_NUMBER:I = 0x51

.field private static final serialVersionUID:J


# instance fields
.field private alwaysIgnoreDuringCall_:Z

.field private alwaysIgnoreDuringSharePlay_:Z

.field private applicationUserIdentity_:Lcom/google/protobuf/h;

.field private assistantCommandSendTimestamp_:D

.field private assistantTTSEndTimestamp_:D

.field private volatile associatedParticipantIdentifier_:Ljava/lang/Object;

.field private beginSeek_:Z

.field private bitField0_:I

.field private bitField1_:I

.field private bitField2_:I

.field private volatile commandID_:Ljava/lang/Object;

.field private volatile commandSequenceUUID_:Ljava/lang/Object;

.field private commandTimeout_:D

.field private volatile contentItemID_:Ljava/lang/Object;

.field private volatile contextID_:Ljava/lang/Object;

.field private volatile desiredSessionID_:Ljava/lang/Object;

.field private volatile destinationAppDisplayID_:Ljava/lang/Object;

.field private destinationDeviceUIDs_:Lcom/google/protobuf/h;

.field private endSeek_:Z

.field private volatile eventNoticeIdentifier_:Ljava/lang/Object;

.field private volatile eventNoticeType_:Ljava/lang/Object;

.field private externalPlayerCommand_:Z

.field private volatile homeKitUserIdentifier_:Ljava/lang/Object;

.field private volatile insertAfterContentItemID_:Ljava/lang/Object;

.field private volatile insertBeforeContentItemID_:Ljava/lang/Object;

.field private languageOption_:Lcom/google/protobuf/h;

.field private volatile mediaType_:Ljava/lang/Object;

.field private memoizedIsInitialized:B

.field private negative_:Z

.field private volatile nowPlayingContentItemID_:Ljava/lang/Object;

.field private originatedFromRemoteDevice_:Z

.field private volatile originatingDeviceUID_:Ljava/lang/Object;

.field private volatile playbackAuthorizationToken_:Ljava/lang/Object;

.field private playbackPosition_:D

.field private playbackQueueContext_:Lcom/google/protobuf/h;

.field private playbackQueueDestinationOffset_:I

.field private playbackQueueInsertionPosition_:I

.field private playbackQueueOffset_:I

.field private playbackRate_:F

.field private volatile playbackSessionFilePath_:Ljava/lang/Object;

.field private volatile playbackSessionIdentifier_:Ljava/lang/Object;

.field private playbackSessionMetadata_:Lcom/google/protobuf/h;

.field private playbackSessionPriority_:I

.field private volatile playbackSessionRevision_:Ljava/lang/Object;

.field private volatile playbackSessionType_:Ljava/lang/Object;

.field private playbackSession_:Lcom/google/protobuf/h;

.field private prepareForSetQueueIsProactive_:Z

.field private prepareForSetQueueProactiveReasonType_:I

.field private volatile prepareForSetQueueProactiveReason_:Ljava/lang/Object;

.field private preservesQueueEndAction_:Z

.field private preservesRepeatMode_:Z

.field private preservesShuffleMode_:Z

.field private queueEndAction_:I

.field private volatile radioStationHash_:Ljava/lang/Object;

.field private radioStationID_:J

.field private rating_:F

.field private volatile remoteControlInterface_:Ljava/lang/Object;

.field private repeatMode_:I

.field private replaceIntent_:I

.field private requestDefermentToPlaybackQueuePosition_:Z

.field private sendOptions_:I

.field private volatile senderID_:Ljava/lang/Object;

.field private volatile sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

.field private shouldBeginRadioPlayback_:Z

.field private shouldOverrideManuallyCuratedQueue_:Z

.field private shuffleMode_:I

.field private volatile siriSearchDataSetIdentifier_:Ljava/lang/Object;

.field private volatile siriTurnIdentifier_:Ljava/lang/Object;

.field private skipInterval_:F

.field private sleepTimerStopMode_:I

.field private sleepTimerTime_:D

.field private volatile sourceID_:Ljava/lang/Object;

.field private volatile stationURL_:Ljava/lang/Object;

.field private systemAppPlaybackQueueData_:Lcom/google/protobuf/h;

.field private systemAppPlaybackQueue_:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

.field private trackID_:J

.field private trueCompletion_:Z

.field private userIdentityData_:Lcom/google/protobuf/h;

.field private verifySupportedCommands_:Z

.field private vocalsControlActive_:Z

.field private vocalsControlContinuous_:Z

.field private vocalsControlLevel_:F

.field private vocalsControlMaxLevel_:F

.field private vocalsControlMinLevel_:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 7

    .line 83
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    .line 84
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sourceID_:Ljava/lang/Object;

    .line 85
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->mediaType_:Ljava/lang/Object;

    const/4 v1, 0x0

    .line 86
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->externalPlayerCommand_:Z

    const/4 v2, 0x0

    .line 87
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->skipInterval_:F

    .line 88
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackRate_:F

    .line 89
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->rating_:F

    .line 90
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->negative_:Z

    const-wide/16 v3, 0x0

    .line 91
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackPosition_:D

    .line 92
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->repeatMode_:I

    .line 93
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shuffleMode_:I

    .line 94
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contextID_:Ljava/lang/Object;

    const-wide/16 v5, 0x0

    .line 95
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->trackID_:J

    .line 96
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationID_:J

    .line 97
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationHash_:Ljava/lang/Object;

    .line 98
    sget-object v5, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->systemAppPlaybackQueueData_:Lcom/google/protobuf/h;

    .line 99
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 100
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sendOptions_:I

    .line 101
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->requestDefermentToPlaybackQueuePosition_:Z

    .line 102
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shouldOverrideManuallyCuratedQueue_:Z

    .line 103
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->stationURL_:Ljava/lang/Object;

    .line 104
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shouldBeginRadioPlayback_:Z

    .line 105
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueInsertionPosition_:I

    .line 106
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contentItemID_:Ljava/lang/Object;

    .line 107
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueOffset_:I

    .line 108
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueDestinationOffset_:I

    .line 109
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->languageOption_:Lcom/google/protobuf/h;

    .line 110
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueContext_:Lcom/google/protobuf/h;

    .line 111
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 112
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 113
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->replaceIntent_:I

    .line 114
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandID_:Ljava/lang/Object;

    .line 115
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->senderID_:Ljava/lang/Object;

    .line 116
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->remoteControlInterface_:Ljava/lang/Object;

    .line 117
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->beginSeek_:Z

    .line 118
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->endSeek_:Z

    .line 119
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSession_:Lcom/google/protobuf/h;

    .line 120
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->userIdentityData_:Lcom/google/protobuf/h;

    .line 121
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 122
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->queueEndAction_:I

    .line 123
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->preservesRepeatMode_:Z

    .line 124
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->preservesShuffleMode_:Z

    .line 125
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->preservesQueueEndAction_:Z

    .line 126
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 127
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->verifySupportedCommands_:Z

    .line 128
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 129
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionPriority_:I

    .line 130
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 131
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionRevision_:Ljava/lang/Object;

    .line 132
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionMetadata_:Lcom/google/protobuf/h;

    .line 133
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionType_:Ljava/lang/Object;

    .line 134
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->trueCompletion_:Z

    .line 135
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 136
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeType_:Ljava/lang/Object;

    .line 137
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 138
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 139
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandTimeout_:D

    .line 140
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->assistantTTSEndTimestamp_:D

    .line 141
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->assistantCommandSendTimestamp_:D

    .line 142
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->originatingDeviceUID_:Ljava/lang/Object;

    .line 143
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationDeviceUIDs_:Lcom/google/protobuf/h;

    .line 144
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->desiredSessionID_:Ljava/lang/Object;

    .line 145
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->alwaysIgnoreDuringCall_:Z

    .line 146
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->alwaysIgnoreDuringSharePlay_:Z

    .line 147
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandSequenceUUID_:Ljava/lang/Object;

    .line 148
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->originatedFromRemoteDevice_:Z

    .line 149
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 150
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 151
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueIsProactive_:Z

    .line 152
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 153
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReasonType_:I

    .line 154
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->applicationUserIdentity_:Lcom/google/protobuf/h;

    .line 155
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlActive_:Z

    .line 156
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlLevel_:F

    .line 157
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlMinLevel_:F

    .line 158
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlMaxLevel_:F

    .line 159
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlContinuous_:Z

    .line 160
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 161
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sleepTimerTime_:D

    .line 162
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sleepTimerStopMode_:I

    const/4 v2, -0x1

    .line 163
    iput-byte v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->memoizedIsInitialized:B

    .line 164
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sourceID_:Ljava/lang/Object;

    .line 165
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->mediaType_:Ljava/lang/Object;

    .line 166
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->repeatMode_:I

    .line 167
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shuffleMode_:I

    .line 168
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contextID_:Ljava/lang/Object;

    .line 169
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationHash_:Ljava/lang/Object;

    .line 170
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->systemAppPlaybackQueueData_:Lcom/google/protobuf/h;

    .line 171
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 172
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sendOptions_:I

    .line 173
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->stationURL_:Ljava/lang/Object;

    .line 174
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contentItemID_:Ljava/lang/Object;

    .line 175
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->languageOption_:Lcom/google/protobuf/h;

    .line 176
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueContext_:Lcom/google/protobuf/h;

    .line 177
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 178
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 179
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->replaceIntent_:I

    .line 180
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandID_:Ljava/lang/Object;

    .line 181
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->senderID_:Ljava/lang/Object;

    .line 182
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->remoteControlInterface_:Ljava/lang/Object;

    .line 183
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSession_:Lcom/google/protobuf/h;

    .line 184
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->userIdentityData_:Lcom/google/protobuf/h;

    .line 185
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 186
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->queueEndAction_:I

    .line 187
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 188
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 189
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionPriority_:I

    .line 190
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 191
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionRevision_:Ljava/lang/Object;

    .line 192
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionMetadata_:Lcom/google/protobuf/h;

    .line 193
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionType_:Ljava/lang/Object;

    .line 194
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 195
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeType_:Ljava/lang/Object;

    .line 196
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 197
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 198
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->originatingDeviceUID_:Ljava/lang/Object;

    .line 199
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationDeviceUIDs_:Lcom/google/protobuf/h;

    .line 200
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->desiredSessionID_:Ljava/lang/Object;

    .line 201
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandSequenceUUID_:Ljava/lang/Object;

    .line 202
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 203
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 204
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 205
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReasonType_:I

    .line 206
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->applicationUserIdentity_:Lcom/google/protobuf/h;

    .line 207
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 208
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sleepTimerStopMode_:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$b;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/I$b<",
            "*>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Lcom/google/protobuf/I;-><init>(Lcom/google/protobuf/I$b;)V

    .line 3
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sourceID_:Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->mediaType_:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->externalPlayerCommand_:Z

    const/4 v1, 0x0

    .line 6
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->skipInterval_:F

    .line 7
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackRate_:F

    .line 8
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->rating_:F

    .line 9
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->negative_:Z

    const-wide/16 v2, 0x0

    .line 10
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackPosition_:D

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->repeatMode_:I

    .line 12
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shuffleMode_:I

    .line 13
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contextID_:Ljava/lang/Object;

    const-wide/16 v4, 0x0

    .line 14
    iput-wide v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->trackID_:J

    .line 15
    iput-wide v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationID_:J

    .line 16
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationHash_:Ljava/lang/Object;

    .line 17
    sget-object v4, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->systemAppPlaybackQueueData_:Lcom/google/protobuf/h;

    .line 18
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 19
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sendOptions_:I

    .line 20
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->requestDefermentToPlaybackQueuePosition_:Z

    .line 21
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shouldOverrideManuallyCuratedQueue_:Z

    .line 22
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->stationURL_:Ljava/lang/Object;

    .line 23
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shouldBeginRadioPlayback_:Z

    .line 24
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueInsertionPosition_:I

    .line 25
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contentItemID_:Ljava/lang/Object;

    .line 26
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueOffset_:I

    .line 27
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueDestinationOffset_:I

    .line 28
    iput-object v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->languageOption_:Lcom/google/protobuf/h;

    .line 29
    iput-object v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueContext_:Lcom/google/protobuf/h;

    .line 30
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 31
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 32
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->replaceIntent_:I

    .line 33
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandID_:Ljava/lang/Object;

    .line 34
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->senderID_:Ljava/lang/Object;

    .line 35
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->remoteControlInterface_:Ljava/lang/Object;

    .line 36
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->beginSeek_:Z

    .line 37
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->endSeek_:Z

    .line 38
    iput-object v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSession_:Lcom/google/protobuf/h;

    .line 39
    iput-object v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->userIdentityData_:Lcom/google/protobuf/h;

    .line 40
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 41
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->queueEndAction_:I

    .line 42
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->preservesRepeatMode_:Z

    .line 43
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->preservesShuffleMode_:Z

    .line 44
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->preservesQueueEndAction_:Z

    .line 45
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 46
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->verifySupportedCommands_:Z

    .line 47
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 48
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionPriority_:I

    .line 49
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 50
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionRevision_:Ljava/lang/Object;

    .line 51
    iput-object v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionMetadata_:Lcom/google/protobuf/h;

    .line 52
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionType_:Ljava/lang/Object;

    .line 53
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->trueCompletion_:Z

    .line 54
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 55
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeType_:Ljava/lang/Object;

    .line 56
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 57
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 58
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandTimeout_:D

    .line 59
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->assistantTTSEndTimestamp_:D

    .line 60
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->assistantCommandSendTimestamp_:D

    .line 61
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->originatingDeviceUID_:Ljava/lang/Object;

    .line 62
    iput-object v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationDeviceUIDs_:Lcom/google/protobuf/h;

    .line 63
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->desiredSessionID_:Ljava/lang/Object;

    .line 64
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->alwaysIgnoreDuringCall_:Z

    .line 65
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->alwaysIgnoreDuringSharePlay_:Z

    .line 66
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandSequenceUUID_:Ljava/lang/Object;

    .line 67
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->originatedFromRemoteDevice_:Z

    .line 68
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 69
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 70
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueIsProactive_:Z

    .line 71
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 72
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReasonType_:I

    .line 73
    iput-object v4, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->applicationUserIdentity_:Lcom/google/protobuf/h;

    .line 74
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlActive_:Z

    .line 75
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlLevel_:F

    .line 76
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlMinLevel_:F

    .line 77
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlMaxLevel_:F

    .line 78
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlContinuous_:Z

    .line 79
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 80
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sleepTimerTime_:D

    .line 81
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sleepTimerStopMode_:I

    const/4 p1, -0x1

    .line 82
    iput-byte p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method public static bridge synthetic A(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->senderID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic A0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReasonType_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic B(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic B0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic C(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic C0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->preservesQueueEndAction_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic D(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic D0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->preservesRepeatMode_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic E(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sourceID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic E0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->preservesShuffleMode_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic F(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->stationURL_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic F0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->queueEndAction_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic G(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->alwaysIgnoreDuringCall_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic G0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationHash_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic H(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->alwaysIgnoreDuringSharePlay_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic H0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationID_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic I(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->applicationUserIdentity_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic I0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->rating_:F

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic J(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->assistantCommandSendTimestamp_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic J0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->remoteControlInterface_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic K(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->assistantTTSEndTimestamp_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic K0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->repeatMode_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic L(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic L0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->replaceIntent_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic M(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->beginSeek_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic M0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->requestDefermentToPlaybackQueuePosition_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic N(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic N0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sendOptions_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic O(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic O0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->senderID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic P(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic P0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Q(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Q0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shouldBeginRadioPlayback_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic R(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandSequenceUUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic R0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shouldOverrideManuallyCuratedQueue_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic S(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandTimeout_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic S0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shuffleMode_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic T(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contentItemID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic T0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic U(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contextID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic U0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic V(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->desiredSessionID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic V0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->skipInterval_:F

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic W(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic W0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sleepTimerStopMode_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic X(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationDeviceUIDs_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic X0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sleepTimerTime_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Y(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->endSeek_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Y0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sourceID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Z(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Z0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->stationURL_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic a0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeType_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic a1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->systemAppPlaybackQueueData_:Lcom/google/protobuf/h;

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

.method public static bridge synthetic b(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic b0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->externalPlayerCommand_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic b1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->systemAppPlaybackQueue_:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic c0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic c1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->trackID_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic d0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic d1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->trueCompletion_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic e0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic e1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->userIdentityData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandSequenceUUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic f0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->languageOption_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic f1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->verifySupportedCommands_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contentItemID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic g0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->mediaType_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic g1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlActive_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRCommandOptionsProto;->internal_static_CommandOptionsProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contextID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic h0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->negative_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic h1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlContinuous_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->desiredSessionID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic i0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic i1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlLevel_:F

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic j(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic j0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->originatedFromRemoteDevice_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic j1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlMaxLevel_:F

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic k(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic k0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->originatingDeviceUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic k1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlMinLevel_:F

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic l(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeType_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic l0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic m(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic m0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackPosition_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic n(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic n0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueContext_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static newBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic o(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic o0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueDestinationOffset_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic p(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->mediaType_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic p0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueInsertionPosition_:I

    .line 2
    .line 3
    return-void
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic q(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic q0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueOffset_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic r(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->originatingDeviceUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic r0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackRate_:F

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic s(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic s0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic t(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic t0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic u(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic u0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionMetadata_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic v(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionRevision_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic v0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionPriority_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic w(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionType_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic w0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionRevision_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic x(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic x0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionType_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic y(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationHash_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic y0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSession_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic z(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->remoteControlInterface_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic z0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueIsProactive_:Z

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
    instance-of v1, p1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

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
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSourceID()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSourceID()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSourceID()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSourceID()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSourceID()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_3

    .line 47
    .line 48
    return v3

    .line 49
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasMediaType()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasMediaType()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eq v1, v2, :cond_4

    .line 58
    .line 59
    return v3

    .line 60
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasMediaType()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getMediaType()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getMediaType()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-nez v1, :cond_5

    .line 79
    .line 80
    return v3

    .line 81
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasExternalPlayerCommand()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasExternalPlayerCommand()Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eq v1, v2, :cond_6

    .line 90
    .line 91
    return v3

    .line 92
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasExternalPlayerCommand()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_7

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getExternalPlayerCommand()Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getExternalPlayerCommand()Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-eq v1, v2, :cond_7

    .line 107
    .line 108
    return v3

    .line 109
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSkipInterval()Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSkipInterval()Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-eq v1, v2, :cond_8

    .line 118
    .line 119
    return v3

    .line 120
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSkipInterval()Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-eqz v1, :cond_9

    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSkipInterval()F

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSkipInterval()F

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    if-eq v1, v2, :cond_9

    .line 143
    .line 144
    return v3

    .line 145
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackRate()Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackRate()Z

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    if-eq v1, v2, :cond_a

    .line 154
    .line 155
    return v3

    .line 156
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackRate()Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-eqz v1, :cond_b

    .line 161
    .line 162
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackRate()F

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackRate()F

    .line 171
    .line 172
    .line 173
    move-result v2

    .line 174
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    if-eq v1, v2, :cond_b

    .line 179
    .line 180
    return v3

    .line 181
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRating()Z

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRating()Z

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    if-eq v1, v2, :cond_c

    .line 190
    .line 191
    return v3

    .line 192
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRating()Z

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    if-eqz v1, :cond_d

    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRating()F

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRating()F

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    if-eq v1, v2, :cond_d

    .line 215
    .line 216
    return v3

    .line 217
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasNegative()Z

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasNegative()Z

    .line 222
    .line 223
    .line 224
    move-result v2

    .line 225
    if-eq v1, v2, :cond_e

    .line 226
    .line 227
    return v3

    .line 228
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasNegative()Z

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    if-eqz v1, :cond_f

    .line 233
    .line 234
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getNegative()Z

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getNegative()Z

    .line 239
    .line 240
    .line 241
    move-result v2

    .line 242
    if-eq v1, v2, :cond_f

    .line 243
    .line 244
    return v3

    .line 245
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackPosition()Z

    .line 246
    .line 247
    .line 248
    move-result v1

    .line 249
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackPosition()Z

    .line 250
    .line 251
    .line 252
    move-result v2

    .line 253
    if-eq v1, v2, :cond_10

    .line 254
    .line 255
    return v3

    .line 256
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackPosition()Z

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    if-eqz v1, :cond_11

    .line 261
    .line 262
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackPosition()D

    .line 263
    .line 264
    .line 265
    move-result-wide v1

    .line 266
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 267
    .line 268
    .line 269
    move-result-wide v1

    .line 270
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackPosition()D

    .line 271
    .line 272
    .line 273
    move-result-wide v4

    .line 274
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 275
    .line 276
    .line 277
    move-result-wide v4

    .line 278
    cmp-long v1, v1, v4

    .line 279
    .line 280
    if-eqz v1, :cond_11

    .line 281
    .line 282
    return v3

    .line 283
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRepeatMode()Z

    .line 284
    .line 285
    .line 286
    move-result v1

    .line 287
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRepeatMode()Z

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    if-eq v1, v2, :cond_12

    .line 292
    .line 293
    return v3

    .line 294
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRepeatMode()Z

    .line 295
    .line 296
    .line 297
    move-result v1

    .line 298
    if-eqz v1, :cond_13

    .line 299
    .line 300
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->repeatMode_:I

    .line 301
    .line 302
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->repeatMode_:I

    .line 303
    .line 304
    if-eq v1, v2, :cond_13

    .line 305
    .line 306
    return v3

    .line 307
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasShuffleMode()Z

    .line 308
    .line 309
    .line 310
    move-result v1

    .line 311
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasShuffleMode()Z

    .line 312
    .line 313
    .line 314
    move-result v2

    .line 315
    if-eq v1, v2, :cond_14

    .line 316
    .line 317
    return v3

    .line 318
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasShuffleMode()Z

    .line 319
    .line 320
    .line 321
    move-result v1

    .line 322
    if-eqz v1, :cond_15

    .line 323
    .line 324
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shuffleMode_:I

    .line 325
    .line 326
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shuffleMode_:I

    .line 327
    .line 328
    if-eq v1, v2, :cond_15

    .line 329
    .line 330
    return v3

    .line 331
    :cond_15
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasContextID()Z

    .line 332
    .line 333
    .line 334
    move-result v1

    .line 335
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasContextID()Z

    .line 336
    .line 337
    .line 338
    move-result v2

    .line 339
    if-eq v1, v2, :cond_16

    .line 340
    .line 341
    return v3

    .line 342
    :cond_16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasContextID()Z

    .line 343
    .line 344
    .line 345
    move-result v1

    .line 346
    if-eqz v1, :cond_17

    .line 347
    .line 348
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getContextID()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v1

    .line 352
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getContextID()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 357
    .line 358
    .line 359
    move-result v1

    .line 360
    if-nez v1, :cond_17

    .line 361
    .line 362
    return v3

    .line 363
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasTrackID()Z

    .line 364
    .line 365
    .line 366
    move-result v1

    .line 367
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasTrackID()Z

    .line 368
    .line 369
    .line 370
    move-result v2

    .line 371
    if-eq v1, v2, :cond_18

    .line 372
    .line 373
    return v3

    .line 374
    :cond_18
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasTrackID()Z

    .line 375
    .line 376
    .line 377
    move-result v1

    .line 378
    if-eqz v1, :cond_19

    .line 379
    .line 380
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getTrackID()J

    .line 381
    .line 382
    .line 383
    move-result-wide v1

    .line 384
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getTrackID()J

    .line 385
    .line 386
    .line 387
    move-result-wide v4

    .line 388
    cmp-long v1, v1, v4

    .line 389
    .line 390
    if-eqz v1, :cond_19

    .line 391
    .line 392
    return v3

    .line 393
    :cond_19
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRadioStationID()Z

    .line 394
    .line 395
    .line 396
    move-result v1

    .line 397
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRadioStationID()Z

    .line 398
    .line 399
    .line 400
    move-result v2

    .line 401
    if-eq v1, v2, :cond_1a

    .line 402
    .line 403
    return v3

    .line 404
    :cond_1a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRadioStationID()Z

    .line 405
    .line 406
    .line 407
    move-result v1

    .line 408
    if-eqz v1, :cond_1b

    .line 409
    .line 410
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRadioStationID()J

    .line 411
    .line 412
    .line 413
    move-result-wide v1

    .line 414
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRadioStationID()J

    .line 415
    .line 416
    .line 417
    move-result-wide v4

    .line 418
    cmp-long v1, v1, v4

    .line 419
    .line 420
    if-eqz v1, :cond_1b

    .line 421
    .line 422
    return v3

    .line 423
    :cond_1b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRadioStationHash()Z

    .line 424
    .line 425
    .line 426
    move-result v1

    .line 427
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRadioStationHash()Z

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    if-eq v1, v2, :cond_1c

    .line 432
    .line 433
    return v3

    .line 434
    :cond_1c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRadioStationHash()Z

    .line 435
    .line 436
    .line 437
    move-result v1

    .line 438
    if-eqz v1, :cond_1d

    .line 439
    .line 440
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRadioStationHash()Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v1

    .line 444
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRadioStationHash()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v2

    .line 448
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    move-result v1

    .line 452
    if-nez v1, :cond_1d

    .line 453
    .line 454
    return v3

    .line 455
    :cond_1d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSystemAppPlaybackQueueData()Z

    .line 456
    .line 457
    .line 458
    move-result v1

    .line 459
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSystemAppPlaybackQueueData()Z

    .line 460
    .line 461
    .line 462
    move-result v2

    .line 463
    if-eq v1, v2, :cond_1e

    .line 464
    .line 465
    return v3

    .line 466
    :cond_1e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSystemAppPlaybackQueueData()Z

    .line 467
    .line 468
    .line 469
    move-result v1

    .line 470
    if-eqz v1, :cond_1f

    .line 471
    .line 472
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSystemAppPlaybackQueueData()Lcom/google/protobuf/h;

    .line 473
    .line 474
    .line 475
    move-result-object v1

    .line 476
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSystemAppPlaybackQueueData()Lcom/google/protobuf/h;

    .line 477
    .line 478
    .line 479
    move-result-object v2

    .line 480
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 481
    .line 482
    .line 483
    move-result v1

    .line 484
    if-nez v1, :cond_1f

    .line 485
    .line 486
    return v3

    .line 487
    :cond_1f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasDestinationAppDisplayID()Z

    .line 488
    .line 489
    .line 490
    move-result v1

    .line 491
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasDestinationAppDisplayID()Z

    .line 492
    .line 493
    .line 494
    move-result v2

    .line 495
    if-eq v1, v2, :cond_20

    .line 496
    .line 497
    return v3

    .line 498
    :cond_20
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasDestinationAppDisplayID()Z

    .line 499
    .line 500
    .line 501
    move-result v1

    .line 502
    if-eqz v1, :cond_21

    .line 503
    .line 504
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDestinationAppDisplayID()Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v1

    .line 508
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDestinationAppDisplayID()Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object v2

    .line 512
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v1

    .line 516
    if-nez v1, :cond_21

    .line 517
    .line 518
    return v3

    .line 519
    :cond_21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSendOptions()Z

    .line 520
    .line 521
    .line 522
    move-result v1

    .line 523
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSendOptions()Z

    .line 524
    .line 525
    .line 526
    move-result v2

    .line 527
    if-eq v1, v2, :cond_22

    .line 528
    .line 529
    return v3

    .line 530
    :cond_22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSendOptions()Z

    .line 531
    .line 532
    .line 533
    move-result v1

    .line 534
    if-eqz v1, :cond_23

    .line 535
    .line 536
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sendOptions_:I

    .line 537
    .line 538
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sendOptions_:I

    .line 539
    .line 540
    if-eq v1, v2, :cond_23

    .line 541
    .line 542
    return v3

    .line 543
    :cond_23
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRequestDefermentToPlaybackQueuePosition()Z

    .line 544
    .line 545
    .line 546
    move-result v1

    .line 547
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRequestDefermentToPlaybackQueuePosition()Z

    .line 548
    .line 549
    .line 550
    move-result v2

    .line 551
    if-eq v1, v2, :cond_24

    .line 552
    .line 553
    return v3

    .line 554
    :cond_24
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRequestDefermentToPlaybackQueuePosition()Z

    .line 555
    .line 556
    .line 557
    move-result v1

    .line 558
    if-eqz v1, :cond_25

    .line 559
    .line 560
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRequestDefermentToPlaybackQueuePosition()Z

    .line 561
    .line 562
    .line 563
    move-result v1

    .line 564
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRequestDefermentToPlaybackQueuePosition()Z

    .line 565
    .line 566
    .line 567
    move-result v2

    .line 568
    if-eq v1, v2, :cond_25

    .line 569
    .line 570
    return v3

    .line 571
    :cond_25
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasShouldOverrideManuallyCuratedQueue()Z

    .line 572
    .line 573
    .line 574
    move-result v1

    .line 575
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasShouldOverrideManuallyCuratedQueue()Z

    .line 576
    .line 577
    .line 578
    move-result v2

    .line 579
    if-eq v1, v2, :cond_26

    .line 580
    .line 581
    return v3

    .line 582
    :cond_26
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasShouldOverrideManuallyCuratedQueue()Z

    .line 583
    .line 584
    .line 585
    move-result v1

    .line 586
    if-eqz v1, :cond_27

    .line 587
    .line 588
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getShouldOverrideManuallyCuratedQueue()Z

    .line 589
    .line 590
    .line 591
    move-result v1

    .line 592
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getShouldOverrideManuallyCuratedQueue()Z

    .line 593
    .line 594
    .line 595
    move-result v2

    .line 596
    if-eq v1, v2, :cond_27

    .line 597
    .line 598
    return v3

    .line 599
    :cond_27
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasStationURL()Z

    .line 600
    .line 601
    .line 602
    move-result v1

    .line 603
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasStationURL()Z

    .line 604
    .line 605
    .line 606
    move-result v2

    .line 607
    if-eq v1, v2, :cond_28

    .line 608
    .line 609
    return v3

    .line 610
    :cond_28
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasStationURL()Z

    .line 611
    .line 612
    .line 613
    move-result v1

    .line 614
    if-eqz v1, :cond_29

    .line 615
    .line 616
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getStationURL()Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v1

    .line 620
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getStationURL()Ljava/lang/String;

    .line 621
    .line 622
    .line 623
    move-result-object v2

    .line 624
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 625
    .line 626
    .line 627
    move-result v1

    .line 628
    if-nez v1, :cond_29

    .line 629
    .line 630
    return v3

    .line 631
    :cond_29
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasShouldBeginRadioPlayback()Z

    .line 632
    .line 633
    .line 634
    move-result v1

    .line 635
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasShouldBeginRadioPlayback()Z

    .line 636
    .line 637
    .line 638
    move-result v2

    .line 639
    if-eq v1, v2, :cond_2a

    .line 640
    .line 641
    return v3

    .line 642
    :cond_2a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasShouldBeginRadioPlayback()Z

    .line 643
    .line 644
    .line 645
    move-result v1

    .line 646
    if-eqz v1, :cond_2b

    .line 647
    .line 648
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getShouldBeginRadioPlayback()Z

    .line 649
    .line 650
    .line 651
    move-result v1

    .line 652
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getShouldBeginRadioPlayback()Z

    .line 653
    .line 654
    .line 655
    move-result v2

    .line 656
    if-eq v1, v2, :cond_2b

    .line 657
    .line 658
    return v3

    .line 659
    :cond_2b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueInsertionPosition()Z

    .line 660
    .line 661
    .line 662
    move-result v1

    .line 663
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueInsertionPosition()Z

    .line 664
    .line 665
    .line 666
    move-result v2

    .line 667
    if-eq v1, v2, :cond_2c

    .line 668
    .line 669
    return v3

    .line 670
    :cond_2c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueInsertionPosition()Z

    .line 671
    .line 672
    .line 673
    move-result v1

    .line 674
    if-eqz v1, :cond_2d

    .line 675
    .line 676
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueInsertionPosition()I

    .line 677
    .line 678
    .line 679
    move-result v1

    .line 680
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueInsertionPosition()I

    .line 681
    .line 682
    .line 683
    move-result v2

    .line 684
    if-eq v1, v2, :cond_2d

    .line 685
    .line 686
    return v3

    .line 687
    :cond_2d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasContentItemID()Z

    .line 688
    .line 689
    .line 690
    move-result v1

    .line 691
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasContentItemID()Z

    .line 692
    .line 693
    .line 694
    move-result v2

    .line 695
    if-eq v1, v2, :cond_2e

    .line 696
    .line 697
    return v3

    .line 698
    :cond_2e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasContentItemID()Z

    .line 699
    .line 700
    .line 701
    move-result v1

    .line 702
    if-eqz v1, :cond_2f

    .line 703
    .line 704
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getContentItemID()Ljava/lang/String;

    .line 705
    .line 706
    .line 707
    move-result-object v1

    .line 708
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getContentItemID()Ljava/lang/String;

    .line 709
    .line 710
    .line 711
    move-result-object v2

    .line 712
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 713
    .line 714
    .line 715
    move-result v1

    .line 716
    if-nez v1, :cond_2f

    .line 717
    .line 718
    return v3

    .line 719
    :cond_2f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueOffset()Z

    .line 720
    .line 721
    .line 722
    move-result v1

    .line 723
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueOffset()Z

    .line 724
    .line 725
    .line 726
    move-result v2

    .line 727
    if-eq v1, v2, :cond_30

    .line 728
    .line 729
    return v3

    .line 730
    :cond_30
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueOffset()Z

    .line 731
    .line 732
    .line 733
    move-result v1

    .line 734
    if-eqz v1, :cond_31

    .line 735
    .line 736
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueOffset()I

    .line 737
    .line 738
    .line 739
    move-result v1

    .line 740
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueOffset()I

    .line 741
    .line 742
    .line 743
    move-result v2

    .line 744
    if-eq v1, v2, :cond_31

    .line 745
    .line 746
    return v3

    .line 747
    :cond_31
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueDestinationOffset()Z

    .line 748
    .line 749
    .line 750
    move-result v1

    .line 751
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueDestinationOffset()Z

    .line 752
    .line 753
    .line 754
    move-result v2

    .line 755
    if-eq v1, v2, :cond_32

    .line 756
    .line 757
    return v3

    .line 758
    :cond_32
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueDestinationOffset()Z

    .line 759
    .line 760
    .line 761
    move-result v1

    .line 762
    if-eqz v1, :cond_33

    .line 763
    .line 764
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueDestinationOffset()I

    .line 765
    .line 766
    .line 767
    move-result v1

    .line 768
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueDestinationOffset()I

    .line 769
    .line 770
    .line 771
    move-result v2

    .line 772
    if-eq v1, v2, :cond_33

    .line 773
    .line 774
    return v3

    .line 775
    :cond_33
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasLanguageOption()Z

    .line 776
    .line 777
    .line 778
    move-result v1

    .line 779
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasLanguageOption()Z

    .line 780
    .line 781
    .line 782
    move-result v2

    .line 783
    if-eq v1, v2, :cond_34

    .line 784
    .line 785
    return v3

    .line 786
    :cond_34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasLanguageOption()Z

    .line 787
    .line 788
    .line 789
    move-result v1

    .line 790
    if-eqz v1, :cond_35

    .line 791
    .line 792
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getLanguageOption()Lcom/google/protobuf/h;

    .line 793
    .line 794
    .line 795
    move-result-object v1

    .line 796
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getLanguageOption()Lcom/google/protobuf/h;

    .line 797
    .line 798
    .line 799
    move-result-object v2

    .line 800
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 801
    .line 802
    .line 803
    move-result v1

    .line 804
    if-nez v1, :cond_35

    .line 805
    .line 806
    return v3

    .line 807
    :cond_35
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueContext()Z

    .line 808
    .line 809
    .line 810
    move-result v1

    .line 811
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueContext()Z

    .line 812
    .line 813
    .line 814
    move-result v2

    .line 815
    if-eq v1, v2, :cond_36

    .line 816
    .line 817
    return v3

    .line 818
    :cond_36
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueContext()Z

    .line 819
    .line 820
    .line 821
    move-result v1

    .line 822
    if-eqz v1, :cond_37

    .line 823
    .line 824
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueContext()Lcom/google/protobuf/h;

    .line 825
    .line 826
    .line 827
    move-result-object v1

    .line 828
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueContext()Lcom/google/protobuf/h;

    .line 829
    .line 830
    .line 831
    move-result-object v2

    .line 832
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 833
    .line 834
    .line 835
    move-result v1

    .line 836
    if-nez v1, :cond_37

    .line 837
    .line 838
    return v3

    .line 839
    :cond_37
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasInsertAfterContentItemID()Z

    .line 840
    .line 841
    .line 842
    move-result v1

    .line 843
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasInsertAfterContentItemID()Z

    .line 844
    .line 845
    .line 846
    move-result v2

    .line 847
    if-eq v1, v2, :cond_38

    .line 848
    .line 849
    return v3

    .line 850
    :cond_38
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasInsertAfterContentItemID()Z

    .line 851
    .line 852
    .line 853
    move-result v1

    .line 854
    if-eqz v1, :cond_39

    .line 855
    .line 856
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getInsertAfterContentItemID()Ljava/lang/String;

    .line 857
    .line 858
    .line 859
    move-result-object v1

    .line 860
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getInsertAfterContentItemID()Ljava/lang/String;

    .line 861
    .line 862
    .line 863
    move-result-object v2

    .line 864
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 865
    .line 866
    .line 867
    move-result v1

    .line 868
    if-nez v1, :cond_39

    .line 869
    .line 870
    return v3

    .line 871
    :cond_39
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasNowPlayingContentItemID()Z

    .line 872
    .line 873
    .line 874
    move-result v1

    .line 875
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasNowPlayingContentItemID()Z

    .line 876
    .line 877
    .line 878
    move-result v2

    .line 879
    if-eq v1, v2, :cond_3a

    .line 880
    .line 881
    return v3

    .line 882
    :cond_3a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasNowPlayingContentItemID()Z

    .line 883
    .line 884
    .line 885
    move-result v1

    .line 886
    if-eqz v1, :cond_3b

    .line 887
    .line 888
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getNowPlayingContentItemID()Ljava/lang/String;

    .line 889
    .line 890
    .line 891
    move-result-object v1

    .line 892
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getNowPlayingContentItemID()Ljava/lang/String;

    .line 893
    .line 894
    .line 895
    move-result-object v2

    .line 896
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 897
    .line 898
    .line 899
    move-result v1

    .line 900
    if-nez v1, :cond_3b

    .line 901
    .line 902
    return v3

    .line 903
    :cond_3b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasReplaceIntent()Z

    .line 904
    .line 905
    .line 906
    move-result v1

    .line 907
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasReplaceIntent()Z

    .line 908
    .line 909
    .line 910
    move-result v2

    .line 911
    if-eq v1, v2, :cond_3c

    .line 912
    .line 913
    return v3

    .line 914
    :cond_3c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasReplaceIntent()Z

    .line 915
    .line 916
    .line 917
    move-result v1

    .line 918
    if-eqz v1, :cond_3d

    .line 919
    .line 920
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->replaceIntent_:I

    .line 921
    .line 922
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->replaceIntent_:I

    .line 923
    .line 924
    if-eq v1, v2, :cond_3d

    .line 925
    .line 926
    return v3

    .line 927
    :cond_3d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasCommandID()Z

    .line 928
    .line 929
    .line 930
    move-result v1

    .line 931
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasCommandID()Z

    .line 932
    .line 933
    .line 934
    move-result v2

    .line 935
    if-eq v1, v2, :cond_3e

    .line 936
    .line 937
    return v3

    .line 938
    :cond_3e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasCommandID()Z

    .line 939
    .line 940
    .line 941
    move-result v1

    .line 942
    if-eqz v1, :cond_3f

    .line 943
    .line 944
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getCommandID()Ljava/lang/String;

    .line 945
    .line 946
    .line 947
    move-result-object v1

    .line 948
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getCommandID()Ljava/lang/String;

    .line 949
    .line 950
    .line 951
    move-result-object v2

    .line 952
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 953
    .line 954
    .line 955
    move-result v1

    .line 956
    if-nez v1, :cond_3f

    .line 957
    .line 958
    return v3

    .line 959
    :cond_3f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSenderID()Z

    .line 960
    .line 961
    .line 962
    move-result v1

    .line 963
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSenderID()Z

    .line 964
    .line 965
    .line 966
    move-result v2

    .line 967
    if-eq v1, v2, :cond_40

    .line 968
    .line 969
    return v3

    .line 970
    :cond_40
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSenderID()Z

    .line 971
    .line 972
    .line 973
    move-result v1

    .line 974
    if-eqz v1, :cond_41

    .line 975
    .line 976
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSenderID()Ljava/lang/String;

    .line 977
    .line 978
    .line 979
    move-result-object v1

    .line 980
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSenderID()Ljava/lang/String;

    .line 981
    .line 982
    .line 983
    move-result-object v2

    .line 984
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 985
    .line 986
    .line 987
    move-result v1

    .line 988
    if-nez v1, :cond_41

    .line 989
    .line 990
    return v3

    .line 991
    :cond_41
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRemoteControlInterface()Z

    .line 992
    .line 993
    .line 994
    move-result v1

    .line 995
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRemoteControlInterface()Z

    .line 996
    .line 997
    .line 998
    move-result v2

    .line 999
    if-eq v1, v2, :cond_42

    .line 1000
    .line 1001
    return v3

    .line 1002
    :cond_42
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRemoteControlInterface()Z

    .line 1003
    .line 1004
    .line 1005
    move-result v1

    .line 1006
    if-eqz v1, :cond_43

    .line 1007
    .line 1008
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRemoteControlInterface()Ljava/lang/String;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v1

    .line 1012
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRemoteControlInterface()Ljava/lang/String;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v2

    .line 1016
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1017
    .line 1018
    .line 1019
    move-result v1

    .line 1020
    if-nez v1, :cond_43

    .line 1021
    .line 1022
    return v3

    .line 1023
    :cond_43
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasBeginSeek()Z

    .line 1024
    .line 1025
    .line 1026
    move-result v1

    .line 1027
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasBeginSeek()Z

    .line 1028
    .line 1029
    .line 1030
    move-result v2

    .line 1031
    if-eq v1, v2, :cond_44

    .line 1032
    .line 1033
    return v3

    .line 1034
    :cond_44
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasBeginSeek()Z

    .line 1035
    .line 1036
    .line 1037
    move-result v1

    .line 1038
    if-eqz v1, :cond_45

    .line 1039
    .line 1040
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getBeginSeek()Z

    .line 1041
    .line 1042
    .line 1043
    move-result v1

    .line 1044
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getBeginSeek()Z

    .line 1045
    .line 1046
    .line 1047
    move-result v2

    .line 1048
    if-eq v1, v2, :cond_45

    .line 1049
    .line 1050
    return v3

    .line 1051
    :cond_45
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasEndSeek()Z

    .line 1052
    .line 1053
    .line 1054
    move-result v1

    .line 1055
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasEndSeek()Z

    .line 1056
    .line 1057
    .line 1058
    move-result v2

    .line 1059
    if-eq v1, v2, :cond_46

    .line 1060
    .line 1061
    return v3

    .line 1062
    :cond_46
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasEndSeek()Z

    .line 1063
    .line 1064
    .line 1065
    move-result v1

    .line 1066
    if-eqz v1, :cond_47

    .line 1067
    .line 1068
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getEndSeek()Z

    .line 1069
    .line 1070
    .line 1071
    move-result v1

    .line 1072
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getEndSeek()Z

    .line 1073
    .line 1074
    .line 1075
    move-result v2

    .line 1076
    if-eq v1, v2, :cond_47

    .line 1077
    .line 1078
    return v3

    .line 1079
    :cond_47
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSession()Z

    .line 1080
    .line 1081
    .line 1082
    move-result v1

    .line 1083
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSession()Z

    .line 1084
    .line 1085
    .line 1086
    move-result v2

    .line 1087
    if-eq v1, v2, :cond_48

    .line 1088
    .line 1089
    return v3

    .line 1090
    :cond_48
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSession()Z

    .line 1091
    .line 1092
    .line 1093
    move-result v1

    .line 1094
    if-eqz v1, :cond_49

    .line 1095
    .line 1096
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSession()Lcom/google/protobuf/h;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v1

    .line 1100
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSession()Lcom/google/protobuf/h;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v2

    .line 1104
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 1105
    .line 1106
    .line 1107
    move-result v1

    .line 1108
    if-nez v1, :cond_49

    .line 1109
    .line 1110
    return v3

    .line 1111
    :cond_49
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasUserIdentityData()Z

    .line 1112
    .line 1113
    .line 1114
    move-result v1

    .line 1115
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasUserIdentityData()Z

    .line 1116
    .line 1117
    .line 1118
    move-result v2

    .line 1119
    if-eq v1, v2, :cond_4a

    .line 1120
    .line 1121
    return v3

    .line 1122
    :cond_4a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasUserIdentityData()Z

    .line 1123
    .line 1124
    .line 1125
    move-result v1

    .line 1126
    if-eqz v1, :cond_4b

    .line 1127
    .line 1128
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getUserIdentityData()Lcom/google/protobuf/h;

    .line 1129
    .line 1130
    .line 1131
    move-result-object v1

    .line 1132
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getUserIdentityData()Lcom/google/protobuf/h;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v2

    .line 1136
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 1137
    .line 1138
    .line 1139
    move-result v1

    .line 1140
    if-nez v1, :cond_4b

    .line 1141
    .line 1142
    return v3

    .line 1143
    :cond_4b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasInsertBeforeContentItemID()Z

    .line 1144
    .line 1145
    .line 1146
    move-result v1

    .line 1147
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasInsertBeforeContentItemID()Z

    .line 1148
    .line 1149
    .line 1150
    move-result v2

    .line 1151
    if-eq v1, v2, :cond_4c

    .line 1152
    .line 1153
    return v3

    .line 1154
    :cond_4c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasInsertBeforeContentItemID()Z

    .line 1155
    .line 1156
    .line 1157
    move-result v1

    .line 1158
    if-eqz v1, :cond_4d

    .line 1159
    .line 1160
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getInsertBeforeContentItemID()Ljava/lang/String;

    .line 1161
    .line 1162
    .line 1163
    move-result-object v1

    .line 1164
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getInsertBeforeContentItemID()Ljava/lang/String;

    .line 1165
    .line 1166
    .line 1167
    move-result-object v2

    .line 1168
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1169
    .line 1170
    .line 1171
    move-result v1

    .line 1172
    if-nez v1, :cond_4d

    .line 1173
    .line 1174
    return v3

    .line 1175
    :cond_4d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasQueueEndAction()Z

    .line 1176
    .line 1177
    .line 1178
    move-result v1

    .line 1179
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasQueueEndAction()Z

    .line 1180
    .line 1181
    .line 1182
    move-result v2

    .line 1183
    if-eq v1, v2, :cond_4e

    .line 1184
    .line 1185
    return v3

    .line 1186
    :cond_4e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasQueueEndAction()Z

    .line 1187
    .line 1188
    .line 1189
    move-result v1

    .line 1190
    if-eqz v1, :cond_4f

    .line 1191
    .line 1192
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->queueEndAction_:I

    .line 1193
    .line 1194
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->queueEndAction_:I

    .line 1195
    .line 1196
    if-eq v1, v2, :cond_4f

    .line 1197
    .line 1198
    return v3

    .line 1199
    :cond_4f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPreservesRepeatMode()Z

    .line 1200
    .line 1201
    .line 1202
    move-result v1

    .line 1203
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPreservesRepeatMode()Z

    .line 1204
    .line 1205
    .line 1206
    move-result v2

    .line 1207
    if-eq v1, v2, :cond_50

    .line 1208
    .line 1209
    return v3

    .line 1210
    :cond_50
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPreservesRepeatMode()Z

    .line 1211
    .line 1212
    .line 1213
    move-result v1

    .line 1214
    if-eqz v1, :cond_51

    .line 1215
    .line 1216
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPreservesRepeatMode()Z

    .line 1217
    .line 1218
    .line 1219
    move-result v1

    .line 1220
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPreservesRepeatMode()Z

    .line 1221
    .line 1222
    .line 1223
    move-result v2

    .line 1224
    if-eq v1, v2, :cond_51

    .line 1225
    .line 1226
    return v3

    .line 1227
    :cond_51
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPreservesShuffleMode()Z

    .line 1228
    .line 1229
    .line 1230
    move-result v1

    .line 1231
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPreservesShuffleMode()Z

    .line 1232
    .line 1233
    .line 1234
    move-result v2

    .line 1235
    if-eq v1, v2, :cond_52

    .line 1236
    .line 1237
    return v3

    .line 1238
    :cond_52
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPreservesShuffleMode()Z

    .line 1239
    .line 1240
    .line 1241
    move-result v1

    .line 1242
    if-eqz v1, :cond_53

    .line 1243
    .line 1244
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPreservesShuffleMode()Z

    .line 1245
    .line 1246
    .line 1247
    move-result v1

    .line 1248
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPreservesShuffleMode()Z

    .line 1249
    .line 1250
    .line 1251
    move-result v2

    .line 1252
    if-eq v1, v2, :cond_53

    .line 1253
    .line 1254
    return v3

    .line 1255
    :cond_53
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPreservesQueueEndAction()Z

    .line 1256
    .line 1257
    .line 1258
    move-result v1

    .line 1259
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPreservesQueueEndAction()Z

    .line 1260
    .line 1261
    .line 1262
    move-result v2

    .line 1263
    if-eq v1, v2, :cond_54

    .line 1264
    .line 1265
    return v3

    .line 1266
    :cond_54
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPreservesQueueEndAction()Z

    .line 1267
    .line 1268
    .line 1269
    move-result v1

    .line 1270
    if-eqz v1, :cond_55

    .line 1271
    .line 1272
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPreservesQueueEndAction()Z

    .line 1273
    .line 1274
    .line 1275
    move-result v1

    .line 1276
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPreservesQueueEndAction()Z

    .line 1277
    .line 1278
    .line 1279
    move-result v2

    .line 1280
    if-eq v1, v2, :cond_55

    .line 1281
    .line 1282
    return v3

    .line 1283
    :cond_55
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasHomeKitUserIdentifier()Z

    .line 1284
    .line 1285
    .line 1286
    move-result v1

    .line 1287
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasHomeKitUserIdentifier()Z

    .line 1288
    .line 1289
    .line 1290
    move-result v2

    .line 1291
    if-eq v1, v2, :cond_56

    .line 1292
    .line 1293
    return v3

    .line 1294
    :cond_56
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasHomeKitUserIdentifier()Z

    .line 1295
    .line 1296
    .line 1297
    move-result v1

    .line 1298
    if-eqz v1, :cond_57

    .line 1299
    .line 1300
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getHomeKitUserIdentifier()Ljava/lang/String;

    .line 1301
    .line 1302
    .line 1303
    move-result-object v1

    .line 1304
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getHomeKitUserIdentifier()Ljava/lang/String;

    .line 1305
    .line 1306
    .line 1307
    move-result-object v2

    .line 1308
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1309
    .line 1310
    .line 1311
    move-result v1

    .line 1312
    if-nez v1, :cond_57

    .line 1313
    .line 1314
    return v3

    .line 1315
    :cond_57
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVerifySupportedCommands()Z

    .line 1316
    .line 1317
    .line 1318
    move-result v1

    .line 1319
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVerifySupportedCommands()Z

    .line 1320
    .line 1321
    .line 1322
    move-result v2

    .line 1323
    if-eq v1, v2, :cond_58

    .line 1324
    .line 1325
    return v3

    .line 1326
    :cond_58
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVerifySupportedCommands()Z

    .line 1327
    .line 1328
    .line 1329
    move-result v1

    .line 1330
    if-eqz v1, :cond_59

    .line 1331
    .line 1332
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVerifySupportedCommands()Z

    .line 1333
    .line 1334
    .line 1335
    move-result v1

    .line 1336
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVerifySupportedCommands()Z

    .line 1337
    .line 1338
    .line 1339
    move-result v2

    .line 1340
    if-eq v1, v2, :cond_59

    .line 1341
    .line 1342
    return v3

    .line 1343
    :cond_59
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionIdentifier()Z

    .line 1344
    .line 1345
    .line 1346
    move-result v1

    .line 1347
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionIdentifier()Z

    .line 1348
    .line 1349
    .line 1350
    move-result v2

    .line 1351
    if-eq v1, v2, :cond_5a

    .line 1352
    .line 1353
    return v3

    .line 1354
    :cond_5a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionIdentifier()Z

    .line 1355
    .line 1356
    .line 1357
    move-result v1

    .line 1358
    if-eqz v1, :cond_5b

    .line 1359
    .line 1360
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionIdentifier()Ljava/lang/String;

    .line 1361
    .line 1362
    .line 1363
    move-result-object v1

    .line 1364
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionIdentifier()Ljava/lang/String;

    .line 1365
    .line 1366
    .line 1367
    move-result-object v2

    .line 1368
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1369
    .line 1370
    .line 1371
    move-result v1

    .line 1372
    if-nez v1, :cond_5b

    .line 1373
    .line 1374
    return v3

    .line 1375
    :cond_5b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionPriority()Z

    .line 1376
    .line 1377
    .line 1378
    move-result v1

    .line 1379
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionPriority()Z

    .line 1380
    .line 1381
    .line 1382
    move-result v2

    .line 1383
    if-eq v1, v2, :cond_5c

    .line 1384
    .line 1385
    return v3

    .line 1386
    :cond_5c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionPriority()Z

    .line 1387
    .line 1388
    .line 1389
    move-result v1

    .line 1390
    if-eqz v1, :cond_5d

    .line 1391
    .line 1392
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionPriority_:I

    .line 1393
    .line 1394
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionPriority_:I

    .line 1395
    .line 1396
    if-eq v1, v2, :cond_5d

    .line 1397
    .line 1398
    return v3

    .line 1399
    :cond_5d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionFilePath()Z

    .line 1400
    .line 1401
    .line 1402
    move-result v1

    .line 1403
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionFilePath()Z

    .line 1404
    .line 1405
    .line 1406
    move-result v2

    .line 1407
    if-eq v1, v2, :cond_5e

    .line 1408
    .line 1409
    return v3

    .line 1410
    :cond_5e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionFilePath()Z

    .line 1411
    .line 1412
    .line 1413
    move-result v1

    .line 1414
    if-eqz v1, :cond_5f

    .line 1415
    .line 1416
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionFilePath()Ljava/lang/String;

    .line 1417
    .line 1418
    .line 1419
    move-result-object v1

    .line 1420
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionFilePath()Ljava/lang/String;

    .line 1421
    .line 1422
    .line 1423
    move-result-object v2

    .line 1424
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1425
    .line 1426
    .line 1427
    move-result v1

    .line 1428
    if-nez v1, :cond_5f

    .line 1429
    .line 1430
    return v3

    .line 1431
    :cond_5f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionRevision()Z

    .line 1432
    .line 1433
    .line 1434
    move-result v1

    .line 1435
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionRevision()Z

    .line 1436
    .line 1437
    .line 1438
    move-result v2

    .line 1439
    if-eq v1, v2, :cond_60

    .line 1440
    .line 1441
    return v3

    .line 1442
    :cond_60
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionRevision()Z

    .line 1443
    .line 1444
    .line 1445
    move-result v1

    .line 1446
    if-eqz v1, :cond_61

    .line 1447
    .line 1448
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionRevision()Ljava/lang/String;

    .line 1449
    .line 1450
    .line 1451
    move-result-object v1

    .line 1452
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionRevision()Ljava/lang/String;

    .line 1453
    .line 1454
    .line 1455
    move-result-object v2

    .line 1456
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1457
    .line 1458
    .line 1459
    move-result v1

    .line 1460
    if-nez v1, :cond_61

    .line 1461
    .line 1462
    return v3

    .line 1463
    :cond_61
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionMetadata()Z

    .line 1464
    .line 1465
    .line 1466
    move-result v1

    .line 1467
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionMetadata()Z

    .line 1468
    .line 1469
    .line 1470
    move-result v2

    .line 1471
    if-eq v1, v2, :cond_62

    .line 1472
    .line 1473
    return v3

    .line 1474
    :cond_62
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionMetadata()Z

    .line 1475
    .line 1476
    .line 1477
    move-result v1

    .line 1478
    if-eqz v1, :cond_63

    .line 1479
    .line 1480
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionMetadata()Lcom/google/protobuf/h;

    .line 1481
    .line 1482
    .line 1483
    move-result-object v1

    .line 1484
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionMetadata()Lcom/google/protobuf/h;

    .line 1485
    .line 1486
    .line 1487
    move-result-object v2

    .line 1488
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 1489
    .line 1490
    .line 1491
    move-result v1

    .line 1492
    if-nez v1, :cond_63

    .line 1493
    .line 1494
    return v3

    .line 1495
    :cond_63
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionType()Z

    .line 1496
    .line 1497
    .line 1498
    move-result v1

    .line 1499
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionType()Z

    .line 1500
    .line 1501
    .line 1502
    move-result v2

    .line 1503
    if-eq v1, v2, :cond_64

    .line 1504
    .line 1505
    return v3

    .line 1506
    :cond_64
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionType()Z

    .line 1507
    .line 1508
    .line 1509
    move-result v1

    .line 1510
    if-eqz v1, :cond_65

    .line 1511
    .line 1512
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionType()Ljava/lang/String;

    .line 1513
    .line 1514
    .line 1515
    move-result-object v1

    .line 1516
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionType()Ljava/lang/String;

    .line 1517
    .line 1518
    .line 1519
    move-result-object v2

    .line 1520
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1521
    .line 1522
    .line 1523
    move-result v1

    .line 1524
    if-nez v1, :cond_65

    .line 1525
    .line 1526
    return v3

    .line 1527
    :cond_65
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasTrueCompletion()Z

    .line 1528
    .line 1529
    .line 1530
    move-result v1

    .line 1531
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasTrueCompletion()Z

    .line 1532
    .line 1533
    .line 1534
    move-result v2

    .line 1535
    if-eq v1, v2, :cond_66

    .line 1536
    .line 1537
    return v3

    .line 1538
    :cond_66
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasTrueCompletion()Z

    .line 1539
    .line 1540
    .line 1541
    move-result v1

    .line 1542
    if-eqz v1, :cond_67

    .line 1543
    .line 1544
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getTrueCompletion()Z

    .line 1545
    .line 1546
    .line 1547
    move-result v1

    .line 1548
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getTrueCompletion()Z

    .line 1549
    .line 1550
    .line 1551
    move-result v2

    .line 1552
    if-eq v1, v2, :cond_67

    .line 1553
    .line 1554
    return v3

    .line 1555
    :cond_67
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackAuthorizationToken()Z

    .line 1556
    .line 1557
    .line 1558
    move-result v1

    .line 1559
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackAuthorizationToken()Z

    .line 1560
    .line 1561
    .line 1562
    move-result v2

    .line 1563
    if-eq v1, v2, :cond_68

    .line 1564
    .line 1565
    return v3

    .line 1566
    :cond_68
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackAuthorizationToken()Z

    .line 1567
    .line 1568
    .line 1569
    move-result v1

    .line 1570
    if-eqz v1, :cond_69

    .line 1571
    .line 1572
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackAuthorizationToken()Ljava/lang/String;

    .line 1573
    .line 1574
    .line 1575
    move-result-object v1

    .line 1576
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackAuthorizationToken()Ljava/lang/String;

    .line 1577
    .line 1578
    .line 1579
    move-result-object v2

    .line 1580
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1581
    .line 1582
    .line 1583
    move-result v1

    .line 1584
    if-nez v1, :cond_69

    .line 1585
    .line 1586
    return v3

    .line 1587
    :cond_69
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasEventNoticeType()Z

    .line 1588
    .line 1589
    .line 1590
    move-result v1

    .line 1591
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasEventNoticeType()Z

    .line 1592
    .line 1593
    .line 1594
    move-result v2

    .line 1595
    if-eq v1, v2, :cond_6a

    .line 1596
    .line 1597
    return v3

    .line 1598
    :cond_6a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasEventNoticeType()Z

    .line 1599
    .line 1600
    .line 1601
    move-result v1

    .line 1602
    if-eqz v1, :cond_6b

    .line 1603
    .line 1604
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getEventNoticeType()Ljava/lang/String;

    .line 1605
    .line 1606
    .line 1607
    move-result-object v1

    .line 1608
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getEventNoticeType()Ljava/lang/String;

    .line 1609
    .line 1610
    .line 1611
    move-result-object v2

    .line 1612
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1613
    .line 1614
    .line 1615
    move-result v1

    .line 1616
    if-nez v1, :cond_6b

    .line 1617
    .line 1618
    return v3

    .line 1619
    :cond_6b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasEventNoticeIdentifier()Z

    .line 1620
    .line 1621
    .line 1622
    move-result v1

    .line 1623
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasEventNoticeIdentifier()Z

    .line 1624
    .line 1625
    .line 1626
    move-result v2

    .line 1627
    if-eq v1, v2, :cond_6c

    .line 1628
    .line 1629
    return v3

    .line 1630
    :cond_6c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasEventNoticeIdentifier()Z

    .line 1631
    .line 1632
    .line 1633
    move-result v1

    .line 1634
    if-eqz v1, :cond_6d

    .line 1635
    .line 1636
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getEventNoticeIdentifier()Ljava/lang/String;

    .line 1637
    .line 1638
    .line 1639
    move-result-object v1

    .line 1640
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getEventNoticeIdentifier()Ljava/lang/String;

    .line 1641
    .line 1642
    .line 1643
    move-result-object v2

    .line 1644
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1645
    .line 1646
    .line 1647
    move-result v1

    .line 1648
    if-nez v1, :cond_6d

    .line 1649
    .line 1650
    return v3

    .line 1651
    :cond_6d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSharedPlaybackSessionIdentifier()Z

    .line 1652
    .line 1653
    .line 1654
    move-result v1

    .line 1655
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSharedPlaybackSessionIdentifier()Z

    .line 1656
    .line 1657
    .line 1658
    move-result v2

    .line 1659
    if-eq v1, v2, :cond_6e

    .line 1660
    .line 1661
    return v3

    .line 1662
    :cond_6e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSharedPlaybackSessionIdentifier()Z

    .line 1663
    .line 1664
    .line 1665
    move-result v1

    .line 1666
    if-eqz v1, :cond_6f

    .line 1667
    .line 1668
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSharedPlaybackSessionIdentifier()Ljava/lang/String;

    .line 1669
    .line 1670
    .line 1671
    move-result-object v1

    .line 1672
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSharedPlaybackSessionIdentifier()Ljava/lang/String;

    .line 1673
    .line 1674
    .line 1675
    move-result-object v2

    .line 1676
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1677
    .line 1678
    .line 1679
    move-result v1

    .line 1680
    if-nez v1, :cond_6f

    .line 1681
    .line 1682
    return v3

    .line 1683
    :cond_6f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasCommandTimeout()Z

    .line 1684
    .line 1685
    .line 1686
    move-result v1

    .line 1687
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasCommandTimeout()Z

    .line 1688
    .line 1689
    .line 1690
    move-result v2

    .line 1691
    if-eq v1, v2, :cond_70

    .line 1692
    .line 1693
    return v3

    .line 1694
    :cond_70
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasCommandTimeout()Z

    .line 1695
    .line 1696
    .line 1697
    move-result v1

    .line 1698
    if-eqz v1, :cond_71

    .line 1699
    .line 1700
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getCommandTimeout()D

    .line 1701
    .line 1702
    .line 1703
    move-result-wide v1

    .line 1704
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 1705
    .line 1706
    .line 1707
    move-result-wide v1

    .line 1708
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getCommandTimeout()D

    .line 1709
    .line 1710
    .line 1711
    move-result-wide v4

    .line 1712
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 1713
    .line 1714
    .line 1715
    move-result-wide v4

    .line 1716
    cmp-long v1, v1, v4

    .line 1717
    .line 1718
    if-eqz v1, :cond_71

    .line 1719
    .line 1720
    return v3

    .line 1721
    :cond_71
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAssistantTTSEndTimestamp()Z

    .line 1722
    .line 1723
    .line 1724
    move-result v1

    .line 1725
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAssistantTTSEndTimestamp()Z

    .line 1726
    .line 1727
    .line 1728
    move-result v2

    .line 1729
    if-eq v1, v2, :cond_72

    .line 1730
    .line 1731
    return v3

    .line 1732
    :cond_72
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAssistantTTSEndTimestamp()Z

    .line 1733
    .line 1734
    .line 1735
    move-result v1

    .line 1736
    if-eqz v1, :cond_73

    .line 1737
    .line 1738
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAssistantTTSEndTimestamp()D

    .line 1739
    .line 1740
    .line 1741
    move-result-wide v1

    .line 1742
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 1743
    .line 1744
    .line 1745
    move-result-wide v1

    .line 1746
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAssistantTTSEndTimestamp()D

    .line 1747
    .line 1748
    .line 1749
    move-result-wide v4

    .line 1750
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 1751
    .line 1752
    .line 1753
    move-result-wide v4

    .line 1754
    cmp-long v1, v1, v4

    .line 1755
    .line 1756
    if-eqz v1, :cond_73

    .line 1757
    .line 1758
    return v3

    .line 1759
    :cond_73
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAssistantCommandSendTimestamp()Z

    .line 1760
    .line 1761
    .line 1762
    move-result v1

    .line 1763
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAssistantCommandSendTimestamp()Z

    .line 1764
    .line 1765
    .line 1766
    move-result v2

    .line 1767
    if-eq v1, v2, :cond_74

    .line 1768
    .line 1769
    return v3

    .line 1770
    :cond_74
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAssistantCommandSendTimestamp()Z

    .line 1771
    .line 1772
    .line 1773
    move-result v1

    .line 1774
    if-eqz v1, :cond_75

    .line 1775
    .line 1776
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAssistantCommandSendTimestamp()D

    .line 1777
    .line 1778
    .line 1779
    move-result-wide v1

    .line 1780
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 1781
    .line 1782
    .line 1783
    move-result-wide v1

    .line 1784
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAssistantCommandSendTimestamp()D

    .line 1785
    .line 1786
    .line 1787
    move-result-wide v4

    .line 1788
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 1789
    .line 1790
    .line 1791
    move-result-wide v4

    .line 1792
    cmp-long v1, v1, v4

    .line 1793
    .line 1794
    if-eqz v1, :cond_75

    .line 1795
    .line 1796
    return v3

    .line 1797
    :cond_75
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasOriginatingDeviceUID()Z

    .line 1798
    .line 1799
    .line 1800
    move-result v1

    .line 1801
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasOriginatingDeviceUID()Z

    .line 1802
    .line 1803
    .line 1804
    move-result v2

    .line 1805
    if-eq v1, v2, :cond_76

    .line 1806
    .line 1807
    return v3

    .line 1808
    :cond_76
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasOriginatingDeviceUID()Z

    .line 1809
    .line 1810
    .line 1811
    move-result v1

    .line 1812
    if-eqz v1, :cond_77

    .line 1813
    .line 1814
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getOriginatingDeviceUID()Ljava/lang/String;

    .line 1815
    .line 1816
    .line 1817
    move-result-object v1

    .line 1818
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getOriginatingDeviceUID()Ljava/lang/String;

    .line 1819
    .line 1820
    .line 1821
    move-result-object v2

    .line 1822
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1823
    .line 1824
    .line 1825
    move-result v1

    .line 1826
    if-nez v1, :cond_77

    .line 1827
    .line 1828
    return v3

    .line 1829
    :cond_77
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasDestinationDeviceUIDs()Z

    .line 1830
    .line 1831
    .line 1832
    move-result v1

    .line 1833
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasDestinationDeviceUIDs()Z

    .line 1834
    .line 1835
    .line 1836
    move-result v2

    .line 1837
    if-eq v1, v2, :cond_78

    .line 1838
    .line 1839
    return v3

    .line 1840
    :cond_78
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasDestinationDeviceUIDs()Z

    .line 1841
    .line 1842
    .line 1843
    move-result v1

    .line 1844
    if-eqz v1, :cond_79

    .line 1845
    .line 1846
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDestinationDeviceUIDs()Lcom/google/protobuf/h;

    .line 1847
    .line 1848
    .line 1849
    move-result-object v1

    .line 1850
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDestinationDeviceUIDs()Lcom/google/protobuf/h;

    .line 1851
    .line 1852
    .line 1853
    move-result-object v2

    .line 1854
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 1855
    .line 1856
    .line 1857
    move-result v1

    .line 1858
    if-nez v1, :cond_79

    .line 1859
    .line 1860
    return v3

    .line 1861
    :cond_79
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasDesiredSessionID()Z

    .line 1862
    .line 1863
    .line 1864
    move-result v1

    .line 1865
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasDesiredSessionID()Z

    .line 1866
    .line 1867
    .line 1868
    move-result v2

    .line 1869
    if-eq v1, v2, :cond_7a

    .line 1870
    .line 1871
    return v3

    .line 1872
    :cond_7a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasDesiredSessionID()Z

    .line 1873
    .line 1874
    .line 1875
    move-result v1

    .line 1876
    if-eqz v1, :cond_7b

    .line 1877
    .line 1878
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDesiredSessionID()Ljava/lang/String;

    .line 1879
    .line 1880
    .line 1881
    move-result-object v1

    .line 1882
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDesiredSessionID()Ljava/lang/String;

    .line 1883
    .line 1884
    .line 1885
    move-result-object v2

    .line 1886
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1887
    .line 1888
    .line 1889
    move-result v1

    .line 1890
    if-nez v1, :cond_7b

    .line 1891
    .line 1892
    return v3

    .line 1893
    :cond_7b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAlwaysIgnoreDuringCall()Z

    .line 1894
    .line 1895
    .line 1896
    move-result v1

    .line 1897
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAlwaysIgnoreDuringCall()Z

    .line 1898
    .line 1899
    .line 1900
    move-result v2

    .line 1901
    if-eq v1, v2, :cond_7c

    .line 1902
    .line 1903
    return v3

    .line 1904
    :cond_7c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAlwaysIgnoreDuringCall()Z

    .line 1905
    .line 1906
    .line 1907
    move-result v1

    .line 1908
    if-eqz v1, :cond_7d

    .line 1909
    .line 1910
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAlwaysIgnoreDuringCall()Z

    .line 1911
    .line 1912
    .line 1913
    move-result v1

    .line 1914
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAlwaysIgnoreDuringCall()Z

    .line 1915
    .line 1916
    .line 1917
    move-result v2

    .line 1918
    if-eq v1, v2, :cond_7d

    .line 1919
    .line 1920
    return v3

    .line 1921
    :cond_7d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAlwaysIgnoreDuringSharePlay()Z

    .line 1922
    .line 1923
    .line 1924
    move-result v1

    .line 1925
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAlwaysIgnoreDuringSharePlay()Z

    .line 1926
    .line 1927
    .line 1928
    move-result v2

    .line 1929
    if-eq v1, v2, :cond_7e

    .line 1930
    .line 1931
    return v3

    .line 1932
    :cond_7e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAlwaysIgnoreDuringSharePlay()Z

    .line 1933
    .line 1934
    .line 1935
    move-result v1

    .line 1936
    if-eqz v1, :cond_7f

    .line 1937
    .line 1938
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAlwaysIgnoreDuringSharePlay()Z

    .line 1939
    .line 1940
    .line 1941
    move-result v1

    .line 1942
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAlwaysIgnoreDuringSharePlay()Z

    .line 1943
    .line 1944
    .line 1945
    move-result v2

    .line 1946
    if-eq v1, v2, :cond_7f

    .line 1947
    .line 1948
    return v3

    .line 1949
    :cond_7f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasCommandSequenceUUID()Z

    .line 1950
    .line 1951
    .line 1952
    move-result v1

    .line 1953
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasCommandSequenceUUID()Z

    .line 1954
    .line 1955
    .line 1956
    move-result v2

    .line 1957
    if-eq v1, v2, :cond_80

    .line 1958
    .line 1959
    return v3

    .line 1960
    :cond_80
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasCommandSequenceUUID()Z

    .line 1961
    .line 1962
    .line 1963
    move-result v1

    .line 1964
    if-eqz v1, :cond_81

    .line 1965
    .line 1966
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getCommandSequenceUUID()Ljava/lang/String;

    .line 1967
    .line 1968
    .line 1969
    move-result-object v1

    .line 1970
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getCommandSequenceUUID()Ljava/lang/String;

    .line 1971
    .line 1972
    .line 1973
    move-result-object v2

    .line 1974
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1975
    .line 1976
    .line 1977
    move-result v1

    .line 1978
    if-nez v1, :cond_81

    .line 1979
    .line 1980
    return v3

    .line 1981
    :cond_81
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasOriginatedFromRemoteDevice()Z

    .line 1982
    .line 1983
    .line 1984
    move-result v1

    .line 1985
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasOriginatedFromRemoteDevice()Z

    .line 1986
    .line 1987
    .line 1988
    move-result v2

    .line 1989
    if-eq v1, v2, :cond_82

    .line 1990
    .line 1991
    return v3

    .line 1992
    :cond_82
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasOriginatedFromRemoteDevice()Z

    .line 1993
    .line 1994
    .line 1995
    move-result v1

    .line 1996
    if-eqz v1, :cond_83

    .line 1997
    .line 1998
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getOriginatedFromRemoteDevice()Z

    .line 1999
    .line 2000
    .line 2001
    move-result v1

    .line 2002
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getOriginatedFromRemoteDevice()Z

    .line 2003
    .line 2004
    .line 2005
    move-result v2

    .line 2006
    if-eq v1, v2, :cond_83

    .line 2007
    .line 2008
    return v3

    .line 2009
    :cond_83
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSiriTurnIdentifier()Z

    .line 2010
    .line 2011
    .line 2012
    move-result v1

    .line 2013
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSiriTurnIdentifier()Z

    .line 2014
    .line 2015
    .line 2016
    move-result v2

    .line 2017
    if-eq v1, v2, :cond_84

    .line 2018
    .line 2019
    return v3

    .line 2020
    :cond_84
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSiriTurnIdentifier()Z

    .line 2021
    .line 2022
    .line 2023
    move-result v1

    .line 2024
    if-eqz v1, :cond_85

    .line 2025
    .line 2026
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSiriTurnIdentifier()Ljava/lang/String;

    .line 2027
    .line 2028
    .line 2029
    move-result-object v1

    .line 2030
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSiriTurnIdentifier()Ljava/lang/String;

    .line 2031
    .line 2032
    .line 2033
    move-result-object v2

    .line 2034
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2035
    .line 2036
    .line 2037
    move-result v1

    .line 2038
    if-nez v1, :cond_85

    .line 2039
    .line 2040
    return v3

    .line 2041
    :cond_85
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSiriSearchDataSetIdentifier()Z

    .line 2042
    .line 2043
    .line 2044
    move-result v1

    .line 2045
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSiriSearchDataSetIdentifier()Z

    .line 2046
    .line 2047
    .line 2048
    move-result v2

    .line 2049
    if-eq v1, v2, :cond_86

    .line 2050
    .line 2051
    return v3

    .line 2052
    :cond_86
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSiriSearchDataSetIdentifier()Z

    .line 2053
    .line 2054
    .line 2055
    move-result v1

    .line 2056
    if-eqz v1, :cond_87

    .line 2057
    .line 2058
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSiriSearchDataSetIdentifier()Ljava/lang/String;

    .line 2059
    .line 2060
    .line 2061
    move-result-object v1

    .line 2062
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSiriSearchDataSetIdentifier()Ljava/lang/String;

    .line 2063
    .line 2064
    .line 2065
    move-result-object v2

    .line 2066
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2067
    .line 2068
    .line 2069
    move-result v1

    .line 2070
    if-nez v1, :cond_87

    .line 2071
    .line 2072
    return v3

    .line 2073
    :cond_87
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPrepareForSetQueueIsProactive()Z

    .line 2074
    .line 2075
    .line 2076
    move-result v1

    .line 2077
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPrepareForSetQueueIsProactive()Z

    .line 2078
    .line 2079
    .line 2080
    move-result v2

    .line 2081
    if-eq v1, v2, :cond_88

    .line 2082
    .line 2083
    return v3

    .line 2084
    :cond_88
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPrepareForSetQueueIsProactive()Z

    .line 2085
    .line 2086
    .line 2087
    move-result v1

    .line 2088
    if-eqz v1, :cond_89

    .line 2089
    .line 2090
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPrepareForSetQueueIsProactive()Z

    .line 2091
    .line 2092
    .line 2093
    move-result v1

    .line 2094
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPrepareForSetQueueIsProactive()Z

    .line 2095
    .line 2096
    .line 2097
    move-result v2

    .line 2098
    if-eq v1, v2, :cond_89

    .line 2099
    .line 2100
    return v3

    .line 2101
    :cond_89
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPrepareForSetQueueProactiveReason()Z

    .line 2102
    .line 2103
    .line 2104
    move-result v1

    .line 2105
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPrepareForSetQueueProactiveReason()Z

    .line 2106
    .line 2107
    .line 2108
    move-result v2

    .line 2109
    if-eq v1, v2, :cond_8a

    .line 2110
    .line 2111
    return v3

    .line 2112
    :cond_8a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPrepareForSetQueueProactiveReason()Z

    .line 2113
    .line 2114
    .line 2115
    move-result v1

    .line 2116
    if-eqz v1, :cond_8b

    .line 2117
    .line 2118
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPrepareForSetQueueProactiveReason()Ljava/lang/String;

    .line 2119
    .line 2120
    .line 2121
    move-result-object v1

    .line 2122
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPrepareForSetQueueProactiveReason()Ljava/lang/String;

    .line 2123
    .line 2124
    .line 2125
    move-result-object v2

    .line 2126
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2127
    .line 2128
    .line 2129
    move-result v1

    .line 2130
    if-nez v1, :cond_8b

    .line 2131
    .line 2132
    return v3

    .line 2133
    :cond_8b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPrepareForSetQueueProactiveReasonType()Z

    .line 2134
    .line 2135
    .line 2136
    move-result v1

    .line 2137
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPrepareForSetQueueProactiveReasonType()Z

    .line 2138
    .line 2139
    .line 2140
    move-result v2

    .line 2141
    if-eq v1, v2, :cond_8c

    .line 2142
    .line 2143
    return v3

    .line 2144
    :cond_8c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPrepareForSetQueueProactiveReasonType()Z

    .line 2145
    .line 2146
    .line 2147
    move-result v1

    .line 2148
    if-eqz v1, :cond_8d

    .line 2149
    .line 2150
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReasonType_:I

    .line 2151
    .line 2152
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReasonType_:I

    .line 2153
    .line 2154
    if-eq v1, v2, :cond_8d

    .line 2155
    .line 2156
    return v3

    .line 2157
    :cond_8d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasApplicationUserIdentity()Z

    .line 2158
    .line 2159
    .line 2160
    move-result v1

    .line 2161
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasApplicationUserIdentity()Z

    .line 2162
    .line 2163
    .line 2164
    move-result v2

    .line 2165
    if-eq v1, v2, :cond_8e

    .line 2166
    .line 2167
    return v3

    .line 2168
    :cond_8e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasApplicationUserIdentity()Z

    .line 2169
    .line 2170
    .line 2171
    move-result v1

    .line 2172
    if-eqz v1, :cond_8f

    .line 2173
    .line 2174
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getApplicationUserIdentity()Lcom/google/protobuf/h;

    .line 2175
    .line 2176
    .line 2177
    move-result-object v1

    .line 2178
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getApplicationUserIdentity()Lcom/google/protobuf/h;

    .line 2179
    .line 2180
    .line 2181
    move-result-object v2

    .line 2182
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 2183
    .line 2184
    .line 2185
    move-result v1

    .line 2186
    if-nez v1, :cond_8f

    .line 2187
    .line 2188
    return v3

    .line 2189
    :cond_8f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSystemAppPlaybackQueue()Z

    .line 2190
    .line 2191
    .line 2192
    move-result v1

    .line 2193
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSystemAppPlaybackQueue()Z

    .line 2194
    .line 2195
    .line 2196
    move-result v2

    .line 2197
    if-eq v1, v2, :cond_90

    .line 2198
    .line 2199
    return v3

    .line 2200
    :cond_90
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSystemAppPlaybackQueue()Z

    .line 2201
    .line 2202
    .line 2203
    move-result v1

    .line 2204
    if-eqz v1, :cond_91

    .line 2205
    .line 2206
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSystemAppPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 2207
    .line 2208
    .line 2209
    move-result-object v1

    .line 2210
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSystemAppPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 2211
    .line 2212
    .line 2213
    move-result-object v2

    .line 2214
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;->equals(Ljava/lang/Object;)Z

    .line 2215
    .line 2216
    .line 2217
    move-result v1

    .line 2218
    if-nez v1, :cond_91

    .line 2219
    .line 2220
    return v3

    .line 2221
    :cond_91
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlActive()Z

    .line 2222
    .line 2223
    .line 2224
    move-result v1

    .line 2225
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlActive()Z

    .line 2226
    .line 2227
    .line 2228
    move-result v2

    .line 2229
    if-eq v1, v2, :cond_92

    .line 2230
    .line 2231
    return v3

    .line 2232
    :cond_92
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlActive()Z

    .line 2233
    .line 2234
    .line 2235
    move-result v1

    .line 2236
    if-eqz v1, :cond_93

    .line 2237
    .line 2238
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlActive()Z

    .line 2239
    .line 2240
    .line 2241
    move-result v1

    .line 2242
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlActive()Z

    .line 2243
    .line 2244
    .line 2245
    move-result v2

    .line 2246
    if-eq v1, v2, :cond_93

    .line 2247
    .line 2248
    return v3

    .line 2249
    :cond_93
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlLevel()Z

    .line 2250
    .line 2251
    .line 2252
    move-result v1

    .line 2253
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlLevel()Z

    .line 2254
    .line 2255
    .line 2256
    move-result v2

    .line 2257
    if-eq v1, v2, :cond_94

    .line 2258
    .line 2259
    return v3

    .line 2260
    :cond_94
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlLevel()Z

    .line 2261
    .line 2262
    .line 2263
    move-result v1

    .line 2264
    if-eqz v1, :cond_95

    .line 2265
    .line 2266
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlLevel()F

    .line 2267
    .line 2268
    .line 2269
    move-result v1

    .line 2270
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 2271
    .line 2272
    .line 2273
    move-result v1

    .line 2274
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlLevel()F

    .line 2275
    .line 2276
    .line 2277
    move-result v2

    .line 2278
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 2279
    .line 2280
    .line 2281
    move-result v2

    .line 2282
    if-eq v1, v2, :cond_95

    .line 2283
    .line 2284
    return v3

    .line 2285
    :cond_95
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlMinLevel()Z

    .line 2286
    .line 2287
    .line 2288
    move-result v1

    .line 2289
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlMinLevel()Z

    .line 2290
    .line 2291
    .line 2292
    move-result v2

    .line 2293
    if-eq v1, v2, :cond_96

    .line 2294
    .line 2295
    return v3

    .line 2296
    :cond_96
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlMinLevel()Z

    .line 2297
    .line 2298
    .line 2299
    move-result v1

    .line 2300
    if-eqz v1, :cond_97

    .line 2301
    .line 2302
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlMinLevel()F

    .line 2303
    .line 2304
    .line 2305
    move-result v1

    .line 2306
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 2307
    .line 2308
    .line 2309
    move-result v1

    .line 2310
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlMinLevel()F

    .line 2311
    .line 2312
    .line 2313
    move-result v2

    .line 2314
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 2315
    .line 2316
    .line 2317
    move-result v2

    .line 2318
    if-eq v1, v2, :cond_97

    .line 2319
    .line 2320
    return v3

    .line 2321
    :cond_97
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlMaxLevel()Z

    .line 2322
    .line 2323
    .line 2324
    move-result v1

    .line 2325
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlMaxLevel()Z

    .line 2326
    .line 2327
    .line 2328
    move-result v2

    .line 2329
    if-eq v1, v2, :cond_98

    .line 2330
    .line 2331
    return v3

    .line 2332
    :cond_98
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlMaxLevel()Z

    .line 2333
    .line 2334
    .line 2335
    move-result v1

    .line 2336
    if-eqz v1, :cond_99

    .line 2337
    .line 2338
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlMaxLevel()F

    .line 2339
    .line 2340
    .line 2341
    move-result v1

    .line 2342
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 2343
    .line 2344
    .line 2345
    move-result v1

    .line 2346
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlMaxLevel()F

    .line 2347
    .line 2348
    .line 2349
    move-result v2

    .line 2350
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 2351
    .line 2352
    .line 2353
    move-result v2

    .line 2354
    if-eq v1, v2, :cond_99

    .line 2355
    .line 2356
    return v3

    .line 2357
    :cond_99
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlContinuous()Z

    .line 2358
    .line 2359
    .line 2360
    move-result v1

    .line 2361
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlContinuous()Z

    .line 2362
    .line 2363
    .line 2364
    move-result v2

    .line 2365
    if-eq v1, v2, :cond_9a

    .line 2366
    .line 2367
    return v3

    .line 2368
    :cond_9a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlContinuous()Z

    .line 2369
    .line 2370
    .line 2371
    move-result v1

    .line 2372
    if-eqz v1, :cond_9b

    .line 2373
    .line 2374
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlContinuous()Z

    .line 2375
    .line 2376
    .line 2377
    move-result v1

    .line 2378
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlContinuous()Z

    .line 2379
    .line 2380
    .line 2381
    move-result v2

    .line 2382
    if-eq v1, v2, :cond_9b

    .line 2383
    .line 2384
    return v3

    .line 2385
    :cond_9b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAssociatedParticipantIdentifier()Z

    .line 2386
    .line 2387
    .line 2388
    move-result v1

    .line 2389
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAssociatedParticipantIdentifier()Z

    .line 2390
    .line 2391
    .line 2392
    move-result v2

    .line 2393
    if-eq v1, v2, :cond_9c

    .line 2394
    .line 2395
    return v3

    .line 2396
    :cond_9c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAssociatedParticipantIdentifier()Z

    .line 2397
    .line 2398
    .line 2399
    move-result v1

    .line 2400
    if-eqz v1, :cond_9d

    .line 2401
    .line 2402
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAssociatedParticipantIdentifier()Ljava/lang/String;

    .line 2403
    .line 2404
    .line 2405
    move-result-object v1

    .line 2406
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAssociatedParticipantIdentifier()Ljava/lang/String;

    .line 2407
    .line 2408
    .line 2409
    move-result-object v2

    .line 2410
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2411
    .line 2412
    .line 2413
    move-result v1

    .line 2414
    if-nez v1, :cond_9d

    .line 2415
    .line 2416
    return v3

    .line 2417
    :cond_9d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSleepTimerTime()Z

    .line 2418
    .line 2419
    .line 2420
    move-result v1

    .line 2421
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSleepTimerTime()Z

    .line 2422
    .line 2423
    .line 2424
    move-result v2

    .line 2425
    if-eq v1, v2, :cond_9e

    .line 2426
    .line 2427
    return v3

    .line 2428
    :cond_9e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSleepTimerTime()Z

    .line 2429
    .line 2430
    .line 2431
    move-result v1

    .line 2432
    if-eqz v1, :cond_9f

    .line 2433
    .line 2434
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSleepTimerTime()D

    .line 2435
    .line 2436
    .line 2437
    move-result-wide v1

    .line 2438
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 2439
    .line 2440
    .line 2441
    move-result-wide v1

    .line 2442
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSleepTimerTime()D

    .line 2443
    .line 2444
    .line 2445
    move-result-wide v4

    .line 2446
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 2447
    .line 2448
    .line 2449
    move-result-wide v4

    .line 2450
    cmp-long v1, v1, v4

    .line 2451
    .line 2452
    if-eqz v1, :cond_9f

    .line 2453
    .line 2454
    return v3

    .line 2455
    :cond_9f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSleepTimerStopMode()Z

    .line 2456
    .line 2457
    .line 2458
    move-result v1

    .line 2459
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSleepTimerStopMode()Z

    .line 2460
    .line 2461
    .line 2462
    move-result v2

    .line 2463
    if-eq v1, v2, :cond_a0

    .line 2464
    .line 2465
    return v3

    .line 2466
    :cond_a0
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSleepTimerStopMode()Z

    .line 2467
    .line 2468
    .line 2469
    move-result v1

    .line 2470
    if-eqz v1, :cond_a1

    .line 2471
    .line 2472
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sleepTimerStopMode_:I

    .line 2473
    .line 2474
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sleepTimerStopMode_:I

    .line 2475
    .line 2476
    if-eq v1, v2, :cond_a1

    .line 2477
    .line 2478
    return v3

    .line 2479
    :cond_a1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 2480
    .line 2481
    .line 2482
    move-result-object p0

    .line 2483
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 2484
    .line 2485
    .line 2486
    move-result-object p1

    .line 2487
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 2488
    .line 2489
    .line 2490
    move-result p0

    .line 2491
    if-nez p0, :cond_a2

    .line 2492
    .line 2493
    return v3

    .line 2494
    :cond_a2
    return v0
.end method

.method public getAlwaysIgnoreDuringCall()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->alwaysIgnoreDuringCall_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getAlwaysIgnoreDuringSharePlay()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->alwaysIgnoreDuringSharePlay_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getApplicationUserIdentity()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->applicationUserIdentity_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAssistantCommandSendTimestamp()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->assistantCommandSendTimestamp_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getAssistantTTSEndTimestamp()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->assistantTTSEndTimestamp_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getAssociatedParticipantIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->associatedParticipantIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getAssociatedParticipantIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->associatedParticipantIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->associatedParticipantIdentifier_:Ljava/lang/Object;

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

.method public getBeginSeek()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->beginSeek_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getCommandID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getCommandIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandID_:Ljava/lang/Object;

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

.method public getCommandSequenceUUID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandSequenceUUID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandSequenceUUID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getCommandSequenceUUIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandSequenceUUID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandSequenceUUID_:Ljava/lang/Object;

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

.method public getCommandTimeout()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandTimeout_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getContentItemID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contentItemID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contentItemID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getContentItemIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contentItemID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contentItemID_:Ljava/lang/Object;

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

.method public getContextID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contextID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contextID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getContextIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contextID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contextID_:Ljava/lang/Object;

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

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDesiredSessionID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->desiredSessionID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->desiredSessionID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getDesiredSessionIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->desiredSessionID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->desiredSessionID_:Ljava/lang/Object;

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

.method public getDestinationAppDisplayID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationAppDisplayID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getDestinationAppDisplayIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationAppDisplayID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationAppDisplayID_:Ljava/lang/Object;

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

.method public getDestinationDeviceUIDs()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationDeviceUIDs_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getEndSeek()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->endSeek_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getEventNoticeIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getEventNoticeIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeIdentifier_:Ljava/lang/Object;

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

.method public getEventNoticeType()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeType_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeType_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getEventNoticeTypeBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeType_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeType_:Ljava/lang/Object;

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

.method public getExternalPlayerCommand()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->externalPlayerCommand_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getHomeKitUserIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->homeKitUserIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getHomeKitUserIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->homeKitUserIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->homeKitUserIdentifier_:Ljava/lang/Object;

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

.method public getInsertAfterContentItemID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertAfterContentItemID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getInsertAfterContentItemIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertAfterContentItemID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertAfterContentItemID_:Ljava/lang/Object;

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

.method public getInsertBeforeContentItemID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertBeforeContentItemID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getInsertBeforeContentItemIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertBeforeContentItemID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertBeforeContentItemID_:Ljava/lang/Object;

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

.method public getLanguageOption()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->languageOption_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMediaType()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->mediaType_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->mediaType_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getMediaTypeBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->mediaType_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->mediaType_:Ljava/lang/Object;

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

.method public getNegative()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->negative_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getNowPlayingContentItemID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->nowPlayingContentItemID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getNowPlayingContentItemIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->nowPlayingContentItemID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->nowPlayingContentItemID_:Ljava/lang/Object;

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

.method public getOriginatedFromRemoteDevice()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->originatedFromRemoteDevice_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getOriginatingDeviceUID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->originatingDeviceUID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->originatingDeviceUID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getOriginatingDeviceUIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->originatingDeviceUID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->originatingDeviceUID_:Ljava/lang/Object;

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

.method public getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackAuthorizationToken()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackAuthorizationToken_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getPlaybackAuthorizationTokenBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackAuthorizationToken_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackAuthorizationToken_:Ljava/lang/Object;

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

.method public getPlaybackPosition()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackPosition_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPlaybackQueueContext()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueContext_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackQueueDestinationOffset()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueDestinationOffset_:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackQueueInsertionPosition()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueInsertionPosition_:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackQueueOffset()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueOffset_:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackRate()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackRate_:F

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackSession()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSession_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackSessionFilePath()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionFilePath_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getPlaybackSessionFilePathBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionFilePath_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionFilePath_:Ljava/lang/Object;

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

.method public getPlaybackSessionIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getPlaybackSessionIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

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

.method public getPlaybackSessionMetadata()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionMetadata_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackSessionPriority()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SessionPriority;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionPriority_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SessionPriority;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SessionPriority;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SessionPriority;->Low:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SessionPriority;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getPlaybackSessionRevision()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionRevision_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionRevision_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getPlaybackSessionRevisionBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionRevision_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionRevision_:Ljava/lang/Object;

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

.method public getPlaybackSessionType()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionType_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionType_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getPlaybackSessionTypeBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionType_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionType_:Ljava/lang/Object;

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

.method public getPrepareForSetQueueIsProactive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueIsProactive_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getPrepareForSetQueueProactiveReason()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getPrepareForSetQueueProactiveReasonBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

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

.method public getPrepareForSetQueueProactiveReasonType()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReasonType_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType;->Unknown:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getPreservesQueueEndAction()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->preservesQueueEndAction_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getPreservesRepeatMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->preservesRepeatMode_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getPreservesShuffleMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->preservesShuffleMode_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getQueueEndAction()Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->queueEndAction_:I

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

.method public getRadioStationHash()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationHash_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationHash_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getRadioStationHashBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationHash_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationHash_:Ljava/lang/Object;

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

.method public getRadioStationID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationID_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getRating()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->rating_:F

    .line 2
    .line 3
    return p0
.end method

.method public getRemoteControlInterface()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->remoteControlInterface_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->remoteControlInterface_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getRemoteControlInterfaceBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->remoteControlInterface_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->remoteControlInterface_:Ljava/lang/Object;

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

.method public getRepeatMode()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->repeatMode_:I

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

.method public getReplaceIntent()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$ReplaceIntent;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->replaceIntent_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$ReplaceIntent;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$ReplaceIntent;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$ReplaceIntent;->NonDestructive:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$ReplaceIntent;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getRequestDefermentToPlaybackQueuePosition()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->requestDefermentToPlaybackQueuePosition_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSendOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SendOptions;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sendOptions_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SendOptions;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SendOptions;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SendOptions;->None:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SendOptions;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getSenderID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->senderID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->senderID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getSenderIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->senderID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->senderID_:Ljava/lang/Object;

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

.method public getSerializedSize()I
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    if-eq v1, v2, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget v1, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 10
    .line 11
    and-int/lit8 v1, v1, 0x1

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget-object v1, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sourceID_:Ljava/lang/Object;

    .line 17
    .line 18
    invoke-static {v2, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v1, 0x0

    .line 24
    :goto_0
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 25
    .line 26
    and-int/2addr v3, v2

    .line 27
    if-eqz v3, :cond_2

    .line 28
    .line 29
    const/4 v3, 0x3

    .line 30
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->mediaType_:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-static {v3, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    add-int/2addr v1, v3

    .line 37
    :cond_2
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 38
    .line 39
    const/4 v4, 0x4

    .line 40
    and-int/2addr v3, v4

    .line 41
    if-eqz v3, :cond_3

    .line 42
    .line 43
    invoke-static {v4}, Lcom/google/protobuf/k;->b(I)I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    add-int/2addr v1, v3

    .line 48
    :cond_3
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 49
    .line 50
    const/16 v5, 0x8

    .line 51
    .line 52
    and-int/2addr v3, v5

    .line 53
    if-eqz v3, :cond_4

    .line 54
    .line 55
    const/4 v3, 0x5

    .line 56
    invoke-static {v3}, Lcom/google/protobuf/k;->i(I)I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    add-int/2addr v1, v3

    .line 61
    :cond_4
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 62
    .line 63
    const/16 v6, 0x10

    .line 64
    .line 65
    and-int/2addr v3, v6

    .line 66
    if-eqz v3, :cond_5

    .line 67
    .line 68
    const/4 v3, 0x6

    .line 69
    invoke-static {v3}, Lcom/google/protobuf/k;->i(I)I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    add-int/2addr v1, v3

    .line 74
    :cond_5
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 75
    .line 76
    const/16 v7, 0x20

    .line 77
    .line 78
    and-int/2addr v3, v7

    .line 79
    if-eqz v3, :cond_6

    .line 80
    .line 81
    const/4 v3, 0x7

    .line 82
    invoke-static {v3}, Lcom/google/protobuf/k;->i(I)I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    add-int/2addr v1, v3

    .line 87
    :cond_6
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 88
    .line 89
    const/16 v8, 0x40

    .line 90
    .line 91
    and-int/2addr v3, v8

    .line 92
    if-eqz v3, :cond_7

    .line 93
    .line 94
    invoke-static {v5}, Lcom/google/protobuf/k;->b(I)I

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    add-int/2addr v1, v3

    .line 99
    :cond_7
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 100
    .line 101
    and-int/lit16 v3, v3, 0x80

    .line 102
    .line 103
    if-eqz v3, :cond_8

    .line 104
    .line 105
    const/16 v3, 0x9

    .line 106
    .line 107
    invoke-static {v3}, Lcom/google/protobuf/k;->e(I)I

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    add-int/2addr v1, v3

    .line 112
    :cond_8
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 113
    .line 114
    and-int/lit16 v3, v3, 0x100

    .line 115
    .line 116
    if-eqz v3, :cond_9

    .line 117
    .line 118
    const/16 v3, 0xa

    .line 119
    .line 120
    iget v9, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->repeatMode_:I

    .line 121
    .line 122
    invoke-static {v3, v9}, Lcom/google/protobuf/k;->f(II)I

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    add-int/2addr v1, v3

    .line 127
    :cond_9
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 128
    .line 129
    and-int/lit16 v3, v3, 0x200

    .line 130
    .line 131
    if-eqz v3, :cond_a

    .line 132
    .line 133
    const/16 v3, 0xb

    .line 134
    .line 135
    iget v9, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shuffleMode_:I

    .line 136
    .line 137
    invoke-static {v3, v9}, Lcom/google/protobuf/k;->f(II)I

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    add-int/2addr v1, v3

    .line 142
    :cond_a
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 143
    .line 144
    and-int/lit16 v3, v3, 0x800

    .line 145
    .line 146
    if-eqz v3, :cond_b

    .line 147
    .line 148
    const/16 v3, 0xc

    .line 149
    .line 150
    iget-wide v9, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->trackID_:J

    .line 151
    .line 152
    invoke-static {v3, v9, v10}, Lcom/google/protobuf/k;->t(IJ)I

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    add-int/2addr v1, v3

    .line 157
    :cond_b
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 158
    .line 159
    and-int/lit16 v3, v3, 0x1000

    .line 160
    .line 161
    if-eqz v3, :cond_c

    .line 162
    .line 163
    const/16 v3, 0xd

    .line 164
    .line 165
    iget-wide v9, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationID_:J

    .line 166
    .line 167
    invoke-static {v3, v9, v10}, Lcom/google/protobuf/k;->m(IJ)I

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    add-int/2addr v1, v3

    .line 172
    :cond_c
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 173
    .line 174
    and-int/lit16 v3, v3, 0x2000

    .line 175
    .line 176
    if-eqz v3, :cond_d

    .line 177
    .line 178
    const/16 v3, 0xe

    .line 179
    .line 180
    iget-object v9, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationHash_:Ljava/lang/Object;

    .line 181
    .line 182
    invoke-static {v3, v9}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    add-int/2addr v1, v3

    .line 187
    :cond_d
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 188
    .line 189
    and-int/lit16 v3, v3, 0x4000

    .line 190
    .line 191
    if-eqz v3, :cond_e

    .line 192
    .line 193
    const/16 v3, 0xf

    .line 194
    .line 195
    iget-object v9, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->systemAppPlaybackQueueData_:Lcom/google/protobuf/h;

    .line 196
    .line 197
    invoke-static {v3, v9}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    add-int/2addr v1, v3

    .line 202
    :cond_e
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 203
    .line 204
    const v9, 0x8000

    .line 205
    .line 206
    .line 207
    and-int/2addr v3, v9

    .line 208
    if-eqz v3, :cond_f

    .line 209
    .line 210
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 211
    .line 212
    invoke-static {v6, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 213
    .line 214
    .line 215
    move-result v3

    .line 216
    add-int/2addr v1, v3

    .line 217
    :cond_f
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 218
    .line 219
    const/high16 v10, 0x10000

    .line 220
    .line 221
    and-int/2addr v3, v10

    .line 222
    if-eqz v3, :cond_10

    .line 223
    .line 224
    const/16 v3, 0x11

    .line 225
    .line 226
    iget v11, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sendOptions_:I

    .line 227
    .line 228
    invoke-static {v3, v11}, Lcom/google/protobuf/k;->f(II)I

    .line 229
    .line 230
    .line 231
    move-result v3

    .line 232
    add-int/2addr v1, v3

    .line 233
    :cond_10
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 234
    .line 235
    const/high16 v11, 0x20000

    .line 236
    .line 237
    and-int/2addr v3, v11

    .line 238
    if-eqz v3, :cond_11

    .line 239
    .line 240
    const/16 v3, 0x12

    .line 241
    .line 242
    invoke-static {v3}, Lcom/google/protobuf/k;->b(I)I

    .line 243
    .line 244
    .line 245
    move-result v3

    .line 246
    add-int/2addr v1, v3

    .line 247
    :cond_11
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 248
    .line 249
    and-int/lit16 v3, v3, 0x400

    .line 250
    .line 251
    if-eqz v3, :cond_12

    .line 252
    .line 253
    const/16 v3, 0x13

    .line 254
    .line 255
    iget-object v12, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contextID_:Ljava/lang/Object;

    .line 256
    .line 257
    invoke-static {v3, v12}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 258
    .line 259
    .line 260
    move-result v3

    .line 261
    add-int/2addr v1, v3

    .line 262
    :cond_12
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 263
    .line 264
    const/high16 v12, 0x40000

    .line 265
    .line 266
    and-int/2addr v3, v12

    .line 267
    if-eqz v3, :cond_13

    .line 268
    .line 269
    const/16 v3, 0x14

    .line 270
    .line 271
    invoke-static {v3}, Lcom/google/protobuf/k;->b(I)I

    .line 272
    .line 273
    .line 274
    move-result v3

    .line 275
    add-int/2addr v1, v3

    .line 276
    :cond_13
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 277
    .line 278
    const/high16 v13, 0x80000

    .line 279
    .line 280
    and-int/2addr v3, v13

    .line 281
    if-eqz v3, :cond_14

    .line 282
    .line 283
    const/16 v3, 0x15

    .line 284
    .line 285
    iget-object v14, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->stationURL_:Ljava/lang/Object;

    .line 286
    .line 287
    invoke-static {v3, v14}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 288
    .line 289
    .line 290
    move-result v3

    .line 291
    add-int/2addr v1, v3

    .line 292
    :cond_14
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 293
    .line 294
    const/high16 v14, 0x100000

    .line 295
    .line 296
    and-int/2addr v3, v14

    .line 297
    if-eqz v3, :cond_15

    .line 298
    .line 299
    const/16 v3, 0x16

    .line 300
    .line 301
    invoke-static {v3}, Lcom/google/protobuf/k;->b(I)I

    .line 302
    .line 303
    .line 304
    move-result v3

    .line 305
    add-int/2addr v1, v3

    .line 306
    :cond_15
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 307
    .line 308
    const/high16 v15, 0x200000

    .line 309
    .line 310
    and-int/2addr v3, v15

    .line 311
    if-eqz v3, :cond_16

    .line 312
    .line 313
    const/16 v3, 0x17

    .line 314
    .line 315
    move/from16 v16, v2

    .line 316
    .line 317
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueInsertionPosition_:I

    .line 318
    .line 319
    invoke-static {v3, v2}, Lcom/google/protobuf/k;->k(II)I

    .line 320
    .line 321
    .line 322
    move-result v2

    .line 323
    add-int/2addr v1, v2

    .line 324
    goto :goto_1

    .line 325
    :cond_16
    move/from16 v16, v2

    .line 326
    .line 327
    :goto_1
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 328
    .line 329
    const/high16 v3, 0x400000

    .line 330
    .line 331
    and-int/2addr v2, v3

    .line 332
    if-eqz v2, :cond_17

    .line 333
    .line 334
    const/16 v2, 0x18

    .line 335
    .line 336
    move/from16 v17, v3

    .line 337
    .line 338
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contentItemID_:Ljava/lang/Object;

    .line 339
    .line 340
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 341
    .line 342
    .line 343
    move-result v2

    .line 344
    add-int/2addr v1, v2

    .line 345
    goto :goto_2

    .line 346
    :cond_17
    move/from16 v17, v3

    .line 347
    .line 348
    :goto_2
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 349
    .line 350
    const/high16 v3, 0x800000

    .line 351
    .line 352
    and-int/2addr v2, v3

    .line 353
    if-eqz v2, :cond_18

    .line 354
    .line 355
    const/16 v2, 0x19

    .line 356
    .line 357
    move/from16 v18, v3

    .line 358
    .line 359
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueOffset_:I

    .line 360
    .line 361
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->k(II)I

    .line 362
    .line 363
    .line 364
    move-result v2

    .line 365
    add-int/2addr v1, v2

    .line 366
    goto :goto_3

    .line 367
    :cond_18
    move/from16 v18, v3

    .line 368
    .line 369
    :goto_3
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 370
    .line 371
    const/high16 v3, 0x1000000

    .line 372
    .line 373
    and-int/2addr v2, v3

    .line 374
    if-eqz v2, :cond_19

    .line 375
    .line 376
    const/16 v2, 0x1a

    .line 377
    .line 378
    move/from16 v19, v3

    .line 379
    .line 380
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueDestinationOffset_:I

    .line 381
    .line 382
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->k(II)I

    .line 383
    .line 384
    .line 385
    move-result v2

    .line 386
    add-int/2addr v1, v2

    .line 387
    goto :goto_4

    .line 388
    :cond_19
    move/from16 v19, v3

    .line 389
    .line 390
    :goto_4
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 391
    .line 392
    const/high16 v3, 0x2000000

    .line 393
    .line 394
    and-int/2addr v2, v3

    .line 395
    if-eqz v2, :cond_1a

    .line 396
    .line 397
    const/16 v2, 0x1b

    .line 398
    .line 399
    move/from16 v20, v3

    .line 400
    .line 401
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->languageOption_:Lcom/google/protobuf/h;

    .line 402
    .line 403
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 404
    .line 405
    .line 406
    move-result v2

    .line 407
    add-int/2addr v1, v2

    .line 408
    goto :goto_5

    .line 409
    :cond_1a
    move/from16 v20, v3

    .line 410
    .line 411
    :goto_5
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 412
    .line 413
    const/high16 v3, 0x4000000

    .line 414
    .line 415
    and-int/2addr v2, v3

    .line 416
    if-eqz v2, :cond_1b

    .line 417
    .line 418
    const/16 v2, 0x1c

    .line 419
    .line 420
    move/from16 v21, v3

    .line 421
    .line 422
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueContext_:Lcom/google/protobuf/h;

    .line 423
    .line 424
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 425
    .line 426
    .line 427
    move-result v2

    .line 428
    add-int/2addr v1, v2

    .line 429
    goto :goto_6

    .line 430
    :cond_1b
    move/from16 v21, v3

    .line 431
    .line 432
    :goto_6
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 433
    .line 434
    const/high16 v3, 0x8000000

    .line 435
    .line 436
    and-int/2addr v2, v3

    .line 437
    if-eqz v2, :cond_1c

    .line 438
    .line 439
    const/16 v2, 0x1d

    .line 440
    .line 441
    move/from16 v22, v3

    .line 442
    .line 443
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 444
    .line 445
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 446
    .line 447
    .line 448
    move-result v2

    .line 449
    add-int/2addr v1, v2

    .line 450
    goto :goto_7

    .line 451
    :cond_1c
    move/from16 v22, v3

    .line 452
    .line 453
    :goto_7
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 454
    .line 455
    const/high16 v3, 0x10000000

    .line 456
    .line 457
    and-int/2addr v2, v3

    .line 458
    if-eqz v2, :cond_1d

    .line 459
    .line 460
    const/16 v2, 0x1e

    .line 461
    .line 462
    move/from16 v23, v3

    .line 463
    .line 464
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 465
    .line 466
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 467
    .line 468
    .line 469
    move-result v2

    .line 470
    add-int/2addr v1, v2

    .line 471
    goto :goto_8

    .line 472
    :cond_1d
    move/from16 v23, v3

    .line 473
    .line 474
    :goto_8
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 475
    .line 476
    const/high16 v3, 0x20000000

    .line 477
    .line 478
    and-int/2addr v2, v3

    .line 479
    if-eqz v2, :cond_1e

    .line 480
    .line 481
    const/16 v2, 0x1f

    .line 482
    .line 483
    move/from16 v24, v3

    .line 484
    .line 485
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->replaceIntent_:I

    .line 486
    .line 487
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->f(II)I

    .line 488
    .line 489
    .line 490
    move-result v2

    .line 491
    add-int/2addr v1, v2

    .line 492
    goto :goto_9

    .line 493
    :cond_1e
    move/from16 v24, v3

    .line 494
    .line 495
    :goto_9
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 496
    .line 497
    const/high16 v3, 0x40000000    # 2.0f

    .line 498
    .line 499
    and-int/2addr v2, v3

    .line 500
    if-eqz v2, :cond_1f

    .line 501
    .line 502
    iget-object v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandID_:Ljava/lang/Object;

    .line 503
    .line 504
    invoke-static {v7, v2}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 505
    .line 506
    .line 507
    move-result v2

    .line 508
    add-int/2addr v1, v2

    .line 509
    :cond_1f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 510
    .line 511
    const/high16 v25, -0x80000000

    .line 512
    .line 513
    and-int v2, v2, v25

    .line 514
    .line 515
    if-eqz v2, :cond_20

    .line 516
    .line 517
    const/16 v2, 0x21

    .line 518
    .line 519
    move/from16 v26, v3

    .line 520
    .line 521
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->senderID_:Ljava/lang/Object;

    .line 522
    .line 523
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 524
    .line 525
    .line 526
    move-result v2

    .line 527
    add-int/2addr v1, v2

    .line 528
    goto :goto_a

    .line 529
    :cond_20
    move/from16 v26, v3

    .line 530
    .line 531
    :goto_a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 532
    .line 533
    and-int/lit8 v2, v2, 0x1

    .line 534
    .line 535
    if-eqz v2, :cond_21

    .line 536
    .line 537
    const/16 v2, 0x22

    .line 538
    .line 539
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->remoteControlInterface_:Ljava/lang/Object;

    .line 540
    .line 541
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 542
    .line 543
    .line 544
    move-result v2

    .line 545
    add-int/2addr v1, v2

    .line 546
    :cond_21
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 547
    .line 548
    and-int/lit8 v2, v2, 0x2

    .line 549
    .line 550
    if-eqz v2, :cond_22

    .line 551
    .line 552
    const/16 v2, 0x28

    .line 553
    .line 554
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 555
    .line 556
    .line 557
    move-result v2

    .line 558
    add-int/2addr v1, v2

    .line 559
    :cond_22
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 560
    .line 561
    and-int/2addr v2, v4

    .line 562
    if-eqz v2, :cond_23

    .line 563
    .line 564
    const/16 v2, 0x29

    .line 565
    .line 566
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 567
    .line 568
    .line 569
    move-result v2

    .line 570
    add-int/2addr v1, v2

    .line 571
    :cond_23
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 572
    .line 573
    and-int/2addr v2, v5

    .line 574
    if-eqz v2, :cond_24

    .line 575
    .line 576
    const/16 v2, 0x2a

    .line 577
    .line 578
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSession_:Lcom/google/protobuf/h;

    .line 579
    .line 580
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 581
    .line 582
    .line 583
    move-result v2

    .line 584
    add-int/2addr v1, v2

    .line 585
    :cond_24
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 586
    .line 587
    and-int/2addr v2, v6

    .line 588
    if-eqz v2, :cond_25

    .line 589
    .line 590
    const/16 v2, 0x2b

    .line 591
    .line 592
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->userIdentityData_:Lcom/google/protobuf/h;

    .line 593
    .line 594
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 595
    .line 596
    .line 597
    move-result v2

    .line 598
    add-int/2addr v1, v2

    .line 599
    :cond_25
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 600
    .line 601
    and-int/2addr v2, v7

    .line 602
    if-eqz v2, :cond_26

    .line 603
    .line 604
    const/16 v2, 0x2c

    .line 605
    .line 606
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 607
    .line 608
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 609
    .line 610
    .line 611
    move-result v2

    .line 612
    add-int/2addr v1, v2

    .line 613
    :cond_26
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 614
    .line 615
    and-int/2addr v2, v8

    .line 616
    if-eqz v2, :cond_27

    .line 617
    .line 618
    const/16 v2, 0x2d

    .line 619
    .line 620
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->queueEndAction_:I

    .line 621
    .line 622
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->f(II)I

    .line 623
    .line 624
    .line 625
    move-result v2

    .line 626
    add-int/2addr v1, v2

    .line 627
    :cond_27
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 628
    .line 629
    and-int/lit16 v2, v2, 0x80

    .line 630
    .line 631
    if-eqz v2, :cond_28

    .line 632
    .line 633
    const/16 v2, 0x2e

    .line 634
    .line 635
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 636
    .line 637
    .line 638
    move-result v2

    .line 639
    add-int/2addr v1, v2

    .line 640
    :cond_28
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 641
    .line 642
    and-int/lit16 v2, v2, 0x100

    .line 643
    .line 644
    if-eqz v2, :cond_29

    .line 645
    .line 646
    const/16 v2, 0x2f

    .line 647
    .line 648
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 649
    .line 650
    .line 651
    move-result v2

    .line 652
    add-int/2addr v1, v2

    .line 653
    :cond_29
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 654
    .line 655
    and-int/lit16 v2, v2, 0x200

    .line 656
    .line 657
    if-eqz v2, :cond_2a

    .line 658
    .line 659
    const/16 v2, 0x30

    .line 660
    .line 661
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 662
    .line 663
    .line 664
    move-result v2

    .line 665
    add-int/2addr v1, v2

    .line 666
    :cond_2a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 667
    .line 668
    and-int/lit16 v2, v2, 0x400

    .line 669
    .line 670
    if-eqz v2, :cond_2b

    .line 671
    .line 672
    const/16 v2, 0x31

    .line 673
    .line 674
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 675
    .line 676
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 677
    .line 678
    .line 679
    move-result v2

    .line 680
    add-int/2addr v1, v2

    .line 681
    :cond_2b
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 682
    .line 683
    and-int/lit16 v2, v2, 0x800

    .line 684
    .line 685
    if-eqz v2, :cond_2c

    .line 686
    .line 687
    const/16 v2, 0x32

    .line 688
    .line 689
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 690
    .line 691
    .line 692
    move-result v2

    .line 693
    add-int/2addr v1, v2

    .line 694
    :cond_2c
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 695
    .line 696
    and-int/lit16 v2, v2, 0x1000

    .line 697
    .line 698
    if-eqz v2, :cond_2d

    .line 699
    .line 700
    const/16 v2, 0x33

    .line 701
    .line 702
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 703
    .line 704
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 705
    .line 706
    .line 707
    move-result v2

    .line 708
    add-int/2addr v1, v2

    .line 709
    :cond_2d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 710
    .line 711
    and-int/lit16 v2, v2, 0x2000

    .line 712
    .line 713
    if-eqz v2, :cond_2e

    .line 714
    .line 715
    const/16 v2, 0x34

    .line 716
    .line 717
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionPriority_:I

    .line 718
    .line 719
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->f(II)I

    .line 720
    .line 721
    .line 722
    move-result v2

    .line 723
    add-int/2addr v1, v2

    .line 724
    :cond_2e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 725
    .line 726
    and-int/lit16 v2, v2, 0x4000

    .line 727
    .line 728
    if-eqz v2, :cond_2f

    .line 729
    .line 730
    const/16 v2, 0x35

    .line 731
    .line 732
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 733
    .line 734
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 735
    .line 736
    .line 737
    move-result v2

    .line 738
    add-int/2addr v1, v2

    .line 739
    :cond_2f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 740
    .line 741
    and-int/2addr v2, v9

    .line 742
    if-eqz v2, :cond_30

    .line 743
    .line 744
    const/16 v2, 0x36

    .line 745
    .line 746
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionRevision_:Ljava/lang/Object;

    .line 747
    .line 748
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 749
    .line 750
    .line 751
    move-result v2

    .line 752
    add-int/2addr v1, v2

    .line 753
    :cond_30
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 754
    .line 755
    and-int/2addr v2, v10

    .line 756
    if-eqz v2, :cond_31

    .line 757
    .line 758
    const/16 v2, 0x37

    .line 759
    .line 760
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionMetadata_:Lcom/google/protobuf/h;

    .line 761
    .line 762
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 763
    .line 764
    .line 765
    move-result v2

    .line 766
    add-int/2addr v1, v2

    .line 767
    :cond_31
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 768
    .line 769
    and-int/2addr v2, v11

    .line 770
    if-eqz v2, :cond_32

    .line 771
    .line 772
    const/16 v2, 0x38

    .line 773
    .line 774
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionType_:Ljava/lang/Object;

    .line 775
    .line 776
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 777
    .line 778
    .line 779
    move-result v2

    .line 780
    add-int/2addr v1, v2

    .line 781
    :cond_32
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 782
    .line 783
    and-int/2addr v2, v12

    .line 784
    if-eqz v2, :cond_33

    .line 785
    .line 786
    const/16 v2, 0x39

    .line 787
    .line 788
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 789
    .line 790
    .line 791
    move-result v2

    .line 792
    add-int/2addr v1, v2

    .line 793
    :cond_33
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 794
    .line 795
    and-int/2addr v2, v13

    .line 796
    if-eqz v2, :cond_34

    .line 797
    .line 798
    const/16 v2, 0x3a

    .line 799
    .line 800
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 801
    .line 802
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 803
    .line 804
    .line 805
    move-result v2

    .line 806
    add-int/2addr v1, v2

    .line 807
    :cond_34
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 808
    .line 809
    and-int/2addr v2, v14

    .line 810
    if-eqz v2, :cond_35

    .line 811
    .line 812
    const/16 v2, 0x3b

    .line 813
    .line 814
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeType_:Ljava/lang/Object;

    .line 815
    .line 816
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 817
    .line 818
    .line 819
    move-result v2

    .line 820
    add-int/2addr v1, v2

    .line 821
    :cond_35
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 822
    .line 823
    and-int/2addr v2, v15

    .line 824
    if-eqz v2, :cond_36

    .line 825
    .line 826
    const/16 v2, 0x3c

    .line 827
    .line 828
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 829
    .line 830
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 831
    .line 832
    .line 833
    move-result v2

    .line 834
    add-int/2addr v1, v2

    .line 835
    :cond_36
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 836
    .line 837
    and-int v2, v2, v17

    .line 838
    .line 839
    if-eqz v2, :cond_37

    .line 840
    .line 841
    const/16 v2, 0x3d

    .line 842
    .line 843
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 844
    .line 845
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 846
    .line 847
    .line 848
    move-result v2

    .line 849
    add-int/2addr v1, v2

    .line 850
    :cond_37
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 851
    .line 852
    and-int v2, v2, v18

    .line 853
    .line 854
    if-eqz v2, :cond_38

    .line 855
    .line 856
    const/16 v2, 0x3e

    .line 857
    .line 858
    invoke-static {v2}, Lcom/google/protobuf/k;->e(I)I

    .line 859
    .line 860
    .line 861
    move-result v2

    .line 862
    add-int/2addr v1, v2

    .line 863
    :cond_38
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 864
    .line 865
    and-int v2, v2, v19

    .line 866
    .line 867
    if-eqz v2, :cond_39

    .line 868
    .line 869
    const/16 v2, 0x3f

    .line 870
    .line 871
    invoke-static {v2}, Lcom/google/protobuf/k;->e(I)I

    .line 872
    .line 873
    .line 874
    move-result v2

    .line 875
    add-int/2addr v1, v2

    .line 876
    :cond_39
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 877
    .line 878
    and-int v2, v2, v20

    .line 879
    .line 880
    if-eqz v2, :cond_3a

    .line 881
    .line 882
    invoke-static {v8}, Lcom/google/protobuf/k;->e(I)I

    .line 883
    .line 884
    .line 885
    move-result v2

    .line 886
    add-int/2addr v1, v2

    .line 887
    :cond_3a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 888
    .line 889
    and-int v2, v2, v21

    .line 890
    .line 891
    if-eqz v2, :cond_3b

    .line 892
    .line 893
    const/16 v2, 0x41

    .line 894
    .line 895
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->originatingDeviceUID_:Ljava/lang/Object;

    .line 896
    .line 897
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 898
    .line 899
    .line 900
    move-result v2

    .line 901
    add-int/2addr v1, v2

    .line 902
    :cond_3b
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 903
    .line 904
    and-int v2, v2, v22

    .line 905
    .line 906
    if-eqz v2, :cond_3c

    .line 907
    .line 908
    const/16 v2, 0x42

    .line 909
    .line 910
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationDeviceUIDs_:Lcom/google/protobuf/h;

    .line 911
    .line 912
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 913
    .line 914
    .line 915
    move-result v2

    .line 916
    add-int/2addr v1, v2

    .line 917
    :cond_3c
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 918
    .line 919
    and-int v2, v2, v23

    .line 920
    .line 921
    if-eqz v2, :cond_3d

    .line 922
    .line 923
    const/16 v2, 0x43

    .line 924
    .line 925
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->desiredSessionID_:Ljava/lang/Object;

    .line 926
    .line 927
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 928
    .line 929
    .line 930
    move-result v2

    .line 931
    add-int/2addr v1, v2

    .line 932
    :cond_3d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 933
    .line 934
    and-int v2, v2, v24

    .line 935
    .line 936
    if-eqz v2, :cond_3e

    .line 937
    .line 938
    const/16 v2, 0x44

    .line 939
    .line 940
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 941
    .line 942
    .line 943
    move-result v2

    .line 944
    add-int/2addr v1, v2

    .line 945
    :cond_3e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 946
    .line 947
    and-int v2, v2, v26

    .line 948
    .line 949
    if-eqz v2, :cond_3f

    .line 950
    .line 951
    const/16 v2, 0x45

    .line 952
    .line 953
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 954
    .line 955
    .line 956
    move-result v2

    .line 957
    add-int/2addr v1, v2

    .line 958
    :cond_3f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 959
    .line 960
    and-int v2, v2, v25

    .line 961
    .line 962
    if-eqz v2, :cond_40

    .line 963
    .line 964
    const/16 v2, 0x46

    .line 965
    .line 966
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandSequenceUUID_:Ljava/lang/Object;

    .line 967
    .line 968
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 969
    .line 970
    .line 971
    move-result v2

    .line 972
    add-int/2addr v1, v2

    .line 973
    :cond_40
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 974
    .line 975
    and-int/lit8 v2, v2, 0x1

    .line 976
    .line 977
    if-eqz v2, :cond_41

    .line 978
    .line 979
    const/16 v2, 0x47

    .line 980
    .line 981
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 982
    .line 983
    .line 984
    move-result v2

    .line 985
    add-int/2addr v1, v2

    .line 986
    :cond_41
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 987
    .line 988
    and-int/lit8 v2, v2, 0x2

    .line 989
    .line 990
    if-eqz v2, :cond_42

    .line 991
    .line 992
    const/16 v2, 0x48

    .line 993
    .line 994
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 995
    .line 996
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 997
    .line 998
    .line 999
    move-result v2

    .line 1000
    add-int/2addr v1, v2

    .line 1001
    :cond_42
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1002
    .line 1003
    and-int/2addr v2, v4

    .line 1004
    if-eqz v2, :cond_43

    .line 1005
    .line 1006
    const/16 v2, 0x49

    .line 1007
    .line 1008
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 1009
    .line 1010
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 1011
    .line 1012
    .line 1013
    move-result v2

    .line 1014
    add-int/2addr v1, v2

    .line 1015
    :cond_43
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1016
    .line 1017
    and-int/2addr v2, v5

    .line 1018
    if-eqz v2, :cond_44

    .line 1019
    .line 1020
    const/16 v2, 0x4a

    .line 1021
    .line 1022
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 1023
    .line 1024
    .line 1025
    move-result v2

    .line 1026
    add-int/2addr v1, v2

    .line 1027
    :cond_44
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1028
    .line 1029
    and-int/2addr v2, v6

    .line 1030
    if-eqz v2, :cond_45

    .line 1031
    .line 1032
    const/16 v2, 0x4b

    .line 1033
    .line 1034
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 1035
    .line 1036
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 1037
    .line 1038
    .line 1039
    move-result v2

    .line 1040
    add-int/2addr v1, v2

    .line 1041
    :cond_45
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1042
    .line 1043
    and-int/2addr v2, v7

    .line 1044
    if-eqz v2, :cond_46

    .line 1045
    .line 1046
    const/16 v2, 0x4c

    .line 1047
    .line 1048
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReasonType_:I

    .line 1049
    .line 1050
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->f(II)I

    .line 1051
    .line 1052
    .line 1053
    move-result v2

    .line 1054
    add-int/2addr v1, v2

    .line 1055
    :cond_46
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1056
    .line 1057
    and-int/2addr v2, v8

    .line 1058
    if-eqz v2, :cond_47

    .line 1059
    .line 1060
    const/16 v2, 0x4d

    .line 1061
    .line 1062
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->applicationUserIdentity_:Lcom/google/protobuf/h;

    .line 1063
    .line 1064
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 1065
    .line 1066
    .line 1067
    move-result v2

    .line 1068
    add-int/2addr v1, v2

    .line 1069
    :cond_47
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1070
    .line 1071
    and-int/lit16 v2, v2, 0x80

    .line 1072
    .line 1073
    if-eqz v2, :cond_48

    .line 1074
    .line 1075
    const/16 v2, 0x4e

    .line 1076
    .line 1077
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSystemAppPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v3

    .line 1081
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 1082
    .line 1083
    .line 1084
    move-result v2

    .line 1085
    add-int/2addr v1, v2

    .line 1086
    :cond_48
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1087
    .line 1088
    and-int/lit16 v2, v2, 0x100

    .line 1089
    .line 1090
    if-eqz v2, :cond_49

    .line 1091
    .line 1092
    const/16 v2, 0x4f

    .line 1093
    .line 1094
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 1095
    .line 1096
    .line 1097
    move-result v2

    .line 1098
    add-int/2addr v1, v2

    .line 1099
    :cond_49
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1100
    .line 1101
    and-int/lit16 v2, v2, 0x200

    .line 1102
    .line 1103
    if-eqz v2, :cond_4a

    .line 1104
    .line 1105
    const/16 v2, 0x50

    .line 1106
    .line 1107
    invoke-static {v2}, Lcom/google/protobuf/k;->i(I)I

    .line 1108
    .line 1109
    .line 1110
    move-result v2

    .line 1111
    add-int/2addr v1, v2

    .line 1112
    :cond_4a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1113
    .line 1114
    and-int/lit16 v2, v2, 0x400

    .line 1115
    .line 1116
    if-eqz v2, :cond_4b

    .line 1117
    .line 1118
    const/16 v2, 0x51

    .line 1119
    .line 1120
    invoke-static {v2}, Lcom/google/protobuf/k;->i(I)I

    .line 1121
    .line 1122
    .line 1123
    move-result v2

    .line 1124
    add-int/2addr v1, v2

    .line 1125
    :cond_4b
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1126
    .line 1127
    and-int/lit16 v2, v2, 0x800

    .line 1128
    .line 1129
    if-eqz v2, :cond_4c

    .line 1130
    .line 1131
    const/16 v2, 0x52

    .line 1132
    .line 1133
    invoke-static {v2}, Lcom/google/protobuf/k;->i(I)I

    .line 1134
    .line 1135
    .line 1136
    move-result v2

    .line 1137
    add-int/2addr v1, v2

    .line 1138
    :cond_4c
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1139
    .line 1140
    and-int/lit16 v2, v2, 0x1000

    .line 1141
    .line 1142
    if-eqz v2, :cond_4d

    .line 1143
    .line 1144
    const/16 v2, 0x53

    .line 1145
    .line 1146
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 1147
    .line 1148
    .line 1149
    move-result v2

    .line 1150
    add-int/2addr v1, v2

    .line 1151
    :cond_4d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1152
    .line 1153
    and-int/lit16 v2, v2, 0x2000

    .line 1154
    .line 1155
    if-eqz v2, :cond_4e

    .line 1156
    .line 1157
    const/16 v2, 0x54

    .line 1158
    .line 1159
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 1160
    .line 1161
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 1162
    .line 1163
    .line 1164
    move-result v2

    .line 1165
    add-int/2addr v1, v2

    .line 1166
    :cond_4e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1167
    .line 1168
    and-int/lit16 v2, v2, 0x4000

    .line 1169
    .line 1170
    if-eqz v2, :cond_4f

    .line 1171
    .line 1172
    const/16 v2, 0x55

    .line 1173
    .line 1174
    invoke-static {v2}, Lcom/google/protobuf/k;->e(I)I

    .line 1175
    .line 1176
    .line 1177
    move-result v2

    .line 1178
    add-int/2addr v1, v2

    .line 1179
    :cond_4f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1180
    .line 1181
    and-int/2addr v2, v9

    .line 1182
    if-eqz v2, :cond_50

    .line 1183
    .line 1184
    const/16 v2, 0x56

    .line 1185
    .line 1186
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sleepTimerStopMode_:I

    .line 1187
    .line 1188
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->f(II)I

    .line 1189
    .line 1190
    .line 1191
    move-result v2

    .line 1192
    add-int/2addr v1, v2

    .line 1193
    :cond_50
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 1194
    .line 1195
    .line 1196
    move-result-object v2

    .line 1197
    invoke-virtual {v2}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 1198
    .line 1199
    .line 1200
    move-result v2

    .line 1201
    add-int/2addr v2, v1

    .line 1202
    iput v2, v0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 1203
    .line 1204
    return v2
.end method

.method public getSharedPlaybackSessionIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getSharedPlaybackSessionIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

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

.method public getShouldBeginRadioPlayback()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shouldBeginRadioPlayback_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getShouldOverrideManuallyCuratedQueue()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shouldOverrideManuallyCuratedQueue_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getShuffleMode()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shuffleMode_:I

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

.method public getSiriSearchDataSetIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getSiriSearchDataSetIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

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

.method public getSiriTurnIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriTurnIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getSiriTurnIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriTurnIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriTurnIdentifier_:Ljava/lang/Object;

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

.method public getSkipInterval()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->skipInterval_:F

    .line 2
    .line 3
    return p0
.end method

.method public getSleepTimerStopMode()Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sleepTimerStopMode_:I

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
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sleepTimerTime_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSourceID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sourceID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sourceID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getSourceIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sourceID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sourceID_:Ljava/lang/Object;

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

.method public getStationURL()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->stationURL_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->stationURL_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getStationURLBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->stationURL_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->stationURL_:Ljava/lang/Object;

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

.method public getSystemAppPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->systemAppPlaybackQueue_:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getSystemAppPlaybackQueueData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->systemAppPlaybackQueueData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSystemAppPlaybackQueueOrBuilder()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->systemAppPlaybackQueue_:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getTrackID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->trackID_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getTrueCompletion()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->trueCompletion_:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUserIdentityData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->userIdentityData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getVerifySupportedCommands()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->verifySupportedCommands_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlActive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlActive_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlContinuous()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlContinuous_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlLevel()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlLevel_:F

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlMaxLevel()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlMaxLevel_:F

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlMinLevel()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlMinLevel_:F

    .line 2
    .line 3
    return p0
.end method

.method public hasAlwaysIgnoreDuringCall()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasAlwaysIgnoreDuringSharePlay()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasApplicationUserIdentity()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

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

.method public hasAssistantCommandSendTimestamp()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasAssistantTTSEndTimestamp()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasAssociatedParticipantIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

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

.method public hasBeginSeek()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasCommandID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasCommandSequenceUUID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasCommandTimeout()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasContentItemID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasContextID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasDesiredSessionID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasDestinationAppDisplayID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasDestinationDeviceUIDs()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasEndSeek()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasEventNoticeIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasEventNoticeType()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasExternalPlayerCommand()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasHomeKitUserIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasInsertAfterContentItemID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasInsertBeforeContentItemID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasLanguageOption()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasMediaType()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasNegative()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasNowPlayingContentItemID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasOriginatedFromRemoteDevice()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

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

.method public hasOriginatingDeviceUID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasPlaybackAuthorizationToken()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasPlaybackPosition()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasPlaybackQueueContext()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasPlaybackQueueDestinationOffset()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasPlaybackQueueInsertionPosition()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasPlaybackQueueOffset()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasPlaybackRate()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasPlaybackSession()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasPlaybackSessionFilePath()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasPlaybackSessionIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasPlaybackSessionMetadata()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasPlaybackSessionPriority()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasPlaybackSessionRevision()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasPlaybackSessionType()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasPrepareForSetQueueIsProactive()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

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

.method public hasPrepareForSetQueueProactiveReason()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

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

.method public hasPrepareForSetQueueProactiveReasonType()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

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

.method public hasPreservesQueueEndAction()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasPreservesRepeatMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasPreservesShuffleMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasQueueEndAction()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasRadioStationHash()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasRadioStationID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasRating()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasRemoteControlInterface()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasRepeatMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasReplaceIntent()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasRequestDefermentToPlaybackQueuePosition()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasSendOptions()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasSenderID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasSharedPlaybackSessionIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasShouldBeginRadioPlayback()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasShouldOverrideManuallyCuratedQueue()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasShuffleMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasSiriSearchDataSetIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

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

.method public hasSiriTurnIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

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

.method public hasSkipInterval()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasSleepTimerStopMode()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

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

.method public hasSleepTimerTime()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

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

.method public hasSourceID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasStationURL()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasSystemAppPlaybackQueue()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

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

.method public hasSystemAppPlaybackQueueData()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasTrackID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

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

.method public hasTrueCompletion()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasUserIdentityData()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasVerifySupportedCommands()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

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

.method public hasVocalsControlActive()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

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

.method public hasVocalsControlContinuous()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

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

.method public hasVocalsControlLevel()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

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

.method public hasVocalsControlMaxLevel()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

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

.method public hasVocalsControlMinLevel()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSourceID()Z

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
    const/4 v3, 0x2

    .line 27
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSourceID()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    add-int/2addr v0, v1

    .line 40
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasMediaType()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    const/16 v1, 0x25

    .line 47
    .line 48
    const/4 v3, 0x3

    .line 49
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getMediaType()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v0, v1

    .line 62
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasExternalPlayerCommand()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    const/16 v1, 0x25

    .line 69
    .line 70
    const/4 v3, 0x4

    .line 71
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getExternalPlayerCommand()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    add-int/2addr v0, v1

    .line 84
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSkipInterval()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_4

    .line 89
    .line 90
    const/16 v1, 0x25

    .line 91
    .line 92
    const/4 v3, 0x5

    .line 93
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSkipInterval()F

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    add-int/2addr v0, v1

    .line 106
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackRate()Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-eqz v1, :cond_5

    .line 111
    .line 112
    const/16 v1, 0x25

    .line 113
    .line 114
    const/4 v3, 0x6

    .line 115
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackRate()F

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    add-int/2addr v0, v1

    .line 128
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRating()Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    if-eqz v1, :cond_6

    .line 133
    .line 134
    const/16 v1, 0x25

    .line 135
    .line 136
    const/4 v3, 0x7

    .line 137
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRating()F

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    add-int/2addr v0, v1

    .line 150
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasNegative()Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-eqz v1, :cond_7

    .line 155
    .line 156
    const/16 v1, 0x25

    .line 157
    .line 158
    const/16 v3, 0x8

    .line 159
    .line 160
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getNegative()Z

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    add-int/2addr v0, v1

    .line 173
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackPosition()Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    if-eqz v1, :cond_8

    .line 178
    .line 179
    const/16 v1, 0x25

    .line 180
    .line 181
    const/16 v3, 0x9

    .line 182
    .line 183
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackPosition()D

    .line 188
    .line 189
    .line 190
    move-result-wide v3

    .line 191
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 192
    .line 193
    .line 194
    move-result-wide v3

    .line 195
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    add-int/2addr v0, v1

    .line 200
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRepeatMode()Z

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    if-eqz v1, :cond_9

    .line 205
    .line 206
    const/16 v1, 0x25

    .line 207
    .line 208
    const/16 v3, 0xa

    .line 209
    .line 210
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->repeatMode_:I

    .line 215
    .line 216
    add-int/2addr v0, v1

    .line 217
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasShuffleMode()Z

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    if-eqz v1, :cond_a

    .line 222
    .line 223
    const/16 v1, 0x25

    .line 224
    .line 225
    const/16 v3, 0xb

    .line 226
    .line 227
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shuffleMode_:I

    .line 232
    .line 233
    add-int/2addr v0, v1

    .line 234
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasContextID()Z

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    if-eqz v1, :cond_b

    .line 239
    .line 240
    const/16 v1, 0x25

    .line 241
    .line 242
    const/16 v3, 0x13

    .line 243
    .line 244
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getContextID()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 253
    .line 254
    .line 255
    move-result v1

    .line 256
    add-int/2addr v0, v1

    .line 257
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasTrackID()Z

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    if-eqz v1, :cond_c

    .line 262
    .line 263
    const/16 v1, 0x25

    .line 264
    .line 265
    const/16 v3, 0xc

    .line 266
    .line 267
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 268
    .line 269
    .line 270
    move-result v0

    .line 271
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getTrackID()J

    .line 272
    .line 273
    .line 274
    move-result-wide v3

    .line 275
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    add-int/2addr v0, v1

    .line 280
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRadioStationID()Z

    .line 281
    .line 282
    .line 283
    move-result v1

    .line 284
    if-eqz v1, :cond_d

    .line 285
    .line 286
    const/16 v1, 0x25

    .line 287
    .line 288
    const/16 v3, 0xd

    .line 289
    .line 290
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 291
    .line 292
    .line 293
    move-result v0

    .line 294
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRadioStationID()J

    .line 295
    .line 296
    .line 297
    move-result-wide v3

    .line 298
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    add-int/2addr v0, v1

    .line 303
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRadioStationHash()Z

    .line 304
    .line 305
    .line 306
    move-result v1

    .line 307
    if-eqz v1, :cond_e

    .line 308
    .line 309
    const/16 v1, 0x25

    .line 310
    .line 311
    const/16 v3, 0xe

    .line 312
    .line 313
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRadioStationHash()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 322
    .line 323
    .line 324
    move-result v1

    .line 325
    add-int/2addr v0, v1

    .line 326
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSystemAppPlaybackQueueData()Z

    .line 327
    .line 328
    .line 329
    move-result v1

    .line 330
    if-eqz v1, :cond_f

    .line 331
    .line 332
    const/16 v1, 0x25

    .line 333
    .line 334
    const/16 v3, 0xf

    .line 335
    .line 336
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 337
    .line 338
    .line 339
    move-result v0

    .line 340
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSystemAppPlaybackQueueData()Lcom/google/protobuf/h;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 345
    .line 346
    .line 347
    move-result v1

    .line 348
    add-int/2addr v0, v1

    .line 349
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasDestinationAppDisplayID()Z

    .line 350
    .line 351
    .line 352
    move-result v1

    .line 353
    if-eqz v1, :cond_10

    .line 354
    .line 355
    const/16 v1, 0x25

    .line 356
    .line 357
    const/16 v3, 0x10

    .line 358
    .line 359
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 360
    .line 361
    .line 362
    move-result v0

    .line 363
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDestinationAppDisplayID()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 368
    .line 369
    .line 370
    move-result v1

    .line 371
    add-int/2addr v0, v1

    .line 372
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSendOptions()Z

    .line 373
    .line 374
    .line 375
    move-result v1

    .line 376
    if-eqz v1, :cond_11

    .line 377
    .line 378
    const/16 v1, 0x25

    .line 379
    .line 380
    const/16 v3, 0x11

    .line 381
    .line 382
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 383
    .line 384
    .line 385
    move-result v0

    .line 386
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sendOptions_:I

    .line 387
    .line 388
    add-int/2addr v0, v1

    .line 389
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRequestDefermentToPlaybackQueuePosition()Z

    .line 390
    .line 391
    .line 392
    move-result v1

    .line 393
    if-eqz v1, :cond_12

    .line 394
    .line 395
    const/16 v1, 0x25

    .line 396
    .line 397
    const/16 v3, 0x12

    .line 398
    .line 399
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 400
    .line 401
    .line 402
    move-result v0

    .line 403
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRequestDefermentToPlaybackQueuePosition()Z

    .line 404
    .line 405
    .line 406
    move-result v1

    .line 407
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 408
    .line 409
    .line 410
    move-result v1

    .line 411
    add-int/2addr v0, v1

    .line 412
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasShouldOverrideManuallyCuratedQueue()Z

    .line 413
    .line 414
    .line 415
    move-result v1

    .line 416
    if-eqz v1, :cond_13

    .line 417
    .line 418
    const/16 v1, 0x25

    .line 419
    .line 420
    const/16 v3, 0x14

    .line 421
    .line 422
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 423
    .line 424
    .line 425
    move-result v0

    .line 426
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getShouldOverrideManuallyCuratedQueue()Z

    .line 427
    .line 428
    .line 429
    move-result v1

    .line 430
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 431
    .line 432
    .line 433
    move-result v1

    .line 434
    add-int/2addr v0, v1

    .line 435
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasStationURL()Z

    .line 436
    .line 437
    .line 438
    move-result v1

    .line 439
    if-eqz v1, :cond_14

    .line 440
    .line 441
    const/16 v1, 0x25

    .line 442
    .line 443
    const/16 v3, 0x15

    .line 444
    .line 445
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 446
    .line 447
    .line 448
    move-result v0

    .line 449
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getStationURL()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v1

    .line 453
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 454
    .line 455
    .line 456
    move-result v1

    .line 457
    add-int/2addr v0, v1

    .line 458
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasShouldBeginRadioPlayback()Z

    .line 459
    .line 460
    .line 461
    move-result v1

    .line 462
    if-eqz v1, :cond_15

    .line 463
    .line 464
    const/16 v1, 0x25

    .line 465
    .line 466
    const/16 v3, 0x16

    .line 467
    .line 468
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 469
    .line 470
    .line 471
    move-result v0

    .line 472
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getShouldBeginRadioPlayback()Z

    .line 473
    .line 474
    .line 475
    move-result v1

    .line 476
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 477
    .line 478
    .line 479
    move-result v1

    .line 480
    add-int/2addr v0, v1

    .line 481
    :cond_15
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueInsertionPosition()Z

    .line 482
    .line 483
    .line 484
    move-result v1

    .line 485
    if-eqz v1, :cond_16

    .line 486
    .line 487
    const/16 v1, 0x25

    .line 488
    .line 489
    const/16 v3, 0x17

    .line 490
    .line 491
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 492
    .line 493
    .line 494
    move-result v0

    .line 495
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueInsertionPosition()I

    .line 496
    .line 497
    .line 498
    move-result v1

    .line 499
    add-int/2addr v0, v1

    .line 500
    :cond_16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasContentItemID()Z

    .line 501
    .line 502
    .line 503
    move-result v1

    .line 504
    if-eqz v1, :cond_17

    .line 505
    .line 506
    const/16 v1, 0x25

    .line 507
    .line 508
    const/16 v3, 0x18

    .line 509
    .line 510
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 511
    .line 512
    .line 513
    move-result v0

    .line 514
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getContentItemID()Ljava/lang/String;

    .line 515
    .line 516
    .line 517
    move-result-object v1

    .line 518
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 519
    .line 520
    .line 521
    move-result v1

    .line 522
    add-int/2addr v0, v1

    .line 523
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueOffset()Z

    .line 524
    .line 525
    .line 526
    move-result v1

    .line 527
    if-eqz v1, :cond_18

    .line 528
    .line 529
    const/16 v1, 0x25

    .line 530
    .line 531
    const/16 v3, 0x19

    .line 532
    .line 533
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 534
    .line 535
    .line 536
    move-result v0

    .line 537
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueOffset()I

    .line 538
    .line 539
    .line 540
    move-result v1

    .line 541
    add-int/2addr v0, v1

    .line 542
    :cond_18
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueDestinationOffset()Z

    .line 543
    .line 544
    .line 545
    move-result v1

    .line 546
    if-eqz v1, :cond_19

    .line 547
    .line 548
    const/16 v1, 0x25

    .line 549
    .line 550
    const/16 v3, 0x1a

    .line 551
    .line 552
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 553
    .line 554
    .line 555
    move-result v0

    .line 556
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueDestinationOffset()I

    .line 557
    .line 558
    .line 559
    move-result v1

    .line 560
    add-int/2addr v0, v1

    .line 561
    :cond_19
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasLanguageOption()Z

    .line 562
    .line 563
    .line 564
    move-result v1

    .line 565
    if-eqz v1, :cond_1a

    .line 566
    .line 567
    const/16 v1, 0x25

    .line 568
    .line 569
    const/16 v3, 0x1b

    .line 570
    .line 571
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 572
    .line 573
    .line 574
    move-result v0

    .line 575
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getLanguageOption()Lcom/google/protobuf/h;

    .line 576
    .line 577
    .line 578
    move-result-object v1

    .line 579
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 580
    .line 581
    .line 582
    move-result v1

    .line 583
    add-int/2addr v0, v1

    .line 584
    :cond_1a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueContext()Z

    .line 585
    .line 586
    .line 587
    move-result v1

    .line 588
    if-eqz v1, :cond_1b

    .line 589
    .line 590
    const/16 v1, 0x25

    .line 591
    .line 592
    const/16 v3, 0x1c

    .line 593
    .line 594
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 595
    .line 596
    .line 597
    move-result v0

    .line 598
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueContext()Lcom/google/protobuf/h;

    .line 599
    .line 600
    .line 601
    move-result-object v1

    .line 602
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 603
    .line 604
    .line 605
    move-result v1

    .line 606
    add-int/2addr v0, v1

    .line 607
    :cond_1b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasInsertAfterContentItemID()Z

    .line 608
    .line 609
    .line 610
    move-result v1

    .line 611
    const/16 v3, 0x1d

    .line 612
    .line 613
    if-eqz v1, :cond_1c

    .line 614
    .line 615
    const/16 v1, 0x25

    .line 616
    .line 617
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 618
    .line 619
    .line 620
    move-result v0

    .line 621
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getInsertAfterContentItemID()Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object v1

    .line 625
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 626
    .line 627
    .line 628
    move-result v1

    .line 629
    add-int/2addr v0, v1

    .line 630
    :cond_1c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasNowPlayingContentItemID()Z

    .line 631
    .line 632
    .line 633
    move-result v1

    .line 634
    if-eqz v1, :cond_1d

    .line 635
    .line 636
    const/16 v1, 0x25

    .line 637
    .line 638
    const/16 v4, 0x1e

    .line 639
    .line 640
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 641
    .line 642
    .line 643
    move-result v0

    .line 644
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getNowPlayingContentItemID()Ljava/lang/String;

    .line 645
    .line 646
    .line 647
    move-result-object v1

    .line 648
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 649
    .line 650
    .line 651
    move-result v1

    .line 652
    add-int/2addr v0, v1

    .line 653
    :cond_1d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasReplaceIntent()Z

    .line 654
    .line 655
    .line 656
    move-result v1

    .line 657
    if-eqz v1, :cond_1e

    .line 658
    .line 659
    const/16 v1, 0x25

    .line 660
    .line 661
    const/16 v4, 0x1f

    .line 662
    .line 663
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 664
    .line 665
    .line 666
    move-result v0

    .line 667
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->replaceIntent_:I

    .line 668
    .line 669
    add-int/2addr v0, v1

    .line 670
    :cond_1e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasCommandID()Z

    .line 671
    .line 672
    .line 673
    move-result v1

    .line 674
    if-eqz v1, :cond_1f

    .line 675
    .line 676
    const/16 v1, 0x25

    .line 677
    .line 678
    const/16 v4, 0x20

    .line 679
    .line 680
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 681
    .line 682
    .line 683
    move-result v0

    .line 684
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getCommandID()Ljava/lang/String;

    .line 685
    .line 686
    .line 687
    move-result-object v1

    .line 688
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 689
    .line 690
    .line 691
    move-result v1

    .line 692
    add-int/2addr v0, v1

    .line 693
    :cond_1f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSenderID()Z

    .line 694
    .line 695
    .line 696
    move-result v1

    .line 697
    if-eqz v1, :cond_20

    .line 698
    .line 699
    const/16 v1, 0x25

    .line 700
    .line 701
    const/16 v4, 0x21

    .line 702
    .line 703
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 704
    .line 705
    .line 706
    move-result v0

    .line 707
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSenderID()Ljava/lang/String;

    .line 708
    .line 709
    .line 710
    move-result-object v1

    .line 711
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 712
    .line 713
    .line 714
    move-result v1

    .line 715
    add-int/2addr v0, v1

    .line 716
    :cond_20
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRemoteControlInterface()Z

    .line 717
    .line 718
    .line 719
    move-result v1

    .line 720
    if-eqz v1, :cond_21

    .line 721
    .line 722
    const/16 v1, 0x25

    .line 723
    .line 724
    const/16 v4, 0x22

    .line 725
    .line 726
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 727
    .line 728
    .line 729
    move-result v0

    .line 730
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRemoteControlInterface()Ljava/lang/String;

    .line 731
    .line 732
    .line 733
    move-result-object v1

    .line 734
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 735
    .line 736
    .line 737
    move-result v1

    .line 738
    add-int/2addr v0, v1

    .line 739
    :cond_21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasBeginSeek()Z

    .line 740
    .line 741
    .line 742
    move-result v1

    .line 743
    if-eqz v1, :cond_22

    .line 744
    .line 745
    const/16 v1, 0x25

    .line 746
    .line 747
    const/16 v4, 0x28

    .line 748
    .line 749
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 750
    .line 751
    .line 752
    move-result v0

    .line 753
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getBeginSeek()Z

    .line 754
    .line 755
    .line 756
    move-result v1

    .line 757
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 758
    .line 759
    .line 760
    move-result v1

    .line 761
    add-int/2addr v0, v1

    .line 762
    :cond_22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasEndSeek()Z

    .line 763
    .line 764
    .line 765
    move-result v1

    .line 766
    if-eqz v1, :cond_23

    .line 767
    .line 768
    const/16 v1, 0x25

    .line 769
    .line 770
    const/16 v4, 0x29

    .line 771
    .line 772
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 773
    .line 774
    .line 775
    move-result v0

    .line 776
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getEndSeek()Z

    .line 777
    .line 778
    .line 779
    move-result v1

    .line 780
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 781
    .line 782
    .line 783
    move-result v1

    .line 784
    add-int/2addr v0, v1

    .line 785
    :cond_23
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSession()Z

    .line 786
    .line 787
    .line 788
    move-result v1

    .line 789
    if-eqz v1, :cond_24

    .line 790
    .line 791
    const/16 v1, 0x25

    .line 792
    .line 793
    const/16 v4, 0x2a

    .line 794
    .line 795
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 796
    .line 797
    .line 798
    move-result v0

    .line 799
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSession()Lcom/google/protobuf/h;

    .line 800
    .line 801
    .line 802
    move-result-object v1

    .line 803
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 804
    .line 805
    .line 806
    move-result v1

    .line 807
    add-int/2addr v0, v1

    .line 808
    :cond_24
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasUserIdentityData()Z

    .line 809
    .line 810
    .line 811
    move-result v1

    .line 812
    if-eqz v1, :cond_25

    .line 813
    .line 814
    const/16 v1, 0x25

    .line 815
    .line 816
    const/16 v4, 0x2b

    .line 817
    .line 818
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 819
    .line 820
    .line 821
    move-result v0

    .line 822
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getUserIdentityData()Lcom/google/protobuf/h;

    .line 823
    .line 824
    .line 825
    move-result-object v1

    .line 826
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 827
    .line 828
    .line 829
    move-result v1

    .line 830
    add-int/2addr v0, v1

    .line 831
    :cond_25
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasInsertBeforeContentItemID()Z

    .line 832
    .line 833
    .line 834
    move-result v1

    .line 835
    if-eqz v1, :cond_26

    .line 836
    .line 837
    const/16 v1, 0x25

    .line 838
    .line 839
    const/16 v4, 0x2c

    .line 840
    .line 841
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 842
    .line 843
    .line 844
    move-result v0

    .line 845
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getInsertBeforeContentItemID()Ljava/lang/String;

    .line 846
    .line 847
    .line 848
    move-result-object v1

    .line 849
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 850
    .line 851
    .line 852
    move-result v1

    .line 853
    add-int/2addr v0, v1

    .line 854
    :cond_26
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasQueueEndAction()Z

    .line 855
    .line 856
    .line 857
    move-result v1

    .line 858
    if-eqz v1, :cond_27

    .line 859
    .line 860
    const/16 v1, 0x25

    .line 861
    .line 862
    const/16 v4, 0x2d

    .line 863
    .line 864
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 865
    .line 866
    .line 867
    move-result v0

    .line 868
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->queueEndAction_:I

    .line 869
    .line 870
    add-int/2addr v0, v1

    .line 871
    :cond_27
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPreservesRepeatMode()Z

    .line 872
    .line 873
    .line 874
    move-result v1

    .line 875
    if-eqz v1, :cond_28

    .line 876
    .line 877
    const/16 v1, 0x25

    .line 878
    .line 879
    const/16 v4, 0x2e

    .line 880
    .line 881
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 882
    .line 883
    .line 884
    move-result v0

    .line 885
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPreservesRepeatMode()Z

    .line 886
    .line 887
    .line 888
    move-result v1

    .line 889
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 890
    .line 891
    .line 892
    move-result v1

    .line 893
    add-int/2addr v0, v1

    .line 894
    :cond_28
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPreservesShuffleMode()Z

    .line 895
    .line 896
    .line 897
    move-result v1

    .line 898
    if-eqz v1, :cond_29

    .line 899
    .line 900
    const/16 v1, 0x25

    .line 901
    .line 902
    const/16 v4, 0x2f

    .line 903
    .line 904
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 905
    .line 906
    .line 907
    move-result v0

    .line 908
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPreservesShuffleMode()Z

    .line 909
    .line 910
    .line 911
    move-result v1

    .line 912
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 913
    .line 914
    .line 915
    move-result v1

    .line 916
    add-int/2addr v0, v1

    .line 917
    :cond_29
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPreservesQueueEndAction()Z

    .line 918
    .line 919
    .line 920
    move-result v1

    .line 921
    if-eqz v1, :cond_2a

    .line 922
    .line 923
    const/16 v1, 0x25

    .line 924
    .line 925
    const/16 v4, 0x30

    .line 926
    .line 927
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 928
    .line 929
    .line 930
    move-result v0

    .line 931
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPreservesQueueEndAction()Z

    .line 932
    .line 933
    .line 934
    move-result v1

    .line 935
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 936
    .line 937
    .line 938
    move-result v1

    .line 939
    add-int/2addr v0, v1

    .line 940
    :cond_2a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasHomeKitUserIdentifier()Z

    .line 941
    .line 942
    .line 943
    move-result v1

    .line 944
    if-eqz v1, :cond_2b

    .line 945
    .line 946
    const/16 v1, 0x25

    .line 947
    .line 948
    const/16 v4, 0x31

    .line 949
    .line 950
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 951
    .line 952
    .line 953
    move-result v0

    .line 954
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getHomeKitUserIdentifier()Ljava/lang/String;

    .line 955
    .line 956
    .line 957
    move-result-object v1

    .line 958
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 959
    .line 960
    .line 961
    move-result v1

    .line 962
    add-int/2addr v0, v1

    .line 963
    :cond_2b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVerifySupportedCommands()Z

    .line 964
    .line 965
    .line 966
    move-result v1

    .line 967
    if-eqz v1, :cond_2c

    .line 968
    .line 969
    const/16 v1, 0x25

    .line 970
    .line 971
    const/16 v4, 0x32

    .line 972
    .line 973
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 974
    .line 975
    .line 976
    move-result v0

    .line 977
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVerifySupportedCommands()Z

    .line 978
    .line 979
    .line 980
    move-result v1

    .line 981
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 982
    .line 983
    .line 984
    move-result v1

    .line 985
    add-int/2addr v0, v1

    .line 986
    :cond_2c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionIdentifier()Z

    .line 987
    .line 988
    .line 989
    move-result v1

    .line 990
    if-eqz v1, :cond_2d

    .line 991
    .line 992
    const/16 v1, 0x25

    .line 993
    .line 994
    const/16 v4, 0x33

    .line 995
    .line 996
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 997
    .line 998
    .line 999
    move-result v0

    .line 1000
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionIdentifier()Ljava/lang/String;

    .line 1001
    .line 1002
    .line 1003
    move-result-object v1

    .line 1004
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1005
    .line 1006
    .line 1007
    move-result v1

    .line 1008
    add-int/2addr v0, v1

    .line 1009
    :cond_2d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionPriority()Z

    .line 1010
    .line 1011
    .line 1012
    move-result v1

    .line 1013
    if-eqz v1, :cond_2e

    .line 1014
    .line 1015
    const/16 v1, 0x25

    .line 1016
    .line 1017
    const/16 v4, 0x34

    .line 1018
    .line 1019
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1020
    .line 1021
    .line 1022
    move-result v0

    .line 1023
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionPriority_:I

    .line 1024
    .line 1025
    add-int/2addr v0, v1

    .line 1026
    :cond_2e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionFilePath()Z

    .line 1027
    .line 1028
    .line 1029
    move-result v1

    .line 1030
    if-eqz v1, :cond_2f

    .line 1031
    .line 1032
    const/16 v1, 0x25

    .line 1033
    .line 1034
    invoke-static {v0, v1, v2, v2}, LH4/b;->a(IIII)I

    .line 1035
    .line 1036
    .line 1037
    move-result v0

    .line 1038
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionFilePath()Ljava/lang/String;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v1

    .line 1042
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1043
    .line 1044
    .line 1045
    move-result v1

    .line 1046
    add-int/2addr v0, v1

    .line 1047
    :cond_2f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionRevision()Z

    .line 1048
    .line 1049
    .line 1050
    move-result v1

    .line 1051
    if-eqz v1, :cond_30

    .line 1052
    .line 1053
    const/16 v1, 0x25

    .line 1054
    .line 1055
    const/16 v4, 0x36

    .line 1056
    .line 1057
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1058
    .line 1059
    .line 1060
    move-result v0

    .line 1061
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionRevision()Ljava/lang/String;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v1

    .line 1065
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1066
    .line 1067
    .line 1068
    move-result v1

    .line 1069
    add-int/2addr v0, v1

    .line 1070
    :cond_30
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionMetadata()Z

    .line 1071
    .line 1072
    .line 1073
    move-result v1

    .line 1074
    if-eqz v1, :cond_31

    .line 1075
    .line 1076
    const/16 v1, 0x25

    .line 1077
    .line 1078
    const/16 v4, 0x37

    .line 1079
    .line 1080
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1081
    .line 1082
    .line 1083
    move-result v0

    .line 1084
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionMetadata()Lcom/google/protobuf/h;

    .line 1085
    .line 1086
    .line 1087
    move-result-object v1

    .line 1088
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 1089
    .line 1090
    .line 1091
    move-result v1

    .line 1092
    add-int/2addr v0, v1

    .line 1093
    :cond_31
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionType()Z

    .line 1094
    .line 1095
    .line 1096
    move-result v1

    .line 1097
    if-eqz v1, :cond_32

    .line 1098
    .line 1099
    const/16 v1, 0x25

    .line 1100
    .line 1101
    const/16 v4, 0x38

    .line 1102
    .line 1103
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1104
    .line 1105
    .line 1106
    move-result v0

    .line 1107
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionType()Ljava/lang/String;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v1

    .line 1111
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1112
    .line 1113
    .line 1114
    move-result v1

    .line 1115
    add-int/2addr v0, v1

    .line 1116
    :cond_32
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasTrueCompletion()Z

    .line 1117
    .line 1118
    .line 1119
    move-result v1

    .line 1120
    if-eqz v1, :cond_33

    .line 1121
    .line 1122
    const/16 v1, 0x25

    .line 1123
    .line 1124
    const/16 v4, 0x39

    .line 1125
    .line 1126
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1127
    .line 1128
    .line 1129
    move-result v0

    .line 1130
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getTrueCompletion()Z

    .line 1131
    .line 1132
    .line 1133
    move-result v1

    .line 1134
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 1135
    .line 1136
    .line 1137
    move-result v1

    .line 1138
    add-int/2addr v0, v1

    .line 1139
    :cond_33
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackAuthorizationToken()Z

    .line 1140
    .line 1141
    .line 1142
    move-result v1

    .line 1143
    if-eqz v1, :cond_34

    .line 1144
    .line 1145
    const/16 v1, 0x25

    .line 1146
    .line 1147
    const/16 v4, 0x3a

    .line 1148
    .line 1149
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1150
    .line 1151
    .line 1152
    move-result v0

    .line 1153
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackAuthorizationToken()Ljava/lang/String;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v1

    .line 1157
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1158
    .line 1159
    .line 1160
    move-result v1

    .line 1161
    add-int/2addr v0, v1

    .line 1162
    :cond_34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasEventNoticeType()Z

    .line 1163
    .line 1164
    .line 1165
    move-result v1

    .line 1166
    if-eqz v1, :cond_35

    .line 1167
    .line 1168
    const/16 v1, 0x25

    .line 1169
    .line 1170
    const/16 v4, 0x3b

    .line 1171
    .line 1172
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1173
    .line 1174
    .line 1175
    move-result v0

    .line 1176
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getEventNoticeType()Ljava/lang/String;

    .line 1177
    .line 1178
    .line 1179
    move-result-object v1

    .line 1180
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1181
    .line 1182
    .line 1183
    move-result v1

    .line 1184
    add-int/2addr v0, v1

    .line 1185
    :cond_35
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasEventNoticeIdentifier()Z

    .line 1186
    .line 1187
    .line 1188
    move-result v1

    .line 1189
    if-eqz v1, :cond_36

    .line 1190
    .line 1191
    const/16 v1, 0x25

    .line 1192
    .line 1193
    const/16 v4, 0x3c

    .line 1194
    .line 1195
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1196
    .line 1197
    .line 1198
    move-result v0

    .line 1199
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getEventNoticeIdentifier()Ljava/lang/String;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v1

    .line 1203
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1204
    .line 1205
    .line 1206
    move-result v1

    .line 1207
    add-int/2addr v0, v1

    .line 1208
    :cond_36
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSharedPlaybackSessionIdentifier()Z

    .line 1209
    .line 1210
    .line 1211
    move-result v1

    .line 1212
    if-eqz v1, :cond_37

    .line 1213
    .line 1214
    const/16 v1, 0x25

    .line 1215
    .line 1216
    const/16 v4, 0x3d

    .line 1217
    .line 1218
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1219
    .line 1220
    .line 1221
    move-result v0

    .line 1222
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSharedPlaybackSessionIdentifier()Ljava/lang/String;

    .line 1223
    .line 1224
    .line 1225
    move-result-object v1

    .line 1226
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1227
    .line 1228
    .line 1229
    move-result v1

    .line 1230
    add-int/2addr v0, v1

    .line 1231
    :cond_37
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasCommandTimeout()Z

    .line 1232
    .line 1233
    .line 1234
    move-result v1

    .line 1235
    if-eqz v1, :cond_38

    .line 1236
    .line 1237
    const/16 v1, 0x25

    .line 1238
    .line 1239
    const/16 v4, 0x3e

    .line 1240
    .line 1241
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1242
    .line 1243
    .line 1244
    move-result v0

    .line 1245
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getCommandTimeout()D

    .line 1246
    .line 1247
    .line 1248
    move-result-wide v4

    .line 1249
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 1250
    .line 1251
    .line 1252
    move-result-wide v4

    .line 1253
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 1254
    .line 1255
    .line 1256
    move-result v1

    .line 1257
    add-int/2addr v0, v1

    .line 1258
    :cond_38
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAssistantTTSEndTimestamp()Z

    .line 1259
    .line 1260
    .line 1261
    move-result v1

    .line 1262
    if-eqz v1, :cond_39

    .line 1263
    .line 1264
    const/16 v1, 0x25

    .line 1265
    .line 1266
    const/16 v4, 0x3f

    .line 1267
    .line 1268
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1269
    .line 1270
    .line 1271
    move-result v0

    .line 1272
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAssistantTTSEndTimestamp()D

    .line 1273
    .line 1274
    .line 1275
    move-result-wide v4

    .line 1276
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 1277
    .line 1278
    .line 1279
    move-result-wide v4

    .line 1280
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 1281
    .line 1282
    .line 1283
    move-result v1

    .line 1284
    add-int/2addr v0, v1

    .line 1285
    :cond_39
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAssistantCommandSendTimestamp()Z

    .line 1286
    .line 1287
    .line 1288
    move-result v1

    .line 1289
    if-eqz v1, :cond_3a

    .line 1290
    .line 1291
    const/16 v1, 0x25

    .line 1292
    .line 1293
    const/16 v4, 0x40

    .line 1294
    .line 1295
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1296
    .line 1297
    .line 1298
    move-result v0

    .line 1299
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAssistantCommandSendTimestamp()D

    .line 1300
    .line 1301
    .line 1302
    move-result-wide v4

    .line 1303
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 1304
    .line 1305
    .line 1306
    move-result-wide v4

    .line 1307
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 1308
    .line 1309
    .line 1310
    move-result v1

    .line 1311
    add-int/2addr v0, v1

    .line 1312
    :cond_3a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasOriginatingDeviceUID()Z

    .line 1313
    .line 1314
    .line 1315
    move-result v1

    .line 1316
    if-eqz v1, :cond_3b

    .line 1317
    .line 1318
    const/16 v1, 0x25

    .line 1319
    .line 1320
    const/16 v4, 0x41

    .line 1321
    .line 1322
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1323
    .line 1324
    .line 1325
    move-result v0

    .line 1326
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getOriginatingDeviceUID()Ljava/lang/String;

    .line 1327
    .line 1328
    .line 1329
    move-result-object v1

    .line 1330
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1331
    .line 1332
    .line 1333
    move-result v1

    .line 1334
    add-int/2addr v0, v1

    .line 1335
    :cond_3b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasDestinationDeviceUIDs()Z

    .line 1336
    .line 1337
    .line 1338
    move-result v1

    .line 1339
    if-eqz v1, :cond_3c

    .line 1340
    .line 1341
    const/16 v1, 0x25

    .line 1342
    .line 1343
    const/16 v4, 0x42

    .line 1344
    .line 1345
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1346
    .line 1347
    .line 1348
    move-result v0

    .line 1349
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDestinationDeviceUIDs()Lcom/google/protobuf/h;

    .line 1350
    .line 1351
    .line 1352
    move-result-object v1

    .line 1353
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 1354
    .line 1355
    .line 1356
    move-result v1

    .line 1357
    add-int/2addr v0, v1

    .line 1358
    :cond_3c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasDesiredSessionID()Z

    .line 1359
    .line 1360
    .line 1361
    move-result v1

    .line 1362
    if-eqz v1, :cond_3d

    .line 1363
    .line 1364
    const/16 v1, 0x25

    .line 1365
    .line 1366
    const/16 v4, 0x43

    .line 1367
    .line 1368
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1369
    .line 1370
    .line 1371
    move-result v0

    .line 1372
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDesiredSessionID()Ljava/lang/String;

    .line 1373
    .line 1374
    .line 1375
    move-result-object v1

    .line 1376
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1377
    .line 1378
    .line 1379
    move-result v1

    .line 1380
    add-int/2addr v0, v1

    .line 1381
    :cond_3d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAlwaysIgnoreDuringCall()Z

    .line 1382
    .line 1383
    .line 1384
    move-result v1

    .line 1385
    if-eqz v1, :cond_3e

    .line 1386
    .line 1387
    const/16 v1, 0x25

    .line 1388
    .line 1389
    const/16 v4, 0x44

    .line 1390
    .line 1391
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1392
    .line 1393
    .line 1394
    move-result v0

    .line 1395
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAlwaysIgnoreDuringCall()Z

    .line 1396
    .line 1397
    .line 1398
    move-result v1

    .line 1399
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 1400
    .line 1401
    .line 1402
    move-result v1

    .line 1403
    add-int/2addr v0, v1

    .line 1404
    :cond_3e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAlwaysIgnoreDuringSharePlay()Z

    .line 1405
    .line 1406
    .line 1407
    move-result v1

    .line 1408
    if-eqz v1, :cond_3f

    .line 1409
    .line 1410
    const/16 v1, 0x25

    .line 1411
    .line 1412
    const/16 v4, 0x45

    .line 1413
    .line 1414
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1415
    .line 1416
    .line 1417
    move-result v0

    .line 1418
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAlwaysIgnoreDuringSharePlay()Z

    .line 1419
    .line 1420
    .line 1421
    move-result v1

    .line 1422
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 1423
    .line 1424
    .line 1425
    move-result v1

    .line 1426
    add-int/2addr v0, v1

    .line 1427
    :cond_3f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasCommandSequenceUUID()Z

    .line 1428
    .line 1429
    .line 1430
    move-result v1

    .line 1431
    if-eqz v1, :cond_40

    .line 1432
    .line 1433
    const/16 v1, 0x25

    .line 1434
    .line 1435
    const/16 v4, 0x46

    .line 1436
    .line 1437
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1438
    .line 1439
    .line 1440
    move-result v0

    .line 1441
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getCommandSequenceUUID()Ljava/lang/String;

    .line 1442
    .line 1443
    .line 1444
    move-result-object v1

    .line 1445
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1446
    .line 1447
    .line 1448
    move-result v1

    .line 1449
    add-int/2addr v0, v1

    .line 1450
    :cond_40
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasOriginatedFromRemoteDevice()Z

    .line 1451
    .line 1452
    .line 1453
    move-result v1

    .line 1454
    if-eqz v1, :cond_41

    .line 1455
    .line 1456
    const/16 v1, 0x25

    .line 1457
    .line 1458
    const/16 v4, 0x47

    .line 1459
    .line 1460
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1461
    .line 1462
    .line 1463
    move-result v0

    .line 1464
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getOriginatedFromRemoteDevice()Z

    .line 1465
    .line 1466
    .line 1467
    move-result v1

    .line 1468
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 1469
    .line 1470
    .line 1471
    move-result v1

    .line 1472
    add-int/2addr v0, v1

    .line 1473
    :cond_41
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSiriTurnIdentifier()Z

    .line 1474
    .line 1475
    .line 1476
    move-result v1

    .line 1477
    if-eqz v1, :cond_42

    .line 1478
    .line 1479
    const/16 v1, 0x25

    .line 1480
    .line 1481
    const/16 v4, 0x48

    .line 1482
    .line 1483
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1484
    .line 1485
    .line 1486
    move-result v0

    .line 1487
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSiriTurnIdentifier()Ljava/lang/String;

    .line 1488
    .line 1489
    .line 1490
    move-result-object v1

    .line 1491
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1492
    .line 1493
    .line 1494
    move-result v1

    .line 1495
    add-int/2addr v0, v1

    .line 1496
    :cond_42
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSiriSearchDataSetIdentifier()Z

    .line 1497
    .line 1498
    .line 1499
    move-result v1

    .line 1500
    if-eqz v1, :cond_43

    .line 1501
    .line 1502
    const/16 v1, 0x25

    .line 1503
    .line 1504
    const/16 v4, 0x49

    .line 1505
    .line 1506
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1507
    .line 1508
    .line 1509
    move-result v0

    .line 1510
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSiriSearchDataSetIdentifier()Ljava/lang/String;

    .line 1511
    .line 1512
    .line 1513
    move-result-object v1

    .line 1514
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1515
    .line 1516
    .line 1517
    move-result v1

    .line 1518
    add-int/2addr v0, v1

    .line 1519
    :cond_43
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPrepareForSetQueueIsProactive()Z

    .line 1520
    .line 1521
    .line 1522
    move-result v1

    .line 1523
    if-eqz v1, :cond_44

    .line 1524
    .line 1525
    const/16 v1, 0x25

    .line 1526
    .line 1527
    const/16 v4, 0x4a

    .line 1528
    .line 1529
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1530
    .line 1531
    .line 1532
    move-result v0

    .line 1533
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPrepareForSetQueueIsProactive()Z

    .line 1534
    .line 1535
    .line 1536
    move-result v1

    .line 1537
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 1538
    .line 1539
    .line 1540
    move-result v1

    .line 1541
    add-int/2addr v0, v1

    .line 1542
    :cond_44
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPrepareForSetQueueProactiveReason()Z

    .line 1543
    .line 1544
    .line 1545
    move-result v1

    .line 1546
    if-eqz v1, :cond_45

    .line 1547
    .line 1548
    const/16 v1, 0x25

    .line 1549
    .line 1550
    const/16 v4, 0x4b

    .line 1551
    .line 1552
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1553
    .line 1554
    .line 1555
    move-result v0

    .line 1556
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPrepareForSetQueueProactiveReason()Ljava/lang/String;

    .line 1557
    .line 1558
    .line 1559
    move-result-object v1

    .line 1560
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1561
    .line 1562
    .line 1563
    move-result v1

    .line 1564
    add-int/2addr v0, v1

    .line 1565
    :cond_45
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPrepareForSetQueueProactiveReasonType()Z

    .line 1566
    .line 1567
    .line 1568
    move-result v1

    .line 1569
    if-eqz v1, :cond_46

    .line 1570
    .line 1571
    const/16 v1, 0x25

    .line 1572
    .line 1573
    const/16 v4, 0x4c

    .line 1574
    .line 1575
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1576
    .line 1577
    .line 1578
    move-result v0

    .line 1579
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReasonType_:I

    .line 1580
    .line 1581
    add-int/2addr v0, v1

    .line 1582
    :cond_46
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasApplicationUserIdentity()Z

    .line 1583
    .line 1584
    .line 1585
    move-result v1

    .line 1586
    if-eqz v1, :cond_47

    .line 1587
    .line 1588
    const/16 v1, 0x25

    .line 1589
    .line 1590
    const/16 v4, 0x4d

    .line 1591
    .line 1592
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1593
    .line 1594
    .line 1595
    move-result v0

    .line 1596
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getApplicationUserIdentity()Lcom/google/protobuf/h;

    .line 1597
    .line 1598
    .line 1599
    move-result-object v1

    .line 1600
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 1601
    .line 1602
    .line 1603
    move-result v1

    .line 1604
    add-int/2addr v0, v1

    .line 1605
    :cond_47
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSystemAppPlaybackQueue()Z

    .line 1606
    .line 1607
    .line 1608
    move-result v1

    .line 1609
    if-eqz v1, :cond_48

    .line 1610
    .line 1611
    const/16 v1, 0x25

    .line 1612
    .line 1613
    const/16 v4, 0x4e

    .line 1614
    .line 1615
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1616
    .line 1617
    .line 1618
    move-result v0

    .line 1619
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSystemAppPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 1620
    .line 1621
    .line 1622
    move-result-object v1

    .line 1623
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;->hashCode()I

    .line 1624
    .line 1625
    .line 1626
    move-result v1

    .line 1627
    add-int/2addr v0, v1

    .line 1628
    :cond_48
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlActive()Z

    .line 1629
    .line 1630
    .line 1631
    move-result v1

    .line 1632
    if-eqz v1, :cond_49

    .line 1633
    .line 1634
    const/16 v1, 0x25

    .line 1635
    .line 1636
    const/16 v4, 0x4f

    .line 1637
    .line 1638
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1639
    .line 1640
    .line 1641
    move-result v0

    .line 1642
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlActive()Z

    .line 1643
    .line 1644
    .line 1645
    move-result v1

    .line 1646
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 1647
    .line 1648
    .line 1649
    move-result v1

    .line 1650
    add-int/2addr v0, v1

    .line 1651
    :cond_49
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlLevel()Z

    .line 1652
    .line 1653
    .line 1654
    move-result v1

    .line 1655
    if-eqz v1, :cond_4a

    .line 1656
    .line 1657
    const/16 v1, 0x25

    .line 1658
    .line 1659
    const/16 v4, 0x50

    .line 1660
    .line 1661
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1662
    .line 1663
    .line 1664
    move-result v0

    .line 1665
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlLevel()F

    .line 1666
    .line 1667
    .line 1668
    move-result v1

    .line 1669
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 1670
    .line 1671
    .line 1672
    move-result v1

    .line 1673
    add-int/2addr v0, v1

    .line 1674
    :cond_4a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlMinLevel()Z

    .line 1675
    .line 1676
    .line 1677
    move-result v1

    .line 1678
    if-eqz v1, :cond_4b

    .line 1679
    .line 1680
    const/16 v1, 0x25

    .line 1681
    .line 1682
    const/16 v4, 0x51

    .line 1683
    .line 1684
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1685
    .line 1686
    .line 1687
    move-result v0

    .line 1688
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlMinLevel()F

    .line 1689
    .line 1690
    .line 1691
    move-result v1

    .line 1692
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 1693
    .line 1694
    .line 1695
    move-result v1

    .line 1696
    add-int/2addr v0, v1

    .line 1697
    :cond_4b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlMaxLevel()Z

    .line 1698
    .line 1699
    .line 1700
    move-result v1

    .line 1701
    if-eqz v1, :cond_4c

    .line 1702
    .line 1703
    const/16 v1, 0x25

    .line 1704
    .line 1705
    const/16 v4, 0x52

    .line 1706
    .line 1707
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1708
    .line 1709
    .line 1710
    move-result v0

    .line 1711
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlMaxLevel()F

    .line 1712
    .line 1713
    .line 1714
    move-result v1

    .line 1715
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 1716
    .line 1717
    .line 1718
    move-result v1

    .line 1719
    add-int/2addr v0, v1

    .line 1720
    :cond_4c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlContinuous()Z

    .line 1721
    .line 1722
    .line 1723
    move-result v1

    .line 1724
    if-eqz v1, :cond_4d

    .line 1725
    .line 1726
    const/16 v1, 0x25

    .line 1727
    .line 1728
    const/16 v4, 0x53

    .line 1729
    .line 1730
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1731
    .line 1732
    .line 1733
    move-result v0

    .line 1734
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlContinuous()Z

    .line 1735
    .line 1736
    .line 1737
    move-result v1

    .line 1738
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 1739
    .line 1740
    .line 1741
    move-result v1

    .line 1742
    add-int/2addr v0, v1

    .line 1743
    :cond_4d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAssociatedParticipantIdentifier()Z

    .line 1744
    .line 1745
    .line 1746
    move-result v1

    .line 1747
    if-eqz v1, :cond_4e

    .line 1748
    .line 1749
    const/16 v1, 0x25

    .line 1750
    .line 1751
    const/16 v4, 0x54

    .line 1752
    .line 1753
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1754
    .line 1755
    .line 1756
    move-result v0

    .line 1757
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAssociatedParticipantIdentifier()Ljava/lang/String;

    .line 1758
    .line 1759
    .line 1760
    move-result-object v1

    .line 1761
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1762
    .line 1763
    .line 1764
    move-result v1

    .line 1765
    add-int/2addr v0, v1

    .line 1766
    :cond_4e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSleepTimerTime()Z

    .line 1767
    .line 1768
    .line 1769
    move-result v1

    .line 1770
    if-eqz v1, :cond_4f

    .line 1771
    .line 1772
    const/16 v1, 0x25

    .line 1773
    .line 1774
    const/16 v4, 0x55

    .line 1775
    .line 1776
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1777
    .line 1778
    .line 1779
    move-result v0

    .line 1780
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSleepTimerTime()D

    .line 1781
    .line 1782
    .line 1783
    move-result-wide v4

    .line 1784
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 1785
    .line 1786
    .line 1787
    move-result-wide v4

    .line 1788
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 1789
    .line 1790
    .line 1791
    move-result v1

    .line 1792
    add-int/2addr v0, v1

    .line 1793
    :cond_4f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSleepTimerStopMode()Z

    .line 1794
    .line 1795
    .line 1796
    move-result v1

    .line 1797
    if-eqz v1, :cond_50

    .line 1798
    .line 1799
    const/16 v1, 0x25

    .line 1800
    .line 1801
    const/16 v4, 0x56

    .line 1802
    .line 1803
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1804
    .line 1805
    .line 1806
    move-result v0

    .line 1807
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sleepTimerStopMode_:I

    .line 1808
    .line 1809
    add-int/2addr v0, v1

    .line 1810
    :cond_50
    mul-int/2addr v0, v3

    .line 1811
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 1812
    .line 1813
    .line 1814
    move-result-object v1

    .line 1815
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 1816
    .line 1817
    .line 1818
    move-result v1

    .line 1819
    add-int/2addr v1, v0

    .line 1820
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 1821
    .line 1822
    return v1
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRCommandOptionsProto;->internal_static_CommandOptionsProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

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
    iget-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->memoizedIsInitialized:B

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSystemAppPlaybackQueue()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSystemAppPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;->isInitialized()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    iput-byte v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->memoizedIsInitialized:B

    .line 28
    .line 29
    return v2

    .line 30
    :cond_2
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->memoizedIsInitialized:B

    .line 31
    .line 32
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public writeTo(Lcom/google/protobuf/k;)V
    .locals 27
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v2, v2, 0x1

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    iget-object v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sourceID_:Ljava/lang/Object;

    .line 13
    .line 14
    invoke-static {v1, v3, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 18
    .line 19
    and-int/2addr v2, v3

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    const/4 v2, 0x3

    .line 23
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->mediaType_:Ljava/lang/Object;

    .line 24
    .line 25
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 29
    .line 30
    const/4 v4, 0x4

    .line 31
    and-int/2addr v2, v4

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    iget-boolean v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->externalPlayerCommand_:Z

    .line 35
    .line 36
    invoke-virtual {v1, v4, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 37
    .line 38
    .line 39
    :cond_2
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 40
    .line 41
    const/16 v5, 0x8

    .line 42
    .line 43
    and-int/2addr v2, v5

    .line 44
    if-eqz v2, :cond_3

    .line 45
    .line 46
    const/4 v2, 0x5

    .line 47
    iget v6, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->skipInterval_:F

    .line 48
    .line 49
    invoke-virtual {v1, v6, v2}, Lcom/google/protobuf/k;->G(FI)V

    .line 50
    .line 51
    .line 52
    :cond_3
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 53
    .line 54
    const/16 v6, 0x10

    .line 55
    .line 56
    and-int/2addr v2, v6

    .line 57
    if-eqz v2, :cond_4

    .line 58
    .line 59
    const/4 v2, 0x6

    .line 60
    iget v7, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackRate_:F

    .line 61
    .line 62
    invoke-virtual {v1, v7, v2}, Lcom/google/protobuf/k;->G(FI)V

    .line 63
    .line 64
    .line 65
    :cond_4
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 66
    .line 67
    const/16 v7, 0x20

    .line 68
    .line 69
    and-int/2addr v2, v7

    .line 70
    if-eqz v2, :cond_5

    .line 71
    .line 72
    const/4 v2, 0x7

    .line 73
    iget v8, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->rating_:F

    .line 74
    .line 75
    invoke-virtual {v1, v8, v2}, Lcom/google/protobuf/k;->G(FI)V

    .line 76
    .line 77
    .line 78
    :cond_5
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 79
    .line 80
    const/16 v8, 0x40

    .line 81
    .line 82
    and-int/2addr v2, v8

    .line 83
    if-eqz v2, :cond_6

    .line 84
    .line 85
    iget-boolean v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->negative_:Z

    .line 86
    .line 87
    invoke-virtual {v1, v5, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 88
    .line 89
    .line 90
    :cond_6
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 91
    .line 92
    and-int/lit16 v2, v2, 0x80

    .line 93
    .line 94
    if-eqz v2, :cond_7

    .line 95
    .line 96
    const/16 v2, 0x9

    .line 97
    .line 98
    iget-wide v9, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackPosition_:D

    .line 99
    .line 100
    invoke-virtual {v1, v2, v9, v10}, Lcom/google/protobuf/k;->B(ID)V

    .line 101
    .line 102
    .line 103
    :cond_7
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 104
    .line 105
    and-int/lit16 v2, v2, 0x100

    .line 106
    .line 107
    if-eqz v2, :cond_8

    .line 108
    .line 109
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->repeatMode_:I

    .line 110
    .line 111
    const/16 v9, 0xa

    .line 112
    .line 113
    invoke-virtual {v1, v9, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 114
    .line 115
    .line 116
    :cond_8
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 117
    .line 118
    and-int/lit16 v2, v2, 0x200

    .line 119
    .line 120
    if-eqz v2, :cond_9

    .line 121
    .line 122
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shuffleMode_:I

    .line 123
    .line 124
    const/16 v9, 0xb

    .line 125
    .line 126
    invoke-virtual {v1, v9, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 127
    .line 128
    .line 129
    :cond_9
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 130
    .line 131
    and-int/lit16 v2, v2, 0x800

    .line 132
    .line 133
    if-eqz v2, :cond_a

    .line 134
    .line 135
    const/16 v2, 0xc

    .line 136
    .line 137
    iget-wide v9, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->trackID_:J

    .line 138
    .line 139
    invoke-virtual {v1, v2, v9, v10}, Lcom/google/protobuf/k;->T(IJ)V

    .line 140
    .line 141
    .line 142
    :cond_a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 143
    .line 144
    and-int/lit16 v2, v2, 0x1000

    .line 145
    .line 146
    if-eqz v2, :cond_b

    .line 147
    .line 148
    iget-wide v9, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationID_:J

    .line 149
    .line 150
    const/16 v2, 0xd

    .line 151
    .line 152
    invoke-virtual {v1, v2, v9, v10}, Lcom/google/protobuf/k;->T(IJ)V

    .line 153
    .line 154
    .line 155
    :cond_b
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 156
    .line 157
    and-int/lit16 v2, v2, 0x2000

    .line 158
    .line 159
    if-eqz v2, :cond_c

    .line 160
    .line 161
    const/16 v2, 0xe

    .line 162
    .line 163
    iget-object v9, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->radioStationHash_:Ljava/lang/Object;

    .line 164
    .line 165
    invoke-static {v1, v2, v9}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    :cond_c
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 169
    .line 170
    and-int/lit16 v2, v2, 0x4000

    .line 171
    .line 172
    if-eqz v2, :cond_d

    .line 173
    .line 174
    const/16 v2, 0xf

    .line 175
    .line 176
    iget-object v9, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->systemAppPlaybackQueueData_:Lcom/google/protobuf/h;

    .line 177
    .line 178
    invoke-virtual {v1, v2, v9}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 179
    .line 180
    .line 181
    :cond_d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 182
    .line 183
    const v9, 0x8000

    .line 184
    .line 185
    .line 186
    and-int/2addr v2, v9

    .line 187
    if-eqz v2, :cond_e

    .line 188
    .line 189
    iget-object v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 190
    .line 191
    invoke-static {v1, v6, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    :cond_e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 195
    .line 196
    const/high16 v10, 0x10000

    .line 197
    .line 198
    and-int/2addr v2, v10

    .line 199
    if-eqz v2, :cond_f

    .line 200
    .line 201
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sendOptions_:I

    .line 202
    .line 203
    const/16 v11, 0x11

    .line 204
    .line 205
    invoke-virtual {v1, v11, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 206
    .line 207
    .line 208
    :cond_f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 209
    .line 210
    const/high16 v11, 0x20000

    .line 211
    .line 212
    and-int/2addr v2, v11

    .line 213
    if-eqz v2, :cond_10

    .line 214
    .line 215
    const/16 v2, 0x12

    .line 216
    .line 217
    iget-boolean v12, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->requestDefermentToPlaybackQueuePosition_:Z

    .line 218
    .line 219
    invoke-virtual {v1, v2, v12}, Lcom/google/protobuf/k;->x(IZ)V

    .line 220
    .line 221
    .line 222
    :cond_10
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 223
    .line 224
    and-int/lit16 v2, v2, 0x400

    .line 225
    .line 226
    if-eqz v2, :cond_11

    .line 227
    .line 228
    const/16 v2, 0x13

    .line 229
    .line 230
    iget-object v12, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contextID_:Ljava/lang/Object;

    .line 231
    .line 232
    invoke-static {v1, v2, v12}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    :cond_11
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 236
    .line 237
    const/high16 v12, 0x40000

    .line 238
    .line 239
    and-int/2addr v2, v12

    .line 240
    if-eqz v2, :cond_12

    .line 241
    .line 242
    const/16 v2, 0x14

    .line 243
    .line 244
    iget-boolean v13, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shouldOverrideManuallyCuratedQueue_:Z

    .line 245
    .line 246
    invoke-virtual {v1, v2, v13}, Lcom/google/protobuf/k;->x(IZ)V

    .line 247
    .line 248
    .line 249
    :cond_12
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 250
    .line 251
    const/high16 v13, 0x80000

    .line 252
    .line 253
    and-int/2addr v2, v13

    .line 254
    if-eqz v2, :cond_13

    .line 255
    .line 256
    const/16 v2, 0x15

    .line 257
    .line 258
    iget-object v14, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->stationURL_:Ljava/lang/Object;

    .line 259
    .line 260
    invoke-static {v1, v2, v14}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    :cond_13
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 264
    .line 265
    const/high16 v14, 0x100000

    .line 266
    .line 267
    and-int/2addr v2, v14

    .line 268
    if-eqz v2, :cond_14

    .line 269
    .line 270
    const/16 v2, 0x16

    .line 271
    .line 272
    iget-boolean v15, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->shouldBeginRadioPlayback_:Z

    .line 273
    .line 274
    invoke-virtual {v1, v2, v15}, Lcom/google/protobuf/k;->x(IZ)V

    .line 275
    .line 276
    .line 277
    :cond_14
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 278
    .line 279
    const/high16 v15, 0x200000

    .line 280
    .line 281
    and-int/2addr v2, v15

    .line 282
    if-eqz v2, :cond_15

    .line 283
    .line 284
    const/16 v2, 0x17

    .line 285
    .line 286
    move/from16 v16, v3

    .line 287
    .line 288
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueInsertionPosition_:I

    .line 289
    .line 290
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->H(II)V

    .line 291
    .line 292
    .line 293
    goto :goto_0

    .line 294
    :cond_15
    move/from16 v16, v3

    .line 295
    .line 296
    :goto_0
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 297
    .line 298
    const/high16 v3, 0x400000

    .line 299
    .line 300
    and-int/2addr v2, v3

    .line 301
    if-eqz v2, :cond_16

    .line 302
    .line 303
    const/16 v2, 0x18

    .line 304
    .line 305
    move/from16 v17, v3

    .line 306
    .line 307
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->contentItemID_:Ljava/lang/Object;

    .line 308
    .line 309
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    goto :goto_1

    .line 313
    :cond_16
    move/from16 v17, v3

    .line 314
    .line 315
    :goto_1
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 316
    .line 317
    const/high16 v3, 0x800000

    .line 318
    .line 319
    and-int/2addr v2, v3

    .line 320
    if-eqz v2, :cond_17

    .line 321
    .line 322
    const/16 v2, 0x19

    .line 323
    .line 324
    move/from16 v18, v3

    .line 325
    .line 326
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueOffset_:I

    .line 327
    .line 328
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->H(II)V

    .line 329
    .line 330
    .line 331
    goto :goto_2

    .line 332
    :cond_17
    move/from16 v18, v3

    .line 333
    .line 334
    :goto_2
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 335
    .line 336
    const/high16 v3, 0x1000000

    .line 337
    .line 338
    and-int/2addr v2, v3

    .line 339
    if-eqz v2, :cond_18

    .line 340
    .line 341
    const/16 v2, 0x1a

    .line 342
    .line 343
    move/from16 v19, v3

    .line 344
    .line 345
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueDestinationOffset_:I

    .line 346
    .line 347
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->H(II)V

    .line 348
    .line 349
    .line 350
    goto :goto_3

    .line 351
    :cond_18
    move/from16 v19, v3

    .line 352
    .line 353
    :goto_3
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 354
    .line 355
    const/high16 v3, 0x2000000

    .line 356
    .line 357
    and-int/2addr v2, v3

    .line 358
    if-eqz v2, :cond_19

    .line 359
    .line 360
    const/16 v2, 0x1b

    .line 361
    .line 362
    move/from16 v20, v3

    .line 363
    .line 364
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->languageOption_:Lcom/google/protobuf/h;

    .line 365
    .line 366
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 367
    .line 368
    .line 369
    goto :goto_4

    .line 370
    :cond_19
    move/from16 v20, v3

    .line 371
    .line 372
    :goto_4
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 373
    .line 374
    const/high16 v3, 0x4000000

    .line 375
    .line 376
    and-int/2addr v2, v3

    .line 377
    if-eqz v2, :cond_1a

    .line 378
    .line 379
    const/16 v2, 0x1c

    .line 380
    .line 381
    move/from16 v21, v3

    .line 382
    .line 383
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackQueueContext_:Lcom/google/protobuf/h;

    .line 384
    .line 385
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 386
    .line 387
    .line 388
    goto :goto_5

    .line 389
    :cond_1a
    move/from16 v21, v3

    .line 390
    .line 391
    :goto_5
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 392
    .line 393
    const/high16 v3, 0x8000000

    .line 394
    .line 395
    and-int/2addr v2, v3

    .line 396
    if-eqz v2, :cond_1b

    .line 397
    .line 398
    const/16 v2, 0x1d

    .line 399
    .line 400
    move/from16 v22, v3

    .line 401
    .line 402
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 403
    .line 404
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 405
    .line 406
    .line 407
    goto :goto_6

    .line 408
    :cond_1b
    move/from16 v22, v3

    .line 409
    .line 410
    :goto_6
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 411
    .line 412
    const/high16 v3, 0x10000000

    .line 413
    .line 414
    and-int/2addr v2, v3

    .line 415
    if-eqz v2, :cond_1c

    .line 416
    .line 417
    const/16 v2, 0x1e

    .line 418
    .line 419
    move/from16 v23, v3

    .line 420
    .line 421
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 422
    .line 423
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 424
    .line 425
    .line 426
    goto :goto_7

    .line 427
    :cond_1c
    move/from16 v23, v3

    .line 428
    .line 429
    :goto_7
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 430
    .line 431
    const/high16 v3, 0x20000000

    .line 432
    .line 433
    and-int/2addr v2, v3

    .line 434
    if-eqz v2, :cond_1d

    .line 435
    .line 436
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->replaceIntent_:I

    .line 437
    .line 438
    move/from16 v24, v3

    .line 439
    .line 440
    const/16 v3, 0x1f

    .line 441
    .line 442
    invoke-virtual {v1, v3, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 443
    .line 444
    .line 445
    goto :goto_8

    .line 446
    :cond_1d
    move/from16 v24, v3

    .line 447
    .line 448
    :goto_8
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 449
    .line 450
    const/high16 v3, 0x40000000    # 2.0f

    .line 451
    .line 452
    and-int/2addr v2, v3

    .line 453
    if-eqz v2, :cond_1e

    .line 454
    .line 455
    iget-object v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandID_:Ljava/lang/Object;

    .line 456
    .line 457
    invoke-static {v1, v7, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 458
    .line 459
    .line 460
    :cond_1e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField0_:I

    .line 461
    .line 462
    const/high16 v25, -0x80000000

    .line 463
    .line 464
    and-int v2, v2, v25

    .line 465
    .line 466
    if-eqz v2, :cond_1f

    .line 467
    .line 468
    const/16 v2, 0x21

    .line 469
    .line 470
    move/from16 v26, v3

    .line 471
    .line 472
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->senderID_:Ljava/lang/Object;

    .line 473
    .line 474
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 475
    .line 476
    .line 477
    goto :goto_9

    .line 478
    :cond_1f
    move/from16 v26, v3

    .line 479
    .line 480
    :goto_9
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 481
    .line 482
    and-int/lit8 v2, v2, 0x1

    .line 483
    .line 484
    if-eqz v2, :cond_20

    .line 485
    .line 486
    const/16 v2, 0x22

    .line 487
    .line 488
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->remoteControlInterface_:Ljava/lang/Object;

    .line 489
    .line 490
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 491
    .line 492
    .line 493
    :cond_20
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 494
    .line 495
    and-int/lit8 v2, v2, 0x2

    .line 496
    .line 497
    if-eqz v2, :cond_21

    .line 498
    .line 499
    const/16 v2, 0x28

    .line 500
    .line 501
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->beginSeek_:Z

    .line 502
    .line 503
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 504
    .line 505
    .line 506
    :cond_21
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 507
    .line 508
    and-int/2addr v2, v4

    .line 509
    if-eqz v2, :cond_22

    .line 510
    .line 511
    const/16 v2, 0x29

    .line 512
    .line 513
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->endSeek_:Z

    .line 514
    .line 515
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 516
    .line 517
    .line 518
    :cond_22
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 519
    .line 520
    and-int/2addr v2, v5

    .line 521
    if-eqz v2, :cond_23

    .line 522
    .line 523
    const/16 v2, 0x2a

    .line 524
    .line 525
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSession_:Lcom/google/protobuf/h;

    .line 526
    .line 527
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 528
    .line 529
    .line 530
    :cond_23
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 531
    .line 532
    and-int/2addr v2, v6

    .line 533
    if-eqz v2, :cond_24

    .line 534
    .line 535
    const/16 v2, 0x2b

    .line 536
    .line 537
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->userIdentityData_:Lcom/google/protobuf/h;

    .line 538
    .line 539
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 540
    .line 541
    .line 542
    :cond_24
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 543
    .line 544
    and-int/2addr v2, v7

    .line 545
    if-eqz v2, :cond_25

    .line 546
    .line 547
    const/16 v2, 0x2c

    .line 548
    .line 549
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 550
    .line 551
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 552
    .line 553
    .line 554
    :cond_25
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 555
    .line 556
    and-int/2addr v2, v8

    .line 557
    if-eqz v2, :cond_26

    .line 558
    .line 559
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->queueEndAction_:I

    .line 560
    .line 561
    const/16 v3, 0x2d

    .line 562
    .line 563
    invoke-virtual {v1, v3, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 564
    .line 565
    .line 566
    :cond_26
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 567
    .line 568
    and-int/lit16 v2, v2, 0x80

    .line 569
    .line 570
    if-eqz v2, :cond_27

    .line 571
    .line 572
    const/16 v2, 0x2e

    .line 573
    .line 574
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->preservesRepeatMode_:Z

    .line 575
    .line 576
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 577
    .line 578
    .line 579
    :cond_27
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 580
    .line 581
    and-int/lit16 v2, v2, 0x100

    .line 582
    .line 583
    if-eqz v2, :cond_28

    .line 584
    .line 585
    const/16 v2, 0x2f

    .line 586
    .line 587
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->preservesShuffleMode_:Z

    .line 588
    .line 589
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 590
    .line 591
    .line 592
    :cond_28
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 593
    .line 594
    and-int/lit16 v2, v2, 0x200

    .line 595
    .line 596
    if-eqz v2, :cond_29

    .line 597
    .line 598
    const/16 v2, 0x30

    .line 599
    .line 600
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->preservesQueueEndAction_:Z

    .line 601
    .line 602
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 603
    .line 604
    .line 605
    :cond_29
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 606
    .line 607
    and-int/lit16 v2, v2, 0x400

    .line 608
    .line 609
    if-eqz v2, :cond_2a

    .line 610
    .line 611
    const/16 v2, 0x31

    .line 612
    .line 613
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 614
    .line 615
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 616
    .line 617
    .line 618
    :cond_2a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 619
    .line 620
    and-int/lit16 v2, v2, 0x800

    .line 621
    .line 622
    if-eqz v2, :cond_2b

    .line 623
    .line 624
    const/16 v2, 0x32

    .line 625
    .line 626
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->verifySupportedCommands_:Z

    .line 627
    .line 628
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 629
    .line 630
    .line 631
    :cond_2b
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 632
    .line 633
    and-int/lit16 v2, v2, 0x1000

    .line 634
    .line 635
    if-eqz v2, :cond_2c

    .line 636
    .line 637
    const/16 v2, 0x33

    .line 638
    .line 639
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 640
    .line 641
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 642
    .line 643
    .line 644
    :cond_2c
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 645
    .line 646
    and-int/lit16 v2, v2, 0x2000

    .line 647
    .line 648
    if-eqz v2, :cond_2d

    .line 649
    .line 650
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionPriority_:I

    .line 651
    .line 652
    const/16 v3, 0x34

    .line 653
    .line 654
    invoke-virtual {v1, v3, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 655
    .line 656
    .line 657
    :cond_2d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 658
    .line 659
    and-int/lit16 v2, v2, 0x4000

    .line 660
    .line 661
    if-eqz v2, :cond_2e

    .line 662
    .line 663
    const/16 v2, 0x35

    .line 664
    .line 665
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 666
    .line 667
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 668
    .line 669
    .line 670
    :cond_2e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 671
    .line 672
    and-int/2addr v2, v9

    .line 673
    if-eqz v2, :cond_2f

    .line 674
    .line 675
    const/16 v2, 0x36

    .line 676
    .line 677
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionRevision_:Ljava/lang/Object;

    .line 678
    .line 679
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 680
    .line 681
    .line 682
    :cond_2f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 683
    .line 684
    and-int/2addr v2, v10

    .line 685
    if-eqz v2, :cond_30

    .line 686
    .line 687
    const/16 v2, 0x37

    .line 688
    .line 689
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionMetadata_:Lcom/google/protobuf/h;

    .line 690
    .line 691
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 692
    .line 693
    .line 694
    :cond_30
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 695
    .line 696
    and-int/2addr v2, v11

    .line 697
    if-eqz v2, :cond_31

    .line 698
    .line 699
    const/16 v2, 0x38

    .line 700
    .line 701
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackSessionType_:Ljava/lang/Object;

    .line 702
    .line 703
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 704
    .line 705
    .line 706
    :cond_31
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 707
    .line 708
    and-int/2addr v2, v12

    .line 709
    if-eqz v2, :cond_32

    .line 710
    .line 711
    const/16 v2, 0x39

    .line 712
    .line 713
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->trueCompletion_:Z

    .line 714
    .line 715
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 716
    .line 717
    .line 718
    :cond_32
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 719
    .line 720
    and-int/2addr v2, v13

    .line 721
    if-eqz v2, :cond_33

    .line 722
    .line 723
    const/16 v2, 0x3a

    .line 724
    .line 725
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 726
    .line 727
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 728
    .line 729
    .line 730
    :cond_33
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 731
    .line 732
    and-int/2addr v2, v14

    .line 733
    if-eqz v2, :cond_34

    .line 734
    .line 735
    const/16 v2, 0x3b

    .line 736
    .line 737
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeType_:Ljava/lang/Object;

    .line 738
    .line 739
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 740
    .line 741
    .line 742
    :cond_34
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 743
    .line 744
    and-int/2addr v2, v15

    .line 745
    if-eqz v2, :cond_35

    .line 746
    .line 747
    const/16 v2, 0x3c

    .line 748
    .line 749
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 750
    .line 751
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 752
    .line 753
    .line 754
    :cond_35
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 755
    .line 756
    and-int v2, v2, v17

    .line 757
    .line 758
    if-eqz v2, :cond_36

    .line 759
    .line 760
    const/16 v2, 0x3d

    .line 761
    .line 762
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 763
    .line 764
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 765
    .line 766
    .line 767
    :cond_36
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 768
    .line 769
    and-int v2, v2, v18

    .line 770
    .line 771
    if-eqz v2, :cond_37

    .line 772
    .line 773
    const/16 v2, 0x3e

    .line 774
    .line 775
    iget-wide v10, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandTimeout_:D

    .line 776
    .line 777
    invoke-virtual {v1, v2, v10, v11}, Lcom/google/protobuf/k;->B(ID)V

    .line 778
    .line 779
    .line 780
    :cond_37
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 781
    .line 782
    and-int v2, v2, v19

    .line 783
    .line 784
    if-eqz v2, :cond_38

    .line 785
    .line 786
    const/16 v2, 0x3f

    .line 787
    .line 788
    iget-wide v10, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->assistantTTSEndTimestamp_:D

    .line 789
    .line 790
    invoke-virtual {v1, v2, v10, v11}, Lcom/google/protobuf/k;->B(ID)V

    .line 791
    .line 792
    .line 793
    :cond_38
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 794
    .line 795
    and-int v2, v2, v20

    .line 796
    .line 797
    if-eqz v2, :cond_39

    .line 798
    .line 799
    iget-wide v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->assistantCommandSendTimestamp_:D

    .line 800
    .line 801
    invoke-virtual {v1, v8, v2, v3}, Lcom/google/protobuf/k;->B(ID)V

    .line 802
    .line 803
    .line 804
    :cond_39
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 805
    .line 806
    and-int v2, v2, v21

    .line 807
    .line 808
    if-eqz v2, :cond_3a

    .line 809
    .line 810
    const/16 v2, 0x41

    .line 811
    .line 812
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->originatingDeviceUID_:Ljava/lang/Object;

    .line 813
    .line 814
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 815
    .line 816
    .line 817
    :cond_3a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 818
    .line 819
    and-int v2, v2, v22

    .line 820
    .line 821
    if-eqz v2, :cond_3b

    .line 822
    .line 823
    const/16 v2, 0x42

    .line 824
    .line 825
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->destinationDeviceUIDs_:Lcom/google/protobuf/h;

    .line 826
    .line 827
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 828
    .line 829
    .line 830
    :cond_3b
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 831
    .line 832
    and-int v2, v2, v23

    .line 833
    .line 834
    if-eqz v2, :cond_3c

    .line 835
    .line 836
    const/16 v2, 0x43

    .line 837
    .line 838
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->desiredSessionID_:Ljava/lang/Object;

    .line 839
    .line 840
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 841
    .line 842
    .line 843
    :cond_3c
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 844
    .line 845
    and-int v2, v2, v24

    .line 846
    .line 847
    if-eqz v2, :cond_3d

    .line 848
    .line 849
    const/16 v2, 0x44

    .line 850
    .line 851
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->alwaysIgnoreDuringCall_:Z

    .line 852
    .line 853
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 854
    .line 855
    .line 856
    :cond_3d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 857
    .line 858
    and-int v2, v2, v26

    .line 859
    .line 860
    if-eqz v2, :cond_3e

    .line 861
    .line 862
    const/16 v2, 0x45

    .line 863
    .line 864
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->alwaysIgnoreDuringSharePlay_:Z

    .line 865
    .line 866
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 867
    .line 868
    .line 869
    :cond_3e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField1_:I

    .line 870
    .line 871
    and-int v2, v2, v25

    .line 872
    .line 873
    if-eqz v2, :cond_3f

    .line 874
    .line 875
    const/16 v2, 0x46

    .line 876
    .line 877
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->commandSequenceUUID_:Ljava/lang/Object;

    .line 878
    .line 879
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 880
    .line 881
    .line 882
    :cond_3f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 883
    .line 884
    and-int/lit8 v2, v2, 0x1

    .line 885
    .line 886
    if-eqz v2, :cond_40

    .line 887
    .line 888
    const/16 v2, 0x47

    .line 889
    .line 890
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->originatedFromRemoteDevice_:Z

    .line 891
    .line 892
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 893
    .line 894
    .line 895
    :cond_40
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 896
    .line 897
    and-int/lit8 v2, v2, 0x2

    .line 898
    .line 899
    if-eqz v2, :cond_41

    .line 900
    .line 901
    const/16 v2, 0x48

    .line 902
    .line 903
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 904
    .line 905
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 906
    .line 907
    .line 908
    :cond_41
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 909
    .line 910
    and-int/2addr v2, v4

    .line 911
    if-eqz v2, :cond_42

    .line 912
    .line 913
    const/16 v2, 0x49

    .line 914
    .line 915
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 916
    .line 917
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 918
    .line 919
    .line 920
    :cond_42
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 921
    .line 922
    and-int/2addr v2, v5

    .line 923
    if-eqz v2, :cond_43

    .line 924
    .line 925
    const/16 v2, 0x4a

    .line 926
    .line 927
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueIsProactive_:Z

    .line 928
    .line 929
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 930
    .line 931
    .line 932
    :cond_43
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 933
    .line 934
    and-int/2addr v2, v6

    .line 935
    if-eqz v2, :cond_44

    .line 936
    .line 937
    const/16 v2, 0x4b

    .line 938
    .line 939
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 940
    .line 941
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 942
    .line 943
    .line 944
    :cond_44
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 945
    .line 946
    and-int/2addr v2, v7

    .line 947
    if-eqz v2, :cond_45

    .line 948
    .line 949
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->prepareForSetQueueProactiveReasonType_:I

    .line 950
    .line 951
    const/16 v3, 0x4c

    .line 952
    .line 953
    invoke-virtual {v1, v3, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 954
    .line 955
    .line 956
    :cond_45
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 957
    .line 958
    and-int/2addr v2, v8

    .line 959
    if-eqz v2, :cond_46

    .line 960
    .line 961
    const/16 v2, 0x4d

    .line 962
    .line 963
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->applicationUserIdentity_:Lcom/google/protobuf/h;

    .line 964
    .line 965
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 966
    .line 967
    .line 968
    :cond_46
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 969
    .line 970
    and-int/lit16 v2, v2, 0x80

    .line 971
    .line 972
    if-eqz v2, :cond_47

    .line 973
    .line 974
    const/16 v2, 0x4e

    .line 975
    .line 976
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSystemAppPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 977
    .line 978
    .line 979
    move-result-object v3

    .line 980
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 981
    .line 982
    .line 983
    :cond_47
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 984
    .line 985
    and-int/lit16 v2, v2, 0x100

    .line 986
    .line 987
    if-eqz v2, :cond_48

    .line 988
    .line 989
    const/16 v2, 0x4f

    .line 990
    .line 991
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlActive_:Z

    .line 992
    .line 993
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 994
    .line 995
    .line 996
    :cond_48
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 997
    .line 998
    and-int/lit16 v2, v2, 0x200

    .line 999
    .line 1000
    if-eqz v2, :cond_49

    .line 1001
    .line 1002
    const/16 v2, 0x50

    .line 1003
    .line 1004
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlLevel_:F

    .line 1005
    .line 1006
    invoke-virtual {v1, v3, v2}, Lcom/google/protobuf/k;->G(FI)V

    .line 1007
    .line 1008
    .line 1009
    :cond_49
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1010
    .line 1011
    and-int/lit16 v2, v2, 0x400

    .line 1012
    .line 1013
    if-eqz v2, :cond_4a

    .line 1014
    .line 1015
    const/16 v2, 0x51

    .line 1016
    .line 1017
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlMinLevel_:F

    .line 1018
    .line 1019
    invoke-virtual {v1, v3, v2}, Lcom/google/protobuf/k;->G(FI)V

    .line 1020
    .line 1021
    .line 1022
    :cond_4a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1023
    .line 1024
    and-int/lit16 v2, v2, 0x800

    .line 1025
    .line 1026
    if-eqz v2, :cond_4b

    .line 1027
    .line 1028
    const/16 v2, 0x52

    .line 1029
    .line 1030
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlMaxLevel_:F

    .line 1031
    .line 1032
    invoke-virtual {v1, v3, v2}, Lcom/google/protobuf/k;->G(FI)V

    .line 1033
    .line 1034
    .line 1035
    :cond_4b
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1036
    .line 1037
    and-int/lit16 v2, v2, 0x1000

    .line 1038
    .line 1039
    if-eqz v2, :cond_4c

    .line 1040
    .line 1041
    const/16 v2, 0x53

    .line 1042
    .line 1043
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->vocalsControlContinuous_:Z

    .line 1044
    .line 1045
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 1046
    .line 1047
    .line 1048
    :cond_4c
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1049
    .line 1050
    and-int/lit16 v2, v2, 0x2000

    .line 1051
    .line 1052
    if-eqz v2, :cond_4d

    .line 1053
    .line 1054
    const/16 v2, 0x54

    .line 1055
    .line 1056
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 1057
    .line 1058
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 1059
    .line 1060
    .line 1061
    :cond_4d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1062
    .line 1063
    and-int/lit16 v2, v2, 0x4000

    .line 1064
    .line 1065
    if-eqz v2, :cond_4e

    .line 1066
    .line 1067
    const/16 v2, 0x55

    .line 1068
    .line 1069
    iget-wide v3, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sleepTimerTime_:D

    .line 1070
    .line 1071
    invoke-virtual {v1, v2, v3, v4}, Lcom/google/protobuf/k;->B(ID)V

    .line 1072
    .line 1073
    .line 1074
    :cond_4e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->bitField2_:I

    .line 1075
    .line 1076
    and-int/2addr v2, v9

    .line 1077
    if-eqz v2, :cond_4f

    .line 1078
    .line 1079
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->sleepTimerStopMode_:I

    .line 1080
    .line 1081
    const/16 v3, 0x56

    .line 1082
    .line 1083
    invoke-virtual {v1, v3, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 1084
    .line 1085
    .line 1086
    :cond_4f
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 1087
    .line 1088
    .line 1089
    move-result-object v0

    .line 1090
    invoke-virtual {v0, v1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 1091
    .line 1092
    .line 1093
    return-void
.end method
