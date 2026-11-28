package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface AudioFormatProtobufOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
    /* synthetic */ java.util.List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.util.Map getAllFields();

    java.lang.String getAudioChannelLayoutDescription();

    com.google.protobuf.AbstractC4890h getAudioChannelLayoutDescriptionBytes();

    long getBitDepth();

    long getBitrate();

    int getChannelLayout();

    int getCodec();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

    java.lang.String getGroupID();

    com.google.protobuf.AbstractC4890h getGroupIDBytes();

    /* synthetic */ java.lang.String getInitializationErrorString();

    boolean getMultiChannel();

    /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

    com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode getRenderingMode();

    /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

    /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

    long getSampleRate();

    boolean getSpatialized();

    java.lang.String getStableVariantID();

    com.google.protobuf.AbstractC4890h getStableVariantIDBytes();

    com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier getTier();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.M0 getUnknownFields();

    boolean hasAudioChannelLayoutDescription();

    boolean hasBitDepth();

    boolean hasBitrate();

    boolean hasChannelLayout();

    boolean hasCodec();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

    boolean hasGroupID();

    boolean hasMultiChannel();

    /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

    boolean hasRenderingMode();

    boolean hasSampleRate();

    boolean hasSpatialized();

    boolean hasStableVariantID();

    boolean hasTier();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
