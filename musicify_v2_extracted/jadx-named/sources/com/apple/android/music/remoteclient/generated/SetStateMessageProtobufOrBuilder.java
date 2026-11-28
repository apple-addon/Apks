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
public interface SetStateMessageProtobufOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C18007q.b getDescriptorForType();

    String getDisplayID();

    AbstractC17989h getDisplayIDBytes();

    String getDisplayName();

    AbstractC17989h getDisplayNameBytes();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    /* synthetic */ String getInitializationErrorString();

    NowPlayingInfoProtobuf getNowPlayingInfo();

    NowPlayingInfoProtobufOrBuilder getNowPlayingInfoOrBuilder();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    PlaybackQueueProtobuf getPlaybackQueue();

    PlaybackQueueCapabilitiesProtobuf getPlaybackQueueCapabilities();

    PlaybackQueueCapabilitiesProtobufOrBuilder getPlaybackQueueCapabilitiesOrBuilder();

    PlaybackQueueProtobufOrBuilder getPlaybackQueueOrBuilder();

    PlaybackStateProtobuf getPlaybackState();

    double getPlaybackStateTimestamp();

    NowPlayingPlayerPathProtobuf getPlayerPath();

    NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    PlaybackQueueRequestProtobuf getRequest();

    PlaybackQueueRequestProtobufOrBuilder getRequestOrBuilder();

    SupportedCommandsProtobuf getSupportedCommands();

    SupportedCommandsProtobufOrBuilder getSupportedCommandsOrBuilder();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

    boolean hasDisplayID();

    boolean hasDisplayName();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

    boolean hasNowPlayingInfo();

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

    boolean hasPlaybackQueue();

    boolean hasPlaybackQueueCapabilities();

    boolean hasPlaybackState();

    boolean hasPlaybackStateTimestamp();

    boolean hasPlayerPath();

    boolean hasRequest();

    boolean hasSupportedCommands();

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
