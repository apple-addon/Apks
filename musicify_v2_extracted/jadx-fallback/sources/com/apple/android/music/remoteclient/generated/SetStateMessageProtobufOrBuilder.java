package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface SetStateMessageProtobufOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
    /* synthetic */ java.util.List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.util.Map getAllFields();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

    java.lang.String getDisplayID();

    com.google.protobuf.AbstractC4890h getDisplayIDBytes();

    java.lang.String getDisplayName();

    com.google.protobuf.AbstractC4890h getDisplayNameBytes();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

    /* synthetic */ java.lang.String getInitializationErrorString();

    com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf getNowPlayingInfo();

    com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder getNowPlayingInfoOrBuilder();

    /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

    com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf getPlaybackQueue();

    com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf getPlaybackQueueCapabilities();

    com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder getPlaybackQueueCapabilitiesOrBuilder();

    com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder getPlaybackQueueOrBuilder();

    com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf getPlaybackState();

    double getPlaybackStateTimestamp();

    com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getPlayerPath();

    com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder();

    /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

    /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

    com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf getRequest();

    com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder getRequestOrBuilder();

    com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf getSupportedCommands();

    com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder getSupportedCommandsOrBuilder();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.M0 getUnknownFields();

    boolean hasDisplayID();

    boolean hasDisplayName();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

    boolean hasNowPlayingInfo();

    /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

    boolean hasPlaybackQueue();

    boolean hasPlaybackQueueCapabilities();

    boolean hasPlaybackState();

    boolean hasPlaybackStateTimestamp();

    boolean hasPlayerPath();

    boolean hasRequest();

    boolean hasSupportedCommands();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
