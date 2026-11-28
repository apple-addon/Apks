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
public interface ContentItemProtobufOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    String getAncestorIdentifier();

    AbstractC4890h getAncestorIdentifierBytes();

    AbstractC4890h getArtworkData();

    int getArtworkDataHeight();

    int getArtworkDataWidth();

    String getAssociatedParticipantIdentifier();

    AbstractC4890h getAssociatedParticipantIdentifierBytes();

    String getAvailableArtworkFormats(int i10);

    AbstractC4890h getAvailableArtworkFormatsBytes(int i10);

    int getAvailableArtworkFormatsCount();

    List<String> getAvailableArtworkFormatsList();

    LanguageOptionGroupProtobuf getAvailableLanguageOptions(int i10);

    int getAvailableLanguageOptionsCount();

    List<LanguageOptionGroupProtobuf> getAvailableLanguageOptionsList();

    LanguageOptionGroupProtobufOrBuilder getAvailableLanguageOptionsOrBuilder(int i10);

    List<? extends LanguageOptionGroupProtobufOrBuilder> getAvailableLanguageOptionsOrBuilderList();

    String getAvailableRemoteArtworkFormats(int i10);

    AbstractC4890h getAvailableRemoteArtworkFormatsBytes(int i10);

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

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    String getIdentifier();

    AbstractC4890h getIdentifierBytes();

    String getInfo();

    AbstractC4890h getInfoBytes();

    /* synthetic */ String getInitializationErrorString();

    LyricsItemProtobuf getLyrics();

    LyricsItemProtobufOrBuilder getLyricsOrBuilder();

    ContentItemMetadataProtobuf getMetadata();

    ContentItemMetadataProtobufOrBuilder getMetadataOrBuilder();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    String getParentIdentifier();

    AbstractC4890h getParentIdentifierBytes();

    String getQueueIdentifier();

    AbstractC4890h getQueueIdentifierBytes();

    RemoteArtworkProtobuf getRemoteArtworks(int i10);

    int getRemoteArtworksCount();

    List<RemoteArtworkProtobuf> getRemoteArtworksList();

    RemoteArtworkProtobufOrBuilder getRemoteArtworksOrBuilder(int i10);

    List<? extends RemoteArtworkProtobufOrBuilder> getRemoteArtworksOrBuilderList();

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    String getRequestIdentifier();

    AbstractC4890h getRequestIdentifierBytes();

    ContentItemProtobuf getSections(int i10);

    int getSectionsCount();

    List<ContentItemProtobuf> getSectionsList();

    ContentItemProtobufOrBuilder getSectionsOrBuilder(int i10);

    List<? extends ContentItemProtobufOrBuilder> getSectionsOrBuilderList();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    boolean hasAncestorIdentifier();

    boolean hasArtworkData();

    boolean hasArtworkDataHeight();

    boolean hasArtworkDataWidth();

    boolean hasAssociatedParticipantIdentifier();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    boolean hasIdentifier();

    boolean hasInfo();

    boolean hasLyrics();

    boolean hasMetadata();

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

    boolean hasParentIdentifier();

    boolean hasQueueIdentifier();

    boolean hasRequestIdentifier();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
