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
public interface AudioFormatProtobufOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    String getAudioChannelLayoutDescription();

    AbstractC17989h getAudioChannelLayoutDescriptionBytes();

    long getBitDepth();

    long getBitrate();

    int getChannelLayout();

    int getCodec();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C18007q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    String getGroupID();

    AbstractC17989h getGroupIDBytes();

    /* synthetic */ String getInitializationErrorString();

    boolean getMultiChannel();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    AudioFormatProtobuf.AudioFormatRenderingMode getRenderingMode();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    long getSampleRate();

    boolean getSpatialized();

    String getStableVariantID();

    AbstractC17989h getStableVariantIDBytes();

    AudioFormatProtobuf.AudioFormatTier getTier();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

    boolean hasAudioChannelLayoutDescription();

    boolean hasBitDepth();

    boolean hasBitrate();

    boolean hasChannelLayout();

    boolean hasCodec();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

    boolean hasGroupID();

    boolean hasMultiChannel();

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

    boolean hasRenderingMode();

    boolean hasSampleRate();

    boolean hasSpatialized();

    boolean hasStableVariantID();

    boolean hasTier();

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
