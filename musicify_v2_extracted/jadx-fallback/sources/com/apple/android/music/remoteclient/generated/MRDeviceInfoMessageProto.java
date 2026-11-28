package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRDeviceInfoMessageProto {
    private static com.google.protobuf.C4908q.h descriptor;
    static final com.google.protobuf.C4908q.b internal_static_DeviceInfoMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_DeviceInfoMessageProtobuf_fieldAccessorTable = null;

    static {
            java.lang.String r0 = "\n\u0019MRDeviceInfoMessage.proto\"²\u000e\n\u0019DeviceInfoMessageProtobuf\u0012\u0018\n\u0010uniqueIdentifier\u0018\u0001 \u0001(\t\u0012\f\n\u0004name\u0018\u0002 \u0001(\t\u0012\u001a\n\u0012localizedModelName\u0018\u0003 \u0001(\t\u0012\u001a\n\u0012systemBuildVersion\u0018\u0004 \u0001(\t\u0012#\n\u001bapplicationBundleIdentifier\u0018\u0005 \u0001(\t\u0012 \n\u0018applicationBundleVersion\u0018\u0006 \u0001(\t\u0012\u0017\n\u000fprotocolVersion\u0018\u0007 \u0001(\u0004\u0012 \n\u0018lastSupportedMessageType\u0018\b \u0001(\r\u0012\u001d\n\u0015supportsSystemPairing\u0018\t \u0001(\b\u0012\u0015\n\rallowsPairing\u0018\n \u0001(\b\u0012\u0011\n\tconnected\u0018\u000b \u0001(\b\u0012\u001e\n\u0016systemMediaApplication\u0018\f \u0001(\t\u0012\u0013\n\u000bsupportsACL\u0018\r \u0001(\b\u0012\u001b\n\u0013supportsSharedQueue\u0018\u000e \u0001(\b\u0012\u001e\n\u0016supportsExtendedMotion\u0018\u000f \u0001(\b\u0012\u0018\n\u0010bluetoothAddress\u0018\u0010 \u0001(\f\u0012\u001a\n\u0012sharedQueueVersion\u0018\u0011 \u0001(\r\u0012\u0011\n\tdeviceUID\u0018\u0013 \u0001(\t\u0012\u001d\n\u0015managedConfigDeviceID\u0018\u0014 \u0001(\t\u0012;\n\u000bdeviceClass\u0018\u0015 \u0001(\u000e2&.DeviceInfoMessageProtobuf.DeviceClass\u0012\u001a\n\u0012logicalDeviceCount\u0018\u0016 \u0001(\r\u0012\u001a\n\u0012tightlySyncedGroup\u0018\u0017 \u0001(\b\u0012\u001a\n\u0012isProxyGroupPlayer\u0018\u0018 \u0001(\b\u0012\u0014\n\ftightSyncUID\u0018\u0019 \u0001(\t\u0012\u0010\n\bgroupUID\u0018\u001a \u0001(\t\u0012\u0011\n\tgroupName\u0018\u001b \u0001(\t\u00122\n\u000egroupedDevices\u0018\u001c \u0003(\u000b2\u001a.DeviceInfoMessageProtobuf\u0012\u0015\n\risGroupLeader\u0018\u001d \u0001(\b\u0012\u0017\n\u000fisAirplayActive\u0018\u001e \u0001(\b\u0012 \n\u0018systemPodcastApplication\u0018\u001f \u0001(\t\u0012\u001d\n\u0015senderDefaultGroupUID\u0018  \u0001(\t\u0012\u0018\n\u0010airplayReceivers\u0018! \u0003(\t\u0012\u0011\n\tlinkAgent\u0018\" \u0001(\t\u0012\u0011\n\tclusterID\u0018# \u0001(\t\u0012\u0017\n\u000fclusterLeaderID\u0018$ \u0001(\t\u0012\u0013\n\u000bclusterType\u0018% \u0001(\r\u0012\u0016\n\u000eisClusterAware\u0018& \u0001(\b\u0012\u000f\n\u0007modelID\u0018' \u0001(\t\u0012\u001b\n\u0013supportsMultiplayer\u0018( \u0001(\b\u0012\u0018\n\u0010routingContextID\u0018) \u0001(\t\u0012\u0016\n\u000eairPlayGroupID\u0018* \u0001(\t\u0012\u001e\n\u0016systemBooksApplication\u0018+ \u0001(\t\u00124\n\u0010clusteredDevices\u0018, \u0003(\u000b2\u001a.DeviceInfoMessageProtobuf\u00122\n*parentGroupContainsDiscoverableGroupLeader\u0018- \u0001(\b\u0012,\n$groupContainsDiscoverableGroupLeader\u0018. \u0001(\b\u0012\u001f\n\u0014lastKnownClusterType\u0018/ \u0001(\r:\u00012\u00127\n\u0013allClusteredDevices\u00180 \u0003(\u000b2\u001a.DeviceInfoMessageProtobuf\u0012!\n\u0019supportsOutputContextSync\u00181 \u0001(\b\u0012\u0014\n\fcomputerName\u00182 \u0001(\t\u0012\u001d\n\u0015configuredClusterSize\u00183 \u0001(\r\u0012G\n\u0011preferredEncoding\u00184 \u0001(\u000e2,.DeviceInfoMessageProtobuf.PreferredEncoding\u00124\n\u0010leaderDeviceInfo\u00186 \u0001(\u000b2\u001a.DeviceInfoMessageProtobuf\u0012\u0017\n\u000fisClusterLeader\u00187 \u0001(\b\"\u008a\u0001\n\u000bDeviceClass\u0012\u0014\n\u0007Invalid\u0010ÿÿÿÿÿÿÿÿÿ\u0001\u0012\n\n\u0006iPhone\u0010\u0001\u0012\b\n\u0004iPod\u0010\u0002\u0012\b\n\u0004iPad\u0010\u0003\u0012\u000b\n\u0007AppleTV\u0010\u0004\u0012\t\n\u0005iFPGA\u0010\u0005\u0012\t\n\u0005Watch\u0010\u0006\u0012\r\n\tAccessory\u0010\u0007\u0012\n\n\u0006Bridge\u0010\b\u0012\u0007\n\u0003Mac\u0010\t\"*\n\u0011PreferredEncoding\u0012\u000b\n\u0007Default\u0010\u0000\u0012\b\n\u0004JSON\u0010\u0001BL\n.com.apple.android.music.remoteclient.generatedB\u0018MRDeviceInfoMessageProtoP\u0001"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1 = 0
            com.google.protobuf.q$h[] r2 = new com.google.protobuf.C4908q.h[r1]
            com.google.protobuf.q$h r0 = com.google.protobuf.C4908q.h.s(r0, r2)
            com.apple.android.music.remoteclient.generated.MRDeviceInfoMessageProto.descriptor = r0
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRDeviceInfoMessageProto.internal_static_DeviceInfoMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r53 = "LeaderDeviceInfo"
            java.lang.String r54 = "IsClusterLeader"
            java.lang.String r2 = "UniqueIdentifier"
            java.lang.String r3 = "Name"
            java.lang.String r4 = "LocalizedModelName"
            java.lang.String r5 = "SystemBuildVersion"
            java.lang.String r6 = "ApplicationBundleIdentifier"
            java.lang.String r7 = "ApplicationBundleVersion"
            java.lang.String r8 = "ProtocolVersion"
            java.lang.String r9 = "LastSupportedMessageType"
            java.lang.String r10 = "SupportsSystemPairing"
            java.lang.String r11 = "AllowsPairing"
            java.lang.String r12 = "Connected"
            java.lang.String r13 = "SystemMediaApplication"
            java.lang.String r14 = "SupportsACL"
            java.lang.String r15 = "SupportsSharedQueue"
            java.lang.String r16 = "SupportsExtendedMotion"
            java.lang.String r17 = "BluetoothAddress"
            java.lang.String r18 = "SharedQueueVersion"
            java.lang.String r19 = "DeviceUID"
            java.lang.String r20 = "ManagedConfigDeviceID"
            java.lang.String r21 = "DeviceClass"
            java.lang.String r22 = "LogicalDeviceCount"
            java.lang.String r23 = "TightlySyncedGroup"
            java.lang.String r24 = "IsProxyGroupPlayer"
            java.lang.String r25 = "TightSyncUID"
            java.lang.String r26 = "GroupUID"
            java.lang.String r27 = "GroupName"
            java.lang.String r28 = "GroupedDevices"
            java.lang.String r29 = "IsGroupLeader"
            java.lang.String r30 = "IsAirplayActive"
            java.lang.String r31 = "SystemPodcastApplication"
            java.lang.String r32 = "SenderDefaultGroupUID"
            java.lang.String r33 = "AirplayReceivers"
            java.lang.String r34 = "LinkAgent"
            java.lang.String r35 = "ClusterID"
            java.lang.String r36 = "ClusterLeaderID"
            java.lang.String r37 = "ClusterType"
            java.lang.String r38 = "IsClusterAware"
            java.lang.String r39 = "ModelID"
            java.lang.String r40 = "SupportsMultiplayer"
            java.lang.String r41 = "RoutingContextID"
            java.lang.String r42 = "AirPlayGroupID"
            java.lang.String r43 = "SystemBooksApplication"
            java.lang.String r44 = "ClusteredDevices"
            java.lang.String r45 = "ParentGroupContainsDiscoverableGroupLeader"
            java.lang.String r46 = "GroupContainsDiscoverableGroupLeader"
            java.lang.String r47 = "LastKnownClusterType"
            java.lang.String r48 = "AllClusteredDevices"
            java.lang.String r49 = "SupportsOutputContextSync"
            java.lang.String r50 = "ComputerName"
            java.lang.String r51 = "ConfiguredClusterSize"
            java.lang.String r52 = "PreferredEncoding"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRDeviceInfoMessageProto.internal_static_DeviceInfoMessageProtobuf_fieldAccessorTable = r1
            return
    }

    private MRDeviceInfoMessageProto() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.protobuf.C4908q.h getDescriptor() {
            com.google.protobuf.q$h r0 = com.apple.android.music.remoteclient.generated.MRDeviceInfoMessageProto.descriptor
            return r0
    }

    public static void registerAllExtensions(com.google.protobuf.C4917v r0) {
            registerAllExtensions(r0)
            return
    }

    public static void registerAllExtensions(com.google.protobuf.C4919x r0) {
            return
    }
}
