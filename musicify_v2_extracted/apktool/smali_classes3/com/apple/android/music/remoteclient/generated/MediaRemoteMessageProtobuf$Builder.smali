.class public final Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private authenticationToken_:Ljava/lang/Object;

.field private bitField0_:I

.field private clientUpdatesConfigMessageBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private clientUpdatesConfigMessage_:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

.field private connectionStateBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private connectionState_:Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

.field private contentItemsChangedNotificationMessageBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private contentItemsChangedNotificationMessage_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

.field private deviceInfoMessageBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private deviceInfoMessage_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

.field private errorBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private errorCode_:I

.field private error_:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

.field private getStateMessageBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private getStateMessage_:Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

.field private getVolumeMessageBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private getVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

.field private getVolumeResultMessageBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private getVolumeResultMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

.field private notificationMessageBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private notificationMessage_:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

.field private playbackQueueRequestBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private playbackQueueRequest_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

.field private playerClientParticipantsUpdateMessageBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private playerClientParticipantsUpdateMessage_:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

.field private replyIdentifier_:Ljava/lang/Object;

.field private sendCommandMessageBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private sendCommandMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

.field private sendCommandResultMessageBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private sendCommandResultMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

.field private setDefaultSupportedCommandsMessageBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private setDefaultSupportedCommandsMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

.field private setStateMessageBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private setStateMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

.field private setVolumeMessageBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private setVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

.field private timestamp_:J

.field private type_:I

.field private uniqueIdentifier_:Ljava/lang/Object;

.field private updateContentItemMessageBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private updateContentItemMessage_:Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

.field private volumeDidChangeMessageBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private volumeDidChangeMessage_:Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->type_:I

    .line 5
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->replyIdentifier_:Ljava/lang/Object;

    .line 6
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->authenticationToken_:Ljava/lang/Object;

    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 0

    .line 9
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    const/4 p1, 0x0

    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->type_:I

    .line 11
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->replyIdentifier_:Ljava/lang/Object;

    .line 12
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->authenticationToken_:Ljava/lang/Object;

    .line 13
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->type_:I

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->z(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;I)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->replyIdentifier_:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->s(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->authenticationToken_:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Ljava/lang/Object;)V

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
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorCode_:I

    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;I)V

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->timestamp_:J

    .line 53
    .line 54
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->y(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;J)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 64
    .line 65
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->A(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Ljava/lang/Object;)V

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
    if-eqz v2, :cond_7

    .line 73
    .line 74
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessageBuilder_:Lcom/google/protobuf/C0;

    .line 75
    .line 76
    if-nez v2, :cond_6

    .line 77
    .line 78
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_6
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 86
    .line 87
    :goto_1
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->t(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;)V

    .line 88
    .line 89
    .line 90
    or-int/lit8 v1, v1, 0x40

    .line 91
    .line 92
    :cond_7
    and-int/lit16 v2, v0, 0x80

    .line 93
    .line 94
    if-eqz v2, :cond_9

    .line 95
    .line 96
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 97
    .line 98
    if-nez v2, :cond_8

    .line 99
    .line 100
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_8
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 108
    .line 109
    :goto_2
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->u(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;)V

    .line 110
    .line 111
    .line 112
    or-int/lit16 v1, v1, 0x80

    .line 113
    .line 114
    :cond_9
    and-int/lit16 v2, v0, 0x100

    .line 115
    .line 116
    if-eqz v2, :cond_b

    .line 117
    .line 118
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 119
    .line 120
    if-nez v2, :cond_a

    .line 121
    .line 122
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_a
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 130
    .line 131
    :goto_3
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->w(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)V

    .line 132
    .line 133
    .line 134
    or-int/lit16 v1, v1, 0x100

    .line 135
    .line 136
    :cond_b
    and-int/lit16 v2, v0, 0x200

    .line 137
    .line 138
    if-eqz v2, :cond_d

    .line 139
    .line 140
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 141
    .line 142
    if-nez v2, :cond_c

    .line 143
    .line 144
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessage_:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 145
    .line 146
    goto :goto_4

    .line 147
    :cond_c
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 152
    .line 153
    :goto_4
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->p(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;)V

    .line 154
    .line 155
    .line 156
    or-int/lit16 v1, v1, 0x200

    .line 157
    .line 158
    :cond_d
    and-int/lit16 v2, v0, 0x400

    .line 159
    .line 160
    if-eqz v2, :cond_f

    .line 161
    .line 162
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 163
    .line 164
    if-nez v2, :cond_e

    .line 165
    .line 166
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessage_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 167
    .line 168
    goto :goto_5

    .line 169
    :cond_e
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 174
    .line 175
    :goto_5
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V

    .line 176
    .line 177
    .line 178
    or-int/lit16 v1, v1, 0x400

    .line 179
    .line 180
    :cond_f
    and-int/lit16 v2, v0, 0x800

    .line 181
    .line 182
    if-eqz v2, :cond_11

    .line 183
    .line 184
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessageBuilder_:Lcom/google/protobuf/C0;

    .line 185
    .line 186
    if-nez v2, :cond_10

    .line 187
    .line 188
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessage_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 189
    .line 190
    goto :goto_6

    .line 191
    :cond_10
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 196
    .line 197
    :goto_6
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

    .line 198
    .line 199
    .line 200
    or-int/lit16 v1, v1, 0x800

    .line 201
    .line 202
    :cond_11
    and-int/lit16 v2, v0, 0x1000

    .line 203
    .line 204
    if-eqz v2, :cond_13

    .line 205
    .line 206
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessageBuilder_:Lcom/google/protobuf/C0;

    .line 207
    .line 208
    if-nez v2, :cond_12

    .line 209
    .line 210
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessage_:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 211
    .line 212
    goto :goto_7

    .line 213
    :cond_12
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 218
    .line 219
    :goto_7
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)V

    .line 220
    .line 221
    .line 222
    or-int/lit16 v1, v1, 0x1000

    .line 223
    .line 224
    :cond_13
    and-int/lit16 v2, v0, 0x2000

    .line 225
    .line 226
    if-eqz v2, :cond_15

    .line 227
    .line 228
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequestBuilder_:Lcom/google/protobuf/C0;

    .line 229
    .line 230
    if-nez v2, :cond_14

    .line 231
    .line 232
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequest_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 233
    .line 234
    goto :goto_8

    .line 235
    :cond_14
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 240
    .line 241
    :goto_8
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->q(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)V

    .line 242
    .line 243
    .line 244
    or-int/lit16 v1, v1, 0x2000

    .line 245
    .line 246
    :cond_15
    and-int/lit16 v2, v0, 0x4000

    .line 247
    .line 248
    if-eqz v2, :cond_17

    .line 249
    .line 250
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionStateBuilder_:Lcom/google/protobuf/C0;

    .line 251
    .line 252
    if-nez v2, :cond_16

    .line 253
    .line 254
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionState_:Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 255
    .line 256
    goto :goto_9

    .line 257
    :cond_16
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 262
    .line 263
    :goto_9
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;)V

    .line 264
    .line 265
    .line 266
    or-int/lit16 v1, v1, 0x4000

    .line 267
    .line 268
    :cond_17
    const v2, 0x8000

    .line 269
    .line 270
    .line 271
    and-int v3, v0, v2

    .line 272
    .line 273
    if-eqz v3, :cond_19

    .line 274
    .line 275
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 276
    .line 277
    if-nez v3, :cond_18

    .line 278
    .line 279
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 280
    .line 281
    goto :goto_a

    .line 282
    :cond_18
    invoke-virtual {v3}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 283
    .line 284
    .line 285
    move-result-object v3

    .line 286
    check-cast v3, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 287
    .line 288
    :goto_a
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;)V

    .line 289
    .line 290
    .line 291
    or-int/2addr v1, v2

    .line 292
    :cond_19
    const/high16 v2, 0x10000

    .line 293
    .line 294
    and-int v3, v0, v2

    .line 295
    .line 296
    if-eqz v3, :cond_1b

    .line 297
    .line 298
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 299
    .line 300
    if-nez v3, :cond_1a

    .line 301
    .line 302
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 303
    .line 304
    goto :goto_b

    .line 305
    :cond_1a
    invoke-virtual {v3}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    check-cast v3, Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 310
    .line 311
    :goto_b
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;)V

    .line 312
    .line 313
    .line 314
    or-int/2addr v1, v2

    .line 315
    :cond_1b
    const/high16 v2, 0x20000

    .line 316
    .line 317
    and-int v3, v0, v2

    .line 318
    .line 319
    if-eqz v3, :cond_1d

    .line 320
    .line 321
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 322
    .line 323
    if-nez v3, :cond_1c

    .line 324
    .line 325
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 326
    .line 327
    goto :goto_c

    .line 328
    :cond_1c
    invoke-virtual {v3}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 329
    .line 330
    .line 331
    move-result-object v3

    .line 332
    check-cast v3, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 333
    .line 334
    :goto_c
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->x(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;)V

    .line 335
    .line 336
    .line 337
    or-int/2addr v1, v2

    .line 338
    :cond_1d
    const/high16 v2, 0x40000

    .line 339
    .line 340
    and-int v3, v0, v2

    .line 341
    .line 342
    if-eqz v3, :cond_1f

    .line 343
    .line 344
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 345
    .line 346
    if-nez v3, :cond_1e

    .line 347
    .line 348
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessage_:Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 349
    .line 350
    goto :goto_d

    .line 351
    :cond_1e
    invoke-virtual {v3}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    check-cast v3, Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 356
    .line 357
    :goto_d
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->C(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;)V

    .line 358
    .line 359
    .line 360
    or-int/2addr v1, v2

    .line 361
    :cond_1f
    const/high16 v2, 0x80000

    .line 362
    .line 363
    and-int v3, v0, v2

    .line 364
    .line 365
    if-eqz v3, :cond_21

    .line 366
    .line 367
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessageBuilder_:Lcom/google/protobuf/C0;

    .line 368
    .line 369
    if-nez v3, :cond_20

    .line 370
    .line 371
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessage_:Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 372
    .line 373
    goto :goto_e

    .line 374
    :cond_20
    invoke-virtual {v3}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 375
    .line 376
    .line 377
    move-result-object v3

    .line 378
    check-cast v3, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 379
    .line 380
    :goto_e
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->B(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;)V

    .line 381
    .line 382
    .line 383
    or-int/2addr v1, v2

    .line 384
    :cond_21
    const/high16 v2, 0x100000

    .line 385
    .line 386
    and-int v3, v0, v2

    .line 387
    .line 388
    if-eqz v3, :cond_23

    .line 389
    .line 390
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessageBuilder_:Lcom/google/protobuf/C0;

    .line 391
    .line 392
    if-nez v3, :cond_22

    .line 393
    .line 394
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 395
    .line 396
    goto :goto_f

    .line 397
    :cond_22
    invoke-virtual {v3}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 398
    .line 399
    .line 400
    move-result-object v3

    .line 401
    check-cast v3, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 402
    .line 403
    :goto_f
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->v(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)V

    .line 404
    .line 405
    .line 406
    or-int/2addr v1, v2

    .line 407
    :cond_23
    const/high16 v2, 0x200000

    .line 408
    .line 409
    and-int v3, v0, v2

    .line 410
    .line 411
    if-eqz v3, :cond_25

    .line 412
    .line 413
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 414
    .line 415
    if-nez v3, :cond_24

    .line 416
    .line 417
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessage_:Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 418
    .line 419
    goto :goto_10

    .line 420
    :cond_24
    invoke-virtual {v3}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 421
    .line 422
    .line 423
    move-result-object v3

    .line 424
    check-cast v3, Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 425
    .line 426
    :goto_10
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;)V

    .line 427
    .line 428
    .line 429
    or-int/2addr v1, v2

    .line 430
    :cond_25
    const/high16 v2, 0x400000

    .line 431
    .line 432
    and-int v3, v0, v2

    .line 433
    .line 434
    if-eqz v3, :cond_27

    .line 435
    .line 436
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorBuilder_:Lcom/google/protobuf/C0;

    .line 437
    .line 438
    if-nez v3, :cond_26

    .line 439
    .line 440
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->error_:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 441
    .line 442
    goto :goto_11

    .line 443
    :cond_26
    invoke-virtual {v3}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 444
    .line 445
    .line 446
    move-result-object v3

    .line 447
    check-cast v3, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 448
    .line 449
    :goto_11
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V

    .line 450
    .line 451
    .line 452
    or-int/2addr v1, v2

    .line 453
    :cond_27
    const/high16 v2, 0x800000

    .line 454
    .line 455
    and-int/2addr v0, v2

    .line 456
    if-eqz v0, :cond_29

    .line 457
    .line 458
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 459
    .line 460
    if-nez v0, :cond_28

    .line 461
    .line 462
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessage_:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 463
    .line 464
    goto :goto_12

    .line 465
    :cond_28
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 466
    .line 467
    .line 468
    move-result-object p0

    .line 469
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 470
    .line 471
    :goto_12
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->r(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;)V

    .line 472
    .line 473
    .line 474
    or-int/2addr v1, v2

    .line 475
    :cond_29
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)I

    .line 476
    .line 477
    .line 478
    move-result p0

    .line 479
    or-int/2addr p0, v1

    .line 480
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;I)V

    .line 481
    .line 482
    .line 483
    return-void
.end method

.method private getClientUpdatesConfigMessageFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getClientUpdatesConfigMessage()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessageBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessage_:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessageBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getConnectionStateFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionStateBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getConnectionState()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionStateBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionState_:Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionStateBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getContentItemsChangedNotificationMessageFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getContentItemsChangedNotificationMessage()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessage_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRMediaRemoteMessageProto;->internal_static_MediaRemoteMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method private getDeviceInfoMessageFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getDeviceInfoMessage()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessageBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessage_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessageBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getErrorFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getError()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->error_:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getGetStateMessageFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getGetStateMessage()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessage_:Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getGetVolumeMessageFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getGetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getGetVolumeResultMessageFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getGetVolumeResultMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getNotificationMessageFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getNotificationMessage()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessage_:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getPlaybackQueueRequestFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequestBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getPlaybackQueueRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequestBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequest_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequestBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getPlayerClientParticipantsUpdateMessageFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getPlayerClientParticipantsUpdateMessage()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessage_:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getSendCommandMessageFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSendCommandMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessageBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessageBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getSendCommandResultMessageFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSendCommandResultMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getSetDefaultSupportedCommandsMessageFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetDefaultSupportedCommandsMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessageBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessageBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getSetStateMessageFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getSetVolumeMessageFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getUpdateContentItemMessageFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getUpdateContentItemMessage()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessageBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessage_:Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessageBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getVolumeDidChangeMessageFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeDidChangeMessage()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessage_:Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private maybeForceBuilderInitialization()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->access$000()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSendCommandMessageFieldBuilder()Lcom/google/protobuf/C0;

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSendCommandResultMessageFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetStateMessageFieldBuilder()Lcom/google/protobuf/C0;

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getNotificationMessageFieldBuilder()Lcom/google/protobuf/C0;

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getContentItemsChangedNotificationMessageFieldBuilder()Lcom/google/protobuf/C0;

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getDeviceInfoMessageFieldBuilder()Lcom/google/protobuf/C0;

    .line 23
    .line 24
    .line 25
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getClientUpdatesConfigMessageFieldBuilder()Lcom/google/protobuf/C0;

    .line 26
    .line 27
    .line 28
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getPlaybackQueueRequestFieldBuilder()Lcom/google/protobuf/C0;

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getConnectionStateFieldBuilder()Lcom/google/protobuf/C0;

    .line 32
    .line 33
    .line 34
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getGetVolumeMessageFieldBuilder()Lcom/google/protobuf/C0;

    .line 35
    .line 36
    .line 37
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getGetVolumeResultMessageFieldBuilder()Lcom/google/protobuf/C0;

    .line 38
    .line 39
    .line 40
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetVolumeMessageFieldBuilder()Lcom/google/protobuf/C0;

    .line 41
    .line 42
    .line 43
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeDidChangeMessageFieldBuilder()Lcom/google/protobuf/C0;

    .line 44
    .line 45
    .line 46
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getUpdateContentItemMessageFieldBuilder()Lcom/google/protobuf/C0;

    .line 47
    .line 48
    .line 49
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetDefaultSupportedCommandsMessageFieldBuilder()Lcom/google/protobuf/C0;

    .line 50
    .line 51
    .line 52
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getGetStateMessageFieldBuilder()Lcom/google/protobuf/C0;

    .line 53
    .line 54
    .line 55
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getErrorFieldBuilder()Lcom/google/protobuf/C0;

    .line 56
    .line 57
    .line 58
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getPlayerClientParticipantsUpdateMessageFieldBuilder()Lcom/google/protobuf/C0;

    .line 59
    .line 60
    .line 61
    :cond_0
    return-void
.end method


# virtual methods
.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;)V

    .line 4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 4

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->type_:I

    .line 8
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->replyIdentifier_:Ljava/lang/Object;

    .line 9
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->authenticationToken_:Ljava/lang/Object;

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorCode_:I

    const-wide/16 v2, 0x0

    .line 11
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->timestamp_:J

    .line 12
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 14
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessageBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_0

    .line 15
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessageBuilder_:Lcom/google/protobuf/C0;

    .line 17
    :cond_0
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 18
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessageBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_1

    .line 19
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 20
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 21
    :cond_1
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 22
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessageBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_2

    .line 23
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 24
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 25
    :cond_2
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessage_:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 26
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessageBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_3

    .line 27
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 29
    :cond_3
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessage_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 30
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessageBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_4

    .line 31
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 33
    :cond_4
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessage_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 34
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessageBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_5

    .line 35
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 36
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessageBuilder_:Lcom/google/protobuf/C0;

    .line 37
    :cond_5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessage_:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 38
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessageBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_6

    .line 39
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 40
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessageBuilder_:Lcom/google/protobuf/C0;

    .line 41
    :cond_6
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequest_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 42
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequestBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_7

    .line 43
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 44
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequestBuilder_:Lcom/google/protobuf/C0;

    .line 45
    :cond_7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionState_:Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 46
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionStateBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_8

    .line 47
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionStateBuilder_:Lcom/google/protobuf/C0;

    .line 49
    :cond_8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 50
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_9

    .line 51
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 52
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 53
    :cond_9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 54
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessageBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_a

    .line 55
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 56
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 57
    :cond_a
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 58
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_b

    .line 59
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 60
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 61
    :cond_b
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessage_:Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 62
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessageBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_c

    .line 63
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 64
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 65
    :cond_c
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessage_:Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 66
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessageBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_d

    .line 67
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 68
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessageBuilder_:Lcom/google/protobuf/C0;

    .line 69
    :cond_d
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 70
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessageBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_e

    .line 71
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 72
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessageBuilder_:Lcom/google/protobuf/C0;

    .line 73
    :cond_e
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessage_:Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 74
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessageBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_f

    .line 75
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 76
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 77
    :cond_f
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->error_:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 78
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_10

    .line 79
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 80
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorBuilder_:Lcom/google/protobuf/C0;

    .line 81
    :cond_10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessage_:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 82
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessageBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_11

    .line 83
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 84
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessageBuilder_:Lcom/google/protobuf/C0;

    :cond_11
    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearAuthenticationToken()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getAuthenticationToken()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->authenticationToken_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x5

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearClientUpdatesConfigMessage()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x1001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessage_:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessageBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessageBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearConnectionState()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x4001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionState_:Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionStateBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionStateBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearContentItemsChangedNotificationMessage()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x401

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessage_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearDeviceInfoMessage()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x801

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessage_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessageBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessageBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearError()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x400001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->error_:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorBuilder_:Lcom/google/protobuf/C0;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorBuilder_:Lcom/google/protobuf/C0;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public clearErrorCode()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorCode_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearGetStateMessage()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x200001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessage_:Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public clearGetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x8001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public clearGetVolumeResultMessage()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x10001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public clearNotificationMessage()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x201

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessage_:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearPlaybackQueueRequest()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x2001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequest_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequestBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequestBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearPlayerClientParticipantsUpdateMessage()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x800001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessage_:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public clearReplyIdentifier()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getReplyIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->replyIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x3

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearSendCommandMessage()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x41

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessageBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessageBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearSendCommandResultMessage()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x81

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearSetDefaultSupportedCommandsMessage()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x100001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessageBuilder_:Lcom/google/protobuf/C0;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessageBuilder_:Lcom/google/protobuf/C0;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public clearSetStateMessage()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x101

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearSetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x20001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public clearTimestamp()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->timestamp_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearType()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->type_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearUniqueIdentifier()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUniqueIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x21

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearUpdateContentItemMessage()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x80001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessage_:Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessageBuilder_:Lcom/google/protobuf/C0;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessageBuilder_:Lcom/google/protobuf/C0;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public clearVolumeDidChangeMessage()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x40001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessage_:Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getAuthenticationToken()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->authenticationToken_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->authenticationToken_:Ljava/lang/Object;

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

.method public getAuthenticationTokenBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->authenticationToken_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->authenticationToken_:Ljava/lang/Object;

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

.method public getClientUpdatesConfigMessage()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessage_:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getClientUpdatesConfigMessageBuilder()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x1000

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getClientUpdatesConfigMessageFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getClientUpdatesConfigMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessageBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessage_:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getConnectionState()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionStateBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionState_:Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getConnectionStateBuilder()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x4000

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getConnectionStateFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getConnectionStateOrBuilder()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionStateBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionState_:Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getContentItemsChangedNotificationMessage()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessage_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getContentItemsChangedNotificationMessageBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x400

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getContentItemsChangedNotificationMessageFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getContentItemsChangedNotificationMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessageBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessage_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRMediaRemoteMessageProto;->internal_static_MediaRemoteMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDeviceInfoMessage()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessage_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getDeviceInfoMessageBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x800

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getDeviceInfoMessageFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getDeviceInfoMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessageBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessage_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getError()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->error_:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getErrorBuilder()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x400000

    .line 4
    .line 5
    or-int/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getErrorFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 20
    .line 21
    return-object p0
.end method

.method public getErrorCode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorCode_:I

    .line 2
    .line 3
    return p0
.end method

.method public getErrorOrBuilder()Lcom/apple/android/music/remoteclient/generated/ErrorProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->error_:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getGetStateMessage()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessage_:Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getGetStateMessageBuilder()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x200000

    .line 4
    .line 5
    or-int/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getGetStateMessageFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf$Builder;

    .line 20
    .line 21
    return-object p0
.end method

.method public getGetStateMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessageBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessage_:Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getGetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getGetVolumeMessageBuilder()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, 0x8000

    .line 4
    .line 5
    .line 6
    or-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getGetVolumeMessageFieldBuilder()Lcom/google/protobuf/C0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf$Builder;

    .line 21
    .line 22
    return-object p0
.end method

.method public getGetVolumeMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessageBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getGetVolumeResultMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getGetVolumeResultMessageBuilder()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x10000

    .line 4
    .line 5
    or-int/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getGetVolumeResultMessageFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf$Builder;

    .line 20
    .line 21
    return-object p0
.end method

.method public getGetVolumeResultMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessageBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getNotificationMessage()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessage_:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getNotificationMessageBuilder()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x200

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getNotificationMessageFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getNotificationMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessageBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessage_:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getPlaybackQueueRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequestBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequest_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getPlaybackQueueRequestBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x2000

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getPlaybackQueueRequestFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getPlaybackQueueRequestOrBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequestBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequest_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getPlayerClientParticipantsUpdateMessage()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessage_:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getPlayerClientParticipantsUpdateMessageBuilder()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x800000

    .line 4
    .line 5
    or-int/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getPlayerClientParticipantsUpdateMessageFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf$Builder;

    .line 20
    .line 21
    return-object p0
.end method

.method public getPlayerClientParticipantsUpdateMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessageBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessage_:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getReplyIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->replyIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->replyIdentifier_:Ljava/lang/Object;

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

.method public getReplyIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->replyIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->replyIdentifier_:Ljava/lang/Object;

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

.method public getSendCommandMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getSendCommandMessageBuilder()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x40

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSendCommandMessageFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getSendCommandMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessageBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getSendCommandResultMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getSendCommandResultMessageBuilder()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x80

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSendCommandResultMessageFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getSendCommandResultMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessageBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getSetDefaultSupportedCommandsMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getSetDefaultSupportedCommandsMessageBuilder()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x100000

    .line 4
    .line 5
    or-int/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetDefaultSupportedCommandsMessageFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    .line 20
    .line 21
    return-object p0
.end method

.method public getSetDefaultSupportedCommandsMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessageBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getSetStateMessageBuilder()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x100

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetStateMessageFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getSetStateMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessageBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getSetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getSetVolumeMessageBuilder()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x20000

    .line 4
    .line 5
    or-int/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetVolumeMessageFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf$Builder;

    .line 20
    .line 21
    return-object p0
.end method

.method public getSetVolumeMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessageBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getTimestamp()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->timestamp_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getType()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->type_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;->MediaRemoteMessageType_Unknown:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getUniqueIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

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

.method public getUniqueIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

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

.method public getUpdateContentItemMessage()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessage_:Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getUpdateContentItemMessageBuilder()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x80000

    .line 4
    .line 5
    or-int/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getUpdateContentItemMessageFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf$Builder;

    .line 20
    .line 21
    return-object p0
.end method

.method public getUpdateContentItemMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessageBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessage_:Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getVolumeDidChangeMessage()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessage_:Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getVolumeDidChangeMessageBuilder()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x40000

    .line 4
    .line 5
    or-int/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeDidChangeMessageFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf$Builder;

    .line 20
    .line 21
    return-object p0
.end method

.method public getVolumeDidChangeMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessageBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessage_:Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public hasAuthenticationToken()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasClientUpdatesConfigMessage()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasConnectionState()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasContentItemsChangedNotificationMessage()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasDeviceInfoMessage()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasError()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasErrorCode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasGetStateMessage()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasGetVolumeMessage()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasGetVolumeResultMessage()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasNotificationMessage()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasPlaybackQueueRequest()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasPlayerClientParticipantsUpdateMessage()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasReplyIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasSendCommandMessage()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasSendCommandResultMessage()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasSetDefaultSupportedCommandsMessage()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasSetStateMessage()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasSetVolumeMessage()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasTimestamp()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasType()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasUniqueIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasUpdateContentItemMessage()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public hasVolumeDidChangeMessage()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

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

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRMediaRemoteMessageProto;->internal_static_MediaRemoteMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->hasSendCommandMessage()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSendCommandMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->isInitialized()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    return v1

    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->hasSendCommandResultMessage()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSendCommandResultMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;->isInitialized()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    return v1

    .line 36
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->hasSetStateMessage()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->isInitialized()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    return v1

    .line 53
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->hasSetDefaultSupportedCommandsMessage()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetDefaultSupportedCommandsMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->isInitialized()Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-nez p0, :cond_3

    .line 68
    .line 69
    return v1

    .line 70
    :cond_3
    const/4 p0, 0x1

    .line 71
    return p0
.end method

.method public mergeClientUpdatesConfigMessage(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit16 v0, v0, 0x1000

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessage_:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getClientUpdatesConfigMessageBuilder()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessage_:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit16 p1, p1, 0x1000

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeConnectionState(Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionStateBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit16 v0, v0, 0x4000

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionState_:Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getConnectionStateBuilder()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionState_:Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit16 p1, p1, 0x4000

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeContentItemsChangedNotificationMessage(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit16 v0, v0, 0x400

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessage_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getContentItemsChangedNotificationMessageBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessage_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit16 p1, p1, 0x400

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeDeviceInfoMessage(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit16 v0, v0, 0x800

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessage_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getDeviceInfoMessageBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessage_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit16 p1, p1, 0x800

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeError(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    const/high16 v1, 0x400000

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->error_:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getErrorBuilder()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->error_:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 37
    .line 38
    or-int/2addr p1, v1

    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasType()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getType()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setType(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 13
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasReplyIdentifier()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 14
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->replyIdentifier_:Ljava/lang/Object;

    .line 15
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasAuthenticationToken()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 18
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->authenticationToken_:Ljava/lang/Object;

    .line 19
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasErrorCode()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getErrorCode()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setErrorCode(I)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 23
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasTimestamp()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getTimestamp()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setTimestamp(J)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 25
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasUniqueIdentifier()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 26
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 27
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 28
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 29
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSendCommandMessage()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSendCommandMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeSendCommandMessage(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 31
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSendCommandResultMessage()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSendCommandResultMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeSendCommandResultMessage(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 33
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetStateMessage()Z

    move-result v0

    if-eqz v0, :cond_9

    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeSetStateMessage(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 35
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasNotificationMessage()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getNotificationMessage()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeNotificationMessage(Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 37
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasContentItemsChangedNotificationMessage()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getContentItemsChangedNotificationMessage()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeContentItemsChangedNotificationMessage(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 39
    :cond_b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasDeviceInfoMessage()Z

    move-result v0

    if-eqz v0, :cond_c

    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getDeviceInfoMessage()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeDeviceInfoMessage(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 41
    :cond_c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasClientUpdatesConfigMessage()Z

    move-result v0

    if-eqz v0, :cond_d

    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getClientUpdatesConfigMessage()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeClientUpdatesConfigMessage(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 43
    :cond_d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasPlaybackQueueRequest()Z

    move-result v0

    if-eqz v0, :cond_e

    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getPlaybackQueueRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergePlaybackQueueRequest(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 45
    :cond_e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasConnectionState()Z

    move-result v0

    if-eqz v0, :cond_f

    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getConnectionState()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeConnectionState(Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 47
    :cond_f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasGetVolumeMessage()Z

    move-result v0

    if-eqz v0, :cond_10

    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeGetVolumeMessage(Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 49
    :cond_10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasGetVolumeResultMessage()Z

    move-result v0

    if-eqz v0, :cond_11

    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetVolumeResultMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeGetVolumeResultMessage(Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 51
    :cond_11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetVolumeMessage()Z

    move-result v0

    if-eqz v0, :cond_12

    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeSetVolumeMessage(Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 53
    :cond_12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasVolumeDidChangeMessage()Z

    move-result v0

    if-eqz v0, :cond_13

    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getVolumeDidChangeMessage()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeVolumeDidChangeMessage(Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 55
    :cond_13
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasUpdateContentItemMessage()Z

    move-result v0

    if-eqz v0, :cond_14

    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUpdateContentItemMessage()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeUpdateContentItemMessage(Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 57
    :cond_14
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetDefaultSupportedCommandsMessage()Z

    move-result v0

    if-eqz v0, :cond_15

    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetDefaultSupportedCommandsMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeSetDefaultSupportedCommandsMessage(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 59
    :cond_15
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasGetStateMessage()Z

    move-result v0

    if-eqz v0, :cond_16

    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetStateMessage()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeGetStateMessage(Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 61
    :cond_16
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasError()Z

    move-result v0

    if-eqz v0, :cond_17

    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getError()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeError(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 63
    :cond_17
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasPlayerClientParticipantsUpdateMessage()Z

    move-result v0

    if-eqz v0, :cond_18

    .line 64
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getPlayerClientParticipantsUpdateMessage()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergePlayerClientParticipantsUpdateMessage(Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 65
    :cond_18
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 66
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 67
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_2

    .line 68
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    sparse-switch v1, :sswitch_data_0

    .line 69
    invoke-super {p0, p1, p2, v1}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    move-result v1

    if-nez v1, :cond_0

    :sswitch_0
    move v0, v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_2

    :catch_0
    move-exception p1

    goto/16 :goto_1

    .line 70
    :sswitch_1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getPlayerClientParticipantsUpdateMessageFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 71
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 72
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x800000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 73
    :sswitch_2
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getErrorFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 74
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 75
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x400000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 76
    :sswitch_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 77
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x20

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 78
    :sswitch_4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetDefaultSupportedCommandsMessageFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 79
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 80
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x100000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 81
    :sswitch_5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getUpdateContentItemMessageFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 82
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 83
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x80000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 84
    :sswitch_6
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeDidChangeMessageFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 85
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 86
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x40000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 87
    :sswitch_7
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetVolumeMessageFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 88
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 89
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x20000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 90
    :sswitch_8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getGetVolumeResultMessageFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 91
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 92
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x10000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 93
    :sswitch_9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getGetVolumeMessageFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 94
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 95
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const v2, 0x8000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 96
    :sswitch_a
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getConnectionStateFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 97
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 98
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x4000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 99
    :sswitch_b
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getPlaybackQueueRequestFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 100
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 101
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x2000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 102
    :sswitch_c
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getClientUpdatesConfigMessageFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 103
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 104
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x1000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 105
    :sswitch_d
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getDeviceInfoMessageFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 106
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 107
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x800

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 108
    :sswitch_e
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getContentItemsChangedNotificationMessageFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 109
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 110
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x400

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 111
    :sswitch_f
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getNotificationMessageFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 112
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 113
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x200

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 114
    :sswitch_10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetStateMessageFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 115
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 116
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x100

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 117
    :sswitch_11
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getGetStateMessageFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 118
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 119
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x200000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 120
    :sswitch_12
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSendCommandResultMessageFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 121
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 122
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x80

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 123
    :sswitch_13
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSendCommandMessageFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 124
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 125
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x40

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 126
    :sswitch_14
    invoke-virtual {p1}, Lcom/google/protobuf/i;->H()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->timestamp_:J

    .line 127
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x10

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 128
    :sswitch_15
    invoke-virtual {p1}, Lcom/google/protobuf/i;->G()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorCode_:I

    .line 129
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 130
    :sswitch_16
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->authenticationToken_:Ljava/lang/Object;

    .line 131
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 132
    :sswitch_17
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->replyIdentifier_:Ljava/lang/Object;

    .line 133
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 134
    :sswitch_18
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 135
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    move-result-object v3

    if-nez v3, :cond_1

    .line 136
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 137
    :cond_1
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->type_:I

    .line 138
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 139
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 140
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 141
    throw p1

    .line 142
    :cond_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0x8 -> :sswitch_18
        0x12 -> :sswitch_17
        0x1a -> :sswitch_16
        0x20 -> :sswitch_15
        0x28 -> :sswitch_14
        0x32 -> :sswitch_13
        0x3a -> :sswitch_12
        0x42 -> :sswitch_11
        0x4a -> :sswitch_10
        0x82 -> :sswitch_f
        0x8a -> :sswitch_e
        0xa2 -> :sswitch_d
        0xaa -> :sswitch_c
        0x12a -> :sswitch_b
        0x152 -> :sswitch_a
        0x1aa -> :sswitch_9
        0x1b2 -> :sswitch_8
        0x1ba -> :sswitch_7
        0x1c2 -> :sswitch_6
        0x1e2 -> :sswitch_5
        0x25a -> :sswitch_4
        0x2aa -> :sswitch_3
        0x2ea -> :sswitch_2
        0x33a -> :sswitch_1
    .end sparse-switch
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public mergeGetStateMessage(Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    const/high16 v1, 0x200000

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessage_:Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getGetStateMessageBuilder()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf$Builder;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessage_:Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 37
    .line 38
    or-int/2addr p1, v1

    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeGetVolumeMessage(Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    const v1, 0x8000

    .line 4
    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    and-int/2addr v0, v1

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-eq v0, v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getGetVolumeMessageBuilder()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf$Builder;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf$Builder;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 38
    .line 39
    or-int/2addr p1, v1

    .line 40
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 43
    .line 44
    .line 45
    return-object p0
.end method

.method public mergeGetVolumeResultMessage(Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    const/high16 v1, 0x10000

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getGetVolumeResultMessageBuilder()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf$Builder;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 37
    .line 38
    or-int/2addr p1, v1

    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeNotificationMessage(Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit16 v0, v0, 0x200

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessage_:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getNotificationMessageBuilder()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessage_:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit16 p1, p1, 0x200

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergePlaybackQueueRequest(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequestBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit16 v0, v0, 0x2000

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequest_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getPlaybackQueueRequestBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequest_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit16 p1, p1, 0x2000

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergePlayerClientParticipantsUpdateMessage(Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    const/high16 v1, 0x800000

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessage_:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getPlayerClientParticipantsUpdateMessageBuilder()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf$Builder;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessage_:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 37
    .line 38
    or-int/2addr p1, v1

    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeSendCommandMessage(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x40

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSendCommandMessageBuilder()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit8 p1, p1, 0x40

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeSendCommandResultMessage(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit16 v0, v0, 0x80

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSendCommandResultMessageBuilder()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit16 p1, p1, 0x80

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeSetDefaultSupportedCommandsMessage(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    const/high16 v1, 0x100000

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetDefaultSupportedCommandsMessageBuilder()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 37
    .line 38
    or-int/2addr p1, v1

    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeSetStateMessage(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit16 v0, v0, 0x100

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetStateMessageBuilder()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit16 p1, p1, 0x100

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeSetVolumeMessage(Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    const/high16 v1, 0x20000

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getSetVolumeMessageBuilder()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf$Builder;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 37
    .line 38
    or-int/2addr p1, v1

    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public mergeUpdateContentItemMessage(Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    const/high16 v1, 0x80000

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessage_:Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getUpdateContentItemMessageBuilder()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf$Builder;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessage_:Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 37
    .line 38
    or-int/2addr p1, v1

    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeVolumeDidChangeMessage(Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessageBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    const/high16 v1, 0x40000

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessage_:Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeDidChangeMessageBuilder()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf$Builder;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessage_:Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 37
    .line 38
    or-int/2addr p1, v1

    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public setAuthenticationToken(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->authenticationToken_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAuthenticationTokenBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->authenticationToken_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setClientUpdatesConfigMessage(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessage_:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x1000

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setClientUpdatesConfigMessage(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->clientUpdatesConfigMessage_:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x1000

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setConnectionState(Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionStateBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionState_:Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x4000

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setConnectionState(Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionStateBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->connectionState_:Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x4000

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setContentItemsChangedNotificationMessage(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessage_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x400

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setContentItemsChangedNotificationMessage(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->contentItemsChangedNotificationMessage_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x400

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setDeviceInfoMessage(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessage_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x800

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setDeviceInfoMessage(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->deviceInfoMessage_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x800

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setError(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->error_:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x400000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setError(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->error_:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x400000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setErrorCode(I)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->errorCode_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setGetStateMessage(Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessage_:Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x200000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setGetStateMessage(Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getStateMessage_:Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x200000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setGetVolumeMessage(Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const v0, 0x8000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setGetVolumeMessage(Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const v0, 0x8000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setGetVolumeResultMessage(Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x10000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setGetVolumeResultMessage(Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->getVolumeResultMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x10000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setNotificationMessage(Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessage_:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x200

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setNotificationMessage(Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->notificationMessage_:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x200

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setPlaybackQueueRequest(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequestBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequest_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x2000

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setPlaybackQueueRequest(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequestBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playbackQueueRequest_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x2000

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setPlayerClientParticipantsUpdateMessage(Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessage_:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x800000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setPlayerClientParticipantsUpdateMessage(Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->playerClientParticipantsUpdateMessage_:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x800000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setReplyIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->replyIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setReplyIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->replyIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSendCommandMessage(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x40

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setSendCommandMessage(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x40

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setSendCommandResultMessage(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x80

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setSendCommandResultMessage(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->sendCommandResultMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x80

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setSetDefaultSupportedCommandsMessage(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x100000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setSetDefaultSupportedCommandsMessage(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setDefaultSupportedCommandsMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x100000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setSetStateMessage(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x100

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setSetStateMessage(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setStateMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x100

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setSetVolumeMessage(Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x20000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setSetVolumeMessage(Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x20000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setTimestamp(J)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->timestamp_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x10

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setType(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->type_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setUniqueIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setUniqueIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setUpdateContentItemMessage(Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessage_:Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x80000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setUpdateContentItemMessage(Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->updateContentItemMessage_:Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x80000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setVolumeDidChangeMessage(Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessage_:Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x40000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setVolumeDidChangeMessage(Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessageBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->volumeDidChangeMessage_:Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    const/high16 v0, 0x40000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method
