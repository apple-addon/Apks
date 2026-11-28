package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18017v;
import com.google.protobuf.C18021x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRDeviceInfoMessageProto {
    private static C18007q.h descriptor = C18007q.h.m23973s(new String[]{"\n\u0019MRDeviceInfoMessage.proto\"²\u000e\n\u0019DeviceInfoMessageProtobuf\u0012\u0018\n\u0010uniqueIdentifier\u0018\u0001 \u0001(\t\u0012\f\n\u0004name\u0018\u0002 \u0001(\t\u0012\u001a\n\u0012localizedModelName\u0018\u0003 \u0001(\t\u0012\u001a\n\u0012systemBuildVersion\u0018\u0004 \u0001(\t\u0012#\n\u001bapplicationBundleIdentifier\u0018\u0005 \u0001(\t\u0012 \n\u0018applicationBundleVersion\u0018\u0006 \u0001(\t\u0012\u0017\n\u000fprotocolVersion\u0018\u0007 \u0001(\u0004\u0012 \n\u0018lastSupportedMessageType\u0018\b \u0001(\r\u0012\u001d\n\u0015supportsSystemPairing\u0018\t \u0001(\b\u0012\u0015\n\rallowsPairing\u0018\n \u0001(\b\u0012\u0011\n\tconnected\u0018\u000b \u0001(\b\u0012\u001e\n\u0016systemMediaApplication\u0018\f \u0001(\t\u0012\u0013\n\u000bsupportsACL\u0018\r \u0001(\b\u0012\u001b\n\u0013supportsSharedQueue\u0018\u000e \u0001(\b\u0012\u001e\n\u0016supportsExtendedMotion\u0018\u000f \u0001(\b\u0012\u0018\n\u0010bluetoothAddress\u0018\u0010 \u0001(\f\u0012\u001a\n\u0012sharedQueueVersion\u0018\u0011 \u0001(\r\u0012\u0011\n\tdeviceUID\u0018\u0013 \u0001(\t\u0012\u001d\n\u0015managedConfigDeviceID\u0018\u0014 \u0001(\t\u0012;\n\u000bdeviceClass\u0018\u0015 \u0001(\u000e2&.DeviceInfoMessageProtobuf.DeviceClass\u0012\u001a\n\u0012logicalDeviceCount\u0018\u0016 \u0001(\r\u0012\u001a\n\u0012tightlySyncedGroup\u0018\u0017 \u0001(\b\u0012\u001a\n\u0012isProxyGroupPlayer\u0018\u0018 \u0001(\b\u0012\u0014\n\ftightSyncUID\u0018\u0019 \u0001(\t\u0012\u0010\n\bgroupUID\u0018\u001a \u0001(\t\u0012\u0011\n\tgroupName\u0018\u001b \u0001(\t\u00122\n\u000egroupedDevices\u0018\u001c \u0003(\u000b2\u001a.DeviceInfoMessageProtobuf\u0012\u0015\n\risGroupLeader\u0018\u001d \u0001(\b\u0012\u0017\n\u000fisAirplayActive\u0018\u001e \u0001(\b\u0012 \n\u0018systemPodcastApplication\u0018\u001f \u0001(\t\u0012\u001d\n\u0015senderDefaultGroupUID\u0018  \u0001(\t\u0012\u0018\n\u0010airplayReceivers\u0018! \u0003(\t\u0012\u0011\n\tlinkAgent\u0018\" \u0001(\t\u0012\u0011\n\tclusterID\u0018# \u0001(\t\u0012\u0017\n\u000fclusterLeaderID\u0018$ \u0001(\t\u0012\u0013\n\u000bclusterType\u0018% \u0001(\r\u0012\u0016\n\u000eisClusterAware\u0018& \u0001(\b\u0012\u000f\n\u0007modelID\u0018' \u0001(\t\u0012\u001b\n\u0013supportsMultiplayer\u0018( \u0001(\b\u0012\u0018\n\u0010routingContextID\u0018) \u0001(\t\u0012\u0016\n\u000eairPlayGroupID\u0018* \u0001(\t\u0012\u001e\n\u0016systemBooksApplication\u0018+ \u0001(\t\u00124\n\u0010clusteredDevices\u0018, \u0003(\u000b2\u001a.DeviceInfoMessageProtobuf\u00122\n*parentGroupContainsDiscoverableGroupLeader\u0018- \u0001(\b\u0012,\n$groupContainsDiscoverableGroupLeader\u0018. \u0001(\b\u0012\u001f\n\u0014lastKnownClusterType\u0018/ \u0001(\r:\u00012\u00127\n\u0013allClusteredDevices\u00180 \u0003(\u000b2\u001a.DeviceInfoMessageProtobuf\u0012!\n\u0019supportsOutputContextSync\u00181 \u0001(\b\u0012\u0014\n\fcomputerName\u00182 \u0001(\t\u0012\u001d\n\u0015configuredClusterSize\u00183 \u0001(\r\u0012G\n\u0011preferredEncoding\u00184 \u0001(\u000e2,.DeviceInfoMessageProtobuf.PreferredEncoding\u00124\n\u0010leaderDeviceInfo\u00186 \u0001(\u000b2\u001a.DeviceInfoMessageProtobuf\u0012\u0017\n\u000fisClusterLeader\u00187 \u0001(\b\"\u008a\u0001\n\u000bDeviceClass\u0012\u0014\n\u0007Invalid\u0010ÿÿÿÿÿÿÿÿÿ\u0001\u0012\n\n\u0006iPhone\u0010\u0001\u0012\b\n\u0004iPod\u0010\u0002\u0012\b\n\u0004iPad\u0010\u0003\u0012\u000b\n\u0007AppleTV\u0010\u0004\u0012\t\n\u0005iFPGA\u0010\u0005\u0012\t\n\u0005Watch\u0010\u0006\u0012\r\n\tAccessory\u0010\u0007\u0012\n\n\u0006Bridge\u0010\b\u0012\u0007\n\u0003Mac\u0010\t\"*\n\u0011PreferredEncoding\u0012\u000b\n\u0007Default\u0010\u0000\u0012\b\n\u0004JSON\u0010\u0001BL\n.com.apple.android.music.remoteclient.generatedB\u0018MRDeviceInfoMessageProtoP\u0001"}, new C18007q.h[0]);
    static final C18007q.b internal_static_DeviceInfoMessageProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_DeviceInfoMessageProtobuf_fieldAccessorTable;

    static {
        C18007q.b bVar = getDescriptor().m23975q().get(0);
        internal_static_DeviceInfoMessageProtobuf_descriptor = bVar;
        internal_static_DeviceInfoMessageProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar, new String[]{"UniqueIdentifier", "Name", "LocalizedModelName", "SystemBuildVersion", "ApplicationBundleIdentifier", "ApplicationBundleVersion", "ProtocolVersion", "LastSupportedMessageType", "SupportsSystemPairing", "AllowsPairing", "Connected", "SystemMediaApplication", "SupportsACL", "SupportsSharedQueue", "SupportsExtendedMotion", "BluetoothAddress", "SharedQueueVersion", "DeviceUID", "ManagedConfigDeviceID", "DeviceClass", "LogicalDeviceCount", "TightlySyncedGroup", "IsProxyGroupPlayer", "TightSyncUID", "GroupUID", "GroupName", "GroupedDevices", "IsGroupLeader", "IsAirplayActive", "SystemPodcastApplication", "SenderDefaultGroupUID", "AirplayReceivers", "LinkAgent", "ClusterID", "ClusterLeaderID", "ClusterType", "IsClusterAware", "ModelID", "SupportsMultiplayer", "RoutingContextID", "AirPlayGroupID", "SystemBooksApplication", "ClusteredDevices", "ParentGroupContainsDiscoverableGroupLeader", "GroupContainsDiscoverableGroupLeader", "LastKnownClusterType", "AllClusteredDevices", "SupportsOutputContextSync", "ComputerName", "ConfiguredClusterSize", "PreferredEncoding", "LeaderDeviceInfo", "IsClusterLeader"});
    }

    private MRDeviceInfoMessageProto() {
    }

    public static C18007q.h getDescriptor() {
        return descriptor;
    }

    public static void registerAllExtensions(C18021x c18021x) {
    }

    public static void registerAllExtensions(C18017v c18017v) {
        registerAllExtensions((C18021x) c18017v);
    }
}
