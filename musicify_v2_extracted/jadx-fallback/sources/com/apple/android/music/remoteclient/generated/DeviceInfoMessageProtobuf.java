package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class DeviceInfoMessageProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder {
    public static final int AIRPLAYGROUPID_FIELD_NUMBER = 42;
    public static final int AIRPLAYRECEIVERS_FIELD_NUMBER = 33;
    public static final int ALLCLUSTEREDDEVICES_FIELD_NUMBER = 48;
    public static final int ALLOWSPAIRING_FIELD_NUMBER = 10;
    public static final int APPLICATIONBUNDLEIDENTIFIER_FIELD_NUMBER = 5;
    public static final int APPLICATIONBUNDLEVERSION_FIELD_NUMBER = 6;
    public static final int BLUETOOTHADDRESS_FIELD_NUMBER = 16;
    public static final int CLUSTEREDDEVICES_FIELD_NUMBER = 44;
    public static final int CLUSTERID_FIELD_NUMBER = 35;
    public static final int CLUSTERLEADERID_FIELD_NUMBER = 36;
    public static final int CLUSTERTYPE_FIELD_NUMBER = 37;
    public static final int COMPUTERNAME_FIELD_NUMBER = 50;
    public static final int CONFIGUREDCLUSTERSIZE_FIELD_NUMBER = 51;
    public static final int CONNECTED_FIELD_NUMBER = 11;
    private static final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf DEFAULT_INSTANCE = null;
    public static final int DEVICECLASS_FIELD_NUMBER = 21;
    public static final int DEVICEUID_FIELD_NUMBER = 19;
    public static final int GROUPCONTAINSDISCOVERABLEGROUPLEADER_FIELD_NUMBER = 46;
    public static final int GROUPEDDEVICES_FIELD_NUMBER = 28;
    public static final int GROUPNAME_FIELD_NUMBER = 27;
    public static final int GROUPUID_FIELD_NUMBER = 26;
    public static final int ISAIRPLAYACTIVE_FIELD_NUMBER = 30;
    public static final int ISCLUSTERAWARE_FIELD_NUMBER = 38;
    public static final int ISCLUSTERLEADER_FIELD_NUMBER = 55;
    public static final int ISGROUPLEADER_FIELD_NUMBER = 29;
    public static final int ISPROXYGROUPPLAYER_FIELD_NUMBER = 24;
    public static final int LASTKNOWNCLUSTERTYPE_FIELD_NUMBER = 47;
    public static final int LASTSUPPORTEDMESSAGETYPE_FIELD_NUMBER = 8;
    public static final int LEADERDEVICEINFO_FIELD_NUMBER = 54;
    public static final int LINKAGENT_FIELD_NUMBER = 34;
    public static final int LOCALIZEDMODELNAME_FIELD_NUMBER = 3;
    public static final int LOGICALDEVICECOUNT_FIELD_NUMBER = 22;
    public static final int MANAGEDCONFIGDEVICEID_FIELD_NUMBER = 20;
    public static final int MODELID_FIELD_NUMBER = 39;
    public static final int NAME_FIELD_NUMBER = 2;
    public static final int PARENTGROUPCONTAINSDISCOVERABLEGROUPLEADER_FIELD_NUMBER = 45;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> PARSER = null;
    public static final int PREFERREDENCODING_FIELD_NUMBER = 52;
    public static final int PROTOCOLVERSION_FIELD_NUMBER = 7;
    public static final int ROUTINGCONTEXTID_FIELD_NUMBER = 41;
    public static final int SENDERDEFAULTGROUPUID_FIELD_NUMBER = 32;
    public static final int SHAREDQUEUEVERSION_FIELD_NUMBER = 17;
    public static final int SUPPORTSACL_FIELD_NUMBER = 13;
    public static final int SUPPORTSEXTENDEDMOTION_FIELD_NUMBER = 15;
    public static final int SUPPORTSMULTIPLAYER_FIELD_NUMBER = 40;
    public static final int SUPPORTSOUTPUTCONTEXTSYNC_FIELD_NUMBER = 49;
    public static final int SUPPORTSSHAREDQUEUE_FIELD_NUMBER = 14;
    public static final int SUPPORTSSYSTEMPAIRING_FIELD_NUMBER = 9;
    public static final int SYSTEMBOOKSAPPLICATION_FIELD_NUMBER = 43;
    public static final int SYSTEMBUILDVERSION_FIELD_NUMBER = 4;
    public static final int SYSTEMMEDIAAPPLICATION_FIELD_NUMBER = 12;
    public static final int SYSTEMPODCASTAPPLICATION_FIELD_NUMBER = 31;
    public static final int TIGHTLYSYNCEDGROUP_FIELD_NUMBER = 23;
    public static final int TIGHTSYNCUID_FIELD_NUMBER = 25;
    public static final int UNIQUEIDENTIFIER_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private volatile java.lang.Object airPlayGroupID_;
    private com.google.protobuf.Q airplayReceivers_;
    private java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> allClusteredDevices_;
    private boolean allowsPairing_;
    private volatile java.lang.Object applicationBundleIdentifier_;
    private volatile java.lang.Object applicationBundleVersion_;
    private int bitField0_;
    private int bitField1_;
    private com.google.protobuf.AbstractC4890h bluetoothAddress_;
    private volatile java.lang.Object clusterID_;
    private volatile java.lang.Object clusterLeaderID_;
    private int clusterType_;
    private java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> clusteredDevices_;
    private volatile java.lang.Object computerName_;
    private int configuredClusterSize_;
    private boolean connected_;
    private int deviceClass_;
    private volatile java.lang.Object deviceUID_;
    private boolean groupContainsDiscoverableGroupLeader_;
    private volatile java.lang.Object groupName_;
    private volatile java.lang.Object groupUID_;
    private java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> groupedDevices_;
    private boolean isAirplayActive_;
    private boolean isClusterAware_;
    private boolean isClusterLeader_;
    private boolean isGroupLeader_;
    private boolean isProxyGroupPlayer_;
    private int lastKnownClusterType_;
    private int lastSupportedMessageType_;
    private com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf leaderDeviceInfo_;
    private volatile java.lang.Object linkAgent_;
    private volatile java.lang.Object localizedModelName_;
    private int logicalDeviceCount_;
    private volatile java.lang.Object managedConfigDeviceID_;
    private byte memoizedIsInitialized;
    private volatile java.lang.Object modelID_;
    private volatile java.lang.Object name_;
    private boolean parentGroupContainsDiscoverableGroupLeader_;
    private int preferredEncoding_;
    private long protocolVersion_;
    private volatile java.lang.Object routingContextID_;
    private volatile java.lang.Object senderDefaultGroupUID_;
    private int sharedQueueVersion_;
    private boolean supportsACL_;
    private boolean supportsExtendedMotion_;
    private boolean supportsMultiplayer_;
    private boolean supportsOutputContextSync_;
    private boolean supportsSharedQueue_;
    private boolean supportsSystemPairing_;
    private volatile java.lang.Object systemBooksApplication_;
    private volatile java.lang.Object systemBuildVersion_;
    private volatile java.lang.Object systemMediaApplication_;
    private volatile java.lang.Object systemPodcastApplication_;
    private volatile java.lang.Object tightSyncUID_;
    private boolean tightlySyncedGroup_;
    private volatile java.lang.Object uniqueIdentifier_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder {
        private java.lang.Object airPlayGroupID_;
        private com.google.protobuf.Q airplayReceivers_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> allClusteredDevicesBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> allClusteredDevices_;
        private boolean allowsPairing_;
        private java.lang.Object applicationBundleIdentifier_;
        private java.lang.Object applicationBundleVersion_;
        private int bitField0_;
        private int bitField1_;
        private com.google.protobuf.AbstractC4890h bluetoothAddress_;
        private java.lang.Object clusterID_;
        private java.lang.Object clusterLeaderID_;
        private int clusterType_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> clusteredDevicesBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> clusteredDevices_;
        private java.lang.Object computerName_;
        private int configuredClusterSize_;
        private boolean connected_;
        private int deviceClass_;
        private java.lang.Object deviceUID_;
        private boolean groupContainsDiscoverableGroupLeader_;
        private java.lang.Object groupName_;
        private java.lang.Object groupUID_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> groupedDevicesBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> groupedDevices_;
        private boolean isAirplayActive_;
        private boolean isClusterAware_;
        private boolean isClusterLeader_;
        private boolean isGroupLeader_;
        private boolean isProxyGroupPlayer_;
        private int lastKnownClusterType_;
        private int lastSupportedMessageType_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> leaderDeviceInfoBuilder_;
        private com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf leaderDeviceInfo_;
        private java.lang.Object linkAgent_;
        private java.lang.Object localizedModelName_;
        private int logicalDeviceCount_;
        private java.lang.Object managedConfigDeviceID_;
        private java.lang.Object modelID_;
        private java.lang.Object name_;
        private boolean parentGroupContainsDiscoverableGroupLeader_;
        private int preferredEncoding_;
        private long protocolVersion_;
        private java.lang.Object routingContextID_;
        private java.lang.Object senderDefaultGroupUID_;
        private int sharedQueueVersion_;
        private boolean supportsACL_;
        private boolean supportsExtendedMotion_;
        private boolean supportsMultiplayer_;
        private boolean supportsOutputContextSync_;
        private boolean supportsSharedQueue_;
        private boolean supportsSystemPairing_;
        private java.lang.Object systemBooksApplication_;
        private java.lang.Object systemBuildVersion_;
        private java.lang.Object systemMediaApplication_;
        private java.lang.Object systemPodcastApplication_;
        private java.lang.Object tightSyncUID_;
        private boolean tightlySyncedGroup_;
        private java.lang.Object uniqueIdentifier_;

        private Builder() {
                r3 = this;
                r3.<init>()
                java.lang.String r0 = ""
                r3.uniqueIdentifier_ = r0
                r3.name_ = r0
                r3.localizedModelName_ = r0
                r3.systemBuildVersion_ = r0
                r3.applicationBundleIdentifier_ = r0
                r3.applicationBundleVersion_ = r0
                r3.systemMediaApplication_ = r0
                com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
                r3.bluetoothAddress_ = r1
                r3.deviceUID_ = r0
                r3.managedConfigDeviceID_ = r0
                r1 = -1
                r3.deviceClass_ = r1
                r3.tightSyncUID_ = r0
                r3.groupUID_ = r0
                r3.groupName_ = r0
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                r3.groupedDevices_ = r1
                r3.systemPodcastApplication_ = r0
                r3.senderDefaultGroupUID_ = r0
                com.google.protobuf.P r2 = com.google.protobuf.P.f55801c
                r3.airplayReceivers_ = r2
                r3.linkAgent_ = r0
                r3.clusterID_ = r0
                r3.clusterLeaderID_ = r0
                r3.modelID_ = r0
                r3.routingContextID_ = r0
                r3.airPlayGroupID_ = r0
                r3.systemBooksApplication_ = r0
                r3.clusteredDevices_ = r1
                r2 = 2
                r3.lastKnownClusterType_ = r2
                r3.allClusteredDevices_ = r1
                r3.computerName_ = r0
                r0 = 0
                r3.preferredEncoding_ = r0
                r3.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private Builder(com.google.protobuf.I.c r3) {
                r2 = this;
                r2.<init>(r3)
                java.lang.String r3 = ""
                r2.uniqueIdentifier_ = r3
                r2.name_ = r3
                r2.localizedModelName_ = r3
                r2.systemBuildVersion_ = r3
                r2.applicationBundleIdentifier_ = r3
                r2.applicationBundleVersion_ = r3
                r2.systemMediaApplication_ = r3
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.f55854b
                r2.bluetoothAddress_ = r0
                r2.deviceUID_ = r3
                r2.managedConfigDeviceID_ = r3
                r0 = -1
                r2.deviceClass_ = r0
                r2.tightSyncUID_ = r3
                r2.groupUID_ = r3
                r2.groupName_ = r3
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r2.groupedDevices_ = r0
                r2.systemPodcastApplication_ = r3
                r2.senderDefaultGroupUID_ = r3
                com.google.protobuf.P r1 = com.google.protobuf.P.f55801c
                r2.airplayReceivers_ = r1
                r2.linkAgent_ = r3
                r2.clusterID_ = r3
                r2.clusterLeaderID_ = r3
                r2.modelID_ = r3
                r2.routingContextID_ = r3
                r2.airPlayGroupID_ = r3
                r2.systemBooksApplication_ = r3
                r2.clusteredDevices_ = r0
                r1 = 2
                r2.lastKnownClusterType_ = r1
                r2.allClusteredDevices_ = r0
                r2.computerName_ = r3
                r3 = 0
                r2.preferredEncoding_ = r3
                r2.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r6) {
                r5 = this;
                int r0 = r5.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                java.lang.Object r1 = r5.uniqueIdentifier_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.E0(r6, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                java.lang.Object r2 = r5.name_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.l0(r6, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                java.lang.Object r2 = r5.localizedModelName_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.h0(r6, r2)
                r1 = r1 | 4
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                java.lang.Object r2 = r5.systemBuildVersion_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.z0(r6, r2)
                r1 = r1 | 8
            L2f:
                r2 = r0 & 16
                if (r2 == 0) goto L3a
                java.lang.Object r2 = r5.applicationBundleIdentifier_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.G(r6, r2)
                r1 = r1 | 16
            L3a:
                r2 = r0 & 32
                if (r2 == 0) goto L45
                java.lang.Object r2 = r5.applicationBundleVersion_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.H(r6, r2)
                r1 = r1 | 32
            L45:
                r2 = r0 & 64
                if (r2 == 0) goto L50
                long r2 = r5.protocolVersion_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.o0(r6, r2)
                r1 = r1 | 64
            L50:
                r2 = r0 & 128(0x80, float:1.8E-43)
                if (r2 == 0) goto L5b
                int r2 = r5.lastSupportedMessageType_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.e0(r2, r6)
                r1 = r1 | 128(0x80, float:1.8E-43)
            L5b:
                r2 = r0 & 256(0x100, float:3.59E-43)
                if (r2 == 0) goto L66
                boolean r2 = r5.supportsSystemPairing_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.x0(r6, r2)
                r1 = r1 | 256(0x100, float:3.59E-43)
            L66:
                r2 = r0 & 512(0x200, float:7.17E-43)
                if (r2 == 0) goto L71
                boolean r2 = r5.allowsPairing_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.F(r6, r2)
                r1 = r1 | 512(0x200, float:7.17E-43)
            L71:
                r2 = r0 & 1024(0x400, float:1.435E-42)
                if (r2 == 0) goto L7c
                boolean r2 = r5.connected_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.R(r6, r2)
                r1 = r1 | 1024(0x400, float:1.435E-42)
            L7c:
                r2 = r0 & 2048(0x800, float:2.87E-42)
                if (r2 == 0) goto L87
                java.lang.Object r2 = r5.systemMediaApplication_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.A0(r6, r2)
                r1 = r1 | 2048(0x800, float:2.87E-42)
            L87:
                r2 = r0 & 4096(0x1000, float:5.74E-42)
                if (r2 == 0) goto L92
                boolean r2 = r5.supportsACL_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.s0(r6, r2)
                r1 = r1 | 4096(0x1000, float:5.74E-42)
            L92:
                r2 = r0 & 8192(0x2000, float:1.148E-41)
                if (r2 == 0) goto L9d
                boolean r2 = r5.supportsSharedQueue_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.w0(r6, r2)
                r1 = r1 | 8192(0x2000, float:1.148E-41)
            L9d:
                r2 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r2 == 0) goto La8
                boolean r2 = r5.supportsExtendedMotion_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.t0(r6, r2)
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
            La8:
                r2 = 32768(0x8000, float:4.5918E-41)
                r3 = r0 & r2
                if (r3 == 0) goto Lb5
                com.google.protobuf.h r3 = r5.bluetoothAddress_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.K(r6, r3)
                r1 = r1 | r2
            Lb5:
                r2 = 65536(0x10000, float:9.1835E-41)
                r3 = r0 & r2
                if (r3 == 0) goto Lc1
                int r3 = r5.sharedQueueVersion_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.r0(r3, r6)
                r1 = r1 | r2
            Lc1:
                r2 = 131072(0x20000, float:1.83671E-40)
                r3 = r0 & r2
                if (r3 == 0) goto Lcd
                java.lang.Object r3 = r5.deviceUID_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.T(r6, r3)
                r1 = r1 | r2
            Lcd:
                r2 = 262144(0x40000, float:3.67342E-40)
                r3 = r0 & r2
                if (r3 == 0) goto Ld9
                java.lang.Object r3 = r5.managedConfigDeviceID_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.j0(r6, r3)
                r1 = r1 | r2
            Ld9:
                r2 = 524288(0x80000, float:7.34684E-40)
                r3 = r0 & r2
                if (r3 == 0) goto Le5
                int r3 = r5.deviceClass_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.S(r3, r6)
                r1 = r1 | r2
            Le5:
                r2 = 1048576(0x100000, float:1.469368E-39)
                r3 = r0 & r2
                if (r3 == 0) goto Lf1
                int r3 = r5.logicalDeviceCount_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.i0(r3, r6)
                r1 = r1 | r2
            Lf1:
                r2 = 2097152(0x200000, float:2.938736E-39)
                r3 = r0 & r2
                if (r3 == 0) goto Lfd
                boolean r3 = r5.tightlySyncedGroup_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.D0(r6, r3)
                r1 = r1 | r2
            Lfd:
                r2 = 4194304(0x400000, float:5.877472E-39)
                r3 = r0 & r2
                if (r3 == 0) goto L109
                boolean r3 = r5.isProxyGroupPlayer_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.c0(r6, r3)
                r1 = r1 | r2
            L109:
                r2 = 8388608(0x800000, float:1.1754944E-38)
                r3 = r0 & r2
                if (r3 == 0) goto L115
                java.lang.Object r3 = r5.tightSyncUID_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.C0(r6, r3)
                r1 = r1 | r2
            L115:
                r2 = 16777216(0x1000000, float:2.3509887E-38)
                r3 = r0 & r2
                if (r3 == 0) goto L121
                java.lang.Object r3 = r5.groupUID_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.W(r6, r3)
                r1 = r1 | r2
            L121:
                r2 = 33554432(0x2000000, float:9.403955E-38)
                r3 = r0 & r2
                if (r3 == 0) goto L12d
                java.lang.Object r3 = r5.groupName_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.V(r6, r3)
                r1 = r1 | r2
            L12d:
                r2 = 134217728(0x8000000, float:3.85186E-34)
                r3 = r0 & r2
                if (r3 == 0) goto L13b
                boolean r3 = r5.isGroupLeader_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.b0(r6, r3)
                r3 = 67108864(0x4000000, float:1.5046328E-36)
                r1 = r1 | r3
            L13b:
                r3 = 268435456(0x10000000, float:2.524355E-29)
                r4 = r0 & r3
                if (r4 == 0) goto L147
                boolean r4 = r5.isAirplayActive_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Y(r6, r4)
                r1 = r1 | r2
            L147:
                r2 = 536870912(0x20000000, float:1.0842022E-19)
                r4 = r0 & r2
                if (r4 == 0) goto L153
                java.lang.Object r4 = r5.systemPodcastApplication_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.B0(r6, r4)
                r1 = r1 | r3
            L153:
                r3 = 1073741824(0x40000000, float:2.0)
                r0 = r0 & r3
                if (r0 == 0) goto L15e
                java.lang.Object r5 = r5.senderDefaultGroupUID_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.q0(r6, r5)
                r1 = r1 | r2
            L15e:
                int r5 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.f(r6)
                r5 = r5 | r1
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.I(r5, r6)
                return
        }

        private void buildPartial1(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r7) {
                r6 = this;
                int r0 = r6.bitField1_
                r1 = r0 & 1
                r2 = 0
                if (r1 == 0) goto Lf
                java.lang.Object r1 = r6.linkAgent_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.g0(r7, r1)
                r1 = 1073741824(0x40000000, float:2.0)
                goto L10
            Lf:
                r1 = r2
            L10:
                r3 = r0 & 2
                if (r3 == 0) goto L1c
                java.lang.Object r3 = r6.clusterID_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.L(r7, r3)
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 | r3
            L1c:
                r3 = r0 & 4
                if (r3 == 0) goto L26
                java.lang.Object r2 = r6.clusterLeaderID_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.M(r7, r2)
                r2 = 1
            L26:
                r3 = r0 & 8
                if (r3 == 0) goto L31
                int r3 = r6.clusterType_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.N(r3, r7)
                r2 = r2 | 2
            L31:
                r3 = r0 & 16
                if (r3 == 0) goto L3c
                boolean r3 = r6.isClusterAware_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Z(r7, r3)
                r2 = r2 | 4
            L3c:
                r3 = r0 & 32
                if (r3 == 0) goto L47
                java.lang.Object r3 = r6.modelID_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.k0(r7, r3)
                r2 = r2 | 8
            L47:
                r3 = r0 & 64
                if (r3 == 0) goto L52
                boolean r3 = r6.supportsMultiplayer_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.u0(r7, r3)
                r2 = r2 | 16
            L52:
                r3 = r0 & 128(0x80, float:1.8E-43)
                if (r3 == 0) goto L5d
                java.lang.Object r3 = r6.routingContextID_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.p0(r7, r3)
                r2 = r2 | 32
            L5d:
                r3 = r0 & 256(0x100, float:3.59E-43)
                if (r3 == 0) goto L68
                java.lang.Object r3 = r6.airPlayGroupID_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.C(r7, r3)
                r2 = r2 | 64
            L68:
                r3 = r0 & 512(0x200, float:7.17E-43)
                if (r3 == 0) goto L73
                java.lang.Object r3 = r6.systemBooksApplication_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.y0(r7, r3)
                r2 = r2 | 128(0x80, float:1.8E-43)
            L73:
                r3 = r0 & 2048(0x800, float:2.87E-42)
                if (r3 == 0) goto L7e
                boolean r3 = r6.parentGroupContainsDiscoverableGroupLeader_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.m0(r7, r3)
                r2 = r2 | 256(0x100, float:3.59E-43)
            L7e:
                r3 = r0 & 4096(0x1000, float:5.74E-42)
                if (r3 == 0) goto L89
                boolean r3 = r6.groupContainsDiscoverableGroupLeader_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.U(r7, r3)
                r2 = r2 | 512(0x200, float:7.17E-43)
            L89:
                r3 = r0 & 8192(0x2000, float:1.148E-41)
                if (r3 == 0) goto L94
                int r3 = r6.lastKnownClusterType_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.d0(r3, r7)
                r2 = r2 | 1024(0x400, float:1.435E-42)
            L94:
                r3 = 32768(0x8000, float:4.5918E-41)
                r4 = r0 & r3
                if (r4 == 0) goto La2
                boolean r4 = r6.supportsOutputContextSync_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.v0(r7, r4)
                r2 = r2 | 2048(0x800, float:2.87E-42)
            La2:
                r4 = 65536(0x10000, float:9.1835E-41)
                r5 = r0 & r4
                if (r5 == 0) goto Laf
                java.lang.Object r5 = r6.computerName_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.P(r7, r5)
                r2 = r2 | 4096(0x1000, float:5.74E-42)
            Laf:
                r5 = 131072(0x20000, float:1.83671E-40)
                r5 = r5 & r0
                if (r5 == 0) goto Lbb
                int r5 = r6.configuredClusterSize_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Q(r5, r7)
                r2 = r2 | 8192(0x2000, float:1.148E-41)
            Lbb:
                r5 = 262144(0x40000, float:3.67342E-40)
                r5 = r5 & r0
                if (r5 == 0) goto Lc7
                int r5 = r6.preferredEncoding_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.n0(r5, r7)
                r2 = r2 | 16384(0x4000, float:2.2959E-41)
            Lc7:
                r5 = 524288(0x80000, float:7.34684E-40)
                r5 = r5 & r0
                if (r5 == 0) goto Ldd
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r5 = r6.leaderDeviceInfoBuilder_
                if (r5 != 0) goto Ld3
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r5 = r6.leaderDeviceInfo_
                goto Ld9
            Ld3:
                com.google.protobuf.a r5 = r5.b()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r5 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r5
            Ld9:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.f0(r7, r5)
                r2 = r2 | r3
            Ldd:
                r3 = 1048576(0x100000, float:1.469368E-39)
                r0 = r0 & r3
                if (r0 == 0) goto Le8
                boolean r6 = r6.isClusterLeader_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.a0(r7, r6)
                r2 = r2 | r4
            Le8:
                int r6 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.f(r7)
                r6 = r6 | r1
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.I(r6, r7)
                int r6 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.g(r7)
                r6 = r6 | r2
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.J(r6, r7)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3) {
                r2 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r2.groupedDevicesBuilder_
                if (r0 != 0) goto L21
                int r0 = r2.bitField0_
                r1 = 67108864(0x4000000, float:1.5046328E-36)
                r0 = r0 & r1
                if (r0 == 0) goto L1b
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r2.groupedDevices_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r2.groupedDevices_ = r0
                int r0 = r2.bitField0_
                r1 = -67108865(0xfffffffffbffffff, float:-2.6584558E36)
                r0 = r0 & r1
                r2.bitField0_ = r0
            L1b:
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r2.groupedDevices_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.X(r3, r0)
                goto L28
            L21:
                java.util.List r0 = r0.g()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.X(r3, r0)
            L28:
                int r0 = r2.bitField0_
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r0 & r1
                if (r0 == 0) goto L3f
                com.google.protobuf.Q r0 = r2.airplayReceivers_
                com.google.protobuf.Q r0 = r0.o()
                r2.airplayReceivers_ = r0
                int r0 = r2.bitField0_
                r1 = 2147483647(0x7fffffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
            L3f:
                com.google.protobuf.Q r0 = r2.airplayReceivers_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.D(r3, r0)
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r2.clusteredDevicesBuilder_
                if (r0 != 0) goto L62
                int r0 = r2.bitField1_
                r0 = r0 & 1024(0x400, float:1.435E-42)
                if (r0 == 0) goto L5c
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r2.clusteredDevices_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r2.clusteredDevices_ = r0
                int r0 = r2.bitField1_
                r0 = r0 & (-1025(0xfffffffffffffbff, float:NaN))
                r2.bitField1_ = r0
            L5c:
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r2.clusteredDevices_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.O(r3, r0)
                goto L69
            L62:
                java.util.List r0 = r0.g()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.O(r3, r0)
            L69:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r2.allClusteredDevicesBuilder_
                if (r0 != 0) goto L87
                int r0 = r2.bitField1_
                r0 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r0 == 0) goto L81
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r2.allClusteredDevices_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r2.allClusteredDevices_ = r0
                int r0 = r2.bitField1_
                r0 = r0 & (-16385(0xffffffffffffbfff, float:NaN))
                r2.bitField1_ = r0
            L81:
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r2 = r2.allClusteredDevices_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.E(r3, r2)
                return
            L87:
                java.util.List r2 = r0.g()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.E(r3, r2)
                return
        }

        private void ensureAirplayReceiversIsMutable() {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r0 & r1
                if (r0 != 0) goto L15
                com.google.protobuf.P r0 = new com.google.protobuf.P
                com.google.protobuf.Q r2 = r3.airplayReceivers_
                r0.<init>(r2)
                r3.airplayReceivers_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | r1
                r3.bitField0_ = r0
            L15:
                return
        }

        private void ensureAllClusteredDevicesIsMutable() {
                r2 = this;
                int r0 = r2.bitField1_
                r0 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r2.allClusteredDevices_
                r0.<init>(r1)
                r2.allClusteredDevices_ = r0
                int r0 = r2.bitField1_
                r0 = r0 | 16384(0x4000, float:2.2959E-41)
                r2.bitField1_ = r0
            L15:
                return
        }

        private void ensureClusteredDevicesIsMutable() {
                r2 = this;
                int r0 = r2.bitField1_
                r0 = r0 & 1024(0x400, float:1.435E-42)
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r2.clusteredDevices_
                r0.<init>(r1)
                r2.clusteredDevices_ = r0
                int r0 = r2.bitField1_
                r0 = r0 | 1024(0x400, float:1.435E-42)
                r2.bitField1_ = r0
            L15:
                return
        }

        private void ensureGroupedDevicesIsMutable() {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = 67108864(0x4000000, float:1.5046328E-36)
                r0 = r0 & r1
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r2 = r3.groupedDevices_
                r0.<init>(r2)
                r3.groupedDevices_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | r1
                r3.bitField0_ = r0
            L15:
                return
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> getAllClusteredDevicesFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r5.allClusteredDevicesBuilder_
                if (r0 != 0) goto L21
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r5.allClusteredDevices_
                int r2 = r5.bitField1_
                r2 = r2 & 16384(0x4000, float:2.2959E-41)
                if (r2 == 0) goto L10
                r2 = 1
                goto L11
            L10:
                r2 = 0
            L11:
                com.google.protobuf.I$c r3 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r2, r3, r4)
                r5.allClusteredDevicesBuilder_ = r0
                r0 = 0
                r5.allClusteredDevices_ = r0
            L21:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r5 = r5.allClusteredDevicesBuilder_
                return r5
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> getClusteredDevicesFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r5.clusteredDevicesBuilder_
                if (r0 != 0) goto L21
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r5.clusteredDevices_
                int r2 = r5.bitField1_
                r2 = r2 & 1024(0x400, float:1.435E-42)
                if (r2 == 0) goto L10
                r2 = 1
                goto L11
            L10:
                r2 = 0
            L11:
                com.google.protobuf.I$c r3 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r2, r3, r4)
                r5.clusteredDevicesBuilder_ = r0
                r0 = 0
                r5.clusteredDevices_ = r0
            L21:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r5 = r5.clusteredDevicesBuilder_
                return r5
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRDeviceInfoMessageProto.internal_static_DeviceInfoMessageProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> getGroupedDevicesFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r5.groupedDevicesBuilder_
                if (r0 != 0) goto L22
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r5.groupedDevices_
                int r2 = r5.bitField0_
                r3 = 67108864(0x4000000, float:1.5046328E-36)
                r2 = r2 & r3
                if (r2 == 0) goto L11
                r2 = 1
                goto L12
            L11:
                r2 = 0
            L12:
                com.google.protobuf.I$c r3 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r2, r3, r4)
                r5.groupedDevicesBuilder_ = r0
                r0 = 0
                r5.groupedDevices_ = r0
            L22:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r5 = r5.groupedDevicesBuilder_
                return r5
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> getLeaderDeviceInfoFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r4.leaderDeviceInfoBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = r4.getLeaderDeviceInfo()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.leaderDeviceInfoBuilder_ = r0
                r0 = 0
                r4.leaderDeviceInfo_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r4 = r4.leaderDeviceInfoBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.access$000()
                if (r0 == 0) goto L12
                r1.getGroupedDevicesFieldBuilder()
                r1.getClusteredDevicesFieldBuilder()
                r1.getAllClusteredDevicesFieldBuilder()
                r1.getLeaderDeviceInfoFieldBuilder()
            L12:
                return
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addAirplayReceivers(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.ensureAirplayReceiversIsMutable()
                com.google.protobuf.Q r0 = r1.airplayReceivers_
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addAirplayReceiversBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.ensureAirplayReceiversIsMutable()
                com.google.protobuf.Q r0 = r1.airplayReceivers_
                r0.G(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addAllAirplayReceivers(java.lang.Iterable<java.lang.String> r2) {
                r1 = this;
                r1.ensureAirplayReceiversIsMutable()
                com.google.protobuf.Q r0 = r1.airplayReceivers_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addAllAllClusteredDevices(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.allClusteredDevicesBuilder_
                if (r0 != 0) goto L10
                r1.ensureAllClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.allClusteredDevices_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addAllClusteredDevices(int r2, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.allClusteredDevicesBuilder_
                if (r0 != 0) goto L14
                r1.ensureAllClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.allClusteredDevices_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addAllClusteredDevices(int r2, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.allClusteredDevicesBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureAllClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.allClusteredDevices_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addAllClusteredDevices(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.allClusteredDevicesBuilder_
                if (r0 != 0) goto L14
                r1.ensureAllClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.allClusteredDevices_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addAllClusteredDevices(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.allClusteredDevicesBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureAllClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.allClusteredDevices_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addAllClusteredDevices(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.clusteredDevicesBuilder_
                if (r0 != 0) goto L10
                r1.ensureClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.clusteredDevices_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addAllClusteredDevicesBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getAllClusteredDevicesFieldBuilder()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addAllClusteredDevicesBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getAllClusteredDevicesFieldBuilder()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addAllGroupedDevices(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.groupedDevicesBuilder_
                if (r0 != 0) goto L10
                r1.ensureGroupedDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.groupedDevices_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addClusteredDevices(int r2, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.clusteredDevicesBuilder_
                if (r0 != 0) goto L14
                r1.ensureClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.clusteredDevices_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addClusteredDevices(int r2, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.clusteredDevicesBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.clusteredDevices_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addClusteredDevices(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.clusteredDevicesBuilder_
                if (r0 != 0) goto L14
                r1.ensureClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.clusteredDevices_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addClusteredDevices(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.clusteredDevicesBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.clusteredDevices_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addClusteredDevicesBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getClusteredDevicesFieldBuilder()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addClusteredDevicesBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getClusteredDevicesFieldBuilder()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addGroupedDevices(int r2, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.groupedDevicesBuilder_
                if (r0 != 0) goto L14
                r1.ensureGroupedDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.groupedDevices_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addGroupedDevices(int r2, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.groupedDevicesBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureGroupedDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.groupedDevices_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addGroupedDevices(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.groupedDevicesBuilder_
                if (r0 != 0) goto L14
                r1.ensureGroupedDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.groupedDevices_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addGroupedDevices(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.groupedDevicesBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureGroupedDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.groupedDevices_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addGroupedDevicesBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getGroupedDevicesFieldBuilder()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addGroupedDevicesBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getGroupedDevicesFieldBuilder()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r1
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = r1.buildPartial()
                boolean r0 = r1.isInitialized()
                if (r0 == 0) goto Lb
                return r1
            Lb:
                com.google.protobuf.K0 r1 = com.google.protobuf.AbstractC4876a.AbstractC0645a.newUninitializedMessageException(r1)
                throw r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf
                r0.<init>(r2)
                r2.buildPartialRepeatedFields(r0)
                int r1 = r2.bitField0_
                if (r1 == 0) goto Lf
                r2.buildPartial0(r0)
            Lf:
                int r1 = r2.bitField1_
                if (r1 == 0) goto L16
                r2.buildPartial1(r0)
            L16:
                r2.onBuilt()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clear() {
                r5 = this;
                super.clear()
                r0 = 0
                r5.bitField0_ = r0
                r5.bitField1_ = r0
                java.lang.String r1 = ""
                r5.uniqueIdentifier_ = r1
                r5.name_ = r1
                r5.localizedModelName_ = r1
                r5.systemBuildVersion_ = r1
                r5.applicationBundleIdentifier_ = r1
                r5.applicationBundleVersion_ = r1
                r2 = 0
                r5.protocolVersion_ = r2
                r5.lastSupportedMessageType_ = r0
                r5.supportsSystemPairing_ = r0
                r5.allowsPairing_ = r0
                r5.connected_ = r0
                r5.systemMediaApplication_ = r1
                r5.supportsACL_ = r0
                r5.supportsSharedQueue_ = r0
                r5.supportsExtendedMotion_ = r0
                com.google.protobuf.h$h r2 = com.google.protobuf.AbstractC4890h.f55854b
                r5.bluetoothAddress_ = r2
                r5.sharedQueueVersion_ = r0
                r5.deviceUID_ = r1
                r5.managedConfigDeviceID_ = r1
                r2 = -1
                r5.deviceClass_ = r2
                r5.logicalDeviceCount_ = r0
                r5.tightlySyncedGroup_ = r0
                r5.isProxyGroupPlayer_ = r0
                r5.tightSyncUID_ = r1
                r5.groupUID_ = r1
                r5.groupName_ = r1
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r2 = r5.groupedDevicesBuilder_
                r3 = 0
                if (r2 != 0) goto L4d
                java.util.List r2 = java.util.Collections.EMPTY_LIST
                r5.groupedDevices_ = r2
                goto L52
            L4d:
                r5.groupedDevices_ = r3
                r2.h()
            L52:
                int r2 = r5.bitField0_
                r4 = -67108865(0xfffffffffbffffff, float:-2.6584558E36)
                r4 = r4 & r2
                r5.bitField0_ = r4
                r5.isGroupLeader_ = r0
                r5.isAirplayActive_ = r0
                r5.systemPodcastApplication_ = r1
                r5.senderDefaultGroupUID_ = r1
                com.google.protobuf.P r4 = com.google.protobuf.P.f55801c
                r5.airplayReceivers_ = r4
                r4 = 2080374783(0x7bffffff, float:2.6584558E36)
                r2 = r2 & r4
                r5.bitField0_ = r2
                r5.linkAgent_ = r1
                r5.clusterID_ = r1
                r5.clusterLeaderID_ = r1
                r5.clusterType_ = r0
                r5.isClusterAware_ = r0
                r5.modelID_ = r1
                r5.supportsMultiplayer_ = r0
                r5.routingContextID_ = r1
                r5.airPlayGroupID_ = r1
                r5.systemBooksApplication_ = r1
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r2 = r5.clusteredDevicesBuilder_
                if (r2 != 0) goto L89
                java.util.List r2 = java.util.Collections.EMPTY_LIST
                r5.clusteredDevices_ = r2
                goto L8e
            L89:
                r5.clusteredDevices_ = r3
                r2.h()
            L8e:
                int r2 = r5.bitField1_
                r2 = r2 & (-1025(0xfffffffffffffbff, float:NaN))
                r5.bitField1_ = r2
                r5.parentGroupContainsDiscoverableGroupLeader_ = r0
                r5.groupContainsDiscoverableGroupLeader_ = r0
                r2 = 2
                r5.lastKnownClusterType_ = r2
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r2 = r5.allClusteredDevicesBuilder_
                if (r2 != 0) goto La4
                java.util.List r2 = java.util.Collections.EMPTY_LIST
                r5.allClusteredDevices_ = r2
                goto La9
            La4:
                r5.allClusteredDevices_ = r3
                r2.h()
            La9:
                int r2 = r5.bitField1_
                r2 = r2 & (-16385(0xffffffffffffbfff, float:NaN))
                r5.bitField1_ = r2
                r5.supportsOutputContextSync_ = r0
                r5.computerName_ = r1
                r5.configuredClusterSize_ = r0
                r5.preferredEncoding_ = r0
                r5.leaderDeviceInfo_ = r3
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r1 = r5.leaderDeviceInfoBuilder_
                if (r1 == 0) goto Lc1
                r1.f55632a = r3
                r5.leaderDeviceInfoBuilder_ = r3
            Lc1:
                r5.isClusterLeader_ = r0
                return r5
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearAirPlayGroupID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getAirPlayGroupID()
                r1.airPlayGroupID_ = r0
                int r0 = r1.bitField1_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r1.bitField1_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearAirplayReceivers() {
                r2 = this;
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r2.airplayReceivers_ = r0
                int r0 = r2.bitField0_
                r1 = 2147483647(0x7fffffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearAllClusteredDevices() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.allClusteredDevicesBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.allClusteredDevices_ = r0
                int r0 = r1.bitField1_
                r0 = r0 & (-16385(0xffffffffffffbfff, float:NaN))
                r1.bitField1_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearAllowsPairing() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.allowsPairing_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearApplicationBundleIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getApplicationBundleIdentifier()
                r1.applicationBundleIdentifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearApplicationBundleVersion() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getApplicationBundleVersion()
                r1.applicationBundleVersion_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearBluetoothAddress() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -32769(0xffffffffffff7fff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                com.google.protobuf.h r0 = r0.getBluetoothAddress()
                r2.bluetoothAddress_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearClusterID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getClusterID()
                r1.clusterID_ = r0
                int r0 = r1.bitField1_
                r0 = r0 & (-3)
                r1.bitField1_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearClusterLeaderID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getClusterLeaderID()
                r1.clusterLeaderID_ = r0
                int r0 = r1.bitField1_
                r0 = r0 & (-5)
                r1.bitField1_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearClusterType() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-9)
                r1.bitField1_ = r0
                r0 = 0
                r1.clusterType_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearClusteredDevices() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.clusteredDevicesBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.clusteredDevices_ = r0
                int r0 = r1.bitField1_
                r0 = r0 & (-1025(0xfffffffffffffbff, float:NaN))
                r1.bitField1_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearComputerName() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getComputerName()
                r2.computerName_ = r0
                int r0 = r2.bitField1_
                r1 = -65537(0xfffffffffffeffff, float:NaN)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearConfiguredClusterSize() {
                r2 = this;
                int r0 = r2.bitField1_
                r1 = -131073(0xfffffffffffdffff, float:NaN)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r0 = 0
                r2.configuredClusterSize_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearConnected() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-1025(0xfffffffffffffbff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.connected_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearDeviceClass() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -524289(0xfffffffffff7ffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = -1
                r2.deviceClass_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearDeviceUID() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getDeviceUID()
                r2.deviceUID_ = r0
                int r0 = r2.bitField0_
                r1 = -131073(0xfffffffffffdffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearGroupContainsDiscoverableGroupLeader() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-4097(0xffffffffffffefff, float:NaN))
                r1.bitField1_ = r0
                r0 = 0
                r1.groupContainsDiscoverableGroupLeader_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearGroupName() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getGroupName()
                r2.groupName_ = r0
                int r0 = r2.bitField0_
                r1 = -33554433(0xfffffffffdffffff, float:-4.2535293E37)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearGroupUID() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getGroupUID()
                r2.groupUID_ = r0
                int r0 = r2.bitField0_
                r1 = -16777217(0xfffffffffeffffff, float:-1.7014117E38)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearGroupedDevices() {
                r2 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r2.groupedDevicesBuilder_
                if (r0 != 0) goto L14
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r2.groupedDevices_ = r0
                int r0 = r2.bitField0_
                r1 = -67108865(0xfffffffffbffffff, float:-2.6584558E36)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
            L14:
                r0.h()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearIsAirplayActive() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -268435457(0xffffffffefffffff, float:-1.5845632E29)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.isAirplayActive_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearIsClusterAware() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-17)
                r1.bitField1_ = r0
                r0 = 0
                r1.isClusterAware_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearIsClusterLeader() {
                r2 = this;
                int r0 = r2.bitField1_
                r1 = -1048577(0xffffffffffefffff, float:NaN)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r0 = 0
                r2.isClusterLeader_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearIsGroupLeader() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -134217729(0xfffffffff7ffffff, float:-1.0384593E34)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.isGroupLeader_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearIsProxyGroupPlayer() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -4194305(0xffffffffffbfffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.isProxyGroupPlayer_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearLastKnownClusterType() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
                r1.bitField1_ = r0
                r0 = 2
                r1.lastKnownClusterType_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearLastSupportedMessageType() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.lastSupportedMessageType_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearLeaderDeviceInfo() {
                r2 = this;
                int r0 = r2.bitField1_
                r1 = -524289(0xfffffffffff7ffff, float:NaN)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r0 = 0
                r2.leaderDeviceInfo_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r1 = r2.leaderDeviceInfoBuilder_
                if (r1 == 0) goto L13
                r1.f55632a = r0
                r2.leaderDeviceInfoBuilder_ = r0
            L13:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearLinkAgent() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getLinkAgent()
                r1.linkAgent_ = r0
                int r0 = r1.bitField1_
                r0 = r0 & (-2)
                r1.bitField1_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearLocalizedModelName() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getLocalizedModelName()
                r1.localizedModelName_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearLogicalDeviceCount() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -1048577(0xffffffffffefffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.logicalDeviceCount_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearManagedConfigDeviceID() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getManagedConfigDeviceID()
                r2.managedConfigDeviceID_ = r0
                int r0 = r2.bitField0_
                r1 = -262145(0xfffffffffffbffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearModelID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getModelID()
                r1.modelID_ = r0
                int r0 = r1.bitField1_
                r0 = r0 & (-33)
                r1.bitField1_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearName() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getName()
                r1.name_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearParentGroupContainsDiscoverableGroupLeader() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-2049(0xfffffffffffff7ff, float:NaN))
                r1.bitField1_ = r0
                r0 = 0
                r1.parentGroupContainsDiscoverableGroupLeader_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearPreferredEncoding() {
                r2 = this;
                int r0 = r2.bitField1_
                r1 = -262145(0xfffffffffffbffff, float:NaN)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r0 = 0
                r2.preferredEncoding_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearProtocolVersion() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-65)
                r2.bitField0_ = r0
                r0 = 0
                r2.protocolVersion_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearRoutingContextID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getRoutingContextID()
                r1.routingContextID_ = r0
                int r0 = r1.bitField1_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r1.bitField1_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearSenderDefaultGroupUID() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getSenderDefaultGroupUID()
                r2.senderDefaultGroupUID_ = r0
                int r0 = r2.bitField0_
                r1 = -1073741825(0xffffffffbfffffff, float:-1.9999999)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearSharedQueueVersion() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -65537(0xfffffffffffeffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.sharedQueueVersion_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearSupportsACL() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-4097(0xffffffffffffefff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.supportsACL_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearSupportsExtendedMotion() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-16385(0xffffffffffffbfff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.supportsExtendedMotion_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearSupportsMultiplayer() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-65)
                r1.bitField1_ = r0
                r0 = 0
                r1.supportsMultiplayer_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearSupportsOutputContextSync() {
                r2 = this;
                int r0 = r2.bitField1_
                r1 = -32769(0xffffffffffff7fff, float:NaN)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r0 = 0
                r2.supportsOutputContextSync_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearSupportsSharedQueue() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.supportsSharedQueue_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearSupportsSystemPairing() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.supportsSystemPairing_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearSystemBooksApplication() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getSystemBooksApplication()
                r1.systemBooksApplication_ = r0
                int r0 = r1.bitField1_
                r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                r1.bitField1_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearSystemBuildVersion() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getSystemBuildVersion()
                r1.systemBuildVersion_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearSystemMediaApplication() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getSystemMediaApplication()
                r1.systemMediaApplication_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2049(0xfffffffffffff7ff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearSystemPodcastApplication() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getSystemPodcastApplication()
                r2.systemPodcastApplication_ = r0
                int r0 = r2.bitField0_
                r1 = -536870913(0xffffffffdfffffff, float:-3.6893486E19)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearTightSyncUID() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getTightSyncUID()
                r2.tightSyncUID_ = r0
                int r0 = r2.bitField0_
                r1 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearTightlySyncedGroup() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -2097153(0xffffffffffdfffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.tightlySyncedGroup_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clearUniqueIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getUniqueIdentifier()
                r1.uniqueIdentifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getAirPlayGroupID() {
                r2 = this;
                java.lang.Object r0 = r2.airPlayGroupID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.airPlayGroupID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getAirPlayGroupIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.airPlayGroupID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.airPlayGroupID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getAirplayReceivers(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.airplayReceivers_
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getAirplayReceiversBytes(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.airplayReceivers_
                com.google.protobuf.h r0 = r0.t(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getAirplayReceiversCount() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.airplayReceivers_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.w0 getAirplayReceiversList() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.airplayReceivers_
                com.google.protobuf.Q r0 = r0.o()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ java.util.List getAirplayReceiversList() {
                r0 = this;
                com.google.protobuf.w0 r0 = r0.getAirplayReceiversList()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getAllClusteredDevices(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.allClusteredDevicesBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r1.allClusteredDevices_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder getAllClusteredDevicesBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getAllClusteredDevicesFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder> getAllClusteredDevicesBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getAllClusteredDevicesFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getAllClusteredDevicesCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.allClusteredDevicesBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r1.allClusteredDevices_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> getAllClusteredDevicesList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.allClusteredDevicesBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r1.allClusteredDevices_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder getAllClusteredDevicesOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.allClusteredDevicesBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r1.allClusteredDevices_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> getAllClusteredDevicesOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.allClusteredDevicesBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r1.allClusteredDevices_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getAllowsPairing() {
                r0 = this;
                boolean r0 = r0.allowsPairing_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getApplicationBundleIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.applicationBundleIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.applicationBundleIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getApplicationBundleIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.applicationBundleIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.applicationBundleIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getApplicationBundleVersion() {
                r2 = this;
                java.lang.Object r0 = r2.applicationBundleVersion_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.applicationBundleVersion_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getApplicationBundleVersionBytes() {
                r2 = this;
                java.lang.Object r0 = r2.applicationBundleVersion_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.applicationBundleVersion_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getBluetoothAddress() {
                r0 = this;
                com.google.protobuf.h r0 = r0.bluetoothAddress_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getClusterID() {
                r2 = this;
                java.lang.Object r0 = r2.clusterID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.clusterID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getClusterIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.clusterID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.clusterID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getClusterLeaderID() {
                r2 = this;
                java.lang.Object r0 = r2.clusterLeaderID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.clusterLeaderID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getClusterLeaderIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.clusterLeaderID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.clusterLeaderID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getClusterType() {
                r0 = this;
                int r0 = r0.clusterType_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getClusteredDevices(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.clusteredDevicesBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r1.clusteredDevices_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder getClusteredDevicesBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getClusteredDevicesFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder> getClusteredDevicesBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getClusteredDevicesFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getClusteredDevicesCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.clusteredDevicesBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r1.clusteredDevices_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> getClusteredDevicesList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.clusteredDevicesBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r1.clusteredDevices_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder getClusteredDevicesOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.clusteredDevicesBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r1.clusteredDevices_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> getClusteredDevicesOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.clusteredDevicesBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r1.clusteredDevices_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getComputerName() {
                r2 = this;
                java.lang.Object r0 = r2.computerName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.computerName_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getComputerNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.computerName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.computerName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getConfiguredClusterSize() {
                r0 = this;
                int r0 = r0.configuredClusterSize_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getConnected() {
                r0 = this;
                boolean r0 = r0.connected_
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRDeviceInfoMessageProto.internal_static_DeviceInfoMessageProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass getDeviceClass() {
                r0 = this;
                int r0 = r0.deviceClass_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Invalid
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getDeviceUID() {
                r2 = this;
                java.lang.Object r0 = r2.deviceUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.deviceUID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getDeviceUIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.deviceUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.deviceUID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getGroupContainsDiscoverableGroupLeader() {
                r0 = this;
                boolean r0 = r0.groupContainsDiscoverableGroupLeader_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getGroupName() {
                r2 = this;
                java.lang.Object r0 = r2.groupName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.groupName_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getGroupNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.groupName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.groupName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getGroupUID() {
                r2 = this;
                java.lang.Object r0 = r2.groupUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.groupUID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getGroupUIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.groupUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.groupUID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getGroupedDevices(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.groupedDevicesBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r1.groupedDevices_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder getGroupedDevicesBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getGroupedDevicesFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder> getGroupedDevicesBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getGroupedDevicesFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getGroupedDevicesCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.groupedDevicesBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r1.groupedDevices_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> getGroupedDevicesList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.groupedDevicesBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r1.groupedDevices_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder getGroupedDevicesOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.groupedDevicesBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r1.groupedDevices_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> getGroupedDevicesOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.groupedDevicesBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r1.groupedDevices_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getIsAirplayActive() {
                r0 = this;
                boolean r0 = r0.isAirplayActive_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getIsClusterAware() {
                r0 = this;
                boolean r0 = r0.isClusterAware_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getIsClusterLeader() {
                r0 = this;
                boolean r0 = r0.isClusterLeader_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getIsGroupLeader() {
                r0 = this;
                boolean r0 = r0.isGroupLeader_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getIsProxyGroupPlayer() {
                r0 = this;
                boolean r0 = r0.isProxyGroupPlayer_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getLastKnownClusterType() {
                r0 = this;
                int r0 = r0.lastKnownClusterType_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getLastSupportedMessageType() {
                r0 = this;
                int r0 = r0.lastSupportedMessageType_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getLeaderDeviceInfo() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.leaderDeviceInfoBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = r1.leaderDeviceInfo_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder getLeaderDeviceInfoBuilder() {
                r2 = this;
                int r0 = r2.bitField1_
                r1 = 524288(0x80000, float:7.34684E-40)
                r0 = r0 | r1
                r2.bitField1_ = r0
                r2.onChanged()
                com.google.protobuf.C0 r2 = r2.getLeaderDeviceInfoFieldBuilder()
                com.google.protobuf.a$a r2 = r2.d()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r2 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r2
                return r2
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder getLeaderDeviceInfoOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.leaderDeviceInfoBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = r1.leaderDeviceInfo_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getLinkAgent() {
                r2 = this;
                java.lang.Object r0 = r2.linkAgent_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.linkAgent_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getLinkAgentBytes() {
                r2 = this;
                java.lang.Object r0 = r2.linkAgent_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.linkAgent_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getLocalizedModelName() {
                r2 = this;
                java.lang.Object r0 = r2.localizedModelName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.localizedModelName_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getLocalizedModelNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.localizedModelName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.localizedModelName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getLogicalDeviceCount() {
                r0 = this;
                int r0 = r0.logicalDeviceCount_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getManagedConfigDeviceID() {
                r2 = this;
                java.lang.Object r0 = r2.managedConfigDeviceID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.managedConfigDeviceID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getManagedConfigDeviceIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.managedConfigDeviceID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.managedConfigDeviceID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getModelID() {
                r2 = this;
                java.lang.Object r0 = r2.modelID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.modelID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getModelIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.modelID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.modelID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getName() {
                r2 = this;
                java.lang.Object r0 = r2.name_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.name_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.name_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.name_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getParentGroupContainsDiscoverableGroupLeader() {
                r0 = this;
                boolean r0 = r0.parentGroupContainsDiscoverableGroupLeader_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding getPreferredEncoding() {
                r0 = this;
                int r0 = r0.preferredEncoding_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.Default
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public long getProtocolVersion() {
                r2 = this;
                long r0 = r2.protocolVersion_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getRoutingContextID() {
                r2 = this;
                java.lang.Object r0 = r2.routingContextID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.routingContextID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getRoutingContextIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.routingContextID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.routingContextID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getSenderDefaultGroupUID() {
                r2 = this;
                java.lang.Object r0 = r2.senderDefaultGroupUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.senderDefaultGroupUID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getSenderDefaultGroupUIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.senderDefaultGroupUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.senderDefaultGroupUID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public int getSharedQueueVersion() {
                r0 = this;
                int r0 = r0.sharedQueueVersion_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getSupportsACL() {
                r0 = this;
                boolean r0 = r0.supportsACL_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getSupportsExtendedMotion() {
                r0 = this;
                boolean r0 = r0.supportsExtendedMotion_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getSupportsMultiplayer() {
                r0 = this;
                boolean r0 = r0.supportsMultiplayer_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getSupportsOutputContextSync() {
                r0 = this;
                boolean r0 = r0.supportsOutputContextSync_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getSupportsSharedQueue() {
                r0 = this;
                boolean r0 = r0.supportsSharedQueue_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getSupportsSystemPairing() {
                r0 = this;
                boolean r0 = r0.supportsSystemPairing_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getSystemBooksApplication() {
                r2 = this;
                java.lang.Object r0 = r2.systemBooksApplication_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.systemBooksApplication_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getSystemBooksApplicationBytes() {
                r2 = this;
                java.lang.Object r0 = r2.systemBooksApplication_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.systemBooksApplication_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getSystemBuildVersion() {
                r2 = this;
                java.lang.Object r0 = r2.systemBuildVersion_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.systemBuildVersion_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getSystemBuildVersionBytes() {
                r2 = this;
                java.lang.Object r0 = r2.systemBuildVersion_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.systemBuildVersion_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getSystemMediaApplication() {
                r2 = this;
                java.lang.Object r0 = r2.systemMediaApplication_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.systemMediaApplication_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getSystemMediaApplicationBytes() {
                r2 = this;
                java.lang.Object r0 = r2.systemMediaApplication_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.systemMediaApplication_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getSystemPodcastApplication() {
                r2 = this;
                java.lang.Object r0 = r2.systemPodcastApplication_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.systemPodcastApplication_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getSystemPodcastApplicationBytes() {
                r2 = this;
                java.lang.Object r0 = r2.systemPodcastApplication_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.systemPodcastApplication_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getTightSyncUID() {
                r2 = this;
                java.lang.Object r0 = r2.tightSyncUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.tightSyncUID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getTightSyncUIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.tightSyncUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.tightSyncUID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean getTightlySyncedGroup() {
                r0 = this;
                boolean r0 = r0.tightlySyncedGroup_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public java.lang.String getUniqueIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.uniqueIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.uniqueIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getUniqueIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.uniqueIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.uniqueIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasAirPlayGroupID() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasAllowsPairing() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasApplicationBundleIdentifier() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 16
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasApplicationBundleVersion() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 32
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasBluetoothAddress() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 32768(0x8000, float:4.5918E-41)
                r1 = r1 & r0
                if (r1 == 0) goto La
                r1 = 1
                return r1
            La:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasClusterID() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 2
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasClusterLeaderID() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 4
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasClusterType() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 8
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasComputerName() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 65536(0x10000, float:9.1835E-41)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasConfiguredClusterSize() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 131072(0x20000, float:1.83671E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasConnected() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 1024(0x400, float:1.435E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasDeviceClass() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 524288(0x80000, float:7.34684E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasDeviceUID() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 131072(0x20000, float:1.83671E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasGroupContainsDiscoverableGroupLeader() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 4096(0x1000, float:5.74E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasGroupName() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 33554432(0x2000000, float:9.403955E-38)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasGroupUID() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 16777216(0x1000000, float:2.3509887E-38)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasIsAirplayActive() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 268435456(0x10000000, float:2.524355E-29)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasIsClusterAware() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 16
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasIsClusterLeader() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 1048576(0x100000, float:1.469368E-39)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasIsGroupLeader() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 134217728(0x8000000, float:3.85186E-34)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasIsProxyGroupPlayer() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 4194304(0x400000, float:5.877472E-39)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasLastKnownClusterType() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 8192(0x2000, float:1.148E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasLastSupportedMessageType() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasLeaderDeviceInfo() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 524288(0x80000, float:7.34684E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasLinkAgent() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 1
                r1 = r1 & r0
                if (r1 == 0) goto L7
                return r0
            L7:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasLocalizedModelName() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasLogicalDeviceCount() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 1048576(0x100000, float:1.469368E-39)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasManagedConfigDeviceID() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 262144(0x40000, float:3.67342E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasModelID() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 32
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasName() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasParentGroupContainsDiscoverableGroupLeader() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 2048(0x800, float:2.87E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasPreferredEncoding() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 262144(0x40000, float:3.67342E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasProtocolVersion() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 64
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasRoutingContextID() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSenderDefaultGroupUID() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 1073741824(0x40000000, float:2.0)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSharedQueueVersion() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 65536(0x10000, float:9.1835E-41)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSupportsACL() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 4096(0x1000, float:5.74E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSupportsExtendedMotion() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSupportsMultiplayer() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 64
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSupportsOutputContextSync() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 32768(0x8000, float:4.5918E-41)
                r1 = r1 & r0
                if (r1 == 0) goto La
                r1 = 1
                return r1
            La:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSupportsSharedQueue() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 8192(0x2000, float:1.148E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSupportsSystemPairing() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSystemBooksApplication() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSystemBuildVersion() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 8
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSystemMediaApplication() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 2048(0x800, float:2.87E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasSystemPodcastApplication() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 536870912(0x20000000, float:1.0842022E-19)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasTightSyncUID() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 8388608(0x800000, float:1.1754944E-38)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasTightlySyncedGroup() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 2097152(0x200000, float:2.938736E-39)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
        public boolean hasUniqueIdentifier() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 1
                r1 = r1 & r0
                if (r1 == 0) goto L7
                return r0
            L7:
                r1 = 0
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRDeviceInfoMessageProto.internal_static_DeviceInfoMessageProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r4) {
                r3 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                if (r4 != r0) goto L7
                return r3
            L7:
                boolean r0 = r4.hasUniqueIdentifier()
                if (r0 == 0) goto L1c
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.B(r4)
                r3.uniqueIdentifier_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 1
                r3.bitField0_ = r0
                r3.onChanged()
            L1c:
                boolean r0 = r4.hasName()
                if (r0 == 0) goto L31
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.t(r4)
                r3.name_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 2
                r3.bitField0_ = r0
                r3.onChanged()
            L31:
                boolean r0 = r4.hasLocalizedModelName()
                if (r0 == 0) goto L46
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.q(r4)
                r3.localizedModelName_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 4
                r3.bitField0_ = r0
                r3.onChanged()
            L46:
                boolean r0 = r4.hasSystemBuildVersion()
                if (r0 == 0) goto L5b
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.x(r4)
                r3.systemBuildVersion_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 8
                r3.bitField0_ = r0
                r3.onChanged()
            L5b:
                boolean r0 = r4.hasApplicationBundleIdentifier()
                if (r0 == 0) goto L70
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.d(r4)
                r3.applicationBundleIdentifier_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 16
                r3.bitField0_ = r0
                r3.onChanged()
            L70:
                boolean r0 = r4.hasApplicationBundleVersion()
                if (r0 == 0) goto L85
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.e(r4)
                r3.applicationBundleVersion_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 32
                r3.bitField0_ = r0
                r3.onChanged()
            L85:
                boolean r0 = r4.hasProtocolVersion()
                if (r0 == 0) goto L92
                long r0 = r4.getProtocolVersion()
                r3.setProtocolVersion(r0)
            L92:
                boolean r0 = r4.hasLastSupportedMessageType()
                if (r0 == 0) goto L9f
                int r0 = r4.getLastSupportedMessageType()
                r3.setLastSupportedMessageType(r0)
            L9f:
                boolean r0 = r4.hasSupportsSystemPairing()
                if (r0 == 0) goto Lac
                boolean r0 = r4.getSupportsSystemPairing()
                r3.setSupportsSystemPairing(r0)
            Lac:
                boolean r0 = r4.hasAllowsPairing()
                if (r0 == 0) goto Lb9
                boolean r0 = r4.getAllowsPairing()
                r3.setAllowsPairing(r0)
            Lb9:
                boolean r0 = r4.hasConnected()
                if (r0 == 0) goto Lc6
                boolean r0 = r4.getConnected()
                r3.setConnected(r0)
            Lc6:
                boolean r0 = r4.hasSystemMediaApplication()
                if (r0 == 0) goto Ldb
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.y(r4)
                r3.systemMediaApplication_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 2048(0x800, float:2.87E-42)
                r3.bitField0_ = r0
                r3.onChanged()
            Ldb:
                boolean r0 = r4.hasSupportsACL()
                if (r0 == 0) goto Le8
                boolean r0 = r4.getSupportsACL()
                r3.setSupportsACL(r0)
            Le8:
                boolean r0 = r4.hasSupportsSharedQueue()
                if (r0 == 0) goto Lf5
                boolean r0 = r4.getSupportsSharedQueue()
                r3.setSupportsSharedQueue(r0)
            Lf5:
                boolean r0 = r4.hasSupportsExtendedMotion()
                if (r0 == 0) goto L102
                boolean r0 = r4.getSupportsExtendedMotion()
                r3.setSupportsExtendedMotion(r0)
            L102:
                boolean r0 = r4.hasBluetoothAddress()
                if (r0 == 0) goto L10f
                com.google.protobuf.h r0 = r4.getBluetoothAddress()
                r3.setBluetoothAddress(r0)
            L10f:
                boolean r0 = r4.hasSharedQueueVersion()
                if (r0 == 0) goto L11c
                int r0 = r4.getSharedQueueVersion()
                r3.setSharedQueueVersion(r0)
            L11c:
                boolean r0 = r4.hasDeviceUID()
                if (r0 == 0) goto L132
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.l(r4)
                r3.deviceUID_ = r0
                int r0 = r3.bitField0_
                r1 = 131072(0x20000, float:1.83671E-40)
                r0 = r0 | r1
                r3.bitField0_ = r0
                r3.onChanged()
            L132:
                boolean r0 = r4.hasManagedConfigDeviceID()
                if (r0 == 0) goto L148
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.r(r4)
                r3.managedConfigDeviceID_ = r0
                int r0 = r3.bitField0_
                r1 = 262144(0x40000, float:3.67342E-40)
                r0 = r0 | r1
                r3.bitField0_ = r0
                r3.onChanged()
            L148:
                boolean r0 = r4.hasDeviceClass()
                if (r0 == 0) goto L155
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = r4.getDeviceClass()
                r3.setDeviceClass(r0)
            L155:
                boolean r0 = r4.hasLogicalDeviceCount()
                if (r0 == 0) goto L162
                int r0 = r4.getLogicalDeviceCount()
                r3.setLogicalDeviceCount(r0)
            L162:
                boolean r0 = r4.hasTightlySyncedGroup()
                if (r0 == 0) goto L16f
                boolean r0 = r4.getTightlySyncedGroup()
                r3.setTightlySyncedGroup(r0)
            L16f:
                boolean r0 = r4.hasIsProxyGroupPlayer()
                if (r0 == 0) goto L17c
                boolean r0 = r4.getIsProxyGroupPlayer()
                r3.setIsProxyGroupPlayer(r0)
            L17c:
                boolean r0 = r4.hasTightSyncUID()
                if (r0 == 0) goto L192
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.A(r4)
                r3.tightSyncUID_ = r0
                int r0 = r3.bitField0_
                r1 = 8388608(0x800000, float:1.1754944E-38)
                r0 = r0 | r1
                r3.bitField0_ = r0
                r3.onChanged()
            L192:
                boolean r0 = r4.hasGroupUID()
                if (r0 == 0) goto L1a8
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.n(r4)
                r3.groupUID_ = r0
                int r0 = r3.bitField0_
                r1 = 16777216(0x1000000, float:2.3509887E-38)
                r0 = r0 | r1
                r3.bitField0_ = r0
                r3.onChanged()
            L1a8:
                boolean r0 = r4.hasGroupName()
                if (r0 == 0) goto L1be
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.m(r4)
                r3.groupName_ = r0
                int r0 = r3.bitField0_
                r1 = 33554432(0x2000000, float:9.403955E-38)
                r0 = r0 | r1
                r3.bitField0_ = r0
                r3.onChanged()
            L1be:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r3.groupedDevicesBuilder_
                r1 = -67108865(0xfffffffffbffffff, float:-2.6584558E36)
                r2 = 0
                if (r0 != 0) goto L1f4
                java.util.List r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.o(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L231
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r3.groupedDevices_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L1e4
                java.util.List r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.o(r4)
                r3.groupedDevices_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & r1
                r3.bitField0_ = r0
                goto L1f0
            L1e4:
                r3.ensureGroupedDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r3.groupedDevices_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.o(r4)
                r0.addAll(r1)
            L1f0:
                r3.onChanged()
                goto L231
            L1f4:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.o(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L231
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r3.groupedDevicesBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L228
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r3.groupedDevicesBuilder_
                r0.f56487a = r2
                r3.groupedDevicesBuilder_ = r2
                java.util.List r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.o(r4)
                r3.groupedDevices_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & r1
                r3.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.access$100()
                if (r0 == 0) goto L224
                com.google.protobuf.z0 r0 = r3.getGroupedDevicesFieldBuilder()
                goto L225
            L224:
                r0 = r2
            L225:
                r3.groupedDevicesBuilder_ = r0
                goto L231
            L228:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r3.groupedDevicesBuilder_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.o(r4)
                r0.b(r1)
            L231:
                boolean r0 = r4.hasIsGroupLeader()
                if (r0 == 0) goto L23e
                boolean r0 = r4.getIsGroupLeader()
                r3.setIsGroupLeader(r0)
            L23e:
                boolean r0 = r4.hasIsAirplayActive()
                if (r0 == 0) goto L24b
                boolean r0 = r4.getIsAirplayActive()
                r3.setIsAirplayActive(r0)
            L24b:
                boolean r0 = r4.hasSystemPodcastApplication()
                if (r0 == 0) goto L261
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.z(r4)
                r3.systemPodcastApplication_ = r0
                int r0 = r3.bitField0_
                r1 = 536870912(0x20000000, float:1.0842022E-19)
                r0 = r0 | r1
                r3.bitField0_ = r0
                r3.onChanged()
            L261:
                boolean r0 = r4.hasSenderDefaultGroupUID()
                if (r0 == 0) goto L277
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.v(r4)
                r3.senderDefaultGroupUID_ = r0
                int r0 = r3.bitField0_
                r1 = 1073741824(0x40000000, float:2.0)
                r0 = r0 | r1
                r3.bitField0_ = r0
                r3.onChanged()
            L277:
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.b(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L2a7
                com.google.protobuf.Q r0 = r3.airplayReceivers_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L298
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.b(r4)
                r3.airplayReceivers_ = r0
                int r0 = r3.bitField0_
                r1 = 2147483647(0x7fffffff, float:NaN)
                r0 = r0 & r1
                r3.bitField0_ = r0
                goto L2a4
            L298:
                r3.ensureAirplayReceiversIsMutable()
                com.google.protobuf.Q r0 = r3.airplayReceivers_
                com.google.protobuf.Q r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.b(r4)
                r0.addAll(r1)
            L2a4:
                r3.onChanged()
            L2a7:
                boolean r0 = r4.hasLinkAgent()
                if (r0 == 0) goto L2bc
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.p(r4)
                r3.linkAgent_ = r0
                int r0 = r3.bitField1_
                r0 = r0 | 1
                r3.bitField1_ = r0
                r3.onChanged()
            L2bc:
                boolean r0 = r4.hasClusterID()
                if (r0 == 0) goto L2d1
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.h(r4)
                r3.clusterID_ = r0
                int r0 = r3.bitField1_
                r0 = r0 | 2
                r3.bitField1_ = r0
                r3.onChanged()
            L2d1:
                boolean r0 = r4.hasClusterLeaderID()
                if (r0 == 0) goto L2e6
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.i(r4)
                r3.clusterLeaderID_ = r0
                int r0 = r3.bitField1_
                r0 = r0 | 4
                r3.bitField1_ = r0
                r3.onChanged()
            L2e6:
                boolean r0 = r4.hasClusterType()
                if (r0 == 0) goto L2f3
                int r0 = r4.getClusterType()
                r3.setClusterType(r0)
            L2f3:
                boolean r0 = r4.hasIsClusterAware()
                if (r0 == 0) goto L300
                boolean r0 = r4.getIsClusterAware()
                r3.setIsClusterAware(r0)
            L300:
                boolean r0 = r4.hasModelID()
                if (r0 == 0) goto L315
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.s(r4)
                r3.modelID_ = r0
                int r0 = r3.bitField1_
                r0 = r0 | 32
                r3.bitField1_ = r0
                r3.onChanged()
            L315:
                boolean r0 = r4.hasSupportsMultiplayer()
                if (r0 == 0) goto L322
                boolean r0 = r4.getSupportsMultiplayer()
                r3.setSupportsMultiplayer(r0)
            L322:
                boolean r0 = r4.hasRoutingContextID()
                if (r0 == 0) goto L337
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.u(r4)
                r3.routingContextID_ = r0
                int r0 = r3.bitField1_
                r0 = r0 | 128(0x80, float:1.8E-43)
                r3.bitField1_ = r0
                r3.onChanged()
            L337:
                boolean r0 = r4.hasAirPlayGroupID()
                if (r0 == 0) goto L34c
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.a(r4)
                r3.airPlayGroupID_ = r0
                int r0 = r3.bitField1_
                r0 = r0 | 256(0x100, float:3.59E-43)
                r3.bitField1_ = r0
                r3.onChanged()
            L34c:
                boolean r0 = r4.hasSystemBooksApplication()
                if (r0 == 0) goto L361
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.w(r4)
                r3.systemBooksApplication_ = r0
                int r0 = r3.bitField1_
                r0 = r0 | 512(0x200, float:7.17E-43)
                r3.bitField1_ = r0
                r3.onChanged()
            L361:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r3.clusteredDevicesBuilder_
                if (r0 != 0) goto L394
                java.util.List r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.j(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L3d2
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r3.clusteredDevices_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L384
                java.util.List r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.j(r4)
                r3.clusteredDevices_ = r0
                int r0 = r3.bitField1_
                r0 = r0 & (-1025(0xfffffffffffffbff, float:NaN))
                r3.bitField1_ = r0
                goto L390
            L384:
                r3.ensureClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r3.clusteredDevices_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.j(r4)
                r0.addAll(r1)
            L390:
                r3.onChanged()
                goto L3d2
            L394:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.j(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L3d2
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r3.clusteredDevicesBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L3c9
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r3.clusteredDevicesBuilder_
                r0.f56487a = r2
                r3.clusteredDevicesBuilder_ = r2
                java.util.List r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.j(r4)
                r3.clusteredDevices_ = r0
                int r0 = r3.bitField1_
                r0 = r0 & (-1025(0xfffffffffffffbff, float:NaN))
                r3.bitField1_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.access$200()
                if (r0 == 0) goto L3c5
                com.google.protobuf.z0 r0 = r3.getClusteredDevicesFieldBuilder()
                goto L3c6
            L3c5:
                r0 = r2
            L3c6:
                r3.clusteredDevicesBuilder_ = r0
                goto L3d2
            L3c9:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r3.clusteredDevicesBuilder_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.j(r4)
                r0.b(r1)
            L3d2:
                boolean r0 = r4.hasParentGroupContainsDiscoverableGroupLeader()
                if (r0 == 0) goto L3df
                boolean r0 = r4.getParentGroupContainsDiscoverableGroupLeader()
                r3.setParentGroupContainsDiscoverableGroupLeader(r0)
            L3df:
                boolean r0 = r4.hasGroupContainsDiscoverableGroupLeader()
                if (r0 == 0) goto L3ec
                boolean r0 = r4.getGroupContainsDiscoverableGroupLeader()
                r3.setGroupContainsDiscoverableGroupLeader(r0)
            L3ec:
                boolean r0 = r4.hasLastKnownClusterType()
                if (r0 == 0) goto L3f9
                int r0 = r4.getLastKnownClusterType()
                r3.setLastKnownClusterType(r0)
            L3f9:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r3.allClusteredDevicesBuilder_
                if (r0 != 0) goto L42c
                java.util.List r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.c(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L468
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r3.allClusteredDevices_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L41c
                java.util.List r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.c(r4)
                r3.allClusteredDevices_ = r0
                int r0 = r3.bitField1_
                r0 = r0 & (-16385(0xffffffffffffbfff, float:NaN))
                r3.bitField1_ = r0
                goto L428
            L41c:
                r3.ensureAllClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r3.allClusteredDevices_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.c(r4)
                r0.addAll(r1)
            L428:
                r3.onChanged()
                goto L468
            L42c:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.c(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L468
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r3.allClusteredDevicesBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L45f
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r3.allClusteredDevicesBuilder_
                r0.f56487a = r2
                r3.allClusteredDevicesBuilder_ = r2
                java.util.List r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.c(r4)
                r3.allClusteredDevices_ = r0
                int r0 = r3.bitField1_
                r0 = r0 & (-16385(0xffffffffffffbfff, float:NaN))
                r3.bitField1_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.access$300()
                if (r0 == 0) goto L45c
                com.google.protobuf.z0 r2 = r3.getAllClusteredDevicesFieldBuilder()
            L45c:
                r3.allClusteredDevicesBuilder_ = r2
                goto L468
            L45f:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r3.allClusteredDevicesBuilder_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.c(r4)
                r0.b(r1)
            L468:
                boolean r0 = r4.hasSupportsOutputContextSync()
                if (r0 == 0) goto L475
                boolean r0 = r4.getSupportsOutputContextSync()
                r3.setSupportsOutputContextSync(r0)
            L475:
                boolean r0 = r4.hasComputerName()
                if (r0 == 0) goto L48b
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.k(r4)
                r3.computerName_ = r0
                int r0 = r3.bitField1_
                r1 = 65536(0x10000, float:9.1835E-41)
                r0 = r0 | r1
                r3.bitField1_ = r0
                r3.onChanged()
            L48b:
                boolean r0 = r4.hasConfiguredClusterSize()
                if (r0 == 0) goto L498
                int r0 = r4.getConfiguredClusterSize()
                r3.setConfiguredClusterSize(r0)
            L498:
                boolean r0 = r4.hasPreferredEncoding()
                if (r0 == 0) goto L4a5
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding r0 = r4.getPreferredEncoding()
                r3.setPreferredEncoding(r0)
            L4a5:
                boolean r0 = r4.hasLeaderDeviceInfo()
                if (r0 == 0) goto L4b2
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = r4.getLeaderDeviceInfo()
                r3.mergeLeaderDeviceInfo(r0)
            L4b2:
                boolean r0 = r4.hasIsClusterLeader()
                if (r0 == 0) goto L4bf
                boolean r0 = r4.getIsClusterLeader()
                r3.setIsClusterLeader(r0)
            L4bf:
                com.google.protobuf.M0 r4 = r4.getUnknownFields()
                r3.mergeUnknownFields(r4)
                r3.onChanged()
                return r3
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r2
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r10, com.google.protobuf.C4919x r11) throws java.io.IOException {
                r9 = this;
                r11.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L352
                int r1 = r10.F()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r2 = 32768(0x8000, float:4.5918E-41)
                r3 = 65536(0x10000, float:9.1835E-41)
                r4 = 131072(0x20000, float:1.83671E-40)
                r5 = 262144(0x40000, float:3.67342E-40)
                r6 = 524288(0x80000, float:7.34684E-40)
                r7 = 1048576(0x100000, float:1.469368E-39)
                r8 = 1
                switch(r1) {
                    case 0: goto L21;
                    case 10: goto L33c;
                    case 18: goto L32e;
                    case 26: goto L320;
                    case 34: goto L312;
                    case 42: goto L304;
                    case 50: goto L2f6;
                    case 56: goto L2e8;
                    case 64: goto L2da;
                    case 72: goto L2cc;
                    case 80: goto L2be;
                    case 88: goto L2b0;
                    case 98: goto L2a2;
                    case 104: goto L294;
                    case 112: goto L286;
                    case 120: goto L278;
                    case 130: goto L26b;
                    case 136: goto L25e;
                    case 154: goto L251;
                    case 162: goto L244;
                    case 168: goto L22a;
                    case 176: goto L21d;
                    case 184: goto L20e;
                    case 192: goto L1ff;
                    case 202: goto L1f0;
                    case 210: goto L1e1;
                    case 218: goto L1d2;
                    case 226: goto L1b7;
                    case 232: goto L1a8;
                    case 240: goto L199;
                    case 250: goto L18a;
                    case 258: goto L17b;
                    case 266: goto L16d;
                    case 274: goto L160;
                    case 282: goto L152;
                    case 290: goto L144;
                    case 296: goto L136;
                    case 304: goto L128;
                    case 314: goto L11a;
                    case 320: goto L10c;
                    case 330: goto Lfe;
                    case 338: goto Lf0;
                    case 346: goto Le2;
                    case 354: goto Lc7;
                    case 360: goto Lb9;
                    case 368: goto Lab;
                    case 376: goto L9d;
                    case 386: goto L82;
                    case 392: goto L76;
                    case 402: goto L6a;
                    case 408: goto L5e;
                    case 416: goto L46;
                    case 434: goto L35;
                    case 440: goto L29;
                    default: goto L1b;
                }     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
            L1b:
                boolean r1 = super.parseUnknownField(r10, r11, r1)     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                if (r1 != 0) goto L4
            L21:
                r0 = r8
                goto L4
            L23:
                r10 = move-exception
                goto L34e
            L26:
                r10 = move-exception
                goto L349
            L29:
                boolean r1 = r10.l()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.isClusterLeader_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | r7
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L35:
                com.google.protobuf.C0 r1 = r9.getLeaderDeviceInfoFieldBuilder()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r10.w(r1, r11)     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | r6
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L46:
                int r1 = r10.o()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding r2 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.forNumber(r1)     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                if (r2 != 0) goto L56
                r2 = 52
                r9.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L56:
                r9.preferredEncoding_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | r5
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L5e:
                int r1 = r10.G()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.configuredClusterSize_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | r4
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L6a:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.computerName_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | r3
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L76:
                boolean r1 = r10.l()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.supportsOutputContextSync_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | r2
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L82:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                com.google.protobuf.g0 r1 = r10.v(r1, r11)     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r2 = r9.allClusteredDevicesBuilder_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                if (r2 != 0) goto L98
                r9.ensureAllClusteredDevicesIsMutable()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r2 = r9.allClusteredDevices_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r2.add(r1)     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L98:
                r2.f(r1)     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L9d:
                int r1 = r10.G()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.lastKnownClusterType_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            Lab:
                boolean r1 = r10.l()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.groupContainsDiscoverableGroupLeader_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            Lb9:
                boolean r1 = r10.l()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.parentGroupContainsDiscoverableGroupLeader_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            Lc7:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                com.google.protobuf.g0 r1 = r10.v(r1, r11)     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r2 = r9.clusteredDevicesBuilder_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                if (r2 != 0) goto Ldd
                r9.ensureClusteredDevicesIsMutable()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r2 = r9.clusteredDevices_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r2.add(r1)     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            Ldd:
                r2.f(r1)     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            Le2:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.systemBooksApplication_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 512(0x200, float:7.17E-43)
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            Lf0:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.airPlayGroupID_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 256(0x100, float:3.59E-43)
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            Lfe:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.routingContextID_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 128(0x80, float:1.8E-43)
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L10c:
                boolean r1 = r10.l()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.supportsMultiplayer_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 64
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L11a:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.modelID_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 32
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L128:
                boolean r1 = r10.l()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.isClusterAware_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 16
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L136:
                int r1 = r10.G()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.clusterType_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 8
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L144:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.clusterLeaderID_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 4
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L152:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.clusterID_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 2
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L160:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.linkAgent_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField1_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | r8
                r9.bitField1_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L16d:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.ensureAirplayReceiversIsMutable()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                com.google.protobuf.Q r2 = r9.airplayReceivers_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r2.G(r1)     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L17b:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.senderDefaultGroupUID_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r2 = 1073741824(0x40000000, float:2.0)
                r1 = r1 | r2
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L18a:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.systemPodcastApplication_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r2 = 536870912(0x20000000, float:1.0842022E-19)
                r1 = r1 | r2
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L199:
                boolean r1 = r10.l()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.isAirplayActive_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r2 = 268435456(0x10000000, float:2.524355E-29)
                r1 = r1 | r2
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L1a8:
                boolean r1 = r10.l()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.isGroupLeader_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r2 = 134217728(0x8000000, float:3.85186E-34)
                r1 = r1 | r2
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L1b7:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                com.google.protobuf.g0 r1 = r10.v(r1, r11)     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r2 = r9.groupedDevicesBuilder_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                if (r2 != 0) goto L1cd
                r9.ensureGroupedDevicesIsMutable()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r2 = r9.groupedDevices_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r2.add(r1)     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L1cd:
                r2.f(r1)     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L1d2:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.groupName_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r2 = 33554432(0x2000000, float:9.403955E-38)
                r1 = r1 | r2
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L1e1:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.groupUID_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r2 = 16777216(0x1000000, float:2.3509887E-38)
                r1 = r1 | r2
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L1f0:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.tightSyncUID_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r2 = 8388608(0x800000, float:1.1754944E-38)
                r1 = r1 | r2
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L1ff:
                boolean r1 = r10.l()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.isProxyGroupPlayer_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r2 = 4194304(0x400000, float:5.877472E-39)
                r1 = r1 | r2
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L20e:
                boolean r1 = r10.l()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.tightlySyncedGroup_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r2 = 2097152(0x200000, float:2.938736E-39)
                r1 = r1 | r2
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L21d:
                int r1 = r10.G()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.logicalDeviceCount_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | r7
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L22a:
                int r1 = r10.o()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r2 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.forNumber(r1)     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                if (r2 != 0) goto L23b
                r2 = 21
                r9.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L23b:
                r9.deviceClass_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | r6
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L244:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.managedConfigDeviceID_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | r5
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L251:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.deviceUID_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | r4
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L25e:
                int r1 = r10.G()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.sharedQueueVersion_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | r3
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L26b:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.bluetoothAddress_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | r2
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L278:
                boolean r1 = r10.l()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.supportsExtendedMotion_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L286:
                boolean r1 = r10.l()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.supportsSharedQueue_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L294:
                boolean r1 = r10.l()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.supportsACL_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L2a2:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.systemMediaApplication_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L2b0:
                boolean r1 = r10.l()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.connected_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L2be:
                boolean r1 = r10.l()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.allowsPairing_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 512(0x200, float:7.17E-43)
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L2cc:
                boolean r1 = r10.l()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.supportsSystemPairing_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 256(0x100, float:3.59E-43)
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L2da:
                int r1 = r10.G()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.lastSupportedMessageType_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 128(0x80, float:1.8E-43)
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L2e8:
                long r1 = r10.H()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.protocolVersion_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 64
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L2f6:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.applicationBundleVersion_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 32
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L304:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.applicationBundleIdentifier_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 16
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L312:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.systemBuildVersion_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 8
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L320:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.localizedModelName_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 4
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L32e:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.name_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | 2
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L33c:
                com.google.protobuf.h$h r1 = r10.m()     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r9.uniqueIdentifier_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                int r1 = r9.bitField0_     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                r1 = r1 | r8
                r9.bitField0_ = r1     // Catch: java.lang.Throwable -> L23 com.google.protobuf.L -> L26
                goto L4
            L349:
                java.io.IOException r10 = r10.i()     // Catch: java.lang.Throwable -> L23
                throw r10     // Catch: java.lang.Throwable -> L23
            L34e:
                r9.onChanged()
                throw r10
            L352:
                r9.onChanged()
                return r9
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder mergeLeaderDeviceInfo(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r4) {
                r3 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r3.leaderDeviceInfoBuilder_
                r1 = 524288(0x80000, float:7.34684E-40)
                if (r0 != 0) goto L20
                int r0 = r3.bitField1_
                r0 = r0 & r1
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = r3.leaderDeviceInfo_
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                if (r0 == r2) goto L1d
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r3.getLeaderDeviceInfoBuilder()
                r0.mergeFrom(r4)
                goto L23
            L1d:
                r3.leaderDeviceInfo_ = r4
                goto L23
            L20:
                r0.g(r4)
            L23:
                int r4 = r3.bitField1_
                r4 = r4 | r1
                r3.bitField1_ = r4
                r3.onChanged()
                return r3
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder removeAllClusteredDevices(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.allClusteredDevicesBuilder_
                if (r0 != 0) goto L10
                r1.ensureAllClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.allClusteredDevices_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder removeClusteredDevices(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.clusteredDevicesBuilder_
                if (r0 != 0) goto L10
                r1.ensureClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.clusteredDevices_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder removeGroupedDevices(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.groupedDevicesBuilder_
                if (r0 != 0) goto L10
                r1.ensureGroupedDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.groupedDevices_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setAirPlayGroupID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.airPlayGroupID_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 256(0x100, float:3.59E-43)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setAirPlayGroupIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.airPlayGroupID_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 256(0x100, float:3.59E-43)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setAirplayReceivers(int r2, java.lang.String r3) {
                r1 = this;
                r3.getClass()
                r1.ensureAirplayReceiversIsMutable()
                com.google.protobuf.Q r0 = r1.airplayReceivers_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setAllClusteredDevices(int r2, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.allClusteredDevicesBuilder_
                if (r0 != 0) goto L14
                r1.ensureAllClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.allClusteredDevices_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setAllClusteredDevices(int r2, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.allClusteredDevicesBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureAllClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.allClusteredDevices_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setAllowsPairing(boolean r1) {
                r0 = this;
                r0.allowsPairing_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 512(0x200, float:7.17E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setApplicationBundleIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.applicationBundleIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setApplicationBundleIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.applicationBundleIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setApplicationBundleVersion(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.applicationBundleVersion_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setApplicationBundleVersionBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.applicationBundleVersion_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setBluetoothAddress(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.bluetoothAddress_ = r2
                int r2 = r1.bitField0_
                r0 = 32768(0x8000, float:4.5918E-41)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setClusterID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.clusterID_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 2
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setClusterIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.clusterID_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 2
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setClusterLeaderID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.clusterLeaderID_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 4
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setClusterLeaderIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.clusterLeaderID_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 4
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setClusterType(int r1) {
                r0 = this;
                r0.clusterType_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 8
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setClusteredDevices(int r2, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.clusteredDevicesBuilder_
                if (r0 != 0) goto L14
                r1.ensureClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.clusteredDevices_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setClusteredDevices(int r2, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.clusteredDevicesBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureClusteredDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.clusteredDevices_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setComputerName(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.computerName_ = r2
                int r2 = r1.bitField1_
                r0 = 65536(0x10000, float:9.1835E-41)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setComputerNameBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.computerName_ = r2
                int r2 = r1.bitField1_
                r0 = 65536(0x10000, float:9.1835E-41)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setConfiguredClusterSize(int r2) {
                r1 = this;
                r1.configuredClusterSize_ = r2
                int r2 = r1.bitField1_
                r0 = 131072(0x20000, float:1.83671E-40)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setConnected(boolean r1) {
                r0 = this;
                r0.connected_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setDeviceClass(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass r3) {
                r2 = this;
                r3.getClass()
                int r0 = r2.bitField0_
                r1 = 524288(0x80000, float:7.34684E-40)
                r0 = r0 | r1
                r2.bitField0_ = r0
                int r3 = r3.getNumber()
                r2.deviceClass_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setDeviceUID(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.deviceUID_ = r2
                int r2 = r1.bitField0_
                r0 = 131072(0x20000, float:1.83671E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setDeviceUIDBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.deviceUID_ = r2
                int r2 = r1.bitField0_
                r0 = 131072(0x20000, float:1.83671E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setGroupContainsDiscoverableGroupLeader(boolean r1) {
                r0 = this;
                r0.groupContainsDiscoverableGroupLeader_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setGroupName(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.groupName_ = r2
                int r2 = r1.bitField0_
                r0 = 33554432(0x2000000, float:9.403955E-38)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setGroupNameBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.groupName_ = r2
                int r2 = r1.bitField0_
                r0 = 33554432(0x2000000, float:9.403955E-38)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setGroupUID(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.groupUID_ = r2
                int r2 = r1.bitField0_
                r0 = 16777216(0x1000000, float:2.3509887E-38)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setGroupUIDBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.groupUID_ = r2
                int r2 = r1.bitField0_
                r0 = 16777216(0x1000000, float:2.3509887E-38)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setGroupedDevices(int r2, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.groupedDevicesBuilder_
                if (r0 != 0) goto L14
                r1.ensureGroupedDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.groupedDevices_
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setGroupedDevices(int r2, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.groupedDevicesBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureGroupedDevicesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r1.groupedDevices_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setIsAirplayActive(boolean r2) {
                r1 = this;
                r1.isAirplayActive_ = r2
                int r2 = r1.bitField0_
                r0 = 268435456(0x10000000, float:2.524355E-29)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setIsClusterAware(boolean r1) {
                r0 = this;
                r0.isClusterAware_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 16
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setIsClusterLeader(boolean r2) {
                r1 = this;
                r1.isClusterLeader_ = r2
                int r2 = r1.bitField1_
                r0 = 1048576(0x100000, float:1.469368E-39)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setIsGroupLeader(boolean r2) {
                r1 = this;
                r1.isGroupLeader_ = r2
                int r2 = r1.bitField0_
                r0 = 134217728(0x8000000, float:3.85186E-34)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setIsProxyGroupPlayer(boolean r2) {
                r1 = this;
                r1.isProxyGroupPlayer_ = r2
                int r2 = r1.bitField0_
                r0 = 4194304(0x400000, float:5.877472E-39)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setLastKnownClusterType(int r1) {
                r0 = this;
                r0.lastKnownClusterType_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setLastSupportedMessageType(int r1) {
                r0 = this;
                r0.lastSupportedMessageType_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setLeaderDeviceInfo(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.leaderDeviceInfoBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = r2.build()
                r1.leaderDeviceInfo_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField1_
                r0 = 524288(0x80000, float:7.34684E-40)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setLeaderDeviceInfo(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.leaderDeviceInfoBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.leaderDeviceInfo_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField1_
                r0 = 524288(0x80000, float:7.34684E-40)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setLinkAgent(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.linkAgent_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 1
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setLinkAgentBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.linkAgent_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 1
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setLocalizedModelName(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.localizedModelName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setLocalizedModelNameBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.localizedModelName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setLogicalDeviceCount(int r2) {
                r1 = this;
                r1.logicalDeviceCount_ = r2
                int r2 = r1.bitField0_
                r0 = 1048576(0x100000, float:1.469368E-39)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setManagedConfigDeviceID(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.managedConfigDeviceID_ = r2
                int r2 = r1.bitField0_
                r0 = 262144(0x40000, float:3.67342E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setManagedConfigDeviceIDBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.managedConfigDeviceID_ = r2
                int r2 = r1.bitField0_
                r0 = 262144(0x40000, float:3.67342E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setModelID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.modelID_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 32
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setModelIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.modelID_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 32
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setName(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.name_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setNameBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.name_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setParentGroupContainsDiscoverableGroupLeader(boolean r1) {
                r0 = this;
                r0.parentGroupContainsDiscoverableGroupLeader_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setPreferredEncoding(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding r3) {
                r2 = this;
                r3.getClass()
                int r0 = r2.bitField1_
                r1 = 262144(0x40000, float:3.67342E-40)
                r0 = r0 | r1
                r2.bitField1_ = r0
                int r3 = r3.getNumber()
                r2.preferredEncoding_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setProtocolVersion(long r1) {
                r0 = this;
                r0.protocolVersion_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setRoutingContextID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.routingContextID_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setRoutingContextIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.routingContextID_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSenderDefaultGroupUID(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.senderDefaultGroupUID_ = r2
                int r2 = r1.bitField0_
                r0 = 1073741824(0x40000000, float:2.0)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSenderDefaultGroupUIDBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.senderDefaultGroupUID_ = r2
                int r2 = r1.bitField0_
                r0 = 1073741824(0x40000000, float:2.0)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSharedQueueVersion(int r2) {
                r1 = this;
                r1.sharedQueueVersion_ = r2
                int r2 = r1.bitField0_
                r0 = 65536(0x10000, float:9.1835E-41)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSupportsACL(boolean r1) {
                r0 = this;
                r0.supportsACL_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSupportsExtendedMotion(boolean r1) {
                r0 = this;
                r0.supportsExtendedMotion_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSupportsMultiplayer(boolean r1) {
                r0 = this;
                r0.supportsMultiplayer_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 64
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSupportsOutputContextSync(boolean r2) {
                r1 = this;
                r1.supportsOutputContextSync_ = r2
                int r2 = r1.bitField1_
                r0 = 32768(0x8000, float:4.5918E-41)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSupportsSharedQueue(boolean r1) {
                r0 = this;
                r0.supportsSharedQueue_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSupportsSystemPairing(boolean r1) {
                r0 = this;
                r0.supportsSystemPairing_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 256(0x100, float:3.59E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSystemBooksApplication(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.systemBooksApplication_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 512(0x200, float:7.17E-43)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSystemBooksApplicationBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.systemBooksApplication_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 512(0x200, float:7.17E-43)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSystemBuildVersion(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.systemBuildVersion_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSystemBuildVersionBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.systemBuildVersion_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSystemMediaApplication(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.systemMediaApplication_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSystemMediaApplicationBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.systemMediaApplication_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSystemPodcastApplication(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.systemPodcastApplication_ = r2
                int r2 = r1.bitField0_
                r0 = 536870912(0x20000000, float:1.0842022E-19)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setSystemPodcastApplicationBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.systemPodcastApplication_ = r2
                int r2 = r1.bitField0_
                r0 = 536870912(0x20000000, float:1.0842022E-19)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setTightSyncUID(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.tightSyncUID_ = r2
                int r2 = r1.bitField0_
                r0 = 8388608(0x800000, float:1.1754944E-38)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setTightSyncUIDBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.tightSyncUID_ = r2
                int r2 = r1.bitField0_
                r0 = 8388608(0x800000, float:1.1754944E-38)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setTightlySyncedGroup(boolean r2) {
                r1 = this;
                r1.tightlySyncedGroup_ = r2
                int r2 = r1.bitField0_
                r0 = 2097152(0x200000, float:2.938736E-39)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setUniqueIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.uniqueIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setUniqueIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.uniqueIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum DeviceClass extends java.lang.Enum<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass Accessory = null;
        public static final int Accessory_VALUE = 7;
        public static final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass AppleTV = null;
        public static final int AppleTV_VALUE = 4;
        public static final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass Bridge = null;
        public static final int Bridge_VALUE = 8;
        public static final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass Invalid = null;
        public static final int Invalid_VALUE = -1;
        public static final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass Mac = null;
        public static final int Mac_VALUE = 9;
        private static final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass[] VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass Watch = null;
        public static final int Watch_VALUE = 6;
        public static final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass iFPGA = null;
        public static final int iFPGA_VALUE = 5;
        public static final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass iPad = null;
        public static final int iPad_VALUE = 3;
        public static final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass iPhone = null;
        public static final int iPhone_VALUE = 1;
        public static final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass iPod = null;
        public static final int iPod_VALUE = 2;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass[] $values() {
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Invalid
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.iPhone
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r2 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.iPod
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r3 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.iPad
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r4 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.AppleTV
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r5 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.iFPGA
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r6 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Watch
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r7 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Accessory
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r8 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Bridge
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r9 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Mac
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass[] r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass
                r1 = 0
                r2 = -1
                java.lang.String r3 = "Invalid"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Invalid = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass
                java.lang.String r1 = "iPhone"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.iPhone = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass
                java.lang.String r1 = "iPod"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.iPod = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass
                java.lang.String r1 = "iPad"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.iPad = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass
                java.lang.String r1 = "AppleTV"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.AppleTV = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass
                java.lang.String r1 = "iFPGA"
                r2 = 5
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.iFPGA = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass
                java.lang.String r1 = "Watch"
                r2 = 6
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Watch = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass
                java.lang.String r1 = "Accessory"
                r2 = 7
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Accessory = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass
                java.lang.String r1 = "Bridge"
                r2 = 8
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Bridge = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass
                java.lang.String r1 = "Mac"
                r2 = 9
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Mac = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass[] r0 = $values()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.$VALUES = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass$1 r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass[] r0 = values()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.VALUES = r0
                return
        }

        private DeviceClass(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass forNumber(int r0) {
                switch(r0) {
                    case -1: goto L20;
                    case 0: goto L3;
                    case 1: goto L1d;
                    case 2: goto L1a;
                    case 3: goto L17;
                    case 4: goto L14;
                    case 5: goto L11;
                    case 6: goto Le;
                    case 7: goto Lb;
                    case 8: goto L8;
                    case 9: goto L5;
                    default: goto L3;
                }
            L3:
                r0 = 0
                return r0
            L5:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Mac
                return r0
            L8:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Bridge
                return r0
            Lb:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Accessory
                return r0
            Le:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Watch
                return r0
            L11:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.iFPGA
                return r0
            L14:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.AppleTV
                return r0
            L17:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.iPad
                return r0
            L1a:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.iPod
                return r0
            L1d:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.iPhone
                return r0
            L20:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Invalid
                return r0
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass[] r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass[] values() {
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass[] r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass[] r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass[]) r0
                return r0
        }

        public final com.google.protobuf.C4908q.e getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                return r0
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
                r0 = this;
                int r0 = r0.value
                return r0
        }

        public final com.google.protobuf.C4908q.f getValueDescriptor() {
                r1 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                java.util.List r0 = r0.q()
                int r1 = r1.ordinal()
                java.lang.Object r1 = r0.get(r1)
                com.google.protobuf.q$f r1 = (com.google.protobuf.C4908q.f) r1
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum PreferredEncoding extends java.lang.Enum<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding Default = null;
        public static final int Default_VALUE = 0;
        public static final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding JSON = null;
        public static final int JSON_VALUE = 1;
        private static final com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding[] $values() {
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.Default
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.JSON
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding[] r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding
                java.lang.String r1 = "Default"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.Default = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding
                java.lang.String r1 = "JSON"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.JSON = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding[] r0 = $values()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.$VALUES = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding$1 r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding[] r0 = values()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.VALUES = r0
                return
        }

        private PreferredEncoding(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding forNumber(int r1) {
                if (r1 == 0) goto La
                r0 = 1
                if (r1 == r0) goto L7
                r1 = 0
                return r1
            L7:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.JSON
                return r1
            La:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.Default
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 1
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding[] r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding[] values() {
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding[] r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding[] r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding[]) r0
                return r0
        }

        public final com.google.protobuf.C4908q.e getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                return r0
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
                r0 = this;
                int r0 = r0.value
                return r0
        }

        public final com.google.protobuf.C4908q.f getValueDescriptor() {
                r1 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                java.util.List r0 = r0.q()
                int r1 = r1.ordinal()
                java.lang.Object r1 = r0.get(r1)
                com.google.protobuf.q$f r1 = (com.google.protobuf.C4908q.f) r1
                return r1
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER = r0
            return
    }

    private DeviceInfoMessageProtobuf() {
            r5 = this;
            r5.<init>()
            java.lang.String r0 = ""
            r5.uniqueIdentifier_ = r0
            r5.name_ = r0
            r5.localizedModelName_ = r0
            r5.systemBuildVersion_ = r0
            r5.applicationBundleIdentifier_ = r0
            r5.applicationBundleVersion_ = r0
            r1 = 0
            r5.protocolVersion_ = r1
            r1 = 0
            r5.lastSupportedMessageType_ = r1
            r5.supportsSystemPairing_ = r1
            r5.allowsPairing_ = r1
            r5.connected_ = r1
            r5.systemMediaApplication_ = r0
            r5.supportsACL_ = r1
            r5.supportsSharedQueue_ = r1
            r5.supportsExtendedMotion_ = r1
            com.google.protobuf.h$h r2 = com.google.protobuf.AbstractC4890h.f55854b
            r5.bluetoothAddress_ = r2
            r5.sharedQueueVersion_ = r1
            r5.deviceUID_ = r0
            r5.managedConfigDeviceID_ = r0
            r3 = -1
            r5.deviceClass_ = r3
            r5.logicalDeviceCount_ = r1
            r5.tightlySyncedGroup_ = r1
            r5.isProxyGroupPlayer_ = r1
            r5.tightSyncUID_ = r0
            r5.groupUID_ = r0
            r5.groupName_ = r0
            r5.isGroupLeader_ = r1
            r5.isAirplayActive_ = r1
            r5.systemPodcastApplication_ = r0
            r5.senderDefaultGroupUID_ = r0
            r5.linkAgent_ = r0
            r5.clusterID_ = r0
            r5.clusterLeaderID_ = r0
            r5.clusterType_ = r1
            r5.isClusterAware_ = r1
            r5.modelID_ = r0
            r5.supportsMultiplayer_ = r1
            r5.routingContextID_ = r0
            r5.airPlayGroupID_ = r0
            r5.systemBooksApplication_ = r0
            r5.parentGroupContainsDiscoverableGroupLeader_ = r1
            r5.groupContainsDiscoverableGroupLeader_ = r1
            r4 = 2
            r5.lastKnownClusterType_ = r4
            r5.supportsOutputContextSync_ = r1
            r5.computerName_ = r0
            r5.configuredClusterSize_ = r1
            r5.preferredEncoding_ = r1
            r5.isClusterLeader_ = r1
            r5.memoizedIsInitialized = r3
            r5.uniqueIdentifier_ = r0
            r5.name_ = r0
            r5.localizedModelName_ = r0
            r5.systemBuildVersion_ = r0
            r5.applicationBundleIdentifier_ = r0
            r5.applicationBundleVersion_ = r0
            r5.systemMediaApplication_ = r0
            r5.bluetoothAddress_ = r2
            r5.deviceUID_ = r0
            r5.managedConfigDeviceID_ = r0
            r5.deviceClass_ = r3
            r5.tightSyncUID_ = r0
            r5.groupUID_ = r0
            r5.groupName_ = r0
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            r5.groupedDevices_ = r2
            r5.systemPodcastApplication_ = r0
            r5.senderDefaultGroupUID_ = r0
            com.google.protobuf.P r3 = com.google.protobuf.P.f55801c
            r5.airplayReceivers_ = r3
            r5.linkAgent_ = r0
            r5.clusterID_ = r0
            r5.clusterLeaderID_ = r0
            r5.modelID_ = r0
            r5.routingContextID_ = r0
            r5.airPlayGroupID_ = r0
            r5.systemBooksApplication_ = r0
            r5.clusteredDevices_ = r2
            r5.lastKnownClusterType_ = r4
            r5.allClusteredDevices_ = r2
            r5.computerName_ = r0
            r5.preferredEncoding_ = r1
            return
    }

    public /* synthetic */ DeviceInfoMessageProtobuf(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private DeviceInfoMessageProtobuf(com.google.protobuf.I.b<?> r4) {
            r3 = this;
            r3.<init>(r4)
            java.lang.String r4 = ""
            r3.uniqueIdentifier_ = r4
            r3.name_ = r4
            r3.localizedModelName_ = r4
            r3.systemBuildVersion_ = r4
            r3.applicationBundleIdentifier_ = r4
            r3.applicationBundleVersion_ = r4
            r0 = 0
            r3.protocolVersion_ = r0
            r0 = 0
            r3.lastSupportedMessageType_ = r0
            r3.supportsSystemPairing_ = r0
            r3.allowsPairing_ = r0
            r3.connected_ = r0
            r3.systemMediaApplication_ = r4
            r3.supportsACL_ = r0
            r3.supportsSharedQueue_ = r0
            r3.supportsExtendedMotion_ = r0
            com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
            r3.bluetoothAddress_ = r1
            r3.sharedQueueVersion_ = r0
            r3.deviceUID_ = r4
            r3.managedConfigDeviceID_ = r4
            r1 = -1
            r3.deviceClass_ = r1
            r3.logicalDeviceCount_ = r0
            r3.tightlySyncedGroup_ = r0
            r3.isProxyGroupPlayer_ = r0
            r3.tightSyncUID_ = r4
            r3.groupUID_ = r4
            r3.groupName_ = r4
            r3.isGroupLeader_ = r0
            r3.isAirplayActive_ = r0
            r3.systemPodcastApplication_ = r4
            r3.senderDefaultGroupUID_ = r4
            r3.linkAgent_ = r4
            r3.clusterID_ = r4
            r3.clusterLeaderID_ = r4
            r3.clusterType_ = r0
            r3.isClusterAware_ = r0
            r3.modelID_ = r4
            r3.supportsMultiplayer_ = r0
            r3.routingContextID_ = r4
            r3.airPlayGroupID_ = r4
            r3.systemBooksApplication_ = r4
            r3.parentGroupContainsDiscoverableGroupLeader_ = r0
            r3.groupContainsDiscoverableGroupLeader_ = r0
            r2 = 2
            r3.lastKnownClusterType_ = r2
            r3.supportsOutputContextSync_ = r0
            r3.computerName_ = r4
            r3.configuredClusterSize_ = r0
            r3.preferredEncoding_ = r0
            r3.isClusterLeader_ = r0
            r3.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object A(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.tightSyncUID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void A0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.systemMediaApplication_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object B(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.uniqueIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ void B0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.systemPodcastApplication_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void C(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.airPlayGroupID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void C0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.tightSyncUID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void D(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, com.google.protobuf.Q r1) {
            r0.airplayReceivers_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void D0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, boolean r1) {
            r0.tightlySyncedGroup_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void E(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.util.List r1) {
            r0.allClusteredDevices_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void E0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.uniqueIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void F(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, boolean r1) {
            r0.allowsPairing_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void G(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.applicationBundleIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void H(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.applicationBundleVersion_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void I(int r0, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1) {
            r1.bitField0_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void J(int r0, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1) {
            r1.bitField1_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void K(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, com.google.protobuf.AbstractC4890h r1) {
            r0.bluetoothAddress_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void L(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.clusterID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void M(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.clusterLeaderID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void N(int r0, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1) {
            r1.clusterType_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void O(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.util.List r1) {
            r0.clusteredDevices_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void P(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.computerName_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void Q(int r0, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1) {
            r1.configuredClusterSize_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void R(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, boolean r1) {
            r0.connected_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void S(int r0, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1) {
            r1.deviceClass_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void T(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.deviceUID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void U(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, boolean r1) {
            r0.groupContainsDiscoverableGroupLeader_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void V(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.groupName_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void W(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.groupUID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void X(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.util.List r1) {
            r0.groupedDevices_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void Y(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, boolean r1) {
            r0.isAirplayActive_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void Z(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, boolean r1) {
            r0.isClusterAware_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object a(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.airPlayGroupID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void a0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, boolean r1) {
            r0.isClusterLeader_ = r1
            return
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* synthetic */ boolean access$100() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* synthetic */ boolean access$200() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* synthetic */ boolean access$300() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.Q b(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            com.google.protobuf.Q r0 = r0.airplayReceivers_
            return r0
    }

    public static /* bridge */ /* synthetic */ void b0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, boolean r1) {
            r0.isGroupLeader_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.util.List c(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.allClusteredDevices_
            return r0
    }

    public static /* bridge */ /* synthetic */ void c0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, boolean r1) {
            r0.isProxyGroupPlayer_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object d(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.applicationBundleIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ void d0(int r0, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1) {
            r1.lastKnownClusterType_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object e(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.applicationBundleVersion_
            return r0
    }

    public static /* bridge */ /* synthetic */ void e0(int r0, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1) {
            r1.lastSupportedMessageType_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ int f(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ void f0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1) {
            r0.leaderDeviceInfo_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ int g(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            int r0 = r0.bitField1_
            return r0
    }

    public static /* bridge */ /* synthetic */ void g0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.linkAgent_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRDeviceInfoMessageProto.internal_static_DeviceInfoMessageProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object h(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.clusterID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void h0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.localizedModelName_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object i(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.clusterLeaderID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void i0(int r0, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1) {
            r1.logicalDeviceCount_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ java.util.List j(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.clusteredDevices_
            return r0
    }

    public static /* bridge */ /* synthetic */ void j0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.managedConfigDeviceID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object k(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.computerName_
            return r0
    }

    public static /* bridge */ /* synthetic */ void k0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.modelID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object l(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.deviceUID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void l0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.name_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object m(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.groupName_
            return r0
    }

    public static /* bridge */ /* synthetic */ void m0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, boolean r1) {
            r0.parentGroupContainsDiscoverableGroupLeader_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object n(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.groupUID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void n0(int r0, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1) {
            r1.preferredEncoding_ = r0
            return
    }

    public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1) {
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static /* bridge */ /* synthetic */ java.util.List o(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.groupedDevices_
            return r0
    }

    public static /* bridge */ /* synthetic */ void o0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, long r1) {
            r0.protocolVersion_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object p(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.linkAgent_
            return r0
    }

    public static /* bridge */ /* synthetic */ void p0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.routingContextID_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object q(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.localizedModelName_
            return r0
    }

    public static /* bridge */ /* synthetic */ void q0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.senderDefaultGroupUID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object r(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.managedConfigDeviceID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void r0(int r0, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1) {
            r1.sharedQueueVersion_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object s(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.modelID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void s0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, boolean r1) {
            r0.supportsACL_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object t(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.name_
            return r0
    }

    public static /* bridge */ /* synthetic */ void t0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, boolean r1) {
            r0.supportsExtendedMotion_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object u(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.routingContextID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void u0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, boolean r1) {
            r0.supportsMultiplayer_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object v(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.senderDefaultGroupUID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void v0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, boolean r1) {
            r0.supportsOutputContextSync_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object w(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.systemBooksApplication_
            return r0
    }

    public static /* bridge */ /* synthetic */ void w0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, boolean r1) {
            r0.supportsSharedQueue_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object x(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.systemBuildVersion_
            return r0
    }

    public static /* bridge */ /* synthetic */ void x0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, boolean r1) {
            r0.supportsSystemPairing_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object y(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.systemMediaApplication_
            return r0
    }

    public static /* bridge */ /* synthetic */ void y0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.systemBooksApplication_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object z(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0) {
            java.lang.Object r0 = r0.systemPodcastApplication_
            return r0
    }

    public static /* bridge */ /* synthetic */ void z0(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0, java.lang.Object r1) {
            r0.systemBuildVersion_ = r1
            return
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf
            if (r1 != 0) goto Ld
            boolean r6 = super.equals(r7)
            return r6
        Ld:
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r7 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r7
            boolean r1 = r6.hasUniqueIdentifier()
            boolean r2 = r7.hasUniqueIdentifier()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r6.hasUniqueIdentifier()
            if (r1 == 0) goto L30
            java.lang.String r1 = r6.getUniqueIdentifier()
            java.lang.String r2 = r7.getUniqueIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            boolean r1 = r6.hasName()
            boolean r2 = r7.hasName()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r6.hasName()
            if (r1 == 0) goto L50
            java.lang.String r1 = r6.getName()
            java.lang.String r2 = r7.getName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L50
            return r3
        L50:
            boolean r1 = r6.hasLocalizedModelName()
            boolean r2 = r7.hasLocalizedModelName()
            if (r1 == r2) goto L5b
            return r3
        L5b:
            boolean r1 = r6.hasLocalizedModelName()
            if (r1 == 0) goto L70
            java.lang.String r1 = r6.getLocalizedModelName()
            java.lang.String r2 = r7.getLocalizedModelName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L70
            return r3
        L70:
            boolean r1 = r6.hasSystemBuildVersion()
            boolean r2 = r7.hasSystemBuildVersion()
            if (r1 == r2) goto L7b
            return r3
        L7b:
            boolean r1 = r6.hasSystemBuildVersion()
            if (r1 == 0) goto L90
            java.lang.String r1 = r6.getSystemBuildVersion()
            java.lang.String r2 = r7.getSystemBuildVersion()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L90
            return r3
        L90:
            boolean r1 = r6.hasApplicationBundleIdentifier()
            boolean r2 = r7.hasApplicationBundleIdentifier()
            if (r1 == r2) goto L9b
            return r3
        L9b:
            boolean r1 = r6.hasApplicationBundleIdentifier()
            if (r1 == 0) goto Lb0
            java.lang.String r1 = r6.getApplicationBundleIdentifier()
            java.lang.String r2 = r7.getApplicationBundleIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lb0
            return r3
        Lb0:
            boolean r1 = r6.hasApplicationBundleVersion()
            boolean r2 = r7.hasApplicationBundleVersion()
            if (r1 == r2) goto Lbb
            return r3
        Lbb:
            boolean r1 = r6.hasApplicationBundleVersion()
            if (r1 == 0) goto Ld0
            java.lang.String r1 = r6.getApplicationBundleVersion()
            java.lang.String r2 = r7.getApplicationBundleVersion()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Ld0
            return r3
        Ld0:
            boolean r1 = r6.hasProtocolVersion()
            boolean r2 = r7.hasProtocolVersion()
            if (r1 == r2) goto Ldb
            return r3
        Ldb:
            boolean r1 = r6.hasProtocolVersion()
            if (r1 == 0) goto Lee
            long r1 = r6.getProtocolVersion()
            long r4 = r7.getProtocolVersion()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto Lee
            return r3
        Lee:
            boolean r1 = r6.hasLastSupportedMessageType()
            boolean r2 = r7.hasLastSupportedMessageType()
            if (r1 == r2) goto Lf9
            return r3
        Lf9:
            boolean r1 = r6.hasLastSupportedMessageType()
            if (r1 == 0) goto L10a
            int r1 = r6.getLastSupportedMessageType()
            int r2 = r7.getLastSupportedMessageType()
            if (r1 == r2) goto L10a
            return r3
        L10a:
            boolean r1 = r6.hasSupportsSystemPairing()
            boolean r2 = r7.hasSupportsSystemPairing()
            if (r1 == r2) goto L115
            return r3
        L115:
            boolean r1 = r6.hasSupportsSystemPairing()
            if (r1 == 0) goto L126
            boolean r1 = r6.getSupportsSystemPairing()
            boolean r2 = r7.getSupportsSystemPairing()
            if (r1 == r2) goto L126
            return r3
        L126:
            boolean r1 = r6.hasAllowsPairing()
            boolean r2 = r7.hasAllowsPairing()
            if (r1 == r2) goto L131
            return r3
        L131:
            boolean r1 = r6.hasAllowsPairing()
            if (r1 == 0) goto L142
            boolean r1 = r6.getAllowsPairing()
            boolean r2 = r7.getAllowsPairing()
            if (r1 == r2) goto L142
            return r3
        L142:
            boolean r1 = r6.hasConnected()
            boolean r2 = r7.hasConnected()
            if (r1 == r2) goto L14d
            return r3
        L14d:
            boolean r1 = r6.hasConnected()
            if (r1 == 0) goto L15e
            boolean r1 = r6.getConnected()
            boolean r2 = r7.getConnected()
            if (r1 == r2) goto L15e
            return r3
        L15e:
            boolean r1 = r6.hasSystemMediaApplication()
            boolean r2 = r7.hasSystemMediaApplication()
            if (r1 == r2) goto L169
            return r3
        L169:
            boolean r1 = r6.hasSystemMediaApplication()
            if (r1 == 0) goto L17e
            java.lang.String r1 = r6.getSystemMediaApplication()
            java.lang.String r2 = r7.getSystemMediaApplication()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L17e
            return r3
        L17e:
            boolean r1 = r6.hasSupportsACL()
            boolean r2 = r7.hasSupportsACL()
            if (r1 == r2) goto L189
            return r3
        L189:
            boolean r1 = r6.hasSupportsACL()
            if (r1 == 0) goto L19a
            boolean r1 = r6.getSupportsACL()
            boolean r2 = r7.getSupportsACL()
            if (r1 == r2) goto L19a
            return r3
        L19a:
            boolean r1 = r6.hasSupportsSharedQueue()
            boolean r2 = r7.hasSupportsSharedQueue()
            if (r1 == r2) goto L1a5
            return r3
        L1a5:
            boolean r1 = r6.hasSupportsSharedQueue()
            if (r1 == 0) goto L1b6
            boolean r1 = r6.getSupportsSharedQueue()
            boolean r2 = r7.getSupportsSharedQueue()
            if (r1 == r2) goto L1b6
            return r3
        L1b6:
            boolean r1 = r6.hasSupportsExtendedMotion()
            boolean r2 = r7.hasSupportsExtendedMotion()
            if (r1 == r2) goto L1c1
            return r3
        L1c1:
            boolean r1 = r6.hasSupportsExtendedMotion()
            if (r1 == 0) goto L1d2
            boolean r1 = r6.getSupportsExtendedMotion()
            boolean r2 = r7.getSupportsExtendedMotion()
            if (r1 == r2) goto L1d2
            return r3
        L1d2:
            boolean r1 = r6.hasBluetoothAddress()
            boolean r2 = r7.hasBluetoothAddress()
            if (r1 == r2) goto L1dd
            return r3
        L1dd:
            boolean r1 = r6.hasBluetoothAddress()
            if (r1 == 0) goto L1f2
            com.google.protobuf.h r1 = r6.getBluetoothAddress()
            com.google.protobuf.h r2 = r7.getBluetoothAddress()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1f2
            return r3
        L1f2:
            boolean r1 = r6.hasSharedQueueVersion()
            boolean r2 = r7.hasSharedQueueVersion()
            if (r1 == r2) goto L1fd
            return r3
        L1fd:
            boolean r1 = r6.hasSharedQueueVersion()
            if (r1 == 0) goto L20e
            int r1 = r6.getSharedQueueVersion()
            int r2 = r7.getSharedQueueVersion()
            if (r1 == r2) goto L20e
            return r3
        L20e:
            boolean r1 = r6.hasDeviceUID()
            boolean r2 = r7.hasDeviceUID()
            if (r1 == r2) goto L219
            return r3
        L219:
            boolean r1 = r6.hasDeviceUID()
            if (r1 == 0) goto L22e
            java.lang.String r1 = r6.getDeviceUID()
            java.lang.String r2 = r7.getDeviceUID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L22e
            return r3
        L22e:
            boolean r1 = r6.hasManagedConfigDeviceID()
            boolean r2 = r7.hasManagedConfigDeviceID()
            if (r1 == r2) goto L239
            return r3
        L239:
            boolean r1 = r6.hasManagedConfigDeviceID()
            if (r1 == 0) goto L24e
            java.lang.String r1 = r6.getManagedConfigDeviceID()
            java.lang.String r2 = r7.getManagedConfigDeviceID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L24e
            return r3
        L24e:
            boolean r1 = r6.hasDeviceClass()
            boolean r2 = r7.hasDeviceClass()
            if (r1 == r2) goto L259
            return r3
        L259:
            boolean r1 = r6.hasDeviceClass()
            if (r1 == 0) goto L266
            int r1 = r6.deviceClass_
            int r2 = r7.deviceClass_
            if (r1 == r2) goto L266
            return r3
        L266:
            boolean r1 = r6.hasLogicalDeviceCount()
            boolean r2 = r7.hasLogicalDeviceCount()
            if (r1 == r2) goto L271
            return r3
        L271:
            boolean r1 = r6.hasLogicalDeviceCount()
            if (r1 == 0) goto L282
            int r1 = r6.getLogicalDeviceCount()
            int r2 = r7.getLogicalDeviceCount()
            if (r1 == r2) goto L282
            return r3
        L282:
            boolean r1 = r6.hasTightlySyncedGroup()
            boolean r2 = r7.hasTightlySyncedGroup()
            if (r1 == r2) goto L28d
            return r3
        L28d:
            boolean r1 = r6.hasTightlySyncedGroup()
            if (r1 == 0) goto L29e
            boolean r1 = r6.getTightlySyncedGroup()
            boolean r2 = r7.getTightlySyncedGroup()
            if (r1 == r2) goto L29e
            return r3
        L29e:
            boolean r1 = r6.hasIsProxyGroupPlayer()
            boolean r2 = r7.hasIsProxyGroupPlayer()
            if (r1 == r2) goto L2a9
            return r3
        L2a9:
            boolean r1 = r6.hasIsProxyGroupPlayer()
            if (r1 == 0) goto L2ba
            boolean r1 = r6.getIsProxyGroupPlayer()
            boolean r2 = r7.getIsProxyGroupPlayer()
            if (r1 == r2) goto L2ba
            return r3
        L2ba:
            boolean r1 = r6.hasTightSyncUID()
            boolean r2 = r7.hasTightSyncUID()
            if (r1 == r2) goto L2c5
            return r3
        L2c5:
            boolean r1 = r6.hasTightSyncUID()
            if (r1 == 0) goto L2da
            java.lang.String r1 = r6.getTightSyncUID()
            java.lang.String r2 = r7.getTightSyncUID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L2da
            return r3
        L2da:
            boolean r1 = r6.hasGroupUID()
            boolean r2 = r7.hasGroupUID()
            if (r1 == r2) goto L2e5
            return r3
        L2e5:
            boolean r1 = r6.hasGroupUID()
            if (r1 == 0) goto L2fa
            java.lang.String r1 = r6.getGroupUID()
            java.lang.String r2 = r7.getGroupUID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L2fa
            return r3
        L2fa:
            boolean r1 = r6.hasGroupName()
            boolean r2 = r7.hasGroupName()
            if (r1 == r2) goto L305
            return r3
        L305:
            boolean r1 = r6.hasGroupName()
            if (r1 == 0) goto L31a
            java.lang.String r1 = r6.getGroupName()
            java.lang.String r2 = r7.getGroupName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L31a
            return r3
        L31a:
            java.util.List r1 = r6.getGroupedDevicesList()
            java.util.List r2 = r7.getGroupedDevicesList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L329
            return r3
        L329:
            boolean r1 = r6.hasIsGroupLeader()
            boolean r2 = r7.hasIsGroupLeader()
            if (r1 == r2) goto L334
            return r3
        L334:
            boolean r1 = r6.hasIsGroupLeader()
            if (r1 == 0) goto L345
            boolean r1 = r6.getIsGroupLeader()
            boolean r2 = r7.getIsGroupLeader()
            if (r1 == r2) goto L345
            return r3
        L345:
            boolean r1 = r6.hasIsAirplayActive()
            boolean r2 = r7.hasIsAirplayActive()
            if (r1 == r2) goto L350
            return r3
        L350:
            boolean r1 = r6.hasIsAirplayActive()
            if (r1 == 0) goto L361
            boolean r1 = r6.getIsAirplayActive()
            boolean r2 = r7.getIsAirplayActive()
            if (r1 == r2) goto L361
            return r3
        L361:
            boolean r1 = r6.hasSystemPodcastApplication()
            boolean r2 = r7.hasSystemPodcastApplication()
            if (r1 == r2) goto L36c
            return r3
        L36c:
            boolean r1 = r6.hasSystemPodcastApplication()
            if (r1 == 0) goto L381
            java.lang.String r1 = r6.getSystemPodcastApplication()
            java.lang.String r2 = r7.getSystemPodcastApplication()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L381
            return r3
        L381:
            boolean r1 = r6.hasSenderDefaultGroupUID()
            boolean r2 = r7.hasSenderDefaultGroupUID()
            if (r1 == r2) goto L38c
            return r3
        L38c:
            boolean r1 = r6.hasSenderDefaultGroupUID()
            if (r1 == 0) goto L3a1
            java.lang.String r1 = r6.getSenderDefaultGroupUID()
            java.lang.String r2 = r7.getSenderDefaultGroupUID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L3a1
            return r3
        L3a1:
            com.google.protobuf.w0 r1 = r6.getAirplayReceiversList()
            com.google.protobuf.w0 r2 = r7.getAirplayReceiversList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L3b0
            return r3
        L3b0:
            boolean r1 = r6.hasLinkAgent()
            boolean r2 = r7.hasLinkAgent()
            if (r1 == r2) goto L3bb
            return r3
        L3bb:
            boolean r1 = r6.hasLinkAgent()
            if (r1 == 0) goto L3d0
            java.lang.String r1 = r6.getLinkAgent()
            java.lang.String r2 = r7.getLinkAgent()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L3d0
            return r3
        L3d0:
            boolean r1 = r6.hasClusterID()
            boolean r2 = r7.hasClusterID()
            if (r1 == r2) goto L3db
            return r3
        L3db:
            boolean r1 = r6.hasClusterID()
            if (r1 == 0) goto L3f0
            java.lang.String r1 = r6.getClusterID()
            java.lang.String r2 = r7.getClusterID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L3f0
            return r3
        L3f0:
            boolean r1 = r6.hasClusterLeaderID()
            boolean r2 = r7.hasClusterLeaderID()
            if (r1 == r2) goto L3fb
            return r3
        L3fb:
            boolean r1 = r6.hasClusterLeaderID()
            if (r1 == 0) goto L410
            java.lang.String r1 = r6.getClusterLeaderID()
            java.lang.String r2 = r7.getClusterLeaderID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L410
            return r3
        L410:
            boolean r1 = r6.hasClusterType()
            boolean r2 = r7.hasClusterType()
            if (r1 == r2) goto L41b
            return r3
        L41b:
            boolean r1 = r6.hasClusterType()
            if (r1 == 0) goto L42c
            int r1 = r6.getClusterType()
            int r2 = r7.getClusterType()
            if (r1 == r2) goto L42c
            return r3
        L42c:
            boolean r1 = r6.hasIsClusterAware()
            boolean r2 = r7.hasIsClusterAware()
            if (r1 == r2) goto L437
            return r3
        L437:
            boolean r1 = r6.hasIsClusterAware()
            if (r1 == 0) goto L448
            boolean r1 = r6.getIsClusterAware()
            boolean r2 = r7.getIsClusterAware()
            if (r1 == r2) goto L448
            return r3
        L448:
            boolean r1 = r6.hasModelID()
            boolean r2 = r7.hasModelID()
            if (r1 == r2) goto L453
            return r3
        L453:
            boolean r1 = r6.hasModelID()
            if (r1 == 0) goto L468
            java.lang.String r1 = r6.getModelID()
            java.lang.String r2 = r7.getModelID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L468
            return r3
        L468:
            boolean r1 = r6.hasSupportsMultiplayer()
            boolean r2 = r7.hasSupportsMultiplayer()
            if (r1 == r2) goto L473
            return r3
        L473:
            boolean r1 = r6.hasSupportsMultiplayer()
            if (r1 == 0) goto L484
            boolean r1 = r6.getSupportsMultiplayer()
            boolean r2 = r7.getSupportsMultiplayer()
            if (r1 == r2) goto L484
            return r3
        L484:
            boolean r1 = r6.hasRoutingContextID()
            boolean r2 = r7.hasRoutingContextID()
            if (r1 == r2) goto L48f
            return r3
        L48f:
            boolean r1 = r6.hasRoutingContextID()
            if (r1 == 0) goto L4a4
            java.lang.String r1 = r6.getRoutingContextID()
            java.lang.String r2 = r7.getRoutingContextID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L4a4
            return r3
        L4a4:
            boolean r1 = r6.hasAirPlayGroupID()
            boolean r2 = r7.hasAirPlayGroupID()
            if (r1 == r2) goto L4af
            return r3
        L4af:
            boolean r1 = r6.hasAirPlayGroupID()
            if (r1 == 0) goto L4c4
            java.lang.String r1 = r6.getAirPlayGroupID()
            java.lang.String r2 = r7.getAirPlayGroupID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L4c4
            return r3
        L4c4:
            boolean r1 = r6.hasSystemBooksApplication()
            boolean r2 = r7.hasSystemBooksApplication()
            if (r1 == r2) goto L4cf
            return r3
        L4cf:
            boolean r1 = r6.hasSystemBooksApplication()
            if (r1 == 0) goto L4e4
            java.lang.String r1 = r6.getSystemBooksApplication()
            java.lang.String r2 = r7.getSystemBooksApplication()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L4e4
            return r3
        L4e4:
            java.util.List r1 = r6.getClusteredDevicesList()
            java.util.List r2 = r7.getClusteredDevicesList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L4f3
            return r3
        L4f3:
            boolean r1 = r6.hasParentGroupContainsDiscoverableGroupLeader()
            boolean r2 = r7.hasParentGroupContainsDiscoverableGroupLeader()
            if (r1 == r2) goto L4fe
            return r3
        L4fe:
            boolean r1 = r6.hasParentGroupContainsDiscoverableGroupLeader()
            if (r1 == 0) goto L50f
            boolean r1 = r6.getParentGroupContainsDiscoverableGroupLeader()
            boolean r2 = r7.getParentGroupContainsDiscoverableGroupLeader()
            if (r1 == r2) goto L50f
            return r3
        L50f:
            boolean r1 = r6.hasGroupContainsDiscoverableGroupLeader()
            boolean r2 = r7.hasGroupContainsDiscoverableGroupLeader()
            if (r1 == r2) goto L51a
            return r3
        L51a:
            boolean r1 = r6.hasGroupContainsDiscoverableGroupLeader()
            if (r1 == 0) goto L52b
            boolean r1 = r6.getGroupContainsDiscoverableGroupLeader()
            boolean r2 = r7.getGroupContainsDiscoverableGroupLeader()
            if (r1 == r2) goto L52b
            return r3
        L52b:
            boolean r1 = r6.hasLastKnownClusterType()
            boolean r2 = r7.hasLastKnownClusterType()
            if (r1 == r2) goto L536
            return r3
        L536:
            boolean r1 = r6.hasLastKnownClusterType()
            if (r1 == 0) goto L547
            int r1 = r6.getLastKnownClusterType()
            int r2 = r7.getLastKnownClusterType()
            if (r1 == r2) goto L547
            return r3
        L547:
            java.util.List r1 = r6.getAllClusteredDevicesList()
            java.util.List r2 = r7.getAllClusteredDevicesList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L556
            return r3
        L556:
            boolean r1 = r6.hasSupportsOutputContextSync()
            boolean r2 = r7.hasSupportsOutputContextSync()
            if (r1 == r2) goto L561
            return r3
        L561:
            boolean r1 = r6.hasSupportsOutputContextSync()
            if (r1 == 0) goto L572
            boolean r1 = r6.getSupportsOutputContextSync()
            boolean r2 = r7.getSupportsOutputContextSync()
            if (r1 == r2) goto L572
            return r3
        L572:
            boolean r1 = r6.hasComputerName()
            boolean r2 = r7.hasComputerName()
            if (r1 == r2) goto L57d
            return r3
        L57d:
            boolean r1 = r6.hasComputerName()
            if (r1 == 0) goto L592
            java.lang.String r1 = r6.getComputerName()
            java.lang.String r2 = r7.getComputerName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L592
            return r3
        L592:
            boolean r1 = r6.hasConfiguredClusterSize()
            boolean r2 = r7.hasConfiguredClusterSize()
            if (r1 == r2) goto L59d
            return r3
        L59d:
            boolean r1 = r6.hasConfiguredClusterSize()
            if (r1 == 0) goto L5ae
            int r1 = r6.getConfiguredClusterSize()
            int r2 = r7.getConfiguredClusterSize()
            if (r1 == r2) goto L5ae
            return r3
        L5ae:
            boolean r1 = r6.hasPreferredEncoding()
            boolean r2 = r7.hasPreferredEncoding()
            if (r1 == r2) goto L5b9
            return r3
        L5b9:
            boolean r1 = r6.hasPreferredEncoding()
            if (r1 == 0) goto L5c6
            int r1 = r6.preferredEncoding_
            int r2 = r7.preferredEncoding_
            if (r1 == r2) goto L5c6
            return r3
        L5c6:
            boolean r1 = r6.hasLeaderDeviceInfo()
            boolean r2 = r7.hasLeaderDeviceInfo()
            if (r1 == r2) goto L5d1
            return r3
        L5d1:
            boolean r1 = r6.hasLeaderDeviceInfo()
            if (r1 == 0) goto L5e6
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = r6.getLeaderDeviceInfo()
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = r7.getLeaderDeviceInfo()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L5e6
            return r3
        L5e6:
            boolean r1 = r6.hasIsClusterLeader()
            boolean r2 = r7.hasIsClusterLeader()
            if (r1 == r2) goto L5f1
            return r3
        L5f1:
            boolean r1 = r6.hasIsClusterLeader()
            if (r1 == 0) goto L602
            boolean r1 = r6.getIsClusterLeader()
            boolean r2 = r7.getIsClusterLeader()
            if (r1 == r2) goto L602
            return r3
        L602:
            com.google.protobuf.M0 r6 = r6.getUnknownFields()
            com.google.protobuf.M0 r7 = r7.getUnknownFields()
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L611
            return r3
        L611:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getAirPlayGroupID() {
            r2 = this;
            java.lang.Object r0 = r2.airPlayGroupID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.airPlayGroupID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getAirPlayGroupIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.airPlayGroupID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.airPlayGroupID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getAirplayReceivers(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.airplayReceivers_
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getAirplayReceiversBytes(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.airplayReceivers_
            com.google.protobuf.h r0 = r0.t(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getAirplayReceiversCount() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.airplayReceivers_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.w0 getAirplayReceiversList() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.airplayReceivers_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ java.util.List getAirplayReceiversList() {
            r0 = this;
            com.google.protobuf.w0 r0 = r0.getAirplayReceiversList()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getAllClusteredDevices(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.allClusteredDevices_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getAllClusteredDevicesCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.allClusteredDevices_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> getAllClusteredDevicesList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.allClusteredDevices_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder getAllClusteredDevicesOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.allClusteredDevices_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> getAllClusteredDevicesOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.allClusteredDevices_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getAllowsPairing() {
            r0 = this;
            boolean r0 = r0.allowsPairing_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getApplicationBundleIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.applicationBundleIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.applicationBundleIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getApplicationBundleIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.applicationBundleIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.applicationBundleIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getApplicationBundleVersion() {
            r2 = this;
            java.lang.Object r0 = r2.applicationBundleVersion_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.applicationBundleVersion_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getApplicationBundleVersionBytes() {
            r2 = this;
            java.lang.Object r0 = r2.applicationBundleVersion_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.applicationBundleVersion_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getBluetoothAddress() {
            r0 = this;
            com.google.protobuf.h r0 = r0.bluetoothAddress_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getClusterID() {
            r2 = this;
            java.lang.Object r0 = r2.clusterID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.clusterID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getClusterIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.clusterID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.clusterID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getClusterLeaderID() {
            r2 = this;
            java.lang.Object r0 = r2.clusterLeaderID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.clusterLeaderID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getClusterLeaderIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.clusterLeaderID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.clusterLeaderID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getClusterType() {
            r0 = this;
            int r0 = r0.clusterType_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getClusteredDevices(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.clusteredDevices_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getClusteredDevicesCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.clusteredDevices_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> getClusteredDevicesList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.clusteredDevices_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder getClusteredDevicesOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.clusteredDevices_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> getClusteredDevicesOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.clusteredDevices_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getComputerName() {
            r2 = this;
            java.lang.Object r0 = r2.computerName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.computerName_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getComputerNameBytes() {
            r2 = this;
            java.lang.Object r0 = r2.computerName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.computerName_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getConfiguredClusterSize() {
            r0 = this;
            int r0 = r0.configuredClusterSize_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getConnected() {
            r0 = this;
            boolean r0 = r0.connected_
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass getDeviceClass() {
            r0 = this;
            int r0 = r0.deviceClass_
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$DeviceClass r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass.Invalid
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getDeviceUID() {
            r2 = this;
            java.lang.Object r0 = r2.deviceUID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.deviceUID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getDeviceUIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.deviceUID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.deviceUID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getGroupContainsDiscoverableGroupLeader() {
            r0 = this;
            boolean r0 = r0.groupContainsDiscoverableGroupLeader_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getGroupName() {
            r2 = this;
            java.lang.Object r0 = r2.groupName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.groupName_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getGroupNameBytes() {
            r2 = this;
            java.lang.Object r0 = r2.groupName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.groupName_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getGroupUID() {
            r2 = this;
            java.lang.Object r0 = r2.groupUID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.groupUID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getGroupUIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.groupUID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.groupUID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getGroupedDevices(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.groupedDevices_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getGroupedDevicesCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.groupedDevices_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> getGroupedDevicesList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.groupedDevices_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder getGroupedDevicesOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.groupedDevices_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> getGroupedDevicesOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r0.groupedDevices_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getIsAirplayActive() {
            r0 = this;
            boolean r0 = r0.isAirplayActive_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getIsClusterAware() {
            r0 = this;
            boolean r0 = r0.isClusterAware_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getIsClusterLeader() {
            r0 = this;
            boolean r0 = r0.isClusterLeader_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getIsGroupLeader() {
            r0 = this;
            boolean r0 = r0.isGroupLeader_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getIsProxyGroupPlayer() {
            r0 = this;
            boolean r0 = r0.isProxyGroupPlayer_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getLastKnownClusterType() {
            r0 = this;
            int r0 = r0.lastKnownClusterType_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getLastSupportedMessageType() {
            r0 = this;
            int r0 = r0.lastSupportedMessageType_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getLeaderDeviceInfo() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = r0.leaderDeviceInfo_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder getLeaderDeviceInfoOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = r0.leaderDeviceInfo_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getLinkAgent() {
            r2 = this;
            java.lang.Object r0 = r2.linkAgent_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.linkAgent_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getLinkAgentBytes() {
            r2 = this;
            java.lang.Object r0 = r2.linkAgent_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.linkAgent_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getLocalizedModelName() {
            r2 = this;
            java.lang.Object r0 = r2.localizedModelName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.localizedModelName_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getLocalizedModelNameBytes() {
            r2 = this;
            java.lang.Object r0 = r2.localizedModelName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.localizedModelName_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getLogicalDeviceCount() {
            r0 = this;
            int r0 = r0.logicalDeviceCount_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getManagedConfigDeviceID() {
            r2 = this;
            java.lang.Object r0 = r2.managedConfigDeviceID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.managedConfigDeviceID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getManagedConfigDeviceIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.managedConfigDeviceID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.managedConfigDeviceID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getModelID() {
            r2 = this;
            java.lang.Object r0 = r2.modelID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.modelID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getModelIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.modelID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.modelID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getName() {
            r2 = this;
            java.lang.Object r0 = r2.name_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.name_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getNameBytes() {
            r2 = this;
            java.lang.Object r0 = r2.name_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.name_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getParentGroupContainsDiscoverableGroupLeader() {
            r0 = this;
            boolean r0 = r0.parentGroupContainsDiscoverableGroupLeader_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding getPreferredEncoding() {
            r0 = this;
            int r0 = r0.preferredEncoding_
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.Default
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public long getProtocolVersion() {
            r2 = this;
            long r0 = r2.protocolVersion_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getRoutingContextID() {
            r2 = this;
            java.lang.Object r0 = r2.routingContextID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.routingContextID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getRoutingContextIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.routingContextID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.routingContextID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getSenderDefaultGroupUID() {
            r2 = this;
            java.lang.Object r0 = r2.senderDefaultGroupUID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.senderDefaultGroupUID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getSenderDefaultGroupUIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.senderDefaultGroupUID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.senderDefaultGroupUID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r13 = this;
            int r0 = r13.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r13.bitField0_
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 == 0) goto L14
            java.lang.Object r0 = r13.uniqueIdentifier_
            int r0 = com.google.protobuf.I.computeStringSize(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            int r3 = r13.bitField0_
            r4 = 2
            r3 = r3 & r4
            if (r3 == 0) goto L22
            java.lang.Object r3 = r13.name_
            int r3 = com.google.protobuf.I.computeStringSize(r4, r3)
            int r0 = r0 + r3
        L22:
            int r3 = r13.bitField0_
            r5 = 4
            r3 = r3 & r5
            if (r3 == 0) goto L30
            r3 = 3
            java.lang.Object r6 = r13.localizedModelName_
            int r3 = com.google.protobuf.I.computeStringSize(r3, r6)
            int r0 = r0 + r3
        L30:
            int r3 = r13.bitField0_
            r6 = 8
            r3 = r3 & r6
            if (r3 == 0) goto L3e
            java.lang.Object r3 = r13.systemBuildVersion_
            int r3 = com.google.protobuf.I.computeStringSize(r5, r3)
            int r0 = r0 + r3
        L3e:
            int r3 = r13.bitField0_
            r7 = 16
            r3 = r3 & r7
            if (r3 == 0) goto L4d
            r3 = 5
            java.lang.Object r8 = r13.applicationBundleIdentifier_
            int r3 = com.google.protobuf.I.computeStringSize(r3, r8)
            int r0 = r0 + r3
        L4d:
            int r3 = r13.bitField0_
            r8 = 32
            r3 = r3 & r8
            if (r3 == 0) goto L5c
            r3 = 6
            java.lang.Object r9 = r13.applicationBundleVersion_
            int r3 = com.google.protobuf.I.computeStringSize(r3, r9)
            int r0 = r0 + r3
        L5c:
            int r3 = r13.bitField0_
            r3 = r3 & 64
            if (r3 == 0) goto L6a
            r3 = 7
            long r9 = r13.protocolVersion_
            int r3 = com.google.protobuf.AbstractC4896k.t(r3, r9)
            int r0 = r0 + r3
        L6a:
            int r3 = r13.bitField0_
            r3 = r3 & 128(0x80, float:1.8E-43)
            if (r3 == 0) goto L77
            int r3 = r13.lastSupportedMessageType_
            int r3 = com.google.protobuf.AbstractC4896k.r(r6, r3)
            int r0 = r0 + r3
        L77:
            int r3 = r13.bitField0_
            r3 = r3 & 256(0x100, float:3.59E-43)
            if (r3 == 0) goto L84
            r3 = 9
            int r3 = com.google.protobuf.AbstractC4896k.b(r3)
            int r0 = r0 + r3
        L84:
            int r3 = r13.bitField0_
            r3 = r3 & 512(0x200, float:7.17E-43)
            if (r3 == 0) goto L91
            r3 = 10
            int r3 = com.google.protobuf.AbstractC4896k.b(r3)
            int r0 = r0 + r3
        L91:
            int r3 = r13.bitField0_
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L9e
            r3 = 11
            int r3 = com.google.protobuf.AbstractC4896k.b(r3)
            int r0 = r0 + r3
        L9e:
            int r3 = r13.bitField0_
            r3 = r3 & 2048(0x800, float:2.87E-42)
            if (r3 == 0) goto Lad
            r3 = 12
            java.lang.Object r9 = r13.systemMediaApplication_
            int r3 = com.google.protobuf.I.computeStringSize(r3, r9)
            int r0 = r0 + r3
        Lad:
            int r3 = r13.bitField0_
            r3 = r3 & 4096(0x1000, float:5.74E-42)
            if (r3 == 0) goto Lba
            r3 = 13
            int r3 = com.google.protobuf.AbstractC4896k.b(r3)
            int r0 = r0 + r3
        Lba:
            int r3 = r13.bitField0_
            r3 = r3 & 8192(0x2000, float:1.148E-41)
            if (r3 == 0) goto Lc7
            r3 = 14
            int r3 = com.google.protobuf.AbstractC4896k.b(r3)
            int r0 = r0 + r3
        Lc7:
            int r3 = r13.bitField0_
            r3 = r3 & 16384(0x4000, float:2.2959E-41)
            if (r3 == 0) goto Ld4
            r3 = 15
            int r3 = com.google.protobuf.AbstractC4896k.b(r3)
            int r0 = r0 + r3
        Ld4:
            int r3 = r13.bitField0_
            r9 = 32768(0x8000, float:4.5918E-41)
            r3 = r3 & r9
            if (r3 == 0) goto Le3
            com.google.protobuf.h r3 = r13.bluetoothAddress_
            int r3 = com.google.protobuf.AbstractC4896k.c(r7, r3)
            int r0 = r0 + r3
        Le3:
            int r3 = r13.bitField0_
            r10 = 65536(0x10000, float:9.1835E-41)
            r3 = r3 & r10
            if (r3 == 0) goto Lf3
            r3 = 17
            int r11 = r13.sharedQueueVersion_
            int r3 = com.google.protobuf.AbstractC4896k.r(r3, r11)
            int r0 = r0 + r3
        Lf3:
            int r3 = r13.bitField0_
            r11 = 131072(0x20000, float:1.83671E-40)
            r3 = r3 & r11
            if (r3 == 0) goto L103
            r3 = 19
            java.lang.Object r11 = r13.deviceUID_
            int r3 = com.google.protobuf.I.computeStringSize(r3, r11)
            int r0 = r0 + r3
        L103:
            int r3 = r13.bitField0_
            r11 = 262144(0x40000, float:3.67342E-40)
            r3 = r3 & r11
            if (r3 == 0) goto L113
            r3 = 20
            java.lang.Object r11 = r13.managedConfigDeviceID_
            int r3 = com.google.protobuf.I.computeStringSize(r3, r11)
            int r0 = r0 + r3
        L113:
            int r3 = r13.bitField0_
            r11 = 524288(0x80000, float:7.34684E-40)
            r3 = r3 & r11
            if (r3 == 0) goto L123
            r3 = 21
            int r11 = r13.deviceClass_
            int r3 = com.google.protobuf.AbstractC4896k.f(r3, r11)
            int r0 = r0 + r3
        L123:
            int r3 = r13.bitField0_
            r11 = 1048576(0x100000, float:1.469368E-39)
            r3 = r3 & r11
            if (r3 == 0) goto L133
            r3 = 22
            int r11 = r13.logicalDeviceCount_
            int r3 = com.google.protobuf.AbstractC4896k.r(r3, r11)
            int r0 = r0 + r3
        L133:
            int r3 = r13.bitField0_
            r11 = 2097152(0x200000, float:2.938736E-39)
            r3 = r3 & r11
            if (r3 == 0) goto L141
            r3 = 23
            int r3 = com.google.protobuf.AbstractC4896k.b(r3)
            int r0 = r0 + r3
        L141:
            int r3 = r13.bitField0_
            r11 = 4194304(0x400000, float:5.877472E-39)
            r3 = r3 & r11
            if (r3 == 0) goto L14f
            r3 = 24
            int r3 = com.google.protobuf.AbstractC4896k.b(r3)
            int r0 = r0 + r3
        L14f:
            int r3 = r13.bitField0_
            r11 = 8388608(0x800000, float:1.1754944E-38)
            r3 = r3 & r11
            if (r3 == 0) goto L15f
            r3 = 25
            java.lang.Object r11 = r13.tightSyncUID_
            int r3 = com.google.protobuf.I.computeStringSize(r3, r11)
            int r0 = r0 + r3
        L15f:
            int r3 = r13.bitField0_
            r11 = 16777216(0x1000000, float:2.3509887E-38)
            r3 = r3 & r11
            if (r3 == 0) goto L16f
            r3 = 26
            java.lang.Object r11 = r13.groupUID_
            int r3 = com.google.protobuf.I.computeStringSize(r3, r11)
            int r0 = r0 + r3
        L16f:
            int r3 = r13.bitField0_
            r11 = 33554432(0x2000000, float:9.403955E-38)
            r3 = r3 & r11
            if (r3 == 0) goto L17f
            r3 = 27
            java.lang.Object r11 = r13.groupName_
            int r3 = com.google.protobuf.I.computeStringSize(r3, r11)
            int r0 = r0 + r3
        L17f:
            r3 = r2
        L180:
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r11 = r13.groupedDevices_
            int r11 = r11.size()
            if (r3 >= r11) goto L19a
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r11 = r13.groupedDevices_
            java.lang.Object r11 = r11.get(r3)
            com.google.protobuf.g0 r11 = (com.google.protobuf.InterfaceC4889g0) r11
            r12 = 28
            int r11 = com.google.protobuf.AbstractC4896k.o(r12, r11)
            int r0 = r0 + r11
            int r3 = r3 + 1
            goto L180
        L19a:
            int r3 = r13.bitField0_
            r11 = 67108864(0x4000000, float:1.5046328E-36)
            r3 = r3 & r11
            if (r3 == 0) goto L1a8
            r3 = 29
            int r3 = com.google.protobuf.AbstractC4896k.b(r3)
            int r0 = r0 + r3
        L1a8:
            int r3 = r13.bitField0_
            r11 = 134217728(0x8000000, float:3.85186E-34)
            r3 = r3 & r11
            if (r3 == 0) goto L1b6
            r3 = 30
            int r3 = com.google.protobuf.AbstractC4896k.b(r3)
            int r0 = r0 + r3
        L1b6:
            int r3 = r13.bitField0_
            r11 = 268435456(0x10000000, float:2.524355E-29)
            r3 = r3 & r11
            if (r3 == 0) goto L1c6
            r3 = 31
            java.lang.Object r11 = r13.systemPodcastApplication_
            int r3 = com.google.protobuf.I.computeStringSize(r3, r11)
            int r0 = r0 + r3
        L1c6:
            int r3 = r13.bitField0_
            r11 = 536870912(0x20000000, float:1.0842022E-19)
            r3 = r3 & r11
            if (r3 == 0) goto L1d4
            java.lang.Object r3 = r13.senderDefaultGroupUID_
            int r3 = com.google.protobuf.I.computeStringSize(r8, r3)
            int r0 = r0 + r3
        L1d4:
            r3 = r2
            r11 = r3
        L1d6:
            com.google.protobuf.Q r12 = r13.airplayReceivers_
            int r12 = r12.size()
            if (r3 >= r12) goto L1ec
            com.google.protobuf.Q r12 = r13.airplayReceivers_
            java.lang.Object r12 = r12.C(r3)
            int r12 = com.google.protobuf.I.computeStringSizeNoTag(r12)
            int r11 = r11 + r12
            int r3 = r3 + 1
            goto L1d6
        L1ec:
            int r0 = r0 + r11
            com.google.protobuf.w0 r3 = r13.getAirplayReceiversList()
            int r3 = r3.size()
            int r3 = r3 * r4
            int r3 = r3 + r0
            int r0 = r13.bitField0_
            r11 = 1073741824(0x40000000, float:2.0)
            r0 = r0 & r11
            if (r0 == 0) goto L207
            r0 = 34
            java.lang.Object r11 = r13.linkAgent_
            int r0 = com.google.protobuf.I.computeStringSize(r0, r11)
            int r3 = r3 + r0
        L207:
            int r0 = r13.bitField0_
            r11 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r11
            if (r0 == 0) goto L217
            r0 = 35
            java.lang.Object r11 = r13.clusterID_
            int r0 = com.google.protobuf.I.computeStringSize(r0, r11)
            int r3 = r3 + r0
        L217:
            int r0 = r13.bitField1_
            r0 = r0 & r1
            if (r0 == 0) goto L225
            r0 = 36
            java.lang.Object r1 = r13.clusterLeaderID_
            int r0 = com.google.protobuf.I.computeStringSize(r0, r1)
            int r3 = r3 + r0
        L225:
            int r0 = r13.bitField1_
            r0 = r0 & r4
            if (r0 == 0) goto L233
            r0 = 37
            int r1 = r13.clusterType_
            int r0 = com.google.protobuf.AbstractC4896k.r(r0, r1)
            int r3 = r3 + r0
        L233:
            int r0 = r13.bitField1_
            r0 = r0 & r5
            if (r0 == 0) goto L23f
            r0 = 38
            int r0 = com.google.protobuf.AbstractC4896k.b(r0)
            int r3 = r3 + r0
        L23f:
            int r0 = r13.bitField1_
            r0 = r0 & r6
            if (r0 == 0) goto L24d
            r0 = 39
            java.lang.Object r1 = r13.modelID_
            int r0 = com.google.protobuf.I.computeStringSize(r0, r1)
            int r3 = r3 + r0
        L24d:
            int r0 = r13.bitField1_
            r0 = r0 & r7
            if (r0 == 0) goto L259
            r0 = 40
            int r0 = com.google.protobuf.AbstractC4896k.b(r0)
            int r3 = r3 + r0
        L259:
            int r0 = r13.bitField1_
            r0 = r0 & r8
            if (r0 == 0) goto L267
            r0 = 41
            java.lang.Object r1 = r13.routingContextID_
            int r0 = com.google.protobuf.I.computeStringSize(r0, r1)
            int r3 = r3 + r0
        L267:
            int r0 = r13.bitField1_
            r0 = r0 & 64
            if (r0 == 0) goto L276
            r0 = 42
            java.lang.Object r1 = r13.airPlayGroupID_
            int r0 = com.google.protobuf.I.computeStringSize(r0, r1)
            int r3 = r3 + r0
        L276:
            int r0 = r13.bitField1_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L285
            r0 = 43
            java.lang.Object r1 = r13.systemBooksApplication_
            int r0 = com.google.protobuf.I.computeStringSize(r0, r1)
            int r3 = r3 + r0
        L285:
            r0 = r2
        L286:
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r13.clusteredDevices_
            int r1 = r1.size()
            if (r0 >= r1) goto L2a0
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r13.clusteredDevices_
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r4 = 44
            int r1 = com.google.protobuf.AbstractC4896k.o(r4, r1)
            int r3 = r3 + r1
            int r0 = r0 + 1
            goto L286
        L2a0:
            int r0 = r13.bitField1_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L2ad
            r0 = 45
            int r0 = com.google.protobuf.AbstractC4896k.b(r0)
            int r3 = r3 + r0
        L2ad:
            int r0 = r13.bitField1_
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L2ba
            r0 = 46
            int r0 = com.google.protobuf.AbstractC4896k.b(r0)
            int r3 = r3 + r0
        L2ba:
            int r0 = r13.bitField1_
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L2c9
            r0 = 47
            int r1 = r13.lastKnownClusterType_
            int r0 = com.google.protobuf.AbstractC4896k.r(r0, r1)
            int r3 = r3 + r0
        L2c9:
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r13.allClusteredDevices_
            int r0 = r0.size()
            if (r2 >= r0) goto L2e3
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = r13.allClusteredDevices_
            java.lang.Object r0 = r0.get(r2)
            com.google.protobuf.g0 r0 = (com.google.protobuf.InterfaceC4889g0) r0
            r1 = 48
            int r0 = com.google.protobuf.AbstractC4896k.o(r1, r0)
            int r3 = r3 + r0
            int r2 = r2 + 1
            goto L2c9
        L2e3:
            int r0 = r13.bitField1_
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L2f0
            r0 = 49
            int r0 = com.google.protobuf.AbstractC4896k.b(r0)
            int r3 = r3 + r0
        L2f0:
            int r0 = r13.bitField1_
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L2ff
            r0 = 50
            java.lang.Object r1 = r13.computerName_
            int r0 = com.google.protobuf.I.computeStringSize(r0, r1)
            int r3 = r3 + r0
        L2ff:
            int r0 = r13.bitField1_
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L30e
            r0 = 51
            int r1 = r13.configuredClusterSize_
            int r0 = com.google.protobuf.AbstractC4896k.r(r0, r1)
            int r3 = r3 + r0
        L30e:
            int r0 = r13.bitField1_
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L31d
            r0 = 52
            int r1 = r13.preferredEncoding_
            int r0 = com.google.protobuf.AbstractC4896k.f(r0, r1)
            int r3 = r3 + r0
        L31d:
            int r0 = r13.bitField1_
            r0 = r0 & r9
            if (r0 == 0) goto L32d
            r0 = 54
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = r13.getLeaderDeviceInfo()
            int r0 = com.google.protobuf.AbstractC4896k.o(r0, r1)
            int r3 = r3 + r0
        L32d:
            int r0 = r13.bitField1_
            r0 = r0 & r10
            if (r0 == 0) goto L339
            r0 = 55
            int r0 = com.google.protobuf.AbstractC4896k.b(r0)
            int r3 = r3 + r0
        L339:
            com.google.protobuf.M0 r0 = r13.getUnknownFields()
            int r0 = r0.getSerializedSize()
            int r0 = r0 + r3
            r13.memoizedSize = r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public int getSharedQueueVersion() {
            r0 = this;
            int r0 = r0.sharedQueueVersion_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getSupportsACL() {
            r0 = this;
            boolean r0 = r0.supportsACL_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getSupportsExtendedMotion() {
            r0 = this;
            boolean r0 = r0.supportsExtendedMotion_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getSupportsMultiplayer() {
            r0 = this;
            boolean r0 = r0.supportsMultiplayer_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getSupportsOutputContextSync() {
            r0 = this;
            boolean r0 = r0.supportsOutputContextSync_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getSupportsSharedQueue() {
            r0 = this;
            boolean r0 = r0.supportsSharedQueue_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getSupportsSystemPairing() {
            r0 = this;
            boolean r0 = r0.supportsSystemPairing_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getSystemBooksApplication() {
            r2 = this;
            java.lang.Object r0 = r2.systemBooksApplication_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.systemBooksApplication_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getSystemBooksApplicationBytes() {
            r2 = this;
            java.lang.Object r0 = r2.systemBooksApplication_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.systemBooksApplication_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getSystemBuildVersion() {
            r2 = this;
            java.lang.Object r0 = r2.systemBuildVersion_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.systemBuildVersion_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getSystemBuildVersionBytes() {
            r2 = this;
            java.lang.Object r0 = r2.systemBuildVersion_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.systemBuildVersion_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getSystemMediaApplication() {
            r2 = this;
            java.lang.Object r0 = r2.systemMediaApplication_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.systemMediaApplication_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getSystemMediaApplicationBytes() {
            r2 = this;
            java.lang.Object r0 = r2.systemMediaApplication_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.systemMediaApplication_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getSystemPodcastApplication() {
            r2 = this;
            java.lang.Object r0 = r2.systemPodcastApplication_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.systemPodcastApplication_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getSystemPodcastApplicationBytes() {
            r2 = this;
            java.lang.Object r0 = r2.systemPodcastApplication_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.systemPodcastApplication_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getTightSyncUID() {
            r2 = this;
            java.lang.Object r0 = r2.tightSyncUID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.tightSyncUID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getTightSyncUIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.tightSyncUID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.tightSyncUID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean getTightlySyncedGroup() {
            r0 = this;
            boolean r0 = r0.tightlySyncedGroup_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public java.lang.String getUniqueIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.uniqueIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.uniqueIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getUniqueIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.uniqueIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.uniqueIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasAirPlayGroupID() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 64
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasAllowsPairing() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasApplicationBundleIdentifier() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasApplicationBundleVersion() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasBluetoothAddress() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasClusterID() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasClusterLeaderID() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 1
            r1 = r1 & r0
            if (r1 == 0) goto L7
            return r0
        L7:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasClusterType() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 2
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasComputerName() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasConfiguredClusterSize() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasConnected() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasDeviceClass() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasDeviceUID() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasGroupContainsDiscoverableGroupLeader() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasGroupName() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 33554432(0x2000000, float:9.403955E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasGroupUID() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 16777216(0x1000000, float:2.3509887E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasIsAirplayActive() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 134217728(0x8000000, float:3.85186E-34)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasIsClusterAware() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 4
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasIsClusterLeader() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasIsGroupLeader() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasIsProxyGroupPlayer() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 4194304(0x400000, float:5.877472E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasLastKnownClusterType() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasLastSupportedMessageType() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasLeaderDeviceInfo() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasLinkAgent() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 1073741824(0x40000000, float:2.0)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasLocalizedModelName() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 4
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasLogicalDeviceCount() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasManagedConfigDeviceID() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasModelID() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 8
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasName() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 2
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasParentGroupContainsDiscoverableGroupLeader() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasPreferredEncoding() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasProtocolVersion() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasRoutingContextID() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 32
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSenderDefaultGroupUID() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSharedQueueVersion() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSupportsACL() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSupportsExtendedMotion() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSupportsMultiplayer() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 16
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSupportsOutputContextSync() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSupportsSharedQueue() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSupportsSystemPairing() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSystemBooksApplication() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSystemBuildVersion() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSystemMediaApplication() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasSystemPodcastApplication() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 268435456(0x10000000, float:2.524355E-29)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasTightSyncUID() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 8388608(0x800000, float:1.1754944E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasTightlySyncedGroup() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 2097152(0x200000, float:2.938736E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder
    public boolean hasUniqueIdentifier() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 1
            r1 = r1 & r0
            if (r1 == 0) goto L7
            return r0
        L7:
            r1 = 0
            return r1
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
            r5 = this;
            int r0 = r5.memoizedHashCode
            if (r0 == 0) goto L5
            return r0
        L5:
            com.google.protobuf.q$b r0 = getDescriptor()
            int r0 = r0.hashCode()
            int r0 = r0 + 779
            boolean r1 = r5.hasUniqueIdentifier()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getUniqueIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r5.hasName()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            boolean r1 = r5.hasLocalizedModelName()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getLocalizedModelName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L53:
            boolean r1 = r5.hasSystemBuildVersion()
            if (r1 == 0) goto L69
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getSystemBuildVersion()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L69:
            boolean r1 = r5.hasApplicationBundleIdentifier()
            if (r1 == 0) goto L7f
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getApplicationBundleIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L7f:
            boolean r1 = r5.hasApplicationBundleVersion()
            if (r1 == 0) goto L95
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getApplicationBundleVersion()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L95:
            boolean r1 = r5.hasProtocolVersion()
            if (r1 == 0) goto Lab
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            long r3 = r5.getProtocolVersion()
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        Lab:
            boolean r1 = r5.hasLastSupportedMessageType()
            if (r1 == 0) goto Lbe
            r1 = 37
            r3 = 8
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.getLastSupportedMessageType()
            int r0 = r0 + r1
        Lbe:
            boolean r1 = r5.hasSupportsSystemPairing()
            if (r1 == 0) goto Ld5
            r1 = 37
            r3 = 9
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getSupportsSystemPairing()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        Ld5:
            boolean r1 = r5.hasAllowsPairing()
            if (r1 == 0) goto Lec
            r1 = 37
            r3 = 10
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getAllowsPairing()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        Lec:
            boolean r1 = r5.hasConnected()
            if (r1 == 0) goto L103
            r1 = 37
            r3 = 11
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getConnected()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L103:
            boolean r1 = r5.hasSystemMediaApplication()
            if (r1 == 0) goto L11a
            r1 = 37
            r3 = 12
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getSystemMediaApplication()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L11a:
            boolean r1 = r5.hasSupportsACL()
            if (r1 == 0) goto L131
            r1 = 37
            r3 = 13
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getSupportsACL()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L131:
            boolean r1 = r5.hasSupportsSharedQueue()
            if (r1 == 0) goto L148
            r1 = 37
            r3 = 14
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getSupportsSharedQueue()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L148:
            boolean r1 = r5.hasSupportsExtendedMotion()
            if (r1 == 0) goto L15f
            r1 = 37
            r3 = 15
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getSupportsExtendedMotion()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L15f:
            boolean r1 = r5.hasBluetoothAddress()
            if (r1 == 0) goto L176
            r1 = 37
            r3 = 16
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.h r1 = r5.getBluetoothAddress()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L176:
            boolean r1 = r5.hasSharedQueueVersion()
            if (r1 == 0) goto L189
            r1 = 37
            r3 = 17
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.getSharedQueueVersion()
            int r0 = r0 + r1
        L189:
            boolean r1 = r5.hasDeviceUID()
            if (r1 == 0) goto L1a0
            r1 = 37
            r3 = 19
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getDeviceUID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L1a0:
            boolean r1 = r5.hasManagedConfigDeviceID()
            if (r1 == 0) goto L1b7
            r1 = 37
            r3 = 20
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getManagedConfigDeviceID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L1b7:
            boolean r1 = r5.hasDeviceClass()
            if (r1 == 0) goto L1c8
            r1 = 37
            r3 = 21
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.deviceClass_
            int r0 = r0 + r1
        L1c8:
            boolean r1 = r5.hasLogicalDeviceCount()
            if (r1 == 0) goto L1db
            r1 = 37
            r3 = 22
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.getLogicalDeviceCount()
            int r0 = r0 + r1
        L1db:
            boolean r1 = r5.hasTightlySyncedGroup()
            if (r1 == 0) goto L1f2
            r1 = 37
            r3 = 23
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getTightlySyncedGroup()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L1f2:
            boolean r1 = r5.hasIsProxyGroupPlayer()
            if (r1 == 0) goto L209
            r1 = 37
            r3 = 24
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getIsProxyGroupPlayer()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L209:
            boolean r1 = r5.hasTightSyncUID()
            if (r1 == 0) goto L220
            r1 = 37
            r3 = 25
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getTightSyncUID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L220:
            boolean r1 = r5.hasGroupUID()
            if (r1 == 0) goto L237
            r1 = 37
            r3 = 26
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getGroupUID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L237:
            boolean r1 = r5.hasGroupName()
            if (r1 == 0) goto L24e
            r1 = 37
            r3 = 27
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getGroupName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L24e:
            int r1 = r5.getGroupedDevicesCount()
            if (r1 <= 0) goto L265
            r1 = 37
            r3 = 28
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r5.getGroupedDevicesList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L265:
            boolean r1 = r5.hasIsGroupLeader()
            r3 = 29
            if (r1 == 0) goto L27c
            r1 = 37
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getIsGroupLeader()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L27c:
            boolean r1 = r5.hasIsAirplayActive()
            if (r1 == 0) goto L293
            r1 = 37
            r4 = 30
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r5.getIsAirplayActive()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L293:
            boolean r1 = r5.hasSystemPodcastApplication()
            if (r1 == 0) goto L2aa
            r1 = 37
            r4 = 31
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r5.getSystemPodcastApplication()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L2aa:
            boolean r1 = r5.hasSenderDefaultGroupUID()
            if (r1 == 0) goto L2c1
            r1 = 37
            r4 = 32
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r5.getSenderDefaultGroupUID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L2c1:
            int r1 = r5.getAirplayReceiversCount()
            if (r1 <= 0) goto L2d8
            r1 = 37
            r4 = 33
            int r0 = H4.b.a(r0, r1, r4, r2)
            com.google.protobuf.w0 r1 = r5.getAirplayReceiversList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L2d8:
            boolean r1 = r5.hasLinkAgent()
            if (r1 == 0) goto L2ef
            r1 = 37
            r4 = 34
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r5.getLinkAgent()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L2ef:
            boolean r1 = r5.hasClusterID()
            if (r1 == 0) goto L306
            r1 = 37
            r4 = 35
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r5.getClusterID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L306:
            boolean r1 = r5.hasClusterLeaderID()
            if (r1 == 0) goto L31d
            r1 = 37
            r4 = 36
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r5.getClusterLeaderID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L31d:
            boolean r1 = r5.hasClusterType()
            if (r1 == 0) goto L330
            r1 = 37
            r4 = 37
            int r0 = H4.b.a(r0, r1, r4, r2)
            int r1 = r5.getClusterType()
            int r0 = r0 + r1
        L330:
            boolean r1 = r5.hasIsClusterAware()
            if (r1 == 0) goto L347
            r1 = 37
            r4 = 38
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r5.getIsClusterAware()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L347:
            boolean r1 = r5.hasModelID()
            if (r1 == 0) goto L35e
            r1 = 37
            r4 = 39
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r5.getModelID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L35e:
            boolean r1 = r5.hasSupportsMultiplayer()
            if (r1 == 0) goto L375
            r1 = 37
            r4 = 40
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r5.getSupportsMultiplayer()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L375:
            boolean r1 = r5.hasRoutingContextID()
            if (r1 == 0) goto L38c
            r1 = 37
            r4 = 41
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r5.getRoutingContextID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L38c:
            boolean r1 = r5.hasAirPlayGroupID()
            if (r1 == 0) goto L3a3
            r1 = 37
            r4 = 42
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r5.getAirPlayGroupID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3a3:
            boolean r1 = r5.hasSystemBooksApplication()
            if (r1 == 0) goto L3ba
            r1 = 37
            r4 = 43
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r5.getSystemBooksApplication()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3ba:
            int r1 = r5.getClusteredDevicesCount()
            if (r1 <= 0) goto L3d1
            r1 = 37
            r4 = 44
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.util.List r1 = r5.getClusteredDevicesList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d1:
            boolean r1 = r5.hasParentGroupContainsDiscoverableGroupLeader()
            if (r1 == 0) goto L3e8
            r1 = 37
            r4 = 45
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r5.getParentGroupContainsDiscoverableGroupLeader()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L3e8:
            boolean r1 = r5.hasGroupContainsDiscoverableGroupLeader()
            if (r1 == 0) goto L3ff
            r1 = 37
            r4 = 46
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r5.getGroupContainsDiscoverableGroupLeader()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L3ff:
            boolean r1 = r5.hasLastKnownClusterType()
            if (r1 == 0) goto L412
            r1 = 37
            r4 = 47
            int r0 = H4.b.a(r0, r1, r4, r2)
            int r1 = r5.getLastKnownClusterType()
            int r0 = r0 + r1
        L412:
            int r1 = r5.getAllClusteredDevicesCount()
            if (r1 <= 0) goto L429
            r1 = 37
            r4 = 48
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.util.List r1 = r5.getAllClusteredDevicesList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L429:
            boolean r1 = r5.hasSupportsOutputContextSync()
            if (r1 == 0) goto L440
            r1 = 37
            r4 = 49
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r5.getSupportsOutputContextSync()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L440:
            boolean r1 = r5.hasComputerName()
            if (r1 == 0) goto L457
            r1 = 37
            r4 = 50
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r5.getComputerName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L457:
            boolean r1 = r5.hasConfiguredClusterSize()
            if (r1 == 0) goto L46a
            r1 = 37
            r4 = 51
            int r0 = H4.b.a(r0, r1, r4, r2)
            int r1 = r5.getConfiguredClusterSize()
            int r0 = r0 + r1
        L46a:
            boolean r1 = r5.hasPreferredEncoding()
            if (r1 == 0) goto L47b
            r1 = 37
            r4 = 52
            int r0 = H4.b.a(r0, r1, r4, r2)
            int r1 = r5.preferredEncoding_
            int r0 = r0 + r1
        L47b:
            boolean r1 = r5.hasLeaderDeviceInfo()
            if (r1 == 0) goto L492
            r1 = 37
            r4 = 54
            int r0 = H4.b.a(r0, r1, r4, r2)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = r5.getLeaderDeviceInfo()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L492:
            boolean r1 = r5.hasIsClusterLeader()
            if (r1 == 0) goto L4a9
            r1 = 37
            r4 = 55
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r5.getIsClusterLeader()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L4a9:
            int r0 = r0 * r3
            com.google.protobuf.M0 r1 = r5.getUnknownFields()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            r5.memoizedHashCode = r1
            return r1
    }

    @Override // com.google.protobuf.I
    public com.google.protobuf.I.f internalGetFieldAccessorTable() {
            r2 = this;
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRDeviceInfoMessageProto.internal_static_DeviceInfoMessageProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder.class
            r2.c(r0, r1)
            return r2
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
            r2 = this;
            byte r0 = r2.memoizedIsInitialized
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            r2.memoizedIsInitialized = r1
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r13) throws java.io.IOException {
            r12 = this;
            int r0 = r12.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r12.uniqueIdentifier_
            com.google.protobuf.I.writeString(r13, r1, r0)
        Lb:
            int r0 = r12.bitField0_
            r2 = 2
            r0 = r0 & r2
            if (r0 == 0) goto L16
            java.lang.Object r0 = r12.name_
            com.google.protobuf.I.writeString(r13, r2, r0)
        L16:
            int r0 = r12.bitField0_
            r3 = 4
            r0 = r0 & r3
            if (r0 == 0) goto L22
            r0 = 3
            java.lang.Object r4 = r12.localizedModelName_
            com.google.protobuf.I.writeString(r13, r0, r4)
        L22:
            int r0 = r12.bitField0_
            r4 = 8
            r0 = r0 & r4
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r12.systemBuildVersion_
            com.google.protobuf.I.writeString(r13, r3, r0)
        L2e:
            int r0 = r12.bitField0_
            r5 = 16
            r0 = r0 & r5
            if (r0 == 0) goto L3b
            r0 = 5
            java.lang.Object r6 = r12.applicationBundleIdentifier_
            com.google.protobuf.I.writeString(r13, r0, r6)
        L3b:
            int r0 = r12.bitField0_
            r6 = 32
            r0 = r0 & r6
            if (r0 == 0) goto L48
            r0 = 6
            java.lang.Object r7 = r12.applicationBundleVersion_
            com.google.protobuf.I.writeString(r13, r0, r7)
        L48:
            int r0 = r12.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L54
            r0 = 7
            long r7 = r12.protocolVersion_
            r13.T(r0, r7)
        L54:
            int r0 = r12.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L5f
            int r0 = r12.lastSupportedMessageType_
            r13.R(r4, r0)
        L5f:
            int r0 = r12.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L6c
            r0 = 9
            boolean r7 = r12.supportsSystemPairing_
            r13.x(r0, r7)
        L6c:
            int r0 = r12.bitField0_
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L79
            r0 = 10
            boolean r7 = r12.allowsPairing_
            r13.x(r0, r7)
        L79:
            int r0 = r12.bitField0_
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L86
            r0 = 11
            boolean r7 = r12.connected_
            r13.x(r0, r7)
        L86:
            int r0 = r12.bitField0_
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L93
            r0 = 12
            java.lang.Object r7 = r12.systemMediaApplication_
            com.google.protobuf.I.writeString(r13, r0, r7)
        L93:
            int r0 = r12.bitField0_
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto La0
            r0 = 13
            boolean r7 = r12.supportsACL_
            r13.x(r0, r7)
        La0:
            int r0 = r12.bitField0_
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto Lad
            r0 = 14
            boolean r7 = r12.supportsSharedQueue_
            r13.x(r0, r7)
        Lad:
            int r0 = r12.bitField0_
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto Lba
            r0 = 15
            boolean r7 = r12.supportsExtendedMotion_
            r13.x(r0, r7)
        Lba:
            int r0 = r12.bitField0_
            r7 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r7
            if (r0 == 0) goto Lc7
            com.google.protobuf.h r0 = r12.bluetoothAddress_
            r13.z(r5, r0)
        Lc7:
            int r0 = r12.bitField0_
            r8 = 65536(0x10000, float:9.1835E-41)
            r0 = r0 & r8
            if (r0 == 0) goto Ld5
            r0 = 17
            int r9 = r12.sharedQueueVersion_
            r13.R(r0, r9)
        Ld5:
            int r0 = r12.bitField0_
            r9 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 & r9
            if (r0 == 0) goto Le3
            r0 = 19
            java.lang.Object r9 = r12.deviceUID_
            com.google.protobuf.I.writeString(r13, r0, r9)
        Le3:
            int r0 = r12.bitField0_
            r9 = 262144(0x40000, float:3.67342E-40)
            r0 = r0 & r9
            if (r0 == 0) goto Lf1
            r0 = 20
            java.lang.Object r9 = r12.managedConfigDeviceID_
            com.google.protobuf.I.writeString(r13, r0, r9)
        Lf1:
            int r0 = r12.bitField0_
            r9 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 & r9
            if (r0 == 0) goto Lff
            int r0 = r12.deviceClass_
            r9 = 21
            r13.H(r9, r0)
        Lff:
            int r0 = r12.bitField0_
            r9 = 1048576(0x100000, float:1.469368E-39)
            r0 = r0 & r9
            if (r0 == 0) goto L10d
            r0 = 22
            int r9 = r12.logicalDeviceCount_
            r13.R(r0, r9)
        L10d:
            int r0 = r12.bitField0_
            r9 = 2097152(0x200000, float:2.938736E-39)
            r0 = r0 & r9
            if (r0 == 0) goto L11b
            r0 = 23
            boolean r9 = r12.tightlySyncedGroup_
            r13.x(r0, r9)
        L11b:
            int r0 = r12.bitField0_
            r9 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r9
            if (r0 == 0) goto L129
            r0 = 24
            boolean r9 = r12.isProxyGroupPlayer_
            r13.x(r0, r9)
        L129:
            int r0 = r12.bitField0_
            r9 = 8388608(0x800000, float:1.1754944E-38)
            r0 = r0 & r9
            if (r0 == 0) goto L137
            r0 = 25
            java.lang.Object r9 = r12.tightSyncUID_
            com.google.protobuf.I.writeString(r13, r0, r9)
        L137:
            int r0 = r12.bitField0_
            r9 = 16777216(0x1000000, float:2.3509887E-38)
            r0 = r0 & r9
            if (r0 == 0) goto L145
            r0 = 26
            java.lang.Object r9 = r12.groupUID_
            com.google.protobuf.I.writeString(r13, r0, r9)
        L145:
            int r0 = r12.bitField0_
            r9 = 33554432(0x2000000, float:9.403955E-38)
            r0 = r0 & r9
            if (r0 == 0) goto L153
            r0 = 27
            java.lang.Object r9 = r12.groupName_
            com.google.protobuf.I.writeString(r13, r0, r9)
        L153:
            r0 = 0
            r9 = r0
        L155:
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r10 = r12.groupedDevices_
            int r10 = r10.size()
            if (r9 >= r10) goto L16d
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r10 = r12.groupedDevices_
            java.lang.Object r10 = r10.get(r9)
            com.google.protobuf.g0 r10 = (com.google.protobuf.InterfaceC4889g0) r10
            r11 = 28
            r13.J(r11, r10)
            int r9 = r9 + 1
            goto L155
        L16d:
            int r9 = r12.bitField0_
            r10 = 67108864(0x4000000, float:1.5046328E-36)
            r9 = r9 & r10
            if (r9 == 0) goto L17b
            r9 = 29
            boolean r10 = r12.isGroupLeader_
            r13.x(r9, r10)
        L17b:
            int r9 = r12.bitField0_
            r10 = 134217728(0x8000000, float:3.85186E-34)
            r9 = r9 & r10
            if (r9 == 0) goto L189
            r9 = 30
            boolean r10 = r12.isAirplayActive_
            r13.x(r9, r10)
        L189:
            int r9 = r12.bitField0_
            r10 = 268435456(0x10000000, float:2.524355E-29)
            r9 = r9 & r10
            if (r9 == 0) goto L197
            r9 = 31
            java.lang.Object r10 = r12.systemPodcastApplication_
            com.google.protobuf.I.writeString(r13, r9, r10)
        L197:
            int r9 = r12.bitField0_
            r10 = 536870912(0x20000000, float:1.0842022E-19)
            r9 = r9 & r10
            if (r9 == 0) goto L1a3
            java.lang.Object r9 = r12.senderDefaultGroupUID_
            com.google.protobuf.I.writeString(r13, r6, r9)
        L1a3:
            r9 = r0
        L1a4:
            com.google.protobuf.Q r10 = r12.airplayReceivers_
            int r10 = r10.size()
            if (r9 >= r10) goto L1ba
            com.google.protobuf.Q r10 = r12.airplayReceivers_
            java.lang.Object r10 = r10.C(r9)
            r11 = 33
            com.google.protobuf.I.writeString(r13, r11, r10)
            int r9 = r9 + 1
            goto L1a4
        L1ba:
            int r9 = r12.bitField0_
            r10 = 1073741824(0x40000000, float:2.0)
            r9 = r9 & r10
            if (r9 == 0) goto L1c8
            r9 = 34
            java.lang.Object r10 = r12.linkAgent_
            com.google.protobuf.I.writeString(r13, r9, r10)
        L1c8:
            int r9 = r12.bitField0_
            r10 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = r9 & r10
            if (r9 == 0) goto L1d6
            r9 = 35
            java.lang.Object r10 = r12.clusterID_
            com.google.protobuf.I.writeString(r13, r9, r10)
        L1d6:
            int r9 = r12.bitField1_
            r1 = r1 & r9
            if (r1 == 0) goto L1e2
            r1 = 36
            java.lang.Object r9 = r12.clusterLeaderID_
            com.google.protobuf.I.writeString(r13, r1, r9)
        L1e2:
            int r1 = r12.bitField1_
            r1 = r1 & r2
            if (r1 == 0) goto L1ee
            r1 = 37
            int r2 = r12.clusterType_
            r13.R(r1, r2)
        L1ee:
            int r1 = r12.bitField1_
            r1 = r1 & r3
            if (r1 == 0) goto L1fa
            r1 = 38
            boolean r2 = r12.isClusterAware_
            r13.x(r1, r2)
        L1fa:
            int r1 = r12.bitField1_
            r1 = r1 & r4
            if (r1 == 0) goto L206
            r1 = 39
            java.lang.Object r2 = r12.modelID_
            com.google.protobuf.I.writeString(r13, r1, r2)
        L206:
            int r1 = r12.bitField1_
            r1 = r1 & r5
            if (r1 == 0) goto L212
            r1 = 40
            boolean r2 = r12.supportsMultiplayer_
            r13.x(r1, r2)
        L212:
            int r1 = r12.bitField1_
            r1 = r1 & r6
            if (r1 == 0) goto L21e
            r1 = 41
            java.lang.Object r2 = r12.routingContextID_
            com.google.protobuf.I.writeString(r13, r1, r2)
        L21e:
            int r1 = r12.bitField1_
            r1 = r1 & 64
            if (r1 == 0) goto L22b
            r1 = 42
            java.lang.Object r2 = r12.airPlayGroupID_
            com.google.protobuf.I.writeString(r13, r1, r2)
        L22b:
            int r1 = r12.bitField1_
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L238
            r1 = 43
            java.lang.Object r2 = r12.systemBooksApplication_
            com.google.protobuf.I.writeString(r13, r1, r2)
        L238:
            r1 = r0
        L239:
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r2 = r12.clusteredDevices_
            int r2 = r2.size()
            if (r1 >= r2) goto L251
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r2 = r12.clusteredDevices_
            java.lang.Object r2 = r2.get(r1)
            com.google.protobuf.g0 r2 = (com.google.protobuf.InterfaceC4889g0) r2
            r3 = 44
            r13.J(r3, r2)
            int r1 = r1 + 1
            goto L239
        L251:
            int r1 = r12.bitField1_
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L25e
            r1 = 45
            boolean r2 = r12.parentGroupContainsDiscoverableGroupLeader_
            r13.x(r1, r2)
        L25e:
            int r1 = r12.bitField1_
            r1 = r1 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L26b
            r1 = 46
            boolean r2 = r12.groupContainsDiscoverableGroupLeader_
            r13.x(r1, r2)
        L26b:
            int r1 = r12.bitField1_
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L278
            r1 = 47
            int r2 = r12.lastKnownClusterType_
            r13.R(r1, r2)
        L278:
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r12.allClusteredDevices_
            int r1 = r1.size()
            if (r0 >= r1) goto L290
            java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> r1 = r12.allClusteredDevices_
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r2 = 48
            r13.J(r2, r1)
            int r0 = r0 + 1
            goto L278
        L290:
            int r0 = r12.bitField1_
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L29d
            r0 = 49
            boolean r1 = r12.supportsOutputContextSync_
            r13.x(r0, r1)
        L29d:
            int r0 = r12.bitField1_
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L2aa
            r0 = 50
            java.lang.Object r1 = r12.computerName_
            com.google.protobuf.I.writeString(r13, r0, r1)
        L2aa:
            int r0 = r12.bitField1_
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L2b7
            r0 = 51
            int r1 = r12.configuredClusterSize_
            r13.R(r0, r1)
        L2b7:
            int r0 = r12.bitField1_
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L2c4
            int r0 = r12.preferredEncoding_
            r1 = 52
            r13.H(r1, r0)
        L2c4:
            int r0 = r12.bitField1_
            r0 = r0 & r7
            if (r0 == 0) goto L2d2
            r0 = 54
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = r12.getLeaderDeviceInfo()
            r13.J(r0, r1)
        L2d2:
            int r0 = r12.bitField1_
            r0 = r0 & r8
            if (r0 == 0) goto L2de
            r0 = 55
            boolean r1 = r12.isClusterLeader_
            r13.x(r0, r1)
        L2de:
            com.google.protobuf.M0 r12 = r12.getUnknownFields()
            r12.writeTo(r13)
            return
    }
}
