.class public final Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private airPlayGroupID_:Ljava/lang/Object;

.field private airplayReceivers_:Lcom/google/protobuf/Q;

.field private allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private allClusteredDevices_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;"
        }
    .end annotation
.end field

.field private allowsPairing_:Z

.field private applicationBundleIdentifier_:Ljava/lang/Object;

.field private applicationBundleVersion_:Ljava/lang/Object;

.field private bitField0_:I

.field private bitField1_:I

.field private bluetoothAddress_:Lcom/google/protobuf/h;

.field private clusterID_:Ljava/lang/Object;

.field private clusterLeaderID_:Ljava/lang/Object;

.field private clusterType_:I

.field private clusteredDevicesBuilder_:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private clusteredDevices_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;"
        }
    .end annotation
.end field

.field private computerName_:Ljava/lang/Object;

.field private configuredClusterSize_:I

.field private connected_:Z

.field private deviceClass_:I

.field private deviceUID_:Ljava/lang/Object;

.field private groupContainsDiscoverableGroupLeader_:Z

.field private groupName_:Ljava/lang/Object;

.field private groupUID_:Ljava/lang/Object;

.field private groupedDevicesBuilder_:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private groupedDevices_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;"
        }
    .end annotation
.end field

.field private isAirplayActive_:Z

.field private isClusterAware_:Z

.field private isClusterLeader_:Z

.field private isGroupLeader_:Z

.field private isProxyGroupPlayer_:Z

.field private lastKnownClusterType_:I

.field private lastSupportedMessageType_:I

.field private leaderDeviceInfoBuilder_:Lcom/google/protobuf/C0;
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

.field private leaderDeviceInfo_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

.field private linkAgent_:Ljava/lang/Object;

.field private localizedModelName_:Ljava/lang/Object;

.field private logicalDeviceCount_:I

.field private managedConfigDeviceID_:Ljava/lang/Object;

.field private modelID_:Ljava/lang/Object;

.field private name_:Ljava/lang/Object;

.field private parentGroupContainsDiscoverableGroupLeader_:Z

.field private preferredEncoding_:I

.field private protocolVersion_:J

.field private routingContextID_:Ljava/lang/Object;

.field private senderDefaultGroupUID_:Ljava/lang/Object;

.field private sharedQueueVersion_:I

.field private supportsACL_:Z

.field private supportsExtendedMotion_:Z

.field private supportsMultiplayer_:Z

.field private supportsOutputContextSync_:Z

.field private supportsSharedQueue_:Z

.field private supportsSystemPairing_:Z

.field private systemBooksApplication_:Ljava/lang/Object;

.field private systemBuildVersion_:Ljava/lang/Object;

.field private systemMediaApplication_:Ljava/lang/Object;

.field private systemPodcastApplication_:Ljava/lang/Object;

.field private tightSyncUID_:Ljava/lang/Object;

.field private tightlySyncedGroup_:Z

.field private uniqueIdentifier_:Ljava/lang/Object;


# direct methods
.method private constructor <init>()V
    .locals 3

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->name_:Ljava/lang/Object;

    .line 6
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->localizedModelName_:Ljava/lang/Object;

    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBuildVersion_:Ljava/lang/Object;

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleVersion_:Ljava/lang/Object;

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemMediaApplication_:Ljava/lang/Object;

    .line 11
    sget-object v1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bluetoothAddress_:Lcom/google/protobuf/h;

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceUID_:Ljava/lang/Object;

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->managedConfigDeviceID_:Ljava/lang/Object;

    const/4 v1, -0x1

    .line 14
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceClass_:I

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightSyncUID_:Ljava/lang/Object;

    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupUID_:Ljava/lang/Object;

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupName_:Ljava/lang/Object;

    .line 18
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    .line 19
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemPodcastApplication_:Ljava/lang/Object;

    .line 20
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 21
    sget-object v2, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->linkAgent_:Ljava/lang/Object;

    .line 23
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterID_:Ljava/lang/Object;

    .line 24
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterLeaderID_:Ljava/lang/Object;

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->modelID_:Ljava/lang/Object;

    .line 26
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->routingContextID_:Ljava/lang/Object;

    .line 27
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airPlayGroupID_:Ljava/lang/Object;

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBooksApplication_:Ljava/lang/Object;

    .line 29
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    const/4 v2, 0x2

    .line 30
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->lastKnownClusterType_:I

    .line 31
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->computerName_:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 33
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->preferredEncoding_:I

    .line 34
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 2

    .line 35
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 36
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 37
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->name_:Ljava/lang/Object;

    .line 38
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->localizedModelName_:Ljava/lang/Object;

    .line 39
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBuildVersion_:Ljava/lang/Object;

    .line 40
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 41
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleVersion_:Ljava/lang/Object;

    .line 42
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemMediaApplication_:Ljava/lang/Object;

    .line 43
    sget-object v0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bluetoothAddress_:Lcom/google/protobuf/h;

    .line 44
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceUID_:Ljava/lang/Object;

    .line 45
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->managedConfigDeviceID_:Ljava/lang/Object;

    const/4 v0, -0x1

    .line 46
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceClass_:I

    .line 47
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightSyncUID_:Ljava/lang/Object;

    .line 48
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupUID_:Ljava/lang/Object;

    .line 49
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupName_:Ljava/lang/Object;

    .line 50
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    .line 51
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemPodcastApplication_:Ljava/lang/Object;

    .line 52
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 53
    sget-object v1, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

    .line 54
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->linkAgent_:Ljava/lang/Object;

    .line 55
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterID_:Ljava/lang/Object;

    .line 56
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterLeaderID_:Ljava/lang/Object;

    .line 57
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->modelID_:Ljava/lang/Object;

    .line 58
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->routingContextID_:Ljava/lang/Object;

    .line 59
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airPlayGroupID_:Ljava/lang/Object;

    .line 60
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBooksApplication_:Ljava/lang/Object;

    .line 61
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    const/4 v1, 0x2

    .line 62
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->lastKnownClusterType_:I

    .line 63
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    .line 64
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->computerName_:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 65
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->preferredEncoding_:I

    .line 66
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->E0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->name_:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->l0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->localizedModelName_:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->h0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBuildVersion_:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->z0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 53
    .line 54
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->G(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleVersion_:Ljava/lang/Object;

    .line 64
    .line 65
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->H(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->protocolVersion_:J

    .line 75
    .line 76
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->o0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;J)V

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
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->lastSupportedMessageType_:I

    .line 86
    .line 87
    invoke-static {v2, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->e0(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsSystemPairing_:Z

    .line 97
    .line 98
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->x0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allowsPairing_:Z

    .line 108
    .line 109
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->F(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->connected_:Z

    .line 119
    .line 120
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->R(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemMediaApplication_:Ljava/lang/Object;

    .line 130
    .line 131
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->A0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsACL_:Z

    .line 141
    .line 142
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->s0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsSharedQueue_:Z

    .line 152
    .line 153
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->w0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsExtendedMotion_:Z

    .line 163
    .line 164
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->t0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V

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
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bluetoothAddress_:Lcom/google/protobuf/h;

    .line 177
    .line 178
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->K(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Lcom/google/protobuf/h;)V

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
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->sharedQueueVersion_:I

    .line 189
    .line 190
    invoke-static {v3, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->r0(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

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
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceUID_:Ljava/lang/Object;

    .line 201
    .line 202
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->T(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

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
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->managedConfigDeviceID_:Ljava/lang/Object;

    .line 213
    .line 214
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->j0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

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
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceClass_:I

    .line 225
    .line 226
    invoke-static {v3, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->S(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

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
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->logicalDeviceCount_:I

    .line 237
    .line 238
    invoke-static {v3, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->i0(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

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
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightlySyncedGroup_:Z

    .line 249
    .line 250
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->D0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V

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
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isProxyGroupPlayer_:Z

    .line 261
    .line 262
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->c0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V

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
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightSyncUID_:Ljava/lang/Object;

    .line 273
    .line 274
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->C0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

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
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupUID_:Ljava/lang/Object;

    .line 285
    .line 286
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->W(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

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
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupName_:Ljava/lang/Object;

    .line 297
    .line 298
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->V(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

    .line 299
    .line 300
    .line 301
    or-int/2addr v1, v2

    .line 302
    :cond_19
    const/high16 v2, 0x8000000

    .line 303
    .line 304
    and-int v3, v0, v2

    .line 305
    .line 306
    if-eqz v3, :cond_1a

    .line 307
    .line 308
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isGroupLeader_:Z

    .line 309
    .line 310
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->b0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V

    .line 311
    .line 312
    .line 313
    const/high16 v3, 0x4000000

    .line 314
    .line 315
    or-int/2addr v1, v3

    .line 316
    :cond_1a
    const/high16 v3, 0x10000000

    .line 317
    .line 318
    and-int v4, v0, v3

    .line 319
    .line 320
    if-eqz v4, :cond_1b

    .line 321
    .line 322
    iget-boolean v4, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isAirplayActive_:Z

    .line 323
    .line 324
    invoke-static {p1, v4}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->Y(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V

    .line 325
    .line 326
    .line 327
    or-int/2addr v1, v2

    .line 328
    :cond_1b
    const/high16 v2, 0x20000000

    .line 329
    .line 330
    and-int v4, v0, v2

    .line 331
    .line 332
    if-eqz v4, :cond_1c

    .line 333
    .line 334
    iget-object v4, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemPodcastApplication_:Ljava/lang/Object;

    .line 335
    .line 336
    invoke-static {p1, v4}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->B0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    or-int/2addr v1, v3

    .line 340
    :cond_1c
    const/high16 v3, 0x40000000    # 2.0f

    .line 341
    .line 342
    and-int/2addr v0, v3

    .line 343
    if-eqz v0, :cond_1d

    .line 344
    .line 345
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 346
    .line 347
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->q0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

    .line 348
    .line 349
    .line 350
    or-int/2addr v1, v2

    .line 351
    :cond_1d
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)I

    .line 352
    .line 353
    .line 354
    move-result p0

    .line 355
    or-int/2addr p0, v1

    .line 356
    invoke-static {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->I(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

    .line 357
    .line 358
    .line 359
    return-void
.end method

.method private buildPartial1(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 6

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->linkAgent_:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->g0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    const/high16 v1, 0x40000000    # 2.0f

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v1, v2

    .line 17
    :goto_0
    and-int/lit8 v3, v0, 0x2

    .line 18
    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterID_:Ljava/lang/Object;

    .line 22
    .line 23
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->L(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    const/high16 v3, -0x80000000

    .line 27
    .line 28
    or-int/2addr v1, v3

    .line 29
    :cond_1
    and-int/lit8 v3, v0, 0x4

    .line 30
    .line 31
    if-eqz v3, :cond_2

    .line 32
    .line 33
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterLeaderID_:Ljava/lang/Object;

    .line 34
    .line 35
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->M(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    :cond_2
    and-int/lit8 v3, v0, 0x8

    .line 40
    .line 41
    if-eqz v3, :cond_3

    .line 42
    .line 43
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterType_:I

    .line 44
    .line 45
    invoke-static {v3, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->N(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

    .line 46
    .line 47
    .line 48
    or-int/lit8 v2, v2, 0x2

    .line 49
    .line 50
    :cond_3
    and-int/lit8 v3, v0, 0x10

    .line 51
    .line 52
    if-eqz v3, :cond_4

    .line 53
    .line 54
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isClusterAware_:Z

    .line 55
    .line 56
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->Z(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V

    .line 57
    .line 58
    .line 59
    or-int/lit8 v2, v2, 0x4

    .line 60
    .line 61
    :cond_4
    and-int/lit8 v3, v0, 0x20

    .line 62
    .line 63
    if-eqz v3, :cond_5

    .line 64
    .line 65
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->modelID_:Ljava/lang/Object;

    .line 66
    .line 67
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->k0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    or-int/lit8 v2, v2, 0x8

    .line 71
    .line 72
    :cond_5
    and-int/lit8 v3, v0, 0x40

    .line 73
    .line 74
    if-eqz v3, :cond_6

    .line 75
    .line 76
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsMultiplayer_:Z

    .line 77
    .line 78
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->u0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V

    .line 79
    .line 80
    .line 81
    or-int/lit8 v2, v2, 0x10

    .line 82
    .line 83
    :cond_6
    and-int/lit16 v3, v0, 0x80

    .line 84
    .line 85
    if-eqz v3, :cond_7

    .line 86
    .line 87
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->routingContextID_:Ljava/lang/Object;

    .line 88
    .line 89
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->p0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    or-int/lit8 v2, v2, 0x20

    .line 93
    .line 94
    :cond_7
    and-int/lit16 v3, v0, 0x100

    .line 95
    .line 96
    if-eqz v3, :cond_8

    .line 97
    .line 98
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airPlayGroupID_:Ljava/lang/Object;

    .line 99
    .line 100
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->C(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    or-int/lit8 v2, v2, 0x40

    .line 104
    .line 105
    :cond_8
    and-int/lit16 v3, v0, 0x200

    .line 106
    .line 107
    if-eqz v3, :cond_9

    .line 108
    .line 109
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBooksApplication_:Ljava/lang/Object;

    .line 110
    .line 111
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->y0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    or-int/lit16 v2, v2, 0x80

    .line 115
    .line 116
    :cond_9
    and-int/lit16 v3, v0, 0x800

    .line 117
    .line 118
    if-eqz v3, :cond_a

    .line 119
    .line 120
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->parentGroupContainsDiscoverableGroupLeader_:Z

    .line 121
    .line 122
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->m0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V

    .line 123
    .line 124
    .line 125
    or-int/lit16 v2, v2, 0x100

    .line 126
    .line 127
    :cond_a
    and-int/lit16 v3, v0, 0x1000

    .line 128
    .line 129
    if-eqz v3, :cond_b

    .line 130
    .line 131
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupContainsDiscoverableGroupLeader_:Z

    .line 132
    .line 133
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->U(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V

    .line 134
    .line 135
    .line 136
    or-int/lit16 v2, v2, 0x200

    .line 137
    .line 138
    :cond_b
    and-int/lit16 v3, v0, 0x2000

    .line 139
    .line 140
    if-eqz v3, :cond_c

    .line 141
    .line 142
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->lastKnownClusterType_:I

    .line 143
    .line 144
    invoke-static {v3, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->d0(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

    .line 145
    .line 146
    .line 147
    or-int/lit16 v2, v2, 0x400

    .line 148
    .line 149
    :cond_c
    const v3, 0x8000

    .line 150
    .line 151
    .line 152
    and-int v4, v0, v3

    .line 153
    .line 154
    if-eqz v4, :cond_d

    .line 155
    .line 156
    iget-boolean v4, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsOutputContextSync_:Z

    .line 157
    .line 158
    invoke-static {p1, v4}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->v0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V

    .line 159
    .line 160
    .line 161
    or-int/lit16 v2, v2, 0x800

    .line 162
    .line 163
    :cond_d
    const/high16 v4, 0x10000

    .line 164
    .line 165
    and-int v5, v0, v4

    .line 166
    .line 167
    if-eqz v5, :cond_e

    .line 168
    .line 169
    iget-object v5, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->computerName_:Ljava/lang/Object;

    .line 170
    .line 171
    invoke-static {p1, v5}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->P(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    or-int/lit16 v2, v2, 0x1000

    .line 175
    .line 176
    :cond_e
    const/high16 v5, 0x20000

    .line 177
    .line 178
    and-int/2addr v5, v0

    .line 179
    if-eqz v5, :cond_f

    .line 180
    .line 181
    iget v5, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->configuredClusterSize_:I

    .line 182
    .line 183
    invoke-static {v5, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->Q(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

    .line 184
    .line 185
    .line 186
    or-int/lit16 v2, v2, 0x2000

    .line 187
    .line 188
    :cond_f
    const/high16 v5, 0x40000

    .line 189
    .line 190
    and-int/2addr v5, v0

    .line 191
    if-eqz v5, :cond_10

    .line 192
    .line 193
    iget v5, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->preferredEncoding_:I

    .line 194
    .line 195
    invoke-static {v5, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->n0(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

    .line 196
    .line 197
    .line 198
    or-int/lit16 v2, v2, 0x4000

    .line 199
    .line 200
    :cond_10
    const/high16 v5, 0x80000

    .line 201
    .line 202
    and-int/2addr v5, v0

    .line 203
    if-eqz v5, :cond_12

    .line 204
    .line 205
    iget-object v5, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfoBuilder_:Lcom/google/protobuf/C0;

    .line 206
    .line 207
    if-nez v5, :cond_11

    .line 208
    .line 209
    iget-object v5, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfo_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 210
    .line 211
    goto :goto_1

    .line 212
    :cond_11
    invoke-virtual {v5}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    check-cast v5, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 217
    .line 218
    :goto_1
    invoke-static {p1, v5}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->f0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

    .line 219
    .line 220
    .line 221
    or-int/2addr v2, v3

    .line 222
    :cond_12
    const/high16 v3, 0x100000

    .line 223
    .line 224
    and-int/2addr v0, v3

    .line 225
    if-eqz v0, :cond_13

    .line 226
    .line 227
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isClusterLeader_:Z

    .line 228
    .line 229
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->a0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V

    .line 230
    .line 231
    .line 232
    or-int/2addr v2, v4

    .line 233
    :cond_13
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)I

    .line 234
    .line 235
    .line 236
    move-result p0

    .line 237
    or-int/2addr p0, v1

    .line 238
    invoke-static {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->I(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

    .line 239
    .line 240
    .line 241
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)I

    .line 242
    .line 243
    .line 244
    move-result p0

    .line 245
    or-int/2addr p0, v2

    .line 246
    invoke-static {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->J(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

    .line 247
    .line 248
    .line 249
    return-void
.end method

.method private buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/high16 v1, 0x4000000

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    .line 13
    .line 14
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    .line 19
    .line 20
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    const v1, -0x4000001

    .line 23
    .line 24
    .line 25
    and-int/2addr v0, v1

    .line 26
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 27
    .line 28
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    .line 29
    .line 30
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->X(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/util/List;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->X(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/util/List;)V

    .line 39
    .line 40
    .line 41
    :goto_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 42
    .line 43
    const/high16 v1, -0x80000000

    .line 44
    .line 45
    and-int/2addr v0, v1

    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

    .line 49
    .line 50
    invoke-interface {v0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

    .line 55
    .line 56
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 57
    .line 58
    const v1, 0x7fffffff

    .line 59
    .line 60
    .line 61
    and-int/2addr v0, v1

    .line 62
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 63
    .line 64
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

    .line 65
    .line 66
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->D(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Lcom/google/protobuf/Q;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 70
    .line 71
    if-nez v0, :cond_4

    .line 72
    .line 73
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 74
    .line 75
    and-int/lit16 v0, v0, 0x400

    .line 76
    .line 77
    if-eqz v0, :cond_3

    .line 78
    .line 79
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    .line 80
    .line 81
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    .line 86
    .line 87
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 88
    .line 89
    and-int/lit16 v0, v0, -0x401

    .line 90
    .line 91
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 92
    .line 93
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    .line 94
    .line 95
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->O(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/util/List;)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_4
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->O(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/util/List;)V

    .line 104
    .line 105
    .line 106
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 107
    .line 108
    if-nez v0, :cond_6

    .line 109
    .line 110
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 111
    .line 112
    and-int/lit16 v0, v0, 0x4000

    .line 113
    .line 114
    if-eqz v0, :cond_5

    .line 115
    .line 116
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    .line 117
    .line 118
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    .line 123
    .line 124
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 125
    .line 126
    and-int/lit16 v0, v0, -0x4001

    .line 127
    .line 128
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 129
    .line 130
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    .line 131
    .line 132
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->E(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/util/List;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_6
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->E(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/util/List;)V

    .line 141
    .line 142
    .line 143
    return-void
.end method

.method private ensureAirplayReceiversIsMutable()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, -0x80000000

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Lcom/google/protobuf/P;-><init>(Lcom/google/protobuf/Q;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

    .line 16
    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensureAllClusteredDevicesIsMutable()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x4000

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 17
    .line 18
    or-int/lit16 v0, v0, 0x4000

    .line 19
    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensureClusteredDevicesIsMutable()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x400

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 17
    .line 18
    or-int/lit16 v0, v0, 0x400

    .line 19
    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensureGroupedDevicesIsMutable()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x4000000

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    .line 16
    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private getAllClusteredDevicesFieldBuilder()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 10
    .line 11
    and-int/lit16 v2, v2, 0x4000

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    .line 33
    .line 34
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 35
    .line 36
    return-object p0
.end method

.method private getClusteredDevicesFieldBuilder()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 10
    .line 11
    and-int/lit16 v2, v2, 0x400

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    .line 33
    .line 34
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 35
    .line 36
    return-object p0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRDeviceInfoMessageProto;->internal_static_DeviceInfoMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method private getGroupedDevicesFieldBuilder()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    const/high16 v3, 0x4000000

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    .line 34
    .line 35
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 36
    .line 37
    return-object p0
.end method

.method private getLeaderDeviceInfoFieldBuilder()Lcom/google/protobuf/C0;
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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfoBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getLeaderDeviceInfo()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfoBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfo_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfoBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private maybeForceBuilderInitialization()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->access$000()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getGroupedDevicesFieldBuilder()Lcom/google/protobuf/z0;

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getClusteredDevicesFieldBuilder()Lcom/google/protobuf/z0;

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getAllClusteredDevicesFieldBuilder()Lcom/google/protobuf/z0;

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getLeaderDeviceInfoFieldBuilder()Lcom/google/protobuf/C0;

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method


# virtual methods
.method public addAirplayReceivers(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureAirplayReceiversIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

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

.method public addAirplayReceiversBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureAirplayReceiversIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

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

.method public addAllAirplayReceivers(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureAirplayReceiversIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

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

.method public addAllAllClusteredDevices(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureAllClusteredDevicesIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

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

.method public addAllClusteredDevices(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 23
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 24
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureAllClusteredDevicesIsMutable()V

    .line 25
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 26
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 27
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addAllClusteredDevices(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 12
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 13
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureAllClusteredDevicesIsMutable()V

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addAllClusteredDevices(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureAllClusteredDevicesIsMutable()V

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addAllClusteredDevices(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 6
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureAllClusteredDevicesIsMutable()V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addAllClusteredDevices(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureClusteredDevicesIsMutable()V

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 5
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    return-object p0
.end method

.method public addAllClusteredDevicesBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getAllClusteredDevicesFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 2
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/protobuf/z0;->d(Lcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-object p0
.end method

.method public addAllClusteredDevicesBuilder(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getAllClusteredDevicesFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/z0;->c(ILcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-object p0
.end method

.method public addAllGroupedDevices(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureGroupedDevicesIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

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

.method public addClusteredDevices(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureClusteredDevicesIsMutable()V

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addClusteredDevices(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureClusteredDevicesIsMutable()V

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addClusteredDevices(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureClusteredDevicesIsMutable()V

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addClusteredDevices(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureClusteredDevicesIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addClusteredDevicesBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getClusteredDevicesFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 2
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/protobuf/z0;->d(Lcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-object p0
.end method

.method public addClusteredDevicesBuilder(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getClusteredDevicesFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/z0;->c(ILcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-object p0
.end method

.method public addGroupedDevices(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureGroupedDevicesIsMutable()V

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addGroupedDevices(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureGroupedDevicesIsMutable()V

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addGroupedDevices(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureGroupedDevicesIsMutable()V

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addGroupedDevices(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureGroupedDevicesIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addGroupedDevicesBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getGroupedDevicesFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 2
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/protobuf/z0;->d(Lcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-object p0
.end method

.method public addGroupedDevicesBuilder(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getGroupedDevicesFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/z0;->c(ILcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-object p0
.end method

.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)V

    .line 4
    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

    .line 5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

    .line 6
    :cond_0
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    if-eqz v1, :cond_1

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->buildPartial1(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

    .line 7
    :cond_1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 5

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 8
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 9
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->name_:Ljava/lang/Object;

    .line 10
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->localizedModelName_:Ljava/lang/Object;

    .line 11
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBuildVersion_:Ljava/lang/Object;

    .line 12
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 13
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleVersion_:Ljava/lang/Object;

    const-wide/16 v2, 0x0

    .line 14
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->protocolVersion_:J

    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->lastSupportedMessageType_:I

    .line 16
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsSystemPairing_:Z

    .line 17
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allowsPairing_:Z

    .line 18
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->connected_:Z

    .line 19
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemMediaApplication_:Ljava/lang/Object;

    .line 20
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsACL_:Z

    .line 21
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsSharedQueue_:Z

    .line 22
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsExtendedMotion_:Z

    .line 23
    sget-object v2, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bluetoothAddress_:Lcom/google/protobuf/h;

    .line 24
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->sharedQueueVersion_:I

    .line 25
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceUID_:Ljava/lang/Object;

    .line 26
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->managedConfigDeviceID_:Ljava/lang/Object;

    const/4 v2, -0x1

    .line 27
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceClass_:I

    .line 28
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->logicalDeviceCount_:I

    .line 29
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightlySyncedGroup_:Z

    .line 30
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isProxyGroupPlayer_:Z

    .line 31
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightSyncUID_:Ljava/lang/Object;

    .line 32
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupUID_:Ljava/lang/Object;

    .line 33
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupName_:Ljava/lang/Object;

    .line 34
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    const/4 v3, 0x0

    if-nez v2, :cond_0

    .line 35
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    goto :goto_0

    .line 36
    :cond_0
    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    .line 37
    invoke-virtual {v2}, Lcom/google/protobuf/z0;->h()V

    .line 38
    :goto_0
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const v4, -0x4000001

    and-int/2addr v4, v2

    iput v4, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 39
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isGroupLeader_:Z

    .line 40
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isAirplayActive_:Z

    .line 41
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemPodcastApplication_:Ljava/lang/Object;

    .line 42
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 43
    sget-object v4, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v4, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

    const v4, 0x7bffffff

    and-int/2addr v2, v4

    .line 44
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 45
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->linkAgent_:Ljava/lang/Object;

    .line 46
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterID_:Ljava/lang/Object;

    .line 47
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterLeaderID_:Ljava/lang/Object;

    .line 48
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterType_:I

    .line 49
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isClusterAware_:Z

    .line 50
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->modelID_:Ljava/lang/Object;

    .line 51
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsMultiplayer_:Z

    .line 52
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->routingContextID_:Ljava/lang/Object;

    .line 53
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airPlayGroupID_:Ljava/lang/Object;

    .line 54
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBooksApplication_:Ljava/lang/Object;

    .line 55
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v2, :cond_1

    .line 56
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    goto :goto_1

    .line 57
    :cond_1
    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    .line 58
    invoke-virtual {v2}, Lcom/google/protobuf/z0;->h()V

    .line 59
    :goto_1
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    and-int/lit16 v2, v2, -0x401

    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 60
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->parentGroupContainsDiscoverableGroupLeader_:Z

    .line 61
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupContainsDiscoverableGroupLeader_:Z

    const/4 v2, 0x2

    .line 62
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->lastKnownClusterType_:I

    .line 63
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v2, :cond_2

    .line 64
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    goto :goto_2

    .line 65
    :cond_2
    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    .line 66
    invoke-virtual {v2}, Lcom/google/protobuf/z0;->h()V

    .line 67
    :goto_2
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    and-int/lit16 v2, v2, -0x4001

    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 68
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsOutputContextSync_:Z

    .line 69
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->computerName_:Ljava/lang/Object;

    .line 70
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->configuredClusterSize_:I

    .line 71
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->preferredEncoding_:I

    .line 72
    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfo_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 73
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfoBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_3

    .line 74
    iput-object v3, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 75
    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfoBuilder_:Lcom/google/protobuf/C0;

    .line 76
    :cond_3
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isClusterLeader_:Z

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearAirPlayGroupID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAirPlayGroupID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airPlayGroupID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x101

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearAirplayReceivers()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const v1, 0x7fffffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, v1

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearAllClusteredDevices()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 10
    .line 11
    and-int/lit16 v0, v0, -0x4001

    .line 12
    .line 13
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearAllowsPairing()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x201

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allowsPairing_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearApplicationBundleIdentifier()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getApplicationBundleIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x11

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearApplicationBundleVersion()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getApplicationBundleVersion()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleVersion_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x21

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearBluetoothAddress()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x8001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getBluetoothAddress()Lcom/google/protobuf/h;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bluetoothAddress_:Lcom/google/protobuf/h;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearClusterID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getClusterID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x3

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearClusterLeaderID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getClusterLeaderID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterLeaderID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x5

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearClusterType()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterType_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearClusteredDevices()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 10
    .line 11
    and-int/lit16 v0, v0, -0x401

    .line 12
    .line 13
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearComputerName()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getComputerName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->computerName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    const v1, -0x10001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearConfiguredClusterSize()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x20001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->configuredClusterSize_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearConnected()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x401

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->connected_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearDeviceClass()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x80001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceClass_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearDeviceUID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDeviceUID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceUID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x20001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearGroupContainsDiscoverableGroupLeader()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x1001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupContainsDiscoverableGroupLeader_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearGroupName()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getGroupName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x2000001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearGroupUID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getGroupUID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupUID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x1000001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearGroupedDevices()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    const v1, -0x4000001

    .line 12
    .line 13
    .line 14
    and-int/2addr v0, v1

    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public clearIsAirplayActive()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x10000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isAirplayActive_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearIsClusterAware()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isClusterAware_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearIsClusterLeader()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x100001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isClusterLeader_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearIsGroupLeader()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x8000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isGroupLeader_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearIsProxyGroupPlayer()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x400001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isProxyGroupPlayer_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearLastKnownClusterType()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x2001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->lastKnownClusterType_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearLastSupportedMessageType()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x81

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->lastSupportedMessageType_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearLeaderDeviceInfo()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x80001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfo_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfoBuilder_:Lcom/google/protobuf/C0;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfoBuilder_:Lcom/google/protobuf/C0;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public clearLinkAgent()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLinkAgent()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->linkAgent_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x2

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearLocalizedModelName()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLocalizedModelName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->localizedModelName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x5

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearLogicalDeviceCount()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x100001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->logicalDeviceCount_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearManagedConfigDeviceID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getManagedConfigDeviceID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->managedConfigDeviceID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x40001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearModelID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getModelID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->modelID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x21

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearName()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->name_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x3

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearParentGroupContainsDiscoverableGroupLeader()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x801

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->parentGroupContainsDiscoverableGroupLeader_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearPreferredEncoding()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x40001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->preferredEncoding_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearProtocolVersion()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x41

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->protocolVersion_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearRoutingContextID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getRoutingContextID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->routingContextID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x81

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearSenderDefaultGroupUID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSenderDefaultGroupUID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x40000001    # -1.9999999f

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearSharedQueueVersion()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x10001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->sharedQueueVersion_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearSupportsACL()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x1001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsACL_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearSupportsExtendedMotion()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x4001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsExtendedMotion_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearSupportsMultiplayer()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x41

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsMultiplayer_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearSupportsOutputContextSync()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x8001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsOutputContextSync_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearSupportsSharedQueue()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x2001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsSharedQueue_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearSupportsSystemPairing()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x101

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsSystemPairing_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearSystemBooksApplication()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSystemBooksApplication()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBooksApplication_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x201

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearSystemBuildVersion()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSystemBuildVersion()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBuildVersion_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x9

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearSystemMediaApplication()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSystemMediaApplication()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemMediaApplication_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x801

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearSystemPodcastApplication()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSystemPodcastApplication()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemPodcastApplication_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x20000001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearTightSyncUID()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getTightSyncUID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightSyncUID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x800001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearTightlySyncedGroup()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x200001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightlySyncedGroup_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearUniqueIdentifier()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getUniqueIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x2

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getAirPlayGroupID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airPlayGroupID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airPlayGroupID_:Ljava/lang/Object;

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

.method public getAirPlayGroupIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airPlayGroupID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airPlayGroupID_:Ljava/lang/Object;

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

.method public getAirplayReceivers(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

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

.method public getAirplayReceiversBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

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

.method public getAirplayReceiversCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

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

.method public getAirplayReceiversList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

    invoke-interface {p0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getAirplayReceiversList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getAirplayReceiversList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getAllClusteredDevices(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 20
    .line 21
    return-object p0
.end method

.method public getAllClusteredDevicesBuilder(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getAllClusteredDevicesFieldBuilder()Lcom/google/protobuf/z0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 10
    .line 11
    return-object p0
.end method

.method public getAllClusteredDevicesBuilderList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getAllClusteredDevicesFieldBuilder()Lcom/google/protobuf/z0;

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

.method public getAllClusteredDevicesCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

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

.method public getAllClusteredDevicesList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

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

.method public getAllClusteredDevicesOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getAllClusteredDevicesOrBuilderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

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

.method public getAllowsPairing()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allowsPairing_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getApplicationBundleIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleIdentifier_:Ljava/lang/Object;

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

.method public getApplicationBundleIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleIdentifier_:Ljava/lang/Object;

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

.method public getApplicationBundleVersion()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleVersion_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleVersion_:Ljava/lang/Object;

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

.method public getApplicationBundleVersionBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleVersion_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleVersion_:Ljava/lang/Object;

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

.method public getBluetoothAddress()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bluetoothAddress_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getClusterID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterID_:Ljava/lang/Object;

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

.method public getClusterIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterID_:Ljava/lang/Object;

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

.method public getClusterLeaderID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterLeaderID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterLeaderID_:Ljava/lang/Object;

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

.method public getClusterLeaderIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterLeaderID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterLeaderID_:Ljava/lang/Object;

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

.method public getClusterType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterType_:I

    .line 2
    .line 3
    return p0
.end method

.method public getClusteredDevices(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 20
    .line 21
    return-object p0
.end method

.method public getClusteredDevicesBuilder(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getClusteredDevicesFieldBuilder()Lcom/google/protobuf/z0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 10
    .line 11
    return-object p0
.end method

.method public getClusteredDevicesBuilderList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getClusteredDevicesFieldBuilder()Lcom/google/protobuf/z0;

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

.method public getClusteredDevicesCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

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

.method public getClusteredDevicesList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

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

.method public getClusteredDevicesOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getClusteredDevicesOrBuilderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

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

.method public getComputerName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->computerName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->computerName_:Ljava/lang/Object;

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

.method public getComputerNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->computerName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->computerName_:Ljava/lang/Object;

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

.method public getConfiguredClusterSize()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->configuredClusterSize_:I

    .line 2
    .line 3
    return p0
.end method

.method public getConnected()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->connected_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRDeviceInfoMessageProto;->internal_static_DeviceInfoMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDeviceClass()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceClass_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;->Invalid:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getDeviceUID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceUID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceUID_:Ljava/lang/Object;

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

.method public getDeviceUIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceUID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceUID_:Ljava/lang/Object;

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

.method public getGroupContainsDiscoverableGroupLeader()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupContainsDiscoverableGroupLeader_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getGroupName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupName_:Ljava/lang/Object;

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

.method public getGroupNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupName_:Ljava/lang/Object;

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

.method public getGroupUID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupUID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupUID_:Ljava/lang/Object;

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

.method public getGroupUIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupUID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupUID_:Ljava/lang/Object;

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

.method public getGroupedDevices(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 20
    .line 21
    return-object p0
.end method

.method public getGroupedDevicesBuilder(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getGroupedDevicesFieldBuilder()Lcom/google/protobuf/z0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 10
    .line 11
    return-object p0
.end method

.method public getGroupedDevicesBuilderList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getGroupedDevicesFieldBuilder()Lcom/google/protobuf/z0;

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

.method public getGroupedDevicesCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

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

.method public getGroupedDevicesList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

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

.method public getGroupedDevicesOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getGroupedDevicesOrBuilderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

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

.method public getIsAirplayActive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isAirplayActive_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsClusterAware()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isClusterAware_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsClusterLeader()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isClusterLeader_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsGroupLeader()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isGroupLeader_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsProxyGroupPlayer()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isProxyGroupPlayer_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getLastKnownClusterType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->lastKnownClusterType_:I

    .line 2
    .line 3
    return p0
.end method

.method public getLastSupportedMessageType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->lastSupportedMessageType_:I

    .line 2
    .line 3
    return p0
.end method

.method public getLeaderDeviceInfo()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfoBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfo_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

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

.method public getLeaderDeviceInfoBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v1, 0x80000

    .line 4
    .line 5
    or-int/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getLeaderDeviceInfoFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 20
    .line 21
    return-object p0
.end method

.method public getLeaderDeviceInfoOrBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfoBuilder_:Lcom/google/protobuf/C0;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfo_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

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

.method public getLinkAgent()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->linkAgent_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->linkAgent_:Ljava/lang/Object;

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

.method public getLinkAgentBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->linkAgent_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->linkAgent_:Ljava/lang/Object;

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

.method public getLocalizedModelName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->localizedModelName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->localizedModelName_:Ljava/lang/Object;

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

.method public getLocalizedModelNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->localizedModelName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->localizedModelName_:Ljava/lang/Object;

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

.method public getLogicalDeviceCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->logicalDeviceCount_:I

    .line 2
    .line 3
    return p0
.end method

.method public getManagedConfigDeviceID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->managedConfigDeviceID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->managedConfigDeviceID_:Ljava/lang/Object;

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

.method public getManagedConfigDeviceIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->managedConfigDeviceID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->managedConfigDeviceID_:Ljava/lang/Object;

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

.method public getModelID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->modelID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->modelID_:Ljava/lang/Object;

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

.method public getModelIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->modelID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->modelID_:Ljava/lang/Object;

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

.method public getName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->name_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->name_:Ljava/lang/Object;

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

.method public getNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->name_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->name_:Ljava/lang/Object;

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

.method public getParentGroupContainsDiscoverableGroupLeader()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->parentGroupContainsDiscoverableGroupLeader_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getPreferredEncoding()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->preferredEncoding_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;->Default:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getProtocolVersion()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->protocolVersion_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getRoutingContextID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->routingContextID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->routingContextID_:Ljava/lang/Object;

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

.method public getRoutingContextIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->routingContextID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->routingContextID_:Ljava/lang/Object;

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

.method public getSenderDefaultGroupUID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->senderDefaultGroupUID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->senderDefaultGroupUID_:Ljava/lang/Object;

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

.method public getSenderDefaultGroupUIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->senderDefaultGroupUID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->senderDefaultGroupUID_:Ljava/lang/Object;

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

.method public getSharedQueueVersion()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->sharedQueueVersion_:I

    .line 2
    .line 3
    return p0
.end method

.method public getSupportsACL()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsACL_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSupportsExtendedMotion()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsExtendedMotion_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSupportsMultiplayer()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsMultiplayer_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSupportsOutputContextSync()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsOutputContextSync_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSupportsSharedQueue()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsSharedQueue_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSupportsSystemPairing()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsSystemPairing_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSystemBooksApplication()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBooksApplication_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBooksApplication_:Ljava/lang/Object;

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

.method public getSystemBooksApplicationBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBooksApplication_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBooksApplication_:Ljava/lang/Object;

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

.method public getSystemBuildVersion()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBuildVersion_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBuildVersion_:Ljava/lang/Object;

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

.method public getSystemBuildVersionBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBuildVersion_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBuildVersion_:Ljava/lang/Object;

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

.method public getSystemMediaApplication()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemMediaApplication_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemMediaApplication_:Ljava/lang/Object;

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

.method public getSystemMediaApplicationBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemMediaApplication_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemMediaApplication_:Ljava/lang/Object;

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

.method public getSystemPodcastApplication()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemPodcastApplication_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemPodcastApplication_:Ljava/lang/Object;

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

.method public getSystemPodcastApplicationBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemPodcastApplication_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemPodcastApplication_:Ljava/lang/Object;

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

.method public getTightSyncUID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightSyncUID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightSyncUID_:Ljava/lang/Object;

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

.method public getTightSyncUIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightSyncUID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightSyncUID_:Ljava/lang/Object;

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

.method public getTightlySyncedGroup()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightlySyncedGroup_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getUniqueIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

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

.method public hasAirPlayGroupID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasAllowsPairing()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasApplicationBundleIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasApplicationBundleVersion()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasBluetoothAddress()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasClusterID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasClusterLeaderID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasClusterType()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasComputerName()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasConfiguredClusterSize()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasConnected()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasDeviceClass()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasDeviceUID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasGroupContainsDiscoverableGroupLeader()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasGroupName()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasGroupUID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasIsAirplayActive()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasIsClusterAware()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasIsClusterLeader()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasIsGroupLeader()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasIsProxyGroupPlayer()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasLastKnownClusterType()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasLastSupportedMessageType()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasLeaderDeviceInfo()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasLinkAgent()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasLocalizedModelName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasLogicalDeviceCount()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasManagedConfigDeviceID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasModelID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasParentGroupContainsDiscoverableGroupLeader()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasPreferredEncoding()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasProtocolVersion()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasRoutingContextID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasSenderDefaultGroupUID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasSharedQueueVersion()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasSupportsACL()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasSupportsExtendedMotion()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasSupportsMultiplayer()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasSupportsOutputContextSync()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasSupportsSharedQueue()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasSupportsSystemPairing()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasSystemBooksApplication()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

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

.method public hasSystemBuildVersion()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasSystemMediaApplication()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasSystemPodcastApplication()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasTightSyncUID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasTightlySyncedGroup()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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

.method public hasUniqueIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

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
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRDeviceInfoMessageProto;->internal_static_DeviceInfoMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 3

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasUniqueIdentifier()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->B(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 13
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasName()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 16
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->t(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->name_:Ljava/lang/Object;

    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 18
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLocalizedModelName()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 20
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->q(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->localizedModelName_:Ljava/lang/Object;

    .line 21
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 23
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemBuildVersion()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 24
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->x(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBuildVersion_:Ljava/lang/Object;

    .line 25
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 26
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 27
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasApplicationBundleIdentifier()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 28
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 29
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 30
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 31
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasApplicationBundleVersion()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 32
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleVersion_:Ljava/lang/Object;

    .line 33
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 34
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 35
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasProtocolVersion()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getProtocolVersion()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setProtocolVersion(J)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 37
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLastSupportedMessageType()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLastSupportedMessageType()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setLastSupportedMessageType(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 39
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsSystemPairing()Z

    move-result v0

    if-eqz v0, :cond_9

    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsSystemPairing()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSupportsSystemPairing(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 41
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasAllowsPairing()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAllowsPairing()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setAllowsPairing(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 43
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasConnected()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getConnected()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setConnected(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 45
    :cond_b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemMediaApplication()Z

    move-result v0

    if-eqz v0, :cond_c

    .line 46
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->y(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemMediaApplication_:Ljava/lang/Object;

    .line 47
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x800

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 48
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 49
    :cond_c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsACL()Z

    move-result v0

    if-eqz v0, :cond_d

    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsACL()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSupportsACL(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 51
    :cond_d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsSharedQueue()Z

    move-result v0

    if-eqz v0, :cond_e

    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsSharedQueue()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSupportsSharedQueue(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 53
    :cond_e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsExtendedMotion()Z

    move-result v0

    if-eqz v0, :cond_f

    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsExtendedMotion()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSupportsExtendedMotion(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 55
    :cond_f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasBluetoothAddress()Z

    move-result v0

    if-eqz v0, :cond_10

    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getBluetoothAddress()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setBluetoothAddress(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 57
    :cond_10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSharedQueueVersion()Z

    move-result v0

    if-eqz v0, :cond_11

    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSharedQueueVersion()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSharedQueueVersion(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 59
    :cond_11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasDeviceUID()Z

    move-result v0

    if-eqz v0, :cond_12

    .line 60
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceUID_:Ljava/lang/Object;

    .line 61
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const/high16 v1, 0x20000

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 62
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 63
    :cond_12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasManagedConfigDeviceID()Z

    move-result v0

    if-eqz v0, :cond_13

    .line 64
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->r(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->managedConfigDeviceID_:Ljava/lang/Object;

    .line 65
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const/high16 v1, 0x40000

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 66
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 67
    :cond_13
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasDeviceClass()Z

    move-result v0

    if-eqz v0, :cond_14

    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDeviceClass()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setDeviceClass(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 69
    :cond_14
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLogicalDeviceCount()Z

    move-result v0

    if-eqz v0, :cond_15

    .line 70
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLogicalDeviceCount()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setLogicalDeviceCount(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 71
    :cond_15
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasTightlySyncedGroup()Z

    move-result v0

    if-eqz v0, :cond_16

    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getTightlySyncedGroup()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setTightlySyncedGroup(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 73
    :cond_16
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsProxyGroupPlayer()Z

    move-result v0

    if-eqz v0, :cond_17

    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsProxyGroupPlayer()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setIsProxyGroupPlayer(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 75
    :cond_17
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasTightSyncUID()Z

    move-result v0

    if-eqz v0, :cond_18

    .line 76
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->A(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightSyncUID_:Ljava/lang/Object;

    .line 77
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const/high16 v1, 0x800000

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 78
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 79
    :cond_18
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasGroupUID()Z

    move-result v0

    if-eqz v0, :cond_19

    .line 80
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->n(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupUID_:Ljava/lang/Object;

    .line 81
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const/high16 v1, 0x1000000

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 82
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 83
    :cond_19
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasGroupName()Z

    move-result v0

    if-eqz v0, :cond_1a

    .line 84
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupName_:Ljava/lang/Object;

    .line 85
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const/high16 v1, 0x2000000

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 86
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 87
    :cond_1a
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    const v1, -0x4000001

    const/4 v2, 0x0

    if-nez v0, :cond_1c

    .line 88
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1f

    .line 89
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1b

    .line 90
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    .line 91
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    and-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 92
    :cond_1b
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureGroupedDevicesIsMutable()V

    .line 93
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 94
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_2

    .line 95
    :cond_1c
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1f

    .line 96
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 97
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 98
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1e

    .line 99
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 100
    iput-object v2, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 101
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 102
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    .line 103
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    and-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 104
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->access$100()Z

    move-result v0

    if-eqz v0, :cond_1d

    .line 105
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getGroupedDevicesFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object v0

    goto :goto_1

    :cond_1d
    move-object v0, v2

    :goto_1
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    goto :goto_2

    .line 106
    :cond_1e
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 107
    :cond_1f
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsGroupLeader()Z

    move-result v0

    if-eqz v0, :cond_20

    .line 108
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsGroupLeader()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setIsGroupLeader(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 109
    :cond_20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsAirplayActive()Z

    move-result v0

    if-eqz v0, :cond_21

    .line 110
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsAirplayActive()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setIsAirplayActive(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 111
    :cond_21
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemPodcastApplication()Z

    move-result v0

    if-eqz v0, :cond_22

    .line 112
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->z(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemPodcastApplication_:Ljava/lang/Object;

    .line 113
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const/high16 v1, 0x20000000

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 114
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 115
    :cond_22
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSenderDefaultGroupUID()Z

    move-result v0

    if-eqz v0, :cond_23

    .line 116
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->v(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 117
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const/high16 v1, 0x40000000    # 2.0f

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 118
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 119
    :cond_23
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_25

    .line 120
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_24

    .line 121
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

    .line 122
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const v1, 0x7fffffff

    and-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto :goto_3

    .line 123
    :cond_24
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureAirplayReceiversIsMutable()V

    .line 124
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 125
    :goto_3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 126
    :cond_25
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLinkAgent()Z

    move-result v0

    if-eqz v0, :cond_26

    .line 127
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->p(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->linkAgent_:Ljava/lang/Object;

    .line 128
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 129
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 130
    :cond_26
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasClusterID()Z

    move-result v0

    if-eqz v0, :cond_27

    .line 131
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterID_:Ljava/lang/Object;

    .line 132
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 133
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 134
    :cond_27
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasClusterLeaderID()Z

    move-result v0

    if-eqz v0, :cond_28

    .line 135
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterLeaderID_:Ljava/lang/Object;

    .line 136
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 137
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 138
    :cond_28
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasClusterType()Z

    move-result v0

    if-eqz v0, :cond_29

    .line 139
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getClusterType()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setClusterType(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 140
    :cond_29
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsClusterAware()Z

    move-result v0

    if-eqz v0, :cond_2a

    .line 141
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsClusterAware()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setIsClusterAware(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 142
    :cond_2a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasModelID()Z

    move-result v0

    if-eqz v0, :cond_2b

    .line 143
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->s(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->modelID_:Ljava/lang/Object;

    .line 144
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 145
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 146
    :cond_2b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsMultiplayer()Z

    move-result v0

    if-eqz v0, :cond_2c

    .line 147
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsMultiplayer()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSupportsMultiplayer(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 148
    :cond_2c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasRoutingContextID()Z

    move-result v0

    if-eqz v0, :cond_2d

    .line 149
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->u(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->routingContextID_:Ljava/lang/Object;

    .line 150
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit16 v0, v0, 0x80

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 151
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 152
    :cond_2d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasAirPlayGroupID()Z

    move-result v0

    if-eqz v0, :cond_2e

    .line 153
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airPlayGroupID_:Ljava/lang/Object;

    .line 154
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit16 v0, v0, 0x100

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 155
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 156
    :cond_2e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemBooksApplication()Z

    move-result v0

    if-eqz v0, :cond_2f

    .line 157
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->w(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBooksApplication_:Ljava/lang/Object;

    .line 158
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit16 v0, v0, 0x200

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 159
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 160
    :cond_2f
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_31

    .line 161
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_34

    .line 162
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_30

    .line 163
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    .line 164
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    and-int/lit16 v0, v0, -0x401

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto :goto_4

    .line 165
    :cond_30
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureClusteredDevicesIsMutable()V

    .line 166
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 167
    :goto_4
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_6

    .line 168
    :cond_31
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_34

    .line 169
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 170
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 171
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_33

    .line 172
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 173
    iput-object v2, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 174
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 175
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    .line 176
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    and-int/lit16 v0, v0, -0x401

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 177
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->access$200()Z

    move-result v0

    if-eqz v0, :cond_32

    .line 178
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getClusteredDevicesFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object v0

    goto :goto_5

    :cond_32
    move-object v0, v2

    :goto_5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    goto :goto_6

    .line 179
    :cond_33
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 180
    :cond_34
    :goto_6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasParentGroupContainsDiscoverableGroupLeader()Z

    move-result v0

    if-eqz v0, :cond_35

    .line 181
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getParentGroupContainsDiscoverableGroupLeader()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setParentGroupContainsDiscoverableGroupLeader(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 182
    :cond_35
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasGroupContainsDiscoverableGroupLeader()Z

    move-result v0

    if-eqz v0, :cond_36

    .line 183
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getGroupContainsDiscoverableGroupLeader()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setGroupContainsDiscoverableGroupLeader(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 184
    :cond_36
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLastKnownClusterType()Z

    move-result v0

    if-eqz v0, :cond_37

    .line 185
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLastKnownClusterType()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setLastKnownClusterType(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 186
    :cond_37
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_39

    .line 187
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3c

    .line 188
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_38

    .line 189
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    .line 190
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    and-int/lit16 v0, v0, -0x4001

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto :goto_7

    .line 191
    :cond_38
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureAllClusteredDevicesIsMutable()V

    .line 192
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 193
    :goto_7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_8

    .line 194
    :cond_39
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3c

    .line 195
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 196
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 197
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3b

    .line 198
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 199
    iput-object v2, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 200
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 201
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    .line 202
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    and-int/lit16 v0, v0, -0x4001

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 203
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->access$300()Z

    move-result v0

    if-eqz v0, :cond_3a

    .line 204
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getAllClusteredDevicesFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object v2

    :cond_3a
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    goto :goto_8

    .line 205
    :cond_3b
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 206
    :cond_3c
    :goto_8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsOutputContextSync()Z

    move-result v0

    if-eqz v0, :cond_3d

    .line 207
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsOutputContextSync()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setSupportsOutputContextSync(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 208
    :cond_3d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasComputerName()Z

    move-result v0

    if-eqz v0, :cond_3e

    .line 209
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->computerName_:Ljava/lang/Object;

    .line 210
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    const/high16 v1, 0x10000

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 211
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 212
    :cond_3e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasConfiguredClusterSize()Z

    move-result v0

    if-eqz v0, :cond_3f

    .line 213
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getConfiguredClusterSize()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setConfiguredClusterSize(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 214
    :cond_3f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasPreferredEncoding()Z

    move-result v0

    if-eqz v0, :cond_40

    .line 215
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getPreferredEncoding()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setPreferredEncoding(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 216
    :cond_40
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLeaderDeviceInfo()Z

    move-result v0

    if-eqz v0, :cond_41

    .line 217
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLeaderDeviceInfo()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->mergeLeaderDeviceInfo(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 218
    :cond_41
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsClusterLeader()Z

    move-result v0

    if-eqz v0, :cond_42

    .line 219
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsClusterLeader()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setIsClusterLeader(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 220
    :cond_42
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 221
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 222
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_6

    .line 223
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const v2, 0x8000

    const/high16 v3, 0x10000

    const/high16 v4, 0x20000

    const/high16 v5, 0x40000

    const/high16 v6, 0x80000

    const/high16 v7, 0x100000

    const/4 v8, 0x1

    sparse-switch v1, :sswitch_data_0

    .line 224
    invoke-super {p0, p1, p2, v1}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    move-result v1

    if-nez v1, :cond_0

    :sswitch_0
    move v0, v8

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_2

    :catch_0
    move-exception p1

    goto/16 :goto_1

    .line 225
    :sswitch_1
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isClusterLeader_:Z

    .line 226
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/2addr v1, v7

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto :goto_0

    .line 227
    :sswitch_2
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getLeaderDeviceInfoFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 228
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 229
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/2addr v1, v6

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto :goto_0

    .line 230
    :sswitch_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 231
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;

    move-result-object v2

    if-nez v2, :cond_1

    const/16 v2, 0x34

    .line 232
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto :goto_0

    .line 233
    :cond_1
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->preferredEncoding_:I

    .line 234
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/2addr v1, v5

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto :goto_0

    .line 235
    :sswitch_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->G()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->configuredClusterSize_:I

    .line 236
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/2addr v1, v4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto :goto_0

    .line 237
    :sswitch_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->computerName_:Ljava/lang/Object;

    .line 238
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/2addr v1, v3

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto :goto_0

    .line 239
    :sswitch_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsOutputContextSync_:Z

    .line 240
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto :goto_0

    .line 241
    :sswitch_7
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 242
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 243
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v2, :cond_2

    .line 244
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureAllClusteredDevicesIsMutable()V

    .line 245
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 246
    :cond_2
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    goto/16 :goto_0

    .line 247
    :sswitch_8
    invoke-virtual {p1}, Lcom/google/protobuf/i;->G()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->lastKnownClusterType_:I

    .line 248
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit16 v1, v1, 0x2000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 249
    :sswitch_9
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupContainsDiscoverableGroupLeader_:Z

    .line 250
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit16 v1, v1, 0x1000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 251
    :sswitch_a
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->parentGroupContainsDiscoverableGroupLeader_:Z

    .line 252
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit16 v1, v1, 0x800

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 253
    :sswitch_b
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 254
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 255
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v2, :cond_3

    .line 256
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureClusteredDevicesIsMutable()V

    .line 257
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 258
    :cond_3
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    goto/16 :goto_0

    .line 259
    :sswitch_c
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBooksApplication_:Ljava/lang/Object;

    .line 260
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit16 v1, v1, 0x200

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 261
    :sswitch_d
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airPlayGroupID_:Ljava/lang/Object;

    .line 262
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit16 v1, v1, 0x100

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 263
    :sswitch_e
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->routingContextID_:Ljava/lang/Object;

    .line 264
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit16 v1, v1, 0x80

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 265
    :sswitch_f
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsMultiplayer_:Z

    .line 266
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit8 v1, v1, 0x40

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 267
    :sswitch_10
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->modelID_:Ljava/lang/Object;

    .line 268
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit8 v1, v1, 0x20

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 269
    :sswitch_11
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isClusterAware_:Z

    .line 270
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit8 v1, v1, 0x10

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 271
    :sswitch_12
    invoke-virtual {p1}, Lcom/google/protobuf/i;->G()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterType_:I

    .line 272
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit8 v1, v1, 0x8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 273
    :sswitch_13
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterLeaderID_:Ljava/lang/Object;

    .line 274
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 275
    :sswitch_14
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterID_:Ljava/lang/Object;

    .line 276
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 277
    :sswitch_15
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->linkAgent_:Ljava/lang/Object;

    .line 278
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    or-int/2addr v1, v8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 279
    :sswitch_16
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    .line 280
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureAirplayReceiversIsMutable()V

    .line 281
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    goto/16 :goto_0

    .line 282
    :sswitch_17
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 283
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x40000000    # 2.0f

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 284
    :sswitch_18
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemPodcastApplication_:Ljava/lang/Object;

    .line 285
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x20000000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 286
    :sswitch_19
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isAirplayActive_:Z

    .line 287
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x10000000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 288
    :sswitch_1a
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isGroupLeader_:Z

    .line 289
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x8000000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 290
    :sswitch_1b
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 291
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 292
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v2, :cond_4

    .line 293
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureGroupedDevicesIsMutable()V

    .line 294
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 295
    :cond_4
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    goto/16 :goto_0

    .line 296
    :sswitch_1c
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupName_:Ljava/lang/Object;

    .line 297
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x2000000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 298
    :sswitch_1d
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupUID_:Ljava/lang/Object;

    .line 299
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x1000000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 300
    :sswitch_1e
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightSyncUID_:Ljava/lang/Object;

    .line 301
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x800000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 302
    :sswitch_1f
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isProxyGroupPlayer_:Z

    .line 303
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x400000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 304
    :sswitch_20
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightlySyncedGroup_:Z

    .line 305
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x200000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 306
    :sswitch_21
    invoke-virtual {p1}, Lcom/google/protobuf/i;->G()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->logicalDeviceCount_:I

    .line 307
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v7

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 308
    :sswitch_22
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 309
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;

    move-result-object v2

    if-nez v2, :cond_5

    const/16 v2, 0x15

    .line 310
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 311
    :cond_5
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceClass_:I

    .line 312
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v6

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 313
    :sswitch_23
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->managedConfigDeviceID_:Ljava/lang/Object;

    .line 314
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v5

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 315
    :sswitch_24
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceUID_:Ljava/lang/Object;

    .line 316
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 317
    :sswitch_25
    invoke-virtual {p1}, Lcom/google/protobuf/i;->G()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->sharedQueueVersion_:I

    .line 318
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v3

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 319
    :sswitch_26
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bluetoothAddress_:Lcom/google/protobuf/h;

    .line 320
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 321
    :sswitch_27
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsExtendedMotion_:Z

    .line 322
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x4000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 323
    :sswitch_28
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsSharedQueue_:Z

    .line 324
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x2000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 325
    :sswitch_29
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsACL_:Z

    .line 326
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x1000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 327
    :sswitch_2a
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemMediaApplication_:Ljava/lang/Object;

    .line 328
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x800

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 329
    :sswitch_2b
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->connected_:Z

    .line 330
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x400

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 331
    :sswitch_2c
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allowsPairing_:Z

    .line 332
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x200

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 333
    :sswitch_2d
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsSystemPairing_:Z

    .line 334
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x100

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 335
    :sswitch_2e
    invoke-virtual {p1}, Lcom/google/protobuf/i;->G()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->lastSupportedMessageType_:I

    .line 336
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x80

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 337
    :sswitch_2f
    invoke-virtual {p1}, Lcom/google/protobuf/i;->H()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->protocolVersion_:J

    .line 338
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x40

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 339
    :sswitch_30
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleVersion_:Ljava/lang/Object;

    .line 340
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x20

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 341
    :sswitch_31
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 342
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x10

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 343
    :sswitch_32
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBuildVersion_:Ljava/lang/Object;

    .line 344
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 345
    :sswitch_33
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->localizedModelName_:Ljava/lang/Object;

    .line 346
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 347
    :sswitch_34
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->name_:Ljava/lang/Object;

    .line 348
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 349
    :sswitch_35
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 350
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 351
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 352
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 353
    throw p1

    .line 354
    :cond_6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0xa -> :sswitch_35
        0x12 -> :sswitch_34
        0x1a -> :sswitch_33
        0x22 -> :sswitch_32
        0x2a -> :sswitch_31
        0x32 -> :sswitch_30
        0x38 -> :sswitch_2f
        0x40 -> :sswitch_2e
        0x48 -> :sswitch_2d
        0x50 -> :sswitch_2c
        0x58 -> :sswitch_2b
        0x62 -> :sswitch_2a
        0x68 -> :sswitch_29
        0x70 -> :sswitch_28
        0x78 -> :sswitch_27
        0x82 -> :sswitch_26
        0x88 -> :sswitch_25
        0x9a -> :sswitch_24
        0xa2 -> :sswitch_23
        0xa8 -> :sswitch_22
        0xb0 -> :sswitch_21
        0xb8 -> :sswitch_20
        0xc0 -> :sswitch_1f
        0xca -> :sswitch_1e
        0xd2 -> :sswitch_1d
        0xda -> :sswitch_1c
        0xe2 -> :sswitch_1b
        0xe8 -> :sswitch_1a
        0xf0 -> :sswitch_19
        0xfa -> :sswitch_18
        0x102 -> :sswitch_17
        0x10a -> :sswitch_16
        0x112 -> :sswitch_15
        0x11a -> :sswitch_14
        0x122 -> :sswitch_13
        0x128 -> :sswitch_12
        0x130 -> :sswitch_11
        0x13a -> :sswitch_10
        0x140 -> :sswitch_f
        0x14a -> :sswitch_e
        0x152 -> :sswitch_d
        0x15a -> :sswitch_c
        0x162 -> :sswitch_b
        0x168 -> :sswitch_a
        0x170 -> :sswitch_9
        0x178 -> :sswitch_8
        0x182 -> :sswitch_7
        0x188 -> :sswitch_6
        0x192 -> :sswitch_5
        0x198 -> :sswitch_4
        0x1a0 -> :sswitch_3
        0x1b2 -> :sswitch_2
        0x1b8 -> :sswitch_1
    .end sparse-switch
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public mergeLeaderDeviceInfo(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfoBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    const/high16 v1, 0x80000

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfo_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->getLeaderDeviceInfoBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfo_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 37
    .line 38
    or-int/2addr p1, v1

    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public removeAllClusteredDevices(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureAllClusteredDevicesIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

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

.method public removeClusteredDevices(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureClusteredDevicesIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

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

.method public removeGroupedDevices(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureGroupedDevicesIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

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

.method public setAirPlayGroupID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airPlayGroupID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x100

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAirPlayGroupIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airPlayGroupID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x100

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAirplayReceivers(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureAirplayReceiversIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->airplayReceivers_:Lcom/google/protobuf/Q;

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

.method public setAllClusteredDevices(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureAllClusteredDevicesIsMutable()V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setAllClusteredDevices(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureAllClusteredDevicesIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allClusteredDevices_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setAllowsPairing(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->allowsPairing_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x200

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setApplicationBundleIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x10

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setApplicationBundleIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x10

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setApplicationBundleVersion(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleVersion_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setApplicationBundleVersionBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->applicationBundleVersion_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setBluetoothAddress(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bluetoothAddress_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const v0, 0x8000

    .line 9
    .line 10
    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public setClusterID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setClusterIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setClusterLeaderID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterLeaderID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setClusterLeaderIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterLeaderID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setClusterType(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusterType_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setClusteredDevices(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureClusteredDevicesIsMutable()V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setClusteredDevices(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureClusteredDevicesIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->clusteredDevices_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setComputerName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->computerName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x10000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setComputerNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->computerName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x10000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setConfiguredClusterSize(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->configuredClusterSize_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 v0, 0x20000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setConnected(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->connected_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x400

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setDeviceClass(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    const/high16 v1, 0x80000

    .line 7
    .line 8
    or-int/2addr v0, v1

    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;->getNumber()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceClass_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public setDeviceUID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceUID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x20000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setDeviceUIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->deviceUID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x20000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setGroupContainsDiscoverableGroupLeader(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupContainsDiscoverableGroupLeader_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x1000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setGroupName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x2000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setGroupNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x2000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setGroupUID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupUID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x1000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setGroupUIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupUID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x1000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setGroupedDevices(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureGroupedDevicesIsMutable()V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setGroupedDevices(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevicesBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->ensureGroupedDevicesIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->groupedDevices_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setIsAirplayActive(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isAirplayActive_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x10000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setIsClusterAware(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isClusterAware_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x10

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setIsClusterLeader(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isClusterLeader_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 v0, 0x100000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setIsGroupLeader(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isGroupLeader_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x8000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setIsProxyGroupPlayer(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->isProxyGroupPlayer_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x400000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setLastKnownClusterType(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->lastKnownClusterType_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x2000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setLastSupportedMessageType(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->lastSupportedMessageType_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x80

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setLeaderDeviceInfo(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfoBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfo_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    const/high16 v0, 0x80000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setLeaderDeviceInfo(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfoBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->leaderDeviceInfo_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    const/high16 v0, 0x80000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setLinkAgent(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->linkAgent_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLinkAgentBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->linkAgent_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLocalizedModelName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->localizedModelName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLocalizedModelNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->localizedModelName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLogicalDeviceCount(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->logicalDeviceCount_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x100000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setManagedConfigDeviceID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->managedConfigDeviceID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x40000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setManagedConfigDeviceIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->managedConfigDeviceID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x40000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setModelID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->modelID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setModelIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->modelID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->name_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->name_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setParentGroupContainsDiscoverableGroupLeader(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->parentGroupContainsDiscoverableGroupLeader_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x800

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setPreferredEncoding(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 5
    .line 6
    const/high16 v1, 0x40000

    .line 7
    .line 8
    or-int/2addr v0, v1

    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;->getNumber()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->preferredEncoding_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public setProtocolVersion(J)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->protocolVersion_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x40

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setRoutingContextID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->routingContextID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x80

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRoutingContextIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->routingContextID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x80

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSenderDefaultGroupUID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x40000000    # 2.0f

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setSenderDefaultGroupUIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x40000000    # 2.0f

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setSharedQueueVersion(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->sharedQueueVersion_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x10000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setSupportsACL(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsACL_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x1000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setSupportsExtendedMotion(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsExtendedMotion_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x4000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setSupportsMultiplayer(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsMultiplayer_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x40

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setSupportsOutputContextSync(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsOutputContextSync_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const v0, 0x8000

    .line 6
    .line 7
    .line 8
    or-int/2addr p1, v0

    .line 9
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public setSupportsSharedQueue(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsSharedQueue_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x2000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setSupportsSystemPairing(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->supportsSystemPairing_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x100

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setSystemBooksApplication(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBooksApplication_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x200

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSystemBooksApplicationBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBooksApplication_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x200

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSystemBuildVersion(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBuildVersion_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSystemBuildVersionBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemBuildVersion_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSystemMediaApplication(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemMediaApplication_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x800

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSystemMediaApplicationBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemMediaApplication_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x800

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSystemPodcastApplication(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemPodcastApplication_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x20000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setSystemPodcastApplicationBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->systemPodcastApplication_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x20000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setTightSyncUID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightSyncUID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x800000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setTightSyncUIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightSyncUID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x800000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setTightlySyncedGroup(Z)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->tightlySyncedGroup_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x200000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setUniqueIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setUniqueIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->uniqueIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method
