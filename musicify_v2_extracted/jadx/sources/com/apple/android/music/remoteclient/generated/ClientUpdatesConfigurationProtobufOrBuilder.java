package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C4908q;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4889g0;
import com.google.protobuf.InterfaceC4895j0;
import com.google.protobuf.M0;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface ClientUpdatesConfigurationProtobufOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    boolean getArtworkUpdates();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    /* synthetic */ String getInitializationErrorString();

    boolean getKeyboardUpdates();

    boolean getNowPlayingUpdates();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    boolean getOutputDeviceUpdates();

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    NowPlayingPlayerPathProtobuf getSubscribedPlayerPaths(int i10);

    int getSubscribedPlayerPathsCount();

    List<NowPlayingPlayerPathProtobuf> getSubscribedPlayerPathsList();

    NowPlayingPlayerPathProtobufOrBuilder getSubscribedPlayerPathsOrBuilder(int i10);

    List<? extends NowPlayingPlayerPathProtobufOrBuilder> getSubscribedPlayerPathsOrBuilderList();

    boolean getSystemEndpointUpdates();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    boolean getVolumeUpdates();

    boolean hasArtworkUpdates();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    boolean hasKeyboardUpdates();

    boolean hasNowPlayingUpdates();

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

    boolean hasOutputDeviceUpdates();

    boolean hasSystemEndpointUpdates();

    boolean hasVolumeUpdates();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
