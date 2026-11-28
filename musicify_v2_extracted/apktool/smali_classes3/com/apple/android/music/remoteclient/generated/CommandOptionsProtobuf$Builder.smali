.class public final Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private alwaysIgnoreDuringCall_:Z

.field private alwaysIgnoreDuringSharePlay_:Z

.field private applicationUserIdentity_:Lcom/google/protobuf/h;

.field private assistantCommandSendTimestamp_:D

.field private assistantTTSEndTimestamp_:D

.field private associatedParticipantIdentifier_:Ljava/lang/Object;

.field private beginSeek_:Z

.field private bitField0_:I

.field private bitField1_:I

.field private bitField2_:I

.field private commandID_:Ljava/lang/Object;

.field private commandSequenceUUID_:Ljava/lang/Object;

.field private commandTimeout_:D

.field private contentItemID_:Ljava/lang/Object;

.field private contextID_:Ljava/lang/Object;

.field private desiredSessionID_:Ljava/lang/Object;

.field private destinationAppDisplayID_:Ljava/lang/Object;

.field private destinationDeviceUIDs_:Lcom/google/protobuf/h;

.field private endSeek_:Z

.field private eventNoticeIdentifier_:Ljava/lang/Object;

.field private eventNoticeType_:Ljava/lang/Object;

.field private externalPlayerCommand_:Z

.field private homeKitUserIdentifier_:Ljava/lang/Object;

.field private insertAfterContentItemID_:Ljava/lang/Object;

.field private insertBeforeContentItemID_:Ljava/lang/Object;

.field private languageOption_:Lcom/google/protobuf/h;

.field private mediaType_:Ljava/lang/Object;

.field private negative_:Z

.field private nowPlayingContentItemID_:Ljava/lang/Object;

.field private originatedFromRemoteDevice_:Z

.field private originatingDeviceUID_:Ljava/lang/Object;

.field private playbackAuthorizationToken_:Ljava/lang/Object;

.field private playbackPosition_:D

.field private playbackQueueContext_:Lcom/google/protobuf/h;

.field private playbackQueueDestinationOffset_:I

.field private playbackQueueInsertionPosition_:I

.field private playbackQueueOffset_:I

.field private playbackRate_:F

.field private playbackSessionFilePath_:Ljava/lang/Object;

.field private playbackSessionIdentifier_:Ljava/lang/Object;

.field private playbackSessionMetadata_:Lcom/google/protobuf/h;

.field private playbackSessionPriority_:I

.field private playbackSessionRevision_:Ljava/lang/Object;

.field private playbackSessionType_:Ljava/lang/Object;

.field private playbackSession_:Lcom/google/protobuf/h;

.field private prepareForSetQueueIsProactive_:Z

.field private prepareForSetQueueProactiveReasonType_:I

.field private prepareForSetQueueProactiveReason_:Ljava/lang/Object;

.field private preservesQueueEndAction_:Z

.field private preservesRepeatMode_:Z

.field private preservesShuffleMode_:Z

.field private queueEndAction_:I

.field private radioStationHash_:Ljava/lang/Object;

.field private radioStationID_:J

.field private rating_:F

.field private remoteControlInterface_:Ljava/lang/Object;

.field private repeatMode_:I

.field private replaceIntent_:I

.field private requestDefermentToPlaybackQueuePosition_:Z

.field private sendOptions_:I

.field private senderID_:Ljava/lang/Object;

.field private sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

.field private shouldBeginRadioPlayback_:Z

.field private shouldOverrideManuallyCuratedQueue_:Z

.field private shuffleMode_:I

.field private siriSearchDataSetIdentifier_:Ljava/lang/Object;

.field private siriTurnIdentifier_:Ljava/lang/Object;

.field private skipInterval_:F

.field private sleepTimerStopMode_:I

.field private sleepTimerTime_:D

.field private sourceID_:Ljava/lang/Object;

.field private stationURL_:Ljava/lang/Object;

.field private systemAppPlaybackQueueBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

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
.method private constructor <init>()V
    .locals 3

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sourceID_:Ljava/lang/Object;

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mediaType_:Ljava/lang/Object;

    const/4 v1, 0x0

    .line 6
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->repeatMode_:I

    .line 7
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shuffleMode_:I

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contextID_:Ljava/lang/Object;

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 10
    sget-object v2, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueData_:Lcom/google/protobuf/h;

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 12
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sendOptions_:I

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->stationURL_:Ljava/lang/Object;

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contentItemID_:Ljava/lang/Object;

    .line 15
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->languageOption_:Lcom/google/protobuf/h;

    .line 16
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueContext_:Lcom/google/protobuf/h;

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 19
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->replaceIntent_:I

    .line 20
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandID_:Ljava/lang/Object;

    .line 21
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->senderID_:Ljava/lang/Object;

    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->remoteControlInterface_:Ljava/lang/Object;

    .line 23
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSession_:Lcom/google/protobuf/h;

    .line 24
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->userIdentityData_:Lcom/google/protobuf/h;

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 26
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->queueEndAction_:I

    .line 27
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 29
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionPriority_:I

    .line 30
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionRevision_:Ljava/lang/Object;

    .line 32
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionMetadata_:Lcom/google/protobuf/h;

    .line 33
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionType_:Ljava/lang/Object;

    .line 34
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 35
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeType_:Ljava/lang/Object;

    .line 36
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 37
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 38
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatingDeviceUID_:Ljava/lang/Object;

    .line 39
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationDeviceUIDs_:Lcom/google/protobuf/h;

    .line 40
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->desiredSessionID_:Ljava/lang/Object;

    .line 41
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandSequenceUUID_:Ljava/lang/Object;

    .line 42
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 43
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 44
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 45
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReasonType_:I

    .line 46
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->applicationUserIdentity_:Lcom/google/protobuf/h;

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 48
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sleepTimerStopMode_:I

    .line 49
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 2

    .line 50
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 51
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sourceID_:Ljava/lang/Object;

    .line 52
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mediaType_:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 53
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->repeatMode_:I

    .line 54
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shuffleMode_:I

    .line 55
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contextID_:Ljava/lang/Object;

    .line 56
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 57
    sget-object v1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueData_:Lcom/google/protobuf/h;

    .line 58
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 59
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sendOptions_:I

    .line 60
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->stationURL_:Ljava/lang/Object;

    .line 61
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contentItemID_:Ljava/lang/Object;

    .line 62
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->languageOption_:Lcom/google/protobuf/h;

    .line 63
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueContext_:Lcom/google/protobuf/h;

    .line 64
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 65
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 66
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->replaceIntent_:I

    .line 67
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandID_:Ljava/lang/Object;

    .line 68
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->senderID_:Ljava/lang/Object;

    .line 69
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->remoteControlInterface_:Ljava/lang/Object;

    .line 70
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSession_:Lcom/google/protobuf/h;

    .line 71
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->userIdentityData_:Lcom/google/protobuf/h;

    .line 72
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 73
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->queueEndAction_:I

    .line 74
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 75
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 76
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionPriority_:I

    .line 77
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 78
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionRevision_:Ljava/lang/Object;

    .line 79
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionMetadata_:Lcom/google/protobuf/h;

    .line 80
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionType_:Ljava/lang/Object;

    .line 81
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 82
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeType_:Ljava/lang/Object;

    .line 83
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 84
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 85
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatingDeviceUID_:Ljava/lang/Object;

    .line 86
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationDeviceUIDs_:Lcom/google/protobuf/h;

    .line 87
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->desiredSessionID_:Ljava/lang/Object;

    .line 88
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandSequenceUUID_:Ljava/lang/Object;

    .line 89
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 90
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 91
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 92
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReasonType_:I

    .line 93
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->applicationUserIdentity_:Lcom/google/protobuf/h;

    .line 94
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 95
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sleepTimerStopMode_:I

    .line 96
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sourceID_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->Y0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mediaType_:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->g0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->externalPlayerCommand_:Z

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->b0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

    .line 33
    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x4

    .line 36
    .line 37
    :cond_2
    and-int/lit8 v2, v0, 0x8

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->skipInterval_:F

    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->V0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;F)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x8

    .line 47
    .line 48
    :cond_3
    and-int/lit8 v2, v0, 0x10

    .line 49
    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackRate_:F

    .line 53
    .line 54
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->r0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;F)V

    .line 55
    .line 56
    .line 57
    or-int/lit8 v1, v1, 0x10

    .line 58
    .line 59
    :cond_4
    and-int/lit8 v2, v0, 0x20

    .line 60
    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->rating_:F

    .line 64
    .line 65
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->I0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;F)V

    .line 66
    .line 67
    .line 68
    or-int/lit8 v1, v1, 0x20

    .line 69
    .line 70
    :cond_5
    and-int/lit8 v2, v0, 0x40

    .line 71
    .line 72
    if-eqz v2, :cond_6

    .line 73
    .line 74
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->negative_:Z

    .line 75
    .line 76
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->h0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

    .line 77
    .line 78
    .line 79
    or-int/lit8 v1, v1, 0x40

    .line 80
    .line 81
    :cond_6
    and-int/lit16 v2, v0, 0x80

    .line 82
    .line 83
    if-eqz v2, :cond_7

    .line 84
    .line 85
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackPosition_:D

    .line 86
    .line 87
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->m0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;D)V

    .line 88
    .line 89
    .line 90
    or-int/lit16 v1, v1, 0x80

    .line 91
    .line 92
    :cond_7
    and-int/lit16 v2, v0, 0x100

    .line 93
    .line 94
    if-eqz v2, :cond_8

    .line 95
    .line 96
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->repeatMode_:I

    .line 97
    .line 98
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->K0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V

    .line 99
    .line 100
    .line 101
    or-int/lit16 v1, v1, 0x100

    .line 102
    .line 103
    :cond_8
    and-int/lit16 v2, v0, 0x200

    .line 104
    .line 105
    if-eqz v2, :cond_9

    .line 106
    .line 107
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shuffleMode_:I

    .line 108
    .line 109
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->S0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V

    .line 110
    .line 111
    .line 112
    or-int/lit16 v1, v1, 0x200

    .line 113
    .line 114
    :cond_9
    and-int/lit16 v2, v0, 0x400

    .line 115
    .line 116
    if-eqz v2, :cond_a

    .line 117
    .line 118
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contextID_:Ljava/lang/Object;

    .line 119
    .line 120
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->U(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    or-int/lit16 v1, v1, 0x400

    .line 124
    .line 125
    :cond_a
    and-int/lit16 v2, v0, 0x800

    .line 126
    .line 127
    if-eqz v2, :cond_b

    .line 128
    .line 129
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->trackID_:J

    .line 130
    .line 131
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->c1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;J)V

    .line 132
    .line 133
    .line 134
    or-int/lit16 v1, v1, 0x800

    .line 135
    .line 136
    :cond_b
    and-int/lit16 v2, v0, 0x1000

    .line 137
    .line 138
    if-eqz v2, :cond_c

    .line 139
    .line 140
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationID_:J

    .line 141
    .line 142
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->H0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;J)V

    .line 143
    .line 144
    .line 145
    or-int/lit16 v1, v1, 0x1000

    .line 146
    .line 147
    :cond_c
    and-int/lit16 v2, v0, 0x2000

    .line 148
    .line 149
    if-eqz v2, :cond_d

    .line 150
    .line 151
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 152
    .line 153
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->G0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    or-int/lit16 v1, v1, 0x2000

    .line 157
    .line 158
    :cond_d
    and-int/lit16 v2, v0, 0x4000

    .line 159
    .line 160
    if-eqz v2, :cond_e

    .line 161
    .line 162
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueData_:Lcom/google/protobuf/h;

    .line 163
    .line 164
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->a1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/google/protobuf/h;)V

    .line 165
    .line 166
    .line 167
    or-int/lit16 v1, v1, 0x4000

    .line 168
    .line 169
    :cond_e
    const v2, 0x8000

    .line 170
    .line 171
    .line 172
    and-int v3, v0, v2

    .line 173
    .line 174
    if-eqz v3, :cond_f

    .line 175
    .line 176
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 177
    .line 178
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->W(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    or-int/2addr v1, v2

    .line 182
    :cond_f
    const/high16 v2, 0x10000

    .line 183
    .line 184
    and-int v3, v0, v2

    .line 185
    .line 186
    if-eqz v3, :cond_10

    .line 187
    .line 188
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sendOptions_:I

    .line 189
    .line 190
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->N0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V

    .line 191
    .line 192
    .line 193
    or-int/2addr v1, v2

    .line 194
    :cond_10
    const/high16 v2, 0x20000

    .line 195
    .line 196
    and-int v3, v0, v2

    .line 197
    .line 198
    if-eqz v3, :cond_11

    .line 199
    .line 200
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->requestDefermentToPlaybackQueuePosition_:Z

    .line 201
    .line 202
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->M0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

    .line 203
    .line 204
    .line 205
    or-int/2addr v1, v2

    .line 206
    :cond_11
    const/high16 v2, 0x40000

    .line 207
    .line 208
    and-int v3, v0, v2

    .line 209
    .line 210
    if-eqz v3, :cond_12

    .line 211
    .line 212
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shouldOverrideManuallyCuratedQueue_:Z

    .line 213
    .line 214
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->R0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

    .line 215
    .line 216
    .line 217
    or-int/2addr v1, v2

    .line 218
    :cond_12
    const/high16 v2, 0x80000

    .line 219
    .line 220
    and-int v3, v0, v2

    .line 221
    .line 222
    if-eqz v3, :cond_13

    .line 223
    .line 224
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->stationURL_:Ljava/lang/Object;

    .line 225
    .line 226
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->Z0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    or-int/2addr v1, v2

    .line 230
    :cond_13
    const/high16 v2, 0x100000

    .line 231
    .line 232
    and-int v3, v0, v2

    .line 233
    .line 234
    if-eqz v3, :cond_14

    .line 235
    .line 236
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shouldBeginRadioPlayback_:Z

    .line 237
    .line 238
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->Q0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

    .line 239
    .line 240
    .line 241
    or-int/2addr v1, v2

    .line 242
    :cond_14
    const/high16 v2, 0x200000

    .line 243
    .line 244
    and-int v3, v0, v2

    .line 245
    .line 246
    if-eqz v3, :cond_15

    .line 247
    .line 248
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueInsertionPosition_:I

    .line 249
    .line 250
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->p0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V

    .line 251
    .line 252
    .line 253
    or-int/2addr v1, v2

    .line 254
    :cond_15
    const/high16 v2, 0x400000

    .line 255
    .line 256
    and-int v3, v0, v2

    .line 257
    .line 258
    if-eqz v3, :cond_16

    .line 259
    .line 260
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contentItemID_:Ljava/lang/Object;

    .line 261
    .line 262
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->T(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 263
    .line 264
    .line 265
    or-int/2addr v1, v2

    .line 266
    :cond_16
    const/high16 v2, 0x800000

    .line 267
    .line 268
    and-int v3, v0, v2

    .line 269
    .line 270
    if-eqz v3, :cond_17

    .line 271
    .line 272
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueOffset_:I

    .line 273
    .line 274
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->q0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V

    .line 275
    .line 276
    .line 277
    or-int/2addr v1, v2

    .line 278
    :cond_17
    const/high16 v2, 0x1000000

    .line 279
    .line 280
    and-int v3, v0, v2

    .line 281
    .line 282
    if-eqz v3, :cond_18

    .line 283
    .line 284
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueDestinationOffset_:I

    .line 285
    .line 286
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->o0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V

    .line 287
    .line 288
    .line 289
    or-int/2addr v1, v2

    .line 290
    :cond_18
    const/high16 v2, 0x2000000

    .line 291
    .line 292
    and-int v3, v0, v2

    .line 293
    .line 294
    if-eqz v3, :cond_19

    .line 295
    .line 296
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->languageOption_:Lcom/google/protobuf/h;

    .line 297
    .line 298
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->f0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/google/protobuf/h;)V

    .line 299
    .line 300
    .line 301
    or-int/2addr v1, v2

    .line 302
    :cond_19
    const/high16 v2, 0x4000000

    .line 303
    .line 304
    and-int v3, v0, v2

    .line 305
    .line 306
    if-eqz v3, :cond_1a

    .line 307
    .line 308
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueContext_:Lcom/google/protobuf/h;

    .line 309
    .line 310
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->n0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/google/protobuf/h;)V

    .line 311
    .line 312
    .line 313
    or-int/2addr v1, v2

    .line 314
    :cond_1a
    const/high16 v2, 0x8000000

    .line 315
    .line 316
    and-int v3, v0, v2

    .line 317
    .line 318
    if-eqz v3, :cond_1b

    .line 319
    .line 320
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 321
    .line 322
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->d0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    or-int/2addr v1, v2

    .line 326
    :cond_1b
    const/high16 v2, 0x10000000

    .line 327
    .line 328
    and-int v3, v0, v2

    .line 329
    .line 330
    if-eqz v3, :cond_1c

    .line 331
    .line 332
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 333
    .line 334
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->i0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 335
    .line 336
    .line 337
    or-int/2addr v1, v2

    .line 338
    :cond_1c
    const/high16 v2, 0x20000000

    .line 339
    .line 340
    and-int/2addr v2, v0

    .line 341
    if-eqz v2, :cond_1d

    .line 342
    .line 343
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->replaceIntent_:I

    .line 344
    .line 345
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->L0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V

    .line 346
    .line 347
    .line 348
    const/high16 v2, 0x20000000

    .line 349
    .line 350
    or-int/2addr v1, v2

    .line 351
    :cond_1d
    const/high16 v2, 0x40000000    # 2.0f

    .line 352
    .line 353
    and-int/2addr v2, v0

    .line 354
    if-eqz v2, :cond_1e

    .line 355
    .line 356
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandID_:Ljava/lang/Object;

    .line 357
    .line 358
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->Q(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 359
    .line 360
    .line 361
    const/high16 v2, 0x40000000    # 2.0f

    .line 362
    .line 363
    or-int/2addr v1, v2

    .line 364
    :cond_1e
    const/high16 v2, -0x80000000

    .line 365
    .line 366
    and-int/2addr v0, v2

    .line 367
    if-eqz v0, :cond_1f

    .line 368
    .line 369
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->senderID_:Ljava/lang/Object;

    .line 370
    .line 371
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->O0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 372
    .line 373
    .line 374
    const/high16 p0, -0x80000000

    .line 375
    .line 376
    or-int/2addr v1, p0

    .line 377
    :cond_1f
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)I

    .line 378
    .line 379
    .line 380
    move-result p0

    .line 381
    or-int/2addr p0, v1

    .line 382
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->N(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V

    .line 383
    .line 384
    .line 385
    return-void
.end method

.method private buildPartial1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->remoteControlInterface_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->J0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->beginSeek_:Z

    .line 20
    .line 21
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->M(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->endSeek_:Z

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->Y(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

    .line 33
    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x4

    .line 36
    .line 37
    :cond_2
    and-int/lit8 v2, v0, 0x8

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSession_:Lcom/google/protobuf/h;

    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->y0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/google/protobuf/h;)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x8

    .line 47
    .line 48
    :cond_3
    and-int/lit8 v2, v0, 0x10

    .line 49
    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->userIdentityData_:Lcom/google/protobuf/h;

    .line 53
    .line 54
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->e1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/google/protobuf/h;)V

    .line 55
    .line 56
    .line 57
    or-int/lit8 v1, v1, 0x10

    .line 58
    .line 59
    :cond_4
    and-int/lit8 v2, v0, 0x20

    .line 60
    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 64
    .line 65
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->e0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    or-int/lit8 v1, v1, 0x20

    .line 69
    .line 70
    :cond_5
    and-int/lit8 v2, v0, 0x40

    .line 71
    .line 72
    if-eqz v2, :cond_6

    .line 73
    .line 74
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->queueEndAction_:I

    .line 75
    .line 76
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->F0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V

    .line 77
    .line 78
    .line 79
    or-int/lit8 v1, v1, 0x40

    .line 80
    .line 81
    :cond_6
    and-int/lit16 v2, v0, 0x80

    .line 82
    .line 83
    if-eqz v2, :cond_7

    .line 84
    .line 85
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesRepeatMode_:Z

    .line 86
    .line 87
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->D0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

    .line 88
    .line 89
    .line 90
    or-int/lit16 v1, v1, 0x80

    .line 91
    .line 92
    :cond_7
    and-int/lit16 v2, v0, 0x100

    .line 93
    .line 94
    if-eqz v2, :cond_8

    .line 95
    .line 96
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesShuffleMode_:Z

    .line 97
    .line 98
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->E0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

    .line 99
    .line 100
    .line 101
    or-int/lit16 v1, v1, 0x100

    .line 102
    .line 103
    :cond_8
    and-int/lit16 v2, v0, 0x200

    .line 104
    .line 105
    if-eqz v2, :cond_9

    .line 106
    .line 107
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesQueueEndAction_:Z

    .line 108
    .line 109
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->C0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

    .line 110
    .line 111
    .line 112
    or-int/lit16 v1, v1, 0x200

    .line 113
    .line 114
    :cond_9
    and-int/lit16 v2, v0, 0x400

    .line 115
    .line 116
    if-eqz v2, :cond_a

    .line 117
    .line 118
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 119
    .line 120
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->c0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    or-int/lit16 v1, v1, 0x400

    .line 124
    .line 125
    :cond_a
    and-int/lit16 v2, v0, 0x800

    .line 126
    .line 127
    if-eqz v2, :cond_b

    .line 128
    .line 129
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->verifySupportedCommands_:Z

    .line 130
    .line 131
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->f1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

    .line 132
    .line 133
    .line 134
    or-int/lit16 v1, v1, 0x800

    .line 135
    .line 136
    :cond_b
    and-int/lit16 v2, v0, 0x1000

    .line 137
    .line 138
    if-eqz v2, :cond_c

    .line 139
    .line 140
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 141
    .line 142
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->t0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    or-int/lit16 v1, v1, 0x1000

    .line 146
    .line 147
    :cond_c
    and-int/lit16 v2, v0, 0x2000

    .line 148
    .line 149
    if-eqz v2, :cond_d

    .line 150
    .line 151
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionPriority_:I

    .line 152
    .line 153
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->v0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V

    .line 154
    .line 155
    .line 156
    or-int/lit16 v1, v1, 0x2000

    .line 157
    .line 158
    :cond_d
    and-int/lit16 v2, v0, 0x4000

    .line 159
    .line 160
    if-eqz v2, :cond_e

    .line 161
    .line 162
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 163
    .line 164
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->s0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    or-int/lit16 v1, v1, 0x4000

    .line 168
    .line 169
    :cond_e
    const v2, 0x8000

    .line 170
    .line 171
    .line 172
    and-int v3, v0, v2

    .line 173
    .line 174
    if-eqz v3, :cond_f

    .line 175
    .line 176
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionRevision_:Ljava/lang/Object;

    .line 177
    .line 178
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->w0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    or-int/2addr v1, v2

    .line 182
    :cond_f
    const/high16 v2, 0x10000

    .line 183
    .line 184
    and-int v3, v0, v2

    .line 185
    .line 186
    if-eqz v3, :cond_10

    .line 187
    .line 188
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionMetadata_:Lcom/google/protobuf/h;

    .line 189
    .line 190
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->u0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/google/protobuf/h;)V

    .line 191
    .line 192
    .line 193
    or-int/2addr v1, v2

    .line 194
    :cond_10
    const/high16 v2, 0x20000

    .line 195
    .line 196
    and-int v3, v0, v2

    .line 197
    .line 198
    if-eqz v3, :cond_11

    .line 199
    .line 200
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionType_:Ljava/lang/Object;

    .line 201
    .line 202
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->x0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    or-int/2addr v1, v2

    .line 206
    :cond_11
    const/high16 v2, 0x40000

    .line 207
    .line 208
    and-int v3, v0, v2

    .line 209
    .line 210
    if-eqz v3, :cond_12

    .line 211
    .line 212
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->trueCompletion_:Z

    .line 213
    .line 214
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->d1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

    .line 215
    .line 216
    .line 217
    or-int/2addr v1, v2

    .line 218
    :cond_12
    const/high16 v2, 0x80000

    .line 219
    .line 220
    and-int v3, v0, v2

    .line 221
    .line 222
    if-eqz v3, :cond_13

    .line 223
    .line 224
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 225
    .line 226
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->l0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    or-int/2addr v1, v2

    .line 230
    :cond_13
    const/high16 v2, 0x100000

    .line 231
    .line 232
    and-int v3, v0, v2

    .line 233
    .line 234
    if-eqz v3, :cond_14

    .line 235
    .line 236
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeType_:Ljava/lang/Object;

    .line 237
    .line 238
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->a0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    or-int/2addr v1, v2

    .line 242
    :cond_14
    const/high16 v2, 0x200000

    .line 243
    .line 244
    and-int v3, v0, v2

    .line 245
    .line 246
    if-eqz v3, :cond_15

    .line 247
    .line 248
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 249
    .line 250
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->Z(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    or-int/2addr v1, v2

    .line 254
    :cond_15
    const/high16 v2, 0x400000

    .line 255
    .line 256
    and-int v3, v0, v2

    .line 257
    .line 258
    if-eqz v3, :cond_16

    .line 259
    .line 260
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 261
    .line 262
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->P0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 263
    .line 264
    .line 265
    or-int/2addr v1, v2

    .line 266
    :cond_16
    const/high16 v2, 0x800000

    .line 267
    .line 268
    and-int v3, v0, v2

    .line 269
    .line 270
    if-eqz v3, :cond_17

    .line 271
    .line 272
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandTimeout_:D

    .line 273
    .line 274
    invoke-static {p1, v3, v4}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->S(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;D)V

    .line 275
    .line 276
    .line 277
    or-int/2addr v1, v2

    .line 278
    :cond_17
    const/high16 v2, 0x1000000

    .line 279
    .line 280
    and-int v3, v0, v2

    .line 281
    .line 282
    if-eqz v3, :cond_18

    .line 283
    .line 284
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->assistantTTSEndTimestamp_:D

    .line 285
    .line 286
    invoke-static {p1, v3, v4}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->K(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;D)V

    .line 287
    .line 288
    .line 289
    or-int/2addr v1, v2

    .line 290
    :cond_18
    const/high16 v2, 0x2000000

    .line 291
    .line 292
    and-int v3, v0, v2

    .line 293
    .line 294
    if-eqz v3, :cond_19

    .line 295
    .line 296
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->assistantCommandSendTimestamp_:D

    .line 297
    .line 298
    invoke-static {p1, v3, v4}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->J(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;D)V

    .line 299
    .line 300
    .line 301
    or-int/2addr v1, v2

    .line 302
    :cond_19
    const/high16 v2, 0x4000000

    .line 303
    .line 304
    and-int v3, v0, v2

    .line 305
    .line 306
    if-eqz v3, :cond_1a

    .line 307
    .line 308
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatingDeviceUID_:Ljava/lang/Object;

    .line 309
    .line 310
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->k0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    or-int/2addr v1, v2

    .line 314
    :cond_1a
    const/high16 v2, 0x8000000

    .line 315
    .line 316
    and-int v3, v0, v2

    .line 317
    .line 318
    if-eqz v3, :cond_1b

    .line 319
    .line 320
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationDeviceUIDs_:Lcom/google/protobuf/h;

    .line 321
    .line 322
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->X(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/google/protobuf/h;)V

    .line 323
    .line 324
    .line 325
    or-int/2addr v1, v2

    .line 326
    :cond_1b
    const/high16 v2, 0x10000000

    .line 327
    .line 328
    and-int v3, v0, v2

    .line 329
    .line 330
    if-eqz v3, :cond_1c

    .line 331
    .line 332
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->desiredSessionID_:Ljava/lang/Object;

    .line 333
    .line 334
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->V(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 335
    .line 336
    .line 337
    or-int/2addr v1, v2

    .line 338
    :cond_1c
    const/high16 v2, 0x20000000

    .line 339
    .line 340
    and-int/2addr v2, v0

    .line 341
    if-eqz v2, :cond_1d

    .line 342
    .line 343
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->alwaysIgnoreDuringCall_:Z

    .line 344
    .line 345
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->G(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

    .line 346
    .line 347
    .line 348
    const/high16 v2, 0x20000000

    .line 349
    .line 350
    or-int/2addr v1, v2

    .line 351
    :cond_1d
    const/high16 v2, 0x40000000    # 2.0f

    .line 352
    .line 353
    and-int/2addr v2, v0

    .line 354
    if-eqz v2, :cond_1e

    .line 355
    .line 356
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->alwaysIgnoreDuringSharePlay_:Z

    .line 357
    .line 358
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->H(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

    .line 359
    .line 360
    .line 361
    const/high16 v2, 0x40000000    # 2.0f

    .line 362
    .line 363
    or-int/2addr v1, v2

    .line 364
    :cond_1e
    const/high16 v2, -0x80000000

    .line 365
    .line 366
    and-int/2addr v0, v2

    .line 367
    if-eqz v0, :cond_1f

    .line 368
    .line 369
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandSequenceUUID_:Ljava/lang/Object;

    .line 370
    .line 371
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->R(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 372
    .line 373
    .line 374
    const/high16 p0, -0x80000000

    .line 375
    .line 376
    or-int/2addr v1, p0

    .line 377
    :cond_1f
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)I

    .line 378
    .line 379
    .line 380
    move-result p0

    .line 381
    or-int/2addr p0, v1

    .line 382
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->O(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V

    .line 383
    .line 384
    .line 385
    return-void
.end method

.method private buildPartial2(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatedFromRemoteDevice_:Z

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->j0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->U0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->T0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x4

    .line 36
    .line 37
    :cond_2
    and-int/lit8 v2, v0, 0x8

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueIsProactive_:Z

    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->z0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x8

    .line 47
    .line 48
    :cond_3
    and-int/lit8 v2, v0, 0x10

    .line 49
    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 53
    .line 54
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->B0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    or-int/lit8 v1, v1, 0x10

    .line 58
    .line 59
    :cond_4
    and-int/lit8 v2, v0, 0x20

    .line 60
    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReasonType_:I

    .line 64
    .line 65
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->A0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V

    .line 66
    .line 67
    .line 68
    or-int/lit8 v1, v1, 0x20

    .line 69
    .line 70
    :cond_5
    and-int/lit8 v2, v0, 0x40

    .line 71
    .line 72
    if-eqz v2, :cond_6

    .line 73
    .line 74
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->applicationUserIdentity_:Lcom/google/protobuf/h;

    .line 75
    .line 76
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->I(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/google/protobuf/h;)V

    .line 77
    .line 78
    .line 79
    or-int/lit8 v1, v1, 0x40

    .line 80
    .line 81
    :cond_6
    and-int/lit16 v2, v0, 0x80

    .line 82
    .line 83
    if-eqz v2, :cond_8

    .line 84
    .line 85
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueBuilder_:Lcom/google/protobuf/C0;

    .line 86
    .line 87
    if-nez v2, :cond_7

    .line 88
    .line 89
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueue_:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_7
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 97
    .line 98
    :goto_1
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->b1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;)V

    .line 99
    .line 100
    .line 101
    or-int/lit16 v1, v1, 0x80

    .line 102
    .line 103
    :cond_8
    and-int/lit16 v2, v0, 0x100

    .line 104
    .line 105
    if-eqz v2, :cond_9

    .line 106
    .line 107
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlActive_:Z

    .line 108
    .line 109
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->g1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

    .line 110
    .line 111
    .line 112
    or-int/lit16 v1, v1, 0x100

    .line 113
    .line 114
    :cond_9
    and-int/lit16 v2, v0, 0x200

    .line 115
    .line 116
    if-eqz v2, :cond_a

    .line 117
    .line 118
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlLevel_:F

    .line 119
    .line 120
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->i1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;F)V

    .line 121
    .line 122
    .line 123
    or-int/lit16 v1, v1, 0x200

    .line 124
    .line 125
    :cond_a
    and-int/lit16 v2, v0, 0x400

    .line 126
    .line 127
    if-eqz v2, :cond_b

    .line 128
    .line 129
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlMinLevel_:F

    .line 130
    .line 131
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->k1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;F)V

    .line 132
    .line 133
    .line 134
    or-int/lit16 v1, v1, 0x400

    .line 135
    .line 136
    :cond_b
    and-int/lit16 v2, v0, 0x800

    .line 137
    .line 138
    if-eqz v2, :cond_c

    .line 139
    .line 140
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlMaxLevel_:F

    .line 141
    .line 142
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->j1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;F)V

    .line 143
    .line 144
    .line 145
    or-int/lit16 v1, v1, 0x800

    .line 146
    .line 147
    :cond_c
    and-int/lit16 v2, v0, 0x1000

    .line 148
    .line 149
    if-eqz v2, :cond_d

    .line 150
    .line 151
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlContinuous_:Z

    .line 152
    .line 153
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->h1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Z)V

    .line 154
    .line 155
    .line 156
    or-int/lit16 v1, v1, 0x1000

    .line 157
    .line 158
    :cond_d
    and-int/lit16 v2, v0, 0x2000

    .line 159
    .line 160
    if-eqz v2, :cond_e

    .line 161
    .line 162
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 163
    .line 164
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->L(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    or-int/lit16 v1, v1, 0x2000

    .line 168
    .line 169
    :cond_e
    and-int/lit16 v2, v0, 0x4000

    .line 170
    .line 171
    if-eqz v2, :cond_f

    .line 172
    .line 173
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sleepTimerTime_:D

    .line 174
    .line 175
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->X0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;D)V

    .line 176
    .line 177
    .line 178
    or-int/lit16 v1, v1, 0x4000

    .line 179
    .line 180
    :cond_f
    const v2, 0x8000

    .line 181
    .line 182
    .line 183
    and-int/2addr v0, v2

    .line 184
    if-eqz v0, :cond_10

    .line 185
    .line 186
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sleepTimerStopMode_:I

    .line 187
    .line 188
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->W0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V

    .line 189
    .line 190
    .line 191
    or-int/2addr v1, v2

    .line 192
    :cond_10
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)I

    .line 193
    .line 194
    .line 195
    move-result p0

    .line 196
    or-int/2addr p0, v1

    .line 197
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->P(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;I)V

    .line 198
    .line 199
    .line 200
    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRCommandOptionsProto;->internal_static_CommandOptionsProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method private getSystemAppPlaybackQueueFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->getSystemAppPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueue_:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private maybeForceBuilderInitialization()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->access$000()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->getSystemAppPlaybackQueueFieldBuilder()Lcom/google/protobuf/C0;

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method


# virtual methods
.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;)V

    .line 4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V

    .line 5
    :cond_0
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    if-eqz v1, :cond_1

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->buildPartial1(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V

    .line 6
    :cond_1
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    if-eqz v1, :cond_2

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->buildPartial2(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V

    .line 7
    :cond_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 7

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 9
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sourceID_:Ljava/lang/Object;

    .line 10
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mediaType_:Ljava/lang/Object;

    .line 11
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->externalPlayerCommand_:Z

    const/4 v2, 0x0

    .line 12
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->skipInterval_:F

    .line 13
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackRate_:F

    .line 14
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->rating_:F

    .line 15
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->negative_:Z

    const-wide/16 v3, 0x0

    .line 16
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackPosition_:D

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->repeatMode_:I

    .line 18
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shuffleMode_:I

    .line 19
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contextID_:Ljava/lang/Object;

    const-wide/16 v5, 0x0

    .line 20
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->trackID_:J

    .line 21
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationID_:J

    .line 22
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 23
    sget-object v5, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueData_:Lcom/google/protobuf/h;

    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 25
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sendOptions_:I

    .line 26
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->requestDefermentToPlaybackQueuePosition_:Z

    .line 27
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shouldOverrideManuallyCuratedQueue_:Z

    .line 28
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->stationURL_:Ljava/lang/Object;

    .line 29
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shouldBeginRadioPlayback_:Z

    .line 30
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueInsertionPosition_:I

    .line 31
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contentItemID_:Ljava/lang/Object;

    .line 32
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueOffset_:I

    .line 33
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueDestinationOffset_:I

    .line 34
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->languageOption_:Lcom/google/protobuf/h;

    .line 35
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueContext_:Lcom/google/protobuf/h;

    .line 36
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 37
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 38
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->replaceIntent_:I

    .line 39
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandID_:Ljava/lang/Object;

    .line 40
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->senderID_:Ljava/lang/Object;

    .line 41
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->remoteControlInterface_:Ljava/lang/Object;

    .line 42
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->beginSeek_:Z

    .line 43
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->endSeek_:Z

    .line 44
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSession_:Lcom/google/protobuf/h;

    .line 45
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->userIdentityData_:Lcom/google/protobuf/h;

    .line 46
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 47
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->queueEndAction_:I

    .line 48
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesRepeatMode_:Z

    .line 49
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesShuffleMode_:Z

    .line 50
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesQueueEndAction_:Z

    .line 51
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 52
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->verifySupportedCommands_:Z

    .line 53
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 54
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionPriority_:I

    .line 55
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 56
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionRevision_:Ljava/lang/Object;

    .line 57
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionMetadata_:Lcom/google/protobuf/h;

    .line 58
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionType_:Ljava/lang/Object;

    .line 59
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->trueCompletion_:Z

    .line 60
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 61
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeType_:Ljava/lang/Object;

    .line 62
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 63
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 64
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandTimeout_:D

    .line 65
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->assistantTTSEndTimestamp_:D

    .line 66
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->assistantCommandSendTimestamp_:D

    .line 67
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatingDeviceUID_:Ljava/lang/Object;

    .line 68
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationDeviceUIDs_:Lcom/google/protobuf/h;

    .line 69
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->desiredSessionID_:Ljava/lang/Object;

    .line 70
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->alwaysIgnoreDuringCall_:Z

    .line 71
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->alwaysIgnoreDuringSharePlay_:Z

    .line 72
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandSequenceUUID_:Ljava/lang/Object;

    .line 73
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatedFromRemoteDevice_:Z

    .line 74
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 75
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 76
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueIsProactive_:Z

    .line 77
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 78
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReasonType_:I

    .line 79
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->applicationUserIdentity_:Lcom/google/protobuf/h;

    const/4 v5, 0x0

    .line 80
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueue_:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 81
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueBuilder_:Lcom/google/protobuf/C0;

    if-eqz v6, :cond_0

    .line 82
    iput-object v5, v6, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 83
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueBuilder_:Lcom/google/protobuf/C0;

    .line 84
    :cond_0
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlActive_:Z

    .line 85
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlLevel_:F

    .line 86
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlMinLevel_:F

    .line 87
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlMaxLevel_:F

    .line 88
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlContinuous_:Z

    .line 89
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 90
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sleepTimerTime_:D

    .line 91
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sleepTimerStopMode_:I

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearAlwaysIgnoreDuringCall()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x20000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->alwaysIgnoreDuringCall_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearAlwaysIgnoreDuringSharePlay()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x40000001    # -1.9999999f

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->alwaysIgnoreDuringSharePlay_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearApplicationUserIdentity()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x41

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getApplicationUserIdentity()Lcom/google/protobuf/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->applicationUserIdentity_:Lcom/google/protobuf/h;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearAssistantCommandSendTimestamp()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x2000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->assistantCommandSendTimestamp_:D

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearAssistantTTSEndTimestamp()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x1000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->assistantTTSEndTimestamp_:D

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearAssociatedParticipantIdentifier()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAssociatedParticipantIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x2001

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearBeginSeek()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->beginSeek_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearCommandID()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getCommandID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x40000001    # -1.9999999f

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearCommandSequenceUUID()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getCommandSequenceUUID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandSequenceUUID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    const v1, 0x7fffffff

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearCommandTimeout()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x800001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandTimeout_:D

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearContentItemID()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getContentItemID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contentItemID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x400001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearContextID()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getContextID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contextID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x401

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearDesiredSessionID()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDesiredSessionID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->desiredSessionID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    const v1, -0x10000001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearDestinationAppDisplayID()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDestinationAppDisplayID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x8001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearDestinationDeviceUIDs()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x8000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDestinationDeviceUIDs()Lcom/google/protobuf/h;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationDeviceUIDs_:Lcom/google/protobuf/h;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearEndSeek()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->endSeek_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearEventNoticeIdentifier()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getEventNoticeIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    const v1, -0x200001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearEventNoticeType()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getEventNoticeType()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeType_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    const v1, -0x100001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearExternalPlayerCommand()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->externalPlayerCommand_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearHomeKitUserIdentifier()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getHomeKitUserIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x401

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearInsertAfterContentItemID()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getInsertAfterContentItemID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x8000001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearInsertBeforeContentItemID()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getInsertBeforeContentItemID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x21

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearLanguageOption()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x2000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getLanguageOption()Lcom/google/protobuf/h;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->languageOption_:Lcom/google/protobuf/h;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearMediaType()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getMediaType()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mediaType_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x3

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearNegative()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x41

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->negative_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearNowPlayingContentItemID()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getNowPlayingContentItemID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x10000001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearOriginatedFromRemoteDevice()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatedFromRemoteDevice_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearOriginatingDeviceUID()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getOriginatingDeviceUID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatingDeviceUID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    const v1, -0x4000001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearPlaybackAuthorizationToken()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackAuthorizationToken()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    const v1, -0x80001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearPlaybackPosition()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x81

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackPosition_:D

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearPlaybackQueueContext()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x4000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueContext()Lcom/google/protobuf/h;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueContext_:Lcom/google/protobuf/h;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearPlaybackQueueDestinationOffset()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x1000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueDestinationOffset_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearPlaybackQueueInsertionPosition()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x200001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueInsertionPosition_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearPlaybackQueueOffset()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x800001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueOffset_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearPlaybackRate()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackRate_:F

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearPlaybackSession()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSession()Lcom/google/protobuf/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSession_:Lcom/google/protobuf/h;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearPlaybackSessionFilePath()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionFilePath()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x4001

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearPlaybackSessionIdentifier()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x1001

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearPlaybackSessionMetadata()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x10001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionMetadata()Lcom/google/protobuf/h;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionMetadata_:Lcom/google/protobuf/h;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearPlaybackSessionPriority()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x2001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionPriority_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearPlaybackSessionRevision()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionRevision()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionRevision_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    const v1, -0x8001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearPlaybackSessionType()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionType()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionType_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    const v1, -0x20001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearPrepareForSetQueueIsProactive()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueIsProactive_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearPrepareForSetQueueProactiveReason()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPrepareForSetQueueProactiveReason()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x11

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearPrepareForSetQueueProactiveReasonType()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x21

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReasonType_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearPreservesQueueEndAction()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x201

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesQueueEndAction_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearPreservesRepeatMode()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x81

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesRepeatMode_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearPreservesShuffleMode()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x101

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesShuffleMode_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearQueueEndAction()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x41

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->queueEndAction_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearRadioStationHash()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRadioStationHash()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x2001

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearRadioStationID()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x1001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationID_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearRating()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x21

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->rating_:F

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearRemoteControlInterface()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRemoteControlInterface()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->remoteControlInterface_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x2

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearRepeatMode()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x101

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->repeatMode_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearReplaceIntent()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x20000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->replaceIntent_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearRequestDefermentToPlaybackQueuePosition()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x20001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->requestDefermentToPlaybackQueuePosition_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearSendOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x10001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sendOptions_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearSenderID()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSenderID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->senderID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, 0x7fffffff

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearSharedPlaybackSessionIdentifier()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSharedPlaybackSessionIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    const v1, -0x400001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearShouldBeginRadioPlayback()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x100001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shouldBeginRadioPlayback_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearShouldOverrideManuallyCuratedQueue()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x40001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shouldOverrideManuallyCuratedQueue_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearShuffleMode()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x201

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shuffleMode_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearSiriSearchDataSetIdentifier()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSiriSearchDataSetIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x5

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearSiriTurnIdentifier()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSiriTurnIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x3

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearSkipInterval()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->skipInterval_:F

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearSleepTimerStopMode()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const v1, -0x8001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sleepTimerStopMode_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearSleepTimerTime()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x4001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sleepTimerTime_:D

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearSourceID()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSourceID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sourceID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x2

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearStationURL()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getStationURL()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->stationURL_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x80001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearSystemAppPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x81

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueue_:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearSystemAppPlaybackQueueData()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x4001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSystemAppPlaybackQueueData()Lcom/google/protobuf/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueData_:Lcom/google/protobuf/h;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearTrackID()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x801

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->trackID_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearTrueCompletion()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x40001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->trueCompletion_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearUserIdentityData()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getUserIdentityData()Lcom/google/protobuf/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->userIdentityData_:Lcom/google/protobuf/h;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearVerifySupportedCommands()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x801

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->verifySupportedCommands_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearVocalsControlActive()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x101

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlActive_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearVocalsControlContinuous()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x1001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlContinuous_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearVocalsControlLevel()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x201

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlLevel_:F

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearVocalsControlMaxLevel()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x801

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlMaxLevel_:F

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearVocalsControlMinLevel()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x401

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlMinLevel_:F

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getAlwaysIgnoreDuringCall()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->alwaysIgnoreDuringCall_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getAlwaysIgnoreDuringSharePlay()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->alwaysIgnoreDuringSharePlay_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getApplicationUserIdentity()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->applicationUserIdentity_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAssistantCommandSendTimestamp()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->assistantCommandSendTimestamp_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getAssistantTTSEndTimestamp()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->assistantTTSEndTimestamp_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getAssociatedParticipantIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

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

.method public getAssociatedParticipantIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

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
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->beginSeek_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getCommandID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandID_:Ljava/lang/Object;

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

.method public getCommandIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandID_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandSequenceUUID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandSequenceUUID_:Ljava/lang/Object;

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

.method public getCommandSequenceUUIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandSequenceUUID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandSequenceUUID_:Ljava/lang/Object;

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
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandTimeout_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getContentItemID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contentItemID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contentItemID_:Ljava/lang/Object;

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

.method public getContentItemIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contentItemID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contentItemID_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contextID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contextID_:Ljava/lang/Object;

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

.method public getContextIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contextID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contextID_:Ljava/lang/Object;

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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRCommandOptionsProto;->internal_static_CommandOptionsProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDesiredSessionID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->desiredSessionID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->desiredSessionID_:Ljava/lang/Object;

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

.method public getDesiredSessionIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->desiredSessionID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->desiredSessionID_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationAppDisplayID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationAppDisplayID_:Ljava/lang/Object;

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

.method public getDestinationAppDisplayIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationAppDisplayID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationAppDisplayID_:Ljava/lang/Object;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationDeviceUIDs_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getEndSeek()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->endSeek_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getEventNoticeIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeIdentifier_:Ljava/lang/Object;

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

.method public getEventNoticeIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeIdentifier_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeType_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeType_:Ljava/lang/Object;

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

.method public getEventNoticeTypeBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeType_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeType_:Ljava/lang/Object;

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
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->externalPlayerCommand_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getHomeKitUserIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->homeKitUserIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->homeKitUserIdentifier_:Ljava/lang/Object;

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

.method public getHomeKitUserIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->homeKitUserIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->homeKitUserIdentifier_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertAfterContentItemID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertAfterContentItemID_:Ljava/lang/Object;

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

.method public getInsertAfterContentItemIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertAfterContentItemID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertAfterContentItemID_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertBeforeContentItemID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertBeforeContentItemID_:Ljava/lang/Object;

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

.method public getInsertBeforeContentItemIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertBeforeContentItemID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertBeforeContentItemID_:Ljava/lang/Object;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->languageOption_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMediaType()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mediaType_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mediaType_:Ljava/lang/Object;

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

.method public getMediaTypeBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mediaType_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mediaType_:Ljava/lang/Object;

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
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->negative_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getNowPlayingContentItemID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->nowPlayingContentItemID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->nowPlayingContentItemID_:Ljava/lang/Object;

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

.method public getNowPlayingContentItemIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->nowPlayingContentItemID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->nowPlayingContentItemID_:Ljava/lang/Object;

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
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatedFromRemoteDevice_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getOriginatingDeviceUID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatingDeviceUID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatingDeviceUID_:Ljava/lang/Object;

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

.method public getOriginatingDeviceUIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatingDeviceUID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatingDeviceUID_:Ljava/lang/Object;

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

.method public getPlaybackAuthorizationToken()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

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

.method public getPlaybackAuthorizationTokenBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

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
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackPosition_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPlaybackQueueContext()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueContext_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackQueueDestinationOffset()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueDestinationOffset_:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackQueueInsertionPosition()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueInsertionPosition_:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackQueueOffset()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueOffset_:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackRate()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackRate_:F

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackSession()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSession_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackSessionFilePath()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionFilePath_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionFilePath_:Ljava/lang/Object;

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

.method public getPlaybackSessionFilePathBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionFilePath_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionFilePath_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionMetadata_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackSessionPriority()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SessionPriority;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionPriority_:I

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionRevision_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionRevision_:Ljava/lang/Object;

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

.method public getPlaybackSessionRevisionBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionRevision_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionRevision_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionType_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionType_:Ljava/lang/Object;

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

.method public getPlaybackSessionTypeBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionType_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionType_:Ljava/lang/Object;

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
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueIsProactive_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getPrepareForSetQueueProactiveReason()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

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

.method public getPrepareForSetQueueProactiveReasonBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReasonType_:I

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
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesQueueEndAction_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getPreservesRepeatMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesRepeatMode_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getPreservesShuffleMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesShuffleMode_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getQueueEndAction()Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->queueEndAction_:I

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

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

.method public getRadioStationHashBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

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
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationID_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getRating()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->rating_:F

    .line 2
    .line 3
    return p0
.end method

.method public getRemoteControlInterface()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->remoteControlInterface_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->remoteControlInterface_:Ljava/lang/Object;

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

.method public getRemoteControlInterfaceBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->remoteControlInterface_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->remoteControlInterface_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->repeatMode_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->replaceIntent_:I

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
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->requestDefermentToPlaybackQueuePosition_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSendOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SendOptions;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sendOptions_:I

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->senderID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->senderID_:Ljava/lang/Object;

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

.method public getSenderIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->senderID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->senderID_:Ljava/lang/Object;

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

.method public getSharedPlaybackSessionIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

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

.method public getSharedPlaybackSessionIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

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
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shouldBeginRadioPlayback_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getShouldOverrideManuallyCuratedQueue()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shouldOverrideManuallyCuratedQueue_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getShuffleMode()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shuffleMode_:I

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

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

.method public getSiriSearchDataSetIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriTurnIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriTurnIdentifier_:Ljava/lang/Object;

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

.method public getSiriTurnIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriTurnIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriTurnIdentifier_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->skipInterval_:F

    .line 2
    .line 3
    return p0
.end method

.method public getSleepTimerStopMode()Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sleepTimerStopMode_:I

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
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sleepTimerTime_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSourceID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sourceID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sourceID_:Ljava/lang/Object;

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

.method public getSourceIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sourceID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sourceID_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->stationURL_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->stationURL_:Ljava/lang/Object;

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

.method public getStationURLBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->stationURL_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->stationURL_:Ljava/lang/Object;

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
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueue_:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getSystemAppPlaybackQueueBuilder()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x80

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->getSystemAppPlaybackQueueFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getSystemAppPlaybackQueueData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSystemAppPlaybackQueueOrBuilder()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueue_:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getTrackID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->trackID_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getTrueCompletion()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->trueCompletion_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getUserIdentityData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->userIdentityData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getVerifySupportedCommands()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->verifySupportedCommands_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlActive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlActive_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlContinuous()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlContinuous_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlLevel()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlLevel_:F

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlMaxLevel()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlMaxLevel_:F

    .line 2
    .line 3
    return p0
.end method

.method public getVocalsControlMinLevel()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlMinLevel_:F

    .line 2
    .line 3
    return p0
.end method

.method public hasAlwaysIgnoreDuringCall()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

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
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->hasSystemAppPlaybackQueue()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->getSystemAppPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;->isInitialized()Z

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

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 6

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSourceID()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->E(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sourceID_:Ljava/lang/Object;

    .line 13
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasMediaType()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 16
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->p(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mediaType_:Ljava/lang/Object;

    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 18
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasExternalPlayerCommand()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getExternalPlayerCommand()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setExternalPlayerCommand(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 21
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSkipInterval()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSkipInterval()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setSkipInterval(F)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 23
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackRate()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackRate()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setPlaybackRate(F)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 25
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRating()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRating()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setRating(F)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 27
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasNegative()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getNegative()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setNegative(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 29
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackPosition()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackPosition()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setPlaybackPosition(D)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 31
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRepeatMode()Z

    move-result v0

    if-eqz v0, :cond_9

    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRepeatMode()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setRepeatMode(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 33
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasShuffleMode()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getShuffleMode()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setShuffleMode(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 35
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasContextID()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 36
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contextID_:Ljava/lang/Object;

    .line 37
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x400

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 38
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 39
    :cond_b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasTrackID()Z

    move-result v0

    if-eqz v0, :cond_c

    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getTrackID()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setTrackID(J)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 41
    :cond_c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRadioStationID()Z

    move-result v0

    if-eqz v0, :cond_d

    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRadioStationID()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setRadioStationID(J)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 43
    :cond_d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRadioStationHash()Z

    move-result v0

    if-eqz v0, :cond_e

    .line 44
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->y(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 45
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x2000

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 46
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 47
    :cond_e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSystemAppPlaybackQueueData()Z

    move-result v0

    if-eqz v0, :cond_f

    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSystemAppPlaybackQueueData()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setSystemAppPlaybackQueueData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 49
    :cond_f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasDestinationAppDisplayID()Z

    move-result v0

    const v1, 0x8000

    if-eqz v0, :cond_10

    .line 50
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 51
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 52
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 53
    :cond_10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSendOptions()Z

    move-result v0

    if-eqz v0, :cond_11

    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSendOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SendOptions;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setSendOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SendOptions;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 55
    :cond_11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRequestDefermentToPlaybackQueuePosition()Z

    move-result v0

    if-eqz v0, :cond_12

    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getRequestDefermentToPlaybackQueuePosition()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setRequestDefermentToPlaybackQueuePosition(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 57
    :cond_12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasShouldOverrideManuallyCuratedQueue()Z

    move-result v0

    if-eqz v0, :cond_13

    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getShouldOverrideManuallyCuratedQueue()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setShouldOverrideManuallyCuratedQueue(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 59
    :cond_13
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasStationURL()Z

    move-result v0

    const/high16 v2, 0x80000

    if-eqz v0, :cond_14

    .line 60
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->F(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->stationURL_:Ljava/lang/Object;

    .line 61
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/2addr v0, v2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 62
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 63
    :cond_14
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasShouldBeginRadioPlayback()Z

    move-result v0

    if-eqz v0, :cond_15

    .line 64
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getShouldBeginRadioPlayback()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setShouldBeginRadioPlayback(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 65
    :cond_15
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueInsertionPosition()Z

    move-result v0

    if-eqz v0, :cond_16

    .line 66
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueInsertionPosition()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setPlaybackQueueInsertionPosition(I)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 67
    :cond_16
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasContentItemID()Z

    move-result v0

    const/high16 v3, 0x400000

    if-eqz v0, :cond_17

    .line 68
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contentItemID_:Ljava/lang/Object;

    .line 69
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/2addr v0, v3

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 70
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 71
    :cond_17
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueOffset()Z

    move-result v0

    if-eqz v0, :cond_18

    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueOffset()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setPlaybackQueueOffset(I)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 73
    :cond_18
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueDestinationOffset()Z

    move-result v0

    if-eqz v0, :cond_19

    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueDestinationOffset()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setPlaybackQueueDestinationOffset(I)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 75
    :cond_19
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasLanguageOption()Z

    move-result v0

    if-eqz v0, :cond_1a

    .line 76
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getLanguageOption()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setLanguageOption(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 77
    :cond_1a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackQueueContext()Z

    move-result v0

    if-eqz v0, :cond_1b

    .line 78
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackQueueContext()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setPlaybackQueueContext(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 79
    :cond_1b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasInsertAfterContentItemID()Z

    move-result v0

    if-eqz v0, :cond_1c

    .line 80
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->n(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 81
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    const/high16 v4, 0x8000000

    or-int/2addr v0, v4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 82
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 83
    :cond_1c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasNowPlayingContentItemID()Z

    move-result v0

    const/high16 v4, 0x10000000

    if-eqz v0, :cond_1d

    .line 84
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->q(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 85
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/2addr v0, v4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 86
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 87
    :cond_1d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasReplaceIntent()Z

    move-result v0

    if-eqz v0, :cond_1e

    .line 88
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getReplaceIntent()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$ReplaceIntent;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setReplaceIntent(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$ReplaceIntent;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 89
    :cond_1e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasCommandID()Z

    move-result v0

    if-eqz v0, :cond_1f

    .line 90
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandID_:Ljava/lang/Object;

    .line 91
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    const/high16 v5, 0x40000000    # 2.0f

    or-int/2addr v0, v5

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 92
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 93
    :cond_1f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSenderID()Z

    move-result v0

    const/high16 v5, -0x80000000

    if-eqz v0, :cond_20

    .line 94
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->A(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->senderID_:Ljava/lang/Object;

    .line 95
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/2addr v0, v5

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 96
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 97
    :cond_20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasRemoteControlInterface()Z

    move-result v0

    if-eqz v0, :cond_21

    .line 98
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->z(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->remoteControlInterface_:Ljava/lang/Object;

    .line 99
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 100
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 101
    :cond_21
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasBeginSeek()Z

    move-result v0

    if-eqz v0, :cond_22

    .line 102
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getBeginSeek()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setBeginSeek(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 103
    :cond_22
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasEndSeek()Z

    move-result v0

    if-eqz v0, :cond_23

    .line 104
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getEndSeek()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setEndSeek(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 105
    :cond_23
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSession()Z

    move-result v0

    if-eqz v0, :cond_24

    .line 106
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSession()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setPlaybackSession(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 107
    :cond_24
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasUserIdentityData()Z

    move-result v0

    if-eqz v0, :cond_25

    .line 108
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getUserIdentityData()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setUserIdentityData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 109
    :cond_25
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasInsertBeforeContentItemID()Z

    move-result v0

    if-eqz v0, :cond_26

    .line 110
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 111
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 112
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 113
    :cond_26
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasQueueEndAction()Z

    move-result v0

    if-eqz v0, :cond_27

    .line 114
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getQueueEndAction()Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setQueueEndAction(Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 115
    :cond_27
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPreservesRepeatMode()Z

    move-result v0

    if-eqz v0, :cond_28

    .line 116
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPreservesRepeatMode()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setPreservesRepeatMode(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 117
    :cond_28
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPreservesShuffleMode()Z

    move-result v0

    if-eqz v0, :cond_29

    .line 118
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPreservesShuffleMode()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setPreservesShuffleMode(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 119
    :cond_29
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPreservesQueueEndAction()Z

    move-result v0

    if-eqz v0, :cond_2a

    .line 120
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPreservesQueueEndAction()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setPreservesQueueEndAction(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 121
    :cond_2a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasHomeKitUserIdentifier()Z

    move-result v0

    if-eqz v0, :cond_2b

    .line 122
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 123
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit16 v0, v0, 0x400

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 124
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 125
    :cond_2b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVerifySupportedCommands()Z

    move-result v0

    if-eqz v0, :cond_2c

    .line 126
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVerifySupportedCommands()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setVerifySupportedCommands(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 127
    :cond_2c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionIdentifier()Z

    move-result v0

    if-eqz v0, :cond_2d

    .line 128
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->u(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 129
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit16 v0, v0, 0x1000

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 130
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 131
    :cond_2d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionPriority()Z

    move-result v0

    if-eqz v0, :cond_2e

    .line 132
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionPriority()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SessionPriority;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setPlaybackSessionPriority(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SessionPriority;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 133
    :cond_2e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionFilePath()Z

    move-result v0

    if-eqz v0, :cond_2f

    .line 134
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->t(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 135
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit16 v0, v0, 0x4000

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 136
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 137
    :cond_2f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionRevision()Z

    move-result v0

    if-eqz v0, :cond_30

    .line 138
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->v(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionRevision_:Ljava/lang/Object;

    .line 139
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 140
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 141
    :cond_30
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionMetadata()Z

    move-result v0

    if-eqz v0, :cond_31

    .line 142
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPlaybackSessionMetadata()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setPlaybackSessionMetadata(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 143
    :cond_31
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackSessionType()Z

    move-result v0

    if-eqz v0, :cond_32

    .line 144
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->w(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionType_:Ljava/lang/Object;

    .line 145
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    const/high16 v1, 0x20000

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 146
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 147
    :cond_32
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasTrueCompletion()Z

    move-result v0

    if-eqz v0, :cond_33

    .line 148
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getTrueCompletion()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setTrueCompletion(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 149
    :cond_33
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPlaybackAuthorizationToken()Z

    move-result v0

    if-eqz v0, :cond_34

    .line 150
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->s(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 151
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/2addr v0, v2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 152
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 153
    :cond_34
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasEventNoticeType()Z

    move-result v0

    if-eqz v0, :cond_35

    .line 154
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeType_:Ljava/lang/Object;

    .line 155
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    const/high16 v1, 0x100000

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 156
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 157
    :cond_35
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasEventNoticeIdentifier()Z

    move-result v0

    if-eqz v0, :cond_36

    .line 158
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 159
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    const/high16 v1, 0x200000

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 160
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 161
    :cond_36
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSharedPlaybackSessionIdentifier()Z

    move-result v0

    if-eqz v0, :cond_37

    .line 162
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->B(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 163
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/2addr v0, v3

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 164
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 165
    :cond_37
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasCommandTimeout()Z

    move-result v0

    if-eqz v0, :cond_38

    .line 166
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getCommandTimeout()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setCommandTimeout(D)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 167
    :cond_38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAssistantTTSEndTimestamp()Z

    move-result v0

    if-eqz v0, :cond_39

    .line 168
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAssistantTTSEndTimestamp()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setAssistantTTSEndTimestamp(D)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 169
    :cond_39
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAssistantCommandSendTimestamp()Z

    move-result v0

    if-eqz v0, :cond_3a

    .line 170
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAssistantCommandSendTimestamp()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setAssistantCommandSendTimestamp(D)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 171
    :cond_3a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasOriginatingDeviceUID()Z

    move-result v0

    if-eqz v0, :cond_3b

    .line 172
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->r(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatingDeviceUID_:Ljava/lang/Object;

    .line 173
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    const/high16 v1, 0x4000000

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 174
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 175
    :cond_3b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasDestinationDeviceUIDs()Z

    move-result v0

    if-eqz v0, :cond_3c

    .line 176
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDestinationDeviceUIDs()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setDestinationDeviceUIDs(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 177
    :cond_3c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasDesiredSessionID()Z

    move-result v0

    if-eqz v0, :cond_3d

    .line 178
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->desiredSessionID_:Ljava/lang/Object;

    .line 179
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/2addr v0, v4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 180
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 181
    :cond_3d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAlwaysIgnoreDuringCall()Z

    move-result v0

    if-eqz v0, :cond_3e

    .line 182
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAlwaysIgnoreDuringCall()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setAlwaysIgnoreDuringCall(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 183
    :cond_3e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAlwaysIgnoreDuringSharePlay()Z

    move-result v0

    if-eqz v0, :cond_3f

    .line 184
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getAlwaysIgnoreDuringSharePlay()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setAlwaysIgnoreDuringSharePlay(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 185
    :cond_3f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasCommandSequenceUUID()Z

    move-result v0

    if-eqz v0, :cond_40

    .line 186
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandSequenceUUID_:Ljava/lang/Object;

    .line 187
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/2addr v0, v5

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 188
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 189
    :cond_40
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasOriginatedFromRemoteDevice()Z

    move-result v0

    if-eqz v0, :cond_41

    .line 190
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getOriginatedFromRemoteDevice()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setOriginatedFromRemoteDevice(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 191
    :cond_41
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSiriTurnIdentifier()Z

    move-result v0

    if-eqz v0, :cond_42

    .line 192
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->D(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 193
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 194
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 195
    :cond_42
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSiriSearchDataSetIdentifier()Z

    move-result v0

    if-eqz v0, :cond_43

    .line 196
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->C(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 197
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 198
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 199
    :cond_43
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPrepareForSetQueueIsProactive()Z

    move-result v0

    if-eqz v0, :cond_44

    .line 200
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPrepareForSetQueueIsProactive()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setPrepareForSetQueueIsProactive(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 201
    :cond_44
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPrepareForSetQueueProactiveReason()Z

    move-result v0

    if-eqz v0, :cond_45

    .line 202
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->x(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 203
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 204
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 205
    :cond_45
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasPrepareForSetQueueProactiveReasonType()Z

    move-result v0

    if-eqz v0, :cond_46

    .line 206
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getPrepareForSetQueueProactiveReasonType()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setPrepareForSetQueueProactiveReasonType(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 207
    :cond_46
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasApplicationUserIdentity()Z

    move-result v0

    if-eqz v0, :cond_47

    .line 208
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getApplicationUserIdentity()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setApplicationUserIdentity(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 209
    :cond_47
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSystemAppPlaybackQueue()Z

    move-result v0

    if-eqz v0, :cond_48

    .line 210
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSystemAppPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mergeSystemAppPlaybackQueue(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 211
    :cond_48
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlActive()Z

    move-result v0

    if-eqz v0, :cond_49

    .line 212
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlActive()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setVocalsControlActive(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 213
    :cond_49
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlLevel()Z

    move-result v0

    if-eqz v0, :cond_4a

    .line 214
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlLevel()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setVocalsControlLevel(F)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 215
    :cond_4a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlMinLevel()Z

    move-result v0

    if-eqz v0, :cond_4b

    .line 216
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlMinLevel()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setVocalsControlMinLevel(F)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 217
    :cond_4b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlMaxLevel()Z

    move-result v0

    if-eqz v0, :cond_4c

    .line 218
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlMaxLevel()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setVocalsControlMaxLevel(F)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 219
    :cond_4c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasVocalsControlContinuous()Z

    move-result v0

    if-eqz v0, :cond_4d

    .line 220
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getVocalsControlContinuous()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setVocalsControlContinuous(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 221
    :cond_4d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasAssociatedParticipantIdentifier()Z

    move-result v0

    if-eqz v0, :cond_4e

    .line 222
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 223
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit16 v0, v0, 0x2000

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 224
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 225
    :cond_4e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSleepTimerTime()Z

    move-result v0

    if-eqz v0, :cond_4f

    .line 226
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSleepTimerTime()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setSleepTimerTime(D)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 227
    :cond_4f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->hasSleepTimerStopMode()Z

    move-result v0

    if-eqz v0, :cond_50

    .line 228
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getSleepTimerStopMode()Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setSleepTimerStopMode(Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 229
    :cond_50
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 230
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 23
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    .line 231
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v3, 0x0

    :cond_0
    :goto_0
    if-nez v3, :cond_9

    .line 232
    :try_start_0
    invoke-virtual {v0}, Lcom/google/protobuf/i;->F()I

    move-result v4

    const/high16 v5, 0x10000

    const/high16 v6, 0x20000

    const/high16 v7, 0x40000

    const/high16 v8, 0x80000

    const/high16 v9, 0x100000

    const/high16 v10, 0x200000

    const/high16 v11, 0x400000

    const/high16 v12, 0x800000

    const/high16 v13, 0x1000000

    const/high16 v14, 0x2000000

    const/high16 v15, 0x4000000

    const/high16 v16, 0x8000000

    const/high16 v17, 0x10000000

    const/high16 v18, 0x20000000

    const/high16 v19, 0x40000000    # 2.0f

    const/high16 v20, -0x80000000

    const v21, 0x8000

    const/16 v22, 0x1

    sparse-switch v4, :sswitch_data_0

    .line 233
    invoke-super {v1, v0, v2, v4}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    move-result v4

    if-nez v4, :cond_0

    :sswitch_0
    move/from16 v3, v22

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_2

    :catch_0
    move-exception v0

    goto/16 :goto_1

    .line 234
    :sswitch_1
    invoke-virtual {v0}, Lcom/google/protobuf/i;->o()I

    move-result v4

    .line 235
    invoke-static {v4}, Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;

    move-result-object v5

    if-nez v5, :cond_1

    const/16 v5, 0x56

    .line 236
    invoke-virtual {v1, v5, v4}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto :goto_0

    .line 237
    :cond_1
    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sleepTimerStopMode_:I

    .line 238
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int v4, v4, v21

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    goto :goto_0

    .line 239
    :sswitch_2
    invoke-virtual {v0}, Lcom/google/protobuf/i;->n()D

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sleepTimerTime_:D

    .line 240
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit16 v4, v4, 0x4000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    goto :goto_0

    .line 241
    :sswitch_3
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 242
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit16 v4, v4, 0x2000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    goto :goto_0

    .line 243
    :sswitch_4
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlContinuous_:Z

    .line 244
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit16 v4, v4, 0x1000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    goto :goto_0

    .line 245
    :sswitch_5
    invoke-virtual {v0}, Lcom/google/protobuf/i;->r()F

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlMaxLevel_:F

    .line 246
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit16 v4, v4, 0x800

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 247
    :sswitch_6
    invoke-virtual {v0}, Lcom/google/protobuf/i;->r()F

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlMinLevel_:F

    .line 248
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit16 v4, v4, 0x400

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 249
    :sswitch_7
    invoke-virtual {v0}, Lcom/google/protobuf/i;->r()F

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlLevel_:F

    .line 250
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit16 v4, v4, 0x200

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 251
    :sswitch_8
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlActive_:Z

    .line 252
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit16 v4, v4, 0x100

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 253
    :sswitch_9
    invoke-direct {v1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->getSystemAppPlaybackQueueFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v4

    invoke-virtual {v4}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v4

    .line 254
    invoke-virtual {v0, v4, v2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 255
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit16 v4, v4, 0x80

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 256
    :sswitch_a
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->applicationUserIdentity_:Lcom/google/protobuf/h;

    .line 257
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit8 v4, v4, 0x40

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 258
    :sswitch_b
    invoke-virtual {v0}, Lcom/google/protobuf/i;->o()I

    move-result v4

    .line 259
    invoke-static {v4}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType;

    move-result-object v5

    if-nez v5, :cond_2

    const/16 v5, 0x4c

    .line 260
    invoke-virtual {v1, v5, v4}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 261
    :cond_2
    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReasonType_:I

    .line 262
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit8 v4, v4, 0x20

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 263
    :sswitch_c
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 264
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit8 v4, v4, 0x10

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 265
    :sswitch_d
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueIsProactive_:Z

    .line 266
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit8 v4, v4, 0x8

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 267
    :sswitch_e
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 268
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit8 v4, v4, 0x4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 269
    :sswitch_f
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 270
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit8 v4, v4, 0x2

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 271
    :sswitch_10
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatedFromRemoteDevice_:Z

    .line 272
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit8 v4, v4, 0x1

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 273
    :sswitch_11
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandSequenceUUID_:Ljava/lang/Object;

    .line 274
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int v4, v4, v20

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 275
    :sswitch_12
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->alwaysIgnoreDuringSharePlay_:Z

    .line 276
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int v4, v4, v19

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 277
    :sswitch_13
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->alwaysIgnoreDuringCall_:Z

    .line 278
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int v4, v4, v18

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 279
    :sswitch_14
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->desiredSessionID_:Ljava/lang/Object;

    .line 280
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int v4, v4, v17

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 281
    :sswitch_15
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationDeviceUIDs_:Lcom/google/protobuf/h;

    .line 282
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int v4, v4, v16

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 283
    :sswitch_16
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatingDeviceUID_:Ljava/lang/Object;

    .line 284
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v15

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 285
    :sswitch_17
    invoke-virtual {v0}, Lcom/google/protobuf/i;->n()D

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->assistantCommandSendTimestamp_:D

    .line 286
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v14

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 287
    :sswitch_18
    invoke-virtual {v0}, Lcom/google/protobuf/i;->n()D

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->assistantTTSEndTimestamp_:D

    .line 288
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v13

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 289
    :sswitch_19
    invoke-virtual {v0}, Lcom/google/protobuf/i;->n()D

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandTimeout_:D

    .line 290
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v12

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 291
    :sswitch_1a
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 292
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v11

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 293
    :sswitch_1b
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 294
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v10

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 295
    :sswitch_1c
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeType_:Ljava/lang/Object;

    .line 296
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v9

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 297
    :sswitch_1d
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 298
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v8

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 299
    :sswitch_1e
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->trueCompletion_:Z

    .line 300
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v7

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 301
    :sswitch_1f
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionType_:Ljava/lang/Object;

    .line 302
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v6

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 303
    :sswitch_20
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionMetadata_:Lcom/google/protobuf/h;

    .line 304
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v5

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 305
    :sswitch_21
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionRevision_:Ljava/lang/Object;

    .line 306
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int v4, v4, v21

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 307
    :sswitch_22
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 308
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit16 v4, v4, 0x4000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 309
    :sswitch_23
    invoke-virtual {v0}, Lcom/google/protobuf/i;->o()I

    move-result v4

    .line 310
    invoke-static {v4}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SessionPriority;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SessionPriority;

    move-result-object v5

    if-nez v5, :cond_3

    const/16 v5, 0x34

    .line 311
    invoke-virtual {v1, v5, v4}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 312
    :cond_3
    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionPriority_:I

    .line 313
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit16 v4, v4, 0x2000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 314
    :sswitch_24
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 315
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit16 v4, v4, 0x1000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 316
    :sswitch_25
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->verifySupportedCommands_:Z

    .line 317
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit16 v4, v4, 0x800

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 318
    :sswitch_26
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 319
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit16 v4, v4, 0x400

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 320
    :sswitch_27
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesQueueEndAction_:Z

    .line 321
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit16 v4, v4, 0x200

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 322
    :sswitch_28
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesShuffleMode_:Z

    .line 323
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit16 v4, v4, 0x100

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 324
    :sswitch_29
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesRepeatMode_:Z

    .line 325
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit16 v4, v4, 0x80

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 326
    :sswitch_2a
    invoke-virtual {v0}, Lcom/google/protobuf/i;->o()I

    move-result v4

    .line 327
    invoke-static {v4}, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    move-result-object v5

    if-nez v5, :cond_4

    const/16 v5, 0x2d

    .line 328
    invoke-virtual {v1, v5, v4}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 329
    :cond_4
    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->queueEndAction_:I

    .line 330
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit8 v4, v4, 0x40

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 331
    :sswitch_2b
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 332
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit8 v4, v4, 0x20

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 333
    :sswitch_2c
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->userIdentityData_:Lcom/google/protobuf/h;

    .line 334
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit8 v4, v4, 0x10

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 335
    :sswitch_2d
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSession_:Lcom/google/protobuf/h;

    .line 336
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit8 v4, v4, 0x8

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 337
    :sswitch_2e
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->endSeek_:Z

    .line 338
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit8 v4, v4, 0x4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 339
    :sswitch_2f
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->beginSeek_:Z

    .line 340
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit8 v4, v4, 0x2

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 341
    :sswitch_30
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->remoteControlInterface_:Ljava/lang/Object;

    .line 342
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    or-int/lit8 v4, v4, 0x1

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 343
    :sswitch_31
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->senderID_:Ljava/lang/Object;

    .line 344
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int v4, v4, v20

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 345
    :sswitch_32
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandID_:Ljava/lang/Object;

    .line 346
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int v4, v4, v19

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 347
    :sswitch_33
    invoke-virtual {v0}, Lcom/google/protobuf/i;->o()I

    move-result v4

    .line 348
    invoke-static {v4}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$ReplaceIntent;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$ReplaceIntent;

    move-result-object v5

    if-nez v5, :cond_5

    const/16 v5, 0x1f

    .line 349
    invoke-virtual {v1, v5, v4}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 350
    :cond_5
    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->replaceIntent_:I

    .line 351
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int v4, v4, v18

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 352
    :sswitch_34
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 353
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int v4, v4, v17

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 354
    :sswitch_35
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 355
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int v4, v4, v16

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 356
    :sswitch_36
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueContext_:Lcom/google/protobuf/h;

    .line 357
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v15

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 358
    :sswitch_37
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->languageOption_:Lcom/google/protobuf/h;

    .line 359
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v14

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 360
    :sswitch_38
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueDestinationOffset_:I

    .line 361
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v13

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 362
    :sswitch_39
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueOffset_:I

    .line 363
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v12

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 364
    :sswitch_3a
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contentItemID_:Ljava/lang/Object;

    .line 365
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v11

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 366
    :sswitch_3b
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueInsertionPosition_:I

    .line 367
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v10

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 368
    :sswitch_3c
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shouldBeginRadioPlayback_:Z

    .line 369
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v9

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 370
    :sswitch_3d
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->stationURL_:Ljava/lang/Object;

    .line 371
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v8

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 372
    :sswitch_3e
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shouldOverrideManuallyCuratedQueue_:Z

    .line 373
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v7

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 374
    :sswitch_3f
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contextID_:Ljava/lang/Object;

    .line 375
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit16 v4, v4, 0x400

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 376
    :sswitch_40
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->requestDefermentToPlaybackQueuePosition_:Z

    .line 377
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v6

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 378
    :sswitch_41
    invoke-virtual {v0}, Lcom/google/protobuf/i;->o()I

    move-result v4

    .line 379
    invoke-static {v4}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SendOptions;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SendOptions;

    move-result-object v6

    if-nez v6, :cond_6

    const/16 v5, 0x11

    .line 380
    invoke-virtual {v1, v5, v4}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 381
    :cond_6
    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sendOptions_:I

    .line 382
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v5

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 383
    :sswitch_42
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 384
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int v4, v4, v21

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 385
    :sswitch_43
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueData_:Lcom/google/protobuf/h;

    .line 386
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit16 v4, v4, 0x4000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 387
    :sswitch_44
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 388
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit16 v4, v4, 0x2000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 389
    :sswitch_45
    invoke-virtual {v0}, Lcom/google/protobuf/i;->u()J

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationID_:J

    .line 390
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit16 v4, v4, 0x1000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 391
    :sswitch_46
    invoke-virtual {v0}, Lcom/google/protobuf/i;->H()J

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->trackID_:J

    .line 392
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit16 v4, v4, 0x800

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 393
    :sswitch_47
    invoke-virtual {v0}, Lcom/google/protobuf/i;->o()I

    move-result v4

    .line 394
    invoke-static {v4}, Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    move-result-object v5

    if-nez v5, :cond_7

    const/16 v5, 0xb

    .line 395
    invoke-virtual {v1, v5, v4}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 396
    :cond_7
    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shuffleMode_:I

    .line 397
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit16 v4, v4, 0x200

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 398
    :sswitch_48
    invoke-virtual {v0}, Lcom/google/protobuf/i;->o()I

    move-result v4

    .line 399
    invoke-static {v4}, Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    move-result-object v5

    if-nez v5, :cond_8

    const/16 v5, 0xa

    .line 400
    invoke-virtual {v1, v5, v4}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 401
    :cond_8
    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->repeatMode_:I

    .line 402
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit16 v4, v4, 0x100

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 403
    :sswitch_49
    invoke-virtual {v0}, Lcom/google/protobuf/i;->n()D

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackPosition_:D

    .line 404
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit16 v4, v4, 0x80

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 405
    :sswitch_4a
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->negative_:Z

    .line 406
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit8 v4, v4, 0x40

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 407
    :sswitch_4b
    invoke-virtual {v0}, Lcom/google/protobuf/i;->r()F

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->rating_:F

    .line 408
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit8 v4, v4, 0x20

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 409
    :sswitch_4c
    invoke-virtual {v0}, Lcom/google/protobuf/i;->r()F

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackRate_:F

    .line 410
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit8 v4, v4, 0x10

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 411
    :sswitch_4d
    invoke-virtual {v0}, Lcom/google/protobuf/i;->r()F

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->skipInterval_:F

    .line 412
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit8 v4, v4, 0x8

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 413
    :sswitch_4e
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->externalPlayerCommand_:Z

    .line 414
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit8 v4, v4, 0x4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 415
    :sswitch_4f
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mediaType_:Ljava/lang/Object;

    .line 416
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit8 v4, v4, 0x2

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 417
    :sswitch_50
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sourceID_:Ljava/lang/Object;

    .line 418
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    or-int/lit8 v4, v4, 0x1

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 419
    :goto_1
    :try_start_1
    invoke-virtual {v0}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object v0

    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 420
    :goto_2
    invoke-virtual {v1}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 421
    throw v0

    .line 422
    :cond_9
    invoke-virtual {v1}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object v1

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0x12 -> :sswitch_50
        0x1a -> :sswitch_4f
        0x20 -> :sswitch_4e
        0x2d -> :sswitch_4d
        0x35 -> :sswitch_4c
        0x3d -> :sswitch_4b
        0x40 -> :sswitch_4a
        0x49 -> :sswitch_49
        0x50 -> :sswitch_48
        0x58 -> :sswitch_47
        0x60 -> :sswitch_46
        0x68 -> :sswitch_45
        0x72 -> :sswitch_44
        0x7a -> :sswitch_43
        0x82 -> :sswitch_42
        0x88 -> :sswitch_41
        0x90 -> :sswitch_40
        0x9a -> :sswitch_3f
        0xa0 -> :sswitch_3e
        0xaa -> :sswitch_3d
        0xb0 -> :sswitch_3c
        0xb8 -> :sswitch_3b
        0xc2 -> :sswitch_3a
        0xc8 -> :sswitch_39
        0xd0 -> :sswitch_38
        0xda -> :sswitch_37
        0xe2 -> :sswitch_36
        0xea -> :sswitch_35
        0xf2 -> :sswitch_34
        0xf8 -> :sswitch_33
        0x102 -> :sswitch_32
        0x10a -> :sswitch_31
        0x112 -> :sswitch_30
        0x140 -> :sswitch_2f
        0x148 -> :sswitch_2e
        0x152 -> :sswitch_2d
        0x15a -> :sswitch_2c
        0x162 -> :sswitch_2b
        0x168 -> :sswitch_2a
        0x170 -> :sswitch_29
        0x178 -> :sswitch_28
        0x180 -> :sswitch_27
        0x18a -> :sswitch_26
        0x190 -> :sswitch_25
        0x19a -> :sswitch_24
        0x1a0 -> :sswitch_23
        0x1aa -> :sswitch_22
        0x1b2 -> :sswitch_21
        0x1ba -> :sswitch_20
        0x1c2 -> :sswitch_1f
        0x1c8 -> :sswitch_1e
        0x1d2 -> :sswitch_1d
        0x1da -> :sswitch_1c
        0x1e2 -> :sswitch_1b
        0x1ea -> :sswitch_1a
        0x1f1 -> :sswitch_19
        0x1f9 -> :sswitch_18
        0x201 -> :sswitch_17
        0x20a -> :sswitch_16
        0x212 -> :sswitch_15
        0x21a -> :sswitch_14
        0x220 -> :sswitch_13
        0x228 -> :sswitch_12
        0x232 -> :sswitch_11
        0x238 -> :sswitch_10
        0x242 -> :sswitch_f
        0x24a -> :sswitch_e
        0x250 -> :sswitch_d
        0x25a -> :sswitch_c
        0x260 -> :sswitch_b
        0x26a -> :sswitch_a
        0x272 -> :sswitch_9
        0x278 -> :sswitch_8
        0x285 -> :sswitch_7
        0x28d -> :sswitch_6
        0x295 -> :sswitch_5
        0x298 -> :sswitch_4
        0x2a2 -> :sswitch_3
        0x2a9 -> :sswitch_2
        0x2b0 -> :sswitch_1
    .end sparse-switch
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public mergeSystemAppPlaybackQueue(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    and-int/lit16 v0, v0, 0x80

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueue_:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->getSystemAppPlaybackQueueBuilder()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueue_:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 36
    .line 37
    or-int/lit16 p1, p1, 0x80

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setAlwaysIgnoreDuringCall(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->alwaysIgnoreDuringCall_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 v0, 0x20000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setAlwaysIgnoreDuringSharePlay(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->alwaysIgnoreDuringSharePlay_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 v0, 0x40000000    # 2.0f

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setApplicationUserIdentity(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->applicationUserIdentity_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x40

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAssistantCommandSendTimestamp(D)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->assistantCommandSendTimestamp_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 p2, 0x2000000

    .line 6
    .line 7
    or-int/2addr p1, p2

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setAssistantTTSEndTimestamp(D)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->assistantTTSEndTimestamp_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 p2, 0x1000000

    .line 6
    .line 7
    or-int/2addr p1, p2

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setAssociatedParticipantIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x2000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAssociatedParticipantIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x2000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setBeginSeek(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->beginSeek_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setCommandID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x40000000    # 2.0f

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setCommandIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x40000000    # 2.0f

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setCommandSequenceUUID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandSequenceUUID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, -0x80000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setCommandSequenceUUIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandSequenceUUID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, -0x80000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setCommandTimeout(D)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->commandTimeout_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 p2, 0x800000

    .line 6
    .line 7
    or-int/2addr p1, p2

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setContentItemID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contentItemID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x400000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setContentItemIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contentItemID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x400000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setContextID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contextID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x400

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setContextIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->contextID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x400

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setDesiredSessionID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->desiredSessionID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x10000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setDesiredSessionIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->desiredSessionID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x10000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setDestinationAppDisplayID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const v0, 0x8000

    .line 9
    .line 10
    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public setDestinationAppDisplayIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationAppDisplayID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const v0, 0x8000

    .line 9
    .line 10
    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public setDestinationDeviceUIDs(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->destinationDeviceUIDs_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x8000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setEndSeek(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->endSeek_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setEventNoticeIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x200000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setEventNoticeIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x200000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setEventNoticeType(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeType_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x100000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setEventNoticeTypeBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->eventNoticeType_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x100000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setExternalPlayerCommand(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->externalPlayerCommand_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setHomeKitUserIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x400

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setHomeKitUserIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->homeKitUserIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x400

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setInsertAfterContentItemID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x8000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setInsertAfterContentItemIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertAfterContentItemID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x8000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setInsertBeforeContentItemID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setInsertBeforeContentItemIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->insertBeforeContentItemID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLanguageOption(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->languageOption_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x2000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setMediaType(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mediaType_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setMediaTypeBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mediaType_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setNegative(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->negative_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x40

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setNowPlayingContentItemID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x10000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setNowPlayingContentItemIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->nowPlayingContentItemID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x10000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setOriginatedFromRemoteDevice(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatedFromRemoteDevice_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setOriginatingDeviceUID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatingDeviceUID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x4000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setOriginatingDeviceUIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->originatingDeviceUID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x4000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setPlaybackAuthorizationToken(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x80000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setPlaybackAuthorizationTokenBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x80000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setPlaybackPosition(D)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackPosition_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x80

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setPlaybackQueueContext(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueContext_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x4000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setPlaybackQueueDestinationOffset(I)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueDestinationOffset_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x1000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setPlaybackQueueInsertionPosition(I)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueInsertionPosition_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x200000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setPlaybackQueueOffset(I)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackQueueOffset_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x800000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setPlaybackRate(F)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackRate_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x10

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setPlaybackSession(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSession_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setPlaybackSessionFilePath(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x4000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setPlaybackSessionFilePathBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionFilePath_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x4000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setPlaybackSessionIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x1000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setPlaybackSessionIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x1000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setPlaybackSessionMetadata(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionMetadata_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x10000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setPlaybackSessionPriority(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SessionPriority;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 5
    .line 6
    or-int/lit16 v0, v0, 0x2000

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SessionPriority;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionPriority_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setPlaybackSessionRevision(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionRevision_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const v0, 0x8000

    .line 9
    .line 10
    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public setPlaybackSessionRevisionBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionRevision_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const v0, 0x8000

    .line 9
    .line 10
    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public setPlaybackSessionType(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionType_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x20000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setPlaybackSessionTypeBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->playbackSessionType_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x20000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setPrepareForSetQueueIsProactive(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueIsProactive_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setPrepareForSetQueueProactiveReason(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x10

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setPrepareForSetQueueProactiveReasonBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReason_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x10

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setPrepareForSetQueueProactiveReasonType(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x20

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->prepareForSetQueueProactiveReasonType_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setPreservesQueueEndAction(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesQueueEndAction_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x200

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setPreservesRepeatMode(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesRepeatMode_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x80

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setPreservesShuffleMode(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->preservesShuffleMode_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x100

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setQueueEndAction(Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x40

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->queueEndAction_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setRadioStationHash(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x2000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRadioStationHashBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x2000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRadioStationID(J)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->radioStationID_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x1000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setRating(F)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->rating_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x20

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setRemoteControlInterface(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->remoteControlInterface_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRemoteControlInterfaceBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->remoteControlInterface_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRepeatMode(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit16 v0, v0, 0x100

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->repeatMode_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setReplaceIntent(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$ReplaceIntent;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    const/high16 v1, 0x20000000

    .line 7
    .line 8
    or-int/2addr v0, v1

    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$ReplaceIntent;->getNumber()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->replaceIntent_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public setRequestDefermentToPlaybackQueuePosition(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->requestDefermentToPlaybackQueuePosition_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x20000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setSendOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SendOptions;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    const/high16 v1, 0x10000

    .line 7
    .line 8
    or-int/2addr v0, v1

    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$SendOptions;->getNumber()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sendOptions_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public setSenderID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->senderID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, -0x80000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setSenderIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->senderID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, -0x80000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setSharedPlaybackSessionIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x400000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setSharedPlaybackSessionIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sharedPlaybackSessionIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x400000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setShouldBeginRadioPlayback(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shouldBeginRadioPlayback_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x100000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setShouldOverrideManuallyCuratedQueue(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shouldOverrideManuallyCuratedQueue_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x40000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setShuffleMode(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit16 v0, v0, 0x200

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->shuffleMode_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setSiriSearchDataSetIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSiriSearchDataSetIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriSearchDataSetIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSiriTurnIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSiriTurnIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->siriTurnIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSkipInterval(F)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->skipInterval_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setSleepTimerStopMode(Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 5
    .line 6
    const v1, 0x8000

    .line 7
    .line 8
    .line 9
    or-int/2addr v0, v1

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;->getNumber()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sleepTimerStopMode_:I

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public setSleepTimerTime(D)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sleepTimerTime_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x4000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setSourceID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sourceID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSourceIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->sourceID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setStationURL(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->stationURL_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x80000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setStationURLBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->stationURL_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x80000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setSystemAppPlaybackQueue(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueue_:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit16 p1, p1, 0x80

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setSystemAppPlaybackQueue(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueue_:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    or-int/lit16 p1, p1, 0x80

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setSystemAppPlaybackQueueData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->systemAppPlaybackQueueData_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x4000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setTrackID(J)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->trackID_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x800

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setTrueCompletion(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->trueCompletion_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 v0, 0x40000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setUserIdentityData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->userIdentityData_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x10

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setVerifySupportedCommands(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->verifySupportedCommands_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x800

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setVocalsControlActive(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlActive_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x100

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setVocalsControlContinuous(Z)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlContinuous_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x1000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setVocalsControlLevel(F)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlLevel_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x200

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setVocalsControlMaxLevel(F)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlMaxLevel_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x800

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setVocalsControlMinLevel(F)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->vocalsControlMinLevel_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x400

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method
