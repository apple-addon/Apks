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
public interface ContainerOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    Container.ContainerType getContainerType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    ContainerIdentifierSet getIdentifierSet();

    ContainerIdentifierSetOrBuilder getIdentifierSetOrBuilder();

    /* synthetic */ String getInitializationErrorString();

    Item getItem(int i10);

    int getItemCount();

    List<Item> getItemList();

    ItemOrBuilder getItemOrBuilder(int i10);

    List<? extends ItemOrBuilder> getItemOrBuilderList();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    String getPlayActivityFeatureName();

    AbstractC4890h getPlayActivityFeatureNameBytes();

    String getPlayActivityQueueGroupingID();

    AbstractC4890h getPlayActivityQueueGroupingIDBytes();

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    boolean hasContainerType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    boolean hasIdentifierSet();

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

    boolean hasPlayActivityFeatureName();

    boolean hasPlayActivityQueueGroupingID();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
