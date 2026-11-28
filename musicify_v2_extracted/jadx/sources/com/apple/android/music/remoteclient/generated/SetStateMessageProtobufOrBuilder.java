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
public interface SetStateMessageProtobufOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    String getDisplayID();

    AbstractC4890h getDisplayIDBytes();

    String getDisplayName();

    AbstractC4890h getDisplayNameBytes();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    /* synthetic */ String getInitializationErrorString();

    NowPlayingInfoProtobuf getNowPlayingInfo();

    NowPlayingInfoProtobufOrBuilder getNowPlayingInfoOrBuilder();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    PlaybackQueueProtobuf getPlaybackQueue();

    PlaybackQueueCapabilitiesProtobuf getPlaybackQueueCapabilities();

    PlaybackQueueCapabilitiesProtobufOrBuilder getPlaybackQueueCapabilitiesOrBuilder();

    PlaybackQueueProtobufOrBuilder getPlaybackQueueOrBuilder();

    PlaybackStateProtobuf getPlaybackState();

    double getPlaybackStateTimestamp();

    NowPlayingPlayerPathProtobuf getPlayerPath();

    NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder();

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    PlaybackQueueRequestProtobuf getRequest();

    PlaybackQueueRequestProtobufOrBuilder getRequestOrBuilder();

    SupportedCommandsProtobuf getSupportedCommands();

    SupportedCommandsProtobufOrBuilder getSupportedCommandsOrBuilder();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    boolean hasDisplayID();

    boolean hasDisplayName();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    boolean hasNowPlayingInfo();

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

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
