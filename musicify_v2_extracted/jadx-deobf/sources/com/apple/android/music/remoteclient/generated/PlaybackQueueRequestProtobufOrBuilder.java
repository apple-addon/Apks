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
public interface PlaybackQueueRequestProtobufOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    double getArtworkHeight();

    double getArtworkWidth();

    int getCachingPolicy();

    String getContentItemIdentifiers(int i10);

    AbstractC17989h getContentItemIdentifiersBytes(int i10);

    int getContentItemIdentifiersCount();

    List<String> getContentItemIdentifiersList();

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

    AbstractC17989h getLabelBytes();

    int getLength();

    int getLocation();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    NowPlayingPlayerPathProtobuf getPlayerPath();

    NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    String getRequestID();

    AbstractC17989h getRequestIDBytes();

    String getRequestedArtworkFormats(int i10);

    AbstractC17989h getRequestedArtworkFormatsBytes(int i10);

    int getRequestedArtworkFormatsCount();

    List<String> getRequestedArtworkFormatsList();

    String getRequestedRemoteArtworkFormats(int i10);

    AbstractC17989h getRequestedRemoteArtworkFormatsBytes(int i10);

    int getRequestedRemoteArtworkFormatsCount();

    List<String> getRequestedRemoteArtworkFormatsList();

    boolean getReturnContentItemAssetsInUserCompletion();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

    boolean hasArtworkHeight();

    boolean hasArtworkWidth();

    boolean hasCachingPolicy();

    boolean hasContext();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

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

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

    boolean hasPlayerPath();

    boolean hasRequestID();

    boolean hasReturnContentItemAssetsInUserCompletion();

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
