package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface DeviceInfoMessageProtobufOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
    /* synthetic */ java.util.List findInitializationErrors();

    java.lang.String getAirPlayGroupID();

    com.google.protobuf.AbstractC4890h getAirPlayGroupIDBytes();

    java.lang.String getAirplayReceivers(int r1);

    com.google.protobuf.AbstractC4890h getAirplayReceiversBytes(int r1);

    int getAirplayReceiversCount();

    java.util.List<java.lang.String> getAirplayReceiversList();

    com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getAllClusteredDevices(int r1);

    int getAllClusteredDevicesCount();

    java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> getAllClusteredDevicesList();

    com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder getAllClusteredDevicesOrBuilder(int r1);

    java.util.List<? extends com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> getAllClusteredDevicesOrBuilderList();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.util.Map getAllFields();

    boolean getAllowsPairing();

    java.lang.String getApplicationBundleIdentifier();

    com.google.protobuf.AbstractC4890h getApplicationBundleIdentifierBytes();

    java.lang.String getApplicationBundleVersion();

    com.google.protobuf.AbstractC4890h getApplicationBundleVersionBytes();

    com.google.protobuf.AbstractC4890h getBluetoothAddress();

    java.lang.String getClusterID();

    com.google.protobuf.AbstractC4890h getClusterIDBytes();

    java.lang.String getClusterLeaderID();

    com.google.protobuf.AbstractC4890h getClusterLeaderIDBytes();

    int getClusterType();

    com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getClusteredDevices(int r1);

    int getClusteredDevicesCount();

    java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> getClusteredDevicesList();

    com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder getClusteredDevicesOrBuilder(int r1);

    java.util.List<? extends com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> getClusteredDevicesOrBuilderList();

    java.lang.String getComputerName();

    com.google.protobuf.AbstractC4890h getComputerNameBytes();

    int getConfiguredClusterSize();

    boolean getConnected();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

    com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.DeviceClass getDeviceClass();

    java.lang.String getDeviceUID();

    com.google.protobuf.AbstractC4890h getDeviceUIDBytes();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

    boolean getGroupContainsDiscoverableGroupLeader();

    java.lang.String getGroupName();

    com.google.protobuf.AbstractC4890h getGroupNameBytes();

    java.lang.String getGroupUID();

    com.google.protobuf.AbstractC4890h getGroupUIDBytes();

    com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getGroupedDevices(int r1);

    int getGroupedDevicesCount();

    java.util.List<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf> getGroupedDevicesList();

    com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder getGroupedDevicesOrBuilder(int r1);

    java.util.List<? extends com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> getGroupedDevicesOrBuilderList();

    /* synthetic */ java.lang.String getInitializationErrorString();

    boolean getIsAirplayActive();

    boolean getIsClusterAware();

    boolean getIsClusterLeader();

    boolean getIsGroupLeader();

    boolean getIsProxyGroupPlayer();

    int getLastKnownClusterType();

    int getLastSupportedMessageType();

    com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getLeaderDeviceInfo();

    com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder getLeaderDeviceInfoOrBuilder();

    java.lang.String getLinkAgent();

    com.google.protobuf.AbstractC4890h getLinkAgentBytes();

    java.lang.String getLocalizedModelName();

    com.google.protobuf.AbstractC4890h getLocalizedModelNameBytes();

    int getLogicalDeviceCount();

    java.lang.String getManagedConfigDeviceID();

    com.google.protobuf.AbstractC4890h getManagedConfigDeviceIDBytes();

    java.lang.String getModelID();

    com.google.protobuf.AbstractC4890h getModelIDBytes();

    java.lang.String getName();

    com.google.protobuf.AbstractC4890h getNameBytes();

    /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

    boolean getParentGroupContainsDiscoverableGroupLeader();

    com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding getPreferredEncoding();

    long getProtocolVersion();

    /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

    /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

    java.lang.String getRoutingContextID();

    com.google.protobuf.AbstractC4890h getRoutingContextIDBytes();

    java.lang.String getSenderDefaultGroupUID();

    com.google.protobuf.AbstractC4890h getSenderDefaultGroupUIDBytes();

    int getSharedQueueVersion();

    boolean getSupportsACL();

    boolean getSupportsExtendedMotion();

    boolean getSupportsMultiplayer();

    boolean getSupportsOutputContextSync();

    boolean getSupportsSharedQueue();

    boolean getSupportsSystemPairing();

    java.lang.String getSystemBooksApplication();

    com.google.protobuf.AbstractC4890h getSystemBooksApplicationBytes();

    java.lang.String getSystemBuildVersion();

    com.google.protobuf.AbstractC4890h getSystemBuildVersionBytes();

    java.lang.String getSystemMediaApplication();

    com.google.protobuf.AbstractC4890h getSystemMediaApplicationBytes();

    java.lang.String getSystemPodcastApplication();

    com.google.protobuf.AbstractC4890h getSystemPodcastApplicationBytes();

    java.lang.String getTightSyncUID();

    com.google.protobuf.AbstractC4890h getTightSyncUIDBytes();

    boolean getTightlySyncedGroup();

    java.lang.String getUniqueIdentifier();

    com.google.protobuf.AbstractC4890h getUniqueIdentifierBytes();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.M0 getUnknownFields();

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
    /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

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

    /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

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
