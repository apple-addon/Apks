.class public final Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;,
        Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;,
        Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;
    }
.end annotation


# static fields
.field public static final AIRPLAYGROUPID_FIELD_NUMBER:I = 0x2a

.field public static final AIRPLAYRECEIVERS_FIELD_NUMBER:I = 0x21

.field public static final ALLCLUSTEREDDEVICES_FIELD_NUMBER:I = 0x30

.field public static final ALLOWSPAIRING_FIELD_NUMBER:I = 0xa

.field public static final APPLICATIONBUNDLEIDENTIFIER_FIELD_NUMBER:I = 0x5

.field public static final APPLICATIONBUNDLEVERSION_FIELD_NUMBER:I = 0x6

.field public static final BLUETOOTHADDRESS_FIELD_NUMBER:I = 0x10

.field public static final CLUSTEREDDEVICES_FIELD_NUMBER:I = 0x2c

.field public static final CLUSTERID_FIELD_NUMBER:I = 0x23

.field public static final CLUSTERLEADERID_FIELD_NUMBER:I = 0x24

.field public static final CLUSTERTYPE_FIELD_NUMBER:I = 0x25

.field public static final COMPUTERNAME_FIELD_NUMBER:I = 0x32

.field public static final CONFIGUREDCLUSTERSIZE_FIELD_NUMBER:I = 0x33

.field public static final CONNECTED_FIELD_NUMBER:I = 0xb

.field private static final DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

.field public static final DEVICECLASS_FIELD_NUMBER:I = 0x15

.field public static final DEVICEUID_FIELD_NUMBER:I = 0x13

.field public static final GROUPCONTAINSDISCOVERABLEGROUPLEADER_FIELD_NUMBER:I = 0x2e

.field public static final GROUPEDDEVICES_FIELD_NUMBER:I = 0x1c

.field public static final GROUPNAME_FIELD_NUMBER:I = 0x1b

.field public static final GROUPUID_FIELD_NUMBER:I = 0x1a

.field public static final ISAIRPLAYACTIVE_FIELD_NUMBER:I = 0x1e

.field public static final ISCLUSTERAWARE_FIELD_NUMBER:I = 0x26

.field public static final ISCLUSTERLEADER_FIELD_NUMBER:I = 0x37

.field public static final ISGROUPLEADER_FIELD_NUMBER:I = 0x1d

.field public static final ISPROXYGROUPPLAYER_FIELD_NUMBER:I = 0x18

.field public static final LASTKNOWNCLUSTERTYPE_FIELD_NUMBER:I = 0x2f

.field public static final LASTSUPPORTEDMESSAGETYPE_FIELD_NUMBER:I = 0x8

.field public static final LEADERDEVICEINFO_FIELD_NUMBER:I = 0x36

.field public static final LINKAGENT_FIELD_NUMBER:I = 0x22

.field public static final LOCALIZEDMODELNAME_FIELD_NUMBER:I = 0x3

.field public static final LOGICALDEVICECOUNT_FIELD_NUMBER:I = 0x16

.field public static final MANAGEDCONFIGDEVICEID_FIELD_NUMBER:I = 0x14

.field public static final MODELID_FIELD_NUMBER:I = 0x27

.field public static final NAME_FIELD_NUMBER:I = 0x2

.field public static final PARENTGROUPCONTAINSDISCOVERABLEGROUPLEADER_FIELD_NUMBER:I = 0x2d

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PREFERREDENCODING_FIELD_NUMBER:I = 0x34

.field public static final PROTOCOLVERSION_FIELD_NUMBER:I = 0x7

.field public static final ROUTINGCONTEXTID_FIELD_NUMBER:I = 0x29

.field public static final SENDERDEFAULTGROUPUID_FIELD_NUMBER:I = 0x20

.field public static final SHAREDQUEUEVERSION_FIELD_NUMBER:I = 0x11

.field public static final SUPPORTSACL_FIELD_NUMBER:I = 0xd

.field public static final SUPPORTSEXTENDEDMOTION_FIELD_NUMBER:I = 0xf

.field public static final SUPPORTSMULTIPLAYER_FIELD_NUMBER:I = 0x28

.field public static final SUPPORTSOUTPUTCONTEXTSYNC_FIELD_NUMBER:I = 0x31

.field public static final SUPPORTSSHAREDQUEUE_FIELD_NUMBER:I = 0xe

.field public static final SUPPORTSSYSTEMPAIRING_FIELD_NUMBER:I = 0x9

.field public static final SYSTEMBOOKSAPPLICATION_FIELD_NUMBER:I = 0x2b

.field public static final SYSTEMBUILDVERSION_FIELD_NUMBER:I = 0x4

.field public static final SYSTEMMEDIAAPPLICATION_FIELD_NUMBER:I = 0xc

.field public static final SYSTEMPODCASTAPPLICATION_FIELD_NUMBER:I = 0x1f

.field public static final TIGHTLYSYNCEDGROUP_FIELD_NUMBER:I = 0x17

.field public static final TIGHTSYNCUID_FIELD_NUMBER:I = 0x19

.field public static final UNIQUEIDENTIFIER_FIELD_NUMBER:I = 0x1

.field private static final serialVersionUID:J


# instance fields
.field private volatile airPlayGroupID_:Ljava/lang/Object;

.field private airplayReceivers_:Lcom/google/protobuf/Q;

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

.field private volatile applicationBundleIdentifier_:Ljava/lang/Object;

.field private volatile applicationBundleVersion_:Ljava/lang/Object;

.field private bitField0_:I

.field private bitField1_:I

.field private bluetoothAddress_:Lcom/google/protobuf/h;

.field private volatile clusterID_:Ljava/lang/Object;

.field private volatile clusterLeaderID_:Ljava/lang/Object;

.field private clusterType_:I

.field private clusteredDevices_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;"
        }
    .end annotation
.end field

.field private volatile computerName_:Ljava/lang/Object;

.field private configuredClusterSize_:I

.field private connected_:Z

.field private deviceClass_:I

.field private volatile deviceUID_:Ljava/lang/Object;

.field private groupContainsDiscoverableGroupLeader_:Z

.field private volatile groupName_:Ljava/lang/Object;

.field private volatile groupUID_:Ljava/lang/Object;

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

.field private leaderDeviceInfo_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

.field private volatile linkAgent_:Ljava/lang/Object;

.field private volatile localizedModelName_:Ljava/lang/Object;

.field private logicalDeviceCount_:I

.field private volatile managedConfigDeviceID_:Ljava/lang/Object;

.field private memoizedIsInitialized:B

.field private volatile modelID_:Ljava/lang/Object;

.field private volatile name_:Ljava/lang/Object;

.field private parentGroupContainsDiscoverableGroupLeader_:Z

.field private preferredEncoding_:I

.field private protocolVersion_:J

.field private volatile routingContextID_:Ljava/lang/Object;

.field private volatile senderDefaultGroupUID_:Ljava/lang/Object;

.field private sharedQueueVersion_:I

.field private supportsACL_:Z

.field private supportsExtendedMotion_:Z

.field private supportsMultiplayer_:Z

.field private supportsOutputContextSync_:Z

.field private supportsSharedQueue_:Z

.field private supportsSystemPairing_:Z

.field private volatile systemBooksApplication_:Ljava/lang/Object;

.field private volatile systemBuildVersion_:Ljava/lang/Object;

.field private volatile systemMediaApplication_:Ljava/lang/Object;

.field private volatile systemPodcastApplication_:Ljava/lang/Object;

.field private volatile tightSyncUID_:Ljava/lang/Object;

.field private tightlySyncedGroup_:Z

.field private volatile uniqueIdentifier_:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 5

    .line 52
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    .line 53
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

    .line 54
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->name_:Ljava/lang/Object;

    .line 55
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->localizedModelName_:Ljava/lang/Object;

    .line 56
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBuildVersion_:Ljava/lang/Object;

    .line 57
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 58
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleVersion_:Ljava/lang/Object;

    const-wide/16 v1, 0x0

    .line 59
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->protocolVersion_:J

    const/4 v1, 0x0

    .line 60
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->lastSupportedMessageType_:I

    .line 61
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsSystemPairing_:Z

    .line 62
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allowsPairing_:Z

    .line 63
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->connected_:Z

    .line 64
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemMediaApplication_:Ljava/lang/Object;

    .line 65
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsACL_:Z

    .line 66
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsSharedQueue_:Z

    .line 67
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsExtendedMotion_:Z

    .line 68
    sget-object v2, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bluetoothAddress_:Lcom/google/protobuf/h;

    .line 69
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->sharedQueueVersion_:I

    .line 70
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceUID_:Ljava/lang/Object;

    .line 71
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->managedConfigDeviceID_:Ljava/lang/Object;

    const/4 v3, -0x1

    .line 72
    iput v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceClass_:I

    .line 73
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->logicalDeviceCount_:I

    .line 74
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->tightlySyncedGroup_:Z

    .line 75
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isProxyGroupPlayer_:Z

    .line 76
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->tightSyncUID_:Ljava/lang/Object;

    .line 77
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupUID_:Ljava/lang/Object;

    .line 78
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupName_:Ljava/lang/Object;

    .line 79
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isGroupLeader_:Z

    .line 80
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isAirplayActive_:Z

    .line 81
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemPodcastApplication_:Ljava/lang/Object;

    .line 82
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 83
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->linkAgent_:Ljava/lang/Object;

    .line 84
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterID_:Ljava/lang/Object;

    .line 85
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterLeaderID_:Ljava/lang/Object;

    .line 86
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterType_:I

    .line 87
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isClusterAware_:Z

    .line 88
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->modelID_:Ljava/lang/Object;

    .line 89
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsMultiplayer_:Z

    .line 90
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->routingContextID_:Ljava/lang/Object;

    .line 91
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airPlayGroupID_:Ljava/lang/Object;

    .line 92
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBooksApplication_:Ljava/lang/Object;

    .line 93
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->parentGroupContainsDiscoverableGroupLeader_:Z

    .line 94
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupContainsDiscoverableGroupLeader_:Z

    const/4 v4, 0x2

    .line 95
    iput v4, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->lastKnownClusterType_:I

    .line 96
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsOutputContextSync_:Z

    .line 97
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->computerName_:Ljava/lang/Object;

    .line 98
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->configuredClusterSize_:I

    .line 99
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->preferredEncoding_:I

    .line 100
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isClusterLeader_:Z

    .line 101
    iput-byte v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->memoizedIsInitialized:B

    .line 102
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

    .line 103
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->name_:Ljava/lang/Object;

    .line 104
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->localizedModelName_:Ljava/lang/Object;

    .line 105
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBuildVersion_:Ljava/lang/Object;

    .line 106
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 107
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleVersion_:Ljava/lang/Object;

    .line 108
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemMediaApplication_:Ljava/lang/Object;

    .line 109
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bluetoothAddress_:Lcom/google/protobuf/h;

    .line 110
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceUID_:Ljava/lang/Object;

    .line 111
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->managedConfigDeviceID_:Ljava/lang/Object;

    .line 112
    iput v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceClass_:I

    .line 113
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->tightSyncUID_:Ljava/lang/Object;

    .line 114
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupUID_:Ljava/lang/Object;

    .line 115
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupName_:Ljava/lang/Object;

    .line 116
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupedDevices_:Ljava/util/List;

    .line 117
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemPodcastApplication_:Ljava/lang/Object;

    .line 118
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 119
    sget-object v3, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airplayReceivers_:Lcom/google/protobuf/Q;

    .line 120
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->linkAgent_:Ljava/lang/Object;

    .line 121
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterID_:Ljava/lang/Object;

    .line 122
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterLeaderID_:Ljava/lang/Object;

    .line 123
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->modelID_:Ljava/lang/Object;

    .line 124
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->routingContextID_:Ljava/lang/Object;

    .line 125
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airPlayGroupID_:Ljava/lang/Object;

    .line 126
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBooksApplication_:Ljava/lang/Object;

    .line 127
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusteredDevices_:Ljava/util/List;

    .line 128
    iput v4, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->lastKnownClusterType_:I

    .line 129
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allClusteredDevices_:Ljava/util/List;

    .line 130
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->computerName_:Ljava/lang/Object;

    .line 131
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->preferredEncoding_:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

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

    .line 3
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->name_:Ljava/lang/Object;

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->localizedModelName_:Ljava/lang/Object;

    .line 6
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBuildVersion_:Ljava/lang/Object;

    .line 7
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 8
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleVersion_:Ljava/lang/Object;

    const-wide/16 v0, 0x0

    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->protocolVersion_:J

    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->lastSupportedMessageType_:I

    .line 11
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsSystemPairing_:Z

    .line 12
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allowsPairing_:Z

    .line 13
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->connected_:Z

    .line 14
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemMediaApplication_:Ljava/lang/Object;

    .line 15
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsACL_:Z

    .line 16
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsSharedQueue_:Z

    .line 17
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsExtendedMotion_:Z

    .line 18
    sget-object v1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bluetoothAddress_:Lcom/google/protobuf/h;

    .line 19
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->sharedQueueVersion_:I

    .line 20
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceUID_:Ljava/lang/Object;

    .line 21
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->managedConfigDeviceID_:Ljava/lang/Object;

    const/4 v1, -0x1

    .line 22
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceClass_:I

    .line 23
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->logicalDeviceCount_:I

    .line 24
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->tightlySyncedGroup_:Z

    .line 25
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isProxyGroupPlayer_:Z

    .line 26
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->tightSyncUID_:Ljava/lang/Object;

    .line 27
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupUID_:Ljava/lang/Object;

    .line 28
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupName_:Ljava/lang/Object;

    .line 29
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isGroupLeader_:Z

    .line 30
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isAirplayActive_:Z

    .line 31
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemPodcastApplication_:Ljava/lang/Object;

    .line 32
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 33
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->linkAgent_:Ljava/lang/Object;

    .line 34
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterID_:Ljava/lang/Object;

    .line 35
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterLeaderID_:Ljava/lang/Object;

    .line 36
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterType_:I

    .line 37
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isClusterAware_:Z

    .line 38
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->modelID_:Ljava/lang/Object;

    .line 39
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsMultiplayer_:Z

    .line 40
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->routingContextID_:Ljava/lang/Object;

    .line 41
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airPlayGroupID_:Ljava/lang/Object;

    .line 42
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBooksApplication_:Ljava/lang/Object;

    .line 43
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->parentGroupContainsDiscoverableGroupLeader_:Z

    .line 44
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupContainsDiscoverableGroupLeader_:Z

    const/4 v2, 0x2

    .line 45
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->lastKnownClusterType_:I

    .line 46
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsOutputContextSync_:Z

    .line 47
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->computerName_:Ljava/lang/Object;

    .line 48
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->configuredClusterSize_:I

    .line 49
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->preferredEncoding_:I

    .line 50
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isClusterLeader_:Z

    .line 51
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method public static bridge synthetic A(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->tightSyncUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic A0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemMediaApplication_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic B(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic B0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemPodcastApplication_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic C(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airPlayGroupID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic C0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->tightSyncUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic D(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Lcom/google/protobuf/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airplayReceivers_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic D0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->tightlySyncedGroup_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic E(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allClusteredDevices_:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic E0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic F(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allowsPairing_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic G(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic H(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleVersion_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic I(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic J(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic K(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bluetoothAddress_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic L(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic M(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterLeaderID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic N(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterType_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic O(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusteredDevices_:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic P(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->computerName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Q(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->configuredClusterSize_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic R(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->connected_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic S(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceClass_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic T(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic U(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupContainsDiscoverableGroupLeader_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic V(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic W(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic X(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupedDevices_:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Y(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isAirplayActive_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Z(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isClusterAware_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airPlayGroupID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic a0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isClusterLeader_:Z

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

.method public static synthetic access$100()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$200()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$300()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 2
    .line 3
    return v0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/google/protobuf/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airplayReceivers_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic b0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isGroupLeader_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allClusteredDevices_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic c0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isProxyGroupPlayer_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d0(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->lastKnownClusterType_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleVersion_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic e0(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->lastSupportedMessageType_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic f0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->leaderDeviceInfo_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic g0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->linkAgent_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRDeviceInfoMessageProto;->internal_static_DeviceInfoMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic h0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->localizedModelName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterLeaderID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic i0(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->logicalDeviceCount_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic j(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusteredDevices_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic j0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->managedConfigDeviceID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic k(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->computerName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic k0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->modelID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic l(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic l0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->name_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic m(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic m0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->parentGroupContainsDiscoverableGroupLeader_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic n(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic n0(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->preferredEncoding_:I

    .line 2
    .line 3
    return-void
.end method

.method public static newBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic o(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupedDevices_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic o0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->protocolVersion_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic p(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->linkAgent_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic p0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->routingContextID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic q(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->localizedModelName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic q0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic r(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->managedConfigDeviceID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic r0(ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->sharedQueueVersion_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic s(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->modelID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic s0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsACL_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic t(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->name_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic t0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsExtendedMotion_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic u(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->routingContextID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic u0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsMultiplayer_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic v(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic v0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsOutputContextSync_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic w(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBooksApplication_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic w0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsSharedQueue_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic x(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBuildVersion_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic x0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsSystemPairing_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic y(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemMediaApplication_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic y0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBooksApplication_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic z(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemPodcastApplication_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic z0(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBuildVersion_:Ljava/lang/Object;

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
    instance-of v1, p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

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
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasUniqueIdentifier()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasUniqueIdentifier()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasUniqueIdentifier()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getUniqueIdentifier()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getUniqueIdentifier()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasName()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasName()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasName()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getName()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLocalizedModelName()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLocalizedModelName()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLocalizedModelName()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_7

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLocalizedModelName()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLocalizedModelName()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-nez v1, :cond_7

    .line 111
    .line 112
    return v3

    .line 113
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemBuildVersion()Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemBuildVersion()Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eq v1, v2, :cond_8

    .line 122
    .line 123
    return v3

    .line 124
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemBuildVersion()Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-eqz v1, :cond_9

    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSystemBuildVersion()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSystemBuildVersion()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-nez v1, :cond_9

    .line 143
    .line 144
    return v3

    .line 145
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasApplicationBundleIdentifier()Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasApplicationBundleIdentifier()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasApplicationBundleIdentifier()Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-eqz v1, :cond_b

    .line 161
    .line 162
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getApplicationBundleIdentifier()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getApplicationBundleIdentifier()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-nez v1, :cond_b

    .line 175
    .line 176
    return v3

    .line 177
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasApplicationBundleVersion()Z

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasApplicationBundleVersion()Z

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    if-eq v1, v2, :cond_c

    .line 186
    .line 187
    return v3

    .line 188
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasApplicationBundleVersion()Z

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    if-eqz v1, :cond_d

    .line 193
    .line 194
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getApplicationBundleVersion()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getApplicationBundleVersion()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    if-nez v1, :cond_d

    .line 207
    .line 208
    return v3

    .line 209
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasProtocolVersion()Z

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasProtocolVersion()Z

    .line 214
    .line 215
    .line 216
    move-result v2

    .line 217
    if-eq v1, v2, :cond_e

    .line 218
    .line 219
    return v3

    .line 220
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasProtocolVersion()Z

    .line 221
    .line 222
    .line 223
    move-result v1

    .line 224
    if-eqz v1, :cond_f

    .line 225
    .line 226
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getProtocolVersion()J

    .line 227
    .line 228
    .line 229
    move-result-wide v1

    .line 230
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getProtocolVersion()J

    .line 231
    .line 232
    .line 233
    move-result-wide v4

    .line 234
    cmp-long v1, v1, v4

    .line 235
    .line 236
    if-eqz v1, :cond_f

    .line 237
    .line 238
    return v3

    .line 239
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLastSupportedMessageType()Z

    .line 240
    .line 241
    .line 242
    move-result v1

    .line 243
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLastSupportedMessageType()Z

    .line 244
    .line 245
    .line 246
    move-result v2

    .line 247
    if-eq v1, v2, :cond_10

    .line 248
    .line 249
    return v3

    .line 250
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLastSupportedMessageType()Z

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    if-eqz v1, :cond_11

    .line 255
    .line 256
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLastSupportedMessageType()I

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLastSupportedMessageType()I

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    if-eq v1, v2, :cond_11

    .line 265
    .line 266
    return v3

    .line 267
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsSystemPairing()Z

    .line 268
    .line 269
    .line 270
    move-result v1

    .line 271
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsSystemPairing()Z

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    if-eq v1, v2, :cond_12

    .line 276
    .line 277
    return v3

    .line 278
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsSystemPairing()Z

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    if-eqz v1, :cond_13

    .line 283
    .line 284
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsSystemPairing()Z

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsSystemPairing()Z

    .line 289
    .line 290
    .line 291
    move-result v2

    .line 292
    if-eq v1, v2, :cond_13

    .line 293
    .line 294
    return v3

    .line 295
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasAllowsPairing()Z

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasAllowsPairing()Z

    .line 300
    .line 301
    .line 302
    move-result v2

    .line 303
    if-eq v1, v2, :cond_14

    .line 304
    .line 305
    return v3

    .line 306
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasAllowsPairing()Z

    .line 307
    .line 308
    .line 309
    move-result v1

    .line 310
    if-eqz v1, :cond_15

    .line 311
    .line 312
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAllowsPairing()Z

    .line 313
    .line 314
    .line 315
    move-result v1

    .line 316
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAllowsPairing()Z

    .line 317
    .line 318
    .line 319
    move-result v2

    .line 320
    if-eq v1, v2, :cond_15

    .line 321
    .line 322
    return v3

    .line 323
    :cond_15
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasConnected()Z

    .line 324
    .line 325
    .line 326
    move-result v1

    .line 327
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasConnected()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasConnected()Z

    .line 335
    .line 336
    .line 337
    move-result v1

    .line 338
    if-eqz v1, :cond_17

    .line 339
    .line 340
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getConnected()Z

    .line 341
    .line 342
    .line 343
    move-result v1

    .line 344
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getConnected()Z

    .line 345
    .line 346
    .line 347
    move-result v2

    .line 348
    if-eq v1, v2, :cond_17

    .line 349
    .line 350
    return v3

    .line 351
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemMediaApplication()Z

    .line 352
    .line 353
    .line 354
    move-result v1

    .line 355
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemMediaApplication()Z

    .line 356
    .line 357
    .line 358
    move-result v2

    .line 359
    if-eq v1, v2, :cond_18

    .line 360
    .line 361
    return v3

    .line 362
    :cond_18
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemMediaApplication()Z

    .line 363
    .line 364
    .line 365
    move-result v1

    .line 366
    if-eqz v1, :cond_19

    .line 367
    .line 368
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSystemMediaApplication()Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v1

    .line 372
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSystemMediaApplication()Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    move-result v1

    .line 380
    if-nez v1, :cond_19

    .line 381
    .line 382
    return v3

    .line 383
    :cond_19
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsACL()Z

    .line 384
    .line 385
    .line 386
    move-result v1

    .line 387
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsACL()Z

    .line 388
    .line 389
    .line 390
    move-result v2

    .line 391
    if-eq v1, v2, :cond_1a

    .line 392
    .line 393
    return v3

    .line 394
    :cond_1a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsACL()Z

    .line 395
    .line 396
    .line 397
    move-result v1

    .line 398
    if-eqz v1, :cond_1b

    .line 399
    .line 400
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsACL()Z

    .line 401
    .line 402
    .line 403
    move-result v1

    .line 404
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsACL()Z

    .line 405
    .line 406
    .line 407
    move-result v2

    .line 408
    if-eq v1, v2, :cond_1b

    .line 409
    .line 410
    return v3

    .line 411
    :cond_1b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsSharedQueue()Z

    .line 412
    .line 413
    .line 414
    move-result v1

    .line 415
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsSharedQueue()Z

    .line 416
    .line 417
    .line 418
    move-result v2

    .line 419
    if-eq v1, v2, :cond_1c

    .line 420
    .line 421
    return v3

    .line 422
    :cond_1c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsSharedQueue()Z

    .line 423
    .line 424
    .line 425
    move-result v1

    .line 426
    if-eqz v1, :cond_1d

    .line 427
    .line 428
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsSharedQueue()Z

    .line 429
    .line 430
    .line 431
    move-result v1

    .line 432
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsSharedQueue()Z

    .line 433
    .line 434
    .line 435
    move-result v2

    .line 436
    if-eq v1, v2, :cond_1d

    .line 437
    .line 438
    return v3

    .line 439
    :cond_1d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsExtendedMotion()Z

    .line 440
    .line 441
    .line 442
    move-result v1

    .line 443
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsExtendedMotion()Z

    .line 444
    .line 445
    .line 446
    move-result v2

    .line 447
    if-eq v1, v2, :cond_1e

    .line 448
    .line 449
    return v3

    .line 450
    :cond_1e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsExtendedMotion()Z

    .line 451
    .line 452
    .line 453
    move-result v1

    .line 454
    if-eqz v1, :cond_1f

    .line 455
    .line 456
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsExtendedMotion()Z

    .line 457
    .line 458
    .line 459
    move-result v1

    .line 460
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsExtendedMotion()Z

    .line 461
    .line 462
    .line 463
    move-result v2

    .line 464
    if-eq v1, v2, :cond_1f

    .line 465
    .line 466
    return v3

    .line 467
    :cond_1f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasBluetoothAddress()Z

    .line 468
    .line 469
    .line 470
    move-result v1

    .line 471
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasBluetoothAddress()Z

    .line 472
    .line 473
    .line 474
    move-result v2

    .line 475
    if-eq v1, v2, :cond_20

    .line 476
    .line 477
    return v3

    .line 478
    :cond_20
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasBluetoothAddress()Z

    .line 479
    .line 480
    .line 481
    move-result v1

    .line 482
    if-eqz v1, :cond_21

    .line 483
    .line 484
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getBluetoothAddress()Lcom/google/protobuf/h;

    .line 485
    .line 486
    .line 487
    move-result-object v1

    .line 488
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getBluetoothAddress()Lcom/google/protobuf/h;

    .line 489
    .line 490
    .line 491
    move-result-object v2

    .line 492
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 493
    .line 494
    .line 495
    move-result v1

    .line 496
    if-nez v1, :cond_21

    .line 497
    .line 498
    return v3

    .line 499
    :cond_21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSharedQueueVersion()Z

    .line 500
    .line 501
    .line 502
    move-result v1

    .line 503
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSharedQueueVersion()Z

    .line 504
    .line 505
    .line 506
    move-result v2

    .line 507
    if-eq v1, v2, :cond_22

    .line 508
    .line 509
    return v3

    .line 510
    :cond_22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSharedQueueVersion()Z

    .line 511
    .line 512
    .line 513
    move-result v1

    .line 514
    if-eqz v1, :cond_23

    .line 515
    .line 516
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSharedQueueVersion()I

    .line 517
    .line 518
    .line 519
    move-result v1

    .line 520
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSharedQueueVersion()I

    .line 521
    .line 522
    .line 523
    move-result v2

    .line 524
    if-eq v1, v2, :cond_23

    .line 525
    .line 526
    return v3

    .line 527
    :cond_23
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasDeviceUID()Z

    .line 528
    .line 529
    .line 530
    move-result v1

    .line 531
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasDeviceUID()Z

    .line 532
    .line 533
    .line 534
    move-result v2

    .line 535
    if-eq v1, v2, :cond_24

    .line 536
    .line 537
    return v3

    .line 538
    :cond_24
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasDeviceUID()Z

    .line 539
    .line 540
    .line 541
    move-result v1

    .line 542
    if-eqz v1, :cond_25

    .line 543
    .line 544
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDeviceUID()Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v1

    .line 548
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDeviceUID()Ljava/lang/String;

    .line 549
    .line 550
    .line 551
    move-result-object v2

    .line 552
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 553
    .line 554
    .line 555
    move-result v1

    .line 556
    if-nez v1, :cond_25

    .line 557
    .line 558
    return v3

    .line 559
    :cond_25
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasManagedConfigDeviceID()Z

    .line 560
    .line 561
    .line 562
    move-result v1

    .line 563
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasManagedConfigDeviceID()Z

    .line 564
    .line 565
    .line 566
    move-result v2

    .line 567
    if-eq v1, v2, :cond_26

    .line 568
    .line 569
    return v3

    .line 570
    :cond_26
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasManagedConfigDeviceID()Z

    .line 571
    .line 572
    .line 573
    move-result v1

    .line 574
    if-eqz v1, :cond_27

    .line 575
    .line 576
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getManagedConfigDeviceID()Ljava/lang/String;

    .line 577
    .line 578
    .line 579
    move-result-object v1

    .line 580
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getManagedConfigDeviceID()Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    move-result-object v2

    .line 584
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 585
    .line 586
    .line 587
    move-result v1

    .line 588
    if-nez v1, :cond_27

    .line 589
    .line 590
    return v3

    .line 591
    :cond_27
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasDeviceClass()Z

    .line 592
    .line 593
    .line 594
    move-result v1

    .line 595
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasDeviceClass()Z

    .line 596
    .line 597
    .line 598
    move-result v2

    .line 599
    if-eq v1, v2, :cond_28

    .line 600
    .line 601
    return v3

    .line 602
    :cond_28
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasDeviceClass()Z

    .line 603
    .line 604
    .line 605
    move-result v1

    .line 606
    if-eqz v1, :cond_29

    .line 607
    .line 608
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceClass_:I

    .line 609
    .line 610
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceClass_:I

    .line 611
    .line 612
    if-eq v1, v2, :cond_29

    .line 613
    .line 614
    return v3

    .line 615
    :cond_29
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLogicalDeviceCount()Z

    .line 616
    .line 617
    .line 618
    move-result v1

    .line 619
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLogicalDeviceCount()Z

    .line 620
    .line 621
    .line 622
    move-result v2

    .line 623
    if-eq v1, v2, :cond_2a

    .line 624
    .line 625
    return v3

    .line 626
    :cond_2a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLogicalDeviceCount()Z

    .line 627
    .line 628
    .line 629
    move-result v1

    .line 630
    if-eqz v1, :cond_2b

    .line 631
    .line 632
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLogicalDeviceCount()I

    .line 633
    .line 634
    .line 635
    move-result v1

    .line 636
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLogicalDeviceCount()I

    .line 637
    .line 638
    .line 639
    move-result v2

    .line 640
    if-eq v1, v2, :cond_2b

    .line 641
    .line 642
    return v3

    .line 643
    :cond_2b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasTightlySyncedGroup()Z

    .line 644
    .line 645
    .line 646
    move-result v1

    .line 647
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasTightlySyncedGroup()Z

    .line 648
    .line 649
    .line 650
    move-result v2

    .line 651
    if-eq v1, v2, :cond_2c

    .line 652
    .line 653
    return v3

    .line 654
    :cond_2c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasTightlySyncedGroup()Z

    .line 655
    .line 656
    .line 657
    move-result v1

    .line 658
    if-eqz v1, :cond_2d

    .line 659
    .line 660
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getTightlySyncedGroup()Z

    .line 661
    .line 662
    .line 663
    move-result v1

    .line 664
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getTightlySyncedGroup()Z

    .line 665
    .line 666
    .line 667
    move-result v2

    .line 668
    if-eq v1, v2, :cond_2d

    .line 669
    .line 670
    return v3

    .line 671
    :cond_2d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsProxyGroupPlayer()Z

    .line 672
    .line 673
    .line 674
    move-result v1

    .line 675
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsProxyGroupPlayer()Z

    .line 676
    .line 677
    .line 678
    move-result v2

    .line 679
    if-eq v1, v2, :cond_2e

    .line 680
    .line 681
    return v3

    .line 682
    :cond_2e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsProxyGroupPlayer()Z

    .line 683
    .line 684
    .line 685
    move-result v1

    .line 686
    if-eqz v1, :cond_2f

    .line 687
    .line 688
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsProxyGroupPlayer()Z

    .line 689
    .line 690
    .line 691
    move-result v1

    .line 692
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsProxyGroupPlayer()Z

    .line 693
    .line 694
    .line 695
    move-result v2

    .line 696
    if-eq v1, v2, :cond_2f

    .line 697
    .line 698
    return v3

    .line 699
    :cond_2f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasTightSyncUID()Z

    .line 700
    .line 701
    .line 702
    move-result v1

    .line 703
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasTightSyncUID()Z

    .line 704
    .line 705
    .line 706
    move-result v2

    .line 707
    if-eq v1, v2, :cond_30

    .line 708
    .line 709
    return v3

    .line 710
    :cond_30
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasTightSyncUID()Z

    .line 711
    .line 712
    .line 713
    move-result v1

    .line 714
    if-eqz v1, :cond_31

    .line 715
    .line 716
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getTightSyncUID()Ljava/lang/String;

    .line 717
    .line 718
    .line 719
    move-result-object v1

    .line 720
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getTightSyncUID()Ljava/lang/String;

    .line 721
    .line 722
    .line 723
    move-result-object v2

    .line 724
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 725
    .line 726
    .line 727
    move-result v1

    .line 728
    if-nez v1, :cond_31

    .line 729
    .line 730
    return v3

    .line 731
    :cond_31
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasGroupUID()Z

    .line 732
    .line 733
    .line 734
    move-result v1

    .line 735
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasGroupUID()Z

    .line 736
    .line 737
    .line 738
    move-result v2

    .line 739
    if-eq v1, v2, :cond_32

    .line 740
    .line 741
    return v3

    .line 742
    :cond_32
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasGroupUID()Z

    .line 743
    .line 744
    .line 745
    move-result v1

    .line 746
    if-eqz v1, :cond_33

    .line 747
    .line 748
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getGroupUID()Ljava/lang/String;

    .line 749
    .line 750
    .line 751
    move-result-object v1

    .line 752
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getGroupUID()Ljava/lang/String;

    .line 753
    .line 754
    .line 755
    move-result-object v2

    .line 756
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 757
    .line 758
    .line 759
    move-result v1

    .line 760
    if-nez v1, :cond_33

    .line 761
    .line 762
    return v3

    .line 763
    :cond_33
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasGroupName()Z

    .line 764
    .line 765
    .line 766
    move-result v1

    .line 767
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasGroupName()Z

    .line 768
    .line 769
    .line 770
    move-result v2

    .line 771
    if-eq v1, v2, :cond_34

    .line 772
    .line 773
    return v3

    .line 774
    :cond_34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasGroupName()Z

    .line 775
    .line 776
    .line 777
    move-result v1

    .line 778
    if-eqz v1, :cond_35

    .line 779
    .line 780
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getGroupName()Ljava/lang/String;

    .line 781
    .line 782
    .line 783
    move-result-object v1

    .line 784
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getGroupName()Ljava/lang/String;

    .line 785
    .line 786
    .line 787
    move-result-object v2

    .line 788
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 789
    .line 790
    .line 791
    move-result v1

    .line 792
    if-nez v1, :cond_35

    .line 793
    .line 794
    return v3

    .line 795
    :cond_35
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getGroupedDevicesList()Ljava/util/List;

    .line 796
    .line 797
    .line 798
    move-result-object v1

    .line 799
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getGroupedDevicesList()Ljava/util/List;

    .line 800
    .line 801
    .line 802
    move-result-object v2

    .line 803
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 804
    .line 805
    .line 806
    move-result v1

    .line 807
    if-nez v1, :cond_36

    .line 808
    .line 809
    return v3

    .line 810
    :cond_36
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsGroupLeader()Z

    .line 811
    .line 812
    .line 813
    move-result v1

    .line 814
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsGroupLeader()Z

    .line 815
    .line 816
    .line 817
    move-result v2

    .line 818
    if-eq v1, v2, :cond_37

    .line 819
    .line 820
    return v3

    .line 821
    :cond_37
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsGroupLeader()Z

    .line 822
    .line 823
    .line 824
    move-result v1

    .line 825
    if-eqz v1, :cond_38

    .line 826
    .line 827
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsGroupLeader()Z

    .line 828
    .line 829
    .line 830
    move-result v1

    .line 831
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsGroupLeader()Z

    .line 832
    .line 833
    .line 834
    move-result v2

    .line 835
    if-eq v1, v2, :cond_38

    .line 836
    .line 837
    return v3

    .line 838
    :cond_38
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsAirplayActive()Z

    .line 839
    .line 840
    .line 841
    move-result v1

    .line 842
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsAirplayActive()Z

    .line 843
    .line 844
    .line 845
    move-result v2

    .line 846
    if-eq v1, v2, :cond_39

    .line 847
    .line 848
    return v3

    .line 849
    :cond_39
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsAirplayActive()Z

    .line 850
    .line 851
    .line 852
    move-result v1

    .line 853
    if-eqz v1, :cond_3a

    .line 854
    .line 855
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsAirplayActive()Z

    .line 856
    .line 857
    .line 858
    move-result v1

    .line 859
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsAirplayActive()Z

    .line 860
    .line 861
    .line 862
    move-result v2

    .line 863
    if-eq v1, v2, :cond_3a

    .line 864
    .line 865
    return v3

    .line 866
    :cond_3a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemPodcastApplication()Z

    .line 867
    .line 868
    .line 869
    move-result v1

    .line 870
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemPodcastApplication()Z

    .line 871
    .line 872
    .line 873
    move-result v2

    .line 874
    if-eq v1, v2, :cond_3b

    .line 875
    .line 876
    return v3

    .line 877
    :cond_3b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemPodcastApplication()Z

    .line 878
    .line 879
    .line 880
    move-result v1

    .line 881
    if-eqz v1, :cond_3c

    .line 882
    .line 883
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSystemPodcastApplication()Ljava/lang/String;

    .line 884
    .line 885
    .line 886
    move-result-object v1

    .line 887
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSystemPodcastApplication()Ljava/lang/String;

    .line 888
    .line 889
    .line 890
    move-result-object v2

    .line 891
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 892
    .line 893
    .line 894
    move-result v1

    .line 895
    if-nez v1, :cond_3c

    .line 896
    .line 897
    return v3

    .line 898
    :cond_3c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSenderDefaultGroupUID()Z

    .line 899
    .line 900
    .line 901
    move-result v1

    .line 902
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSenderDefaultGroupUID()Z

    .line 903
    .line 904
    .line 905
    move-result v2

    .line 906
    if-eq v1, v2, :cond_3d

    .line 907
    .line 908
    return v3

    .line 909
    :cond_3d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSenderDefaultGroupUID()Z

    .line 910
    .line 911
    .line 912
    move-result v1

    .line 913
    if-eqz v1, :cond_3e

    .line 914
    .line 915
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSenderDefaultGroupUID()Ljava/lang/String;

    .line 916
    .line 917
    .line 918
    move-result-object v1

    .line 919
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSenderDefaultGroupUID()Ljava/lang/String;

    .line 920
    .line 921
    .line 922
    move-result-object v2

    .line 923
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 924
    .line 925
    .line 926
    move-result v1

    .line 927
    if-nez v1, :cond_3e

    .line 928
    .line 929
    return v3

    .line 930
    :cond_3e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAirplayReceiversList()Lcom/google/protobuf/w0;

    .line 931
    .line 932
    .line 933
    move-result-object v1

    .line 934
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAirplayReceiversList()Lcom/google/protobuf/w0;

    .line 935
    .line 936
    .line 937
    move-result-object v2

    .line 938
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 939
    .line 940
    .line 941
    move-result v1

    .line 942
    if-nez v1, :cond_3f

    .line 943
    .line 944
    return v3

    .line 945
    :cond_3f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLinkAgent()Z

    .line 946
    .line 947
    .line 948
    move-result v1

    .line 949
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLinkAgent()Z

    .line 950
    .line 951
    .line 952
    move-result v2

    .line 953
    if-eq v1, v2, :cond_40

    .line 954
    .line 955
    return v3

    .line 956
    :cond_40
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLinkAgent()Z

    .line 957
    .line 958
    .line 959
    move-result v1

    .line 960
    if-eqz v1, :cond_41

    .line 961
    .line 962
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLinkAgent()Ljava/lang/String;

    .line 963
    .line 964
    .line 965
    move-result-object v1

    .line 966
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLinkAgent()Ljava/lang/String;

    .line 967
    .line 968
    .line 969
    move-result-object v2

    .line 970
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 971
    .line 972
    .line 973
    move-result v1

    .line 974
    if-nez v1, :cond_41

    .line 975
    .line 976
    return v3

    .line 977
    :cond_41
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasClusterID()Z

    .line 978
    .line 979
    .line 980
    move-result v1

    .line 981
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasClusterID()Z

    .line 982
    .line 983
    .line 984
    move-result v2

    .line 985
    if-eq v1, v2, :cond_42

    .line 986
    .line 987
    return v3

    .line 988
    :cond_42
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasClusterID()Z

    .line 989
    .line 990
    .line 991
    move-result v1

    .line 992
    if-eqz v1, :cond_43

    .line 993
    .line 994
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getClusterID()Ljava/lang/String;

    .line 995
    .line 996
    .line 997
    move-result-object v1

    .line 998
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getClusterID()Ljava/lang/String;

    .line 999
    .line 1000
    .line 1001
    move-result-object v2

    .line 1002
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1003
    .line 1004
    .line 1005
    move-result v1

    .line 1006
    if-nez v1, :cond_43

    .line 1007
    .line 1008
    return v3

    .line 1009
    :cond_43
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasClusterLeaderID()Z

    .line 1010
    .line 1011
    .line 1012
    move-result v1

    .line 1013
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasClusterLeaderID()Z

    .line 1014
    .line 1015
    .line 1016
    move-result v2

    .line 1017
    if-eq v1, v2, :cond_44

    .line 1018
    .line 1019
    return v3

    .line 1020
    :cond_44
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasClusterLeaderID()Z

    .line 1021
    .line 1022
    .line 1023
    move-result v1

    .line 1024
    if-eqz v1, :cond_45

    .line 1025
    .line 1026
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getClusterLeaderID()Ljava/lang/String;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v1

    .line 1030
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getClusterLeaderID()Ljava/lang/String;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v2

    .line 1034
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1035
    .line 1036
    .line 1037
    move-result v1

    .line 1038
    if-nez v1, :cond_45

    .line 1039
    .line 1040
    return v3

    .line 1041
    :cond_45
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasClusterType()Z

    .line 1042
    .line 1043
    .line 1044
    move-result v1

    .line 1045
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasClusterType()Z

    .line 1046
    .line 1047
    .line 1048
    move-result v2

    .line 1049
    if-eq v1, v2, :cond_46

    .line 1050
    .line 1051
    return v3

    .line 1052
    :cond_46
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasClusterType()Z

    .line 1053
    .line 1054
    .line 1055
    move-result v1

    .line 1056
    if-eqz v1, :cond_47

    .line 1057
    .line 1058
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getClusterType()I

    .line 1059
    .line 1060
    .line 1061
    move-result v1

    .line 1062
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getClusterType()I

    .line 1063
    .line 1064
    .line 1065
    move-result v2

    .line 1066
    if-eq v1, v2, :cond_47

    .line 1067
    .line 1068
    return v3

    .line 1069
    :cond_47
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsClusterAware()Z

    .line 1070
    .line 1071
    .line 1072
    move-result v1

    .line 1073
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsClusterAware()Z

    .line 1074
    .line 1075
    .line 1076
    move-result v2

    .line 1077
    if-eq v1, v2, :cond_48

    .line 1078
    .line 1079
    return v3

    .line 1080
    :cond_48
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsClusterAware()Z

    .line 1081
    .line 1082
    .line 1083
    move-result v1

    .line 1084
    if-eqz v1, :cond_49

    .line 1085
    .line 1086
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsClusterAware()Z

    .line 1087
    .line 1088
    .line 1089
    move-result v1

    .line 1090
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsClusterAware()Z

    .line 1091
    .line 1092
    .line 1093
    move-result v2

    .line 1094
    if-eq v1, v2, :cond_49

    .line 1095
    .line 1096
    return v3

    .line 1097
    :cond_49
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasModelID()Z

    .line 1098
    .line 1099
    .line 1100
    move-result v1

    .line 1101
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasModelID()Z

    .line 1102
    .line 1103
    .line 1104
    move-result v2

    .line 1105
    if-eq v1, v2, :cond_4a

    .line 1106
    .line 1107
    return v3

    .line 1108
    :cond_4a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasModelID()Z

    .line 1109
    .line 1110
    .line 1111
    move-result v1

    .line 1112
    if-eqz v1, :cond_4b

    .line 1113
    .line 1114
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getModelID()Ljava/lang/String;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v1

    .line 1118
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getModelID()Ljava/lang/String;

    .line 1119
    .line 1120
    .line 1121
    move-result-object v2

    .line 1122
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1123
    .line 1124
    .line 1125
    move-result v1

    .line 1126
    if-nez v1, :cond_4b

    .line 1127
    .line 1128
    return v3

    .line 1129
    :cond_4b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsMultiplayer()Z

    .line 1130
    .line 1131
    .line 1132
    move-result v1

    .line 1133
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsMultiplayer()Z

    .line 1134
    .line 1135
    .line 1136
    move-result v2

    .line 1137
    if-eq v1, v2, :cond_4c

    .line 1138
    .line 1139
    return v3

    .line 1140
    :cond_4c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsMultiplayer()Z

    .line 1141
    .line 1142
    .line 1143
    move-result v1

    .line 1144
    if-eqz v1, :cond_4d

    .line 1145
    .line 1146
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsMultiplayer()Z

    .line 1147
    .line 1148
    .line 1149
    move-result v1

    .line 1150
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsMultiplayer()Z

    .line 1151
    .line 1152
    .line 1153
    move-result v2

    .line 1154
    if-eq v1, v2, :cond_4d

    .line 1155
    .line 1156
    return v3

    .line 1157
    :cond_4d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasRoutingContextID()Z

    .line 1158
    .line 1159
    .line 1160
    move-result v1

    .line 1161
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasRoutingContextID()Z

    .line 1162
    .line 1163
    .line 1164
    move-result v2

    .line 1165
    if-eq v1, v2, :cond_4e

    .line 1166
    .line 1167
    return v3

    .line 1168
    :cond_4e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasRoutingContextID()Z

    .line 1169
    .line 1170
    .line 1171
    move-result v1

    .line 1172
    if-eqz v1, :cond_4f

    .line 1173
    .line 1174
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getRoutingContextID()Ljava/lang/String;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v1

    .line 1178
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getRoutingContextID()Ljava/lang/String;

    .line 1179
    .line 1180
    .line 1181
    move-result-object v2

    .line 1182
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1183
    .line 1184
    .line 1185
    move-result v1

    .line 1186
    if-nez v1, :cond_4f

    .line 1187
    .line 1188
    return v3

    .line 1189
    :cond_4f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasAirPlayGroupID()Z

    .line 1190
    .line 1191
    .line 1192
    move-result v1

    .line 1193
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasAirPlayGroupID()Z

    .line 1194
    .line 1195
    .line 1196
    move-result v2

    .line 1197
    if-eq v1, v2, :cond_50

    .line 1198
    .line 1199
    return v3

    .line 1200
    :cond_50
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasAirPlayGroupID()Z

    .line 1201
    .line 1202
    .line 1203
    move-result v1

    .line 1204
    if-eqz v1, :cond_51

    .line 1205
    .line 1206
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAirPlayGroupID()Ljava/lang/String;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v1

    .line 1210
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAirPlayGroupID()Ljava/lang/String;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v2

    .line 1214
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1215
    .line 1216
    .line 1217
    move-result v1

    .line 1218
    if-nez v1, :cond_51

    .line 1219
    .line 1220
    return v3

    .line 1221
    :cond_51
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemBooksApplication()Z

    .line 1222
    .line 1223
    .line 1224
    move-result v1

    .line 1225
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemBooksApplication()Z

    .line 1226
    .line 1227
    .line 1228
    move-result v2

    .line 1229
    if-eq v1, v2, :cond_52

    .line 1230
    .line 1231
    return v3

    .line 1232
    :cond_52
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemBooksApplication()Z

    .line 1233
    .line 1234
    .line 1235
    move-result v1

    .line 1236
    if-eqz v1, :cond_53

    .line 1237
    .line 1238
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSystemBooksApplication()Ljava/lang/String;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v1

    .line 1242
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSystemBooksApplication()Ljava/lang/String;

    .line 1243
    .line 1244
    .line 1245
    move-result-object v2

    .line 1246
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1247
    .line 1248
    .line 1249
    move-result v1

    .line 1250
    if-nez v1, :cond_53

    .line 1251
    .line 1252
    return v3

    .line 1253
    :cond_53
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getClusteredDevicesList()Ljava/util/List;

    .line 1254
    .line 1255
    .line 1256
    move-result-object v1

    .line 1257
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getClusteredDevicesList()Ljava/util/List;

    .line 1258
    .line 1259
    .line 1260
    move-result-object v2

    .line 1261
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 1262
    .line 1263
    .line 1264
    move-result v1

    .line 1265
    if-nez v1, :cond_54

    .line 1266
    .line 1267
    return v3

    .line 1268
    :cond_54
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasParentGroupContainsDiscoverableGroupLeader()Z

    .line 1269
    .line 1270
    .line 1271
    move-result v1

    .line 1272
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasParentGroupContainsDiscoverableGroupLeader()Z

    .line 1273
    .line 1274
    .line 1275
    move-result v2

    .line 1276
    if-eq v1, v2, :cond_55

    .line 1277
    .line 1278
    return v3

    .line 1279
    :cond_55
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasParentGroupContainsDiscoverableGroupLeader()Z

    .line 1280
    .line 1281
    .line 1282
    move-result v1

    .line 1283
    if-eqz v1, :cond_56

    .line 1284
    .line 1285
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getParentGroupContainsDiscoverableGroupLeader()Z

    .line 1286
    .line 1287
    .line 1288
    move-result v1

    .line 1289
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getParentGroupContainsDiscoverableGroupLeader()Z

    .line 1290
    .line 1291
    .line 1292
    move-result v2

    .line 1293
    if-eq v1, v2, :cond_56

    .line 1294
    .line 1295
    return v3

    .line 1296
    :cond_56
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasGroupContainsDiscoverableGroupLeader()Z

    .line 1297
    .line 1298
    .line 1299
    move-result v1

    .line 1300
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasGroupContainsDiscoverableGroupLeader()Z

    .line 1301
    .line 1302
    .line 1303
    move-result v2

    .line 1304
    if-eq v1, v2, :cond_57

    .line 1305
    .line 1306
    return v3

    .line 1307
    :cond_57
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasGroupContainsDiscoverableGroupLeader()Z

    .line 1308
    .line 1309
    .line 1310
    move-result v1

    .line 1311
    if-eqz v1, :cond_58

    .line 1312
    .line 1313
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getGroupContainsDiscoverableGroupLeader()Z

    .line 1314
    .line 1315
    .line 1316
    move-result v1

    .line 1317
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getGroupContainsDiscoverableGroupLeader()Z

    .line 1318
    .line 1319
    .line 1320
    move-result v2

    .line 1321
    if-eq v1, v2, :cond_58

    .line 1322
    .line 1323
    return v3

    .line 1324
    :cond_58
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLastKnownClusterType()Z

    .line 1325
    .line 1326
    .line 1327
    move-result v1

    .line 1328
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLastKnownClusterType()Z

    .line 1329
    .line 1330
    .line 1331
    move-result v2

    .line 1332
    if-eq v1, v2, :cond_59

    .line 1333
    .line 1334
    return v3

    .line 1335
    :cond_59
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLastKnownClusterType()Z

    .line 1336
    .line 1337
    .line 1338
    move-result v1

    .line 1339
    if-eqz v1, :cond_5a

    .line 1340
    .line 1341
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLastKnownClusterType()I

    .line 1342
    .line 1343
    .line 1344
    move-result v1

    .line 1345
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLastKnownClusterType()I

    .line 1346
    .line 1347
    .line 1348
    move-result v2

    .line 1349
    if-eq v1, v2, :cond_5a

    .line 1350
    .line 1351
    return v3

    .line 1352
    :cond_5a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAllClusteredDevicesList()Ljava/util/List;

    .line 1353
    .line 1354
    .line 1355
    move-result-object v1

    .line 1356
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAllClusteredDevicesList()Ljava/util/List;

    .line 1357
    .line 1358
    .line 1359
    move-result-object v2

    .line 1360
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 1361
    .line 1362
    .line 1363
    move-result v1

    .line 1364
    if-nez v1, :cond_5b

    .line 1365
    .line 1366
    return v3

    .line 1367
    :cond_5b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsOutputContextSync()Z

    .line 1368
    .line 1369
    .line 1370
    move-result v1

    .line 1371
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsOutputContextSync()Z

    .line 1372
    .line 1373
    .line 1374
    move-result v2

    .line 1375
    if-eq v1, v2, :cond_5c

    .line 1376
    .line 1377
    return v3

    .line 1378
    :cond_5c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsOutputContextSync()Z

    .line 1379
    .line 1380
    .line 1381
    move-result v1

    .line 1382
    if-eqz v1, :cond_5d

    .line 1383
    .line 1384
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsOutputContextSync()Z

    .line 1385
    .line 1386
    .line 1387
    move-result v1

    .line 1388
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsOutputContextSync()Z

    .line 1389
    .line 1390
    .line 1391
    move-result v2

    .line 1392
    if-eq v1, v2, :cond_5d

    .line 1393
    .line 1394
    return v3

    .line 1395
    :cond_5d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasComputerName()Z

    .line 1396
    .line 1397
    .line 1398
    move-result v1

    .line 1399
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasComputerName()Z

    .line 1400
    .line 1401
    .line 1402
    move-result v2

    .line 1403
    if-eq v1, v2, :cond_5e

    .line 1404
    .line 1405
    return v3

    .line 1406
    :cond_5e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasComputerName()Z

    .line 1407
    .line 1408
    .line 1409
    move-result v1

    .line 1410
    if-eqz v1, :cond_5f

    .line 1411
    .line 1412
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getComputerName()Ljava/lang/String;

    .line 1413
    .line 1414
    .line 1415
    move-result-object v1

    .line 1416
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getComputerName()Ljava/lang/String;

    .line 1417
    .line 1418
    .line 1419
    move-result-object v2

    .line 1420
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1421
    .line 1422
    .line 1423
    move-result v1

    .line 1424
    if-nez v1, :cond_5f

    .line 1425
    .line 1426
    return v3

    .line 1427
    :cond_5f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasConfiguredClusterSize()Z

    .line 1428
    .line 1429
    .line 1430
    move-result v1

    .line 1431
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasConfiguredClusterSize()Z

    .line 1432
    .line 1433
    .line 1434
    move-result v2

    .line 1435
    if-eq v1, v2, :cond_60

    .line 1436
    .line 1437
    return v3

    .line 1438
    :cond_60
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasConfiguredClusterSize()Z

    .line 1439
    .line 1440
    .line 1441
    move-result v1

    .line 1442
    if-eqz v1, :cond_61

    .line 1443
    .line 1444
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getConfiguredClusterSize()I

    .line 1445
    .line 1446
    .line 1447
    move-result v1

    .line 1448
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getConfiguredClusterSize()I

    .line 1449
    .line 1450
    .line 1451
    move-result v2

    .line 1452
    if-eq v1, v2, :cond_61

    .line 1453
    .line 1454
    return v3

    .line 1455
    :cond_61
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasPreferredEncoding()Z

    .line 1456
    .line 1457
    .line 1458
    move-result v1

    .line 1459
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasPreferredEncoding()Z

    .line 1460
    .line 1461
    .line 1462
    move-result v2

    .line 1463
    if-eq v1, v2, :cond_62

    .line 1464
    .line 1465
    return v3

    .line 1466
    :cond_62
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasPreferredEncoding()Z

    .line 1467
    .line 1468
    .line 1469
    move-result v1

    .line 1470
    if-eqz v1, :cond_63

    .line 1471
    .line 1472
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->preferredEncoding_:I

    .line 1473
    .line 1474
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->preferredEncoding_:I

    .line 1475
    .line 1476
    if-eq v1, v2, :cond_63

    .line 1477
    .line 1478
    return v3

    .line 1479
    :cond_63
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLeaderDeviceInfo()Z

    .line 1480
    .line 1481
    .line 1482
    move-result v1

    .line 1483
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLeaderDeviceInfo()Z

    .line 1484
    .line 1485
    .line 1486
    move-result v2

    .line 1487
    if-eq v1, v2, :cond_64

    .line 1488
    .line 1489
    return v3

    .line 1490
    :cond_64
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLeaderDeviceInfo()Z

    .line 1491
    .line 1492
    .line 1493
    move-result v1

    .line 1494
    if-eqz v1, :cond_65

    .line 1495
    .line 1496
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLeaderDeviceInfo()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 1497
    .line 1498
    .line 1499
    move-result-object v1

    .line 1500
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLeaderDeviceInfo()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 1501
    .line 1502
    .line 1503
    move-result-object v2

    .line 1504
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->equals(Ljava/lang/Object;)Z

    .line 1505
    .line 1506
    .line 1507
    move-result v1

    .line 1508
    if-nez v1, :cond_65

    .line 1509
    .line 1510
    return v3

    .line 1511
    :cond_65
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsClusterLeader()Z

    .line 1512
    .line 1513
    .line 1514
    move-result v1

    .line 1515
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsClusterLeader()Z

    .line 1516
    .line 1517
    .line 1518
    move-result v2

    .line 1519
    if-eq v1, v2, :cond_66

    .line 1520
    .line 1521
    return v3

    .line 1522
    :cond_66
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsClusterLeader()Z

    .line 1523
    .line 1524
    .line 1525
    move-result v1

    .line 1526
    if-eqz v1, :cond_67

    .line 1527
    .line 1528
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsClusterLeader()Z

    .line 1529
    .line 1530
    .line 1531
    move-result v1

    .line 1532
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsClusterLeader()Z

    .line 1533
    .line 1534
    .line 1535
    move-result v2

    .line 1536
    if-eq v1, v2, :cond_67

    .line 1537
    .line 1538
    return v3

    .line 1539
    :cond_67
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 1540
    .line 1541
    .line 1542
    move-result-object p0

    .line 1543
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 1544
    .line 1545
    .line 1546
    move-result-object p1

    .line 1547
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 1548
    .line 1549
    .line 1550
    move-result p0

    .line 1551
    if-nez p0, :cond_68

    .line 1552
    .line 1553
    return v3

    .line 1554
    :cond_68
    return v0
.end method

.method public getAirPlayGroupID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airPlayGroupID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airPlayGroupID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getAirPlayGroupIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airPlayGroupID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airPlayGroupID_:Ljava/lang/Object;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airplayReceivers_:Lcom/google/protobuf/Q;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airplayReceivers_:Lcom/google/protobuf/Q;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airplayReceivers_:Lcom/google/protobuf/Q;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airplayReceivers_:Lcom/google/protobuf/Q;

    return-object p0
.end method

.method public bridge synthetic getAirplayReceiversList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAirplayReceiversList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getAllClusteredDevices(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allClusteredDevices_:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 8
    .line 9
    return-object p0
.end method

.method public getAllClusteredDevicesCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allClusteredDevices_:Ljava/util/List;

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

.method public getAllClusteredDevicesList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allClusteredDevices_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAllClusteredDevicesOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allClusteredDevices_:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;

    .line 8
    .line 9
    return-object p0
.end method

.method public getAllClusteredDevicesOrBuilderList()Ljava/util/List;
    .locals 0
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allClusteredDevices_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAllowsPairing()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allowsPairing_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getApplicationBundleIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getApplicationBundleIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleIdentifier_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleVersion_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleVersion_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getApplicationBundleVersionBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleVersion_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleVersion_:Ljava/lang/Object;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bluetoothAddress_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getClusterID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getClusterIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterID_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterLeaderID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterLeaderID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getClusterLeaderIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterLeaderID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterLeaderID_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterType_:I

    .line 2
    .line 3
    return p0
.end method

.method public getClusteredDevices(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusteredDevices_:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 8
    .line 9
    return-object p0
.end method

.method public getClusteredDevicesCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusteredDevices_:Ljava/util/List;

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

.method public getClusteredDevicesList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusteredDevices_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getClusteredDevicesOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusteredDevices_:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;

    .line 8
    .line 9
    return-object p0
.end method

.method public getClusteredDevicesOrBuilderList()Ljava/util/List;
    .locals 0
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusteredDevices_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getComputerName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->computerName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->computerName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getComputerNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->computerName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->computerName_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->configuredClusterSize_:I

    .line 2
    .line 3
    return p0
.end method

.method public getConnected()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->connected_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDeviceClass()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceClass_:I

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceUID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceUID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getDeviceUIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceUID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceUID_:Ljava/lang/Object;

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
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupContainsDiscoverableGroupLeader_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getGroupName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getGroupNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupName_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupUID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupUID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getGroupUIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupUID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupUID_:Ljava/lang/Object;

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
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupedDevices_:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 8
    .line 9
    return-object p0
.end method

.method public getGroupedDevicesCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupedDevices_:Ljava/util/List;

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

.method public getGroupedDevicesList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupedDevices_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getGroupedDevicesOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupedDevices_:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;

    .line 8
    .line 9
    return-object p0
.end method

.method public getGroupedDevicesOrBuilderList()Ljava/util/List;
    .locals 0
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupedDevices_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getIsAirplayActive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isAirplayActive_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsClusterAware()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isClusterAware_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsClusterLeader()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isClusterLeader_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsGroupLeader()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isGroupLeader_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsProxyGroupPlayer()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isProxyGroupPlayer_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getLastKnownClusterType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->lastKnownClusterType_:I

    .line 2
    .line 3
    return p0
.end method

.method public getLastSupportedMessageType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->lastSupportedMessageType_:I

    .line 2
    .line 3
    return p0
.end method

.method public getLeaderDeviceInfo()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->leaderDeviceInfo_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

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

.method public getLeaderDeviceInfoOrBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->leaderDeviceInfo_:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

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

.method public getLinkAgent()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->linkAgent_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->linkAgent_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getLinkAgentBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->linkAgent_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->linkAgent_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->localizedModelName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->localizedModelName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getLocalizedModelNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->localizedModelName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->localizedModelName_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->logicalDeviceCount_:I

    .line 2
    .line 3
    return p0
.end method

.method public getManagedConfigDeviceID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->managedConfigDeviceID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->managedConfigDeviceID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getManagedConfigDeviceIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->managedConfigDeviceID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->managedConfigDeviceID_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->modelID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->modelID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getModelIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->modelID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->modelID_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->name_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->name_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->name_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->name_:Ljava/lang/Object;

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
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->parentGroupContainsDiscoverableGroupLeader_:Z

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
            "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPreferredEncoding()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->preferredEncoding_:I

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
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->protocolVersion_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getRoutingContextID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->routingContextID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->routingContextID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getRoutingContextIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->routingContextID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->routingContextID_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->senderDefaultGroupUID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getSenderDefaultGroupUIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->senderDefaultGroupUID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->senderDefaultGroupUID_:Ljava/lang/Object;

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
    .locals 13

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-static {v1, v0}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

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
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 23
    .line 24
    const/4 v4, 0x2

    .line 25
    and-int/2addr v3, v4

    .line 26
    if-eqz v3, :cond_2

    .line 27
    .line 28
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->name_:Ljava/lang/Object;

    .line 29
    .line 30
    invoke-static {v4, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    add-int/2addr v0, v3

    .line 35
    :cond_2
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 36
    .line 37
    const/4 v5, 0x4

    .line 38
    and-int/2addr v3, v5

    .line 39
    if-eqz v3, :cond_3

    .line 40
    .line 41
    const/4 v3, 0x3

    .line 42
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->localizedModelName_:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-static {v3, v6}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    add-int/2addr v0, v3

    .line 49
    :cond_3
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 50
    .line 51
    const/16 v6, 0x8

    .line 52
    .line 53
    and-int/2addr v3, v6

    .line 54
    if-eqz v3, :cond_4

    .line 55
    .line 56
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBuildVersion_:Ljava/lang/Object;

    .line 57
    .line 58
    invoke-static {v5, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    add-int/2addr v0, v3

    .line 63
    :cond_4
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 64
    .line 65
    const/16 v7, 0x10

    .line 66
    .line 67
    and-int/2addr v3, v7

    .line 68
    if-eqz v3, :cond_5

    .line 69
    .line 70
    const/4 v3, 0x5

    .line 71
    iget-object v8, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 72
    .line 73
    invoke-static {v3, v8}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    add-int/2addr v0, v3

    .line 78
    :cond_5
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 79
    .line 80
    const/16 v8, 0x20

    .line 81
    .line 82
    and-int/2addr v3, v8

    .line 83
    if-eqz v3, :cond_6

    .line 84
    .line 85
    const/4 v3, 0x6

    .line 86
    iget-object v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleVersion_:Ljava/lang/Object;

    .line 87
    .line 88
    invoke-static {v3, v9}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    add-int/2addr v0, v3

    .line 93
    :cond_6
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 94
    .line 95
    and-int/lit8 v3, v3, 0x40

    .line 96
    .line 97
    if-eqz v3, :cond_7

    .line 98
    .line 99
    const/4 v3, 0x7

    .line 100
    iget-wide v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->protocolVersion_:J

    .line 101
    .line 102
    invoke-static {v3, v9, v10}, Lcom/google/protobuf/k;->t(IJ)I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    add-int/2addr v0, v3

    .line 107
    :cond_7
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 108
    .line 109
    and-int/lit16 v3, v3, 0x80

    .line 110
    .line 111
    if-eqz v3, :cond_8

    .line 112
    .line 113
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->lastSupportedMessageType_:I

    .line 114
    .line 115
    invoke-static {v6, v3}, Lcom/google/protobuf/k;->r(II)I

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    add-int/2addr v0, v3

    .line 120
    :cond_8
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 121
    .line 122
    and-int/lit16 v3, v3, 0x100

    .line 123
    .line 124
    if-eqz v3, :cond_9

    .line 125
    .line 126
    const/16 v3, 0x9

    .line 127
    .line 128
    invoke-static {v3}, Lcom/google/protobuf/k;->b(I)I

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    add-int/2addr v0, v3

    .line 133
    :cond_9
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 134
    .line 135
    and-int/lit16 v3, v3, 0x200

    .line 136
    .line 137
    if-eqz v3, :cond_a

    .line 138
    .line 139
    const/16 v3, 0xa

    .line 140
    .line 141
    invoke-static {v3}, Lcom/google/protobuf/k;->b(I)I

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    add-int/2addr v0, v3

    .line 146
    :cond_a
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 147
    .line 148
    and-int/lit16 v3, v3, 0x400

    .line 149
    .line 150
    if-eqz v3, :cond_b

    .line 151
    .line 152
    const/16 v3, 0xb

    .line 153
    .line 154
    invoke-static {v3}, Lcom/google/protobuf/k;->b(I)I

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    add-int/2addr v0, v3

    .line 159
    :cond_b
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 160
    .line 161
    and-int/lit16 v3, v3, 0x800

    .line 162
    .line 163
    if-eqz v3, :cond_c

    .line 164
    .line 165
    const/16 v3, 0xc

    .line 166
    .line 167
    iget-object v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemMediaApplication_:Ljava/lang/Object;

    .line 168
    .line 169
    invoke-static {v3, v9}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    add-int/2addr v0, v3

    .line 174
    :cond_c
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 175
    .line 176
    and-int/lit16 v3, v3, 0x1000

    .line 177
    .line 178
    if-eqz v3, :cond_d

    .line 179
    .line 180
    const/16 v3, 0xd

    .line 181
    .line 182
    invoke-static {v3}, Lcom/google/protobuf/k;->b(I)I

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    add-int/2addr v0, v3

    .line 187
    :cond_d
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 188
    .line 189
    and-int/lit16 v3, v3, 0x2000

    .line 190
    .line 191
    if-eqz v3, :cond_e

    .line 192
    .line 193
    const/16 v3, 0xe

    .line 194
    .line 195
    invoke-static {v3}, Lcom/google/protobuf/k;->b(I)I

    .line 196
    .line 197
    .line 198
    move-result v3

    .line 199
    add-int/2addr v0, v3

    .line 200
    :cond_e
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 201
    .line 202
    and-int/lit16 v3, v3, 0x4000

    .line 203
    .line 204
    if-eqz v3, :cond_f

    .line 205
    .line 206
    const/16 v3, 0xf

    .line 207
    .line 208
    invoke-static {v3}, Lcom/google/protobuf/k;->b(I)I

    .line 209
    .line 210
    .line 211
    move-result v3

    .line 212
    add-int/2addr v0, v3

    .line 213
    :cond_f
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 214
    .line 215
    const v9, 0x8000

    .line 216
    .line 217
    .line 218
    and-int/2addr v3, v9

    .line 219
    if-eqz v3, :cond_10

    .line 220
    .line 221
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bluetoothAddress_:Lcom/google/protobuf/h;

    .line 222
    .line 223
    invoke-static {v7, v3}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 224
    .line 225
    .line 226
    move-result v3

    .line 227
    add-int/2addr v0, v3

    .line 228
    :cond_10
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 229
    .line 230
    const/high16 v10, 0x10000

    .line 231
    .line 232
    and-int/2addr v3, v10

    .line 233
    if-eqz v3, :cond_11

    .line 234
    .line 235
    const/16 v3, 0x11

    .line 236
    .line 237
    iget v11, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->sharedQueueVersion_:I

    .line 238
    .line 239
    invoke-static {v3, v11}, Lcom/google/protobuf/k;->r(II)I

    .line 240
    .line 241
    .line 242
    move-result v3

    .line 243
    add-int/2addr v0, v3

    .line 244
    :cond_11
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 245
    .line 246
    const/high16 v11, 0x20000

    .line 247
    .line 248
    and-int/2addr v3, v11

    .line 249
    if-eqz v3, :cond_12

    .line 250
    .line 251
    const/16 v3, 0x13

    .line 252
    .line 253
    iget-object v11, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceUID_:Ljava/lang/Object;

    .line 254
    .line 255
    invoke-static {v3, v11}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 256
    .line 257
    .line 258
    move-result v3

    .line 259
    add-int/2addr v0, v3

    .line 260
    :cond_12
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 261
    .line 262
    const/high16 v11, 0x40000

    .line 263
    .line 264
    and-int/2addr v3, v11

    .line 265
    if-eqz v3, :cond_13

    .line 266
    .line 267
    const/16 v3, 0x14

    .line 268
    .line 269
    iget-object v11, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->managedConfigDeviceID_:Ljava/lang/Object;

    .line 270
    .line 271
    invoke-static {v3, v11}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 272
    .line 273
    .line 274
    move-result v3

    .line 275
    add-int/2addr v0, v3

    .line 276
    :cond_13
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 277
    .line 278
    const/high16 v11, 0x80000

    .line 279
    .line 280
    and-int/2addr v3, v11

    .line 281
    if-eqz v3, :cond_14

    .line 282
    .line 283
    const/16 v3, 0x15

    .line 284
    .line 285
    iget v11, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceClass_:I

    .line 286
    .line 287
    invoke-static {v3, v11}, Lcom/google/protobuf/k;->f(II)I

    .line 288
    .line 289
    .line 290
    move-result v3

    .line 291
    add-int/2addr v0, v3

    .line 292
    :cond_14
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 293
    .line 294
    const/high16 v11, 0x100000

    .line 295
    .line 296
    and-int/2addr v3, v11

    .line 297
    if-eqz v3, :cond_15

    .line 298
    .line 299
    const/16 v3, 0x16

    .line 300
    .line 301
    iget v11, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->logicalDeviceCount_:I

    .line 302
    .line 303
    invoke-static {v3, v11}, Lcom/google/protobuf/k;->r(II)I

    .line 304
    .line 305
    .line 306
    move-result v3

    .line 307
    add-int/2addr v0, v3

    .line 308
    :cond_15
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 309
    .line 310
    const/high16 v11, 0x200000

    .line 311
    .line 312
    and-int/2addr v3, v11

    .line 313
    if-eqz v3, :cond_16

    .line 314
    .line 315
    const/16 v3, 0x17

    .line 316
    .line 317
    invoke-static {v3}, Lcom/google/protobuf/k;->b(I)I

    .line 318
    .line 319
    .line 320
    move-result v3

    .line 321
    add-int/2addr v0, v3

    .line 322
    :cond_16
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 323
    .line 324
    const/high16 v11, 0x400000

    .line 325
    .line 326
    and-int/2addr v3, v11

    .line 327
    if-eqz v3, :cond_17

    .line 328
    .line 329
    const/16 v3, 0x18

    .line 330
    .line 331
    invoke-static {v3}, Lcom/google/protobuf/k;->b(I)I

    .line 332
    .line 333
    .line 334
    move-result v3

    .line 335
    add-int/2addr v0, v3

    .line 336
    :cond_17
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 337
    .line 338
    const/high16 v11, 0x800000

    .line 339
    .line 340
    and-int/2addr v3, v11

    .line 341
    if-eqz v3, :cond_18

    .line 342
    .line 343
    const/16 v3, 0x19

    .line 344
    .line 345
    iget-object v11, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->tightSyncUID_:Ljava/lang/Object;

    .line 346
    .line 347
    invoke-static {v3, v11}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 348
    .line 349
    .line 350
    move-result v3

    .line 351
    add-int/2addr v0, v3

    .line 352
    :cond_18
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 353
    .line 354
    const/high16 v11, 0x1000000

    .line 355
    .line 356
    and-int/2addr v3, v11

    .line 357
    if-eqz v3, :cond_19

    .line 358
    .line 359
    const/16 v3, 0x1a

    .line 360
    .line 361
    iget-object v11, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupUID_:Ljava/lang/Object;

    .line 362
    .line 363
    invoke-static {v3, v11}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 364
    .line 365
    .line 366
    move-result v3

    .line 367
    add-int/2addr v0, v3

    .line 368
    :cond_19
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 369
    .line 370
    const/high16 v11, 0x2000000

    .line 371
    .line 372
    and-int/2addr v3, v11

    .line 373
    if-eqz v3, :cond_1a

    .line 374
    .line 375
    const/16 v3, 0x1b

    .line 376
    .line 377
    iget-object v11, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupName_:Ljava/lang/Object;

    .line 378
    .line 379
    invoke-static {v3, v11}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 380
    .line 381
    .line 382
    move-result v3

    .line 383
    add-int/2addr v0, v3

    .line 384
    :cond_1a
    move v3, v2

    .line 385
    :goto_1
    iget-object v11, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupedDevices_:Ljava/util/List;

    .line 386
    .line 387
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 388
    .line 389
    .line 390
    move-result v11

    .line 391
    if-ge v3, v11, :cond_1b

    .line 392
    .line 393
    iget-object v11, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupedDevices_:Ljava/util/List;

    .line 394
    .line 395
    invoke-interface {v11, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v11

    .line 399
    check-cast v11, Lcom/google/protobuf/g0;

    .line 400
    .line 401
    const/16 v12, 0x1c

    .line 402
    .line 403
    invoke-static {v12, v11}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 404
    .line 405
    .line 406
    move-result v11

    .line 407
    add-int/2addr v0, v11

    .line 408
    add-int/lit8 v3, v3, 0x1

    .line 409
    .line 410
    goto :goto_1

    .line 411
    :cond_1b
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 412
    .line 413
    const/high16 v11, 0x4000000

    .line 414
    .line 415
    and-int/2addr v3, v11

    .line 416
    if-eqz v3, :cond_1c

    .line 417
    .line 418
    const/16 v3, 0x1d

    .line 419
    .line 420
    invoke-static {v3}, Lcom/google/protobuf/k;->b(I)I

    .line 421
    .line 422
    .line 423
    move-result v3

    .line 424
    add-int/2addr v0, v3

    .line 425
    :cond_1c
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 426
    .line 427
    const/high16 v11, 0x8000000

    .line 428
    .line 429
    and-int/2addr v3, v11

    .line 430
    if-eqz v3, :cond_1d

    .line 431
    .line 432
    const/16 v3, 0x1e

    .line 433
    .line 434
    invoke-static {v3}, Lcom/google/protobuf/k;->b(I)I

    .line 435
    .line 436
    .line 437
    move-result v3

    .line 438
    add-int/2addr v0, v3

    .line 439
    :cond_1d
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 440
    .line 441
    const/high16 v11, 0x10000000

    .line 442
    .line 443
    and-int/2addr v3, v11

    .line 444
    if-eqz v3, :cond_1e

    .line 445
    .line 446
    const/16 v3, 0x1f

    .line 447
    .line 448
    iget-object v11, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemPodcastApplication_:Ljava/lang/Object;

    .line 449
    .line 450
    invoke-static {v3, v11}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 451
    .line 452
    .line 453
    move-result v3

    .line 454
    add-int/2addr v0, v3

    .line 455
    :cond_1e
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 456
    .line 457
    const/high16 v11, 0x20000000

    .line 458
    .line 459
    and-int/2addr v3, v11

    .line 460
    if-eqz v3, :cond_1f

    .line 461
    .line 462
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 463
    .line 464
    invoke-static {v8, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 465
    .line 466
    .line 467
    move-result v3

    .line 468
    add-int/2addr v0, v3

    .line 469
    :cond_1f
    move v3, v2

    .line 470
    move v11, v3

    .line 471
    :goto_2
    iget-object v12, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airplayReceivers_:Lcom/google/protobuf/Q;

    .line 472
    .line 473
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 474
    .line 475
    .line 476
    move-result v12

    .line 477
    if-ge v3, v12, :cond_20

    .line 478
    .line 479
    iget-object v12, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airplayReceivers_:Lcom/google/protobuf/Q;

    .line 480
    .line 481
    invoke-interface {v12, v3}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v12

    .line 485
    invoke-static {v12}, Lcom/google/protobuf/I;->computeStringSizeNoTag(Ljava/lang/Object;)I

    .line 486
    .line 487
    .line 488
    move-result v12

    .line 489
    add-int/2addr v11, v12

    .line 490
    add-int/lit8 v3, v3, 0x1

    .line 491
    .line 492
    goto :goto_2

    .line 493
    :cond_20
    add-int/2addr v0, v11

    .line 494
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAirplayReceiversList()Lcom/google/protobuf/w0;

    .line 495
    .line 496
    .line 497
    move-result-object v3

    .line 498
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 499
    .line 500
    .line 501
    move-result v3

    .line 502
    mul-int/2addr v3, v4

    .line 503
    add-int/2addr v3, v0

    .line 504
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 505
    .line 506
    const/high16 v11, 0x40000000    # 2.0f

    .line 507
    .line 508
    and-int/2addr v0, v11

    .line 509
    if-eqz v0, :cond_21

    .line 510
    .line 511
    const/16 v0, 0x22

    .line 512
    .line 513
    iget-object v11, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->linkAgent_:Ljava/lang/Object;

    .line 514
    .line 515
    invoke-static {v0, v11}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 516
    .line 517
    .line 518
    move-result v0

    .line 519
    add-int/2addr v3, v0

    .line 520
    :cond_21
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 521
    .line 522
    const/high16 v11, -0x80000000

    .line 523
    .line 524
    and-int/2addr v0, v11

    .line 525
    if-eqz v0, :cond_22

    .line 526
    .line 527
    const/16 v0, 0x23

    .line 528
    .line 529
    iget-object v11, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterID_:Ljava/lang/Object;

    .line 530
    .line 531
    invoke-static {v0, v11}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 532
    .line 533
    .line 534
    move-result v0

    .line 535
    add-int/2addr v3, v0

    .line 536
    :cond_22
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 537
    .line 538
    and-int/2addr v0, v1

    .line 539
    if-eqz v0, :cond_23

    .line 540
    .line 541
    const/16 v0, 0x24

    .line 542
    .line 543
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterLeaderID_:Ljava/lang/Object;

    .line 544
    .line 545
    invoke-static {v0, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 546
    .line 547
    .line 548
    move-result v0

    .line 549
    add-int/2addr v3, v0

    .line 550
    :cond_23
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 551
    .line 552
    and-int/2addr v0, v4

    .line 553
    if-eqz v0, :cond_24

    .line 554
    .line 555
    const/16 v0, 0x25

    .line 556
    .line 557
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterType_:I

    .line 558
    .line 559
    invoke-static {v0, v1}, Lcom/google/protobuf/k;->r(II)I

    .line 560
    .line 561
    .line 562
    move-result v0

    .line 563
    add-int/2addr v3, v0

    .line 564
    :cond_24
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 565
    .line 566
    and-int/2addr v0, v5

    .line 567
    if-eqz v0, :cond_25

    .line 568
    .line 569
    const/16 v0, 0x26

    .line 570
    .line 571
    invoke-static {v0}, Lcom/google/protobuf/k;->b(I)I

    .line 572
    .line 573
    .line 574
    move-result v0

    .line 575
    add-int/2addr v3, v0

    .line 576
    :cond_25
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 577
    .line 578
    and-int/2addr v0, v6

    .line 579
    if-eqz v0, :cond_26

    .line 580
    .line 581
    const/16 v0, 0x27

    .line 582
    .line 583
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->modelID_:Ljava/lang/Object;

    .line 584
    .line 585
    invoke-static {v0, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 586
    .line 587
    .line 588
    move-result v0

    .line 589
    add-int/2addr v3, v0

    .line 590
    :cond_26
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 591
    .line 592
    and-int/2addr v0, v7

    .line 593
    if-eqz v0, :cond_27

    .line 594
    .line 595
    const/16 v0, 0x28

    .line 596
    .line 597
    invoke-static {v0}, Lcom/google/protobuf/k;->b(I)I

    .line 598
    .line 599
    .line 600
    move-result v0

    .line 601
    add-int/2addr v3, v0

    .line 602
    :cond_27
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 603
    .line 604
    and-int/2addr v0, v8

    .line 605
    if-eqz v0, :cond_28

    .line 606
    .line 607
    const/16 v0, 0x29

    .line 608
    .line 609
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->routingContextID_:Ljava/lang/Object;

    .line 610
    .line 611
    invoke-static {v0, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 612
    .line 613
    .line 614
    move-result v0

    .line 615
    add-int/2addr v3, v0

    .line 616
    :cond_28
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 617
    .line 618
    and-int/lit8 v0, v0, 0x40

    .line 619
    .line 620
    if-eqz v0, :cond_29

    .line 621
    .line 622
    const/16 v0, 0x2a

    .line 623
    .line 624
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airPlayGroupID_:Ljava/lang/Object;

    .line 625
    .line 626
    invoke-static {v0, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 627
    .line 628
    .line 629
    move-result v0

    .line 630
    add-int/2addr v3, v0

    .line 631
    :cond_29
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 632
    .line 633
    and-int/lit16 v0, v0, 0x80

    .line 634
    .line 635
    if-eqz v0, :cond_2a

    .line 636
    .line 637
    const/16 v0, 0x2b

    .line 638
    .line 639
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBooksApplication_:Ljava/lang/Object;

    .line 640
    .line 641
    invoke-static {v0, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 642
    .line 643
    .line 644
    move-result v0

    .line 645
    add-int/2addr v3, v0

    .line 646
    :cond_2a
    move v0, v2

    .line 647
    :goto_3
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusteredDevices_:Ljava/util/List;

    .line 648
    .line 649
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 650
    .line 651
    .line 652
    move-result v1

    .line 653
    if-ge v0, v1, :cond_2b

    .line 654
    .line 655
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusteredDevices_:Ljava/util/List;

    .line 656
    .line 657
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 658
    .line 659
    .line 660
    move-result-object v1

    .line 661
    check-cast v1, Lcom/google/protobuf/g0;

    .line 662
    .line 663
    const/16 v4, 0x2c

    .line 664
    .line 665
    invoke-static {v4, v1}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 666
    .line 667
    .line 668
    move-result v1

    .line 669
    add-int/2addr v3, v1

    .line 670
    add-int/lit8 v0, v0, 0x1

    .line 671
    .line 672
    goto :goto_3

    .line 673
    :cond_2b
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 674
    .line 675
    and-int/lit16 v0, v0, 0x100

    .line 676
    .line 677
    if-eqz v0, :cond_2c

    .line 678
    .line 679
    const/16 v0, 0x2d

    .line 680
    .line 681
    invoke-static {v0}, Lcom/google/protobuf/k;->b(I)I

    .line 682
    .line 683
    .line 684
    move-result v0

    .line 685
    add-int/2addr v3, v0

    .line 686
    :cond_2c
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 687
    .line 688
    and-int/lit16 v0, v0, 0x200

    .line 689
    .line 690
    if-eqz v0, :cond_2d

    .line 691
    .line 692
    const/16 v0, 0x2e

    .line 693
    .line 694
    invoke-static {v0}, Lcom/google/protobuf/k;->b(I)I

    .line 695
    .line 696
    .line 697
    move-result v0

    .line 698
    add-int/2addr v3, v0

    .line 699
    :cond_2d
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 700
    .line 701
    and-int/lit16 v0, v0, 0x400

    .line 702
    .line 703
    if-eqz v0, :cond_2e

    .line 704
    .line 705
    const/16 v0, 0x2f

    .line 706
    .line 707
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->lastKnownClusterType_:I

    .line 708
    .line 709
    invoke-static {v0, v1}, Lcom/google/protobuf/k;->r(II)I

    .line 710
    .line 711
    .line 712
    move-result v0

    .line 713
    add-int/2addr v3, v0

    .line 714
    :cond_2e
    :goto_4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allClusteredDevices_:Ljava/util/List;

    .line 715
    .line 716
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 717
    .line 718
    .line 719
    move-result v0

    .line 720
    if-ge v2, v0, :cond_2f

    .line 721
    .line 722
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allClusteredDevices_:Ljava/util/List;

    .line 723
    .line 724
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 725
    .line 726
    .line 727
    move-result-object v0

    .line 728
    check-cast v0, Lcom/google/protobuf/g0;

    .line 729
    .line 730
    const/16 v1, 0x30

    .line 731
    .line 732
    invoke-static {v1, v0}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 733
    .line 734
    .line 735
    move-result v0

    .line 736
    add-int/2addr v3, v0

    .line 737
    add-int/lit8 v2, v2, 0x1

    .line 738
    .line 739
    goto :goto_4

    .line 740
    :cond_2f
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 741
    .line 742
    and-int/lit16 v0, v0, 0x800

    .line 743
    .line 744
    if-eqz v0, :cond_30

    .line 745
    .line 746
    const/16 v0, 0x31

    .line 747
    .line 748
    invoke-static {v0}, Lcom/google/protobuf/k;->b(I)I

    .line 749
    .line 750
    .line 751
    move-result v0

    .line 752
    add-int/2addr v3, v0

    .line 753
    :cond_30
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 754
    .line 755
    and-int/lit16 v0, v0, 0x1000

    .line 756
    .line 757
    if-eqz v0, :cond_31

    .line 758
    .line 759
    const/16 v0, 0x32

    .line 760
    .line 761
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->computerName_:Ljava/lang/Object;

    .line 762
    .line 763
    invoke-static {v0, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 764
    .line 765
    .line 766
    move-result v0

    .line 767
    add-int/2addr v3, v0

    .line 768
    :cond_31
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 769
    .line 770
    and-int/lit16 v0, v0, 0x2000

    .line 771
    .line 772
    if-eqz v0, :cond_32

    .line 773
    .line 774
    const/16 v0, 0x33

    .line 775
    .line 776
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->configuredClusterSize_:I

    .line 777
    .line 778
    invoke-static {v0, v1}, Lcom/google/protobuf/k;->r(II)I

    .line 779
    .line 780
    .line 781
    move-result v0

    .line 782
    add-int/2addr v3, v0

    .line 783
    :cond_32
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 784
    .line 785
    and-int/lit16 v0, v0, 0x4000

    .line 786
    .line 787
    if-eqz v0, :cond_33

    .line 788
    .line 789
    const/16 v0, 0x34

    .line 790
    .line 791
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->preferredEncoding_:I

    .line 792
    .line 793
    invoke-static {v0, v1}, Lcom/google/protobuf/k;->f(II)I

    .line 794
    .line 795
    .line 796
    move-result v0

    .line 797
    add-int/2addr v3, v0

    .line 798
    :cond_33
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 799
    .line 800
    and-int/2addr v0, v9

    .line 801
    if-eqz v0, :cond_34

    .line 802
    .line 803
    const/16 v0, 0x36

    .line 804
    .line 805
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLeaderDeviceInfo()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 806
    .line 807
    .line 808
    move-result-object v1

    .line 809
    invoke-static {v0, v1}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 810
    .line 811
    .line 812
    move-result v0

    .line 813
    add-int/2addr v3, v0

    .line 814
    :cond_34
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 815
    .line 816
    and-int/2addr v0, v10

    .line 817
    if-eqz v0, :cond_35

    .line 818
    .line 819
    const/16 v0, 0x37

    .line 820
    .line 821
    invoke-static {v0}, Lcom/google/protobuf/k;->b(I)I

    .line 822
    .line 823
    .line 824
    move-result v0

    .line 825
    add-int/2addr v3, v0

    .line 826
    :cond_35
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 827
    .line 828
    .line 829
    move-result-object v0

    .line 830
    invoke-virtual {v0}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 831
    .line 832
    .line 833
    move-result v0

    .line 834
    add-int/2addr v0, v3

    .line 835
    iput v0, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 836
    .line 837
    return v0
.end method

.method public getSharedQueueVersion()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->sharedQueueVersion_:I

    .line 2
    .line 3
    return p0
.end method

.method public getSupportsACL()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsACL_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSupportsExtendedMotion()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsExtendedMotion_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSupportsMultiplayer()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsMultiplayer_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSupportsOutputContextSync()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsOutputContextSync_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSupportsSharedQueue()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsSharedQueue_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSupportsSystemPairing()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsSystemPairing_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSystemBooksApplication()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBooksApplication_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBooksApplication_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getSystemBooksApplicationBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBooksApplication_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBooksApplication_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBuildVersion_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBuildVersion_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getSystemBuildVersionBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBuildVersion_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBuildVersion_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemMediaApplication_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemMediaApplication_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getSystemMediaApplicationBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemMediaApplication_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemMediaApplication_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemPodcastApplication_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemPodcastApplication_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getSystemPodcastApplicationBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemPodcastApplication_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemPodcastApplication_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->tightSyncUID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->tightSyncUID_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getTightSyncUIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->tightSyncUID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->tightSyncUID_:Ljava/lang/Object;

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
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->tightlySyncedGroup_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getUniqueIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getUniqueIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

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

.method public hasAirPlayGroupID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasAllowsPairing()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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

.method public hasClusterLeaderID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasClusterType()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasComputerName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasConfiguredClusterSize()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasConnected()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasGroupName()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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

.method public hasIsClusterAware()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasIsClusterLeader()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasIsGroupLeader()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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

.method public hasIsProxyGroupPlayer()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasLastSupportedMessageType()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasLinkAgent()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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

.method public hasLocalizedModelName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasPreferredEncoding()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasProtocolVersion()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasSenderDefaultGroupUID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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

.method public hasSharedQueueVersion()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasSupportsOutputContextSync()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasSupportsSharedQueue()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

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

.method public hasSystemBuildVersion()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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

.method public hasTightSyncUID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasUniqueIdentifier()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getUniqueIdentifier()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasName()Z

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
    const/4 v3, 0x2

    .line 49
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getName()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLocalizedModelName()Z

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
    const/4 v3, 0x3

    .line 71
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLocalizedModelName()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    add-int/2addr v0, v1

    .line 84
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemBuildVersion()Z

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
    const/4 v3, 0x4

    .line 93
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSystemBuildVersion()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    add-int/2addr v0, v1

    .line 106
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasApplicationBundleIdentifier()Z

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
    const/4 v3, 0x5

    .line 115
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getApplicationBundleIdentifier()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    add-int/2addr v0, v1

    .line 128
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasApplicationBundleVersion()Z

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
    const/4 v3, 0x6

    .line 137
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getApplicationBundleVersion()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    add-int/2addr v0, v1

    .line 150
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasProtocolVersion()Z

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
    const/4 v3, 0x7

    .line 159
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getProtocolVersion()J

    .line 164
    .line 165
    .line 166
    move-result-wide v3

    .line 167
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    add-int/2addr v0, v1

    .line 172
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLastSupportedMessageType()Z

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    if-eqz v1, :cond_8

    .line 177
    .line 178
    const/16 v1, 0x25

    .line 179
    .line 180
    const/16 v3, 0x8

    .line 181
    .line 182
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLastSupportedMessageType()I

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    add-int/2addr v0, v1

    .line 191
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsSystemPairing()Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    if-eqz v1, :cond_9

    .line 196
    .line 197
    const/16 v1, 0x25

    .line 198
    .line 199
    const/16 v3, 0x9

    .line 200
    .line 201
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsSystemPairing()Z

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    add-int/2addr v0, v1

    .line 214
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasAllowsPairing()Z

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    if-eqz v1, :cond_a

    .line 219
    .line 220
    const/16 v1, 0x25

    .line 221
    .line 222
    const/16 v3, 0xa

    .line 223
    .line 224
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAllowsPairing()Z

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    add-int/2addr v0, v1

    .line 237
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasConnected()Z

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    if-eqz v1, :cond_b

    .line 242
    .line 243
    const/16 v1, 0x25

    .line 244
    .line 245
    const/16 v3, 0xb

    .line 246
    .line 247
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 248
    .line 249
    .line 250
    move-result v0

    .line 251
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getConnected()Z

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 256
    .line 257
    .line 258
    move-result v1

    .line 259
    add-int/2addr v0, v1

    .line 260
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemMediaApplication()Z

    .line 261
    .line 262
    .line 263
    move-result v1

    .line 264
    if-eqz v1, :cond_c

    .line 265
    .line 266
    const/16 v1, 0x25

    .line 267
    .line 268
    const/16 v3, 0xc

    .line 269
    .line 270
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSystemMediaApplication()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    add-int/2addr v0, v1

    .line 283
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsACL()Z

    .line 284
    .line 285
    .line 286
    move-result v1

    .line 287
    if-eqz v1, :cond_d

    .line 288
    .line 289
    const/16 v1, 0x25

    .line 290
    .line 291
    const/16 v3, 0xd

    .line 292
    .line 293
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 294
    .line 295
    .line 296
    move-result v0

    .line 297
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsACL()Z

    .line 298
    .line 299
    .line 300
    move-result v1

    .line 301
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    add-int/2addr v0, v1

    .line 306
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsSharedQueue()Z

    .line 307
    .line 308
    .line 309
    move-result v1

    .line 310
    if-eqz v1, :cond_e

    .line 311
    .line 312
    const/16 v1, 0x25

    .line 313
    .line 314
    const/16 v3, 0xe

    .line 315
    .line 316
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsSharedQueue()Z

    .line 321
    .line 322
    .line 323
    move-result v1

    .line 324
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 325
    .line 326
    .line 327
    move-result v1

    .line 328
    add-int/2addr v0, v1

    .line 329
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsExtendedMotion()Z

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    if-eqz v1, :cond_f

    .line 334
    .line 335
    const/16 v1, 0x25

    .line 336
    .line 337
    const/16 v3, 0xf

    .line 338
    .line 339
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 340
    .line 341
    .line 342
    move-result v0

    .line 343
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsExtendedMotion()Z

    .line 344
    .line 345
    .line 346
    move-result v1

    .line 347
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 348
    .line 349
    .line 350
    move-result v1

    .line 351
    add-int/2addr v0, v1

    .line 352
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasBluetoothAddress()Z

    .line 353
    .line 354
    .line 355
    move-result v1

    .line 356
    if-eqz v1, :cond_10

    .line 357
    .line 358
    const/16 v1, 0x25

    .line 359
    .line 360
    const/16 v3, 0x10

    .line 361
    .line 362
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 363
    .line 364
    .line 365
    move-result v0

    .line 366
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getBluetoothAddress()Lcom/google/protobuf/h;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 371
    .line 372
    .line 373
    move-result v1

    .line 374
    add-int/2addr v0, v1

    .line 375
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSharedQueueVersion()Z

    .line 376
    .line 377
    .line 378
    move-result v1

    .line 379
    if-eqz v1, :cond_11

    .line 380
    .line 381
    const/16 v1, 0x25

    .line 382
    .line 383
    const/16 v3, 0x11

    .line 384
    .line 385
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 386
    .line 387
    .line 388
    move-result v0

    .line 389
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSharedQueueVersion()I

    .line 390
    .line 391
    .line 392
    move-result v1

    .line 393
    add-int/2addr v0, v1

    .line 394
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasDeviceUID()Z

    .line 395
    .line 396
    .line 397
    move-result v1

    .line 398
    if-eqz v1, :cond_12

    .line 399
    .line 400
    const/16 v1, 0x25

    .line 401
    .line 402
    const/16 v3, 0x13

    .line 403
    .line 404
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 405
    .line 406
    .line 407
    move-result v0

    .line 408
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getDeviceUID()Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v1

    .line 412
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 413
    .line 414
    .line 415
    move-result v1

    .line 416
    add-int/2addr v0, v1

    .line 417
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasManagedConfigDeviceID()Z

    .line 418
    .line 419
    .line 420
    move-result v1

    .line 421
    if-eqz v1, :cond_13

    .line 422
    .line 423
    const/16 v1, 0x25

    .line 424
    .line 425
    const/16 v3, 0x14

    .line 426
    .line 427
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 428
    .line 429
    .line 430
    move-result v0

    .line 431
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getManagedConfigDeviceID()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v1

    .line 435
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 436
    .line 437
    .line 438
    move-result v1

    .line 439
    add-int/2addr v0, v1

    .line 440
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasDeviceClass()Z

    .line 441
    .line 442
    .line 443
    move-result v1

    .line 444
    if-eqz v1, :cond_14

    .line 445
    .line 446
    const/16 v1, 0x25

    .line 447
    .line 448
    const/16 v3, 0x15

    .line 449
    .line 450
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 451
    .line 452
    .line 453
    move-result v0

    .line 454
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceClass_:I

    .line 455
    .line 456
    add-int/2addr v0, v1

    .line 457
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLogicalDeviceCount()Z

    .line 458
    .line 459
    .line 460
    move-result v1

    .line 461
    if-eqz v1, :cond_15

    .line 462
    .line 463
    const/16 v1, 0x25

    .line 464
    .line 465
    const/16 v3, 0x16

    .line 466
    .line 467
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 468
    .line 469
    .line 470
    move-result v0

    .line 471
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLogicalDeviceCount()I

    .line 472
    .line 473
    .line 474
    move-result v1

    .line 475
    add-int/2addr v0, v1

    .line 476
    :cond_15
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasTightlySyncedGroup()Z

    .line 477
    .line 478
    .line 479
    move-result v1

    .line 480
    if-eqz v1, :cond_16

    .line 481
    .line 482
    const/16 v1, 0x25

    .line 483
    .line 484
    const/16 v3, 0x17

    .line 485
    .line 486
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 487
    .line 488
    .line 489
    move-result v0

    .line 490
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getTightlySyncedGroup()Z

    .line 491
    .line 492
    .line 493
    move-result v1

    .line 494
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 495
    .line 496
    .line 497
    move-result v1

    .line 498
    add-int/2addr v0, v1

    .line 499
    :cond_16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsProxyGroupPlayer()Z

    .line 500
    .line 501
    .line 502
    move-result v1

    .line 503
    if-eqz v1, :cond_17

    .line 504
    .line 505
    const/16 v1, 0x25

    .line 506
    .line 507
    const/16 v3, 0x18

    .line 508
    .line 509
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 510
    .line 511
    .line 512
    move-result v0

    .line 513
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsProxyGroupPlayer()Z

    .line 514
    .line 515
    .line 516
    move-result v1

    .line 517
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 518
    .line 519
    .line 520
    move-result v1

    .line 521
    add-int/2addr v0, v1

    .line 522
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasTightSyncUID()Z

    .line 523
    .line 524
    .line 525
    move-result v1

    .line 526
    if-eqz v1, :cond_18

    .line 527
    .line 528
    const/16 v1, 0x25

    .line 529
    .line 530
    const/16 v3, 0x19

    .line 531
    .line 532
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 533
    .line 534
    .line 535
    move-result v0

    .line 536
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getTightSyncUID()Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object v1

    .line 540
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 541
    .line 542
    .line 543
    move-result v1

    .line 544
    add-int/2addr v0, v1

    .line 545
    :cond_18
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasGroupUID()Z

    .line 546
    .line 547
    .line 548
    move-result v1

    .line 549
    if-eqz v1, :cond_19

    .line 550
    .line 551
    const/16 v1, 0x25

    .line 552
    .line 553
    const/16 v3, 0x1a

    .line 554
    .line 555
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 556
    .line 557
    .line 558
    move-result v0

    .line 559
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getGroupUID()Ljava/lang/String;

    .line 560
    .line 561
    .line 562
    move-result-object v1

    .line 563
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 564
    .line 565
    .line 566
    move-result v1

    .line 567
    add-int/2addr v0, v1

    .line 568
    :cond_19
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasGroupName()Z

    .line 569
    .line 570
    .line 571
    move-result v1

    .line 572
    if-eqz v1, :cond_1a

    .line 573
    .line 574
    const/16 v1, 0x25

    .line 575
    .line 576
    const/16 v3, 0x1b

    .line 577
    .line 578
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 579
    .line 580
    .line 581
    move-result v0

    .line 582
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getGroupName()Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object v1

    .line 586
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 587
    .line 588
    .line 589
    move-result v1

    .line 590
    add-int/2addr v0, v1

    .line 591
    :cond_1a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getGroupedDevicesCount()I

    .line 592
    .line 593
    .line 594
    move-result v1

    .line 595
    if-lez v1, :cond_1b

    .line 596
    .line 597
    const/16 v1, 0x25

    .line 598
    .line 599
    const/16 v3, 0x1c

    .line 600
    .line 601
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 602
    .line 603
    .line 604
    move-result v0

    .line 605
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getGroupedDevicesList()Ljava/util/List;

    .line 606
    .line 607
    .line 608
    move-result-object v1

    .line 609
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 610
    .line 611
    .line 612
    move-result v1

    .line 613
    add-int/2addr v0, v1

    .line 614
    :cond_1b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsGroupLeader()Z

    .line 615
    .line 616
    .line 617
    move-result v1

    .line 618
    const/16 v3, 0x1d

    .line 619
    .line 620
    if-eqz v1, :cond_1c

    .line 621
    .line 622
    const/16 v1, 0x25

    .line 623
    .line 624
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 625
    .line 626
    .line 627
    move-result v0

    .line 628
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsGroupLeader()Z

    .line 629
    .line 630
    .line 631
    move-result v1

    .line 632
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 633
    .line 634
    .line 635
    move-result v1

    .line 636
    add-int/2addr v0, v1

    .line 637
    :cond_1c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsAirplayActive()Z

    .line 638
    .line 639
    .line 640
    move-result v1

    .line 641
    if-eqz v1, :cond_1d

    .line 642
    .line 643
    const/16 v1, 0x25

    .line 644
    .line 645
    const/16 v4, 0x1e

    .line 646
    .line 647
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 648
    .line 649
    .line 650
    move-result v0

    .line 651
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsAirplayActive()Z

    .line 652
    .line 653
    .line 654
    move-result v1

    .line 655
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 656
    .line 657
    .line 658
    move-result v1

    .line 659
    add-int/2addr v0, v1

    .line 660
    :cond_1d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemPodcastApplication()Z

    .line 661
    .line 662
    .line 663
    move-result v1

    .line 664
    if-eqz v1, :cond_1e

    .line 665
    .line 666
    const/16 v1, 0x25

    .line 667
    .line 668
    const/16 v4, 0x1f

    .line 669
    .line 670
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 671
    .line 672
    .line 673
    move-result v0

    .line 674
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSystemPodcastApplication()Ljava/lang/String;

    .line 675
    .line 676
    .line 677
    move-result-object v1

    .line 678
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 679
    .line 680
    .line 681
    move-result v1

    .line 682
    add-int/2addr v0, v1

    .line 683
    :cond_1e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSenderDefaultGroupUID()Z

    .line 684
    .line 685
    .line 686
    move-result v1

    .line 687
    if-eqz v1, :cond_1f

    .line 688
    .line 689
    const/16 v1, 0x25

    .line 690
    .line 691
    const/16 v4, 0x20

    .line 692
    .line 693
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 694
    .line 695
    .line 696
    move-result v0

    .line 697
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSenderDefaultGroupUID()Ljava/lang/String;

    .line 698
    .line 699
    .line 700
    move-result-object v1

    .line 701
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 702
    .line 703
    .line 704
    move-result v1

    .line 705
    add-int/2addr v0, v1

    .line 706
    :cond_1f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAirplayReceiversCount()I

    .line 707
    .line 708
    .line 709
    move-result v1

    .line 710
    if-lez v1, :cond_20

    .line 711
    .line 712
    const/16 v1, 0x25

    .line 713
    .line 714
    const/16 v4, 0x21

    .line 715
    .line 716
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 717
    .line 718
    .line 719
    move-result v0

    .line 720
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAirplayReceiversList()Lcom/google/protobuf/w0;

    .line 721
    .line 722
    .line 723
    move-result-object v1

    .line 724
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 725
    .line 726
    .line 727
    move-result v1

    .line 728
    add-int/2addr v0, v1

    .line 729
    :cond_20
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLinkAgent()Z

    .line 730
    .line 731
    .line 732
    move-result v1

    .line 733
    if-eqz v1, :cond_21

    .line 734
    .line 735
    const/16 v1, 0x25

    .line 736
    .line 737
    const/16 v4, 0x22

    .line 738
    .line 739
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 740
    .line 741
    .line 742
    move-result v0

    .line 743
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLinkAgent()Ljava/lang/String;

    .line 744
    .line 745
    .line 746
    move-result-object v1

    .line 747
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 748
    .line 749
    .line 750
    move-result v1

    .line 751
    add-int/2addr v0, v1

    .line 752
    :cond_21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasClusterID()Z

    .line 753
    .line 754
    .line 755
    move-result v1

    .line 756
    if-eqz v1, :cond_22

    .line 757
    .line 758
    const/16 v1, 0x25

    .line 759
    .line 760
    const/16 v4, 0x23

    .line 761
    .line 762
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 763
    .line 764
    .line 765
    move-result v0

    .line 766
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getClusterID()Ljava/lang/String;

    .line 767
    .line 768
    .line 769
    move-result-object v1

    .line 770
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 771
    .line 772
    .line 773
    move-result v1

    .line 774
    add-int/2addr v0, v1

    .line 775
    :cond_22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasClusterLeaderID()Z

    .line 776
    .line 777
    .line 778
    move-result v1

    .line 779
    if-eqz v1, :cond_23

    .line 780
    .line 781
    const/16 v1, 0x25

    .line 782
    .line 783
    const/16 v4, 0x24

    .line 784
    .line 785
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 786
    .line 787
    .line 788
    move-result v0

    .line 789
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getClusterLeaderID()Ljava/lang/String;

    .line 790
    .line 791
    .line 792
    move-result-object v1

    .line 793
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 794
    .line 795
    .line 796
    move-result v1

    .line 797
    add-int/2addr v0, v1

    .line 798
    :cond_23
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasClusterType()Z

    .line 799
    .line 800
    .line 801
    move-result v1

    .line 802
    if-eqz v1, :cond_24

    .line 803
    .line 804
    const/16 v1, 0x25

    .line 805
    .line 806
    const/16 v4, 0x25

    .line 807
    .line 808
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 809
    .line 810
    .line 811
    move-result v0

    .line 812
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getClusterType()I

    .line 813
    .line 814
    .line 815
    move-result v1

    .line 816
    add-int/2addr v0, v1

    .line 817
    :cond_24
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsClusterAware()Z

    .line 818
    .line 819
    .line 820
    move-result v1

    .line 821
    if-eqz v1, :cond_25

    .line 822
    .line 823
    const/16 v1, 0x25

    .line 824
    .line 825
    const/16 v4, 0x26

    .line 826
    .line 827
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 828
    .line 829
    .line 830
    move-result v0

    .line 831
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsClusterAware()Z

    .line 832
    .line 833
    .line 834
    move-result v1

    .line 835
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 836
    .line 837
    .line 838
    move-result v1

    .line 839
    add-int/2addr v0, v1

    .line 840
    :cond_25
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasModelID()Z

    .line 841
    .line 842
    .line 843
    move-result v1

    .line 844
    if-eqz v1, :cond_26

    .line 845
    .line 846
    const/16 v1, 0x25

    .line 847
    .line 848
    const/16 v4, 0x27

    .line 849
    .line 850
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 851
    .line 852
    .line 853
    move-result v0

    .line 854
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getModelID()Ljava/lang/String;

    .line 855
    .line 856
    .line 857
    move-result-object v1

    .line 858
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 859
    .line 860
    .line 861
    move-result v1

    .line 862
    add-int/2addr v0, v1

    .line 863
    :cond_26
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsMultiplayer()Z

    .line 864
    .line 865
    .line 866
    move-result v1

    .line 867
    if-eqz v1, :cond_27

    .line 868
    .line 869
    const/16 v1, 0x25

    .line 870
    .line 871
    const/16 v4, 0x28

    .line 872
    .line 873
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 874
    .line 875
    .line 876
    move-result v0

    .line 877
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsMultiplayer()Z

    .line 878
    .line 879
    .line 880
    move-result v1

    .line 881
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 882
    .line 883
    .line 884
    move-result v1

    .line 885
    add-int/2addr v0, v1

    .line 886
    :cond_27
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasRoutingContextID()Z

    .line 887
    .line 888
    .line 889
    move-result v1

    .line 890
    if-eqz v1, :cond_28

    .line 891
    .line 892
    const/16 v1, 0x25

    .line 893
    .line 894
    const/16 v4, 0x29

    .line 895
    .line 896
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 897
    .line 898
    .line 899
    move-result v0

    .line 900
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getRoutingContextID()Ljava/lang/String;

    .line 901
    .line 902
    .line 903
    move-result-object v1

    .line 904
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 905
    .line 906
    .line 907
    move-result v1

    .line 908
    add-int/2addr v0, v1

    .line 909
    :cond_28
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasAirPlayGroupID()Z

    .line 910
    .line 911
    .line 912
    move-result v1

    .line 913
    if-eqz v1, :cond_29

    .line 914
    .line 915
    const/16 v1, 0x25

    .line 916
    .line 917
    const/16 v4, 0x2a

    .line 918
    .line 919
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 920
    .line 921
    .line 922
    move-result v0

    .line 923
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAirPlayGroupID()Ljava/lang/String;

    .line 924
    .line 925
    .line 926
    move-result-object v1

    .line 927
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 928
    .line 929
    .line 930
    move-result v1

    .line 931
    add-int/2addr v0, v1

    .line 932
    :cond_29
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSystemBooksApplication()Z

    .line 933
    .line 934
    .line 935
    move-result v1

    .line 936
    if-eqz v1, :cond_2a

    .line 937
    .line 938
    const/16 v1, 0x25

    .line 939
    .line 940
    const/16 v4, 0x2b

    .line 941
    .line 942
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 943
    .line 944
    .line 945
    move-result v0

    .line 946
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSystemBooksApplication()Ljava/lang/String;

    .line 947
    .line 948
    .line 949
    move-result-object v1

    .line 950
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 951
    .line 952
    .line 953
    move-result v1

    .line 954
    add-int/2addr v0, v1

    .line 955
    :cond_2a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getClusteredDevicesCount()I

    .line 956
    .line 957
    .line 958
    move-result v1

    .line 959
    if-lez v1, :cond_2b

    .line 960
    .line 961
    const/16 v1, 0x25

    .line 962
    .line 963
    const/16 v4, 0x2c

    .line 964
    .line 965
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 966
    .line 967
    .line 968
    move-result v0

    .line 969
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getClusteredDevicesList()Ljava/util/List;

    .line 970
    .line 971
    .line 972
    move-result-object v1

    .line 973
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 974
    .line 975
    .line 976
    move-result v1

    .line 977
    add-int/2addr v0, v1

    .line 978
    :cond_2b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasParentGroupContainsDiscoverableGroupLeader()Z

    .line 979
    .line 980
    .line 981
    move-result v1

    .line 982
    if-eqz v1, :cond_2c

    .line 983
    .line 984
    const/16 v1, 0x25

    .line 985
    .line 986
    const/16 v4, 0x2d

    .line 987
    .line 988
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 989
    .line 990
    .line 991
    move-result v0

    .line 992
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getParentGroupContainsDiscoverableGroupLeader()Z

    .line 993
    .line 994
    .line 995
    move-result v1

    .line 996
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 997
    .line 998
    .line 999
    move-result v1

    .line 1000
    add-int/2addr v0, v1

    .line 1001
    :cond_2c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasGroupContainsDiscoverableGroupLeader()Z

    .line 1002
    .line 1003
    .line 1004
    move-result v1

    .line 1005
    if-eqz v1, :cond_2d

    .line 1006
    .line 1007
    const/16 v1, 0x25

    .line 1008
    .line 1009
    const/16 v4, 0x2e

    .line 1010
    .line 1011
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1012
    .line 1013
    .line 1014
    move-result v0

    .line 1015
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getGroupContainsDiscoverableGroupLeader()Z

    .line 1016
    .line 1017
    .line 1018
    move-result v1

    .line 1019
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 1020
    .line 1021
    .line 1022
    move-result v1

    .line 1023
    add-int/2addr v0, v1

    .line 1024
    :cond_2d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLastKnownClusterType()Z

    .line 1025
    .line 1026
    .line 1027
    move-result v1

    .line 1028
    if-eqz v1, :cond_2e

    .line 1029
    .line 1030
    const/16 v1, 0x25

    .line 1031
    .line 1032
    const/16 v4, 0x2f

    .line 1033
    .line 1034
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1035
    .line 1036
    .line 1037
    move-result v0

    .line 1038
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLastKnownClusterType()I

    .line 1039
    .line 1040
    .line 1041
    move-result v1

    .line 1042
    add-int/2addr v0, v1

    .line 1043
    :cond_2e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAllClusteredDevicesCount()I

    .line 1044
    .line 1045
    .line 1046
    move-result v1

    .line 1047
    if-lez v1, :cond_2f

    .line 1048
    .line 1049
    const/16 v1, 0x25

    .line 1050
    .line 1051
    const/16 v4, 0x30

    .line 1052
    .line 1053
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1054
    .line 1055
    .line 1056
    move-result v0

    .line 1057
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getAllClusteredDevicesList()Ljava/util/List;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v1

    .line 1061
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 1062
    .line 1063
    .line 1064
    move-result v1

    .line 1065
    add-int/2addr v0, v1

    .line 1066
    :cond_2f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasSupportsOutputContextSync()Z

    .line 1067
    .line 1068
    .line 1069
    move-result v1

    .line 1070
    if-eqz v1, :cond_30

    .line 1071
    .line 1072
    const/16 v1, 0x25

    .line 1073
    .line 1074
    const/16 v4, 0x31

    .line 1075
    .line 1076
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1077
    .line 1078
    .line 1079
    move-result v0

    .line 1080
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getSupportsOutputContextSync()Z

    .line 1081
    .line 1082
    .line 1083
    move-result v1

    .line 1084
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 1085
    .line 1086
    .line 1087
    move-result v1

    .line 1088
    add-int/2addr v0, v1

    .line 1089
    :cond_30
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasComputerName()Z

    .line 1090
    .line 1091
    .line 1092
    move-result v1

    .line 1093
    if-eqz v1, :cond_31

    .line 1094
    .line 1095
    const/16 v1, 0x25

    .line 1096
    .line 1097
    const/16 v4, 0x32

    .line 1098
    .line 1099
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1100
    .line 1101
    .line 1102
    move-result v0

    .line 1103
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getComputerName()Ljava/lang/String;

    .line 1104
    .line 1105
    .line 1106
    move-result-object v1

    .line 1107
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1108
    .line 1109
    .line 1110
    move-result v1

    .line 1111
    add-int/2addr v0, v1

    .line 1112
    :cond_31
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasConfiguredClusterSize()Z

    .line 1113
    .line 1114
    .line 1115
    move-result v1

    .line 1116
    if-eqz v1, :cond_32

    .line 1117
    .line 1118
    const/16 v1, 0x25

    .line 1119
    .line 1120
    const/16 v4, 0x33

    .line 1121
    .line 1122
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1123
    .line 1124
    .line 1125
    move-result v0

    .line 1126
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getConfiguredClusterSize()I

    .line 1127
    .line 1128
    .line 1129
    move-result v1

    .line 1130
    add-int/2addr v0, v1

    .line 1131
    :cond_32
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasPreferredEncoding()Z

    .line 1132
    .line 1133
    .line 1134
    move-result v1

    .line 1135
    if-eqz v1, :cond_33

    .line 1136
    .line 1137
    const/16 v1, 0x25

    .line 1138
    .line 1139
    const/16 v4, 0x34

    .line 1140
    .line 1141
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1142
    .line 1143
    .line 1144
    move-result v0

    .line 1145
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->preferredEncoding_:I

    .line 1146
    .line 1147
    add-int/2addr v0, v1

    .line 1148
    :cond_33
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasLeaderDeviceInfo()Z

    .line 1149
    .line 1150
    .line 1151
    move-result v1

    .line 1152
    if-eqz v1, :cond_34

    .line 1153
    .line 1154
    const/16 v1, 0x25

    .line 1155
    .line 1156
    const/16 v4, 0x36

    .line 1157
    .line 1158
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1159
    .line 1160
    .line 1161
    move-result v0

    .line 1162
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLeaderDeviceInfo()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 1163
    .line 1164
    .line 1165
    move-result-object v1

    .line 1166
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hashCode()I

    .line 1167
    .line 1168
    .line 1169
    move-result v1

    .line 1170
    add-int/2addr v0, v1

    .line 1171
    :cond_34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->hasIsClusterLeader()Z

    .line 1172
    .line 1173
    .line 1174
    move-result v1

    .line 1175
    if-eqz v1, :cond_35

    .line 1176
    .line 1177
    const/16 v1, 0x25

    .line 1178
    .line 1179
    const/16 v4, 0x37

    .line 1180
    .line 1181
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1182
    .line 1183
    .line 1184
    move-result v0

    .line 1185
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getIsClusterLeader()Z

    .line 1186
    .line 1187
    .line 1188
    move-result v1

    .line 1189
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 1190
    .line 1191
    .line 1192
    move-result v1

    .line 1193
    add-int/2addr v0, v1

    .line 1194
    :cond_35
    mul-int/2addr v0, v3

    .line 1195
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v1

    .line 1199
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 1200
    .line 1201
    .line 1202
    move-result v1

    .line 1203
    add-int/2addr v1, v0

    .line 1204
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 1205
    .line 1206
    return v1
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
    .locals 2

    .line 1
    iget-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->memoizedIsInitialized:B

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
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->memoizedIsInitialized:B

    .line 12
    .line 13
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public writeTo(Lcom/google/protobuf/k;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->uniqueIdentifier_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    and-int/2addr v0, v2

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->name_:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-static {p1, v2, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 24
    .line 25
    const/4 v3, 0x4

    .line 26
    and-int/2addr v0, v3

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    const/4 v0, 0x3

    .line 30
    iget-object v4, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->localizedModelName_:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-static {p1, v0, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 36
    .line 37
    const/16 v4, 0x8

    .line 38
    .line 39
    and-int/2addr v0, v4

    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBuildVersion_:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-static {p1, v3, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_3
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 48
    .line 49
    const/16 v5, 0x10

    .line 50
    .line 51
    and-int/2addr v0, v5

    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    const/4 v0, 0x5

    .line 55
    iget-object v6, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleIdentifier_:Ljava/lang/Object;

    .line 56
    .line 57
    invoke-static {p1, v0, v6}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 61
    .line 62
    const/16 v6, 0x20

    .line 63
    .line 64
    and-int/2addr v0, v6

    .line 65
    if-eqz v0, :cond_5

    .line 66
    .line 67
    const/4 v0, 0x6

    .line 68
    iget-object v7, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->applicationBundleVersion_:Ljava/lang/Object;

    .line 69
    .line 70
    invoke-static {p1, v0, v7}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    :cond_5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 74
    .line 75
    and-int/lit8 v0, v0, 0x40

    .line 76
    .line 77
    if-eqz v0, :cond_6

    .line 78
    .line 79
    const/4 v0, 0x7

    .line 80
    iget-wide v7, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->protocolVersion_:J

    .line 81
    .line 82
    invoke-virtual {p1, v0, v7, v8}, Lcom/google/protobuf/k;->T(IJ)V

    .line 83
    .line 84
    .line 85
    :cond_6
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 86
    .line 87
    and-int/lit16 v0, v0, 0x80

    .line 88
    .line 89
    if-eqz v0, :cond_7

    .line 90
    .line 91
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->lastSupportedMessageType_:I

    .line 92
    .line 93
    invoke-virtual {p1, v4, v0}, Lcom/google/protobuf/k;->R(II)V

    .line 94
    .line 95
    .line 96
    :cond_7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 97
    .line 98
    and-int/lit16 v0, v0, 0x100

    .line 99
    .line 100
    if-eqz v0, :cond_8

    .line 101
    .line 102
    const/16 v0, 0x9

    .line 103
    .line 104
    iget-boolean v7, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsSystemPairing_:Z

    .line 105
    .line 106
    invoke-virtual {p1, v0, v7}, Lcom/google/protobuf/k;->x(IZ)V

    .line 107
    .line 108
    .line 109
    :cond_8
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 110
    .line 111
    and-int/lit16 v0, v0, 0x200

    .line 112
    .line 113
    if-eqz v0, :cond_9

    .line 114
    .line 115
    const/16 v0, 0xa

    .line 116
    .line 117
    iget-boolean v7, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allowsPairing_:Z

    .line 118
    .line 119
    invoke-virtual {p1, v0, v7}, Lcom/google/protobuf/k;->x(IZ)V

    .line 120
    .line 121
    .line 122
    :cond_9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 123
    .line 124
    and-int/lit16 v0, v0, 0x400

    .line 125
    .line 126
    if-eqz v0, :cond_a

    .line 127
    .line 128
    const/16 v0, 0xb

    .line 129
    .line 130
    iget-boolean v7, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->connected_:Z

    .line 131
    .line 132
    invoke-virtual {p1, v0, v7}, Lcom/google/protobuf/k;->x(IZ)V

    .line 133
    .line 134
    .line 135
    :cond_a
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 136
    .line 137
    and-int/lit16 v0, v0, 0x800

    .line 138
    .line 139
    if-eqz v0, :cond_b

    .line 140
    .line 141
    const/16 v0, 0xc

    .line 142
    .line 143
    iget-object v7, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemMediaApplication_:Ljava/lang/Object;

    .line 144
    .line 145
    invoke-static {p1, v0, v7}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_b
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 149
    .line 150
    and-int/lit16 v0, v0, 0x1000

    .line 151
    .line 152
    if-eqz v0, :cond_c

    .line 153
    .line 154
    const/16 v0, 0xd

    .line 155
    .line 156
    iget-boolean v7, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsACL_:Z

    .line 157
    .line 158
    invoke-virtual {p1, v0, v7}, Lcom/google/protobuf/k;->x(IZ)V

    .line 159
    .line 160
    .line 161
    :cond_c
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 162
    .line 163
    and-int/lit16 v0, v0, 0x2000

    .line 164
    .line 165
    if-eqz v0, :cond_d

    .line 166
    .line 167
    const/16 v0, 0xe

    .line 168
    .line 169
    iget-boolean v7, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsSharedQueue_:Z

    .line 170
    .line 171
    invoke-virtual {p1, v0, v7}, Lcom/google/protobuf/k;->x(IZ)V

    .line 172
    .line 173
    .line 174
    :cond_d
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 175
    .line 176
    and-int/lit16 v0, v0, 0x4000

    .line 177
    .line 178
    if-eqz v0, :cond_e

    .line 179
    .line 180
    const/16 v0, 0xf

    .line 181
    .line 182
    iget-boolean v7, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsExtendedMotion_:Z

    .line 183
    .line 184
    invoke-virtual {p1, v0, v7}, Lcom/google/protobuf/k;->x(IZ)V

    .line 185
    .line 186
    .line 187
    :cond_e
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 188
    .line 189
    const v7, 0x8000

    .line 190
    .line 191
    .line 192
    and-int/2addr v0, v7

    .line 193
    if-eqz v0, :cond_f

    .line 194
    .line 195
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bluetoothAddress_:Lcom/google/protobuf/h;

    .line 196
    .line 197
    invoke-virtual {p1, v5, v0}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 198
    .line 199
    .line 200
    :cond_f
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 201
    .line 202
    const/high16 v8, 0x10000

    .line 203
    .line 204
    and-int/2addr v0, v8

    .line 205
    if-eqz v0, :cond_10

    .line 206
    .line 207
    const/16 v0, 0x11

    .line 208
    .line 209
    iget v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->sharedQueueVersion_:I

    .line 210
    .line 211
    invoke-virtual {p1, v0, v9}, Lcom/google/protobuf/k;->R(II)V

    .line 212
    .line 213
    .line 214
    :cond_10
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 215
    .line 216
    const/high16 v9, 0x20000

    .line 217
    .line 218
    and-int/2addr v0, v9

    .line 219
    if-eqz v0, :cond_11

    .line 220
    .line 221
    const/16 v0, 0x13

    .line 222
    .line 223
    iget-object v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceUID_:Ljava/lang/Object;

    .line 224
    .line 225
    invoke-static {p1, v0, v9}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    :cond_11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 229
    .line 230
    const/high16 v9, 0x40000

    .line 231
    .line 232
    and-int/2addr v0, v9

    .line 233
    if-eqz v0, :cond_12

    .line 234
    .line 235
    const/16 v0, 0x14

    .line 236
    .line 237
    iget-object v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->managedConfigDeviceID_:Ljava/lang/Object;

    .line 238
    .line 239
    invoke-static {p1, v0, v9}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    :cond_12
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 243
    .line 244
    const/high16 v9, 0x80000

    .line 245
    .line 246
    and-int/2addr v0, v9

    .line 247
    if-eqz v0, :cond_13

    .line 248
    .line 249
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->deviceClass_:I

    .line 250
    .line 251
    const/16 v9, 0x15

    .line 252
    .line 253
    invoke-virtual {p1, v9, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 254
    .line 255
    .line 256
    :cond_13
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 257
    .line 258
    const/high16 v9, 0x100000

    .line 259
    .line 260
    and-int/2addr v0, v9

    .line 261
    if-eqz v0, :cond_14

    .line 262
    .line 263
    const/16 v0, 0x16

    .line 264
    .line 265
    iget v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->logicalDeviceCount_:I

    .line 266
    .line 267
    invoke-virtual {p1, v0, v9}, Lcom/google/protobuf/k;->R(II)V

    .line 268
    .line 269
    .line 270
    :cond_14
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 271
    .line 272
    const/high16 v9, 0x200000

    .line 273
    .line 274
    and-int/2addr v0, v9

    .line 275
    if-eqz v0, :cond_15

    .line 276
    .line 277
    const/16 v0, 0x17

    .line 278
    .line 279
    iget-boolean v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->tightlySyncedGroup_:Z

    .line 280
    .line 281
    invoke-virtual {p1, v0, v9}, Lcom/google/protobuf/k;->x(IZ)V

    .line 282
    .line 283
    .line 284
    :cond_15
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 285
    .line 286
    const/high16 v9, 0x400000

    .line 287
    .line 288
    and-int/2addr v0, v9

    .line 289
    if-eqz v0, :cond_16

    .line 290
    .line 291
    const/16 v0, 0x18

    .line 292
    .line 293
    iget-boolean v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isProxyGroupPlayer_:Z

    .line 294
    .line 295
    invoke-virtual {p1, v0, v9}, Lcom/google/protobuf/k;->x(IZ)V

    .line 296
    .line 297
    .line 298
    :cond_16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 299
    .line 300
    const/high16 v9, 0x800000

    .line 301
    .line 302
    and-int/2addr v0, v9

    .line 303
    if-eqz v0, :cond_17

    .line 304
    .line 305
    const/16 v0, 0x19

    .line 306
    .line 307
    iget-object v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->tightSyncUID_:Ljava/lang/Object;

    .line 308
    .line 309
    invoke-static {p1, v0, v9}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    :cond_17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 313
    .line 314
    const/high16 v9, 0x1000000

    .line 315
    .line 316
    and-int/2addr v0, v9

    .line 317
    if-eqz v0, :cond_18

    .line 318
    .line 319
    const/16 v0, 0x1a

    .line 320
    .line 321
    iget-object v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupUID_:Ljava/lang/Object;

    .line 322
    .line 323
    invoke-static {p1, v0, v9}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 324
    .line 325
    .line 326
    :cond_18
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 327
    .line 328
    const/high16 v9, 0x2000000

    .line 329
    .line 330
    and-int/2addr v0, v9

    .line 331
    if-eqz v0, :cond_19

    .line 332
    .line 333
    const/16 v0, 0x1b

    .line 334
    .line 335
    iget-object v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupName_:Ljava/lang/Object;

    .line 336
    .line 337
    invoke-static {p1, v0, v9}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 338
    .line 339
    .line 340
    :cond_19
    const/4 v0, 0x0

    .line 341
    move v9, v0

    .line 342
    :goto_0
    iget-object v10, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupedDevices_:Ljava/util/List;

    .line 343
    .line 344
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 345
    .line 346
    .line 347
    move-result v10

    .line 348
    if-ge v9, v10, :cond_1a

    .line 349
    .line 350
    iget-object v10, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupedDevices_:Ljava/util/List;

    .line 351
    .line 352
    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v10

    .line 356
    check-cast v10, Lcom/google/protobuf/g0;

    .line 357
    .line 358
    const/16 v11, 0x1c

    .line 359
    .line 360
    invoke-virtual {p1, v11, v10}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 361
    .line 362
    .line 363
    add-int/lit8 v9, v9, 0x1

    .line 364
    .line 365
    goto :goto_0

    .line 366
    :cond_1a
    iget v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 367
    .line 368
    const/high16 v10, 0x4000000

    .line 369
    .line 370
    and-int/2addr v9, v10

    .line 371
    if-eqz v9, :cond_1b

    .line 372
    .line 373
    const/16 v9, 0x1d

    .line 374
    .line 375
    iget-boolean v10, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isGroupLeader_:Z

    .line 376
    .line 377
    invoke-virtual {p1, v9, v10}, Lcom/google/protobuf/k;->x(IZ)V

    .line 378
    .line 379
    .line 380
    :cond_1b
    iget v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 381
    .line 382
    const/high16 v10, 0x8000000

    .line 383
    .line 384
    and-int/2addr v9, v10

    .line 385
    if-eqz v9, :cond_1c

    .line 386
    .line 387
    const/16 v9, 0x1e

    .line 388
    .line 389
    iget-boolean v10, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isAirplayActive_:Z

    .line 390
    .line 391
    invoke-virtual {p1, v9, v10}, Lcom/google/protobuf/k;->x(IZ)V

    .line 392
    .line 393
    .line 394
    :cond_1c
    iget v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 395
    .line 396
    const/high16 v10, 0x10000000

    .line 397
    .line 398
    and-int/2addr v9, v10

    .line 399
    if-eqz v9, :cond_1d

    .line 400
    .line 401
    const/16 v9, 0x1f

    .line 402
    .line 403
    iget-object v10, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemPodcastApplication_:Ljava/lang/Object;

    .line 404
    .line 405
    invoke-static {p1, v9, v10}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 406
    .line 407
    .line 408
    :cond_1d
    iget v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 409
    .line 410
    const/high16 v10, 0x20000000

    .line 411
    .line 412
    and-int/2addr v9, v10

    .line 413
    if-eqz v9, :cond_1e

    .line 414
    .line 415
    iget-object v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->senderDefaultGroupUID_:Ljava/lang/Object;

    .line 416
    .line 417
    invoke-static {p1, v6, v9}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 418
    .line 419
    .line 420
    :cond_1e
    move v9, v0

    .line 421
    :goto_1
    iget-object v10, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airplayReceivers_:Lcom/google/protobuf/Q;

    .line 422
    .line 423
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 424
    .line 425
    .line 426
    move-result v10

    .line 427
    if-ge v9, v10, :cond_1f

    .line 428
    .line 429
    iget-object v10, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airplayReceivers_:Lcom/google/protobuf/Q;

    .line 430
    .line 431
    invoke-interface {v10, v9}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    move-result-object v10

    .line 435
    const/16 v11, 0x21

    .line 436
    .line 437
    invoke-static {p1, v11, v10}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 438
    .line 439
    .line 440
    add-int/lit8 v9, v9, 0x1

    .line 441
    .line 442
    goto :goto_1

    .line 443
    :cond_1f
    iget v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 444
    .line 445
    const/high16 v10, 0x40000000    # 2.0f

    .line 446
    .line 447
    and-int/2addr v9, v10

    .line 448
    if-eqz v9, :cond_20

    .line 449
    .line 450
    const/16 v9, 0x22

    .line 451
    .line 452
    iget-object v10, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->linkAgent_:Ljava/lang/Object;

    .line 453
    .line 454
    invoke-static {p1, v9, v10}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 455
    .line 456
    .line 457
    :cond_20
    iget v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField0_:I

    .line 458
    .line 459
    const/high16 v10, -0x80000000

    .line 460
    .line 461
    and-int/2addr v9, v10

    .line 462
    if-eqz v9, :cond_21

    .line 463
    .line 464
    const/16 v9, 0x23

    .line 465
    .line 466
    iget-object v10, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterID_:Ljava/lang/Object;

    .line 467
    .line 468
    invoke-static {p1, v9, v10}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 469
    .line 470
    .line 471
    :cond_21
    iget v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 472
    .line 473
    and-int/2addr v1, v9

    .line 474
    if-eqz v1, :cond_22

    .line 475
    .line 476
    const/16 v1, 0x24

    .line 477
    .line 478
    iget-object v9, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterLeaderID_:Ljava/lang/Object;

    .line 479
    .line 480
    invoke-static {p1, v1, v9}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 481
    .line 482
    .line 483
    :cond_22
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 484
    .line 485
    and-int/2addr v1, v2

    .line 486
    if-eqz v1, :cond_23

    .line 487
    .line 488
    const/16 v1, 0x25

    .line 489
    .line 490
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusterType_:I

    .line 491
    .line 492
    invoke-virtual {p1, v1, v2}, Lcom/google/protobuf/k;->R(II)V

    .line 493
    .line 494
    .line 495
    :cond_23
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 496
    .line 497
    and-int/2addr v1, v3

    .line 498
    if-eqz v1, :cond_24

    .line 499
    .line 500
    const/16 v1, 0x26

    .line 501
    .line 502
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isClusterAware_:Z

    .line 503
    .line 504
    invoke-virtual {p1, v1, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 505
    .line 506
    .line 507
    :cond_24
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 508
    .line 509
    and-int/2addr v1, v4

    .line 510
    if-eqz v1, :cond_25

    .line 511
    .line 512
    const/16 v1, 0x27

    .line 513
    .line 514
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->modelID_:Ljava/lang/Object;

    .line 515
    .line 516
    invoke-static {p1, v1, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 517
    .line 518
    .line 519
    :cond_25
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 520
    .line 521
    and-int/2addr v1, v5

    .line 522
    if-eqz v1, :cond_26

    .line 523
    .line 524
    const/16 v1, 0x28

    .line 525
    .line 526
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsMultiplayer_:Z

    .line 527
    .line 528
    invoke-virtual {p1, v1, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 529
    .line 530
    .line 531
    :cond_26
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 532
    .line 533
    and-int/2addr v1, v6

    .line 534
    if-eqz v1, :cond_27

    .line 535
    .line 536
    const/16 v1, 0x29

    .line 537
    .line 538
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->routingContextID_:Ljava/lang/Object;

    .line 539
    .line 540
    invoke-static {p1, v1, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 541
    .line 542
    .line 543
    :cond_27
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 544
    .line 545
    and-int/lit8 v1, v1, 0x40

    .line 546
    .line 547
    if-eqz v1, :cond_28

    .line 548
    .line 549
    const/16 v1, 0x2a

    .line 550
    .line 551
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->airPlayGroupID_:Ljava/lang/Object;

    .line 552
    .line 553
    invoke-static {p1, v1, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 554
    .line 555
    .line 556
    :cond_28
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 557
    .line 558
    and-int/lit16 v1, v1, 0x80

    .line 559
    .line 560
    if-eqz v1, :cond_29

    .line 561
    .line 562
    const/16 v1, 0x2b

    .line 563
    .line 564
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->systemBooksApplication_:Ljava/lang/Object;

    .line 565
    .line 566
    invoke-static {p1, v1, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 567
    .line 568
    .line 569
    :cond_29
    move v1, v0

    .line 570
    :goto_2
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusteredDevices_:Ljava/util/List;

    .line 571
    .line 572
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 573
    .line 574
    .line 575
    move-result v2

    .line 576
    if-ge v1, v2, :cond_2a

    .line 577
    .line 578
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->clusteredDevices_:Ljava/util/List;

    .line 579
    .line 580
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 581
    .line 582
    .line 583
    move-result-object v2

    .line 584
    check-cast v2, Lcom/google/protobuf/g0;

    .line 585
    .line 586
    const/16 v3, 0x2c

    .line 587
    .line 588
    invoke-virtual {p1, v3, v2}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 589
    .line 590
    .line 591
    add-int/lit8 v1, v1, 0x1

    .line 592
    .line 593
    goto :goto_2

    .line 594
    :cond_2a
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 595
    .line 596
    and-int/lit16 v1, v1, 0x100

    .line 597
    .line 598
    if-eqz v1, :cond_2b

    .line 599
    .line 600
    const/16 v1, 0x2d

    .line 601
    .line 602
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->parentGroupContainsDiscoverableGroupLeader_:Z

    .line 603
    .line 604
    invoke-virtual {p1, v1, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 605
    .line 606
    .line 607
    :cond_2b
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 608
    .line 609
    and-int/lit16 v1, v1, 0x200

    .line 610
    .line 611
    if-eqz v1, :cond_2c

    .line 612
    .line 613
    const/16 v1, 0x2e

    .line 614
    .line 615
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->groupContainsDiscoverableGroupLeader_:Z

    .line 616
    .line 617
    invoke-virtual {p1, v1, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 618
    .line 619
    .line 620
    :cond_2c
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 621
    .line 622
    and-int/lit16 v1, v1, 0x400

    .line 623
    .line 624
    if-eqz v1, :cond_2d

    .line 625
    .line 626
    const/16 v1, 0x2f

    .line 627
    .line 628
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->lastKnownClusterType_:I

    .line 629
    .line 630
    invoke-virtual {p1, v1, v2}, Lcom/google/protobuf/k;->R(II)V

    .line 631
    .line 632
    .line 633
    :cond_2d
    :goto_3
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allClusteredDevices_:Ljava/util/List;

    .line 634
    .line 635
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 636
    .line 637
    .line 638
    move-result v1

    .line 639
    if-ge v0, v1, :cond_2e

    .line 640
    .line 641
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->allClusteredDevices_:Ljava/util/List;

    .line 642
    .line 643
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 644
    .line 645
    .line 646
    move-result-object v1

    .line 647
    check-cast v1, Lcom/google/protobuf/g0;

    .line 648
    .line 649
    const/16 v2, 0x30

    .line 650
    .line 651
    invoke-virtual {p1, v2, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 652
    .line 653
    .line 654
    add-int/lit8 v0, v0, 0x1

    .line 655
    .line 656
    goto :goto_3

    .line 657
    :cond_2e
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 658
    .line 659
    and-int/lit16 v0, v0, 0x800

    .line 660
    .line 661
    if-eqz v0, :cond_2f

    .line 662
    .line 663
    const/16 v0, 0x31

    .line 664
    .line 665
    iget-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->supportsOutputContextSync_:Z

    .line 666
    .line 667
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->x(IZ)V

    .line 668
    .line 669
    .line 670
    :cond_2f
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 671
    .line 672
    and-int/lit16 v0, v0, 0x1000

    .line 673
    .line 674
    if-eqz v0, :cond_30

    .line 675
    .line 676
    const/16 v0, 0x32

    .line 677
    .line 678
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->computerName_:Ljava/lang/Object;

    .line 679
    .line 680
    invoke-static {p1, v0, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 681
    .line 682
    .line 683
    :cond_30
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 684
    .line 685
    and-int/lit16 v0, v0, 0x2000

    .line 686
    .line 687
    if-eqz v0, :cond_31

    .line 688
    .line 689
    const/16 v0, 0x33

    .line 690
    .line 691
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->configuredClusterSize_:I

    .line 692
    .line 693
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->R(II)V

    .line 694
    .line 695
    .line 696
    :cond_31
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 697
    .line 698
    and-int/lit16 v0, v0, 0x4000

    .line 699
    .line 700
    if-eqz v0, :cond_32

    .line 701
    .line 702
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->preferredEncoding_:I

    .line 703
    .line 704
    const/16 v1, 0x34

    .line 705
    .line 706
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 707
    .line 708
    .line 709
    :cond_32
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 710
    .line 711
    and-int/2addr v0, v7

    .line 712
    if-eqz v0, :cond_33

    .line 713
    .line 714
    const/16 v0, 0x36

    .line 715
    .line 716
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getLeaderDeviceInfo()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 717
    .line 718
    .line 719
    move-result-object v1

    .line 720
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 721
    .line 722
    .line 723
    :cond_33
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->bitField1_:I

    .line 724
    .line 725
    and-int/2addr v0, v8

    .line 726
    if-eqz v0, :cond_34

    .line 727
    .line 728
    const/16 v0, 0x37

    .line 729
    .line 730
    iget-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->isClusterLeader_:Z

    .line 731
    .line 732
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->x(IZ)V

    .line 733
    .line 734
    .line 735
    :cond_34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 736
    .line 737
    .line 738
    move-result-object p0

    .line 739
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 740
    .line 741
    .line 742
    return-void
.end method
