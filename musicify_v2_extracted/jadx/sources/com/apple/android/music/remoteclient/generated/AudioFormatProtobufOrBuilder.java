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
public interface AudioFormatProtobufOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    String getAudioChannelLayoutDescription();

    AbstractC4890h getAudioChannelLayoutDescriptionBytes();

    long getBitDepth();

    long getBitrate();

    int getChannelLayout();

    int getCodec();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    String getGroupID();

    AbstractC4890h getGroupIDBytes();

    /* synthetic */ String getInitializationErrorString();

    boolean getMultiChannel();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    AudioFormatProtobuf.AudioFormatRenderingMode getRenderingMode();

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    long getSampleRate();

    boolean getSpatialized();

    String getStableVariantID();

    AbstractC4890h getStableVariantIDBytes();

    AudioFormatProtobuf.AudioFormatTier getTier();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    boolean hasAudioChannelLayoutDescription();

    boolean hasBitDepth();

    boolean hasBitrate();

    boolean hasChannelLayout();

    boolean hasCodec();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    boolean hasGroupID();

    boolean hasMultiChannel();

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

    boolean hasRenderingMode();

    boolean hasSampleRate();

    boolean hasSpatialized();

    boolean hasStableVariantID();

    boolean hasTier();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
