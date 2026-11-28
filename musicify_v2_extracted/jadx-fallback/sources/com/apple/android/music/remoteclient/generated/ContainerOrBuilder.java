package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface ContainerOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
    /* synthetic */ java.util.List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.util.Map getAllFields();

    com.apple.android.music.remoteclient.generated.Container.ContainerType getContainerType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

    com.apple.android.music.remoteclient.generated.ContainerIdentifierSet getIdentifierSet();

    com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder getIdentifierSetOrBuilder();

    /* synthetic */ java.lang.String getInitializationErrorString();

    com.apple.android.music.remoteclient.generated.Item getItem(int r1);

    int getItemCount();

    java.util.List<com.apple.android.music.remoteclient.generated.Item> getItemList();

    com.apple.android.music.remoteclient.generated.ItemOrBuilder getItemOrBuilder(int r1);

    java.util.List<? extends com.apple.android.music.remoteclient.generated.ItemOrBuilder> getItemOrBuilderList();

    /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

    java.lang.String getPlayActivityFeatureName();

    com.google.protobuf.AbstractC4890h getPlayActivityFeatureNameBytes();

    java.lang.String getPlayActivityQueueGroupingID();

    com.google.protobuf.AbstractC4890h getPlayActivityQueueGroupingIDBytes();

    /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

    /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.M0 getUnknownFields();

    boolean hasContainerType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

    boolean hasIdentifierSet();

    /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

    boolean hasPlayActivityFeatureName();

    boolean hasPlayActivityQueueGroupingID();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
