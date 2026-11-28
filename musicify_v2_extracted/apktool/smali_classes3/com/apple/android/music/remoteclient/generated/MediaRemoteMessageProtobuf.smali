.class public final Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    }
.end annotation


# static fields
.field public static final AUTHENTICATIONTOKEN_FIELD_NUMBER:I = 0x3

.field public static final CLIENTUPDATESCONFIGMESSAGE_FIELD_NUMBER:I = 0x15

.field public static final CONNECTIONSTATE_FIELD_NUMBER:I = 0x2a

.field public static final CONTENTITEMSCHANGEDNOTIFICATIONMESSAGE_FIELD_NUMBER:I = 0x11

.field private static final DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

.field public static final DEVICEINFOMESSAGE_FIELD_NUMBER:I = 0x14

.field public static final ERRORCODE_FIELD_NUMBER:I = 0x4

.field public static final ERROR_FIELD_NUMBER:I = 0x5d

.field public static final GETSTATEMESSAGE_FIELD_NUMBER:I = 0x8

.field public static final GETVOLUMEMESSAGE_FIELD_NUMBER:I = 0x35

.field public static final GETVOLUMERESULTMESSAGE_FIELD_NUMBER:I = 0x36

.field public static final NOTIFICATIONMESSAGE_FIELD_NUMBER:I = 0x10

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PLAYBACKQUEUEREQUEST_FIELD_NUMBER:I = 0x25

.field public static final PLAYERCLIENTPARTICIPANTSUPDATEMESSAGE_FIELD_NUMBER:I = 0x67

.field public static final REPLYIDENTIFIER_FIELD_NUMBER:I = 0x2

.field public static final SENDCOMMANDMESSAGE_FIELD_NUMBER:I = 0x6

.field public static final SENDCOMMANDRESULTMESSAGE_FIELD_NUMBER:I = 0x7

.field public static final SETDEFAULTSUPPORTEDCOMMANDSMESSAGE_FIELD_NUMBER:I = 0x4b

.field public static final SETSTATEMESSAGE_FIELD_NUMBER:I = 0x9

.field public static final SETVOLUMEMESSAGE_FIELD_NUMBER:I = 0x37

.field public static final TIMESTAMP_FIELD_NUMBER:I = 0x5

.field public static final TYPE_FIELD_NUMBER:I = 0x1

.field public static final UNIQUEIDENTIFIER_FIELD_NUMBER:I = 0x55

.field public static final UPDATECONTENTITEMMESSAGE_FIELD_NUMBER:I = 0x3c

.field public static final VOLUMEDIDCHANGEMESSAGE_FIELD_NUMBER:I = 0x38

.field private static final serialVersionUID:J


# instance fields
.field private volatile authenticationToken_:Ljava/lang/Object;

.field private bitField0_:I

.field private clientUpdatesConfigMessage_:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

.field private connectionState_:Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

.field private contentItemsChangedNotificationMessage_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

.field private deviceInfoMessage_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

.field private errorCode_:I

.field private error_:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

.field private getStateMessage_:Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

.field private getVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

.field private getVolumeResultMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

.field private memoizedIsInitialized:B

.field private notificationMessage_:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

.field private playbackQueueRequest_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

.field private playerClientParticipantsUpdateMessage_:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

.field private volatile replyIdentifier_:Ljava/lang/Object;

.field private sendCommandMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

.field private sendCommandResultMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

.field private setDefaultSupportedCommandsMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

.field private setStateMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

.field private setVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

.field private timestamp_:J

.field private type_:I

.field private volatile uniqueIdentifier_:Ljava/lang/Object;

.field private updateContentItemMessage_:Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

.field private volumeDidChangeMessage_:Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 4

    .line 10
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    const/4 v0, 0x0

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->type_:I

    .line 12
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->replyIdentifier_:Ljava/lang/Object;

    .line 13
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->authenticationToken_:Ljava/lang/Object;

    .line 14
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->errorCode_:I

    const-wide/16 v2, 0x0

    .line 15
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->timestamp_:J

    .line 16
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

    const/4 v2, -0x1

    .line 17
    iput-byte v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->memoizedIsInitialized:B

    .line 18
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->type_:I

    .line 19
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->replyIdentifier_:Ljava/lang/Object;

    .line 20
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->authenticationToken_:Ljava/lang/Object;

    .line 21
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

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
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->type_:I

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->replyIdentifier_:Ljava/lang/Object;

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->authenticationToken_:Ljava/lang/Object;

    .line 6
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->errorCode_:I

    const-wide/16 v1, 0x0

    .line 7
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->timestamp_:J

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

    const/4 p1, -0x1

    .line 9
    iput-byte p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method public static bridge synthetic A(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic B(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->updateContentItemMessage_:Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic C(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->volumeDidChangeMessage_:Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->authenticationToken_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$000()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 2
    .line 3
    return v0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->replyIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->authenticationToken_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->clientUpdatesConfigMessage_:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRMediaRemoteMessageProto;->internal_static_MediaRemoteMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->connectionState_:Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->contentItemsChangedNotificationMessage_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic j(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->deviceInfoMessage_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->errorCode_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic l(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->error_:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic m(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getStateMessage_:Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static newBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic o(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getVolumeResultMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic p(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->notificationMessage_:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic q(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->playbackQueueRequest_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic r(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->playerClientParticipantsUpdateMessage_:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic s(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->replyIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic t(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->sendCommandMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic u(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->sendCommandResultMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic v(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->setDefaultSupportedCommandsMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic w(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->setStateMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic x(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->setVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic y(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->timestamp_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic z(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->type_:I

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
    instance-of v1, p1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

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
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasType()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasType()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasType()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->type_:I

    .line 35
    .line 36
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->type_:I

    .line 37
    .line 38
    if-eq v1, v2, :cond_3

    .line 39
    .line 40
    return v3

    .line 41
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasReplyIdentifier()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasReplyIdentifier()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasReplyIdentifier()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_5

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getReplyIdentifier()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getReplyIdentifier()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-nez v1, :cond_5

    .line 71
    .line 72
    return v3

    .line 73
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasAuthenticationToken()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasAuthenticationToken()Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eq v1, v2, :cond_6

    .line 82
    .line 83
    return v3

    .line 84
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasAuthenticationToken()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_7

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getAuthenticationToken()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getAuthenticationToken()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-nez v1, :cond_7

    .line 103
    .line 104
    return v3

    .line 105
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasErrorCode()Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasErrorCode()Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eq v1, v2, :cond_8

    .line 114
    .line 115
    return v3

    .line 116
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasErrorCode()Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-eqz v1, :cond_9

    .line 121
    .line 122
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getErrorCode()I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getErrorCode()I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-eq v1, v2, :cond_9

    .line 131
    .line 132
    return v3

    .line 133
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasTimestamp()Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasTimestamp()Z

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    if-eq v1, v2, :cond_a

    .line 142
    .line 143
    return v3

    .line 144
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasTimestamp()Z

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    if-eqz v1, :cond_b

    .line 149
    .line 150
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getTimestamp()J

    .line 151
    .line 152
    .line 153
    move-result-wide v1

    .line 154
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getTimestamp()J

    .line 155
    .line 156
    .line 157
    move-result-wide v4

    .line 158
    cmp-long v1, v1, v4

    .line 159
    .line 160
    if-eqz v1, :cond_b

    .line 161
    .line 162
    return v3

    .line 163
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasUniqueIdentifier()Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasUniqueIdentifier()Z

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    if-eq v1, v2, :cond_c

    .line 172
    .line 173
    return v3

    .line 174
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasUniqueIdentifier()Z

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    if-eqz v1, :cond_d

    .line 179
    .line 180
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUniqueIdentifier()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUniqueIdentifier()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    if-nez v1, :cond_d

    .line 193
    .line 194
    return v3

    .line 195
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSendCommandMessage()Z

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSendCommandMessage()Z

    .line 200
    .line 201
    .line 202
    move-result v2

    .line 203
    if-eq v1, v2, :cond_e

    .line 204
    .line 205
    return v3

    .line 206
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSendCommandMessage()Z

    .line 207
    .line 208
    .line 209
    move-result v1

    .line 210
    if-eqz v1, :cond_f

    .line 211
    .line 212
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSendCommandMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSendCommandMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->equals(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v1

    .line 224
    if-nez v1, :cond_f

    .line 225
    .line 226
    return v3

    .line 227
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSendCommandResultMessage()Z

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSendCommandResultMessage()Z

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    if-eq v1, v2, :cond_10

    .line 236
    .line 237
    return v3

    .line 238
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSendCommandResultMessage()Z

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    if-eqz v1, :cond_11

    .line 243
    .line 244
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSendCommandResultMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSendCommandResultMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;->equals(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v1

    .line 256
    if-nez v1, :cond_11

    .line 257
    .line 258
    return v3

    .line 259
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetStateMessage()Z

    .line 260
    .line 261
    .line 262
    move-result v1

    .line 263
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetStateMessage()Z

    .line 264
    .line 265
    .line 266
    move-result v2

    .line 267
    if-eq v1, v2, :cond_12

    .line 268
    .line 269
    return v3

    .line 270
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetStateMessage()Z

    .line 271
    .line 272
    .line 273
    move-result v1

    .line 274
    if-eqz v1, :cond_13

    .line 275
    .line 276
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->equals(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    if-nez v1, :cond_13

    .line 289
    .line 290
    return v3

    .line 291
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasNotificationMessage()Z

    .line 292
    .line 293
    .line 294
    move-result v1

    .line 295
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasNotificationMessage()Z

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    if-eq v1, v2, :cond_14

    .line 300
    .line 301
    return v3

    .line 302
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasNotificationMessage()Z

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    if-eqz v1, :cond_15

    .line 307
    .line 308
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getNotificationMessage()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getNotificationMessage()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;->equals(Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v1

    .line 320
    if-nez v1, :cond_15

    .line 321
    .line 322
    return v3

    .line 323
    :cond_15
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasContentItemsChangedNotificationMessage()Z

    .line 324
    .line 325
    .line 326
    move-result v1

    .line 327
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasContentItemsChangedNotificationMessage()Z

    .line 328
    .line 329
    .line 330
    move-result v2

    .line 331
    if-eq v1, v2, :cond_16

    .line 332
    .line 333
    return v3

    .line 334
    :cond_16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasContentItemsChangedNotificationMessage()Z

    .line 335
    .line 336
    .line 337
    move-result v1

    .line 338
    if-eqz v1, :cond_17

    .line 339
    .line 340
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getContentItemsChangedNotificationMessage()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getContentItemsChangedNotificationMessage()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->equals(Ljava/lang/Object;)Z

    .line 349
    .line 350
    .line 351
    move-result v1

    .line 352
    if-nez v1, :cond_17

    .line 353
    .line 354
    return v3

    .line 355
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasDeviceInfoMessage()Z

    .line 356
    .line 357
    .line 358
    move-result v1

    .line 359
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasDeviceInfoMessage()Z

    .line 360
    .line 361
    .line 362
    move-result v2

    .line 363
    if-eq v1, v2, :cond_18

    .line 364
    .line 365
    return v3

    .line 366
    :cond_18
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasDeviceInfoMessage()Z

    .line 367
    .line 368
    .line 369
    move-result v1

    .line 370
    if-eqz v1, :cond_19

    .line 371
    .line 372
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getDeviceInfoMessage()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 373
    .line 374
    .line 375
    move-result-object v1

    .line 376
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getDeviceInfoMessage()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->equals(Ljava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    move-result v1

    .line 384
    if-nez v1, :cond_19

    .line 385
    .line 386
    return v3

    .line 387
    :cond_19
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasClientUpdatesConfigMessage()Z

    .line 388
    .line 389
    .line 390
    move-result v1

    .line 391
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasClientUpdatesConfigMessage()Z

    .line 392
    .line 393
    .line 394
    move-result v2

    .line 395
    if-eq v1, v2, :cond_1a

    .line 396
    .line 397
    return v3

    .line 398
    :cond_1a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasClientUpdatesConfigMessage()Z

    .line 399
    .line 400
    .line 401
    move-result v1

    .line 402
    if-eqz v1, :cond_1b

    .line 403
    .line 404
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getClientUpdatesConfigMessage()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 405
    .line 406
    .line 407
    move-result-object v1

    .line 408
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getClientUpdatesConfigMessage()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 409
    .line 410
    .line 411
    move-result-object v2

    .line 412
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->equals(Ljava/lang/Object;)Z

    .line 413
    .line 414
    .line 415
    move-result v1

    .line 416
    if-nez v1, :cond_1b

    .line 417
    .line 418
    return v3

    .line 419
    :cond_1b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasPlaybackQueueRequest()Z

    .line 420
    .line 421
    .line 422
    move-result v1

    .line 423
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasPlaybackQueueRequest()Z

    .line 424
    .line 425
    .line 426
    move-result v2

    .line 427
    if-eq v1, v2, :cond_1c

    .line 428
    .line 429
    return v3

    .line 430
    :cond_1c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasPlaybackQueueRequest()Z

    .line 431
    .line 432
    .line 433
    move-result v1

    .line 434
    if-eqz v1, :cond_1d

    .line 435
    .line 436
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getPlaybackQueueRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 437
    .line 438
    .line 439
    move-result-object v1

    .line 440
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getPlaybackQueueRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 441
    .line 442
    .line 443
    move-result-object v2

    .line 444
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->equals(Ljava/lang/Object;)Z

    .line 445
    .line 446
    .line 447
    move-result v1

    .line 448
    if-nez v1, :cond_1d

    .line 449
    .line 450
    return v3

    .line 451
    :cond_1d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasConnectionState()Z

    .line 452
    .line 453
    .line 454
    move-result v1

    .line 455
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasConnectionState()Z

    .line 456
    .line 457
    .line 458
    move-result v2

    .line 459
    if-eq v1, v2, :cond_1e

    .line 460
    .line 461
    return v3

    .line 462
    :cond_1e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasConnectionState()Z

    .line 463
    .line 464
    .line 465
    move-result v1

    .line 466
    if-eqz v1, :cond_1f

    .line 467
    .line 468
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getConnectionState()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 469
    .line 470
    .line 471
    move-result-object v1

    .line 472
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getConnectionState()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 473
    .line 474
    .line 475
    move-result-object v2

    .line 476
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;->equals(Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    move-result v1

    .line 480
    if-nez v1, :cond_1f

    .line 481
    .line 482
    return v3

    .line 483
    :cond_1f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasGetVolumeMessage()Z

    .line 484
    .line 485
    .line 486
    move-result v1

    .line 487
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasGetVolumeMessage()Z

    .line 488
    .line 489
    .line 490
    move-result v2

    .line 491
    if-eq v1, v2, :cond_20

    .line 492
    .line 493
    return v3

    .line 494
    :cond_20
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasGetVolumeMessage()Z

    .line 495
    .line 496
    .line 497
    move-result v1

    .line 498
    if-eqz v1, :cond_21

    .line 499
    .line 500
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 501
    .line 502
    .line 503
    move-result-object v1

    .line 504
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 505
    .line 506
    .line 507
    move-result-object v2

    .line 508
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;->equals(Ljava/lang/Object;)Z

    .line 509
    .line 510
    .line 511
    move-result v1

    .line 512
    if-nez v1, :cond_21

    .line 513
    .line 514
    return v3

    .line 515
    :cond_21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasGetVolumeResultMessage()Z

    .line 516
    .line 517
    .line 518
    move-result v1

    .line 519
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasGetVolumeResultMessage()Z

    .line 520
    .line 521
    .line 522
    move-result v2

    .line 523
    if-eq v1, v2, :cond_22

    .line 524
    .line 525
    return v3

    .line 526
    :cond_22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasGetVolumeResultMessage()Z

    .line 527
    .line 528
    .line 529
    move-result v1

    .line 530
    if-eqz v1, :cond_23

    .line 531
    .line 532
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetVolumeResultMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 533
    .line 534
    .line 535
    move-result-object v1

    .line 536
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetVolumeResultMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 537
    .line 538
    .line 539
    move-result-object v2

    .line 540
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;->equals(Ljava/lang/Object;)Z

    .line 541
    .line 542
    .line 543
    move-result v1

    .line 544
    if-nez v1, :cond_23

    .line 545
    .line 546
    return v3

    .line 547
    :cond_23
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetVolumeMessage()Z

    .line 548
    .line 549
    .line 550
    move-result v1

    .line 551
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetVolumeMessage()Z

    .line 552
    .line 553
    .line 554
    move-result v2

    .line 555
    if-eq v1, v2, :cond_24

    .line 556
    .line 557
    return v3

    .line 558
    :cond_24
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetVolumeMessage()Z

    .line 559
    .line 560
    .line 561
    move-result v1

    .line 562
    if-eqz v1, :cond_25

    .line 563
    .line 564
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 565
    .line 566
    .line 567
    move-result-object v1

    .line 568
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 569
    .line 570
    .line 571
    move-result-object v2

    .line 572
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;->equals(Ljava/lang/Object;)Z

    .line 573
    .line 574
    .line 575
    move-result v1

    .line 576
    if-nez v1, :cond_25

    .line 577
    .line 578
    return v3

    .line 579
    :cond_25
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasVolumeDidChangeMessage()Z

    .line 580
    .line 581
    .line 582
    move-result v1

    .line 583
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasVolumeDidChangeMessage()Z

    .line 584
    .line 585
    .line 586
    move-result v2

    .line 587
    if-eq v1, v2, :cond_26

    .line 588
    .line 589
    return v3

    .line 590
    :cond_26
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasVolumeDidChangeMessage()Z

    .line 591
    .line 592
    .line 593
    move-result v1

    .line 594
    if-eqz v1, :cond_27

    .line 595
    .line 596
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getVolumeDidChangeMessage()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 597
    .line 598
    .line 599
    move-result-object v1

    .line 600
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getVolumeDidChangeMessage()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 601
    .line 602
    .line 603
    move-result-object v2

    .line 604
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;->equals(Ljava/lang/Object;)Z

    .line 605
    .line 606
    .line 607
    move-result v1

    .line 608
    if-nez v1, :cond_27

    .line 609
    .line 610
    return v3

    .line 611
    :cond_27
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasUpdateContentItemMessage()Z

    .line 612
    .line 613
    .line 614
    move-result v1

    .line 615
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasUpdateContentItemMessage()Z

    .line 616
    .line 617
    .line 618
    move-result v2

    .line 619
    if-eq v1, v2, :cond_28

    .line 620
    .line 621
    return v3

    .line 622
    :cond_28
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasUpdateContentItemMessage()Z

    .line 623
    .line 624
    .line 625
    move-result v1

    .line 626
    if-eqz v1, :cond_29

    .line 627
    .line 628
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUpdateContentItemMessage()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 629
    .line 630
    .line 631
    move-result-object v1

    .line 632
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUpdateContentItemMessage()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 633
    .line 634
    .line 635
    move-result-object v2

    .line 636
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;->equals(Ljava/lang/Object;)Z

    .line 637
    .line 638
    .line 639
    move-result v1

    .line 640
    if-nez v1, :cond_29

    .line 641
    .line 642
    return v3

    .line 643
    :cond_29
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetDefaultSupportedCommandsMessage()Z

    .line 644
    .line 645
    .line 646
    move-result v1

    .line 647
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetDefaultSupportedCommandsMessage()Z

    .line 648
    .line 649
    .line 650
    move-result v2

    .line 651
    if-eq v1, v2, :cond_2a

    .line 652
    .line 653
    return v3

    .line 654
    :cond_2a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetDefaultSupportedCommandsMessage()Z

    .line 655
    .line 656
    .line 657
    move-result v1

    .line 658
    if-eqz v1, :cond_2b

    .line 659
    .line 660
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetDefaultSupportedCommandsMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 661
    .line 662
    .line 663
    move-result-object v1

    .line 664
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetDefaultSupportedCommandsMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 665
    .line 666
    .line 667
    move-result-object v2

    .line 668
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->equals(Ljava/lang/Object;)Z

    .line 669
    .line 670
    .line 671
    move-result v1

    .line 672
    if-nez v1, :cond_2b

    .line 673
    .line 674
    return v3

    .line 675
    :cond_2b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasGetStateMessage()Z

    .line 676
    .line 677
    .line 678
    move-result v1

    .line 679
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasGetStateMessage()Z

    .line 680
    .line 681
    .line 682
    move-result v2

    .line 683
    if-eq v1, v2, :cond_2c

    .line 684
    .line 685
    return v3

    .line 686
    :cond_2c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasGetStateMessage()Z

    .line 687
    .line 688
    .line 689
    move-result v1

    .line 690
    if-eqz v1, :cond_2d

    .line 691
    .line 692
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetStateMessage()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 693
    .line 694
    .line 695
    move-result-object v1

    .line 696
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetStateMessage()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 697
    .line 698
    .line 699
    move-result-object v2

    .line 700
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;->equals(Ljava/lang/Object;)Z

    .line 701
    .line 702
    .line 703
    move-result v1

    .line 704
    if-nez v1, :cond_2d

    .line 705
    .line 706
    return v3

    .line 707
    :cond_2d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasError()Z

    .line 708
    .line 709
    .line 710
    move-result v1

    .line 711
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasError()Z

    .line 712
    .line 713
    .line 714
    move-result v2

    .line 715
    if-eq v1, v2, :cond_2e

    .line 716
    .line 717
    return v3

    .line 718
    :cond_2e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasError()Z

    .line 719
    .line 720
    .line 721
    move-result v1

    .line 722
    if-eqz v1, :cond_2f

    .line 723
    .line 724
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getError()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 725
    .line 726
    .line 727
    move-result-object v1

    .line 728
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getError()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 729
    .line 730
    .line 731
    move-result-object v2

    .line 732
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->equals(Ljava/lang/Object;)Z

    .line 733
    .line 734
    .line 735
    move-result v1

    .line 736
    if-nez v1, :cond_2f

    .line 737
    .line 738
    return v3

    .line 739
    :cond_2f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasPlayerClientParticipantsUpdateMessage()Z

    .line 740
    .line 741
    .line 742
    move-result v1

    .line 743
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasPlayerClientParticipantsUpdateMessage()Z

    .line 744
    .line 745
    .line 746
    move-result v2

    .line 747
    if-eq v1, v2, :cond_30

    .line 748
    .line 749
    return v3

    .line 750
    :cond_30
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasPlayerClientParticipantsUpdateMessage()Z

    .line 751
    .line 752
    .line 753
    move-result v1

    .line 754
    if-eqz v1, :cond_31

    .line 755
    .line 756
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getPlayerClientParticipantsUpdateMessage()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 757
    .line 758
    .line 759
    move-result-object v1

    .line 760
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getPlayerClientParticipantsUpdateMessage()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 761
    .line 762
    .line 763
    move-result-object v2

    .line 764
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;->equals(Ljava/lang/Object;)Z

    .line 765
    .line 766
    .line 767
    move-result v1

    .line 768
    if-nez v1, :cond_31

    .line 769
    .line 770
    return v3

    .line 771
    :cond_31
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 772
    .line 773
    .line 774
    move-result-object p0

    .line 775
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 776
    .line 777
    .line 778
    move-result-object p1

    .line 779
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 780
    .line 781
    .line 782
    move-result p0

    .line 783
    if-nez p0, :cond_32

    .line 784
    .line 785
    return v3

    .line 786
    :cond_32
    return v0
.end method

.method public getAuthenticationToken()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->authenticationToken_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->authenticationToken_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getAuthenticationTokenBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->authenticationToken_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->authenticationToken_:Ljava/lang/Object;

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
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->clientUpdatesConfigMessage_:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getClientUpdatesConfigMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->clientUpdatesConfigMessage_:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getConnectionState()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->connectionState_:Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getConnectionStateOrBuilder()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->connectionState_:Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getContentItemsChangedNotificationMessage()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->contentItemsChangedNotificationMessage_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getContentItemsChangedNotificationMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->contentItemsChangedNotificationMessage_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDeviceInfoMessage()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->deviceInfoMessage_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getDeviceInfoMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->deviceInfoMessage_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getError()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->error_:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getErrorCode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->errorCode_:I

    .line 2
    .line 3
    return p0
.end method

.method public getErrorOrBuilder()Lcom/apple/android/music/remoteclient/generated/ErrorProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->error_:Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getGetStateMessage()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getStateMessage_:Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getGetStateMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getStateMessage_:Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getGetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getGetVolumeMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getGetVolumeResultMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getVolumeResultMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getGetVolumeResultMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getVolumeResultMessage_:Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getNotificationMessage()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->notificationMessage_:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getNotificationMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->notificationMessage_:Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackQueueRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->playbackQueueRequest_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getPlaybackQueueRequestOrBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->playbackQueueRequest_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getPlayerClientParticipantsUpdateMessage()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->playerClientParticipantsUpdateMessage_:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getPlayerClientParticipantsUpdateMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->playerClientParticipantsUpdateMessage_:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getReplyIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->replyIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->replyIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getReplyIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->replyIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->replyIdentifier_:Ljava/lang/Object;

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
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->sendCommandMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getSendCommandMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->sendCommandMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getSendCommandResultMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->sendCommandResultMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getSendCommandResultMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->sendCommandResultMessage_:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getSerializedSize()I
    .locals 6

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->type_:I

    .line 14
    .line 15
    invoke-static {v1, v0}, Lcom/google/protobuf/k;->f(II)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    :goto_0
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    and-int/2addr v1, v2

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->replyIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-static {v2, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v0, v1

    .line 34
    :cond_2
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    and-int/2addr v1, v2

    .line 38
    if-eqz v1, :cond_3

    .line 39
    .line 40
    const/4 v1, 0x3

    .line 41
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->authenticationToken_:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-static {v1, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    add-int/2addr v0, v1

    .line 48
    :cond_3
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 49
    .line 50
    const/16 v3, 0x8

    .line 51
    .line 52
    and-int/2addr v1, v3

    .line 53
    if-eqz v1, :cond_4

    .line 54
    .line 55
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->errorCode_:I

    .line 56
    .line 57
    invoke-static {v2, v1}, Lcom/google/protobuf/k;->r(II)I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v0, v1

    .line 62
    :cond_4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 63
    .line 64
    const/16 v2, 0x10

    .line 65
    .line 66
    and-int/2addr v1, v2

    .line 67
    if-eqz v1, :cond_5

    .line 68
    .line 69
    const/4 v1, 0x5

    .line 70
    iget-wide v4, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->timestamp_:J

    .line 71
    .line 72
    invoke-static {v1, v4, v5}, Lcom/google/protobuf/k;->t(IJ)I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    add-int/2addr v0, v1

    .line 77
    :cond_5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 78
    .line 79
    and-int/lit8 v1, v1, 0x40

    .line 80
    .line 81
    if-eqz v1, :cond_6

    .line 82
    .line 83
    const/4 v1, 0x6

    .line 84
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSendCommandMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    invoke-static {v1, v4}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    add-int/2addr v0, v1

    .line 93
    :cond_6
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 94
    .line 95
    and-int/lit16 v1, v1, 0x80

    .line 96
    .line 97
    if-eqz v1, :cond_7

    .line 98
    .line 99
    const/4 v1, 0x7

    .line 100
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSendCommandResultMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-static {v1, v4}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    add-int/2addr v0, v1

    .line 109
    :cond_7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 110
    .line 111
    const/high16 v4, 0x200000

    .line 112
    .line 113
    and-int/2addr v1, v4

    .line 114
    if-eqz v1, :cond_8

    .line 115
    .line 116
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetStateMessage()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-static {v3, v1}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    add-int/2addr v0, v1

    .line 125
    :cond_8
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 126
    .line 127
    and-int/lit16 v1, v1, 0x100

    .line 128
    .line 129
    if-eqz v1, :cond_9

    .line 130
    .line 131
    const/16 v1, 0x9

    .line 132
    .line 133
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    invoke-static {v1, v3}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    add-int/2addr v0, v1

    .line 142
    :cond_9
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 143
    .line 144
    and-int/lit16 v1, v1, 0x200

    .line 145
    .line 146
    if-eqz v1, :cond_a

    .line 147
    .line 148
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getNotificationMessage()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-static {v2, v1}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    add-int/2addr v0, v1

    .line 157
    :cond_a
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 158
    .line 159
    and-int/lit16 v1, v1, 0x400

    .line 160
    .line 161
    if-eqz v1, :cond_b

    .line 162
    .line 163
    const/16 v1, 0x11

    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getContentItemsChangedNotificationMessage()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    add-int/2addr v0, v1

    .line 174
    :cond_b
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 175
    .line 176
    and-int/lit16 v1, v1, 0x800

    .line 177
    .line 178
    if-eqz v1, :cond_c

    .line 179
    .line 180
    const/16 v1, 0x14

    .line 181
    .line 182
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getDeviceInfoMessage()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    add-int/2addr v0, v1

    .line 191
    :cond_c
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 192
    .line 193
    and-int/lit16 v1, v1, 0x1000

    .line 194
    .line 195
    if-eqz v1, :cond_d

    .line 196
    .line 197
    const/16 v1, 0x15

    .line 198
    .line 199
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getClientUpdatesConfigMessage()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    add-int/2addr v0, v1

    .line 208
    :cond_d
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 209
    .line 210
    and-int/lit16 v1, v1, 0x2000

    .line 211
    .line 212
    if-eqz v1, :cond_e

    .line 213
    .line 214
    const/16 v1, 0x25

    .line 215
    .line 216
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getPlaybackQueueRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 221
    .line 222
    .line 223
    move-result v1

    .line 224
    add-int/2addr v0, v1

    .line 225
    :cond_e
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 226
    .line 227
    and-int/lit16 v1, v1, 0x4000

    .line 228
    .line 229
    if-eqz v1, :cond_f

    .line 230
    .line 231
    const/16 v1, 0x2a

    .line 232
    .line 233
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getConnectionState()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 234
    .line 235
    .line 236
    move-result-object v2

    .line 237
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    add-int/2addr v0, v1

    .line 242
    :cond_f
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 243
    .line 244
    const v2, 0x8000

    .line 245
    .line 246
    .line 247
    and-int/2addr v1, v2

    .line 248
    if-eqz v1, :cond_10

    .line 249
    .line 250
    const/16 v1, 0x35

    .line 251
    .line 252
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    add-int/2addr v0, v1

    .line 261
    :cond_10
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 262
    .line 263
    const/high16 v2, 0x10000

    .line 264
    .line 265
    and-int/2addr v1, v2

    .line 266
    if-eqz v1, :cond_11

    .line 267
    .line 268
    const/16 v1, 0x36

    .line 269
    .line 270
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetVolumeResultMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    add-int/2addr v0, v1

    .line 279
    :cond_11
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 280
    .line 281
    const/high16 v2, 0x20000

    .line 282
    .line 283
    and-int/2addr v1, v2

    .line 284
    if-eqz v1, :cond_12

    .line 285
    .line 286
    const/16 v1, 0x37

    .line 287
    .line 288
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 293
    .line 294
    .line 295
    move-result v1

    .line 296
    add-int/2addr v0, v1

    .line 297
    :cond_12
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 298
    .line 299
    const/high16 v2, 0x40000

    .line 300
    .line 301
    and-int/2addr v1, v2

    .line 302
    if-eqz v1, :cond_13

    .line 303
    .line 304
    const/16 v1, 0x38

    .line 305
    .line 306
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getVolumeDidChangeMessage()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 311
    .line 312
    .line 313
    move-result v1

    .line 314
    add-int/2addr v0, v1

    .line 315
    :cond_13
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 316
    .line 317
    const/high16 v2, 0x80000

    .line 318
    .line 319
    and-int/2addr v1, v2

    .line 320
    if-eqz v1, :cond_14

    .line 321
    .line 322
    const/16 v1, 0x3c

    .line 323
    .line 324
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUpdateContentItemMessage()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 325
    .line 326
    .line 327
    move-result-object v2

    .line 328
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 329
    .line 330
    .line 331
    move-result v1

    .line 332
    add-int/2addr v0, v1

    .line 333
    :cond_14
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 334
    .line 335
    const/high16 v2, 0x100000

    .line 336
    .line 337
    and-int/2addr v1, v2

    .line 338
    if-eqz v1, :cond_15

    .line 339
    .line 340
    const/16 v1, 0x4b

    .line 341
    .line 342
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetDefaultSupportedCommandsMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 343
    .line 344
    .line 345
    move-result-object v2

    .line 346
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 347
    .line 348
    .line 349
    move-result v1

    .line 350
    add-int/2addr v0, v1

    .line 351
    :cond_15
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 352
    .line 353
    and-int/lit8 v1, v1, 0x20

    .line 354
    .line 355
    if-eqz v1, :cond_16

    .line 356
    .line 357
    const/16 v1, 0x55

    .line 358
    .line 359
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

    .line 360
    .line 361
    invoke-static {v1, v2}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 362
    .line 363
    .line 364
    move-result v1

    .line 365
    add-int/2addr v0, v1

    .line 366
    :cond_16
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 367
    .line 368
    const/high16 v2, 0x400000

    .line 369
    .line 370
    and-int/2addr v1, v2

    .line 371
    if-eqz v1, :cond_17

    .line 372
    .line 373
    const/16 v1, 0x5d

    .line 374
    .line 375
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getError()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 376
    .line 377
    .line 378
    move-result-object v2

    .line 379
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 380
    .line 381
    .line 382
    move-result v1

    .line 383
    add-int/2addr v0, v1

    .line 384
    :cond_17
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 385
    .line 386
    const/high16 v2, 0x800000

    .line 387
    .line 388
    and-int/2addr v1, v2

    .line 389
    if-eqz v1, :cond_18

    .line 390
    .line 391
    const/16 v1, 0x67

    .line 392
    .line 393
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getPlayerClientParticipantsUpdateMessage()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 394
    .line 395
    .line 396
    move-result-object v2

    .line 397
    invoke-static {v1, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 398
    .line 399
    .line 400
    move-result v1

    .line 401
    add-int/2addr v0, v1

    .line 402
    :cond_18
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 403
    .line 404
    .line 405
    move-result-object v1

    .line 406
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 407
    .line 408
    .line 409
    move-result v1

    .line 410
    add-int/2addr v1, v0

    .line 411
    iput v1, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 412
    .line 413
    return v1
.end method

.method public getSetDefaultSupportedCommandsMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->setDefaultSupportedCommandsMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getSetDefaultSupportedCommandsMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->setDefaultSupportedCommandsMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->setStateMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getSetStateMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->setStateMessage_:Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getSetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->setVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getSetVolumeMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->setVolumeMessage_:Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getTimestamp()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->timestamp_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getType()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->type_:I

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getUniqueIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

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

.method public getUpdateContentItemMessage()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->updateContentItemMessage_:Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getUpdateContentItemMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->updateContentItemMessage_:Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getVolumeDidChangeMessage()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->volumeDidChangeMessage_:Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getVolumeDidChangeMessageOrBuilder()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->volumeDidChangeMessage_:Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public hasAuthenticationToken()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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

.method public hashCode()I
    .locals 5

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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasType()Z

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
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->type_:I

    .line 32
    .line 33
    add-int/2addr v0, v1

    .line 34
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasReplyIdentifier()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getReplyIdentifier()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    add-int/2addr v0, v1

    .line 56
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasAuthenticationToken()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getAuthenticationToken()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    add-int/2addr v0, v1

    .line 78
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasErrorCode()Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_4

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getErrorCode()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    add-int/2addr v0, v1

    .line 96
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasTimestamp()Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-eqz v1, :cond_5

    .line 101
    .line 102
    const/16 v1, 0x25

    .line 103
    .line 104
    const/4 v3, 0x5

    .line 105
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getTimestamp()J

    .line 110
    .line 111
    .line 112
    move-result-wide v3

    .line 113
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    add-int/2addr v0, v1

    .line 118
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasUniqueIdentifier()Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-eqz v1, :cond_6

    .line 123
    .line 124
    const/16 v1, 0x25

    .line 125
    .line 126
    const/16 v3, 0x55

    .line 127
    .line 128
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUniqueIdentifier()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    add-int/2addr v0, v1

    .line 141
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSendCommandMessage()Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-eqz v1, :cond_7

    .line 146
    .line 147
    const/16 v1, 0x25

    .line 148
    .line 149
    const/4 v3, 0x6

    .line 150
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSendCommandMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->hashCode()I

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    add-int/2addr v0, v1

    .line 163
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSendCommandResultMessage()Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    if-eqz v1, :cond_8

    .line 168
    .line 169
    const/16 v1, 0x25

    .line 170
    .line 171
    const/4 v3, 0x7

    .line 172
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSendCommandResultMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;->hashCode()I

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    add-int/2addr v0, v1

    .line 185
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetStateMessage()Z

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    if-eqz v1, :cond_9

    .line 190
    .line 191
    const/16 v1, 0x25

    .line 192
    .line 193
    const/16 v3, 0x9

    .line 194
    .line 195
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hashCode()I

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    add-int/2addr v0, v1

    .line 208
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasNotificationMessage()Z

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    if-eqz v1, :cond_a

    .line 213
    .line 214
    const/16 v1, 0x25

    .line 215
    .line 216
    const/16 v3, 0x10

    .line 217
    .line 218
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getNotificationMessage()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;->hashCode()I

    .line 227
    .line 228
    .line 229
    move-result v1

    .line 230
    add-int/2addr v0, v1

    .line 231
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasContentItemsChangedNotificationMessage()Z

    .line 232
    .line 233
    .line 234
    move-result v1

    .line 235
    if-eqz v1, :cond_b

    .line 236
    .line 237
    const/16 v1, 0x25

    .line 238
    .line 239
    const/16 v3, 0x11

    .line 240
    .line 241
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getContentItemsChangedNotificationMessage()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->hashCode()I

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    add-int/2addr v0, v1

    .line 254
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasDeviceInfoMessage()Z

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    if-eqz v1, :cond_c

    .line 259
    .line 260
    const/16 v1, 0x25

    .line 261
    .line 262
    const/16 v3, 0x14

    .line 263
    .line 264
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 265
    .line 266
    .line 267
    move-result v0

    .line 268
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getDeviceInfoMessage()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hashCode()I

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    add-int/2addr v0, v1

    .line 277
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasClientUpdatesConfigMessage()Z

    .line 278
    .line 279
    .line 280
    move-result v1

    .line 281
    if-eqz v1, :cond_d

    .line 282
    .line 283
    const/16 v1, 0x25

    .line 284
    .line 285
    const/16 v3, 0x15

    .line 286
    .line 287
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getClientUpdatesConfigMessage()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->hashCode()I

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    add-int/2addr v0, v1

    .line 300
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasPlaybackQueueRequest()Z

    .line 301
    .line 302
    .line 303
    move-result v1

    .line 304
    if-eqz v1, :cond_e

    .line 305
    .line 306
    const/16 v1, 0x25

    .line 307
    .line 308
    const/16 v3, 0x25

    .line 309
    .line 310
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 311
    .line 312
    .line 313
    move-result v0

    .line 314
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getPlaybackQueueRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hashCode()I

    .line 319
    .line 320
    .line 321
    move-result v1

    .line 322
    add-int/2addr v0, v1

    .line 323
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasConnectionState()Z

    .line 324
    .line 325
    .line 326
    move-result v1

    .line 327
    if-eqz v1, :cond_f

    .line 328
    .line 329
    const/16 v1, 0x25

    .line 330
    .line 331
    const/16 v3, 0x2a

    .line 332
    .line 333
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 334
    .line 335
    .line 336
    move-result v0

    .line 337
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getConnectionState()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;->hashCode()I

    .line 342
    .line 343
    .line 344
    move-result v1

    .line 345
    add-int/2addr v0, v1

    .line 346
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasGetVolumeMessage()Z

    .line 347
    .line 348
    .line 349
    move-result v1

    .line 350
    if-eqz v1, :cond_10

    .line 351
    .line 352
    const/16 v1, 0x25

    .line 353
    .line 354
    invoke-static {v0, v1, v2, v2}, LH4/b;->a(IIII)I

    .line 355
    .line 356
    .line 357
    move-result v0

    .line 358
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;->hashCode()I

    .line 363
    .line 364
    .line 365
    move-result v1

    .line 366
    add-int/2addr v0, v1

    .line 367
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasGetVolumeResultMessage()Z

    .line 368
    .line 369
    .line 370
    move-result v1

    .line 371
    if-eqz v1, :cond_11

    .line 372
    .line 373
    const/16 v1, 0x25

    .line 374
    .line 375
    const/16 v3, 0x36

    .line 376
    .line 377
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 378
    .line 379
    .line 380
    move-result v0

    .line 381
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetVolumeResultMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 382
    .line 383
    .line 384
    move-result-object v1

    .line 385
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;->hashCode()I

    .line 386
    .line 387
    .line 388
    move-result v1

    .line 389
    add-int/2addr v0, v1

    .line 390
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetVolumeMessage()Z

    .line 391
    .line 392
    .line 393
    move-result v1

    .line 394
    if-eqz v1, :cond_12

    .line 395
    .line 396
    const/16 v1, 0x25

    .line 397
    .line 398
    const/16 v3, 0x37

    .line 399
    .line 400
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 401
    .line 402
    .line 403
    move-result v0

    .line 404
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 405
    .line 406
    .line 407
    move-result-object v1

    .line 408
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;->hashCode()I

    .line 409
    .line 410
    .line 411
    move-result v1

    .line 412
    add-int/2addr v0, v1

    .line 413
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasVolumeDidChangeMessage()Z

    .line 414
    .line 415
    .line 416
    move-result v1

    .line 417
    if-eqz v1, :cond_13

    .line 418
    .line 419
    const/16 v1, 0x25

    .line 420
    .line 421
    const/16 v3, 0x38

    .line 422
    .line 423
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 424
    .line 425
    .line 426
    move-result v0

    .line 427
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getVolumeDidChangeMessage()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 428
    .line 429
    .line 430
    move-result-object v1

    .line 431
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;->hashCode()I

    .line 432
    .line 433
    .line 434
    move-result v1

    .line 435
    add-int/2addr v0, v1

    .line 436
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasUpdateContentItemMessage()Z

    .line 437
    .line 438
    .line 439
    move-result v1

    .line 440
    if-eqz v1, :cond_14

    .line 441
    .line 442
    const/16 v1, 0x25

    .line 443
    .line 444
    const/16 v3, 0x3c

    .line 445
    .line 446
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 447
    .line 448
    .line 449
    move-result v0

    .line 450
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUpdateContentItemMessage()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 451
    .line 452
    .line 453
    move-result-object v1

    .line 454
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;->hashCode()I

    .line 455
    .line 456
    .line 457
    move-result v1

    .line 458
    add-int/2addr v0, v1

    .line 459
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetDefaultSupportedCommandsMessage()Z

    .line 460
    .line 461
    .line 462
    move-result v1

    .line 463
    if-eqz v1, :cond_15

    .line 464
    .line 465
    const/16 v1, 0x25

    .line 466
    .line 467
    const/16 v3, 0x4b

    .line 468
    .line 469
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 470
    .line 471
    .line 472
    move-result v0

    .line 473
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetDefaultSupportedCommandsMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 474
    .line 475
    .line 476
    move-result-object v1

    .line 477
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hashCode()I

    .line 478
    .line 479
    .line 480
    move-result v1

    .line 481
    add-int/2addr v0, v1

    .line 482
    :cond_15
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasGetStateMessage()Z

    .line 483
    .line 484
    .line 485
    move-result v1

    .line 486
    if-eqz v1, :cond_16

    .line 487
    .line 488
    const/16 v1, 0x25

    .line 489
    .line 490
    const/16 v3, 0x8

    .line 491
    .line 492
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 493
    .line 494
    .line 495
    move-result v0

    .line 496
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetStateMessage()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 497
    .line 498
    .line 499
    move-result-object v1

    .line 500
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;->hashCode()I

    .line 501
    .line 502
    .line 503
    move-result v1

    .line 504
    add-int/2addr v0, v1

    .line 505
    :cond_16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasError()Z

    .line 506
    .line 507
    .line 508
    move-result v1

    .line 509
    if-eqz v1, :cond_17

    .line 510
    .line 511
    const/16 v1, 0x25

    .line 512
    .line 513
    const/16 v3, 0x5d

    .line 514
    .line 515
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 516
    .line 517
    .line 518
    move-result v0

    .line 519
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getError()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 520
    .line 521
    .line 522
    move-result-object v1

    .line 523
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->hashCode()I

    .line 524
    .line 525
    .line 526
    move-result v1

    .line 527
    add-int/2addr v0, v1

    .line 528
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasPlayerClientParticipantsUpdateMessage()Z

    .line 529
    .line 530
    .line 531
    move-result v1

    .line 532
    if-eqz v1, :cond_18

    .line 533
    .line 534
    const/16 v1, 0x25

    .line 535
    .line 536
    const/16 v3, 0x67

    .line 537
    .line 538
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 539
    .line 540
    .line 541
    move-result v0

    .line 542
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getPlayerClientParticipantsUpdateMessage()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 543
    .line 544
    .line 545
    move-result-object v1

    .line 546
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;->hashCode()I

    .line 547
    .line 548
    .line 549
    move-result v1

    .line 550
    add-int/2addr v0, v1

    .line 551
    :cond_18
    mul-int/lit8 v0, v0, 0x1d

    .line 552
    .line 553
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 554
    .line 555
    .line 556
    move-result-object v1

    .line 557
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 558
    .line 559
    .line 560
    move-result v1

    .line 561
    add-int/2addr v1, v0

    .line 562
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 563
    .line 564
    return v1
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
    .locals 3

    .line 1
    iget-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->memoizedIsInitialized:B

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSendCommandMessage()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSendCommandMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->isInitialized()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    iput-byte v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->memoizedIsInitialized:B

    .line 28
    .line 29
    return v2

    .line 30
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSendCommandResultMessage()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSendCommandResultMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;->isInitialized()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_3

    .line 45
    .line 46
    iput-byte v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->memoizedIsInitialized:B

    .line 47
    .line 48
    return v2

    .line 49
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetStateMessage()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->isInitialized()Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_4

    .line 64
    .line 65
    iput-byte v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->memoizedIsInitialized:B

    .line 66
    .line 67
    return v2

    .line 68
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetDefaultSupportedCommandsMessage()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_5

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetDefaultSupportedCommandsMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->isInitialized()Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-nez v0, :cond_5

    .line 83
    .line 84
    iput-byte v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->memoizedIsInitialized:B

    .line 85
    .line 86
    return v2

    .line 87
    :cond_5
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->memoizedIsInitialized:B

    .line 88
    .line 89
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->type_:I

    .line 8
    .line 9
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    and-int/2addr v0, v1

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->replyIdentifier_:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-static {p1, v1, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->authenticationToken_:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-static {p1, v0, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 36
    .line 37
    const/16 v2, 0x8

    .line 38
    .line 39
    and-int/2addr v0, v2

    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->errorCode_:I

    .line 43
    .line 44
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->R(II)V

    .line 45
    .line 46
    .line 47
    :cond_3
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 48
    .line 49
    const/16 v1, 0x10

    .line 50
    .line 51
    and-int/2addr v0, v1

    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    const/4 v0, 0x5

    .line 55
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->timestamp_:J

    .line 56
    .line 57
    invoke-virtual {p1, v0, v3, v4}, Lcom/google/protobuf/k;->T(IJ)V

    .line 58
    .line 59
    .line 60
    :cond_4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 61
    .line 62
    and-int/lit8 v0, v0, 0x40

    .line 63
    .line 64
    if-eqz v0, :cond_5

    .line 65
    .line 66
    const/4 v0, 0x6

    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSendCommandMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-virtual {p1, v0, v3}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 72
    .line 73
    .line 74
    :cond_5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 75
    .line 76
    and-int/lit16 v0, v0, 0x80

    .line 77
    .line 78
    if-eqz v0, :cond_6

    .line 79
    .line 80
    const/4 v0, 0x7

    .line 81
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSendCommandResultMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-virtual {p1, v0, v3}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 86
    .line 87
    .line 88
    :cond_6
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 89
    .line 90
    const/high16 v3, 0x200000

    .line 91
    .line 92
    and-int/2addr v0, v3

    .line 93
    if-eqz v0, :cond_7

    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetStateMessage()Lcom/apple/android/music/remoteclient/generated/GetStateMessageProtobuf;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {p1, v2, v0}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 100
    .line 101
    .line 102
    :cond_7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 103
    .line 104
    and-int/lit16 v0, v0, 0x100

    .line 105
    .line 106
    if-eqz v0, :cond_8

    .line 107
    .line 108
    const/16 v0, 0x9

    .line 109
    .line 110
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {p1, v0, v2}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 115
    .line 116
    .line 117
    :cond_8
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 118
    .line 119
    and-int/lit16 v0, v0, 0x200

    .line 120
    .line 121
    if-eqz v0, :cond_9

    .line 122
    .line 123
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getNotificationMessage()Lcom/apple/android/music/remoteclient/generated/NotificationMessageProtobuf;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 128
    .line 129
    .line 130
    :cond_9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 131
    .line 132
    and-int/lit16 v0, v0, 0x400

    .line 133
    .line 134
    if-eqz v0, :cond_a

    .line 135
    .line 136
    const/16 v0, 0x11

    .line 137
    .line 138
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getContentItemsChangedNotificationMessage()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 143
    .line 144
    .line 145
    :cond_a
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 146
    .line 147
    and-int/lit16 v0, v0, 0x800

    .line 148
    .line 149
    if-eqz v0, :cond_b

    .line 150
    .line 151
    const/16 v0, 0x14

    .line 152
    .line 153
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getDeviceInfoMessage()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 158
    .line 159
    .line 160
    :cond_b
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 161
    .line 162
    and-int/lit16 v0, v0, 0x1000

    .line 163
    .line 164
    if-eqz v0, :cond_c

    .line 165
    .line 166
    const/16 v0, 0x15

    .line 167
    .line 168
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getClientUpdatesConfigMessage()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 173
    .line 174
    .line 175
    :cond_c
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 176
    .line 177
    and-int/lit16 v0, v0, 0x2000

    .line 178
    .line 179
    if-eqz v0, :cond_d

    .line 180
    .line 181
    const/16 v0, 0x25

    .line 182
    .line 183
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getPlaybackQueueRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 188
    .line 189
    .line 190
    :cond_d
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 191
    .line 192
    and-int/lit16 v0, v0, 0x4000

    .line 193
    .line 194
    if-eqz v0, :cond_e

    .line 195
    .line 196
    const/16 v0, 0x2a

    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getConnectionState()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 203
    .line 204
    .line 205
    :cond_e
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 206
    .line 207
    const v1, 0x8000

    .line 208
    .line 209
    .line 210
    and-int/2addr v0, v1

    .line 211
    if-eqz v0, :cond_f

    .line 212
    .line 213
    const/16 v0, 0x35

    .line 214
    .line 215
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 220
    .line 221
    .line 222
    :cond_f
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 223
    .line 224
    const/high16 v1, 0x10000

    .line 225
    .line 226
    and-int/2addr v0, v1

    .line 227
    if-eqz v0, :cond_10

    .line 228
    .line 229
    const/16 v0, 0x36

    .line 230
    .line 231
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetVolumeResultMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 236
    .line 237
    .line 238
    :cond_10
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 239
    .line 240
    const/high16 v1, 0x20000

    .line 241
    .line 242
    and-int/2addr v0, v1

    .line 243
    if-eqz v0, :cond_11

    .line 244
    .line 245
    const/16 v0, 0x37

    .line 246
    .line 247
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetVolumeMessage()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 252
    .line 253
    .line 254
    :cond_11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 255
    .line 256
    const/high16 v1, 0x40000

    .line 257
    .line 258
    and-int/2addr v0, v1

    .line 259
    if-eqz v0, :cond_12

    .line 260
    .line 261
    const/16 v0, 0x38

    .line 262
    .line 263
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getVolumeDidChangeMessage()Lcom/apple/android/music/remoteclient/generated/VolumeDidChangeMessageProtobuf;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 268
    .line 269
    .line 270
    :cond_12
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 271
    .line 272
    const/high16 v1, 0x80000

    .line 273
    .line 274
    and-int/2addr v0, v1

    .line 275
    if-eqz v0, :cond_13

    .line 276
    .line 277
    const/16 v0, 0x3c

    .line 278
    .line 279
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUpdateContentItemMessage()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 284
    .line 285
    .line 286
    :cond_13
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 287
    .line 288
    const/high16 v1, 0x100000

    .line 289
    .line 290
    and-int/2addr v0, v1

    .line 291
    if-eqz v0, :cond_14

    .line 292
    .line 293
    const/16 v0, 0x4b

    .line 294
    .line 295
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetDefaultSupportedCommandsMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 300
    .line 301
    .line 302
    :cond_14
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 303
    .line 304
    and-int/lit8 v0, v0, 0x20

    .line 305
    .line 306
    if-eqz v0, :cond_15

    .line 307
    .line 308
    const/16 v0, 0x55

    .line 309
    .line 310
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

    .line 311
    .line 312
    invoke-static {p1, v0, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 313
    .line 314
    .line 315
    :cond_15
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 316
    .line 317
    const/high16 v1, 0x400000

    .line 318
    .line 319
    and-int/2addr v0, v1

    .line 320
    if-eqz v0, :cond_16

    .line 321
    .line 322
    const/16 v0, 0x5d

    .line 323
    .line 324
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getError()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 329
    .line 330
    .line 331
    :cond_16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->bitField0_:I

    .line 332
    .line 333
    const/high16 v1, 0x800000

    .line 334
    .line 335
    and-int/2addr v0, v1

    .line 336
    if-eqz v0, :cond_17

    .line 337
    .line 338
    const/16 v0, 0x67

    .line 339
    .line 340
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getPlayerClientParticipantsUpdateMessage()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 345
    .line 346
    .line 347
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 348
    .line 349
    .line 350
    move-result-object p0

    .line 351
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 352
    .line 353
    .line 354
    return-void
.end method
