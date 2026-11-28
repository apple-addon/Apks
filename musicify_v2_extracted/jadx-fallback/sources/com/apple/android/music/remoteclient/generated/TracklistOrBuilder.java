package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface TracklistOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
    /* synthetic */ java.util.List findInitializationErrors();

    com.apple.android.music.remoteclient.generated.DelegateInfo getAccountInfo(int r1);

    int getAccountInfoCount();

    java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> getAccountInfoList();

    com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder getAccountInfoOrBuilder(int r1);

    java.util.List<? extends com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> getAccountInfoOrBuilderList();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.util.Map getAllFields();

    com.apple.android.music.remoteclient.generated.Container getContainer(int r1);

    int getContainerCount();

    java.util.List<com.apple.android.music.remoteclient.generated.Container> getContainerList();

    com.apple.android.music.remoteclient.generated.ContainerOrBuilder getContainerOrBuilder(int r1);

    java.util.List<? extends com.apple.android.music.remoteclient.generated.ContainerOrBuilder> getContainerOrBuilderList();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

    /* synthetic */ java.lang.String getInitializationErrorString();

    /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

    /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

    /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

    com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode getShuffleMode();

    com.apple.android.music.remoteclient.generated.Tracklist.IndexPath getStartingItemIndexPath();

    com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder getStartingItemIndexPathOrBuilder();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.M0 getUnknownFields();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

    /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

    boolean hasShuffleMode();

    boolean hasStartingItemIndexPath();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
