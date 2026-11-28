package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface PlaybackQueueProtobufOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
    /* synthetic */ java.util.List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.util.Map getAllFields();

    com.apple.android.music.remoteclient.generated.ContentItemProtobuf getContentItem(int r1);

    int getContentItemCount();

    java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> getContentItemList();

    com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder getContentItemOrBuilder(int r1);

    java.util.List<? extends com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> getContentItemOrBuilderList();

    com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf getContext();

    com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder getContextOrBuilder();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

    java.lang.String getHomeUserIdentifiers(int r1);

    com.google.protobuf.AbstractC4890h getHomeUserIdentifiersBytes(int r1);

    int getHomeUserIdentifiersCount();

    java.util.List<java.lang.String> getHomeUserIdentifiersList();

    /* synthetic */ java.lang.String getInitializationErrorString();

    int getLocation();

    /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

    @java.lang.Deprecated
    com.apple.android.music.remoteclient.generated.ContentItemProtobuf getParticipants(int r1);

    @java.lang.Deprecated
    int getParticipantsCount();

    @java.lang.Deprecated
    java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> getParticipantsList();

    @java.lang.Deprecated
    com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder getParticipantsOrBuilder(int r1);

    @java.lang.Deprecated
    java.util.List<? extends com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> getParticipantsOrBuilderList();

    java.lang.String getQueueIdentifier();

    com.google.protobuf.AbstractC4890h getQueueIdentifierBytes();

    /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

    /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

    java.lang.String getRequestID();

    com.google.protobuf.AbstractC4890h getRequestIDBytes();

    com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getResolvedPlayerPath();

    com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getResolvedPlayerPathOrBuilder();

    @java.lang.Deprecated
    boolean getSendingPlaybackQueueTransaction();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.M0 getUnknownFields();

    boolean hasContext();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

    boolean hasLocation();

    /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

    boolean hasQueueIdentifier();

    boolean hasRequestID();

    boolean hasResolvedPlayerPath();

    @java.lang.Deprecated
    boolean hasSendingPlaybackQueueTransaction();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
