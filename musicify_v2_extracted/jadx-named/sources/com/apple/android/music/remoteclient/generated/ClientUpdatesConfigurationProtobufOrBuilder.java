package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C17954M0;
import com.google.protobuf.C18007q;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC17988g0;
import com.google.protobuf.InterfaceC17994j0;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface ClientUpdatesConfigurationProtobufOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    boolean getArtworkUpdates();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C18007q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    /* synthetic */ String getInitializationErrorString();

    boolean getKeyboardUpdates();

    boolean getNowPlayingUpdates();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    boolean getOutputDeviceUpdates();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    NowPlayingPlayerPathProtobuf getSubscribedPlayerPaths(int i10);

    int getSubscribedPlayerPathsCount();

    List<NowPlayingPlayerPathProtobuf> getSubscribedPlayerPathsList();

    NowPlayingPlayerPathProtobufOrBuilder getSubscribedPlayerPathsOrBuilder(int i10);

    List<? extends NowPlayingPlayerPathProtobufOrBuilder> getSubscribedPlayerPathsOrBuilderList();

    boolean getSystemEndpointUpdates();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

    boolean getVolumeUpdates();

    boolean hasArtworkUpdates();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

    boolean hasKeyboardUpdates();

    boolean hasNowPlayingUpdates();

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

    boolean hasOutputDeviceUpdates();

    boolean hasSystemEndpointUpdates();

    boolean hasVolumeUpdates();

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
