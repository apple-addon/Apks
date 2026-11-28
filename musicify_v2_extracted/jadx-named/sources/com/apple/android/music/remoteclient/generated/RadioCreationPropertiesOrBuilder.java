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
public interface RadioCreationPropertiesOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    DelegateInfo getAccountInfo();

    DelegateInfoOrBuilder getAccountInfoOrBuilder();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C18007q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    /* synthetic */ String getInitializationErrorString();

    RadioContentReference getNowPlayingContentReference();

    RadioContentReferenceOrBuilder getNowPlayingContentReferenceOrBuilder();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    String getPlayActivityFeatureName();

    AbstractC17989h getPlayActivityFeatureNameBytes();

    String getPlayActivityQueueGroupingID();

    AbstractC17989h getPlayActivityQueueGroupingIDBytes();

    String getPlaybackAuthorizationToken();

    AbstractC17989h getPlaybackAuthorizationTokenBytes();

    String getRadioStationID();

    AbstractC17989h getRadioStationIDBytes();

    String getRadioStationURLString();

    AbstractC17989h getRadioStationURLStringBytes();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    RadioContentReference getSeedContentReference();

    RadioContentReferenceOrBuilder getSeedContentReferenceOrBuilder();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

    boolean hasAccountInfo();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

    boolean hasNowPlayingContentReference();

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

    boolean hasPlayActivityFeatureName();

    boolean hasPlayActivityQueueGroupingID();

    boolean hasPlaybackAuthorizationToken();

    boolean hasRadioStationID();

    boolean hasRadioStationURLString();

    boolean hasSeedContentReference();

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
