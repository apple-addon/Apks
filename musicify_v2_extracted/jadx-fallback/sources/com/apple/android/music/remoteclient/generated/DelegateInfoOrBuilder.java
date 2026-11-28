package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface DelegateInfoOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
    /* synthetic */ java.util.List findInitializationErrors();

    com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities getAccountCapabilities(int r1);

    int getAccountCapabilitiesCount();

    java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities> getAccountCapabilitiesList();

    long getAccountID();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.util.Map getAllFields();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

    long getDelegateInfoID();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

    java.lang.String getDeviceGUID();

    com.google.protobuf.AbstractC4890h getDeviceGUIDBytes();

    java.lang.String getDeviceName();

    com.google.protobuf.AbstractC4890h getDeviceNameBytes();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

    /* synthetic */ java.lang.String getInitializationErrorString();

    /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

    boolean getPrivateListeningEnabled();

    /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

    /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

    java.lang.String getRequestUserAgent();

    com.google.protobuf.AbstractC4890h getRequestUserAgentBytes();

    com.apple.android.music.remoteclient.generated.DelegateInfo.SystemReleaseType getSystemReleaseType();

    java.lang.String getTimeZoneName();

    com.google.protobuf.AbstractC4890h getTimeZoneNameBytes();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.M0 getUnknownFields();

    java.lang.String getUuid();

    com.google.protobuf.AbstractC4890h getUuidBytes();

    boolean hasAccountID();

    boolean hasDelegateInfoID();

    boolean hasDeviceGUID();

    boolean hasDeviceName();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

    /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

    boolean hasPrivateListeningEnabled();

    boolean hasRequestUserAgent();

    boolean hasSystemReleaseType();

    boolean hasTimeZoneName();

    boolean hasUuid();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
