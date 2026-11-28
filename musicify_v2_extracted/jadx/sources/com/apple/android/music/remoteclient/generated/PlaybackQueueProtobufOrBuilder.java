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
public interface PlaybackQueueProtobufOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    ContentItemProtobuf getContentItem(int i10);

    int getContentItemCount();

    List<ContentItemProtobuf> getContentItemList();

    ContentItemProtobufOrBuilder getContentItemOrBuilder(int i10);

    List<? extends ContentItemProtobufOrBuilder> getContentItemOrBuilderList();

    PlaybackQueueContextProtobuf getContext();

    PlaybackQueueContextProtobufOrBuilder getContextOrBuilder();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    String getHomeUserIdentifiers(int i10);

    AbstractC4890h getHomeUserIdentifiersBytes(int i10);

    int getHomeUserIdentifiersCount();

    List<String> getHomeUserIdentifiersList();

    /* synthetic */ String getInitializationErrorString();

    int getLocation();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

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

    AbstractC4890h getQueueIdentifierBytes();

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    String getRequestID();

    AbstractC4890h getRequestIDBytes();

    NowPlayingPlayerPathProtobuf getResolvedPlayerPath();

    NowPlayingPlayerPathProtobufOrBuilder getResolvedPlayerPathOrBuilder();

    @Deprecated
    boolean getSendingPlaybackQueueTransaction();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    boolean hasContext();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    boolean hasLocation();

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

    boolean hasQueueIdentifier();

    boolean hasRequestID();

    boolean hasResolvedPlayerPath();

    @Deprecated
    boolean hasSendingPlaybackQueueTransaction();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
