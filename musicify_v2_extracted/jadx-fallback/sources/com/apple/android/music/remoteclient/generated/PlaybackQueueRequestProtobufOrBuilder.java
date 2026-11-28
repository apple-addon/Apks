package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface PlaybackQueueRequestProtobufOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
    /* synthetic */ java.util.List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.util.Map getAllFields();

    double getArtworkHeight();

    double getArtworkWidth();

    int getCachingPolicy();

    java.lang.String getContentItemIdentifiers(int r1);

    com.google.protobuf.AbstractC4890h getContentItemIdentifiersBytes(int r1);

    int getContentItemIdentifiersCount();

    java.util.List<java.lang.String> getContentItemIdentifiersList();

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

    boolean getIncludeAvailableArtworkFormats();

    boolean getIncludeInfo();

    boolean getIncludeLanguageOptions();

    boolean getIncludeLyrics();

    boolean getIncludeMetadata();

    @java.lang.Deprecated
    boolean getIncludeParticipants();

    boolean getIncludeSections();

    /* synthetic */ java.lang.String getInitializationErrorString();

    boolean getIsLegacyNowPlayingInfoRequest();

    java.lang.String getLabel();

    com.google.protobuf.AbstractC4890h getLabelBytes();

    int getLength();

    int getLocation();

    /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

    com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getPlayerPath();

    com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder();

    /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

    /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

    java.lang.String getRequestID();

    com.google.protobuf.AbstractC4890h getRequestIDBytes();

    java.lang.String getRequestedArtworkFormats(int r1);

    com.google.protobuf.AbstractC4890h getRequestedArtworkFormatsBytes(int r1);

    int getRequestedArtworkFormatsCount();

    java.util.List<java.lang.String> getRequestedArtworkFormatsList();

    java.lang.String getRequestedRemoteArtworkFormats(int r1);

    com.google.protobuf.AbstractC4890h getRequestedRemoteArtworkFormatsBytes(int r1);

    int getRequestedRemoteArtworkFormatsCount();

    java.util.List<java.lang.String> getRequestedRemoteArtworkFormatsList();

    boolean getReturnContentItemAssetsInUserCompletion();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.M0 getUnknownFields();

    boolean hasArtworkHeight();

    boolean hasArtworkWidth();

    boolean hasCachingPolicy();

    boolean hasContext();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

    boolean hasIncludeAvailableArtworkFormats();

    boolean hasIncludeInfo();

    boolean hasIncludeLanguageOptions();

    boolean hasIncludeLyrics();

    boolean hasIncludeMetadata();

    @java.lang.Deprecated
    boolean hasIncludeParticipants();

    boolean hasIncludeSections();

    boolean hasIsLegacyNowPlayingInfoRequest();

    boolean hasLabel();

    boolean hasLength();

    boolean hasLocation();

    /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

    boolean hasPlayerPath();

    boolean hasRequestID();

    boolean hasReturnContentItemAssetsInUserCompletion();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
