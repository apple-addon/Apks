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
public interface PlaybackQueueProtobufOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    ContentItemProtobuf getContentItem(int i10);

    int getContentItemCount();

    List<ContentItemProtobuf> getContentItemList();

    ContentItemProtobufOrBuilder getContentItemOrBuilder(int i10);

    List<? extends ContentItemProtobufOrBuilder> getContentItemOrBuilderList();

    PlaybackQueueContextProtobuf getContext();

    PlaybackQueueContextProtobufOrBuilder getContextOrBuilder();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C18007q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    String getHomeUserIdentifiers(int i10);

    AbstractC17989h getHomeUserIdentifiersBytes(int i10);

    int getHomeUserIdentifiersCount();

    List<String> getHomeUserIdentifiersList();

    /* synthetic */ String getInitializationErrorString();

    int getLocation();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    @Deprecated
    ContentItemProtobuf getParticipants(int i10);

    @Deprecated
    int getParticipantsCount();

    @Deprecated
    List<ContentItemProtobuf> getParticipantsList();

    @Deprecated
    ContentItemProtobufOrBuilder getParticipantsOrBuilder(int i10);

    @Deprecated
    List<? extends ContentItemProtobufOrBuilder> getParticipantsOrBuilderList();

    String getQueueIdentifier();

    AbstractC17989h getQueueIdentifierBytes();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    String getRequestID();

    AbstractC17989h getRequestIDBytes();

    NowPlayingPlayerPathProtobuf getResolvedPlayerPath();

    NowPlayingPlayerPathProtobufOrBuilder getResolvedPlayerPathOrBuilder();

    @Deprecated
    boolean getSendingPlaybackQueueTransaction();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

    boolean hasContext();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

    boolean hasLocation();

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

    boolean hasQueueIdentifier();

    boolean hasRequestID();

    boolean hasResolvedPlayerPath();

    @Deprecated
    boolean hasSendingPlaybackQueueTransaction();

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
