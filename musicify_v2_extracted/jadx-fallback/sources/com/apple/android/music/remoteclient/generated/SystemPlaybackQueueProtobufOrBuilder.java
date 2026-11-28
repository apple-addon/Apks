package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface SystemPlaybackQueueProtobufOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
    /* synthetic */ java.util.List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.util.Map getAllFields();

    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf getCustomData();

    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder getCustomDataOrBuilder();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

    java.lang.String getFeatureName();

    com.google.protobuf.AbstractC4890h getFeatureNameBytes();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

    /* synthetic */ java.lang.String getInitializationErrorString();

    boolean getIsRequestingImmediatePlayback();

    com.google.protobuf.AbstractC4890h getMetrics();

    /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

    /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

    /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent getReplaceIntent();

    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf getTracklist();

    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder getTracklistOrBuilder();

    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType getType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.M0 getUnknownFields();

    com.google.protobuf.AbstractC4890h getUserInfo();

    boolean hasCustomData();

    boolean hasFeatureName();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

    boolean hasIsRequestingImmediatePlayback();

    boolean hasMetrics();

    /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

    boolean hasReplaceIntent();

    boolean hasTracklist();

    boolean hasType();

    boolean hasUserInfo();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
