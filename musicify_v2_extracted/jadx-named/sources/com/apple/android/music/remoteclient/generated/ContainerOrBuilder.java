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
public interface ContainerOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    Container.ContainerType getContainerType();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C18007q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    ContainerIdentifierSet getIdentifierSet();

    ContainerIdentifierSetOrBuilder getIdentifierSetOrBuilder();

    /* synthetic */ String getInitializationErrorString();

    Item getItem(int i10);

    int getItemCount();

    List<Item> getItemList();

    ItemOrBuilder getItemOrBuilder(int i10);

    List<? extends ItemOrBuilder> getItemOrBuilderList();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    String getPlayActivityFeatureName();

    AbstractC17989h getPlayActivityFeatureNameBytes();

    String getPlayActivityQueueGroupingID();

    AbstractC17989h getPlayActivityQueueGroupingIDBytes();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

    boolean hasContainerType();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

    boolean hasIdentifierSet();

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

    boolean hasPlayActivityFeatureName();

    boolean hasPlayActivityQueueGroupingID();

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
