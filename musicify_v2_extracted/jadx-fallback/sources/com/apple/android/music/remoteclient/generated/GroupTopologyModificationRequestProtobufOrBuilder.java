package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface GroupTopologyModificationRequestProtobufOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
    /* synthetic */ java.util.List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.util.Map getAllFields();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

    com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf getDetails();

    com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder getDetailsOrBuilder();

    boolean getFadeAudio();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

    /* synthetic */ java.lang.String getInitializationErrorString();

    boolean getMuteUntilFinished();

    /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

    java.lang.String getOutputDeviceUIDs(int r1);

    com.google.protobuf.AbstractC4890h getOutputDeviceUIDsBytes(int r1);

    int getOutputDeviceUIDsCount();

    java.util.List<java.lang.String> getOutputDeviceUIDsList();

    java.lang.String getPassword();

    com.google.protobuf.AbstractC4890h getPasswordBytes();

    /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

    /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

    boolean getShouldNotPauseIfLastDeviceRemoved();

    boolean getSuppressErrorDialog();

    com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType getType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.M0 getUnknownFields();

    boolean hasDetails();

    boolean hasFadeAudio();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

    boolean hasMuteUntilFinished();

    /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

    boolean hasPassword();

    boolean hasShouldNotPauseIfLastDeviceRemoved();

    boolean hasSuppressErrorDialog();

    boolean hasType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
