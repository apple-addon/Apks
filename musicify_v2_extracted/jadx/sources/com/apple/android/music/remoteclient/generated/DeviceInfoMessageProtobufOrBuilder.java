package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.C4908q;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4889g0;
import com.google.protobuf.InterfaceC4895j0;
import com.google.protobuf.M0;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface DeviceInfoMessageProtobufOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    String getAirPlayGroupID();

    AbstractC4890h getAirPlayGroupIDBytes();

    String getAirplayReceivers(int i10);

    AbstractC4890h getAirplayReceiversBytes(int i10);

    int getAirplayReceiversCount();

    List<String> getAirplayReceiversList();

    DeviceInfoMessageProtobuf getAllClusteredDevices(int i10);

    int getAllClusteredDevicesCount();

    List<DeviceInfoMessageProtobuf> getAllClusteredDevicesList();

    DeviceInfoMessageProtobufOrBuilder getAllClusteredDevicesOrBuilder(int i10);

    List<? extends DeviceInfoMessageProtobufOrBuilder> getAllClusteredDevicesOrBuilderList();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    boolean getAllowsPairing();

    String getApplicationBundleIdentifier();

    AbstractC4890h getApplicationBundleIdentifierBytes();

    String getApplicationBundleVersion();

    AbstractC4890h getApplicationBundleVersionBytes();

    AbstractC4890h getBluetoothAddress();

    String getClusterID();

    AbstractC4890h getClusterIDBytes();

    String getClusterLeaderID();

    AbstractC4890h getClusterLeaderIDBytes();

    int getClusterType();

    DeviceInfoMessageProtobuf getClusteredDevices(int i10);

    int getClusteredDevicesCount();

    List<DeviceInfoMessageProtobuf> getClusteredDevicesList();

    DeviceInfoMessageProtobufOrBuilder getClusteredDevicesOrBuilder(int i10);

    List<? extends DeviceInfoMessageProtobufOrBuilder> getClusteredDevicesOrBuilderList();

    String getComputerName();

    AbstractC4890h getComputerNameBytes();

    int getConfiguredClusterSize();

    boolean getConnected();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    DeviceInfoMessageProtobuf.DeviceClass getDeviceClass();

    String getDeviceUID();

    AbstractC4890h getDeviceUIDBytes();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    boolean getGroupContainsDiscoverableGroupLeader();

    String getGroupName();

    AbstractC4890h getGroupNameBytes();

    String getGroupUID();

    AbstractC4890h getGroupUIDBytes();

    DeviceInfoMessageProtobuf getGroupedDevices(int i10);

    int getGroupedDevicesCount();

    List<DeviceInfoMessageProtobuf> getGroupedDevicesList();

    DeviceInfoMessageProtobufOrBuilder getGroupedDevicesOrBuilder(int i10);

    List<? extends DeviceInfoMessageProtobufOrBuilder> getGroupedDevicesOrBuilderList();

    /* synthetic */ String getInitializationErrorString();

    boolean getIsAirplayActive();

    boolean getIsClusterAware();

    boolean getIsClusterLeader();

    boolean getIsGroupLeader();

    boolean getIsProxyGroupPlayer();

    int getLastKnownClusterType();

    int getLastSupportedMessageType();

    DeviceInfoMessageProtobuf getLeaderDeviceInfo();

    DeviceInfoMessageProtobufOrBuilder getLeaderDeviceInfoOrBuilder();

    String getLinkAgent();

    AbstractC4890h getLinkAgentBytes();

    String getLocalizedModelName();

    AbstractC4890h getLocalizedModelNameBytes();

    int getLogicalDeviceCount();

    String getManagedConfigDeviceID();

    AbstractC4890h getManagedConfigDeviceIDBytes();

    String getModelID();

    AbstractC4890h getModelIDBytes();

    String getName();

    AbstractC4890h getNameBytes();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    boolean getParentGroupContainsDiscoverableGroupLeader();

    DeviceInfoMessageProtobuf.PreferredEncoding getPreferredEncoding();

    long getProtocolVersion();

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    String getRoutingContextID();

    AbstractC4890h getRoutingContextIDBytes();

    String getSenderDefaultGroupUID();

    AbstractC4890h getSenderDefaultGroupUIDBytes();

    int getSharedQueueVersion();

    boolean getSupportsACL();

    boolean getSupportsExtendedMotion();

    boolean getSupportsMultiplayer();

    boolean getSupportsOutputContextSync();

    boolean getSupportsSharedQueue();

    boolean getSupportsSystemPairing();

    String getSystemBooksApplication();

    AbstractC4890h getSystemBooksApplicationBytes();

    String getSystemBuildVersion();

    AbstractC4890h getSystemBuildVersionBytes();

    String getSystemMediaApplication();

    AbstractC4890h getSystemMediaApplicationBytes();

    String getSystemPodcastApplication();

    AbstractC4890h getSystemPodcastApplicationBytes();

    String getTightSyncUID();

    AbstractC4890h getTightSyncUIDBytes();

    boolean getTightlySyncedGroup();

    String getUniqueIdentifier();

    AbstractC4890h getUniqueIdentifierBytes();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    boolean hasAirPlayGroupID();

    boolean hasAllowsPairing();

    boolean hasApplicationBundleIdentifier();

    boolean hasApplicationBundleVersion();

    boolean hasBluetoothAddress();

    boolean hasClusterID();

    boolean hasClusterLeaderID();

    boolean hasClusterType();

    boolean hasComputerName();

    boolean hasConfiguredClusterSize();

    boolean hasConnected();

    boolean hasDeviceClass();

    boolean hasDeviceUID();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    boolean hasGroupContainsDiscoverableGroupLeader();

    boolean hasGroupName();

    boolean hasGroupUID();

    boolean hasIsAirplayActive();

    boolean hasIsClusterAware();

    boolean hasIsClusterLeader();

    boolean hasIsGroupLeader();

    boolean hasIsProxyGroupPlayer();

    boolean hasLastKnownClusterType();

    boolean hasLastSupportedMessageType();

    boolean hasLeaderDeviceInfo();

    boolean hasLinkAgent();

    boolean hasLocalizedModelName();

    boolean hasLogicalDeviceCount();

    boolean hasManagedConfigDeviceID();

    boolean hasModelID();

    boolean hasName();

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

    boolean hasParentGroupContainsDiscoverableGroupLeader();

    boolean hasPreferredEncoding();

    boolean hasProtocolVersion();

    boolean hasRoutingContextID();

    boolean hasSenderDefaultGroupUID();

    boolean hasSharedQueueVersion();

    boolean hasSupportsACL();

    boolean hasSupportsExtendedMotion();

    boolean hasSupportsMultiplayer();

    boolean hasSupportsOutputContextSync();

    boolean hasSupportsSharedQueue();

    boolean hasSupportsSystemPairing();

    boolean hasSystemBooksApplication();

    boolean hasSystemBuildVersion();

    boolean hasSystemMediaApplication();

    boolean hasSystemPodcastApplication();

    boolean hasTightSyncUID();

    boolean hasTightlySyncedGroup();

    boolean hasUniqueIdentifier();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
