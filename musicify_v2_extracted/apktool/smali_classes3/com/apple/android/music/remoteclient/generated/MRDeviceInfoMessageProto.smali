.class public final Lcom/apple/android/music/remoteclient/generated/MRDeviceInfoMessageProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_DeviceInfoMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_DeviceInfoMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 55

    .line 1
    const-string v0, "\n\u0019MRDeviceInfoMessage.proto\"\u00b2\u000e\n\u0019DeviceInfoMessageProtobuf\u0012\u0018\n\u0010uniqueIdentifier\u0018\u0001 \u0001(\t\u0012\u000c\n\u0004name\u0018\u0002 \u0001(\t\u0012\u001a\n\u0012localizedModelName\u0018\u0003 \u0001(\t\u0012\u001a\n\u0012systemBuildVersion\u0018\u0004 \u0001(\t\u0012#\n\u001bapplicationBundleIdentifier\u0018\u0005 \u0001(\t\u0012 \n\u0018applicationBundleVersion\u0018\u0006 \u0001(\t\u0012\u0017\n\u000fprotocolVersion\u0018\u0007 \u0001(\u0004\u0012 \n\u0018lastSupportedMessageType\u0018\u0008 \u0001(\r\u0012\u001d\n\u0015supportsSystemPairing\u0018\t \u0001(\u0008\u0012\u0015\n\rallowsPairing\u0018\n \u0001(\u0008\u0012\u0011\n\tconnected\u0018\u000b \u0001(\u0008\u0012\u001e\n\u0016systemMediaApplication\u0018\u000c \u0001(\t\u0012\u0013\n\u000bsupportsACL\u0018\r \u0001(\u0008\u0012\u001b\n\u0013supportsSharedQueue\u0018\u000e \u0001(\u0008\u0012\u001e\n\u0016supportsExtendedMotion\u0018\u000f \u0001(\u0008\u0012\u0018\n\u0010bluetoothAddress\u0018\u0010 \u0001(\u000c\u0012\u001a\n\u0012sharedQueueVersion\u0018\u0011 \u0001(\r\u0012\u0011\n\tdeviceUID\u0018\u0013 \u0001(\t\u0012\u001d\n\u0015managedConfigDeviceID\u0018\u0014 \u0001(\t\u0012;\n\u000bdeviceClass\u0018\u0015 \u0001(\u000e2&.DeviceInfoMessageProtobuf.DeviceClass\u0012\u001a\n\u0012logicalDeviceCount\u0018\u0016 \u0001(\r\u0012\u001a\n\u0012tightlySyncedGroup\u0018\u0017 \u0001(\u0008\u0012\u001a\n\u0012isProxyGroupPlayer\u0018\u0018 \u0001(\u0008\u0012\u0014\n\u000ctightSyncUID\u0018\u0019 \u0001(\t\u0012\u0010\n\u0008groupUID\u0018\u001a \u0001(\t\u0012\u0011\n\tgroupName\u0018\u001b \u0001(\t\u00122\n\u000egroupedDevices\u0018\u001c \u0003(\u000b2\u001a.DeviceInfoMessageProtobuf\u0012\u0015\n\risGroupLeader\u0018\u001d \u0001(\u0008\u0012\u0017\n\u000fisAirplayActive\u0018\u001e \u0001(\u0008\u0012 \n\u0018systemPodcastApplication\u0018\u001f \u0001(\t\u0012\u001d\n\u0015senderDefaultGroupUID\u0018  \u0001(\t\u0012\u0018\n\u0010airplayReceivers\u0018! \u0003(\t\u0012\u0011\n\tlinkAgent\u0018\" \u0001(\t\u0012\u0011\n\tclusterID\u0018# \u0001(\t\u0012\u0017\n\u000fclusterLeaderID\u0018$ \u0001(\t\u0012\u0013\n\u000bclusterType\u0018% \u0001(\r\u0012\u0016\n\u000eisClusterAware\u0018& \u0001(\u0008\u0012\u000f\n\u0007modelID\u0018\' \u0001(\t\u0012\u001b\n\u0013supportsMultiplayer\u0018( \u0001(\u0008\u0012\u0018\n\u0010routingContextID\u0018) \u0001(\t\u0012\u0016\n\u000eairPlayGroupID\u0018* \u0001(\t\u0012\u001e\n\u0016systemBooksApplication\u0018+ \u0001(\t\u00124\n\u0010clusteredDevices\u0018, \u0003(\u000b2\u001a.DeviceInfoMessageProtobuf\u00122\n*parentGroupContainsDiscoverableGroupLeader\u0018- \u0001(\u0008\u0012,\n$groupContainsDiscoverableGroupLeader\u0018. \u0001(\u0008\u0012\u001f\n\u0014lastKnownClusterType\u0018/ \u0001(\r:\u00012\u00127\n\u0013allClusteredDevices\u00180 \u0003(\u000b2\u001a.DeviceInfoMessageProtobuf\u0012!\n\u0019supportsOutputContextSync\u00181 \u0001(\u0008\u0012\u0014\n\u000ccomputerName\u00182 \u0001(\t\u0012\u001d\n\u0015configuredClusterSize\u00183 \u0001(\r\u0012G\n\u0011preferredEncoding\u00184 \u0001(\u000e2,.DeviceInfoMessageProtobuf.PreferredEncoding\u00124\n\u0010leaderDeviceInfo\u00186 \u0001(\u000b2\u001a.DeviceInfoMessageProtobuf\u0012\u0017\n\u000fisClusterLeader\u00187 \u0001(\u0008\"\u008a\u0001\n\u000bDeviceClass\u0012\u0014\n\u0007Invalid\u0010\u00ff\u00ff\u00ff\u00ff\u00ff\u00ff\u00ff\u00ff\u00ff\u0001\u0012\n\n\u0006iPhone\u0010\u0001\u0012\u0008\n\u0004iPod\u0010\u0002\u0012\u0008\n\u0004iPad\u0010\u0003\u0012\u000b\n\u0007AppleTV\u0010\u0004\u0012\t\n\u0005iFPGA\u0010\u0005\u0012\t\n\u0005Watch\u0010\u0006\u0012\r\n\tAccessory\u0010\u0007\u0012\n\n\u0006Bridge\u0010\u0008\u0012\u0007\n\u0003Mac\u0010\t\"*\n\u0011PreferredEncoding\u0012\u000b\n\u0007Default\u0010\u0000\u0012\u0008\n\u0004JSON\u0010\u0001BL\n.com.apple.android.music.remoteclient.generatedB\u0018MRDeviceInfoMessageProtoP\u0001"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    new-array v2, v1, [Lcom/google/protobuf/q$h;

    .line 9
    .line 10
    invoke-static {v0, v2}, Lcom/google/protobuf/q$h;->s([Ljava/lang/String;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRDeviceInfoMessageProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRDeviceInfoMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 29
    .line 30
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRDeviceInfoMessageProto;->internal_static_DeviceInfoMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 31
    .line 32
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 33
    .line 34
    const-string v53, "LeaderDeviceInfo"

    .line 35
    .line 36
    const-string v54, "IsClusterLeader"

    .line 37
    .line 38
    const-string v2, "UniqueIdentifier"

    .line 39
    .line 40
    const-string v3, "Name"

    .line 41
    .line 42
    const-string v4, "LocalizedModelName"

    .line 43
    .line 44
    const-string v5, "SystemBuildVersion"

    .line 45
    .line 46
    const-string v6, "ApplicationBundleIdentifier"

    .line 47
    .line 48
    const-string v7, "ApplicationBundleVersion"

    .line 49
    .line 50
    const-string v8, "ProtocolVersion"

    .line 51
    .line 52
    const-string v9, "LastSupportedMessageType"

    .line 53
    .line 54
    const-string v10, "SupportsSystemPairing"

    .line 55
    .line 56
    const-string v11, "AllowsPairing"

    .line 57
    .line 58
    const-string v12, "Connected"

    .line 59
    .line 60
    const-string v13, "SystemMediaApplication"

    .line 61
    .line 62
    const-string v14, "SupportsACL"

    .line 63
    .line 64
    const-string v15, "SupportsSharedQueue"

    .line 65
    .line 66
    const-string v16, "SupportsExtendedMotion"

    .line 67
    .line 68
    const-string v17, "BluetoothAddress"

    .line 69
    .line 70
    const-string v18, "SharedQueueVersion"

    .line 71
    .line 72
    const-string v19, "DeviceUID"

    .line 73
    .line 74
    const-string v20, "ManagedConfigDeviceID"

    .line 75
    .line 76
    const-string v21, "DeviceClass"

    .line 77
    .line 78
    const-string v22, "LogicalDeviceCount"

    .line 79
    .line 80
    const-string v23, "TightlySyncedGroup"

    .line 81
    .line 82
    const-string v24, "IsProxyGroupPlayer"

    .line 83
    .line 84
    const-string v25, "TightSyncUID"

    .line 85
    .line 86
    const-string v26, "GroupUID"

    .line 87
    .line 88
    const-string v27, "GroupName"

    .line 89
    .line 90
    const-string v28, "GroupedDevices"

    .line 91
    .line 92
    const-string v29, "IsGroupLeader"

    .line 93
    .line 94
    const-string v30, "IsAirplayActive"

    .line 95
    .line 96
    const-string v31, "SystemPodcastApplication"

    .line 97
    .line 98
    const-string v32, "SenderDefaultGroupUID"

    .line 99
    .line 100
    const-string v33, "AirplayReceivers"

    .line 101
    .line 102
    const-string v34, "LinkAgent"

    .line 103
    .line 104
    const-string v35, "ClusterID"

    .line 105
    .line 106
    const-string v36, "ClusterLeaderID"

    .line 107
    .line 108
    const-string v37, "ClusterType"

    .line 109
    .line 110
    const-string v38, "IsClusterAware"

    .line 111
    .line 112
    const-string v39, "ModelID"

    .line 113
    .line 114
    const-string v40, "SupportsMultiplayer"

    .line 115
    .line 116
    const-string v41, "RoutingContextID"

    .line 117
    .line 118
    const-string v42, "AirPlayGroupID"

    .line 119
    .line 120
    const-string v43, "SystemBooksApplication"

    .line 121
    .line 122
    const-string v44, "ClusteredDevices"

    .line 123
    .line 124
    const-string v45, "ParentGroupContainsDiscoverableGroupLeader"

    .line 125
    .line 126
    const-string v46, "GroupContainsDiscoverableGroupLeader"

    .line 127
    .line 128
    const-string v47, "LastKnownClusterType"

    .line 129
    .line 130
    const-string v48, "AllClusteredDevices"

    .line 131
    .line 132
    const-string v49, "SupportsOutputContextSync"

    .line 133
    .line 134
    const-string v50, "ComputerName"

    .line 135
    .line 136
    const-string v51, "ConfiguredClusterSize"

    .line 137
    .line 138
    const-string v52, "PreferredEncoding"

    .line 139
    .line 140
    filled-new-array/range {v2 .. v54}, [Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRDeviceInfoMessageProto;->internal_static_DeviceInfoMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 148
    .line 149
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getDescriptor()Lcom/google/protobuf/q$h;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRDeviceInfoMessageProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRDeviceInfoMessageProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
