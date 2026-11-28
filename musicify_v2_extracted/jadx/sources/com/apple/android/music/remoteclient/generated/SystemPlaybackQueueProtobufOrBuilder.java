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
public interface SystemPlaybackQueueProtobufOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf getCustomData();

    SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder getCustomDataOrBuilder();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    String getFeatureName();

    AbstractC4890h getFeatureNameBytes();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    /* synthetic */ String getInitializationErrorString();

    boolean getIsRequestingImmediatePlayback();

    AbstractC4890h getMetrics();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent getReplaceIntent();

    SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf getTracklist();

    SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder getTracklistOrBuilder();

    SystemPlaybackQueueProtobuf.SystemPlaybackQueueType getType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    AbstractC4890h getUserInfo();

    boolean hasCustomData();

    boolean hasFeatureName();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    boolean hasIsRequestingImmediatePlayback();

    boolean hasMetrics();

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

    boolean hasReplaceIntent();

    boolean hasTracklist();

    boolean hasType();

    boolean hasUserInfo();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
