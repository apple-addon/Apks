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
public interface TracklistOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    DelegateInfo getAccountInfo(int i10);

    int getAccountInfoCount();

    List<DelegateInfo> getAccountInfoList();

    DelegateInfoOrBuilder getAccountInfoOrBuilder(int i10);

    List<? extends DelegateInfoOrBuilder> getAccountInfoOrBuilderList();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    Container getContainer(int i10);

    int getContainerCount();

    List<Container> getContainerList();

    ContainerOrBuilder getContainerOrBuilder(int i10);

    List<? extends ContainerOrBuilder> getContainerOrBuilderList();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    /* synthetic */ String getInitializationErrorString();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    Tracklist.ShuffleMode getShuffleMode();

    Tracklist.IndexPath getStartingItemIndexPath();

    Tracklist.IndexPathOrBuilder getStartingItemIndexPathOrBuilder();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

    boolean hasShuffleMode();

    boolean hasStartingItemIndexPath();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
