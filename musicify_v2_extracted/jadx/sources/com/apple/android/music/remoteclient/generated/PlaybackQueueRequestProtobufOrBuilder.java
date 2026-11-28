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
public interface PlaybackQueueRequestProtobufOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    double getArtworkHeight();

    double getArtworkWidth();

    int getCachingPolicy();

    String getContentItemIdentifiers(int i10);

    AbstractC4890h getContentItemIdentifiersBytes(int i10);

    int getContentItemIdentifiersCount();

    List<String> getContentItemIdentifiersList();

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

    boolean getIncludeAvailableArtworkFormats();

    boolean getIncludeInfo();

    boolean getIncludeLanguageOptions();

    boolean getIncludeLyrics();

    boolean getIncludeMetadata();

    @Deprecated
    boolean getIncludeParticipants();

    boolean getIncludeSections();

    /* synthetic */ String getInitializationErrorString();

    boolean getIsLegacyNowPlayingInfoRequest();

    String getLabel();

    AbstractC4890h getLabelBytes();

    int getLength();

    int getLocation();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    NowPlayingPlayerPathProtobuf getPlayerPath();

    NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder();

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    String getRequestID();

    AbstractC4890h getRequestIDBytes();

    String getRequestedArtworkFormats(int i10);

    AbstractC4890h getRequestedArtworkFormatsBytes(int i10);

    int getRequestedArtworkFormatsCount();

    List<String> getRequestedArtworkFormatsList();

    String getRequestedRemoteArtworkFormats(int i10);

    AbstractC4890h getRequestedRemoteArtworkFormatsBytes(int i10);

    int getRequestedRemoteArtworkFormatsCount();

    List<String> getRequestedRemoteArtworkFormatsList();

    boolean getReturnContentItemAssetsInUserCompletion();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    boolean hasArtworkHeight();

    boolean hasArtworkWidth();

    boolean hasCachingPolicy();

    boolean hasContext();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    boolean hasIncludeAvailableArtworkFormats();

    boolean hasIncludeInfo();

    boolean hasIncludeLanguageOptions();

    boolean hasIncludeLyrics();

    boolean hasIncludeMetadata();

    @Deprecated
    boolean hasIncludeParticipants();

    boolean hasIncludeSections();

    boolean hasIsLegacyNowPlayingInfoRequest();

    boolean hasLabel();

    boolean hasLength();

    boolean hasLocation();

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

    boolean hasPlayerPath();

    boolean hasRequestID();

    boolean hasReturnContentItemAssetsInUserCompletion();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
