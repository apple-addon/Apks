package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C18007q;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC17988g0;
import com.google.protobuf.InterfaceC17994j0;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface DeviceInfoMessageProtobufOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    String getAirPlayGroupID();

    AbstractC17989h getAirPlayGroupIDBytes();

    String getAirplayReceivers(int i10);

    AbstractC17989h getAirplayReceiversBytes(int i10);

    int getAirplayReceiversCount();

    List<String> getAirplayReceiversList();

    DeviceInfoMessageProtobuf getAllClusteredDevices(int i10);

    int getAllClusteredDevicesCount();

    List<DeviceInfoMessageProtobuf> getAllClusteredDevicesList();

    DeviceInfoMessageProtobufOrBuilder getAllClusteredDevicesOrBuilder(int i10);

    List<? extends DeviceInfoMessageProtobufOrBuilder> getAllClusteredDevicesOrBuilderList();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    boolean getAllowsPairing();

    String getApplicationBundleIdentifier();

    AbstractC17989h getApplicationBundleIdentifierBytes();

    String getApplicationBundleVersion();

    AbstractC17989h getApplicationBundleVersionBytes();

    AbstractC17989h getBluetoothAddress();

    String getClusterID();

    AbstractC17989h getClusterIDBytes();

    String getClusterLeaderID();

    AbstractC17989h getClusterLeaderIDBytes();

    int getClusterType();

    DeviceInfoMessageProtobuf getClusteredDevices(int i10);

    int getClusteredDevicesCount();

    List<DeviceInfoMessageProtobuf> getClusteredDevicesList();

    DeviceInfoMessageProtobufOrBuilder getClusteredDevicesOrBuilder(int i10);

    List<? extends DeviceInfoMessageProtobufOrBuilder> getClusteredDevicesOrBuilderList();

    String getComputerName();

    AbstractC17989h getComputerNameBytes();

    int getConfiguredClusterSize();

    boolean getConnected();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C18007q.b getDescriptorForType();

    DeviceInfoMessageProtobuf.DeviceClass getDeviceClass();

    String getDeviceUID();

    AbstractC17989h getDeviceUIDBytes();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    boolean getGroupContainsDiscoverableGroupLeader();

    String getGroupName();

    AbstractC17989h getGroupNameBytes();

    String getGroupUID();

    AbstractC17989h getGroupUIDBytes();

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

    AbstractC17989h getLinkAgentBytes();

    String getLocalizedModelName();

    AbstractC17989h getLocalizedModelNameBytes();

    int getLogicalDeviceCount();

    String getManagedConfigDeviceID();

    AbstractC17989h getManagedConfigDeviceIDBytes();

    String getModelID();

    AbstractC17989h getModelIDBytes();

    String getName();

    AbstractC17989h getNameBytes();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    boolean getParentGroupContainsDiscoverableGroupLeader();

    DeviceInfoMessageProtobuf.PreferredEncoding getPreferredEncoding();

    long getProtocolVersion();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    String getRoutingContextID();

    AbstractC17989h getRoutingContextIDBytes();

    String getSenderDefaultGroupUID();

    AbstractC17989h getSenderDefaultGroupUIDBytes();

    int getSharedQueueVersion();

    boolean getSupportsACL();

    boolean getSupportsExtendedMotion();

    boolean getSupportsMultiplayer();

    boolean getSupportsOutputContextSync();

    boolean getSupportsSharedQueue();

    boolean getSupportsSystemPairing();

    String getSystemBooksApplication();

    AbstractC17989h getSystemBooksApplicationBytes();

    String getSystemBuildVersion();

    AbstractC17989h getSystemBuildVersionBytes();

    String getSystemMediaApplication();

    AbstractC17989h getSystemMediaApplicationBytes();

    String getSystemPodcastApplication();

    AbstractC17989h getSystemPodcastApplicationBytes();

    String getTightSyncUID();

    AbstractC17989h getTightSyncUIDBytes();

    boolean getTightlySyncedGroup();

    String getUniqueIdentifier();

    AbstractC17989h getUniqueIdentifierBytes();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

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

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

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

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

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

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
