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
public interface ContentItemProtobufOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    String getAncestorIdentifier();

    AbstractC17989h getAncestorIdentifierBytes();

    AbstractC17989h getArtworkData();

    int getArtworkDataHeight();

    int getArtworkDataWidth();

    String getAssociatedParticipantIdentifier();

    AbstractC17989h getAssociatedParticipantIdentifierBytes();

    String getAvailableArtworkFormats(int i10);

    AbstractC17989h getAvailableArtworkFormatsBytes(int i10);

    int getAvailableArtworkFormatsCount();

    List<String> getAvailableArtworkFormatsList();

    LanguageOptionGroupProtobuf getAvailableLanguageOptions(int i10);

    int getAvailableLanguageOptionsCount();

    List<LanguageOptionGroupProtobuf> getAvailableLanguageOptionsList();

    LanguageOptionGroupProtobufOrBuilder getAvailableLanguageOptionsOrBuilder(int i10);

    List<? extends LanguageOptionGroupProtobufOrBuilder> getAvailableLanguageOptionsOrBuilderList();

    String getAvailableRemoteArtworkFormats(int i10);

    AbstractC17989h getAvailableRemoteArtworkFormatsBytes(int i10);

    int getAvailableRemoteArtworkFormatsCount();

    List<String> getAvailableRemoteArtworkFormatsList();

    LanguageOptionProtobuf getCurrentLanguageOptions(int i10);

    int getCurrentLanguageOptionsCount();

    List<LanguageOptionProtobuf> getCurrentLanguageOptionsList();

    LanguageOptionProtobufOrBuilder getCurrentLanguageOptionsOrBuilder(int i10);

    List<? extends LanguageOptionProtobufOrBuilder> getCurrentLanguageOptionsOrBuilderList();

    DataArtworkProtobuf getDataArtworks(int i10);

    int getDataArtworksCount();

    List<DataArtworkProtobuf> getDataArtworksList();

    DataArtworkProtobufOrBuilder getDataArtworksOrBuilder(int i10);

    List<? extends DataArtworkProtobufOrBuilder> getDataArtworksOrBuilderList();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C18007q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    String getIdentifier();

    AbstractC17989h getIdentifierBytes();

    String getInfo();

    AbstractC17989h getInfoBytes();

    /* synthetic */ String getInitializationErrorString();

    LyricsItemProtobuf getLyrics();

    LyricsItemProtobufOrBuilder getLyricsOrBuilder();

    ContentItemMetadataProtobuf getMetadata();

    ContentItemMetadataProtobufOrBuilder getMetadataOrBuilder();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    String getParentIdentifier();

    AbstractC17989h getParentIdentifierBytes();

    String getQueueIdentifier();

    AbstractC17989h getQueueIdentifierBytes();

    RemoteArtworkProtobuf getRemoteArtworks(int i10);

    int getRemoteArtworksCount();

    List<RemoteArtworkProtobuf> getRemoteArtworksList();

    RemoteArtworkProtobufOrBuilder getRemoteArtworksOrBuilder(int i10);

    List<? extends RemoteArtworkProtobufOrBuilder> getRemoteArtworksOrBuilderList();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    String getRequestIdentifier();

    AbstractC17989h getRequestIdentifierBytes();

    ContentItemProtobuf getSections(int i10);

    int getSectionsCount();

    List<ContentItemProtobuf> getSectionsList();

    ContentItemProtobufOrBuilder getSectionsOrBuilder(int i10);

    List<? extends ContentItemProtobufOrBuilder> getSectionsOrBuilderList();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

    boolean hasAncestorIdentifier();

    boolean hasArtworkData();

    boolean hasArtworkDataHeight();

    boolean hasArtworkDataWidth();

    boolean hasAssociatedParticipantIdentifier();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

    boolean hasIdentifier();

    boolean hasInfo();

    boolean hasLyrics();

    boolean hasMetadata();

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

    boolean hasParentIdentifier();

    boolean hasQueueIdentifier();

    boolean hasRequestIdentifier();

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
